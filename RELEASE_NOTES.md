## LumaUI 1.5.0 prerelease · Launcher settings integration

- **Launcher settings tab:** in **About → Launcher integration**, choose **Launcher settings tab** or **Styled launcher + tab**. Open LeviLauncher’s **Customize → LumaUI** to adjust Luma colors, motion, effects, presets, performance and button settings inside the launcher. The page follows the launcher menu’s width and height and uses its scrollable layout, including compact mode. Swipe the Customize tab strip horizontally if needed.
- **Floating button:** the L button is hidden in integrated modes. Choose **Separate Luma button** in the LumaUI settings tab to bring it back. The tab also offers **Open Luma menu** for the full interface.
- **Styled launcher:** Luma colors, opacity, adaptive field and ambient backgrounds appear behind the launcher controls. The launcher keeps its own controls and gestures. Interactive Pop/Trail/Magnet and Luma’s exact transitions and press effects remain in the full Luma menu; launcher backgrounds are ambient.
- **Version compatibility:** `minecraft_versions` remains empty. This removes the Minecraft version restriction but does not guarantee compatibility with every launcher; integration relies on LeviLauncher internals. Launcher 1.7.7 installed-mod handling is included, and unsupported integration falls back to Separate.
- **Visual presets and performance mode:** save three looks; reduce redraws and adaptive sampling when desired.

This revised prerelease keeps the version number at **1.5.0**.
