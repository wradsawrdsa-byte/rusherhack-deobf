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

public final class Rusherhack$237
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$237 ALL;
    public static final /* enum */ Rusherhack$237 RANDOM;
    private static final /* synthetic */ Rusherhack$237[] field133;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$237() {
        int n2 = n;
        Rusherhack$237 enum_96CCD4 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3633066342057724190L, 7061460426562425437L, MethodHandles.lookup().lookupClass()).a(84536311417972L);
        long l = a ^ 0x6A7FE050B525L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$237.a();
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
        String string = "\u0093\u0014\u00ae\u0014\u001b\u008a\u008e\u0006\b\"\u009eK\u00cbwuq\u0013";
        int n2 = "\u0093\u0014\u00ae\u0014\u001b\u008a\u008e\u0006\b\"\u009eK\u00cbwuq\u0013".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$237.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$237();
                RANDOM = new Rusherhack$237();
                field133 = Rusherhack$237.invoke109();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$237[] values() {
        long l = a ^ 0x11823EE8482CL;
        return (Rusherhack$237[])field133.clone();
    }

    public static Rusherhack$237 valueOf(String string) {
        long l = a ^ 0x5D1D1E808D50L;
        return (Rusherhack$237)((Object)Rusherhack$237.a("\u00c8", Rusherhack$237.class, (Object)string, (long)-5883721890238362760L, (long)l));
    }

    private static /* synthetic */ Rusherhack$237[] invoke109() {
        long l = a ^ 0x7245967B7B23L;
        Rusherhack$237[] enum_96CCD4Array = new Rusherhack$237[2];
        enum_96CCD4Array[5 >> 3] = ALL;
        enum_96CCD4Array[3 & 5] = RANDOM;
        return enum_96CCD4Array;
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
            case 0 -> 3;
            case 1 -> 16;
            case 2 -> 7;
            case 3 -> 57;
            case 4 -> 35;
            case 5 -> 19;
            case 6 -> 44;
            case 7 -> 56;
            case 8 -> 38;
            case 9 -> 18;
            case 10 -> 60;
            case 11 -> 54;
            case 12 -> 0;
            case 13 -> 33;
            case 14 -> 55;
            case 15 -> 28;
            case 16 -> 63;
            case 17 -> 61;
            case 18 -> 25;
            case 19 -> 41;
            case 20 -> 11;
            case 21 -> 36;
            case 22 -> 29;
            case 23 -> 62;
            case 24 -> 48;
            case 25 -> 46;
            case 26 -> 21;
            case 27 -> 47;
            case 28 -> 26;
            case 29 -> 45;
            case 30 -> 59;
            case 31 -> 8;
            case 32 -> 53;
            case 33 -> 4;
            case 34 -> 14;
            case 35 -> 50;
            case 36 -> 51;
            case 37 -> 15;
            case 38 -> 32;
            case 39 -> 39;
            case 40 -> 17;
            case 41 -> 9;
            case 42 -> 12;
            case 43 -> 5;
            case 44 -> 42;
            case 45 -> 10;
            case 46 -> 31;
            case 47 -> 37;
            case 48 -> 43;
            case 49 -> 22;
            case 50 -> 13;
            case 51 -> 52;
            case 52 -> 58;
            case 53 -> 24;
            case 54 -> 1;
            case 55 -> 2;
            case 56 -> 6;
            case 57 -> 49;
            case 58 -> 30;
            case 59 -> 23;
            case 60 -> 27;
            case 61 -> 40;
            case 62 -> 20;
            default -> 34;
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
        Rusherhack$237.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "~=\\6A4b'^j[ r$\u0015{_(t!O6Z,a#\u0015\u0559";
        objectArray[1] = "5\u0005b.\u0001`\u001c<~4\u0003<\u0006(n7H-\u0002 h2\u0012`\u0007$}0H\u050fU";
        objectArray[2] = "INzZFkBAk\u0015-iVB";
        objectArray[3] = "$\u0000hs\u001eF/\u000fy<sF/\u0012m";
        objectArray[4] = "[q\u001b|SOP~\n3.WCy\u0003z";
        objectArray[5] = "^Q\u0010Wl6BK\u0012\u000bv\"RHY\u001ar*TM\u0003W\u007f3X\r\u0002\u001004XM\u0013\u0016imfJ\u0019\u001dq4gJ\u0012\u000eV\"_G\u001b\u001cl\u0001PP\u0012";
        objectArray[6] = "\u001cmj\u001d\u000b(\u0000whA\u0011<\u0010t#P\u00154\u0016qy\u001d\u0018-\u001a1xG\u00101\u00001bQ\u00138\u0010k~\u001d)1\u0012fhA48\u0000llT\u001c";
        objectArray[7] = "F^R:\u001b\\ogN \u0019\u0000us^#R\u0011q{X&\b\\t\u007fM$R\u0533&";
        objectArray[8] = "\u0011iD)j+\u001afUf\u000b%\u0011mQ<";
        objectArray[9] = "*\\pN\u0002\\c\u001dpredUaG7?\u0014b]<ON]#]";
        objectArray[10] = "h&\\C\u0005$)+\u0017V4b8,QEsrQrCC\u000en5x\\\u0018\f\u001ck3AR\u000exa6PY4%?8G\u0019\fd2sR(";
        objectArray[11] = "\u0003\u0016\u001eKDdJW\u001ew\u011e\u0015\u0007\\W\f\u0001yG\u0000\u0015\u000e";
        objectArray[12] = "\u001dLyY+\u0013^\ttB\u001a\u0005&\b}K`\u0013B\u0002xZk)\u001cIk\\ M\u0016LzW\u001a";
        objectArray[13] = "\"r*5vHk3*\t\u04859&8cr3Ufd!pK";
        objectArray[14] = ">\u0002)S\n<mC6]h}\u0002B=R\u0012kfH8C\u0019Q8\u0003+ER52\u0006:Nh";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u00079:OspNx:s\u0007EzHs\u0002>=\u00039:C>";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$237.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$237.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$237.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$237.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$237.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$237.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$237.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$237.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$237.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$237.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$237.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$237.b(599280731272557L, 0L);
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
        Method method = Rusherhack$237.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$237.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$237.a(l, l2);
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
                clazz3 = Rusherhack$237.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$237.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$237.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$237.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$237.b(599280731272557L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$237.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$237.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$237.b(599280731272557L, 0L);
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
            if (c == '\u00dd' || c == 'y' || c == 'e' || c == '\u00d2') {
                field = Rusherhack$237.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$237.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$237.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$237" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$237.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

