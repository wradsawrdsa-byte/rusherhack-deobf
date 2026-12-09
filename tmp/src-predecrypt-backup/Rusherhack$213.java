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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$213
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$213 HUNGER;
    private static final /* synthetic */ Rusherhack$213[] invoke138;
    public static final /* enum */ Rusherhack$213 BOTH;
    public static final /* enum */ Rusherhack$213 HEALTH;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$213[] invoke56() {
        long l = a ^ 0x6C40294CFEEEL;
        Rusherhack$213[] enum_630B36Array = new Rusherhack$213[3];
        enum_630B36Array[5 >> 3] = HUNGER;
        enum_630B36Array[4 ^ 5] = HEALTH;
        enum_630B36Array[2] = BOTH;
        return enum_630B36Array;
    }

    private Rusherhack$213() {
        int n2 = n;
        Rusherhack$213 enum_630B36 = this;
    }

    public static Rusherhack$213 valueOf(String string) {
        long l = a ^ 0x2FEA73311503L;
        return (Rusherhack$213)((Object)Rusherhack$213.a("\u00fa", Rusherhack$213.class, (Object)string, (long)3991708485732578535L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-4560175263052379867L, -5075579603318568064L, MethodHandles.lookup().lookupClass()).a(224534816686087L);
        long l = a ^ 0x10DB722C4146L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$213.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0094\u00cc\u00ff|\u00d5Y\u00af>\b6 \u00de4Q\u00ed8\\\br\u00f6\u00a5\u00dc\\\u00c9~\u00c9";
        int n2 = "\u0094\u00cc\u00ff|\u00d5Y\u00af>\b6 \u00de4Q\u00ed8\\\br\u00f6\u00a5\u00dc\\\u00c9~\u00c9".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$213.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                HUNGER = new Rusherhack$213();
                HEALTH = new Rusherhack$213();
                BOTH = new Rusherhack$213();
                invoke138 = Rusherhack$213.invoke56();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$213[] values() {
        long l = a ^ 0x7455E17E63D8L;
        return (Rusherhack$213[])invoke138.clone();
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
            case 0 -> 53;
            case 1 -> 52;
            case 2 -> 1;
            case 3 -> 27;
            case 4 -> 7;
            case 5 -> 3;
            case 6 -> 55;
            case 7 -> 43;
            case 8 -> 5;
            case 9 -> 45;
            case 10 -> 13;
            case 11 -> 47;
            case 12 -> 21;
            case 13 -> 18;
            case 14 -> 15;
            case 15 -> 60;
            case 16 -> 33;
            case 17 -> 22;
            case 18 -> 42;
            case 19 -> 51;
            case 20 -> 40;
            case 21 -> 0;
            case 22 -> 25;
            case 23 -> 48;
            case 24 -> 38;
            case 25 -> 12;
            case 26 -> 2;
            case 27 -> 37;
            case 28 -> 4;
            case 29 -> 34;
            case 30 -> 20;
            case 31 -> 54;
            case 32 -> 49;
            case 33 -> 57;
            case 34 -> 59;
            case 35 -> 11;
            case 36 -> 14;
            case 37 -> 6;
            case 38 -> 35;
            case 39 -> 16;
            case 40 -> 56;
            case 41 -> 17;
            case 42 -> 9;
            case 43 -> 8;
            case 44 -> 30;
            case 45 -> 61;
            case 46 -> 24;
            case 47 -> 32;
            case 48 -> 50;
            case 49 -> 58;
            case 50 -> 19;
            case 51 -> 39;
            case 52 -> 10;
            case 53 -> 62;
            case 54 -> 31;
            case 55 -> 46;
            case 56 -> 63;
            case 57 -> 23;
            case 58 -> 29;
            case 59 -> 28;
            case 60 -> 36;
            case 61 -> 44;
            case 62 -> 26;
            default -> 41;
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
        Rusherhack$213.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0011wYH?I\rm[\u0014%]\u001dn\u0010\u0005!U\u001bkJH$Q\u000ei\u0010\u023e";
        objectArray[1] = "H\u0018\u0014\u0001T\u0012a!\b\u001bVN{5\u0018\u0018\u001d_\u007f=\u001e\u001dG\u0012z9\u000b\u001f\u001d\u0264(";
        objectArray[2] = "$J\u0013t/U8P\u0011(5A(SZ91I.V\u0000t4M;TZ(8N/]\u0006t\u0144";
        objectArray[3] = "u\u0006\f%\u001e*~\t\u001djc2m\u000e\u0014#";
        objectArray[4] = "xb1Hb\rdx3\u0014x\u0019t{x\u0005\u007f\nr>5\t}\u0015v~2Hq\npe;\u0003~\f9C\"\u0014y\u0016pS7\u0016d\reu";
        objectArray[5] = "/\u0013iDxM\u0006*u^z\u0011\u001c>e]1\u0000\u00186cXkM\u001d2vZ1\u023bO";
        objectArray[6] = "d:\u0014\u00194_o5\u0005V_]{6";
        objectArray[7] = "\u001dc5\u0006s\u001a\u0016l$I\u001e\u001a\u0016q0";
        objectArray[8] = "N#y4lOE,h{\rAN'l!";
        objectArray[9] = "/\u0002%\u001f\u0006e;Y g(B\u000f~G'hf~\u0004c\t\u0002r%\u0001";
        objectArray[10] = "Un\u0011\u0015x&Q}B\u001f\u001c\u04adl-\u0004\u001by4\u0003-\u0015\u001f$HVo\u0017\u0015`'V~\u0013H\u001c";
        objectArray[11] = " uxQQ<i,5\tj*\u001bp|\u0002\u000fztpm\u0006R\u0006!2o\f\u0016i!#kQj";
        objectArray[12] = "C[:pk\u001b\u001cMc#\n\n\u0016C\",M\u001a\u007f\u001a53nI\u0000U.*0tE_4$v\u001bEN0y\nH\u0003Bn e\u0017\u0015\u001b=A";
        objectArray[13] = "-oV;\u0005l94SC!A\u0018\u0017h*S8<9\u0002>\b=";
        objectArray[14] = "D\u007f[<i@P$^D\u0573*\u00167\u001fy`DQ=\u001ey";
        objectArray[15] = "ry\u001a\u000bXUf\"\u001fs\u025f? 1^NQQg;_N6";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "ReGPj\u000bF>B(D<}\u00124r\u0004\b\u0003c\u0001Fn\u001cXf";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$213.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$213.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$213.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$213.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$213.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$213.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$213.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$213.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$213.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$213.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$213.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$213.b(622002603420213L, 0L);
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
        Method method = Rusherhack$213.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$213.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$213.a(l, l2);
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
                clazz3 = Rusherhack$213.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$213.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$213.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$213.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$213.b(622002603420213L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$213.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$213.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$213.b(622002603420213L, 0L);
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
            if (c == '\u00e8' || c == 'u' || c == '\u00a5' || c == 'N') {
                field = Rusherhack$213.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$213.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$213.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$213" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$213.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

