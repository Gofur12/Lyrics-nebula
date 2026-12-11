# lyricszymu-source (tanpa Custom Sky & Cosmetic)
Hasil decompile `LyricsZymu-Mobile-1_3_1_21_11.jar` (mod id `lyricszymu`, Fabric, MC 1.21.11) dengan Vineflower 1.12.0,
lalu fitur **Custom Sky** dan **Cosmetic** dihapus.

Dihapus: package `app.sky`, `app.cosmetic`, `SkyThumbs`, `Cosmetics`/`CosmeticLayer`/`HelmetLayer`, `CosmeticSync`,
mixin `DeathHideMixin`/`FogRendererMixin`/`CustomCrosshairCompatMixin`, tab Sky & Cosmetics, widget SkyGrid/CosmeticGrid/CosmeticSlots,
toggle perf (sky color/weather/aurora/stars), field config terkait, shader `live_sky`, tekstur cosmetic/skythumbs, dan key bahasa yang tidak terpakai.
Tombol menu (`key.lyricszymu.menu`) sekarang membuka `LyricsZymuScreen` (sebelumnya PhoneMenu).
Gaya lirik "SKY" (lirik melayang di langit) tetap ada karena itu bagian dari renderer lirik.

Belum dicompile terhadap Minecraft; source memakai nama intermediary (class_xxxx). fabric.mod.json: lisensi ARR, author EBYmc.

## Build & dependency audit (2026-12-11)

- `build.yml` hanya memvalidasi dan mengemas ulang JAR prebuilt; workflow tersebut bukan kompilasi source.
- `main.yml` adalah jalur kompilasi source saat ini: source memakai nama Minecraft intermediary, lalu workflow menyiapkan Minecraft remapped, Fabric API/Loader, stub ModMenu, dan library audio dari JAR input.
- `NativeAudioPlayer` memakai JLayer (`javazoom.jl.decoder`) untuk MP3 dan JAAD (`net.sourceforge.jaad`) untuk AAC/MP4. Keduanya tidak boleh dihapus dari proses packaging tanpa pengganti yang setara.
- Gson dan LWJGL dipakai source melalui runtime/library Minecraft. `WinSmtcBackend` memakai JNA untuk integrasi Windows; pertahankan dependency yang disediakan oleh library Minecraft saat compile.
- `NativeAudioPlayer.playWav` memakai `javax.sound.sampled`. Ketersediaan API ini perlu diuji terpisah di Android/Zalith; audit ini belum mengubah jalur decoder atau mengklaim kompatibilitas Android.
- `build.gradle` pada root belum menjadi konfigurasi build source yang mandiri: ia memakai Mojang mappings sementara beberapa source masih memakai nama intermediary, dan tidak mendeklarasikan JLayer/JAAD secara langsung. Gunakan workflow source build sampai konfigurasi Gradle mandiri disiapkan dan diuji.

Status: dependency audio inti sudah teridentifikasi; kompilasi source dan pengujian runtime Android masih belum terverifikasi.
