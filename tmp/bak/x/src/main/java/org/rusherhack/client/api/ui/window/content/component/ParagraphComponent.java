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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public class ParagraphComponent
extends TextComponent {
    public double heightCache;
    public int color;
    public double lineSpacing;
    public WindowView parent;
    private static final long a = RusherhackImpl47.a(-2228576102506433641L, 8707634918349303106L, MethodHandles.lookup().lookupClass()).a(128611627398115L);
    private static final Object[] h = new Object[31];
    private static final String[] i = new String[31];

    public void setLineSpacing(double d) {
        long l = a ^ 0x595564A62FB1L;
        this.lineSpacing = d;
    }

    public void setColor(int n) {
        long l = a ^ 0x7183D8620DFAL;
        int n2 = n;
        ParagraphComponent paragraphComponent = this;
        paragraphComponent.color = n2;
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x71C63DE317FAL;
        return this.heightCache;
    }

    public ParagraphComponent(Window window, String object) {
        ParagraphComponent paragraphComponent = object2;
        Object object2 = object;
        object = paragraphComponent;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        long l = a ^ 0x32EA868EBE62L;
        ParagraphComponent paragraphComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = paragraphComponent;
        ParagraphComponent.b("b", (Object)windowContent3, (WindowView)windowContent2, (long)5879577540806056358L, (long)l);
        WindowContent windowContent4 = windowContent;
        ParagraphComponent.b("b", (Object)windowContent4, (double)ParagraphComponent.b("l", (Object)ParagraphComponent.b("l", (Object)windowContent3, (long)5880515929174802550L, (long)l), (Object)ParagraphComponent.b("l", (Object)windowContent, (long)5880241112697837091L, (long)l), (double)ParagraphComponent.b("\u00fc", (Object)windowContent4, (long)5881416191873100577L, (long)l), (double)ParagraphComponent.b("\u00fc", (Object)windowContent, (long)5880384760619409505L, (long)l), (int)ParagraphComponent.b("\u00fc", (Object)windowContent, (long)5880059292795891752L, (long)l), (double)ParagraphComponent.b("l", (Object)windowContent, (long)5880478879270901441L, (long)l), (double)ParagraphComponent.b("\u00fc", (Object)windowContent, (long)5881286212194232595L, (long)l), (long)5879606729522764793L, (long)l), (long)5879839487546464125L, (long)l);
    }

    @Override
    public double getWidth() {
        WindowView windowView;
        block5: {
            block6: {
                long l = a ^ 0x2CA7D3E69FE8L;
                int[] nArray = TextComponent.invoke8();
                try {
                    try {
                        windowView = this.parent;
                        if (nArray != null) break block5;
                        if (windowView != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ParagraphComponent.b(class_1512);
                    }
                    return this.parent.getViewWidth();
                }
                catch (class_151 class_1513) {
                    throw ParagraphComponent.b(class_1513);
                }
            }
            windowView = this.getWindow().getRootView();
        }
        return windowView.getViewWidth();
    }

    public void updateHeight() {
        long l = a ^ 0x339BA323D1E7L;
        ParagraphComponent paragraphComponent = this;
        ParagraphComponent.b("b", (Object)paragraphComponent, (double)((double)ParagraphComponent.b("l", (Object)ParagraphComponent.b("l", (Object)ParagraphComponent.b("l", (Object)this, (long)4476238718261325811L, (long)l), (Object)ParagraphComponent.b("l", (Object)this, (long)4476526705714788774L, (long)l), (double)ParagraphComponent.b("l", (Object)paragraphComponent, (long)4476200980090485060L, (long)l), (long)4475688671996952188L, (long)l), (long)4475520894501870229L, (long)l) * ParagraphComponent.b("l", (Object)ParagraphComponent.b("l", (Object)this, (long)4476238718261325811L, (long)l), (long)4476001394510929007L, (long)l) * ParagraphComponent.b("\u00fc", (Object)this, (long)4475320013981484694L, (long)l)), (long)4475561725758339320L, (long)l);
    }

    public ParagraphComponent(Window window, String object, double d) {
        long l = a ^ 0x6344141BC68CL;
        ParagraphComponent paragraphComponent = object2;
        Object object2 = object;
        Object object3 = object = paragraphComponent;
        Object object4 = object;
        ((ParagraphComponent)object4).lineSpacing = 1.0;
        ((ParagraphComponent)object4).heightCache = 9.0;
        ((ParagraphComponent)object3).color = -1;
        ((ParagraphComponent)object3).lineSpacing = d;
    }

    public ParagraphComponent(Window iScrollable) {
        super((Window)iScrollable);
        long l = a ^ 0x31DFB63E0A77L;
        ParagraphComponent paragraphComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = paragraphComponent;
        ((ParagraphComponent)iScrollable).lineSpacing = 1.0;
        ((ParagraphComponent)iScrollable3).heightCache = 9.0;
        ((ParagraphComponent)iScrollable3).color = -1;
    }

    static {
        ParagraphComponent.c();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 33;
            case 2 -> 42;
            case 3 -> 16;
            case 4 -> 11;
            case 5 -> 48;
            case 6 -> 49;
            case 7 -> 59;
            case 8 -> 7;
            case 9 -> 27;
            case 10 -> 51;
            case 11 -> 47;
            case 12 -> 45;
            case 13 -> 38;
            case 14 -> 53;
            case 15 -> 25;
            case 16 -> 28;
            case 17 -> 43;
            case 18 -> 24;
            case 19 -> 34;
            case 20 -> 50;
            case 21 -> 37;
            case 22 -> 55;
            case 23 -> 10;
            case 24 -> 32;
            case 25 -> 0;
            case 26 -> 22;
            case 27 -> 4;
            case 28 -> 17;
            case 29 -> 19;
            case 30 -> 52;
            case 31 -> 31;
            case 32 -> 20;
            case 33 -> 54;
            case 34 -> 18;
            case 35 -> 57;
            case 36 -> 1;
            case 37 -> 14;
            case 38 -> 35;
            case 39 -> 21;
            case 40 -> 3;
            case 41 -> 8;
            case 42 -> 40;
            case 43 -> 5;
            case 44 -> 63;
            case 45 -> 46;
            case 46 -> 26;
            case 47 -> 41;
            case 48 -> 30;
            case 49 -> 2;
            case 50 -> 61;
            case 51 -> 62;
            case 52 -> 29;
            case 53 -> 12;
            case 54 -> 23;
            case 55 -> 44;
            case 56 -> 36;
            case 57 -> 60;
            case 58 -> 56;
            case 59 -> 39;
            case 60 -> 6;
            case 61 -> 58;
            case 62 -> 13;
            default -> 15;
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
        ParagraphComponent.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "{|\u0001FS@gf\u0003\u001aITweH\u000bM\\q`\u0012F@E} \u0013\u0001\u000fB}`\u0002\u0007V\u001bwa\b\u001cD[` \u0005\u0007LE{`\u0003\u0006U\u001b@k\u001e\u001cbZy~\t\u0006D[`";
        objectArray[1] = "\bA";
        objectArray[2] = "3[\u000f'3'/A\r{)3?BFj-;9G\u001c' \"5\u0007\u000el &)[\r'6;2M\u0007~o\u00055G\ff6";
        objectArray[3] = "\u0019s\u0019[H#\u0005i\u001b\u0007R7\u0015jP\u0016V?\u0013o\n[[&\u001f/\u000b\u001c\u0014!\u001fo\u001a\u001aMx\u0000h\u001b\u0002\u0014\u0001\u001fo\u001a\u001aM\u0000\u001fd\t";
        objectArray[4] = "\u0016w%>[\u001b\nm'bA\u000f\u001anlsE\u0007\u001ck6>H\u001e\u0010+7y\u0007\u0019\u0010k&\u007f^@\u001aj,dL\u0000\r+!\u007fD\u001e\u0016k'~]@)d0qN\u001c\u0018u*SF\u0003\tj,uG\u001a";
        objectArray[5] = "@)R\u0003Q\u0017\\3P_K\u0003L0\u001bNO\u000bJ5A\u0003B\u0012Fu@D\r\u0015F5QBTLL4[YF\f[ubDM\u0006@,vBM\u0016J5A";
        objectArray[6] = ")ja&j\u0016)jvzf\u00193!vdf\f4P$=6";
        objectArray[7] = Double.TYPE;
        ParagraphComponent.i[7] = "java/lang/Double";
        objectArray[8] = Integer.TYPE;
        ParagraphComponent.i[8] = "java/lang/Integer";
        objectArray[9] = "M\u0014\u001b+&^S\u001c\u0001dDBT\u0001";
        objectArray[10] = "\u0011n\u0002*4D\rt\u0000v.P\u001dwKg*X\u001br\u0011*'A\u00172\u0017a(U\u001bnKb)_\n2,B)_\nN\u0000j\"T\fy\u0017";
        objectArray[11] = "@ \u0004_\u0016/K/\u0015\u0010k7X(\u001cY";
        objectArray[12] = "<!6\u0004\u0017\n7.'Kv\u0004<%#\u0011";
        objectArray[13] = "\u0013\"}\b0\\\u001e1jw\u00ee>\rjvF>^\b9aw";
        objectArray[14] = "\u0006hp\u001a\u0002\u000eMmsC>\u0005=0w[WKBk&\u001bG";
        objectArray[15] = "LB$%E\"K\fgk<=\u0017Us@D0\u001dRxt<d\u001cLw%C?M\fg";
        objectArray[16] = "7Um2/B0\u001b.|VY`E8l*rdO7aV\u0004g[>2)_6\u001b.";
        objectArray[17] = "Iv\u00062QINz\r&0\u000f\u0016o\u0007T\r\u0012\u001c \u0017*S\t\u001c}j";
        objectArray[18] = "5n\u00180+y0u\u0018#U2rkI1\u000e5pnN\"Uy:qS-5rztGMh#uf\u001623r5v(s>%ln\u0015t2.x\u000f";
        objectArray[19] = "e9|f\u000b16+%p481+AhS+\u00026vp4mljrtLimo'\u000f";
        objectArray[20] = "uC\u0017\u0016*ur\rTXSv&H@N/\u000eu\u0002\u0010A(vq\u0003\u0015\u0014";
        objectArray[21] = "q\u0000|a?h:\u0005\u007f8\u0003|'\u0019N>e\u007f-\u001a\u0011fmt#Zw5\u007f-5e";
        objectArray[22] = "0B\u007f:mv5Y\u007f)\u0013)b_\u0001 u:ON.(s:\u000f\u001e%8zxpEtxjF";
        objectArray[23] = "[cM?\u0000~^xM,~\"\u001ek\u0002\u001d\u0004'\u001cz\u0010.\"#\u0014~}rN0\u001fb\u001dy\u000e5\u000b\u0002@(\u0001'Z}\u001byA7d?\u0017=\u0017p\u001bdF}\u0007NYd\u0016\u007f\u00030\u0007\u007f\u0016\"~s\u000e}\u0014|\u0001(_=\u0004BC$\u001bkC=\u0018u[{}\u007f\u00141\r<\u0002$Eq\u001d\u0002";
        objectArray[24] = "H1h\b\u001c2\u00034kQ 8sioIIw\f2>\tY";
        objectArray[25] = " +\u00153@2'eV}9#\u001af@g\u00060+6\u0014tPI&5E2@xvaVd9";
        objectArray[26] = "Dwn+YF\u000frmreR\u0012nMr\u0003A%\u007fey\bG\u0012h\u0003*\u0004\r\u0002l3/\u001f\r\u0011\u0012";
        objectArray[27] = "\u0015\u0006eS#S\u0012H&\u001dZGB\u000b\u0000\f6TOwb\u0007%A\u0011\b9VeQ/";
        objectArray[28] = "8\u0000;\u001b|O<\u0001>N\u0007XoLX\u0013jH]Qj\u000eg7?Zy\u001b9Hd\u000b9\u000b\u0007";
        objectArray[29] = "\u00058jF2F\u0002v)\bKVX-7\u0002K\u0000Y\"m\u00055^B\"0";
        Object[] objectArray2 = objectArray;
        objectArray[30] = ">aEeBC3rR\u001a\u001dL\"LXj\u000e!n Ka\u0012Ae`Nur";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ParagraphComponent.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ParagraphComponent.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ParagraphComponent.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ParagraphComponent.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ParagraphComponent.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ParagraphComponent.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ParagraphComponent.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ParagraphComponent.e(clazz3, string2, clazz2)) != null) {
                    ParagraphComponent.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ParagraphComponent.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ParagraphComponent.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ParagraphComponent.j(847708855968111L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ParagraphComponent.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ParagraphComponent.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ParagraphComponent.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = ParagraphComponent.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ParagraphComponent.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ParagraphComponent.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ParagraphComponent.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ParagraphComponent.j(847708855968111L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ParagraphComponent.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ParagraphComponent.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ParagraphComponent.j(847708855968111L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == 'b' || c == 'p' || c == 'g') {
                field = ParagraphComponent.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ParagraphComponent.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ParagraphComponent.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ParagraphComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ParagraphComponent.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

