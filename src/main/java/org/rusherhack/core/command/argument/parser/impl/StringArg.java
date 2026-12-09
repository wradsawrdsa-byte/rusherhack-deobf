/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class StringArg
implements IArg<String> {
    private static final long a = RusherhackImpl47.a(-8614482862678801632L, -1975982473094698895L, MethodHandles.lookup().lookupClass()).a(214410018223923L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public String parse(CommandProcessingSink commandProcessingSink, String object) {
        Object object2;
        block5: {
            block6: {
                long l = a ^ 0x6CF6B628E3C5L;
                int n = StringCapturerArg.string59();
                StringArg stringArg = object3;
                Object object3 = object;
                object = stringArg;
                try {
                    try {
                        object2 = object3;
                        if (n != 0) break block5;
                        if (object2 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw StringArg.a(class_1512);
                    }
                    throw new ArgumentException(WindowContentHandlerBase.$(c));
                }
                catch (class_151 class_1513) {
                    throw StringArg.a(class_1513);
                }
            }
            object2 = object3;
        }
        return object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[12];
        e = new String[12];
        StringArg.b();
        long l = a ^ 0x55A0965B8D5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ff\u00e5\u00e8\u00d6\u00c6\u008e\u00ea}\rj\u00a6\u00ee\u001b(\u001b\u00bb\u009b?\u00be\u00bc\u0080\u0094\u009b*".getBytes("ISO-8859-1"));
                c = StringArg.a(byArray3).intern();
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
            case 0 -> 4;
            case 1 -> 49;
            case 2 -> 53;
            case 3 -> 11;
            case 4 -> 22;
            case 5 -> 15;
            case 6 -> 19;
            case 7 -> 37;
            case 8 -> 47;
            case 9 -> 29;
            case 10 -> 13;
            case 11 -> 48;
            case 12 -> 62;
            case 13 -> 20;
            case 14 -> 61;
            case 15 -> 10;
            case 16 -> 63;
            case 17 -> 60;
            case 18 -> 36;
            case 19 -> 5;
            case 20 -> 56;
            case 21 -> 26;
            case 22 -> 27;
            case 23 -> 41;
            case 24 -> 55;
            case 25 -> 54;
            case 26 -> 40;
            case 27 -> 3;
            case 28 -> 18;
            case 29 -> 21;
            case 30 -> 7;
            case 31 -> 17;
            case 32 -> 42;
            case 33 -> 50;
            case 34 -> 44;
            case 35 -> 6;
            case 36 -> 52;
            case 37 -> 23;
            case 38 -> 35;
            case 39 -> 1;
            case 40 -> 33;
            case 41 -> 25;
            case 42 -> 34;
            case 43 -> 8;
            case 44 -> 12;
            case 45 -> 28;
            case 46 -> 0;
            case 47 -> 39;
            case 48 -> 31;
            case 49 -> 51;
            case 50 -> 43;
            case 51 -> 45;
            case 52 -> 57;
            case 53 -> 2;
            case 54 -> 32;
            case 55 -> 38;
            case 56 -> 14;
            case 57 -> 24;
            case 58 -> 46;
            case 59 -> 30;
            case 60 -> 9;
            case 61 -> 59;
            case 62 -> 58;
            default -> 16;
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
        StringArg.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "wE\u0019\u00057lk_\u001bY-x{\\PH*k}\u0019\u001dD(tyY\u001a\u0005$k\u007fB\u0013N+m6G\u001fY6|j\u0019\u0017F5u6d\nY,w\u007fv\fL";
        objectArray[1] = "F\u000eL\u0006\u0005}F\u000e[Z\tr\\E[D\tg[4\t\u001dY";
        objectArray[2] = ":CN\t\u001c\u0012&YLU\u0006\u00066Z\u0007D\u0001\u00150\u001fJH\u0003\n4_M\t\u000f\u00152DDB\u0000\u0013{AHU\u001d\u0002'\u001f@J\u001e\u000b{b]U\u0007\t2rHW\u001a\u0012'T[f\u001c\u0000";
        objectArray[3] = Integer.TYPE;
        StringArg.e[3] = "java/lang/Integer";
        objectArray[4] = "\u001051w(1\f/3+2%\u001c,x:6-\u001a)\"w;4\u0016i#0t3\u0016)26-j(.8=53<(8-?*\u000b\u000f77>(\u001a5\u00148)!";
        objectArray[5] = "f:)IEkm58\u00068s~21O";
        objectArray[6] = "Q\u0003Lc\u0014\u0019M\u0019N?\u000e\r]\u001a\u0005.\t\u001e[_H\"\u000b\u0001_\u001fOc\u0016\u001eQ\u0012N>\u0015\u0005P\u0016\u0005\u000e\t\u0001S\u0010E)6\u001eQ\u0012N>\u0015\u0005P\u0016x$\b\u0007";
        objectArray[7] = "!Ag\u00124t*Nv]Uz!Er\u0007";
        objectArray[8] = "\u0018y\u0015k*=\u0003=\u000fU QCi\u001a-p=@3\u001b;Ih\u0010h\tl%kJi\u001fU";
        objectArray[9] = "a=]|es;<[wY\u0270XgT6a.c4\u0000m$O";
        objectArray[10] = "s3=S\u0000\u000b/'i\u0012`[He4M\u0003\u00069=)Z\u0002ws=9@\u0011\u0006+ .A`";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "e\u001c/yp\"~X5Gk'}\u001d&G/6nX+y#%:ZK|p d\u0017:$m7efp$}-v\u0017(9j,\u0007";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringArg.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                StringArg.d[n] = clazz = Class.forName(e[n]);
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
        Field field = StringArg.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringArg.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = StringArg.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = StringArg.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringArg.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringArg.c(clazz3, string2, clazz2)) != null) {
                    StringArg.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringArg.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringArg.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringArg.f(510334880917969L, 0L);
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
        Method method = StringArg.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringArg.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = StringArg.e(l, l2);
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
                clazz3 = StringArg.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringArg.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringArg.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringArg.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringArg.f(510334880917969L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringArg.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringArg.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringArg.f(510334880917969L, 0L);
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
            if (c == '\u00cd' || c == '\u00c3' || c == 'n' || c == '\u00a5') {
                field = StringArg.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringArg.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringArg.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/StringArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringArg.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

