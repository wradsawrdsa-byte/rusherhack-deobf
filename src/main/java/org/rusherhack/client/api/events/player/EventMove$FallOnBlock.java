/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class EventMove$FallOnBlock
extends EventMove {
    private final class_2248 field350;
    private static final long b = RusherhackImpl47.a(236597859505432341L, -2314859517580723717L, MethodHandles.lookup().lookupClass()).a(65794516887418L);
    private static final Object[] k = new Object[4];
    private static final String[] l = new String[4];

    public class_2248 getBlock() {
        long l = b ^ 0x4875546D64EBL;
        return this.field350;
    }

    public EventMove$FallOnBlock(class_2248 class_22482, class_243 object) {
        EventMove$FallOnBlock eventMove$FallOnBlock = object2;
        Object object2 = object;
        object = eventMove$FallOnBlock;
        ((EventMove$FallOnBlock)object).field350 = class_22482;
    }

    static {
        EventMove$FallOnBlock.d();
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (EventMove$FallOnBlock.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 45;
            case 2 -> 42;
            case 3 -> 46;
            case 4 -> 30;
            case 5 -> 44;
            case 6 -> 11;
            case 7 -> 59;
            case 8 -> 39;
            case 9 -> 15;
            case 10 -> 31;
            case 11 -> 34;
            case 12 -> 24;
            case 13 -> 29;
            case 14 -> 35;
            case 15 -> 19;
            case 16 -> 1;
            case 17 -> 23;
            case 18 -> 25;
            case 19 -> 18;
            case 20 -> 2;
            case 21 -> 10;
            case 22 -> 5;
            case 23 -> 33;
            case 24 -> 56;
            case 25 -> 14;
            case 26 -> 21;
            case 27 -> 37;
            case 28 -> 55;
            case 29 -> 62;
            case 30 -> 38;
            case 31 -> 51;
            case 32 -> 0;
            case 33 -> 58;
            case 34 -> 17;
            case 35 -> 20;
            case 36 -> 53;
            case 37 -> 4;
            case 38 -> 27;
            case 39 -> 7;
            case 40 -> 48;
            case 41 -> 47;
            case 42 -> 26;
            case 43 -> 3;
            case 44 -> 32;
            case 45 -> 50;
            case 46 -> 40;
            case 47 -> 41;
            case 48 -> 61;
            case 49 -> 60;
            case 50 -> 28;
            case 51 -> 22;
            case 52 -> 52;
            case 53 -> 16;
            case 54 -> 6;
            case 55 -> 12;
            case 56 -> 13;
            case 57 -> 8;
            case 58 -> 57;
            case 59 -> 49;
            case 60 -> 54;
            case 61 -> 36;
            case 62 -> 9;
            default -> 43;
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
        EventMove$FallOnBlock.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "bhI IV~rK|SBnq\u0000mWJhtZ ZSd4Kx^Myi\u0000~WBt\u007f\\ ~UhtZCTUh>hoWOBtlbT@f";
        objectArray[1] = "U'\u00107A\u0004U'\u0007kM\u000bOl\u0007uM\u001eH\u001dV+\u0018U";
        objectArray[2] = "xq\n?L\u0015s~\u001bp-\u001bxu\u001f*";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "4*Y'8\u007fjlZ\u0017\u03c3\u0016kk\u001cl&r26Qg";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventMove$FallOnBlock.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                EventMove$FallOnBlock.k[n] = clazz = Class.forName(EventMove$FallOnBlock.l[n]);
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
        Field field = EventMove$FallOnBlock.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventMove$FallOnBlock.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = EventMove$FallOnBlock.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = EventMove$FallOnBlock.l[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMove$FallOnBlock.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMove$FallOnBlock.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMove$FallOnBlock.g(clazz3, string2, clazz2)) != null) {
                    EventMove$FallOnBlock.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMove$FallOnBlock.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMove$FallOnBlock.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMove$FallOnBlock.n(160787840945070L, 0L);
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
        Method method = EventMove$FallOnBlock.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventMove$FallOnBlock.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = EventMove$FallOnBlock.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = EventMove$FallOnBlock.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventMove$FallOnBlock.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMove$FallOnBlock.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMove$FallOnBlock.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMove$FallOnBlock.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMove$FallOnBlock.n(160787840945070L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMove$FallOnBlock.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMove$FallOnBlock.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMove$FallOnBlock.n(160787840945070L, 0L);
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
            if (c == '\u00db' || c == 'F' || c == '\u00f0' || c == 'm') {
                field = EventMove$FallOnBlock.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventMove$FallOnBlock.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventMove$FallOnBlock.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventMove$FallOnBlock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventMove$FallOnBlock.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}

