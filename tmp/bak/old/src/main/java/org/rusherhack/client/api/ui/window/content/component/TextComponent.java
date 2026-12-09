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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public class TextComponent
extends WindowContent {
    public String text;
    private static int[] field264;
    private static final long c;
    private static final Object[] f;
    private static final String[] g;

    public TextComponent(Window window, String object) {
        TextComponent textComponent = object2;
        Object object2 = object;
        object = textComponent;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return 5 >> 3;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        long l = c ^ 0x71F6212FEC6DL;
        TextComponent textComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = textComponent;
        TextComponent.a("\u00fc", (Object)TextComponent.a("\u00fc", (Object)windowContent, (long)5879786231670498219L, (long)l), (Object)TextComponent.a("\u00fc", (Object)windowContent, (long)5879884981952365739L, (long)l), (double)TextComponent.a("\u00d0", (Object)windowContent, (long)5881663380596507121L, (long)l), (double)TextComponent.a("\u00d0", (Object)windowContent, (long)5881315462194610136L, (long)l), (int)-1, (long)5881194313338200057L, (long)l);
    }

    @Override
    public double getHeight() {
        long l = c ^ 0x32DA9A4245F5L;
        return this.getFontRenderer().getFontHeight();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2 = n;
        TextComponent textComponent = this;
        return 5 >> 3;
    }

    public void setText(String object) {
        long l = c ^ 0xB91B2926E59L;
        TextComponent textComponent = object2;
        Object object2 = object;
        object = textComponent;
        ((TextComponent)object).text = object2;
    }

    @Override
    public double getWidth() {
        long l = c ^ 0x6FBB7447CDE7L;
        return this.getFontRenderer().getStringWidth(this.getText());
    }

    public String getText() {
        long l = c ^ 0xA62FEF844ADL;
        return this.text;
    }

    public TextComponent(Window window, String object, boolean bl) {
        long l = c ^ 0xF9677A95267L;
        TextComponent textComponent = object2;
        Object object2 = object;
        Object object3 = object = textComponent;
        ((TextComponent)object3).text = "";
        ((TextComponent)object3).text = object2;
    }

    public TextComponent(Window iScrollable) {
        super((Window)iScrollable2);
        long l = c ^ 0x580CDF7E7902L;
        TextComponent textComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textComponent;
        ((TextComponent)iScrollable).text = "";
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        TextComponent textComponent = this;
        return (2 & 5) != 0;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        TextComponent textComponent = this;
        return (3 & 4) != 0;
    }

    public static void field551(int[] nArray) {
        field264 = nArray;
    }

    public static int[] invoke8() {
        return field264;
    }

    static {
        c = RusherhackImpl47.a(-3769758096259267902L, 7060846882447157366L, MethodHandles.lookup().lookupClass()).a(212331595003257L);
        long l = c ^ 0x1C8A5FC8C334L;
        f = new Object[20];
        g = new String[20];
        TextComponent.b();
        if (TextComponent.invoke8() != null) {
            TextComponent.a("h", (Object)new int[1], (long)9133360773247672158L, (long)l);
        }
    }

    private static int e(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 22;
            case 2 -> 32;
            case 3 -> 56;
            case 4 -> 7;
            case 5 -> 42;
            case 6 -> 15;
            case 7 -> 2;
            case 8 -> 8;
            case 9 -> 10;
            case 10 -> 47;
            case 11 -> 1;
            case 12 -> 9;
            case 13 -> 41;
            case 14 -> 25;
            case 15 -> 16;
            case 16 -> 45;
            case 17 -> 37;
            case 18 -> 35;
            case 19 -> 62;
            case 20 -> 13;
            case 21 -> 17;
            case 22 -> 40;
            case 23 -> 4;
            case 24 -> 23;
            case 25 -> 60;
            case 26 -> 5;
            case 27 -> 20;
            case 28 -> 43;
            case 29 -> 30;
            case 30 -> 53;
            case 31 -> 3;
            case 32 -> 52;
            case 33 -> 19;
            case 34 -> 63;
            case 35 -> 55;
            case 36 -> 36;
            case 37 -> 34;
            case 38 -> 27;
            case 39 -> 24;
            case 40 -> 44;
            case 41 -> 18;
            case 42 -> 54;
            case 43 -> 31;
            case 44 -> 39;
            case 45 -> 38;
            case 46 -> 61;
            case 47 -> 57;
            case 48 -> 0;
            case 49 -> 59;
            case 50 -> 6;
            case 51 -> 14;
            case 52 -> 51;
            case 53 -> 46;
            case 54 -> 21;
            case 55 -> 29;
            case 56 -> 12;
            case 57 -> 26;
            case 58 -> 50;
            case 59 -> 48;
            case 60 -> 28;
            case 61 -> 11;
            case 62 -> 33;
            default -> 58;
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
        TextComponent.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u007fW<\u0013K.cM>OQ:sNu^U2uK/\u0013X+y\u000b)XW?uWu[V5d\u000b\u0012{V5dw>S]>b@)";
        objectArray[1] = Double.TYPE;
        TextComponent.g[1] = "java/lang/Double";
        objectArray[2] = "n\u000b\b\u000eQnr\u0011\nRKzb\u0012ACOrd\u0017\u001b\u000eBkhW\u001aI\rlh\u0017\u000bOT5b\u0016\u0001TFuuW8IM\u007fn\u000e,OMod\u0017\u001b";
        objectArray[3] = "=FK*eW!\\Iv\u007fC1_\u0002g{K7ZX*vR;\u001aYm9U;ZHk`\f1[BprL&\u001aOkzR=ZIjc\f\u0006QTpTM?DCjrL&";
        objectArray[4] = "\u001dC\u007f(W\b\u0016Lng*\u0010\u0005Kg.";
        objectArray[5] = Integer.TYPE;
        TextComponent.g[5] = "java/lang/Integer";
        objectArray[6] = "\u0016;";
        objectArray[7] = "\u000f#";
        objectArray[8] = Void.TYPE;
        TextComponent.g[8] = "java/lang/Void";
        objectArray[9] = "\u0006Cx\u0017*\r\rLiXK\u0003\u0006Gm\u0002";
        objectArray[10] = "\u0007:\"d\u0005{P*0{t0>cbi\u0005;\u0001>g{\r";
        objectArray[11] = "r\u0001{<\r\u001cx\u000e.!2\u009eH]%'O\u00001[%!Np";
        objectArray[12] = "\u0011zS\u0013)\n\u001bu\u0006\u000e\u0016\u001aFk\u0011u,\u001aKd\u0000O&\u001bW%";
        objectArray[13] = "mcn_z\u000bca>b}\u0013kp\b\u001ek\bd`SXm\t}biRl\u0015<\u000fjYr\u0018y07\\`\u0010\u00026h\u0001`\u0012=km\u0013hi9~<^|\u000f~3/\u0010\u0011P9l\"\u0019.\r<~*b";
        objectArray[14] = "\u000e\u0017+gX\u0000\u0000\u0015{Z\\\u000f\u001d5q<O\"\f\u001ay:ObX@u+H]\u0005Eg#3";
        objectArray[15] = "&\r1OU&q\u001d#P$l\u001fTqBUf \ttP]";
        objectArray[16] = "OP>\t.\u0014E_k\u0014\u0011\u04abu\f`\u0012l\b\f\n`\u0014mxHTd\u000el\u0013\u000bK0U\u0011";
        objectArray[17] = ".&)\u0001\u0018\u0000y6;\u001eiTz:\u001c\b\u000fGM+4\u0003\u0004Az<R\u0000\u0005\u0006*-0\u000e\u0007V\u0017";
        objectArray[18] = "\u0012X9k$1\u001cZiV >\u0001ox,.5\u0012ke:33}\u000ex60>G\u0004y*qSD\u000fg'4l\u0019\nu/O";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "Z:/x\u001dRP5ze\"Q\r'MsRB`am~]SZklb\u001c>";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextComponent.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                TextComponent.f[n] = clazz = Class.forName(g[n]);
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
        Field field = TextComponent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextComponent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = TextComponent.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = TextComponent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextComponent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextComponent.c(clazz3, string2, clazz2)) != null) {
                    TextComponent.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextComponent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextComponent.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextComponent.f(674300894683165L, 0L);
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
        Method method = TextComponent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextComponent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = TextComponent.e(l, l2);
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
                clazz3 = TextComponent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextComponent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextComponent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextComponent.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextComponent.f(674300894683165L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextComponent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextComponent.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextComponent.f(674300894683165L, 0L);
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
            if (c == '\u00d0' || c == '\u00c1' || c == '\u00c4' || c == 'B') {
                field = TextComponent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextComponent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextComponent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/TextComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextComponent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

