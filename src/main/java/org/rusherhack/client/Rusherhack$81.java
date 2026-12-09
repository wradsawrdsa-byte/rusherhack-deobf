/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$81
implements ThreadFactory {
    private final ThreadGroup field186;
    private final String field99;
    private final AtomicInteger field22;
    private static final AtomicInteger field400;
    private static final long a;
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public Thread newThread(Runnable object) {
        Object object2;
        block17: {
            boolean bl;
            block19: {
                block18: {
                    boolean bl2;
                    block16: {
                        int n;
                        Object object3;
                        block14: {
                            block15: {
                                long l = a ^ 0x6BAA7CD9914DL;
                                bl2 = RusherhackImpl43.decode2();
                                Rusherhack$81 c_77144F = object3;
                                object3 = object;
                                object = c_77144F;
                                Object object4 = object;
                                object3 = new Thread(((Rusherhack$81)object).field186, (Runnable)object3, ((Rusherhack$81)object4).field99 + ((Rusherhack$81)object4).field22.getAndIncrement(), 0L);
                                try {
                                    try {
                                        n = ((Thread)object3).isDaemon();
                                        if (bl2) break block14;
                                        if (n != 0) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$81.a(class_1512);
                                    }
                                    ((Thread)object3).setDaemon((3 ^ 3) != 0);
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$81.a(class_1513);
                                }
                            }
                            try {
                                object2 = object3;
                                if (bl2) break block16;
                                n = ((Thread)object2).getPriority();
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$81.a(class_1514);
                            }
                        }
                        try {
                            if (n != 5) {
                                ((Thread)object3).setPriority(5);
                            }
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$81.a(class_1515);
                        }
                        object2 = object3;
                    }
                    try {
                        try {
                            if (!bl2) break block17;
                            if (!Setting.string140()) break block18;
                        }
                        catch (class_151 class_1516) {
                            throw Rusherhack$81.a(class_1516);
                        }
                        bl = false;
                        break block19;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$81.a(class_1517);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return object2;
    }

    public Rusherhack$81(String object) {
        long l = a ^ 0x6FEDC065ADB6L;
        Rusherhack$81 c_77144F = object2;
        Object object2 = object;
        Object object3 = object = c_77144F;
        object();
        Object object4 = object;
        ((Rusherhack$81)object4).field22 = new AtomicInteger(2 ^ 3);
        ((Rusherhack$81)object3).field186 = null;
        ((Rusherhack$81)object3).field99 = (String)object2 + field400.getAndIncrement() + b;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3327700418596124941L, 2154086637795325839L, MethodHandles.lookup().lookupClass()).a(169456011717300L);
        c = new Object[25];
        d = new String[25];
        Rusherhack$81.a();
        long l = a ^ 0xCC052C0AB42L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("~7n\u00b4\u00ed&|\u00c4\u00da\u00f7\u0013\u00b66\u00a8X\u007f".getBytes("ISO-8859-1"));
                b = Rusherhack$81.a(byArray3).intern();
                field400 = new AtomicInteger(5 >> 2);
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 12;
            case 2 -> 1;
            case 3 -> 48;
            case 4 -> 34;
            case 5 -> 59;
            case 6 -> 62;
            case 7 -> 47;
            case 8 -> 54;
            case 9 -> 61;
            case 10 -> 27;
            case 11 -> 63;
            case 12 -> 32;
            case 13 -> 57;
            case 14 -> 16;
            case 15 -> 50;
            case 16 -> 13;
            case 17 -> 10;
            case 18 -> 40;
            case 19 -> 51;
            case 20 -> 19;
            case 21 -> 28;
            case 22 -> 17;
            case 23 -> 8;
            case 24 -> 44;
            case 25 -> 11;
            case 26 -> 53;
            case 27 -> 46;
            case 28 -> 42;
            case 29 -> 29;
            case 30 -> 52;
            case 31 -> 21;
            case 32 -> 35;
            case 33 -> 39;
            case 34 -> 41;
            case 35 -> 43;
            case 36 -> 15;
            case 37 -> 36;
            case 38 -> 22;
            case 39 -> 60;
            case 40 -> 2;
            case 41 -> 7;
            case 42 -> 45;
            case 43 -> 26;
            case 44 -> 33;
            case 45 -> 38;
            case 46 -> 0;
            case 47 -> 30;
            case 48 -> 14;
            case 49 -> 49;
            case 50 -> 5;
            case 51 -> 58;
            case 52 -> 56;
            case 53 -> 23;
            case 54 -> 18;
            case 55 -> 4;
            case 56 -> 37;
            case 57 -> 20;
            case 58 -> 9;
            case 59 -> 31;
            case 60 -> 55;
            case 61 -> 24;
            case 62 -> 25;
            default -> 6;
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
        Rusherhack$81.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "\u000bc\t\u0001\u00168\u0015k\u0013N[\"\u000fa\n\u0012J(\u000fvQ\u0001L\"\fk\u001cNy9\u000eo\u0016\u0003q#\u0015g\u0018\u0005J";
        objectArray[1] = Integer.TYPE;
        Rusherhack$81.d[1] = "java/lang/Integer";
        objectArray[2] = "kST\u0015\u007f\u0004wIVIe\u0010gJ\u001dXa\u0018aOG\u0015\u03f3";
        objectArray[3] = "\u001fEqE[`\u0003_s\u0019At\u0013\\8\bFg\u0015\u0019e\u000e]a\u0019YqEzp\u0004C\u007f\u0005N";
        objectArray[4] = Boolean.TYPE;
        Rusherhack$81.d[4] = "java/lang/Boolean";
        objectArray[5] = "c-P*\u000f&\u007f7Rv\u00152o4\u0019g\u0011:i1C*\u0129";
        objectArray[6] = "\u0018\\'m\u0000}\u0013S6\"zy\u0000X0h";
        objectArray[7] = ")]\u001bN1[)]\f\u0012=T3\u0016\f\f=A4g^Um";
        objectArray[8] = Void.TYPE;
        Rusherhack$81.d[8] = "java/lang/Void";
        objectArray[9] = "P\u0014\u0010\u0011u6[\u001b\u0001^\b.H\u001c\b\u0017";
        objectArray[10] = "x[\nHV\u001csT\u001b\u0007,\u0018`_\u001dM?\u0002}O\f";
        objectArray[11] = "^\u0007EQqWU\bT\u001e\u0010Y^\u0003PD";
        objectArray[12] = "\u0013l2I+}Ey1Q[\u0543)16\u000b'3\u0012w0SjB";
        objectArray[13] = "I'H}0\u000eD \u0015{A\u0135u$V?=\u0002NbPgps";
        objectArray[14] = "+*\u001eq,Jrd\r\"\u001d\u00ba\u0012;\u0000,q\by#\u000fv";
        objectArray[15] = "U5rW'C\u000fekV\u0017\u001c\u0012Fy\u000br\u001a\u000f\n*\u0018(\u0001\u00181l\u001epLi";
        objectArray[16] = "pcnLw\\)-}\u001fF\u000eI-dK9Vwsf\\yguaqQwY+cf\u0011F";
        objectArray[17] = "5\u00003j_\u0003-\u000fi\u0006I\u0005*-jjg\u000e=\u001eacK\u000e*d5mAQ5_7\u007fI\rV";
        objectArray[18] = "7P.%5Rm\u00007$\u0005\u0003f\u0013\u0014nd\u000bq\u000e0e\u0005U`\buw>Wr\u0000)\u0014";
        objectArray[19] = "^\u0016&\u0012Aw\u0007X5Ap\u039ag\u00078O\u001c5\f\u001f7\u0015";
        objectArray[20] = "fhZ\u0019[\u001c0}Y\u0001+\u01c7\\5^[WRgsX\u0003\u001a#atP\u0014A\u001a.r\u001b]+";
        objectArray[21] = "\u0005\u0014m\u0010Pc_Dt\u0011`&TWW[\u0001:CJsP`dRL6B[f@Dj!]&I[e\u0018\u0012 \u0002\u0012\u000f";
        objectArray[22] = "'ea=xf~+rnI\u016a\u001e)}3r'!&x<-";
        objectArray[23] = "n#\u0002>H24s\u001b?xw?`,f\u0015i5z`5\u00063.m[s\u0000kc\u001c]t\b|8%\u0012rC5R";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "\u0002fb?\u0013\u0015[(ql\"\u01f6;+vaD\u001eUti$\u0018";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$81.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$81.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$81.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$81.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$81.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$81.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$81.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$81.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$81.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$81.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$81.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$81.b(802882004760781L, 0L);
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
        Method method = Rusherhack$81.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$81.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$81.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$81.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$81.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$81.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$81.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$81.b(802882004760781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$81.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$81.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$81.b(802882004760781L, 0L);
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
            if (c == '\u00d2' || c == 'W' || c == 'L' || c == '\u00d1') {
                field = Rusherhack$81.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$81.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$81.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$81" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$81.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

