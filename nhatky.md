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

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/1b98c927-f696-479d-81c1-9a78cc1c5160" />

Chat tạo prompt chuẩn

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

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/b3273ff8-1794-4390-9cba-f65e55d4c564" />

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/ed4ec2ac-c7d4-47a3-976b-9a0f247a21e6" />


Sử dụng Google AI studio tạp App từ prompt 

## 5. Bước 3 – Đưa mã nguồn lên GitHub

- Các việc cần làm:
  1. Tạo repository Public tên `CARO-MASTER` trên GitHub.

  2. Khởi tạo Git (nếu chưa có), commit toàn bộ mã nguồn và push lên nhánh `main`.

  3. Kiểm tra lại các thư mục `app/`, `gradle/`, `images/`, `README.md`, `nhatky.md`, `.gitignore` đã hiển thị đầy đủ trên GitHub.


<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/71d00f62-ddbc-461a-9571-71816ca582b2" />

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/f65a84a8-abb3-4294-9924-4335225ab31a" />

Đăng nhập github và tạo repo


## 6. Bước 4 – Biên dịch bằng Android Studio

- Các việc cần làm:
  
  1. Clone repository từ GitHub về máy tính.

  2. Mở thư mục `CARO-MASTER` bằng Android Studio.

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/6f399683-69ca-4e0d-8dba-83eb8ad2d0c5" />


  3. Chờ đồng bộ Gradle (Gradle Sync) và xử lý nếu môi trường máy yêu cầu cập nhật phiên bản AGP/JDK 17.
<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/178fbbf0-d9c2-44a1-920d-b00e4a4c3e1f" />

 
  4. Chạy **Build → Build APK(s)** và kiểm tra kết quả xuất file `.apk`.

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/394148b7-9e1e-478b-a88e-284be42890e8" />



## 7. Bước 5 – Chạy thử ứng dụng

Cài đặt trình máy ảo

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/08d03208-9c75-44a5-8c8a-99a86d3266b4" />

Tạo máy ảo

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/98f0d6df-f937-4b9a-a276-4768bd1d005f" />

Chạy máy ảo 

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/e3614703-150e-437b-aa7b-1c5f729704a4" />


- Danh sách cần kiểm tra trên Emulator:

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/93b6a21b-56ab-4924-98e2-48d4e6f3b7d4" />

  - Màn hình chào chuyển mượt sang Menu chính.


<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/34d4a505-f508-4f8f-9864-46c7e624d8b9" />

  - Chế độ Hai người chơi và Chơi với máy (AI dễ).


<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/41941882-33e4-4097-a37f-01f205645234" />

   - Đánh quân X/O trên bàn cờ 15 × 15, không đánh đè ô đã có quân, đánh dấu nước đi cuối.

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/7a32b7f1-bfb4-4d78-add7-2a9551f7025c" />

   - Phát hiện thắng theo 4 hướng (ngang, dọc, chéo chính, chéo phụ) và trạng thái hòa.


<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/f48ccbe1-914a-4c95-af69-b825c705fe6e" />

   - Nút chơi lại, tạm dừng, về Menu.

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/dbb812ab-eac7-43c9-80eb-3d6cbcb31cef" />


   - Lưu trữ thống kê sau khi thoát và mở lại ứng dụng.



## 8. Kết quả đạt được
- **Đã hoàn thành trong mã nguồn**:
  - Toàn bộ dự án Android Kotlin + Jetpack Compose + Material 3 với đầy đủ 8 màn hình chính + màn hình Giới thiệu.
  - Logic Caro 15 × 15 tách biệt trong `CaroEngine.kt` (kiểm tra thắng 4 hướng, phát hiện hòa, kiểm tra ô hợp lệ) và `EasyAI.kt` (ưu tiên ô lân cận, chặn nước thắng tức thời).
  - Lưu trữ thống kê và cài đặt bằng `SharedPreferences`.
  - Âm thanh hiệu ứng và nhạc nền nhẹ nhàng tổng hợp bằng `AudioTrack`, rung phản hồi qua `Vibrator`/`VibratorManager`.
  - Hiệu ứng confetti chiến thắng bằng Compose Canvas.
  - Đầy đủ `README.md`, `nhatky.md` và thư mục `images/`.


## 9. Khó khăn và hướng khắc phục

- **Môi trường AI Studio không tích hợp sẵn Android SDK/Gradle để xuất APK trực tiếp**: Đã chuẩn hóa cấu trúc dự án theo chuẩn Android Gradle Plugin 8.7.2 + Kotlin 2.0.21 + Compose BOM 2024.10.01 để sinh viên mở trực tiếp trong Android Studio, đồng thời xây dựng bản game tương tác trên web để kiểm thử logic và trải nghiệm trước khi biên dịch APK.
- **Tài nguyên âm thanh ngoài (.mp3) dễ gây lỗi thiếu file hoặc bản quyền**: Đã sử dụng `AudioTrack` để tự tổng hợp sóng âm thanh nhẹ cho thao tác nhấn nút, đặt quân, chiến thắng và nhạc nền, đảm bảo dự án gọn nhẹ và không phát sinh lỗi thiếu resource.


## 10. Kết luận

- Ở giai đoạn hiện tại, bộ mã nguồn CARO MASTER đã được tổ chức khoa học, tách biệt rõ ràng giữa logic, dữ liệu và giao diện Jetpack Compose, sẵn sàng để đưa lên GitHub và biên dịch trong Android Studio.
