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
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.RusherhackImpl36;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl55;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$97
extends RusherhackImpl36 {
    private PanelBaseImpl method24;
    private static final long a = RusherhackImpl47.a(2297117606670590072L, -921159563007353151L, MethodHandles.lookup().lookupClass()).a(220739967776076L);
    private static final Object[] g = new Object[40];
    private static final String[] k = new String[40];

    @Override
    public void field463() {
        Rusherhack$97 c_8C03A7;
        long l;
        block8: {
            PanelHandlerBase<?> panelHandlerBase;
            block7: {
                PanelHandlerBase<?> panelHandlerBase2;
                l = a ^ 0x6895F8A35ECL;
                c_8C03A7 = iRenderable2D;
                int[] nArray = RusherhackImpl24.l();
                Rusherhack$97 c_8C03A72 = c_8C03A7;
                c_8C03A72.method24.setVisible(c_8C03A72.method24.isHidden());
                int[] nArray2 = nArray;
                panelHandlerBase = panelHandlerBase2 = RusherhackImpl49.field381.invoke130().getClickGuiHandler();
                try {
                    try {
                        if (nArray2 == null) break block7;
                        if (!(panelHandlerBase instanceof RusherhackImpl32)) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$97.a(class_1512);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$97.a(class_1513);
                }
            }
            IRenderable2D iRenderable2D = (RusherhackImpl32)panelHandlerBase;
            ((PanelHandlerBase)iRenderable2D).moveElementToTop((ElementBase)c_8C03A7.method24);
        }
        Rusherhack$97 c_8C03A73 = c_8C03A7;
        c_8C03A73.method24.method18((4 ^ 5) != 0);
        float f = (float)Globals.mc.method_22683().method_4506() / 1080.0f;
        double d = (float)Globals.mc.method_22683().method_4489() / (2.0f * f);
        try {
            c_8C03A73.method24.setX(d / 2.0);
            c_8C03A73.method24.setY(20.0);
            if (Setting.string140()) {
                Rusherhack$97.c("\u00ef", (Object)new int[4], (long)3497605803247118495L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw Rusherhack$97.a(class_1514);
        }
    }

    @Override
    public String field282() {
        long l = a ^ 0x3B0342FC7F68L;
        return this.method24.getDisplayName();
    }

    public Rusherhack$97(RusherhackImpl55 c_F69EEA, PanelBaseImpl elementBase) {
        super(c_F69EEA);
        long l = a ^ 0x7BA587C74109L;
        Rusherhack$97 c_8C03A7 = elementBase2;
        ElementBase elementBase2 = elementBase;
        ElementBase elementBase3 = elementBase = c_8C03A7;
        ((Rusherhack$97)elementBase3).method24 = null;
        ((Rusherhack$97)elementBase3).method24 = elementBase2;
    }

    @Override
    public boolean field393() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x47A415FFA37BL;
                int[] nArray = RusherhackImpl24.l();
                try {
                    try {
                        bl = this.method24.isHidden();
                        if (nArray == null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$97.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$97.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    static {
        Rusherhack$97.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 28;
            case 2 -> 40;
            case 3 -> 23;
            case 4 -> 0;
            case 5 -> 59;
            case 6 -> 17;
            case 7 -> 11;
            case 8 -> 38;
            case 9 -> 42;
            case 10 -> 60;
            case 11 -> 39;
            case 12 -> 46;
            case 13 -> 49;
            case 14 -> 13;
            case 15 -> 24;
            case 16 -> 7;
            case 17 -> 16;
            case 18 -> 51;
            case 19 -> 6;
            case 20 -> 8;
            case 21 -> 20;
            case 22 -> 14;
            case 23 -> 50;
            case 24 -> 25;
            case 25 -> 62;
            case 26 -> 57;
            case 27 -> 29;
            case 28 -> 32;
            case 29 -> 3;
            case 30 -> 15;
            case 31 -> 37;
            case 32 -> 45;
            case 33 -> 47;
            case 34 -> 55;
            case 35 -> 19;
            case 36 -> 9;
            case 37 -> 58;
            case 38 -> 2;
            case 39 -> 27;
            case 40 -> 4;
            case 41 -> 12;
            case 42 -> 56;
            case 43 -> 34;
            case 44 -> 26;
            case 45 -> 10;
            case 46 -> 41;
            case 47 -> 33;
            case 48 -> 52;
            case 49 -> 35;
            case 50 -> 63;
            case 51 -> 44;
            case 52 -> 1;
            case 53 -> 18;
            case 54 -> 43;
            case 55 -> 61;
            case 56 -> 22;
            case 57 -> 36;
            case 58 -> 53;
            case 59 -> 30;
            case 60 -> 31;
            case 61 -> 54;
            case 62 -> 5;
            default -> 21;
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
        Rusherhack$97.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = g;
        g[0] = "OJ)0$\u0010SP+l>\u0004CS`}9\u0017E\u0016={\"\u0011IV)0\u0005\u0000TL'p1";
        objectArray[1] = Boolean.TYPE;
        Rusherhack$97.k[1] = "java/lang/Boolean";
        objectArray[2] = "k8\u000bf\u0015}k8\u001c:\u0019rqs\u001c$\u0019gv\u0002NxL%";
        objectArray[3] = Integer.TYPE;
        Rusherhack$97.k[3] = "java/lang/Integer";
        objectArray[4] = "l\u0013U\u0002\\vp\tW^Fb`\n\u001cOBjf\u000fF\u0002OsjOGE\u0000sb\u000fW@\u0000Sb\u000fW@lbp\u0004";
        objectArray[5] = Void.TYPE;
        Rusherhack$97.k[5] = "java/lang/Void";
        objectArray[6] = "\u0005H\f\u001bg]\u0019R\u000eG}I\tQEVyA\u000fT\u001f\u001b\u044a";
        objectArray[7] = "\u000b\u0000\u0019\f\u0011m\u0017\u001a\u001bP\u000by\u0007\u0019PA\u000fq\u0001\u001c\n\f\nu\u0014\u001eP\u0482";
        objectArray[8] = "\u0001-B?[|\u001d7@cAh\r4\u000brE`\u000b1Q?@d\u001e3\u000b\u027a";
        objectArray[9] = "\"\u0000}PV+>\u001a\u007f\fL?.\u00194\u001dH7(\u001cnPM3=\u001e4\u008e";
        objectArray[10] = "y)5n~ae372duu0|#`}s5&neyf7|\u0428";
        objectArray[11] = "M9";
        objectArray[12] = "r-\u001b,?\u001fn7\u0019p%\u000b~4Ra!\u0003x1\b,,\u001atq\tkc\u001a|1\u0019nc:|1\u0019n\u0005\u000bs;\u0010g?(|,\u0019";
        objectArray[13] = "B\nU6QE^\u0010WjKQN\u0013\u001c{OYH\u0016F6B@DVGq\ruA\u001d_}MDo\u0019A}";
        objectArray[14] = Double.TYPE;
        Rusherhack$97.k[14] = "java/lang/Double";
        objectArray[15] = "&A\u000eE:T&A\u0019\u00196[<\n\u0019\u00076N;{IZg";
        objectArray[16] = "#a\u0006t1\u0010#a\u0011(=\u001f9*\u00116=\n>[Com";
        objectArray[17] = ":1";
        objectArray[18] = "TWY^j8HM[\u0002p,XN\u0010\u0013t$^KJ^y=R\u000by\u001cw/ZIM";
        objectArray[19] = "#)\u0010@\u001e\u001d(&\u0001\u000fc\u0005;!\bF";
        objectArray[20] = "8\u0019YZ'&3\u0016H\u0015F(8\u001dLO";
        objectArray[21] = "\u000545A+\f\u001d%+3\u054drY3>\u0003u\nXc5UL";
        objectArray[22] = "\u00060g%\u000b\u001f\u0000\u007fa{2\u001aR=l\"^(\u0003}<t2E\u0000|t!H\u0003E=jE";
        objectArray[23] = "%yqe(\u0004g\"\u007fgM\u001as4Ac6\u0000t,r\u0002t\nrx&zuZy.\u001f96Z'%ph?]tH";
        objectArray[24] = "S2`0\t\u0015\u0017-v<t\u0545ojxjNJ\u00030n!\u001az";
        objectArray[25] = "%J\u000f\u0012\u0018\u0015#\u0005\tL!\u0010qG\u0004\u0015M\" \u0006\\L!O#\u0006\u001c\u0016[\tfG\u0002r";
        objectArray[26] = ".H}jI\u001b}A\u007f!r\u026f\u0013\u0014ci\u001e\f/W3\"\u0011";
        objectArray[27] = "k?\tY>\u000e8b\fP\u0004\u01cdTmS[t\u001dng\u0019\u001b|do}R\u001bi\u000b>tUH\u0004";
        objectArray[28] = "f\u0013-\u0017H#$H#\u0015-)0^\u000f\u0011V>9K26D#0\"/\u001fU(,Y$\b_9]";
        objectArray[29] = "\u0001X`16b\tCh}ZnVZd\u0001>fTIo0\u0006lmCqLko\rCxu07\u0001F\tw!0\bIf&(7[$";
        objectArray[30] = "yXav\nH\"\u0000ms{\n%@\f\u0011\u0012K5[ kC\u0000,\u0003]*\u0000JqQ2{\tM\"<";
        objectArray[31] = "2.\u001dM\"Qiv\u0011HS\u0013n6q*:R~-\\Pk\u0019gu!\u0011(S:'N@!TiJ";
        objectArray[32] = "\u0015\u0013\u001b\u001bQh\u0001FL[0l\u0011\u0001\u001cL\\^FGB\u001b\u000b\tE\f\u0017K\tiCC\u0011\u00150";
        objectArray[33] = "K\u0019:+S\u0002\bIq$5\u01f0uA +\u0005\u0007\r@p S>N\u0003p~XQ\u001f\nw-5";
        objectArray[34] = "\u00012]5V%[$\u0016af&P1'k\u0007\"^\u0002\u0011n& [!\bb\u001cI\r1\u0005r\n \u0005*\r>f";
        objectArray[35] = "_:n\u000b^\u007f\f3l@egb2!\u000b\u0018b\u001fiz\u0018U\u000e\bhc\u0004\tsS3pIe";
        objectArray[36] = "6V\u0004\u0005\u001a+e\u000b\u0001\f %\t\u0004^\u0007P83\u000e\u0014GXA";
        objectArray[37] = "]eu?\\<Y+;47=]\u0015n>PhWtzk\u0007(";
        objectArray[38] = "vdh!k\u00062{~-\u0016\u03a1J<k-}\u0014%xt;q";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "uu!;2X7./9W\\5\u0004.0;P(Dv7;\rw<wg0[N";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$97.m(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$97.g[n] = clazz = Class.forName(k[n]);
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
        Field field = Rusherhack$97.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$97.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$97.m(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$97.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$97.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$97.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$97.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$97.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$97.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$97.n(1459919426984049L, 0L);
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
        Method method = Rusherhack$97.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$97.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$97.m(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$97.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$97.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$97.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$97.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$97.n(1459919426984049L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$97.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$97.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$97.n(1459919426984049L, 0L);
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
            if (c == 'F' || c == 'y' || c == 't' || c == '\u00d1') {
                field = Rusherhack$97.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$97.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$97.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$97" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$97.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}

