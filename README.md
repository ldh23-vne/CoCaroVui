# CARO MASTER – Ứng dụng trò chơi Caro trên Android

## 1. Giới thiệu ứng dụng

**CARO MASTER** là ứng dụng trò chơi cờ Caro (15 × 15) dành cho thiết bị Android, được thiết kế theo phong cách game mobile hiện đại với màu sắc nổi bật (xanh tím đậm, xanh dương neon, đỏ cam và trắng), hỗ trợ giao diện Sáng / Tối, hiệu ứng chuyển động mượt mà, âm thanh tổng hợp và pháo giấy chúc mừng khi chiến thắng.

Ứng dụng hoạt động hoàn toàn offline trên thiết bị Android, không cần máy chủ backend và không yêu cầu đăng nhập.

## 2. Mục tiêu dự án

- Xây dựng hoàn chỉnh trò chơi Caro 15 × 15 chạy thực tế trên điện thoại Android, có thể mở và biên dịch thành APK bằng Android Studio.
- Áp dụng Kotlin, Jetpack Compose, Material 3, Canvas và SharedPreferences vào một dự án thực tế có cấu trúc rõ ràng.
- Tách biệt logic trò chơi (`logic/`) khỏi giao diện người dùng (`ui/`).
- Đảm bảo trải nghiệm trực quan, dễ chơi, không tràn màn hình trên nhiều kích thước điện thoại.

## 3. Công nghệ sử dụng

- **Ngôn ngữ**: Kotlin
- **Giao diện**: Jetpack Compose, Material 3, Canvas
- **Lưu trữ cục bộ**: SharedPreferences (`GamePreferences.kt`)
- **Âm thanh & Rung**: AudioTrack (âm thanh tự tổng hợp không cần file MP3 ngoài), Vibrator / VibratorManager
- **Công cụ phát triển**: Android Studio, Gradle (Kotlin DSL & Version Catalog)
- **Tối thiểu Android**: API 24 (Android 7.0) · Target SDK: 35

## 4. Các chức năng chính

1. **Màn hình chào (Splash)**: Logo CARO MASTER, biểu tượng X/O chuyển động, khẩu hiệu *"Thử thách trí tuệ – Chinh phục mọi đối thủ"*, tự động chuyển sang Menu.
2. **Màn hình Menu**: Truy cập nhanh CHƠI NGAY, HƯỚNG DẪN, THỐNG KÊ, CÀI ĐẶT và GIỚI THIỆU.
3. **Chọn chế độ chơi**:
   - Hai người chơi trên cùng một điện thoại (PvP).
   - Chơi với máy tính (AI mức độ dễ – ưu tiên đánh gần quân người chơi, chặn nước thắng tức thời).
   - Tùy chỉnh tên người chơi trước khi vào trận.
4. **Màn hình chơi Caro 15 × 15**:
   - Quân X màu xanh dương neon, quân O màu đỏ cam.
   - Đánh dấu nổi bật nước đi mới nhất và hàng 5 quân chiến thắng.
   - Hiển thị lượt hiện tại, tên người chơi, số trận thắng trong phiên.
   - Các nút Chơi lại, Tạm dừng, Về Menu.
5. **Màn hình kết quả**: Thông báo **CHIẾN THẮNG!** kèm cúp và hiệu ứng pháo giấy (confetti), hoặc **HÒA** khi bàn cờ đầy.
6. **Hướng dẫn chơi**: Luật chơi bằng tiếng Việt kèm 4 hình minh họa (ngang, dọc, chéo chính, chéo phụ).
7. **Thống kê**: Lưu trữ lâu dài tổng số trận, số trận thắng X, O, hòa và tỷ lệ thắng (không mất khi thoát ứng dụng).
8. **Cài đặt**: Bật/tắt âm thanh hiệu ứng, nhạc nền, rung khi đánh quân, chuyển đổi giao diện Sáng / Tối, đặt lại thống kê.
9. **Giới thiệu**: Hiển thị đầy đủ thông tin tác giả và học phần.

## 5. Cấu trúc dự án

```text
CARO-MASTER/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/ludinhhung/caromaster/
│       │   ├── MainActivity.kt
│       │   ├── audio/          (SoundManager.kt, HapticHelper.kt)
│       │   ├── data/           (GamePreferences.kt)
│       │   ├── logic/          (CaroEngine.kt, EasyAI.kt)
│       │   ├── model/          (GameModels.kt)
│       │   └── ui/
│       │       ├── theme/      (Color.kt, Type.kt, Theme.kt)
│       │       ├── components/ (CaroBoardCanvas.kt, CommonComponents.kt, ConfettiOverlay.kt)
│       │       └── screens/    (Splash, Menu, ModeSelect, Game, Guide, Stats, Settings, About)
│       └── res/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/gradle-wrapper.properties
├── images/                     (Nơi lưu 5 ảnh chụp màn hình thực tế cho nhatky.md)
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── README.md
├── nhatky.md
└── .gitignore
```

## 6. Hướng dẫn cài đặt và biên dịch APK

1. Tải hoặc clone repository về máy tính.
2. Mở **Android Studio** (khuyến nghị bản Ladybug / 2024.2 trở lên).
3. Chọn **Open** → chọn thư mục gốc `CARO-MASTER`.
4. Chờ Android Studio hoàn tất **Gradle Sync** (nếu máy chưa có JDK 17, chọn JDK 17 trong *Settings → Build, Execution, Deployment → Build Tools → Gradle*).
5. Kết nối điện thoại Android (đã bật Gỡ lỗi USB) hoặc khởi động máy ảo Emulator.
6. Nhấn **Run ▶** để chạy thử, hoặc chọn **Build → Build Bundle(s) / APK(s) → Build APK(s)** để xuất file `.apk`.

## 7. Hướng dẫn sử dụng

- Mở ứng dụng, chờ màn hình chào tự chuyển vào Menu chính (hoặc chạm màn hình để vào ngay).
- Chọn **CHƠI NGAY** → chọn chế độ **Hai người chơi** hoặc **Chơi với máy (AI dễ)** → nhập tên người chơi → nhấn **BẮT ĐẦU VÁN ĐẤU**.
- Chạm vào ô trống bất kỳ trên bàn cờ 15 × 15 để đánh quân. Quân **X** luôn đi trước.
- Người đầu tiên tạo đủ 5 quân liên tiếp theo hàng ngang, dọc hoặc chéo sẽ chiến thắng.
- Vào **THỐNG KÊ** để xem lại lịch sử thắng/thua/hòa, hoặc **CÀI ĐẶT** để chỉnh âm thanh, nhạc nền, rung và giao diện Sáng/Tối.

## 8. Ảnh minh họa ứng dụng

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/8443b65e-f989-43bd-9b55-a19b42c5c4d1" />



## 9. Thông tin tác giả

- **Họ tên**: Lù Đình Hưng
- **MSSV**: K235480106033
- **Lớp**: 59KMT
- **Học phần**: Phát triển ứng dụng trên thiết bị di động (Android)
- **Mã học phần**: TEE0419
