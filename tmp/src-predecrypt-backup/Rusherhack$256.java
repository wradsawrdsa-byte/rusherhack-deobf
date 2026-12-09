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

public final class Rusherhack$256
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$256 BOTH;
    public static final /* enum */ Rusherhack$256 CHAT;
    private static final /* synthetic */ Rusherhack$256[] field103;
    public static final /* enum */ Rusherhack$256 HUD;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$256 valueOf(String string) {
        long l = a ^ 0x765FB6914AB1L;
        return (Rusherhack$256)((Object)Rusherhack$256.a("G", Rusherhack$256.class, (Object)string, (long)-2399469824099498833L, (long)l));
    }

    private Rusherhack$256() {
        int n2 = n;
        Rusherhack$256 enum_ABA5F0 = this;
    }

    public static Rusherhack$256[] values() {
        long l = a ^ 0x4C89AECE186CL;
        return (Rusherhack$256[])field103.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2903773415373312019L, 5558637671795573686L, MethodHandles.lookup().lookupClass()).a(275611483734060L);
        long l = a ^ 0x6475DFF0E5ADL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$256.a();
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
        String string = "DaTW{\u00e6\u00f5\u00fd\b\f\u00f5\u0002\u00d7\u0003\u0084\u001a\u00f5\b\u00a7c\u00c1\u00f0\\\u00a6)\u0087";
        int n2 = "DaTW{\u00e6\u00f5\u00fd\b\f\u00f5\u0002\u00d7\u0003\u0084\u001a\u00f5\b\u00a7c\u00c1\u00f0\\\u00a6)\u0087".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$256.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                HUD = new Rusherhack$256();
                CHAT = new Rusherhack$256();
                BOTH = new Rusherhack$256();
                field103 = Rusherhack$256.method46();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$256[] method46() {
        long l = a ^ 0x7AF8BDF721F1L;
        Rusherhack$256[] enum_ABA5F0Array = new Rusherhack$256[3];
        enum_ABA5F0Array[2 & 5] = HUD;
        enum_ABA5F0Array[5 >> 2] = CHAT;
        enum_ABA5F0Array[2] = BOTH;
        return enum_ABA5F0Array;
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
            case 0 -> 7;
            case 1 -> 17;
            case 2 -> 39;
            case 3 -> 24;
            case 4 -> 41;
            case 5 -> 34;
            case 6 -> 33;
            case 7 -> 22;
            case 8 -> 3;
            case 9 -> 46;
            case 10 -> 1;
            case 11 -> 56;
            case 12 -> 60;
            case 13 -> 61;
            case 14 -> 4;
            case 15 -> 0;
            case 16 -> 31;
            case 17 -> 62;
            case 18 -> 47;
            case 19 -> 43;
            case 20 -> 58;
            case 21 -> 13;
            case 22 -> 35;
            case 23 -> 26;
            case 24 -> 49;
            case 25 -> 32;
            case 26 -> 15;
            case 27 -> 37;
            case 28 -> 50;
            case 29 -> 25;
            case 30 -> 2;
            case 31 -> 12;
            case 32 -> 48;
            case 33 -> 20;
            case 34 -> 38;
            case 35 -> 57;
            case 36 -> 8;
            case 37 -> 10;
            case 38 -> 14;
            case 39 -> 28;
            case 40 -> 53;
            case 41 -> 27;
            case 42 -> 9;
            case 43 -> 6;
            case 44 -> 44;
            case 45 -> 5;
            case 46 -> 42;
            case 47 -> 54;
            case 48 -> 23;
            case 49 -> 40;
            case 50 -> 19;
            case 51 -> 30;
            case 52 -> 18;
            case 53 -> 59;
            case 54 -> 52;
            case 55 -> 63;
            case 56 -> 11;
            case 57 -> 16;
            case 58 -> 45;
            case 59 -> 29;
            case 60 -> 36;
            case 61 -> 51;
            case 62 -> 55;
            default -> 21;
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
        Rusherhack$256.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "_\rm-84C\u0017oq\" S\u0014$`&(U\u0011~-#,@\u0013$\u020e";
        objectArray[1] = "86\u001aLDA\u0011\u000f\u0006VF\u001d\u000b\u001b\u0016U\r\f\u000f\u0013\u0010PWA\n\u0017\u0005R\r\u0262X";
        objectArray[2] = "yX<HfgeB>\u0014|suAu\u0005x{sD/Hub\u007f\u0004.\u0012}~e\u0004\u0012\bdgbh.\u000fxvsX";
        objectArray[3] = "\u007fHw\u007f|YtGf0\u0001Ag@oy";
        objectArray[4] = "{`5uY\u000fgz7)C\u001bwy|8G\u0013q|&uB\u0017d~|\u03f2";
        objectArray[5] = "\u0002V3\u0007f5\tY\"H\r7\u001dZ";
        objectArray[6] = "\u007fC@\u0014K\ftLQ[&\ftQE";
        objectArray[7] = "\be8>j>!\\$$hb;H4'#s?@2\"y>:D' #\u021dh";
        objectArray[8] = "\u00117\u001evC\b\u001a8\u000f9\"\u0006\u00113\u000bc";
        objectArray[9] = "\u007fA'K\u0016\u0017x\u001exz*s]\u007f)D\n\u001fmF.\u001bU";
        objectArray[10] = "GswrYa@,(C\u016eX\u0015=p\u007f\\ \u0017$}(";
        objectArray[11] = "\u00004I\u001bxl\u0007k\u0016*\u0444URzN\u0016}-PcCA\u0004";
        objectArray[12] = "q\u0002t0\u0019\b0^e;\u007f\u0014$[h&8\u0004M\u0003q.\u0014\u0018|\u0006dsNjw\u0004y%\u0016\u001b0\u0001+(\u007fVp^n-\u001d\u0017,OeK";
        objectArray[13] = "x]'AF6\u007fUm\\>sA\u0002&WP60E#\u0005]_{\u0003qUW.<\u0006#X>";
        objectArray[14] = "G\ni\u0014C9C\u0002w\t/\r|\u0001/\u0004A9\rF*VLPF\u0000x\u0006F!\u0001\u0005*\u000b/";
        objectArray[15] = "4m3PCL32lau2\u0006\u0013S\u000f\u0001\u0015k/j\b^J";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u00154\u0007D3s\u0012kXu\u0004\n2Vg\u001bq*Jv^\u001c.u";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$256.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$256.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$256.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$256.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$256.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$256.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$256.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$256.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$256.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$256.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$256.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$256.b(590332268775173L, 0L);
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
        Method method = Rusherhack$256.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$256.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$256.a(l, l2);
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
                clazz3 = Rusherhack$256.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$256.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$256.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$256.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$256.b(590332268775173L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$256.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$256.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$256.b(590332268775173L, 0L);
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
            if (c == 'J' || c == '\u00d3' || c == 'i' || c == 'L') {
                field = Rusherhack$256.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$256.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$256.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$256" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$256.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

