/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import org.rusherhack.client.impl.URLStreamHandler;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class URLConnection
extends URLConnection {
    public final /* synthetic */ URLStreamHandler field163;
    private static final long a = RusherhackImpl47.a(-3221114076690345129L, -6973987554349541580L, MethodHandles.lookup().lookupClass()).a(98595141838785L);
    private static final Object[] b = new Object[13];
    private static final String[] c = new String[13];

    public URLConnection(URLStreamHandler c_244795, URL object) {
        URLConnection c_DAD157 = object2;
        Object object2 = object;
        object = c_DAD157;
        ((URLConnection)object).field163 = c_244795;
    }

    @Override
    public InputStream getInputStream() {
        long l = a ^ 0x6DF8121F4B1AL;
        URLConnection c_DAD157 = string;
        String string = c_DAD157.url.getFile();
        return new ByteArrayInputStream(c_DAD157.field163.field140.Z.get(string));
    }

    @Override
    public void connect() {
    }

    @Override
    public long getContentLengthLong() {
        URLConnection c_DAD157;
        long l = a ^ 0x7B9AB92DD400L;
        URLConnection c_DAD1572 = c_DAD157 = string;
        String string = c_DAD1572.url.getFile();
        return c_DAD1572.field163.field140.Z.get(string).length;
    }

    static {
        URLConnection.a();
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
            case 0 -> 33;
            case 1 -> 44;
            case 2 -> 36;
            case 3 -> 34;
            case 4 -> 14;
            case 5 -> 1;
            case 6 -> 15;
            case 7 -> 60;
            case 8 -> 18;
            case 9 -> 13;
            case 10 -> 5;
            case 11 -> 17;
            case 12 -> 23;
            case 13 -> 52;
            case 14 -> 10;
            case 15 -> 12;
            case 16 -> 28;
            case 17 -> 48;
            case 18 -> 25;
            case 19 -> 32;
            case 20 -> 21;
            case 21 -> 61;
            case 22 -> 27;
            case 23 -> 0;
            case 24 -> 3;
            case 25 -> 35;
            case 26 -> 57;
            case 27 -> 26;
            case 28 -> 43;
            case 29 -> 30;
            case 30 -> 47;
            case 31 -> 45;
            case 32 -> 20;
            case 33 -> 7;
            case 34 -> 42;
            case 35 -> 24;
            case 36 -> 31;
            case 37 -> 62;
            case 38 -> 39;
            case 39 -> 59;
            case 40 -> 56;
            case 41 -> 8;
            case 42 -> 51;
            case 43 -> 16;
            case 44 -> 49;
            case 45 -> 54;
            case 46 -> 37;
            case 47 -> 9;
            case 48 -> 11;
            case 49 -> 40;
            case 50 -> 53;
            case 51 -> 2;
            case 52 -> 29;
            case 53 -> 6;
            case 54 -> 38;
            case 55 -> 63;
            case 56 -> 55;
            case 57 -> 19;
            case 58 -> 50;
            case 59 -> 46;
            case 60 -> 41;
            case 61 -> 4;
            case 62 -> 22;
            default -> 58;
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
        URLConnection.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "f`\nbP\u000ezz\b>J\u001ajyC/N\u0012l|\u0019bK\u0016y~C\u03d2";
        objectArray[1] = "qZ8T;dm@:\b!p}Cq\u0019%x{F+T |nDq\u0102";
        objectArray[2] = "m\u0010<r\u000e\u0016q\n>.\u0014\u0002a\tu?\u0010\ng\f/r\u0015\u000er\u000eu\u03d5";
        objectArray[3] = "\u0013x\u0011O6D\u001cmI{Jf";
        objectArray[4] = "h\u000e;/3\nc\u0001*`N\u0012p\u0006#)";
        objectArray[5] = ":. \u0000pn$&:O\u0016z#'\u001b\u0000.";
        objectArray[6] = "d{K\u000fBWotZ@#Yd\u007f^\u001a";
        objectArray[7] = "CKMfES\t^\u0012\u001b\u014f(A@@iCFCS\u0017f";
        objectArray[8] = "\u0013\u0005\u0014q\u0017\u0018\u0013@It+\u01e1*DI#V\u000eQ\u000e\\|";
        objectArray[9] = "=<\u000eQ-\u0007|u\nP\u0016\u001ajqxZr\u0018\u00077G\u0004j\u0010:`Y\u0000&u";
        objectArray[10] = "9\u0010\u0017(\fj9UJ-0{z\u000e-}\u0001>jQ_<H:k";
        objectArray[11] = "FD,\u0006E`DW{\t9\\\u007f\u0013}MZr\u001cNzKS";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "_P\u000fs\u0017q\u0002W\tzk}\tM6,\u0005u]\b\u0007u\u0007xZ1\n~\f+]\u0000S|\u0001,d";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = URLConnection.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                URLConnection.b[n] = clazz = Class.forName(c[n]);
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
        Field field = URLConnection.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = URLConnection.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = URLConnection.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = URLConnection.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = URLConnection.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = URLConnection.a(clazz3, string2, clazz2)) != null) {
                    URLConnection.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = URLConnection.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        URLConnection.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = URLConnection.b(450439468632546L, 0L);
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
        Method method = URLConnection.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = URLConnection.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = URLConnection.a(l, l2);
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
                clazz3 = URLConnection.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = URLConnection.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = URLConnection.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        URLConnection.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = URLConnection.b(450439468632546L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = URLConnection.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        URLConnection.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = URLConnection.b(450439468632546L, 0L);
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
            if (c == 'q' || c == 'x' || c == '\u00ee' || c == '\u00db') {
                field = URLConnection.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = URLConnection.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = URLConnection.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/URLConnection" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(URLConnection.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

