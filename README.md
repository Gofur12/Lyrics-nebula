# lyricszymu-source (tanpa Custom Sky & Cosmetic)
Hasil decompile `LyricsZymu-Mobile-1_3_1_21_11.jar` (mod id `lyricszymu`, Fabric, MC 1.21.11) dengan Vineflower 1.12.0,
lalu fitur **Custom Sky** dan **Cosmetic** dihapus.

Dihapus: package `app.sky`, `app.cosmetic`, `SkyThumbs`, `Cosmetics`/`CosmeticLayer`/`HelmetLayer`, `CosmeticSync`,
mixin `DeathHideMixin`/`FogRendererMixin`/`CustomCrosshairCompatMixin`, tab Sky & Cosmetics, widget SkyGrid/CosmeticGrid/CosmeticSlots,
toggle perf (sky color/weather/aurora/stars), field config terkait, shader `live_sky`, tekstur cosmetic/skythumbs, dan key bahasa yang tidak terpakai.
Tombol menu (`key.lyricszymu.menu`) sekarang membuka `LyricsZymuScreen` (sebelumnya PhoneMenu).
Gaya lirik "SKY" (lirik melayang di langit) tetap ada karena itu bagian dari renderer lirik.

Belum dicompile terhadap Minecraft; source memakai nama intermediary (class_xxxx). fabric.mod.json: lisensi ARR, author EBYmc.
