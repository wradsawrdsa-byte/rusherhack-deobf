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
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl10
implements IArg<ItemReference> {
    private static final long a = RusherhackImpl47.a(-2082765525220568068L, -2234286567025616518L, MethodHandles.lookup().lookupClass()).a(271938685260416L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public ItemReference field242(CommandProcessingSink class_1792Array, String object) {
        long l = a ^ 0x2463F3D9FBABL;
        ArgImpl10 c_AEA0EB = object2;
        Object object2 = object;
        object = c_AEA0EB;
        class_1792Array = ItemRegistry.getItems((String)object2);
        try {
            if (class_1792Array.length == 0) {
                throw new ArgumentException(c + (String)object2);
            }
        }
        catch (class_151 class_1512) {
            throw ArgImpl10.a(class_1512);
        }
        return new ItemReference(class_1792Array, (String)object2);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public List<String> getSuggestions(CommandProcessingSink var1_1, CommandData$ArgumentData var2_2, String var3_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        d = new Object[30];
        e = new String[30];
        ArgImpl10.b();
        long l = a ^ 0x1CF4D473AFC0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d50\u000bB\u0001\u0018\u0010\u00e1S\u0018\u00bf\u001brGE\u00a6".getBytes("ISO-8859-1"));
                c = ArgImpl10.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 38;
            case 2 -> 52;
            case 3 -> 16;
            case 4 -> 40;
            case 5 -> 22;
            case 6 -> 39;
            case 7 -> 45;
            case 8 -> 18;
            case 9 -> 13;
            case 10 -> 29;
            case 11 -> 25;
            case 12 -> 12;
            case 13 -> 6;
            case 14 -> 54;
            case 15 -> 19;
            case 16 -> 33;
            case 17 -> 15;
            case 18 -> 43;
            case 19 -> 3;
            case 20 -> 60;
            case 21 -> 27;
            case 22 -> 4;
            case 23 -> 44;
            case 24 -> 17;
            case 25 -> 61;
            case 26 -> 28;
            case 27 -> 0;
            case 28 -> 8;
            case 29 -> 55;
            case 30 -> 5;
            case 31 -> 30;
            case 32 -> 46;
            case 33 -> 11;
            case 34 -> 24;
            case 35 -> 63;
            case 36 -> 26;
            case 37 -> 37;
            case 38 -> 53;
            case 39 -> 7;
            case 40 -> 56;
            case 41 -> 48;
            case 42 -> 31;
            case 43 -> 49;
            case 44 -> 36;
            case 45 -> 51;
            case 46 -> 9;
            case 47 -> 59;
            case 48 -> 2;
            case 49 -> 42;
            case 50 -> 58;
            case 51 -> 50;
            case 52 -> 23;
            case 53 -> 34;
            case 54 -> 62;
            case 55 -> 10;
            case 56 -> 32;
            case 57 -> 47;
            case 58 -> 14;
            case 59 -> 41;
            case 60 -> 20;
            case 61 -> 57;
            case 62 -> 35;
            default -> 1;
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
        ArgImpl10.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "N0_g}\u007fP8E(\u001fcW%";
        objectArray[1] = "?\u001ap O\u000b4\u0015ao.\u0005?\u001ee5";
        objectArray[2] = Boolean.TYPE;
        ArgImpl10.e[2] = "java/lang/Boolean";
        objectArray[3] = ":\u001a-E\u00126$\u00127\nu75\t:PS1";
        objectArray[4] = "\u001b\u001a)\u001b{-\u0010\u00158T\u00065\u0003\u00121\u001d";
        objectArray[5] = "fe44@cxm.{#w|";
        objectArray[6] = "|,f\u0002&{b$|M[kb";
        objectArray[7] = "\u000fF9Y+F\u0004I(\u0016FB\u0004U\u001c]t_\u0000I,]";
        objectArray[8] = "rH\u0011q&}l@\u000b>@ikA*qx";
        objectArray[9] = "w\\/\u001c\u000f.kF-@\u0015:{EfQ\u00112}@<\u001c\u001c+q\u0000=F\u00147k\u0000:W\u001a2kZ:KS\u0012lK%`\u0018<q]<@\u0004";
        objectArray[10] = "N\\\u0011\"\fpRF\u0013~\u0016dBEXo\u0012lD@\u0002\"\u0017hQBX\u045e";
        objectArray[11] = "A\u0018*<LwA\u0018=`@x[S=~@m\\\"o'\u0010";
        objectArray[12] = "\u00118o5\u0007\u0018\r\"mi\u001d\f\u001d!&x\u0019\u0004\u001b$|5\u001c\u0000\u000e&&\u04bf";
        objectArray[13] = "r\fBX\u001e>n\u0016@\u0004\u0004*~\u0015\u000b\u0015\u00039xPF\u0019\u0001&|\u0010AX\u001c9r\u001d@\u0005\u001f\"s\u0019\u000b5\u0003&p\u001fK\u0012<9r\u001d@\u0005\u001f\"s\u0019v\u001f\u0002 ";
        objectArray[14] = "Z\u0006u\u00148\u001dF\u001cwH\"\tV\u001f<Y&\u0001P\u001af\u0014+\u0018\\Zt_+\u001c@\u0006w\u0014)\u0007X\u0019sT.FT\u0006u\u0014\u0003\u001cP\u0019@_,\rG\u0011|Y/";
        objectArray[15] = "w\u000fb] *A*b]7vM%x\u00167hM0\u007fge3\u0015q7";
        objectArray[16] = "-P\r5, \u007f\u000fTY)(~n\u00043>yuUZ48t\u0012WY;y<|\u0003G3%D";
        objectArray[17] = "MDh \u0004\u0013MAf$uA\u001e@Y&\u0018K\b<#1M\u0011IMb;\u0016RsUj<\u000bM\f^&0\u0015.";
        objectArray[18] = "\u0011\u001fV'w8P\u0019\rl\u00163F\u0004AU/?UIZnq8SD=";
        objectArray[19] = ")~\u001b1[zht@rawuQDq\fqY|Xca0y-\u001c4\u0010qsv_\u000e";
        objectArray[20] = "9k \u001dD\nh7.\u001d(\u001bh#\u0007ITx94;]T\u001ay<#J(";
        objectArray[21] = "P3G-HX\u000b3\u0003e(\u020co`Xw\u0018F\r`\u0004{\u0012\"T:\u0004+\u0012S\u00150_h(\u0013\u00152\u0003lIY\u001d!B\u0014";
        objectArray[22] = "Qa1F<\\\u0010kj\u0005\u0006F\rlu\u0010gK\u0011\n4CfT\u0005nq\u001ccNj3m\u001b?U\u0004gs\u0013c-";
        objectArray[23] = "`~\u0007&\u000b\\!x\\mjQ3n*9\u001aMZ,\b6SI4x\u0016>\u000f1";
        objectArray[24] = "o/K\u0013\u0017%/'S\u0004k&/$V\u0003\u0017 )I\u0016\u0001\u000052$W\u0007[~S";
        objectArray[25] = "\u000eG\u0003\u001f\u0014z\u0002DIF+y^D#\u0012W\u001a\u000fS\u001f\u0006WxO[\u0007\u0011+";
        objectArray[26] = "S~cq/<S{mu^@1KVP^=Tz*g,l\bt*";
        objectArray[27] = "v\r\\Z:\u0003-\r\u0018\u0012Z\u0010I_\u0018\u0013`\u00172\u0002F\u00010yyPWY4\u0002$\u000eE\tZ";
        objectArray[28] = "#AN4I.iW\u001a;7\u013b\u0013\u0017\u00149\u000eg}C\n1R\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "a-K\u007fDha(E{5\n\u001e\u0011wR~\u001c\u0005\u0019`\u0005\b'$5\u0004e\u0004$nl";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl10.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl10.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ArgImpl10.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl10.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl10.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl10.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl10.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl10.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl10.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl10.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl10.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl10.f(135033796014956L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ArgImpl10.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl10.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl10.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ArgImpl10.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl10.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl10.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl10.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl10.f(135033796014956L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl10.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl10.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl10.f(135033796014956L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e2' || c == '\u00a4' || c == 'j' || c == '\u00c6') {
                field = ArgImpl10.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl10.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArgImpl10.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl10.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

