/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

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

public final class ComboContent$AnchorSide
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ ComboContent$AnchorSide LEFT;
    private static final /* synthetic */ ComboContent$AnchorSide[] field606;
    public static final /* enum */ ComboContent$AnchorSide RIGHT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6399056419510026807L, -1525445696227765164L, MethodHandles.lookup().lookupClass()).a(44840840705802L);
        long l = a ^ 0x6D989BE3DEB8L;
        b = new Object[16];
        c = new String[16];
        ComboContent$AnchorSide.a();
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
        String string = "<N\u00ee$\u00fb\u00dfE\u00bf\b\u00e3\u00a3\u0097\u0006\u00c6\u00ac\u00a2\u00df";
        int n2 = "<N\u00ee$\u00fb\u00dfE\u00bf\b\u00e3\u00a3\u0097\u0006\u00c6\u00ac\u00a2\u00df".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ComboContent$AnchorSide.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LEFT = new ComboContent$AnchorSide();
                RIGHT = new ComboContent$AnchorSide();
                field606 = ComboContent$AnchorSide.field340();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ ComboContent$AnchorSide[] field340() {
        long l = a ^ 0x4619FDFC491FL;
        ComboContent$AnchorSide[] comboContent$AnchorSideArray = new ComboContent$AnchorSide[2];
        comboContent$AnchorSideArray[3 >> 2] = LEFT;
        comboContent$AnchorSideArray[3 & 5] = RIGHT;
        return comboContent$AnchorSideArray;
    }

    public static ComboContent$AnchorSide[] values() {
        long l = a ^ 0x360E26447FD6L;
        return (ComboContent$AnchorSide[])field606.clone();
    }

    private ComboContent$AnchorSide() {
        int n2 = n;
        ComboContent$AnchorSide comboContent$AnchorSide = this;
    }

    public static ComboContent$AnchorSide valueOf(String string) {
        long l = a ^ 0xC7E3625806BL;
        return (ComboContent$AnchorSide)((Object)ComboContent$AnchorSide.a("z", ComboContent$AnchorSide.class, (Object)string, (long)-7037986563034910574L, (long)l));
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
            case 0 -> 40;
            case 1 -> 38;
            case 2 -> 37;
            case 3 -> 62;
            case 4 -> 45;
            case 5 -> 60;
            case 6 -> 57;
            case 7 -> 48;
            case 8 -> 30;
            case 9 -> 49;
            case 10 -> 8;
            case 11 -> 46;
            case 12 -> 59;
            case 13 -> 4;
            case 14 -> 39;
            case 15 -> 52;
            case 16 -> 2;
            case 17 -> 29;
            case 18 -> 33;
            case 19 -> 55;
            case 20 -> 32;
            case 21 -> 14;
            case 22 -> 12;
            case 23 -> 9;
            case 24 -> 24;
            case 25 -> 26;
            case 26 -> 31;
            case 27 -> 58;
            case 28 -> 7;
            case 29 -> 22;
            case 30 -> 61;
            case 31 -> 51;
            case 32 -> 47;
            case 33 -> 43;
            case 34 -> 19;
            case 35 -> 3;
            case 36 -> 21;
            case 37 -> 17;
            case 38 -> 63;
            case 39 -> 0;
            case 40 -> 41;
            case 41 -> 15;
            case 42 -> 25;
            case 43 -> 18;
            case 44 -> 5;
            case 45 -> 20;
            case 46 -> 54;
            case 47 -> 6;
            case 48 -> 36;
            case 49 -> 34;
            case 50 -> 27;
            case 51 -> 42;
            case 52 -> 56;
            case 53 -> 16;
            case 54 -> 10;
            case 55 -> 53;
            case 56 -> 11;
            case 57 -> 35;
            case 58 -> 44;
            case 59 -> 23;
            case 60 -> 50;
            case 61 -> 13;
            case 62 -> 28;
            default -> 1;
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
        ComboContent$AnchorSide.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "`\r!oe\b|\u0017#3\u007f\u001cl\u0014h\"{\u0014j\u00112ov\rfQ3(9\nf\u0011\".`Sl\u0010(5r\u0013{Q\u0005.z\u001f`<)/c\u0018a\u000bb\u0000y\u001eg\u00104\u0012~\u0019j";
        objectArray[1] = "\u0005\u00007\u001e_*,9+\u0004]v6-;\u0007\u0016g2%=\u0002L*?<1BMmp;1\u0002\\k)b;\u0003Vp;\",B{k3.7/Wj*)6\u0018\u001cE0/0\u0003JW7(=W";
        objectArray[2] = "\u000bmm\u0012cO\u0000b|]\bM\u0014a";
        objectArray[3] = "mc<E\u0013;fl-\n~;fq9";
        objectArray[4] = "c\u0007\n2O\u0001h\b\u001b}2\u0019{\u000f\u00124";
        objectArray[5] = "~.sS)vb4q\u000f3br7:\u001e7jt2`S2na0:\u03f5";
        objectArray[6] = "m\u001cIsv,D%Uitp^1Ej?aZ9Coe,W O/dk\u0018'OoumA~En\u007fvS>R/Rm[2IB~lB5Hu5CX3NncQ_4C:";
        objectArray[7] = "l\u001e2M\n1p\u00040\u0011\u0010%`\u0007{\u0000\u00176fB0\u0015\u001d*wB&\u0016\u001a7`\u001e<\u0001\u001djP\u00197\u0010\u001b6j\u000e0\u0011:%p\t";
        objectArray[8] = "\u001f3Y0!k\u0014<H\u007f@e\u001f7L%";
        objectArray[9] = "@;,\u001f\bs\u001drkp0NcC\fp\u00067Pl2\f[~\u0017";
        objectArray[10] = "\u0001l~D^5\\%9+\u0577IQ/y[P4\u0013/lP";
        objectArray[11] = ".1u$\u0005\u0002(g7&i\u0018\u0015m62\u001b\u000e-:;:\u000f`.jr8\u0007Xygz,i";
        objectArray[12] = "v\fWw[dw\u001a\bo*|&\u000eOkmlOP[yMot\u0003C7\u0011\u0002tVJtD:#[B`*;)\u000fCwL:?P[\u0006";
        objectArray[13] = "p/AZ\u0007J-f\u00065!{RK=Y]JsuA\u0004\u0014\r";
        objectArray[14] = "%2Z!dox{\u001dN\u0374\u0013uq]>jn7qH5\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "@^3;bV\u0013\u0002a5\\@}\\l*.\u0002E\u000ba\":lF[( 2T\u0011V 4\\";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ComboContent$AnchorSide.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ComboContent$AnchorSide.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ComboContent$AnchorSide.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ComboContent$AnchorSide.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ComboContent$AnchorSide.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ComboContent$AnchorSide.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ComboContent$AnchorSide.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ComboContent$AnchorSide.a(clazz3, string2, clazz2)) != null) {
                    ComboContent$AnchorSide.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ComboContent$AnchorSide.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ComboContent$AnchorSide.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ComboContent$AnchorSide.b(630331218682299L, 0L);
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
        Method method = ComboContent$AnchorSide.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ComboContent$AnchorSide.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ComboContent$AnchorSide.a(l, l2);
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
                clazz3 = ComboContent$AnchorSide.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ComboContent$AnchorSide.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ComboContent$AnchorSide.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ComboContent$AnchorSide.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ComboContent$AnchorSide.b(630331218682299L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ComboContent$AnchorSide.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ComboContent$AnchorSide.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ComboContent$AnchorSide.b(630331218682299L, 0L);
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
            if (c == 'I' || c == 'f' || c == '\u00eb' || c == '\u00fb') {
                field = ComboContent$AnchorSide.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ComboContent$AnchorSide.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ComboContent$AnchorSide.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ComboContent$AnchorSide.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

