/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$99
/* [decompilation] original superclass was java.lang.Record */ 
implements class_11280.class_11281 {
    private final float invoke12;
    private final float string90;
    private final float field73;
    private final float string151;
    private final float field114;
    private static final long a = RusherhackImpl47.a(-8788850993792886334L, -8091199372267239765L, MethodHandles.lookup().lookupClass()).a(252405102437873L);
    private static final Object[] b = new Object[13];
    private static final String[] c = new String[13];

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$99.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "\u0106", "\u0113", "\u03ea", "\u0544", "\u0154"}, this);
    }

    private Rusherhack$99(float f, float f2, float f3, float f4, float f5) {
        Rusherhack$99 c_8D1E27;
        float f6 = f5;
        Rusherhack$99 c_8D1E272 = c_8D1E27 = this;
        Rusherhack$99 c_8D1E273 = c_8D1E27;
        c_8D1E27.invoke12 = f;
        c_8D1E273.field73 = f2;
        c_8D1E273.string90 = f3;
        c_8D1E272.string151 = f4;
        c_8D1E272.field114 = f6;
    }

    @Override
    public void method_71104(ByteBuffer object) {
        long l = a ^ 0x3BABD3BF3333L;
        Rusherhack$99 c_8D1E27 = object2;
        Object object2 = object;
        object = c_8D1E27;
        Object object3 = object;
        Object object4 = object;
        Std140Builder.intoBuffer((ByteBuffer)object2).putFloat(((Rusherhack$99)object).invoke12).putVec2(((Rusherhack$99)object3).field73, ((Rusherhack$99)object3).string90).putVec2(((Rusherhack$99)object4).string151, ((Rusherhack$99)object4).field114);
    }

    public float field620() {
        long l = a ^ 0x3FFC6816BBAEL;
        return this.field73;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$99.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "\u0106", "\u0113", "\u03ea", "\u0544", "\u0154"}, this);
    }

    public float d() {
        long l = a ^ 0x3BA30B22786EL;
        return this.string90;
    }

    public float field442() {
        long l = a ^ 0x20EA6F866E5CL;
        return this.invoke12;
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$99 c_8D1E27 = object2;
        Object object2 = object;
        object = c_8D1E27;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$99.class, "\u0106;\u0113;\u03ea;\u0544;\u0154", "\u0106", "\u0113", "\u03ea", "\u0544", "\u0154"}, object, object2);
    }

    public float field108() {
        long l = a ^ 0x12C5D3AD1138L;
        return this.string151;
    }

    public float invoke33() {
        long l = a ^ 0x4D503C804B7CL;
        return this.field114;
    }

    static {
        Rusherhack$99.a();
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
            case 0 -> 36;
            case 1 -> 9;
            case 2 -> 49;
            case 3 -> 57;
            case 4 -> 11;
            case 5 -> 31;
            case 6 -> 48;
            case 7 -> 5;
            case 8 -> 26;
            case 9 -> 6;
            case 10 -> 35;
            case 11 -> 25;
            case 12 -> 44;
            case 13 -> 7;
            case 14 -> 47;
            case 15 -> 18;
            case 16 -> 30;
            case 17 -> 51;
            case 18 -> 29;
            case 19 -> 34;
            case 20 -> 21;
            case 21 -> 39;
            case 22 -> 19;
            case 23 -> 62;
            case 24 -> 40;
            case 25 -> 22;
            case 26 -> 8;
            case 27 -> 56;
            case 28 -> 41;
            case 29 -> 10;
            case 30 -> 52;
            case 31 -> 0;
            case 32 -> 16;
            case 33 -> 60;
            case 34 -> 43;
            case 35 -> 13;
            case 36 -> 45;
            case 37 -> 27;
            case 38 -> 12;
            case 39 -> 33;
            case 40 -> 20;
            case 41 -> 14;
            case 42 -> 55;
            case 43 -> 42;
            case 44 -> 3;
            case 45 -> 54;
            case 46 -> 58;
            case 47 -> 37;
            case 48 -> 1;
            case 49 -> 23;
            case 50 -> 53;
            case 51 -> 17;
            case 52 -> 46;
            case 53 -> 4;
            case 54 -> 28;
            case 55 -> 2;
            case 56 -> 15;
            case 57 -> 38;
            case 58 -> 32;
            case 59 -> 50;
            case 60 -> 24;
            case 61 -> 59;
            case 62 -> 63;
            default -> 61;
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
        Rusherhack$99.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Dm8\u000e)2Xw:R3&HtqC7.Nq+\u000e2*[sq\u0248";
        objectArray[1] = Float.TYPE;
        Rusherhack$99.c[1] = "java/lang/Float";
        objectArray[2] = "?UHjpv6[K#3{0[_!.}rXP\"{|.I\u000b\u0017i}m\u000e\u0015\u0006hp0^@6";
        objectArray[3] = "iB\u0000\u0006\u0000sjLX%Wifa\u0003\u0001Hxq";
        objectArray[4] = "r\tS%\u000f=y\u0006Bjn3r\rF0";
        objectArray[5] = " R\f\u001f\u0011'*NPx\u03caLz\u0015\u0013\n\u0013tzA\u0010\u001a";
        objectArray[6] = "@\u0006EV\u0013KJ\u001a\u00191\u0566 \u001aAZC\u0011\u0018\u001a\u0015YS";
        objectArray[7] = ":R[2a<}T]*\u0011{~R:%z9\u0003\u0017]1c8;\u0017\t2s\u0003:\u0017\u001d:*;:C\u001e*\u0011:\u007f\u0011\u001e8.}y\u0017\u0006H";
        objectArray[8] = "%\u0003\tv2gb\u0005\u000fnB9z\u0003QF?6r\u0012L\fxi{A\fk+#q\u001d65>gf\u000f\tr8a~\u007f";
        objectArray[9] = ")Q?egU#Mc\u0002\u0102>s\u0016 pe\u0006sB#`";
        objectArray[10] = "\f9\u0018`C\u0002\u0006%D\u0007\u0161iV~\u0007uAQV*\u0004e";
        objectArray[11] = "\u007f\nH#rg8\fN;\u0002 ;\n9=e1:vN`{*}NN4x:FO\u000bfx(y\b\r``X";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u001bZf*T\u0016\u0011F:M\u0163}A\u001dy?VEAIz/";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$99.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$99.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$99.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$99.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$99.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$99.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$99.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$99.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$99.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$99.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$99.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$99.b(327485771866740L, 0L);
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
        Method method = Rusherhack$99.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$99.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$99.a(l, l2);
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
                clazz3 = Rusherhack$99.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$99.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$99.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$99.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$99.b(327485771866740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$99.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$99.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$99.b(327485771866740L, 0L);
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
            if (c == '\u00e2' || c == 'C' || c == '$' || c == 'X') {
                field = Rusherhack$99.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$99.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$99.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$99" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$99.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

