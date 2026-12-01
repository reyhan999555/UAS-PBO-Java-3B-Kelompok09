# Membuat runnable JAR: release/FitzoneGym.jar
# Jalankan dari folder proyek:  powershell -ExecutionPolicy Bypass -File build-jar.ps1
$ErrorActionPreference = "Stop"
$root = $PSScriptRoot
$build = Join-Path $root "build\classes"
$release = Join-Path $root "release"

Remove-Item -Recurse -Force (Join-Path $root "build") -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force $build, $release | Out-Null

# 1. Kompilasi source (target Java 17 agar bisa jalan di JDK 17 ke atas)
$sources = Get-ChildItem -Recurse -Filter *.java (Join-Path $root "src") | ForEach-Object { $_.FullName }
& javac --release 17 -encoding UTF-8 -d $build -cp (Join-Path $root "lib\*") $sources
if ($LASTEXITCODE -ne 0) { throw "Kompilasi gagal" }

# 2. Salin gambar (dibaca lewat getResource)
Copy-Item -Recurse -Force (Join-Path $root "src\assets") $build

# 3. Gabungkan library MySQL Connector/J ke dalam JAR (fat jar)
Push-Location $build
try {
    Get-ChildItem (Join-Path $root "lib") -Filter *.jar | ForEach-Object { & jar xf $_.FullName }
    Remove-Item -Recurse -Force "META-INF\MANIFEST.MF", "META-INF\*.SF", "META-INF\*.RSA", "META-INF\*.DSA" -ErrorAction SilentlyContinue
} finally { Pop-Location }

# 4. Buat JAR dengan Main-Class = Main
$jar = Join-Path $release "FitzoneGym.jar"
& jar --create --file $jar --main-class Main -C $build .
if ($LASTEXITCODE -ne 0) { throw "Pembuatan JAR gagal" }

# 5. Sertakan juga library terpisah di release/lib
New-Item -ItemType Directory -Force (Join-Path $release "lib") | Out-Null
Copy-Item -Force (Join-Path $root "lib\*.jar") (Join-Path $release "lib")

Write-Host "Selesai: $jar"
Write-Host "Jalankan dengan: java -jar release\FitzoneGym.jar"
