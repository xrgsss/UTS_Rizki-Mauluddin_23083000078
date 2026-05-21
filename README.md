# RasaNusantara

RasaNusantara adalah aplikasi Android Kotlin berbasis Jetpack Compose untuk tugas UTS bertema **Navigasi & SharedPreferences: Profil Menu Restoran**. Aplikasi ini menampilkan profil restoran, daftar menu hardcode, detail menu, rating lokal, edit profil, dark/light mode, dan bottom navigation.

## Fitur Utama

- Single Activity dengan Jetpack Compose dan Material 3.
- Navigation Compose menggunakan `NavHost` dan `NavController`.
- SharedPreferences untuk menyimpan profil restoran dan pilihan tema.
- Lima layar utama: Home, Menu, Detail Menu, Profile, dan Edit Profile.
- Bottom Navigation Bar untuk Home, Menu, dan Profile.
- Rating bintang interaktif 1 sampai 5 pada Detail Menu.
- Validasi sederhana agar nama restoran tidak kosong.
- Desain hangat dengan card rounded, spacing nyaman, dan tampilan modern.

## Teknologi

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- SharedPreferences
- Gradle Kotlin DSL

## Cara Menjalankan

1. Buka folder project ini di Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Pastikan Android SDK untuk `compileSdk 35` tersedia.
4. Jalankan aplikasi pada emulator atau perangkat Android.

## Struktur File Penting

- `app/src/main/java/com/example/rasanusantara/MainActivity.kt`
- `app/src/main/java/com/example/rasanusantara/model/MenuItem.kt`
- `app/src/main/java/com/example/rasanusantara/data/MenuData.kt`
- `app/src/main/java/com/example/rasanusantara/data/RestaurantPreferences.kt`
- `app/src/main/java/com/example/rasanusantara/navigation/AppNavGraph.kt`
- `app/src/main/java/com/example/rasanusantara/ui/screens/HomeScreen.kt`
- `app/src/main/java/com/example/rasanusantara/ui/screens/MenuScreen.kt`
- `app/src/main/java/com/example/rasanusantara/ui/screens/DetailMenuScreen.kt`
- `app/src/main/java/com/example/rasanusantara/ui/screens/ProfileScreen.kt`
- `app/src/main/java/com/example/rasanusantara/ui/screens/EditProfileScreen.kt`
- `app/src/main/java/com/example/rasanusantara/ui/theme/Theme.kt`
- `app/src/main/java/com/example/rasanusantara/ui/components/BottomBar.kt`

## Screenshot

### HomeScreen

![HomeScreen](screenshots/home.png)

### MenuScreen

![MenuScreen](screenshots/menu.png)

### DetailMenuScreen

![DetailMenuScreen](screenshots/detail.png)

### ProfileScreen

![ProfileScreen](screenshots/profile.png)

### EditProfileScreen

![EditProfileScreen](screenshots/edit-profile.png)

### Dark Mode

![Dark Mode](screenshots/darkmode.png)
