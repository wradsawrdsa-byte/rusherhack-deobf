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

public final class Rusherhack$180
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$180[] field218;
    public static final /* enum */ Rusherhack$180 WHITELIST;
    public static final /* enum */ Rusherhack$180 BLACKLIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4269954329689317402L, 6441803753116193635L, MethodHandles.lookup().lookupClass()).a(129454261521413L);
        long l = a ^ 0x5A6A75DBE37DL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$180.a();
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
        String string = "\u0010\u0080h\u00b3h\u00a3\u0005\u0099\u00ab,\u00ad\u00a5U\u0014X\u00be\u0010r\u0000\u00da\u00dd\u00fb\u00db\u008b;v\u00dei\u0097:w\u00c5{";
        int n2 = "\u0010\u0080h\u00b3h\u00a3\u0005\u0099\u00ab,\u00ad\u00a5U\u0014X\u00be\u0010r\u0000\u00da\u00dd\u00fb\u00db\u008b;v\u00dei\u0097:w\u00c5{".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$180.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                WHITELIST = new Rusherhack$180();
                BLACKLIST = new Rusherhack$180();
                field218 = Rusherhack$180.field462();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$180() {
        int n2 = n;
        Rusherhack$180 enum_22F798 = this;
    }

    public static Rusherhack$180 valueOf(String string) {
        long l = a ^ 0x420EDCC74F37L;
        return (Rusherhack$180)((Object)Rusherhack$180.a("\u00c7", Rusherhack$180.class, (Object)string, (long)4008183733760296830L, (long)l));
    }

    public static Rusherhack$180[] values() {
        long l = a ^ 0x8F1D7A49B7BL;
        return (Rusherhack$180[])field218.clone();
    }

    private static /* synthetic */ Rusherhack$180[] field462() {
        long l = a ^ 0x431C11107752L;
        Rusherhack$180[] enum_22F798Array = new Rusherhack$180[2];
        enum_22F798Array[3 >> 2] = WHITELIST;
        enum_22F798Array[2 ^ 3] = BLACKLIST;
        return enum_22F798Array;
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
            case 0 -> 16;
            case 1 -> 19;
            case 2 -> 20;
            case 3 -> 25;
            case 4 -> 12;
            case 5 -> 35;
            case 6 -> 63;
            case 7 -> 22;
            case 8 -> 6;
            case 9 -> 1;
            case 10 -> 29;
            case 11 -> 21;
            case 12 -> 58;
            case 13 -> 4;
            case 14 -> 53;
            case 15 -> 17;
            case 16 -> 11;
            case 17 -> 32;
            case 18 -> 2;
            case 19 -> 0;
            case 20 -> 14;
            case 21 -> 26;
            case 22 -> 54;
            case 23 -> 55;
            case 24 -> 47;
            case 25 -> 42;
            case 26 -> 43;
            case 27 -> 57;
            case 28 -> 40;
            case 29 -> 50;
            case 30 -> 60;
            case 31 -> 49;
            case 32 -> 38;
            case 33 -> 61;
            case 34 -> 30;
            case 35 -> 23;
            case 36 -> 48;
            case 37 -> 45;
            case 38 -> 62;
            case 39 -> 18;
            case 40 -> 34;
            case 41 -> 10;
            case 42 -> 24;
            case 43 -> 44;
            case 44 -> 51;
            case 45 -> 13;
            case 46 -> 33;
            case 47 -> 7;
            case 48 -> 9;
            case 49 -> 41;
            case 50 -> 56;
            case 51 -> 15;
            case 52 -> 46;
            case 53 -> 3;
            case 54 -> 27;
            case 55 -> 31;
            case 56 -> 37;
            case 57 -> 39;
            case 58 -> 8;
            case 59 -> 59;
            case 60 -> 52;
            case 61 -> 36;
            case 62 -> 28;
            default -> 5;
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
        Rusherhack$180.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ".{W\u0011=\u0013%tF^V\u00111w";
        objectArray[1] = "\r%\fM\u0011\u0015\u0006*\u001d\u0002|\u0015\u00067\t";
        objectArray[2] = "\u00012\u0010.(>\n=\u0001aU&\u0019:\b(";
        objectArray[3] = "Vt\u0013en\u007fJn\u00119tkZmZ(pc\\h\u0000eugIjZ\u00be";
        objectArray[4] = "H\u0017Yg\u0005ta.E}\u0007({:U~L9\u007f2S{\u0016tz6FyL\u00af(";
        objectArray[5] = "\u007fV$LI\u000bcL&\u0010S\u001fsOm\u0001T\fu\n6\u0016R\u0012c\n\u0013\u0003R\f";
        objectArray[6] = "\\.\"*l;@4 vv/P7kgr'V21*\u007f>Zr0m09Z2!ki`P3+p{6Gr\u0006kp:V$1E}:Z3+";
        objectArray[7] = "Z8\r0C\u0014s\u0001\u0011*AHi\u0015\u0001)\nYm\u001d\u0007,P\u0014h\u0019\u0012.\n\u00cf:";
        objectArray[8] = "v%;>?q}**q^\u007fv!.+";
        objectArray[9] = "v:\u0000i#\u0002*2\u000bmJIMe\fw2\u0019- \tozet:\u0013v6\u00051?\u000b>J";
        objectArray[10] = "%kLX\f\u0005egVY4\u0195\u001fk\u0011\b\f\u0003t5\u0014\u001aW";
        objectArray[11] = "\u001f\b\\\u0011>)CR\u0015-0)BMCj @Z[N\\6+_\u0001H-w&_HRM2#G\u0000.\u0014v2\u001a@GH,{&";
        objectArray[12] = "\u0014T\nL$\u0002TX\u0010M\u001c/j %1X$u5nH!\u0001\u0010Q\t\b-\u001b\u0011";
        objectArray[13] = "9T3\u000e\rEyX)\u000f5}C(\u000b}qcX5W\n\bF=Q0J\u0004\\<";
        objectArray[14] = "_A\rhi\u0000Z\\\u001f,VIc\u0017\u0006..\u0019\u0003R\u00036feZH\u0019/*\u0005\u001fM\u0001gV";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0006\u0014I&\rbF\u0018S'5\u0448<\u0014\u0014v\rdWJ\u0011dV\u0005";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$180.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$180.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$180.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$180.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$180.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$180.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$180.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$180.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$180.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$180.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$180.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$180.b(627338228605778L, 0L);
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
        Method method = Rusherhack$180.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$180.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$180.a(l, l2);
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
                clazz3 = Rusherhack$180.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$180.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$180.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$180.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$180.b(627338228605778L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$180.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$180.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$180.b(627338228605778L, 0L);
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
            if (c == '\u00d5' || c == 'H' || c == '\u00c9' || c == 'Q') {
                field = Rusherhack$180.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$180.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$180.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$180" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$180.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

