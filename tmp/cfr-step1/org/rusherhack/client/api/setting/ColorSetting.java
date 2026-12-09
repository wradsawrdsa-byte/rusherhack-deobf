/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public class ColorSetting
extends Setting<Color> {
    private ColorSetting$RainbowMode ȇ;
    private boolean э;
    private int ҁ;
    private boolean Ё;
    private boolean Ά;
    private boolean Ȩ;
    private boolean ʆ;
    private static String Ŭ;
    private static final long b;
    private static final Map i;
    private static final long j;

    public float getSaturation() {
        ColorSetting colorSetting = this;
        int n = ColorSetting.getRed();
        ColorSetting colorSetting2 = this;
        return Color.RGBtoHSB(ColorSetting.getGreen(), (int)this, ColorSetting.getBlue(), null)[4 ^ 5];
    }

    public float getBrightness() {
        ColorSetting colorSetting = this;
        int n = ColorSetting.getRed();
        ColorSetting colorSetting2 = this;
        return Color.RGBtoHSB(ColorSetting.getGreen(), (int)this, ColorSetting.getBlue(), null)[2];
    }

    public int getValueRGB() {
        ColorSetting colorSetting = this;
        Object object = ColorSetting.getValue();
        return Color.getRGB();
    }

    public void setRainbowOffset(int n) {
        int n2;
        int n3 = n;
        ColorSetting colorSetting = this;
        colorSetting.ҁ = n2 = n3;
    }

    public float getHue() {
        ColorSetting colorSetting = this;
        int n = ColorSetting.getRed();
        ColorSetting colorSetting2 = this;
        return Color.RGBtoHSB(ColorSetting.getGreen(), (int)this, ColorSetting.getBlue(), null)[5 >> 3];
    }

    public ColorSetting setRainbowAllowed(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ColorSetting colorSetting = this;
        colorSetting.Ё = bl2 = bl3;
        return colorSetting;
    }

    public int getAlpha() {
        String string = ColorSetting.ʚ();
        ColorSetting colorSetting = this;
        if (ColorSetting.isAlphaAllowed()) {
            Color color = (Color)super.getValue();
            return Color.getAlpha();
        }
        return (int)j;
    }

    public void setRed(int n) {
        Color color;
        ColorSetting colorSetting;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        Color color2 = color;
        Color color3 = color;
        int n3 = n2;
        Color.getGreen()((int)((Color)super.getValue()), Color.getBlue(), (int)colorSetting, ColorSetting.getAlpha());
        Setting.setValue((Color)super.getValue());
    }

    public int getRed() {
        ColorSetting colorSetting = this;
        Object object = ColorSetting.getValue();
        return Color.getRed();
    }

    public boolean isThemeSyncAllowed() {
        return this.э;
    }

    public boolean isAlphaAllowed() {
        return this.ʆ;
    }

    public ColorSetting setThemeSyncAllowed(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ColorSetting colorSetting = this;
        colorSetting.э = bl2 = bl3;
        return colorSetting;
    }

    /*
     * Exception decompiling
     */
    public int getRainbowWithOffset(int var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ALOAD_1 - null : trying to set 3 previously set to 4
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void setRainbowMode(ColorSetting$RainbowMode object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        Object object3 = object2;
        ((ColorSetting)object).ȇ = object3;
    }

    public boolean isRainbow() {
        String string = ColorSetting.ʚ();
        ColorSetting colorSetting = this;
        if (ColorSetting.isThemeSync()) {
            Colors colors = RusherHackAPI.colors();
            ColorSetting colorSetting2 = Colors.primaryColor();
            return ColorSetting.isRainbow();
        }
        if (this.Ё && this.Ȩ) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public boolean isThemeSync() {
        String string = ColorSetting.ʚ();
        if (this.э && this.Ά) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    public ColorSetting setDescription(String object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.setDescription((String)object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserializeValue(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl193 : ICONST_1 - null : trying to set 16 previously set to 18
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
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
        ColorSetting colorSetting = colorSetting2;
        ColorSetting colorSetting2 = new JsonObject();
        Object object = colorSetting2;
        String string = WindowContentHandlerBase.$("7'");
        Integer n = Color.getRGB();
        JsonObject.addProperty((String)((String)((Object)((Color)super.getValue()))), (Number)n);
        ColorSetting colorSetting3 = colorSetting2;
        ColorSetting colorSetting4 = colorSetting3;
        String string2 = "\b$+*\r\n#\t ";
        ColorSetting colorSetting5 = colorSetting3;
        ColorSetting colorSetting6 = colorSetting3;
        String string3 = "=.&!- 8 +*";
        ColorSetting colorSetting7 = colorSetting2;
        Boolean bl = colorSetting.Ά;
        JsonObject.addProperty((String)StringCapture.$(";'*\"*6!,"), (Boolean)bl);
        Boolean bl2 = colorSetting.Ȩ;
        JsonObject.addProperty((String)WindowContentHandlerBase.$((String)((Object)colorSetting7)), (Boolean)bl2);
        String string4 = StringCapture.$("\b$+*\r");
        String string5 = ColorSetting$RainbowMode.name();
        JsonObject.addProperty((String)((String)((Object)colorSetting.ȇ)), (String)string5);
        Integer n2 = colorSetting.ҁ;
        JsonObject.addProperty((String)WindowContentHandlerBase.$(string4), (Number)n2);
        return colorSetting7;
    }

    public ColorSetting onChange(Runnable object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        return (ColorSetting)super.onChange((Runnable)object2);
    }

    public void setHue(float f) {
        ColorSetting colorSetting = object;
        Color color = (Color)super.getValue();
        int n = Color.getRed();
        Color color2 = (Color)super.getValue();
        Object object = Color.RGBtoHSB(Color.getGreen(), (int)((Color)super.getValue()), Color.getBlue(), null);
        ColorSetting colorSetting2 = colorSetting;
        Color color3 = Color.getHSBColor(f, (float)object[4 ^ 5], (float)object[2]);
        ColorSetting colorSetting3 = colorSetting2;
        int n2 = ColorSetting.getAlpha();
        Setting.setValue(ColorUtils.transparency((Color)((Object)colorSetting2), n2));
    }

    public int getGreen() {
        ColorSetting colorSetting = this;
        Object object = ColorSetting.getValue();
        return Color.getGreen();
    }

    public ColorSetting setThemeSync(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ColorSetting colorSetting = this;
        colorSetting.Ά = bl2 = bl3;
        return colorSetting;
    }

    public boolean isRainbowAllowed() {
        return this.Ё;
    }

    public ColorSetting$RainbowMode getRainbowMode() {
        return this.ȇ;
    }

    public void setBlue(int n) {
        Color color;
        ColorSetting colorSetting;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        Color color2 = color;
        Color color3 = color;
        ColorSetting colorSetting4 = colorSetting3;
        Color color4 = (Color)super.getValue();
        ((Color)super.getValue())(Color.getGreen(), n2, (int)colorSetting, ColorSetting.getAlpha());
        Setting.setValue(Color.getRed());
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getDisplayValue() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : INVOKESTATIC - null : trying to set 2 previously set to 4
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Deprecated
    public void setAlphaAllowed(int n) {
        ColorSetting colorSetting;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting.setAlpha(n2);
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

    /*
     * Exception decompiling
     */
    @Override
    public Color getValue() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : CHECKCAST - null : trying to set 2 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ColorSetting(String string, String string2, Color setting) {
        int n;
        ColorSetting$RainbowMode colorSetting$RainbowMode;
        ColorSetting colorSetting = setting2;
        Setting<Object> setting2 = setting;
        Setting<Object> setting3 = setting = colorSetting;
        Setting<Object> setting4 = setting;
        Setting<Object> setting5 = setting;
        setting(string, string2, setting2);
        int n2 = 3 >> 2;
        ((ColorSetting)setting5).Ȩ = n2;
        int n3 = 3 >> 1;
        ((ColorSetting)setting5).Ё = n3;
        ((ColorSetting)setting5).ȇ = colorSetting$RainbowMode = ColorSetting$RainbowMode.DEFAULT;
        ((ColorSetting)setting4).ҁ = n = 2 & 5;
        int n4 = 3 & 5;
        ((ColorSetting)setting4).ʆ = n4;
        int n5 = 5 >> 3;
        ((ColorSetting)setting3).Ά = n5;
        int n6 = 2 ^ 3;
        ((ColorSetting)setting3).э = n6;
    }

    /*
     * Exception decompiling
     */
    @Override
    public Color parseValue(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ALOAD_0 - null : trying to set 0 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ColorSetting setAlphaAllowed(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ColorSetting colorSetting = this;
        colorSetting.ʆ = bl2 = bl3;
        return colorSetting;
    }

    public int getRainbowOffset() {
        return this.ҁ;
    }

    public int getBlue() {
        ColorSetting colorSetting = this;
        Object object = ColorSetting.getValue();
        return Color.getBlue();
    }

    /*
     * Exception decompiling
     */
    public void setAlpha(int var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : RETURN - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ColorSetting(String string, Color object) {
        ColorSetting colorSetting = object2;
        Object object2 = object;
        object = colorSetting;
        ((ColorSetting)object)(string, "", (Color)object2);
    }

    public void setGreen(int n) {
        Color color;
        ColorSetting colorSetting;
        int n2 = n;
        ColorSetting colorSetting2 = colorSetting = this;
        ColorSetting colorSetting3 = colorSetting;
        Color color2 = color;
        Color color3 = color;
        ColorSetting colorSetting4 = colorSetting3;
        Color color4 = (Color)super.getValue();
        n2((int)((Color)super.getValue()), Color.getBlue(), (int)colorSetting, ColorSetting.getAlpha());
        Setting.setValue(Color.getRed());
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
        boolean bl2;
        boolean bl3 = bl;
        ColorSetting colorSetting = this;
        colorSetting.Ȩ = bl2 = bl3;
        return colorSetting;
    }

    public static void ԡ(String string) {
        Ŭ = string;
    }

    public static String ʚ() {
        return Ŭ;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 28789896876565L;
        long l = b ^ 0x1D9E229235BL;
        i = new HashMap(13);
        ColorSetting.ԡ("aBAnV");
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7288801834763621594L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

