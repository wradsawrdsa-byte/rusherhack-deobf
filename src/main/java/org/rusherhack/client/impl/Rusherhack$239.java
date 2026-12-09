/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$239
/* [decompilation] original superclass was java.lang.Enum */ {
    public final NumberSetting<Double> accelerationSpeed;
    public static final /* enum */ Rusherhack$239 FIREWORK;
    public final NumberSetting<Double> accelerationMaxSpeed;
    private static final /* synthetic */ Rusherhack$239[] string47;
    public static final /* enum */ Rusherhack$239 BOOST;
    public static final /* enum */ Rusherhack$239 PACKET;
    public static final /* enum */ Rusherhack$239 CONTROL;
    public static final /* enum */ Rusherhack$239 PITCH_PILOT;
    public static final /* enum */ Rusherhack$239 OFF;
    public static final /* enum */ Rusherhack$239 BOUNCE;
    public final BooleanSetting acceleration;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    private Rusherhack$239(double d, double d2) {
        Rusherhack$239 enum_99D23D;
        long l = a ^ 0x2188AE99EB66L;
        int n2 = n;
        Rusherhack$239 enum_99D23D2 = enum_99D23D = this;
        Rusherhack$239 enum_99D23D3 = enum_99D23D;
        long unused0 = 0x137D674CEEDDA6EFL ^ l;
        long unused1 = 0x5769BFB39186B725L ^ l;
        enum_99D23D2.acceleration = new BooleanSetting("Acceleration", "Acceleration", (2 & 5) != 0);
        Rusherhack$239 enum_99D23D4 = enum_99D23D;
        long unused2 = 0x76D13B1CC065E429L ^ l;
        long unused3 = 0x548FD6E571DEFC5FL ^ l;
        enum_99D23D3.accelerationSpeed = new NumberSetting<Double>("Get to a higher speed faster", "Acceleration factor", d, 0.01, 1.0).incremental(0.1);
        Rusherhack$239 enum_99D23D5 = enum_99D23D;
        long unused4 = 0x272400B66DAF7078L ^ l;
        enum_99D23D2.accelerationMaxSpeed = new NumberSetting<Double>("MaxSpeed", d2, 1.0, 10.0).incremental(0.1);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = enum_99D23D.accelerationSpeed;
        settingArray[3 & 5] = enum_99D23D.accelerationMaxSpeed;
        enum_99D23D2.acceleration.addSubSettings(settingArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$239 valueOf(String string) {
        long l = a ^ 0x227D3976ABFL;
        return (Rusherhack$239)((Object)Rusherhack$239.c("\u00dc", Rusherhack$239.class, (Object)string, (long)8411146534427448120L, (long)l));
    }

    public static Rusherhack$239[] values() {
        long l = a ^ 0x2BC8A0E5EAEL;
        return (Rusherhack$239[])string47.clone();
    }

    private static /* synthetic */ Rusherhack$239[] field460() {
        long l = a ^ 0x567A40F77442L;
        Rusherhack$239[] enum_99D23DArray = new Rusherhack$239[7];
        enum_99D23DArray[3 >> 2] = CONTROL;
        enum_99D23DArray[3 >> 1] = FIREWORK;
        enum_99D23DArray[2] = BOOST;
        enum_99D23DArray[3] = PACKET;
        enum_99D23DArray[4] = BOUNCE;
        enum_99D23DArray[5] = PITCH_PILOT;
        enum_99D23DArray[6] = OFF;
        return enum_99D23DArray;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFA1;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$239", exception);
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
            Rusherhack$239.c[n2] = Rusherhack$239.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$239.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$239" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5665;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$239", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$239.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$239.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$239" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 58;
            case 1 -> 47;
            case 2 -> 55;
            case 3 -> 44;
            case 4 -> 7;
            case 5 -> 24;
            case 6 -> 50;
            case 7 -> 21;
            case 8 -> 41;
            case 9 -> 1;
            case 10 -> 35;
            case 11 -> 9;
            case 12 -> 39;
            case 13 -> 42;
            case 14 -> 13;
            case 15 -> 49;
            case 16 -> 29;
            case 17 -> 43;
            case 18 -> 14;
            case 19 -> 46;
            case 20 -> 33;
            case 21 -> 16;
            case 22 -> 36;
            case 23 -> 48;
            case 24 -> 15;
            case 25 -> 6;
            case 26 -> 12;
            case 27 -> 23;
            case 28 -> 30;
            case 29 -> 18;
            case 30 -> 60;
            case 31 -> 40;
            case 32 -> 2;
            case 33 -> 8;
            case 34 -> 0;
            case 35 -> 62;
            case 36 -> 31;
            case 37 -> 32;
            case 38 -> 34;
            case 39 -> 10;
            case 40 -> 3;
            case 41 -> 53;
            case 42 -> 28;
            case 43 -> 56;
            case 44 -> 63;
            case 45 -> 38;
            case 46 -> 37;
            case 47 -> 61;
            case 48 -> 19;
            case 49 -> 4;
            case 50 -> 54;
            case 51 -> 25;
            case 52 -> 52;
            case 53 -> 57;
            case 54 -> 11;
            case 55 -> 51;
            case 56 -> 59;
            case 57 -> 27;
            case 58 -> 22;
            case 59 -> 20;
            case 60 -> 17;
            case 61 -> 5;
            case 62 -> 45;
            default -> 26;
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
        Rusherhack$239.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "F\u0002d^<ZZ\u0018f\u0002&NJ\u001b-\u0013\"FL\u001ew^'BY\u001c-\u01a6";
        objectArray[1] = "j\u000fs\b\u0019\u0018C6o\u0012\u001bDY\"\u007f\u0011PU]*y\u0014\n\u0018X.l\u0016P\u01e0\n";
        objectArray[2] = "?\u001aQM?&#\u0000S\u0011%23\u0003\u0018\u0000\"!5FX\f9:6\u0001U\u00029:?\u0006\u0018\u00174#5Fx\f9:6\u0001U\u00029:?\u0006";
        objectArray[3] = "B\fnz\u0011uI\u0003\u007f5lmZ\u0004v|";
        objectArray[4] = "\u001c/~0\u0000v\u00005|l\u001ab\u001067}\u001dq\u0016slj\u001bo\u0000sMw\u001ff\u0001";
        objectArray[5] = "+\"g\t\u0017` -vF|b4.";
        objectArray[6] = "\"x<6l\u0012)w-y\u0001\u0012)j9";
        objectArray[7] = "\u001e&-Nuz7\u001f1Tw&-\u000b!W<7)\u0003'Rfz,\u00072P<\u0182~";
        objectArray[8] = "\u0013\u000fo]\u0014n\u000f\u0015m\u0001\u000ez\u001f\u0016&\u0010\ti\u0019S{\u0016\u0012o\u0015\u0013o]$t\u0013\u0011m\u0012\bH\u0019\t|\u001a\b|";
        objectArray[9] = "rZ\t5\u0019Pn@\u000bi\u0003D~C@x\u0004Wx\u0006\u001d~\u001fQtF\t58@i\\\u0007u\f";
        objectArray[10] = "\u000f\u0006X\u001e\u0017j&?D\u0004\u00156<+T\u0007^';8RB\u0003! >^\u0002\u0017j\u0007/C\u0018\u0019*3q";
        objectArray[11] = Void.TYPE;
        Rusherhack$239.i[11] = "java/lang/Void";
        objectArray[12] = "]2\u0000 _yV=\u0011o5zB1\u001a$";
        objectArray[13] = Double.TYPE;
        Rusherhack$239.i[13] = "java/lang/Double";
        objectArray[14] = "ld'qA}p~%-[i`}n<\\zf83:G|jx'q}}nt%-`mwb)1T";
        objectArray[15] = "~\u00049\u0019\f\u0011u\u000b(V`\u0012{\t*\u0019L";
        objectArray[16] = Boolean.TYPE;
        Rusherhack$239.i[16] = "java/lang/Boolean";
        objectArray[17] = "_i^\u000bsMTfOD\u0012C_mK\u001e";
        objectArray[18] = "!\u0007Y\b\u0004%y\u001bL9&\u0002\u0000;m~)E!\u0007Y\b\u0004%y\u001bL";
        objectArray[19] = "\u0002\u0016j[l\u0004Z\n\u007fjl\u000f\u000e\u001b`\u0007\u007f\r\u0019\u0017c\f\u0005Y\u0003\u001ff\u0018u\u0002\nIa";
        objectArray[20] = "!Top?\u0012yHzA\u0011<\b4f!8C/T>=-";
        objectArray[21] = "'\\\"\u000f\fBy\u0011*T=TuL\u0012OWft\\5S[Rb v\f[_f\u0010;MEB\u0019\u001f1]@D(^.@\u0001=";
        objectArray[22] = "^i\u00104D,U(E!4;\u0007q\\5s+n$\u0018;O8\u0004zJ<NE^i\u00104D,U(E!4";
        objectArray[23] = "t#,QuW,?9`\u04557/=%\u001c,\u0006q1.\u0012\u001c";
        objectArray[24] = "m.\u0016]?c52\u0003l\u0183\u000360\u001f\u0010f2h<\u0014\u001e";
        objectArray[25] = "\u007fOz\u001c8$'So-8/sBp@+-dNsK\n<uBx-8y&K}NnzqT";
        objectArray[26] = "q:\u000eA^&)&\u001bp^-}7\u0004\u001dM/j;\u0007\u0016r/f\u0001\u0018\u001dZ*\u00163]NS/ue^\u0019L";
        objectArray[27] = "T\u0003X7\u00152\\\u000e\u0016ijtT\u001a\u0014?-d=\u0014Yn\u001b0^\u0017\u000b\"\u0011\nT\u0003X7\u00152\\\u000e\u0016ij";
        objectArray[28] = "gkx\u00029V1h/\u001dPTh=<\u000b5Xh*/\u0002P\u000475=\u001b:Ze2<f9\b02/\u0005o\u000bg-F";
        objectArray[29] = "\u0014\u0012O\r\u0000<L\u000eZ<1\u001d/9ak1\u001d75}<\u000e<\u001dCH\\V \b";
        objectArray[30] = "p3?'\u0007\f(/*\u00166%\\\u0010\u001cJn\u000bw=`\u007f\u000eSk(";
        objectArray[31] = "`C:[&U8\u0010{\u0016J\u001aY\u0014~\b1\tfM|\u0016z6c\u0015'\u0011u\t:\u00179ZJ";
        objectArray[32] = "\u0019=+\f6c^gvTF\u007fLd;Z\u0001o%<+NvdT<8\u0007+\u0001\u001f;$Ly>F9:\u0007F=\u0018m}G$zB0%7";
        objectArray[33] = "*Z+\u001d-CrF>,\u000ed\u0010|\u000eaDD-TtE$\u001c1A";
        objectArray[34] = "\u00021yv\u0014\u001cZ-lG7;\"\nKG\u001a\u001c\u000b`~'B\u0000\u001e";
        objectArray[35] = "B\u0000&Ezs\u001a\u001c3t]R\u007f-\u00173IP%\u0007(\u001a\"zE_4\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "Z\u001fE\u001a@Y\u000fI]\r \u0014a\u001a\u001b\u0002[\u0007^C\u0019\u001c\u00108[\u001bB\u001b\u001f\u0007\u0002\u0019\\P ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$239.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$239.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Rusherhack$239.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$239.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$239.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$239.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$239.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$239.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$239.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$239.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$239.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$239.b(1247266956409400L, 0L);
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
        Method method = Rusherhack$239.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$239.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$239.a(l, l2);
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
                clazz3 = Rusherhack$239.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$239.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$239.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$239.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$239.b(1247266956409400L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$239.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$239.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$239.b(1247266956409400L, 0L);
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
            if (c == '\u00ce' || c == 'y' || c == '\u00c2' || c == '\u00d5') {
                field = Rusherhack$239.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$239.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$239.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$239" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$239.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$239.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$239.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

