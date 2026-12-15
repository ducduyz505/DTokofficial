# 👋🧩 DTokofficial Morphe Patches

Bộ patch tùy biến dành cho TikTok thuộc dự án **DTokofficial** của `ducduyz505`, xây dựng dựa trên nền tảng Morphe Patches.

## ❓ About

Các patch tinh chỉnh phục vụ nhu cầu sử dụng cá nhân trên TikTok, tập trung vào ẩn quảng cáo trong luồng feed và hỗ trợ tải/lưu nội dung tiện lợi hơn.

> Lưu ý: Các patch đang trong giai đoạn thử nghiệm và đối chiếu theo từng phiên bản ứng dụng thực tế nên có thể thay đổi hoặc cập nhật theo từng bản phát hành.

### How to use these patches

Nhấn nút bên dưới hoặc thêm thủ công địa chỉ kho này vào Morphe Manager: https://github.com/ducduyz505/DTokofficial

<a href="https://morphe.software/add-source?github=ducduyz505/DTokofficial">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0](https://github.com/ducduyz505/DTokofficial/releases/tag/v1.0.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **2 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**TikTok**](PATCHES.md#tiktok-comzhiliaoappmusically) | 2 | — | [`com.zhiliaoapp.musically`](https://play.google.com/store/apps/details?id=com.zhiliaoapp.musically) |
| 2 | [**XYZ app**](PATCHES.md#xyz-app-comexampleapp) | 1 | `2.0.0`, `1.0.2` | [`com.example.app`](https://play.google.com/store/apps/details?id=com.example.app) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

DTokofficial Patches are licensed under the [GNU General Public License v3.0](LICENSE)
