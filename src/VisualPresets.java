package luma.ui;
import java.util.LinkedHashMap;
import java.util.Map;
/** Copies only visual settings; never includes launcher state, layout or positions. */
final class VisualPresets {
 static final String[] KEYS={"accentColor","panelColor","effectColor","opacity","motion","motionMode","transitionStyle","depthMode","touchRipple","smoothBackground","glowFollow","adaptiveColor","glowStrength","buttonReturn","buttonSize","buttonIcon","pressStyle"};
 static Map<String,Object> snapshot(Map<String,?> all){Map<String,Object> out=new LinkedHashMap<>();for(String key:KEYS){Object v=all.get(key);if(v instanceof Integer||v instanceof Float||v instanceof Boolean)out.put(key,v);}return out;}
 static String prefix(int slot){if(slot<0||slot>=3)throw new IllegalArgumentException("slot");return "visualPreset."+slot+".";}
}
