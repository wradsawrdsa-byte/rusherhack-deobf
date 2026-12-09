/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RainbowEnchant
extends ToggleableModule {
    public static final ColorSetting r;
    public static RainbowEnchant field79;
    public static final BooleanSetting string56;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public RainbowEnchant() {
        super("RainbowEnchant", "Makes the enchant glint rainbow", ModuleCategory.RENDER);
        long l = a ^ 0x383C3F780AB2L;
        RainbowEnchant module_0FEF57 = this;
        long unused0 = 0x58475B2DF01D410DL ^ l;
        long unused1 = 0x25C767ADD95974B4L ^ l;
        field79 = module_0FEF57;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = r;
        settingArray[5 >> 2] = string56;
        module_0FEF57.registerSettings(settingArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x31F9;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RainbowEnchant", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            RainbowEnchant.c[n2] = RainbowEnchant.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RainbowEnchant.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RainbowEnchant" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 58;
            case 1 -> 26;
            case 2 -> 35;
            case 3 -> 43;
            case 4 -> 62;
            case 5 -> 10;
            case 6 -> 2;
            case 7 -> 19;
            case 8 -> 59;
            case 9 -> 47;
            case 10 -> 28;
            case 11 -> 24;
            case 12 -> 55;
            case 13 -> 29;
            case 14 -> 36;
            case 15 -> 45;
            case 16 -> 8;
            case 17 -> 49;
            case 18 -> 23;
            case 19 -> 13;
            case 20 -> 7;
            case 21 -> 60;
            case 22 -> 12;
            case 23 -> 44;
            case 24 -> 5;
            case 25 -> 0;
            case 26 -> 9;
            case 27 -> 51;
            case 28 -> 25;
            case 29 -> 38;
            case 30 -> 48;
            case 31 -> 39;
            case 32 -> 40;
            case 33 -> 30;
            case 34 -> 57;
            case 35 -> 14;
            case 36 -> 1;
            case 37 -> 46;
            case 38 -> 56;
            case 39 -> 3;
            case 40 -> 61;
            case 41 -> 41;
            case 42 -> 18;
            case 43 -> 54;
            case 44 -> 50;
            case 45 -> 33;
            case 46 -> 16;
            case 47 -> 6;
            case 48 -> 4;
            case 49 -> 34;
            case 50 -> 63;
            case 51 -> 22;
            case 52 -> 52;
            case 53 -> 17;
            case 54 -> 32;
            case 55 -> 31;
            case 56 -> 37;
            case 57 -> 15;
            case 58 -> 27;
            case 59 -> 20;
            case 60 -> 21;
            case 61 -> 42;
            case 62 -> 11;
            default -> 53;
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
        RainbowEnchant.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "[\u000e\u0007\u0018S\u0015G\u0014\u0005DI\u0001W\u0017NUM\tQ\u0012\u0014\u0018@\u0010]R\u0006S@\u0014A\u000e\u0005\u0018L\u000fP\t\fS\u000f-[\u0018\u0015ZD#U\b\u0005QN\u0012M";
        objectArray[1] = "C\u0006S:\u0017\"_\u001cQf\r6O\u001f\u001aw\t>I\u001a@:\u0004'EZRq\u0004#Y\u0006Q:\b8H\u0001XqK\u001aC\u0010Ax\u0000";
        objectArray[2] = "v\t@\u0013\u0017C_0\\\t\u0015\u001fE$L\n^\u000eB7JO\u0003\bY1F\u000f\u0017C~ [\u0015\u0019\u0003J~";
        objectArray[3] = Void.TYPE;
        RainbowEnchant.g[3] = "java/lang/Void";
        objectArray[4] = " ,\"\u001aph<6 Fj|,5kWnt*01\u001akp?2k\u029e";
        objectArray[5] = "h\u0001/v'jt\u001b-*=~d\u0018f;9vb\u001d<v4on];=!kn\u001d/v\u0016pk\u001c:\u000b0ks\u001a&?";
        objectArray[6] = "(DA=D\u001d4^Ca^\t$]\bpY\u001a\"\u0018UvB\u001c.XA=t\u0007(ZCrX;\"BRzX\u000f";
        objectArray[7] = "\u0013e\u001f~&_\u0018j\u000e1J\\\u0016h\f~f";
        objectArray[8] = Boolean.TYPE;
        RainbowEnchant.g[8] = "java/lang/Boolean";
        objectArray[9] = "\rYT\u0012}P\u0011CVNgD\u0001@\u001d_cL\u0007EG\u0012nU\u000b\u0005FU!R\u000bEWSx\u000b\u0001D]Hj]\u0016\u0005pSaQ\u0007SG}lQ\u000bD]";
        objectArray[10] = "x_\f^\u0019\"sP\u001d\u0011d:`W\u0014X";
        objectArray[11] = "H\u0002\n]N\u001bT\u0018\b\u0001T\u000fD\u001bC\u0010S\u001cB^\u0018\u0007U\u0002T^;\u0016N\u001dN\u001f\u0003";
        objectArray[12] = "\u0013\r~tH]\u000e\u0018&V\tP\u0016\u001e";
        objectArray[13] = "*cKQ(\u001c!lZ\u001eI\u0012*g^D";
        objectArray[14] = "Uv C:sNvk;\u0007NyATa]iD4a\\-rD\u007f";
        objectArray[15] = "C\u0006#vb^\u001f\u0014qb\u0003L\u0015\u0019@\u007fnR\u0015>myh7E\u001ffulE\u0016_m&\u0003\f\u001bZu~jP\t\ba\u001f";
        objectArray[16] = "\\t\\)a\u0004F.\u000b\u0017'RN\u007fLk0EzsKk<YNe7.2SH~\n&;\u000eG\u001e\rn:\u0005LzO|/U!";
        objectArray[17] = "\u0004^\u0019H\"}\u0000K\u001cBMm?\f\u0019M$vVP\u000b\u001f0";
        objectArray[18] = "C\u0004Em=9\u0010\u001c\u001d.V;\u0017\u0001[8\u0011+~X\\/<*\f\u000b\u001c$oEC\u0004Em=9\u0010\u001c\u001d.V";
        objectArray[19] = "\u0000\u0011}\u0018<\u0002UO*VWR>L\"\r%\u000f^Jy\u0003-~\u0001\u0012)\u0015&\u001e\u0007I'\u001dW";
        objectArray[20] = "ku\u0002uw;o`\u0007\u007f\u0018\u027eP \u0004$r,:p\u000f2y";
        objectArray[21] = "'(D\rGC{:\u0016\u0019&Qq7!\rGLv,\u0004d\u001bPf!\u0014\u0016H\u0010mr{_E\u0015u*\u0012\u0003WGaK";
        objectArray[22] = "\u001d?k\u0005\u0012\u0006H#<Ub2`\u0001U\u0005\u0010V\u001d=;P\f\u0001M";
        objectArray[23] = "6J`^A<iW:K+a\t\u0004<]Y<i\u0002gSQM6Z7EZ-0\u00019M+";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "U$y@c\u0005Q1|J\f\u017bnvs\u00196\u0000\u0004rf\u001c<";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RainbowEnchant.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RainbowEnchant.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = RainbowEnchant.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RainbowEnchant.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RainbowEnchant.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = RainbowEnchant.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RainbowEnchant.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RainbowEnchant.o(clazz3, string2, clazz2)) != null) {
                    RainbowEnchant.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RainbowEnchant.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RainbowEnchant.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RainbowEnchant.D(930637696420349L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RainbowEnchant.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RainbowEnchant.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RainbowEnchant.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = RainbowEnchant.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RainbowEnchant.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RainbowEnchant.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RainbowEnchant.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RainbowEnchant.D(930637696420349L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RainbowEnchant.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RainbowEnchant.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RainbowEnchant.D(930637696420349L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00c0' || c == 'D' || c == '\u00c4') {
                field = RainbowEnchant.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RainbowEnchant.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RainbowEnchant.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RainbowEnchant" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RainbowEnchant.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(RainbowEnchant.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

