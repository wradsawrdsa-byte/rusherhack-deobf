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
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class CheckBoxComponent
extends WindowContent {
    public Consumer<Boolean> valueConsumer;
    public boolean value;
    public String label;
    public final double size;
    private static final long a = RusherhackImpl47.a(7071087884874470088L, 7903382413400482082L, MethodHandles.lookup().lookupClass()).a(233375302286433L);
    private static final Object[] c = new Object[26];
    private static final String[] d = new String[26];

    public boolean getValue() {
        long l = a ^ 0x7905C2707D8BL;
        return this.value;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        CheckBoxComponent checkBoxComponent = this;
        return (5 >> 3) != 0;
    }

    public void setLabel(String object) {
        long l = a ^ 0x1136456BA007L;
        CheckBoxComponent checkBoxComponent = object2;
        Object object2 = object;
        object = checkBoxComponent;
        ((CheckBoxComponent)object).label = object2;
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x1CCAAF130507L;
        return this.size;
    }

    public CheckBoxComponent(Window window, double d, String string, boolean bl) {
        boolean bl2 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent(window, d, string, bl2, null);
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (3 & 4) != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        Consumer<Boolean> consumer;
        CheckBoxComponent checkBoxComponent;
        block18: {
            boolean bl;
            CheckBoxComponent checkBoxComponent2;
            int[] nArray;
            block16: {
                block17: {
                    long l = a ^ 0x504DAA722463L;
                    nArray = TextComponent.invoke8();
                    int n2 = n;
                    checkBoxComponent = this;
                    try {
                        try {
                            try {
                                try {
                                    int n3;
                                    try {
                                        try {
                                            n3 = checkBoxComponent.isHovered(d, d2);
                                            if (nArray != null) return n3 != 0;
                                            if (n3 == 0) return 0 != 0;
                                        }
                                        catch (class_151 class_1512) {
                                            throw CheckBoxComponent.a(class_1512);
                                        }
                                        n3 = n2;
                                        if (nArray != null) return n3 != 0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw CheckBoxComponent.a(class_1513);
                                    }
                                    if (n3 != 0) return 0 != 0;
                                }
                                catch (class_151 class_1514) {
                                    throw CheckBoxComponent.a(class_1514);
                                }
                                CheckBoxComponent checkBoxComponent2 = checkBoxComponent;
                                checkBoxComponent2 = checkBoxComponent2;
                                bl = checkBoxComponent3.getValue();
                                if (nArray != null) break block16;
                            }
                            catch (class_151 class_1515) {
                                throw CheckBoxComponent.a(class_1515);
                            }
                            if (bl) break block17;
                        }
                        catch (class_151 class_1516) {
                            throw CheckBoxComponent.a(class_1516);
                        }
                        bl = (3 >> 1) != 0;
                        break block16;
                    }
                    catch (class_151 class_1517) {
                        throw CheckBoxComponent.a(class_1517);
                    }
                }
                bl = false;
            }
            try {
                try {
                    checkBoxComponent2.setValue(bl);
                    consumer = checkBoxComponent.valueConsumer;
                    if (nArray != null) break block18;
                    if (consumer == null) return 0 != 0;
                }
                catch (class_151 class_1518) {
                    throw CheckBoxComponent.a(class_1518);
                }
                consumer = checkBoxComponent.valueConsumer;
            }
            catch (class_151 class_1519) {
                throw CheckBoxComponent.a(class_1519);
            }
        }
        consumer.accept(checkBoxComponent.getValue());
        return 0 != 0;
    }

    public void setValueConsumer(Consumer<Boolean> object) {
        long l = a ^ 0x1517D80220DL;
        CheckBoxComponent checkBoxComponent = object2;
        Object object2 = object;
        object = checkBoxComponent;
        ((CheckBoxComponent)object).valueConsumer = object2;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        CheckBoxComponent checkBoxComponent = this;
        return (2 & 5) != 0;
    }

    public CheckBoxComponent(Window window, String string, boolean bl) {
        boolean bl2 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent(window, 12.0, string, bl2, null);
    }

    public double getSize() {
        long l = a ^ 0x11A3C7A70956L;
        return this.size;
    }

    @Override
    public double getWidth() {
        long l = a ^ 0x41AB41168D15L;
        return this.size + 2.0 + this.getFontRenderer().getStringWidth(this.label);
    }

    public String getLabel() {
        long l = a ^ 0x275C0D9F514FL;
        return this.label;
    }

    public CheckBoxComponent(Window window, double d, String string, boolean bl, Consumer<Boolean> object) {
        long l = a ^ 0x376BD28D9989L;
        CheckBoxComponent checkBoxComponent = object2;
        Object object2 = object;
        Object object3 = object = checkBoxComponent;
        Object object4 = object;
        ((CheckBoxComponent)object4).size = d;
        ((CheckBoxComponent)object4).label = string;
        ((CheckBoxComponent)object3).value = bl;
        ((CheckBoxComponent)object3).valueConsumer = object2;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        CheckBoxComponent checkBoxComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = checkBoxComponent;
    }

    public void setValue(boolean bl) {
        long l = a ^ 0xF85DD2DBC1CL;
        boolean bl2 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent.value = bl2;
    }

    static {
        CheckBoxComponent.b();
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
            case 0 -> 12;
            case 1 -> 39;
            case 2 -> 46;
            case 3 -> 2;
            case 4 -> 28;
            case 5 -> 9;
            case 6 -> 61;
            case 7 -> 1;
            case 8 -> 37;
            case 9 -> 43;
            case 10 -> 56;
            case 11 -> 17;
            case 12 -> 51;
            case 13 -> 58;
            case 14 -> 29;
            case 15 -> 19;
            case 16 -> 20;
            case 17 -> 32;
            case 18 -> 38;
            case 19 -> 42;
            case 20 -> 35;
            case 21 -> 33;
            case 22 -> 31;
            case 23 -> 59;
            case 24 -> 15;
            case 25 -> 25;
            case 26 -> 30;
            case 27 -> 18;
            case 28 -> 53;
            case 29 -> 4;
            case 30 -> 3;
            case 31 -> 13;
            case 32 -> 7;
            case 33 -> 60;
            case 34 -> 50;
            case 35 -> 44;
            case 36 -> 63;
            case 37 -> 48;
            case 38 -> 40;
            case 39 -> 14;
            case 40 -> 23;
            case 41 -> 62;
            case 42 -> 52;
            case 43 -> 26;
            case 44 -> 27;
            case 45 -> 11;
            case 46 -> 41;
            case 47 -> 22;
            case 48 -> 21;
            case 49 -> 6;
            case 50 -> 54;
            case 51 -> 0;
            case 52 -> 47;
            case 53 -> 5;
            case 54 -> 49;
            case 55 -> 36;
            case 56 -> 16;
            case 57 -> 55;
            case 58 -> 57;
            case 59 -> 34;
            case 60 -> 8;
            case 61 -> 10;
            case 62 -> 45;
            default -> 24;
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
        CheckBoxComponent.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "\u00169<qP5\n#>-J!\u001a u<N)\u001c%/qC0\u0010e.6\f7\u0010%?0Un\u001a$5+G.\re80O0\u0016%>1Vn:#><I\u0002\u00163\u00180O0\u0016%>1V";
        objectArray[1] = Double.TYPE;
        CheckBoxComponent.d[1] = "java/lang/Double";
        objectArray[2] = "=\u0004x[*16\u000bi\u0014W)%\f`]";
        objectArray[3] = Boolean.TYPE;
        CheckBoxComponent.d[3] = "java/lang/Boolean";
        objectArray[4] = "\u0004(H\\\u001bQ\u001a R\u0013SQ\u0000*JTZJ@\nQSFQ\u0003,L";
        objectArray[5] = "\u000eT|?\u0010Q\u0012N~c\nE\u0002M5r\u000eM\u0004Ho?\u0003T\b\bnxLS\bH\u007f~\u0015\n\u0002Iue\u0007J\u0015\bx~\u000fT\u000eH~\u007f\u0016\n5Cce!K\fVt\u007f\u0007J\u0015";
        objectArray[6] = "!\u0002";
        objectArray[7] = "\u001a\u0018yE6g\u0011\u0017h\nZd\u001f\u0015jEv";
        objectArray[8] = "G\rdqD\u0015[\u0017f-^\u0001K\u0014-<Z\tM\u0011wqW\u0010AQv6\u0018\u0017A\u0011g0ANK\u0010m+S\u000e\\QT6X\u0004G\b@0X\u0014M\u0011w";
        objectArray[9] = Void.TYPE;
        CheckBoxComponent.d[9] = "java/lang/Void";
        objectArray[10] = ":+y\u001c77:+n@;8 `n^;-'\u0011<\u0007k";
        objectArray[11] = "n\fze\fwe\u0003k*myn\bop";
        objectArray[12] = "A@\r\u0010\u000b(]Z\u000fL\u0011<MYD]\u00154K\\\u001e\u0010\u0018-G\u001c\u0018[\u00179K@DX\u00163Z\u001c#x\u00163Z`\u000fP\u001d8\\W\u0018";
        objectArray[13] = "$,xz0\u001fdi=\u007fN\u008a\u0018*=t'\u0002{&$h$d";
        objectArray[14] = "Rk\\\u0011\u001a_Ff@t\u001cRFd2\u000fW\u0003Sv\u0002\u001f\u001aN";
        objectArray[15] = "yU]\rA\u0013\u007f\r\u000b\u0010:\u001c-\tF\u0007}\fDW^\f_\u000e(Q\u0004\u0011JbyU]\rA\u0013\u007f\r\u000b\u0010:";
        objectArray[16] = "671\u0001\n.\":-d\t+4(2dM'603\bK}+%";
        objectArray[17] = "A[uFT!MQqK-p\u001cL\u0017SW~\u0017_\u0013NAc\u00110uL@ \u001fY1\u001eL#qK|\u001fJ`A[1R-";
        objectArray[18] = "St`*Z\u000eGy|OY\u000bQkc\u0004@\u0004Nkk\"]b\u000e\u007fn\u007fI\bGsc3";
        objectArray[19] = "8\t\t{\u0015}9\u001b\u0010tjq~8\nh\u0007jh\u0014mmZ b\u0007]}\u0017m\u0005\u0003]&\ro5\u0013\u0010kj*`\u001e\bz\u0006,:\u0003\u001d\u0016";
        objectArray[20] = ")~~p\\\u000f=sb\u0015Z\u000e3Byq\\\u000eO&usD\u000f# /nQcqruu\u001e]3q`s!";
        objectArray[21] = " \b@w!W4\u0005\\\u00128R,\u0007J\u0012eX+U@{!\n'V";
        objectArray[22] = "`c\u0017q\u0012\u007ftn\u000b\u0014\u0000~z_\u0010p\u0012~\u0006;\u001cr\n\u007fj=Fo\u001f\u0013";
        objectArray[23] = "38\u0013g\u0013\u001c'5\u000f\u0002\u0007pj6Am\u000e\u001b7!\u001cknO9f\u0012b\u0005\u0012.;\u0014\u0002";
        objectArray[24] = "k\u0011Xj\u0006\"j\u0003Aey ;\u001cr`\u001f3\f\rZk\u00145;\u001a<7\u0012v?\u0019\u0002;\u0018r2`";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "wP}\u000ez\u001b>\\pB\u0014\u0018'RpFhq|P&BrNs]aP\u0014O\"\\}\u0001*\r!I{>";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CheckBoxComponent.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                CheckBoxComponent.c[n] = clazz = Class.forName(d[n]);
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
        Field field = CheckBoxComponent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CheckBoxComponent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = CheckBoxComponent.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = CheckBoxComponent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CheckBoxComponent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CheckBoxComponent.c(clazz3, string2, clazz2)) != null) {
                    CheckBoxComponent.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CheckBoxComponent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CheckBoxComponent.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CheckBoxComponent.f(840990374436147L, 0L);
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
        Method method = CheckBoxComponent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CheckBoxComponent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = CheckBoxComponent.e(l, l2);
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
                clazz3 = CheckBoxComponent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CheckBoxComponent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CheckBoxComponent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        CheckBoxComponent.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CheckBoxComponent.f(840990374436147L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CheckBoxComponent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CheckBoxComponent.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CheckBoxComponent.f(840990374436147L, 0L);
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
            if (c == '\u00e8' || c == '\u00d8' || c == 'k' || c == '\u00dc') {
                field = CheckBoxComponent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CheckBoxComponent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CheckBoxComponent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CheckBoxComponent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

