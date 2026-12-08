# CONTRACT — Character Manager v0.7

## 1. Model (milik: louren kristin br brahmana)
Package: com.unpri.charactermanager.model

| Class | Anggota yang dipakai Controller |
|-----------------|-----------------------------------------------------|
| Character | `new Character(name, type, level)` -> `IllegalArgumentException` jika nama kosong / type null / level di luar 1-99 / MAGE > 60; `getName()`, `getType()`, `getLevel()`, `getHitPoints()`, `getAttackPower()` |
| CharacterManager | `addCharacter(Character)`, `getAllCharacters()`, `getTotalCharacters()`, `isNameTaken(String)`, `getAverageLevel()` |
| CharacterType | `values()` (`WARRIOR`, `MAGE`, `ARCHER`, `HEALER`) |

## 2. View / FXML (milik: Shintya wulandari togatorop)
Berkas: src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml
fx:controller = com.unpri.charactermanager.view.CharacterController

| fx:id | Tipe node | Fungsi |
|---------------|------------|---------------------------------------|
| countLabel | Label | Menampilkan jumlah total karakter (`N karakter`) |
| nameField | TextField | Input nama (`onAction = #handleSave`) |
| typeCombo | ComboBox | Pilihan `CharacterType` |
| levelSpinner | Spinner | Input level (1–99) |
| messageLabel | Label | Pesan validasi error / sukses |
| mageOnlyCheck | CheckBox | Filter tampilkan hanya MAGE (`onAction = #handleFilter`) |
| cardsBox | VBox | Wadah daftar kartu karakter di dalam `ScrollPane` |
| statusLabel | Label | Ringkasan total karakter dan status di footer kiri |
| avgLevelLabel | Label | Rata-rata level seluruh karakter di footer kanan |

*(Komponen aksi tanpa `fx:id`: Button "Simpan" dengan `onAction = #handleSave`, Button "Reset" dengan `onAction = #handleReset`)*

## 3. Controller (milik: Louren kristin br brahmana)
Class: com.unpri.charactermanager.view.CharacterController

| Method | Keterangan |
|----------------------------------|-------------------------------------------------|
| initialize() | Isi `typeCombo`, atur `levelSpinner` (1–99), bersihkan pesan |
| setManager(CharacterManager) | Dipanggil oleh `CharacterManagerApp`, simpan Model & panggil `refreshList()` |
| handleSave() | Baca & validasi input, simpan ke Model, reset form, perbarui daftar |
| handleReset() | Kosongkan form input & hapus pesan/border error tanpa menyimpan data |
| handleFilter() | Memuat ulang daftar kartu sesuai status checkbox `mageOnlyCheck` |