/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$ListHolder<T>
/* [decompilation] original superclass was java.lang.Record */ {
    private final AtomicBoolean field595;
    private final Collection<T> field539;
    private static final long a = RusherhackImpl47.a(-4063734749378719049L, -7627794767610631780L, MethodHandles.lookup().lookupClass()).a(41159839927643L);
    private static final Object[] b = new Object[6];
    private static final String[] c = new String[6];

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "\u0533", "\u04ca"}, this);
    }

    public ListSetting$ListHolder(AtomicBoolean atomicBoolean, Collection<T> object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        Object object3 = object = listSetting$ListHolder;
        ((ListSetting$ListHolder)object3).field595 = atomicBoolean;
        ((ListSetting$ListHolder)object3).field539 = object2;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "\u0533", "\u04ca"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        object = listSetting$ListHolder;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{ListSetting$ListHolder.class, "\u0533;\u04ca", "\u0533", "\u04ca"}, object, object2);
    }

    public AtomicBoolean toggled() {
        long l = a ^ 0x15CB99E4DC0DL;
        return this.field595;
    }

    public Collection<T> list() {
        long l = a ^ 0x178ECDBC8D68L;
        return this.field539;
    }

    static {
        ListSetting$ListHolder.a();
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
            case 0 -> 40;
            case 1 -> 28;
            case 2 -> 7;
            case 3 -> 25;
            case 4 -> 21;
            case 5 -> 2;
            case 6 -> 51;
            case 7 -> 17;
            case 8 -> 50;
            case 9 -> 29;
            case 10 -> 26;
            case 11 -> 32;
            case 12 -> 24;
            case 13 -> 47;
            case 14 -> 16;
            case 15 -> 48;
            case 16 -> 20;
            case 17 -> 3;
            case 18 -> 63;
            case 19 -> 30;
            case 20 -> 58;
            case 21 -> 33;
            case 22 -> 14;
            case 23 -> 22;
            case 24 -> 27;
            case 25 -> 49;
            case 26 -> 9;
            case 27 -> 56;
            case 28 -> 13;
            case 29 -> 60;
            case 30 -> 1;
            case 31 -> 43;
            case 32 -> 35;
            case 33 -> 23;
            case 34 -> 12;
            case 35 -> 8;
            case 36 -> 46;
            case 37 -> 31;
            case 38 -> 42;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 11;
            case 42 -> 54;
            case 43 -> 5;
            case 44 -> 15;
            case 45 -> 45;
            case 46 -> 10;
            case 47 -> 55;
            case 48 -> 36;
            case 49 -> 62;
            case 50 -> 6;
            case 51 -> 39;
            case 52 -> 59;
            case 53 -> 38;
            case 54 -> 41;
            case 55 -> 52;
            case 56 -> 34;
            case 57 -> 61;
            case 58 -> 57;
            case 59 -> 18;
            case 60 -> 0;
            case 61 -> 19;
            case 62 -> 53;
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
        ListSetting$ListHolder.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "jQk|4\u007fvKi .kfH\"1)x`\r\u007f72~lMk|\ncvW_72~lMkv\ncvWD=*n`Q";
        objectArray[1] = "WM\u001e?Y'IE\u0004p4=Q@\r=\u0003;RB";
        objectArray[2] = "O3V\u007fF=Q;L0\u000b'K1Ul\u001a-K&\u000e\u007f\u001c'H;C0)<J?I}*'J>E\u007f\u0006";
        objectArray[3] = "*Ik/)\u0014!Fz`H\u001a*M~:";
        objectArray[4] = "\u0019\u001e\u0004{$\u007f\u0005KB\u0005\u0481\u0013E\u0019U`$.A[\\>";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "I\u0003\u001ew&\u0010UVX\t\u057a|\u0015J\u0018y$\r\u0016DOq";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting$ListHolder.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting$ListHolder.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ListSetting$ListHolder.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting$ListHolder.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListSetting$ListHolder.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$ListHolder.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$ListHolder.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$ListHolder.a(clazz3, string2, clazz2)) != null) {
                    ListSetting$ListHolder.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$ListHolder.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$ListHolder.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$ListHolder.b(271148635409675L, 0L);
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
        Method method = ListSetting$ListHolder.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting$ListHolder.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListSetting$ListHolder.a(l, l2);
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
                clazz3 = ListSetting$ListHolder.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$ListHolder.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$ListHolder.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$ListHolder.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$ListHolder.b(271148635409675L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$ListHolder.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$ListHolder.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$ListHolder.b(271148635409675L, 0L);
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
            if (c == '\u00ea' || c == '\u00d4' || c == '\u00ce' || c == '\u00d3') {
                field = ListSetting$ListHolder.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting$ListHolder.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting$ListHolder.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$ListHolder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$ListHolder.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

