/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.PinnableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.local.LocalAccess;

public interface IWindowManager
extends IFeatureManager<Window> {
    public static final long a = RusherhackImpl47.a(8443492949335726736L, 7573948414025078736L, MethodHandles.lookup().lookupClass()).a(264230903412023L);
    public static final Object[] f = new Object[35];
    public static final String[] g = new String[35];

    public IFontRenderer getFontRenderer();

    public WindowHandlerBase getWindowHandler();

    public IRenderer2D getRenderer();

    public void popupWindow(Window var1);

    public void closePopup(Window var1);

    public void moveToTop(Window var1);

    @Nullable
    default public Window getFocusedWindow() {
        block11: {
            Object object = null;
            block10: {
                Object object2 = null;
                boolean bl = false;
                block8: {
                    block9: {
                        long l = a ^ 0x6A7A47B72D3DL;
                        bl = Colors$ColorMode.S();
                        IWindowManager iWindowManager = this;
                        object2 = this = iWindowManager.getVisibleWindows();
                        try {
                            try {
                                if (bl) break block8;
                                if (!object2.isEmpty()) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw IWindowManager.a(class_1512);
                            }
                            return null;
                        }
                        catch (class_151 class_1513) {
                            throw IWindowManager.a(class_1513);
                        }
                    }
                    Object object3 = this;
                    object2 = object3.get(object3.size() - (3 & 5));
                }
                object = this = (Window)object2;
                try {
                    try {
                        if (bl) break block10;
                        if (!((Window)object).isFocused()) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw IWindowManager.a(class_1514);
                    }
                    object = this;
                }
                catch (class_151 class_1515) {
                    throw IWindowManager.a(class_1515);
                }
            }
            return object = null;
        }
        return null;
    }

    default public List<Window> getVisibleWindows() {
        int n = 0;
        IWindowManager iWindowManager = null;
        boolean bl = false;
        block18: {
            block17: {
                long l = a ^ 0x77729CF92259L;
                bl = Colors$ColorMode.S();
                iWindowManager = window;
                try {
                    if (Globals.mc.field_1755 == RusherHackAPI.getThemeManager().getWindowsScreen()) break block17;
                    n = 2 ^ 3;
                    break block18;
                }
                catch (class_151 class_1512) {
                    throw IWindowManager.a(class_1512);
                }
            }
            n = 0;
        }
        int n2 = n;
        ArrayList<Window> arrayList = new ArrayList<Window>();
        Iterator iterator = iWindowManager.getFeatures().iterator();
        block14: while (true) {
            block21: {
                int n3 = 0;
                block19: {
                    Iterator iterator2 = iterator;
                    while (true) {
                        block20: {
                            if (!iterator2.hasNext()) break block14;
                            Window window = (Window)iterator.next();
                            try {
                                try {
                                    try {
                                        n3 = n2;
                                        if (bl) break block19;
                                        if (n3 == 0) break;
                                    }
                                    catch (class_151 class_1513) {
                                        throw IWindowManager.a(class_1513);
                                    }
                                    n3 = window instanceof PinnableWindow;
                                    if (bl) break block20;
                                }
                                catch (class_151 class_1514) {
                                    throw IWindowManager.a(class_1514);
                                }
                                if (n3 == 0) continue block14;
                            }
                            catch (class_151 class_1515) {
                                throw IWindowManager.a(class_1515);
                            }
                            n3 = ((PinnableWindow)window).isPinned() ? 1 : 0;
                        }
                        try {
                            try {
                                if (bl) break block19;
                                if (n3 != 0) break;
                            }
                            catch (class_151 class_1516) {
                                throw IWindowManager.a(class_1516);
                            }
                            iterator2 = iterator;
                        }
                        catch (class_151 class_1517) {
                            throw IWindowManager.a(class_1517);
                        }
                    }
                    n3 = window.isHidden() ? 1 : 0;
                }
                try {
                    if (!bl) {
                        if (n3 != 0) continue;
                    }
                    break block21;
                }
                catch (class_151 class_1518) {
                    throw IWindowManager.a(class_1518);
                }
                n3 = arrayList.add(window) ? 1 : 0;
            }
            if (bl) break;
        }
        return arrayList = null;
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 a(class_151 class_1512) {
        return class_1512 = null;
    }

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3 = null;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 15;
            case 2 -> 8;
            case 3 -> 22;
            case 4 -> 10;
            case 5 -> 44;
            case 6 -> 7;
            case 7 -> 29;
            case 8 -> 61;
            case 9 -> 5;
            case 10 -> 31;
            case 11 -> 47;
            case 12 -> 62;
            case 13 -> 59;
            case 14 -> 42;
            case 15 -> 24;
            case 16 -> 45;
            case 17 -> 39;
            case 18 -> 58;
            case 19 -> 35;
            case 20 -> 17;
            case 21 -> 28;
            case 22 -> 63;
            case 23 -> 9;
            case 24 -> 26;
            case 25 -> 40;
            case 26 -> 6;
            case 27 -> 51;
            case 28 -> 19;
            case 29 -> 20;
            case 30 -> 41;
            case 31 -> 56;
            case 32 -> 27;
            case 33 -> 2;
            case 34 -> 49;
            case 35 -> 37;
            case 36 -> 54;
            case 37 -> 3;
            case 38 -> 13;
            case 39 -> 53;
            case 40 -> 0;
            case 41 -> 12;
            case 42 -> 11;
            case 43 -> 16;
            case 44 -> 30;
            case 45 -> 21;
            case 46 -> 1;
            case 47 -> 23;
            case 48 -> 4;
            case 49 -> 48;
            case 50 -> 38;
            case 51 -> 36;
            case 52 -> 14;
            case 53 -> 46;
            case 54 -> 50;
            case 55 -> 34;
            case 56 -> 52;
            case 57 -> 32;
            case 58 -> 18;
            case 59 -> 25;
            case 60 -> 60;
            case 61 -> 43;
            case 62 -> 33;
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
        IWindowManager.g[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "F\u0016R-$TX\u001eHbFH_\u0003";
        objectArray[1] = ";zWiyc0uF&\u0018m;~B|";
        objectArray[2] = Boolean.TYPE;
        IWindowManager.g[2] = "java/lang/Boolean";
        objectArray[3] = "\u0013\u0012\u0019sZM\r\u001a\u0003<=L\u001c\u0001\u000ef\u001bJ";
        objectArray[4] = "y/U^;;e5W\u0002!/u6\u001c\u0013%'s3F^(>\u007fsA\t::s0\u001c3&\"y/AT\n!z2@=&*s";
        objectArray[5] = "\u000b_\u001fCuk\u0000P\u000e\f\u0012s\u0004L\b@7b";
        objectArray[6] = "`!cy\u0004D|;a%\u001ePl8*4\u001aXj=py\u0017Af}q>XEg6i2Xx[;a:\u0013|n=e0\u0013C";
        objectArray[7] = "\u0002]w\u001d/]\u0002]`A#R\u0018\u0016`_#G\u001fg7\u0000u";
        objectArray[8] = "\u0004v,xvX\u0018l.$lL\boe5hD\u000ej?xe]\u0002*-3eY\u001ev.xsD\u0005`$!*}\u0002j%7fA\u000eS\"8`B\u001c";
        objectArray[9] = "1VI\u001e\fg-LKB\u0016s=O\u0000S\u0012{;JZ\u001e\u001fb7\n|E\rz;VfQ\u001dy\u001ftg";
        objectArray[10] = "V2:0\u001bdJ(8l\u0001pZ+s}\u0005x\\.)0\baPn;{\beL280\u001exW$2iGFP.9q\u001e";
        objectArray[11] = "I\u001f7 \u00049I\u001f |\b6ST b\b#T%p?Y";
        objectArray[12] = "dQRB>\u001exKP\u001e$\nhH\u001b\u000f \u0002nMAB-\u001bb\rF\u0015?\u001fnN\u001b%\u001b\u0002eGZ\u001b\u0001\neBR\t>";
        objectArray[13] = " _SmiY _D1eV:\u0014D/eC=e\u0016v5";
        objectArray[14] = "8E7]\fC$_5\u0001\u0016W4\\~\u0010\u0012_2Y$]\u001fF>\u0019\u0017\u001f\u0011T6[#";
        objectArray[15] = ">\u0010='f\u007f\"\n?{|k2\ttj{x4L<lu~$\u0010?']L4\u0003.|fo\u001c\u00034hso#";
        objectArray[16] = Integer.TYPE;
        IWindowManager.g[16] = "java/lang/Integer";
        objectArray[17] = "2C2SfboX6M\t6oTPMr8hLcsh?nOqW\tg}\u0016g\u00142'bN\u000e";
        objectArray[18] = "f2S\u001c\t\u0007&-\u000buXP4M\u001cOR\\%=\u0007\u001e[<a6\u000b\t\u0001E:&V\t1";
        objectArray[19] = "&\bu~\rje_u fjbwj*\u001bptU\rx\u001dme\tt#\r0e9";
        objectArray[20] = "_ue\u0004e[\u001fj=m&\u0001\u0013g[\u0007=\u0000\u0001w;\u0000a\u0012\u001e\n";
        objectArray[21] = "/w\u0014\u0003$.lqL\u0004D*xa\nn5vvq\u000b\u001e.'\u007f\u0011";
        objectArray[22] = "61\u00194\u000eol1\u00119wT\r5S9\u000b?tnCd\u000b\u000f";
        objectArray[23] = "\u001f`l,U7_\u007f4E\u0002a]\u001f8%\rl\\\u007f?y\u001fs!nh&\rqQu9/m";
        objectArray[24] = ";\u0013\u0016\rJK;\u001b\u0000K;E|\u001f\u0000\u0018GCzr@\u0017YI`\u0010\u0003\u0011\u0001N\u0000";
        objectArray[25] = "\u001bH/&K\bZ\u000f  +ZJM\u001c$MY@N8\u001e@OJ\\%E\u0017KU\n25BXV^C";
        objectArray[26] = "k\u0006_5\u001f\u0007+\u0019\u0007\\FG\u0018\u001c\u0019 V<l\u0002\u0007 \u0017E7\u0012Z '";
        objectArray[27] = "\u0004_L\u001bXKH\u0001A\n<FBe\\\u0003ZJU=\u0004\u001eZ[\tD_\u000e\u0007[9";
        objectArray[28] = "5\u0012pP3.z\u0011l\u0007\\.f\u000eW\n1$f7b\f5.f\b\u000bV%-h\u00126\u0017b\"nr";
        objectArray[29] = "^:\u0017\u0014 \u007f\u001dm\u0017JK\u007f\u001aK\u000eG's\u0007\u000bVP-bQr\r@pba";
        objectArray[30] = ")CfBdSjE>E\u0004Qz^BBtM\u0013\u001c\u007fIx\u0001jGo\u0014x1";
        objectArray[31] = "OA\u0013M\u0011\u0002\u000e\bK\u000e\u007f\u0007\u001e\u0015\u001e\u0019(P@EGuC\u0017\rC\u000b\u0005\u0016\u0004\u000e\u0017";
        objectArray[32] = "Z#\u0012\"%^\u00078\u0016<J\fjyA#5\u0001\u00115\u0013g7e['P\".\u001e\u0017u\u0014 J";
        objectArray[33] = ">5dg$ro+8y\u001d*dL0 twa'qi,4";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "\u0010@w\u000b-\u001bG\u001bvXO\t\u0014]@^&\u001a\u0004[cHO]\u0018MrB ]\u0010[43";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IWindowManager.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                IWindowManager.f[n] = clazz = Class.forName(g[n]);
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
        Field field = IWindowManager.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IWindowManager.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IWindowManager.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = IWindowManager.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IWindowManager.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IWindowManager.a(clazz3, string2, clazz2)) != null) {
                    IWindowManager.f[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IWindowManager.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IWindowManager.f[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IWindowManager.b(96119080696235L, 0L);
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
        Method method = IWindowManager.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IWindowManager.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IWindowManager.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = IWindowManager.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IWindowManager.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IWindowManager.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IWindowManager.f[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IWindowManager.b(96119080696235L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IWindowManager.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IWindowManager.f[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IWindowManager.b(96119080696235L, 0L);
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
            if (c == '\u00da' || c == 'S' || c == 'a' || c == '\u00f6') {
                field = IWindowManager.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IWindowManager.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IWindowManager.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/system/IWindowManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IWindowManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

