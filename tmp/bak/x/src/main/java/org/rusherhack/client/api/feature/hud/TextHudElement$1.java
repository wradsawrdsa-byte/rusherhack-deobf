/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TextHudElement$1
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(4865815251916182883L, 5473017099735584108L, MethodHandles.lookup().lookupClass()).a(16056203937656L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    public TextHudElement$1(TextHudElement textHudElement, String string, Color object) {
        TextHudElement$1 textHudElement$1 = object2;
        Object object2 = object;
        object = textHudElement$1;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x4A88F8572C76L;
                CallSite callSite2 = TextHudElement$1.d("J", (long)5845236126107505870L, (long)l);
                try {
                    try {
                        callSite = TextHudElement$1.d("J", (long)5843583205501680509L, (long)l);
                        if (callSite2 != null) break block4;
                        if (TextHudElement$1.d("b", (Object)callSite, (long)5845596858453221759L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw TextHudElement$1.d("J", (Object)class_1512, (long)5843495906048285857L, (long)l);
                    }
                    callSite = TextHudElement$1.d("J", (long)5843583205501680509L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw TextHudElement$1.d("J", (Object)class_1513, (long)5843495906048285857L, (long)l);
                }
            }
            return TextHudElement$1.d("J", (Object)TextHudElement$1.d("b", (Object)callSite, (long)5845634413906641602L, (long)l), (int)TextHudElement$1.d("b", (Object)this, (long)5843695443247025997L, (long)l), (long)5845501147303462530L, (long)l);
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x401F53F68E67L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (nArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw TextHudElement$1.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw TextHudElement$1.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        TextHudElement$1.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (TextHudElement$1.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 50;
            case 2 -> 6;
            case 3 -> 42;
            case 4 -> 34;
            case 5 -> 2;
            case 6 -> 40;
            case 7 -> 21;
            case 8 -> 41;
            case 9 -> 17;
            case 10 -> 57;
            case 11 -> 52;
            case 12 -> 54;
            case 13 -> 30;
            case 14 -> 23;
            case 15 -> 7;
            case 16 -> 15;
            case 17 -> 58;
            case 18 -> 46;
            case 19 -> 13;
            case 20 -> 47;
            case 21 -> 49;
            case 22 -> 4;
            case 23 -> 51;
            case 24 -> 10;
            case 25 -> 12;
            case 26 -> 32;
            case 27 -> 35;
            case 28 -> 61;
            case 29 -> 16;
            case 30 -> 60;
            case 31 -> 48;
            case 32 -> 44;
            case 33 -> 63;
            case 34 -> 14;
            case 35 -> 33;
            case 36 -> 43;
            case 37 -> 3;
            case 38 -> 24;
            case 39 -> 25;
            case 40 -> 19;
            case 41 -> 0;
            case 42 -> 31;
            case 43 -> 5;
            case 44 -> 22;
            case 45 -> 20;
            case 46 -> 62;
            case 47 -> 8;
            case 48 -> 18;
            case 49 -> 1;
            case 50 -> 45;
            case 51 -> 39;
            case 52 -> 38;
            case 53 -> 36;
            case 54 -> 37;
            case 55 -> 11;
            case 56 -> 27;
            case 57 -> 28;
            case 58 -> 53;
            case 59 -> 59;
            case 60 -> 55;
            case 61 -> 9;
            case 62 -> 56;
            default -> 29;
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
        TextHudElement$1.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\tl\u0016Z\u0003\u0015\u0015v\u0014\u0006\u0019\u0001\u0005u_\u0017\u001d\t\u0003p\u0005Z\u0010\u0010\u000f0\u0017\u0011\u0010\u0014\u0013l\u0014Z\u0019\u0015\u00020%\u0011\t\u0014.k\u00151\u001d\u0005\u000b{\u001f\u0000UQ";
        objectArray[1] = "YH5h\u0017>D]mJV3\\[";
        objectArray[2] = "s+\u0018zDSo1\u001a&^G\u007f2Q7ZOy7\u000bzWVuw\f1BRu7\u0018zuIp6\r\u0007SRh0\u00113";
        objectArray[3] = Integer.TYPE;
        TextHudElement$1.n[3] = "java/lang/Integer";
        objectArray[4] = "\u0006\tt\fE\u0019\u001a\u0013vP_\r\n\u0010=A[\u0005\f\u0015g\fV\u001c\u0000UAWD\u0004\f\t[CT\u0007(+Z";
        objectArray[5] = "\u0018\u0000\u0002\u0007N9\u0004\u001a\u0000[T-\u0014\u0019KJP%\u0012\u001c\u0011\u0007]<\u001e\\\u0016PO8\u0012\u001fK`t9\u0013?\u0004G]+\u0012\u0000";
        objectArray[6] = "\u0002\bdw]z\u001e\u0012f+Gn\u000e\u0011-:Cf\b\u0014wwN\u007f\u0004Te<N{\u0018\bfwGz\tTK,KJ\u0001\u001fn<A{";
        objectArray[7] = "#\u0006";
        objectArray[8] = "s9z H9s9m|D6irmbD#n\u0003?;\u0014";
        objectArray[9] = "Ri\u0015D\u0000dNs\u0017\u0018\u001ap^p\\\t\u001dcX5\u0007\u001e\u001b}N51\u0005\u001e~ON\u0006\u0003\u001eb";
        objectArray[10] = Boolean.TYPE;
        TextHudElement$1.n[10] = "java/lang/Boolean";
        objectArray[11] = ";]RgpJ0RC(\u0011D;YGr";
        objectArray[12] = "Gh-9jZ\u0014\u00176C4W\u0007x''gC\u0002&_~vV\u0016o;-bSH\u0017";
        objectArray[13] = "]\u0007\u0010U\u00032\u000ex\rB\u001c\u001e\n\u001c\u001fB`y\\E\u000bH\u00188\u0000\u001f\u0013/";
        objectArray[14] = "a\r\u000f1\u0002'gJ\u0003`<)5\u000f)nD&1sZiD?3\u000b\u001ezX9X";
        objectArray[15] = "p\u0002UJJr;]@S8%&A|VT\u000f\"[UDU0K\u0006ZE\u0004$q^\u0001AFJ";
        objectArray[16] = "\\\u001e_\u001en\u0015\u001eC\n\u0002\u000e\u0004\u0018\u0017\\\u0018v\u0011\u0018\u0013\\\b\u007fx[A\u0007\ni\u0000\u001a\u001d]\u0012\u000eB\u0001\u0006C\bv\u0006\u0012\u001aEc7G_\u0017]\u001bv\u001b\u0005\u000f:";
        objectArray[17] = "y\u0019$\u001ah\u001f!B X\u0006D9#*KcH\t\u0018.A|~3\u0019!Kj%}Dp\u0019iD&\u001c-I\u0006";
        objectArray[18] = "\"BA|isz\u0019E>\u0007&tXw:f,p^^\u000b`-~^/y8tpCW8d.h$";
        objectArray[19] = "fD@\u001f%u>\u001fD]K.&mJD!&9iIG,5\u0006SHH&#]\u001d\u0015\u0019t <FMD$O";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "fvu\u000b\u0004\u000f>c.\te\u0160Z%#\t\u001aZ(bs\u001b\u001d?";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElement$1.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElement$1.m[n] = clazz = Class.forName(TextHudElement$1.n[n]);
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
        Field field = TextHudElement$1.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElement$1.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = TextHudElement$1.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = TextHudElement$1.n[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElement$1.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElement$1.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElement$1.e(clazz3, string2, clazz2)) != null) {
                    TextHudElement$1.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElement$1.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElement$1.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElement$1.j(818273330317787L, 0L);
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
        Method method = TextHudElement$1.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElement$1.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = TextHudElement$1.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = TextHudElement$1.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElement$1.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElement$1.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElement$1.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElement$1.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElement$1.j(818273330317787L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElement$1.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElement$1.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElement$1.j(818273330317787L, 0L);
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
            if (c == 'd' || c == '\u00e2' || c == '\u00fe' || c == 'w') {
                field = TextHudElement$1.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElement$1.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElement$1.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElement$1.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

