/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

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

public final class IRenderer3D$1 {
    public static final /* synthetic */ int[] $SwitchMap$net$minecraft$core$Direction;
    private static final Object[] a;
    private static final String[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        long l = RusherhackImpl47.a(7571831656991332870L, 5696228880989454386L, MethodHandles.lookup().lookupClass()).a(118484677122451L) ^ 0x1E3709A1E223L;
        a = new Object[15];
        b = new String[15];
        IRenderer3D$1.a();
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
        long l2 = -8630340388154745032L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        long l3 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        $SwitchMap$net$minecraft$core$Direction = new int[((CallSite)IRenderer3D$1.a("\u00d6", (long)7842688725459956042L, (long)l)).length];
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7842428819683790953L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)(3 >> 1);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7842252221442910855L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7842232704578318731L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7841956179601946298L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7842373172810905142L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            IRenderer3D$1.a("l", (long)7841994581335603385L, (long)l)[IRenderer3D$1.a("\u00c0", (Object)IRenderer3D$1.a("l", (long)7842105690979655050L, (long)l), (long)7842644680977956828L, (long)l)] = (CallSite)((int)l3);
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
            case 0 -> 40;
            case 1 -> 46;
            case 2 -> 51;
            case 3 -> 16;
            case 4 -> 57;
            case 5 -> 33;
            case 6 -> 45;
            case 7 -> 26;
            case 8 -> 50;
            case 9 -> 15;
            case 10 -> 60;
            case 11 -> 38;
            case 12 -> 31;
            case 13 -> 0;
            case 14 -> 20;
            case 15 -> 32;
            case 16 -> 27;
            case 17 -> 28;
            case 18 -> 54;
            case 19 -> 48;
            case 20 -> 41;
            case 21 -> 8;
            case 22 -> 42;
            case 23 -> 17;
            case 24 -> 2;
            case 25 -> 24;
            case 26 -> 18;
            case 27 -> 4;
            case 28 -> 47;
            case 29 -> 62;
            case 30 -> 23;
            case 31 -> 9;
            case 32 -> 52;
            case 33 -> 7;
            case 34 -> 56;
            case 35 -> 13;
            case 36 -> 34;
            case 37 -> 53;
            case 38 -> 11;
            case 39 -> 36;
            case 40 -> 63;
            case 41 -> 39;
            case 42 -> 19;
            case 43 -> 12;
            case 44 -> 1;
            case 45 -> 14;
            case 46 -> 25;
            case 47 -> 49;
            case 48 -> 30;
            case 49 -> 44;
            case 50 -> 6;
            case 51 -> 35;
            case 52 -> 61;
            case 53 -> 43;
            case 54 -> 5;
            case 55 -> 59;
            case 56 -> 3;
            case 57 -> 22;
            case 58 -> 21;
            case 59 -> 10;
            case 60 -> 55;
            case 61 -> 37;
            case 62 -> 58;
            default -> 29;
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
        IRenderer3D$1.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "SKF(3,SKQt?#I\u0000Qj?6Nq\u00005ku";
        objectArray[1] = "a\u001e\u0004\u0016b_W;\u0004\u0016u\u0003[4\u001e]u\u001d[!\u0019,$B\u000fbQ";
        objectArray[2] = Integer.TYPE;
        IRenderer3D$1.b[2] = "java/lang/Integer";
        objectArray[3] = "(\u0003ovo54\u0019m*u!$\u001a&;q)\"\u001f|v|0._z=s$\"\u0003&\u0011O%)\u0015m*x2t5,i";
        objectArray[4] = "\".";
        objectArray[5] = ";1U5!\u001e0>Dz@\u0010;5@ ";
        objectArray[6] = " \u0000$8h\u001eq\u0010)\u0004q\b)\f/\u007f\u000fX}\u0001\"|a\u000e*\u001f~\u0004";
        objectArray[7] = "%pl\u0003\u0003&t`a?\u0003#$`lV\u0000Yq~0M_ .;c]d";
        objectArray[8] = "RMK/\u0004X\u0003]F\u0013\rFRXADZ\u001e\u0007\u0007\u0013\u0013\u000eVY\u0000Jl_FT";
        objectArray[9] = "mFB0M3<VO\fD-mSH[\u0013u8\u000b\u001f\fG=f\u000bCs\u0016-k";
        objectArray[10] = ":\u0006Bl\u0004Gk\u0016OP\rY:\u0013H\u0007Z\u0001oL\u001fP\u000eI1KC/_Y<";
        objectArray[11] = "gM)Fp<6]$zy\"gX#-.z2\u0007~zz2l\u0000(\u0005+\"a";
        objectArray[12] = "1\u0012{'(7f\u0013q2\u0010zP\nw*{6N\u001cnzv;wYs7v;`\u000f\u007f8lz`\u0012l;<\u001aj\u000f{=l7l\u0013\u0016ll*5\u001ay6i0w";
        objectArray[13] = "{4\u0004\"M,*$\t\u001eD2{!\u000eI\u0013j.~_\u001eG\"py\u0005a\u00162}";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "j>\u0019v/L;.\u0014J&Rj+\u0013\u001dq\n?tCJ%Bas\u00185tRl";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = IRenderer3D$1.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                IRenderer3D$1.a[n] = clazz = Class.forName(b[n]);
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
        Field field = IRenderer3D$1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IRenderer3D$1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IRenderer3D$1.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = IRenderer3D$1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRenderer3D$1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IRenderer3D$1.a(clazz3, string2, clazz2)) != null) {
                    IRenderer3D$1.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRenderer3D$1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRenderer3D$1.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRenderer3D$1.b(386023449776131L, 0L);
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
        Method method = IRenderer3D$1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IRenderer3D$1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IRenderer3D$1.a(l, l2);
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
                clazz3 = IRenderer3D$1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRenderer3D$1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRenderer3D$1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRenderer3D$1.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRenderer3D$1.b(386023449776131L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRenderer3D$1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRenderer3D$1.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRenderer3D$1.b(386023449776131L, 0L);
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
            if (c == '\u00ed' || c == 'Q' || c == 'l' || c == '\u00f6') {
                field = IRenderer3D$1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IRenderer3D$1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IRenderer3D$1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/IRenderer3D$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IRenderer3D$1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

