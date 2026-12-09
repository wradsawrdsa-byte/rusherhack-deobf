/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.Rusherhack$81;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl43 {
    public static final ScheduledThreadPoolExecutor field138;
    public static final ExecutorService field363;
    public static final ExecutorService field33;
    private static boolean field149;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2754304807616086910L, -8840860924320405312L, MethodHandles.lookup().lookupClass()).a(279602582275483L);
        long l = a ^ 0x591691EDA2FFL;
        b = new Object[24];
        c = new String[24];
        RusherhackImpl43.a();
        if (!RusherhackImpl43.invoke58()) {
            RusherhackImpl43.string82(true);
        }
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
        String string = "vUW\u009a\u008e\u00d6\u00cf\u00b5qK\u00aemN\u00f9\u00a5\u00f6\u0010\u000e\u009ff\u00abJW|]~ \u00b6\u00f8\u0001{\r\u0013\u0010\u000e\u009ff\u00abJW|]\u00f5\u00af\u00b7\u00f9D\u001e\u0002o";
        int n2 = "vUW\u009a\u008e\u00d6\u00cf\u00b5qK\u00aemN\u00f9\u00a5\u00f6\u0010\u000e\u009ff\u00abJW|]~ \u00b6\u00f8\u0001{\r\u0013\u0010\u000e\u009ff\u00abJW|]\u00f5\u00af\u00b7\u00f9D\u001e\u0002o".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl43.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                field33 = Executors.newFixedThreadPool(3, new Rusherhack$81(RusherhackImpl25.field83(stringArray[2])));
                field363 = Executors.newFixedThreadPool(3, new Rusherhack$81(Animation.$(stringArray[0])));
                field138 = new ScheduledThreadPoolExecutor(3, new Rusherhack$81(RusherhackImpl25.field83(stringArray[1])));
                field138.setRemoveOnCancelPolicy((5 >> 2) != 0);
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Future<?> string23(Runnable runnable) {
        long l = a ^ 0x54EAB6039B44L;
        return field33.submit(runnable);
    }

    public static Future<?> string12(Runnable runnable) {
        long l = a ^ 0x62DAA62A6B30L;
        return field363.submit(runnable);
    }

    public static void string82(boolean bl) {
        field149 = bl;
    }

    public static boolean decode2() {
        return field149;
    }

    public static boolean invoke58() {
        boolean bl = RusherhackImpl43.decode2();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl43.a(class_1512);
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 32;
            case 1 -> 16;
            case 2 -> 7;
            case 3 -> 37;
            case 4 -> 43;
            case 5 -> 10;
            case 6 -> 14;
            case 7 -> 5;
            case 8 -> 61;
            case 9 -> 41;
            case 10 -> 53;
            case 11 -> 18;
            case 12 -> 40;
            case 13 -> 6;
            case 14 -> 26;
            case 15 -> 30;
            case 16 -> 54;
            case 17 -> 9;
            case 18 -> 60;
            case 19 -> 21;
            case 20 -> 0;
            case 21 -> 23;
            case 22 -> 3;
            case 23 -> 46;
            case 24 -> 12;
            case 25 -> 39;
            case 26 -> 17;
            case 27 -> 19;
            case 28 -> 52;
            case 29 -> 24;
            case 30 -> 4;
            case 31 -> 48;
            case 32 -> 36;
            case 33 -> 11;
            case 34 -> 47;
            case 35 -> 49;
            case 36 -> 33;
            case 37 -> 45;
            case 38 -> 29;
            case 39 -> 22;
            case 40 -> 42;
            case 41 -> 28;
            case 42 -> 62;
            case 43 -> 15;
            case 44 -> 59;
            case 45 -> 20;
            case 46 -> 51;
            case 47 -> 8;
            case 48 -> 1;
            case 49 -> 56;
            case 50 -> 13;
            case 51 -> 2;
            case 52 -> 35;
            case 53 -> 25;
            case 54 -> 31;
            case 55 -> 34;
            case 56 -> 58;
            case 57 -> 27;
            case 58 -> 50;
            case 59 -> 38;
            case 60 -> 55;
            case 61 -> 63;
            case 62 -> 44;
            default -> 57;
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
        RusherhackImpl43.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "pWpBv?n_j\r;%tUsQ*/tB(f /yCrL*\u0019\u007fDpJ;/";
        objectArray[1] = "5\u001e$y;H>\u001156GQ1\u00113zyA";
        objectArray[2] = "}6KgQXc>Q(\u001cBy4Ht\rHy#\u0013@\nYb%X";
        objectArray[3] = "YamKmZE{o\u0017wNUx$\u0006sFS}~K\u014b";
        objectArray[4] = "(~vF~M4dt\u001adY$g?\u000bcJ\"\"p\u0006eU&xx\u0007b\u0016\u0006bx\u0005mL.c\u007f";
        objectArray[5] = "z\u0006\u0013~}\"q\t\u00021\u0000:b\u000e\u000bx";
        objectArray[6] = "&NYb\u0015_8FC-XE\"LZqIO\"[\u0001PXB)KZo^N\u0018G]fZN\u001c@@o~R)LZwTX";
        objectArray[7] = "}\u0005FzO\u000ec\r\\5\u0002\u0014y\u0007Ei\u0013\u001ey\u0010\u001e^\u0019\u001et\u0011Dt\u0013\b";
        objectArray[8] = Integer.TYPE;
        RusherhackImpl43.c[8] = "java/lang/Integer";
        objectArray[9] = "}VGpUqc^]?\u0018kyTDc\tayC\u001fE\u0013vrVUW\u001agcXCh";
        objectArray[10] = "E$K$xnY>IxbzI=\u0002ifrO8X$cvZ:\u0002\u0176";
        objectArray[11] = Boolean.TYPE;
        RusherhackImpl43.c[11] = "java/lang/Boolean";
        objectArray[12] = Void.TYPE;
        RusherhackImpl43.c[12] = "java/lang/Void";
        objectArray[13] = "\u001cf\u0010R\r\u0014\u0017i\u0001\u001dl\u001a\u001cb\u0005G";
        objectArray[14] = "\n\u0003;0{'H\u000f:bC70Boa-\u007f[Nmq\"\u001b\fG6o'p\u0000E&`C";
        objectArray[15] = "\u0001{\u0014\u0013/$\\,\u0000+l#Vq\u001fW\u0017g\u0003j\u000fGw;@lB+..Xz\u0005T/c@(~";
        objectArray[16] = "`\u001f\u001f\u001f_\"?@\n\u0014$\u0139ZFQ\u0018M\"%\u0010\u0007\u001cH";
        objectArray[17] = "h[lTvk/TiUL\u012fW\n<Q\"b<\u0006>A-\u0006k\u000fe_(mg\ruPL";
        objectArray[18] = "+iy-b\u0012t6l&\u0019\u03c9\u00113}!dG 0m!cw!kx|r\fp|;!\u0019";
        objectArray[19] = "[\u0017$\u001c\ne\u0004H1\u0017q\u03afaO5\u0018I8\u001b\u0012b\f";
        objectArray[20] = "\u0016-\u0007MH=Ir\u0012F3\u023b,w\u0003ANh\u001dt\u0013AIX";
        objectArray[21] = "\u0012..zqCMq;q\n\u00fc(v?~2\u001eR+hj";
        objectArray[22] = "*\u0014\u0015:\u007fGf\u0000]cOCz\u0005+k?H{&\u0005p\"L{\"\u0002m+%*\u0006\u0006t=W)\u0018\u000beO\u001bh\u0000_o~To\u0010\u0002\nrJ}B]p/\u001diz";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "6\u000ei\u000f^\u0012`Xm\n;\u0016gBZ\u000b^\ntSG\u0000p\u0004lUm\u0002c\nn_k\u0017;Rp\\}V\nQ`\\zf\u000b\nu\u0001k\u001dZ\u001d6\\\u0000";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl43.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl43.b[n] = clazz = Class.forName(c[n]);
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
        Field field = RusherhackImpl43.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl43.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl43.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl43.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl43.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl43.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl43.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl43.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl43.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl43.b(980561389540348L, 0L);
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
        Method method = RusherhackImpl43.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl43.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl43.a(l, l2);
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
                clazz3 = RusherhackImpl43.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl43.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl43.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl43.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl43.b(980561389540348L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl43.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl43.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl43.b(980561389540348L, 0L);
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
            if (c == '\u00fb' || c == '\u00c2' || c == 'l' || c == 'E') {
                field = RusherhackImpl43.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl43.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl43.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl43" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl43.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

