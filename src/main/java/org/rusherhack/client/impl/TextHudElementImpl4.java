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
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl4
extends TextHudElement {
    private static final long e = RusherhackImpl47.a(3278762071774791386L, 1706137782714573201L, MethodHandles.lookup().lookupClass()).a(21767276347782L);
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    @Override
    public String getLabel() {
        long l = e ^ 0x3722A5EB3007L;
        long unused0 = 0x5C73192710025B6CL ^ l;
        return "vpGeCnU";
    }

    @Override
    public String getText() {
        long l = e ^ 0x75D8AF5B1F92L;
        return String.valueOf(ServerStateImpl.field482.getOnlinePlayers().size());
    }

    public TextHudElementImpl4() {
        super("PlayerCount");
        long l = e ^ 0x6EA22C8311AAL;
        long unused0 = 0x65CE1457F1EDB341L ^ l;
        TextHudElementImpl4 c_534035 = this;
        long unused1 = 0x1FBF7E23A02F440FL ^ l;
        c_534035.setDescription(CommandUtils.$("Counts the number of players online"));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        q = new Object[16];
        u = new String[16];
        TextHudElementImpl4.l();
        p = new HashMap(13);
        long l = e ^ 0x4B5148CA09D9L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0083\u00a5\u0011\u00f3\u009d0Q\u00a3\u00b8\u00d0?\u0083\u00bf}+'\u0018\u0091\u00fe\u0017fx)\u0002@\u0004\u00aa\u007fg\u001a\u00b6\u00a4\n0\u00e1\u00ecwo7\u00d8\u00cf\u00fd\u00c6\u009d\u00d1\u00a7\u00a7\u0007x\u0097\\\u00c0D9\u0000\u00cc\u0012\u00e58\u0090D[\\\u00f1\u00aeG\u008d\u00d2R\u008e\u00d6E\u0006d\u00c7h\u00f8\u00fc\u0084\u0001\u0018\u00a7R1\f\u00d7]ST\u0010\u0013\u00bd\u00daS\u0011-\u0017O\u0002\u008e\t\t\u00f9<\u00ca\u001c";
        int n2 = "\u0083\u00a5\u0011\u00f3\u009d0Q\u00a3\u00b8\u00d0?\u0083\u00bf}+'\u0018\u0091\u00fe\u0017fx)\u0002@\u0004\u00aa\u007fg\u001a\u00b6\u00a4\n0\u00e1\u00ecwo7\u00d8\u00cf\u00fd\u00c6\u009d\u00d1\u00a7\u00a7\u0007x\u0097\\\u00c0D9\u0000\u00cc\u0012\u00e58\u0090D[\\\u00f1\u00aeG\u008d\u00d2R\u008e\u00d6E\u0006d\u00c7h\u00f8\u00fc\u0084\u0001\u0018\u00a7R1\f\u00d7]ST\u0010\u0013\u00bd\u00daS\u0011-\u0017O\u0002\u008e\t\t\u00f9<\u00ca\u001c".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TextHudElementImpl4.e(byArray3).intern();
            if ((n4 += n3) >= n2) {
                f = stringArray;
                o = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4414;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl4.o[n2] = TextHudElementImpl4.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl4.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 37;
            case 2 -> 38;
            case 3 -> 32;
            case 4 -> 23;
            case 5 -> 48;
            case 6 -> 63;
            case 7 -> 55;
            case 8 -> 24;
            case 9 -> 25;
            case 10 -> 16;
            case 11 -> 43;
            case 12 -> 20;
            case 13 -> 5;
            case 14 -> 39;
            case 15 -> 33;
            case 16 -> 42;
            case 17 -> 57;
            case 18 -> 40;
            case 19 -> 15;
            case 20 -> 26;
            case 21 -> 58;
            case 22 -> 7;
            case 23 -> 47;
            case 24 -> 56;
            case 25 -> 1;
            case 26 -> 49;
            case 27 -> 50;
            case 28 -> 4;
            case 29 -> 3;
            case 30 -> 29;
            case 31 -> 44;
            case 32 -> 12;
            case 33 -> 46;
            case 34 -> 35;
            case 35 -> 14;
            case 36 -> 53;
            case 37 -> 60;
            case 38 -> 22;
            case 39 -> 34;
            case 40 -> 52;
            case 41 -> 11;
            case 42 -> 51;
            case 43 -> 2;
            case 44 -> 30;
            case 45 -> 45;
            case 46 -> 6;
            case 47 -> 0;
            case 48 -> 17;
            case 49 -> 54;
            case 50 -> 18;
            case 51 -> 9;
            case 52 -> 19;
            case 53 -> 10;
            case 54 -> 13;
            case 55 -> 36;
            case 56 -> 62;
            case 57 -> 27;
            case 58 -> 59;
            case 59 -> 31;
            case 60 -> 61;
            case 61 -> 21;
            case 62 -> 8;
            default -> 28;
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
        TextHudElementImpl4.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = ")\t\u0004}T|5\u0013\u0006!Nh%\u0010M0J`#\u0015\u0017}Gy/U\u00056G}3\t\u0006}N|\"U+&BL*\u001e\u000e6H}";
        objectArray[1] = "\u000b\u001dP%\u000e\u0004\u0000\u0012Ajs\u001c\u0013\u0015H#";
        objectArray[2] = Void.TYPE;
        TextHudElementImpl4.u[2] = "java/lang/Void";
        objectArray[3] = "\u0016d0 2\u001a\n~2|(\u000e\u001a}ym/\u001d\u001c84a-\u0002\u0018x3 \u0003\u0000\u0014{6`$:\r\u007f;}";
        objectArray[4] = "[q%\u00112\u0013Gk'M(\u0007Whl\\/\u0014Q-7K)\nG-\u000f^4\u000eaw+S3";
        objectArray[5] = Integer.TYPE;
        TextHudElementImpl4.u[5] = "java/lang/Integer";
        objectArray[6] = "\u0003g?,\u000ek\u001f}=p\u0014\u007f\u000f~va\u0010w\t{,,\u0015s\u001cyv\u023d";
        objectArray[7] = "\u000b*d24-\u0015\"~}Y7\r'w0n1\u000e%";
        objectArray[8] = "\u000b\u0000ZNR\u001f\u0000\u000fK\u00013\u0011\u000b\u0004O[";
        objectArray[9] = "`U?\u0002R\u007fcSb\u0005o\u042d\\\u0010vW\n{e\u0013p\n\r";
        objectArray[10] = "~\u0003q\u0015f&y\u001a{gq e\u0019s aI:\u001bl]ks8\u0002l]\u000f6f\u000bl\u000e`1\u007f\u0001\u001e";
        objectArray[11] = "%x\bZ\u0011\u001f&~U],It}\u007fYHG\u007fl`[EWt{C?\u0011J~nY\u0005@\u0018uq8";
        objectArray[12] = "}g)!X6,5\">9w!y#N\u0002s21*t\u0000j21N";
        objectArray[13] = "E\u0000q2{\u001f\u001a\u0003q\u000bn\u0002Wrap~\u0015JFpjr\t+Akdg\u0006DFrn\u0015VQX~uy\nLCi\u000b";
        objectArray[14] = " \f\u001c4iovJVf\f(\u001aI\n5~muN\u0013?\f{}Y\u001f3c|dSm";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "gE\u001f0Mu#\u0015C}6'\\\u0000\u001anDb3\u0007\u0003d6t;\u0010\u000fhYs\"\u001a}";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl4.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl4.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl4.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl4.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl4.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl4.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl4.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl4.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl4.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl4.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl4.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl4.T(628990070230676L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl4.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl4.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl4.S(l, l2);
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
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl4.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl4.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl4.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl4.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl4.T(628990070230676L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl4.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl4.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl4.T(628990070230676L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00f9' || c == '\u00d1' || c == 'g') {
                field = TextHudElementImpl4.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl4.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl4.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl4.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

