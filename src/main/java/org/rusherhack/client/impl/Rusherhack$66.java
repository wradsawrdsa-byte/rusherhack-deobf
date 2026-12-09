/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import net.minecraft.class_1299;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$63;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$63>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
@Deprecated
public final class Rusherhack$66
extends JsonConfigurationImpl {
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] r;

    public Rusherhack$63 field388(JsonElement object) {
        long l = c ^ 0x393CCF4CF129L;
        Rusherhack$66 c_5E0FEE = object2;
        Object object2 = object;
        object = c_5E0FEE;
        object2 = Rusherhack$66.e("\u00e9", (Object)object2, (long)-6375828850823586566L, (long)l);
        class_1299 class_12992 = (class_1299)((Object)Rusherhack$66.e("\u00e9", (Object)Rusherhack$66.e("s", (Object)Rusherhack$66.e("\u00e9", (Object)Rusherhack$66.e("\u00e9", (Object)object2, (Object)Rusherhack$66.e("s", (Object)Rusherhack$66.d("t", (int)30111, (long)(0xA9A99558E75A06L ^ l)), (long)-6375891990053655600L, (long)l), (long)-6375739635399348388L, (long)l), (long)-6376130269779570141L, (long)l), (long)-6376353157765262320L, (long)l), (long)-6376242296767509654L, (long)l));
        CallSite callSite = Rusherhack$66.e("\u00e9", (Object)Rusherhack$66.e("\u00e9", (Object)object2, (Object)Rusherhack$66.e("s", (Object)Rusherhack$66.d("t", (int)12811, (long)(0x2EDBF777E959D91L ^ l)), (long)-6375930908881300834L, (long)l), (long)-6375739635399348388L, (long)l), (long)-6376055591663506199L, (long)l);
        return new Rusherhack$63(class_12992, (int)callSite);
    }

    public Rusherhack$66() {
        super(BlockReference.$((String)((Object)Rusherhack$66.d("t", (int)17657, (long)(0x2CD2EB333292B241L ^ l)))), CommandUtils.$((String)((Object)Rusherhack$66.d("t", (int)28371, (long)(0x46DF3ECF0E3C1868L ^ l)))));
        long l = c ^ 0x37265403A80AL;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String d(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x81B;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$66", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$66.n[n2].getBytes("ISO-8859-1");
            Rusherhack$66.o[n2] = Rusherhack$66.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$66.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$66" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 55;
            case 2 -> 53;
            case 3 -> 13;
            case 4 -> 56;
            case 5 -> 3;
            case 6 -> 4;
            case 7 -> 25;
            case 8 -> 58;
            case 9 -> 29;
            case 10 -> 0;
            case 11 -> 24;
            case 12 -> 14;
            case 13 -> 40;
            case 14 -> 33;
            case 15 -> 60;
            case 16 -> 12;
            case 17 -> 42;
            case 18 -> 16;
            case 19 -> 45;
            case 20 -> 49;
            case 21 -> 43;
            case 22 -> 10;
            case 23 -> 18;
            case 24 -> 27;
            case 25 -> 7;
            case 26 -> 15;
            case 27 -> 22;
            case 28 -> 41;
            case 29 -> 21;
            case 30 -> 62;
            case 31 -> 19;
            case 32 -> 9;
            case 33 -> 11;
            case 34 -> 51;
            case 35 -> 57;
            case 36 -> 38;
            case 37 -> 59;
            case 38 -> 48;
            case 39 -> 52;
            case 40 -> 39;
            case 41 -> 20;
            case 42 -> 30;
            case 43 -> 28;
            case 44 -> 46;
            case 45 -> 17;
            case 46 -> 23;
            case 47 -> 61;
            case 48 -> 50;
            case 49 -> 34;
            case 50 -> 2;
            case 51 -> 54;
            case 52 -> 47;
            case 53 -> 6;
            case 54 -> 8;
            case 55 -> 1;
            case 56 -> 44;
            case 57 -> 5;
            case 58 -> 26;
            case 59 -> 37;
            case 60 -> 35;
            case 61 -> 36;
            case 62 -> 63;
            default -> 32;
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
        Rusherhack$66.r[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = q;
        q[0] = "1?\u000f]h<-%\r\u0001r(=&F\u0010v ;#\u001c]s$.!F\u00ba";
        objectArray[1] = "D\u0001G\u001dj7H\tFV#?T\u0001D\u001dG+H\u0000o_h5B\u0000^";
        objectArray[2] = "tp5\u0013$%hj7O>1xi|^:9~l&\u0013?=kn|\u0451";
        objectArray[3] = "Sc-\nD\u0010Sc:VH\u001fI(:HH\nNYh\u0016\u0010@";
        objectArray[4] = "0ugprv;zv?\u000fn(}\u007fv";
        objectArray[5] = "\u007fDdu\u0012\u0016aL~:s\u0013aL}z]\u000f";
        objectArray[6] = Integer.TYPE;
        Rusherhack$66.r[6] = "java/lang/Integer";
        objectArray[7] = "T|/uT\u0004Hf-)N\u0010Xef8J\u0018^`<uG\u0001R .>G\u0005N|-uE\u001eVc)5B_Z|/ud\u001dTm#\tC\u0017^|-5E\u0014";
        objectArray[8] = "\u00175@&g\b\u000b/Bz}\u001c\u001b,\tkz\u000f\u001diDgx\u0010\u0019)C&V\u0012\u0015*Ffq(\f.K{";
        objectArray[9] = "3Wi\u0001\u001b(?_hJR #Wj\u000164?VKM\u0016\"3L";
        objectArray[10] = "PPrp\u0018/[_c?y!PTge";
        objectArray[11] = "(5\u001ezRW}g\u001ai0\f\u007f+\u001ep\\>/gO'0Rym\u001dwJ\u0013vn\u0013\u0017\u000b\u0018\u007ff\u001af\u0001\b*/~";
        objectArray[12] = "\u001f\u0005h[\u0002'XM>QoxKC\u001eP4k\\^1Do,M\u00054K\u0015mB\u0006:+";
        objectArray[13] = "P$ R*.Z4u\u001bN0\u0006)M\\-nTn#[s>QU";
        objectArray[14] = "R\u0012X~g!AI\u001f\u0017\u03c3H\b\u0011ZgixOY\fm\u0004qL\u0015\f.m*R\u0010_\u0017";
        objectArray[15] = "+v%\u000b\u0011\u007fl>s\u0001| \u007f0S\u0000=)nL&\u0002\u00112+}|\u0002\u0005v\u0012";
        objectArray[16] = "*\u0018\t}8{n\u0005S4T0\u0017AY?7|m\u0000V<9\u001c,\u0011\bf4fm\u001e\u000bhT";
        objectArray[17] = "\";v\u0018\u000e^y19W1I\u001ff-\u001cR\u0005e'\"\u001f\\e$6|EQ\u001fe9\u007fK1";
        objectArray[18] = "CcgG\u0017;G{9\u001du/\u0010y\u0003C\u001ez\u001eey\u0002\u0011y\u0010\u0005:BJ0\u00105}\n\u001c:}";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "`\f~67n'D(<Z14J\b=\u0018%>P\u0006,832JAx<:fT:|$d<6";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$66.m(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$66.q[n] = clazz = Class.forName(r[n]);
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
        Field field = Rusherhack$66.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$66.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$66.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$66.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$66.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$66.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$66.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$66.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$66.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$66.n(768062616381146L, 0L);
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
        Method method = Rusherhack$66.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$66.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$66.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$66.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$66.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$66.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$66.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$66.n(768062616381146L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$66.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$66.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$66.n(768062616381146L, 0L);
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
            if (c == 'W' || c == '\u00fe' || c == '\u00f4' || c == '\u00e6') {
                field = Rusherhack$66.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$66.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$66.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$66" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$66.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$66.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

