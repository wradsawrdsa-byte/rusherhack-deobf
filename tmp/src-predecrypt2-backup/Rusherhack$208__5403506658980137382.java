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

public final class Rusherhack$208
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$208 NORMAL;
    public static final /* enum */ Rusherhack$208 REPEL;
    public static final /* enum */ Rusherhack$208 BUBBLE;
    public static final /* enum */ Rusherhack$208 GRAB;
    private static final /* synthetic */ Rusherhack$208[] field377;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$208 valueOf(String string) {
        long l = a ^ 0x130DC0DDB917L;
        return (Rusherhack$208)((Object)Rusherhack$208.a("\u00e9", Rusherhack$208.class, (Object)string, (long)8677250306887027176L, (long)l));
    }

    private static /* synthetic */ Rusherhack$208[] string74() {
        long l = a ^ 0x196217A15F19L;
        Rusherhack$208[] enum_5DBBDEArray = new Rusherhack$208[4];
        enum_5DBBDEArray[3 & 4] = NORMAL;
        enum_5DBBDEArray[4 ^ 5] = REPEL;
        enum_5DBBDEArray[2] = GRAB;
        enum_5DBBDEArray[3] = BUBBLE;
        return enum_5DBBDEArray;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$208[] values() {
        long l = a ^ 0x4C5365578568L;
        return (Rusherhack$208[])field377.clone();
    }

    private Rusherhack$208() {
        int n2 = n;
        Rusherhack$208 enum_5DBBDE = this;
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
            case 0 -> 19;
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 26;
            case 4 -> 54;
            case 5 -> 38;
            case 6 -> 50;
            case 7 -> 7;
            case 8 -> 23;
            case 9 -> 1;
            case 10 -> 30;
            case 11 -> 35;
            case 12 -> 11;
            case 13 -> 17;
            case 14 -> 29;
            case 15 -> 33;
            case 16 -> 41;
            case 17 -> 45;
            case 18 -> 21;
            case 19 -> 61;
            case 20 -> 20;
            case 21 -> 32;
            case 22 -> 15;
            case 23 -> 2;
            case 24 -> 22;
            case 25 -> 18;
            case 26 -> 5;
            case 27 -> 10;
            case 28 -> 43;
            case 29 -> 52;
            case 30 -> 58;
            case 31 -> 51;
            case 32 -> 46;
            case 33 -> 16;
            case 34 -> 0;
            case 35 -> 37;
            case 36 -> 42;
            case 37 -> 13;
            case 38 -> 12;
            case 39 -> 39;
            case 40 -> 47;
            case 41 -> 48;
            case 42 -> 59;
            case 43 -> 40;
            case 44 -> 14;
            case 45 -> 36;
            case 46 -> 57;
            case 47 -> 44;
            case 48 -> 62;
            case 49 -> 55;
            case 50 -> 9;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 56;
            case 54 -> 24;
            case 55 -> 25;
            case 56 -> 63;
            case 57 -> 4;
            case 58 -> 3;
            case 59 -> 60;
            case 60 -> 53;
            case 61 -> 49;
            case 62 -> 6;
            default -> 8;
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
        Rusherhack$208.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "gP\u001elS'{J\u001c0I3kIW!M;mL\rl@\"a\f\f+\u000f%aL\u001d-V|_K\u0017&N%^K\u001c5i3fF\u0015'S\u0010iQ\u001c";
        objectArray[1] = "\u0010,dXk]\u001b#u\u0017\u0016E\b$|^";
        objectArray[2] = "\u0010@I/8K\fZKs\"_\u001cY\u0000b%L\u001a\u001c[u#R\f\u001cxd8M\u0016]@";
        objectArray[3] = "On\u0003s~9St\u0001/d-CwJ>`%Er\u0010se!PpJ\u047c";
        objectArray[4] = "K2\u0011*Jyb\u000b\r0H%x\u001f\u001d3\u00034|\u0017\u001b6Yyy\u0013\u000e4\u0003\u0476+";
        objectArray[5] = "\u001el;VC\r7U'LAQ-A7O\n@)I1JP\r,M$H\n\u0402~";
        objectArray[6] = "B*\u0012)\u00108I%\u0003f{:]&";
        objectArray[7] = "bG\u0018_F\niH\t\u0010+\niU\u001d";
        objectArray[8] = "$m\u0015DC\f/b\u0004\u000b\"\u0002$i\u0000Q";
        objectArray[9] = "vo\u001b)\u000e\u00113#E8r\u03c4LnH}\u0011\u0013!<I)\u001e";
        objectArray[10] = "\\w\n?\u0018\u0003\u0019;T.d.;\u0000/\u0014)d\\w\n?\u0018\u0003\u0019;T.";
        objectArray[11] = "F\u0000l\u00140\\\u0011\t4BB\u001e\u0013\nw\u001f\u0005\u000ezS1L9\u0018\u0010\u0011wB?`C^6Ix^\u0010Qd\u001dB\\\u0014\bl\u0000~\u000b\u001dP:r";
        objectArray[12] = "@TD\u0000\u001e6\u0005\u0018\u001a\u0011b\u001e  aoXl\u0015\u0006W\b\u001d K\u0017";
        objectArray[13] = "\f!T\u0010\u0005{Im\n\u0001yF{Dv;y&\u000bsT\u0003\u001ecG-E";
        objectArray[14] = "_vs?\u001ca\u0004j(M\u0000\r\u00009vv\u00163S6$\",4\t5qw\u0012g\u0006g%M";
        objectArray[15] = "f\u0017AZB\u001a$JE\u0001(Q_J\f_\u0013Ga\u0019\u0003\rG}fC\u0000X\u0012C5LR\f(";
        objectArray[16] = "o/-\\iC*csM\u0015\u02c8U.~\bvA8|\u007f\\y$";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u001f\u001awF|\tZV)W\u0000(b}]`Dn\u001f\u001awF|\tZV)W";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$208.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$208.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$208.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$208.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$208.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$208.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$208.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$208.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$208.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$208.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$208.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$208.b(588939357505926L, 0L);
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
        Method method = Rusherhack$208.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$208.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$208.a(l, l2);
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
                clazz3 = Rusherhack$208.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$208.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$208.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$208.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$208.b(588939357505926L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$208.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$208.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$208.b(588939357505926L, 0L);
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
            if (c == '\u00ca' || c == '\u00c6' || c == '\u00dc' || c == 'I') {
                field = Rusherhack$208.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$208.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$208.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$208" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$208.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

