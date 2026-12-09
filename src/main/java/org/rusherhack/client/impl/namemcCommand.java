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
import net.minecraft.class_156;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class namemcCommand
extends Command {
    private static int invoke25;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public namemcCommand() {
        super("namemc", "Opens up a namemc window with the provided name");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x9E52588713DL;
                    int n = namemcCommand.invoke28();
                    namemcCommand c_20C327 = this;
                    long unused0 = 0x43E169E6C314274FL ^ l;
                    long unused1 = 0xE7AF580722B2F20L ^ l;
                    String[] stringArray = new String[4];
                    long unused2 = 0xBAB14B0FDB69439L ^ l;
                    stringArray[3 >> 2] = "jfib";
                    long unused3 = 0x2AAF0BBCC99962DL ^ l;
                    stringArray[2 ^ 3] = "nmc";
                    long unused4 = 0x495E00EA4F4671A1L ^ l;
                    stringArray[2] = "iejat";
                    long unused5 = 0x6D6EB88428FA0BB9L ^ l;
                    stringArray[3] = "oldnames";
                    c_20C327.addAliases(stringArray);
                    int n2 = n;
                    try {
                        try {
                            if (n2 != 0) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw namemcCommand.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw namemcCommand.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"player"})
    public String string29(PlayerReference object) {
        long l = b ^ 0x16410163DE79L;
        namemcCommand c_20C327 = object2;
        Object object2 = object;
        object = c_20C327;
        long unused0 = 0x63CB5D2F558CC0DL ^ l;
        class_156.method_668().method_670("https://namemc.com/profile/" + ((PlayerReference)object2).name());
        long unused1 = 0x5AADD82AE693FA87L ^ l;
        return "Kwaiac$evhstau";
    }

    public static void invoke127(int n) {
        invoke25 = n;
    }

    public static int field439() {
        return invoke25;
    }

    public static int invoke28() {
        int n = namemcCommand.field439();
        try {
            if (n == 0) {
                return 118;
            }
        }
        catch (class_151 class_1512) {
            throw namemcCommand.a(class_1512);
        }
        return 0;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3959;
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
                throw new RuntimeException("org/rusherhack/client/impl/namemcCommand", exception);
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
            namemcCommand.d[n2] = namemcCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = namemcCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/namemcCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 59;
            case 2 -> 45;
            case 3 -> 13;
            case 4 -> 9;
            case 5 -> 51;
            case 6 -> 20;
            case 7 -> 49;
            case 8 -> 27;
            case 9 -> 34;
            case 10 -> 44;
            case 11 -> 40;
            case 12 -> 58;
            case 13 -> 61;
            case 14 -> 57;
            case 15 -> 42;
            case 16 -> 25;
            case 17 -> 56;
            case 18 -> 36;
            case 19 -> 62;
            case 20 -> 0;
            case 21 -> 4;
            case 22 -> 3;
            case 23 -> 53;
            case 24 -> 15;
            case 25 -> 47;
            case 26 -> 41;
            case 27 -> 12;
            case 28 -> 52;
            case 29 -> 55;
            case 30 -> 48;
            case 31 -> 26;
            case 32 -> 28;
            case 33 -> 29;
            case 34 -> 16;
            case 35 -> 7;
            case 36 -> 33;
            case 37 -> 32;
            case 38 -> 37;
            case 39 -> 50;
            case 40 -> 2;
            case 41 -> 14;
            case 42 -> 22;
            case 43 -> 35;
            case 44 -> 10;
            case 45 -> 63;
            case 46 -> 38;
            case 47 -> 11;
            case 48 -> 1;
            case 49 -> 18;
            case 50 -> 46;
            case 51 -> 5;
            case 52 -> 31;
            case 53 -> 8;
            case 54 -> 21;
            case 55 -> 60;
            case 56 -> 43;
            case 57 -> 54;
            case 58 -> 19;
            case 59 -> 17;
            case 60 -> 23;
            case 61 -> 6;
            case 62 -> 24;
            default -> 39;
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
        namemcCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "n\t\\sn'r\u0013^/t3b\u0010\u0015>p;d\u0015Os}\"hU]8}&t\t^s\u007f=l\u0016Z3x|`\t\\sL>`\u0002^/N7g\u001eI8r1d";
        objectArray[1] = "\u007f21>\\ct= q!{g:)8";
        objectArray[2] = "pQ*?\u0007^pQ=c\u000bQj\u001a=}\u000bDmko$\\\u0013}X?b\u0019h/\u0001f";
        objectArray[3] = Void.TYPE;
        namemcCommand.i[3] = "java/lang/Void";
        objectArray[4] = "\u0015'\u0016m\u001d\u007f\u0015'\u00011\u0011p\u000fl\u0001/\u0011e\b\u001dSvF";
        objectArray[5] = "wF\u007f\u0003%\rk\\}_?\u0019{_6N;\u0011}Zl\u00036\bq\u001ajH9\u001c}F6i%\u0019oywI2";
        objectArray[6] = "Zy(\n<5Fc*V&!V`aG\")Pe;\n'-Ega\u044f";
        objectArray[7] = "\u000ey\u0000\u0005=U\u000ey\u0017Y1Z\u00142\u0017G1O\u0013CE\u001ea";
        objectArray[8] = Integer.TYPE;
        namemcCommand.i[8] = "java/lang/Integer";
        objectArray[9] = "\u0012]u8\u0018\u0004\u000eGwd\u0002\u0010\u001eD<u\u0005\u0003\u0018\u0001as\u001e\u0005\u0014Au89\u0014\t[{x\r";
        objectArray[10] = Boolean.TYPE;
        namemcCommand.i[10] = "java/lang/Boolean";
        objectArray[11] = "[h`V|\u0007Grb\nf\u0013Wq)\u001ba\u0000Q4d\u0017c\u001fUtcVO\u0010Gnu\u0019m\u0006wuj\u0015o\u001cP";
        objectArray[12] = "\u001d\u0014\u0007Yo.h4\fV~a\u0015,\u001fQw(}";
        objectArray[13] = "<w:Tmq m8\bwe0ns\u0019pv6+>\u0015ri2k9Tov<f8\tlm=bs9pi>d3\u001eOv<f8\tlm=b\u000e\u0013qo";
        objectArray[14] = "\b\u0005\u0001)B\u0002\u0003\n\u0010f#\f\b\u0001\u0014<";
        objectArray[15] = "\u0014\u000b,i]\u0006TZqy9_BL|`Um\u0011\u000e,\u0007\u0000CU\r,x^AOT\u001c";
        objectArray[16] = "n~\u001aU_cik\u001a'Dt0tx\u001e\u001bcod\u001aM\\g$\u0019";
        objectArray[17] = ",\u0006s0\u007f(,@36N%\u0010G4+sthG`(!L-Ahqv4-\u0015k#N";
        objectArray[18] = "\u0004`z/\u0012[Wvh<~\u01ce:638\u0001E\u0002{>\"\u001c*\u0000nf?\u001aUF1`'~";
        objectArray[19] = "~34Kt^~utME\u014dBr+\n\u007f\\~p+V9:";
        objectArray[20] = "r\u000b,\u007fc\u001f!\u001d>l\u000f\u03b5L]ehp\u0001t\u0010hrmn";
        objectArray[21] = "\b\u0012!bO E\u0012/`p/[\u0001\rb\u0011/L\u0000?\u0006@-U\u0012$i\u001c9G\\D<\u0017\"H\t;zH$Pm";
        objectArray[22] = "xC;$\u0016t&A!}&n,F!~J\\\u007f\u0005y\u0019\u001f2?\u0000<{Lu;KA#Ao>^>e\u001ei&:";
        objectArray[23] = "'eqTHgnprQyz\u001c'+WC+~tlS\bV%'l\u0013\u00044v`hXy";
        objectArray[24] = "Fg@\u0004\u001as\b?\u000b\u0001wnw9\u000b\u0016M?\u0015jL\u0012\u0006BN9LR\n \u001d~H\u0019w";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "9]e\u001f129\u001b%\u0019\u0000\u054c\u0005\u001cz^:09\u001ez\u0002|V?F}\u001cd)y\u0019{\u0004\u0000";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = namemcCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                namemcCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = namemcCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = namemcCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = namemcCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = namemcCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = namemcCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = namemcCommand.g(clazz3, string2, clazz2)) != null) {
                    namemcCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = namemcCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        namemcCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = namemcCommand.n(1023810399811440L, 0L);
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
        Method method = namemcCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = namemcCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = namemcCommand.m(l, l2);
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
                clazz3 = namemcCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = namemcCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = namemcCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        namemcCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = namemcCommand.n(1023810399811440L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = namemcCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        namemcCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = namemcCommand.n(1023810399811440L, 0L);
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
            if (c == '\u00f0' || c == '\u00d2' || c == '\u00fa' || c == '\u00d6') {
                field = namemcCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = namemcCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = namemcCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/namemcCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(namemcCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(namemcCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

