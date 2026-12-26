# No Mending & Infinity (Fabric 1.20.1)

Mini-mod Fabric thuần Mixin (không cần Fabric API) chặn `minecraft:mending` và `minecraft:infinity`:
- Không roll ra ở bàn phù phép, câu cá, rương loot và dân làng `ArcherVillagers.sellEnchanted`.
- Không xuất hiện trong giao dịch sách của thủ thư (Librarian).
- Không ép được qua đe (`isAcceptableItem`) hoặc qua `EnchantmentHelper.set`, `ItemStack.addEnchantment`, `EnchantedBookItem.addEnchantment`.
- Bỏ qua các cuốn `minecraft:enchanted_book` rỗng khi khởi tạo tab Creative (`ItemGroup$EntriesImpl`) để tránh crash `IllegalStateException: Accidentally adding the same item stack twice`.

## Cách build trực tiếp trên GitHub Actions
1. Tạo/mở repository trên GitHub (ví dụ `no-mending-infinity`).
2. Giải nén và đẩy toàn bộ file (bao gồm `.github/workflows/build.yml`) đè lên **thư mục gốc** của repo.
3. Mở tab **Actions** → chọn workflow **Build Fabric Mod** (hoặc bấm **Run workflow**).
4. Tải artifact **`no-mending-infinity-1.20.1`** về, giải nén lấy `no-mending-infinity-1.0.1.jar`.
5. Xóa file cũ `no-mending-infinity-1.0.0.jar` trong `mods/` rồi bỏ bản `1.0.1` vào thay thế (cả client lẫn server).
