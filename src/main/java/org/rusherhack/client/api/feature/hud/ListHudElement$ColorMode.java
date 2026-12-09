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

public final class ListHudElement$ColorMode
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ ListHudElement$ColorMode DYNAMIC;
    public static final /* enum */ ListHudElement$ColorMode STATIC;
    private static final /* synthetic */ ListHudElement$ColorMode[] b;
    private static final long a;
    private static final Object[] c;
    private static final String[] d;

    public static ListHudElement$ColorMode[] values() {
        long l = a ^ 0x66E2F106DA58L;
        return (ListHudElement$ColorMode[])b.clone();
    }

    public static ListHudElement$ColorMode valueOf(String string) {
        long l = a ^ 0x534550A96153L;
        return (ListHudElement$ColorMode)((Object)ListHudElement$ColorMode.a("\u00e5", ListHudElement$ColorMode.class, (Object)string, (long)6957749760041358996L, (long)l));
    }

    private static /* synthetic */ ListHudElement$ColorMode[] method31() {
        long l = a ^ 0x1EDDD070451FL;
        ListHudElement$ColorMode[] listHudElement$ColorModeArray = new ListHudElement$ColorMode[2];
        listHudElement$ColorModeArray[3 >> 2] = DYNAMIC;
        listHudElement$ColorModeArray[2 ^ 3] = STATIC;
        return listHudElement$ColorModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3312344914662415618L, -2573124828115448117L, MethodHandles.lookup().lookupClass()).a(93228160641867L);
        long l = a ^ 0x6D2F269851BCL;
        c = new Object[14];
        d = new String[14];
        ListHudElement$ColorMode.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00d2\u00a8K\u00fe:`\u007fq\b\u0017\u00f0\u00fa\u00e0\u00fe\u00c3\u0091\u00ed";
        int n2 = "\u00d2\u00a8K\u00fe:`\u007fq\b\u0017\u00f0\u00fa\u00e0\u00fe\u00c3\u0091\u00ed".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListHudElement$ColorMode.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                DYNAMIC = new ListHudElement$ColorMode();
                STATIC = new ListHudElement$ColorMode();
                b = ListHudElement$ColorMode.method31();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private ListHudElement$ColorMode() {
        int n2 = n;
        ListHudElement$ColorMode listHudElement$ColorMode = this;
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 55;
            case 2 -> 12;
            case 3 -> 41;
            case 4 -> 52;
            case 5 -> 10;
            case 6 -> 58;
            case 7 -> 1;
            case 8 -> 0;
            case 9 -> 3;
            case 10 -> 57;
            case 11 -> 29;
            case 12 -> 49;
            case 13 -> 42;
            case 14 -> 21;
            case 15 -> 60;
            case 16 -> 19;
            case 17 -> 26;
            case 18 -> 8;
            case 19 -> 4;
            case 20 -> 36;
            case 21 -> 31;
            case 22 -> 7;
            case 23 -> 40;
            case 24 -> 34;
            case 25 -> 30;
            case 26 -> 15;
            case 27 -> 44;
            case 28 -> 38;
            case 29 -> 17;
            case 30 -> 2;
            case 31 -> 22;
            case 32 -> 61;
            case 33 -> 32;
            case 34 -> 43;
            case 35 -> 9;
            case 36 -> 56;
            case 37 -> 39;
            case 38 -> 6;
            case 39 -> 13;
            case 40 -> 16;
            case 41 -> 28;
            case 42 -> 47;
            case 43 -> 37;
            case 44 -> 46;
            case 45 -> 18;
            case 46 -> 24;
            case 47 -> 51;
            case 48 -> 5;
            case 49 -> 54;
            case 50 -> 11;
            case 51 -> 62;
            case 52 -> 63;
            case 53 -> 35;
            case 54 -> 23;
            case 55 -> 45;
            case 56 -> 53;
            case 57 -> 14;
            case 58 -> 50;
            case 59 -> 27;
            case 60 -> 25;
            case 61 -> 20;
            case 62 -> 59;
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
        ListHudElement$ColorMode.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "g}\u0010\u0012\u0004b{g\u0012N\u001evkdY_\u001a~ma\u0003\u0012\u0017ga!\u0011Y\u0017c}}\u0012\u0012\u001ebl!;U\u0005c@z\u0013y\u001arej\u0019HRTgc\u0018N;xlj";
        objectArray[1] = "v\u001f8Y%^_&$C'\u0002E24@l\u0013A:2E6^L#>\u0005$\u0015L'\"Y'^E&3\u0005\u000e\u0019^'\u001f^&5A6:N,\u0004\t\u00108G-\u0002`<3Ny";
        objectArray[2] = "7/t%YW+5vyCC;6=hGK=3g%JR1sanEF=/=OYC/\u0010|oN";
        objectArray[3] = "t}Zd0\f\u007frK+M\u0014luBb";
        objectArray[4] = "\u001c\u0006\t\u0003o)5?\u0015\u0019mu/+\u0005\u001a&d+#\u0003\u001f|)&:\u000f_nb&>\u0013\u0003m)/?\u0002_Dn4>.\u0004lB+/\u000b\u0014fsc\t\t\u001dgu\n%\u0002\u00143";
        objectArray[5] = "Q\u0012;h6\u0003Z\u001d*']\u0001N\u001e";
        objectArray[6] = "2c\u0015#\u007f/9l\u0004l\u0012/9q\u0010";
        objectArray[7] = "%(M\u001aT\r.'\\U5\u0003%,X\u000f";
        objectArray[8] = "jhZ?UEknK\u000e@|>j\u00174E\u00074o\u0018|";
        objectArray[9] = "\u0013~%AB\u001f\u0012x4pqw:[\u00121v&\u0013~%AB\u001f\u0012x4";
        objectArray[10] = "`n:g8zka=fW}2i!u\u0010m[1;wlgdh&z3\u0003adcx(mj43vW88k#w.37l\"\u0018";
        objectArray[11] = "0\u007f\u0015\u000e\u0003w1y\u0004?\u0205Nd}X\u0005\u00135nxWM|";
        objectArray[12] = "]x(P\u0002;T;0\n8rd=\"SX!\n6r\u0003V^^nt\fG0U>$\u00028";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "\u0007m;\t;~\u0006k*8\u001f\u001b!]\bsD(\u0004sxG})\u0002b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$ColorMode.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$ColorMode.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ListHudElement$ColorMode.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$ColorMode.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListHudElement$ColorMode.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ColorMode.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ColorMode.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ColorMode.a(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ColorMode.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ColorMode.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ColorMode.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ColorMode.b(504492374196972L, 0L);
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
        Method method = ListHudElement$ColorMode.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$ColorMode.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListHudElement$ColorMode.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement$ColorMode.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ColorMode.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ColorMode.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ColorMode.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ColorMode.b(504492374196972L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ColorMode.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ColorMode.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ColorMode.b(504492374196972L, 0L);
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
            if (c == '\u00a2' || c == '\u00f3' || c == '\u00f6' || c == 'W') {
                field = ListHudElement$ColorMode.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ColorMode.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$ColorMode.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ColorMode.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

