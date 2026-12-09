/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class HudElement$SnapPoint
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ HudElement$SnapPoint TOP_RIGHT;
    private static final /* synthetic */ HudElement$SnapPoint[] field468;
    public final double x;
    public static final /* enum */ HudElement$SnapPoint BOTTOM_LEFT;
    public static final /* enum */ HudElement$SnapPoint BOTTOM_RIGHT;
    public static final /* enum */ HudElement$SnapPoint TOP_CENTER;
    public final double y;
    public static final /* enum */ HudElement$SnapPoint TOP_LEFT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static HudElement$SnapPoint valueOf(String string) {
        long l = a ^ 0x154423E4A244L;
        return (HudElement$SnapPoint)((Object)HudElement$SnapPoint.a("U", HudElement$SnapPoint.class, (Object)string, (long)626628081914059180L, (long)l));
    }

    public static HudElement$SnapPoint[] values() {
        long l = a ^ 0x3E864BB2BCEEL;
        return (HudElement$SnapPoint[])field468.clone();
    }

    private static /* synthetic */ HudElement$SnapPoint[] invoke137() {
        long l = a ^ 0x7D8B37E9EF72L;
        HudElement$SnapPoint[] hudElement$SnapPointArray = new HudElement$SnapPoint[5];
        hudElement$SnapPointArray[2 & 5] = TOP_LEFT;
        hudElement$SnapPointArray[2 ^ 3] = TOP_CENTER;
        hudElement$SnapPointArray[2] = TOP_RIGHT;
        hudElement$SnapPointArray[3] = BOTTOM_LEFT;
        hudElement$SnapPointArray[4] = BOTTOM_RIGHT;
        return hudElement$SnapPointArray;
    }

    private HudElement$SnapPoint(double d, double d2) {
        HudElement$SnapPoint hudElement$SnapPoint;
        int n2 = n;
        HudElement$SnapPoint hudElement$SnapPoint2 = hudElement$SnapPoint = this;
        hudElement$SnapPoint2.x = d;
        hudElement$SnapPoint2.y = d2;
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 34;
            case 2 -> 33;
            case 3 -> 23;
            case 4 -> 29;
            case 5 -> 31;
            case 6 -> 37;
            case 7 -> 19;
            case 8 -> 2;
            case 9 -> 42;
            case 10 -> 28;
            case 11 -> 41;
            case 12 -> 39;
            case 13 -> 27;
            case 14 -> 16;
            case 15 -> 5;
            case 16 -> 35;
            case 17 -> 12;
            case 18 -> 62;
            case 19 -> 7;
            case 20 -> 46;
            case 21 -> 63;
            case 22 -> 1;
            case 23 -> 53;
            case 24 -> 58;
            case 25 -> 6;
            case 26 -> 38;
            case 27 -> 0;
            case 28 -> 47;
            case 29 -> 57;
            case 30 -> 40;
            case 31 -> 20;
            case 32 -> 17;
            case 33 -> 13;
            case 34 -> 26;
            case 35 -> 11;
            case 36 -> 61;
            case 37 -> 21;
            case 38 -> 55;
            case 39 -> 10;
            case 40 -> 22;
            case 41 -> 25;
            case 42 -> 51;
            case 43 -> 36;
            case 44 -> 52;
            case 45 -> 8;
            case 46 -> 24;
            case 47 -> 32;
            case 48 -> 3;
            case 49 -> 54;
            case 50 -> 50;
            case 51 -> 43;
            case 52 -> 9;
            case 53 -> 18;
            case 54 -> 14;
            case 55 -> 48;
            case 56 -> 60;
            case 57 -> 59;
            case 58 -> 56;
            case 59 -> 49;
            case 60 -> 30;
            case 61 -> 44;
            case 62 -> 45;
            default -> 15;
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
        HudElement$SnapPoint.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "y\u0018nyUGe\u0002l%OSu\u0001'4K[s\u0004}yFB\u007fDo2FFc\u0018lyOGrDA\"Cwz\u000fd2IF29g6Wby\u0003g#";
        objectArray[1] = "1&e\u0001\u001fX-<g]\u0005L=?,L\u0002_;zw[\u0004A-zRN\u0004_";
        objectArray[2] = "\u0003\u0017`)s4\b\u0018qf\u000e,\u001b\u001fx/";
        objectArray[3] = "\u00136\u001d\u0018\u0017x:\u000f\u0001\u0002\u0015$ \u001b\u0011\u0001^5$\u0013\u0017\u0004\u0004x)\n\u001bD\u00163)\u000e\u0007\u0018\u0015x \u000f\u0016D8#,?\u001e\u000f\u001d3&\u000eV9\u001e78*\u001d\u0003\u001e\"s";
        objectArray[4] = "Hoj2VeTuhnLqDv#\u007fHyBsy2E`N3xu\nUKx`yJde|~y";
        objectArray[5] = "eQOF~en^^\t\u0015gz]";
        objectArray[6] = "5+?\u0013Qh>$.\\<h>9:";
        objectArray[7] = "4\u0016M\u001a\u0013\u000f\u001d/Q\u0000\u0011S\u0007;A\u0003ZB\u00033G\u0006\u0000\u000f\u000e*KF\u0012D\u000e.W\u001a\u0011\u000f\u0007/FF<T\u000b\u001fN\r\u0019D\u0001.\u0006;\u001a@\u001f\nM\u0001\u001aUT";
        objectArray[8] = "\u001ei\r6 \b\u0015f\u001cyA\u0006\u001em\u0018#";
        objectArray[9] = "\u0001\u0012x\u0012\u0005o\u000f\u0006c}\u0016\u0012_\u0003=\u001e\u0007sV[\u007fG:+\u0006Zg@[\"^\u0018>}";
        objectArray[10] = "dz|XU\u001d{rn){dYD]hhc]\u0013b@\\Rs-}HN";
        objectArray[11] = "#i\u0015/\u007f\f<a\u0007^\u05712{1S3=[&iQf\r";
        objectArray[12] = "CIc}ka\\Aq\fS\u0018z|_IN\u0005goXP\u0019:O[i~'%GI";
        objectArray[13] = " \u00133d@o$\u001bz()jr\u0006wxnz\u001b^p+Wy#RihJ\u0014\"\u00023v\u0014u+Zq/)/j[{|R+b\u00127\u0015";
        objectArray[14] = "d)9\u0018]R{!+is+Y\u0017\u0006$a0\u0001%+\u0012^\u001e?:#\u0000";
        objectArray[15] = "\u000ep\u0007\u0016yM\u0011x\u0015g\u044dsV(A\n;\u001a\u000bpC_";
        objectArray[16] = "\u001bt\u0014\rhH\u0004|\u0006|P1\"A(9M23S3|\u007f\u001f\u0005l\u001dB`\u0017\u0017";
        objectArray[17] = "l@\u0000\u0016/vsH\u0012g\u0001\u000fQ~0*\u001b\u0014Ds{\u000243x[E\u001d<!";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "9`R0\u0005(\u007fjV`>y\u0003(Od]hb!\u0017&\u0004U:q\u0016>\u000343)Tg>";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HudElement$SnapPoint.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                HudElement$SnapPoint.b[n] = clazz = Class.forName(c[n]);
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
        Field field = HudElement$SnapPoint.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HudElement$SnapPoint.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = HudElement$SnapPoint.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = HudElement$SnapPoint.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudElement$SnapPoint.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudElement$SnapPoint.a(clazz3, string2, clazz2)) != null) {
                    HudElement$SnapPoint.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudElement$SnapPoint.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudElement$SnapPoint.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudElement$SnapPoint.b(572478667495301L, 0L);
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
        Method method = HudElement$SnapPoint.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HudElement$SnapPoint.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = HudElement$SnapPoint.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = HudElement$SnapPoint.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudElement$SnapPoint.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudElement$SnapPoint.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudElement$SnapPoint.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudElement$SnapPoint.b(572478667495301L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudElement$SnapPoint.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudElement$SnapPoint.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudElement$SnapPoint.b(572478667495301L, 0L);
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
            if (c == '\u00c9' || c == '\u00e1' || c == '\u00a4' || c == 'w') {
                field = HudElement$SnapPoint.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HudElement$SnapPoint.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HudElement$SnapPoint.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement$SnapPoint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HudElement$SnapPoint.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

