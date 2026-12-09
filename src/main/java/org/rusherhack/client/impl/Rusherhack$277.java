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

public final class Rusherhack$277
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$277[] A;
    public static final /* enum */ Rusherhack$277 BOTTOM;
    public static final /* enum */ Rusherhack$277 TOP;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$277() {
        int n2 = n;
        Rusherhack$277 enum_CB896F = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7660084946317835012L, -1283402231241504434L, MethodHandles.lookup().lookupClass()).a(11241985860505L);
        long l = a ^ 0x40A4EC77030CL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$277.a();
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
        String string = "g\u00f4\u00acwP\u00dbQ\u0018\b\u00fa\u00d8\u0085\u00bcm\u00f8\u00ad^";
        int n2 = "g\u00f4\u00acwP\u00dbQ\u0018\b\u00fa\u00d8\u0085\u00bcm\u00f8\u00ad^".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$277.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BOTTOM = new Rusherhack$277();
                TOP = new Rusherhack$277();
                A = Rusherhack$277.field401();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$277[] values() {
        long l = a ^ 0x3A58A375E881L;
        return (Rusherhack$277[])A.clone();
    }

    private static /* synthetic */ Rusherhack$277[] field401() {
        long l = a ^ 0x72566EE1148CL;
        Rusherhack$277[] enum_CB896FArray = new Rusherhack$277[2];
        enum_CB896FArray[3 & 4] = BOTTOM;
        enum_CB896FArray[2 ^ 3] = TOP;
        return enum_CB896FArray;
    }

    public static Rusherhack$277 valueOf(String string) {
        long l = a ^ 0x6E82BE8E40CEL;
        return (Rusherhack$277)((Object)Rusherhack$277.a("\u00ea", Rusherhack$277.class, (Object)string, (long)-2845643322211802135L, (long)l));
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
            case 0 -> 58;
            case 1 -> 59;
            case 2 -> 1;
            case 3 -> 15;
            case 4 -> 53;
            case 5 -> 34;
            case 6 -> 61;
            case 7 -> 33;
            case 8 -> 30;
            case 9 -> 23;
            case 10 -> 20;
            case 11 -> 49;
            case 12 -> 41;
            case 13 -> 56;
            case 14 -> 28;
            case 15 -> 38;
            case 16 -> 52;
            case 17 -> 4;
            case 18 -> 32;
            case 19 -> 22;
            case 20 -> 8;
            case 21 -> 46;
            case 22 -> 37;
            case 23 -> 55;
            case 24 -> 3;
            case 25 -> 29;
            case 26 -> 26;
            case 27 -> 7;
            case 28 -> 2;
            case 29 -> 17;
            case 30 -> 48;
            case 31 -> 50;
            case 32 -> 11;
            case 33 -> 54;
            case 34 -> 63;
            case 35 -> 9;
            case 36 -> 31;
            case 37 -> 19;
            case 38 -> 10;
            case 39 -> 62;
            case 40 -> 21;
            case 41 -> 12;
            case 42 -> 13;
            case 43 -> 47;
            case 44 -> 18;
            case 45 -> 14;
            case 46 -> 16;
            case 47 -> 40;
            case 48 -> 27;
            case 49 -> 43;
            case 50 -> 5;
            case 51 -> 36;
            case 52 -> 0;
            case 53 -> 60;
            case 54 -> 44;
            case 55 -> 42;
            case 56 -> 45;
            case 57 -> 25;
            case 58 -> 35;
            case 59 -> 39;
            case 60 -> 57;
            case 61 -> 24;
            case 62 -> 6;
            default -> 51;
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
        Rusherhack$277.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "=\u000byp\u001d\u0016!\u0011{,\u0007\u00021\u00120=\u0003\n7\u0017jp\u0006\u000e\"\u00150\u0135";
        objectArray[1] = "u\u00169v.\u001d\\/%l,AF;5ogPB33j=\u001dG7&hg\u0158\u0015";
        objectArray[2] = "Q~T\u0013mUxGH\to\tbSX\n$\u0018f[^\u000f~Uc_K\r$\u01101";
        objectArray[3] = "\u0015>mI\u0003K\t$o\u0015\u0019_\u0019'$\u0004\u001dW\u001f\"~I\u0018S\n $\u0015\u0014P\u001e)xI\u0550";
        objectArray[4] = "_W*BMQTX;\r0IG_2D";
        objectArray[5] = "@GJQw\r\\]H\rm\u0019L^\u0003\u001ci\u0011J[YQd\bF\u001bX\u0016+\u000fF[I\u0010rVx\\C\u001bj\u000flZC\u000b`\u0016[}L\u0011a\u0014JGo\u001ev\u001d";
        objectArray[6] = "]#\u0003[s4V,\u0012\u0014\u00186B/";
        objectArray[7] = ">g\u0002P)\u00115h\u0013\u001fD\u00115u\u0007";
        objectArray[8] = "n\n\u0014+4\u0016e\u0005\u0005dU\u0018n\u000e\u0001>";
        objectArray[9] = "\u0015P\u001d3~TK_SYL('fe\u001c\u0006\u0001\u0011\u0005H!=_\u001eK";
        objectArray[10] = "|0RR+`\"?\u001c8\u000f\u001cJZ\u0003Rl1ja]]\"";
        objectArray[11] = "w>dSsC)1*9\u03e2x 9fRyG&>'\u0003\u000b";
        objectArray[12] = "\r/s<\u0010k\u000e+|co/X616(?1ow*\u00171U)'*\u001fQ\u000b/4:T;\u000fi5$omLm+$UnHbt[";
        objectArray[13] = "\u0012\u0003g CTL\f)JroE\u0004e!IPC\u0003$p";
        objectArray[14] = "ONr;X?\u0014Id0`\u01eeu\u0012e9\u00019\u001f\u0016#8\u001f\u0002OU` [hK\u0013a>`";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "@V\r\"ox\u0012L\u0019+\u0006*{\r\u000f8g=\u0011\tI9y\u0006AJ\n!=lE\f\u000b?\u0006";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$277.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$277.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$277.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$277.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$277.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$277.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$277.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$277.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$277.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$277.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$277.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$277.b(576829915550857L, 0L);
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
        Method method = Rusherhack$277.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$277.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$277.a(l, l2);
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
                clazz3 = Rusherhack$277.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$277.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$277.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$277.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$277.b(576829915550857L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$277.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$277.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$277.b(576829915550857L, 0L);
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
            if (c == '\u00ed' || c == '\u00cc' || c == 'M' || c == '\u00e2') {
                field = Rusherhack$277.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$277.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$277.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$277" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$277.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

