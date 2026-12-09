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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$52 {
    public static final /* synthetic */ int[] field35;
    public static final /* synthetic */ int[] i;
    private static final Object[] a;
    private static final String[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        long l = RusherhackImpl47.a(-2964968094483560621L, 5195354665299946011L, MethodHandles.lookup().lookupClass()).a(245241234379376L) ^ 0x4852453C4E86L;
        a = new Object[23];
        b = new String[23];
        Rusherhack$52.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 3756526755427143748L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        i = new int[((CallSite)Rusherhack$52.a("\u00aa", (long)3752041313603815997L, (long)l)).length];
        try {
            Rusherhack$52.a("\u00d6", (long)3751740124666231867L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3753591763917704010L, (long)l), (long)3751966369467225098L, (long)l)] = (CallSite)(3 >> 1);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3751740124666231867L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3751669823119788968L, (long)l), (long)3751966369467225098L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field35 = new int[((CallSite)Rusherhack$52.a("\u00aa", (long)3753674021495784594L, (long)l)).length];
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3751811706779991081L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)(2 ^ 3);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3753308321658833978L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3753443858329826176L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3753505127811651655L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3751632047699979208L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$52.a("\u00d6", (long)3753240367787438607L, (long)l)[Rusherhack$52.a("N", (Object)Rusherhack$52.a("\u00d6", (long)3751542433045868954L, (long)l), (long)3753698908433564525L, (long)l)] = (CallSite)((int)l3);
            // [decompilation] return removed: initialiser cannot return
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // [decompilation] return removed: initialiser cannot return
        }
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 2;
            case 2 -> 59;
            case 3 -> 0;
            case 4 -> 15;
            case 5 -> 44;
            case 6 -> 53;
            case 7 -> 4;
            case 8 -> 18;
            case 9 -> 22;
            case 10 -> 29;
            case 11 -> 6;
            case 12 -> 8;
            case 13 -> 50;
            case 14 -> 5;
            case 15 -> 46;
            case 16 -> 56;
            case 17 -> 35;
            case 18 -> 61;
            case 19 -> 55;
            case 20 -> 32;
            case 21 -> 54;
            case 22 -> 13;
            case 23 -> 14;
            case 24 -> 47;
            case 25 -> 45;
            case 26 -> 21;
            case 27 -> 34;
            case 28 -> 40;
            case 29 -> 26;
            case 30 -> 11;
            case 31 -> 25;
            case 32 -> 38;
            case 33 -> 24;
            case 34 -> 19;
            case 35 -> 7;
            case 36 -> 52;
            case 37 -> 43;
            case 38 -> 1;
            case 39 -> 39;
            case 40 -> 31;
            case 41 -> 17;
            case 42 -> 51;
            case 43 -> 28;
            case 44 -> 12;
            case 45 -> 3;
            case 46 -> 36;
            case 47 -> 57;
            case 48 -> 42;
            case 49 -> 9;
            case 50 -> 58;
            case 51 -> 23;
            case 52 -> 30;
            case 53 -> 16;
            case 54 -> 10;
            case 55 -> 63;
            case 56 -> 41;
            case 57 -> 48;
            case 58 -> 20;
            case 59 -> 33;
            case 60 -> 27;
            case 61 -> 37;
            case 62 -> 60;
            default -> 49;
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
        Rusherhack$52.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "i%z\u001b\tCu?xG\u0013We<3V\u0017_c9i\u001b\u0012[v;3P\rSh#n\u001b\u001cWk23G\u001eXb2o\u001b\u0538";
        objectArray[1] = "b\u0019\"\u0001\u0005r~\u0003 ]\u001ffn\u0000kL\u001bnh\u00051\u0001\u0016wdE Y\u0012iy\u0018k]\u0012ii\u000e7\u00012qh\u00051}\u0012ii\u000e7j\u0019sd\u001f<\u000b>sh\u0006\u0003]\u0016jh;$]\u0003t);$]\u0003";
        objectArray[2] = "\u0006lI<\u00009/UU&\u0002e5AE%It1IC \u00139<PO`\u0002a8NR=Ie8NB+\u00159\u0018VC \u0013E8NB+\u0015R3TO:\u001e3\u0014TC#!e<MC\u001e\u0006e)S\u0002\u001e\u0006e)\u001b";
        objectArray[3] = Integer.TYPE;
        Rusherhack$52.b[3] = "java/lang/Integer";
        objectArray[4] = "qe'_2 m\u007f%\u0003(4}|n\u0012,<{y4_)8n{n\u013c";
        objectArray[5] = "3i";
        objectArray[6] = "M.X\u0006\nOd\u0017D\u001c\b\u0013~\u0003T\u001fC\u0002z\u000bR\u001a\u0019O\u007f\u000fG\u0018C\u0004`\u0007Y\u0000\u001eOq\u0003Z\u0011C\u0013s\fS\u0011\u001fO\u0555Y";
        objectArray[7] = "g;";
        objectArray[8] = "R){Zz*Y&j\u0015\u001b$R-nO";
        objectArray[9] = "<LaP`TuX}n@\u007f@hF.Bd]3&\u0011w\u001blBo\u0005k";
        objectArray[10] = "\r4\u000b\r'H\u0007\u007f\u000bq?\u001a\u00128\u001d\nAJ\u001a5\u0010\u0000>\u0003\u0018:\u001cq";
        objectArray[11] = "fr.HqKl9.4p\nqb3]sp'ae\u000es\t`d?]\u0017";
        objectArray[12] = "I\u000f+\u000frT\u0000\u001b71Bn5*\u001a{^l(<W\nfYL\u001b&CrE";
        objectArray[13] = "yP]\u000e?#0DA0\b\u0015\u000bt}g\u0012\u0015\u001enoq\u001f\u001b\u001enfvTi=S\u001f[% )O";
        objectArray[14] = "k\n<C\u0011n-U<FahP\fm\u0004]l6K?W\u0011";
        objectArray[15] = "M%j?.OGnjC\t({\u0011\u001189\u000fJ2*2r\u000f";
        objectArray[16] = "\u0013\u0010\u000b!\u000f\u000f\u0019[\u000b]$r4 ,\fiO\u0019\u001a\f;RER\u001a";
        objectArray[17] = "IWyIH^\u0000Cew{h.iB1tb<fH<\u007ft%iC)ni.o_&#\u0014\rT;\u001cR]\u0019H";
        objectArray[18] = "74\f< *~ \u0010\u0002,!`*\u0016k/[6)@8/\"q,\u001akK";
        objectArray[19] = "\u0011!}ZS)X5adF1N#l\u001f8dL0c\u000fJ2P!md";
        objectArray[20] = "\u001a\u007fbI0uSk~w\u0011Cz[I7\u0016Me\\^w`{]>u\u0006)oA";
        objectArray[21] = "U\\4:\nm\u0013\u00034?z\u00dbnZe}Fo\b\u001d7.\n";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "!,,5\u0010\u000eh80\u000b#8F\u0012\u0017M,2T\u001d\u001d@'$\u001ah/wE\u0014k!;k";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$52.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$52.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$52.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$52.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$52.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$52.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$52.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$52.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$52.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$52.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$52.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$52.b(600701171626840L, 0L);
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
        Method method = Rusherhack$52.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$52.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$52.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$52.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$52.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$52.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$52.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$52.b(600701171626840L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$52.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$52.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$52.b(600701171626840L, 0L);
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
            if (c == 'L' || c == '\u00e6' || c == '\u00d6' || c == '\u00a2') {
                field = Rusherhack$52.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$52.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$52.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$52.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

