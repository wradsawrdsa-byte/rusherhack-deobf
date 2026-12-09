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

public final class Rusherhack$282
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$282[] field595;
    public static final /* enum */ Rusherhack$282 EXPAND;
    public static final /* enum */ Rusherhack$282 OFF;
    public static final /* enum */ Rusherhack$282 EXPLODE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$282[] values() {
        long l = a ^ 0x15EF07E2E750L;
        return (Rusherhack$282[])field595.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6664979239673388125L, 8497593622857041768L, MethodHandles.lookup().lookupClass()).a(276525096649750L);
        long l = a ^ 0x3B547B36DD73L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$282.a();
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
        String string = " \u0088*T\u0019c\u0010\u00d4\u00e1\u00e6\u00a6\u0018u\u00db\u00c9u\b\u00bbBP\u00ea\u0097A\u00af\u009a\b`\u00c8\u0011h\u00f9\u00a2\u00ef\u0007";
        int n2 = " \u0088*T\u0019c\u0010\u00d4\u00e1\u00e6\u00a6\u0018u\u00db\u00c9u\b\u00bbBP\u00ea\u0097A\u00af\u009a\b`\u00c8\u0011h\u00f9\u00a2\u00ef\u0007".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$282.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$282();
                EXPLODE = new Rusherhack$282();
                EXPAND = new Rusherhack$282();
                field595 = Rusherhack$282.invoke88();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$282 valueOf(String string) {
        long l = a ^ 0x40345C3EF693L;
        return (Rusherhack$282)((Object)Rusherhack$282.a("\u00a3", Rusherhack$282.class, (Object)string, (long)2001511478630809542L, (long)l));
    }

    private Rusherhack$282() {
        int n2 = n;
        Rusherhack$282 enum_CCD1C2 = this;
    }

    private static /* synthetic */ Rusherhack$282[] invoke88() {
        long l = a ^ 0x334D6A37AA73L;
        Rusherhack$282[] enum_CCD1C2Array = new Rusherhack$282[3];
        enum_CCD1C2Array[5 >> 3] = OFF;
        enum_CCD1C2Array[5 >> 2] = EXPLODE;
        enum_CCD1C2Array[2] = EXPAND;
        return enum_CCD1C2Array;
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
            case 0 -> 50;
            case 1 -> 45;
            case 2 -> 8;
            case 3 -> 20;
            case 4 -> 53;
            case 5 -> 51;
            case 6 -> 2;
            case 7 -> 25;
            case 8 -> 0;
            case 9 -> 63;
            case 10 -> 32;
            case 11 -> 60;
            case 12 -> 36;
            case 13 -> 6;
            case 14 -> 34;
            case 15 -> 55;
            case 16 -> 18;
            case 17 -> 11;
            case 18 -> 58;
            case 19 -> 1;
            case 20 -> 57;
            case 21 -> 29;
            case 22 -> 39;
            case 23 -> 19;
            case 24 -> 37;
            case 25 -> 54;
            case 26 -> 10;
            case 27 -> 24;
            case 28 -> 40;
            case 29 -> 42;
            case 30 -> 56;
            case 31 -> 28;
            case 32 -> 4;
            case 33 -> 12;
            case 34 -> 48;
            case 35 -> 16;
            case 36 -> 23;
            case 37 -> 14;
            case 38 -> 17;
            case 39 -> 59;
            case 40 -> 13;
            case 41 -> 15;
            case 42 -> 61;
            case 43 -> 5;
            case 44 -> 3;
            case 45 -> 7;
            case 46 -> 35;
            case 47 -> 31;
            case 48 -> 44;
            case 49 -> 43;
            case 50 -> 22;
            case 51 -> 27;
            case 52 -> 9;
            case 53 -> 38;
            case 54 -> 21;
            case 55 -> 49;
            case 56 -> 41;
            case 57 -> 26;
            case 58 -> 30;
            case 59 -> 52;
            case 60 -> 47;
            case 61 -> 33;
            case 62 -> 46;
            default -> 62;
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
        Rusherhack$282.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\\.\u00100:hW!\u0001\u007fQjC\"";
        objectArray[1] = "\u001eQ@\u001cLW\u0015^QS!W\u0015CE";
        objectArray[2] = "\r'\u0017\u000f3H\u0006(\u0006@NP\u0015/\u000f\t";
        objectArray[3] = "\u0016& @7>\n<\"\u001c-*\u001a?i\r)\"\u001c:3@,&\t8i\u02f8";
        objectArray[4] = "_3Jlm>v\nVvobl\u001eFu$sh\u0016@p~>m\u0012Ur$\u0286?";
        objectArray[5] = "QTm\t`#MNoUz7]M$D~?[H~\t{;NJ$Uw8ZCx\t\u0533";
        objectArray[6] = "C\u0014x\u001dn/j-d\u0007lsp9t\u0004'bt1r\u0001}/q5g\u0003'\u0297#";
        objectArray[7] = "\u001fKlc'\u0011\u0003Qn?=\u0005\u0013R%.9\r\u0015W\u007fc<\t\u0000U%\u0131";
        objectArray[8] = "M`&Ag\u0003Fo7\u000e\u0006\rMd3T";
        objectArray[9] = "P:YyfQQ&_u\u0004t$\u001a sjJZ6BrvLV";
        objectArray[10] = "ecb\u0012\u0006\u000e?eg`G\nk`r'Wc6$f_\\R>y%P9Z}`r\u001bZ\u0018uby`S\u001dro \r\t\u001bw\u001d";
        objectArray[11] = "u=6`\u0001fu%=`f\u0134I{%&\u000bf*9-$\u0000\u001dp0*6\u001d~28(=f";
        objectArray[12] = "\u0010Y/B\u0017:\u0011E)Nu\u0015zo\u001259\u0015*\r8\u000bE:H\f$\rI";
        objectArray[13] = "^oB[U\u0006_sDW7\u055fd=Z\u000f[\u001dTa\n\r\r";
        objectArray[14] = "g\u001e\u0018~\u007fSeE\u001du\u0018\u01c0[\u001f\riuW8]\u0005k~,bT\u0002ycO \\\u0000r\u0018";
        objectArray[15] = "H0\u0006S\u007frI,\u0000_\u001d\u040frb\u001e\u0007qiB>N\u0005'\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ".v\u0007&<\u0017/j\u0001*^8D@7P\u0012u.v\u0007&<\u0017/j\u0001*";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$282.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$282.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$282.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$282.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$282.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$282.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$282.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$282.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$282.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$282.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$282.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$282.b(578177165241987L, 0L);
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
        Method method = Rusherhack$282.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$282.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$282.a(l, l2);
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
                clazz3 = Rusherhack$282.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$282.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$282.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$282.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$282.b(578177165241987L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$282.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$282.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$282.b(578177165241987L, 0L);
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
            if (c == '\u00eb' || c == 'Q' || c == 'P' || c == '\u00e3') {
                field = Rusherhack$282.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$282.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$282.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$282" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$282.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

