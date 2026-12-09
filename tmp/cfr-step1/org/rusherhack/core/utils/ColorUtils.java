/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.utils.Timer;

public final class ColorUtils {
    public static final HashMap<String[], Color> COLOR_MAP;
    private static final Map d;

    public static int getRainbowRGB(long l, float f, float f2, float f3) {
        float f4 = f;
        f = f3;
        f3 = f4;
        long l2 = System.currentTimeMillis() + l;
        f3 = Math.max(360.0f / (0.05f * f3), 1.0f);
        return Color.HSBtoRGB((float)(l2 % (long)((int)f3)) / f3, f2, f);
    }

    public static Color transparency(Color color, int n) {
        Color color2;
        int n2 = n;
        Color color3 = color;
        Color color4 = color2;
        Color color5 = color2;
        Color color6 = color3;
        color3(Color.getGreen(), (int)color3, Color.getBlue(), n2);
        return Color.getRed();
    }

    public static Color getRainbow(long l, float f, float f2, float f3) {
        float f4 = f;
        f = f3;
        f3 = f4;
        return new Color(ColorUtils.getRainbowRGB(l, f3, f2, f));
    }

    public static int getHex(int n, int n2, int n3, int n4) {
        int n5 = n;
        n = n4;
        n4 = n5;
        return n << 24 | n4 << 16 | n2 << 8 | n3;
    }

    /*
     * Exception decompiling
     */
    public static int getGradientRGB(Color[] var0, long var1, float var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : ALOAD - null : trying to set 2 previously set to 1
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

    public static int transparency(int n, int n2) {
        int n3 = n;
        n = n2;
        n2 = n3;
        return n << 24 | (n2 >> 16 & 0xFF) << 16 | (n2 >> 8 & 0xFF) << 8 | n2 & 0xFF;
    }

    public static int interpolateColor(int n, int n2, double d2) {
        int n3 = n;
        float[] fArray = ColorUtils.getRGBA(n3);
        float[] fArray2 = ColorUtils.getRGBA(n2);
        double d3 = (double)fArray[2 & 5] + d2 * (double)(fArray2[3 ^ 3] - fArray[2 & 5]);
        double d4 = (double)fArray[5 >> 2] + d2 * (double)(fArray2[4 ^ 5] - fArray[2 ^ 3]);
        double d5 = (double)fArray[2] + d2 * (double)(fArray2[2] - fArray[2]);
        d2 = (double)fArray[3] + d2 * (double)(fArray2[3] - fArray[3]);
        int n4 = Timer.ƫ();
        d3 *= 255.0;
        d4 *= 255.0;
        d5 *= 255.0;
        d2 *= 255.0;
        return (int)(Math.round(d2) << 24 | Math.round(d3) << 16 | Math.round(d4) << 8 | Math.round(d5));
    }

    static {
        d = new HashMap(13);
        HashMap<String[], Color> hashMap = COLOR_MAP = new HashMap();
        String[] stringArray = new String[3 & 5];
        stringArray[3 >> 2] = WindowViewHandlerBase.$("u\bz");
        HashMap.put(stringArray, Color.BLACK);
        HashMap<String[], Color> hashMap2 = COLOR_MAP;
        String[] stringArray2 = new String[5 >> 2];
        stringArray2[3 >> 2] = BindManagerBase.$(" 7");
        HashMap.put(stringArray2, Color.BLUE);
        HashMap<String[], Color> hashMap3 = COLOR_MAP;
        String[] stringArray3 = new String[3 & 5];
        stringArray3[5 >> 3] = WindowViewHandlerBase.$("zx");
        HashMap.put(stringArray3, Color.CYAN);
        HashMap<String[], Color> hashMap4 = COLOR_MAP;
        String[] stringArray4 = new String[2];
        stringArray4[2 & 5] = BindManagerBase.$("&0%\t#");
        stringArray4[3 >> 1] = WindowViewHandlerBase.$("}\bk~|");
        HashMap.put(stringArray4, Color.DARK_GRAY);
        HashMap<String[], Color> hashMap5 = COLOR_MAP;
        String[] stringArray5 = new String[2];
        stringArray5[3 ^ 3] = BindManagerBase.$("%\t#");
        stringArray5[3 >> 1] = WindowViewHandlerBase.$("~|");
        HashMap.put(stringArray5, Color.GRAY);
        HashMap<String[], Color> hashMap6 = COLOR_MAP;
        String[] stringArray6 = new String[3 >> 1];
        stringArray6[2 & 5] = BindManagerBase.$("0'");
        HashMap.put(stringArray6, Color.GREEN);
        HashMap<String[], Color> hashMap7 = COLOR_MAP;
        String[] stringArray7 = new String[3 >> 1];
        stringArray7[3 >> 2] = WindowViewHandlerBase.$("`\fuv");
        HashMap.put(stringArray7, Color.YELLOW);
        HashMap<String[], Color> hashMap8 = COLOR_MAP;
        String[] stringArray8 = new String[3 >> 1];
        stringArray8[5 >> 3] = BindManagerBase.$("+*%\t#");
        HashMap.put(stringArray8, Color.LIGHT_GRAY);
        HashMap<String[], Color> hashMap9 = COLOR_MAP;
        String[] stringArray9 = new String[5 >> 2];
        stringArray9[3 & 4] = WindowViewHandlerBase.$("x|m\b");
        HashMap.put(stringArray9, Color.MAGENTA);
        HashMap<String[], Color> hashMap10 = COLOR_MAP;
        String[] stringArray10 = new String[4 ^ 5];
        stringArray10[2 & 5] = BindManagerBase.$("20.");
        HashMap.put(stringArray10, new Color(0x7F00FF));
        HashMap<String[], Color> hashMap11 = COLOR_MAP;
        String[] stringArray11 = new String[5 >> 2];
        stringArray11[3 ^ 3] = WindowViewHandlerBase.$("vx~\f");
        HashMap.put(stringArray11, Color.ORANGE);
        HashMap<String[], Color> hashMap12 = COLOR_MAP;
        String[] stringArray12 = new String[4 ^ 5];
        stringArray12[3 & 4] = BindManagerBase.$("2,");
        HashMap.put(stringArray12, Color.PINK);
        HashMap<String[], Color> hashMap13 = COLOR_MAP;
        String[] stringArray13 = new String[2 ^ 3];
        stringArray13[2 & 5] = WindowViewHandlerBase.$("|\r");
        HashMap.put(stringArray13, Color.RED);
        HashMap<String[], Color> hashMap14 = COLOR_MAP;
        String[] stringArray14 = new String[5 >> 2];
        stringArray14[3 >> 2] = BindManagerBase.$("\f*6");
        HashMap.put(stringArray14, Color.WHITE);
    }

    /*
     * Exception decompiling
     */
    public static Color parseColor(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ILOAD - null : trying to set 7 previously set to 5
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

    public static float[] getRGBA(int n) {
        int n2 = n;
        float f = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f2 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n2 & 0xFF) / 255.0f;
        float[] fArray = new float[4];
        fArray[3 & 4] = f2;
        fArray[5 >> 2] = f3;
        fArray[2] = f4;
        fArray[3] = f;
        return fArray;
    }

    public static int transparency(int n, float f) {
        float f2 = f;
        int n2 = n;
        return ColorUtils.transparency(n2, (int)(f2 * 255.0f));
    }

    public static Color transparency(Color color, float f) {
        Color color2;
        float f2 = f;
        Color color3 = color;
        Color color4 = color2;
        Color color5 = color2;
        Color color6 = color3;
        color3(Color.getGreen(), (int)color3, Color.getBlue(), (int)(f2 * 255.0f));
        return Color.getRed();
    }

    public static int getGradientRGB(int[] nArray, long l, float f) {
        float f2 = f;
        int[] nArray2 = nArray;
        l = System.currentTimeMillis() + l;
        f2 = Math.max(360.0f / (0.05f * f2), 1.0f);
        f2 = (float)(l % (long)((int)f2)) / f2 * (float)nArray2.length;
        int n = (int)f2;
        int n2 = nArray2[n];
        int n3 = nArray2[(n + (3 >> 1)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n3, f2 -= (float)n);
    }

    public static int blendColors(int[] nArray, float f) {
        int[] nArray2 = nArray;
        int n = (int)(f *= (float)nArray2.length);
        f -= (float)n;
        int n2 = nArray2[Math.min(n, nArray2.length - (3 & 5))];
        n = nArray2[(n + (3 & 5)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n, f);
    }

    public static int brightness(int n, float f) {
        int n2 = n;
        float[] fArray = Color.RGBtoHSB(n2 >> 16 & 0xFF, n2 >> 8 & 0xFF, n2 & 0xFF, null);
        return Color.HSBtoRGB(fArray[2 & 5], fArray[4 ^ 5], fArray[2] * f);
    }

    /*
     * Exception decompiling
     */
    public static Color getGradient(Color[] var0, long var1, float var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ALOAD - null : trying to set 2 previously set to 1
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

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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

