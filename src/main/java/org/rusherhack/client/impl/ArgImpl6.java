/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Font;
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
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl5;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl6
implements IArg<Font> {
    private static final long a = RusherhackImpl47.a(3079487462596128318L, -3994914220860881466L, MethodHandles.lookup().lookupClass()).a(232660685487773L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = a ^ 0x23BDBD2D35EBL;
        ArgImpl6 c_8145E5 = iterator;
        Iterator<NamedImpl> iterator = object2;
        object2 = c_8145E5;
        object = new ArrayList();
        iterator = RenderImpl5.field205().iterator();
        boolean bl = ArgImpl4.string18();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                NamedImpl c_89BE2A = iterator.next();
                try {
                    bl2 = c_89BE2A.getName().toLowerCase().contains(string.toLowerCase());
                    if (!bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ArgImpl6.a(class_1512);
                }
                bl2 = object.add(c_89BE2A.getName());
            }
            if (bl) break;
        }
        return object;
    }

    public Font field92(CommandProcessingSink object, String object2) {
        Object object3;
        block5: {
            block6: {
                long l = a ^ 0x6DA58F18B70CL;
                boolean bl = ArgImpl4.string18();
                ArgImpl6 c_8145E5 = object4;
                Object object4 = object2;
                object2 = c_8145E5;
                object3 = object = RenderImpl5.method8((String)object4);
                try {
                    try {
                        if (bl) break block5;
                        if (object3 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ArgImpl6.a(class_1512);
                    }
                    Object[] objectArray = new Object[4 ^ 5];
                    objectArray[2 & 5] = object4;
                    throw new ArgumentException((String)((Object)ArgImpl6.a("\u00a4", RusherhackImpl31.p(c), (Object)objectArray, (long)9009545736532695072L, (long)l)));
                }
                catch (class_151 class_1513) {
                    throw ArgImpl6.a(class_1513);
                }
            }
            object3 = object;
        }
        return ((NamedImpl)object3).field95();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[31];
        e = new String[31];
        ArgImpl6.b();
        long l = a ^ 0xCAFBCFEDEA0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d8\u00f3g\u00a3\u0092D\u0082\u0004\u00c9\u0000\u001d\u00d40\u00d4\u0005\u00a0\u0001S`\u00dc.\u0087r9".getBytes("ISO-8859-1"));
                c = ArgImpl6.a(byArray3).intern();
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
            case 0 -> 55;
            case 1 -> 44;
            case 2 -> 31;
            case 3 -> 16;
            case 4 -> 56;
            case 5 -> 47;
            case 6 -> 1;
            case 7 -> 51;
            case 8 -> 15;
            case 9 -> 54;
            case 10 -> 37;
            case 11 -> 41;
            case 12 -> 40;
            case 13 -> 35;
            case 14 -> 34;
            case 15 -> 49;
            case 16 -> 61;
            case 17 -> 27;
            case 18 -> 24;
            case 19 -> 36;
            case 20 -> 3;
            case 21 -> 9;
            case 22 -> 21;
            case 23 -> 46;
            case 24 -> 0;
            case 25 -> 48;
            case 26 -> 43;
            case 27 -> 52;
            case 28 -> 25;
            case 29 -> 22;
            case 30 -> 19;
            case 31 -> 50;
            case 32 -> 18;
            case 33 -> 60;
            case 34 -> 30;
            case 35 -> 59;
            case 36 -> 57;
            case 37 -> 38;
            case 38 -> 12;
            case 39 -> 32;
            case 40 -> 6;
            case 41 -> 62;
            case 42 -> 8;
            case 43 -> 39;
            case 44 -> 4;
            case 45 -> 20;
            case 46 -> 13;
            case 47 -> 10;
            case 48 -> 33;
            case 49 -> 42;
            case 50 -> 58;
            case 51 -> 28;
            case 52 -> 5;
            case 53 -> 2;
            case 54 -> 17;
            case 55 -> 14;
            case 56 -> 23;
            case 57 -> 63;
            case 58 -> 53;
            case 59 -> 45;
            case 60 -> 7;
            case 61 -> 26;
            case 62 -> 11;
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
        ArgImpl6.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "Z^\u0012)\u0011`FD\u0010u\u000btVG[d\u000f|PB\u0001)\nxE@[u\u0006{QI\u0007)\u0170";
        objectArray[1] = "#\"<V\u0000\n(--\u0019}\u0012;*$P";
        objectArray[2] = ")As\u0013Gf7Ii\\%z0T";
        objectArray[3] = "YSr7\u0002]R\\cxcSYWg\"";
        objectArray[4] = Boolean.TYPE;
        ArgImpl6.e[4] = "java/lang/Boolean";
        objectArray[5] = "\u0018\u0017XSx^\u0004\rZ\u000fbJ\u0014\u000e\u0011\u001efB\u0012\u000bKScF\u0007\t\u0011\u000foE\u0013\u0000MS\u01a6";
        objectArray[6] = "\u0015\u001e\u0004j\tO\u001e\u0011\u0015%nW\u001a\r\u0013iKF";
        objectArray[7] = ">\u007f\u000fysZ w\u00156\u0014[1l\u0018l2]";
        objectArray[8] = "!w\u0013j\u0014$*x\u0002%y *d6nK=.x\u0006n";
        objectArray[9] = "3j\u0001S*W/p\u0003\u000f0C?sH\u001e4K9v\u0012S1O,tH\u0165";
        objectArray[10] = "\u0001\u001e\u007f\u0002x0\u0001\u001eh^t?\u001bUh@t*\u001c$:\u0019$";
        objectArray[11] = "nJ\u0000=n\u0013rP\u0002at\u0007bSIpp\u000fdV\u0013=u\u000bqTI\u04b7";
        objectArray[12] = "s?of\\mo%m:Fy\u007f&&+Bqy#|fGul!&\u03c0";
        objectArray[13] = "-L@h\u0019\u00190Y\u0018OX\u00163";
        objectArray[14] = "8dz`\u001c<MDqo\rs,Jzd\t)X";
        objectArray[15] = "r\u0015C+y'n\u000fAwc3~\f\nfd xIGjf?|\t@+{ r\u0004Avx;s\u0000\nFd?p\u0006Ja[ r\u0004Avx;s\u0000wle9";
        objectArray[16] = "]>R\u000b0s\u0019$\u0005y&l\u0018\u0012\\\u001c$\u0001\u001bh\f@vk\u00149Ey";
        objectArray[17] = "`\u00068U\u0014`i\u0016=\u0013f'P\u0017:P_`:\u0018k\u0019f lQ?V\f/=\u0018\u0006";
        objectArray[18] = "tfm\u0002`+!}!\u0001\fy!p\\\u0002c/)r:\bvlq\u001cfGw.}y<Cu+M";
        objectArray[19] = ")\u001d\u0012D6v)\u001e\u0016FV\u01f1\u0012P\u0003D0q}W\u0012\u001d.\u0013";
        objectArray[20] = "\u0004\u001a\u0013\u0016]j\u0004\u0004\u0002G`~T\b\u0003{Zw\u0006\u001c\u0011\u001dPbED\u007f";
        objectArray[21] = "L\u0002`x^|CS)A\u001dqwY&,\u001b]ZE4A\u001e*\n\u0007f+\u0011{C>";
        objectArray[22] = "dcj{\u0000{cr3ebu$r-t\u001es\"\u001fj\u007f\u000eyemja\u001f(X";
        objectArray[23] = "\u0002\u007f\u001d?k^\u0002|\u0019=\u000b\u013b9qL;2\u0004S~\u001dr\u000b\u0002Si\u0002{yFI>p";
        objectArray[24] = "uW;.g#/[>i\u0000\u0166KT8pp&uW0xe]4\u0001c(?7;P*\u00111a)G7wq2/FZ";
        objectArray[25] = "<:[9T\r3k\u0012\u0000\u0000\u0000%z\u000ba\r\u001cC8Za\u0001Z-w]r\u000bgyy\u0019>[\u0002#}\u001b;k";
        objectArray[26] = "lz[EhBldJ\u0014UP8cqE%LQ\"HSk\u00004xLQn0";
        objectArray[27] = "c\u0017\u0014\u000blD9\u001b\u0011L\u000bS]B\u0018T7\\8\u0012\b\u000b6:b\u0010\u0015\bm_2\u0000J\t\u000b";
        objectArray[28] = "Q&\u000e%_U\u0015<YW\u0117'Yp\u000b-KA\u0019#\r,&";
        objectArray[29] = "&jZ\b\u0003{);\u00131Rv#3\nM<neoZ\u000eVa4&cX\u0002*&3X\b\u0005u)V\u001c\r\u0005(f<\u0013\\L\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "}GSK>?(\u0011\f\u0001Y\u0167MGIAgs(\u001dMCbC";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl6.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl6.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ArgImpl6.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl6.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl6.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl6.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl6.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl6.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl6.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl6.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl6.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl6.f(248852879466952L, 0L);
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
        Method method = ArgImpl6.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl6.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl6.e(l, l2);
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
                clazz3 = ArgImpl6.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl6.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl6.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl6.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl6.f(248852879466952L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl6.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl6.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl6.f(248852879466952L, 0L);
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
            if (c == '\u00fe' || c == 'i' || c == 'D' || c == '\u00c4') {
                field = ArgImpl6.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl6.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArgImpl6.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl6.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

