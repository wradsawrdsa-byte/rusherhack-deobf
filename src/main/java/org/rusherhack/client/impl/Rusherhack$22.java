/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_161;
import net.minecraft.class_1860;
import net.minecraft.class_3955;
import net.minecraft.class_5321;
import net.minecraft.class_8779;
import net.minecraft.class_8786;
import net.minecraft.class_8790;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$22
implements class_8790 {
    public final /* synthetic */ ExtraCraft field356;
    private static final long a = RusherhackImpl47.a(-6255484092500207661L, -5326489717776920502L, MethodHandles.lookup().lookupClass()).a(11528269511132L);
    private static final Object[] b = new Object[19];
    private static final String[] c = new String[19];

    public Rusherhack$22(ExtraCraft object) {
        Rusherhack$22 c_213A9A = object2;
        Object object2 = object;
        object = c_213A9A;
        ((Rusherhack$22)object).field356 = object2;
        object();
    }

    @Override
    public void method_53819(class_5321<class_1860<?>> class_53212, class_1860<?> object, @Nullable class_8779 class_87792) {
        block4: {
            long l = a ^ 0x56F87A47BE50L;
            int n = RusherhackImpl33.field192();
            Rusherhack$22 c_213A9A = class_87862;
            class_8786<Object> class_87862 = object;
            object = c_213A9A;
            try {
                class_8786<Object> class_87863;
                try {
                    class_87863 = class_87862;
                    if (n != 0 || !(class_87863 instanceof class_3955)) break block4;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$22.a(class_1512);
                }
                class_3955 unused0 = (class_3955)((Object)class_87862);
                class_87863 = ((Rusherhack$22)object).field356.string30.put(class_53212.method_29177().method_12832(), new class_8786<Object>(class_53212, class_87862));
            }
            catch (class_151 class_1513) {
                throw Rusherhack$22.a(class_1513);
            }
        }
    }

    @Override
    public class_161.class_162 method_53818() {
        long l = a ^ 0x6C8198FD57BL;
        return class_161.class_162.method_707();
    }

    @Override
    public void method_62738() {
    }

    static {
        Rusherhack$22.a();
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
            case 0 -> 46;
            case 1 -> 14;
            case 2 -> 19;
            case 3 -> 4;
            case 4 -> 37;
            case 5 -> 16;
            case 6 -> 61;
            case 7 -> 56;
            case 8 -> 11;
            case 9 -> 55;
            case 10 -> 27;
            case 11 -> 38;
            case 12 -> 2;
            case 13 -> 5;
            case 14 -> 39;
            case 15 -> 17;
            case 16 -> 40;
            case 17 -> 21;
            case 18 -> 54;
            case 19 -> 47;
            case 20 -> 6;
            case 21 -> 25;
            case 22 -> 49;
            case 23 -> 50;
            case 24 -> 52;
            case 25 -> 22;
            case 26 -> 18;
            case 27 -> 12;
            case 28 -> 1;
            case 29 -> 60;
            case 30 -> 41;
            case 31 -> 62;
            case 32 -> 13;
            case 33 -> 53;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 32;
            case 37 -> 63;
            case 38 -> 28;
            case 39 -> 33;
            case 40 -> 3;
            case 41 -> 15;
            case 42 -> 51;
            case 43 -> 42;
            case 44 -> 7;
            case 45 -> 45;
            case 46 -> 8;
            case 47 -> 30;
            case 48 -> 0;
            case 49 -> 57;
            case 50 -> 9;
            case 51 -> 58;
            case 52 -> 36;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 35;
            case 56 -> 31;
            case 57 -> 23;
            case 58 -> 59;
            case 59 -> 26;
            case 60 -> 34;
            case 61 -> 24;
            case 62 -> 29;
            default -> 20;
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
        Rusherhack$22.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001bJ\u001f<)M\u0007P\u001d`3Y\u0017SVq7Q\u0011V\f<2U\u0004TV\u01cc";
        objectArray[1] = "##q\u0015//##fI# 9hfW#5>\u00194\u000es";
        objectArray[2] = "C9VzP<_#T&J(O \u001f7N I%EzK$\\'\u001f\u0561";
        objectArray[3] = "\"sW9II>iUeS].j\u001etWU(oD9RQ=m\u001e\u036b";
        objectArray[4] = Integer.TYPE;
        Rusherhack$22.c[4] = "java/lang/Integer";
        objectArray[5] = "(\u0015<|ZV6\u001d&3<B1\u001c\u0007|\u0004";
        objectArray[6] = "3my|\u0012-3mn \u001e\")&n>\u001e7.W?kIt";
        objectArray[7] = "\u0015Qe)h\f\u001e^tf\u0015\u0014\rY}/";
        objectArray[8] = "o5\u0003\u0001\u0018\u001bo5\u0014]\u0014\u0014u~\u0014C\u0014\u0001r\u000fB\u001cGC";
        objectArray[9] = "$}\u0015J&i/r\u0004\u0005Gg$y\u0000_";
        objectArray[10] = "L~\u0005\u0016h\nL~\u0012Jd\u0005V5\u0012Td\u0010QD@\u000e4GAw\u0010Kv<\u0013-C";
        objectArray[11] = "'1bS:ipalQ[\u018e\u001d09M$0ve7Q>";
        objectArray[12] = "?p4i\r\u0003/vo\u0012\u0014=/bkm\u001b\u0000&k`\u0012\rO:oh/\u0004F1\u0010";
        objectArray[13] = "_@`26.OF;I\u03d5\u0010\u0005\u001ad-'wRJj/";
        objectArray[14] = "1\u001d\b\u00171CjL\n\fI\u0016`\r\u0013\u0001%$4KC]ss1\u000eN\u0000x\b1\u001b\u0011ZI";
        objectArray[15] = "Z\u001d|l5#\u000eL-wG\u0194`Gwk|;\u001f\u001dr|yD";
        objectArray[16] = "F~bIyF\u001fl/\u0018\u001fO\u0016{3Ds}A6j\u001c *Gk(Rg\u001a\u001c:*I\u001f";
        objectArray[17] = "jbX\u000fL!kwM\u000b&:8z\\\u0014J\bj>\u0003s\u0019;1zV\r\u0018.$~<";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u001b<\u000ft_\u0014N2\u0013na\u0007]%u5\u000f\u0005\u001e;\u001f;\u0000\u001cZYKe\u001bAB3Ej\u0002\u0005 g\u001bq_\u001dJi\u0014h\u001b\u007f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$22.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$22.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$22.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$22.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$22.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$22.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$22.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$22.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$22.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$22.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$22.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$22.b(653806449477387L, 0L);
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
        Method method = Rusherhack$22.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$22.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$22.a(l, l2);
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
                clazz3 = Rusherhack$22.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$22.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$22.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$22.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$22.b(653806449477387L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$22.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$22.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$22.b(653806449477387L, 0L);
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
            if (c == '\u00cd' || c == 'z' || c == '\u00e5' || c == 'G') {
                field = Rusherhack$22.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$22.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$22.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$22.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

