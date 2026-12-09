/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.graphic.AbstractGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextureGraphic
extends AbstractGraphic {
    private static final long c = RusherhackImpl47.a(7169647605059731050L, 3204663246015672936L, MethodHandles.lookup().lookupClass()).a(57539886603216L);
    private static final Object[] i = new Object[16];
    private static final String[] j = new String[16];

    public TextureGraphic(String string, int n, int n2) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x20D5A990A290L;
                    int n3 = n2;
                    TextureGraphic textureGraphic = this;
                    textureGraphic(StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(string), n, n3);
                    boolean bl2 = AbstractGraphic.field588();
                    try {
                        try {
                            if (Setting.string87()) break block4;
                            if (!bl2) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw TextureGraphic.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw TextureGraphic.b(class_1513);
                    }
                }
                bl = true;
            }
            AbstractGraphic.invoke(bl);
        }
    }

    public TextureGraphic(InputStream inputStream, int n, int n2, int n3, int n4) {
        super(inputStream, n3, n4, n, n2);
        int n5 = n4;
        TextureGraphic textureGraphic = this;
    }

    public TextureGraphic(InputStream inputStream, int n, int n2) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x7BC449DD2541L;
                    int n3 = n2;
                    TextureGraphic textureGraphic = this;
                    textureGraphic(inputStream, 3 ^ 3, 2 & 5, n, n3);
                    boolean bl2 = AbstractGraphic.invoke51();
                    try {
                        try {
                            if (!bl2) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw TextureGraphic.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw TextureGraphic.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    static {
        TextureGraphic.c();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 21;
            case 2 -> 15;
            case 3 -> 9;
            case 4 -> 63;
            case 5 -> 34;
            case 6 -> 10;
            case 7 -> 56;
            case 8 -> 26;
            case 9 -> 42;
            case 10 -> 37;
            case 11 -> 51;
            case 12 -> 36;
            case 13 -> 32;
            case 14 -> 11;
            case 15 -> 38;
            case 16 -> 59;
            case 17 -> 52;
            case 18 -> 28;
            case 19 -> 25;
            case 20 -> 53;
            case 21 -> 46;
            case 22 -> 2;
            case 23 -> 3;
            case 24 -> 8;
            case 25 -> 24;
            case 26 -> 20;
            case 27 -> 18;
            case 28 -> 54;
            case 29 -> 6;
            case 30 -> 44;
            case 31 -> 40;
            case 32 -> 58;
            case 33 -> 62;
            case 34 -> 7;
            case 35 -> 0;
            case 36 -> 41;
            case 37 -> 61;
            case 38 -> 49;
            case 39 -> 12;
            case 40 -> 29;
            case 41 -> 23;
            case 42 -> 50;
            case 43 -> 39;
            case 44 -> 1;
            case 45 -> 27;
            case 46 -> 19;
            case 47 -> 57;
            case 48 -> 33;
            case 49 -> 48;
            case 50 -> 22;
            case 51 -> 13;
            case 52 -> 4;
            case 53 -> 55;
            case 54 -> 43;
            case 55 -> 16;
            case 56 -> 17;
            case 57 -> 60;
            case 58 -> 31;
            case 59 -> 5;
            case 60 -> 30;
            case 61 -> 47;
            case 62 -> 14;
            default -> 35;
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
        TextureGraphic.j[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "(\u001am\u001d^\u007f4\u0000oADk$\u0003$P@c\"\u0006~\u001dMz.FxVBn\"\u001a$T^k7\u0000cP\u0002^\"\u0010~F^o\u0000\u001akCDc$";
        objectArray[1] = "\u0012\u00016\"c\u0007\u0012\u0001!~o\b\bJ!`o\u001d\u000f;s9?";
        objectArray[2] = "EYN\u00158\"YCLI\"6I@\u0007X&>OE]\u0015+'C\u0005[^$3OY\u0007\\86ZC@Xd\u0016HX]I+4^l[Z:?CH";
        objectArray[3] = Boolean.TYPE;
        TextureGraphic.j[3] = "java/lang/Boolean";
        objectArray[4] = "\fIY([\u0012\u0010S[tA\u0006\u0000P\u0010eF\u0015\u0006\u0015Mc]\u0013\nUY(z\u0002\u0017OWhN";
        objectArray[5] = Void.TYPE;
        TextureGraphic.j[5] = "java/lang/Void";
        objectArray[6] = "33\u0012\u001c-\u000b8<\u0003SP\u001381\u000f*b\u000b27\u0016YL\u0017-;\u000b\u0013";
        objectArray[7] = "DQ<\u0016\u0012<O^-Ys2DU)\u0003";
        objectArray[8] = "TRuM\u001dq\nNk\u000ev\u050dn\u0015cY\u0015v\nL`S\u0017\f";
        objectArray[9] = "\u0013\u0015/ww\u0000\u0015\u0007(w\u0019\u00b5*O&az\u0006N\u0016%kx|\u0011\r$:zMG\u0017;;\u0019";
        objectArray[10] = "X)%TRj\u0019$:m\u0002R\u001e$!\u0014\u00162\f\u007f1m\u00139\u001c6&\r\u0001b\fO";
        objectArray[11] = "Tj>55\u001dRx95[\u0574m07#8\u001b\ti4):a";
        objectArray[12] = "X\u0002L\b\"\u000e^\u0017\bP\u001e6)%yxX;/=ybE;>4~tD!\"2}9\"\u0017\u0018H\f[$\u0002\\\u0010";
        objectArray[13] = "4w#es\tjk=&\u0018\u0190\u000e05q{\u000eji6{yt5r7*{Ech(+\u0018";
        objectArray[14] = "`2aJ\u007fLf fJ\u0011\u0206Yhh\\rJ=1kVp0";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "=O-\u0002]\u0014cS3A6\u03b2\u0007\b;\u0016U\u0013cQ8\u001cWi";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextureGraphic.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                TextureGraphic.i[n] = clazz = Class.forName(j[n]);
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
        Field field = TextureGraphic.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextureGraphic.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = TextureGraphic.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = TextureGraphic.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextureGraphic.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextureGraphic.e(clazz3, string2, clazz2)) != null) {
                    TextureGraphic.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextureGraphic.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextureGraphic.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextureGraphic.j(547990263917934L, 0L);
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
        Method method = TextureGraphic.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextureGraphic.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = TextureGraphic.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextureGraphic.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextureGraphic.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextureGraphic.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextureGraphic.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextureGraphic.j(547990263917934L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextureGraphic.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextureGraphic.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextureGraphic.j(547990263917934L, 0L);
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
            if (c == 'R' || c == '\u00ba' || c == '\u00aa' || c == 'e') {
                field = TextureGraphic.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextureGraphic.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextureGraphic.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/graphic/TextureGraphic" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextureGraphic.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

