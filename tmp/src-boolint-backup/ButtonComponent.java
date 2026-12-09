/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class ButtonComponent
extends WindowContent
implements INamed {
    private boolean invoke27;
    private double field282;
    private Runnable field333;
    private Predicate<ButtonComponent> field534;
    private double field399;
    private String string37;
    private static final long a = RusherhackImpl47.a(1931723117609071720L, 2334479523905318119L, MethodHandles.lookup().lookupClass()).a(238975295354341L);
    private static final Object[] c = new Object[28];
    private static final String[] d = new String[28];

    @Override
    public double getHeight() {
        double d;
        double d2;
        block5: {
            block6: {
                long l = a ^ 0xEFC4E2B27BAL;
                int[] nArray = TextComponent.invoke8();
                try {
                    try {
                        d2 = this.field282;
                        d = 0.0;
                        if (nArray != null) break block5;
                        if (d2 > d) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ButtonComponent.a(class_1512);
                    }
                    return this.field282;
                }
                catch (class_151 class_1513) {
                    throw ButtonComponent.a(class_1513);
                }
            }
            d2 = this.getFontRenderer().getFontHeight();
            d = 3.0;
        }
        return d2 + d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onClick() {
        block9: {
            ButtonComponent buttonComponent;
            block10: {
                int[] nArray;
                block8: {
                    long l = a ^ 0x5D2C32282B8EL;
                    nArray = TextComponent.invoke8();
                    try {
                        try {
                            buttonComponent = this;
                            if (nArray != null) break block8;
                            if (buttonComponent.field333 == null) break block9;
                        }
                        catch (class_151 class_1512) {
                            throw ButtonComponent.a(class_1512);
                        }
                        buttonComponent = this;
                    }
                    catch (class_151 class_1513) {
                        throw ButtonComponent.a(class_1513);
                    }
                }
                try {
                    try {
                        if (nArray != null) break block10;
                        if (!buttonComponent.field534.test(this)) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw ButtonComponent.a(class_1514);
                    }
                    buttonComponent = this;
                }
                catch (class_151 class_1515) {
                    throw ButtonComponent.a(class_1515);
                }
            }
            buttonComponent.field333.run();
        }
    }

    public void setHeight(double d) {
        long l = a ^ 0x7D70AE1B76BFL;
        this.field282 = d;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        ButtonComponent buttonComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = buttonComponent;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ButtonComponent buttonComponent = this;
        return (2 & 5) != 0;
    }

    public ButtonComponent(Window window, String string, Runnable object) {
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
    }

    public void setPressed(boolean bl) {
        long l = a ^ 0x11AAE4A527BFL;
        boolean bl2 = bl;
        ButtonComponent buttonComponent = this;
        buttonComponent.invoke27 = bl2;
    }

    public boolean isEnabled() {
        long l = a ^ 0xB08F62F41A3L;
        return this.field534.test(this);
    }

    @Override
    public String getName() {
        long l = a ^ 0x2B1ACDF44296L;
        return this.string37;
    }

    public void setPredicate(Predicate<ButtonComponent> object) {
        Predicate<ButtonComponent> predicate;
        block2: {
            block3: {
                long l = a ^ 0x337B13D0967CL;
                int[] nArray = TextComponent.invoke8();
                ButtonComponent buttonComponent2 = predicate2;
                Predicate<ButtonComponent> predicate2 = object;
                object = buttonComponent2;
                try {
                    Object object2 = object;
                    predicate = predicate2;
                    if (nArray != null) break block2;
                    if (predicate != null) break block3;
                }
                catch (class_151 class_1512) {
                    throw ButtonComponent.a(class_1512);
                }
                predicate = buttonComponent -> (3 & 5) != 0;
                break block2;
            }
            predicate = predicate2;
        }
        ((ButtonComponent)object2).field534 = predicate;
    }

    public void setWidth(double d) {
        long l = a ^ 0x27C5B13A06AL;
        this.field399 = d;
    }

    public boolean isPressed() {
        long l = a ^ 0x217F56702DF0L;
        return this.invoke27;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (5 >> 3) != 0;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = a ^ 0x4A06F1CCEEAAL;
        int n2 = n;
        ButtonComponent buttonComponent = this;
        super.mouseReleased(d, d2, n2);
        buttonComponent.invoke27 = (3 ^ 3) != 0;
    }

    public ButtonComponent(Window window, String string, double d, double d2, Runnable object) {
        long l = a ^ 0x36CC9C46A88L;
        ButtonComponent buttonComponent2 = object2;
        Object object2 = object;
        object = buttonComponent2;
        ((ButtonComponent)object).field534 = null;
        Object object3 = object;
        Object object4 = object;
        ((ButtonComponent)object).invoke27 = 3 & 4;
        ((ButtonComponent)object4).string37 = string;
        ((ButtonComponent)object4).field399 = d;
        ((ButtonComponent)object3).field282 = d2;
        ((ButtonComponent)object3).field333 = object2;
    }

    public void setLabel(String object) {
        long l = a ^ 0x1CDA550D307L;
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object).string37 = object2;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block14: {
            block15: {
                long l = a ^ 0x427B4B4A06DEL;
                int[] nArray = TextComponent.invoke8();
                int n3 = n;
                ButtonComponent buttonComponent = this;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        n2 = buttonComponent.isHovered(d, d2);
                                        if (nArray != null) break block14;
                                        if (n2 == 0) break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ButtonComponent.a(class_1512);
                                    }
                                    n2 = n3;
                                    if (nArray != null) break block14;
                                }
                                catch (class_151 class_1513) {
                                    throw ButtonComponent.a(class_1513);
                                }
                                if (n2 == 0) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1514) {
                                throw ButtonComponent.a(class_1514);
                            }
                            n2 = buttonComponent.field534.test(buttonComponent) ? 1 : 0;
                            if (nArray != null) break block14;
                        }
                        catch (class_151 class_1515) {
                            throw ButtonComponent.a(class_1515);
                        }
                        if (n2 != 0) {
                        }
                        break block15;
                    }
                    catch (class_151 class_1516) {
                        throw ButtonComponent.a(class_1516);
                    }
                    buttonComponent.invoke27 = (5 >> 2) != 0;
                    buttonComponent.onClick();
                    return buttonComponent.invoke27;
                }
                catch (class_151 class_1517) {
                    throw ButtonComponent.a(class_1517);
                }
            }
            n2 = 0;
        }
        return n2 != 0;
    }

    public void setAction(Runnable object) {
        long l = a ^ 0x5CCC572AB6B7L;
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object).field333 = object2;
    }

    @Override
    public double getWidth() {
        double d;
        double d2;
        block5: {
            block6: {
                long l = a ^ 0x539DA02EAFA8L;
                int[] nArray = TextComponent.invoke8();
                try {
                    try {
                        d2 = this.field399;
                        d = 0.0;
                        if (nArray != null) break block5;
                        if (d2 > d) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ButtonComponent.a(class_1512);
                    }
                    return this.field399;
                }
                catch (class_151 class_1513) {
                    throw ButtonComponent.a(class_1513);
                }
            }
            d2 = this.getFontRenderer().getStringWidth(this.string37);
            d = 4.0;
        }
        return d2 + d;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ButtonComponent buttonComponent = this;
        return (5 >> 3) != 0;
    }

    static {
        ButtonComponent.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 3;
            case 2 -> 36;
            case 3 -> 13;
            case 4 -> 34;
            case 5 -> 27;
            case 6 -> 46;
            case 7 -> 29;
            case 8 -> 22;
            case 9 -> 43;
            case 10 -> 0;
            case 11 -> 54;
            case 12 -> 51;
            case 13 -> 7;
            case 14 -> 53;
            case 15 -> 24;
            case 16 -> 33;
            case 17 -> 58;
            case 18 -> 26;
            case 19 -> 10;
            case 20 -> 61;
            case 21 -> 40;
            case 22 -> 56;
            case 23 -> 55;
            case 24 -> 14;
            case 25 -> 52;
            case 26 -> 2;
            case 27 -> 8;
            case 28 -> 16;
            case 29 -> 5;
            case 30 -> 12;
            case 31 -> 41;
            case 32 -> 28;
            case 33 -> 21;
            case 34 -> 42;
            case 35 -> 9;
            case 36 -> 38;
            case 37 -> 20;
            case 38 -> 17;
            case 39 -> 11;
            case 40 -> 62;
            case 41 -> 1;
            case 42 -> 44;
            case 43 -> 23;
            case 44 -> 31;
            case 45 -> 37;
            case 46 -> 60;
            case 47 -> 19;
            case 48 -> 25;
            case 49 -> 39;
            case 50 -> 4;
            case 51 -> 15;
            case 52 -> 18;
            case 53 -> 48;
            case 54 -> 35;
            case 55 -> 59;
            case 56 -> 63;
            case 57 -> 45;
            case 58 -> 32;
            case 59 -> 57;
            case 60 -> 6;
            case 61 -> 50;
            case 62 -> 49;
            default -> 47;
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
        ButtonComponent.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "\tOQ\u0004\u001dS\u0015USX\u0007G\u0005V\u0018I\u0003O\u0003SB\u0004\u000eV\u000f\u0013CCAQ\u000fSRE\u0018\b\u0005RX^\nH\u0012\u0013UE\u0002V\tSSD\u001b\b$HB^\u0000H%R[Z\u0000H\u0003SB";
        objectArray[1] = "&\\9'(w-S(hUo>T!!";
        objectArray[2] = "=\u0004!;\u0005k!\u001e#g\u001f\u007f1\u001dhv\u001bw7\u00182;\u0016n;X3|Yi;\u0018\"z\u000001\u0019(a\u0012p&X%z\u001an=\u0018#{\u00030\u0006\u0013>a4q?\u0006){\u0012p&";
        objectArray[3] = "\u0003P";
        objectArray[4] = Double.TYPE;
        ButtonComponent.d[4] = "java/lang/Double";
        objectArray[5] = "s_\th``oE\u000b4zt\u007fF@%~|yC\u001ahseu\u0003\u001c#|qy_@ }{h\u0003'\u0000}{h\u007f\u000b(vpnH\u001c";
        objectArray[6] = "-\u0015}J=5-\u0015j\u00161:7^j\b1/0/8Qa";
        objectArray[7] = "\u000e\u0017:\rHV\u0012\r8QRB\u0002\u000es@VJ\u0004\u000b)\r[S\bK(J\u0014T\b\u000b9LM\r\u0002\n3W_M\u0015K\nJTG\u000e\u0012\u001eLTW\u0004\u000b)";
        objectArray[8] = Boolean.TYPE;
        ButtonComponent.d[8] = "java/lang/Boolean";
        objectArray[9] = "sA\u0010['\"mI\n\u0014o\"wC\u0012Sf97p\u0014_m>zA\u0012_";
        objectArray[10] = "OX,y#\bDW=6B\u0006O\\9l";
        objectArray[11] = Void.TYPE;
        ButtonComponent.d[11] = "java/lang/Void";
        objectArray[12] = "\u0010(Wk&Y\u001b'F$Z@\u0014'@hdP";
        objectArray[13] = "w#3\u0000\b3y5!c\u01de\u000e'h2\u0004\u001c6{14R";
        objectArray[14] = "v\u001dX\u0014@\u0007\"\u001bK\u000f.\u0090OBKA\u0016E(\u001d\u0014\u000e@~";
        objectArray[15] = "\u001a~j/Z}\u0014hxL\u03f7@Ha01[xO\u007fot";
        objectArray[16] = "O;A\u0003\u0012h\u0011:[\nv`\u0019;b\u0010\fn\u0012(f\r\u001as\u0014G\u0000V\u0017h\u0019\u007f\\\u000f\u0011>t|WV\u000bwL{I\tN\u000f";
        objectArray[17] = "\u000b[s-4#\u0005MaN\u0481\u001e\\N}<\"p\u001f\u0011}6";
        objectArray[18] = "v\u0019GZmvx\u000fU9\u0169K\"\u0017F\u0000v{}\u0013\u001cA";
        objectArray[19] = "V,\u001c.-]\u0010uZ-C\u0004\u0010PC:.\u001f\u0006|$\u007f-_\u0016h\u001cx3\u0000S\u0010\u001f*y\u0018\u0013(\u00184&]k-[%z\u0007[r_\u007f;e";
        objectArray[20] = "o>WTwga(E7gZ:2\fZ28`+FQ\u000ef{tZ\u000bl<b>Q7";
        objectArray[21] = "p\u0002>lYJ3]>f6X#\u001d,\u001e\bV6\u0004ocO\u001c<\nP#IEw\u0004`|M\u001f6f";
        objectArray[22] = "YM\u0005\u000fdU\u0018L\n\u001fU\u001e\u0014MwMm\\QA\u0016\r4\u000e\u0003+";
        objectArray[23] = "Z9\u001a\u0005`=\u00048\u0000\f\u00045\f9,\rb&!(\u0003\u0005d&a~\fPy\"Yy\u0012\u000f<Z";
        objectArray[24] = ":#yMn~|z?N\u0000)jc\u000f@f:]r'Km<jeA\u001c|>h{&B}$a\u001f";
        objectArray[25] = "\u0014\u000e\u001fc,J\u001a\u0018\r\u0000\u02ebwM\u0019\rrdF\f\u0018\u0002b";
        objectArray[26] = "&@!qVa(V3\u0012\u0243\\t_{oWdsA$*";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "qM#\b\u001c#\u007f[1k\u0002xSX\"\u0000\u0006\u001e(\u0004{S\u000f\u007fh])\u0001e";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ButtonComponent.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ButtonComponent.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ButtonComponent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ButtonComponent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ButtonComponent.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ButtonComponent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ButtonComponent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ButtonComponent.c(clazz3, string2, clazz2)) != null) {
                    ButtonComponent.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ButtonComponent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ButtonComponent.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ButtonComponent.f(710099524604281L, 0L);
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
        Method method = ButtonComponent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ButtonComponent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ButtonComponent.e(l, l2);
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
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = ButtonComponent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ButtonComponent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ButtonComponent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ButtonComponent.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ButtonComponent.f(710099524604281L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ButtonComponent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ButtonComponent.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ButtonComponent.f(710099524604281L, 0L);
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
            if (c == 'f' || c == '\u00ea' || c == '\u00a2' || c == 'H') {
                field = ButtonComponent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ButtonComponent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ButtonComponent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ButtonComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ButtonComponent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

