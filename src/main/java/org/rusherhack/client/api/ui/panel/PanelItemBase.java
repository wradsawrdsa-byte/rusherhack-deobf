/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.panel;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class PanelItemBase<T extends IPanelItem>
implements IPanelItem {
    public final T parent;
    public final List<T> subItems;
    public final PanelBase<?> panel;
    private static int f;
    private static final long b;
    private static final Object[] F;
    private static final String[] G;

    public PanelBase<?> getPanel() {
        long l = b ^ 0x2F564695142AL;
        return this.panel;
    }

    public PanelItemBase(PanelBase<?> panelBase, T object) {
        PanelItemBase panelItemBase = panelItemBase2;
        PanelItemBase<T> panelItemBase2 = object;
        Object object2 = object = panelItemBase;
        Object object3 = object;
        ((PanelItemBase)object3).subItems = new ArrayList<T>();
        ((PanelItemBase)object2).panel = panelBase;
        ((PanelItemBase)object2).parent = panelItemBase2;
    }

    public List<T> getSubItemList() {
        long l = b ^ 0x464655EC62EL;
        return this.subItems;
    }

    public void addSubItem(T object) {
        long l = b ^ 0x745771604038L;
        PanelItemBase panelItemBase = panelItemBase2;
        PanelItemBase<T> panelItemBase2 = object;
        object = panelItemBase;
        ((PanelItemBase)object).subItems.add(panelItemBase2);
    }

    public T getParent() {
        long l = b ^ 0x549EEBE3AE29L;
        return this.parent;
    }

    public static void field148(int n) {
        f = n;
    }

    public static int invoke64() {
        return f;
    }

    public static int field413() {
        int n = PanelItemBase.invoke64();
        try {
            if (n == 0) {
                return 126;
            }
        }
        catch (class_151 class_1512) {
            throw PanelItemBase.c(class_1512);
        }
        return 0;
    }

    static {
        b = RusherhackImpl47.a(9208156886397955816L, -4813913003434861170L, MethodHandles.lookup().lookupClass()).a(148810267086583L);
        long l = b ^ 0x5DB3B6330C89L;
        F = new Object[14];
        G = new String[14];
        PanelItemBase.b();
        if (PanelItemBase.invoke64() == 0) {
            PanelItemBase.field148(26);
        }
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (G[n3] != null) {
            return n3;
        }
        Object object = F[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 6;
            case 2 -> 3;
            case 3 -> 47;
            case 4 -> 13;
            case 5 -> 56;
            case 6 -> 29;
            case 7 -> 14;
            case 8 -> 9;
            case 9 -> 26;
            case 10 -> 42;
            case 11 -> 23;
            case 12 -> 36;
            case 13 -> 61;
            case 14 -> 40;
            case 15 -> 52;
            case 16 -> 51;
            case 17 -> 7;
            case 18 -> 50;
            case 19 -> 11;
            case 20 -> 1;
            case 21 -> 38;
            case 22 -> 22;
            case 23 -> 24;
            case 24 -> 20;
            case 25 -> 5;
            case 26 -> 16;
            case 27 -> 10;
            case 28 -> 54;
            case 29 -> 31;
            case 30 -> 18;
            case 31 -> 39;
            case 32 -> 55;
            case 33 -> 48;
            case 34 -> 2;
            case 35 -> 28;
            case 36 -> 33;
            case 37 -> 4;
            case 38 -> 30;
            case 39 -> 15;
            case 40 -> 63;
            case 41 -> 41;
            case 42 -> 62;
            case 43 -> 43;
            case 44 -> 58;
            case 45 -> 12;
            case 46 -> 53;
            case 47 -> 34;
            case 48 -> 57;
            case 49 -> 32;
            case 50 -> 19;
            case 51 -> 25;
            case 52 -> 17;
            case 53 -> 60;
            case 54 -> 49;
            case 55 -> 35;
            case 56 -> 21;
            case 57 -> 45;
            case 58 -> 44;
            case 59 -> 46;
            case 60 -> 8;
            case 61 -> 59;
            case 62 -> 37;
            default -> 0;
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
        PanelItemBase.G[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = F;
        F[0] = "\t\u001d;t[\u0019\u0015\u00079(A\r\u0005\u0004r9E\u0005\u0003\u0001(tH\u001c\u000fA)3\u0007\u001c\u0007\u000196\u0007<\u0007\u000196`\u0018\u0003\u0002\u001e;Z\t";
        objectArray[1] = "6i;Vw.*s9\nm::pr\u001bi2<u(Vd+05)\u0011++8u9\u0014+\u0012\tz2\u001di\u0012-~1";
        objectArray[2] = "l\u0007e(hbr\u000f\u007fg\n~u\u0012";
        objectArray[3] = "PkD\u001cZc[dUS;mPoQ\t";
        objectArray[4] = Boolean.TYPE;
        PanelItemBase.G[4] = "java/lang/Boolean";
        objectArray[5] = "HW\u000eu*NTM\f)0ZDNG84RBK\u001du9KN\u000b\u001c2vKFK\f7vkFK\f7\u001aZT@";
        objectArray[6] = Integer.TYPE;
        PanelItemBase.G[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        PanelItemBase.G[7] = "java/lang/Void";
        objectArray[8] = "W\u0003vBM\u000eM?uWO\rQC\r\u0007\n\tI\u0005v\u0007R\u001cW";
        objectArray[9] = ">5nB22$\tmW,1:\t.X%d9pk\\w;";
        objectArray[10] = "L\u000e`7{i\u000fVe$\u0006y\u001a[\u001afkn\u000eVv%\u007f,L7 \"t|\u000eSelayv";
        objectArray[11] = "\u0011e\u0012^\u0015Q\u000bY\u02f9\"QD\r&\u0010[\u0010T\u00105i";
        objectArray[12] = "Kqd03*QM\u0191Lw?W2f56/J!\u001fqw)U2v}%<\u0017M";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "\"pP)Cw8LP(QX>!N.;#{6@(B`#3S";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PanelItemBase.e(l, l2);
            object = F[n];
            try {
                if (!(object instanceof String)) break block2;
                PanelItemBase.F[n] = clazz = Class.forName(G[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = PanelItemBase.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PanelItemBase.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = PanelItemBase.e(l, l2);
        Object object = F[n];
        if (object instanceof String) {
            String string = G[n];
            int n2 = string.indexOf(8);
            Class clazz = PanelItemBase.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PanelItemBase.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PanelItemBase.c(clazz3, string2, clazz2)) != null) {
                    PanelItemBase.F[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PanelItemBase.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PanelItemBase.F[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PanelItemBase.f(245100272159666L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PanelItemBase.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PanelItemBase.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = PanelItemBase.e(l, l2);
        Object object = F[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = G[n];
                int n3 = string2.indexOf(8);
                clazz3 = PanelItemBase.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PanelItemBase.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PanelItemBase.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        PanelItemBase.F[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PanelItemBase.f(245100272159666L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PanelItemBase.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PanelItemBase.F[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PanelItemBase.f(245100272159666L, 0L);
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
            if (c == 'A' || c == '\u00ca' || c == '\u00f9' || c == '\u00dd') {
                field = PanelItemBase.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PanelItemBase.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PanelItemBase.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelItemBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PanelItemBase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

