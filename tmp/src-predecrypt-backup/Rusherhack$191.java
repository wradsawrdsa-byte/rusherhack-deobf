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

public final class Rusherhack$191
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$191 NONE;
    public static final /* enum */ Rusherhack$191 COORDS;
    private static final /* synthetic */ Rusherhack$191[] invoke63;
    public static final /* enum */ Rusherhack$191 DISTANCE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$191[] values() {
        long l = a ^ 0x481A00DBAC33L;
        return (Rusherhack$191[])invoke63.clone();
    }

    private static /* synthetic */ Rusherhack$191[] string30() {
        long l = a ^ 0x7F4959278DD3L;
        Rusherhack$191[] enum_3DBF83Array = new Rusherhack$191[3];
        enum_3DBF83Array[2 & 5] = COORDS;
        enum_3DBF83Array[3 >> 1] = DISTANCE;
        enum_3DBF83Array[2] = NONE;
        return enum_3DBF83Array;
    }

    private Rusherhack$191() {
        int n2 = n;
        Rusherhack$191 enum_3DBF83 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4923502819987757591L, -3440001422107119719L, MethodHandles.lookup().lookupClass()).a(201834132530099L);
        long l = a ^ 0x73F9547CEFD2L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$191.a();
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
        String string = "\u00b1x\u00e0\u00c1\u00d2Y\u00e3\u00c9\b\u00a3\u00b4\u00d5\\\u00ce\u009cK5\u0010\\\u0011X\u00db\u000f~\u00db\u00ebY\t=6\u00f0F\u00a2\u0082";
        int n2 = "\u00b1x\u00e0\u00c1\u00d2Y\u00e3\u00c9\b\u00a3\u00b4\u00d5\\\u00ce\u009cK5\u0010\\\u0011X\u00db\u000f~\u00db\u00ebY\t=6\u00f0F\u00a2\u0082".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$191.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                COORDS = new Rusherhack$191();
                DISTANCE = new Rusherhack$191();
                NONE = new Rusherhack$191();
                invoke63 = Rusherhack$191.string30();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$191 valueOf(String string) {
        long l = a ^ 0x4F961DB0CD0BL;
        return (Rusherhack$191)((Object)Rusherhack$191.a("\u00e3", Rusherhack$191.class, (Object)string, (long)-2023655550887682562L, (long)l));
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
            case 0 -> 20;
            case 1 -> 8;
            case 2 -> 12;
            case 3 -> 27;
            case 4 -> 45;
            case 5 -> 37;
            case 6 -> 52;
            case 7 -> 9;
            case 8 -> 41;
            case 9 -> 54;
            case 10 -> 44;
            case 11 -> 43;
            case 12 -> 60;
            case 13 -> 63;
            case 14 -> 47;
            case 15 -> 5;
            case 16 -> 1;
            case 17 -> 50;
            case 18 -> 42;
            case 19 -> 34;
            case 20 -> 53;
            case 21 -> 29;
            case 22 -> 6;
            case 23 -> 17;
            case 24 -> 16;
            case 25 -> 31;
            case 26 -> 21;
            case 27 -> 7;
            case 28 -> 30;
            case 29 -> 40;
            case 30 -> 19;
            case 31 -> 57;
            case 32 -> 28;
            case 33 -> 13;
            case 34 -> 33;
            case 35 -> 59;
            case 36 -> 35;
            case 37 -> 32;
            case 38 -> 26;
            case 39 -> 18;
            case 40 -> 11;
            case 41 -> 14;
            case 42 -> 15;
            case 43 -> 62;
            case 44 -> 38;
            case 45 -> 61;
            case 46 -> 56;
            case 47 -> 10;
            case 48 -> 46;
            case 49 -> 36;
            case 50 -> 24;
            case 51 -> 25;
            case 52 -> 2;
            case 53 -> 49;
            case 54 -> 23;
            case 55 -> 55;
            case 56 -> 51;
            case 57 -> 3;
            case 58 -> 39;
            case 59 -> 4;
            case 60 -> 48;
            case 61 -> 0;
            case 62 -> 22;
            default -> 58;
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
        Rusherhack$191.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ",!t=/\u0014'.erD\u00163-";
        objectArray[1] = "\u0010%e(Q\u0015\u001b*tg<\u0015\u001b7`";
        objectArray[2] = "lpA\u0018j5g\u007fPW\u0017-txY\u001e";
        objectArray[3] = "N+\u0012\u0016XhR1\u0010JB|B2[[FtD7\u0001\u0016KmHw\u0000LCqRw<LOpt-\u001cTY";
        objectArray[4] = "Ap\u0001n_n]j\u00032EzMiH#ArKl\u0012nLkG,\u0013)\u0003lGl\u0002/Z5Mm\b4HcZ,%/CoKz\u0012\u0001NoGm\b";
        objectArray[5] = "\u0010JP^K#\fPR\u0002Q7\u001cS\u0019\u0013U?\u001aVC^P;\u000fT\u0019\u04ce";
        objectArray[6] = "\rC.0\u0005e$z2*\u00079>n\")L(:f$,\u0016e?b1.L\u04f5m";
        objectArray[7] = "P|OOp\fyESUrPcQCV9AgYESc\fb]PQ9\u049c0";
        objectArray[8] = "y/\u0013\u0018\\hr \u0002W=fy+\u0006\r";
        objectArray[9] = "o?\u0010x\u0017o0:\tdy\u019fTy\u0013s\u0005qj,\u0016u\u001c\u001f";
        objectArray[10] = "\b\u000f\u007f|\u0011N\u0019\u001f+A\u0016\u001b\u0003\u0000v\u0006\u0006r^Bj+T\f\u0003\u0000e;hK\u0019\u0003w>\bM_\u0000eA\u0007\u0000\u0003@b}\u0016\u0010W}";
        objectArray[11] = "_qpG\u001eVZ.p\u0006/\u001ae+`ECI\u0005-&FQ6\\l`WPVZ*cE/";
        objectArray[12] = "\u001e\u001d%=EnA\u0018<!+Rd<\u0005\u0006mUhgb5WlK\u0017=0Np";
        objectArray[13] = "}fX[8m\"cAGV[\u0001Zi)mg:nJY2b#r";
        objectArray[14] = "`\rE-\u007fE0\u0019Ti\u0011\u0010ZOX,}C:I\u001e/o<c\bX>n\\eN[,\u0011";
        objectArray[15] = "\bw-\u001dBhWr4\u0001,StJ\u000b#w\u0018\bw-\u001dBhWr4\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\b\u000b\u0002\fQ\tW\u000e\u001b\u0010?\u02fa3M\u0001\u0007C\u0017\r\u0018\u0004\u0001Z";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$191.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$191.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$191.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$191.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$191.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$191.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$191.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$191.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$191.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$191.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$191.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$191.b(591778363953976L, 0L);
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
        Method method = Rusherhack$191.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$191.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$191.a(l, l2);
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
                clazz3 = Rusherhack$191.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$191.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$191.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$191.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$191.b(591778363953976L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$191.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$191.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$191.b(591778363953976L, 0L);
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
            if (c == 'n' || c == '\u00c7' || c == 'E' || c == 'e') {
                field = Rusherhack$191.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$191.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$191.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$191" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$191.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

