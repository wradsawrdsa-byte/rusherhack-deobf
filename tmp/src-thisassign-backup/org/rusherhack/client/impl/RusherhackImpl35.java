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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.IRusherhack3;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public class RusherhackImpl35
implements IRusherhack3 {
    private final IModule field550;
    private static String string37;
    private static final long a;
    private static final String c;
    private static final Object[] g;
    private static final String[] h;

    @Override
    public Runnable invoke66() {
        return () -> {
            block5: {
                Object object;
                RusherhackImpl35 c_9FE0F9;
                long l;
                block4: {
                    l = a ^ 0x1F8A03652831L;
                    CallSite callSite = RusherhackImpl35.b("\u00a2", (long)4384495115691742249L, (long)l);
                    c_9FE0F9 = this;
                    object = this = RusherhackImpl35.b("\u00c9", (Object)RusherhackImpl35.b("\u00b5", (long)4384409142049899409L, (long)l), (long)4384557533222996002L, (long)l).getClickGuiHandler();
                    try {
                        try {
                            if (callSite == null) break block4;
                            if (!(object instanceof RusherhackImpl32)) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)RusherhackImpl35.b("\u00a2", (Object)class_1512, (long)4384639307100817401L, (long)l);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)RusherhackImpl35.b("\u00a2", (Object)class_1513, (long)4384639307100817401L, (long)l);
                    }
                }
                RusherhackImpl35.b("\u00c9", (Object)((RusherhackImpl32)object), (Object)RusherhackImpl35.b("N", (Object)c_9FE0F9, (long)4384802724060513413L, (long)l), null, (long)4386154134226884649L, (long)l);
            }
        };
    }

    public IModule field409() {
        long l = a ^ 0x23DDA2638A24L;
        return this.field550;
    }

    public RusherhackImpl35(IModule object) {
        RusherhackImpl35 c_9FE0F9 = object2;
        Object object2 = object;
        object = c_9FE0F9;
        object();
        ((RusherhackImpl35)object).field550 = object2;
    }

    @Override
    public String field476() {
        long l = a ^ 0x64F156F94217L;
        return this.field550.getCategory().getDisplayName() + c + this.field550.getDisplayName();
    }

    public static void field494(String string) {
        string37 = string;
    }

    public static String field308() {
        return string37;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6839821083136615034L, 340697819399956048L, MethodHandles.lookup().lookupClass()).a(142244253106929L);
        long l = a ^ 0x304FE00DE848L;
        g = new Object[25];
        h = new String[25];
        RusherhackImpl35.a();
        if (RusherhackImpl35.field308() == null) {
            RusherhackImpl35.field494("PymA9");
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\n\u00dd8\u00a7\u00fbt\u00a0e".getBytes("ISO-8859-1"));
                c = RusherhackImpl35.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 b(class_151 class_1512) {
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
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 54;
            case 1 -> 18;
            case 2 -> 11;
            case 3 -> 49;
            case 4 -> 22;
            case 5 -> 57;
            case 6 -> 20;
            case 7 -> 23;
            case 8 -> 9;
            case 9 -> 35;
            case 10 -> 10;
            case 11 -> 51;
            case 12 -> 63;
            case 13 -> 15;
            case 14 -> 30;
            case 15 -> 59;
            case 16 -> 43;
            case 17 -> 34;
            case 18 -> 5;
            case 19 -> 56;
            case 20 -> 3;
            case 21 -> 27;
            case 22 -> 47;
            case 23 -> 33;
            case 24 -> 45;
            case 25 -> 4;
            case 26 -> 44;
            case 27 -> 16;
            case 28 -> 6;
            case 29 -> 42;
            case 30 -> 21;
            case 31 -> 8;
            case 32 -> 39;
            case 33 -> 58;
            case 34 -> 14;
            case 35 -> 37;
            case 36 -> 50;
            case 37 -> 19;
            case 38 -> 40;
            case 39 -> 13;
            case 40 -> 1;
            case 41 -> 26;
            case 42 -> 62;
            case 43 -> 25;
            case 44 -> 53;
            case 45 -> 24;
            case 46 -> 48;
            case 47 -> 31;
            case 48 -> 52;
            case 49 -> 46;
            case 50 -> 12;
            case 51 -> 28;
            case 52 -> 32;
            case 53 -> 17;
            case 54 -> 36;
            case 55 -> 0;
            case 56 -> 41;
            case 57 -> 61;
            case 58 -> 29;
            case 59 -> 38;
            case 60 -> 7;
            case 61 -> 2;
            case 62 -> 55;
            default -> 60;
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
        RusherhackImpl35.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "L\b\b\u00032\u0012P\u0012\n_(\u0006@\u0011AN,\u000eF\u0014\u001b\u0003\u041f";
        objectArray[1] = "F\u0011B[\u0017LZ\u000b@\u0007\rXJ\b\u000b\u0016\tPL\rQ[\fTY\u000f\u000b\u04d5";
        objectArray[2] = "c\u0010xJpb\u007f\nz\u0016jvo\t1\u0007n~i\fkJkz|\u000e1\u049d";
        objectArray[3] = "qP\\\t\u007f\u000fmJ^Ue\u001b}I\u0015Da\u0013{LO\tl\nw\f]Bl\u000ekP^\t`\u0015zWWB#3SM_Ra\u001f";
        objectArray[4] = "R\u0012\u00012\u001f\"Y\u001d\u0010}b:J\u001a\u00194";
        objectArray[5] = "1c~)vK-y|ul_=z7dhW;\u007fm)mS.}7\u048d";
        objectArray[6] = "\u0017Zrlb0\u000b@p0x$\u001bC;!\u007f7\u001d\u0006s'q1\rZplY\u0003\u001dIa7b ";
        objectArray[7] = "G\u0003O\u0012\t~[\u0019MN\u0013jK\u001a\u0006_\u0014yM_[Y\u000f\u007fA\u001fO\u0012(n\\\u0005AR\u001c";
        objectArray[8] = Void.TYPE;
        RusherhackImpl35.h[8] = "java/lang/Void";
        objectArray[9] = "\u001e\u0005\u000b8~K\u001e\u0005\u001cdrD\u0004N\u001czrQ\u0003?N#\"";
        objectArray[10] = "100\u0016Gy-*2J]m=)y[Ye;,#\u0016T|7l\"Q\u001b|?,2T\u001b\\?,2T}m0&;]GN?12";
        objectArray[11] = "\u0001uiJ:\u001a\u001dok\u0016 \u000e\rl \u0007'\u001d\u000b)g\n<\n\u001cao\u0007-\u001c@N@\u0005%\n\n";
        objectArray[12] = "!\u000bb}'\r=\u0011`!=\u0019-\u0012+09\u0011+\u0017q}4\b'Wc64\f;\u000b`}8\u0017*\fi6{5!\u001dp?0;/\r`4:\n7";
        objectArray[13] = "10NsmW:?_<\fY14[f";
        objectArray[14] = "M6\nri\u000e\r8Pe\r\u044atnK2<\u000eE3\u000fq1>I0Vm4]K=\u000ft\r";
        objectArray[15] = "\u0005~\u000eO)%]xOE\u0013\u009b>&MY~rW}\f\u001a*N\u0002k[\u001ao/_}OI\u0013sZ{T\u0012pqW\"M+";
        objectArray[16] = "\u000b*aG?9K$;P[c2v>^a5T1-D)\t\f*9\u0001goK9#I[";
        objectArray[17] = "\u0004\r\"\u001bX#SD%`\u050a[\u0004\\~\tW:B\nx\u00195";
        objectArray[18] = "\u00027\ri\u000erB9W~j\u0490;oTg\u0010rWn@p\u0012";
        objectArray[19] = "\u001c\u001a\u001cqDJI\u0000\u000ew+XN\u001f\"pPOG\n\u001fWBRNcTm\u0017\u0006\u0013R\t)T\u000b#";
        objectArray[20] = "0\u001e\tn\u001f+1\n\u001el/(g\u00060}S*e\u001d\u0001e/wq\u001a\u001fu\u0013!s\u000b@\u0014";
        objectArray[21] = ";\tD\u007f2\u0014}_BoP\u001ao\u001fmr1\u001ea,[w\u0010\u001cd\u000fB{*u=]XyjNp\u0003EuP";
        objectArray[22] = "F6-\u0002<K\u00068w\u0015X\u02e2\u007fnlBiKN3(\u0001d{";
        objectArray[23] = "5{\u0012\u001d\u0019:b2\u0015f\u03bcB5{\u0012\u001d\u0019:b2\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "\u0018;Mex+N9\\:\u0019xE<a`boL)\\GprE@\u0017}%&\u0018qJ9f+(";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl35.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl35.g[n] = clazz = Class.forName(h[n]);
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
        Field field = RusherhackImpl35.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl35.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl35.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl35.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl35.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl35.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl35.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl35.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl35.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl35.b(966874867739083L, 0L);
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
        Method method = RusherhackImpl35.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl35.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl35.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl35.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl35.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl35.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl35.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl35.b(966874867739083L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl35.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl35.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl35.b(966874867739083L, 0L);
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
            if (c == 'N' || c == 'S' || c == '\u00b5' || c == 'g') {
                field = RusherhackImpl35.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl35.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl35.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl35" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl35.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

