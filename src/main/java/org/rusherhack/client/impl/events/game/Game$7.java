/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class Game$7
extends EventCancellableImpl19 {
    private static final long b = RusherhackImpl47.a(7569925311104785693L, -3631776171016312327L, MethodHandles.lookup().lookupClass()).a(247202509292729L);
    private static final Object[] e = new Object[3];
    private static final String[] l = new String[3];

    public Game$7(class_2338 class_23382, class_2350 object) {
        Game$7 c_DB2AA1 = object2;
        Object object2 = object;
        object = c_DB2AA1;
    }

    @Override
    public Stage getPreferredStage() {
        long l = b ^ 0x414A03093ADAL;
        return Stage.PRE;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        Game$7.d();
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Game$7.l[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 42;
            case 2 -> 61;
            case 3 -> 13;
            case 4 -> 58;
            case 5 -> 54;
            case 6 -> 25;
            case 7 -> 32;
            case 8 -> 7;
            case 9 -> 18;
            case 10 -> 28;
            case 11 -> 1;
            case 12 -> 39;
            case 13 -> 37;
            case 14 -> 16;
            case 15 -> 4;
            case 16 -> 11;
            case 17 -> 44;
            case 18 -> 63;
            case 19 -> 17;
            case 20 -> 35;
            case 21 -> 52;
            case 22 -> 45;
            case 23 -> 41;
            case 24 -> 34;
            case 25 -> 21;
            case 26 -> 38;
            case 27 -> 3;
            case 28 -> 0;
            case 29 -> 57;
            case 30 -> 19;
            case 31 -> 49;
            case 32 -> 22;
            case 33 -> 5;
            case 34 -> 26;
            case 35 -> 51;
            case 36 -> 46;
            case 37 -> 40;
            case 38 -> 50;
            case 39 -> 59;
            case 40 -> 47;
            case 41 -> 14;
            case 42 -> 20;
            case 43 -> 36;
            case 44 -> 10;
            case 45 -> 9;
            case 46 -> 12;
            case 47 -> 31;
            case 48 -> 62;
            case 49 -> 48;
            case 50 -> 29;
            case 51 -> 15;
            case 52 -> 56;
            case 53 -> 27;
            case 54 -> 6;
            case 55 -> 33;
            case 56 -> 2;
            case 57 -> 53;
            case 58 -> 55;
            case 59 -> 8;
            case 60 -> 43;
            case 61 -> 60;
            case 62 -> 30;
            default -> 23;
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
        Game$7.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = e;
        e[0] = "g\b,u[\u0010{\u0012.)A\u0004k\u0011e8F\u0017mT.-L\u000b|T8/H\u0002mT\u0018/H\u0002m";
        objectArray[1] = "eL[=?\u0018nCJr^\u0016eHN(";
        Object[] objectArray2 = objectArray;
        objectArray[2] = "Po&6\u0016$P&>\rt\u0010}^?<Uq\n0?uM";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Game$7.m(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Game$7.e[n] = clazz = Class.forName(Game$7.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = Game$7.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Game$7.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Game$7.m(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = Game$7.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Game$7.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Game$7.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Game$7.g(clazz3, string2, clazz2)) != null) {
                    Game$7.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Game$7.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Game$7.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Game$7.n(119378718214775L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Game$7.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Game$7.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Game$7.m(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Game$7.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Game$7.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Game$7.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Game$7.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Game$7.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Game$7.n(119378718214775L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Game$7.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Game$7.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Game$7.n(119378718214775L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == 'J' || c == '\u00df' || c == 'X') {
                field = Game$7.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Game$7.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Game$7.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/Game$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Game$7.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}

