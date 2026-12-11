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

## Nebula Client integration readiness audit (2026-12-11)

This repository remains the source package; no music feature behavior or UI was changed by this audit.

### Confirmed integration boundaries

- The source Fabric metadata declares a separate mod ID (`lyricszymu`), its own client entrypoint, a ModMenu entrypoint, and `lyricszymu.mixins.json`. These must not be copied as a second mod manifest into Nebula Client, whose existing mod ID and client entrypoint are `nebulaclient` / `dev.nebula.client.NebulaClient`.
- The source client initializer currently owns several registrations: config load, keybind registration, `Core.init()`, two HUD element registrations, a client tick callback, a world-render callback, and media start/stop lifecycle callbacks. During integration, these responsibilities must be moved behind one Nebula-owned initialization call; do not register them twice.
- The `lyricszymu` resource namespace is used by `LyricsZymu.id(...)` and the source mixin config. Preserve resource paths/namespaces during the port unless every reference is deliberately migrated together.
- The source mixin list contains client UI/input/render hooks. Each mixin must be checked against Nebula's existing mixins and Minecraft 1.21.11 mappings before being added; avoid duplicate injections or overwriting Nebula behavior.
- Keep required audio libraries and native/runtime dependencies used by the retained music player. In particular, JLayer and JAAD are referenced by `NativeAudioPlayer`; LWJGL/OpenAL/STB and Gson are also part of the runtime dependency surface. Do not remove these as cleanup.
- The host Nebula client already has its own client initializer and tick/lifecycle registrations. Music integration should be a single subsystem initialization, not another Fabric mod entrypoint.

### Integration guardrails

1. Preserve Lyrics, Style Lyrics, YouTube Music, Spotify, Music Player, Musik Lokal, Queue, and Playlist.
2. Do not alter the behavior or UI of completed features as part of integration preparation.
3. Do not merge the source `fabric.mod.json` over Nebula's manifest.
4. Do not register a second copy of keybind, tick, render, HUD, or lifecycle callbacks.
5. Keep the integration on `Gofur12/nebula` branch `combat-migration-next`; do not merge to the default branch without explicit instruction.

### Verification still required

- Resolve package/mapping compatibility and compile against Nebula's exact Fabric/Minecraft setup.
- Reconcile source mixins with Nebula's existing mixin config.
- Reconcile resource identifiers and config storage paths.
- Package JLayer/JAAD and confirm Android/Zalith-compatible audio runtime behavior.
- Run Java 21 source build and test MC 1.21.11, Android/Zalith, and Mobile GLUES.

This audit is documentation only. It does not claim that integration or compilation has been completed.
