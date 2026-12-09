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
import net.minecraft.class_642;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$107
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(3390573720877755945L, -1744329436683066440L, MethodHandles.lookup().lookupClass()).a(265426775373674L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    public Rusherhack$107(RichPresence module_17DEAA, String object) {
        Rusherhack$107 c_A12A17 = object2;
        Object object2 = object;
        object = c_A12A17;
    }

    @Override
    public String field275() {
        class_642 class_6422;
        block10: {
            block11: {
                class_310 class_3102;
                Setting[] settingArray;
                long l;
                block8: {
                    block9: {
                        l = a ^ 0x1882178F1F01L;
                        settingArray = Rusherhack$6.invoke63();
                        try {
                            try {
                                class_3102 = Globals.mc;
                                if (settingArray == null) break block8;
                                if (class_3102.field_1687 != null) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$107.a(class_1512);
                            }
                            long unused0 = 0x11E068D270D4EA82L ^ l;
                            return "Unknown";
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$107.a(class_1513);
                        }
                    }
                    class_3102 = Globals.mc;
                }
                try {
                    try {
                        class_6422 = class_3102.method_1558();
                        if (settingArray == null) break block10;
                        if (class_6422 != null) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$107.a(class_1514);
                    }
                    long unused1 = 0x16F4F95873A17892L ^ l;
                    return "Singleplayer";
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$107.a(class_1515);
                }
            }
            class_6422 = Globals.mc.method_1558();
        }
        return class_6422.field_3761;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[20];
        i = new String[20];
        Rusherhack$107.b();
        e = new HashMap(13);
        long l = a ^ 0x9ED3649F06FL;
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
        String string = "\u0013\u00174\u0097\u00a6\u00e3+\u00a1\u008dJ\u00d3\u00aaf\u00c6\u00b9\u00cf\u0018B\u00e2\u0096\u00b1\u00b3\u00a6e\u000by\u001a\u00d5\u00bf\u00b4\u008c:_h\u00c4\u00f8\u00ac\u00c9\u00e4\u0091\u00a9";
        int n2 = "\u0013\u00174\u0097\u00a6\u00e3+\u00a1\u008dJ\u00d3\u00aaf\u00c6\u00b9\u00cf\u0018B\u00e2\u0096\u00b1\u00b3\u00a6e\u000by\u001a\u00d5\u00bf\u00b4\u008c:_h\u00c4\u00f8\u00ac\u00c9\u00e4\u0091\u00a9".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$107.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[2];
                break;
            }
            n3 = string.charAt(n4);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x216;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$107", exception);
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
            Rusherhack$107.d[n2] = Rusherhack$107.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$107.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$107" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 36;
            case 2 -> 35;
            case 3 -> 1;
            case 4 -> 5;
            case 5 -> 62;
            case 6 -> 43;
            case 7 -> 63;
            case 8 -> 10;
            case 9 -> 59;
            case 10 -> 23;
            case 11 -> 57;
            case 12 -> 17;
            case 13 -> 6;
            case 14 -> 39;
            case 15 -> 4;
            case 16 -> 15;
            case 17 -> 21;
            case 18 -> 31;
            case 19 -> 8;
            case 20 -> 3;
            case 21 -> 38;
            case 22 -> 40;
            case 23 -> 22;
            case 24 -> 61;
            case 25 -> 24;
            case 26 -> 53;
            case 27 -> 2;
            case 28 -> 25;
            case 29 -> 7;
            case 30 -> 50;
            case 31 -> 46;
            case 32 -> 55;
            case 33 -> 51;
            case 34 -> 58;
            case 35 -> 33;
            case 36 -> 9;
            case 37 -> 56;
            case 38 -> 13;
            case 39 -> 34;
            case 40 -> 52;
            case 41 -> 26;
            case 42 -> 37;
            case 43 -> 0;
            case 44 -> 11;
            case 45 -> 19;
            case 46 -> 12;
            case 47 -> 20;
            case 48 -> 54;
            case 49 -> 47;
            case 50 -> 32;
            case 51 -> 27;
            case 52 -> 18;
            case 53 -> 29;
            case 54 -> 60;
            case 55 -> 41;
            case 56 -> 45;
            case 57 -> 30;
            case 58 -> 48;
            case 59 -> 28;
            case 60 -> 44;
            case 61 -> 14;
            case 62 -> 49;
            default -> 16;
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
        Rusherhack$107.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "mjH\u0013\n\u007fmj_O\u0006pw!_Q\u0006epP\n\tU";
        objectArray[1] = ">Pn\u0019\\\u00195_\u007fV!\u0001&Xv\u001f";
        objectArray[2] = "wqu3\u001dqwqbo\u0011~m:bq\u0011kjK2,@";
        objectArray[3] = "qau5LJm{wiV^}x<xRV{}f5WRn\u007f<\u0242";
        objectArray[4] = "\u0017?v\u0014\u00195>\u0006j\u000e\u001bi$\u0012z\rPx#\u0001|H\r~8\u0007p\b\u00195\u001f\u0016m\u0012\u0017u+H";
        objectArray[5] = "\u0005&\u0010/\r;\u0019<\u0012s\u0017/\t?Yb\u0010<\u000fz\u0014n\u0012#\u000b:\u0013/\u001a6\t1\u0007u\u0016!\u0004'YE\u0016=\u001a5\u0003b\u0017\u000b\u00127\u0012q\u000b'\u0005:";
        objectArray[6] = "2`b\u0000Vc.z`\\Lw>y+MKd8<pZMz.<HOP~\bflBW";
        objectArray[7] = ".\u001d\u0015&>8.\u001d\u0002z274V\u0002d2\"3'W;k";
        objectArray[8] = "\u0004s}_Bn\u0018i\u007f\u0003Xz\bj4\u0012\\r\u000eon_Yv\u001bm4\u03b3";
        objectArray[9] = "\u0003\fYbrQ\u0003\fN>~^\u0019GN ~K\u001e6\u001cy.";
        objectArray[10] = "\u0010K\u000fg\u0014$\fQ\r;\u000e0\u001cRF*\n8\u001aW\u001cg\u0007!\u0016\u0017/%\t3\u001eU\u001b";
        objectArray[11] = "k\u0002(\u000by\u0005`\r9D\u0018\u000bk\u0006=\u001e";
        objectArray[12] = "Lr 9L\u000b\n6`j=\u0015\u0014bt7jBK?/[\u0001\u0004Lha'\f\u001bEi";
        objectArray[13] = "+z\u00161mA|j\u0010PbN(a\u0000\u00077\u0010{<l,cP7;R?4L";
        objectArray[14] = ")Q\u0013\u0013\t6tS\u0003\u001c{8\u0014\n\u0007\u001a\u001a(iQ\u0017^\u0019Q*]VC\u0002,qM\u0012@{";
        objectArray[15] = ">[#b*1>Ps'N>j? \"~9pOff>j";
        objectArray[16] = "]JD5\u0010;\u001b\u000e\u0004fa.\tK\u00140\r\u001c]\nIga%\u001bM\u00156\u000fr\u000bKt";
        objectArray[17] = "\u0017d.\u00048\u0011G&/\u001eT\u02e3-&9]=\u0010Ra3\u001d?`";
        objectArray[18] = "\u0013\u00136T+|E\u00180\u0006P-(\u001d9\u0013\"?\u0016\u000en\u000fP}G\u001e$Rnn\u0010\u0002V";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u001b*)6\b\u0011F~80cY'9,t\u0011K\u0019*{hc\tH:15]\u001a\u001f&C";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$107.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$107.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Rusherhack$107.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$107.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$107.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$107.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$107.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$107.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$107.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$107.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$107.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$107.f(797077468740102L, 0L);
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
        Method method = Rusherhack$107.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$107.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$107.e(l, l2);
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
                clazz3 = Rusherhack$107.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$107.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$107.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$107.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$107.f(797077468740102L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$107.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$107.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$107.f(797077468740102L, 0L);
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
            if (c == 'V' || c == 'n' || c == '\u00c3' || c == 'e') {
                field = Rusherhack$107.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$107.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$107.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$107" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$107.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$107.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

