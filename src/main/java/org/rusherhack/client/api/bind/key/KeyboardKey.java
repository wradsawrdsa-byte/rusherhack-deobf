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
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public final class KeyboardKey
extends GLFWKey {
    private static final long b = RusherhackImpl47.a(1332741541239527149L, -1448464971945531991L, MethodHandles.lookup().lookupClass()).a(95383918274312L);
    private static final Object[] h = new Object[24];
    private static final String[] i = new String[24];

    public int hashCode() {
        long l = b ^ 0x35F1B822DDADL;
        return this.getLabel((4 ^ 5) != 0).hashCode() + this.getKeyCode() + this.getScanCode();
    }

    public boolean equals(Object object) {
        boolean bl;
        block12: {
            block13: {
                int n;
                block14: {
                    int n2;
                    block15: {
                        long l = b ^ 0x5A9FF6D97705L;
                        String[] stringArray = GLFWKey.Z();
                        KeyboardKey keyboardKey = object2;
                        Object object2 = object;
                        object = keyboardKey;
                        try {
                            bl = object2 instanceof KeyboardKey;
                            if (stringArray != null) break block12;
                            if (!bl) break block13;
                        }
                        catch (class_151 class_1512) {
                            throw KeyboardKey.a(class_1512);
                        }
                        object2 = (KeyboardKey)object2;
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
                                        throw KeyboardKey.a(class_1513);
                                    }
                                    n = ((GLFWKey)object2).getScanCode();
                                    n2 = ((GLFWKey)object).getScanCode();
                                    if (stringArray != null) break block14;
                                }
                                catch (class_151 class_1514) {
                                    throw KeyboardKey.a(class_1514);
                                }
                                if (n == n2) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1515) {
                                throw KeyboardKey.a(class_1515);
                            }
                            return (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1516) {
                            throw KeyboardKey.a(class_1516);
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

    @Override
    public String getDisplayLabel() {
        long l = b ^ 0x2E807068802FL;
        return this.getLabel((5 >> 3) != 0).replace(Animation.$("B"), "");
    }

    public KeyboardKey(int n) {
        super(n, GLFW.glfwGetKeyScancode((int)n));
        int n2 = n;
        KeyboardKey keyboardKey = this;
        int n3 = n2;
    }

    @Override
    public String getLabel(boolean bl) {
        long l = b ^ 0x53F738F524D8L;
        boolean bl2 = bl;
        KeyboardKey keyboardKey = this;
        return GLFWConstants.getKeyboardKeyString(keyboardKey.getKeyCode(), bl2);
    }

    @Override
    public boolean isKeyDown() {
        int n;
        block5: {
            int n2;
            block6: {
                long l = b ^ 0x2E2CEFD73563L;
                String[] stringArray = GLFWKey.Z();
                try {
                    try {
                        n = GLFW.glfwGetKey((long)GLFW.glfwGetCurrentContext(), (int)this.getKeyCode());
                        n2 = 2 ^ 3;
                        if (stringArray != null) break block5;
                        if (n == n2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw KeyboardKey.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw KeyboardKey.a(class_1513);
                }
            }
            n = 0;
            n2 = 1;
        }
        return (n) != 0;
    }

    static {
        KeyboardKey.c();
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
            case 0 -> 46;
            case 1 -> 62;
            case 2 -> 23;
            case 3 -> 21;
            case 4 -> 25;
            case 5 -> 6;
            case 6 -> 45;
            case 7 -> 35;
            case 8 -> 10;
            case 9 -> 29;
            case 10 -> 19;
            case 11 -> 40;
            case 12 -> 51;
            case 13 -> 60;
            case 14 -> 41;
            case 15 -> 50;
            case 16 -> 2;
            case 17 -> 15;
            case 18 -> 4;
            case 19 -> 54;
            case 20 -> 49;
            case 21 -> 38;
            case 22 -> 9;
            case 23 -> 43;
            case 24 -> 5;
            case 25 -> 26;
            case 26 -> 59;
            case 27 -> 31;
            case 28 -> 28;
            case 29 -> 58;
            case 30 -> 48;
            case 31 -> 44;
            case 32 -> 11;
            case 33 -> 7;
            case 34 -> 61;
            case 35 -> 22;
            case 36 -> 3;
            case 37 -> 13;
            case 38 -> 18;
            case 39 -> 0;
            case 40 -> 14;
            case 41 -> 39;
            case 42 -> 8;
            case 43 -> 30;
            case 44 -> 52;
            case 45 -> 36;
            case 46 -> 27;
            case 47 -> 47;
            case 48 -> 16;
            case 49 -> 53;
            case 50 -> 32;
            case 51 -> 63;
            case 52 -> 20;
            case 53 -> 37;
            case 54 -> 12;
            case 55 -> 42;
            case 56 -> 55;
            case 57 -> 57;
            case 58 -> 1;
            case 59 -> 33;
            case 60 -> 17;
            case 61 -> 24;
            case 62 -> 34;
            default -> 56;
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
        KeyboardKey.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = h;
        h[0] = "EY8Cyz@L3CraL\\q*YK}";
        objectArray[1] = Long.TYPE;
        KeyboardKey.i[1] = "java/lang/Long";
        objectArray[2] = "!6c@Fb=,a\u001c\\v-/*\rX~+*p@Ug'jf\u0007Zs`/a\u0017\u001a\\+=f\u0001Ue*\u000fa\u0017";
        objectArray[3] = "TGj@\u007f*TG}\u001cs%N\f}\u0002s0I}/[#";
        objectArray[4] = "A<w$^h]&uxD|M%>i@tK d$MmG`rcBy\u0000%us\u0002Zb\bGAId";
        objectArray[5] = "p$ \u0002\u007f*\u0005\u0004+\rnex\u001c8\ng,\u0010";
        objectArray[6] = Integer.TYPE;
        KeyboardKey.i[6] = "java/lang/Integer";
        objectArray[7] = "6_<\u0014a\u001f*E>H{\u000b:FuY|\u0018<\u0003:Tz\u00078Y2U}D\u0018C2Wr\u001e0B5";
        objectArray[8] = "CW\u000e~\t/HX\u001f1t7[_\u0016x";
        objectArray[9] = Boolean.TYPE;
        KeyboardKey.i[9] = "java/lang/Boolean";
        objectArray[10] = "X\t\u0002\u00143\bS\u0006\u0013[^\fS\u001a'\u0010l\u0011W\u0006\u0017\u0010";
        objectArray[11] = "b]+tHM~G)(RYnDb9VQhA8t[Hd\u0001.3T\\#D)#\u0014\u007fAi\u001b\u0019UV~[-4NK";
        objectArray[12] = "C\\\u001fjD3HS\u000e%%=CX\n\u007f";
        objectArray[13] = ":D\u0014\u0007xKg@R{(Dk\u0001`\u0016;kx\u0004U\u0016!\\N\u0019I\u0007*Py~\u0016\u0012)\u001b{F@G{\u0010\u0005";
        objectArray[14] = "\u0016nlJmLWnhPWLFdv@<[+#yK(\b\u0010{iO96\u0014wpVi\rLgtGW\u000bYbq\u0013-JYfk)";
        objectArray[15] = "-UK(\u000b{nD^+w3\u0010\u0005]'\u0014%jD]#\u000e\u001f-JQ:MelJU w";
        objectArray[16] = "ooe?n\\<w~3\u0010ZV'8xmQ*{v>+3l\"><rO0lxz\u0010";
        objectArray[17] = "\u0010vk\u0011\tzS} \u0019r{BzY\r\u0003~Ho`\f1y^]f\u001a\u0013r@\u0006&\u000b\u0000,Nby_\u0003q/8a\n\u0018m\u0010mcY\u000f\u0014\u0012td\u0003HnSt`\u0019r";
        objectArray[18] = "{|\u0016:X<:|\u0012 b&/u\b\u0012\u0005*+\u000eT2\u0010~'j\u000bf\u0013#F";
        objectArray[19] = "\u0012.4|FU\u0019< b?6)z\"{\u000e\nMy!}Xd";
        objectArray[20] = "v4j/\u0012I+0,SBF'q\u001e>Qa$\u007fQjDLrpi<\u0011\u001ey\u000em8_\u001a(j2l\\GI2:!\u0015C-mn\"H\"";
        objectArray[21] = "\fEFFR,\u0007WRX+rZVoWZVPFA:\u0017vE\u0012M^H\"FO,";
        objectArray[22] = "a\u0006\u0011.%vj\u0014\u00050\\(7\u0015 95!\u0011\u000e\u0017?\\{1\u001bC38$e\u0018\u001eR";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "Lf=\u0010y*\u001f~&\u001c\u0007*\u0018h\u001b\u0007m(\u0011\u0014a\u0015m/\f+4\u0017>8u)-\u0010d\u007f\u000fh-\u0014~E";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = KeyboardKey.i(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                KeyboardKey.h[n] = clazz = Class.forName(i[n]);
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
        Field field = KeyboardKey.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = KeyboardKey.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = KeyboardKey.i(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = KeyboardKey.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = KeyboardKey.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = KeyboardKey.e(clazz3, string2, clazz2)) != null) {
                    KeyboardKey.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = KeyboardKey.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        KeyboardKey.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = KeyboardKey.j(847442999135245L, 0L);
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
        Method method = KeyboardKey.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = KeyboardKey.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = KeyboardKey.i(l, l2);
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
                clazz3 = KeyboardKey.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = KeyboardKey.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = KeyboardKey.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        KeyboardKey.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = KeyboardKey.j(847442999135245L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = KeyboardKey.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        KeyboardKey.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = KeyboardKey.j(847442999135245L, 0L);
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
            if (c == '\u00d8' || c == '\u00a3' || c == '\u00e2' || c == '\u00cd') {
                field = KeyboardKey.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = KeyboardKey.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = KeyboardKey.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/bind/key/KeyboardKey" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(KeyboardKey.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

