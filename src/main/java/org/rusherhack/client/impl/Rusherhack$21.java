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
import net.minecraft.class_2248;
import net.minecraft.class_6880;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.Rusherhack$87;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$87>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
@Deprecated
public final class Rusherhack$21
extends JsonConfigurationImpl {
    private static final long c;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] r;

    public Rusherhack$21() {
        super(CommandUtils.$((String)((Object)Rusherhack$21.d("b", (int)21707, (long)(0x791129AA9F80E52CL ^ l)))), Animation.$((String)((Object)Rusherhack$21.d("b", (int)30650, (long)(0x1455919E3602C65EL ^ l)))));
        long l = c ^ 0x3D82092EE864L;
    }

    public Rusherhack$87 field470(JsonElement object) {
        long l = c ^ 0x728FBCF760CFL;
        Rusherhack$21 c_1ED2EC = object2;
        Object object2 = object;
        object = c_1ED2EC;
        object2 = Rusherhack$21.e("\u00db", (Object)object2, (long)-2889282439353118009L, (long)l);
        class_2248 class_22482 = (class_2248)((Object)Rusherhack$21.e("\u00db", (Object)((class_6880.class_6883)((Object)Rusherhack$21.e("\u00db", (Object)Rusherhack$21.e("\u00db", (Object)Rusherhack$21.e("\u00a3", (long)-2889938320722055087L, (long)l), (Object)Rusherhack$21.e("s", (Object)Rusherhack$21.e("\u00db", (Object)Rusherhack$21.e("\u00db", (Object)object2, (Object)Rusherhack$21.e("s", (Object)Rusherhack$21.d("b", (int)19771, (long)(0x4BC94AE71A3EF475L ^ l)), (long)-2890028618590232911L, (long)l), (long)-2889252715126784295L, (long)l), (long)-2889823973524167160L, (long)l), (long)-2890165334895009556L, (long)l), (long)-2889754422241670593L, (long)l), (long)-2889901706160016172L, (long)l))), (long)-2890526660496602212L, (long)l));
        CallSite callSite = Rusherhack$21.e("\u00db", (Object)Rusherhack$21.e("\u00db", (Object)object2, (Object)Rusherhack$21.e("s", (Object)Rusherhack$21.d("b", (int)19481, (long)(0xEA84E96E25DF554L ^ l)), (long)-2890552200506094108L, (long)l), (long)-2889252715126784295L, (long)l), (long)-2890057016483225713L, (long)l);
        return new Rusherhack$87(class_22482, (int)callSite);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6EAE;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$21", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = Rusherhack$21.n[n2].getBytes("ISO-8859-1");
            Rusherhack$21.o[n2] = Rusherhack$21.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$21.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$21" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 49;
            case 1 -> 16;
            case 2 -> 55;
            case 3 -> 22;
            case 4 -> 23;
            case 5 -> 56;
            case 6 -> 10;
            case 7 -> 21;
            case 8 -> 62;
            case 9 -> 36;
            case 10 -> 40;
            case 11 -> 61;
            case 12 -> 6;
            case 13 -> 52;
            case 14 -> 35;
            case 15 -> 29;
            case 16 -> 51;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 12;
            case 20 -> 63;
            case 21 -> 28;
            case 22 -> 30;
            case 23 -> 43;
            case 24 -> 15;
            case 25 -> 53;
            case 26 -> 2;
            case 27 -> 24;
            case 28 -> 20;
            case 29 -> 18;
            case 30 -> 27;
            case 31 -> 33;
            case 32 -> 14;
            case 33 -> 39;
            case 34 -> 25;
            case 35 -> 4;
            case 36 -> 1;
            case 37 -> 44;
            case 38 -> 34;
            case 39 -> 17;
            case 40 -> 9;
            case 41 -> 7;
            case 42 -> 11;
            case 43 -> 60;
            case 44 -> 19;
            case 45 -> 50;
            case 46 -> 8;
            case 47 -> 32;
            case 48 -> 37;
            case 49 -> 0;
            case 50 -> 3;
            case 51 -> 41;
            case 52 -> 5;
            case 53 -> 58;
            case 54 -> 42;
            case 55 -> 47;
            case 56 -> 46;
            case 57 -> 59;
            case 58 -> 57;
            case 59 -> 54;
            case 60 -> 45;
            case 61 -> 13;
            case 62 -> 31;
            default -> 48;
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
        Rusherhack$21.r[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = q;
        q[0] = "I{%upgUa')jsEbl8m`C'#5k\u007fG}+4l<gg+6cfOf,";
        objectArray[1] = "CY\u0003\u000e@\u001eHV\u0012A=\u0006[Q\u001b\b";
        objectArray[2] = "\u001b}U\u007f\u00011\u0017uT4H9\u000b}V\u007f,-\u0017|}=\u00033\u001d|L";
        objectArray[3] = "b|_*gYb|HvkVx7HhkC\u007fF\u001c=8\u0002";
        objectArray[4] = "\u0014'#jC\u0014\u0014'46O\u001b\u000el4(O\u000e\t\u001de}\u0018M";
        objectArray[5] = "\u007f4\u001c\u0014z\u001ba<\u0006[\u001b\u001ea<\u0005\u001b5\u0002";
        objectArray[6] = Integer.TYPE;
        Rusherhack$21.r[6] = "java/lang/Integer";
        objectArray[7] = "~@f\u0011zM~@qMvBd\u000bqSvWcz%\u0006%\u0017";
        objectArray[8] = "`t\\\u0005\u000f3|n^Y\u0015'lm\u0015H\u00124j(XD\u0010+nh_\u0005>)bkZE\u0019\u0013{oWX";
        objectArray[9] = "xd_\u0006\txtl^M@phd\\\u0006$dte}J\u0004rx\u007f";
        objectArray[10] = "\u001cMK|.^\u001cM\\ \"Q\u0006\u0006\\>\"D\u0001w\tj{\u0007VKS30D-\u001e\u0007jp";
        objectArray[11] = ":l\u0011/l}1c\u0000`\rs:h\u0004:";
        objectArray[12] = "+K3\u0010t\u00157Q1Ln\u0001'Rz]j\t!W \u0010o\r4Uz\u039a";
        objectArray[13] = "&+\u0001F|}:1\u0003\u001afi*2H\u000bba,7\u0012Fge95H\u040c";
        objectArray[14] = "qq0P[^- lH\"\f)),}\u0019[\u007fLd\u001bAWrr%I\u001c\u0000N";
        objectArray[15] = "y{\u0003'!_.=\t_1noiCd S|3R_g\u0004o8\u0004bt^~\u0003";
        objectArray[16] = "sk[=\u0002\ftaM2:_'fuyaL0{Zm:J `\u0007?\u0007Yzq<";
        objectArray[17] = "\u0011\u001fe\u0019\u0014lX@k\u000f(hG\u0000\u0006D\u0019d\u001a@8\u0005K9M|";
        objectArray[18] = "HWO^7A\u0015Z\\N\u000e\u0469x\bTE1\bD\u000f^S>0IR\u0019\u00133KE\u000fBY\u000e";
        objectArray[19] = "PZ=\u0013dQ\u0007[;\u001b\u001aX\u0007@0\u0010vjS\u0004jM!=PC6\u0014\u007fCU\u0007h\u0005\u001a\u0006\t_=KqOVQ+w";
        objectArray[20] = "b\u0014]NCee\u001eKA{66\u0019s\n:?'e\u0006\u0010\u00154b\u0014@\u0000Da[";
        objectArray[21] = "\u0010Y\u0003w=\u0019\u0015\u001d]fX\u0002GZ\u0005s40\u0013\u001cU.igPL\u001f/eZC\u0016\u000e\u0014b\u0018LE\u0000jg\\\u0012Te";
        objectArray[22] = "]Vk8=Q\u001cZszLC\u0001Zu&\u001b\u0011Y\u000e.wL\u0017\u0006Zu4 @\u0007\\}";
        objectArray[23] = "\u0001zh2d8D)l1\u001at?:c(!e\u0002)99\u001a\"U:2o'1\u000f+\t";
        objectArray[24] = "F#C!(M\u0005\"NaJO\u0015n,f ZC/\u0011uzKx+]{u\u0018D,Wmz ";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "s\u0007,\u0006Y1t\r:\tab'\n\u0002B#v-\u0010\fS\u0003`!\nK\u0007Pbw\u0014&DQo7v";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$21.m(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$21.q[n] = clazz = Class.forName(r[n]);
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
        Field field = Rusherhack$21.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$21.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$21.m(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$21.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$21.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$21.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$21.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$21.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$21.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$21.n(839454593609904L, 0L);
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
        Method method = Rusherhack$21.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$21.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$21.m(l, l2);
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
                clazz3 = Rusherhack$21.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$21.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$21.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$21.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$21.n(839454593609904L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$21.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$21.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$21.n(839454593609904L, 0L);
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
            if (c == '\u00ed' || c == '\u00c3' || c == '\u00a3' || c == 'z') {
                field = Rusherhack$21.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$21.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$21.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$21.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$21.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

