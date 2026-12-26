package luma.ui;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
/** Non-intercepting animated decoration measured to the launcher surface. */
final class LauncherEffectsView extends View {
 private final SharedPreferences prefs;private final LavaField lava=new LavaField();private final PlayField[] fields={new PlayField(),new PlayField(),new PlayField()};private final int[] pixels=new int[112*64];private final Paint paint=new Paint(3);private Bitmap bitmap,adaptiveBitmap;private long last,rendered;private float time;private final Activity activity;private AdaptiveSampler sampler;private final AdaptiveGrid adaptiveGrid=new AdaptiveGrid();private boolean adaptiveValid;
 LauncherEffectsView(Activity a,SharedPreferences prefs){super(a);this.activity=a;this.prefs=prefs;setClickable(false);setFocusable(false);setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);}
 void update(){invalidate();}
 protected void onDetachedFromWindow(){if(sampler!=null)sampler.stop();super.onDetachedFromWindow();}
 private void updateAdaptive(int width,int height){if(!prefs.getBoolean("adaptiveColor",false)){if(sampler!=null)sampler.stop();adaptiveValid=false;return;}
   if(sampler==null)sampler=new AdaptiveSampler(activity,this,new AdaptiveSampler.Result(){public void colors(int[] data){if(!adaptiveValid)adaptiveGrid.reset(prefs.getInt("panelColor",0xff12141f));adaptiveGrid.accept(data);adaptiveValid=true;invalidate();}public void unavailable(){adaptiveValid=false;invalidate();}});
   sampler.setInterval(prefs.getBoolean("performanceMode",false)?4000:1000);sampler.bounds(0,0,width,height);sampler.start();
 }
 protected void onDraw(Canvas c){super.onDraw(c);int width=getWidth(),height=getHeight();if(width<=0||height<=0)return;long now=android.os.SystemClock.uptimeMillis();float dt=last==0?.016f:Math.min(.05f,Math.max(0,(now-last)/1000f));last=now;float speed=prefs.getFloat("motion",.5f);time+=dt*(.35f+speed*1.3f);int mode=Math.max(0,Math.min(5,prefs.getInt("motionMode",1))),color=prefs.getInt("effectColor",0xff9280ff);boolean eco=prefs.getBoolean("performanceMode",false);updateAdaptive(width,height);boolean gridActive=false;if(adaptiveValid){gridActive=adaptiveGrid.advance(dt);if(gridActive||adaptiveBitmap==null)try{adaptiveBitmap=Bitmap.createBitmap(adaptiveGrid.pixels(),AdaptiveGrid.WIDTH,AdaptiveGrid.HEIGHT,Bitmap.Config.ARGB_8888);}catch(OutOfMemoryError ignored){}if(adaptiveBitmap!=null){paint.setColor(Color.WHITE);paint.setFilterBitmap(true);paint.setAlpha(180);c.drawBitmap(adaptiveBitmap,null,new RectF(0,0,width,height),paint);paint.setAlpha(255);}}float density=getResources().getDisplayMetrics().density;
  if(mode==1){lava.step(dt*(.5f+speed),width/(float)height);if(bitmap==null||now-rendered>=(eco?200:60)){lava.render(pixels,112,64,color);try{bitmap=Bitmap.createBitmap(pixels,112,64,Bitmap.Config.ARGB_8888);rendered=now;}catch(OutOfMemoryError ignored){}}if(bitmap!=null){paint.setColor(Color.WHITE);paint.setFilterBitmap(true);c.drawBitmap(bitmap,null,new RectF(0,0,width,height),paint);}}
  else if(mode==2){for(int i=0;i<48;i++){float sx=((i*79)%997)/997f*width,sy=((i*131)%991)/991f*height;float pulse=.5f+.5f*(float)Math.sin(time*1.5+i*2.1);paint.setColor((color&0xffffff)|((int)(30+60*pulse)<<24));c.drawCircle(sx,sy,(i%5==0?1.6f:.8f)*density,paint);}}
  else if(mode>=3){PlayField f=fields[mode-3];f.step(dt,mode);if(mode==4){float px=.5f+.36f*(float)Math.cos(time*.45f),py=.5f+.30f*(float)Math.sin(time*.63f);f.pointer(px,py,true,mode,width/(float)height);for(int i=0;i<PlayField.TRAIL_COUNT;i++){float life=Math.max(0,1-f.age[i]/1.5f);paint.setColor((color&0xffffff)|((int)(100*life)<<24));c.drawCircle(f.tx[i]*width,f.ty[i]*height,2.5f*density,paint);}}else{for(int i=0;i<PlayField.COUNT;i++){paint.setColor((color&0xffffff)|0x66000000);c.drawCircle(f.x[i]*width,f.y[i]*height,(mode==3?4:2)*density,paint);}}}
  if(mode!=0||gridActive)postInvalidateDelayed(eco?67:33);else last=0;
 }
}
