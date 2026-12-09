/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window;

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

public final class WindowHandlerBase$WindowSide
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ WindowHandlerBase$WindowSide BOTTOM;
    public static final /* enum */ WindowHandlerBase$WindowSide RIGHT;
    public static final /* enum */ WindowHandlerBase$WindowSide LEFT;
    public static final /* enum */ WindowHandlerBase$WindowSide TOP;
    private static final /* synthetic */ WindowHandlerBase$WindowSide[] field473;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static WindowHandlerBase$WindowSide[] values() {
        long l = a ^ 0x365F04F2F0F9L;
        return (WindowHandlerBase$WindowSide[])field473.clone();
    }

    private static /* synthetic */ WindowHandlerBase$WindowSide[] invoke131() {
        long l = a ^ 0x63BE854441D0L;
        WindowHandlerBase$WindowSide[] windowHandlerBase$WindowSideArray = new WindowHandlerBase$WindowSide[4];
        windowHandlerBase$WindowSideArray[2 & 5] = LEFT;
        windowHandlerBase$WindowSideArray[3 & 5] = TOP;
        windowHandlerBase$WindowSideArray[2] = RIGHT;
        windowHandlerBase$WindowSideArray[3] = BOTTOM;
        return windowHandlerBase$WindowSideArray;
    }

    public static WindowHandlerBase$WindowSide valueOf(String string) {
        long l = a ^ 0x386142100C7BL;
        return (WindowHandlerBase$WindowSide)((Object)WindowHandlerBase$WindowSide.a("\u00f0", WindowHandlerBase$WindowSide.class, (Object)string, (long)-4247715319335583294L, (long)l));
    }

    private WindowHandlerBase$WindowSide() {
        int n2 = n;
        WindowHandlerBase$WindowSide windowHandlerBase$WindowSide = this;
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
            case 0 -> 9;
            case 1 -> 28;
            case 2 -> 5;
            case 3 -> 55;
            case 4 -> 31;
            case 5 -> 22;
            case 6 -> 57;
            case 7 -> 18;
            case 8 -> 54;
            case 9 -> 39;
            case 10 -> 0;
            case 11 -> 34;
            case 12 -> 49;
            case 13 -> 44;
            case 14 -> 50;
            case 15 -> 16;
            case 16 -> 8;
            case 17 -> 26;
            case 18 -> 24;
            case 19 -> 29;
            case 20 -> 35;
            case 21 -> 23;
            case 22 -> 42;
            case 23 -> 52;
            case 24 -> 6;
            case 25 -> 15;
            case 26 -> 51;
            case 27 -> 10;
            case 28 -> 32;
            case 29 -> 40;
            case 30 -> 30;
            case 31 -> 62;
            case 32 -> 58;
            case 33 -> 43;
            case 34 -> 2;
            case 35 -> 46;
            case 36 -> 61;
            case 37 -> 45;
            case 38 -> 14;
            case 39 -> 37;
            case 40 -> 11;
            case 41 -> 13;
            case 42 -> 19;
            case 43 -> 41;
            case 44 -> 63;
            case 45 -> 59;
            case 46 -> 53;
            case 47 -> 48;
            case 48 -> 60;
            case 49 -> 1;
            case 50 -> 47;
            case 51 -> 38;
            case 52 -> 56;
            case 53 -> 7;
            case 54 -> 20;
            case 55 -> 33;
            case 56 -> 3;
            case 57 -> 36;
            case 58 -> 27;
            case 59 -> 21;
            case 60 -> 12;
            case 61 -> 17;
            case 62 -> 25;
            default -> 4;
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
        WindowHandlerBase$WindowSide.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "C%7s#EH*&<HG\\)";
        objectArray[1] = " \u000b4\nq\u0005+\u0004%E\u001c\u0005+\u00191";
        objectArray[2] = "\u001c\u0019\u0019M'e\u0017\u0016\b\u0002Z}\u0004\u0011\u0001K";
        objectArray[3] = "R\u0005H\t\u0013\u000fN\u001fJU\t\u001b^\u001c\u0001D\u000e\bXYZS\b\u0016NY\u007fF\b\b";
        objectArray[4] = "y\u0011;\u001a=\re\u000b9F'\u0019u\brW#\u0011s\r(\u001a.\b\u007fM)]a\u000f\u007f\r8[8VA\n2P \u000f^\u00022P#\u001dd!=G*\\A\n2P \u000fE\n8Q";
        objectArray[5] = "f\u001f0|uHO&,fw\u0014U2<e<\u0005Q::`fH\\#6 g\u000f\u0013$6`v\tJ}\bg|\u0002R$\u0017o|\u0002Q6-Ls\u0015Xw\bg|\u0002R$\fgv\u0003\u0006";
        objectArray[6] = "A\u0002$\u00071\u007f]\u0018&[+kM\u001bmJ/cK\u001e7\u0007\"zG^6]*f]^\n]&g{\u0004*E0";
        objectArray[7] = "X^\u001e\u0003&\rqg\u0002\u0019$Qks\u0012\u001ao@o{\u0014\u001f5\rbb\u0018_4J-e\u0018\u001f%Lt<&\u0018/Gle9\u0010/Gow\u00033 Pf6&\u0018/Gle\"\u0018%F8";
        objectArray[8] = "\\\u0013nUY-W\u001c\u007f\u001a8#\\\u0017{@";
        objectArray[9] = "j.\u0016#e\u000f?.\u0016/\u0003CPxOw3Q: T0eoi#\u0015\u007f=\u000518R)\u0003";
        objectArray[10] = "\u001b$m\u0003E/Ay5\u001f9\u051d &q\u0015^$\u0019*h\u0016G_";
        objectArray[11] = "l}\u0001G\u0012]6 Y[nw\u0016\f#an\u0016i!\u0019A\u001eL4y\u0005";
        objectArray[12] = "w/h\"3l-r0>OV\u000bMV\u001f\n\u001cw/h\"3l-r0>";
        objectArray[13] = "jo\u0013\u0011ut8kD)w%dtGngLpy\u0016F5,acI)0.89\u0014Ch5\u007fo*Cou8u\u0012\u0011k\"\u0000";
        objectArray[14] = "\u000b\\~\u0004\u00192Y\u000f.\u000eua7Tp]Es]\fk\u001a\u0013M\u000e\u000f*UK'V\u0014m\u0003u";
        objectArray[15] = "s\u0012v\n\u001c-)O.\u0016`\u0019\u0005bHp[c*Vh\u0000\u0001>rJ";
        objectArray[16] = "\u001c|\u0016\fM\u0004F!N\u00101\u0429'~\n\u001aV\u000f\u001er\u0013\u0019O";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u001f\u0004\u0001\u0016GnEYY\n;BcbcW\u0005|^F\u0013\rX$B";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowHandlerBase$WindowSide.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowHandlerBase$WindowSide.b[n] = clazz = Class.forName(c[n]);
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
        Field field = WindowHandlerBase$WindowSide.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowHandlerBase$WindowSide.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WindowHandlerBase$WindowSide.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowHandlerBase$WindowSide.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowHandlerBase$WindowSide.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowHandlerBase$WindowSide.a(clazz3, string2, clazz2)) != null) {
                    WindowHandlerBase$WindowSide.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowHandlerBase$WindowSide.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowHandlerBase$WindowSide.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowHandlerBase$WindowSide.b(587553771259607L, 0L);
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
        Method method = WindowHandlerBase$WindowSide.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowHandlerBase$WindowSide.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WindowHandlerBase$WindowSide.a(l, l2);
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
                clazz3 = WindowHandlerBase$WindowSide.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowHandlerBase$WindowSide.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowHandlerBase$WindowSide.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowHandlerBase$WindowSide.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowHandlerBase$WindowSide.b(587553771259607L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowHandlerBase$WindowSide.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowHandlerBase$WindowSide.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowHandlerBase$WindowSide.b(587553771259607L, 0L);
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
            if (c == 'x' || c == '\u00d3' || c == '\u00ed' || c == 'l') {
                field = WindowHandlerBase$WindowSide.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowHandlerBase$WindowSide.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowHandlerBase$WindowSide.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowHandlerBase$WindowSide.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

