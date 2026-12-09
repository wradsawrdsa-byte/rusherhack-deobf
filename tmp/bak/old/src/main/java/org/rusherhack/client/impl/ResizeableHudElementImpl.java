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
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ResizeableHudElementImpl
extends ResizeableHudElement {
    private static final long e = RusherhackImpl47.a(5313804693967367103L, 2740356160283530600L, MethodHandles.lookup().lookupClass()).a(215005615202288L);
    private static final String n;
    private static final Object[] o;
    private static final String[] p;

    @Override
    public double getHeight() {
        return 64.0;
    }

    public ResizeableHudElementImpl() {
        super(RusherhackImpl25.field83(n));
        long l = e ^ 0x3CA8479A4EB5L;
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        long l = e ^ 0x7E5FDBF5B34L;
        ResizeableHudElementImpl c_56A6E0 = object2;
        Object object2 = object;
        object = c_56A6E0;
        object2 = ResizeableHudElementImpl.c("\u00fb", (long)-6372018157812594990L, (long)l);
        ResizeableHudElementImpl.c("O", (Object)ResizeableHudElementImpl.c("O", (Object)object, (long)-6372096678607583994L, (long)l), (Object)object2, (double)0.0, (double)0.0, (double)64.0, (double)64.0, (long)-6371953943104124831L, (long)l);
    }

    @Override
    public double getWidth() {
        return 64.0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = new Object[10];
        p = new String[10];
        ResizeableHudElementImpl.l();
        long l = e ^ 0x3EF667AC0CAAL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00dcl\u008eU\u008a\u00be*\u009d\u00c0\u00e1\u00c6\u00f4m;\u00d9\b".getBytes("ISO-8859-1"));
                ResizeableHudElementImpl.n = ResizeableHudElementImpl.e(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String e(byte[] byArray) {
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

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 20;
            case 2 -> 1;
            case 3 -> 3;
            case 4 -> 49;
            case 5 -> 45;
            case 6 -> 53;
            case 7 -> 46;
            case 8 -> 33;
            case 9 -> 29;
            case 10 -> 12;
            case 11 -> 42;
            case 12 -> 54;
            case 13 -> 23;
            case 14 -> 11;
            case 15 -> 25;
            case 16 -> 37;
            case 17 -> 62;
            case 18 -> 19;
            case 19 -> 21;
            case 20 -> 6;
            case 21 -> 60;
            case 22 -> 24;
            case 23 -> 32;
            case 24 -> 4;
            case 25 -> 55;
            case 26 -> 5;
            case 27 -> 7;
            case 28 -> 18;
            case 29 -> 0;
            case 30 -> 8;
            case 31 -> 2;
            case 32 -> 56;
            case 33 -> 17;
            case 34 -> 57;
            case 35 -> 38;
            case 36 -> 63;
            case 37 -> 48;
            case 38 -> 36;
            case 39 -> 43;
            case 40 -> 34;
            case 41 -> 14;
            case 42 -> 50;
            case 43 -> 47;
            case 44 -> 22;
            case 45 -> 13;
            case 46 -> 31;
            case 47 -> 58;
            case 48 -> 16;
            case 49 -> 40;
            case 50 -> 59;
            case 51 -> 15;
            case 52 -> 35;
            case 53 -> 27;
            case 54 -> 10;
            case 55 -> 51;
            case 56 -> 28;
            case 57 -> 30;
            case 58 -> 39;
            case 59 -> 26;
            case 60 -> 44;
            case 61 -> 41;
            case 62 -> 61;
            default -> 9;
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
        ResizeableHudElementImpl.p[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = o;
        o[0] = "zJdkGNfPf7]ZvS-&YRpVwkTK|\u0016q [_pJ-\fg^{\\f7TYy]1\u0001";
        objectArray[1] = "9UZy}\u001f%OX%g\u000b5L\u00134c\u00033IIyn\u001a?\tO2a\u000e3U\u0013\u001e]\u000f8CX%j\u0018dc";
        objectArray[2] = "\u007fi\n7\u0013\u0000cs\bk\t\u0014spCz\r\u001cuu\u00197\b\u0018`wC\u0227";
        objectArray[3] = "w\u0015\u001c-|\u0012k\u000f\u001eqf\u0006{\fU`b\u000e}\t\u000f-o\u0017qI\tf`\u0003}\u0015Ud|\u0006h\u000f\u0012` ._\u0015\u001asf\u000e{";
        objectArray[4] = Double.TYPE;
        ResizeableHudElementImpl.p[4] = "java/lang/Double";
        objectArray[5] = Void.TYPE;
        ResizeableHudElementImpl.p[5] = "java/lang/Void";
        objectArray[6] = "\u0015Vo\f\r]\u001eY~ClS\u0015Rz\u0019";
        objectArray[7] = "m\u0010W@d\u001agA\u0017}{\b*'\u0001\u001bx\b,\u0010\u0016}-\u000f&G\n\u0007{\u000b$\u0018l";
        objectArray[8] = "0^&`SBh\u001e}k!\u03e9\t\u0014|1YZeJu5M";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "\u0006}+B#-Py)\u001dE;E~$7?>Gw:\u0013\u001f:Tk2\u001e*3R\u0017a\u0018$/D{?\u0011 ;?-+\u0019!mVr \u0012uW\u0005g:\u001c\u007f>Zl1HEmOv?B,2D}kx\u007f'^sa\u0011 ,U'[C83Qhc\u0018(;\u0003\u0017";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElementImpl.S(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElementImpl.o[n] = clazz = Class.forName(p[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElementImpl.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElementImpl.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ResizeableHudElementImpl.S(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElementImpl.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElementImpl.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElementImpl.w(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElementImpl.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElementImpl.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElementImpl.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElementImpl.T(449827890815957L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElementImpl.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElementImpl.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ResizeableHudElementImpl.S(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElementImpl.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElementImpl.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElementImpl.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElementImpl.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElementImpl.T(449827890815957L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElementImpl.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElementImpl.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElementImpl.T(449827890815957L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == '\u00e1' || c == '\u00fb' || c == 'Q') {
                field = ResizeableHudElementImpl.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElementImpl.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElementImpl.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

