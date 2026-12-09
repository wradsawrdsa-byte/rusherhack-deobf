/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$242;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.NewChunks;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$100
implements IChunkProcessor$Processee {
    private static final long a = RusherhackImpl47.a(1677301409549258868L, 691327431954197507L, MethodHandles.lookup().lookupClass()).a(95449410882834L);
    private static final Object[] b = new Object[37];
    private static final String[] c = new String[37];

    @Override
    public boolean isActive() {
        boolean bl;
        block15: {
            block14: {
                NewChunks module_F6F54C;
                String[] stringArray;
                block13: {
                    long l = a ^ 0x2895AA3ADB4BL;
                    stringArray = FastBreak.field328();
                    try {
                        module_F6F54C = NewChunks.field50;
                        if (stringArray == null) break block13;
                        if (module_F6F54C != null) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$100.a(class_1512);
                    }
                    module_F6F54C = NewChunks.field50;
                }
                try {
                    try {
                        try {
                            try {
                                bl = module_F6F54C.isToggled();
                                if (stringArray == null) break block15;
                                if (bl) {
                                }
                                break block14;
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$100.a(class_1513);
                            }
                            bl = ((Rusherhack$242)((Object)NewChunks.field50.decrypt4.getValue())).equals((Object)Rusherhack$242.ORES);
                            if (stringArray == null) break block15;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$100.a(class_1514);
                        }
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$100.a(class_1515);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1516) {
                    throw Rusherhack$100.a(class_1516);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ void lambda$process$1(class_1923 object, HashMap object2) {
        long l = a ^ 0x6A5900A2B0E8L;
        class_1923 class_19232 = object;
        object = object2;
        object2 = class_19232;
        try {
            if (!((HashMap)object).isEmpty()) {
                NewChunks.field50.field367((class_1923)object2);
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$100.a(class_1512);
        }
    }

    private Rusherhack$100() {
    }

    @Override
    public void process(class_1923 object2, boolean bl) {
        long l = a ^ 0x6D92C78BB4C2L;
        Rusherhack$100 c_8E79FF = object3;
        Object object3 = object2;
        object2 = c_8E79FF;
        RusherhackImpl49.field381.invoke50().scanChunk((class_1923)object3, object -> {
            boolean bl;
            block11: {
                block12: {
                    boolean bl2;
                    block9: {
                        long l = a ^ 0x19B2BCE36BBEL;
                        String[] stringArray = FastBreak.field328();
                        class_2680 class_26802 = object;
                        object = class_26802.method_26204();
                        try {
                            block10: {
                                try {
                                    try {
                                        try {
                                            bl2 = object.equals(class_2246.field_27120);
                                            if (stringArray == null) break block9;
                                            if (!bl2) {
                                            }
                                            break block10;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$100.a(class_1512);
                                        }
                                        bl = object.equals(class_2246.field_22109);
                                        if (stringArray == null) break block11;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Rusherhack$100.a(class_1513);
                                    }
                                    if (!bl) break block12;
                                }
                                catch (class_151 class_1514) {
                                    throw Rusherhack$100.a(class_1514);
                                }
                            }
                            bl2 = true;
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$100.a(class_1515);
                        }
                    }
                    return bl2;
                }
                bl = false;
            }
            return bl;
        }, (Consumer<HashMap<class_2338, class_2680>>)((Object)((class_1923)((Object)((Predicate)((Object)((Consumer<HashMap>)arg_0 -> Rusherhack$100.lambda$process$1((class_1923)object3, arg_0))))))));
    }

    static {
        Rusherhack$100.a();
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
            case 0 -> 40;
            case 1 -> 43;
            case 2 -> 32;
            case 3 -> 55;
            case 4 -> 29;
            case 5 -> 61;
            case 6 -> 52;
            case 7 -> 49;
            case 8 -> 50;
            case 9 -> 60;
            case 10 -> 7;
            case 11 -> 17;
            case 12 -> 31;
            case 13 -> 59;
            case 14 -> 27;
            case 15 -> 30;
            case 16 -> 20;
            case 17 -> 22;
            case 18 -> 57;
            case 19 -> 37;
            case 20 -> 3;
            case 21 -> 41;
            case 22 -> 19;
            case 23 -> 12;
            case 24 -> 25;
            case 25 -> 58;
            case 26 -> 0;
            case 27 -> 16;
            case 28 -> 1;
            case 29 -> 11;
            case 30 -> 63;
            case 31 -> 46;
            case 32 -> 56;
            case 33 -> 54;
            case 34 -> 34;
            case 35 -> 6;
            case 36 -> 62;
            case 37 -> 15;
            case 38 -> 18;
            case 39 -> 5;
            case 40 -> 33;
            case 41 -> 39;
            case 42 -> 2;
            case 43 -> 44;
            case 44 -> 51;
            case 45 -> 8;
            case 46 -> 53;
            case 47 -> 13;
            case 48 -> 36;
            case 49 -> 10;
            case 50 -> 35;
            case 51 -> 45;
            case 52 -> 38;
            case 53 -> 48;
            case 54 -> 9;
            case 55 -> 14;
            case 56 -> 23;
            case 57 -> 24;
            case 58 -> 21;
            case 59 -> 42;
            case 60 -> 28;
            case 61 -> 26;
            case 62 -> 47;
            default -> 4;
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
        Rusherhack$100.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ";s,p\u0002^'i.,\u0018J7je=\u001cB1o?p\u0019F$me\u01ce";
        objectArray[1] = "5\u000eMYX0@.FVI\u007f=6UQ@6U";
        objectArray[2] = "\u0013 +\u00147q\u0013 <H;~\tk<V;k\u000e\u001am\bn.";
        objectArray[3] = "c2x[Gac2o\u0007Knyyo\u0019K{~\b>G\u001e0";
        objectArray[4] = "X?aiSOX?v5_@Btv+_UE\u0005'q\u0006\u0016";
        objectArray[5] = "\u0000m_\u00066\u0003\u001cw]Z,\u0017\ft\u0016K(\u001f\nqL\u0006-\u001b\u001fs\u0016\u0526";
        objectArray[6] = "Tor0\u000e\u0000Toel\u0002\u000fN$er\u0002\u001aIU7+R";
        objectArray[7] = "~On]BHbUl\u0001X\\rV'\u0010\\TtS}]\u046f";
        objectArray[8] = ".[\u0019Ci^2A\u001b\u001fsJ\"BP\u000ewB$G\nC\u0122";
        objectArray[9] = "\u001cWPT\u001c+\u001cWG\b\u0010$\u0006\u001cG\u0016\u00101\u0001m\u0015CCq";
        objectArray[10] = "\u001dZo3vw\u0003Ru|>w\u0019Xm;7lYkk7<k\u0014Zm7";
        objectArray[11] = "yAl\u00176\u0017gIvX~\u0017}Cn\u001fw\f=cu\u0018k\u0017~Eh";
        objectArray[12] = Void.TYPE;
        Rusherhack$100.c[12] = "java/lang/Void";
        objectArray[13] = "\u0005I\u000fo@$\u0019S\r3Z0\tPF\"]#\u000f\u0015\u001b$F%\u0003U\u000foa4\u001eO\u0001/U";
        objectArray[14] = "O+Fi#\u0013D$W&B\u001dO/S|";
        objectArray[15] = "\u0013ffv\u0003p\u000f|d*\u0019d\u001f\u007f/;\u001dl\u0019zuv\u0018h\fx/\u0410";
        objectArray[16] = "@8<Q\u007f$\\\">\re0L!u\u001ca8J$/Ql!Fd=\u001al%Z8>Q`>K?7\u001a#\u0005@-<\u0013h0M&>2b5Z&>";
        objectArray[17] = Boolean.TYPE;
        Rusherhack$100.c[17] = "java/lang/Boolean";
        objectArray[18] = "\"*\u0003R[~>0\u0001\u000eAj.3J\u001fFy(v\u0017\u0019]\u007f$6\u0003Rle857\u0019]\u007f$6\u0003";
        objectArray[19] = "4\\.o8)(F,3\"=8Eg\"&5>@=o#1+Bg\u0446";
        objectArray[20] = ";I^@\u000b2%AD\u000fm&\"@e@U";
        objectArray[21] = "\u0010H= P2H\u000ei}a\u0271,\u000br1\u0011|S\u000bss\u001eM";
        objectArray[22] = "Xi\u0015(?4D/A)\u0005jN\u0018\u00197yz5>G%?u^.\u001e,l\u000b";
        objectArray[23] = "U\u0007@\u0010\u0002rN\u0004S{\u028a\u001c\r\u0001R\u0015Qx\r\u0011Y\u001c2";
        objectArray[24] = "\u0007\f\u0000*\u001e{\u000f\u0013U\u007fs+_\u001a\by$\u007f\u0004NT$s\u007f^\u001d\twO\"Y\u001d\u000f";
        objectArray[25] = "\u000e\u0003]|1\u001b\fWO$\\\u0014XES&0&\u000f\u0007\ty`q\u000fYY$>MR^Y\"\\";
        objectArray[26] = "5\u0012_lvW?DOlLIiU}`([i)\u0012s2CmY\u001fq|\u001b\u0004";
        objectArray[27] = "\"yx\u0012;p.1+VQ\u03baK7*V)f)w;\u00145\u001e{e8Phcw1|\u0013Q";
        objectArray[28] = "\u001e,R~9H\u0012d\u0001:S\u00c1w5\u001f:*L\u00199Win";
        objectArray[29] = "\u007fc\u001eE/:w|K\u0010Bj'u\u0016\u0016\u0015>y!HBB>&r\u0017\u0018~c!r\u0011";
        objectArray[30] = "#:\u0000()J#;B'\u0018Nu-\u001b\u0013xHx'}fw\bf<\u001f&fJzDB2e_#-\u001b=y\f\u001e{\u001a1~J{*@& 5.(\u0000c!H\"|D \u0018";
        objectArray[31] = "(9\\%kc35\u000e\"Q~9\u000e\u0004(>{/>c,jux,\b<3|+R";
        objectArray[32] = "$\u0004r_a8(L!\u001b\u000b\u01a3M\u001f=Bt8w\u000b#Em";
        objectArray[33] = "6Kx2E=&\nzs#7#Lo(XZkKx)J*fI6q#1a[<2H!8RoL";
        objectArray[34] = "\u0013L^q\u001efK\n\n,/\u03d1/\u000e\u0011,C(PVWx\u001e";
        objectArray[35] = "3\f3~p\u0015q\b3#\u000e\u0010\u000f\bycmH7Lylhy3\u00057\u007f?Aw\u00058z\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[36] = " .)$`G0o+e\u0006g\u0016\u0019\fZjZ2*1=z\u001b0k";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$100.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$100.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$100.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$100.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$100.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$100.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$100.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$100.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$100.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$100.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$100.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$100.b(992687416123829L, 0L);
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
        Method method = Rusherhack$100.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$100.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$100.a(l, l2);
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
                clazz3 = Rusherhack$100.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$100.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$100.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$100.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$100.b(992687416123829L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$100.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$100.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$100.b(992687416123829L, 0L);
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
            if (c == 'v' || c == '\u00f3' || c == '\u00fc' || c == '\u00f5') {
                field = Rusherhack$100.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$100.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$100.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$100" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$100.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

