/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_303;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5481;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl11;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCancellable$3
extends EventCancellable {
    private final class_303.class_7590 field505;
    private final class_332 field456;
    private final int string47;
    private final class_5481 field430;
    private final class_338.class_12233 field144;
    private final int field80;
    private final int string76;
    private static final long a = RusherhackImpl47.a(1940255265506892980L, 9042317933660568973L, MethodHandles.lookup().lookupClass()).a(260748253368565L);
    private static final Object[] b = new Object[25];
    private static final String[] e = new String[25];

    public class_338.class_12233 field92() {
        long l = a ^ 0x57ED3B7B82B5L;
        return this.field144;
    }

    public class_332 field295() {
        long l = a ^ 0x1E5F09A79B64L;
        return this.field456;
    }

    public int field291() {
        long l = a ^ 0x1AB720910BA3L;
        return this.string47;
    }

    public int invoke25() {
        long l = a ^ 0x6A76192B572DL;
        return this.field80;
    }

    public EventCancellable$3(class_338.class_12233 class_122332, class_332 class_3322, class_5481 class_54812, class_303.class_7590 class_75902, int n, int n2, int n3) {
        long l = a ^ 0xFAB9E9A8F76L;
        int n4 = n3;
        EventCancellable$3 c_4A7B47 = this;
        String[] stringArray = EventCancellableImpl11.invoke5();
        EventCancellable$3 c_4A7B472 = c_4A7B47;
        EventCancellable$3 c_4A7B473 = c_4A7B47;
        EventCancellable$3 c_4A7B474 = c_4A7B47;
        c_4A7B47.field144 = class_122332;
        c_4A7B474.field456 = class_3322;
        c_4A7B474.field430 = class_54812;
        c_4A7B473.field505 = class_75902;
        c_4A7B473.string47 = n;
        c_4A7B472.string76 = n2;
        c_4A7B472.field80 = n4;
        String[] stringArray2 = stringArray;
        try {
            if (Setting.string140()) {
                EventCancellable$3.c("s", (Object)new String[4], (long)1215377299974274577L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventCancellable$3.a(class_1512);
        }
    }

    public int invoke100() {
        long l = a ^ 0x4ECA1DB28164L;
        return this.string76;
    }

    public class_5481 field335() {
        long l = a ^ 0x2BF0ADEF6495L;
        return this.field430;
    }

    public class_303.class_7590 string16() {
        long l = a ^ 0x12A3C81B33BBL;
        return this.field505;
    }

    static {
        EventCancellable$3.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 59;
            case 2 -> 32;
            case 3 -> 31;
            case 4 -> 9;
            case 5 -> 44;
            case 6 -> 62;
            case 7 -> 4;
            case 8 -> 54;
            case 9 -> 40;
            case 10 -> 17;
            case 11 -> 38;
            case 12 -> 58;
            case 13 -> 60;
            case 14 -> 49;
            case 15 -> 42;
            case 16 -> 6;
            case 17 -> 14;
            case 18 -> 50;
            case 19 -> 26;
            case 20 -> 29;
            case 21 -> 20;
            case 22 -> 22;
            case 23 -> 2;
            case 24 -> 56;
            case 25 -> 19;
            case 26 -> 8;
            case 27 -> 18;
            case 28 -> 43;
            case 29 -> 48;
            case 30 -> 27;
            case 31 -> 24;
            case 32 -> 0;
            case 33 -> 61;
            case 34 -> 21;
            case 35 -> 37;
            case 36 -> 13;
            case 37 -> 47;
            case 38 -> 12;
            case 39 -> 23;
            case 40 -> 55;
            case 41 -> 28;
            case 42 -> 25;
            case 43 -> 46;
            case 44 -> 1;
            case 45 -> 33;
            case 46 -> 53;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 57;
            case 50 -> 3;
            case 51 -> 36;
            case 52 -> 39;
            case 53 -> 30;
            case 54 -> 51;
            case 55 -> 11;
            case 56 -> 45;
            case 57 -> 16;
            case 58 -> 52;
            case 59 -> 41;
            case 60 -> 10;
            case 61 -> 7;
            case 62 -> 34;
            default -> 63;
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
        EventCancellable$3.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "J+k\bL9V1iTV-F2\"ER%@7x\bW!U5\"CH)K-\u007f\bY-H<\"T[\"A<~\b\u034f";
        objectArray[1] = "\u001eY2):8\u001eY%u67\u0004\u0012%k6\"\u0003cu7du\u0013P't$\u000eG\t\u007f7";
        objectArray[2] = "].Lhj.A4N4p:Q7\u0005%w)WrX#l/[2LhK>F(B(\u007f";
        objectArray[3] = Boolean.TYPE;
        EventCancellable$3.e[3] = "java/lang/Boolean";
        objectArray[4] = "\u00026t%V$\u001e,vyL0\u000e/=hH8\b*g%M<\u001d(=nR4\u00030`%C0\u0000!=yA?\t!a%\u0252";
        objectArray[5] = "XF'\u0013\u0018/-f,\u001c\t`P~?\u001b\u0000)8";
        objectArray[6] = Void.TYPE;
        EventCancellable$3.e[6] = "java/lang/Void";
        objectArray[7] = "#\u0007\"1*+#\u00075m&$9L5s&1>=g*v";
        objectArray[8] = "\u0014cH\u0012IMaCC\u001dX\u0002\u001c[P\u001aQKt";
        objectArray[9] = Integer.TYPE;
        EventCancellable$3.e[9] = "java/lang/Integer";
        objectArray[10] = "56eQ\u001e\u000e56r\r\u0012\u0001/}r\u0013\u0012\u0014(\f$KKV";
        objectArray[11] = "G\u0013)\u0017\u0001xG\u0013>K\rw]X>U\rbZ)n\n^";
        objectArray[12] = "W1M+MyW1ZwAvMzZiAcJ\u000b\n6\u00184Z8XvSO\bf\u000b6\u0013";
        objectArray[13] = "\n\u0011\u0000Aba\u0001\u001e\u0011\u000e\u0003o\n\u0015\u0015T";
        objectArray[14] = "+?d#O q0$$*\u054f\u0012jyoT?tat4EN";
        objectArray[15] = "iK3f\u0010jo\u000f84!\u03b4S\br%Dv8\ttf^\u0013oMy;O#*E75!";
        objectArray[16] = "2DrBsv/\u000f3>\u0368\u0010c\u0016>\u000fg-;\u00102B";
        objectArray[17] = "\u0018\b14\u0002L\u0005CpH\u04fd*\fYav\b\u001b\u0013K?";
        objectArray[18] = "\u0004q\u007f,\u0013\u0002\u0019:>P\u0168dU#3a\u0007Y\r%?,";
        objectArray[19] = "T\u0000\u001c75`IK]K\u0468\u0006\u000b\u0000\u0011':~\u0003C_-";
        objectArray[20] = "dy0qq\u0002y2q\r\u01cad5+|<eYm-pq";
        objectArray[21] = "\r\u0015;q\u0006\u0014\u0010^z\r\u01e0rRA6h\u0012\u000fRVd7";
        objectArray[22] = "P\"\u0011|IUMiP\u0000\u04253\u0001bB\u007f\u0018YYvY~";
        objectArray[23] = "QmbZ\u0013-L&#&\u0014K\u0003<(\u0019\u001dqPm+I}v^'lFG%\u000f$<&";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "V;;\u0012c\u0017P\u007f0@R\u00balxzQ7\u000b\u0007y|\u0012-n";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellable$3.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellable$3.b[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = EventCancellable$3.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellable$3.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventCancellable$3.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellable$3.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellable$3.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellable$3.e(clazz3, string2, clazz2)) != null) {
                    EventCancellable$3.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellable$3.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellable$3.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellable$3.j(918330303686931L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = EventCancellable$3.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellable$3.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventCancellable$3.i(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventCancellable$3.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellable$3.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellable$3.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellable$3.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellable$3.j(918330303686931L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellable$3.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellable$3.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellable$3.j(918330303686931L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d9' || c == '\u00cd' || c == '\u00f6' || c == 'I') {
                field = EventCancellable$3.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellable$3.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventCancellable$3.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventCancellable$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellable$3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

