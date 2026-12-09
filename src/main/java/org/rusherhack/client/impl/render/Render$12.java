/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$21;
import org.rusherhack.local.LocalAccess;

public final class Render$12
/* [decompilation] original superclass was java.lang.Record */ 
implements class_11280.class_11281 {
    private final boolean field128;
    private final float field293;
    private final float string27;
    private final boolean field57;
    private final boolean string110;
    private final float field465;
    private final float field310;
    private final float field594;
    private final boolean field404;
    private final int field247;
    private final int field257;
    private static final long a = RusherhackImpl47.a(-1726149201901478763L, 7683991086050298053L, MethodHandles.lookup().lookupClass()).a(107522234108118L);
    private static final Object[] b = new Object[27];
    private static final String[] c = new String[27];

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$12.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "\u0449", "\u017a", "\u00f6", "\u0276", "\u0230", "\u0443", "\u0245", "\u0167", "\u03e4", "\u0293", "\u0532"}, this);
    }

    public float f() {
        long l = a ^ 0x204316ED16EFL;
        return this.field293;
    }

    public float method23() {
        long l = a ^ 0x68FD050348F4L;
        return this.field310;
    }

    public int field379() {
        long l = a ^ 0x7FE56715823L;
        return this.field247;
    }

    @Override
    public void method_71104(ByteBuffer object) {
        int n;
        Std140Builder std140Builder;
        block22: {
            block23: {
                int n2;
                Std140Builder std140Builder2;
                String string;
                block20: {
                    block21: {
                        int n3;
                        Std140Builder std140Builder3;
                        block18: {
                            block19: {
                                int n4;
                                Std140Builder std140Builder4;
                                block16: {
                                    block17: {
                                        long l = a ^ 0x433A6260432L;
                                        string = Render$21.field582();
                                        Render$12 c_59A8F5 = object2;
                                        Object object2 = object;
                                        object = c_59A8F5;
                                        try {
                                            try {
                                                Object object3 = object;
                                                std140Builder4 = Std140Builder.intoBuffer((ByteBuffer)object2).putVec2(((Render$12)object3).field465, ((Render$12)object3).string27);
                                                n4 = ((Render$12)object).field57;
                                                if (string == null) break block16;
                                                if (n4 == 0) break block17;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Render$12.a(class_1512);
                                            }
                                            n4 = 2 ^ 3;
                                            break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Render$12.a(class_1513);
                                        }
                                    }
                                    n4 = 0;
                                }
                                try {
                                    try {
                                        std140Builder3 = std140Builder4.putInt(n4).putFloat(((Render$12)object).field293).putInt(((Render$12)object).field247);
                                        n3 = ((Render$12)object).string110;
                                        if (string == null) break block18;
                                        if (n3 == 0) break block19;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Render$12.a(class_1514);
                                    }
                                    n3 = 3 >> 1;
                                    break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw Render$12.a(class_1515);
                                }
                            }
                            n3 = 0;
                        }
                        try {
                            try {
                                std140Builder2 = std140Builder3.putInt(n3).putInt(((Render$12)object).field257);
                                n2 = ((Render$12)object).field128;
                                if (string == null) break block20;
                                if (n2 == 0) break block21;
                            }
                            catch (class_151 class_1516) {
                                throw Render$12.a(class_1516);
                            }
                            n2 = 5 >> 2;
                            break block20;
                        }
                        catch (class_151 class_1517) {
                            throw Render$12.a(class_1517);
                        }
                    }
                    n2 = 0;
                }
                try {
                    try {
                        std140Builder = std140Builder2.putInt(n2);
                        n = ((Render$12)object).field404;
                        if (string == null) break block22;
                        if (n == 0) break block23;
                    }
                    catch (class_151 class_1518) {
                        throw Render$12.a(class_1518);
                    }
                    n = 5 >> 2;
                    break block22;
                }
                catch (class_151 class_1519) {
                    throw Render$12.a(class_1519);
                }
            }
            n = 0;
        }
        std140Builder.putInt(n).putFloat(((Render$12)object).field310).putFloat(((Render$12)object).field594);
    }

    public float v() {
        long l = a ^ 0x2B96E77BBFD5L;
        return this.string27;
    }

    public float string65() {
        long l = a ^ 0x78FC791E20L;
        return this.field465;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$12.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "\u0449", "\u017a", "\u00f6", "\u0276", "\u0230", "\u0443", "\u0245", "\u0167", "\u03e4", "\u0293", "\u0532"}, this);
    }

    public boolean string14() {
        long l = a ^ 0x5524033F22B6L;
        return this.string110;
    }

    public boolean string41() {
        long l = a ^ 0x6919ECC7FA1AL;
        return this.field128;
    }

    public boolean field466() {
        long l = a ^ 0x333F70349EC1L;
        return this.field404;
    }

    @Override
    public final boolean equals(Object object) {
        Render$12 c_59A8F5 = object2;
        Object object2 = object;
        object = c_59A8F5;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$12.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "\u0449", "\u017a", "\u00f6", "\u0276", "\u0230", "\u0443", "\u0245", "\u0167", "\u03e4", "\u0293", "\u0532"}, object, object2);
    }

    public float string36() {
        long l = a ^ 0x1056F79BE355L;
        return this.field594;
    }

    public boolean field409() {
        long l = a ^ 0xF4CA8688F7CL;
        return this.field57;
    }

    public int string107() {
        long l = a ^ 0x731D325C4512L;
        return this.field257;
    }

    private Render$12(float f, float f2, boolean bl, float f3, int n, boolean bl2, int n2, boolean bl3, boolean bl4, float f4, float f5) {
        Render$12 c_59A8F5;
        float f6 = f5;
        Render$12 c_59A8F52 = c_59A8F5 = this;
        Render$12 c_59A8F53 = c_59A8F5;
        Render$12 c_59A8F54 = c_59A8F5;
        Render$12 c_59A8F55 = c_59A8F5;
        Render$12 c_59A8F56 = c_59A8F5;
        c_59A8F5.field465 = f;
        c_59A8F56.string27 = f2;
        c_59A8F56.field57 = bl;
        c_59A8F55.field293 = f3;
        c_59A8F55.field247 = n;
        c_59A8F54.string110 = bl2;
        c_59A8F54.field257 = n2;
        c_59A8F53.field128 = bl3;
        c_59A8F53.field404 = bl4;
        c_59A8F52.field310 = f4;
        c_59A8F52.field594 = f6;
    }

    static {
        Render$12.a();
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
            case 0 -> 57;
            case 1 -> 33;
            case 2 -> 31;
            case 3 -> 53;
            case 4 -> 3;
            case 5 -> 26;
            case 6 -> 36;
            case 7 -> 4;
            case 8 -> 46;
            case 9 -> 47;
            case 10 -> 51;
            case 11 -> 20;
            case 12 -> 0;
            case 13 -> 55;
            case 14 -> 1;
            case 15 -> 8;
            case 16 -> 22;
            case 17 -> 59;
            case 18 -> 48;
            case 19 -> 6;
            case 20 -> 50;
            case 21 -> 10;
            case 22 -> 44;
            case 23 -> 38;
            case 24 -> 25;
            case 25 -> 60;
            case 26 -> 39;
            case 27 -> 52;
            case 28 -> 43;
            case 29 -> 62;
            case 30 -> 27;
            case 31 -> 13;
            case 32 -> 58;
            case 33 -> 11;
            case 34 -> 34;
            case 35 -> 32;
            case 36 -> 56;
            case 37 -> 23;
            case 38 -> 37;
            case 39 -> 7;
            case 40 -> 49;
            case 41 -> 12;
            case 42 -> 63;
            case 43 -> 19;
            case 44 -> 24;
            case 45 -> 15;
            case 46 -> 41;
            case 47 -> 17;
            case 48 -> 42;
            case 49 -> 18;
            case 50 -> 16;
            case 51 -> 61;
            case 52 -> 54;
            case 53 -> 30;
            case 54 -> 5;
            case 55 -> 35;
            case 56 -> 29;
            case 57 -> 21;
            case 58 -> 45;
            case 59 -> 40;
            case 60 -> 14;
            case 61 -> 9;
            case 62 -> 28;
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
        Render$12.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "+\u001d)\u001a\tL7\u0007+F\u0013X'\u0004`W\u0017P!\u0001:\u001a\u0012T4\u0003`F\u001eW \n<\u001a\u025a";
        objectArray[1] = Float.TYPE;
        Render$12.c[1] = "java/lang/Float";
        objectArray[2] = Boolean.TYPE;
        Render$12.c[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        Render$12.c[3] = "java/lang/Integer";
        objectArray[4] = "\u001a\u0003\u0019\u0011t\f\u0013\r\u001aX7\u0001\u0015\r\u000eZ*\u0007W\u000e\u0001Y\u007f\u0006\u000b\u001fZlm\u0007HXD}l\n\u0015\b\u0011M";
        objectArray[5] = ";COtP\u001b8M\u0017W\u0007\u00014`Ls\u0018\u0010#";
        objectArray[6] = "b\u001an\rP~~\u0000lQJjn\u0003'@Nbh\u0006}\rKf}\u0004'QGei\r{\r\u010b";
        objectArray[7] = "\u0001OK/sU\n@Z`\u000eM\u0019GS)";
        objectArray[8] = "<Jya_5<Jn=S:&\u0001n#S/!p<z\u0003";
        objectArray[9] = "8sk[\u0006j3|z\u0014gd8w~N";
        objectArray[10] = "CD>\nR%\u001fWhw\u0213B\u001dX7\u0014\u001b,IC4\u000b";
        objectArray[11] = "Z\fV\u007f\u0014\u0011\u0006\u001f\u0000\u0002\u0426v\u0007\u0012\u000bk\u001d\u001aYM_h";
        objectArray[12] = " 5\u0006/@H|&PR\u014b/=~]7\u0003D!q\t";
        objectArray[13] = "V}iT7U\nn?)\u02302K62LtYW9f";
        objectArray[14] = "vCw@F5*P!=\u0150R+]*TO>u\u0002~W";
        objectArray[15] = "2M'\u00006Zn^q}\u02d4=/\u0006|\u0018uV3\t(";
        objectArray[16] = "#t\r\r\u0015;\u007fg[p\u0092\\~jP\u0019\u001c0 5\u0004\u001a";
        objectArray[17] = "\";:\f\u0012\\~(lq\u0387;\u007f%g\u0018\u001bW!z3\u001b";
        objectArray[18] = "W\u0019\nQ\u0000}\u0011\u0010UF`b\u0011\u000e1Z\u000b l\u000b^\n\u0005 \u0007\u0017Q^`c]O\n\r\u000b\u007fR\u001bo\f\u000b\u007f\n\u0012\bJ\u0002 \u001dr";
        objectArray[19] = "^0%!pO\u00189z6\u0010I\u0003''\rmF\u000b6:G+R\u0001<~(}Z\u001b?@|{M\u0003;':r\u0012\u0014[";
        objectArray[20] = "\u0018#:\u001fD3D0lb\u0270TF?3\u0001\r:\u0012$0\u001e";
        objectArray[21] = "{z%fEj=szq%u=m\u0001fY\rzw/c\u0015c.l,|%6+t&`Bp\"+1\u0000";
        objectArray[22] = "F\u0019\u001a[27J\u0006\u000f_\f\u0515zK\tOc2\u0011HYIm\r";
        objectArray[23] = "`\u0011\u000b%`+<\u0002]X\u0458L}ZP=#'aU\u0004";
        objectArray[24] = "4:x\u001aC\u000fr3'\r#\u0010r-S\u0018D\u0001sQdM\u001e\r5:xBJh4:x\u001aC\u000fr3'\r#";
        objectArray[25] = "\t\u0014\u001a(~GU\u0007LUn P\u000b\u001d18]\u0000W\u001b9\u0007\u001d\b\u000f\u0018jzMT\t\u0010U";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "B\u0014\u0005R\"m\u001e\u0007S/\u0561\n__^JaaCP\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$12.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$12.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$12.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$12.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$12.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$12.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$12.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$12.a(clazz3, string2, clazz2)) != null) {
                    Render$12.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$12.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$12.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$12.b(651066743663928L, 0L);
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
        Method method = Render$12.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$12.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$12.a(l, l2);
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
                clazz3 = Render$12.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$12.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$12.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$12.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$12.b(651066743663928L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$12.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$12.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$12.b(651066743663928L, 0L);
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
            if (c == 'j' || c == 'Y' || c == 'T' || c == '\u00df') {
                field = Render$12.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$12.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$12.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$12.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

