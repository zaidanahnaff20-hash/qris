# я - gℓαмσυя - x

Aplikasi Android WebView yang menampilkan konten dari server.

## Fitur

- **WebView** dengan JavaScript, DOM storage, dan auto image loading aktif
- **Pengecekan koneksi internet** - menampilkan halaman error jika tidak ada internet
- **Penanganan error server** - menampilkan pesan error jika server offline atau HTTP error
- **Deteksi konten OPLAN** - menampilkan pesan Toast jika konten mengandung kata "OPLAN"
- **Debug Activity** - menampilkan detail crash jika terjadi error
- **Network Request** utility menggunakan OkHttp
- **Navigasi back** - tombol back melakukan navigasi di WebView

## Struktur Proyek

```
app/src/main/java/com/my/project/
├── MainActivity.java          - Activity utama dengan WebView
├── DebugActivity.java         - Activity untuk menampilkan crash report
├── SketchApplication.java     - Application class dengan crash handler
├── RequestNetwork.java        - Network request model
├── RequestNetworkController.java - Controller untuk HTTP requests (OkHttp)
├── SketchwareUtil.java        - Utility class (Toast, network check, dll)
├── SketchLogger.java          - Logger broadcast
└── FileUtil.java              - File operation utilities
```

## Cara Build

1. Buka project di Android Studio
2. Sync Gradle
3. Build & Run

Atau melalui terminal:

```bash
./gradlew assembleDebug
```

APK akan tersedia di: `app/build/outputs/apk/debug/app-debug.apk`

## Konfigurasi

URL server dapat diubah di `MainActivity.java`:

```java
private static final String LOAD_URL = "http://zalsex7privatly.panelkuy.my.id:2044/index.html";
```

## Requirements

- Android SDK 21+ (Android 5.0 Lollipop)
- Target SDK 33 (Android 13)
- Java 8
