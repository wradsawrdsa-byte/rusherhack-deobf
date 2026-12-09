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
import net.minecraft.class_5498;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$222
/* [decompilation] original superclass was java.lang.Enum */ {
    public final class_5498 cameraType;
    public static final /* enum */ Rusherhack$222 FIRST_PERSON;
    private static final /* synthetic */ Rusherhack$222[] invoke95;
    public static final /* enum */ Rusherhack$222 THIRD_PERSON;
    public static final /* enum */ Rusherhack$222 DYNAMIC;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$222 valueOf(String string) {
        long l = a ^ 0x2A656DEF7AEAL;
        return (Rusherhack$222)((Object)Rusherhack$222.a("\u00f3", Rusherhack$222.class, (Object)string, (long)535996570110395713L, (long)l));
    }

    private static /* synthetic */ Rusherhack$222[] field408() {
        long l = a ^ 0x2689CBF0775FL;
        Rusherhack$222[] enum_7A6A94Array = new Rusherhack$222[3];
        enum_7A6A94Array[5 >> 3] = FIRST_PERSON;
        enum_7A6A94Array[3 >> 1] = THIRD_PERSON;
        enum_7A6A94Array[2] = DYNAMIC;
        return enum_7A6A94Array;
    }

    public static Rusherhack$222[] values() {
        long l = a ^ 0x5E156F55B54L;
        return (Rusherhack$222[])invoke95.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5666419154550963561L, -2625868553086461031L, MethodHandles.lookup().lookupClass()).a(197024575443618L);
        long l = a ^ 0x5AF14E7F012DL;
        b = new Object[20];
        c = new String[20];
        Rusherhack$222.a();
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
        String string = "%dz#\u00ff\u00daX\u00cd\u0010\u00ed\u00aa\u00fc\u00ea{\u00ff\u00b1\u0005x\u00b2\u0084\u00dbT\u0090\u00b2Y\u0010\u00ees\u00ce\u000f\u00e8\u00a1\u00daZZ\u00cd.V\u00beQ\u00f1\u00f5";
        int n2 = "%dz#\u00ff\u00daX\u00cd\u0010\u00ed\u00aa\u00fc\u00ea{\u00ff\u00b1\u0005x\u00b2\u0084\u00dbT\u0090\u00b2Y\u0010\u00ees\u00ce\u000f\u00e8\u00a1\u00daZZ\u00cd.V\u00beQ\u00f1\u00f5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$222.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                FIRST_PERSON = new Rusherhack$222(class_5498.field_26664);
                THIRD_PERSON = new Rusherhack$222(class_5498.field_26665);
                DYNAMIC = new Rusherhack$222(null);
                invoke95 = Rusherhack$222.field408();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$222(class_5498 enum_) {
        Rusherhack$222 enum_7A6A94 = enum_2;
        Enum enum_2 = enum_;
        enum_ = enum_7A6A94;
        enum_(string, n);
        ((Rusherhack$222)enum_).cameraType = enum_2;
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
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 23;
            case 2 -> 56;
            case 3 -> 58;
            case 4 -> 6;
            case 5 -> 13;
            case 6 -> 46;
            case 7 -> 41;
            case 8 -> 12;
            case 9 -> 38;
            case 10 -> 28;
            case 11 -> 47;
            case 12 -> 27;
            case 13 -> 21;
            case 14 -> 48;
            case 15 -> 14;
            case 16 -> 60;
            case 17 -> 39;
            case 18 -> 18;
            case 19 -> 53;
            case 20 -> 49;
            case 21 -> 5;
            case 22 -> 22;
            case 23 -> 31;
            case 24 -> 45;
            case 25 -> 36;
            case 26 -> 32;
            case 27 -> 17;
            case 28 -> 54;
            case 29 -> 35;
            case 30 -> 51;
            case 31 -> 1;
            case 32 -> 37;
            case 33 -> 55;
            case 34 -> 26;
            case 35 -> 25;
            case 36 -> 2;
            case 37 -> 9;
            case 38 -> 15;
            case 39 -> 50;
            case 40 -> 57;
            case 41 -> 10;
            case 42 -> 29;
            case 43 -> 4;
            case 44 -> 59;
            case 45 -> 42;
            case 46 -> 20;
            case 47 -> 0;
            case 48 -> 19;
            case 49 -> 44;
            case 50 -> 61;
            case 51 -> 63;
            case 52 -> 3;
            case 53 -> 43;
            case 54 -> 40;
            case 55 -> 16;
            case 56 -> 8;
            case 57 -> 7;
            case 58 -> 11;
            case 59 -> 62;
            case 60 -> 52;
            case 61 -> 34;
            case 62 -> 33;
            default -> 30;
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
        Rusherhack$222.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "L=5Q\u0005$P'7\r\u001f0@$|\u001c\u001b8F!&Q\u001e<S#|\u01f4";
        objectArray[1] = "{\u001b{l\u0017BR\"gv\u0015\u001eH6wu^\u000fL>qp\u0004BI:dr^\u01e7\u001b";
        objectArray[2] = "#\u000fR}0[(\u0000C2[Y<\u0003";
        objectArray[3] = "\u0012\u000e\u0011>U\u001f\u0019\u0001\u0000q8\u001f\u0019\u001c\u0014";
        objectArray[4] = "U\u00187:y[^\u0017&u\u0004CM\u0010/<";
        objectArray[5] = ")n\"uo\u0001\u0000W>om]\u001aC.l&L\u001eK(i|\u0001\u001bO=k&\u01a4I";
        objectArray[6] = "8\tg&y]8\tpzuR\"BpduG%3&<-\f";
        objectArray[7] = "WbF|*!KxD 05[{\u000f17&]>T&18K>w7*'Q\u007fO";
        objectArray[8] = "H5\u00197?)T/\u001bk%=D,Pz\".Bi\u0010v95A.\u001dx95H)Pm4,Bi0v95A.\u001dx95H)";
        objectArray[9] = "=f\u000e^\u001a\f6i\u001f\u0011{\u0002=b\u001bK";
        objectArray[10] = "WO>\u001a\u0017m\u0010G1'\u03c7\u0003WBa\u0017W8\u001b\u0007>\u0017'";
        objectArray[11] = "2d$>R\ful+\u0003.3H\u001d_B)b2d$>R\ful+";
        objectArray[12] = "\n\u0013o#u\u0000M\u001b`\u001e\u000b/lx\rI\u001d#lx\u0016XER\u0006\u001dl.+\u0015\u000e\u0012";
        objectArray[13] = "W\u001a!\u001a[(\u000e\u001a(Vfj\u0007\u001b;\u0007!znE/\t\u001f%\u001eA)\u0011X\u0014U\u0010}\u000b\u001e/\f@,[f-\u000b\u00186WZt\u000b\u0011zj";
        objectArray[14] = "\u001f/\u001ftO,^lIw58!/J.Tl\u001av\u001a\u007f\u0004\u0014\u001a{\u001etM/C+O$5";
        objectArray[15] = "5_~=0\u0004rWq\u0000\u046fj5R!0pQy\u0017~0";
        objectArray[16] = "~x\u000eB\t:;;\u0017\u00001*#n\u0011\u0017f~|=KG1x9xLCO=za\u000e";
        objectArray[17] = "^dcqF:\u001b'z3~*\u0003r|$)~\\!&u~x\u0019d!p\u0000=Z}c";
        objectArray[18] = "Wx\u007f8\bM\u0010pp\u0005dc*\u0012\rR`n1\u0013\u0006C8\u001f[v|5VXSy";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u0004}+m\t\u000e_o%-sB9*{k\u0012\u0016\u0002s+:Bn\u0002~/1\u000bU[.~as";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$222.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$222.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$222.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$222.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$222.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$222.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$222.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$222.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$222.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$222.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$222.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$222.b(663460003538294L, 0L);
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
        Method method = Rusherhack$222.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$222.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$222.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$222.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$222.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$222.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$222.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$222.b(663460003538294L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$222.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$222.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$222.b(663460003538294L, 0L);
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
            if (c == 'C' || c == '\u00fa' || c == '\u00e8' || c == '\u00f8') {
                field = Rusherhack$222.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$222.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$222.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$222" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$222.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

