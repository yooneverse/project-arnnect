$ErrorActionPreference = "Stop"

$workspaceRoot = $PSScriptRoot
$exportRoot = Join-Path $workspaceRoot "_export"
$exportDir = Join-Path $exportRoot "arnnect-sanitized"

$excludeDirs = @(
    ".git",
    ".claude",
    ".agents",
    "STUDY",
    "_export",
    "BE\\.gradle",
    "BE\\build",
    "AI\\__pycache__",
    "AI\\app\\__pycache__",
    "AI\\app\\models\\__pycache__",
    "AI\\app\\utils\\__pycache__",
    "FE\\node_modules",
    "FE\\dist",
    "FE\\.vite"
)

$excludeFiles = @(
    "*.pyc",
    "*.pyo",
    "*.log",
    "dump-arnnect-202602082116.sql",
    "시연 시나리오 .pdf",
    "prepare_export.ps1"
)

if (Test-Path $exportDir) {
    Remove-Item -LiteralPath $exportDir -Recurse -Force
}

New-Item -ItemType Directory -Path $exportDir -Force | Out-Null

$robocopyArgs = @(
    $workspaceRoot,
    $exportDir,
    "/E",
    "/R:1",
    "/W:1",
    "/NFL",
    "/NDL",
    "/NJH",
    "/NJS",
    "/NP",
    "/XD"
) + ($excludeDirs | ForEach-Object { Join-Path $workspaceRoot $_ }) + @(
    "/XF"
) + $excludeFiles

& robocopy @robocopyArgs | Out-Null

if ($LASTEXITCODE -ge 8) {
    throw "robocopy failed with exit code $LASTEXITCODE"
}

foreach ($relativeDir in $excludeDirs) {
    $targetDir = Join-Path $exportDir $relativeDir
    if (Test-Path -LiteralPath $targetDir) {
        Remove-Item -LiteralPath $targetDir -Recurse -Force
    }
}

foreach ($relativeFile in @("exec\\dump-arnnect-202602082116.sql", "exec\\시연 시나리오 .pdf", "prepare_export.ps1")) {
    $targetFile = Join-Path $exportDir $relativeFile
    if (Test-Path -LiteralPath $targetFile) {
        Remove-Item -LiteralPath $targetFile -Force
    }
}

$exportExecDir = Join-Path $exportDir "exec"
if (Test-Path -LiteralPath $exportExecDir) {
    Get-ChildItem -LiteralPath $exportExecDir -File -Filter *.pdf | Remove-Item -Force
}

$readmePath = Join-Path $exportDir "README.md"
if (Test-Path $readmePath) {
    $readme = Get-Content -LiteralPath $readmePath -Raw
    $sanitizedTeamSection = @"
## 팀 구성

<a name="developers"></a>

반출용 사본에서는 참여자 이름, 프로필 이미지, 외부 프로필 링크를 제외했습니다.

<a name="techStack"></a>
"@

    $readme = [regex]::Replace(
        $readme,
        '(?s)## .*?<a name="developers"></a>.*?<a name="techStack"></a>',
        $sanitizedTeamSection,
        1
    )

    Set-Content -LiteralPath $readmePath -Value $readme -Encoding UTF8
}

$readmeAssetsPath = Join-Path $exportDir "readme-assets"
if (Test-Path $readmeAssetsPath) {
    Remove-Item -LiteralPath $readmeAssetsPath -Recurse -Force
}

$exportSummaryPath = Join-Path $exportDir "EXPORT_NOTES.md"
$exportSummary = @"
# Export Notes

- This sanitized export excludes local tool settings, build caches, and study materials.
- Personal profile images and external profile links were removed from the exported README.
- Runtime assets for `FE`, `BE`, and `AI/artifacts` were preserved so the application can still run.
"@
Set-Content -LiteralPath $exportSummaryPath -Value $exportSummary -Encoding UTF8
