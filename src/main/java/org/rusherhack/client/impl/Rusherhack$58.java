/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$58
implements Transferable {
    public final /* synthetic */ BufferedImage e;
    private static final long a = RusherhackImpl47.a(-1174067028130080820L, 6000158616326949654L, MethodHandles.lookup().lookupClass()).a(278124944367544L);
    private static final Object[] b = new Object[10];
    private static final String[] c = new String[10];

    @Override
    public Object getTransferData(DataFlavor object) {
        long l = a ^ 0x1D678996D297L;
        Rusherhack$58 c_569B33 = object2;
        Object object2 = object;
        object = c_569B33;
        try {
            if (DataFlavor.imageFlavor.equals((DataFlavor)object2)) {
                return ((Rusherhack$58)object).e;
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$58.a(class_1512);
        }
        throw new UnsupportedFlavorException((DataFlavor)object2);
    }

    @Override
    public DataFlavor[] getTransferDataFlavors() {
        long l = a ^ 0x3FAFF725D0BL;
        DataFlavor[] dataFlavorArray = new DataFlavor[4 ^ 5];
        dataFlavorArray[3 ^ 3] = DataFlavor.imageFlavor;
        return dataFlavorArray;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$58(BufferedImage object) {
        Rusherhack$58 c_569B33 = object2;
        Object object2 = object;
        object = c_569B33;
        ((Rusherhack$58)object).e = object2;
        object();
    }

    @Override
    public boolean isDataFlavorSupported(DataFlavor object) {
        long l = a ^ 0x1B252FC9EC0BL;
        Rusherhack$58 c_569B33 = object2;
        Object object2 = object;
        object = c_569B33;
        return DataFlavor.imageFlavor.equals((DataFlavor)object2);
    }

    static {
        Rusherhack$58.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 23;
            case 1 -> 21;
            case 2 -> 27;
            case 3 -> 36;
            case 4 -> 18;
            case 5 -> 9;
            case 6 -> 58;
            case 7 -> 14;
            case 8 -> 49;
            case 9 -> 29;
            case 10 -> 41;
            case 11 -> 37;
            case 12 -> 20;
            case 13 -> 16;
            case 14 -> 6;
            case 15 -> 50;
            case 16 -> 24;
            case 17 -> 45;
            case 18 -> 59;
            case 19 -> 51;
            case 20 -> 19;
            case 21 -> 10;
            case 22 -> 63;
            case 23 -> 60;
            case 24 -> 13;
            case 25 -> 28;
            case 26 -> 43;
            case 27 -> 31;
            case 28 -> 22;
            case 29 -> 4;
            case 30 -> 62;
            case 31 -> 57;
            case 32 -> 12;
            case 33 -> 47;
            case 34 -> 7;
            case 35 -> 54;
            case 36 -> 1;
            case 37 -> 26;
            case 38 -> 52;
            case 39 -> 48;
            case 40 -> 2;
            case 41 -> 30;
            case 42 -> 3;
            case 43 -> 53;
            case 44 -> 5;
            case 45 -> 56;
            case 46 -> 15;
            case 47 -> 46;
            case 48 -> 33;
            case 49 -> 17;
            case 50 -> 44;
            case 51 -> 35;
            case 52 -> 11;
            case 53 -> 42;
            case 54 -> 34;
            case 55 -> 38;
            case 56 -> 39;
            case 57 -> 55;
            case 58 -> 61;
            case 59 -> 32;
            case 60 -> 0;
            case 61 -> 25;
            case 62 -> 8;
            default -> 40;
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
        Rusherhack$58.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "PLEl!.MY\u001din;[YAla<\\HA#K.NLuan9U_";
        objectArray[1] = "-e3\u001b$i1\u007f1G>}!|zV:u'y \u001b?q2{z\u041d";
        objectArray[2] = "\u0001\u0019wV\u00102\u001c\f/^S2\f\u001d/uK5\r\u001dsRZ\u001a\u0006\u0019fR";
        objectArray[3] = "]=K\"\u0002B]=\\~\u000eMGv\\`\u000eX@\u0007\u000e9^";
        objectArray[4] = Boolean.TYPE;
        Rusherhack$58.c[4] = "java/lang/Boolean";
        objectArray[5] = "v%\u0003#4o}*\u0012lUav!\u00166";
        objectArray[6] = "9\u0005w\u001d.D0\u0006fs*[9\u0010k=/W.\u0018|s\"D!\u0011c\t+G0";
        objectArray[7] = "T`>(qv\u0014**\u007f\u000fsmj|h2a\u0000=?k3\u001aWk9+tw\u0000(:*\u000f";
        objectArray[8] = ".\u0014IG\u0017zn^]\u0010i{\u0017\u001dHE\u0012*&E\u0000\u000b\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "YY4\u00173'PZ%y;$MJ!\u0002V4JR+\u001c,=ICEBkm\u000bLu\u001c4aY#";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$58.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$58.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$58.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$58.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$58.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$58.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$58.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$58.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$58.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$58.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$58.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$58.b(388458591015824L, 0L);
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
        Method method = Rusherhack$58.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$58.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$58.a(l, l2);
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
                clazz3 = Rusherhack$58.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$58.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$58.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$58.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$58.b(388458591015824L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$58.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$58.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$58.b(388458591015824L, 0L);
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
            if (c == '\u00cf' || c == '\u00c6' || c == '\u00f2' || c == 'T') {
                field = Rusherhack$58.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$58.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$58.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$58" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$58.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

