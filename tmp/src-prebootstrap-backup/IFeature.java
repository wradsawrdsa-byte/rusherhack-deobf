/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.feature;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public interface IFeature
extends INamed,
IReferenceable {
    public static final long ab = RusherhackImpl47.a(541716634870927363L, 6875038634894795327L, MethodHandles.lookup().lookupClass()).a(72682965568839L);
    public static final Object[] pb = new Object[11];
    public static final String[] qb = new String[11];

    default public boolean reset() {
        return (5 >> 3) != 0;
    }

    @Override
    default public String getReferenceKey() {
        long l = ab ^ 0x7CBDCEEAEA4EL;
        return this.getName().replace(RenderImpl4.invoke117("8"), "\u001d").toLowerCase();
    }

    public String getDescription();

    // [decompilation] static initialiser removed: illegal in interfaces

    private static int q(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (qb[n3] != null) {
            return n3 = null;
        }
        Object object = pb[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 22;
            case 2 -> 24;
            case 3 -> 2;
            case 4 -> 56;
            case 5 -> 35;
            case 6 -> 0;
            case 7 -> 31;
            case 8 -> 11;
            case 9 -> 53;
            case 10 -> 20;
            case 11 -> 59;
            case 12 -> 39;
            case 13 -> 34;
            case 14 -> 44;
            case 15 -> 41;
            case 16 -> 37;
            case 17 -> 48;
            case 18 -> 45;
            case 19 -> 52;
            case 20 -> 25;
            case 21 -> 29;
            case 22 -> 12;
            case 23 -> 14;
            case 24 -> 4;
            case 25 -> 43;
            case 26 -> 42;
            case 27 -> 46;
            case 28 -> 18;
            case 29 -> 47;
            case 30 -> 1;
            case 31 -> 13;
            case 32 -> 60;
            case 33 -> 21;
            case 34 -> 19;
            case 35 -> 57;
            case 36 -> 16;
            case 37 -> 38;
            case 38 -> 7;
            case 39 -> 62;
            case 40 -> 30;
            case 41 -> 58;
            case 42 -> 49;
            case 43 -> 5;
            case 44 -> 33;
            case 45 -> 36;
            case 46 -> 15;
            case 47 -> 27;
            case 48 -> 17;
            case 49 -> 3;
            case 50 -> 32;
            case 51 -> 6;
            case 52 -> 51;
            case 53 -> 23;
            case 54 -> 26;
            case 55 -> 55;
            case 56 -> 9;
            case 57 -> 28;
            case 58 -> 61;
            case 59 -> 63;
            case 60 -> 10;
            case 61 -> 54;
            case 62 -> 40;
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
        IFeature.qb[n3] = new String(cArray);
        return n3 = null;
    }

    private static void e() {
        Object[] objectArray = pb;
        pb[0] = "\r} \f3g\u0011g\"P)s\u0001diA-{\u0007a3\f(\u007f\u0012ciP$|\u0006j5\f\u0158";
        objectArray[1] = "\bFbw|f\u0003Is8\u0001~\u0010Nzq";
        objectArray[2] = "2@\u00077\u001by.Z\u0005k\u0001m>YNz\u0006~8\u001c\tw\u001di/T\u0001z\f\u007fs{.x\u0004i9";
        objectArray[3] = "\u0006}F!B\u0004\rrWn/\u0000\rnc%\u001d\u001d\trS%";
        objectArray[4] = "\u0006?S9\u0005 \u001a%Qe\u001f4\n&\u001at\u001b<\f#@9\u0016%\u0000cRr\u0016!\u001c?Q9\u0014:\u0004 Uy\u0013{\b?S92;\n%Uy\u0003\u0007\f+Qe\u0012;\n(";
        objectArray[5] = "d\u0010\u0004''Yo\u001f\u0015hFWd\u0014\u00112";
        objectArray[6] = "a\u001aR\u0015xY)\u0013\u0005\u001b\u001d\u001f5SX\u0016v\bX\u0011U\u0018%\u001c*[AA\"ebB[Gd\u0017(V\u0002@\u001d\\iEV\u001a!\u0014`\u0012X\u007f";
        objectArray[7] = "^z/_/)C1m4\u04f5K\u0007rz^uwO{-P\u0010r\u000f-~Q,:\u0006zp4";
        objectArray[8] = "-+)'nRe\"~)\u000b\u0012s^ 2f\u0014_s< \u000bW%t-(7\u001f,##M";
        objectArray[9] = "M@[g$\u0010\u0019\u0002\n\u007f\u001b\u0019\u0019G\"o~\u001bt\u0002Uhq\u0013HJ\\?\u007fv";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "1Y\u0004\u000eRD2\t\u0003LbX\n]RY\b\u00116\u0015[\u000e\u0006t3U\r]\u0007H{\\ZSb";
    }

    private static Class r(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IFeature.q(l, l2);
            object = pb[n];
            try {
                if (!(object instanceof String)) break block2;
                IFeature.pb[n] = clazz = Class.forName(qb[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = IFeature.i(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IFeature.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = IFeature.q(l, l2);
        Object object = pb[n];
        if (object instanceof String) {
            String string = qb[n];
            int n2 = string.indexOf(8);
            Class clazz = IFeature.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFeature.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IFeature.i(clazz3, string2, clazz2)) != null) {
                    IFeature.pb[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFeature.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFeature.pb[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFeature.r(370778645713230L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IFeature.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IFeature.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = IFeature.q(l, l2);
        Object object = pb[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = qb[n];
                int n3 = string2.indexOf(8);
                clazz3 = IFeature.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFeature.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFeature.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFeature.pb[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFeature.r(370778645713230L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFeature.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFeature.pb[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFeature.r(370778645713230L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == 'e' || c == '\u00ec' || c == '\u00c4') {
                field = IFeature.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IFeature.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFeature.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite j(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/feature/IFeature" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IFeature.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T e(Object... args) { return null; }
    static <T> T j(Object... args) { return null; }
}

