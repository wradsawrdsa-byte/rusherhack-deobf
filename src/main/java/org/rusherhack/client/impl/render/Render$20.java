/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class Render$20
/* [decompilation] original superclass was java.lang.Record */ 
implements IFeature {
    private final class_3298 Y;
    private final class_2960 field535;
    private final ShaderType field534;
    private final String method26;
    private static String[] invoke114;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    @Override
    public final boolean equals(Object object) {
        Render$20 c_9C4F03 = object2;
        Object object2 = object;
        object = c_9C4F03;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$20.class, "\u0231;\u04c5;Y;\u04c4", "\u0231", "\u04c5", "Y", "\u04c4"}, object, object2);
    }

    @Override
    public String getDescription() {
        return "";
    }

    public String string72() {
        long l = a ^ 0x1D444A1A9CDEL;
        return this.method26;
    }

    public class_3298 invoke99() {
        long l = a ^ 0x333600D619F7L;
        return this.Y;
    }

    public ShaderType field212() {
        long l = a ^ 0x7422D862624FL;
        return this.field534;
    }

    public class_2960 field341() {
        long l = a ^ 0x1A14035AE4D3L;
        return this.field535;
    }

    @Override
    public String getName() {
        long l = a ^ 0x22FA02ED370EL;
        return this.method26;
    }

    public Render$20(String string, class_2960 class_29602, class_3298 class_32982, ShaderType object) {
        Render$20 c_9C4F03 = object2;
        Object object2 = object;
        Object object3 = object = c_9C4F03;
        Object object4 = object;
        ((Render$20)object4).method26 = string;
        ((Render$20)object4).field535 = class_29602;
        ((Render$20)object3).Y = class_32982;
        ((Render$20)object3).field534 = object2;
    }

    @Override
    public String getDisplayName() {
        long l = a ^ 0x5E7416F7514EL;
        Render$20 c_9C4F03 = this;
        int n = c_9C4F03.method26.indexOf("/");
        try {
            if (n != -1) {
                return c_9C4F03.method26.substring(n + (3 & 5));
            }
        }
        catch (class_151 class_1512) {
            throw Render$20.a(class_1512);
        }
        return IFeature.super.getDisplayName();
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$20.class, "\u0231;\u04c5;Y;\u04c4", "\u0231", "\u04c5", "Y", "\u04c4"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$20.class, "\u0231;\u04c5;Y;\u04c4", "\u0231", "\u04c5", "Y", "\u04c4"}, this);
    }

    public static void field206(String[] stringArray) {
        invoke114 = stringArray;
    }

    public static String[] string55() {
        return invoke114;
    }

    static {
        a = RusherhackImpl47.a(8117431070379777000L, -367405742433015110L, MethodHandles.lookup().lookupClass()).a(182435456277873L);
        long l = a ^ 0x6053647075B8L;
        b = new Object[22];
        c = new String[22];
        Render$20.a();
        if (Render$20.string55() != null) {
            Render$20.a("\u00d3", (Object)new String[2], (long)-2334036623899831440L, (long)l);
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
            case 0 -> 24;
            case 1 -> 50;
            case 2 -> 48;
            case 3 -> 31;
            case 4 -> 19;
            case 5 -> 4;
            case 6 -> 60;
            case 7 -> 8;
            case 8 -> 11;
            case 9 -> 34;
            case 10 -> 6;
            case 11 -> 33;
            case 12 -> 49;
            case 13 -> 28;
            case 14 -> 51;
            case 15 -> 20;
            case 16 -> 43;
            case 17 -> 10;
            case 18 -> 13;
            case 19 -> 36;
            case 20 -> 55;
            case 21 -> 45;
            case 22 -> 44;
            case 23 -> 25;
            case 24 -> 14;
            case 25 -> 40;
            case 26 -> 38;
            case 27 -> 61;
            case 28 -> 30;
            case 29 -> 27;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 17;
            case 33 -> 32;
            case 34 -> 41;
            case 35 -> 3;
            case 36 -> 59;
            case 37 -> 54;
            case 38 -> 57;
            case 39 -> 9;
            case 40 -> 35;
            case 41 -> 2;
            case 42 -> 58;
            case 43 -> 23;
            case 44 -> 26;
            case 45 -> 21;
            case 46 -> 1;
            case 47 -> 56;
            case 48 -> 53;
            case 49 -> 15;
            case 50 -> 37;
            case 51 -> 0;
            case 52 -> 46;
            case 53 -> 52;
            case 54 -> 5;
            case 55 -> 29;
            case 56 -> 42;
            case 57 -> 39;
            case 58 -> 62;
            case 59 -> 7;
            case 60 -> 63;
            case 61 -> 16;
            case 62 -> 18;
            default -> 22;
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
        Render$20.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "f\nu\u007fU\u001cz\u0010w#O\bj\u0013<2K\u0000l\u0016f\u007fN\u0004y\u0014<#B\u0007m\u001d`\u007f\u03b8";
        objectArray[1] = "+UF(\b=+UQt\u000421\u001eQj\u0004'6o\u00033T";
        objectArray[2] = "B\u0010bD Y^\n`\u0018:MN\t+\t=^HLp\u001e;@^LS\u000f _D\rk";
        objectArray[3] = "\u00190=2A\u001f\u0012?,}<\u0007\u00018%4";
        objectArray[4] = Integer.TYPE;
        Render$20.c[4] = "java/lang/Integer";
        objectArray[5] = "G\u0005;bq\fG\u0005,>}\u0003]N, }\u0016Z?|~%]";
        objectArray[6] = "_9=]t=*\u00196RerW\u0001%Ul;?";
        objectArray[7] = Void.TYPE;
        Render$20.c[7] = "java/lang/Void";
        objectArray[8] = "H<B4KL=\u001cI;Z\u0003@\u0004Z<SJ(";
        objectArray[9] = "]M&\u001aja]M1FfnG\u00061Xf{@w`\r18";
        objectArray[10] = "\u0015N?+D\u007f\u001c@<b\u0007r\u001a@(`\u001atXR:dMu\u0004R|VAq\u0012D QP`\u0013";
        objectArray[11] = "U]?\u0012\u001c9^R.]}7UY*\u0007";
        objectArray[12] = ")W\n4gA1J\u001eJ_<rVK+i]#]H%";
        objectArray[13] = "+s\u00048\u0003j3n\u0010F\u04a7\u0017unG4Qk7)@|";
        objectArray[14] = "E+0\u001as\u0005]6$d\u04d6x\u001a$r\u001b'AA3r[";
        objectArray[15] = "WdU/HEOyAQ\u02358\t;B#L\u0000\nh\u00124!";
        objectArray[16] = "Dk(\u0003<O\\v<}<2\u001d0(\u0010$\f\u001c1,\u001cU\u000b\u0019p8\fk\n\u0018t4}";
        objectArray[17] = "c/G\u0014&\u0019+7U\u0017\u0016\u0000?:A^Q\u000fYlUE,Q!$MW/abnIQ/\u001a&(@E\u0016";
        objectArray[18] = "\u0002g\u0013n\u0000B\u001az\u0007\u0010\u018d?\\8\u0004b\u0004\u0007_kTui\u0003\u0013~\u001ch\u0005\u0004\u001a9\t\u0010";
        objectArray[19] = "aM<.m\u001fyP(P\u023db;R*j4\u001asJ8i";
        objectArray[20] = "fO%k\u001aS.W7h*P!\\5-PJ:YNj\u0012N#\u000f5.TG76t(A\u0011lN<0S\u0012\\";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "M\u0012gP>'\u000e\u0012m\u000eNyw\u0012\u007f\u0006te\u000fZg\u0014wUMQmW~-\u0005I\u007fTN";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$20.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$20.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$20.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$20.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$20.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$20.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$20.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$20.a(clazz3, string2, clazz2)) != null) {
                    Render$20.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$20.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$20.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$20.b(802798541085658L, 0L);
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
        Method method = Render$20.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$20.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$20.a(l, l2);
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
                clazz3 = Render$20.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$20.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$20.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$20.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$20.b(802798541085658L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$20.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$20.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$20.b(802798541085658L, 0L);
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
            if (c == 'm' || c == '$' || c == 'r' || c == '\u00f1') {
                field = Render$20.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$20.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$20.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$20" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$20.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

