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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElement$2 {
    public static final /* synthetic */ int[] $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(-7989272669338383980L, -556339609646599308L, MethodHandles.lookup().lookupClass()).a(51482142887478L) ^ 0x55C3B18EF719L;
        a = new Object[14];
        b = new String[14];
        ShortListHudElement$2.a();
        $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment = new int[((CallSite)ShortListHudElement$2.a("j", (long)-6979234287405523940L, (long)l)).length];
        try {
            ShortListHudElement$2.a("\u00f8", (long)-6979377793572473373L, (long)l)[ShortListHudElement$2.a("h", (Object)ShortListHudElement$2.a("\u00f8", (long)-6979101478666971681L, (long)l), (long)-6979116312116182714L, (long)l)] = (CallSite)(2 ^ 3);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ShortListHudElement$2.a("\u00f8", (long)-6979377793572473373L, (long)l)[ShortListHudElement$2.a("h", (Object)ShortListHudElement$2.a("\u00f8", (long)-6978334007121472252L, (long)l), (long)-6979116312116182714L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ShortListHudElement$2.a("\u00f8", (long)-6979377793572473373L, (long)l)[ShortListHudElement$2.a("h", (Object)ShortListHudElement$2.a("\u00f8", (long)-6979268993400862460L, (long)l), (long)-6979116312116182714L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ShortListHudElement$2.a("\u00f8", (long)-6979377793572473373L, (long)l)[ShortListHudElement$2.a("h", (Object)ShortListHudElement$2.a("\u00f8", (long)-6979450469364975308L, (long)l), (long)-6979116312116182714L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ShortListHudElement$2.a("\u00f8", (long)-6979377793572473373L, (long)l)[ShortListHudElement$2.a("h", (Object)ShortListHudElement$2.a("\u00f8", (long)-6978437012730792689L, (long)l), (long)-6979116312116182714L, (long)l)] = (CallSite)5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 42;
            case 2 -> 43;
            case 3 -> 45;
            case 4 -> 56;
            case 5 -> 47;
            case 6 -> 39;
            case 7 -> 37;
            case 8 -> 11;
            case 9 -> 63;
            case 10 -> 8;
            case 11 -> 5;
            case 12 -> 7;
            case 13 -> 44;
            case 14 -> 62;
            case 15 -> 15;
            case 16 -> 49;
            case 17 -> 0;
            case 18 -> 16;
            case 19 -> 34;
            case 20 -> 6;
            case 21 -> 27;
            case 22 -> 19;
            case 23 -> 32;
            case 24 -> 59;
            case 25 -> 22;
            case 26 -> 54;
            case 27 -> 2;
            case 28 -> 10;
            case 29 -> 36;
            case 30 -> 1;
            case 31 -> 38;
            case 32 -> 33;
            case 33 -> 35;
            case 34 -> 24;
            case 35 -> 28;
            case 36 -> 40;
            case 37 -> 3;
            case 38 -> 25;
            case 39 -> 61;
            case 40 -> 48;
            case 41 -> 13;
            case 42 -> 52;
            case 43 -> 31;
            case 44 -> 17;
            case 45 -> 29;
            case 46 -> 4;
            case 47 -> 51;
            case 48 -> 20;
            case 49 -> 60;
            case 50 -> 9;
            case 51 -> 23;
            case 52 -> 12;
            case 53 -> 53;
            case 54 -> 30;
            case 55 -> 58;
            case 56 -> 55;
            case 57 -> 41;
            case 58 -> 14;
            case 59 -> 50;
            case 60 -> 26;
            case 61 -> 18;
            case 62 -> 46;
            default -> 57;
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
        ShortListHudElement$2.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "\u0001q&^\u0016\u0000\u001dk$\u0002\f\u0014\rho\u0013\b\u001c\u000bm5^\u0005\u0005\u0007-'\u0015\u0005\u0001\u001bq$^\f\u0000\n-\t\u0005\u00000\u0002f,\u0015\n\u0001JB-\u0019\u0003\u001b\u0003f/\u0004";
        objectArray[1] = ")v\u007f\u0005Hf\u0000Oc\u001fJ:\u001a[s\u001c\u0001+\u001eSu\u0019[f\u0013JyYI-\u0013Ne\u0005Jf\u001aOtYg=\u0016\u007f|\u0012B-\u001cN46C!\u0015T}\u0012A<I";
        objectArray[2] = "\u0004`\u0019\u0000?\u001c\u0018z\u001b\\%\b\byPM!\u0000\u000e|\n\u0000,\u0019\u0002<\u0018K,\u001d\u001e`\u001b\u0000%\u001c\u000f<-F\"\u001b\u001f^\u0017]9!\u001ev;B(\u0004\u000e|\n\n\u007f";
        objectArray[3] = "2]";
        objectArray[4] = Integer.TYPE;
        ShortListHudElement$2.b[4] = "java/lang/Integer";
        objectArray[5] = "Q\u0017iS;\u001cZ\u0018x\u001cZ\u0012Q\u0013|F";
        objectArray[6] = "HKQ^t\u0000LFN!C#wcblY8bn)F`\u001cP_MBm\u0003";
        objectArray[7] = "karC\u0005\u0018olm<$;PBMy98APV<\t\u0003taaX\r\u000ek";
        objectArray[8] = "x^f2T\u0011|SyMu2C}Y\bh/^n^\u0011?\u0012`Ya&[\u0016mF";
        objectArray[9] = "Y6L\t;r\u00107\u000e\f]a;$\u0014\u00196-%2\rI:7\u000fw\u000f\u0018&-\r!\u0015\f6.L0\u0011\u00040+\u001cw\u001c\u001d<a\u000e6\u001c\u0019 7\rw\u0015\u00181a &\u0019(9 \u00056\u0013\u0019q\u0004\u0004:\u001a\u00038 \u0006'u_35^ J\f=.\u001f";
        objectArray[10] = "nq{<|yj|dCKZQYY\u0002X]U\u000ed<obbj`1p";
        objectArray[11] = "3*@s)\u00127'_\f<\u001f0(UwB\n*;Sb M/<8";
        objectArray[12] = "t!sWV5p,l(Z+\u007f?mAYQ) 4HQ#m0j\u0013=";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "/~\u001d#\u0007$+s\u0002\\0\u0007\u0010V!\u0011\"\u001cHf\u001a$\u0013+,b\u0017;";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElement$2.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElement$2.a[n] = clazz = Class.forName(b[n]);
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
        Field field = ShortListHudElement$2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElement$2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ShortListHudElement$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElement$2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElement$2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElement$2.a(clazz3, string2, clazz2)) != null) {
                    ShortListHudElement$2.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElement$2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElement$2.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElement$2.b(380914581459971L, 0L);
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
        Method method = ShortListHudElement$2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElement$2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ShortListHudElement$2.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = ShortListHudElement$2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElement$2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElement$2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElement$2.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElement$2.b(380914581459971L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElement$2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElement$2.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElement$2.b(380914581459971L, 0L);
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
            if (c == '\u00c0' || c == '\u00de' || c == '\u00f8' || c == '\u00e1') {
                field = ShortListHudElement$2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElement$2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElement$2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElement$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

