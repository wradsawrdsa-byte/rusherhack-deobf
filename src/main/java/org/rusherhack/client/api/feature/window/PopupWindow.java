/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class PopupWindow
extends Window {
    public WindowView rootView;
    public final List<WindowContent> content;
    private static final long a = RusherhackImpl47.a(2979583604348843105L, 8048362615544099806L, MethodHandles.lookup().lookupClass()).a(146556183676873L);
    private static final Object[] n = new Object[27];
    private static final String[] o = new String[27];

    @Override
    public WindowView getRootView() {
        long l = a ^ 0x74631D8AB192L;
        return this.rootView;
    }

    @Override
    public void onClose() {
        long l = a ^ 0x578BA86FED35L;
        RusherHackAPI.getWindowManager().closePopup(this);
    }

    public PopupWindow(String string, Window window, double d, double d2) {
        double d3;
        double d4;
        double d5;
        double d6;
        long l = a ^ 0x9EF37366287L;
        Setting[] settingArray = Window.field322();
        PopupWindow popupWindow = window2;
        Window window2 = window;
        window = popupWindow;
        if (window2 != null) {
            d6 = window2.getX() + window2.getWidth() / 2.0;
            d5 = d;
        } else {
            d6 = (float)Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f;
            d5 = d;
        }
        double d7 = d6 - d5 / 2.0;
        if (window2 != null) {
            d4 = window2.getY() + window2.getHeight() / 2.0;
            d3 = d2;
        } else {
            d4 = (float)Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f;
            d3 = d2;
        }
        window(string, d7, d4 - d3 / 2.0, d, d2);
        Window window3 = window;
        ((PopupWindow)window3).content = new ArrayList<WindowContent>();
        Window window4 = window;
        SimpleView simpleView = new SimpleView(window4, ((PopupWindow)window4).content);
        simpleView.setAlignment(SimpleView$Alignment.CENTER);
        ((PopupWindow)window3).rootView = simpleView;
        if (Setting.string140()) {
            PopupWindow.d("\u00cb", (Object)new Setting[4], (long)-2128587549272475886L, (long)l);
        }
    }

    public void addContent(WindowContent iScrollable) {
        long l = a ^ 0x63E6CF8D7347L;
        PopupWindow popupWindow = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = popupWindow;
        ((PopupWindow)iScrollable).content.add((WindowContent)iScrollable2);
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        PopupWindow popupWindow = this;
        return (2 & 5) != 0;
    }

    static {
        PopupWindow.d();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = PopupWindow.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 43;
            case 2 -> 45;
            case 3 -> 11;
            case 4 -> 30;
            case 5 -> 39;
            case 6 -> 36;
            case 7 -> 61;
            case 8 -> 17;
            case 9 -> 24;
            case 10 -> 29;
            case 11 -> 0;
            case 12 -> 52;
            case 13 -> 7;
            case 14 -> 46;
            case 15 -> 60;
            case 16 -> 8;
            case 17 -> 23;
            case 18 -> 28;
            case 19 -> 58;
            case 20 -> 37;
            case 21 -> 21;
            case 22 -> 49;
            case 23 -> 18;
            case 24 -> 31;
            case 25 -> 1;
            case 26 -> 48;
            case 27 -> 63;
            case 28 -> 26;
            case 29 -> 44;
            case 30 -> 55;
            case 31 -> 54;
            case 32 -> 4;
            case 33 -> 13;
            case 34 -> 51;
            case 35 -> 6;
            case 36 -> 25;
            case 37 -> 19;
            case 38 -> 22;
            case 39 -> 62;
            case 40 -> 40;
            case 41 -> 9;
            case 42 -> 33;
            case 43 -> 35;
            case 44 -> 12;
            case 45 -> 47;
            case 46 -> 14;
            case 47 -> 38;
            case 48 -> 42;
            case 49 -> 34;
            case 50 -> 41;
            case 51 -> 56;
            case 52 -> 32;
            case 53 -> 20;
            case 54 -> 27;
            case 55 -> 15;
            case 56 -> 2;
            case 57 -> 5;
            case 58 -> 53;
            case 59 -> 16;
            case 60 -> 59;
            case 61 -> 3;
            case 62 -> 50;
            default -> 57;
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
        PopupWindow.o[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = n;
        n[0] = "abeQ/w}xg\r5cm{,\u001c1kk~vQ<rg>q\u0006.vk},6\nk`tm\b\u0010c`qe\u001a/";
        objectArray[1] = "Wp9uI\bKj;)S\u001c[ip8W\u0014]l*uZ\rQ,8>Z\tMp;uL\u0014Vf1,\u0015*Ql:4L";
        objectArray[2] = Void.TYPE;
        PopupWindow.o[2] = "java/lang/Void";
        objectArray[3] = "P@k\f!`LZiP;t\\Y\"A?|Z\\x\f2eV\u001c^W }Z@DC0~~bE";
        objectArray[4] = "\u0004\u00065\u001a@5\u0018\u001c7FZ!\b\u001f|W^)\u000e\u001a&\u001aS0\u0002Z4QS4\u001e\u00067\u001aE)\u0005\u0010=C\u001c\u0010\u0004\u0004'De)\u0005\u0010=C";
        objectArray[5] = ".$cs9O2>a/#[\"=*>'S$8ps*J(xq4eM(8`2<\u00147?a*em(8`2<l(3s";
        objectArray[6] = "e[|\u0011v\u0007yA~Ml\u0013iB5\\k\u0000o\u0007hZp\u0006cG|\u0011W\u0017~]rQc";
        objectArray[7] = Boolean.TYPE;
        PopupWindow.o[7] = "java/lang/Boolean";
        objectArray[8] = "HmOX)\u0007TwM\u00043\u0013Dt\u0006\u00157\u001bBq\\X:\u0002N1]\u001fu\u0005NqL\u0019,\\QvM\u0001u!NrX\u001a>$Nz_R\u001a\u001eNxF\u001b>\u001cS";
        objectArray[9] = "y6Tt\u0018DP\u000fHn\u001a\u0018J\u001bXmQ\tM\b^(\f\u000fV\u000eRh\u0018Dq\u001fOr\u0016\u0004EA";
        objectArray[10] = "\\f\b++\u0016Bn\u0012dI\nEs";
        objectArray[11] = "zWm\u0005hEfMoYrQvN$HvYpK~\u0005{@|\u000bMGuRtIy";
        objectArray[12] = "W\u007f$w&KW\u007f3+*DM435*QJEch{";
        objectArray[13] = "(Bu3'\f4Xwo=\u0018$[<~9\u0010\"^f34\t.\u001egt{\u000e.^vr\"W1Ywj{*.]bq0/.Ue";
        objectArray[14] = "\u001al2g\n33U.}\bo)A>~C~.R8;\u001ex5T4{\n3\u0012E)a\u0004s&\u001b";
        objectArray[15] = "Jjzcv\u0013Aek,\u0017\u001dJnov";
        objectArray[16] = "Rf+ILO\u0004?7\f,\u0537n;#\u0012GTQ<.\n\u00126";
        objectArray[17] = "\u000466\\\u0006\u0015\u0002iy!\u0011\u0003\u0006.ky\u001d\u001f\u001c-\u0006\u0018A\u0000ZlvZ\u0007\u0006\u0004U?O\u0006\u001c\u001f/eS\u001d\u001ea";
        objectArray[18] = "g+ \u0005\r\u007f5!%XsY\u0017\u000b\u0004s)\u0012g+ \u0005\r\u007f5!%X";
        objectArray[19] = "b0}`z: v{>C\u02e5[:kb|79;\u007f!\u007fJ";
        objectArray[20] = "3^p xYl\u000e\"{D]`_Ky<R0Sw-#V}3wb'_n\fpo?\n\f";
        objectArray[21] = "ROT7\t\u007f\u000eH\u00121tw\u0005Ut3\u0012t\u000fVn;\u0012q\u0007DQR\u0011{XTW \u0017$\u0017)";
        objectArray[22] = "+\u000bg]\u000fu!\u0011}Y`lv\u0010\u007fy\u0001{nw8Z\f}(\u00188F\u0007n";
        objectArray[23] = "sf\u000f\u0006X<y|\u0015\u000274.|\u0017\u0011Q#I%\u0006G\u0007c$zV\u0015\\";
        objectArray[24] = "\u0012(\u001fd\u000bh\u0015k\u0002ltiFUH`I1NmGpDg";
        objectArray[25] = "\u001b| 'Tr\u0010,# :gG?\u00159[sL&1;F\u001c\u0017%$fDqE/!;:%D?'#@\u007fX$%]";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "!\u0003d\u000b-+cEbU\u0014\u019e\u0018\tr\t+&z\bfJ([!V\u007fKj!{JdI\u0014";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindow.i(l, l2);
            object = PopupWindow.n[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindow.n[n] = clazz = Class.forName(o[n]);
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
        Field field = PopupWindow.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindow.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = PopupWindow.i(l, l2);
        Object object = PopupWindow.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindow.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindow.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindow.e(clazz3, string2, clazz2)) != null) {
                    PopupWindow.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindow.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindow.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindow.j(1087939432182670L, 0L);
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
        Method method = PopupWindow.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindow.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = PopupWindow.i(l, l2);
        Object object = PopupWindow.n[n];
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
                clazz3 = PopupWindow.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindow.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindow.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindow.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindow.j(1087939432182670L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindow.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindow.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindow.j(1087939432182670L, 0L);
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
            if (c == '\u00a4' || c == '\u00e2' || c == '\u00ce' || c == '\u00d6') {
                field = PopupWindow.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindow.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PopupWindow.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/PopupWindow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

