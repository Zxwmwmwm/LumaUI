package luma.ui;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
/** Adds a real peer tab and page to the 1.7.7 Customize view without changing launcher listeners. */
final class LauncherSettingsTab {
 interface Factory { View create(LinearLayout page); }
 private final Activity activity;private final View root;private final int settingsId;private final LinearLayout host,strip,page;private final TextView tab;private final View[] nativePages;private View priorPage;private TextView priorTab;private Drawable priorTabBackground;private boolean selected;
 LauncherSettingsTab(Activity activity,View root,Factory factory){this.activity=activity;this.root=root;settingsId=activity.getResources().getIdentifier("menu_settings_content","id",activity.getPackageName());View found=settingsId==0?null:root.findViewById(settingsId);if(!(found instanceof LinearLayout))throw new IllegalStateException("Settings host missing");host=(LinearLayout)found;
   if(host.getChildCount()<2||!(host.getChildAt(0) instanceof HorizontalScrollView))throw new IllegalStateException("Settings tabs unavailable");HorizontalScrollView scroll=(HorizontalScrollView)host.getChildAt(0);if(scroll.getChildCount()!=1||!(scroll.getChildAt(0) instanceof LinearLayout))throw new IllegalStateException("Settings strip unavailable");strip=(LinearLayout)scroll.getChildAt(0);
   nativePages=new View[host.getChildCount()-1];for(int i=0;i<nativePages.length;i++)nativePages[i]=host.getChildAt(i+1);
   tab=new TextView(host.getContext());tab.setText("LumaUI");tab.setTextSize(11);tab.setTextColor(0xffc4b9d6);tab.setGravity(Gravity.CENTER);tab.setPadding(dp(12),0,dp(12),0);tab.setContentDescription("LumaUI settings tab");strip.addView(tab,new LinearLayout.LayoutParams(-2,dp(36)));
   page=new LinearLayout(host.getContext());page.setOrientation(LinearLayout.VERTICAL);page.setVisibility(View.GONE);host.addView(page,new LinearLayout.LayoutParams(-1,-2));
   try{factory.create(page);}catch(Throwable t){remove();throw t;}
   tab.setOnClickListener(v->select());
 }
 private int dp(int n){return Math.round(n*activity.getResources().getDisplayMetrics().density);}
 boolean attached(){return root.findViewById(settingsId)==host&&tab.getParent()==strip&&page.getParent()==host;}
 void select(){if(!attached())return;for(View nativePage:nativePages)if(nativePage.getVisibility()==View.VISIBLE)priorPage=nativePage;for(int i=0;i<strip.getChildCount();i++){View v=strip.getChildAt(i);if(v!=tab&&v instanceof TextView&&v.isSelected()){priorTab=(TextView)v;priorTabBackground=v.getBackground();v.setBackgroundColor(Color.TRANSPARENT);v.setSelected(false);}}
   for(View v:nativePages)v.setVisibility(View.GONE);selected=true;page.setVisibility(View.VISIBLE);tab.setSelected(true);tab.setTextColor(Color.WHITE);GradientDrawable bg=new GradientDrawable();bg.setColor(0xff554171);bg.setCornerRadius(dp(6));tab.setBackground(bg);if(host.getParent() instanceof ScrollView)((ScrollView)host.getParent()).scrollTo(0,0);
 }
 void sync(){if(!selected)return;for(View v:nativePages)if(v.getVisibility()==View.VISIBLE){selected=false;page.setVisibility(View.GONE);tab.setSelected(false);tab.setTextColor(0xffc4b9d6);tab.setBackgroundColor(Color.TRANSPARENT);priorPage=null;priorTab=null;priorTabBackground=null;break;}}
 void remove(){if(selected){boolean nativeVisible=false;for(View v:nativePages)nativeVisible|=v.getVisibility()==View.VISIBLE;if(!nativeVisible&&priorPage!=null)priorPage.setVisibility(View.VISIBLE);if(!nativeVisible&&priorTab!=null){priorTab.setSelected(true);priorTab.setBackground(priorTabBackground);}}
   if(tab.getParent() instanceof ViewGroup)((ViewGroup)tab.getParent()).removeView(tab);if(page.getParent() instanceof ViewGroup)((ViewGroup)page.getParent()).removeView(page);selected=false;}
}
