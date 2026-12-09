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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.AbstractCommand$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$205;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class testCommand
extends Command {
    private final boolean invoke44 = true;
    private static Setting[] field191;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public testCommand() {
        super("test", RenderImpl4.invoke117("Testing command"));
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x10E1486B0FC6L;
                    Setting[] settingArray = testCommand.invoke133();
                    testCommand c_FFB7DA = this;
                    long unused0 = 0x17375BC9A3DF7BC7L ^ l;
                    long unused1 = 0x63B111E872F517B4L ^ l;
                    c_FFB7DA.invoke44 = (2 ^ 3) != 0;
                    testCommand c_FFB7DA2 = this;
                    long unused2 = 0x3B6A228F256B63C5L ^ l;
                    long unused3 = 0x6CAA02D2CCDDC3FCL ^ l;
                    c_FFB7DA.registerSubCommand(new AbstractCommand$2(this, Pair.$("L0M-L"), RenderImpl4.invoke117("<enc:63cb06df>")));
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            if (settingArray2 != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw testCommand.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw testCommand.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"enum"})
    private String field295(Rusherhack$205 object) {
        long l = b ^ 0x2FE0064A740FL;
        testCommand c_FFB7DA = enum_5B0BDB;
        Rusherhack$205 enum_5B0BDB = object;
        object = c_FFB7DA;
        long unused0 = 0x759103A8AE26BC99L ^ l;
        return "Tested " + enum_5B0BDB.name();
    }

    public static void field284(Setting[] settingArray) {
        field191 = settingArray;
    }

    public static Setting[] invoke133() {
        return field191;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A62;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/testCommand", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            testCommand.d[n2] = testCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = testCommand.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/testCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 1;
            case 2 -> 38;
            case 3 -> 30;
            case 4 -> 61;
            case 5 -> 26;
            case 6 -> 36;
            case 7 -> 51;
            case 8 -> 24;
            case 9 -> 25;
            case 10 -> 6;
            case 11 -> 0;
            case 12 -> 40;
            case 13 -> 14;
            case 14 -> 23;
            case 15 -> 45;
            case 16 -> 41;
            case 17 -> 46;
            case 18 -> 63;
            case 19 -> 54;
            case 20 -> 5;
            case 21 -> 62;
            case 22 -> 8;
            case 23 -> 44;
            case 24 -> 58;
            case 25 -> 43;
            case 26 -> 21;
            case 27 -> 27;
            case 28 -> 9;
            case 29 -> 48;
            case 30 -> 34;
            case 31 -> 49;
            case 32 -> 47;
            case 33 -> 22;
            case 34 -> 3;
            case 35 -> 17;
            case 36 -> 18;
            case 37 -> 19;
            case 38 -> 15;
            case 39 -> 4;
            case 40 -> 33;
            case 41 -> 32;
            case 42 -> 16;
            case 43 -> 39;
            case 44 -> 57;
            case 45 -> 28;
            case 46 -> 56;
            case 47 -> 2;
            case 48 -> 35;
            case 49 -> 11;
            case 50 -> 50;
            case 51 -> 12;
            case 52 -> 20;
            case 53 -> 7;
            case 54 -> 55;
            case 55 -> 31;
            case 56 -> 59;
            case 57 -> 37;
            case 58 -> 53;
            case 59 -> 60;
            case 60 -> 42;
            case 61 -> 29;
            case 62 -> 13;
            default -> 52;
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
        testCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\u000e/\u0004g)-\u00125\u0006;39\u00026M*71\u00043\u0017g25\u00111M\u0105";
        objectArray[1] = "\u0018\u000f}?\";\u0013\u0000lp_#\u0000\u0007e9";
        objectArray[2] = "P.\u001a\u0005o\u000fL4\u0018Yu\u001b\\7SHq\u0013Z2\t\u0005t\u0017O0S\u01a2";
        objectArray[3] = "\u0003^gTA\u001f*g{NCC0skM\bR7`m\bUT,faHA\u001f\u000bw|RO_?)";
        objectArray[4] = Void.TYPE;
        testCommand.i[4] = "java/lang/Void";
        objectArray[5] = "l\u0003FF\u001b`p\u0019D\u001a\u0001t`\u001a\u000f\u000b\u0006gf_T\u001c\u0000yp_q\t\u0000g";
        objectArray[6] = "\u0017G\u001a\u0018\rs\u000b]\u0018D\u0017g\u001b^SU\u0010t\u001d\u001b\u000eS\u000br\u0011[\u001a\u0018,c\fA\u0014X\u0018";
        objectArray[7] = Boolean.TYPE;
        testCommand.i[7] = "java/lang/Boolean";
        objectArray[8] = "`\u00003 Q\fI9/:SPS-?9\u0018AT>9|EGO85<Q\fh)(&_L\\w";
        objectArray[9] = ">\u0016n'&\u000e\"\fl{<\u001a2\u000f'j8\u00124\n}'=\u0016!\b'{1\u00155\u0001{'\u014d";
        objectArray[10] = "G7\u000e%O-G7\u0019yC\"]|\u0019gC7Z\rK>\u0013";
        objectArray[11] = "B\u0006\u0015\u00186k^\u001c\u0017D,\u007fN\u001f\\U+lHZ\u0011Y)sL\u001a\u0016\u0018\u0005|^\u0000\u0000W'jn\u001b\u001f[%pI";
        objectArray[12] = "i,wp\u0001<b#f?`2i(be";
        objectArray[13] = "7(\u0017$kOj\u007f\u0015$\u0007S\u000b-U+y\u0005;p\f:v\u007f2/\u0004?}Oov\u00150\u0007";
        objectArray[14] = "VdurJ\u001f\u0006mj*r\u0572j>8|\u0010\b\u0012qg,Ls";
        objectArray[15] = "\u0005k\fd\u001eXXn\u001a\\\u001f\u0000Z|beB\u0003AkR8\u001b\u0012N\u0011";
        objectArray[16] = "E#=\u001ar>\u0005d>A\u0011\u0502|c1I{9\u0011n(CjY";
        objectArray[17] = "\u007fC\b7\u007f\u0005\"\u0018\u001d6\u0006\u0487A\u0019C2x\u0018qD\u001a#wbx\u001b\u0012&|R%B\u0003)\u0006";
        objectArray[18] = "\u0005_D`W\u007fE\u0018G;4q<\u001d@2\u000bdYK[2\f\u0018\u0003IGaH}URGf4";
        objectArray[19] = "THLjn8\u0005\u0007\u0010x\u0016!\t\u0019\u0010|j6\u001e-\fm]<\u0001\u0013\u0018az[THLjn8\u0005\u0007\u0010x\u0016`\rK\u001a{sf\u0002\u000e\u000e\u0007";
        objectArray[20] = "?\u0007S'Vuo\u000eL\u007fn\u01fd\u0003]\u001e)\fb{\u0012AyP\u00198\t\u001cr\u0012|>\u0006Yfn";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "*:`\u0014\u0016\u000fj}cOu\u0207\u0013zlG\u001f\b~wuM\u000eh(.2A\t\r.!wUu";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = testCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                testCommand.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = testCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = testCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = testCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = testCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = testCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = testCommand.g(clazz3, string2, clazz2)) != null) {
                    testCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = testCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        testCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = testCommand.n(844894984133850L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = testCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = testCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = testCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = testCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = testCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = testCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        testCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = testCommand.n(844894984133850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = testCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        testCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = testCommand.n(844894984133850L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'l' || c == '\u00dc' || c == '\u00e0') {
                field = testCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = testCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = testCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/testCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(testCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(testCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

