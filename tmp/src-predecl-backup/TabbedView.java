/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TabbedView
extends SimpleView {
    private WindowView field579;
    private static final long a = RusherhackImpl47.a(598159216516358346L, -540546433155496034L, MethodHandles.lookup().lookupClass()).a(168165457524747L);
    private static final Object[] c = new Object[26];
    private static final String[] f = new String[26];

    public void setActiveTabView(WindowView windowView) {
        long l = a ^ 0x1551F77DEFFFL;
        TabbedView tabbedView = windowView2;
        WindowView windowView2 = windowView;
        windowView = tabbedView;
        ((TabbedView)windowView).field579 = windowView2;
    }

    public double getTabViewHeight() {
        long l = a ^ 0x3C99402E8A1FL;
        return this.getHeight() - this.getPersistentContentHeight();
    }

    public double getPersistentContentHeight() {
        double d;
        block2: {
            TabbedView tabbedView;
            long l = a ^ 0x8A301DCB4DDL;
            boolean bl = WindowView.invoke59();
            TabbedView tabbedView2 = tabbedView = this;
            double d2 = tabbedView2.topPadding;
            Object object = this = tabbedView2.getContent().iterator();
            while (true) {
                if (!object.hasNext()) break;
                WindowContent windowContent = (WindowContent)this.next();
                d = d2 + (windowContent.getHeight() + tabbedView.contentPadding);
                if (bl) {
                    d2 = d;
                    object = this;
                    continue;
                }
                break block2;
                break;
            }
            d = d2;
        }
        return d;
    }

    public TabbedView(String string, Window window, List<WindowContent> object) {
        long l = a ^ 0x1CE9F6CE14F9L;
        TabbedView tabbedView = object2;
        Object object2 = object;
        object = tabbedView;
        ((TabbedView)object).field579 = null;
    }

    public List<WindowView> getTabs() {
        long l = a ^ 0x697AF72D674DL;
        TabbedView tabbedView = iterator;
        ArrayList<WindowView> arrayList = new ArrayList<WindowView>();
        Iterator<? extends WindowContent> iterator = tabbedView.contentList.iterator();
        boolean bl = WindowView.invoke24();
        while (true) {
            block4: {
                boolean bl2;
                if (!iterator.hasNext()) break;
                WindowContent windowContent = (WindowContent)iterator.next();
                try {
                    bl2 = windowContent instanceof WindowView;
                    if (!bl) {
                        if (!bl2) continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw TabbedView.a(class_1512);
                }
                bl2 = arrayList.add((WindowView)windowContent);
            }
            if (bl) break;
        }
        return arrayList;
    }

    public WindowView getActiveTabView() {
        long l = a ^ 0x3876E8EE4C35L;
        return this.field579;
    }

    @Override
    public double getLeftOffset() {
        return super.getLeftOffset();
    }

    public TabbedView(Window window, List<WindowContent> object) {
        long l = a ^ 0x36BE1E1FF643L;
        TabbedView tabbedView = object2;
        Object object2 = object;
        object = tabbedView;
        ((TabbedView)object).field579 = null;
    }

    @Override
    public void renderViewContent(double d, double d2) {
        super.renderViewContent(d, d2);
    }

    @Override
    public List<WindowContent> getContent() {
        long l = a ^ 0x23FC192BBE2FL;
        TabbedView tabbedView = this;
        ArrayList<WindowContent> arrayList = new ArrayList<WindowContent>();
        boolean bl = WindowView.invoke24();
        Object object = this = tabbedView.contentList.iterator();
        while (true) {
            block5: {
                boolean bl2;
                WindowContent windowContent;
                block6: {
                    if (!object.hasNext()) break;
                    windowContent = (WindowContent)this.next();
                    try {
                        try {
                            bl2 = windowContent instanceof WindowView;
                            if (bl) break block5;
                            if (!bl2) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw TabbedView.a(class_1512);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw TabbedView.a(class_1513);
                    }
                }
                bl2 = arrayList.add(windowContent);
            }
            object = this;
        }
        return arrayList;
    }

    @Override
    public double getTopOffset() {
        long l = a ^ 0x19FEA8C0AB2FL;
        return this.getTabViewHeight();
    }

    static {
        TabbedView.d();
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
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 1;
            case 2 -> 17;
            case 3 -> 3;
            case 4 -> 41;
            case 5 -> 20;
            case 6 -> 8;
            case 7 -> 14;
            case 8 -> 36;
            case 9 -> 9;
            case 10 -> 54;
            case 11 -> 48;
            case 12 -> 42;
            case 13 -> 21;
            case 14 -> 28;
            case 15 -> 23;
            case 16 -> 6;
            case 17 -> 4;
            case 18 -> 32;
            case 19 -> 44;
            case 20 -> 38;
            case 21 -> 51;
            case 22 -> 19;
            case 23 -> 59;
            case 24 -> 15;
            case 25 -> 37;
            case 26 -> 62;
            case 27 -> 22;
            case 28 -> 50;
            case 29 -> 7;
            case 30 -> 12;
            case 31 -> 39;
            case 32 -> 31;
            case 33 -> 55;
            case 34 -> 52;
            case 35 -> 5;
            case 36 -> 11;
            case 37 -> 35;
            case 38 -> 63;
            case 39 -> 27;
            case 40 -> 47;
            case 41 -> 61;
            case 42 -> 18;
            case 43 -> 43;
            case 44 -> 49;
            case 45 -> 16;
            case 46 -> 60;
            case 47 -> 58;
            case 48 -> 10;
            case 49 -> 13;
            case 50 -> 33;
            case 51 -> 26;
            case 52 -> 2;
            case 53 -> 46;
            case 54 -> 53;
            case 55 -> 25;
            case 56 -> 24;
            case 57 -> 40;
            case 58 -> 57;
            case 59 -> 56;
            case 60 -> 0;
            case 61 -> 29;
            case 62 -> 34;
            default -> 30;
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
        TabbedView.f[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = c;
        c[0] = "GVY\u001bU|[L[GOhKO\u0010VK`MJJ\u001bFyA\nK\\\t~AJZZP'^M[B\tZAINYB_AAI";
        objectArray[1] = Double.TYPE;
        TabbedView.f[1] = "java/lang/Double";
        objectArray[2] = "\u0007,&?05\u001b6$c*!\u000b5or.)\r05?#0\u0001p4xl7\u00010%~5n\u000b1/e'.\u001cp\u0016x,$\u0007)\u0002~,4\r05";
        objectArray[3] = " J\u001fRJ|>B\u0005\u001d-}/Y\bG\u000b{";
        objectArray[4] = "6\u001fAd)J=\u0010P+HD6\u001bTq";
        objectArray[5] = "?_?\u001b8N!W%TZR&J";
        objectArray[6] = "]\u0004U&\"\u001bA\u001eWz8\u000fQ\u001d\u001ck<\u0007W\u0018F&1\u001e[XGa~\u0019[\u0018Vg'@D\u001fW\u007f~9[\u0018Vg'8[\u0013E";
        objectArray[7] = Boolean.TYPE;
        TabbedView.f[7] = "java/lang/Boolean";
        objectArray[8] = "RQ\f\"\u0004qNK\u000e~\u001ee^HEo\u001amXM\u001f\"\u0017tT\r\u001eeXsTM\u000fc\u0001*KJ\u000e{XP\\A\ti\u0012RTF\u001c";
        objectArray[9] = "UKle=HUK{91GO\u0000{'1RHq)~a";
        objectArray[10] = "=\u0007k6N@mOdMNEbBd+YzmRe,CM\u0004BksNCuQ4<";
        objectArray[11] = "Yc\u007f%\u0004\u0010X}\u007fo5I\u000em\u0013/H@]qmk\u000b\u001f\b\u0001.uI]\u00121l~Z\u0010b";
        objectArray[12] = "7ez-HYvh77:\u0522\n)<5VVue\"qS";
        objectArray[13] = "R$\u0012|3/\n\"\u0013j\r8\u0005a5jl8\bau{oi\u0003|\u0004h0&h";
        objectArray[14] = "\twycTWEi=f%CRh|bCTqo{s%\u0013Wb0>\u0015\u0012Ibz";
        objectArray[15] = "[:\fR.\u0010\u0002lA@@H\fq\r\"zS\u0001>\u0001\\>\u0010^kq";
        objectArray[16] = "]P5\tOE\u0011Nq\f>U\fU\f\b_U\u0001UL\u0019\\\u0004\nH=\n\u0003Ka";
        objectArray[17] = "\u0011\u0010\u0010#\u000fOAX\u001fX\u0018JPq\u001b4\bLNFr$\u0006\u0013CH\u00037Y\\";
        objectArray[18] = "vG\u0018}G\u00127JUg5\u0003&K{u_2*ZX\\X\r$W[\u001cI\u000eu\\FmZQ:7";
        objectArray[19] = "\u001a,kH\u0011q\u001b2k\u0002  ]#}\u0011\\&[N=C]1Opd\u0015\u0010#!";
        objectArray[20] = "y8=ck%5&yf\u001a\u022fE|$sg*u>/`*Z";
        objectArray[21] = "}\u0011IljA<\u001c\u0004v\u0018P-\u001d=j~C-\u0007\n\r#],QG=\"C,\u001bv";
        objectArray[22] = ":,c8Ixcz.*'&ilX%W:\u0000*~4Z60hu'\u0017F";
        objectArray[23] = "DBXJ\u0011E\u0005O\u0015PcT\u0014N?F\u0019@\u0018I\u001bF\u0005G2U\u0001W\u000e]\u0005r\nJ\f[\u00052\u001bI]P\u0018C\b\u0016\u0012;";
        objectArray[24] = "\u001f\u0016T\u000b\u0010vS\b\u0010\u000ea\u0165#RM\u001b\u001cy\u0013\u0010F\bQ\t";
        Object[] objectArray2 = objectArray;
        objectArray[25] = ",q\u001f\u001dO\u000fm|R\u0007=\u0018\u0011?D\u0002Q\t)yN\u001bBq/e^\u0010EIioG\u0003=";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TabbedView.m(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                TabbedView.c[n] = clazz = Class.forName(f[n]);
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
        Field field = TabbedView.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TabbedView.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = TabbedView.m(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = TabbedView.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TabbedView.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TabbedView.g(clazz3, string2, clazz2)) != null) {
                    TabbedView.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TabbedView.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TabbedView.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TabbedView.n(289102687732775L, 0L);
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
        Method method = TabbedView.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TabbedView.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = TabbedView.m(l, l2);
        Object object = c[n];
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
                clazz3 = TabbedView.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TabbedView.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TabbedView.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        TabbedView.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TabbedView.n(289102687732775L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TabbedView.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TabbedView.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TabbedView.n(289102687732775L, 0L);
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
            if (c == 'f' || c == 'T' || c == 'w' || c == 'x') {
                field = TabbedView.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TabbedView.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TabbedView.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/TabbedView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TabbedView.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

