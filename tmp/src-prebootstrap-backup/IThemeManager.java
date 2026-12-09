/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.theme;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_437;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IThemeManager {
    public static final long a = RusherhackImpl47.a(1254095432078887781L, -1113710435026794554L, MethodHandles.lookup().lookupClass()).a(166438480938061L);
    public static final Object[] d = new Object[12];
    public static final String[] e = new String[12];

    public ITheme getDefaultTheme();

    public void registerTheme(ITheme var1);

    public class_437 getClickGuiScreen();

    public class_437 getWindowsScreen();

    default public PanelHandlerBase<?> getClickGuiHandler() {
        long l = a ^ 0x14C51D459382L;
        return this.getClickGuiTheme().getClickGuiHandler();
    }

    public ITheme getHudTheme();

    @Deprecated
    default public ITheme getCurrentTheme() {
        long l = a ^ 0xF67FEFA7AC0L;
        return this.getClickGuiTheme();
    }

    default public HudHandlerBase getHudHandler() {
        long l = a ^ 0x520B576AE242L;
        return this.getHudTheme().getHudHandler();
    }

    default public WindowHandlerBase getWindowHandler() {
        long l = a ^ 0x65191854A7BAL;
        return this.getWindowsTheme().getWindowHandler();
    }

    public ITheme getWindowsTheme();

    public class_437 getHudEditorScreen();

    public ITheme getClickGuiTheme();

    // [decompilation] static initialiser removed: illegal in interfaces

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3 = null;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 22;
            case 2 -> 56;
            case 3 -> 51;
            case 4 -> 5;
            case 5 -> 23;
            case 6 -> 41;
            case 7 -> 59;
            case 8 -> 18;
            case 9 -> 36;
            case 10 -> 24;
            case 11 -> 57;
            case 12 -> 34;
            case 13 -> 62;
            case 14 -> 16;
            case 15 -> 55;
            case 16 -> 48;
            case 17 -> 10;
            case 18 -> 49;
            case 19 -> 40;
            case 20 -> 31;
            case 21 -> 35;
            case 22 -> 60;
            case 23 -> 44;
            case 24 -> 29;
            case 25 -> 14;
            case 26 -> 58;
            case 27 -> 53;
            case 28 -> 26;
            case 29 -> 30;
            case 30 -> 45;
            case 31 -> 11;
            case 32 -> 9;
            case 33 -> 46;
            case 34 -> 47;
            case 35 -> 61;
            case 36 -> 50;
            case 37 -> 28;
            case 38 -> 25;
            case 39 -> 6;
            case 40 -> 15;
            case 41 -> 3;
            case 42 -> 54;
            case 43 -> 7;
            case 44 -> 12;
            case 45 -> 33;
            case 46 -> 52;
            case 47 -> 37;
            case 48 -> 1;
            case 49 -> 20;
            case 50 -> 42;
            case 51 -> 0;
            case 52 -> 21;
            case 53 -> 13;
            case 54 -> 8;
            case 55 -> 17;
            case 56 -> 63;
            case 57 -> 39;
            case 58 -> 2;
            case 59 -> 4;
            case 60 -> 38;
            case 61 -> 43;
            case 62 -> 19;
            default -> 32;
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
        IThemeManager.e[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] = "\u001c5\u0014\u001dZ&\u0000/\u0016A@2\u0010,]PD:\u0016)\u0007\u001dI#\u001ai\u0006Z\u0006'\u001b\"\u001eV\u0006\u001a'/\u0016^M\u001e\u0012)\u0012TM!";
        objectArray[1] = "-;\u0004\u0004201!\u0006X($!\"MI,,''\u0017\u0004!5+g\u0016Cn1*,\u000eOn\f\u0016!\u0006G%";
        objectArray[2] = " gj!\u0005\u000e<}h}\u001f\u001a,~#l\u001b\u0012*{y!\u0016\u000b&;xfY\u000b.{hcY+.{hc?\u001a!qaj\u00059.fh";
        objectArray[3] = "RBut,{NXw(6o^[<92gX^ft?~T\u001eg3pfHT<\u0012+juQ|>2kOrs);";
        objectArray[4] = "^'G\u0010d\"B=EL~6R>\u000e]z>T;T\u0010w'X{UW8 X;DQayf<NZy y4NZz2C\u0017AMs";
        objectArray[5] = "\bt\u007fZ$.\u0003{n\u0015E \bpjO";
        objectArray[6] = "\u001f\u00026Ye?A\u0005p`{5\u00056*\u0001\u007f;6\u0000/<t5\u001c\u0010NYxi\u0007\u00160\u0004/&E}";
        objectArray[7] = "\u001c\u001178QkAFxz:zH\u0001F;VUL\u001bj\"Wo%Go|^uB\u0001\u007f6D\u0015";
        objectArray[8] = "UGurE(\u000b@3K[\"Oxp'h/^]`K\r#\u0002Ff5PtM\u0004\r";
        objectArray[9] = "-0M\u0016Des7\u000b/Zo7\u0010TIYe44iOXg&O\fC\u0004| 1Q\u0014K>K";
        objectArray[10] = "\"+,<d\u0000\u007f|c~\u000f\u0011v;B#i\u0012|8]+i\u0012\u007f*gB4\u0017$=yyhD {\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "O,c+\u007f]\u0012{,i\u0014L\u001b<\u00191uH\u0015\u000f/4TJ\u0010,68n#O;\"n(R\u0012#6<\u0014";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IThemeManager.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                IThemeManager.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = IThemeManager.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IThemeManager.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IThemeManager.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = IThemeManager.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IThemeManager.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IThemeManager.a(clazz3, string2, clazz2)) != null) {
                    IThemeManager.d[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IThemeManager.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IThemeManager.d[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IThemeManager.b(359960981621324L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IThemeManager.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IThemeManager.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IThemeManager.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = IThemeManager.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IThemeManager.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IThemeManager.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IThemeManager.d[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IThemeManager.b(359960981621324L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IThemeManager.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IThemeManager.d[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IThemeManager.b(359960981621324L, 0L);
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
            if (c == 'A' || c == '\u00c1' || c == 'd' || c == '\u00de') {
                field = IThemeManager.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IThemeManager.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IThemeManager.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/theme/IThemeManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IThemeManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

