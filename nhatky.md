# NHẬT KÝ THỰC HIỆN BÀI TẬP SỐ 2

## 1. Thông tin sinh viên
- Họ tên: Lù Đình Hưng
- MSSV: K235480106033
- Lớp: 59KMT
- Học phần: Phát triển ứng dụng trên thiết bị di động (Android)
- Mã học phần: TEE0419

## 2. Ý tưởng ban đầu
- **Ý tưởng**: Xây dựng trò chơi cờ Caro 15 × 15 chạy thực tế trên điện thoại Android mang tên **CARO MASTER**, có giao diện game mobile hiện đại và dễ sử dụng.
- **Mục đích**: Áp dụng kiến thức học phần Phát triển ứng dụng trên thiết bị di động (Android) với Kotlin, Jetpack Compose, Material 3, Canvas và SharedPreferences.
- **Đối tượng sử dụng**: Sinh viên, bạn bè và người dùng điện thoại Android yêu thích trò chơi trí tuệ giải trí offline.
- **Các chức năng dự kiến**: Màn hình chào, Menu chính, chọn chế độ 2 người chơi hoặc đấu với AI dễ, bàn cờ 15 × 15 có đánh dấu nước đi mới nhất, kiểm tra thắng 4 hướng/hòa, màn hình kết quả có confetti, hướng dẫn có minh họa, thống kê lưu trữ cục bộ, cài đặt âm thanh/nhạc nền/rung/giao diện sáng-tối và màn hình giới thiệu tác giả.

## 3. Bước 1 – Xây dựng prompt
- Đã xác định đầy đủ các yêu cầu:
  - **Thông tin tác giả** hiển thị trong ứng dụng và `README.md`.
  - **Giao diện**: Xanh tím đậm, xanh dương neon (X), đỏ cam (O), trắng; hỗ trợ Sáng/Tối; hiệu ứng chuyển màn hình, animation đặt quân, confetti chiến thắng.
  - **Chức năng**: Đầy đủ 8 màn hình (Chào, Menu, Chọn chế độ, Chơi Caro, Kết quả, Hướng dẫn, Thống kê, Cài đặt) và Giới thiệu.
  - **Cấu trúc repository**: `app/`, `gradle/`, `images/`, `README.md`, `nhatky.md`, `.gitignore`.
- *Trạng thái ảnh minh họa*: Chờ bổ sung ảnh chụp màn hình quá trình xây dựng prompt.

![Ý tưởng và prompt](images/01-y-tuong-prompt.png)

## 4. Bước 2 – Sinh mã nguồn bằng Google AI Studio
- **Công cụ sử dụng**: Google AI Studio (môi trường Build).
- **Quá trình thực hiện (đã hoàn thành)**:
  - Đưa prompt đặc tả đầy đủ yêu cầu CARO MASTER vào Google AI Studio.
  - AI đã khởi tạo toàn bộ mã nguồn Android thực tế bằng Kotlin + Jetpack Compose + Material 3 trong `app/src/main/java/com/ludinhhung/caromaster/` gồm:
    - Tách riêng tầng dữ liệu (`GamePreferences.kt`), model (`GameModels.kt`), logic game (`CaroEngine.kt`, `EasyAI.kt`), âm thanh & rung (`SoundManager.kt`, `HapticHelper.kt`).
    - Xây dựng đầy đủ giao diện Compose (`SplashScreen`, `MenuScreen`, `ModeSelectScreen`, `GameScreen`, `GuideScreen`, `StatsScreen`, `SettingsScreen`, `AboutScreen`) cùng `CaroBoardCanvas` và `ConfettiOverlay`.
    - Tạo cấu hình Gradle Kotlin DSL (`settings.gradle.kts`, `build.gradle.kts`, `app/build.gradle.kts`, `gradle/libs.versions.toml`, `gradle/wrapper/gradle-wrapper.properties`), `AndroidManifest.xml`, các tài nguyên XML và biểu tượng launcher vector.
  - Đồng thời tạo bản trải nghiệm tương tác trực quan trên web preview để kiểm tra luồng màn hình, luật chơi, AI dễ, âm thanh và lưu trữ thống kê ngay trong trình duyệt.
  - Hoàn thiện file `README.md`, `nhatky.md` và hướng dẫn trong thư mục `images/`.
- *Trạng thái ảnh minh họa*: Chờ bổ sung ảnh chụp màn hình Google AI Studio sinh mã nguồn.

![Google AI Studio sinh mã nguồn](images/02-aistudio-sinh-code.png)

## 5. Bước 3 – Đưa mã nguồn lên GitHub
- *Trạng thái*: **Chờ thực hiện bởi sinh viên.**
- Các việc cần làm:
  1. Tạo repository Public tên `CARO-MASTER` trên GitHub.
  2. Khởi tạo Git (nếu chưa có), commit toàn bộ mã nguồn và push lên nhánh `main`.
  3. Kiểm tra lại các thư mục `app/`, `gradle/`, `images/`, `README.md`, `nhatky.md`, `.gitignore` đã hiển thị đầy đủ trên GitHub.
  4. Chụp màn hình repository sau khi push và lưu vào `images/03-push-github.png`.

![Đưa mã nguồn lên GitHub](images/03-push-github.png)

## 6. Bước 4 – Biên dịch bằng Android Studio
- *Trạng thái*: **Chờ thực hiện bởi sinh viên.**
- Các việc cần làm:
  1. Clone repository từ GitHub về máy tính.
  2. Mở thư mục `CARO-MASTER` bằng Android Studio.
  3. Chờ đồng bộ Gradle (Gradle Sync) và xử lý nếu môi trường máy yêu cầu cập nhật phiên bản AGP/JDK 17.
  4. Chạy **Build → Build APK(s)** và kiểm tra kết quả xuất file `.apk`.
  5. Chụp màn hình quá trình Build thành công và lưu vào `images/04-android-studio-build.png`.

![Biên dịch bằng Android Studio](images/04-android-studio-build.png)

## 7. Bước 5 – Chạy thử ứng dụng
- *Trạng thái*: **Chờ thực hiện trên thiết bị Android thật hoặc máy ảo.**
- Danh sách cần kiểm tra trên điện thoại/Emulator:
  - Màn hình chào chuyển mượt sang Menu chính.
  - Chế độ Hai người chơi và Chơi với máy (AI dễ).
  - Đánh quân X/O trên bàn cờ 15 × 15, không đánh đè ô đã có quân, đánh dấu nước đi cuối.
  - Phát hiện thắng theo 4 hướng (ngang, dọc, chéo chính, chéo phụ) và trạng thái hòa.
  - Nút chơi lại, tạm dừng, về Menu.
  - Lưu trữ thống kê sau khi thoát và mở lại ứng dụng.
  - Chụp màn hình ứng dụng chạy thực tế và lưu vào `images/05-app-chay-tren-dien-thoai.png`.

![Ứng dụng chạy trên điện thoại](images/05-app-chay-tren-dien-thoai.png)

## 8. Kết quả đạt được
- **Đã hoàn thành trong mã nguồn**:
  - Toàn bộ dự án Android Kotlin + Jetpack Compose + Material 3 với đầy đủ 8 màn hình chính + màn hình Giới thiệu.
  - Logic Caro 15 × 15 tách biệt trong `CaroEngine.kt` (kiểm tra thắng 4 hướng, phát hiện hòa, kiểm tra ô hợp lệ) và `EasyAI.kt` (ưu tiên ô lân cận, chặn nước thắng tức thời).
  - Lưu trữ thống kê và cài đặt bằng `SharedPreferences`.
  - Âm thanh hiệu ứng và nhạc nền nhẹ nhàng tổng hợp bằng `AudioTrack`, rung phản hồi qua `Vibrator`/`VibratorManager`.
  - Hiệu ứng confetti chiến thắng bằng Compose Canvas.
  - Đầy đủ `README.md`, `nhatky.md` và thư mục `images/`.
- **Chờ kiểm chứng thực tế**: Biên dịch APK bằng Android Studio và chạy thử trực tiếp trên điện thoại/Emulator.

## 9. Khó khăn và hướng khắc phục
- **Môi trường AI Studio không tích hợp sẵn Android SDK/Gradle để xuất APK trực tiếp**: Đã chuẩn hóa cấu trúc dự án theo chuẩn Android Gradle Plugin 8.7.2 + Kotlin 2.0.21 + Compose BOM 2024.10.01 để sinh viên mở trực tiếp trong Android Studio, đồng thời xây dựng bản game tương tác trên web để kiểm thử logic và trải nghiệm trước khi biên dịch APK.
- **Tài nguyên âm thanh ngoài (.mp3) dễ gây lỗi thiếu file hoặc bản quyền**: Đã sử dụng `AudioTrack` để tự tổng hợp sóng âm thanh nhẹ cho thao tác nhấn nút, đặt quân, chiến thắng và nhạc nền, đảm bảo dự án gọn nhẹ và không phát sinh lỗi thiếu resource.
- *(Sinh viên cập nhật thêm các lỗi thực tế phát sinh khi Sync Gradle hoặc Build APK trên máy cá nhân nếu có.)*

## 10. Kết luận
- *(Sinh viên hoàn thiện đánh giá cuối cùng sau khi hoàn tất bước Build APK và chạy thử trên điện thoại thật.)*
- Ở giai đoạn hiện tại, bộ mã nguồn CARO MASTER đã được tổ chức khoa học, tách biệt rõ ràng giữa logic, dữ liệu và giao diện Jetpack Compose, sẵn sàng để đưa lên GitHub và biên dịch trong Android Studio.
