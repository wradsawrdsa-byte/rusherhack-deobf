/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import net.minecraft.class_10185;
import net.minecraft.class_640;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IServerState {
    public static final long a = RusherhackImpl47.a(-6208543168089308001L, 1760744890219996486L, MethodHandles.lookup().lookupClass()).a(82222493661469L);
    public static final Object[] h = new Object[5];
    public static final String[] i = new String[5];

    public float getPing();

    public int getPlayerSlot();

    default public float getTPS() {
        long l = a ^ 0x6ED2796E1EBFL;
        return this.getTPS((3 >> 1) != 0);
    }

    public float getPlayerPitch();

    public float getPlayerYaw();

    public Collection<class_640> getOnlinePlayers();

    public long getLastUpdate();

    public float getTPS(boolean var1);

    public double getPlayerY();

    public class_10185 getInput();

    public boolean isPlayerSprinting();

    public double getPlayerX();

    public double getPlayerZ();

    public String getServerIP();

    public boolean isPlayerSneaking();

    // [decompilation] static initialiser removed: illegal in interfaces

    private static int e(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3 = null;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 22;
            case 2 -> 33;
            case 3 -> 36;
            case 4 -> 0;
            case 5 -> 16;
            case 6 -> 53;
            case 7 -> 9;
            case 8 -> 18;
            case 9 -> 17;
            case 10 -> 57;
            case 11 -> 32;
            case 12 -> 63;
            case 13 -> 41;
            case 14 -> 12;
            case 15 -> 5;
            case 16 -> 8;
            case 17 -> 55;
            case 18 -> 58;
            case 19 -> 62;
            case 20 -> 61;
            case 21 -> 34;
            case 22 -> 29;
            case 23 -> 46;
            case 24 -> 59;
            case 25 -> 24;
            case 26 -> 44;
            case 27 -> 52;
            case 28 -> 2;
            case 29 -> 60;
            case 30 -> 48;
            case 31 -> 31;
            case 32 -> 10;
            case 33 -> 15;
            case 34 -> 19;
            case 35 -> 51;
            case 36 -> 28;
            case 37 -> 26;
            case 38 -> 20;
            case 39 -> 56;
            case 40 -> 37;
            case 41 -> 13;
            case 42 -> 40;
            case 43 -> 30;
            case 44 -> 39;
            case 45 -> 14;
            case 46 -> 54;
            case 47 -> 50;
            case 48 -> 43;
            case 49 -> 35;
            case 50 -> 1;
            case 51 -> 21;
            case 52 -> 11;
            case 53 -> 47;
            case 54 -> 45;
            case 55 -> 42;
            case 56 -> 7;
            case 57 -> 49;
            case 58 -> 23;
            case 59 -> 25;
            case 60 -> 6;
            case 61 -> 27;
            case 62 -> 38;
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
        IServerState.i[n3] = new String(cArray);
        return n3 = null;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "r\u0010^Vuzn\n\\\non~\t\u0017\u001bkfx\fMVf\u007ftLJ\u0001t{x\u000f\u00171Tjo\u0014\\\nT{|\u0016\\";
        objectArray[1] = Boolean.TYPE;
        IServerState.i[1] = "java/lang/Boolean";
        objectArray[2] = Float.TYPE;
        IServerState.i[2] = "java/lang/Float";
        objectArray[3] = "\u000b\u0000`2O\u001a\u0000\u000fq}.\u0014\u000b\u0004u'";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "tNV\u00185v'YCgaxayt<\u000e,vD\u0016\u0003rd#_Mg7t%YS\\>ufE,";
    }

    private static Class f(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IServerState.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                IServerState.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = IServerState.c(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IServerState.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = IServerState.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = IServerState.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IServerState.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IServerState.c(clazz3, string2, clazz2)) != null) {
                    IServerState.h[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IServerState.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IServerState.h[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IServerState.f(272574835310097L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IServerState.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IServerState.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = IServerState.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = IServerState.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IServerState.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IServerState.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        IServerState.h[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IServerState.f(272574835310097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IServerState.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IServerState.h[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IServerState.f(272574835310097L, 0L);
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
            if (c == '\u00ff' || c == '\u00e2' || c == 'B' || c == 'e') {
                field = IServerState.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IServerState.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IServerState.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/system/IServerState" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IServerState.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

