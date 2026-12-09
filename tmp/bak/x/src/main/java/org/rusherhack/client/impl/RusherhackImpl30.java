/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class RusherhackImpl30
extends PanelItemBaseImpl {
    public final Timer method40;
    public int field149;
    private static String[] field241;
    private static final long c;
    private static final Object[] J;
    private static final String[] K;

    public RusherhackImpl30(PanelBase<?> panelBase, PanelItemBaseImpl c_007646) {
        long l = c ^ 0x17CB271EB517L;
        RusherhackImpl30 c_86E016 = c_0076462;
        PanelItemBaseImpl c_0076462 = c_007646;
        c_007646 = c_86E016;
        c_007646(panelBase, c_0076462);
        ((RusherhackImpl30)c_007646).field149 = 2 & 5;
        PanelItemBaseImpl c_0076463 = c_007646;
        ((RusherhackImpl30)c_007646).method40 = new Timer();
    }

    public Color field71(boolean bl) {
        long l = c ^ 0x1B189F55D6E7L;
        RusherhackImpl30 c_86E016 = color;
        Color color = ThemeBaseImpl.field614.getPrimaryColor();
        try {
            if (bl) {
                return color.darker();
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl30.d(class_1512);
        }
        return color;
    }

    public int field581(double d, double d2) {
        RusherhackImpl30 c_86E016;
        long l = c ^ 0xE7D1CF35C95L;
        RusherhackImpl30 c_86E0162 = c_86E016 = this;
        int n = c_86E0162.field71(c_86E0162.field339(d, d2)).getRGB();
        return ColorUtils.interpolateColor(c_86E0162.field149, n, 0.3f);
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = c ^ 0x52B512A09E2EL;
        RusherhackImpl30 c_86E016 = object2;
        Object object2 = object;
        Object object3 = object = c_86E016;
        super.render((RenderContext)object2, d, d2);
        ((RusherhackImpl30)object3).string79(d, d2);
    }

    public void string79(double d, double d2) {
        long l = c ^ 0x5235B9D2108BL;
        RusherhackImpl30.g("\u00dd", (Object)RusherhackImpl30.g("\u00dd", (Object)RusherhackImpl30.g("\u00dd", (Object)this, (long)2878722797104906518L, (long)l), (long)2877944508878095142L, (long)l), (Object)RusherhackImpl30.g("\u00dd", (Object)this, (long)2878619056771775583L, (long)l), (double)2.0, (double)2.0, (int)-1, (long)2878349051630861807L, (long)l);
    }

    public abstract String string124();

    public static void field639(String[] stringArray) {
        field241 = stringArray;
    }

    public static String[] field213() {
        return field241;
    }

    static {
        c = RusherhackImpl47.a(-4214445238379419956L, -7599498088920011816L, MethodHandles.lookup().lookupClass()).a(61384215050560L);
        long l = c ^ 0x753E819AA929L;
        J = new Object[34];
        K = new String[34];
        RusherhackImpl30.f();
        if (RusherhackImpl30.field213() != null) {
            RusherhackImpl30.g("\u00f1", (Object)new String[1], (long)-7038440087249299967L, (long)l);
        }
    }

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (K[n3] != null) {
            return n3;
        }
        Object object = J[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 46;
            case 1 -> 43;
            case 2 -> 13;
            case 3 -> 22;
            case 4 -> 52;
            case 5 -> 58;
            case 6 -> 25;
            case 7 -> 14;
            case 8 -> 6;
            case 9 -> 28;
            case 10 -> 16;
            case 11 -> 0;
            case 12 -> 57;
            case 13 -> 35;
            case 14 -> 54;
            case 15 -> 31;
            case 16 -> 30;
            case 17 -> 10;
            case 18 -> 27;
            case 19 -> 11;
            case 20 -> 36;
            case 21 -> 19;
            case 22 -> 21;
            case 23 -> 63;
            case 24 -> 23;
            case 25 -> 32;
            case 26 -> 1;
            case 27 -> 7;
            case 28 -> 50;
            case 29 -> 33;
            case 30 -> 8;
            case 31 -> 51;
            case 32 -> 9;
            case 33 -> 5;
            case 34 -> 44;
            case 35 -> 62;
            case 36 -> 12;
            case 37 -> 26;
            case 38 -> 55;
            case 39 -> 49;
            case 40 -> 29;
            case 41 -> 2;
            case 42 -> 41;
            case 43 -> 45;
            case 44 -> 61;
            case 45 -> 40;
            case 46 -> 20;
            case 47 -> 42;
            case 48 -> 38;
            case 49 -> 24;
            case 50 -> 17;
            case 51 -> 47;
            case 52 -> 3;
            case 53 -> 53;
            case 54 -> 39;
            case 55 -> 56;
            case 56 -> 48;
            case 57 -> 34;
            case 58 -> 18;
            case 59 -> 59;
            case 60 -> 60;
            case 61 -> 4;
            case 62 -> 15;
            default -> 37;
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
        RusherhackImpl30.K[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = J;
        J[0] = "IY2s\f\u0006UC0/\u0016\u0012E@{>\u0012\u001aCE!s\u0017\u001eVG{\u027f";
        objectArray[1] = Double.TYPE;
        RusherhackImpl30.K[1] = "java/lang/Double";
        objectArray[2] = Void.TYPE;
        RusherhackImpl30.K[2] = "java/lang/Void";
        objectArray[3] = Integer.TYPE;
        RusherhackImpl30.K[3] = "java/lang/Integer";
        objectArray[4] = "/\u0015\\3lO3\u000f^ov[#\f\u0015~rS%\tO3wW0\u000b\u0015\u0140";
        objectArray[5] = Boolean.TYPE;
        RusherhackImpl30.K[5] = "java/lang/Boolean";
        objectArray[6] = "p~_{6emk\u0007Ywhum";
        objectArray[7] = "CgV?\nq_}Tc\u0010eO~\u001fr\u0017vI;De\u0011h_;r~\u0014k^@Ex\u0014w";
        objectArray[8] = "T\u0011\u0016xax_\u001e\u00077\u001c`L\u0019\u000e~";
        objectArray[9] = "\f\u0007p\u007f`^\u0010\u001dr#zJ\u0000\u001e92~B\u0006\u001bc\u007fs[\n[b8<[\u0002\u001br=<{\u0002\u001br=[_\u0006\u0018U0aN";
        objectArray[10] = "gQ|QM[{K~\rWOkH5\u001cSGmMoQ^^a\rn\u0016\u0011^iM~\u0013\u0011~iM~\u0013}O{F";
        objectArray[11] = "9K\u007fX\u001dI%Q}\u0004\u0007]5R6\u0015\u0003U3WlX\u000eL?\u0017j\u0013\u0001X3K6\u0010\u0000R\"\u0017Q0\u0000R\"k}\u0018\u000bY$\\j";
        objectArray[12] = "C\u0001\u0002\u0010c\u00186!\t\u001frWK9\u001a\u0018{\u001e#";
        objectArray[13] = "ODTX\u001d\u0013:d_W\f\\G|LP\u0005\u0015/";
        objectArray[14] = ">z-Czy\"`/\u001f`m2cd\u000ede4f>Caa!dd\u0529";
        objectArray[15] = "J.bHB\u0012J.u\u0014N\u001dPeu\nN\bW\u0014'S\u001e";
        objectArray[16] = "t{[\u001a%\u0016haYF?\u0002xb\u0012W;\n~gH\u001a6\u0013r'I]y\u0017slQQy7slQQ\u0015\u0002hl";
        objectArray[17] = "L88\u0010a\tG7)_\u0000\u0007L<-\u0005";
        objectArray[18] = "^:[z\\eCeL\u001c\u04b1\u0015\u0007bH$XhFj@##";
        objectArray[19] = "\b\trh\u0013lOU3ckr]\u0010(o\u0011\u001e\b\trh\u0013lOU3ck";
        objectArray[20] = "\u0015-}\u0000\u001c6[ozC&&F/@\u0015@$OS'E\u0019p\u0012iy\u0018T4+";
        objectArray[21] = "4[3*\b\u001d)\u0004$L\u01f8mj\u000031I\u001d`\u0004sv";
        objectArray[22] = ";w\t;P\u0015i?\u0006f;\u0300\u0000t\u0007`U\u0010c=O1^\u007f9|\u000b3T\u001cp4Z8;Dy\"Z'@\u001dn7\t]";
        objectArray[23] = "]\u0005\u0017\u0004Q;\u001aYV\u000f)&\f\u001at!cI[\u0000P\u0013\u00179Q\u0004\u0010T)";
        objectArray[24] = "*bLSg-7=[5\u0595]\u007f;\fQc%(.\u0002W\u0018d0\"B^r/,!\\5";
        objectArray[25] = "]\n6t&,\u000fK3dB\u051b4]a}\"%Y\u000f x2";
        objectArray[26] = "8EBL#!aRGB\u0012|cU\u0017Rjza@\u0006EYzaN\u0000(({{TDX\"\u007f;\u0013z\u0012tcx\u0017\n\u0018p#?)C\u0019/sjJ\nQ~x\u0005\u0013\u001cVo#u\u0019\u0018\u0016(\u001d";
        objectArray[27] = "w`<\b\u000bs)=qL2&%%MVT5\u00124e]_3%#\u0003\u000eK3#2xC\u000b78Y";
        objectArray[28] = "\u001ateY\u001f`\u0007+r?\f\u0010\u00178\"\u0002\u001c)O0jQ`y\u000fp&CY!\u00078u?";
        objectArray[29] = "RcDa\u0019Q\u0001pGe|BUvue\u001dHQp\\T\u001bI_p-#\u001f\u0014Rr_dCUY\n";
        objectArray[30] = "#&#sk\u001enf'h\u0000\tf6&C|\u001f}96\u0018=\u0000qg\"e|\by`Y!1Xr0:hy\ty_`)=\u000bs<)al\u0000\u001ce?f}[lo;&:e%ndvo\u0006l&5}\u0000";
        objectArray[31] = "\u000bU\u0003|xc\u0016\n\u0014\u001a\u01fa\u0013^\fC~|k\t\u0019Mx\u0007";
        objectArray[32] = ")\u001e?eYl4A(\u0003\u038e\u001ct\u0012|mI\u007f=Z-f&%|\u001e/lEl4O$\u0003\u001fb0S*iT~3MA";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "J#\t8-^W|\u001e^\u0155.\u0015g\u00182(ULp\raR\u0012M'\u001d& U\u0011f\u0016^";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl30.q(l, l2);
            object = J[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl30.J[n] = clazz = Class.forName(K[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl30.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl30.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = RusherhackImpl30.q(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            String string = K[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl30.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl30.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl30.i(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl30.J[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl30.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl30.J[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl30.r(1255915779307526L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl30.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl30.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = RusherhackImpl30.q(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = K[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl30.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl30.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl30.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl30.J[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl30.r(1255915779307526L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl30.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl30.J[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl30.r(1255915779307526L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ee' || c == '\u00c1' || c == '\u00d2' || c == 's') {
                field = RusherhackImpl30.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl30.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl30.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl30.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

