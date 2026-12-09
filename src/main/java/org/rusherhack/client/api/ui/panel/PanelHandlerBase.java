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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class PanelHandlerBase<T extends ElementBase>
extends ElementHandlerBase<T> {
    public final List<T> panels;
    private static final long b = RusherhackImpl47.a(4265221697717089796L, 5019185437763422081L, MethodHandles.lookup().lookupClass()).a(114631223805237L);
    private static final Object[] m = new Object[12];
    private static final String[] p = new String[12];

    public abstract T createPanel(String var1);

    @Override
    public List<T> getElements() {
        long l = b ^ 0x580FFF6EAAABL;
        return this.panels;
    }

    public void addPanel(T object) {
        long l = b ^ 0x39CA4D4057EEL;
        PanelHandlerBase panelHandlerBase = panelHandlerBase2;
        PanelHandlerBase<T> panelHandlerBase2 = object;
        object = panelHandlerBase;
        ((PanelHandlerBase)object).panels.add(panelHandlerBase2);
    }

    public PanelHandlerBase(boolean bl) {
        super(bl);
        boolean bl2 = bl;
        PanelHandlerBase panelHandlerBase = this;
        PanelHandlerBase panelHandlerBase2 = panelHandlerBase;
        panelHandlerBase2.panels = new ArrayList<T>();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0xBA4D94B739L;
        return RusherHackAPI.fonts().getClickGuiFontRenderer();
    }

    @Override
    public void moveElementToTop(T object) {
        long l = b ^ 0x707D11F96F09L;
        PanelHandlerBase panelHandlerBase = panelHandlerBase2;
        PanelHandlerBase<T> panelHandlerBase2 = object;
        object = panelHandlerBase;
        ((PanelHandlerBase)object).panels.remove(panelHandlerBase2);
        ((PanelHandlerBase)object).panels.add(panelHandlerBase2);
    }

    static {
        PanelHandlerBase.c();
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 24;
            case 2 -> 9;
            case 3 -> 6;
            case 4 -> 52;
            case 5 -> 2;
            case 6 -> 61;
            case 7 -> 41;
            case 8 -> 26;
            case 9 -> 28;
            case 10 -> 13;
            case 11 -> 16;
            case 12 -> 0;
            case 13 -> 46;
            case 14 -> 54;
            case 15 -> 8;
            case 16 -> 39;
            case 17 -> 59;
            case 18 -> 3;
            case 19 -> 56;
            case 20 -> 47;
            case 21 -> 38;
            case 22 -> 37;
            case 23 -> 20;
            case 24 -> 30;
            case 25 -> 40;
            case 26 -> 17;
            case 27 -> 15;
            case 28 -> 51;
            case 29 -> 53;
            case 30 -> 55;
            case 31 -> 34;
            case 32 -> 50;
            case 33 -> 43;
            case 34 -> 33;
            case 35 -> 36;
            case 36 -> 4;
            case 37 -> 19;
            case 38 -> 18;
            case 39 -> 60;
            case 40 -> 1;
            case 41 -> 48;
            case 42 -> 58;
            case 43 -> 29;
            case 44 -> 12;
            case 45 -> 21;
            case 46 -> 22;
            case 47 -> 35;
            case 48 -> 31;
            case 49 -> 44;
            case 50 -> 57;
            case 51 -> 23;
            case 52 -> 45;
            case 53 -> 42;
            case 54 -> 49;
            case 55 -> 25;
            case 56 -> 62;
            case 57 -> 32;
            case 58 -> 7;
            case 59 -> 5;
            case 60 -> 11;
            case 61 -> 27;
            case 62 -> 63;
            default -> 10;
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
        PanelHandlerBase.p[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\u0016\u000e0%Xf\n\u00142yBr\u001a\u0017yhFz\u001c\u0012#%Kc\u0010R\"b\u0004c\u0018\u00122g\u0004C\u0018\u00122gbr\u0017\u0018;nXQ\u0018\u000f2";
        objectArray[1] = "}f\u001e\u0018x cn\u0004W\u001a<ds";
        objectArray[2] = "\u0002s'\u000bmy\t|6D\fw\u0002w2\u001e";
        objectArray[3] = Boolean.TYPE;
        PanelHandlerBase.p[3] = "java/lang/Boolean";
        objectArray[4] = "ec*{\u001a'yy('\u00003izc6\u0004;o\u007f9{\t\"c?>,\u001b&o|c\u0013\u0007<~b";
        objectArray[5] = "\u001eMC9[=\u0002WAeA)\u0012T\ntE!\u0014QP9H8\u0018\u0011VrG,\u0014M\nqF&\u0005\u0011mQF&\u0005mAyM-\u0003ZV";
        objectArray[6] = "t3Ra\u0001\u0007h)P=\u001b\u0013x*\u001b,\u001f\u001b~/Aa\u0012\u0002rog:\u0000\u001a~3}.\u0010\u0019Z\u0011|";
        objectArray[7] = "\u0000\nc{l]DA\u001ffxDVUd\u001e(\u0018\u0001[{\"aM^K";
        objectArray[8] = "}TBgY\u00124\u0001\u001dw=G(\u0002x4AQ/\u0004\u0016=R\u0013>nBo]Q#P\u0006t_AD";
        objectArray[9] = "7B\rGq\u0012d[GM\u0012M`E|BsInvJG\\EkEmKtN`CZ\\\u0012\u0019kRM\u0017v[uY\f&";
        objectArray[10] = "\u0006\bWX~rO]\bH\u001a4RW\nLwN\u0006N\u0012Yp \u000f]PH\u001at]R\u0012U$0FP\u00022";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "qgkRm\n&10\u0010\u0003\r*l/V\u0003Y602N3\n/z8-";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PanelHandlerBase.m(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                PanelHandlerBase.m[n] = clazz = Class.forName(p[n]);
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
        Field field = PanelHandlerBase.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PanelHandlerBase.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = PanelHandlerBase.m(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = PanelHandlerBase.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PanelHandlerBase.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PanelHandlerBase.g(clazz3, string2, clazz2)) != null) {
                    PanelHandlerBase.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PanelHandlerBase.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PanelHandlerBase.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PanelHandlerBase.n(185906609340111L, 0L);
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
        Method method = PanelHandlerBase.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PanelHandlerBase.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = PanelHandlerBase.m(l, l2);
        Object object = m[n];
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
                clazz3 = PanelHandlerBase.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PanelHandlerBase.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PanelHandlerBase.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        PanelHandlerBase.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PanelHandlerBase.n(185906609340111L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PanelHandlerBase.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PanelHandlerBase.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PanelHandlerBase.n(185906609340111L, 0L);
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
            if (c == '\u00d9' || c == '\u00fe' || c == '\u00f4' || c == '\u00a5') {
                field = PanelHandlerBase.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PanelHandlerBase.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PanelHandlerBase.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PanelHandlerBase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

