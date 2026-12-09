/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ColorUtils {
    public static final HashMap<String[], Color> COLOR_MAP;
    private static String[] field303;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public static int getRainbowRGB(long l, float f, float f2, float f3) {
        long l2 = a ^ 0x6902761FA804L;
        float f4 = f;
        f = f3;
        f3 = f4;
        long l3 = System.currentTimeMillis() + l;
        f3 = Math.max(360.0f / (0.05f * f3), 1.0f);
        return Color.HSBtoRGB((float)(l3 % (long)((int)f3)) / f3, f2, f);
    }

    public static Color transparency(Color color, int n) {
        long l = a ^ 0x609F042D19D7L;
        int n2 = n;
        Color color2 = color;
        return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), n2);
    }

    public static Color getRainbow(long l, float f, float f2, float f3) {
        long l2 = a ^ 0x3656CA1F10D3L;
        float f4 = f;
        f = f3;
        f3 = f4;
        return new Color(ColorUtils.getRainbowRGB(l, f3, f2, f));
    }

    public static int getHex(int n, int n2, int n3, int n4) {
        long l = a ^ 0x1A3C83A23802L;
        int n5 = n;
        n = n4;
        n4 = n5;
        return n << 24 | n4 << 16 | n2 << 8 | n3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int getGradientRGB(Color[] colorArray, long l, float f) {
        int n;
        long l2 = a ^ 0x7FC30B84E2FDL;
        Color[] colorArray2 = colorArray;
        int[] nArray = new int[colorArray2.length];
        int n2 = Timer.field169();
        Object object = n = 3 & 4;
        try {
            try {
                while (object < colorArray2.length) {
                    int n3 = n++;
                    nArray[n3] = colorArray2[n3].getRGB();
                    object = n;
                    if (n2 != 0) return object;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ColorUtils.a(numberFormatException);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ColorUtils.a(numberFormatException);
        }
        object = ColorUtils.c("z", (Object)nArray, (long)l, (float)f, (long)7481884483576151693L, (long)l2);
        return object;
    }

    public static int transparency(int n, int n2) {
        long l = a ^ 0x14FD2EFC650CL;
        int n3 = n;
        n = n2;
        n2 = n3;
        return n << 24 | (n2 >> 16 & 255) << 16 | (n2 >> 8 & 255) << 8 | n2 & 255;
    }

    public static int interpolateColor(int n, int n2, double d) {
        int n3;
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0xD92FAADBCECL;
                    int n4 = n;
                    float[] fArray = ColorUtils.getRGBA(n4);
                    float[] fArray2 = ColorUtils.getRGBA(n2);
                    double d2 = (double)fArray[2 & 5] + d * (double)(fArray2[3 ^ 3] - fArray[2 & 5]);
                    double d3 = (double)fArray[5 >> 2] + d * (double)(fArray2[4 ^ 5] - fArray[2 ^ 3]);
                    double d4 = (double)fArray[2] + d * (double)(fArray2[2] - fArray[2]);
                    d = (double)fArray[3] + d * (double)(fArray2[3] - fArray[3]);
                    int n5 = Timer.field169();
                    d2 *= 255.0;
                    d3 *= 255.0;
                    d4 *= 255.0;
                    d *= 255.0;
                    try {
                        try {
                            n3 = (int)(Math.round(d) << 24 | Math.round(d2) << 16 | Math.round(d3) << 8 | Math.round(d4));
                            if (n5 == 0) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ColorUtils.a(numberFormatException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ColorUtils.a(numberFormatException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return n3;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Color parseColor(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
        long l = a ^ 0x1A9FEAB6FB64L;
        int n2 = n;
        float f = (float)(n2 >> 24 & 255) / 255.0f;
        float f2 = (float)(n2 >> 16 & 255) / 255.0f;
        float f3 = (float)(n2 >> 8 & 255) / 255.0f;
        float f4 = (float)(n2 & 255) / 255.0f;
        float[] fArray = new float[4];
        fArray[3 & 4] = f2;
        fArray[5 >> 2] = f3;
        fArray[2] = f4;
        fArray[3] = f;
        return fArray;
    }

    public static int transparency(int n, float f) {
        long l = a ^ 0x78600BB8E741L;
        float f2 = f;
        int n2 = n;
        return ColorUtils.transparency(n2, (int)(f2 * 255.0f));
    }

    public static Color transparency(Color color, float f) {
        long l = a ^ 0x48738E301084L;
        float f2 = f;
        Color color2 = color;
        return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), (int)(f2 * 255.0f));
    }

    public static int getGradientRGB(int[] nArray, long l, float f) {
        long l2 = a ^ 0x463839B51C72L;
        float f2 = f;
        int[] nArray2 = nArray;
        l = System.currentTimeMillis() + l;
        f2 = Math.max(360.0f / (0.05f * f2), 1.0f);
        f2 = (float)(l % (long)((int)f2)) / f2 * (float)nArray2.length;
        int n = (int)f2;
        f2 -= (float)n;
        int n2 = nArray2[n];
        int n3 = nArray2[(n + (3 >> 1)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n3, f2);
    }

    public static int blendColors(int[] nArray, float f) {
        long l = a ^ 0x3CF6DC39F5D7L;
        int[] nArray2 = nArray;
        int n = (int)(f *= (float)nArray2.length);
        f -= (float)n;
        int n2 = nArray2[Math.min(n, nArray2.length - (3 & 5))];
        n = nArray2[(n + (3 & 5)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n, f);
    }

    public static int brightness(int n, float f) {
        long l = a ^ 0x5D6E3CA36021L;
        int n2 = n;
        CallSite callSite = ColorUtils.c("z", (int)(n2 >> 16 & 255), (int)(n2 >> 8 & 255), (int)(n2 & 255), null, (long)-1939750350158320673L, (long)l);
        return Color.HSBtoRGB((float)callSite[2 & 5], (float)callSite[4 ^ 5], (float)(callSite[2] * f));
    }

    public static Color getGradient(Color[] colorArray, long l, float f) {
        int n;
        long l2 = a ^ 0x231F1E77A5C0L;
        Color[] colorArray2 = colorArray;
        int[] nArray = new int[colorArray2.length];
        int n2 = n = 5 >> 3;
        try {
            while (n2 < colorArray2.length) {
                int n3 = n++;
                nArray[n3] = colorArray2[n3].getRGB();
                n2 = n;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ColorUtils.a(numberFormatException);
        }
        return new Color((int)ColorUtils.c("z", (Object)nArray, (long)l, (float)f, (long)2371605418614159792L, (long)l2));
    }

    public static void field89(String[] stringArray) {
        field303 = stringArray;
    }

    public static String[] field90() {
        return field303;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6FC8;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/utils/ColorUtils", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            ColorUtils.c[n2] = ColorUtils.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ColorUtils.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6497;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/utils/ColorUtils", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ColorUtils.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ColorUtils.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 40;
            case 2 -> 45;
            case 3 -> 1;
            case 4 -> 54;
            case 5 -> 10;
            case 6 -> 48;
            case 7 -> 63;
            case 8 -> 57;
            case 9 -> 44;
            case 10 -> 3;
            case 11 -> 23;
            case 12 -> 8;
            case 13 -> 43;
            case 14 -> 49;
            case 15 -> 61;
            case 16 -> 34;
            case 17 -> 24;
            case 18 -> 36;
            case 19 -> 56;
            case 20 -> 11;
            case 21 -> 35;
            case 22 -> 52;
            case 23 -> 15;
            case 24 -> 33;
            case 25 -> 16;
            case 26 -> 21;
            case 27 -> 26;
            case 28 -> 30;
            case 29 -> 37;
            case 30 -> 62;
            case 31 -> 59;
            case 32 -> 41;
            case 33 -> 32;
            case 34 -> 60;
            case 35 -> 27;
            case 36 -> 4;
            case 37 -> 20;
            case 38 -> 12;
            case 39 -> 7;
            case 40 -> 46;
            case 41 -> 55;
            case 42 -> 6;
            case 43 -> 2;
            case 44 -> 29;
            case 45 -> 47;
            case 46 -> 50;
            case 47 -> 5;
            case 48 -> 14;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 28;
            case 52 -> 9;
            case 53 -> 38;
            case 54 -> 31;
            case 55 -> 13;
            case 56 -> 19;
            case 57 -> 58;
            case 58 -> 17;
            case 59 -> 22;
            case 60 -> 18;
            case 61 -> 51;
            case 62 -> 42;
            default -> 53;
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
        ColorUtils.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "\u001c\u0017d\u0017~_\u0017\u0018uX\u0003J\u0005\u0002w\u001b";
        objectArray[1] = Long.TYPE;
        ColorUtils.i[1] = "java/lang/Long";
        objectArray[2] = "R4j3\u00112N.ho\u000b&^-#~\f5Xhxi\n+NhNr\u000f(O\u0013yt\u000f4";
        objectArray[3] = Integer.TYPE;
        ColorUtils.i[3] = "java/lang/Integer";
        objectArray[4] = Double.TYPE;
        ColorUtils.i[4] = "java/lang/Double";
        objectArray[5] = "i\b\r:NMb\u0007\u001cu-@w\u0001";
        objectArray[6] = Float.TYPE;
        ColorUtils.i[6] = "java/lang/Float";
        objectArray[7] = "Q\u001e\u0013&H|L\u000bK\u0004\tqT\r";
        objectArray[8] = "h@o*F'tZmv\\3dY&g[ b\u001c}p]>t\u001c\\mY7u";
        objectArray[9] = "}T\u001aL:\bv[\u000b\u0003Z\u0011zW\t_R\u000beX\rYQ\u001ctP\u001cY}\u000by";
        objectArray[10] = "Ms";
        objectArray[11] = "\u0005kW,iT\u0019qUps@\tr\u001eatS\u000f7CgoU\u0003wW,HD\u001emYl|";
        objectArray[12] = Boolean.TYPE;
        ColorUtils.i[12] = "java/lang/Boolean";
        objectArray[13] = Void.TYPE;
        ColorUtils.i[13] = "java/lang/Void";
        objectArray[14] = "q\u001a";
        objectArray[15] = "to";
        objectArray[16] = "a<";
        objectArray[17] = "W!\u0016%75I)\fjQ!N(-%i";
        objectArray[18] = "`\u0018_;/7\u00158T4>xh G371\u0000";
        objectArray[19] = "HT od TN\"3~4DMi\"z<BH3ow%N\b2(8\"NH#.a{pO)%y\"qO\"6^4IB+$d\u0017FU\"";
        objectArray[20] = "@y\u001fW\u0000:Kv\u000e\u0018}\"Xq\u0007Q";
        objectArray[21] = "0 \u0007\u001bkh,:\u0005Gq|<9NVvo:|\u0002\\wyq\u0010\t[}P><\u0001R|o\u001d3\u0013P";
        objectArray[22] = "8{\u000b3\u001c93t\u001a|}78\u007f\u001e&";
        objectArray[23] = "Q6u$udO>ok\u0012e^%b14c";
        objectArray[24] = "DGf\\+\u0013OHw\u0013I\u0010@A";
        objectArray[25] = "\u0003E5tx}\u001dM/;\u0005m\u001d";
        objectArray[26] = "bJ06\u0007\u001do\u0019%cy1\u00049+m#>\u0015sk5\u0018\n>Ko{\u0001\u001b_Ohk\u0002\u0010gK&r\u0013qcL6q\u0018Ig\u0002/`yKa\u001a:e\u0015\u0018&\u0016k\n";
        objectArray[27] = "t\u001azJ\u0016FyIo\u001fha\u0018j[vU\u0013.\u001fc\u001aX@;J";
        objectArray[28] = "\u0015A%y\u0019m\u0018\u00120,gYi>\u0001EZ8OD<)WkZ\u0011";
        objectArray[29] = "?\u0007N._\u0014hBYn'\u0015k\u0001swF\u001cl\u001aVDh0\u0006DEtM@hD\u0014~\u0017z:BHeFB>\fQt'F9\u001cR\u007f\u001fBw\u0005C\u001e\u001bEg\u0006H&\u001f\u000b~\u0017)$\u0019\u0013k\u0012Ew^\u001f:}";
        objectArray[30] = "B<*#3\n\u0015y=cK\u0142{-+a4U\u0019:6b*dJ,3s/\u001e\u0002}slK";
        objectArray[31] = "7%<$\u0006\r:v)qx\u000eg`\u0001u\u0014a0\"2u\u0017\rce>$x";
        objectArray[32] = "\u0016\u0011\u0013#\u0011:\u0017\r\u0013ar\u01f7+QNs\u001f;G\u0002\t\u007fNT";
        objectArray[33] = "M-t*\u0000JJh2)z\u000f!;01\u0004\u0013\u001d1a>\u0007#Lkg%J\u001fF:h&z";
        objectArray[34] = "`*J!\u0003\u0006j{E\"3WtjI;H{bqG%^qdlM_^\u0007gi\u0010cTVhj o]]1m\u001b-\u000f\\i\u0017";
        objectArray[35] = "\tf\u0011\u000e\u0011<\u0005i\u001bXl4\u000b'\f5\u0002/\u0000l\u0016\\\r6V1p";
        objectArray[36] = ")BnSJ`9\u001al\u0010z&G\u0017/D\u0004:{\u001d~K\u0007\n*GxPJ6 \u0016wSz";
        objectArray[37] = ",7?l6_!d*9HtKG\u001e\u001f\u00053,7?l6_!d*9";
        objectArray[38] = "#\n,:Y=y\u00009>?\u01a7\u001cK; \u00039'\ti![C-\u0011+'[9e@k8?";
        objectArray[39] = " $VLm%waA\f\u00157c7W\u0007m\"c3W\u0017dK#`X\u0011z'p'T@\u0015q'7\\\u0013y\"`;\r|/up3^\u0010|2|b1";
        objectArray[40] = "Mrji\u0007]@!\u007f<y~*\u0006@\u0013y\fI,1+\u0015\u0001\u001a9d";
        objectArray[41] = "8`*ht\u00024o >\t\f>*\r>y\u0010Wa%45\u0016l#w5ml";
        objectArray[42] = "(/\u0018F>;'p\u0000HP!4$\u0013_,'2I\u0006\u00071{5'\n\b;-H";
        objectArray[43] = "r\u001dn\u0005%^\u007fN{P[x\u000byD9f\u000b(\u0018wUkX=M";
        objectArray[44] = "\u001ct&7\u0001;H,, a#\u001alL0\u001d@\u0017{f-\u000f;\u0018$~#a";
        objectArray[45] = "j&0'4}=c'gL|> \rX\u0006ZSfi~!|?5.rp\u00139;3u7o6&;,L";
        objectArray[46] = "I?\u001fnGnDl\n;9S9B<\u0015f\u0002I?\u001fnGnDl\n;";
        objectArray[47] = "\u007fz$J\u00156uzf\u0007(*%e]\f\u0016&)l1_Q*x\u0003g\bA\"+o4OMsD9c_E (j$S\u0014O";
        objectArray[48] = "\u007fb\b'Byr1\u001dr<z/'%\u007fAxBaQrQz.2\u0016~\u0000\u0015";
        objectArray[49] = "G =\u0000\u0016\u001aJs(Uh,7UZ\u0001Q\u0011Fg6\f\u0002\u0004\u0013";
        objectArray[50] = "\u0004?\u007f`\u0007=Szh \u007f\u0018z\u0001_\n(\u0016t\u001d\u0018;\u0016bW%coNh@";
        objectArray[51] = "\u0005cD`\u0005\u0017\u0006zZ\u0003P\u0014\u001apXeG5\u0001oXFZ\r\u0004kN\u0003\u0002\u0005\n`\u000fm\u0002T\u0000:5";
        objectArray[52] = "yW\u0002@k+#]\u0017D\r\u038eF\u0016\u0015Z1/}TG[iU";
        objectArray[53] = ">\u00131Xfy3@$\r\u0018JCk\n)\u0018(:Mj\u001at%iX?";
        objectArray[54] = "\u0002:\u000e#\u001a]\u000fi\u001bvd^R\u007f3P.1\u0005=\u0000r\u000b]Vz\f#d";
        objectArray[55] = "9 (G\u0015h4s=\u0012k^KS3\u001c+_N\u0019uE\u0002iku&\u0002\u000e8\u0004#q\u0012\u0006khp6\u001eW\u0004>'&\u0016\u0004hm`*Gknc}-\u0000\u0017a~ut{\u0001c`{4\u0007\u000e~h\"O";
        objectArray[56] = "ga\u0001afwj2\u00144\u0018Q\u001e\u0011-\u001e\u0018&c?Z#t+0*\u000f";
        objectArray[57] = "H\n\u0000tl\\\u001cR\nc\fHN\u001f1pqA\u0018\u0005X\u007fh\u0017Ec_cj\u001cE\nPz<A#";
        objectArray[58] = "=2jHH?7ceKx\u007f7KgI\u0015y\u001bf{[xnme~\u0006Dd<j}6";
        objectArray[59] = ":I'4*7m\f0tR8eO-~*>gZ<i\u0019>gT:\u0004hgj^/h; f\u000f@>l0n\\,m+<?3{:-bnM0e0'\u0003\t~m?6oZ9anY";
        objectArray[60] = "\u007fym\u0017O;uy/Zr'-p\u0014WM#?a,S\u0003:.\u0000(T\u00139%8,\u001a\n(D<+\n\t#|8e\u0013\u0018B";
        objectArray[61] = "A\u0010\u0013ZT/LC\u0006\u000f*\u0007=f4:}\f&`%f\u0017z\u001b\u0015\n\n\u001a)\u000e@";
        objectArray[62] = "\u001e\u00016ct%\u0014\u0001t.I&B\u0005)sIg\u001b\u0007tr7,D\u001a1\u001fp0O\u0012uqpaEHO";
        objectArray[63] = "!q\u001a{c1,\"\u000f.\u001d\u0011U\u0012>\u0010R\u0007U\u0019}z$: 6\u0011ww/u";
        objectArray[64] = "ZFs'\b\u007f\\\u0015%ug'\\\n\u0015q\u0003;Wvq&\u000e+U\u001a\"a\u0002z:";
        objectArray[65] = ";~\ncL\u00006-\u001f62\u0003k;\"%_\u0001`GWa[\u0001i+\u0004&WP\u0006";
        objectArray[66] = "\u0019i\u0011V\u001e?\u0014:\u0004\u0003`\u0016m\u001f;,<\u001a$mO\r\\-H`\u001c\u0018\t";
        objectArray[67] = "\\\u0001FnvZVPImF\u0002\\ZCl&f\u000b\u0002E})\nXEI,F";
        objectArray[68] = "\u000f~@7PpX;Ww(w6:EyHoY5\u001fl\u0013\u001e\bfYgYq\u0007<L<(";
        objectArray[69] = "W }5@c]qr6p$Ftm7\u000b\u0000[awK\u001dbPc'w\u00173_`\u0017{\u001e8\u0006g,9L9^\u001d";
        objectArray[70] = "H*`n\u000bw\u001fow.sv\u001c,H$\u001au\u0010=a\")V;P82\u001fw\u000b4nn\u000f#qik4\u0019#\u001fi:>C\u0019Mof%\u0012!I!\u007f4s#O9j1\u001fp\b5;^";
        objectArray[71] = "(Pi*\u0005?%\u0003|\u007f{\u001cO _\u0016FjrUpzK9g\u0000";
        objectArray[72] = "\u0007P2s\u001d~\u0001\u0003d!r+\n\u000bm \u001fG\n]`2B{\u0000\fo1r'WX5#K!\u0004\u000egL";
        Object[] objectArray2 = objectArray;
        objectArray[73] = ">*UW\u0004\u0007jr_@d\u0004(?dS\u0019\u001an%\r\\\u0000L3C\n@\u0002G3*\u0005YT\u001aU-\u0019[_\u001a<\"\u0000\r\u0002|";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorUtils.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorUtils.h[n] = clazz = Class.forName(i[n]);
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
        Field field = ColorUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ColorUtils.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorUtils.a(clazz3, string2, clazz2)) != null) {
                    ColorUtils.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorUtils.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorUtils.b(1609842961756679L, 0L);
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
        Method method = ColorUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ColorUtils.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorUtils.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorUtils.b(1609842961756679L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorUtils.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorUtils.b(1609842961756679L, 0L);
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
            if (c == 'W' || c == '\u00c5' || c == '\u00e1' || c == 'O') {
                field = ColorUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ColorUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

