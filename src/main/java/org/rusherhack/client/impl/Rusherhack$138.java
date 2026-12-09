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
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoDisconnect;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$138
implements EventListener {
    public final /* synthetic */ AutoDisconnect field447;
    private static final long a = RusherhackImpl47.a(3939072022333353436L, -3805674164335559934L, MethodHandles.lookup().lookupClass()).a(74990695442824L);
    private static final Object[] b = new Object[29];
    private static final String[] c = new String[29];

    private Rusherhack$138(AutoDisconnect eventListener) {
        Rusherhack$138 c_C7D9DB = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = c_C7D9DB;
        ((Rusherhack$138)eventListener).field447 = eventListener2;
    }

    @Subscribe(stage=Stage.PRE)
    private void field191(EventQuit object) {
        block5: {
            long l = a ^ 0x496202117B61L;
            Rusherhack$138 c_C7D9DB = object2;
            Object object2 = object;
            object = c_C7D9DB;
            try {
                block4: {
                    try {
                        if (((EventQuit)object2).getReason() != EventQuit$Reason.DISCONNECT) break block4;
                        if (!Globals.mc.method_1542()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$138.a(class_1512);
                    }
                }
                return;
            }
            catch (class_151 class_1513) {
                throw Rusherhack$138.a(class_1513);
            }
        }
        ((Rusherhack$138)object).field447.field62();
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block14: {
            block15: {
                boolean bl2;
                block16: {
                    long l = a ^ 0x4D5C3CCFDEEAL;
                    int[] nArray = AutoTotem.field156();
                    try {
                        block17: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = (Boolean)this.field447.field458.getValue();
                                                if (nArray != null) break block14;
                                                if (bl) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$138.a(class_1512);
                                            }
                                            bl2 = this.field447.isToggled();
                                            if (nArray != null) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$138.a(class_1513);
                                        }
                                        if (!bl2) {
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$138.a(class_1514);
                                    }
                                    bl = (Boolean)this.field447.decode10.getValue();
                                    if (nArray != null) break block14;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$138.a(class_1515);
                                }
                                if (!bl) break block15;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$138.a(class_1516);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$138.a(class_1517);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    static {
        Rusherhack$138.a();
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
            case 0 -> 22;
            case 1 -> 50;
            case 2 -> 7;
            case 3 -> 0;
            case 4 -> 38;
            case 5 -> 10;
            case 6 -> 33;
            case 7 -> 31;
            case 8 -> 49;
            case 9 -> 17;
            case 10 -> 53;
            case 11 -> 25;
            case 12 -> 40;
            case 13 -> 16;
            case 14 -> 34;
            case 15 -> 36;
            case 16 -> 20;
            case 17 -> 42;
            case 18 -> 29;
            case 19 -> 5;
            case 20 -> 48;
            case 21 -> 39;
            case 22 -> 58;
            case 23 -> 44;
            case 24 -> 62;
            case 25 -> 9;
            case 26 -> 51;
            case 27 -> 45;
            case 28 -> 30;
            case 29 -> 32;
            case 30 -> 61;
            case 31 -> 59;
            case 32 -> 27;
            case 33 -> 3;
            case 34 -> 19;
            case 35 -> 35;
            case 36 -> 47;
            case 37 -> 8;
            case 38 -> 13;
            case 39 -> 63;
            case 40 -> 2;
            case 41 -> 55;
            case 42 -> 23;
            case 43 -> 54;
            case 44 -> 28;
            case 45 -> 46;
            case 46 -> 43;
            case 47 -> 57;
            case 48 -> 14;
            case 49 -> 11;
            case 50 -> 56;
            case 51 -> 37;
            case 52 -> 60;
            case 53 -> 18;
            case 54 -> 26;
            case 55 -> 21;
            case 56 -> 4;
            case 57 -> 24;
            case 58 -> 12;
            case 59 -> 1;
            case 60 -> 41;
            case 61 -> 52;
            case 62 -> 6;
            default -> 15;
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
        Rusherhack$138.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "p\u00148\u0005\rWl\u000e:Y\u0017C|\rqH\u0013Kz\b+\u0005\u001eRvH:]\u001aLk\u0015qH\u0013Kz\b+\u0005:Tz\b+z\nKk";
        objectArray[1] = "<\u0006\u0007+7? \u001c\u0005w-+0\u001fNf)#6\u001a\u0014+$::Z\u0005s $'\u0007Nf)#6\u001a\u0014+\u0000<6\u001a\u0014T0#'P2`$9<\u001a";
        objectArray[2] = "s]0\u0002-8oG2^7,\u007fDyO3$yA#\u00026 lCy\u057a";
        objectArray[3] = "\u007f\u001d\u0001\"s(\u007f\u001d\u0016~\u007f'eV\u0016`\u007f2b'D9/";
        objectArray[4] = "\u0018\u0016}\u0006\u001c\u0001\u0004\f\u007fZ\u0006\u0015\u0014\u000f4K\u0002\u001d\u0012\nn\u0006\u0007\u0019\u0007\b4\u0251";
        objectArray[5] = Void.TYPE;
        Rusherhack$138.c[5] = "java/lang/Void";
        objectArray[6] = "koZn\u0010\u0017koM2\u001c\u0018q$M,\u001c\rvU\u001dqM";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$138.c[7] = "java/lang/Boolean";
        objectArray[8] = "K\u0012\u001eF!nW\b\u001c\u001a;zG\u000bW\u000b?rA\u000e\rF2kMN>\u0004<yE\f\n";
        objectArray[9] = "NZl\u0017\u000b0R@nK\u0011$BC%Z\u00167D\u0006x\\\r1HFl\u0017* U\\bW\u001e";
        objectArray[10] = "\u001a\u0003>\u0003\u0011R\u0011\f/Lp\\\u001a\u0007+\u0016";
        objectArray[11] = "U\u001f#1B\nI\u0005!mX\u001eY\u0006j|_\r_C7zD\u000bS\u0003#1r\u0010U\u0001!~^,_\u00190v^\u0018";
        objectArray[12] = "\u0011Ja]\u0002b\u001aEp\u0012na\u0014Gr]B";
        objectArray[13] = "PE%\u00134CL_'O.W\\\\l^*_ZY6\u0013'FV\u0019$X'BJE'\u0013+Y[B.XhbPP%Q#W]['p)RJ['";
        objectArray[14] = "mU{T*pqOy\b0daL2\u00194lgIhT1hrK2\u01d7";
        objectArray[15] = "C.";
        objectArray[16] = "}\u0002r\u0010O }\u0007}yY)<bu\u0010M#&8iI\bz?Sw\u0019ZD";
        objectArray[17] = "f\u000f<BX\u00182\u000byEf\u0014_S\"M[\u001b>\u0010t@\u0014}e\u000e4\u0001\u0000\u001c&X9Nf";
        objectArray[18] = "A\u000f!I@9G\u0010\"\u001012\u0012\r\u001f\u0018U \u0012q~KZ3\u001f\u0018x\u000f\b1\u007f";
        objectArray[19] = "s\u0010\u000e'{$&\u0003K=\u0011\u0482HK[0`xyF\r,p";
        objectArray[20] = "]\u0018Gp\u0010-V\u0000R`)7\n\u0001Zt@;3\u000fZdD]PY^!W4\u0014\u001bCu)";
        objectArray[21] = "#[\u0016V}DvHSL\u0017\u044a\u0018\u0000CAf\u0018)\r\u0015]v";
        objectArray[22] = "H\u000eM%\u0018yG\f\u000b{zw\u0002oQr\u0015r\u0014_6 EvAM_d\u0007k\u00153";
        objectArray[23] = "G(\u000fY\u001e\u0016\u0012;JCt\u0125|\u007f\u000fY\u0018S\u0015-B\u0013H-";
        objectArray[24] = "O\u000e42\f_\u0005L/2s\u01b9~\u001c.gC@GEnxH#";
        objectArray[25] = "~C,\u0013\u0013E?F<\u0012hC/Y.E\u0004q{\u0018r\u0018h\u001b}Ev\\\u0001_?X\"\"";
        objectArray[26] = "i<e`eKwl7^VaCG\u001c\u0018\\mSP[/*\u001e&s01zL";
        objectArray[27] = "\u0012C{\n\nF\u001e\u001a$X{\u001cD%xS\u0019HTF9V\tI";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "V{\u000fO-8\u0002\u007fJH\u0013\u0473o&\u001d\rb7Ts\u000eHx";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$138.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$138.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$138.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$138.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$138.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$138.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$138.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$138.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$138.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$138.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$138.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$138.b(717535983006049L, 0L);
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
        Method method = Rusherhack$138.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$138.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$138.a(l, l2);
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
                clazz3 = Rusherhack$138.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$138.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$138.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$138.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$138.b(717535983006049L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$138.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$138.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$138.b(717535983006049L, 0L);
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
            if (c == '\u00c1' || c == 'i' || c == 'G' || c == '\u00c3') {
                field = Rusherhack$138.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$138.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$138.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$138" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$138.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

