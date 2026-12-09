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
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import net.minecraft.class_2885;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundUseItemOnPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.AirPlace;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$47
implements EventListener {
    public final /* synthetic */ AirPlace field596;
    private static final long a = RusherhackImpl47.a(2550413062123173272L, 7403384954248189375L, MethodHandles.lookup().lookupClass()).a(189455992317705L);
    private static final Object[] b = new Object[31];
    private static final String[] c = new String[31];

    @Override
    public boolean isListening() {
        long l = a ^ 0x317DA32F779FL;
        return this.field596.string129;
    }

    @Subscribe(stage=Stage.POST, priority=9999, ignoreCancelled=true)
    private void field298(EventPacket$Send object) {
        block4: {
            block5: {
                long l = a ^ 0x1BE5FEAD3A50L;
                String[] stringArray = FastBreak.field328();
                Rusherhack$47 c_4C238B = object2;
                Object object2 = object;
                object = c_4C238B;
                try {
                    try {
                        if (stringArray == null) break block4;
                        if (((EventPacket)object2).getPacket() instanceof class_2885) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$47.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$47.a(class_1513);
                }
            }
            PingSpoof.field564(new class_2846(class_2846.class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
            ((Rusherhack$47)object).field596.string129 = 5 >> 3;
        }
    }

    private Rusherhack$47(AirPlace eventListener) {
        Rusherhack$47 c_4C238B = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = c_4C238B;
        ((Rusherhack$47)eventListener).field596 = eventListener2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe(stage=Stage.PRE, priority=-9999, ignoreCancelled=true)
    private void invoke119(EventPacket$Send object) {
        class_1268 class_12682;
        class_2885 class_28852;
        block9: {
            block10: {
                class_2596<?> class_25962;
                String[] stringArray;
                block8: {
                    class_2596<?> class_25963;
                    long l = a ^ 0x11F4DE4238EFL;
                    stringArray = FastBreak.field328();
                    Rusherhack$47 c_4C238B = this;
                    class_25962 = class_25963 = ((EventPacket)((Object)class_28852)).getPacket();
                    try {
                        try {
                            if (stringArray == null) break block8;
                            if (!(class_25962 instanceof class_2885)) return;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$47.a(class_1512);
                        }
                        class_25962 = class_25963;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$47.a(class_1513);
                    }
                }
                class_28852 = (class_2885)class_25962;
                try {
                    try {
                        PingSpoof.field564(new class_2846(class_2846.class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
                        class_12682 = class_28852.method_12546();
                        if (stringArray == null) break block9;
                        if (!class_12682.equals((Object)class_1268.field_5808)) break block10;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$47.a(class_1514);
                    }
                    class_12682 = class_1268.field_5810;
                    break block9;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$47.a(class_1515);
                }
            }
            class_12682 = class_1268.field_5808;
        }
        class_1268 class_12683 = class_12682;
        ((IMixinServerboundUseItemOnPacket)((Object)class_28852)).setHand(class_12683);
    }

    static {
        Rusherhack$47.a();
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
            case 0 -> 44;
            case 1 -> 56;
            case 2 -> 24;
            case 3 -> 30;
            case 4 -> 58;
            case 5 -> 45;
            case 6 -> 12;
            case 7 -> 15;
            case 8 -> 38;
            case 9 -> 13;
            case 10 -> 40;
            case 11 -> 32;
            case 12 -> 0;
            case 13 -> 20;
            case 14 -> 9;
            case 15 -> 59;
            case 16 -> 36;
            case 17 -> 3;
            case 18 -> 27;
            case 19 -> 35;
            case 20 -> 6;
            case 21 -> 22;
            case 22 -> 17;
            case 23 -> 33;
            case 24 -> 10;
            case 25 -> 18;
            case 26 -> 54;
            case 27 -> 52;
            case 28 -> 4;
            case 29 -> 7;
            case 30 -> 51;
            case 31 -> 42;
            case 32 -> 14;
            case 33 -> 31;
            case 34 -> 11;
            case 35 -> 34;
            case 36 -> 43;
            case 37 -> 19;
            case 38 -> 62;
            case 39 -> 16;
            case 40 -> 41;
            case 41 -> 28;
            case 42 -> 5;
            case 43 -> 29;
            case 44 -> 63;
            case 45 -> 50;
            case 46 -> 23;
            case 47 -> 49;
            case 48 -> 21;
            case 49 -> 1;
            case 50 -> 25;
            case 51 -> 48;
            case 52 -> 57;
            case 53 -> 39;
            case 54 -> 8;
            case 55 -> 55;
            case 56 -> 26;
            case 57 -> 60;
            case 58 -> 53;
            case 59 -> 61;
            case 60 -> 37;
            case 61 -> 47;
            case 62 -> 46;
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
        Rusherhack$47.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\b3PO\u001bc\u0014)R\u0013\u0001w\u0004*\u0019\u0002\u0005\u007f\u0002/CO\u0000{\u0017-\u0019\u01f1";
        objectArray[1] = "1D\u0013`w6Dd\u0018ofy9|\u000bho0Q";
        objectArray[2] = "Z_Bjv\u0002Z_U6z\r@\u0014U(z\u0018Ge\u0004w.[";
        objectArray[3] = "w<\u0015\u0000j\"w<\u0002\\f-mw\u0002Bf8j\u0006S\u00163}=:\rOt8FkY\u001a0";
        objectArray[4] = "SpwCfOSp`\u001fj@I;`\u0001jUNJ1^8\u001e";
        objectArray[5] = "\"xH\u0007?'>bJ[%3.a\u0001J!;(d[\u0007,\"$$J_(<9y\u0001G(&:e]Bc\u0017;oA]\u001d3.aJ]";
        objectArray[6] = "o VXxZo A\u0004tUukA\u001at@r\u001a\u0010C,\u0005";
        objectArray[7] = "dtT-c\bxnVqy\u001chm\u001d`}\u0014nhG-x\u0010{j\u001d\u024b";
        objectArray[8] = Boolean.TYPE;
        Rusherhack$47.c[8] = "java/lang/Boolean";
        objectArray[9] = "|p\u00039qy`j\u0001ekmpiJtoevl\u00109jacnJ\u03ff";
        objectArray[10] = Void.TYPE;
        Rusherhack$47.c[10] = "java/lang/Void";
        objectArray[11] = "3G\u00103;i/]\u0012o!}?^Y~%u9[\u00033 q,YY\u0397";
        objectArray[12] = "I\u001ak\u0003\u000b\u0010I\u001a|_\u0007\u001fSQ|A\u0007\nT .\u0018W";
        objectArray[13] = "WN8\u0005\u0007>WN/Y\u000b1M\u0005/G\u000b$Jt}\u0019\\o";
        objectArray[14] = "#\u0018u9I*?\u0002weS>/\u0001<tW6)\u0004f9Z/%DstX:?\u0019}eHq<\u000bq|^+b#_~C6\"9weM:>\b}bU;\u0019\u0019w^O:!%|GZ<'\u000ff";
        objectArray[15] = "A(Z\u001fQbA(MC]m[cM]]x\\\u0012\u001c\t\u0004>";
        objectArray[16] = ".EPB\n\u0011%JA\rk\u001f.AEW";
        objectArray[17] = "O`5r\u0015\u001e@ys\u0016\u02ceo\u0010&wh\u0011^\u0018#;vv";
        objectArray[18] = "\u0005JY<.iP\b]9K`U\u0019\u00074\u001c3\u0004M[Xz0\u000e\u0010\u0006?/r\n\u0015";
        objectArray[19] = ";\u0012a\u0011Shm\u0011k\u0004!<`Ed\u0013vk8\u0010;D!h;In\r\u001b>8C{";
        objectArray[20] = "h^\\X\u0007\u0019<\u0013C_u\bl\u001fgI\u0013\u001f\u0001R\u0019\u001a\u0011\u0016f\u0007[\u001e\u0014s?\u0012YLDIy\u001e\u001b\\u";
        objectArray[21] = "\u0010P\u0014^Fj@\u001cH_z7\u0014^\u0017E\u0016\u0005@\u0018J\u001eDRH\u001cMF\u001f5\u001d^ICz";
        objectArray[22] = "oK9^z\u0005>D/LA[4F\"^\u0016\fo\u001ax\u0003A\u000f5T*\tq^:B8";
        objectArray[23] = "1\becDR5Ti`&]k\bnbq\n2T:6&\bg\nglG\f;\u0006d";
        objectArray[24] = "z(\u0004B}\u000435X\u001fC\u0014,5gH(\u0018,5?\u001d-\u0000~yS\u001d?KxI";
        objectArray[25] = "Izd!!A\u0013~c&\u001d\u0481tz0'\u007fV\f>11r";
        objectArray[26] = "6*Ri\u0012\u001cchVlw\u0015fy\fa F7,X\rFE=p\rj\u0013\u00079u";
        objectArray[27] = "ii\n+,\f)=_r\u0014\u04c9W<\u000e2+\u0003;<\u001cy-3iq\u001e%%\t/}\\5\u0014";
        objectArray[28] = "DC\u0019W\r-\u001aZ\b\u000ed\u0562{\u0018]]\u0018c\nBYZ\u001f";
        objectArray[29] = "4\u001f`.kTj\u0006qw\u0002O\u000bIq%<Wj\u001bw'~&;\u0012qpsGi\u0014s2\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "w]9Y9E\"\u001f=\\\\O?\u001ejY'\",_lMgE/\u0011}A\\\u001cx\u0019a[$Xy\u000fl=";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$47.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$47.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$47.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$47.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$47.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$47.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$47.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$47.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$47.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$47.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$47.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$47.b(1129769845647401L, 0L);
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
        Method method = Rusherhack$47.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$47.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$47.a(l, l2);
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
                clazz3 = Rusherhack$47.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$47.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$47.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$47.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$47.b(1129769845647401L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$47.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$47.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$47.b(1129769845647401L, 0L);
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
            if (c == '\u00cd' || c == 'U' || c == 'e' || c == '\u00ed') {
                field = Rusherhack$47.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$47.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$47.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$47" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$47.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

