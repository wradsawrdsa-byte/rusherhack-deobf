/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class DrawMode
/* [decompilation] original superclass was java.lang.Record */ {
    private final int field316;
    private final float A;
    private final int field109;
    private final boolean invoke23;
    private final boolean field276;
    private static Setting[] i;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{DrawMode.class, "\u025a;\u029e;\u0157;A;\u0149", "\u025a", "\u029e", "\u0157", "A", "\u0149"}, this);
    }

    public DrawMode withFill(int n) {
        long l = a ^ 0x3BF87193B485L;
        int n2 = n;
        DrawMode drawMode = this;
        DrawMode drawMode2 = drawMode;
        return new DrawMode((3 >> 1) != 0, n2, drawMode2.invoke23, drawMode2.A, drawMode.field109);
    }

    public static DrawMode outline(int n) {
        long l = a ^ 0x7EB8CFE07AA9L;
        return DrawMode.outline(n, 5 >> 2);
    }

    public DrawMode withOutline(float f, int n) {
        DrawMode drawMode;
        long l = a ^ 0x12CF88903339L;
        int n2 = n;
        DrawMode drawMode2 = drawMode = this;
        return new DrawMode(drawMode2.field276, drawMode2.field316, (5 >> 2) != 0, f, n2);
    }

    public DrawMode(boolean bl, int n, boolean bl2, float f, int n2) {
        DrawMode drawMode;
        int n3 = n2;
        DrawMode drawMode2 = drawMode = this;
        DrawMode drawMode3 = drawMode;
        drawMode.field276 = bl;
        drawMode3.field316 = n;
        drawMode3.invoke23 = bl2;
        drawMode2.A = f;
        drawMode2.field109 = n3;
    }

    public DrawMode withOutline(int n) {
        long l = a ^ 0x38096C4A7ED3L;
        int n2 = n;
        DrawMode drawMode = this;
        return drawMode.withOutline(1.0f, n2);
    }

    public boolean outline() {
        long l = a ^ 0x47354FC087F9L;
        return this.invoke23;
    }

    @Override
    public final boolean equals(Object object) {
        DrawMode drawMode = object2;
        Object object2 = object;
        object = drawMode;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{DrawMode.class, "\u025a;\u029e;\u0157;A;\u0149", "\u025a", "\u029e", "\u0157", "A", "\u0149"}, object, object2);
    }

    public int fillColor() {
        long l = a ^ 0x579594F559D6L;
        return this.field316;
    }

    public static String $(String string) {
        long l = a ^ 0x3D2D196E2DCFL;
        String string2 = string;
        int n = 2 ^ 3;
        int n2 = string2.length();
        int n3 = n2 - (4 ^ 5);
        char[] cArray = new char[n2];
        int n4 = 4;
        int unused0 = (2 ^ 5) << 4 ^ n << n;
        int n5 = n3;
        int n6 = 2 ^ 5;
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw DrawMode.a(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw DrawMode.a(class_1513);
        }
        return new String(cArray);
    }

    public boolean fill() {
        long l = a ^ 0xD3B9BFBFE42L;
        return this.field276;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{DrawMode.class, "\u025a;\u029e;\u0157;A;\u0149", "\u025a", "\u029e", "\u0157", "A", "\u0149"}, this);
    }

    public static DrawMode outline(float f, int n) {
        DrawMode drawMode;
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x74CF80861B49L;
                    String string = RenderContext.invoke86();
                    int n2 = n;
                    float f2 = f;
                    try {
                        try {
                            drawMode = new DrawMode((3 & 4) != 0, 5 >> 3, (3 >> 1) != 0, f2, n2);
                            if (string != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw DrawMode.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw DrawMode.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return drawMode;
    }

    public int outlineColor() {
        long l = a ^ 0x415642030F87L;
        return this.field109;
    }

    public float outlineWidth() {
        long l = a ^ 0x3CAD97885BCDL;
        return this.A;
    }

    public static DrawMode fill(int n) {
        DrawMode drawMode;
        long l = a ^ 0x60556A5D8DE7L;
        String string = RenderContext.invoke86();
        try {
            drawMode = new DrawMode((3 & 5) != 0, n, (3 >> 2) != 0, 0.0f, 5 >> 3);
            if (Setting.string140()) {
                RenderContext.string11("hM6mI");
            }
        }
        catch (class_151 class_1512) {
            throw DrawMode.a(class_1512);
        }
        return drawMode;
    }

    public static DrawMode fillAndOutline(int n, float f) {
        long l = a ^ 0x3E6FBAF924C9L;
        float f2 = f;
        int n2 = n;
        boolean bl = (2 ^ 3) != 0;
        int n3 = n2;
        return new DrawMode(bl, n3, bl, f2, ColorUtils.transparency(n3, 1.0f));
    }

    public static DrawMode fillAndOutline(int n, float f, int n2) {
        int n3 = n;
        n = n2;
        n2 = n3;
        boolean bl = (4 ^ 5) != 0;
        return new DrawMode(bl, n2, bl, f, n);
    }

    public static void string50(Setting[] settingArray) {
        i = settingArray;
    }

    public static Setting[] invoke72() {
        return i;
    }

    static {
        a = RusherhackImpl47.a(-3129657128472879038L, 70075055699503879L, MethodHandles.lookup().lookupClass()).a(79770244791642L);
        long l = a ^ 0x2A35AC9F345DL;
        b = new Object[31];
        c = new String[31];
        DrawMode.a();
        if (DrawMode.invoke72() == null) {
            DrawMode.a("\u00fa", (Object)new Setting[1], (long)-2311070902022034098L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 6;
            case 2 -> 22;
            case 3 -> 9;
            case 4 -> 24;
            case 5 -> 20;
            case 6 -> 36;
            case 7 -> 58;
            case 8 -> 15;
            case 9 -> 5;
            case 10 -> 60;
            case 11 -> 62;
            case 12 -> 51;
            case 13 -> 45;
            case 14 -> 29;
            case 15 -> 56;
            case 16 -> 37;
            case 17 -> 12;
            case 18 -> 34;
            case 19 -> 30;
            case 20 -> 13;
            case 21 -> 52;
            case 22 -> 8;
            case 23 -> 54;
            case 24 -> 44;
            case 25 -> 40;
            case 26 -> 1;
            case 27 -> 50;
            case 28 -> 31;
            case 29 -> 32;
            case 30 -> 38;
            case 31 -> 14;
            case 32 -> 48;
            case 33 -> 33;
            case 34 -> 39;
            case 35 -> 59;
            case 36 -> 47;
            case 37 -> 21;
            case 38 -> 61;
            case 39 -> 16;
            case 40 -> 55;
            case 41 -> 43;
            case 42 -> 7;
            case 43 -> 19;
            case 44 -> 53;
            case 45 -> 2;
            case 46 -> 26;
            case 47 -> 17;
            case 48 -> 49;
            case 49 -> 18;
            case 50 -> 3;
            case 51 -> 25;
            case 52 -> 0;
            case 53 -> 4;
            case 54 -> 57;
            case 55 -> 42;
            case 56 -> 28;
            case 57 -> 10;
            case 58 -> 35;
            case 59 -> 41;
            case 60 -> 11;
            case 61 -> 46;
            case 62 -> 23;
            default -> 27;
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
        DrawMode.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "m/00+\tq52l1\u001da6y}5\u0015g3#08\fks%{7\u0018g/yZ+\u001du\u00108z<";
        objectArray[1] = Float.TYPE;
        DrawMode.c[1] = "java/lang/Float";
        objectArray[2] = Integer.TYPE;
        DrawMode.c[2] = "java/lang/Integer";
        objectArray[3] = "KkCJ92@dR\u0005D*Sc[L";
        objectArray[4] = Character.TYPE;
        DrawMode.c[4] = "java/lang/Character";
        objectArray[5] = "{\u0006g6DK{\u0006pjHDaMptHQf<\"-\u0018";
        objectArray[6] = ":'\u0012\u0012t$&=\u0010Nn06>[_i#0{\u0000Ho=&{6Sj>'\u0000\u0001Uj\"";
        objectArray[7] = Boolean.TYPE;
        DrawMode.c[7] = "java/lang/Boolean";
        objectArray[8] = "\u00117:\tl\u0012\r-8Uv\u0006\u001d.sDr\u000e\u001b+)\t\u007f\u0017\u0017k/Bp\u0003\u001b7su{\t\u001a /dq\t\n %S";
        objectArray[9] = Void.TYPE;
        DrawMode.c[9] = "java/lang/Void";
        objectArray[10] = "u4'B@Zi.%\u001eZNy-n\u000f]]\u007fh3\tF[s('BaJn2)\u0002U";
        objectArray[11] = "/>\u000b2`p\u0006\u0007\u0017(b,\u001c\u0013\u0007+)=\u001b\u0000\u0001nt;\u0000\u0006\r.`p'\u0017\u00104n0\u0013I";
        objectArray[12] = "c4uX\"]J\riB \u0001P\u0019yAk\u0010W\n\u007f\u00046\u0016L\fsD\"]k\u001dn^,\u001d_C";
        objectArray[13] = "\u001cf\n+\u001dM\u0017i\u001bd|C\u001cb\u001f>";
        objectArray[14] = "Q\u0013\ne\u001b\n\u0017\u0018W+x\u0133lMU+D\r]\u0019Z}A2R\b\u000ep\u0000NU\u0010Xax";
        objectArray[15] = "Q/\u0018noy_xL<\u0017\u0540n|E,w|\b0\u001cjuA";
        objectArray[16] = "[Am\u0004cE\u000fN;\u0001\\\u001f\u0001J&q t[\u001a S\"\u001e\u0000\u001d8W\\OYN8Dm\u001b__-8";
        objectArray[17] = "F\u001f\r7\u0013v\u001d\u0019J\u0007\u02e8\u001d\u0017A\rl\u0000wLF\u0015h";
        objectArray[18] = "T\ra\u0007_&\u000f\u000b&7\u0173M\u0005Sa\\L'^TyX";
        objectArray[19] = "\u007f)uO{e$/2\u007f\u007f\u000e/?p\u0012f0j!6\u0018\u00165e7d\u000f(p{qn\u007f";
        objectArray[20] = "Y*[\n0\u0013\u0002,\u001c::\u0005N)F\\0xL2\u0017Ye\u0001\u000b1A:gAN&YP<FV\"'Q:\u0004\u0002 L\n<C2";
        objectArray[21] = ">\u001bVs]Ve\u001d\u0011C\u016f=h\u001cS#\r[$E\u0015!";
        objectArray[22] = "wC+=\u000f\u0010,El\r+{b[gnZ\u0002%X1";
        objectArray[23] = ")uP=\u001fbrs\u0017\r\u0220\t\u007frUmOo3+\u0013o";
        objectArray[24] = "B<m|3u\u0019:*L\u01af\u001e\u0019$m*,{\u00194m'^ Vb{4\"'N4jL";
        objectArray[25] = "a_3s\t]:YtC\u001bWvX\b>\u0018Rk^\"C\u001aI:[w:]Jl8uz\u0018]tR.}\u0000Y\nS(?T[a\b.xd";
        objectArray[26] = "b\u001c+Ec;6\u0013}@\\n5\u0018u\u0005<\nbGf\u0012\"`9@~\u0016\\";
        objectArray[27] = "y\u0016\u001a1Br?\u001dG\u007f!\u0456DHE\u007f\u001duu\u001cJ)\u0018J";
        objectArray[28] = "){;/'V',o}_\u018a\u0016(fm?Spd?+=n(j?~'\u0012/rio_";
        objectArray[29] = "I5b,\u001ey\u00123%\u001c\u03f2\u0012\u0012-bz\u0001w\u0012=bws";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "\u0007~uH'>\u0006-k\u001eC<A~q\u0002;)Azq\u00122@\u0001.k\u0012=*Z)s\u0016C>D'tA:yGq\u0017Cz<Pi}\u0018}$T\u0017";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = DrawMode.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                DrawMode.b[n] = clazz = Class.forName(c[n]);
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
        Field field = DrawMode.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = DrawMode.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = DrawMode.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = DrawMode.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DrawMode.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DrawMode.a(clazz3, string2, clazz2)) != null) {
                    DrawMode.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DrawMode.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DrawMode.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DrawMode.b(915733269441606L, 0L);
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
        Method method = DrawMode.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = DrawMode.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = DrawMode.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = DrawMode.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DrawMode.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DrawMode.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        DrawMode.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DrawMode.b(915733269441606L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DrawMode.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DrawMode.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DrawMode.b(915733269441606L, 0L);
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
            if (c == '\u00c2' || c == 'H' || c == '\u00c5' || c == '\u00ea') {
                field = DrawMode.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = DrawMode.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = DrawMode.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/DrawMode" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(DrawMode.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

