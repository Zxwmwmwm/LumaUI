#!/usr/bin/env python3
"""Static guards for rendering and gesture lifecycle; not a substitute for Android UI testing."""
from pathlib import Path
s=Path('src/LumaUI.java').read_text()
sheet=Path('src/SettingsSheet.java').read_text()
assert 'if(!snapshotValid){Canvas snapshot=new Canvas(warpBitmap)' in s
assert 'snapshotValid=true;warpBitmap.prepareToDraw()' in s
assert 'warpBitmap.recycle()' not in s
assert 'if(act==MotionEvent.ACTION_UP&&!dragged&&!modBusy)activateModAt' in s
assert 'if(act==MotionEvent.ACTION_UP&&dragged&&modLayout==0' in s
assert 'ModBridge.renderSettings' in sheet and 'ModBridge.stopSettings(container)' in sheet
assert 'dispatchTouchEvent(MotionEvent event)' in sheet and 'super.dispatchTouchEvent(event)' in sheet
assert 'setClickable(false)' in sheet and 'animate&&!dialog.gestureActive' in sheet
assert 'ValueAnimator.areAnimatorsEnabled()' in sheet and 'closeAnimated(true)' in sheet
assert 'modLayout",selected' in s and 'saveModOffset()' in s and 'loadModOffset()' in s
assert 'if(filtering())return;modPages.set' in s and 'if(!filtering()&&modLayout!=0)' in s
assert 'ModSearch.filter(allModRows' in s and 'ModBridge.syncModules(getContext(),allModRows)' in s
assert '"Off","Lava Lamp","Space","Pop","Trail","Magnet"' in s and 'playField.pointer(' in s
assert 'playField.pressed=false' in s and 'drawPlayField(c,effect,mode,fade)' in s
assert 'finishBubbleEffect();recycleWarp();scatterSeed=' in s and 'hudEditor.close(false)' in s
assert 'revealBubble(buttonReturn,target[4])' in s and 'setVisibility(View.INVISIBLE)' in s
assert '"Off","Portal","Pulse","Orbit"' in s and 'putInt("buttonReturn",buttonReturn)' in s
assert 'backgroundBlend.select(selected)' in s and 'backgroundBlend.step(dt,target[4])' in s
assert 'addOnPreDrawListener(styler)' in sheet and 'categories.get(view)!=view.getBackground()' in sheet
assert 'animateCategoryContent(list,duration)' in sheet and 'super.dispatchTouchEvent(event)' in sheet
assert 'setTrackActiveTintList' in sheet and 'blend(panel,accent' in sheet
assert 'putBoolean("glowFollow",glowFollow)' in s and 'if(glowFollow&&(act==' in s
assert 'playField.pointer((px-body)' in s and 'lava.render' in s
assert 'if(!shown)return false;' in s and 'snapshotMix(open)' in s
assert 'PixelCopy.request(surface' in Path('src/AdaptiveSampler.java').read_text()
assert 'putBoolean("adaptiveColor",adaptiveColor)' in s and 'sampler.stop()' in s
assert 'HudEditor.start(' in s and '"Mods","Appearance","Motion","Effects","HUD Editor"' in s
assert '"Fade","Portal","Elastic","Scatter"' in s
assert 'transitionStyle==2&&!shown&&open<1f' in s
assert 'adaptiveGrid.accept(pixels)' in s and 'adaptiveBitmap,null,new RectF(x,y,x+w,y+h)' in s
assert 'pressTransform(c,left,top,right,bottom)' in s and 'putInt("pressStyle",pressStyle)' in s
assert 'scatterProgress=transitionStyle==3?0:1' in s and 'TransitionMath.visibleCharacters' in s
hud=Path('src/HudEditor.java').read_text()
assert 'TYPE_APPLICATION_PANEL' in hud and 'FLAG_NOT_TOUCH_MODAL' in hud and 'window.addView(tools,windowParams)' in hud
assert 'window.removeViewImmediate(tools)' in hud
assert 'GUI ONLY  •  v1.5.0' in s
assert 'LauncherMenuIntegration' in s and 'showIntegration()' in s and 'showPresets()' in s
assert 'performanceMode?4000:1000' in s and 'performanceMode?200:smoothBackground?50:90' in s
assert 'BubblePolicy.show(mode,panel!=null&&panel.shown)' in s
assert 'if(integration!=null&&integration.mode!=LauncherMenuIntegration.SEPARATE)' in s
launcher_tab=Path('src/LauncherSettingsTab.java').read_text()
assert 'menu_settings_content' in launcher_tab and 'root.findViewById(settingsId)==host' in launcher_tab
assert 'host.addView(page,new LinearLayout.LayoutParams(-1,-2))' in launcher_tab
launcher_settings=Path('src/LauncherLumaSettings.java').read_text()
for feature in ['accentColor','panelColor','effectColor','adaptiveColor','motionMode','transitionStyle','depthMode','motion','touchRipple','glowFollow','glowStrength','smoothBackground','performanceMode','pressStyle','buttonReturn','buttonSize','buttonIcon']:
    assert '"'+feature+'"' in launcher_settings
assert 'Open Luma menu' in launcher_settings and 'Separate Luma button' in launcher_settings
import json
assert json.loads(Path('manifest.json').read_text())['minecraft_versions']==[]
print('UI snapshot, search, background and gesture lifecycle guards passed')
