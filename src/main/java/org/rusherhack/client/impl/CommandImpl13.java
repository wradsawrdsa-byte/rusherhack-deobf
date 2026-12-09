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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.oeaCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ShortListHudElementImpl5;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl13
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    private String field173() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public CommandImpl13() {
        super(RenderImpl3.field201(";Z7G<F"), "Copy your current coords to your clipboard");
        long l = b ^ 0x64126CF2AE10L;
        CommandImpl13 c_D4A89A = this;
        long unused0 = 0x65E3EFB7D101AE91L ^ l;
        long unused1 = 0x798BD2013398D0E3L ^ l;
        String[] stringArray = new String[3];
        long unused2 = 0x63C34281A85EEF7AL ^ l;
        stringArray[5 >> 3] = RenderImpl3.field201("E7F");
        long unused3 = 0x12FBAF9C1D4115C9L ^ l;
        stringArray[5 >> 2] = CommandException.$("J}I{N{U|");
        long unused4 = 0x1230F650D5D3271AL ^ l;
        stringArray[2] = RenderImpl3.field201("V7Z*Q1[9A=F");
        c_D4A89A.addAliases(stringArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E33;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl13", exception);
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
            CommandImpl13.d[n2] = CommandImpl13.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl13.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl13" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 51;
            case 2 -> 16;
            case 3 -> 60;
            case 4 -> 28;
            case 5 -> 27;
            case 6 -> 20;
            case 7 -> 29;
            case 8 -> 59;
            case 9 -> 31;
            case 10 -> 5;
            case 11 -> 58;
            case 12 -> 32;
            case 13 -> 36;
            case 14 -> 46;
            case 15 -> 1;
            case 16 -> 9;
            case 17 -> 61;
            case 18 -> 55;
            case 19 -> 41;
            case 20 -> 34;
            case 21 -> 33;
            case 22 -> 17;
            case 23 -> 42;
            case 24 -> 8;
            case 25 -> 63;
            case 26 -> 48;
            case 27 -> 50;
            case 28 -> 3;
            case 29 -> 52;
            case 30 -> 12;
            case 31 -> 7;
            case 32 -> 54;
            case 33 -> 26;
            case 34 -> 62;
            case 35 -> 22;
            case 36 -> 43;
            case 37 -> 6;
            case 38 -> 35;
            case 39 -> 44;
            case 40 -> 37;
            case 41 -> 23;
            case 42 -> 24;
            case 43 -> 13;
            case 44 -> 4;
            case 45 -> 15;
            case 46 -> 11;
            case 47 -> 30;
            case 48 -> 0;
            case 49 -> 10;
            case 50 -> 38;
            case 51 -> 21;
            case 52 -> 56;
            case 53 -> 19;
            case 54 -> 57;
            case 55 -> 18;
            case 56 -> 25;
            case 57 -> 53;
            case 58 -> 40;
            case 59 -> 45;
            case 60 -> 47;
            case 61 -> 49;
            case 62 -> 2;
            default -> 14;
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
        CommandImpl13.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "E\u0001.vM E\u00019*A/_J94A:X;ih\u0019";
        objectArray[1] = "JK\u001a\u0007\u0018'AD\u000bHe?RC\u0002\u0001";
        objectArray[2] = Void.TYPE;
        CommandImpl13.i[2] = "java/lang/Void";
        objectArray[3] = "\u000fP5,/g\u000fP\"p#h\u0015\u001b\"n#}\u0012jr3r";
        objectArray[4] = "6x[\u000feT6xLSi[,3LMiN+B\u0018\u0015>";
        objectArray[5] = "t\u0003L>.)h\u0019Nb4=x\u001a\u0005s05~\u001f_>51k\u001d\u0005b92\u007f\u0014Y>\u057d";
        objectArray[6] = "{\u001a2\u001coF{\u001a%@cIaQ%^c\\f p\u0001:";
        objectArray[7] = "0SR\u001aQ\f,IPFK\u0018<J\u001bWO\u0010:OA\u001aJ\u0014/M\u001b\u0185";
        objectArray[8] = "g]xg\u0018@g]o;\u0014O}\u0016o%\u0014Zzg=|D";
        objectArray[9] = "4 /6'c(:-j=w89f{:d>|+w8{:<,60n878l<y5!f[:{63&|\u0010n878l<y5";
        objectArray[10] = "\u0019P\u001c145\u0005J\u001em.!\u0015IU|*)\u0013L\u000f1/-\u0006NU\u0127";
        objectArray[11] = "d\u0006+Q/@x\u001c)\r5Th\u001fb\u001c1\\n\u001a8Q<EbZ\u000b\u00132Wj\u0018?";
        objectArray[12] = "8tTM::$nV\u0011 .4m\u001d\u0000$&2hGM!\"'j\u001d\u01ee";
        objectArray[13] = "6\fun?8*\u0016w2%,:\u0015<#\"?<Pq/  8\u0010vn\f/*\n`!.9\u001a\u0011\u007f-,#=";
        objectArray[14] = ">M4_}1Km?Pl~6u,We7^";
        objectArray[15] = "$e\u0007PI\r/j\u0016\u001f(\u0003$a\u0012E";
        objectArray[16] = "MF\u007f\u0000\u0014\u000f\u0006A`\u0000t\\\u0016Se\\#\u000bI\u000e>0HY\u0010_s\t\u0004B\bW";
        objectArray[17] = "\u0001M%\u007f\"\u001eJB8\u001c$BFP#p\u0016\u0016\u0006\ry\u001c=\u0013B\u000b|nz\u0013\u00000}zp\u001e^Z8b+L:";
        objectArray[18] = "6]-oo\u0016}Z2o\u000fEmH73X\u00123\u001ao_4VmF0n\u007fYp";
        objectArray[19] = "P \rO\u0003?\u0010|\t_q(m-\tE\u001e+\u001f-\u0010N\u000eAPj\bQ\u001b3Ps\u0003Aq";
        objectArray[20] = "Q6/w}\u0000\u001a10w\u001dS\n#5+J\u0004TtmG&\fV 36b\\Q ";
        objectArray[21] = "\u0010L8\u000b\u001aV\u001bJ8Yk\\MCJ\u0001\n\\ZBxeZMCJh\u001e\u0000\u0005\u001eF\u0003\\\r\u0004\u0010Ki\u0019\u0015_B/";
        objectArray[22] = "#WM5 C\u007fQT7J\u01d6\u0018U\f)q\u0002j\u0012\fkJF$Q\u000bi8\u0001$\u00130";
        objectArray[23] = "Jy-0QSDyq7 \u001btgqw\u001b\u000f\u0006 q5 KHcv7R\fH!M";
        objectArray[24] = "n7Zr-a7m^dU\u0281Q!\u0003rn6#f\u00030U";
        objectArray[25] = "cO\u000e.\u000f9`Y\u001fo3575[jM`<\b\u0010mR`";
        objectArray[26] = "J\u0007\tcU:\u0015\u001f\u0014h*\u0272z\u001dS{\u0011\u007f\bZS9*";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "-;76\u0005'r#*=z\u01a6\u001dm70\u001a%`2/-\u0011";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl13.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl13.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl13.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl13.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl13.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl13.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl13.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl13.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl13.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl13.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl13.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl13.n(1082176424284186L, 0L);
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
        Method method = CommandImpl13.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl13.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl13.m(l, l2);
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
                clazz3 = CommandImpl13.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl13.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl13.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl13.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl13.n(1082176424284186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl13.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl13.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl13.n(1082176424284186L, 0L);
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
            if (c == 'u' || c == 'Y' || c == 'x' || c == '\u00c2') {
                field = CommandImpl13.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl13.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl13.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl13.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

