/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorArg
implements IArg<Color> {
    private static final long a = RusherhackImpl47.a(562827247882182231L, -2689522930636966733L, MethodHandles.lookup().lookupClass()).a(261692870034435L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public Color parse(CommandProcessingSink object, String object2) {
        Object object3;
        block4: {
            block5: {
                long l = a ^ 0x3AEF6C783AA1L;
                int n = StringCapturerArg.field611();
                ColorArg colorArg = object4;
                Object object4 = object2;
                object2 = colorArg;
                object3 = object = ColorUtils.parseColor((String)object4);
                try {
                    try {
                        if (n == 0) break block4;
                        if (object3 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorArg.a(class_1512);
                    }
                    throw new ArgumentException(c + (String)object4);
                }
                catch (class_151 class_1513) {
                    throw ColorArg.a(class_1513);
                }
            }
            object3 = object;
        }
        return object3;
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String stringArray) {
        long l = a ^ 0x49CA551213B2L;
        ColorArg colorArg = iterator;
        Iterator<String[]> iterator = object2;
        object2 = colorArg;
        object = new ArrayList();
        Iterator<String[]> iterator2 = iterator = ColorUtils.COLOR_MAP.keySet().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            stringArray = iterator.next();
            iterator2 = iterator;
            object.add(stringArray[2 & 5]);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[24];
        e = new String[24];
        ColorArg.b();
        long l = a ^ 0x63991D6741BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00f8h^\u00cb-&\u0082\u008a\u00af\u008c\u0088\u00c6\u00ea\u00adle".getBytes("ISO-8859-1"));
                c = ColorArg.a(byArray3).intern();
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 5;
            case 2 -> 40;
            case 3 -> 59;
            case 4 -> 52;
            case 5 -> 32;
            case 6 -> 12;
            case 7 -> 27;
            case 8 -> 7;
            case 9 -> 30;
            case 10 -> 2;
            case 11 -> 63;
            case 12 -> 60;
            case 13 -> 53;
            case 14 -> 35;
            case 15 -> 26;
            case 16 -> 31;
            case 17 -> 54;
            case 18 -> 29;
            case 19 -> 33;
            case 20 -> 0;
            case 21 -> 10;
            case 22 -> 36;
            case 23 -> 8;
            case 24 -> 6;
            case 25 -> 21;
            case 26 -> 28;
            case 27 -> 61;
            case 28 -> 57;
            case 29 -> 46;
            case 30 -> 16;
            case 31 -> 11;
            case 32 -> 23;
            case 33 -> 43;
            case 34 -> 56;
            case 35 -> 15;
            case 36 -> 45;
            case 37 -> 24;
            case 38 -> 55;
            case 39 -> 14;
            case 40 -> 3;
            case 41 -> 58;
            case 42 -> 47;
            case 43 -> 42;
            case 44 -> 9;
            case 45 -> 38;
            case 46 -> 39;
            case 47 -> 41;
            case 48 -> 19;
            case 49 -> 44;
            case 50 -> 51;
            case 51 -> 4;
            case 52 -> 37;
            case 53 -> 25;
            case 54 -> 18;
            case 55 -> 13;
            case 56 -> 20;
            case 57 -> 34;
            case 58 -> 1;
            case 59 -> 17;
            case 60 -> 50;
            case 61 -> 62;
            case 62 -> 48;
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
        ColorArg.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "\"q\\\u0016zs>k^J`g.h\u0015[gt(-XWek,m_\u0016it*vV]frcsZJ{c?-RUxjc@TTgt\fq\\";
        objectArray[1] = ")a|\u0002\u0007H5{~^\u001d\\%x5O\u001aO#=xC\u0018P'}\u007f\u0002\u0005O)p~_\u0006T(t5o\u001aP+ruH%O)p~_\u0006T(tHE\u001bV";
        objectArray[2] = "`L#\u0000?xkC2OB`xD;\u0006";
        objectArray[3] = "Ut\u0004\u000e?\u0003Ha\\,~\u000ePg";
        objectArray[4] = "d;U&\u0017yx!Wz\rmh\"\u001ck\n~ngG|\f`xgqg\tcy\u001cFa\t\u007f";
        objectArray[5] = "\u0016Kq#20\u0016Kf\u007f>?\f\u0000fa>*\u000bq48n";
        objectArray[6] = "_`{8J,CzydP8Sy2uW+U<\u007fyU4Q|x8Y+WgqsV-\u001eb}dK<B<u{H5\u001eAhdQ7WQ}fL,BwnWJ>";
        objectArray[7] = Integer.TYPE;
        ColorArg.e[7] = "java/lang/Integer";
        objectArray[8] = "H'\u000e\n^UV/\u0014E8AQ.5\n\u0000";
        objectArray[9] = "\u0019kp){\u0018\u0007cjf\u0019\u0004\u0000~";
        objectArray[10] = "/S\u001d1zW$\\\f~\u001bY/W\b$";
        objectArray[11] = Boolean.TYPE;
        ColorArg.e[11] = "java/lang/Boolean";
        objectArray[12] = "gB+*j\u0007yJ1e\r\u0006hQ<?+\u0000";
        objectArray[13] = "F_\u0010\u0015w\u0001XW\nZ\n\u0011X";
        objectArray[14] = "*\u0014w1vB-\b~8\u0016Sy\u0012n5]Lt\u000foX/Tl\u0018nhq\u001azQ\u0015b{L/\u0015i!f\u0015/h";
        objectArray[15] = "z\u0012%Dj\u0013}\u000e,M\n1\u0007*\u0000w]?\t6G\u00134J{\u0013x\u0010:\u001e.";
        objectArray[16] = "d(M&LRo~\u0001IIn?<O6\u001e_f3Y, Uy>Ow\u0011\fv(UI";
        objectArray[17] = "y\u007f*+^R6bn72C+pUp\nFvw,%]\u0013}\u001ceq\r\u001a\u007fum>CWG";
        objectArray[18] = "~\u001aE\nN\u0000)\nJ\u001b>\u0012'\u0000h\u0017N\u000eNK\u0010E\u000eJ'C_\u000bCr";
        objectArray[19] = "'B\u00194$\\s\u0014\n7YAj\u0012\u001cg%Gl\u007fVo2Pf\r\u0001\u007f=A\u0016";
        objectArray[20] = "\r\u0012e\u001f\u001b)\u000e\u001c1Jfu^]\u000eI\u001a\u0016\u0002\u0011*\u001e\u001bjVG9\u001df";
        objectArray[21] = "\u000fw\u00030gC\u0004!O_s\u0016\u0015e\u0013_2G\u0013\"\u001d6f\u000e_#~ft\u0003\u001feN8:\u0015V\u001eD2l@\u0012b\u0007/5@o";
        objectArray[22] = "\u001eZ:}U\u0006\u001eZ*$h\u0525\"Wn\"\u0012\rB\u0018=>\u0012a";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "'J<2\tapZ3#yuz[+BF+{\u001a<;\u0013|.\u0011W";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorArg.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorArg.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ColorArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ColorArg.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorArg.c(clazz3, string2, clazz2)) != null) {
                    ColorArg.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorArg.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorArg.f(711958791651302L, 0L);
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
        Method method = ColorArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ColorArg.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorArg.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorArg.f(711958791651302L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorArg.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorArg.f(711958791651302L, 0L);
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
            if (c == 'm' || c == 'C' || c == 'V' || c == 'W') {
                field = ColorArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/ColorArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

