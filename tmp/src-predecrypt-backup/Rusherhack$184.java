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

public final class Rusherhack$184
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$184 NORMAL;
    private static final /* synthetic */ Rusherhack$184[] field73;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$184 valueOf(String string) {
        long l = a ^ 0x3614D99F2C17L;
        return (Rusherhack$184)((Object)Rusherhack$184.a("z", Rusherhack$184.class, (Object)string, (long)5504899535063104298L, (long)l));
    }

    private static /* synthetic */ Rusherhack$184[] field159() {
        long l = a ^ 0x105D5F537DBEL;
        Rusherhack$184[] enum_2F96E2Array = new Rusherhack$184[3 & 5];
        enum_2F96E2Array[3 >> 2] = NORMAL;
        return enum_2F96E2Array;
    }

    public static Rusherhack$184[] values() {
        long l = a ^ 0x3ACEC2EA5096L;
        return (Rusherhack$184[])field73.clone();
    }

    private Rusherhack$184() {
        int n2 = n;
        Rusherhack$184 enum_2F96E2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5152866584092668443L, -9043787607808645748L, MethodHandles.lookup().lookupClass()).a(163468326262244L);
        long l = a ^ 0x6E85901A0AF7L;
        b = new Object[13];
        c = new String[13];
        Rusherhack$184.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u008a\u0083\u00afAQd\u00bc\u00a2".getBytes("ISO-8859-1"));
                String string = Rusherhack$184.a(byArray3).intern();
                NORMAL = new Rusherhack$184();
                field73 = Rusherhack$184.field159();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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
            case 1 -> 44;
            case 2 -> 42;
            case 3 -> 12;
            case 4 -> 26;
            case 5 -> 14;
            case 6 -> 22;
            case 7 -> 7;
            case 8 -> 10;
            case 9 -> 45;
            case 10 -> 0;
            case 11 -> 18;
            case 12 -> 2;
            case 13 -> 63;
            case 14 -> 37;
            case 15 -> 20;
            case 16 -> 55;
            case 17 -> 50;
            case 18 -> 13;
            case 19 -> 21;
            case 20 -> 40;
            case 21 -> 61;
            case 22 -> 30;
            case 23 -> 5;
            case 24 -> 56;
            case 25 -> 24;
            case 26 -> 47;
            case 27 -> 31;
            case 28 -> 33;
            case 29 -> 48;
            case 30 -> 38;
            case 31 -> 35;
            case 32 -> 57;
            case 33 -> 28;
            case 34 -> 25;
            case 35 -> 19;
            case 36 -> 49;
            case 37 -> 36;
            case 38 -> 62;
            case 39 -> 52;
            case 40 -> 1;
            case 41 -> 17;
            case 42 -> 58;
            case 43 -> 54;
            case 44 -> 53;
            case 45 -> 51;
            case 46 -> 8;
            case 47 -> 11;
            case 48 -> 59;
            case 49 -> 16;
            case 50 -> 60;
            case 51 -> 6;
            case 52 -> 27;
            case 53 -> 29;
            case 54 -> 4;
            case 55 -> 15;
            case 56 -> 41;
            case 57 -> 32;
            case 58 -> 39;
            case 59 -> 43;
            case 60 -> 46;
            case 61 -> 9;
            case 62 -> 34;
            default -> 23;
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
        Rusherhack$184.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "_|5l]\u0012Cf70G\u0006Se|!C\u000eU`&lF\n@b|\u04a9";
        objectArray[1] = "\u001cI]\"\\\u00185pA8^D/dQ;\u0015U+lW>O\u0018.hB<\u0015\u04dd|";
        objectArray[2] = "\u001c3K'On5\nW=M2/\u001eG>\u0006#+\u0016A;\\n.\u0012T9\u0006\u04ab|";
        objectArray[3] = "6\u0018\u0010fGX*\u0002\u0012:]L:\u0001Y+YD<\u0004\u0003fT]0D\u0011-TY,\u0018\u0012fVB4\u0007\u0016&Q\u00038\u0018\u0010feA8\u0013\u0012:gH?\u000f\u0005-[N<";
        objectArray[4] = "5\r\\%N8>\u0002Mj3 -\u0005D#";
        objectArray[5] = "\u0006X-1Iv\rW<~\"t\u0019T";
        objectArray[6] = "{_L>0?pP]q]?pMI";
        objectArray[7] = "#U\u001b#\u0000U(Z\nla[#Q\u000e6";
        objectArray[8] = "\u000f[[\u0005;N\u001a^\u001b;\u019c#Q\u001bCRo\u001cTXEF\u0002";
        objectArray[9] = "T_h\u001b]y\u001fPg\u00187h\u0006_\u007f\u001bpxo\u0007k\r\u0006}\u0003_hHJ\u0016T\u0003}\u000eR'\u0006V=H7-\u000bQo\u001cXf\u0004^lv";
        objectArray[10] = "\u0004}\u0000\u0003\u0003[\u0011x@=\u01216Z=\u0018TW\t_~\u001e@";
        objectArray[11] = "\u0016,AzBg\u001d!A-0p,v\u0012>H9\u001d$G~\u000e\\\u0017uU9UmE \u0015\u007f0";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u0014r:>\u007f~\u0001wz\u0000\u0000T)\b\bDFtL6\u007f9+aIv";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$184.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$184.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$184.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$184.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$184.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$184.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$184.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$184.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$184.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$184.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$184.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$184.b(513630593836244L, 0L);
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
        Method method = Rusherhack$184.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$184.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$184.a(l, l2);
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
                clazz3 = Rusherhack$184.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$184.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$184.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$184.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$184.b(513630593836244L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$184.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$184.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$184.b(513630593836244L, 0L);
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
            if (c == '\u00c3' || c == '\u00d3' || c == '\u00cf' || c == 'A') {
                field = Rusherhack$184.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$184.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$184.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$184" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$184.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

