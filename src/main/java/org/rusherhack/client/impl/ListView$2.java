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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListItemContent$7;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListView$2
extends ListView<ListItemContent$7> {
    private static final long c = RusherhackImpl47.a(5383942477429536591L, 4677471793135461600L, MethodHandles.lookup().lookupClass()).a(11545524453628L);
    private static final Object[] d = new Object[16];
    private static final String[] f = new String[16];

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListView$2(ResizeableWindow$2 iScrollable, String string, Window window, List list) {
        super(string, window, list);
        long l = c ^ 0x1D100CAC6BFL;
        ListView$2 c_140718 = iNamed;
        INamed iNamed = iScrollable;
        IScrollable iScrollable2 = iScrollable = c_140718;
        iNamed = ((ListView)iScrollable2).addColumn(((ListSetting)((ResizeableWindow$2)iNamed).field204.field613()).getElementAttributes(null)[3 & 4]);
        ((ListView)iScrollable).sortByColumn((ListView$Column)iNamed);
    }

    static {
        ListView$2.d();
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
            case 0 -> 55;
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 51;
            case 4 -> 31;
            case 5 -> 9;
            case 6 -> 42;
            case 7 -> 1;
            case 8 -> 40;
            case 9 -> 5;
            case 10 -> 12;
            case 11 -> 60;
            case 12 -> 58;
            case 13 -> 21;
            case 14 -> 63;
            case 15 -> 10;
            case 16 -> 34;
            case 17 -> 62;
            case 18 -> 38;
            case 19 -> 26;
            case 20 -> 43;
            case 21 -> 46;
            case 22 -> 16;
            case 23 -> 0;
            case 24 -> 37;
            case 25 -> 15;
            case 26 -> 8;
            case 27 -> 11;
            case 28 -> 18;
            case 29 -> 23;
            case 30 -> 50;
            case 31 -> 2;
            case 32 -> 52;
            case 33 -> 54;
            case 34 -> 27;
            case 35 -> 56;
            case 36 -> 47;
            case 37 -> 49;
            case 38 -> 30;
            case 39 -> 59;
            case 40 -> 61;
            case 41 -> 33;
            case 42 -> 39;
            case 43 -> 25;
            case 44 -> 14;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 19;
            case 48 -> 35;
            case 49 -> 28;
            case 50 -> 7;
            case 51 -> 45;
            case 52 -> 36;
            case 53 -> 22;
            case 54 -> 53;
            case 55 -> 17;
            case 56 -> 4;
            case 57 -> 57;
            case 58 -> 24;
            case 59 -> 44;
            case 60 -> 6;
            case 61 -> 13;
            case 62 -> 3;
            default -> 48;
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
        ListView$2.f[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = d;
        d[0] = "-*l]\rA10n\u0001\u0017U!3%\u0010\u0013]'6\u007f]\u001eD+v~\u001aQC+6o\u001c\b\u001a41n\u0004Qx++\u007f%\u0016Q5";
        objectArray[1] = "flg1SXmcv~.@~d\u007f7";
        objectArray[2] = "!?8X[G=%:\u0004AS-&q\u0015E[+#+XHB'c*\u001f\u0007E'#;\u0019^\u001c8$:\u0001\u0007~'>+ @W9i\u001c\u0019EG##";
        objectArray[3] = "L\u0004ieUXP\u001ek9OL@\u001d (H_FX}.SYJ\u0018iekDP\u0002].SYJ\u0018i";
        objectArray[4] = ".*\u000eC\u001cq%%\u001f\f}\u007f..\u001bV";
        objectArray[5] = "\u0017:\u0001\u0001j\"b\u001a\n\u000e{m\u001f\u0002\u0019\tr$w";
        objectArray[6] = Void.TYPE;
        ListView$2.f[6] = "java/lang/Void";
        objectArray[7] = ")/q\u001aF\u001455sF\\\u0000%68WX\b#3b\u001a]\f618\u0535";
        objectArray[8] = "-_dI>-1Ef\u0015$9!F-\u0004#*'\u0003p\u00028,+CdI\u001f=6Yj\t+";
        objectArray[9] = "\u0016`\u0015rJC\nz\u0017.PW\u001ay\\?T_\u001c|\u0006rQ[\t~\\\u027f";
        objectArray[10] = "\u000bZc]x\u000b\u0017@a\u0001b\u001f\u0007C*\u0010f\u0017\u0001Fp]c\u0013\u0014D*\u041c";
        objectArray[11] = "&\u0011zc\u000b\u0004q\u0014e7h\u0531\u001bA83\u0001\u0017!No&\u001ah";
        objectArray[12] = "\u001f4yig{\u00026|\u0005\u007f*\u0017\u0014\"ak#\u001d_|5.>\u00181&byx{e|=g{F!%elF";
        objectArray[13] = "\u0018*\b,X=\u0012v\u0013wd2Oh%p\t8Or\u0014]\u0018!Xu\u0002i\u00180Y\u0014S$\u0014lCu\u001a*\u0019d\"/\t.Zg\u0018(\t%]]";
        objectArray[14] = "\u0000`Rr\b\n\u001dbW\u001e\u0002P\u001ew$o2P\u0000v\u000bxy\r]3\u001f#DI\u0004k\u0014\u001eE^\u001duWu\u0002YYvn";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "hdb#\u0010\u0004=mu}m\u019cV>g.\u0006\u0002of{\"\u0012";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListView$2.m(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ListView$2.d[n] = clazz = Class.forName(f[n]);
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
        Field field = ListView$2.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListView$2.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ListView$2.m(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$2.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$2.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$2.g(clazz3, string2, clazz2)) != null) {
                    ListView$2.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$2.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$2.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$2.n(329855477987161L, 0L);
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
        Method method = ListView$2.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListView$2.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ListView$2.m(l, l2);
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
                clazz3 = ListView$2.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$2.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$2.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$2.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$2.n(329855477987161L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$2.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$2.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$2.n(329855477987161L, 0L);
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
            if (c == 'K' || c == 'y' || c == '\u00c2' || c == '\u00a3') {
                field = ListView$2.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListView$2.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListView$2.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListView$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$2.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

