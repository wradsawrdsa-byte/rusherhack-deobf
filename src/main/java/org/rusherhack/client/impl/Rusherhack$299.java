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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$299
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$299 STATIC;
    private static final /* synthetic */ Rusherhack$299[] field181;
    public static final /* enum */ Rusherhack$299 DYNAMIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$299 valueOf(String string) {
        long l = a ^ 0x77F11B3C8F53L;
        return (Rusherhack$299)((Object)Rusherhack$299.a("j", Rusherhack$299.class, (Object)string, (long)7809532941460525798L, (long)l));
    }

    private Rusherhack$299() {
        int n2 = n;
        Rusherhack$299 enum_DEDB15 = this;
    }

    private static /* synthetic */ Rusherhack$299[] string140() {
        long l = a ^ 0x11899ED65CD5L;
        Rusherhack$299[] enum_DEDB15Array = new Rusherhack$299[2];
        enum_DEDB15Array[3 & 4] = DYNAMIC;
        enum_DEDB15Array[5 >> 2] = STATIC;
        return enum_DEDB15Array;
    }

    public int invoke105(class_1792 object) {
        long l = a ^ 0x16197D5F0CD6L;
        Rusherhack$299 enum_DEDB15 = object2;
        Object object2 = object;
        object = enum_DEDB15;
        try {
            if (object == DYNAMIC) {
                return ColorUtils.transparency(Search.invoke106.field622.field98((class_1792)object2), Search.invoke106.field569.getAlpha());
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$299.a(class_1512);
        }
        return Search.invoke106.field569.getValueRGB();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(326230695804315483L, 67160180320243347L, MethodHandles.lookup().lookupClass()).a(12844879932609L);
        long l = a ^ 0x5280AADB36DFL;
        b = new Object[37];
        c = new String[37];
        Rusherhack$299.a();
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
        String string = "*(\u0003E\u00af\u008a\f\u008f\b\u009ab\u0082\u009b\u0094_\u0082\u00ec";
        int n2 = "*(\u0003E\u00af\u008a\f\u008f\b\u009ab\u0082\u009b\u0094_\u0082\u00ec".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$299.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                DYNAMIC = new Rusherhack$299();
                STATIC = new Rusherhack$299();
                field181 = Rusherhack$299.string140();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public int field173(class_1297 object) {
        long l = a ^ 0x4EC60247E961L;
        Rusherhack$299 enum_DEDB15 = class_12972;
        class_1297 class_12972 = object;
        object = enum_DEDB15;
        try {
            if (object == DYNAMIC) {
                return ColorUtils.transparency(Search.invoke106.field201.field127(class_12972.method_5864()), Search.invoke106.field569.getAlpha());
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$299.a(class_1512);
        }
        return Search.invoke106.field569.getValueRGB();
    }

    public int string85(int n) {
        long l = a ^ 0x589B4EA05998L;
        int n2 = n;
        Rusherhack$299 enum_DEDB15 = this;
        try {
            if (enum_DEDB15 == DYNAMIC) {
                return ColorUtils.transparency(n2, Search.invoke106.field569.getAlpha());
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$299.a(class_1512);
        }
        return Search.invoke106.field569.getValueRGB();
    }

    public static Rusherhack$299[] values() {
        long l = a ^ 0x3F5AC1164EF8L;
        return (Rusherhack$299[])field181.clone();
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
            case 0 -> 36;
            case 1 -> 20;
            case 2 -> 33;
            case 3 -> 30;
            case 4 -> 46;
            case 5 -> 49;
            case 6 -> 7;
            case 7 -> 40;
            case 8 -> 0;
            case 9 -> 24;
            case 10 -> 51;
            case 11 -> 19;
            case 12 -> 8;
            case 13 -> 11;
            case 14 -> 60;
            case 15 -> 13;
            case 16 -> 53;
            case 17 -> 5;
            case 18 -> 39;
            case 19 -> 45;
            case 20 -> 56;
            case 21 -> 17;
            case 22 -> 54;
            case 23 -> 50;
            case 24 -> 32;
            case 25 -> 2;
            case 26 -> 15;
            case 27 -> 29;
            case 28 -> 37;
            case 29 -> 42;
            case 30 -> 58;
            case 31 -> 31;
            case 32 -> 16;
            case 33 -> 55;
            case 34 -> 35;
            case 35 -> 22;
            case 36 -> 38;
            case 37 -> 44;
            case 38 -> 28;
            case 39 -> 43;
            case 40 -> 18;
            case 41 -> 12;
            case 42 -> 27;
            case 43 -> 57;
            case 44 -> 21;
            case 45 -> 61;
            case 46 -> 62;
            case 47 -> 59;
            case 48 -> 41;
            case 49 -> 52;
            case 50 -> 6;
            case 51 -> 23;
            case 52 -> 4;
            case 53 -> 48;
            case 54 -> 9;
            case 55 -> 3;
            case 56 -> 47;
            case 57 -> 10;
            case 58 -> 26;
            case 59 -> 34;
            case 60 -> 1;
            case 61 -> 14;
            case 62 -> 25;
            default -> 63;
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
        Rusherhack$299.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "r\\\u0005\u0014EUr\\\u0012HIZh\u0017\u0012VIOof@\b\u0011\u000b";
        objectArray[1] = "P\u0007\u0001(XtP\u0007\u0016tT{JL\u0016jTnM=D4\f$";
        objectArray[2] = "eo%\u000e\u001a)yu'R\u0000=ivlC\u00045os6\u000e\u00011zql\u0350";
        objectArray[3] = "*\u001dj,2<6\u0007hp((&\u0004#a,  \u0001y,)$5\u0003#\u0263";
        objectArray[4] = "\\\u001fj~IT@\u0005h\"S@P\u0006#3WHV\u0003y~RLC\u0001#\u001c";
        objectArray[5] = "Med5twQ\u007ffincA|-xjkGyw5grK9p~rvKyd5EmNxqHcvV~m|";
        objectArray[6] = Integer.TYPE;
        Rusherhack$299.c[6] = "java/lang/Integer";
        objectArray[7] = "t\u0019@\u001c\u0001qh\u0003B@\u001bex\u0000\tQ\u001cv~ERF\u001ahhEd]\u001fki>S[\u001fw";
        objectArray[8] = "Q&.d\u0017\bQ&98\u001b\u0007Km9&\u001b\u0012L\u001ck\u007fK";
        objectArray[9] = "\b0!BTk\u0014*#\u001eN\u007f\u0004)h\u000fJw\u0002,2BGn\u000el3\u0018Or\u0014l)\u000eL{\u000465Bvr\u0006;#\u001eop\u001772";
        objectArray[10] = "T\u007fcx\u001e__pr7cGLw{~";
        objectArray[11] = "R\u0003e$\u0001\u0007N\u0019gx\u001b\u0013^\u001a,i\u001f\u001bX\u001fv$\u0012\u0002T_wc]\u0005T\u001ffe\u0004\\j\u0018ln\u001c\u0005k\u0018g};\u0013S\u0015no\u00010\\\u0002g";
        objectArray[12] = "Th4zK\u0015}Q(`IIgE8c\u0002XcM>fX\u0015fI+d\u0002w4";
        objectArray[13] = "\u001c\u0015S=\u0007\u001a5,O'\u0005F/8_$NW+0Y!\u0014\u001a.4L#Nx|";
        objectArray[14] = "\u00014\u00146,d\n;\u0005yGf\u001e8";
        objectArray[15] = "\u0002yx\u007f0E\tvi0]E\tk}";
        objectArray[16] = "\u0002\u001c9'\u0019G\u001e\u0006;{\u0003S\u000e\u0005pj\u0007[\b\u0000*'\u0002_\u001d\u0002p\u02ae";
        objectArray[17] = "5\u0016\u007f3\u000795\u0016ho\u000b6/]hq\u000b#(,:*Sb";
        objectArray[18] = "7v\u001a\u001c;`<y\u000bSZn7r\u000f\t";
        objectArray[19] = "\u0011a\u001d\u0003ic\u0011m\u001c`60PlA\f\u0004`\u001c2\u001a`!%JoT\u0010:1R\f";
        objectArray[20] = "xo\u0011\u0016&p(+P\u0010\u0016\u0180B%UV/-!nTCz";
        objectArray[21] = "\f,\u0015oG8K2\u0013) \u01e55u\u000ft\\vX+Pt\u001b";
        objectArray[22] = "(g$4NJx#e2~9CZ\u0010J?>\u0012&\"rEE-vf3C";
        objectArray[23] = "'\u0007!\u0010W\f`X!Tf\u001aq\u001a\u0012J\u001e\u0015ufg\u001f\u001fDc\u0002gJW\u0016\u001c";
        objectArray[24] = "j\u0014>\u007f>i:M~x@*TJn\"\"gd\u0010;*p\u0006k\u001a8y!61O0+@";
        objectArray[25] = "\u0018Y{m}\u001cU\u0018%xBZ(Zs. \u0017\u0018\u0000&&rv\u0017\n%u#FM_-'B";
        objectArray[26] = "(J\u0003zbWo\u0015\u0003>SA~W'-7S~q6\u000eS\u0012\"RH;7\u0012w\u001a\u001aD";
        objectArray[27] = "\"\u0006\u0019~Pqe\u0018\u001f87\u04e8\u001b\\\u0002~O'*\u001b\u001cx\t";
        objectArray[28] = "\u0016\u0001p\u001b,\"H^p\\S\u0121,\u0011k\u00010=\\\n\u007f\u0019Ss\u001d\u001a\"\u00187sHRpg";
        objectArray[29] = "Ae\u0005a\u001f\u0011RdGnc\u014a+l\u0006z\u001e\u0017Su@q]~\u00176F/\u001c\u001a\u0017c\u000e}c";
        objectArray[30] = "]7'mH3\u001a)!+/\u04f0do>o\u00113\u001d(aoU";
        objectArray[31] = "/\u001ct\u0019\u0010v\u007fX5\u001f \u0012I.UckI/\u001ct\u0019\u0010v\u007fX5\u001f";
        objectArray[32] = "\u0019|dsM*U+c|v.^$9j\u000e;^ 9z\u0007R\u0018|& \t6\u0018)nrvn\u00154nn\u0012n@|<\u0011Jc]| uJ6\u0015._";
        objectArray[33] = "V\t0\u001d7!@Oy]O/VQ5O\b??\\+N4jAE-LsQ\u0000Zq@.aZ\u000fy\u0012O8\u0003MwZ?.E\u00047\"";
        objectArray[34] = "r,-\u0003;1\"hl\u0005\u000b\u050fHfiC2l+-hVg\u000e";
        objectArray[35] = "\u0018+{!\r>_5}gj\u056d!\"ac\u0015sN1`!\u001a";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "6SS\u0010[<f\u0017\u0012\u0016kj\f\u0015PRV{7TGE\u0007\u00031VW\u0016\u00138pA@Gk";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$299.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$299.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$299.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$299.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$299.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$299.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$299.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$299.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$299.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$299.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$299.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$299.b(1305646968591262L, 0L);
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
        Method method = Rusherhack$299.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$299.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$299.a(l, l2);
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
                clazz3 = Rusherhack$299.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$299.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$299.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$299.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$299.b(1305646968591262L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$299.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$299.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$299.b(1305646968591262L, 0L);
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
            if (c == 'f' || c == '\u00a3' || c == 'u' || c == '\u00f9') {
                field = Rusherhack$299.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$299.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$299.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$299" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$299.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

