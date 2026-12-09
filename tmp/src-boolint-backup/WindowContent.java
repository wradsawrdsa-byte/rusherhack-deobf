/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.local.LocalAccess;

public abstract class WindowContent
implements IClickable,
ITypeable,
IScrollable,
ITickable {
    public double y;
    public final Window window;
    public double x;
    public List<ContextAction> contextMenu;
    private static int[] decrypt5;
    private static final long b;
    private static final Object[] n;
    private static final String[] o;

    public abstract void renderContent(double var1, double var3, WindowView var5);

    public List<ContextAction> getContextMenu() {
        long l = b ^ 0x59F043129BEFL;
        return this.contextMenu;
    }

    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x1ADF68627071L;
        return this.window.getFontRenderer();
    }

    public IRenderer2D getRenderer() {
        long l = b ^ 0x5115550E0F16L;
        return this.window.getRenderer();
    }

    public void unfocus() {
    }

    public double getX() {
        long l = b ^ 0x5A2FF1157D97L;
        return this.x;
    }

    public WindowContent(Window iScrollable) {
        long l = b ^ 0x643C3C24D325L;
        WindowContent windowContent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = windowContent;
        IScrollable iScrollable3 = iScrollable;
        ((WindowContent)iScrollable).contextMenu = new ArrayList<ContextAction>();
        ((WindowContent)iScrollable).window = iScrollable2;
    }

    public abstract double getHeight();

    public Window getWindow() {
        long l = b ^ 0x3A6531DF50DAL;
        return this.window;
    }

    public double getY() {
        long l = b ^ 0x3B215CCC6007L;
        return this.y;
    }

    public double setX(double d) {
        long l = b ^ 0x797296B85A14L;
        this.x = d;
        return this.x;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        int n;
        block25: {
            block26: {
                long l = b ^ 0x39BCE7B27DABL;
                int[] nArray = WindowContent.invoke36();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n = this.window.isHovered(d, d2);
                                                        if (nArray != null) break block25;
                                                        if (n != 0) {
                                                        }
                                                        break block26;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw WindowContent.d(class_1512);
                                                    }
                                                    double d3 = d - this.x;
                                                    n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                                    if (nArray != null) break block25;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw WindowContent.d(class_1513);
                                                }
                                                if (n >= 0) {
                                                }
                                                break block26;
                                            }
                                            catch (class_151 class_1514) {
                                                throw WindowContent.d(class_1514);
                                            }
                                            double d4 = d - (this.x + this.getWidth());
                                            n = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                            if (nArray != null) break block25;
                                        }
                                        catch (class_151 class_1515) {
                                            throw WindowContent.d(class_1515);
                                        }
                                        if (n <= 0) {
                                        }
                                        break block26;
                                    }
                                    catch (class_151 class_1516) {
                                        throw WindowContent.d(class_1516);
                                    }
                                    double d5 = d2 - this.y;
                                    n = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                    if (nArray != null) break block25;
                                }
                                catch (class_151 class_1517) {
                                    throw WindowContent.d(class_1517);
                                }
                                if (n >= 0) {
                                }
                                break block26;
                            }
                            catch (class_151 class_1518) {
                                throw WindowContent.d(class_1518);
                            }
                            double d6 = d2 - (this.y + this.getHeight());
                            n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                            if (nArray != null) break block25;
                        }
                        catch (class_151 class_1519) {
                            throw WindowContent.d(class_1519);
                        }
                        if (n <= 0) {
                        }
                        break block26;
                    }
                    catch (class_151 class_15110) {
                        throw WindowContent.d(class_15110);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_15111) {
                    throw WindowContent.d(class_15111);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public abstract double getWidth();

    public double setY(double d) {
        long l = b ^ 0xA73D64838A5L;
        this.y = d;
        return this.y;
    }

    public void setContextMenu(List<ContextAction> object) {
        long l = b ^ 0xD5C6DC60BACL;
        WindowContent windowContent = object2;
        Object object2 = object;
        object = windowContent;
        ((WindowContent)object).contextMenu = object2;
    }

    public static void string84(int[] nArray) {
        decrypt5 = nArray;
    }

    public static int[] invoke36() {
        return decrypt5;
    }

    static {
        b = RusherhackImpl47.a(-5859873555009412700L, 8502644271663046857L, MethodHandles.lookup().lookupClass()).a(149070825356666L);
        long l = b ^ 0x65EA7F79DF27L;
        n = new Object[24];
        o = new String[24];
        WindowContent.a();
        if (WindowContent.invoke36() != null) {
            WindowContent.c("$", (Object)new int[3], (long)-203563821525826300L, (long)l);
        }
    }

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = WindowContent.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 49;
            case 2 -> 63;
            case 3 -> 34;
            case 4 -> 38;
            case 5 -> 6;
            case 6 -> 41;
            case 7 -> 57;
            case 8 -> 14;
            case 9 -> 19;
            case 10 -> 62;
            case 11 -> 47;
            case 12 -> 10;
            case 13 -> 26;
            case 14 -> 23;
            case 15 -> 43;
            case 16 -> 15;
            case 17 -> 1;
            case 18 -> 18;
            case 19 -> 5;
            case 20 -> 46;
            case 21 -> 22;
            case 22 -> 3;
            case 23 -> 44;
            case 24 -> 11;
            case 25 -> 13;
            case 26 -> 35;
            case 27 -> 12;
            case 28 -> 16;
            case 29 -> 45;
            case 30 -> 2;
            case 31 -> 54;
            case 32 -> 61;
            case 33 -> 0;
            case 34 -> 17;
            case 35 -> 39;
            case 36 -> 53;
            case 37 -> 58;
            case 38 -> 9;
            case 39 -> 48;
            case 40 -> 29;
            case 41 -> 36;
            case 42 -> 40;
            case 43 -> 32;
            case 44 -> 55;
            case 45 -> 30;
            case 46 -> 31;
            case 47 -> 8;
            case 48 -> 25;
            case 49 -> 20;
            case 50 -> 21;
            case 51 -> 50;
            case 52 -> 33;
            case 53 -> 42;
            case 54 -> 56;
            case 55 -> 51;
            case 56 -> 28;
            case 57 -> 24;
            case 58 -> 59;
            case 59 -> 7;
            case 60 -> 52;
            case 61 -> 27;
            case 62 -> 37;
            default -> 60;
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
        WindowContent.o[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = n;
        n[0] = "R'/hOhN=-4U|^>f%QtX;<h\\mT{.#\\iH'-hJtS1'1\u0013JT;,)J";
        objectArray[1] = Double.TYPE;
        WindowContent.o[1] = "java/lang/Double";
        objectArray[2] = Boolean.TYPE;
        WindowContent.o[2] = "java/lang/Boolean";
        objectArray[3] = "SR\u000f;\u000f{OH\rg\u0015o_KFv\u0011gYN\u001c;\u001c~U\u000e\u001d|SyUN\fz\n _O\u0006a\u0018`H\u000e?|\u0013jSW+z\u0013zYN\u001c";
        objectArray[4] = "\u001aZMlT+\u001aZZ0X$\u0000\u0011Z.X1\u0007`\bw\b";
        objectArray[5] = "KU";
        objectArray[6] = "k\u001bX>Dqu\u0013Bq&mr\u000e";
        objectArray[7] = "F`t\u0012UaZzvNOuJy=_K}L|g\u0012Fd@<aYIpL`=uuqGvvNBf\u001bV";
        objectArray[8] = "w\u0012";
        objectArray[9] = Void.TYPE;
        WindowContent.o[9] = "java/lang/Void";
        objectArray[10] = "@C\\\u00139D\\Y^O#PLZ\u0015^'XJ_O\u0013*AF\u001fIX%UJC\u0015[$_[\u001fr{$_[c^S/T]TI";
        objectArray[11] = "\u001f\u001d/Nq(\u0014\u0012>\u0001\u0010&\u001f\u0019:[";
        objectArray[12] = "4eyH\u001d(\u007fy@TZ\u000e(g-OL\"O |K\\/\"t?\r\u0018Nv%>H@#\"fx\f!w5!.WH>#t15";
        objectArray[13] = "eN7V\u0017K:_-C{[_\u001boT\u0006J2O,\u0012B";
        objectArray[14] = "8nN\u0018\u000eVg\u007fT\rbIcdF\u0003\u001d6y~\u0013\u0019^P2b";
        objectArray[15] = "] 3\"\u0001*\u0016<\n0P0h;l#g!@0g%P6&c;>^s\u001a5t?QL";
        objectArray[16] = "\u000b\u0010DO\u0019]T\u0001^ZuQ1G\u0011X\u0004D\u0000EN\u0003\u0005=\nMKB\f\f\b\u0012\u0010Cu";
        objectArray[17] = "]`Gn51\u0002q]{Y>\np|s5-\u0007\f\u001a.',\u0006aNmahg";
        objectArray[18] = "\fO\n^rQS^\u0010K\u001e@6\u001aR\\cP[N\u0011\u001a'";
        objectArray[19] = "juZ[P\u00185d@N<\u03cfP$@@N\u00192|]V\u0004xn}RFQG7'L\u001e<";
        objectArray[20] = "#w\nb8\u0007|f\u0010wT\btg.s5\bygn'h\u0019dz\u0003s+_ \u001b";
        objectArray[21] = "\u0015;V;r&J*L.\u001e-H1N*n:j:T:\u001ezIhK y9\u0010<\u000e";
        objectArray[22] = "\u0001\u007f|\u0019\u0000\nJcE\u000bQ\u0010 n#\bQ\u0016\u0017yEXC\u0013\u0001{(\u0019\r\r\u0015\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "QYO\\\u00188\u000eHUIt\u01bdk\bUG\u00069\tPHQLX";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowContent.a(l, l2);
            object = WindowContent.n[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowContent.n[n] = clazz = Class.forName(o[n]);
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
        Field field = WindowContent.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowContent.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WindowContent.a(l, l2);
        Object object = WindowContent.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContent.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContent.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContent.a(clazz3, string2, clazz2)) != null) {
                    WindowContent.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContent.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContent.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContent.b(819700726140287L, 0L);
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
        Method method = WindowContent.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowContent.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WindowContent.a(l, l2);
        Object object = WindowContent.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowContent.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContent.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContent.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContent.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContent.b(819700726140287L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContent.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContent.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContent.b(819700726140287L, 0L);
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
            if (c == '\u00da' || c == 'W' || c == '\u00f9' || c == 'G') {
                field = WindowContent.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowContent.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowContent.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/WindowContent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContent.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

