# Changelog

## 1.5.0 — Launcher integration, visual presets and performance

### Added
- Integrated a **LumaUI** tab into LeviLauncher’s **Customize** settings. It contains Luma appearance, motion, effects, preset, performance and button controls, and follows the launcher’s resizable and compact layouts.
- Added launcher integration modes: Separate, Launcher settings tab, Styled launcher + tab, and Replace launcher menu. Integrated modes hide the floating L button; choosing Separate restores it. The tab also offers **Open Luma menu**.
- Added launcher styling with Luma colors, opacity, adaptive coloring and ambient backgrounds.
- Added three saveable visual presets and a performance mode that reduces redraw and adaptive-sampling frequency.

### Compatibility and fixes
- Cleared the Minecraft version restriction in the manifest. An empty list permits installation on all Minecraft versions but does not guarantee compatibility with every game or launcher version.
- Updated the installed-mod bridge for LeviLauncher 1.7.7’s manifest-rename API while retaining the legacy saved-config path. Installed-mod changes apply on the next launch.
- Launcher integration falls back to Separate mode if the required launcher menu APIs or views are unavailable.

### Notes
- Interactive Pop, Trail and Magnet effects and Luma’s exact transitions and button-press effects remain available in the full Luma menu; effects behind the launcher menu are ambient.
- Adaptive coloring requires an accessible game surface and falls back to the manual palette when unavailable.

## Earlier releases

See [GitHub releases](https://github.com/Zxwmwmwm/LumaUI/releases) for earlier release notes.
