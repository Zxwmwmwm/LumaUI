package luma.ui;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.reflect.Field;
/** Optional best-effort integration, preserving the launcher's listeners and controls. */
final class LauncherMenuIntegration {
 static final int SEPARATE=0,SHORTCUT=1,STYLED=2,REPLACE=3;
 interface Host {void openLuma();boolean lumaVisible();void unavailable(String message);void createSettings(android.widget.LinearLayout page);}
 final Activity activity;final Host host;int mode;Object manager,menu;View tree,surface,sidebar;Drawable oldSurface,oldSidebar;TextView shortcut;LauncherSettingsTab settingsTab;LauncherEffectsView effects;boolean waiting;long deadline;int accent,panel;
 LauncherMenuIntegration(Activity a,Host h,int mode,int accent,int panel){activity=a;host=h;configure(mode,accent,panel);}
 void configure(int mode,int accent,int panel){reset();this.mode=Math.max(0,Math.min(3,mode));this.accent=accent;this.panel=panel;}
 private Object field(Object obj,String name)throws Exception{Field f=obj.getClass().getDeclaredField(name);f.setAccessible(true);return f.get(obj);}
 private boolean showing(Object m)throws Exception{return Boolean.TRUE.equals(m.getClass().getMethod("isModMenuShowing").invoke(m));}
 private View named(View root,String name){int id=activity.getResources().getIdentifier(name,"id",activity.getPackageName());return id==0?null:root.findViewById(id);}
 void tick(Object m){if(mode==SEPARATE||m==null)return;try{
   manager=m;boolean visible=showing(m);
   if(waiting){if(!visible){waiting=false;host.openLuma();}else if(android.os.SystemClock.uptimeMillis()>deadline){waiting=false;mode=SEPARATE;host.unavailable("Launcher menu could not close; using Separate mode");}return;}
   if(!visible){if(tree!=null)resetViews();return;}
   Object found=field(m,"modMenuOverlay");if(found==null)return;Object view=field(found,"overlayView");if(!(view instanceof View))return;View v=(View)view;
   if(mode==REPLACE){if(host.lumaVisible())return;menu=found;waiting=true;deadline=android.os.SystemClock.uptimeMillis()+5000;m.getClass().getMethod("hideModMenu").invoke(m);return;}
   if(tree!=v||settingsTab==null||!settingsTab.attached()){resetViews();tree=v;menu=found;settingsTab=new LauncherSettingsTab(activity,tree,page->{host.createSettings(page);return page;});if(mode==STYLED)style();}else settingsTab.sync();
  }catch(Throwable ignored){resetViews();host.unavailable("Launcher integration unavailable; separate Luma button remains usable");mode=SEPARATE;}}
 void openLumaFromTab(){try{if(manager==null||!showing(manager))return;waiting=true;deadline=android.os.SystemClock.uptimeMillis()+5000;manager.getClass().getMethod("hideModMenu").invoke(manager);}catch(Throwable e){waiting=false;mode=SEPARATE;resetViews();host.unavailable("Could not open Luma; using Separate mode");}}
 void style(){surface=named(tree,"mod_menu_surface");sidebar=named(tree,"mod_menu_sidebar");if(surface!=null){oldSurface=surface.getBackground();int alpha=Math.round(255*Math.max(.1f,Math.min(1f,activity.getSharedPreferences("lumaui_settings",0).getFloat("opacity",.92f))));GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{(mix(panel,accent,.20f)&0xffffff)|(alpha<<24),(panel&0xffffff)|(alpha<<24),(mix(panel,Color.BLACK,.25f)&0xffffff)|(alpha<<24)});d.setCornerRadius(dp(14));surface.setBackground(d);if(surface instanceof ViewGroup){effects=new LauncherEffectsView(activity,activity.getSharedPreferences("lumaui_settings",0));((ViewGroup)surface).addView(effects,0,new ViewGroup.LayoutParams(-1,-1));}surface.setScaleX(.97f);surface.setScaleY(.97f);surface.animate().scaleX(1f).scaleY(1f).setDuration(220).start();}if(sidebar!=null){oldSidebar=sidebar.getBackground();sidebar.setBackgroundColor(mix(panel,accent,.12f));}}
 private static int mix(int a,int b,float f){return Color.rgb(Math.round(Color.red(a)*(1-f)+Color.red(b)*f),Math.round(Color.green(a)*(1-f)+Color.green(b)*f),Math.round(Color.blue(a)*(1-f)+Color.blue(b)*f));}
 int dp(int n){return Math.round(n*activity.getResources().getDisplayMetrics().density);}
 void resetViews(){if(settingsTab!=null){settingsTab.remove();settingsTab=null;}if(effects!=null&&effects.getParent() instanceof ViewGroup)((ViewGroup)effects.getParent()).removeView(effects);effects=null;if(surface!=null){surface.animate().cancel();surface.setScaleX(1f);surface.setScaleY(1f);surface.setBackground(oldSurface);}if(sidebar!=null)sidebar.setBackground(oldSidebar);tree=surface=sidebar=null;oldSurface=oldSidebar=null;shortcut=null;menu=null;}
 void refreshStyle(int accent,int panel){this.accent=accent;this.panel=panel;if(mode==STYLED&&surface!=null){int alpha=Math.round(255*Math.max(.1f,Math.min(1f,activity.getSharedPreferences("lumaui_settings",0).getFloat("opacity",.92f))));GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{(mix(panel,accent,.20f)&0xffffff)|(alpha<<24),(panel&0xffffff)|(alpha<<24),(mix(panel,Color.BLACK,.25f)&0xffffff)|(alpha<<24)});d.setCornerRadius(dp(14));surface.setBackground(d);if(sidebar!=null)sidebar.setBackgroundColor(mix(panel,accent,.12f));if(effects!=null)effects.update();}}
 void reset(){resetViews();waiting=false;manager=null;}
}
