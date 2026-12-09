/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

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

public final class InventoryUtils$1 {
    public static final /* synthetic */ int[] $SwitchMap$net$minecraft$world$entity$EquipmentSlot;
    private static final Object[] a;
    private static final String[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        long l = RusherhackImpl47.a(-3742417120703832641L, -6073870437662672169L, MethodHandles.lookup().lookupClass()).a(228641199580773L) ^ 0x5B9F8169FCEDL;
        a = new Object[15];
        b = new String[15];
        InventoryUtils$1.a();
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
        long l2 = 2953121703416672794L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        $SwitchMap$net$minecraft$world$entity$EquipmentSlot = new int[((CallSite)InventoryUtils$1.a("\u00a5", (long)195569916897977743L, (long)l)).length];
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195257147845808341L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)(5 >> 2);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195535435668366445L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195670452924023863L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195789743534355355L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195746184904217392L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            InventoryUtils$1.a("n", (long)195402686551370389L, (long)l)[InventoryUtils$1.a("\u00f6", (Object)InventoryUtils$1.a("n", (long)195461638320009103L, (long)l), (long)195301844787498462L, (long)l)] = (CallSite)((int)l3);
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
            case 0 -> 18;
            case 1 -> 3;
            case 2 -> 46;
            case 3 -> 2;
            case 4 -> 37;
            case 5 -> 19;
            case 6 -> 15;
            case 7 -> 10;
            case 8 -> 29;
            case 9 -> 43;
            case 10 -> 38;
            case 11 -> 36;
            case 12 -> 1;
            case 13 -> 30;
            case 14 -> 44;
            case 15 -> 14;
            case 16 -> 59;
            case 17 -> 6;
            case 18 -> 16;
            case 19 -> 32;
            case 20 -> 50;
            case 21 -> 53;
            case 22 -> 31;
            case 23 -> 7;
            case 24 -> 54;
            case 25 -> 57;
            case 26 -> 62;
            case 27 -> 23;
            case 28 -> 35;
            case 29 -> 5;
            case 30 -> 49;
            case 31 -> 56;
            case 32 -> 4;
            case 33 -> 11;
            case 34 -> 61;
            case 35 -> 26;
            case 36 -> 34;
            case 37 -> 12;
            case 38 -> 33;
            case 39 -> 24;
            case 40 -> 8;
            case 41 -> 42;
            case 42 -> 60;
            case 43 -> 21;
            case 44 -> 40;
            case 45 -> 58;
            case 46 -> 9;
            case 47 -> 51;
            case 48 -> 27;
            case 49 -> 55;
            case 50 -> 52;
            case 51 -> 22;
            case 52 -> 39;
            case 53 -> 17;
            case 54 -> 41;
            case 55 -> 47;
            case 56 -> 28;
            case 57 -> 25;
            case 58 -> 13;
            case 59 -> 48;
            case 60 -> 63;
            case 61 -> 45;
            case 62 -> 20;
            default -> 0;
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
        InventoryUtils$1.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "\u0012\u001fp\u000e/1\u0012\u001fgR#>\bTgL#+\u000f%5\u0013rl";
        objectArray[1] = "~h~\u0002*2br|^0&rq7O4.ttm\u000297x4lX1+b4PB.\"\u007fnv^!\u0012esu_|v";
        objectArray[2] = "fM";
        objectArray[3] = Integer.TYPE;
        InventoryUtils$1.b[3] = "java/lang/Integer";
        objectArray[4] = "\\C+\u0006z\u0002jf+\u0006m^fi1Mm@f|6<?\u001f7;~";
        objectArray[5] = "A\u0014C&\u0013KJ\u001bRirEA\u0010V3";
        objectArray[6] = "8+d$_Eqr6E\u0001Mns8\u0012Q\u0015<,T~S\u001cb'=7\nN";
        objectArray[7] = "r\u0019P\u000b:/;@\u0002jm<%D\u0006\u0003nFsN\u000b\to 4Z\r[\n";
        objectArray[8] = "c\u00186Y7/>I|\u0010F;\u0001\u000bg\u001e-w\u001f\u001d~N z&Xc\u0003 z1\u000eo\f:;%\u0013|\u0006*;7\u0012z\u0003:fv9\u007f\u001f'o?\u0019`\u001e\u001ds=\b\u0006[;f5HaZyv(";
        objectArray[9] = "e\\@}\u0010h,\u0005\u0012\u001cN`3\u0004\u001cK\u001e8`^p'\u001c1?P\u0019nEc";
        objectArray[10] = "\u0013\u0007<#y,Z^nB'$E_`\u0015w|\u0017\u0002\fyuuI\u000be0,'";
        objectArray[11] = "\u001dw\u00167\u0019oT.DVWoB6K-)=\u0018%\u001af\u0013o\u001b/DV";
        objectArray[12] = "\u0013l?\u0018P?Z5my\u000e7E4c.^o\u0016a\u000fB\\fI`f\u000b\u00054";
        objectArray[13] = "_ ]\u0014V.\u0016y\u000fu\b&\tx\u0001\"X~[&mNZw\u0005,\u0004\u0007\u0003%";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "sa\u0013Xu{:8A9+s%9On{+wa#\u0002y\")mJK p";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = InventoryUtils$1.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                InventoryUtils$1.a[n] = clazz = Class.forName(b[n]);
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
        Field field = InventoryUtils$1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = InventoryUtils$1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = InventoryUtils$1.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = InventoryUtils$1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InventoryUtils$1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InventoryUtils$1.a(clazz3, string2, clazz2)) != null) {
                    InventoryUtils$1.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InventoryUtils$1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InventoryUtils$1.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InventoryUtils$1.b(399445890006501L, 0L);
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
        Method method = InventoryUtils$1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = InventoryUtils$1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = InventoryUtils$1.a(l, l2);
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
                clazz3 = InventoryUtils$1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InventoryUtils$1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InventoryUtils$1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        InventoryUtils$1.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InventoryUtils$1.b(399445890006501L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InventoryUtils$1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InventoryUtils$1.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InventoryUtils$1.b(399445890006501L, 0L);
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
            if (c == 'C' || c == 'Y' || c == 'n' || c == 'A') {
                field = InventoryUtils$1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = InventoryUtils$1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = InventoryUtils$1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/InventoryUtils$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryUtils$1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

