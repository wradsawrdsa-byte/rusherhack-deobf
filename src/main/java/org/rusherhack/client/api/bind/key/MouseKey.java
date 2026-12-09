/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package org.rusherhack.client.api.bind.key;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.local.LocalAccess;

public final class MouseKey
extends GLFWKey {
    private static final long b = RusherhackImpl47.a(-8098009234418144689L, -5156315665248978561L, MethodHandles.lookup().lookupClass()).a(62040235622526L);
    private static final Object[] h = new Object[24];
    private static final String[] i = new String[24];

    public int hashCode() {
        long l = b ^ 0x395C8715900BL;
        return this.getLabel((3 >> 1) != 0).hashCode() + this.getKeyCode() + this.getScanCode();
    }

    public boolean equals(Object object) {
        boolean bl;
        block12: {
            block13: {
                int n;
                block14: {
                    int n2;
                    block15: {
                        long l = b ^ 0x4A442D000F07L;
                        String[] stringArray = GLFWKey.Z();
                        MouseKey mouseKey = object2;
                        Object object2 = object;
                        object = mouseKey;
                        try {
                            bl = object2 instanceof MouseKey;
                            if (stringArray != null) break block12;
                            if (!bl) break block13;
                        }
                        catch (class_151 class_1512) {
                            throw MouseKey.a(class_1512);
                        }
                        object2 = (MouseKey)object2;
                        try {
                            try {
                                try {
                                    try {
                                        n = ((GLFWKey)object2).getKeyCode();
                                        n2 = ((GLFWKey)object).getKeyCode();
                                        if (stringArray != null) break block14;
                                        if (n == n2) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1513) {
                                        throw MouseKey.a(class_1513);
                                    }
                                    n = ((GLFWKey)object2).getScanCode();
                                    n2 = ((GLFWKey)object).getScanCode();
                                    if (stringArray != null) break block14;
                                }
                                catch (class_151 class_1514) {
                                    throw MouseKey.a(class_1514);
                                }
                                if (n == n2) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1515) {
                                throw MouseKey.a(class_1515);
                            }
                            return (3 >> 1) != 0;
                        }
                        catch (class_151 class_1516) {
                            throw MouseKey.a(class_1516);
                        }
                    }
                    n = 0;
                    n2 = 1;
                }
                return n != 0;
            }
            bl = false;
        }
        return bl;
    }

    public MouseKey(int n) {
        super(n, -1);
        int n2 = n;
        MouseKey mouseKey = this;
    }

    @Override
    public String getLabel(boolean bl) {
        long l = b ^ 0x72B9CEC4FB78L;
        boolean bl2 = bl;
        MouseKey mouseKey = this;
        return GLFWConstants.getMouseKeyString(mouseKey.getKeyCode(), bl2);
    }

    @Override
    public String getDisplayLabel() {
        long l = b ^ 0xFCE86595F8FL;
        return this.getLabel((3 & 5) != 0).replace(RenderImpl3.field201("j"), "");
    }

    @Override
    public boolean isKeyDown() {
        int n;
        block5: {
            int n2;
            block6: {
                long l = b ^ 0xF6219E6EAC3L;
                String[] stringArray = GLFWKey.Z();
                try {
                    try {
                        n = GLFW.glfwGetMouseButton((long)GLFW.glfwGetCurrentContext(), (int)this.getKeyCode());
                        n2 = 2 ^ 3;
                        if (stringArray != null) break block5;
                        if (n == n2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw MouseKey.a(class_1512);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1513) {
                    throw MouseKey.a(class_1513);
                }
            }
            n = 0;
            n2 = 1;
        }
        return (n) != 0;
    }

    static {
        MouseKey.c();
    }

    private static class_151 a(class_151 class_1512) {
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
            case 0 -> 63;
            case 1 -> 30;
            case 2 -> 58;
            case 3 -> 9;
            case 4 -> 41;
            case 5 -> 23;
            case 6 -> 42;
            case 7 -> 2;
            case 8 -> 53;
            case 9 -> 24;
            case 10 -> 35;
            case 11 -> 22;
            case 12 -> 25;
            case 13 -> 51;
            case 14 -> 21;
            case 15 -> 39;
            case 16 -> 20;
            case 17 -> 44;
            case 18 -> 48;
            case 19 -> 34;
            case 20 -> 14;
            case 21 -> 49;
            case 22 -> 61;
            case 23 -> 17;
            case 24 -> 7;
            case 25 -> 13;
            case 26 -> 31;
            case 27 -> 32;
            case 28 -> 54;
            case 29 -> 56;
            case 30 -> 50;
            case 31 -> 28;
            case 32 -> 57;
            case 33 -> 10;
            case 34 -> 33;
            case 35 -> 3;
            case 36 -> 37;
            case 37 -> 6;
            case 38 -> 8;
            case 39 -> 15;
            case 40 -> 62;
            case 41 -> 26;
            case 42 -> 16;
            case 43 -> 60;
            case 44 -> 52;
            case 45 -> 43;
            case 46 -> 0;
            case 47 -> 11;
            case 48 -> 5;
            case 49 -> 59;
            case 50 -> 38;
            case 51 -> 29;
            case 52 -> 27;
            case 53 -> 40;
            case 54 -> 1;
            case 55 -> 36;
            case 56 -> 18;
            case 57 -> 46;
            case 58 -> 4;
            case 59 -> 12;
            case 60 -> 19;
            case 61 -> 47;
            case 62 -> 45;
            default -> 55;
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
        MouseKey.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "\u0004qHvd6\u0001dCvo-\rt\u0001\u001fD\u0007<";
        objectArray[1] = Long.TYPE;
        MouseKey.i[1] = "java/lang/Long";
        objectArray[2] = Integer.TYPE;
        MouseKey.i[2] = "java/lang/Integer";
        objectArray[3] = "N\u0015\u0000e|\u001cR\u000f\u00029f\bB\fI(b\u0000D\t\u0013eo\u0019HI\u0005\"`\r\u000f\f\u00022 $N\u0012\u0014.E\fX";
        objectArray[4] = "/Mz-gj/Mmqke5\u0006mokp2w?6;";
        objectArray[5] = "Gv),E\u0016[l+p_\u0002Ko`a[\nMj:,V\u0013A*,kY\u0007\u0006o+{\u0019$dB\u0019IR\u001a";
        objectArray[6] = "^\nr8\u0002{+*y7\u00134V2j0\u001a}>";
        objectArray[7] = Boolean.TYPE;
        MouseKey.i[7] = "java/lang/Boolean";
        objectArray[8] = "q4/\u001c6\u0019z;>SK\u0001i<7\u001a";
        objectArray[9] = "\u0016\raN\u0019\u0007\n\u0017c\u0012\u0003\u0013\u001a\u0014(\u0003\u0007\u001b\u001c\u0011rN\n\u0002\u0010Qd\t\u0005\u0016W\u0014c\u0019E559Q#\u0004\u001c\n\u000bg\u000e\u001f\u0001";
        objectArray[10] = "_F\u0002xy\u0017C\\\u0000$c\u0003S_K5g\u000bUZ\u0011xb\u000f@XK$n\fTQ\u0017x\u052a";
        objectArray[11] = "5T@,\u0016\t>[Qc{\r>Ge(I\u0010:[U(";
        objectArray[12] = "\u0001\tS0\u001f)\n\u0006B\u007f~'\u0001\rF%";
        objectArray[13] = "l\u00137v\u0011l*O3\u0006\u000eb<\f\u0015k\u001dM/\t k\u0007z\u0019\u0014<z\fv.scl\u0007c \u001d1:\u000e|R";
        objectArray[14] = "\riRsT\u0001K5V\u0003K\u000f]vpnX.TtDnn\u0016OuXe$RYoZqJ\u0000\u000ffE\u0003\u001d\u000f\u0002mEg\u0019\fQw?:@ZWs[>C\tM\t";
        objectArray[15] = "I\u0015lx$\u000b\r\u0018-%\u001d\f\u0019\u0011r.v\u001btVp#dH\u0018\u000ei+xvK\u000fr>#\u001a\u0013\u0016z\"\u001dK\b\u0013)~`\u000f\u0005RtG";
        objectArray[16] = "\u0013\u0013\u000bY\u001d\u0016WHWQ#\u001d)B\u0007[B\u0004T\u0005\u0013M@t\u0012\u0014\f\\S\tU\u0000\u001a^#";
        objectArray[17] = "\"j8\r\u0006\u0011fgyP?\fvm\"yX\u0000r\u0016{V\u000e\ber\u007fU]\u0012\u001f";
        objectArray[18] = "h.\u0011Sf\u000ec \u0001G[9Sp\u001b\u001b&\u001644\u0015]ck";
        objectArray[19] = "LZ\u001fV[A\u0011\u0003\u0011\u00060\u01cfsZ\u001c\u0013\u000f\u001a\u000e\u001e\u0011RR#N\u001b\u001aV\t^\n\u0016[\u000b0";
        objectArray[20] = "\u0003.84>#\b ( \u0003)U0\u0012+r\r_ <F:\"\t(+\">!Z2Q";
        objectArray[21] = "=\u000eX.)h;\f\t(K7n\u000eqq6#n1Yg\u0010$y\u0013RyKagCPl/ed\u0010J\u0016w*d\rYxv5o\u00114+7\"<KIo:car";
        objectArray[22] = "\u0003\u0007&\u0013.\\\b\t6\u0007\u0013VU\u0019\u0014\nz_s\u0002#\f\u0013\u0000\\T+\u001bw\u0004_\u00071a";
        Object[] objectArray2 = objectArray;
        objectArray[23] = ".za5?\u001fj!==\u0001\u0012ylD8k\u0010p\u0010<#f\u0002y~=<m\u001e\u0014-|+>Diiqjc}";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MouseKey.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                MouseKey.h[n] = clazz = Class.forName(i[n]);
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
        Field field = MouseKey.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MouseKey.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = MouseKey.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = MouseKey.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MouseKey.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MouseKey.e(clazz3, string2, clazz2)) != null) {
                    MouseKey.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MouseKey.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MouseKey.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MouseKey.j(854501659702783L, 0L);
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
        Method method = MouseKey.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MouseKey.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = MouseKey.i(l, l2);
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
                clazz3 = MouseKey.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MouseKey.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MouseKey.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        MouseKey.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MouseKey.j(854501659702783L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MouseKey.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MouseKey.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MouseKey.j(854501659702783L, 0L);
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
            if (c == 'S' || c == '\u00e6' || c == '\u00d1' || c == 'j') {
                field = MouseKey.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MouseKey.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = MouseKey.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/bind/key/MouseKey" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MouseKey.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

