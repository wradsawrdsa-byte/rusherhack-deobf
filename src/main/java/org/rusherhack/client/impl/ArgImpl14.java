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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl14
implements IArg<BlockReference> {
    private static final long a = RusherhackImpl47.a(-2485530229631046123L, 496221401667191535L, MethodHandles.lookup().lookupClass()).a(44303599403722L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public List<String> getSuggestions(CommandProcessingSink var1_1, CommandData$ArgumentData var2_2, String var3_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public BlockReference invoke107(CommandProcessingSink class_2248Array, String object) {
        long l = a ^ 0x227197451913L;
        ArgImpl14 c_D11BB8 = object2;
        Object object2 = object;
        object = c_D11BB8;
        class_2248Array = BlockRegistry.getBlocks((String)object2);
        try {
            if (class_2248Array.length == 0) {
                throw new ArgumentException(c + (String)object2);
            }
        }
        catch (class_151 class_1512) {
            throw ArgImpl14.a(class_1512);
        }
        return new BlockReference(class_2248Array, (String)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[30];
        e = new String[30];
        ArgImpl14.b();
        long l = a ^ 0x31D601755CE0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u000bY\f\u0007-\u00d3\f\u00b9\u009b\u007f\u00c2\u00a3\u0010\u00f9\u00a3\u00e7".getBytes("ISO-8859-1"));
                c = ArgImpl14.a(byArray3).intern();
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
            case 0 -> 45;
            case 1 -> 9;
            case 2 -> 18;
            case 3 -> 49;
            case 4 -> 22;
            case 5 -> 31;
            case 6 -> 10;
            case 7 -> 40;
            case 8 -> 15;
            case 9 -> 46;
            case 10 -> 6;
            case 11 -> 52;
            case 12 -> 43;
            case 13 -> 1;
            case 14 -> 33;
            case 15 -> 34;
            case 16 -> 57;
            case 17 -> 48;
            case 18 -> 63;
            case 19 -> 5;
            case 20 -> 42;
            case 21 -> 14;
            case 22 -> 47;
            case 23 -> 16;
            case 24 -> 26;
            case 25 -> 59;
            case 26 -> 39;
            case 27 -> 7;
            case 28 -> 30;
            case 29 -> 4;
            case 30 -> 44;
            case 31 -> 58;
            case 32 -> 60;
            case 33 -> 28;
            case 34 -> 2;
            case 35 -> 55;
            case 36 -> 19;
            case 37 -> 24;
            case 38 -> 21;
            case 39 -> 56;
            case 40 -> 53;
            case 41 -> 12;
            case 42 -> 0;
            case 43 -> 13;
            case 44 -> 23;
            case 45 -> 27;
            case 46 -> 32;
            case 47 -> 36;
            case 48 -> 61;
            case 49 -> 8;
            case 50 -> 17;
            case 51 -> 37;
            case 52 -> 41;
            case 53 -> 62;
            case 54 -> 11;
            case 55 -> 51;
            case 56 -> 38;
            case 57 -> 3;
            case 58 -> 20;
            case 59 -> 35;
            case 60 -> 29;
            case 61 -> 25;
            case 62 -> 54;
            default -> 50;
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
        ArgImpl14.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "\u0001\b*_+\u001d\u001d\u0012(\u00031\t\r\u0011c\u00125\u0001\u000b\u00149_0\u0005\u001e\u0016c\u0103";
        objectArray[1] = "\u0015E?W\u0007\u000e\t_=\u000b\u001d\u001a\u0019\\v\u001a\u001a\t\u001f\u0019;\u0016\u0018\u0016\u001bY<W\u0005\t\u0015T=\n\u0006\u0012\u0014Pv:\u001a\u0016\u0017V6\u001d%\t\u0015T=\n\u0006\u0012\u0014P\u000b\u0010\u001b\u0010";
        objectArray[2] = "\u0000Yphl\u0001\u000bVa'\u0011\u0019\u0018Qhn";
        objectArray[3] = "gX2Q\ny{B0\r\u0010mkA{\u001c\u0014emD!Q\u0019|a\u00043\u001a\u0019x}X0Q\u001bceG4\u0011\u001c\"iX2Q:`gI>-\u001djmX0\u0011\u001bi";
        objectArray[4] = "hZ-\u0004YpvR7K;lqO";
        objectArray[5] = "\u0010\u0012\u0006\u0001_+\u001b\u001d\u0017N>%\u0010\u0016\u0013\u0014";
        objectArray[6] = Boolean.TYPE;
        ArgImpl14.e[6] = "java/lang/Boolean";
        objectArray[7] = "b3T\u000e\tx~)VR\u0013ln*\u001dC\u0017dh/G\u000e\u001a}doFT\u0012a~oAE\u001cd~5AYUOa.PK)hj(@T\tt";
        objectArray[8] = "\u0018\r\u0014`\u0012\u0004\u0006\u0005\u000e/q\u0010\u0002";
        objectArray[9] = "(\u0015x0\u001e36\u001db\u007fy2'\u0006o%_4";
        objectArray[10] = "0!\f5$Z0!\u001bi(U*j\u001bw(@-\u001bI.x";
        objectArray[11] = "\u0003u~|\f \u001d}d3q0\u001d";
        objectArray[12] = "DH#iM:OG2& >O[\u0006m\u0012#KG6m";
        objectArray[13] = "\u0006\u000bB}L\f\u0018\u0003X2*\u0018\u001f\u0002y}\u0012";
        objectArray[14] = "URWtJ\u000bIHU(P\u001fYK\u001e9T\u0017_NDtQ\u0013JL\u001e\u04fe";
        objectArray[15] = "Dh8\u0019\u001f\u001crM8\u0019\b@~B\"R\b^~W%#Y\u0000+\u001cm";
        objectArray[16] = "qM\rBxJ6B\u001bC\u0012@!_,JuD/Xf\u0017uT)D\u001a@*\u0012!#\u000fI*Q6]\u001aSw\u0012L";
        objectArray[17] = "+9\u0014T\u0000@~yF\u0006kO|ky\u0002\rK kA\u0006\u0000O!\u0007E\t\u0016Op\u007f\u0017B\u0002K\u0010";
        objectArray[18] = "WOI9vA\u0010@_8\u001cn.fi\u0016G$T\u001e\u001c;\u007fUZ\\G/";
        objectArray[19] = "5#\u001d/Q=7$\u0013\u007f,0f*\u0003N\u00170fj\u0013v\u0013=bk\u007f";
        objectArray[20] = "\u007fjWy2\u0018(5\u0011qU\u0018!IKc8\u001e\rdWqU]!vI{)\n~0A\u001c";
        objectArray[21] = "o6g%sQ8'wT#+n=034K)?j=J\u00143ai**S1;gT";
        objectArray[22] = "\u0019\u0015pqWQ\u0017W+e4CJ[\u0015rH \u0017\u0014)u]QJ\u001a4n4";
        objectArray[23] = "rbmU\u0015e%=+]rr,cjY\u0013\u007f0\u0005&V\u001bxp:m\u000fIhK9&M\u001by3kmY\u001f\u0019";
        objectArray[24] = "J11#\u000fJ\r>'\"ep6\u001b\u0016\u0018.f-\u0013\u0001OTJ\u001b.f1\tOJ/";
        objectArray[25] = "Y\u0012\u00148\u007f\b[\u0015\u001ah\u0002\u0003\u000e\u001004r\u001fgWF$k\u0003\u001f\u0005\r0oc";
        objectArray[26] = "XJ\\P\u001bj\u0005DAKrz\u0014\u0019AS\u000e|\u0012t\u0005C\u0010z\u0015\u001f\u0007D\u001e*h";
        objectArray[27] = "KT\u00007j\u0002\u0016QQ6V\u001f\u0017@7+*|J\u000f\u000b,?\r\u0017\u0001\u00167V";
        objectArray[28] = "A=;,H[\u0016,+]\u04d6!\u0001jb0\u001aL\u0014$)]HF\u000415!\u001f\u0019B9RgMEOo\"cKF\u001cT";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "vA\u001d#2\u0015%\u0003\u0010+N\u0101\u001fDL''Eg\u0016\u00073#%";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl14.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl14.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl14.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl14.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl14.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl14.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl14.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl14.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl14.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl14.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl14.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl14.f(370680696835569L, 0L);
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
        Method method = ArgImpl14.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl14.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl14.e(l, l2);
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
                clazz3 = ArgImpl14.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl14.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl14.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl14.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl14.f(370680696835569L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl14.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl14.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl14.f(370680696835569L, 0L);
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
            if (c == '\u00c8' || c == '\u00ea' || c == '\u00b5' || c == 'f') {
                field = ArgImpl14.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl14.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl14.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl14.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

