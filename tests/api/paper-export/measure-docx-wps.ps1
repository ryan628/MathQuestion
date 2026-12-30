# Open a docx read-only in WPS and write positions to a UTF-8 TSV file.
# ASCII only: Windows PowerShell 5.1 reads scripts without BOM as ANSI.
# Usage: powershell -NoProfile -ExecutionPolicy Bypass -File measure-docx-wps.ps1 -Path a.docx -Mode cells -Out a.tsv
# Modes (units: point, 1 px = 0.75 pt is calibrated from the table itself):
#   cells   : cell  table row col page x1 y1 x2 y2 height text
#   pages   : para  table page text (paragraphs before each table) / table index firstPage lastPage
#   details : tableEnd page / para page x1 y1 page2 x2 y2 text (paragraphs after the last table)
#   open    : tail text of the document
# Alerts are left on, so a damaged file blocks and the caller times out.
param([string]$Path, [ValidateSet('cells','pages','details','open')][string]$Mode, [string]$Out)
$ErrorActionPreference = 'Stop'
$lines = New-Object System.Collections.Generic.List[string]
function Clean($s) { return ($s -replace '[\t\r\n\a\v\f]', ' ').Trim() }
function Num($v) { return ([double]$v).ToString('0.0', [Globalization.CultureInfo]::InvariantCulture) }

$before = @(Get-Process wps, winword -ErrorAction Ignore | ForEach-Object Id)
$app = $null; $doc = $null; $own = $false; $code = 0
try {
  # starting right after another instance quits, or on a busy machine, may fail: retry
  for ($i = 1; $null -eq $app; $i++) {
    try { $app = New-Object -ComObject KWPS.Application }
    catch { if ($i -ge 5) { throw }; $lines.Add("retry`t$i`t" + (Clean $_.Exception.Message)); Start-Sleep -Seconds 10 }
  }
  # only quit the instance started here, never one the user is working in
  $own = ($app.Documents.Count -eq 0) -and (@(Get-Process wps, winword -ErrorAction Ignore | Where-Object { $before -notcontains $_.Id }).Count -gt 0)
  if ($own) { $app.Visible = $false }
  $watch = [Diagnostics.Stopwatch]::StartNew()
  $doc = $app.Documents.Open($Path, $false, $true)
  $seconds = [int]$watch.Elapsed.TotalSeconds
  $setup = $doc.Sections.Item(1).PageSetup
  $lines.Add("doc`t$($doc.ComputeStatistics(2))`t$seconds`t$(Num $setup.PageWidth)`t$(Num $setup.PageHeight)")
  $tables = $doc.Tables.Count

  if ($Mode -eq 'cells') {
    $win = $app.ActiveWindow
    for ($t = 1; $t -le $tables; $t++) {
      $cells = $doc.Tables.Item($t).Range.Cells
      # pixels per point, from the left edges of the first and fourth cell
      $edge = @()
      foreach ($i in 1, 4) {
        $r = $cells.Item($i).Range; [void]$r.MoveEnd(1, -1)
        $l = 0; $tp = 0; $wd = 0; $h = 0
        $win.GetPoint([ref]$l, [ref]$tp, [ref]$wd, [ref]$h, $r)
        $r.Collapse(1)
        $edge += , @($l, $r.Information(5))
      }
      $scale = ($edge[1][0] - $edge[0][0]) / ($edge[1][1] - $edge[0][1])
      foreach ($c in $cells) {
        $r = $c.Range; [void]$r.MoveEnd(1, -1)
        $text = Clean $r.Text
        if ($text -eq '') { continue }
        $l = 0; $tp = 0; $wd = 0; $h = 0
        try { $win.GetPoint([ref]$l, [ref]$tp, [ref]$wd, [ref]$h, $r) }
        catch { [void]$win.ScrollIntoView($r); $win.GetPoint([ref]$l, [ref]$tp, [ref]$wd, [ref]$h, $r) }
        $s = $r.Duplicate; $s.Collapse(1)
        $e = $r.Duplicate; $e.Collapse(0)
        $lines.Add("cell`t$t`t$($c.RowIndex)`t$($c.ColumnIndex)`t$($s.Information(3))`t$(Num $s.Information(5))`t$(Num $s.Information(6))`t$(Num $e.Information(5))`t$(Num $e.Information(6))`t$(Num ($h / $scale))`t$text")
      }
    }
  }
  elseif ($Mode -eq 'pages') {
    $from = 0
    for ($t = 1; $t -le $tables; $t++) {
      $tbl = $doc.Tables.Item($t)
      foreach ($p in $doc.Range($from, $tbl.Range.Start).Paragraphs) {
        $text = Clean $p.Range.Text
        if ($text -eq '') { continue }
        $s = $p.Range; $s.Collapse(1)
        $lines.Add("para`t$t`t$($s.Information(3))`t$text")
      }
      $cells = $tbl.Range.Cells
      $a = $cells.Item(1).Range; $a.Collapse(1)
      $b = $cells.Item($cells.Count).Range; [void]$b.MoveEnd(1, -1); $b.Collapse(0)
      $lines.Add("table`t$t`t$($a.Information(3))`t$($b.Information(3))`t$($cells.Count)")
      $from = $tbl.Range.End
    }
  }
  elseif ($Mode -eq 'details') {
    $tbl = $doc.Tables.Item($tables)
    $last = $tbl.Range.Cells.Item($tbl.Range.Cells.Count).Range; $last.Collapse(1)
    $lines.Add("tableEnd`t$($last.Information(3))")
    foreach ($p in $doc.Range($tbl.Range.End, $doc.Content.End).Paragraphs) {
      $text = Clean $p.Range.Text
      if ($text -eq '') { continue }
      $s = $p.Range; $s.Collapse(1)
      $e = $p.Range; [void]$e.MoveEnd(1, -1); $e.Collapse(0)
      $lines.Add("para`t$($s.Information(3))`t$(Num $s.Information(5))`t$(Num $s.Information(6))`t$($e.Information(3))`t$(Num $e.Information(5))`t$(Num $e.Information(6))`t$text")
    }
  }
  else {
    $end = $doc.Content.End
    $lines.Add("tail`t" + (Clean $doc.Range([Math]::Max(0, $end - 60000), $end).Text))
  }
}
catch {
  $lines.Add("error`t" + (Clean "$($_.Exception.Message) line $($_.InvocationInfo.ScriptLineNumber)"))
  $code = 1
}
finally {
  try { if ($null -ne $doc) { $doc.Close($false) } } catch { $lines.Add("closeError`t" + (Clean $_.Exception.Message)) }
  try { if ($own -and $app.Documents.Count -eq 0) { $app.Quit() } } catch { $lines.Add("quitError`t" + (Clean $_.Exception.Message)) }
  if ($null -ne $app) { [void][Runtime.InteropServices.Marshal]::ReleaseComObject($app) }
  # wait for the instance started here to exit, so that the next run can start cleanly
  for ($i = 0; $own -and $i -lt 30 -and @(Get-Process wps, winword -ErrorAction Ignore | Where-Object { $before -notcontains $_.Id }).Count -gt 0; $i++) { Start-Sleep -Seconds 1 }
  [IO.File]::WriteAllLines($Out, $lines, (New-Object Text.UTF8Encoding($false)))
}
exit $code
