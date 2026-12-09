/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_304;
import net.minecraft.class_746;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.GlobalsImpl9;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AntiAFK;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$183
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$183 JUMP;
    public final Runnable action;
    public static final /* enum */ Rusherhack$183 SWING;
    public static final /* enum */ Rusherhack$183 BARITONE;
    public static final /* enum */ Rusherhack$183 ROTATE;
    public static final /* enum */ Rusherhack$183 STATS;
    private static final /* synthetic */ Rusherhack$183[] field227;
    public static final /* enum */ Rusherhack$183 SNEAK;
    public static final /* enum */ Rusherhack$183 MOVE;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    private static /* synthetic */ Rusherhack$183[] field556() {
        long l = a ^ 0x7B9F0D8E5440L;
        Rusherhack$183[] enum_2D1035Array = new Rusherhack$183[7];
        enum_2D1035Array[3 & 4] = JUMP;
        enum_2D1035Array[4 ^ 5] = SWING;
        enum_2D1035Array[2] = ROTATE;
        enum_2D1035Array[3] = SNEAK;
        enum_2D1035Array[4] = MOVE;
        enum_2D1035Array[5] = STATS;
        enum_2D1035Array[6] = BARITONE;
        return enum_2D1035Array;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$183[] values() {
        long l = a ^ 0x1921D0949041L;
        return (Rusherhack$183[])field227.clone();
    }

    public static Rusherhack$183 valueOf(String string) {
        long l = a ^ 0x5B01EC146DFBL;
        return (Rusherhack$183)((Object)Rusherhack$183.c("\u00f5", Rusherhack$183.class, (Object)string, (long)-4004858230161613915L, (long)l));
    }

    private static /* synthetic */ void lambda$static$1() {
        long l = a ^ 0x4D82EE228A15L;
        Globals.mc.field_1724.method_6104(class_1268.field_5808);
    }

    private static /* synthetic */ void lambda$static$6() {
        long l = a ^ 0x121856D576CBL;
        try {
            if (RusherhackImpl49.field173) {
                GlobalsImpl9.field242();
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$183.a(class_1512);
        }
    }

    private static /* synthetic */ void lambda$static$4() {
        long l = a ^ 0x3036F7473AF6L;
        AntiAFK.invoke42.get(new Random().nextInt(AntiAFK.invoke42.size())).method_23481((4 ^ 5) != 0);
        AntiAFK.field618.reset();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void lambda$static$0() {
        block5: {
            class_746 class_7462;
            block4: {
                long l = a ^ 0x651D3BC16D4AL;
                int n = RusherhackImpl33.field535();
                try {
                    try {
                        class_7462 = Globals.mc.field_1724;
                        if (n == 0) break block4;
                        if (!class_7462.method_24828()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$183.a(class_1512);
                    }
                    class_7462 = Globals.mc.field_1724;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$183.a(class_1513);
                }
            }
            class_7462.method_6043();
        }
    }

    private static /* synthetic */ void lambda$static$2() {
        long l = a ^ 0x467B12D497E4L;
        Globals.mc.field_1724.method_36456(Globals.mc.field_1724.method_36454() + (float)(-180 + new Random().nextInt((int)360)));
    }

    private static /* synthetic */ void lambda$static$3() {
        boolean bl;
        class_304 class_3042;
        block4: {
            block5: {
                long l = a ^ 0x789EA01CD863L;
                int n = RusherhackImpl33.field192();
                try {
                    try {
                        class_3042 = Globals.mc.field_1690.field_1832;
                        bl = Globals.mc.field_1690.field_1832.method_1434();
                        if (n != 0) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$183.a(class_1512);
                    }
                    bl = (4 ^ 5) != 0;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$183.a(class_1513);
                }
            }
            bl = false;
        }
        class_3042.method_23481(bl);
    }

    private Rusherhack$183(Runnable object) {
        Rusherhack$183 enum_2D1035 = object2;
        Object object2 = object;
        object = enum_2D1035;
        ((Rusherhack$183)((Object)object)).action = object2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xD4;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$183", exception);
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
            Rusherhack$183.c[n2] = Rusherhack$183.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$183.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$183" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x588C;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$183", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$183.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$183.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$183" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 25;
            case 1 -> 16;
            case 2 -> 14;
            case 3 -> 49;
            case 4 -> 38;
            case 5 -> 4;
            case 6 -> 22;
            case 7 -> 23;
            case 8 -> 60;
            case 9 -> 3;
            case 10 -> 27;
            case 11 -> 32;
            case 12 -> 19;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 6;
            case 16 -> 20;
            case 17 -> 2;
            case 18 -> 48;
            case 19 -> 43;
            case 20 -> 44;
            case 21 -> 1;
            case 22 -> 18;
            case 23 -> 61;
            case 24 -> 28;
            case 25 -> 46;
            case 26 -> 59;
            case 27 -> 53;
            case 28 -> 29;
            case 29 -> 36;
            case 30 -> 31;
            case 31 -> 63;
            case 32 -> 51;
            case 33 -> 13;
            case 34 -> 40;
            case 35 -> 37;
            case 36 -> 41;
            case 37 -> 5;
            case 38 -> 24;
            case 39 -> 52;
            case 40 -> 54;
            case 41 -> 42;
            case 42 -> 50;
            case 43 -> 7;
            case 44 -> 45;
            case 45 -> 39;
            case 46 -> 9;
            case 47 -> 47;
            case 48 -> 26;
            case 49 -> 62;
            case 50 -> 56;
            case 51 -> 34;
            case 52 -> 17;
            case 53 -> 8;
            case 54 -> 0;
            case 55 -> 10;
            case 56 -> 58;
            case 57 -> 11;
            case 58 -> 57;
            case 59 -> 21;
            case 60 -> 15;
            case 61 -> 12;
            case 62 -> 35;
            default -> 33;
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
        Rusherhack$183.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "s:xK9$o z\u0017#0\u007f#1\u0006'8y&kK*!ufm\u0000%5y:17.?x-m&$?h-g\u0011";
        objectArray[1] = "p_Xdb>{PI+\u001f&hW@b";
        objectArray[2] = "5p/\u001ed{)j-B~o9ifSzg?l<\u001e\u007fc*nf\u02f1";
        objectArray[3] = "oq4\u0001\u0003VFH(\u001b\u0001\n\\\\8\u0018J\u001bXT>\u001d\u0010V]P+\u001fJ\u02b9\u000f";
        objectArray[4] = "#\nj'?/?\u0010h{%;/\u0013#j!3)\u0016y'$7<\u0014#\u0175";
        objectArray[5] = "!^!#)s=D#\u007f3g-Ghn7o+B2#2k>@h\u0371";
        objectArray[6] = Integer.TYPE;
        Rusherhack$183.i[6] = "java/lang/Integer";
        objectArray[7] = "6G?Y:I6G(\u00056F,\f(\u001b6S+}xFg";
        objectArray[8] = "U\u0010Z\u0019\nQU\u0010ME\u0006^O[M[\u0006KH*\u0019\u0003Q";
        objectArray[9] = "\u0018\bF=\u001b\u0006\u0018\bQa\u0017\t\u0002CQ\u007f\u0017\u001c\u00052\u0003&G";
        objectArray[10] = Boolean.TYPE;
        Rusherhack$183.i[10] = "java/lang/Boolean";
        objectArray[11] = Void.TYPE;
        Rusherhack$183.i[11] = "java/lang/Void";
        objectArray[12] = "~xlpsLbbn,iXra%=mPtd\u007fp`Ix$L2n[pfx";
        objectArray[13] = "\u001d?&V\u000bU\u001d?1\n\u0007Z\u0007t1\u0014\u0007O\u0000\u0005cJP\u0004";
        objectArray[14] = "x\u0013\u001fJ?%x\u0013\b\u00163*bX\b\b3?e)]Wf";
        objectArray[15] = "O\u001fB\u001b4\u000eS\u0005@G.\u001aC\u0006\u000bV*\u0012E\u0003Q\u001b/\u0016P\u0001\u000b\u0157";
        objectArray[16] = "\u001a7\u0012r]\t\u0006-\u0010.G\u001d\u0016.[?C\u0015\u0010+\u0001r\u0470";
        objectArray[17] = "$N\\<\u0003E8T^`\u0019Q(W\u0015q\u001dY.RO<\u0018];P\u0015\u019e";
        objectArray[18] = "Ai\u00118\u0013`_a\u000bwq|X|";
        objectArray[19] = "\u0010=J\u0013\u001cR\u001b2[\\}\\\u00109_\u0006";
        objectArray[20] = "-\u0016\u007f5,Y-\u0016hi V7]hw C0,8+u";
        objectArray[21] = "5T\u0011\u0002<y)N\u0013^&m9MXO!~?\b\u0003X'`)\b\"E#i(";
        objectArray[22] = "e\u0007\u007fB0({\u000fe\rL<a\u0002fN";
        objectArray[23] = "\u0019F]\u0014@I0\u007fA\u000eB\u0015*kQ\r\t\u0004.cW\bSI+gB\n\t\u02a6y";
        objectArray[24] = "k/%Ol:` 4\u0000\u00078t#";
        objectArray[25] = "o\u0016O\u001b4*d\u0019^TY*d\u0004J";
        objectArray[26] = Float.TYPE;
        Rusherhack$183.i[26] = "java/lang/Float";
        objectArray[27] = "e\u001dQO\u0004Ze\u001dF\u0013\bU\u007fVF\r\b@x'\u0016P\\";
        objectArray[28] = "\n#N7?\fI;B)_\u027136_+2\fU4N72";
        objectArray[29] = "\u0017]<k?CBQ-\nj3\u000bU<:|JNU?\n>R\u001d\u0004hs{R\u001e4";
        objectArray[30] = "x\u0000KxrS\u007f\u0017_w\u0017Z%\u0013]f@\r{D\u0005\n*M5\u0000Ff/\u0004u\u0007";
        objectArray[31] = "\u007f\b8\u00152H<\u00104\u000bR_FL#\u0005/Fw\u0018.T26x\u0018(\u0019\"\u0007,\u0015y\u0004R";
        objectArray[32] = "\u0015a\u0011bPPVy\u001d|0ujV)P0\u0017Vj\u0011sNTNf\u000f";
        objectArray[33] = "|,B\u0000Dv,rD[:\u0217\u0017.\u001cRH7r+YXA";
        objectArray[34] = "Qirk\u007frT,xbCl\\&p\u0019\u007fqY3#)>tX$\u001d";
        objectArray[35] = "2cm\u001ar;la0Y\u0010\u0195\t'kOw{9fnN`E";
        objectArray[36] = "eU_9&;`\u001c\u001f>Y25PN 5\u0000b\u0010\u001e}iWgM\\53'>\u0016H5Y";
        objectArray[37] = "q\u0015c\\$\u0005~\u0011i\nO\u0253\u0018@3\u001c1\u0018\u007f\rf\u001cv}";
        objectArray[38] = "m$\u0014\u0010\u001aN.<\u0018\u000ezk\u000b\u001f#.z\t./\u0014\u0001\u0004J6#\n";
        objectArray[39] = "\u000e%\u001a{^l\u0010c\u001fpgy\u0007y\u001ey in}\u0004{\u001ca\u001fg\u001a+Y\u0007\u0016|\r$]~S|\u000e\u0014\u0007?\u0017rZ\u007f\u0019y\u0012yc";
        objectArray[40] = "\u001b?qSC>\u001ev1T<7K:`JP\u0005\u0018\u007f8\u0011<cDxa\\Em_}l-\fmZ8eJA8Z\u007f\u0000";
        objectArray[41] = "bt\u001c95)g{G`R!a0\u0010'Rk37\u0003>5&f7D[";
        objectArray[42] = "M%<\"]_\u0013'aa?\u04ecva:wX\u001fF ?vO!";
        objectArray[43] = "So0\u0010\u0012\u001eFa7\u0013qES~5\u0012\u001dw\u0007>nIq\u001f_p'\u001f\u0001F\u0004d'u";
        objectArray[44] = "\u001cj6-S<_r:33\u0000xU\u001f\\\n8Ta'\"I X\u007f";
        objectArray[45] = "U8\u007fMn\u001b\u0016 sS\u000e/%\u0018O`I#!B7F\u007f\u0014\f<t^s\n";
        objectArray[46] = "pW~sJ43Orm*\u0010\u000eqF^gJpW~sJ43Orm";
        objectArray[47] = "}i0]5\u000fx,:T\t\u0005|(_\u0013o\u000evjoRj\u000faT3So\tz2eO3U\u0011";
        objectArray[48] = "\u0002>2tQ\b\u0007wrs.\n^*'fy_\u000e{\u007f\nGYX%}1G\u0002@*";
        objectArray[49] = "'\rgr#7)\u0016b\u007fR w\u0002=\u007f\u0005s&Wi\u0013c,(\u000e(jm7-\u0003";
        objectArray[50] = "&@5D\u0014/!W!Kq&{S#Z&q$\u000f\u007f6\u00107 \u0006!X\b3wU";
        objectArray[51] = "gP,(b\b$H 6\u0002\u049c^E=4o\b8G,(ov";
        objectArray[52] = "\u001c@\u0005'q4\u0019\tE \u000e=LE\u0014>b\u000f\u001a\u0007Hd2X@XJ9e(]\u0003N8\u000e";
        objectArray[53] = "ny\b\u0016\u001c^n\"\u0010\u0019\"\u0000j8\u000f\u0013N2;yPO\u001ae\u007f%\u0001D\u0018\u001c:%\u0002t\u0012Z{:\n\u0013_\u000f{}o";
        objectArray[54] = "{\u001b\u000b\u0005\u0001VlJH\u0014x\u0189\u0011\u001a[\u001b\nXaC\u0000\u000f\n";
        objectArray[55] = "cUu\u00153P My\u000bSk\u001dqIdjT+^d\u001a)L'@";
        objectArray[56] = "[nz? \u000b^':8_\u0002\u000bkk&30])7|ag\u0007v5!4\u0017\u001a-1 _WYku$8\u001a\fk2A";
        objectArray[57] = "St\u0005E\u0014\u0016V=EBk\u001f\u0003q\u0014\\\u0007-P5H\u0000kJQq\n^\f\u0007\u0004qM;";
        objectArray[58] = "9>>\u001c2j:\";JN\u0132\u0002+ O~!{n LNcc=q\u001b7&c>A";
        objectArray[59] = "a\u0011[t[1y\u0015\f'=1a\u0003\u0005 jf0U[LP2e\u000b\u0002rE<b\b";
        objectArray[60] = "hzh\u001as\n}to\u0019\u0010Qhkm\u0018|c?,1O)4:v\u007f\rzDc-k\r\u0010\u0004:ks\u001awIok4\u007f";
        objectArray[61] = "G\u001aBo\u0013I\u0005QIicB\u001c`\u0011x\u0011U\u0012\u0007\u0016o\u0005Z";
        objectArray[62] = "q,d\u0001,3!rbZR\u0522\u001a,8]0)h)7\u0006i";
        objectArray[63] = "\u0012PE\u0013j\u001f@\fF\u0014\f\b\u0011FY3j\u0012|\nC\u0016kPLKF\u0017|n@PA\u00152^\u0001U@\u0002\f";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "P\u001abEgF\u0013\u0002n[\u0007c5)Oo\u0007\u0001\u0013\u0011bTyB\u000b\u001d|";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$183.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$183.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Rusherhack$183.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$183.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$183.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$183.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$183.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$183.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$183.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$183.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$183.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$183.b(1403938299767263L, 0L);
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
        Method method = Rusherhack$183.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$183.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$183.a(l, l2);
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
                clazz3 = Rusherhack$183.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$183.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$183.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$183.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$183.b(1403938299767263L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$183.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$183.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$183.b(1403938299767263L, 0L);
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
            if (c == 'P' || c == 'T' || c == 'g' || c == 'J') {
                field = Rusherhack$183.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$183.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$183.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$183" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$183.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$183.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$183.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

