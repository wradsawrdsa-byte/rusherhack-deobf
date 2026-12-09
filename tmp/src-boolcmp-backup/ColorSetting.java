/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public class ColorSetting
extends Setting<Color> {
    private ColorSetting$RainbowMode field225;
    private boolean field467;
    private int string121;
    private boolean method41;
    private boolean field342;
    private boolean string57;
    private boolean field300;
    private static String field131;
    private static final long b;
    private static final String[] c;
    private static final String[] h;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    public float getSaturation() {
        long l = b ^ 0x7DB38AE9FE6L;
        return (float)ColorSetting.c("\u00e0", (int)this.getRed(), (int)this.getGreen(), (int)this.getBlue(), null, (long)1006800694270050664L, (long)l)[4 ^ 5];
    }

    public float getBrightness() {
        long l = b ^ 0x5EA526A765F3L;
        return (float)ColorSetting.c("\u00e0", (int)this.getRed(), (int)this.getGreen(), (int)this.getBlue(), null, (long)-581660773569479811L, (long)l)[2];
    }

    public int getValueRGB() {
        long l = b ^ 0x63E6946D8558L;
        return ((Color)this.getValue()).getRGB();
    }

    public void setRainbowOffset(int n) {
        long l = b ^ 0x4CCD595B4383L;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.string121 = n2;
    }

    public float getHue() {
        long l = b ^ 0x36294F26E187L;
        return (float)ColorSetting.c("\u00e0", (int)this.getRed(), (int)this.getGreen(), (int)this.getBlue(), null, (long)8329950772009451273L, (long)l)[5 >> 3];
    }

    public ColorSetting setRainbowAllowed(boolean bl) {
        long l = b ^ 0x2AF2F0B29019L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.method41 = bl2;
        return colorSetting;
    }

    public int getAlpha() {
        int n;
        block5: {
            block6: {
                long l = b ^ 0x3C0EF9E1D07CL;
                String string = ColorSetting.invoke66();
                try {
                    try {
                        n = this.isAlphaAllowed();
                        if (string == null) break block5;
                        if (n != 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting.c(class_1512);
                    }
                    return ((Color)super.getValue()).getAlpha();
                }
                catch (class_151 class_1513) {
                    throw ColorSetting.c(class_1513);
                }
            }
            n = (int)j;
        }
        return n;
    }

    public void setRed(int n) {
        long l = b ^ 0x762FF08A30E5L;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.setValue(new Color(n2, ((Color)super.getValue()).getGreen(), ((Color)super.getValue()).getBlue(), colorSetting.getAlpha()));
    }

    public int getRed() {
        long l = b ^ 0x6956B46B3F1BL;
        return ((Color)this.getValue()).getRed();
    }

    public boolean isThemeSyncAllowed() {
        long l = b ^ 0x56184CCA666DL;
        return this.field467;
    }

    public boolean isAlphaAllowed() {
        long l = b ^ 0x7B88884EE1B1L;
        return this.field300;
    }

    public ColorSetting setThemeSyncAllowed(boolean bl) {
        long l = b ^ 0x3E87F7F3CEE8L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.field467 = bl2;
        return colorSetting;
    }

    public int getRainbowWithOffset(int n) {
        CallSite callSite;
        ColorSetting colorSetting;
        long l;
        block6: {
            CallSite callSite2;
            block4: {
                int n2;
                block5: {
                    l = b ^ 0x7A5E839F693BL;
                    CallSite callSite3 = ColorSetting.c("\u00e0", (long)-342506201261585378L, (long)l);
                    n2 = n;
                    colorSetting = this;
                    try {
                        try {
                            callSite2 = ColorSetting.c("H", (Object)colorSetting, (long)-350806710409023912L, (long)l);
                            if (callSite3 == null) break block4;
                            if (callSite2 == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1512, (long)-343019902216539672L, (long)l);
                        }
                        callSite = ColorSetting.c("H", (Object)ColorSetting.c("H", (Object)ColorSetting.c("\u00e0", (long)-351127215198104942L, (long)l), (long)-349624123397732767L, (long)l), (int)n2, (long)-342865993829575263L, (long)l);
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1513, (long)-343019902216539672L, (long)l);
                    }
                }
                callSite2 = ColorSetting.c("H", (Object)ColorSetting.c("\u00e0", (long)-351127215198104942L, (long)l), (Object)colorSetting, (int)n2, (long)-348744699866654405L, (long)l);
            }
            callSite = callSite2;
        }
        return (int)ColorUtils.transparency(callSite, ColorSetting.c("H", (Object)colorSetting, (long)-348606290074188742L, (long)l));
    }

    public void setRainbowMode(ColorSetting$RainbowMode object) {
        long l = b ^ 0x5912F6F37066L;
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        ((ColorSetting)object).field225 = object2;
    }

    public boolean isRainbow() {
        boolean bl;
        block17: {
            block18: {
                String string;
                block15: {
                    block16: {
                        long l = b ^ 0x4DFC79E55962L;
                        string = ColorSetting.invoke66();
                        try {
                            try {
                                bl = this.isThemeSync();
                                if (string == null) break block15;
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1512) {
                                throw ColorSetting.c(class_1512);
                            }
                            return RusherHackAPI.colors().primaryColor().isRainbow();
                        }
                        catch (class_151 class_1513) {
                            throw ColorSetting.c(class_1513);
                        }
                    }
                    bl = this.method41;
                }
                try {
                    try {
                        try {
                            try {
                                if (string == null) break block17;
                                if (bl) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1514) {
                                throw ColorSetting.c(class_1514);
                            }
                            bl = this.string57;
                            if (string == null) break block17;
                        }
                        catch (class_151 class_1515) {
                            throw ColorSetting.c(class_1515);
                        }
                        if (bl) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw ColorSetting.c(class_1516);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1517) {
                    throw ColorSetting.c(class_1517);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean isThemeSync() {
        boolean bl;
        block10: {
            block11: {
                long l = b ^ 0x5473E07E611FL;
                String string = ColorSetting.invoke66();
                try {
                    try {
                        try {
                            try {
                                bl = this.field467;
                                if (string == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ColorSetting.c(class_1512);
                            }
                            bl = this.field342;
                            if (string == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ColorSetting.c(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ColorSetting.c(class_1514);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw ColorSetting.c(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public ColorSetting setDescription(String object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.setDescription((String)object2);
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        boolean bl;
        block36: {
            block37: {
                String string;
                long l;
                block34: {
                    block35: {
                        block32: {
                            block33: {
                                block30: {
                                    block31: {
                                        Object object2;
                                        block28: {
                                            block29: {
                                                ColorSetting colorSetting;
                                                ColorSetting colorSetting2;
                                                block26: {
                                                    block27: {
                                                        l = b ^ 0x3C988721B33CL;
                                                        string = ColorSetting.invoke66();
                                                        ColorSetting colorSetting3 = colorSetting2;
                                                        colorSetting2 = object;
                                                        object = colorSetting3;
                                                        try {
                                                            try {
                                                                colorSetting = colorSetting2;
                                                                if (string == null) break block26;
                                                                if (!colorSetting.isJsonObject()) {
                                                                }
                                                                break block27;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw ColorSetting.c(class_1512);
                                                            }
                                                            return (5 >> 3) != 0;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw ColorSetting.c(class_1513);
                                                        }
                                                    }
                                                    colorSetting = colorSetting2;
                                                }
                                                colorSetting2 = colorSetting.getAsJsonObject();
                                                object2 = colorSetting2;
                                                try {
                                                    try {
                                                        if (string == null) break block28;
                                                        long unused0 = 0x31608364C94A9CE7L ^ l;
                                                        if (!object2.has("rgba")) {
                                                        }
                                                        break block29;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw ColorSetting.c(class_1514);
                                                    }
                                                    return (3 ^ 3) != 0;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw ColorSetting.c(class_1515);
                                                }
                                            }
                                            object2 = colorSetting2;
                                        }
                                        long unused1 = 0x21949C99B52EDCE2L ^ l;
                                        int n = object2.get("=(-.").getAsInt();
                                        try {
                                            try {
                                                ((Setting)object).setValue(new Color(n, (2 ^ 3) != 0));
                                                long unused2 = 0x1B50BD0C774EFFB0L ^ l;
                                                bl = object2.has("themeSync");
                                                if (string == null) break block30;
                                                if (!bl) break block31;
                                            }
                                            catch (class_151 class_1516) {
                                                throw ColorSetting.c(class_1516);
                                            }
                                            long unused3 = 0x21650CD2F6F11779L ^ l;
                                            ((ColorSetting)object).field342 = colorSetting2.get("themeSync").getAsBoolean();
                                        }
                                        catch (class_151 class_1517) {
                                            throw ColorSetting.c(class_1517);
                                        }
                                    }
                                    long unused4 = 0x125413D164F90D21L ^ l;
                                    bl = colorSetting2.has("rainbow");
                                }
                                try {
                                    try {
                                        if (string == null) break block32;
                                        if (!bl) break block33;
                                    }
                                    catch (class_151 class_1518) {
                                        throw ColorSetting.c(class_1518);
                                    }
                                    long unused5 = 0x4DF899BE2F7B2321L ^ l;
                                    ((ColorSetting)object).string57 = colorSetting2.get("=.&!- 8").getAsBoolean();
                                }
                                catch (class_151 class_1519) {
                                    throw ColorSetting.c(class_1519);
                                }
                            }
                            long unused6 = 0x29108BE85F54C547L ^ l;
                            bl = colorSetting2.has("rainbowMode");
                        }
                        try {
                            try {
                                if (string == null) break block34;
                                if (!bl) break block35;
                            }
                            catch (class_151 class_15110) {
                                throw ColorSetting.c(class_15110);
                            }
                            long unused7 = 0x466BB147F8E981A9L ^ l;
                            ((ColorSetting)object).field225 = ColorSetting$RainbowMode.valueOf(colorSetting2.get("rainbowMode").getAsString());
                        }
                        catch (class_151 class_15111) {
                            throw ColorSetting.c(class_15111);
                        }
                    }
                    long unused8 = 0x66C3A80CAD7DBD80L ^ l;
                    bl = colorSetting2.has("rainbowOffset");
                }
                try {
                    try {
                        if (string == null) break block36;
                        if (!bl) break block37;
                    }
                    catch (class_151 class_15112) {
                        throw ColorSetting.c(class_15112);
                    }
                    long unused9 = 0x2080C41B0C65EF4AL ^ l;
                    ((ColorSetting)object).string121 = colorSetting2.get("rainbowOffset").getAsInt();
                }
                catch (class_151 class_15113) {
                    throw ColorSetting.c(class_15113);
                }
            }
            bl = true;
        }
        return bl;
    }

    public ColorSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        return (ColorSetting)super.setHidden(bl2);
    }

    public ColorSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        return (ColorSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        long l = b ^ 0x1FD97B6B9D43L;
        ColorSetting colorSetting = colorSetting2;
        ColorSetting colorSetting2 = new JsonObject();
        long unused0 = 0x2429FCA654151D98L ^ l;
        ColorSetting.c("H", (Object)colorSetting2, (Object)ColorSetting.c("\u00e0", "rgba", (long)1106849281632454720L, (long)l), (Object)ColorSetting.c("\u00e0", (int)ColorSetting.c("H", (Object)((Color)super.getValue()), (long)1100066068999380231L, (long)l), (long)1103808915398732664L, (long)l), (long)1107026285448944471L, (long)l);
        long unused1 = 0x543EF056E159E5CCL ^ l;
        ColorSetting colorSetting3 = colorSetting2;
        long unused2 = 0x5544E94FB44317BAL ^ l;
        long unused3 = 0x3C663C0646561296L ^ l;
        ColorSetting colorSetting4 = colorSetting2;
        long unused4 = 0x632CB9ACC8441593L ^ l;
        ColorSetting.c("H", (Object)colorSetting4, (Object)ColorSetting.c("\u00e0", "themeSync", (long)1107863483750162970L, (long)l), (Object)ColorSetting.c("\u00e0", (boolean)ColorSetting.c("W", (Object)colorSetting, (long)1107715404054997517L, (long)l), (long)1107123972813788626L, (long)l), (long)1099785528113726561L, (long)l);
        ColorSetting.c("H", (Object)colorSetting4, (Object)ColorSetting.c("\u00e0", "Gk\\\\dWeB", (long)1106849281632454720L, (long)l), (Object)ColorSetting.c("\u00e0", (boolean)ColorSetting.c("W", (Object)colorSetting, (long)1107440603882028917L, (long)l), (long)1107123972813788626L, (long)l), (long)1099785528113726561L, (long)l);
        ColorSetting.c("H", (Object)colorSetting3, (Object)ColorSetting.c("\u00e0", "Gk\\\\dWeBGZnP", (long)1107863483750162970L, (long)l), (Object)ColorSetting.c("H", (Object)ColorSetting.c("W", (Object)colorSetting, (long)1099627114991063335L, (long)l), (long)1106775848806114023L, (long)l), (long)1106335762523322955L, (long)l);
        ColorSetting.c("H", (Object)colorSetting3, (Object)ColorSetting.c("\u00e0", "rainbowOffset", (long)1106849281632454720L, (long)l), (Object)ColorSetting.c("\u00e0", (int)ColorSetting.c("W", (Object)colorSetting, (long)1106088309774530580L, (long)l), (long)1103808915398732664L, (long)l), (long)1107026285448944471L, (long)l);
        return colorSetting3;
    }

    public ColorSetting onChange(Runnable object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.onChange((Runnable)object2);
    }

    public void setHue(float f) {
        long l = b ^ 0x633552C21790L;
        ColorSetting colorSetting = callSite;
        CallSite callSite = ColorSetting.c("\u00e0", (int)ColorSetting.c("H", (Object)((Color)super.getValue()), (long)-8823928658472172081L, (long)l), (int)ColorSetting.c("H", (Object)((Color)super.getValue()), (long)-8824268194549431361L, (long)l), (int)ColorSetting.c("H", (Object)((Color)super.getValue()), (long)-8820866974244071151L, (long)l), null, (long)-8822908960698152674L, (long)l);
        ColorSetting colorSetting2 = colorSetting;
        colorSetting2.setValue(ColorUtils.transparency(ColorSetting.c("\u00e0", (float)f, (float)callSite[4 ^ 5], (float)callSite[2], (long)-8821247079730586563L, (long)l), ColorSetting.c("H", (Object)colorSetting2, (long)-8826324065272448367L, (long)l)));
    }

    public int getGreen() {
        long l = b ^ 0x6D153CFA721L;
        return ((Color)this.getValue()).getGreen();
    }

    public ColorSetting setThemeSync(boolean bl) {
        long l = b ^ 0x4C99003A2C94L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.field342 = bl2;
        return colorSetting;
    }

    public boolean isRainbowAllowed() {
        long l = b ^ 0x3FF105C70EDBL;
        return this.method41;
    }

    public ColorSetting$RainbowMode getRainbowMode() {
        long l = b ^ 0x66BF2073CC37L;
        return this.field225;
    }

    public void setBlue(int n) {
        ColorSetting colorSetting;
        long l = b ^ 0x421C39C6AF4DL;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        colorSetting3.setValue(new Color(((Color)super.getValue()).getRed(), ((Color)super.getValue()).getGreen(), n2, colorSetting.getAlpha()));
    }

    @Override
    public String getDisplayValue() {
        int n;
        block4: {
            block5: {
                long l = b ^ 0x3F294022CEF6L;
                String string = ColorSetting.invoke66();
                try {
                    try {
                        n = this.isRainbow();
                        if (string == null) break block4;
                        if (n == 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting.c(class_1512);
                    }
                    long unused0 = 0x3200CEDB4B5BEDB5L ^ l;
                    return "Rainbow";
                }
                catch (class_151 class_1513) {
                    throw ColorSetting.c(class_1513);
                }
            }
            n = ((Color)this.getValue()).getRGB();
        }
        return Integer.toHexString(n);
    }

    @Deprecated
    public void setAlphaAllowed(int n) {
        long l = b ^ 0x7B2BB0621F3FL;
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting.setAlpha(n2);
    }

    public ColorSetting onChange(Consumer<Color> object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.onChange(object2);
    }

    public ColorSetting(String string, String string2, int n) {
        int n2 = n;
        ColorSetting colorSetting = this;
        colorSetting(string, string2, new Color(n2));
    }

    @Override
    public Color getValue() {
        ColorSetting colorSetting;
        block11: {
            CallSite callSite;
            long l;
            block9: {
                CallSite callSite2;
                block10: {
                    l = b ^ 0x5EE44BDFC30EL;
                    callSite2 = ColorSetting.c("\u00e0", (long)5839489584138806827L, (long)l);
                    try {
                        try {
                            callSite = ColorSetting.c("H", (Object)this, (long)5842448123460289645L, (long)l);
                            if (callSite2 == null) break block9;
                            if (callSite == false) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1512, (long)5839054964269177821L, (long)l);
                        }
                        return ColorUtils.transparency(ColorSetting.c("H", (Object)ColorSetting.c("H", (Object)ColorSetting.c("\u00e0", (long)5842768586437146791L, (long)l), (long)5841386473818434644L, (long)l), (long)5845066648018706580L, (long)l), ColorSetting.c("H", (Object)this, (long)5844727663266754063L, (long)l));
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1513, (long)5839054964269177821L, (long)l);
                    }
                }
                try {
                    colorSetting = this;
                    if (callSite2 == null) break block11;
                    callSite = ColorSetting.c("H", (Object)colorSetting, (long)5842659386318766848L, (long)l);
                }
                catch (class_151 class_1514) {
                    throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1514, (long)5839054964269177821L, (long)l);
                }
            }
            try {
                if (callSite != false) {
                    ColorSetting colorSetting2 = this;
                    return new Color((int)ColorSetting.c("H", (Object)colorSetting2, (int)ColorSetting.c("W", (Object)colorSetting2, (long)5842536819121907289L, (long)l), (long)5839129720443813780L, (long)l), (4 ^ 5) != 0);
                }
            }
            catch (class_151 class_1515) {
                throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1515, (long)5839054964269177821L, (long)l);
            }
            colorSetting = super.getValue();
        }
        return (Color)((Object)colorSetting);
    }

    public ColorSetting(String string, String string2, Color setting) {
        long l = b ^ 0x6A19120B246CL;
        ColorSetting colorSetting = setting2;
        Setting<Object> setting2 = setting;
        Setting<Object> setting3 = setting = colorSetting;
        Setting<Object> setting4 = setting;
        Setting<Object> setting5 = setting;
        setting(string, string2, setting2);
        ((ColorSetting)setting5).string57 = 3 >> 2;
        ((ColorSetting)setting5).method41 = 3 >> 1;
        ((ColorSetting)setting5).field225 = ColorSetting$RainbowMode.DEFAULT;
        ((ColorSetting)setting4).string121 = 2 & 5;
        ((ColorSetting)setting4).field300 = 3 & 5;
        ((ColorSetting)setting3).field342 = 5 >> 3;
        ((ColorSetting)setting3).field467 = 2 ^ 3;
    }

    @Override
    public Color parseValue(String object, boolean bl) {
        Object object2;
        block7: {
            block8: {
                long l = b ^ 0x19501CB850D6L;
                String string = ColorSetting.invoke66();
                ColorSetting colorSetting = object3;
                Object object3 = object;
                object = colorSetting;
                object2 = object3 = ColorUtils.parseColor((String)object3);
                try {
                    try {
                        try {
                            if (string == null) break block7;
                            if (object2 == null) break block8;
                        }
                        catch (class_151 class_1512) {
                            throw ColorSetting.c(class_1512);
                        }
                        if (bl) {
                        }
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ColorSetting.c(class_1513);
                    }
                    ((Setting)object).setValue(object3);
                }
                catch (class_151 class_1514) {
                    throw ColorSetting.c(class_1514);
                }
            }
            object2 = object3;
        }
        return object2;
    }

    public ColorSetting setAlphaAllowed(boolean bl) {
        long l = b ^ 0x448B4AB8B090L;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.field300 = bl2;
        return colorSetting;
    }

    public int getRainbowOffset() {
        long l = b ^ 0x516674FB9B87L;
        return this.string121;
    }

    public int getBlue() {
        long l = b ^ 0x2A267C1055L;
        return ((Color)this.getValue()).getBlue();
    }

    public void setAlpha(int n) {
        block5: {
            ColorSetting colorSetting;
            int n2;
            long l;
            block4: {
                l = b ^ 0x294BBF7A4F90L;
                CallSite callSite = ColorSetting.c("\u00e0", (long)-2480217334815757643L, (long)l);
                n2 = n;
                ColorSetting colorSetting2 = this;
                try {
                    try {
                        colorSetting = colorSetting2;
                        if (callSite == null) break block4;
                        if (ColorSetting.c("H", (Object)colorSetting, (long)-2482567947877817587L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1512, (long)-2479783402105252029L, (long)l);
                    }
                    colorSetting = colorSetting2;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)ColorSetting.c("\u00e0", (Object)class_1513, (long)-2479783402105252029L, (long)l);
                }
            }
            colorSetting.setValue(ColorUtils.transparency(((Color)super.getValue()), n2));
        }
    }

    public ColorSetting(String string, Color object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
    }

    public void setGreen(int n) {
        ColorSetting colorSetting;
        long l = b ^ 0x19445CDABF64L;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        colorSetting3.setValue(new Color(((Color)super.getValue()).getRed(), n2, ((Color)super.getValue()).getBlue(), colorSetting.getAlpha()));
    }

    public ColorSetting setVisibility(BooleanSupplier object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public Color getRealValue() {
        return (Color)super.getValue();
    }

    public ColorSetting setRainbow(boolean bl) {
        long l = b ^ 0x5F6A84686F3BL;
        boolean bl2 = bl;
        ColorSetting colorSetting = this;
        colorSetting.string57 = bl2;
        return colorSetting;
    }

    public static void string145(String string) {
        field131 = string;
    }

    public static String invoke66() {
        return field131;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x873;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            ColorSetting.h[n2] = ColorSetting.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ColorSetting.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 17;
            case 2 -> 19;
            case 3 -> 43;
            case 4 -> 16;
            case 5 -> 38;
            case 6 -> 13;
            case 7 -> 1;
            case 8 -> 59;
            case 9 -> 63;
            case 10 -> 23;
            case 11 -> 10;
            case 12 -> 37;
            case 13 -> 41;
            case 14 -> 2;
            case 15 -> 60;
            case 16 -> 0;
            case 17 -> 33;
            case 18 -> 40;
            case 19 -> 11;
            case 20 -> 57;
            case 21 -> 8;
            case 22 -> 3;
            case 23 -> 27;
            case 24 -> 39;
            case 25 -> 35;
            case 26 -> 53;
            case 27 -> 21;
            case 28 -> 9;
            case 29 -> 14;
            case 30 -> 45;
            case 31 -> 51;
            case 32 -> 32;
            case 33 -> 49;
            case 34 -> 61;
            case 35 -> 4;
            case 36 -> 12;
            case 37 -> 55;
            case 38 -> 18;
            case 39 -> 20;
            case 40 -> 44;
            case 41 -> 47;
            case 42 -> 56;
            case 43 -> 5;
            case 44 -> 26;
            case 45 -> 42;
            case 46 -> 28;
            case 47 -> 46;
            case 48 -> 48;
            case 49 -> 58;
            case 50 -> 30;
            case 51 -> 29;
            case 52 -> 34;
            case 53 -> 25;
            case 54 -> 31;
            case 55 -> 54;
            case 56 -> 36;
            case 57 -> 15;
            case 58 -> 22;
            case 59 -> 62;
            case 60 -> 52;
            case 61 -> 6;
            case 62 -> 7;
            default -> 50;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        ColorSetting.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] = "z`M/j\"fzOsp6vy\u0004bt>p|^/y'|<Ydl#||M/[8y}XR}#a{Df";
        objectArray[1] = Integer.TYPE;
        ColorSetting.l[1] = "java/lang/Integer";
        objectArray[2] = "f s\u0000\u0015\u0015z:q\\\u000f\u0001j9:M\b\u0012l|gK\u0013\u0014`<s\u00004\u0005}&}@\u0000";
        objectArray[3] = "\u0015\u0011.\u0017\ft\u001e\u001e?Xmz\u0015\u0015;\u0002";
        objectArray[4] = Void.TYPE;
        ColorSetting.l[4] = "java/lang/Void";
        objectArray[5] = "w&\u0015G{\u0019j3Me:\u0014r5";
        objectArray[6] = "`{\\/=2|a^s'&lb\u0015b 5j'Nu&+|'xn#(}\\Oh#4";
        objectArray[7] = "U\rBd\u0011H^\u0002S+lPM\u0005Zb";
        objectArray[8] = "\tN\u0019\t:.\tN\u000eU6!\u0013\u0005\u000eK64\u0014t\\\u0012f";
        objectArray[9] = "@M*lhbKB;#\u0014{DB=o*k";
        objectArray[10] = "\u0000m{=HC\u001cwyaRW\ft2pV_\nqh=[F\u00061ojIB\nr2PUZ\u0000mo";
        objectArray[11] = "\u001a\"\r\u001c\u0000 \u00068\u000f@\u001a4\u0016;DQ\u001e<\u0010>\u001e\u001c\u0013%\u001c~8G\u0001=\u0010\"\"S\u0011>4\u0000#";
        objectArray[12] = Boolean.TYPE;
        ColorSetting.l[12] = "java/lang/Boolean";
        objectArray[13] = "(|";
        objectArray[14] = "kS";
        objectArray[15] = "\u000b \b\u000f`&\u0017:\nSz2\u00079AB~:\u0001<\u001b\u000fs#\r|\u001cDf'\r<\b\u000fQ<\b=\u001drw'\u0010;\u0001F6\u0001\u0005;\u0001C}$)=\u000bD";
        objectArray[16] = "\u00149Eq(S\u00181D:a[\u00049Fq\u0005O\u00188m3*Q\u00128\\";
        objectArray[17] = "\u001cR/{\u0006_\u0010Z.0OW\fR,{+C\u0010S\r7\u000bU\u001cI";
        objectArray[18] = "[\u0003jlGPG\u0019h0]DW\u001a#!ZWQ_n-XHU\u001filTWS\u0004`'[Q\u001a\"y0\\KS2l2APF\u0014";
        objectArray[19] = "y\u000b\u001b'L*e\u0011\u0019{V>u\u0012RjR6s\u0017\b'_/\u007fW\t`\u0010(\u007f\u0017\u0018fIqA\u0010\u0012mQ(U\u0016\u0012}[1b1\u001dgZ3s\u000b>hM:";
        objectArray[20] = Float.TYPE;
        ColorSetting.l[20] = "java/lang/Float";
        objectArray[21] = "C\u0004\u001d\u001b#;H\u000b\fTC\"D\u0007\u000e\b";
        objectArray[22] = "@\u0015\u001c\u00127eK\u001a\r]Pg^\u0011\r\u0016k";
        objectArray[23] = "\u001c7\u0017s\u001bn\u00178\u0006<wm\u0019:\u0004s[";
        objectArray[24] = "aZ\u0012}eQ\u007fR\b2-QeX\u0010u$J%y\u000bs'AjU7i;TgR\u0001n";
        objectArray[25] = "\u000f\u0003\u001b \u0013~\u0011\u000b\u0001o[~\u000b\u0001\u0019(ReK!\u0002/N~\b\u0007\u001f";
        objectArray[26] = "F3&[$\u0002\u001a01 (\u001e]\u0001*D:\u001e!c~\u001bxO[<-\u0019!s";
        objectArray[27] = "\n?i\u007f[8V<~\u0004W$\u0011\u0019hyUI\u0016\"6:]&\u0014l0\u0004";
        objectArray[28] = "[\\ma\rS[CcvdS\u000eEyf/L\u0003Xx\u000bYAWU;h[\u0012\u000bZ\u00027Y\u0010X\u0003xh\n\u0012\u0001?";
        objectArray[29] = "\u000f6b\u001c%_@vq\t\u0015\t]w@\u001ct\u0000Zle>r\u0002Wq\u001a\u0012y\u0003KhkNz\u00140pkO+\u0003_r%I\u0015\u001dA1$\u0010z\u001f\u000f7\u001a";
        objectArray[30] = "sw=1X> s'9 xtj %gh\u001du,r\u001ecrwbt hdn$0\u0018;`t,H";
        objectArray[31] = "0C\u0004\u00011\tl@\u0013z=\u0015+f\u0005\u00022\u0011WT\u0010@l\u001d8V^FR";
        objectArray[32] = "bPSc^m4FW`<_Fb~PxO\u000bEKiRqu\u0013]mQ";
        objectArray[33] = "/s<\u000b wsp+p\u0263\u0006x}&J<i2sfN";
        objectArray[34] = "tH2NCq!X1\u0014}ps[ET?dyAKE\u001fru[\fD\u0010ra\u001ft^@$n'";
        objectArray[35] = "\u001eZ_\u0012t\u0002BYHil\u001e\u0005mZ\u000ej\u0017\u0015mW\u0013v\u001a\u001dWH\u0004\u0017C\u001bI\u0000\u0016x\t\u0015\t\u0004ip\u001f\u001cMY\u0018,\u001c\u000b6";
        objectArray[36] = "V[\u001fm<\u001b\nX\b\u0016>\u0011xS\u0002v6#US\u001di2\u00061\u0007\u0018ie\u0015^M\u0016)aj";
        objectArray[37] = "\u001fB\u0004^HMCA\u0013%\u03a5<HL\u001e\u001fTS\u0002B^\u001b";
        objectArray[38] = "iQ!qB%iN/f+!/[(`S4/_(pZ].Ct%N2,\rr\u001bP,o\f+tRbi25j\u0011c0]7$\u0017]";
        objectArray[39] = "`K-|{|`\u0017*(\u0014*\u000b\u0012'\"~?h\u0010t~q\u00066E}x-e4\u0016!w\u0014";
        objectArray[40] = "2jhr\"hd|lq@p2sa\u001c}|k|5\u007f\u007f/7s\f";
        objectArray[41] = "cekD18n5j\u0012\u000e*\u000f21Ed?l0b\u0019k\u00062ek\u001f7e067\u0010\u000e";
        objectArray[42] = "%\u0012\u0017\u0004\u0018Zy\u0011\u0000\u007f\u0003B8\u0005\u001f!\u0012O?\u0013rB\u0011\u001b(G\u0011@BG'~B\u001d\u0004\u0011=\u0011\b\u0013D\u0015BBODD\u00178\u001d\u001cF\u001d+";
        objectArray[43] = "\n#M\\\u0012\u000b\u0010s\u001bS*\u001a\r\"xYM\u000b\f4\\R*N\u000b~J\u001aILX\"E#DK\u0003>M\u0018H\u0002\u0004- \u0018@\b\u0005pZD\u0017L^N";
        objectArray[44] = "hc2Ewh4`%>\u053d\u00192egT-z06;[\u0014\"et3\u0000n~20h>";
        objectArray[45] = " -\u00154\u001b\u001ev-\r<\"\u000f&'\b:e\u001fOs\u0017(\u0018\u000e 9\u0019h\u001cq -\u00154\u001b\u001ev-\r<\"";
        objectArray[46] = "\u000fkoPb\u001e@+|ER_J7rP(V{1s^('W:rB1V\u000b9e9";
        objectArray[47] = "&^vF]\u0019y\rt\u001fa9U)1\u001e!8Pc6\b[]\u007f\f4F]ca\u0012wG\u0004\fc\\qy\u001a\u0012 ](\u0016\u0018\\&c$G[\u0004e\u001a<\u0018\u001f\u0003\u001a\nsC\u0006\u001cc\u0012,\u0007\u0001c";
        objectArray[48] = "ho*n%i=\u007f)4\u001bfyBoh}@hbydg\u00072bk5dhxl+1\u001b";
        objectArray[49] = "\"W+7\r\u00008\u0007}85\u0011%V\u001e2R\u0000$@:95E#\n,qVGpV#H\b\u0012yP\u007f+\nA%_Fs_\u0003-\u0004</\bGv:";
        objectArray[50] = "Qy=/LT\u000e*?vpA\u00008Ij\u001dC\u000bD}aJ\u0010\b+\u007f/L.";
        objectArray[51] = "\u0018\u001cgS.!D\u001fp(6=\u0003<oS&*\u001e\b~I*6\u007fMh\u0018'i\u001cO;D(P\u0018\u001cgS.!D\u001fp(";
        objectArray[52] = "v+MH1Q*(Z3)Mm\u0007I_>MwG\u0018Q-\u001an(R_m\u001e\u0011 DV)C`|GAR";
        objectArray[53] = "G-n]#:\u0012=m\u0007\u001d;@>\u0019GF(W#6S\u001diGr:\u0005~k\u0014.5<";
        objectArray[54] = "\u0001\u000eh\u000eJ7]\r\u007fuN -\u0002d\u0013F+f\\d\u0007\u0011&\u001f\u000bq\u000b\u0012F\u0001\u000eh\u000eJ7]\r\u007fu";
        objectArray[55] = "VG6\u0015%B\nD!n\u02c83\u0001I,T9\\KGlP";
        objectArray[56] = "Y`\rx\u0012\t\u0005c\u001a\u0003\u0010\u0003de\te\u001b\u001fA\fXa\u000eBAc\u0012oNF>";
        objectArray[57] = "\u0004Wq*mQ[\u0004ssQDU\u0016\u0010x=+C\u001bp+4DAUv\u0015";
        objectArray[58] = "\u0013\u001f/BP]O\u001c89HA\b-+BRF\u0015\u0017+EB,\u001b\u000fuF\f\u0013\u0019\u000fpB3K\u0018\u00161ZB\u0017\u001b\u0001J";
        objectArray[59] = "]2o$XS\u0007oee5E\nklcN.R2sp\u0005\u0017\u001dr`e5";
        objectArray[60] = "\u0016Z\u0011h]\u0010I\t\u00131a\u0005G\u001bc3\u0019\nCgQ&[TO\bSh]j";
        objectArray[61] = "NTFu\u0011k\u0012WQ\u000e\u001dwUwYc\u001f|)CR4L\u007fFA\u001c2r";
        objectArray[62] = "\u0011F.k7IME9\u0010\u04dd8\r[q.1W\u000f\u0015w";
        objectArray[63] = "\".AAf ~-V:d*\u0019\"I_h\n4$O:53:x[U\u007f=z|$";
        objectArray[64] = ",q\u007fk&$prh\u0010\"3\u0000}sv*8K}g 'l9mus*U,q\u007fk&$prh\u0010";
        objectArray[65] = "lEy\u0013Tg0Fnh\u0472\u0016;KcRHyqE#V";
        objectArray[66] = "GOAV<\u0011\u0018\u001cC\u000f\u0000\u0004\u0016\u000e0\r}\u0006{\t\u000bS>\u000e\u0014\u000bEU\u0000";
        objectArray[67] = "!Es`z\u0015}Fd\u001b\u0410dvKi!f\u000b<E)%";
        objectArray[68] = "~II\f-u\"J^w5ielH\u000f.m\u0019^]Mpav\\\u0013KN?s^HI4c$\u001a\u0013w";
        objectArray[69] = "\u0017\"5p\b\\K!\"\u000b\u02f9-M$`aRNOw<nk";
        objectArray[70] = "M^\n\u0011\f\u0016\u0006\bJAe\u0002\u0019Mi\u0019\u0001\u0004\u00191\r\t\u0019\u0015M\u0000\u0007M\bCt\n]\u000b\u0001G\u000eV\nOZy";
        objectArray[71] = "`zCA k?)A\u0018\u001c~1;8%VZ;#\u001f\u0004\u001c|3&\u0017\u001bl.'#\u0018~q~=(\u001d\u000e#j8'x\u0013sp3\"\bAgu<GDC'.`=\u001b\u0010%w\\";
        objectArray[72] = "N:9'\\g\u0011i;~`r\u001f{XW*\u001d\tv8&\u0005r\u000b8>\u0018";
        objectArray[73] = "^\f-1kq\u000b\u001c.kUpY\u001fZ+\u0014yHch!o!Q\fjoi\u001f";
        objectArray[74] = "[[Z'/{\rM^$M{[CC$\nk2\u001aTy'<Q\u0018\u0007%(\u0005[[Z'/{\rM^$M";
        objectArray[75] = "\u001cc\ftQ+\u00063Z{i<\u001ara6\u0003c\u001d7\u00024P?\u0012\u000e\u000bdW2I`^tThw";
        objectArray[76] = "I\u000e$;x=\u0015\r3@pL\u0013\u0007\"8auS\u0003||\u001bqK\u00019:\"1O_}@";
        objectArray[77] = "^\t-~H\t\r\r7v0MW0 wkMJ\u0011+h0JAJsb_H\u000fLM:Z\u0001ZI.8\t]Up";
        objectArray[78] = "\u00180=YG'D3*\"K;\u0003\u00061CB<\u0018#\u0007CX6826YI*\u007f')\u0018\u001a3\u0010%g\u001e$-\u000effGK/@`X";
        objectArray[79] = "i/\n<\u000b\u0003s\u007f\\33\u001bk9g~YKh{\u0004|\n\u0017gBW!LA}-\u001d/\fE\u0002";
        objectArray[80] = "7?Q\u0002\u000b\u001f7 _\u0015b\u001bq5X\u0013\u001a\u000eq1X\u0003\u0013g7a\u0005W^\u001dh2\u0007\u000eb\u001czf\u0000\r\r\u001e4`>T_\\4`D\u000b\f^m\\";
        objectArray[81] = "F\u0011d\u0002=5\u0013\u0001gX\u00034A\u0002\u0013\u0018I<K\u001a7\ne[\u001c\u001c%Y|4V\u0012e]\u0003";
        objectArray[82] = "u\u0001B \\\u0015)\u0002U[\u0230d{\u0011C5]\u001a-\u0007G6";
        objectArray[83] = "Z\u0019\u00126D;\u0006\u001a\u0005MH'A/\u001a!'1LOI(H3\u0002Iw";
        Object[] objectArray2 = objectArray;
        objectArray[84] = "\u0002\u0002\f\rj\u000b\u0018RZ\u0002R\u001a\u0005\u00039\b5\u000b\u0004\u0015\u001d\u0003RN\u0003_\u000bK1LP\u0003\u0004r=\u001d\t\fX\u001dk\u001d\u0011\u0004aI8\b\rQ\u001b\u0015oLVo";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting.k[n] = clazz = Class.forName(ColorSetting.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = ColorSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ColorSetting.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ColorSetting.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting.a(clazz3, string2, clazz2)) != null) {
                    ColorSetting.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting.b(278769705822794L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ColorSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ColorSetting.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ColorSetting.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = ColorSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting.b(278769705822794L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting.b(278769705822794L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == 'X' || c == '\u00e4' || c == '\u00c8') {
                field = ColorSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

