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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl3
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public CommandImpl3() {
        super(RusherhackImpl26.field571("7%\"1./"), "Change the chat command prefix");
        long l = b ^ 0x386E07A105A4L;
        long unused0 = 0x15FDFD7FDC9C11CDL ^ l;
        long unused1 = 0x715B54D5AE600BBBL ^ l;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"prefix"})
    private String string66(Optional<String> object) {
        Object object2;
        Object object3;
        long l;
        block5: {
            block6: {
                l = b ^ 0x78D087B9C2CEL;
                String string = Rusherhack$130.field273();
                CommandImpl3 c_4B4109 = object3;
                object3 = object;
                object = c_4B4109;
                try {
                    try {
                        object2 = object3;
                        if (string == null) break block5;
                        if (((Optional)object2).isEmpty()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl3.a(class_1512);
                    }
                    long unused0 = 0x7ADEEC9F60439AC2L ^ l;
                    return "Current command prefix is " + RusherhackImpl49.field381.invoke11().getPrefix();
                }
                catch (class_151 class_1513) {
                    throw CommandImpl3.a(class_1513);
                }
            }
            object2 = ((Optional)object3).get();
        }
        object3 = (String)object2;
        RusherhackImpl49.field381.invoke11().invoke59((String)object3);
        long unused1 = 0x7D47CDB317F67794L ^ l;
        return "Set command prefix to " + (String)object3;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2002;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl3", exception);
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
            CommandImpl3.d[n2] = CommandImpl3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl3" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 24;
            case 2 -> 34;
            case 3 -> 32;
            case 4 -> 62;
            case 5 -> 12;
            case 6 -> 26;
            case 7 -> 43;
            case 8 -> 33;
            case 9 -> 0;
            case 10 -> 5;
            case 11 -> 18;
            case 12 -> 2;
            case 13 -> 53;
            case 14 -> 60;
            case 15 -> 23;
            case 16 -> 55;
            case 17 -> 47;
            case 18 -> 29;
            case 19 -> 41;
            case 20 -> 51;
            case 21 -> 3;
            case 22 -> 8;
            case 23 -> 52;
            case 24 -> 30;
            case 25 -> 56;
            case 26 -> 15;
            case 27 -> 20;
            case 28 -> 19;
            case 29 -> 35;
            case 30 -> 40;
            case 31 -> 14;
            case 32 -> 63;
            case 33 -> 38;
            case 34 -> 37;
            case 35 -> 1;
            case 36 -> 22;
            case 37 -> 6;
            case 38 -> 59;
            case 39 -> 57;
            case 40 -> 49;
            case 41 -> 45;
            case 42 -> 4;
            case 43 -> 58;
            case 44 -> 50;
            case 45 -> 21;
            case 46 -> 54;
            case 47 -> 31;
            case 48 -> 48;
            case 49 -> 25;
            case 50 -> 9;
            case 51 -> 42;
            case 52 -> 17;
            case 53 -> 13;
            case 54 -> 16;
            case 55 -> 36;
            case 56 -> 7;
            case 57 -> 28;
            case 58 -> 61;
            case 59 -> 10;
            case 60 -> 39;
            case 61 -> 27;
            case 62 -> 44;
            default -> 11;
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
        CommandImpl3.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = " ciLuz<yk\u0010on,z \u0001kf*\u007fzLnb?} \u049a";
        objectArray[1] = "\u001dNI@``\u0016AX\u000f\u001dx\u0005FQF";
        objectArray[2] = "B? /4\u000b^%\"s.\u001fN&ib*\u0017H#3//\u0013]!i\u00bb";
        objectArray[3] = "ls;Devpi9\u0018\u007fb`jr\t{jfo(D\u0448";
        objectArray[4] = "Y>KAj\tE$I\u001dp\u001dU'\u0002\ft\u0015S\"XAq\u0011F \u0002\u01ba";
        objectArray[5] = "Wrn<DxWry`HwM9y~HbJH+'\u0018";
        objectArray[6] = "\u0010\u0000&L!\u0012\u000e\b<\u0003@\u0017\u000e\b?Cn\u000b";
        objectArray[7] = "P_\u0007r!e[P\u0016=@kP[\u0012g";
        objectArray[8] = Boolean.TYPE;
        CommandImpl3.i[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        CommandImpl3.i[9] = "java/lang/Void";
        objectArray[10] = "i5!<r$o7`W#p|\b+:\"|pPh<!\"r,55&`\u0000";
        objectArray[11] = "i8J~@%ie\u0016u{z8'tx\u0010qj'\u001b>Bjn[";
        objectArray[12] = "\\~T]PD\\#\bVk\u0015\u001bP\u000f\u001e\u0017\u0005`#W\u0016\u0007\u001fX\"\u001b\t\u0010t";
        objectArray[13] = "\u0011iOV\n+\u0017k\u000e=\u0241\u0012AgR\u0002Fn\u001cnU@4,\u0017p\u0006LJc\u0000lQ=";
        objectArray[14] = "&\u001a\u0006`;\u0005$\u0010@6\u0007\u022a\u001fMRf8\u0006c\u0010[azt";
        objectArray[15] = "-lU,fS'fB'W\u00dd\u0017k^6<\u0017.m\\wW";
        objectArray[16] = "\u000ec\u0007Wc9\u0004i\u0010\\R\u038b47\u0007S8rN=\rD3";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u0005dTJNW@o\u0011\u000e3S>e\u0011\r\f\n[%\u0010\u0001O:\u0005'\u0016L\u0003_E&\u001a\u000f3";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl3.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl3.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl3.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl3.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl3.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl3.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl3.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl3.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl3.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl3.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl3.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl3.n(543315768855699L, 0L);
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
        Method method = CommandImpl3.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl3.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl3.m(l, l2);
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
                clazz3 = CommandImpl3.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl3.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl3.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl3.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl3.n(543315768855699L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl3.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl3.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl3.n(543315768855699L, 0L);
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
            if (c == '\u00c4' || c == 'N' || c == 'R' || c == 'B') {
                field = CommandImpl3.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl3.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl3.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl3.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

