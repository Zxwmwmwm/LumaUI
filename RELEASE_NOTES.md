## LumaUI 1.5.0 prerelease · Launcher integration & presets

- **Minecraft compatibility:** the package has an empty Minecraft version list rather than limiting installation to 1.26.62; 26.70 is the current target. An unrestricted list does not guarantee compatibility with all Minecraft or launcher versions.
- **Launcher menu integration:** choose **About → Launcher integration**. Keep Luma separate, add a navigation shortcut, style the launcher menu with Luma colors and a subtle entrance plus a shortcut, or open Luma in place of the launcher menu. Choose **Separate** to switch back. The launcher’s own controls and listeners remain its own; unsupported menu structures fall back to the separate Luma button.
- **LeviLauncher 1.7.7 bridge:** supports the launcher’s newer installed-mod manifest-rename API while retaining the older saved-config path. Installed-mod switches apply on the next launch.
- **Visual presets:** save and load three combinations of visual settings under **Appearance → Visual presets**. Existing presets ask before being overwritten.
- **Performance mode:** enable under **Effects** to reduce redraws, Lava Lamp renders and adaptive-color sampling without discarding your chosen visuals.

This is a prerelease for feedback. Launcher integration depends on internal launcher APIs; adaptive colors depend on a usable game SurfaceView and fall back to manual colors when unavailable.
