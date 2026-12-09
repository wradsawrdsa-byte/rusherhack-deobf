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
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.ListItemContent$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListView$4
extends ListView<ListItemContent$5> {
    public final String[] field273;
    private static final long c = RusherhackImpl47.a(6016813678867949059L, -2676622765087070492L, MethodHandles.lookup().lookupClass()).a(10789560863997L);
    private static final Object[] d = new Object[29];
    private static final String[] f = new String[29];

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListView$4(ResizeableWindow$2 iScrollable, String string, Window window, List object) {
        super(string, window, object);
        block4: {
            int n;
            long l = c ^ 0x189459FFEE2BL;
            ListView$4 c_86236B = iNamed;
            INamed iNamed = iScrollable;
            iScrollable = c_86236B;
            boolean bl = ResizeableWindow$2.invoke86();
            iNamed = (ListSetting)((ResizeableWindow$2)iNamed).field204.field613();
            IScrollable iScrollable2 = iScrollable;
            ((ListView$4)iScrollable2).field273 = ((ListSetting)iNamed).getElementAttributes(null);
            iNamed = ((ListView$4)iScrollable2).field273;
            int n2 = ((ListView$4)iScrollable2).field273.length;
            boolean bl2 = bl;
            int n3 = n = 3 >> 2;
            while (n3 < n2) {
                object = iNamed[n];
                try {
                    ++n;
                    ((ListView)iScrollable).addColumn((String)object);
                    if (bl2) {
                        n3 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ListView$4.a(class_1512);
                }
            }
            IScrollable iScrollable3 = iScrollable;
            ((ListView)iScrollable3).sortByColumn(((ListView)iScrollable3).columns.get(2 & 5));
            ((ListView)iScrollable).setDeleteCallback(ListItemContent$5::onDoubleClick);
        }
    }

    static {
        ListView$4.d();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 29;
            case 1 -> 27;
            case 2 -> 46;
            case 3 -> 61;
            case 4 -> 62;
            case 5 -> 36;
            case 6 -> 8;
            case 7 -> 37;
            case 8 -> 48;
            case 9 -> 40;
            case 10 -> 32;
            case 11 -> 41;
            case 12 -> 44;
            case 13 -> 13;
            case 14 -> 23;
            case 15 -> 18;
            case 16 -> 56;
            case 17 -> 11;
            case 18 -> 24;
            case 19 -> 10;
            case 20 -> 42;
            case 21 -> 49;
            case 22 -> 58;
            case 23 -> 15;
            case 24 -> 54;
            case 25 -> 63;
            case 26 -> 14;
            case 27 -> 28;
            case 28 -> 3;
            case 29 -> 50;
            case 30 -> 38;
            case 31 -> 51;
            case 32 -> 25;
            case 33 -> 17;
            case 34 -> 1;
            case 35 -> 12;
            case 36 -> 35;
            case 37 -> 47;
            case 38 -> 43;
            case 39 -> 60;
            case 40 -> 31;
            case 41 -> 21;
            case 42 -> 59;
            case 43 -> 45;
            case 44 -> 7;
            case 45 -> 22;
            case 46 -> 0;
            case 47 -> 2;
            case 48 -> 52;
            case 49 -> 34;
            case 50 -> 53;
            case 51 -> 39;
            case 52 -> 16;
            case 53 -> 6;
            case 54 -> 55;
            case 55 -> 4;
            case 56 -> 5;
            case 57 -> 9;
            case 58 -> 19;
            case 59 -> 57;
            case 60 -> 20;
            case 61 -> 26;
            case 62 -> 30;
            default -> 33;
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
        ListView$4.f[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = d;
        d[0] = "\u001bQ#zII\u0007K!&S]\u0017Hj7WU\u0011M0zRQ\u0004Oj\u0277";
        objectArray[1] = Boolean.TYPE;
        ListView$4.f[1] = "java/lang/Boolean";
        objectArray[2] = "N$o`\u0001!R>m<\u001b5B=&-\u001f=D8|`\u0012$Hx}']#H8l!\u0004zW?m9]\u0018H%|\u0018\u001a1V";
        objectArray[3] = "  \u0001]Kz+/\u0010\u00126b8(\u0019[";
        objectArray[4] = "\u0012\u0016^]a\u0003\u000e\f\\\u0001{\u0017\u001e\u000f\u0017\u0010\u007f\u001f\u0018\nM]r\u0006\u0014JL\u001a=\u0001\u0014\n]\u001cdX\u000b\r\\\u0004=:\u0014\u0017M%z\u0013\n@z\u001c\u007f\u0003\u0010\n";
        objectArray[5] = "\u0005O5\f9G\u0019U7P#S\tV|A$@\u000f\u0013!G?F\u0003S5\f\u0007[\u0019I\u0001G?F\u0003S5";
        objectArray[6] = "\\\u0001\f-QHW\u000e\u001db0F\\\u0005\u00198";
        objectArray[7] = "y\u0005_\r\u0004\u0000\f%T\u0002\u0015Oq=G\u0005\u001c\u0006\u0019";
        objectArray[8] = Void.TYPE;
        ListView$4.f[8] = "java/lang/Void";
        objectArray[9] = "j\u0004\u001a\u0015BGv\u001e\u0018IXSf\u001dSX\\[`\u0018\t\u0015Y_u\u001aSA";
        objectArray[10] = "-0Y^R\u001c-0N\u0002^\u00137{N\u001c^\u00060\n\u001cE\u000e";
        objectArray[11] = "$E\u001d)r)Qe\u0016&cf,}\u0005!j/D";
        objectArray[12] = "\u001a\u001bLz\u0011\u0011\u0004\u0013V5s\r\u0003\u000e";
        objectArray[13] = Integer.TYPE;
        ListView$4.f[13] = "java/lang/Integer";
        objectArray[14] = "I\fo(\u001d\u0019U\u0016mt\u0007\rE\u0015&e\u0003\u0005C\u0010|(\u0006\u0001V\u0012&\u0507";
        objectArray[15] = "CHIR\u001a*_RK\u000e\u0000>OQ\u0000\u001f\u0007-I\u0014]\u0019\u001c+ETIR;:XNG\u0012\u000f";
        objectArray[16] = "\u007f J?^(a(Pp\u0016({\"H7\u001f3;\u0002S0\u0003(x$N";
        objectArray[17] = "\u001eS#I\u001c\u001e\u0002I!\u0015\u0006\n\u0012Jj\u0004\u0002\u0002\u0014O0I\u0007\u0006\u0001Mj\u0408";
        objectArray[18] = "\u0005#\u001a$\u0016\u0004\u0010/\u001bM\u0431\u007fUb@0RN\u0013`@)-";
        objectArray[19] = "jyJ\f?8*1\u001d\u0002M/4m\fX+?S9\u001e_=5-2ICp";
        objectArray[20] = "\u001b\u0015cUD\r\u0017Ga\f4\u056erAsJRL\u0014\u0010t\u0007\n7";
        objectArray[21] = "Z;zs\u0003p\u001as-}qe\u000f'\n%\u0015q\u0006-Ax\u0013o\\)? \u0011q\u0013K{>\u0014}\u001f08.\u0013hc";
        objectArray[22] = "=\u001c@\u000f{gxSAZFxk\u001e<\u0007+rk\u0004\r*:k|\u0003\u001b\u001e:z}bMS}xz\u0003K\n\"g\u0006RK]9y~\u0003N\u0000<\u0017";
        objectArray[23] = "\u001fSj_@H_\u001b=Q2OAY-$C\u007fAG,\u000bT4\u001c_4\u001fNO_O3\n2\tZ\u001d7W^_C\u001eln";
        objectArray[24] = "\u0000\u0011\u001ap`\u0001A\u0005\u001cu]\r>QI%:\u0006@\u0001\u001a'md\u0001^E~?\u001aQ\rG)]";
        objectArray[25] = "b.\n\u0000\u0013\b#:\f\u0005.\u0233\\aSWQ\u0003$0V\nT";
        objectArray[26] = "\ng\u001c:YTJ/K4+S^kkfOEOzlbOLY~Lh+B\u000e&\u001fpZG]l@\u000b\u0016T\rq\u001eg@M\u000e*'";
        objectArray[27] = "?\\!v?t*P \u001f\u01e5\u000f<S/nje0Po\"";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "uW\u0004p\u0013_~\u0000\u0018=bN(Df1]\u001c=S\u001e1\\\u001fx8Z0YN9Y\\i\u0006QE";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListView$4.m(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ListView$4.d[n] = clazz = Class.forName(f[n]);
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
        Field field = ListView$4.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListView$4.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ListView$4.m(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$4.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$4.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$4.g(clazz3, string2, clazz2)) != null) {
                    ListView$4.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$4.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$4.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$4.n(429080410802229L, 0L);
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
        Method method = ListView$4.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListView$4.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ListView$4.m(l, l2);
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
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListView$4.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$4.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$4.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$4.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$4.n(429080410802229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$4.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$4.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$4.n(429080410802229L, 0L);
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
            if (c == 'i' || c == '\u00df' || c == 'C' || c == '\u00a4') {
                field = ListView$4.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListView$4.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListView$4.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListView$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

