/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class WindowContentHandlerBase {
    private static int C;
    private static final long a;
    private static final Object[] f;
    private static final String[] g;

    public abstract void renderComboBox(ComboBoxComponent var1, double var2, double var4, WindowView var6);

    public void handleRenderContent(WindowContent object, double d, double d2, WindowView windowView) {
        Object object2;
        boolean bl;
        Object object3;
        long l;
        block15: {
            block16: {
                CallSite callSite;
                block13: {
                    block14: {
                        boolean bl2;
                        block11: {
                            block12: {
                                block9: {
                                    block10: {
                                        l = a ^ 0x7AD507662E11L;
                                        callSite = WindowViewHandlerBase.y();
                                        WindowContentHandlerBase windowContentHandlerBase = object3;
                                        object3 = object;
                                        object = windowContentHandlerBase;
                                        try {
                                            bl2 = object3 instanceof ButtonComponent;
                                            if (callSite == null) break block9;
                                            if (!bl2) break block10;
                                        }
                                        catch (class_151 class_1512) {
                                            throw (Throwable)WindowContentHandlerBase.b("i", (Object)class_1512, (long)9023039466203775023L, (long)l);
                                        }
                                        ButtonComponent buttonComponent = (ButtonComponent)object3;
                                        WindowContentHandlerBase.b("T", (Object)object, (Object)buttonComponent, (double)d, (double)d2, (Object)windowView, (long)9024086801179484785L, (long)l);
                                        return;
                                    }
                                    bl2 = object3 instanceof CheckBoxComponent;
                                }
                                try {
                                    if (callSite == null) break block11;
                                    if (!bl2) break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw (Throwable)WindowContentHandlerBase.b("i", (Object)class_1513, (long)9023039466203775023L, (long)l);
                                }
                                CheckBoxComponent checkBoxComponent = (CheckBoxComponent)object3;
                                WindowContentHandlerBase.b("T", (Object)object, (Object)checkBoxComponent, (double)d, (double)d2, (Object)windowView, (long)9023527139039617761L, (long)l);
                                return;
                            }
                            bl2 = object3 instanceof ComboBoxComponent;
                        }
                        try {
                            bl = bl2;
                            object2 = object3;
                            if (callSite == null) break block13;
                            if (!bl) break block14;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)WindowContentHandlerBase.b("i", (Object)class_1514, (long)9023039466203775023L, (long)l);
                        }
                        ComboBoxComponent comboBoxComponent = (ComboBoxComponent)object2;
                        WindowContentHandlerBase.b("T", (Object)object, (Object)comboBoxComponent, (double)d, (double)d2, (Object)windowView, (long)9022993248320996738L, (long)l);
                        return;
                    }
                    bl = object2 instanceof TextFieldComponent;
                    object2 = object3;
                }
                try {
                    if (callSite == null) break block15;
                    if (!bl) break block16;
                }
                catch (class_151 class_1515) {
                    throw (Throwable)WindowContentHandlerBase.b("i", (Object)class_1515, (long)9023039466203775023L, (long)l);
                }
                TextFieldComponent textFieldComponent = (TextFieldComponent)object2;
                WindowContentHandlerBase.b("T", (Object)object, (Object)textFieldComponent, (double)d, (double)d2, (Object)windowView, (long)9023809090676560253L, (long)l);
                return;
            }
            bl = object2 instanceof ListItemContent;
            object2 = object3;
        }
        if (bl) {
            object3 = (ListItemContent)object2;
            WindowContentHandlerBase.b("T", (Object)object, (Object)object3, (double)d, (double)d2, (Object)windowView, (long)9023188667388453472L, (long)l);
            return;
        }
        object2.renderContent(d, d2, windowView);
    }

    public abstract void renderButton(ButtonComponent var1, double var2, double var4, WindowView var6);

    public abstract void renderCheckBox(CheckBoxComponent var1, double var2, double var4, WindowView var6);

    public static String $(String string) {
        long l = a ^ 0x7F838019A5B0L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5;
        int unused0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 5 << (4 ^ 5);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw WindowContentHandlerBase.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw WindowContentHandlerBase.a(class_1513);
        }
        return new String(cArray);
    }

    public boolean handleMouseClicked(WindowContent windowContent, double d, double d2, int n, WindowView windowView) {
        long l = a ^ 0x7D41E290898FL;
        int n2 = n;
        WindowContentHandlerBase windowContentHandlerBase = this;
        return windowContent.mouseClicked(d, d2, n2);
    }

    public abstract void renderTextField(TextFieldComponent var1, double var2, double var4, WindowView var6);

    public abstract void renderListItem(ListItemContent var1, double var2, double var4, WindowView var6);

    public static void string46(int n) {
        C = n;
    }

    public static int string36() {
        return C;
    }

    public static int o() {
        int n = WindowContentHandlerBase.string36();
        try {
            if (n == 0) {
                return 79;
            }
        }
        catch (class_151 class_1512) {
            throw WindowContentHandlerBase.a(class_1512);
        }
        return 0;
    }

    static {
        a = RusherhackImpl47.a(7460319042877339715L, 6855431028446131571L, MethodHandles.lookup().lookupClass()).a(223461640049149L);
        long l = a ^ 0x5C84C6F29F31L;
        f = new Object[31];
        g = new String[31];
        WindowContentHandlerBase.a();
        if (WindowContentHandlerBase.string36() == 0) {
            WindowContentHandlerBase.string46(74);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 27;
            case 2 -> 55;
            case 3 -> 60;
            case 4 -> 33;
            case 5 -> 25;
            case 6 -> 8;
            case 7 -> 48;
            case 8 -> 21;
            case 9 -> 45;
            case 10 -> 31;
            case 11 -> 19;
            case 12 -> 17;
            case 13 -> 50;
            case 14 -> 59;
            case 15 -> 61;
            case 16 -> 54;
            case 17 -> 12;
            case 18 -> 52;
            case 19 -> 4;
            case 20 -> 29;
            case 21 -> 47;
            case 22 -> 3;
            case 23 -> 10;
            case 24 -> 35;
            case 25 -> 9;
            case 26 -> 53;
            case 27 -> 44;
            case 28 -> 24;
            case 29 -> 38;
            case 30 -> 42;
            case 31 -> 26;
            case 32 -> 37;
            case 33 -> 0;
            case 34 -> 15;
            case 35 -> 39;
            case 36 -> 1;
            case 37 -> 32;
            case 38 -> 36;
            case 39 -> 46;
            case 40 -> 63;
            case 41 -> 13;
            case 42 -> 23;
            case 43 -> 7;
            case 44 -> 51;
            case 45 -> 62;
            case 46 -> 14;
            case 47 -> 11;
            case 48 -> 57;
            case 49 -> 40;
            case 50 -> 20;
            case 51 -> 5;
            case 52 -> 2;
            case 53 -> 49;
            case 54 -> 6;
            case 55 -> 22;
            case 56 -> 30;
            case 57 -> 58;
            case 58 -> 41;
            case 59 -> 28;
            case 60 -> 18;
            case 61 -> 16;
            case 62 -> 56;
            default -> 43;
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
        WindowContentHandlerBase.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "z*\u001a\u0017\u001etf0\u0018K\u0004`v3SZ\u0000hp6\t\u0017\rq|v\bPBv|6\u0019V\u001b/B1\u0013]\u0003vV7\u0013M\toa\u0010\u001cW\bmp*?X\u001fd";
        objectArray[1] = Integer.TYPE;
        WindowContentHandlerBase.g[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        WindowContentHandlerBase.g[2] = "java/lang/Void";
        objectArray[3] = "\fxFFE\r\u0007wW\t8\u0015\u0014p^@";
        objectArray[4] = Character.TYPE;
        WindowContentHandlerBase.g[4] = "java/lang/Character";
        objectArray[5] = ">c\"e+,>c59'#$(5''6#Yg~w";
        objectArray[6] = "J\fpSw\u0004V\u0016r\u000fm\u0010F\u00159\u001ej\u0003@P~\u0013q\u0014W\u0018v\u001e`\u0002\u000b7T\u0011l\u0012N\u001fu\u0011`";
        objectArray[7] = Double.TYPE;
        WindowContentHandlerBase.g[7] = "java/lang/Double";
        objectArray[8] = Boolean.TYPE;
        WindowContentHandlerBase.g[8] = "java/lang/Boolean";
        objectArray[9] = "A@/y&\u001e]Z-%<\nMYf48\u0002K\\<y5\u001bG\u001c=>z\u001cG\\,8#EM]&#1\u0005Z\u001c\u001f>:\u000fAE\u000b8:\u001fK\\<";
        objectArray[10] = "NU'#\u0013\u007fRO%\u007f\tkBLnn\rcDI4#\u0000zH\t5dO}HI$b\u0016$WN%zO]HI$b\u0016\\HB7";
        objectArray[11] = "\u0017^7f\":\u000bD5:8.\u001bG~+<&\u001dB$f1?\u0011\u0002%!~8\u0011B4''a\u001bC><5!\f\u00023'=?\u0017B5&$a;C=*?\r\u0017T\u0013'=?\u0017B5&$";
        objectArray[12] = "p^\r\ncZlD\u000fVyN|GDG}FzB\u001e\np_v\u0002\u001fM?XvB\u000eKf\u0001|C\u0004PtAk\u0002&Mb[VX\u000fIR@qX\u000fJe";
        objectArray[13] = "Pwe\u001f5\u007fLmgC/k\\n,R+cZkv\u001f&zV+wXi}Vkf^0$hllU(}ilgF\u000fkQanT5H^vg";
        objectArray[14] = "{t\u0001AAhgn\u0003\u001d[|wmH\f_tqh\u0012ARm}(\u0013\u0006\u001dj}h\u0002\u0000D3wi\b\u001bVs`(\u0005\u0000^m{h\u0003\u0001G3@c\u001e\u001butqj\u0002,\\pdi\b\n]i";
        objectArray[15] = "kd\\t,\u001cw~^(6\bg}\u001592\u0000axOt?\u0019m8N3p\u001emx_5)GgyU.;\u0007p8X53\u0019kx^4*GFcO.1\u0007GyV*1\u0007axO";
        objectArray[16] = "`T22WO|N0nM[lM{\u007fISjH!2DJf\b u\u000bMfH1sR\u0014lI;h@T{\b6sHJ`H0rQ\u0014LN0\u007fNx`^\u0016sHJ`H0rQ";
        objectArray[17] = "26a:{\u001e99pu\u001a\u001022t/";
        objectArray[18] = "qk!t\\ewb<*m}\"d7x\u0017L(d'x\u000b{O?1+\u0017~/e;m\u0012\u0007rheo\u0014g(b#jm8$;e,\u0002`!2d\u0015W>\"z>h\u000e>=?[";
        objectArray[19] = "6\u0019q\u000e?\u000br\u001au\\\u0004_l\u001cj{x45LlN8Wj\u0014zX\u0004\u000fa\u000euT\u007fQf\ni2";
        objectArray[20] = "\u0013[{\u000e%\f@Sjs)hG\u0016q\u001e&\u0011B\u0001~C@S\u0001\u000fx\u00159V\u0016\u0000%s";
        objectArray[21] = "^@q\u0003(\u007f\rH`~7vW\u001cr\u0004\u0006|T\u001ax4*k1OoO0+\rAgE5\u001b\f\u001a!\u00044{V\u0010g\u0001M&[Ne\u0007-|Q\b`~rp\bN&\u0011*u\u0001O\u001fDtvI\u0015b\u001dti\fp";
        objectArray[22] = "UYGf^>\u0006QV\u001bA7\\\u0005Da\u007f;A\u0015hgV?:YV\u007f\u00003\nY\u0012'KZ\u0007\u0003\u0017aB:]\tQd;gPWSb[=Z\u0011V\u001b\u00041\u0003W\u0010t\\4\nV)!\u00027B\fTx\u0002(\u0007i";
        objectArray[23] = "95$\u0005kx}6 WP#n?*E0G:`9El$e8/SP";
        objectArray[24] = "A'WyQq\u001bpWs-8p'B\u007f\u0011rOcA{CI";
        objectArray[25] = "jC\u001fN-D9K\u000e32Mc\u001f\u001cI\u0014Mu\u000f?R%Dis\u0018X:\u001bkJK\nt\u0010\u0005N\u001b\r2Ye\u0014\u0011K7 8\u0019OI1@b\u0013\tLH\u001fnJO\n'GkCN3r\u0019h\u000b\u0014N+\u0019wNq";
        objectArray[26] = "\u000e\fo3zI]\u0004~Ne@\u0007Pl4UP\u001d@f(\u001fGYD\u007fqeT\u0003U0N\"G_Fx.xM\u0019C\u0001su\u0013\u001bEa)\u007fU\u001e<>%&\u0013XSf /\u0012a\u00068#gH\u001c_8<\"-";
        objectArray[27] = "W_~~\u0015=\u0004Wo\u0003\u01adY\u0001Vl\u007fL:^\u000ezipc\u0001\u0002hf\r:\u0001\u001d-\u0003";
        objectArray[28] = "Ys$e-oTn#`\u001c{\u0002l4vWz\u0004z,vp\u001eX{qae~\u0002q7d\u001c#\u000f/5b|y\u0005i0\u001b%'\u0019msxz\u007f\u000f{O%%.Y(skdc\u001c\u0011";
        objectArray[29] = "xSFVJ(+[W+U!q\u000fEQd,z\bKaH<\u0017\tJ\u001a\u0011')\fKN\u0016L*\t\u0016QV,p\u0003PT/q}]RRO+w\u001bW+\u0010'.]\u0011DH\"'\\(\u0011\u0016!o\u0006UH\u0016>*c";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "\u0006K=/+jUC,R\u01e0\u000ePB/.rm\u000f\u001a98N";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowContentHandlerBase.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowContentHandlerBase.f[n] = clazz = Class.forName(g[n]);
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
        Field field = WindowContentHandlerBase.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowContentHandlerBase.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WindowContentHandlerBase.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContentHandlerBase.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContentHandlerBase.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContentHandlerBase.a(clazz3, string2, clazz2)) != null) {
                    WindowContentHandlerBase.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContentHandlerBase.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContentHandlerBase.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContentHandlerBase.b(1244785547526302L, 0L);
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
        Method method = WindowContentHandlerBase.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowContentHandlerBase.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WindowContentHandlerBase.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowContentHandlerBase.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContentHandlerBase.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContentHandlerBase.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContentHandlerBase.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContentHandlerBase.b(1244785547526302L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContentHandlerBase.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContentHandlerBase.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContentHandlerBase.b(1244785547526302L, 0L);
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
            if (c == '\u00d9' || c == '\u00f5' || c == '\u00c1' || c == '\u00c4') {
                field = WindowContentHandlerBase.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowContentHandlerBase.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'i' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowContentHandlerBase.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowContentHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContentHandlerBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

