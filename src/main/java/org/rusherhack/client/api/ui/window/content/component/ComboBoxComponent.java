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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ComboBoxComponent
extends WindowContent {
    private boolean field468;
    private final ArrayList<String> field495;
    private String field228;
    private double field113;
    private Consumer<String> field205;
    private static final long a = RusherhackImpl47.a(8375282091955369428L, 6526558902662229660L, MethodHandles.lookup().lookupClass()).a(112026469366605L);
    private static final Object[] c = new Object[41];
    private static final String[] d = new String[41];

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        ComboBoxComponent comboBoxComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = comboBoxComponent;
    }

    public void setHeight(double d) {
        long l = a ^ 0x69D708EFD254L;
        this.field113 = d;
    }

    public void setOpen(boolean bl) {
        long l = a ^ 0x7AA12E8B74ADL;
        boolean bl2 = bl;
        ComboBoxComponent comboBoxComponent = this;
        comboBoxComponent.field468 = bl2;
    }

    public boolean isOpen() {
        long l = a ^ 0x2BB42BD2D10BL;
        return this.field468;
    }

    public List<String> getOptions() {
        long l = a ^ 0x7A86782EC7FDL;
        return this.field495;
    }

    public ComboBoxComponent(Window window, String ... stringArray) {
        super(window, stringArray3, (Consumer<String>)null);
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
    }

    public void setCallback(Consumer<String> object) {
        long l = a ^ 0x7078B8E8AB33L;
        ComboBoxComponent comboBoxComponent = object2;
        Object object2 = object;
        object = comboBoxComponent;
        ((ComboBoxComponent)object).field205 = object2;
    }

    @Override
    public void unfocus() {
        long l = a ^ 0x193FBC89AFDAL;
        this.setOpen((3 >> 2) != 0);
    }

    public ComboBoxComponent(Window window, Enum<?> object) {
        ComboBoxComponent comboBoxComponent = object2;
        Object object2 = object;
        object = comboBoxComponent;
    }

    public Consumer<String> getCallback() {
        long l = a ^ 0x6ECF62A3F290L;
        return this.field205;
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x6E96B30E5E56L;
        return this.field113;
    }

    @Override
    public double getWidth() {
        double d;
        block5: {
            long l = a ^ 0x33F75D0BD644L;
            ComboBoxComponent comboBoxComponent = iterator;
            double d2 = 0.0;
            int[] nArray = TextComponent.invoke8();
            Iterator<String> iterator = comboBoxComponent.field495.iterator();
            while (true) {
                block6: {
                    double d3;
                    if (!iterator.hasNext()) break;
                    String string = (String)iterator.next();
                    d = comboBoxComponent.getFontRenderer().getStringWidth(string);
                    try {
                        try {
                            if (nArray != null) break block5;
                            if (nArray != null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ComboBoxComponent.a(class_1512);
                        }
                        if (!(d > d2)) continue;
                    }
                    catch (class_151 class_1513) {
                        throw ComboBoxComponent.a(class_1513);
                    }
                    double d4 = d2 = d3;
                }
                if (nArray != null) break;
            }
            d = d2;
        }
        return d;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ComboBoxComponent comboBoxComponent = this;
        return (5 >> 3) != 0;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (3 ^ 3) != 0;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ComboBoxComponent comboBoxComponent = this;
        return (3 >> 2) != 0;
    }

    public String getSelected() {
        String string;
        block5: {
            block6: {
                long l = a ^ 0x7903ECAF4699L;
                int[] nArray = TextComponent.invoke8();
                try {
                    try {
                        string = this.field228;
                        if (nArray != null) break block5;
                        if (string != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ComboBoxComponent.a(class_1512);
                    }
                    return this.field228;
                }
                catch (class_151 class_1513) {
                    throw ComboBoxComponent.a(class_1513);
                }
            }
            string = this.field495.get(3 ^ 3);
        }
        return string;
    }

    public ComboBoxComponent(Window window, String[] stringArray, Consumer<String> consumer) {
        super(window);
        long l = a ^ 0x4266BE584874L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray;
        stringArray.field495 = new ArrayList();
        stringArray.field228 = null;
        stringArray.field468 = 2 & 5;
        stringArray.field495.addAll((Collection)((Object)ComboBoxComponent.a("\u00d6", (Object)stringArray3, (long)-1287856252486618519L, (long)l)));
        stringArray.field228 = stringArray3[3 ^ 3];
        stringArray.field113 = 12.0;
        stringArray.field205 = consumer;
    }

    public String getSelectedOption() {
        long l = a ^ 0x777686B9653FL;
        return this.getSelected();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setSelected(String object) {
        block11: {
            Consumer<String> consumer;
            block10: {
                Object object2;
                int[] nArray;
                block9: {
                    long l = a ^ 0x18D4308EC1L;
                    ComboBoxComponent comboBoxComponent = object3;
                    Object object3 = object;
                    object = comboBoxComponent;
                    Iterator<String> iterator = ((ComboBoxComponent)object).field495.iterator();
                    nArray = TextComponent.invoke8();
                    block6: while (iterator.hasNext()) {
                        object2 = iterator.next();
                        do {
                            String string = (String)object2;
                            if (!string.equalsIgnoreCase((String)object3)) continue block6;
                            object3 = string;
                            object2 = object;
                        } while (nArray != null);
                        break block9;
                    }
                    object2 = object;
                }
                try {
                    if (!((ComboBoxComponent)object2).field495.contains(object3)) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw ComboBoxComponent.a(class_1512);
                }
                try {
                    try {
                        ((ComboBoxComponent)object).field228 = object3;
                        consumer = ((ComboBoxComponent)object).getCallback();
                        if (nArray != null) break block10;
                        if (consumer == null) break block11;
                    }
                    catch (class_151 class_1513) {
                        throw ComboBoxComponent.a(class_1513);
                    }
                    consumer = ((ComboBoxComponent)object).getCallback();
                }
                catch (class_151 class_1514) {
                    throw ComboBoxComponent.a(class_1514);
                }
            }
            consumer.accept(((ComboBoxComponent)object).getSelectedOption());
        }
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2 = n;
        ComboBoxComponent comboBoxComponent = this;
        return (5 >> 3) != 0;
    }

    static {
        ComboBoxComponent.b();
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
            case 0 -> 16;
            case 1 -> 36;
            case 2 -> 38;
            case 3 -> 60;
            case 4 -> 51;
            case 5 -> 0;
            case 6 -> 33;
            case 7 -> 11;
            case 8 -> 21;
            case 9 -> 52;
            case 10 -> 25;
            case 11 -> 43;
            case 12 -> 41;
            case 13 -> 20;
            case 14 -> 35;
            case 15 -> 31;
            case 16 -> 42;
            case 17 -> 56;
            case 18 -> 50;
            case 19 -> 62;
            case 20 -> 45;
            case 21 -> 40;
            case 22 -> 61;
            case 23 -> 49;
            case 24 -> 32;
            case 25 -> 29;
            case 26 -> 59;
            case 27 -> 46;
            case 28 -> 24;
            case 29 -> 63;
            case 30 -> 55;
            case 31 -> 30;
            case 32 -> 39;
            case 33 -> 7;
            case 34 -> 26;
            case 35 -> 5;
            case 36 -> 9;
            case 37 -> 37;
            case 38 -> 57;
            case 39 -> 28;
            case 40 -> 54;
            case 41 -> 58;
            case 42 -> 14;
            case 43 -> 48;
            case 44 -> 23;
            case 45 -> 13;
            case 46 -> 10;
            case 47 -> 4;
            case 48 -> 44;
            case 49 -> 3;
            case 50 -> 17;
            case 51 -> 15;
            case 52 -> 6;
            case 53 -> 12;
            case 54 -> 8;
            case 55 -> 53;
            case 56 -> 19;
            case 57 -> 18;
            case 58 -> 1;
            case 59 -> 22;
            case 60 -> 34;
            case 61 -> 27;
            case 62 -> 47;
            default -> 2;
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
        ComboBoxComponent.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "gOTuz2{UV)`&kV\u001d8d.mSGui7a\u0013F2&0aSW4\u007fikR]/m)|\u0013P4e7gSV5|iKR^9g\u0005gEp4e7gSV5|";
        objectArray[1] = "R,\\9_DL$Fv\u0017DV.^1\u001e_\u0016\u000eE6\u0002DU(X";
        objectArray[2] = "y%|5jNr*mz\u0017Va-d3";
        objectArray[3] = "q7Fb\u0003\"m-D>\u00196}.\u000f/\u001d>{+Ub\u0010'wkT%_ w+E#\u0006y}*O8\u00149jkB#\u001c'q+D\"\u0005yJ Y828s5N\"\u00149j";
        objectArray[4] = "\u0014f";
        objectArray[5] = "b\"\u0016\u001dC%|*\fR,\"z\"\u00190\u0004#|";
        objectArray[6] = Integer.TYPE;
        ComboBoxComponent.d[6] = "java/lang/Integer";
        objectArray[7] = "Wu/ Nf\\z>o/hWq:5";
        objectArray[8] = "'\t$\t\b '\t3U\u0004/=B3K\u0004::3a\u0012T";
        objectArray[9] = "2\u0010XW95,\u0018B\u0018T/4\u001dKUc)7\u001f";
        objectArray[10] = Boolean.TYPE;
        ComboBoxComponent.d[10] = "java/lang/Boolean";
        objectArray[11] = "N\fN\u000b|xP\u0004TD\u0013\u007fV\fA\u0019";
        objectArray[12] = "X\u0004\u000b\u001f\u000bY-$\u0000\u0010\u001a\u0016L*\u000b\u001b\u001eL8";
        objectArray[13] = "M9`z\u001a\u0002S1z5x\u001eT,";
        objectArray[14] = Double.TYPE;
        ComboBoxComponent.d[14] = "java/lang/Double";
        objectArray[15] = "\u000bAV\u0015=j\u0015ILZZk\u0004RA\u0000|m";
        objectArray[16] = "w\u001bfHu[k\u0001d\u0014oO{\u0002/\u0005kG}\u0007uHf^qGs\u0003iJ}\u001b/\u0000h@lGH h@l;d\bcKj\fs";
        objectArray[17] = "\u000f[,-\u000b2\u0013A.q\u0011&\u0003Be`\u0015.\u0005G?-\u00187\t\u0007>jW0\tG/l\u000ei\u0003F%w\u001c)\u0014\u0007\u001cj\u0017#\u000f^\bl\u00173\u0005G?";
        objectArray[18] = Void.TYPE;
        ComboBoxComponent.d[18] = "java/lang/Void";
        objectArray[19] = "gK\u0014,^o+\u000f\u0015C\u0231Tl\fN\u007f[=$T\u00142";
        objectArray[20] = "^YYKR\u0016\u0006ZT\u0014<\u000f\u0019F_E@\t\u001f+LW\u0005\nXM\u001dQ\u0006\u0007e";
        objectArray[21] = "\u0015\bA*\u001f\u0001O\u0002\u0000&a\u0094/\u0003\u00161\u001f\u0018_\u0002\u0006?Zz";
        objectArray[22] = "Rm\u0014FU\u0003\nn\u0019\u0019;\u0010\u000ey\u0014HZ\u001d\u0012\u001fU\u001fD\u0004Wo\u0007[I\ti \bE\u0007\u001c\u0012%XHT{";
        objectArray[23] = "@rEccO\u0018qH<\rX\u0016|98jS\u0011<\u0002btHJ\u0000\u0004:rHEpV~\u007fE{";
        objectArray[24] = "&bW\u00177@j&Vx%\u0016k[\u0016\u00158{(|\nD9\u0000-,\u0007\u0017^\u0010gu\b\u001a%\u0000fl\u0017x";
        objectArray[25] = "col\u001deqsy \u0012\u001b\u007fd\u007f\n\baqol\u000e\u0015wli\u0003kMx,ej#\u0015\"a\tj`Ebisq3E{\u0010";
        objectArray[26] = "liB\u000bO$$1\u0018F# /-HSX\f96FMN\u0006?+L7\u0019t5lM^Q,o!!\bC)j7Z\r\u0013$9P";
        objectArray[27] = "/\u0013\u0006\u0012-\u000ecW\u0007}\u01a65a\u0003\u0001G'[a\u0015F";
        objectArray[28] = "/F8\u0013G\u0018wE5L)\txX\r\u0010M`*U\u007f\tF\r(V\"\u0014)_tPx\u0013RZ$]+t";
        objectArray[29] = "7\u0001x\u00037\u0012f\u0007{\u000e\n\u00123\n=g7J!\u0005\u007f\u0017e\u000e,\bA";
        objectArray[30] = "\u0016R\u0013&V8P]\u00170<+Rk\b'@B\u0019@\u0013:D8T\u0014\u000fl<sO\u001f\fbSyDT\u0014\\";
        objectArray[31] = "\n*\u0015A[XFn\u0014.\u0447c\u0000&PI\\\u001bX%]\u0016";
        objectArray[32] = "3QSa/v\u007f\u0015R\u000e) ~d\u0003j\"'kD\t\u000e9#<\u0015\t`95{/";
        objectArray[33] = "\u00035fh/\\R3ee\u0012Z\u00035\u0019abFjq?h.]\u0011toe}:";
        objectArray[34] = "i\u0018\u000260G%\\\u0003Y6\u0011$=V=4\u0017$\u000bWYcE;ZW0+\u001da\u0017;";
        objectArray[35] = ")._^'#ej^1'\u0018% [Cut)>_XN%hm\u0014\n\")vi\u000f1";
        objectArray[36] = "\u0001NVz\u0001GM\nW\u0015\u0133|Y\u0001^l\u0011\u0006BR^u";
        objectArray[37] = "WGdLH\u0018PJ1\u00113\u001ePK\u0011GU\rgZ9L^\u000bPM_J_LTI>ZI\u0000[7";
        objectArray[38] = "\u0015\u0007-yFuYC,\u0016@#X\"yrB%X\u0014xQW2E\u001er\u0016\u0015wGEx\u007f]/\u001d\b\u0014";
        objectArray[39] = "0\u001f5w'c0\trM-f$\u001cs1D0q\u000ets4b5\u0003yM/}&\u0017i6?|?\b\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "}\f2=;[1H3R\u0414`s\u0012on5\u001bvBb=";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ComboBoxComponent.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ComboBoxComponent.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ComboBoxComponent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ComboBoxComponent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ComboBoxComponent.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ComboBoxComponent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ComboBoxComponent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ComboBoxComponent.c(clazz3, string2, clazz2)) != null) {
                    ComboBoxComponent.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ComboBoxComponent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ComboBoxComponent.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ComboBoxComponent.f(527304172079807L, 0L);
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
        Method method = ComboBoxComponent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ComboBoxComponent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ComboBoxComponent.e(l, l2);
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
                clazz3 = ComboBoxComponent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ComboBoxComponent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ComboBoxComponent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ComboBoxComponent.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ComboBoxComponent.f(527304172079807L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ComboBoxComponent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ComboBoxComponent.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ComboBoxComponent.f(527304172079807L, 0L);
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
            if (c == '\u00e3' || c == '\u00ef' || c == '\u00f4' || c == 'D') {
                field = ComboBoxComponent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ComboBoxComponent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ComboBoxComponent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ComboBoxComponent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

