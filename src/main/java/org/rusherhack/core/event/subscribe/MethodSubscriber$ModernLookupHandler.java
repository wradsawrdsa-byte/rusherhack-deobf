/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.MethodSubscriber$LookupHandler;
import org.rusherhack.local.LocalAccess;
import sun.misc.Unsafe;

public final class MethodSubscriber$ModernLookupHandler
extends MethodSubscriber$LookupHandler {
    private static final long a = RusherhackImpl47.a(3001428753855840577L, -7236882110671809303L, MethodHandles.lookup().lookupClass()).a(116645650416810L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public MethodHandles.Lookup lookup(Class<?> clazz) {
        MethodHandles.Lookup lookup;
        long l = a ^ 0x38D72A0DCD50L;
        MethodSubscriber$ModernLookupHandler methodSubscriber$ModernLookupHandler = object2;
        long unused0 = 0x1D9B588352D5A6ABL ^ l;
        Object object = object2 = Unsafe.class.getDeclaredField("theUnsafe");
        ((Field)object).setAccessible((4 ^ 5) != 0);
        Object object2 = (Unsafe)((Field)object).get(null);
        long unused1 = 0x7100F562EAC0AEC5L ^ l;
        Field field = MethodHandles.Lookup.class.getDeclaredField(";{\"z-z=y9c\"");
        Object object3 = object2;
        try {
            lookup = (MethodHandles.Lookup)LocalAccess.invoke(MethodSubscriber$ModernLookupHandler.d(-5175502650211583284L, l), (MethodHandles.Lookup)((Unsafe)object3).getObject(((Unsafe)object2).staticFieldBase(field), ((Unsafe)object3).staticFieldOffset(field)), MethodSubscriber$ModernLookupHandler.a(clazz));
        }
        catch (InvocationTargetException invocationTargetException) {
            throw invocationTargetException.getTargetException();
        }
        return lookup;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[20];
        f = new String[20];
        MethodSubscriber$ModernLookupHandler.a();
        d = new HashMap(13);
        long l = a ^ 0x21B1469C88A7L;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "0%\u00e8Y\u009d\t`\u00fb\u001c\u00b1\u00bd\u0090\u0016,\u00a4\u00ab\u00ebWVs\u00b3i\u00fa\u00f2^g\u0016\u0097\u0096A=$ 3\u00d4\u0099\u0097I\u00a6\u00e7#\u00c7\u00cd\t\u00c5B\u0001&\u00cf\u0099\u00c7\u0081E\u00ab\u0006\u008d\u00b4\u00f2\u00fc\u00eb\u00ba\u00eem\u00c6\u00f8";
        int n2 = "0%\u00e8Y\u009d\t`\u00fb\u001c\u00b1\u00bd\u0090\u0016,\u00a4\u00ab\u00ebWVs\u00b3i\u00fa\u00f2^g\u0016\u0097\u0096A=$ 3\u00d4\u0099\u0097I\u00a6\u00e7#\u00c7\u00cd\t\u00c5B\u0001&\u00cf\u0099\u00c7\u0081E\u00ab\u0006\u008d\u00b4\u00f2\u00fc\u00eb\u00ba\u00eem\u00c6\u00f8".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = MethodSubscriber$ModernLookupHandler.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x46B3;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().getId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            MethodSubscriber$ModernLookupHandler.c[n2] = MethodSubscriber$ModernLookupHandler.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MethodSubscriber$ModernLookupHandler.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 54;
            case 1 -> 38;
            case 2 -> 53;
            case 3 -> 2;
            case 4 -> 33;
            case 5 -> 20;
            case 6 -> 57;
            case 7 -> 34;
            case 8 -> 52;
            case 9 -> 58;
            case 10 -> 44;
            case 11 -> 10;
            case 12 -> 63;
            case 13 -> 15;
            case 14 -> 62;
            case 15 -> 5;
            case 16 -> 55;
            case 17 -> 56;
            case 18 -> 32;
            case 19 -> 59;
            case 20 -> 61;
            case 21 -> 25;
            case 22 -> 41;
            case 23 -> 29;
            case 24 -> 28;
            case 25 -> 27;
            case 26 -> 9;
            case 27 -> 16;
            case 28 -> 60;
            case 29 -> 51;
            case 30 -> 26;
            case 31 -> 42;
            case 32 -> 35;
            case 33 -> 24;
            case 34 -> 19;
            case 35 -> 37;
            case 36 -> 11;
            case 37 -> 1;
            case 38 -> 0;
            case 39 -> 6;
            case 40 -> 30;
            case 41 -> 48;
            case 42 -> 49;
            case 43 -> 43;
            case 44 -> 36;
            case 45 -> 31;
            case 46 -> 3;
            case 47 -> 40;
            case 48 -> 39;
            case 49 -> 12;
            case 50 -> 18;
            case 51 -> 4;
            case 52 -> 46;
            case 53 -> 47;
            case 54 -> 17;
            case 55 -> 50;
            case 56 -> 21;
            case 57 -> 8;
            case 58 -> 7;
            case 59 -> 23;
            case 60 -> 45;
            case 61 -> 14;
            case 62 -> 13;
            default -> 22;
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
        MethodSubscriber$ModernLookupHandler.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u001eh\u0016!}c\u0002r\u0014}gw\u0012q_lc\u007f\u0014t\u0005!nf\u00184\u0003jar\u0014h_]jx\u0015\u007f\u0003L`x\u0005\u007f\t{";
        objectArray[1] = "B\u001a.)u[I\u0015?f\bCZ\u00126/";
        objectArray[2] = "9~rD)E9h2?*_+my";
        objectArray[3] = ")2kuq\u0018\"=z:-\u0011%?xw+Z\u0005:xx;";
        objectArray[4] = Long.TYPE;
        MethodSubscriber$ModernLookupHandler.f[4] = "java/lang/Long";
        objectArray[5] = "wJ6C4dkP4\u001f.p{S\u007f\u000e*x}V%C'aq\u0016$\u0019/}k\u0016\u0018\u0019#|ML8\u00015";
        objectArray[6] = Boolean.TYPE;
        MethodSubscriber$ModernLookupHandler.f[6] = "java/lang/Boolean";
        objectArray[7] = Void.TYPE;
        MethodSubscriber$ModernLookupHandler.f[7] = "java/lang/Void";
        objectArray[8] = "\f.q'P\b\u0007!`h=\b\u0007<t";
        objectArray[9] = "w}Qew>|r@*\u00160wyDp";
        objectArray[10] = "N5s_\u0017pE:b\u0010PrR;n[\u0017QA mQ]TE:aR\\o\u0000\u0018jQRiT";
        objectArray[11] = "oL\u0015H\u0001n0\u0002\u001dYk{?B5O\u0000p;D\u0014N%u?Z\u0015\"R.bC\u0000@Q{4Xy\u0018\u0013rkZ\u001cC\u0011wk>";
        objectArray[12] = "?9Y-O+4`AR\rZdj\u0015/X8g?C4!cg`X+C`26CR";
        objectArray[13] = "J\b#j73\u0011T%#\u0007&\f[9zl\u0013\u0011_!w@3\u001eI(g\u0007g\bT|\u007fb<\nQ|\u001b=\"\u0012_?w=-H\nE";
        objectArray[14] = "\u0017!\u0010\u0003\u000b\u0016H{\u001eEdU,xMM\u0019\u0000N{\u0018\u001b\u0002y\u0015{G\u0000\u001d\u001b\u0016.\u0011\u001bd";
        objectArray[15] = "f$\u0014k)\u0019=x\u0012\"\u0019\u00181b5p{\u001a7br$w\nd&\t\u007f`\u001b&\u001eHe{\u001a&rHj!O\\ \u001cg!O'{\u000bvcw";
        objectArray[16] = "\t\u0016$Ba`R\u0014!B\u0005~^\u0012\u000b\u0010nhH\u0015#\u0011ah3R,\u0010xhR\u001f+\u0014;\u0005\u000e\u000frF5?L\n{\u001e\u0005";
        objectArray[17] = "-\u0010R\u001cp{vLTU@nkCH\f+[vGP\u0001\n|lG4W8s.NQ\f:v.*\n\u0003=-/QQ\u0014,o\u0017";
        objectArray[18] = "\u0014*`U3PIw!\u0002UUM\u001a#N9^A`|\u00001O+%.B<ROxs\u0003k4";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "rE#\u001fUH)G&\u001f1B%AE\u0018_Pp\u0005>CHA2={HL\u0015pF _]WH";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MethodSubscriber$ModernLookupHandler.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                MethodSubscriber$ModernLookupHandler.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = MethodSubscriber$ModernLookupHandler.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MethodSubscriber$ModernLookupHandler.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = MethodSubscriber$ModernLookupHandler.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MethodSubscriber$ModernLookupHandler.a(clazz3, string2, clazz2)) != null) {
                    MethodSubscriber$ModernLookupHandler.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MethodSubscriber$ModernLookupHandler.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MethodSubscriber$ModernLookupHandler.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MethodSubscriber$ModernLookupHandler.b(654027361635087L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = MethodSubscriber$ModernLookupHandler.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MethodSubscriber$ModernLookupHandler.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = MethodSubscriber$ModernLookupHandler.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MethodSubscriber$ModernLookupHandler.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MethodSubscriber$ModernLookupHandler.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        MethodSubscriber$ModernLookupHandler.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MethodSubscriber$ModernLookupHandler.b(654027361635087L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MethodSubscriber$ModernLookupHandler.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MethodSubscriber$ModernLookupHandler.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MethodSubscriber$ModernLookupHandler.b(654027361635087L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00fd' || c == 'U' || c == 'V') {
                field = MethodSubscriber$ModernLookupHandler.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MethodSubscriber$ModernLookupHandler.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MethodSubscriber$ModernLookupHandler.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static Object[] a(Object object) {
        return new Object[]{object};
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MethodSubscriber$ModernLookupHandler.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MethodSubscriber$ModernLookupHandler.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

