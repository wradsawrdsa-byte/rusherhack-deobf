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

public final class Rusherhack$174
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$174 OFF;
    private static final /* synthetic */ Rusherhack$174[] string57;
    public static final /* enum */ Rusherhack$174 HP;
    public static final /* enum */ Rusherhack$174 PERCENTAGE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$174[] field383() {
        long l = a ^ 0x6633F11FA5B7L;
        Rusherhack$174[] enum_18155EArray = new Rusherhack$174[3];
        enum_18155EArray[5 >> 3] = OFF;
        enum_18155EArray[3 >> 1] = HP;
        enum_18155EArray[2] = PERCENTAGE;
        return enum_18155EArray;
    }

    public static Rusherhack$174 valueOf(String string) {
        long l = a ^ 0x2D34356F5BA5L;
        return (Rusherhack$174)((Object)Rusherhack$174.a("\u00ca", Rusherhack$174.class, (Object)string, (long)-443582218212196589L, (long)l));
    }

    private Rusherhack$174() {
        int n2 = n;
        Rusherhack$174 enum_18155E = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(4483309750287953309L, -6530991982586986779L, MethodHandles.lookup().lookupClass()).a(70958470238213L);
        long l = a ^ 0x30BDBB4B7189L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$174.a();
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
        String string = "n\u0097)\u00b7\u00d1\n\u00f2V\b\u00b3\u0006\u0015.\u0090\f\u009e\u0014\u0010\u00ee8lYE\u00b0M7\u00dd\u00c1\u00ed\u00e6L\u00b2\u0013\u00bd";
        int n2 = "n\u0097)\u00b7\u00d1\n\u00f2V\b\u00b3\u0006\u0015.\u0090\f\u009e\u0014\u0010\u00ee8lYE\u00b0M7\u00dd\u00c1\u00ed\u00e6L\u00b2\u0013\u00bd".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$174.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                OFF = new Rusherhack$174();
                HP = new Rusherhack$174();
                PERCENTAGE = new Rusherhack$174();
                string57 = Rusherhack$174.field383();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$174[] values() {
        long l = a ^ 0x74795244A4BEL;
        return (Rusherhack$174[])string57.clone();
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
            case 0 -> 17;
            case 1 -> 52;
            case 2 -> 62;
            case 3 -> 36;
            case 4 -> 9;
            case 5 -> 12;
            case 6 -> 48;
            case 7 -> 34;
            case 8 -> 22;
            case 9 -> 45;
            case 10 -> 1;
            case 11 -> 37;
            case 12 -> 5;
            case 13 -> 38;
            case 14 -> 43;
            case 15 -> 31;
            case 16 -> 10;
            case 17 -> 0;
            case 18 -> 33;
            case 19 -> 61;
            case 20 -> 26;
            case 21 -> 60;
            case 22 -> 59;
            case 23 -> 49;
            case 24 -> 8;
            case 25 -> 44;
            case 26 -> 6;
            case 27 -> 23;
            case 28 -> 46;
            case 29 -> 47;
            case 30 -> 11;
            case 31 -> 2;
            case 32 -> 28;
            case 33 -> 27;
            case 34 -> 14;
            case 35 -> 30;
            case 36 -> 20;
            case 37 -> 51;
            case 38 -> 25;
            case 39 -> 3;
            case 40 -> 50;
            case 41 -> 54;
            case 42 -> 41;
            case 43 -> 42;
            case 44 -> 16;
            case 45 -> 13;
            case 46 -> 24;
            case 47 -> 57;
            case 48 -> 35;
            case 49 -> 19;
            case 50 -> 63;
            case 51 -> 21;
            case 52 -> 56;
            case 53 -> 55;
            case 54 -> 15;
            case 55 -> 4;
            case 56 -> 39;
            case 57 -> 7;
            case 58 -> 58;
            case 59 -> 40;
            case 60 -> 53;
            case 61 -> 18;
            case 62 -> 29;
            default -> 32;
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
        Rusherhack$174.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "g*<vHx{0>*Rlk3u;Vdm6/vS`x4u\u0489";
        objectArray[1] = "]x]~SftAAdQ:nUQg\u001a+j]Wb@foYB`\u001a\u0499=";
        objectArray[2] = "QKT,C\u001dMQVpY\t]R\u001da]\u0001[WG,P\u0018W\u0017UgP\u001cKKV,R\u0007STRlUF_KT,s\u0004QZXPT\u000e[KVlR\r";
        objectArray[3] = "Kg!\u0018I7@h0W4/So9\u001e";
        objectArray[4] = "%<O\u001d}\r9&MAg\u0019)%\u0006P`\n/`]Gf\u00149`{G}\u0011$)}Gf\u00149";
        objectArray[5] = "\u0010jOXYV\u001be^\u00172T\u000ff";
        objectArray[6] = "2G3dG69H\"+*69U6";
        objectArray[7] = "C\r\u0014}2Sj4\bg0\u000fp \u0018d{\u001et(\u001ea!Sq,\u000bc{\u04ac#";
        objectArray[8] = "K\u0006E[*,@\tT\u0014K\"K\u0002PN";
        objectArray[9] = "52:,BW9t;Ec+_@\u000e\u0003g/JFCu\u0002\u001flrryD\u001e";
        objectArray[10] = " !\\/\u007f),g]FF@\u0010(\u001c?oa!$Z>";
        objectArray[11] = "\n7cv@\u007f[71e991ano]hM7?|T\u0015\u000b;e`Di]jvi9";
        objectArray[12] = "i^X5:{e\u0018Y\\\u0004\u0004\u0017g\u0011e:# V\u001d#;";
        objectArray[13] = "\u0012\u0005`I7q\u0016\u0006fQTa@\u000egC\u0013q)VxP9$\u0019\u0012~\\7\u001f\u0013\nqJ)cE[bCT$F\u0010}M: E\u0016e.";
        objectArray[14] = "\\O_\tOlP\t^`\u03fd]P\u0007]^H2Q\u0007E\u000b6";
        objectArray[15] = "\f\u000f<t\u001dg\fI9lx35I7v\u001cbI\u001ffe\u0015\u001f\u000f\u0013<y\u0005cYB/px";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "rE@.+\u0005~\u0003AG\u02724~\rBy,[\u007f\rZ,";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$174.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$174.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$174.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$174.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$174.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$174.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$174.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$174.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$174.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$174.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$174.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$174.b(608126676943553L, 0L);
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
        Method method = Rusherhack$174.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$174.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$174.a(l, l2);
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
                clazz3 = Rusherhack$174.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$174.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$174.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$174.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$174.b(608126676943553L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$174.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$174.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$174.b(608126676943553L, 0L);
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
            if (c == '\u00c2' || c == '\u00ed' || c == 'W' || c == 'i') {
                field = Rusherhack$174.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$174.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$174.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$174" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$174.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

