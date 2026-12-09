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
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl5
extends TextHudElement {
    private static final long e = RusherhackImpl47.a(864687304165792373L, -8276368545383503111L, MethodHandles.lookup().lookupClass()).a(118650438336810L);
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    public TextHudElementImpl5() {
        super("ServerBrand");
        long l = e ^ 0x4D9B85AD2B80L;
        long unused0 = 0x226DAE3281AB5486L ^ l;
    }

    @Override
    public String getLabel() {
        long l = e ^ 0x656D90DF5827L;
        long unused0 = 0x75DAADA8813F3058L ^ l;
        return "Brand";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String getText() {
        long l;
        block5: {
            l = e ^ 0x27979A6F77B2L;
            String[] stringArray = ListHudElementImpl.field419();
            try {
                class_310 class_3102;
                try {
                    class_3102 = Globals.mc;
                    if (stringArray != null) return class_3102.method_1562().method_52790();
                    if (class_3102.method_1558() != null) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw TextHudElementImpl5.b(class_1512);
                }
                class_3102 = Globals.mc;
                return class_3102.method_1562().method_52790();
            }
            catch (class_151 class_1513) {
                throw TextHudElementImpl5.b(class_1513);
            }
        }
        long unused0 = 0x882546F8A45DA8AL ^ l;
        return "Vanilla";
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        q = new Object[20];
        u = new String[20];
        TextHudElementImpl5.l();
        p = new HashMap(13);
        long l = e ^ 0x6263F8510863L;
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
        String string = "\u00df\u0094\u008e\u00ad/e\u0098@r\u00c4\u0015a\u00bd\u00fee\u0083\u0010A\u0003\u00e2\u0091\u0082\u001b|\u00b2\u009d7}\u00ec\u00e8r\u00df\u000e \u00cdb\u00fan\u00c90r\u0004!\u00ebNwEmd&]k\u0084\u0097\u00fec\u00a03\u0090$\u008f\u00e9\u00fa\u00b5\u00f1\u0012";
        int n2 = "\u00df\u0094\u008e\u00ad/e\u0098@r\u00c4\u0015a\u00bd\u00fee\u0083\u0010A\u0003\u00e2\u0091\u0082\u001b|\u00b2\u009d7}\u00ec\u00e8r\u00df\u000e \u00cdb\u00fan\u00c90r\u0004!\u00ebNwEmd&]k\u0084\u0097\u00fec\u00a03\u0090$\u008f\u00e9\u00fa\u00b5\u00f1\u0012".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TextHudElementImpl5.e(byArray3).intern();
            if ((n4 += n3) >= n2) {
                f = stringArray;
                o = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6132;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl5", exception);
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
            TextHudElementImpl5.o[n2] = TextHudElementImpl5.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl5.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 31;
            case 1 -> 21;
            case 2 -> 57;
            case 3 -> 28;
            case 4 -> 32;
            case 5 -> 37;
            case 6 -> 15;
            case 7 -> 40;
            case 8 -> 46;
            case 9 -> 51;
            case 10 -> 33;
            case 11 -> 50;
            case 12 -> 39;
            case 13 -> 25;
            case 14 -> 11;
            case 15 -> 54;
            case 16 -> 27;
            case 17 -> 20;
            case 18 -> 5;
            case 19 -> 7;
            case 20 -> 6;
            case 21 -> 9;
            case 22 -> 55;
            case 23 -> 43;
            case 24 -> 10;
            case 25 -> 63;
            case 26 -> 23;
            case 27 -> 8;
            case 28 -> 12;
            case 29 -> 13;
            case 30 -> 26;
            case 31 -> 59;
            case 32 -> 52;
            case 33 -> 53;
            case 34 -> 56;
            case 35 -> 0;
            case 36 -> 34;
            case 37 -> 1;
            case 38 -> 61;
            case 39 -> 29;
            case 40 -> 19;
            case 41 -> 42;
            case 42 -> 49;
            case 43 -> 48;
            case 44 -> 18;
            case 45 -> 24;
            case 46 -> 60;
            case 47 -> 14;
            case 48 -> 41;
            case 49 -> 3;
            case 50 -> 22;
            case 51 -> 36;
            case 52 -> 62;
            case 53 -> 47;
            case 54 -> 16;
            case 55 -> 38;
            case 56 -> 30;
            case 57 -> 45;
            case 58 -> 2;
            case 59 -> 44;
            case 60 -> 35;
            case 61 -> 4;
            case 62 -> 17;
            default -> 58;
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
        TextHudElementImpl5.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "k'b\u001c\u0002Kw=`@\u0018_g>+Q\u001fLa{g[\u001eZ*\u0017l\\\u0014se;dU\u0015LF4vW";
        objectArray[1] = "z\u0014[:^Wq\u001bJu#Ob\u001cC<";
        objectArray[2] = "\n:+/#w\n:<s/x\u0010q<m/m\u0017\u0000l0~";
        objectArray[3] = ">\u0013\u0007pi]>\u0013\u0010,eR$X\u00102eG#)Em0";
        objectArray[4] = "\u0018}@n@\u0001\u0004gB2Z\u0015\u0014d\t#]\u0006\u0012!F.[\u0019\u0016{N/\\Z6aN-S\u0000\u001e`I";
        objectArray[5] = "\u00123\f;m\u0002\u000e)\u000egw\u0016\u001e*Evs\u001e\u0018/\u001f;v\u001a\r-E\u01c2";
        objectArray[6] = "\u0018\u0007X|\u0002s\u0018\u0007O \u000e|\u0002LO>\u000ei\u0005=\u001dg^";
        objectArray[7] = "-vT\u001dZI-vCAVF7=C_VS0L\u0016\u0007\u0005";
        objectArray[8] = ")&\"pw 5< ,m4%?k=i<#:1pl868k\u0480";
        objectArray[9] = "f0\u0019p\u001fg\u0013\u0010\u0012\u007f\u000e(n\b\u0001x\u0007a\u0006";
        objectArray[10] = "/\u0018/\u0005Kl3\u0002-YQx#\u0001fHUp%\u0004<\u0005Xi)D\u000fGV{!\u0006;";
        objectArray[11] = "^y9\b5dUv(GTj^},\u001d";
        objectArray[12] = "J\fGt-\f\r]\u00015B\u000b\u001dH\u001ch.9I\tB5BT@DLb3\u0013N\u000f\u0017\u000f";
        objectArray[13] = "rN\u00175\u0015?2M\u0016K\tGz\u0011\n4I,/C\u0006u%~xZ\u0005'N+*VDK";
        objectArray[14] = "#4\u001fB.\u0015d?\u0007\\AF\u0019|MW>\u0006r)\u001f[\u007fj ~\u0006X-\u0001u,\n\u0019A";
        objectArray[15] = "cnk}\r\u000b94*i0\u0386^3k)\u0001Fb5 \u007fIy";
        objectArray[16] = "`Ojl]$aO2v,![\u00133:\u00111jR00LKgNc6Vz&Mik,";
        objectArray[17] = "~)\u0000r\b#9'K)e7)e\u0010%\t\u0005y#Os]R}\"\u0000=\t9(p\f|e";
        objectArray[18] = "r*\u0003,J95/\u0006k88&\u0014\u0000*\u0003&\"vG{Eg";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "WU|a7<\u0010\u0004: X;\u0000\u0011'}4\tTPz*Xc\u0007T,a;8\u000b\u0013\"\u001a";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl5.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl5.q[n] = clazz = Class.forName(u[n]);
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
        Field field = TextHudElementImpl5.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl5.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl5.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl5.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl5.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl5.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl5.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl5.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl5.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl5.T(790290329984940L, 0L);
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
        Method method = TextHudElementImpl5.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl5.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl5.S(l, l2);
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
                clazz3 = TextHudElementImpl5.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl5.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl5.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl5.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl5.T(790290329984940L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl5.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl5.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl5.T(790290329984940L, 0L);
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
            if (c == '\u00c3' || c == 'V' || c == 'h' || c == 'k') {
                field = TextHudElementImpl5.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl5.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl5.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl5.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl5.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

