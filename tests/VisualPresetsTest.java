package luma.ui;
import java.util.*;
public final class VisualPresetsTest {
 static void check(boolean x){if(!x)throw new AssertionError();}
 public static void main(String[] args){Map<String,Object> all=new HashMap<>();all.put("accentColor",123);all.put("opacity",.75f);all.put("adaptiveColor",true);all.put("launcherIntegration",3);all.put("performanceMode",true);all.put("buttonX",.3f);all.put("motionMode","bad");Map<String,Object> p=VisualPresets.snapshot(all);check(p.size()==3&&p.get("accentColor").equals(123)&&p.get("opacity").equals(.75f)&&p.get("adaptiveColor").equals(true));check(!p.containsKey("buttonX")&&!p.containsKey("performanceMode")&&!p.containsKey("launcherIntegration")&&!p.containsKey("motionMode"));check(!VisualPresets.prefix(0).equals(VisualPresets.prefix(1)));boolean thrown=false;try{VisualPresets.prefix(3);}catch(IllegalArgumentException e){thrown=true;}check(thrown);System.out.println("Visual preset isolation and slot tests passed");}
}
