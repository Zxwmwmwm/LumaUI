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
 interface Host {void openLuma();boolean lumaVisible();void unavailable(String message);}
 final Activity activity;final Host host;int mode;Object manager,menu;View tree,surface,sidebar;Drawable oldSurface,oldSidebar;TextView shortcut;boolean waiting;long deadline;int accent,panel;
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
   if(tree!=v){resetViews();tree=v;menu=found;installShortcut();if(mode==STYLED)style();}
  }catch(Throwable ignored){resetViews();host.unavailable("Launcher integration unavailable; separate Luma button remains usable");mode=SEPARATE;}}
 void installShortcut(){View nav=named(tree,"nav_modules");if(nav==null||!(nav.getParent() instanceof LinearLayout))throw new IllegalStateException("Navigation unavailable");LinearLayout row=(LinearLayout)nav.getParent();
   shortcut=new TextView(activity);shortcut.setText("✦  LumaUI");shortcut.setTextColor(Color.WHITE);shortcut.setTextSize(12);shortcut.setGravity(Gravity.CENTER_VERTICAL);shortcut.setPadding(dp(8),0,dp(4),0);shortcut.setSingleLine(true);shortcut.setContentDescription("Open LumaUI");
   GradientDrawable bg=new GradientDrawable();bg.setColor((accent&0xffffff)|0x77000000);bg.setCornerRadius(dp(8));shortcut.setBackground(bg);row.addView(shortcut,new LinearLayout.LayoutParams(-1,dp(40)));
   shortcut.setOnClickListener(v->{try{if(manager==null)return;waiting=true;deadline=android.os.SystemClock.uptimeMillis()+5000;manager.getClass().getMethod("hideModMenu").invoke(manager);}catch(Exception e){waiting=false;mode=SEPARATE;resetViews();host.unavailable("Could not open Luma from launcher menu; using Separate mode");}});
 }
 void style(){surface=named(tree,"mod_menu_surface");sidebar=named(tree,"mod_menu_sidebar");if(surface!=null){oldSurface=surface.getBackground();GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{mix(panel,accent,.20f),panel,mix(panel,Color.BLACK,.25f)});d.setCornerRadius(dp(14));surface.setBackground(d);surface.setScaleX(.97f);surface.setScaleY(.97f);surface.animate().scaleX(1f).scaleY(1f).setDuration(220).start();}if(sidebar!=null){oldSidebar=sidebar.getBackground();sidebar.setBackgroundColor(mix(panel,accent,.12f));}}
 private static int mix(int a,int b,float f){return Color.rgb(Math.round(Color.red(a)*(1-f)+Color.red(b)*f),Math.round(Color.green(a)*(1-f)+Color.green(b)*f),Math.round(Color.blue(a)*(1-f)+Color.blue(b)*f));}
 int dp(int n){return Math.round(n*activity.getResources().getDisplayMetrics().density);}
 void resetViews(){if(shortcut!=null&&shortcut.getParent() instanceof ViewGroup)((ViewGroup)shortcut.getParent()).removeView(shortcut);if(surface!=null){surface.animate().cancel();surface.setScaleX(1f);surface.setScaleY(1f);surface.setBackground(oldSurface);}if(sidebar!=null)sidebar.setBackground(oldSidebar);tree=surface=sidebar=null;oldSurface=oldSidebar=null;shortcut=null;menu=null;}
 void reset(){resetViews();waiting=false;manager=null;}
}
