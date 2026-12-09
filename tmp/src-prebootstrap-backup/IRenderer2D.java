/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IRenderer2D
extends IScissorable {
    public static final long a = RusherhackImpl47.a(3547816986019946142L, -8698217494313071257L, MethodHandles.lookup().lookupClass()).a(184144981264698L);
    public static final Object[] f = new Object[14];
    public static final String[] g = new String[14];

    public boolean isBuilding();

    default public void drawOutlinedRectangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        long l = a ^ 0x4FC8D944D28CL;
        int n3 = n2;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawRectangle(d, d2, d3, d4, f, n, n3);
    }

    public void begin(class_332 var1, IFontRenderer var2);

    default public void drawRectangleOutline(double d, double d2, double d3, double d4, float f, int n) {
        long l = a ^ 0x2262A9483E49L;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawRectangle(d, d2, d3, d4, f, 3 >> 2, n2);
    }

    default public void drawGraphicRectangle(IGraphic object, double d, double d2, double d3, double d4, double d5) {
        long l = a ^ 0x2172BC53F396L;
        IRenderer2D iRenderer2D = object2;
        Object object2 = object;
        object = iRenderer2D;
        IRenderer2D.b("p", (Object)object, (Object)object2, (double)d, (double)d2, (double)d3, (double)d4, (float)1.0f, (double)d5, (long)8477366803628451262L, (long)l);
    }

    default public void drawCircleOutline(double d, double d2, double d3, float f, int n) {
        long l = a ^ 0xF73E340F4BCL;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawCircle(d, d2, d3, f, 5 >> 3, n2);
    }

    default public void drawRectangle(double d, double d2, double d3, double d4, int n) {
        long l = a ^ 0x63E9889ECE18L;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawRectangle(d, d2, d3, d4, 0.0f, n2, 3 & 4);
    }

    default public void drawCircle(double d, double d2, double d3, int n) {
        long l = a ^ 0x1B7364F71D19L;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawCircle(d, d2, d3, 0.0f, n2, 2 & 5);
    }

    default public void drawRoundedRectangle(double d, double d2, double d3, double d4, double d5, int n) {
        long l = a ^ 0x34A60FF2F381L;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawRoundedRectangle(d, d2, d3, d4, d5, 0.0f, n2, 3 ^ 3);
    }

    public void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void begin(Matrix3x2fStack var1);

    public void drawLine(double var1, double var3, double var5, double var7, float var9, int var10);

    public IFontRenderer getFontRenderer();

    public void flushQueue();

    default public void drawGraphicRectangle(IGraphic object, double d, double d2, double d3, double d4) {
        long l = a ^ 0x44E1722DFB0FL;
        IRenderer2D iRenderer2D = object2;
        Object object2 = object;
        object = iRenderer2D;
        IRenderer2D.b("p", (Object)object, (Object)object2, (double)d, (double)d2, (double)d3, (double)d4, (double)0.0, (long)9024770415609719946L, (long)l);
    }

    default public void drawOutlinedCircle(double d, double d2, double d3, float f, int n, int n2) {
        long l = a ^ 0x5FB55D628203L;
        int n3 = n2;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawCircle(d, d2, d3, f, n, n3);
    }

    public void begin(Matrix3x2fStack var1, IFontRenderer var2);

    default public void drawTriangleOutline(double d, double d2, double d3, double d4, float f, int n) {
        long l = a ^ 0x32878501606CL;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawTriangle(d, d2, d3, d4, f, 5 >> 3, n2);
    }

    public void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11);

    default public void drawEllipse(double d, double d2, double d3, double d4, int n) {
        long l = a ^ 0x635C209DBC8FL;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawEllipse(d, d2, d3, d4, 0.0f, n2, 5 >> 3);
    }

    public void drawTriangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void begin(class_332 var1);

    public void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11);

    public void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14);

    default public void drawTriangle(double d, double d2, double d3, double d4, int n) {
        long l = a ^ 0x7E62BE7FBB5EL;
        int n2 = n;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawTriangle(d, d2, d3, d4, 0.0f, n2, 3 & 4);
    }

    default public void drawOutlinedTriangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        long l = a ^ 0x31D9292981B5L;
        int n3 = n2;
        IRenderer2D iRenderer2D = this;
        iRenderer2D.drawTriangle(d, d2, d3, d4, f, n, n3);
    }

    public void end();

    default public void drawCircle(double d, double d2, double d3, float f, int n, int n2) {
        long l = a ^ 0x7F3B52700019L;
        int n3 = n2;
        IRenderer2D iRenderer2D = this;
        double d4 = d3;
        iRenderer2D.drawEllipse(d, d2, d4, d4, f, n, n3);
    }

    public void queue(Runnable var1);

    public void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13);

    // [decompilation] static initialiser removed: illegal in interfaces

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
            case 0 -> 12;
            case 1 -> 10;
            case 2 -> 21;
            case 3 -> 26;
            case 4 -> 33;
            case 5 -> 31;
            case 6 -> 5;
            case 7 -> 45;
            case 8 -> 57;
            case 9 -> 24;
            case 10 -> 34;
            case 11 -> 50;
            case 12 -> 30;
            case 13 -> 46;
            case 14 -> 25;
            case 15 -> 49;
            case 16 -> 4;
            case 17 -> 20;
            case 18 -> 3;
            case 19 -> 37;
            case 20 -> 63;
            case 21 -> 58;
            case 22 -> 53;
            case 23 -> 23;
            case 24 -> 8;
            case 25 -> 56;
            case 26 -> 39;
            case 27 -> 47;
            case 28 -> 6;
            case 29 -> 59;
            case 30 -> 44;
            case 31 -> 43;
            case 32 -> 17;
            case 33 -> 19;
            case 34 -> 42;
            case 35 -> 29;
            case 36 -> 11;
            case 37 -> 48;
            case 38 -> 16;
            case 39 -> 28;
            case 40 -> 51;
            case 41 -> 36;
            case 42 -> 14;
            case 43 -> 52;
            case 44 -> 40;
            case 45 -> 13;
            case 46 -> 62;
            case 47 -> 35;
            case 48 -> 32;
            case 49 -> 2;
            case 50 -> 41;
            case 51 -> 9;
            case 52 -> 15;
            case 53 -> 1;
            case 54 -> 61;
            case 55 -> 7;
            case 56 -> 54;
            case 57 -> 22;
            case 58 -> 27;
            case 59 -> 18;
            case 60 -> 60;
            case 61 -> 38;
            case 62 -> 55;
            default -> 0;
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
        IRenderer2D.g[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "\u0006R;D\r\n\u001aH9\u0018\u0017\u001e\nKr\t\u0013\u0016\fN(D\u001e\u000f\u0000\u000e.\u000f\u0011\u001b\fRr#-\u001a\u0007D9\u0018\u001a\r[d";
        objectArray[1] = Double.TYPE;
        IRenderer2D.g[1] = "java/lang/Double";
        objectArray[2] = Float.TYPE;
        IRenderer2D.g[2] = "java/lang/Float";
        objectArray[3] = Integer.TYPE;
        IRenderer2D.g[3] = "java/lang/Integer";
        objectArray[4] = Void.TYPE;
        IRenderer2D.g[4] = "java/lang/Void";
        objectArray[5] = "co\u0002gdh\u007fu\u0000;~|ovK*ztis\u0011gwme3\u0017,xyioK.d||u\f*8TKo\u00049~to";
        objectArray[6] = "dq\u001d<gHo~\fs\u0006Fdu\b)";
        objectArray[7] = "c_\u0012e1\rf\u001f\u0007\u0019a\r`\u001e'cd\u000fi\u0000\u0003C`\u001cu\b\u000evi\u001a\tZ\u0011ga\u0016r\u0002\u001aapwr\u0003\u0016tf\u000e5\u001e\u0005\u0019v\u0015w\f\u0003`1\bda\u0013{s\u001ab\u0018Tf`wr\u0003\u0016tf\u000e5\u001e\u0005\u00194\u0017v\u001eQt5\u001e9]hbo\td\n\u0011%r\u001a\tZX$pJ6Q\u0005v=w";
        objectArray[8] = "9$y00\u0005<dlL`\u0005:eN(h\u001e+anLw\u001d-wh50\u0000>\u001ax.r\u00128c?3a\u007f(x}!g\u0006oenLw\u001d-wh50\u0000>\u001a:,s\u0000jw;%<CS g+lA#b90c\u007fi~d,2\u000f+ \u007f#\fDc'~q3O>u3L";
        objectArray[9] = "[7s>po^wfB oXvB#6~Ud\t9.k\\bp~3x1rk<!~H5v/LnSwd)5)Nd\t{,jN0dz%%\r\t3&+u\u000fyqx0z13m%,+Aq3>#\u0015\n94?q*\u0001dfrL";
        objectArray[10] = "\nsMyS\u0017\u000f3X\u0005\u0003\u0017\t2k\u007f\u000e\u0004\u0006\"Sho\u0016\u00023Zn\u0016Q\u001f 7~\r\u0013\r&N9\u0010\u0000`6U{\u0002\u0006\u0019qHho\u0016\u00023Zn\u0016Q\u001f 7<\u000f\u0012\u001ftZ=\u0006]\\M\ra\b\r^=O?\u0013\u0002`wSb\u000fS\u00105\ry\u0000m[}\nxRRP X5o";
        objectArray[11] = "!I\u0006\u0001\u0013a$\t\u0013}Ca\"\b&\u0010Dg\"\u0011\u0013\u0019B\u001b0\u0015\u0002\u0010Dbw\b\u0011}Ty5\u001a\u0017\u0004\u0013d&w\u0007\u001fQv \u000e@\u0002B\u001b0\u0015\u0002\u0010Dbw\b\u0011}\u0016{4\bE\u0010\u0017r{K|GK|+I\f\u0005\u0015g$wF\u0019H{u\u0007\u0004GStKLL@R&tG\u0011\u0012\u001f\u001b";
        objectArray[12] = "f5fz\u0010Kcus\u0006@KetFaQW`fp\\AZpbziH\\\fp~xAZu7ck,JnuqmU\rsf\u001c}NOa`e:S\\\fp~xAZu7ck,JnuqmU\rsf\u001c?LNs2q>E\u00010\u000b&bKQ2{d<P^\f1xaL\u000f|s&zC17;!{\u0011\u000e<fs6,";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "S\u0014\f\u001a\u0014FVT\u0019fDFPU9\u001cADYK\u001d<EWEC\u0010\tLQ9\u0011\u000f\u0018D]BI\u0004\u001eU<BH\b\u000bCE\u0005U\u001bfS^GG\u001d\u001f\u0014CT*\r\u0004VQRSJ\u0019E<BH\b\u000bCE\u0005U\u001bfS^GG\u001d\u001f\u0014CT*MV\u0015A\u0004\u0015F\u000bG\f9";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IRenderer2D.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                IRenderer2D.f[n] = clazz = Class.forName(g[n]);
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
        Field field = IRenderer2D.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IRenderer2D.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IRenderer2D.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = IRenderer2D.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRenderer2D.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IRenderer2D.a(clazz3, string2, clazz2)) != null) {
                    IRenderer2D.f[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRenderer2D.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRenderer2D.f[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRenderer2D.b(463526860715720L, 0L);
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
        Method method = IRenderer2D.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IRenderer2D.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IRenderer2D.a(l, l2);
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
                clazz3 = IRenderer2D.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRenderer2D.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRenderer2D.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRenderer2D.f[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRenderer2D.b(463526860715720L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRenderer2D.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRenderer2D.f[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRenderer2D.b(463526860715720L, 0L);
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
            if (c == '\u00d6' || c == 'I' || c == '\u00c2' || c == 'm') {
                field = IRenderer2D.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IRenderer2D.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IRenderer2D.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/IRenderer2D" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IRenderer2D.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

