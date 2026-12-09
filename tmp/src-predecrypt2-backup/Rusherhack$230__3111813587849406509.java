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

public final class Rusherhack$230
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$230[] field52;
    public static final /* enum */ Rusherhack$230 OFF;
    public static final /* enum */ Rusherhack$230 BACKGROUND;
    public static final /* enum */ Rusherhack$230 TEXT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$230[] field174() {
        long l = a ^ 0x290F2188CD37L;
        Rusherhack$230[] enum_894B1CArray = new Rusherhack$230[3];
        enum_894B1CArray[5 >> 3] = OFF;
        enum_894B1CArray[2 ^ 3] = TEXT;
        enum_894B1CArray[2] = BACKGROUND;
        return enum_894B1CArray;
    }

    public static Rusherhack$230 valueOf(String string) {
        long l = a ^ 0x61272E0DA1B6L;
        return (Rusherhack$230)((Object)Rusherhack$230.a("\u00cb", Rusherhack$230.class, (Object)string, (long)-2437772324313220476L, (long)l));
    }

    private Rusherhack$230() {
        int n2 = n;
        Rusherhack$230 enum_894B1C = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7809420014610601048L, -6576330121709429527L, MethodHandles.lookup().lookupClass()).a(189160352437211L);
        long l = a ^ 0x174C3E820A49L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$230.a();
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
        String string = "\u000b\u0097\u000ewX|\u0088\u00d3\b\u009e\u00bb\u00e3\u0092H\u0089Ov\u0010\u00af\u00e2\u0098\u008f\u001bP\u00d2\u00c4\u0001\u008a5\u0016d\u00e5\u00b2\u00b0";
        int n2 = "\u000b\u0097\u000ewX|\u0088\u00d3\b\u009e\u00bb\u00e3\u0092H\u0089Ov\u0010\u00af\u00e2\u0098\u008f\u001bP\u00d2\u00c4\u0001\u008a5\u0016d\u00e5\u00b2\u00b0".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$230.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$230();
                TEXT = new Rusherhack$230();
                BACKGROUND = new Rusherhack$230();
                field52 = Rusherhack$230.field174();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$230[] values() {
        long l = a ^ 0x97B58BA1F02L;
        return (Rusherhack$230[])field52.clone();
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
            case 0 -> 42;
            case 1 -> 28;
            case 2 -> 41;
            case 3 -> 20;
            case 4 -> 53;
            case 5 -> 8;
            case 6 -> 26;
            case 7 -> 51;
            case 8 -> 24;
            case 9 -> 63;
            case 10 -> 27;
            case 11 -> 11;
            case 12 -> 14;
            case 13 -> 34;
            case 14 -> 16;
            case 15 -> 43;
            case 16 -> 0;
            case 17 -> 2;
            case 18 -> 33;
            case 19 -> 17;
            case 20 -> 46;
            case 21 -> 31;
            case 22 -> 21;
            case 23 -> 3;
            case 24 -> 5;
            case 25 -> 39;
            case 26 -> 38;
            case 27 -> 60;
            case 28 -> 23;
            case 29 -> 61;
            case 30 -> 35;
            case 31 -> 40;
            case 32 -> 56;
            case 33 -> 9;
            case 34 -> 37;
            case 35 -> 15;
            case 36 -> 25;
            case 37 -> 32;
            case 38 -> 7;
            case 39 -> 36;
            case 40 -> 19;
            case 41 -> 48;
            case 42 -> 10;
            case 43 -> 22;
            case 44 -> 54;
            case 45 -> 44;
            case 46 -> 30;
            case 47 -> 12;
            case 48 -> 52;
            case 49 -> 29;
            case 50 -> 59;
            case 51 -> 55;
            case 52 -> 49;
            case 53 -> 13;
            case 54 -> 47;
            case 55 -> 57;
            case 56 -> 6;
            case 57 -> 4;
            case 58 -> 45;
            case 59 -> 62;
            case 60 -> 58;
            case 61 -> 18;
            case 62 -> 50;
            default -> 1;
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
        Rusherhack$230.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0010I oKA\fS\"3QU\u001cPi\"U]\u001aU3oPY\u000fWi\u00a4";
        objectArray[1] = "f7(b$xO\u000e4x&$U\u001a${m5Q\u0012\"~7xT\u00167|m\u00b3\u0006";
        objectArray[2] = "\u0015\nXu]h\u001e\u0005I:6j\n\u0006";
        objectArray[3] = "u==6#J~2,yNJ~/8";
        objectArray[4] = "(\u0013HB\u001f\u0019#\u001cY\rb\u00010\u001bPD";
        objectArray[5] = "#\u001cE]\u0006\u0002?\u0006G\u0001\u001c\u0016/\u0005\f\u0010\u001b\u0005)@W\u0007\u001d\u001b?@r\u0012\u001d\u0005";
        objectArray[6] = "\u00125KxL*\u000e/I$V>\u001e,\u00025Q-\u0018iY\"W3\u000eiz3L,\u0014(B";
        objectArray[7] = "\u0007~zUr1.GfOpm4SvL;|0[pIa15_eK;\u00fag";
        objectArray[8] = "\u0012\u0010\u000bxZ/\u0019\u001f\u001a7;!\u0012\u0014\u001em";
        objectArray[9] = "g=\u00067-\\85Wm\u001c\u0019\\d\u000e4p\u000bf\"V=!5ggV8\"\u000f!?_i\u001c";
        objectArray[10] = "EmG\u000f\u001f E)N67\u00022Qzl:\u0016?^5\n\u00029@p^\nF0";
        objectArray[11] = "!\u007f=]\u0006Z!;4d#\u007fS\u0000s\u001b\u0016\b\u007fks_\u001f";
        objectArray[12] = "{\u0019\u001et2\\{]\u0017M\fz\u0017:lq/E~\u0004\u0007qkL";
        objectArray[13] = "EIB\u0005?A\u0015\u0002\u0000\u0002AZ\u0015]\u000f\u0012\u0006J|\u0003\u0012\u00169\u0019\u001f\u0000\u0018\u001d,$G\u0001\u0012\u0013\u007f\u001e\u0001Y\u001bBA\u001d\f\t\b\u0001$MGK\u000f\u007f";
        objectArray[14] = "Y\u001f-^tbY[$g\u00ef\tX\\d\u0000g9^\u0005f\u000e";
        objectArray[15] = "e\\^\u0004FJe\u0018W=\u0199!d\u001f\u0017ZU\u0011bF\u0015T$";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\faWDV\u001bO S\u0001-[0e\u0006YAI\n#^P\u0010w\u000bf^U\u0013MM>W\u0004-";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$230.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$230.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$230.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$230.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$230.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$230.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$230.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$230.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$230.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$230.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$230.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$230.b(576557788382295L, 0L);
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
        Method method = Rusherhack$230.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$230.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$230.a(l, l2);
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
                clazz3 = Rusherhack$230.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$230.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$230.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$230.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$230.b(576557788382295L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$230.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$230.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$230.b(576557788382295L, 0L);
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
            if (c == 'F' || c == '\u00e5' || c == 'f' || c == '\u00ec') {
                field = Rusherhack$230.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$230.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$230.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$230" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$230.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

