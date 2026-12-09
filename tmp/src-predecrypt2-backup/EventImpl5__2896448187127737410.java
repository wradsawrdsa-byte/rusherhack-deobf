/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class EventImpl5
extends Event {
    public float field356;
    public final class_1309 R;
    private static final long a = RusherhackImpl47.a(4928410337016112958L, 5706938613805204049L, MethodHandles.lookup().lookupClass()).a(150443286889115L);
    private static final Object[] d = new Object[19];
    private static final String[] e = new String[19];

    public float field208() {
        long l = a ^ 0xFB34D67E42DL;
        return this.field356;
    }

    public EventImpl5(class_1309 class_13092, float f) {
        long l = a ^ 0x49F8962C43EAL;
        float f2 = f;
        EventImpl5 c_6BC624 = this;
        Setting[] settingArray = EventImpl10.field173();
        EventImpl5 c_6BC6242 = c_6BC624;
        c_6BC6242.R = class_13092;
        c_6BC6242.field356 = f2;
        Setting[] settingArray2 = settingArray;
        try {
            if (!Setting.string87()) {
                EventImpl5.b("F", (Object)new Setting[4], (long)6153434463510676678L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventImpl5.a(class_1512);
        }
    }

    public class_1309 field92() {
        long l = a ^ 0x7AED702847D5L;
        return this.R;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x46DB75854C41L;
        return Stage.PRE;
    }

    static {
        EventImpl5.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 31;
            case 2 -> 18;
            case 3 -> 36;
            case 4 -> 4;
            case 5 -> 24;
            case 6 -> 13;
            case 7 -> 57;
            case 8 -> 21;
            case 9 -> 27;
            case 10 -> 6;
            case 11 -> 62;
            case 12 -> 42;
            case 13 -> 63;
            case 14 -> 50;
            case 15 -> 16;
            case 16 -> 59;
            case 17 -> 20;
            case 18 -> 38;
            case 19 -> 43;
            case 20 -> 14;
            case 21 -> 40;
            case 22 -> 29;
            case 23 -> 37;
            case 24 -> 1;
            case 25 -> 51;
            case 26 -> 15;
            case 27 -> 39;
            case 28 -> 25;
            case 29 -> 2;
            case 30 -> 10;
            case 31 -> 26;
            case 32 -> 23;
            case 33 -> 9;
            case 34 -> 5;
            case 35 -> 45;
            case 36 -> 28;
            case 37 -> 8;
            case 38 -> 47;
            case 39 -> 12;
            case 40 -> 53;
            case 41 -> 33;
            case 42 -> 44;
            case 43 -> 35;
            case 44 -> 54;
            case 45 -> 52;
            case 46 -> 34;
            case 47 -> 46;
            case 48 -> 3;
            case 49 -> 0;
            case 50 -> 32;
            case 51 -> 48;
            case 52 -> 60;
            case 53 -> 61;
            case 54 -> 11;
            case 55 -> 58;
            case 56 -> 17;
            case 57 -> 30;
            case 58 -> 7;
            case 59 -> 55;
            case 60 -> 49;
            case 61 -> 19;
            case 62 -> 22;
            default -> 41;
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
        EventImpl5.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "vk^$X\u001bjq\\xB\u000fzr\u0017iF\u0007|wM$C\u0003iu\u0017o\\\u000bwmJ$M\u000ft|\u0017\u00e5";
        objectArray[1] = Float.TYPE;
        EventImpl5.e[1] = "java/lang/Float";
        objectArray[2] = "Kn\t\u0002)\u0010Wt\u000b^3\u0004Gw@O4\u0017A2\u001dI/\u0011Mr\t\u0002\b\u0000Ph\u0007B<";
        objectArray[3] = Boolean.TYPE;
        EventImpl5.e[3] = "java/lang/Boolean";
        objectArray[4] = "hF3h\"ot\\148{d_z%<sbZ h9wwXz#&\u007fi@'h7{jQz\u0178";
        objectArray[5] = "u\u001cW\u0000e~\\%K\u001ag\"F1[\u0019,3A\"]\\q5Z$Q\u001ce~}5L\u0006k>Ik";
        objectArray[6] = Void.TYPE;
        EventImpl5.e[6] = "java/lang/Void";
        objectArray[7] = "#FZN=S\n\u007fFT?\u000f\u0010kVWt\u001e\u0017xP\u0012)\u0018\f~\\R=S+oAH3\u0013\u001f1";
        objectArray[8] = "\u0019(\u007f\u000e\n`\u0019(hR\u0006o\u0003chL\u0006z\u0004\u0012:\u0015V";
        objectArray[9] = "\u001f\u0004H?~9\u0003\u001eJcd-\u0013\u001d\u0001rc>\u0015XJgi\"\u0004X\\em+\u0015X|em+\u0015";
        objectArray[10] = "dGB\u0016XndGUJTa~\fUTTty}\u0007\u000b\u0005>";
        objectArray[11] = "\u007f+?~@yt$.1!w\u007f/*k";
        objectArray[12] = "\u0003\u0019\u0014)}1G\u0018\u0015}\u0003\u03ef8JE,\u007fo\t\u000bKwe\u0000\u0004\u0011CjacDIKb\u0003";
        objectArray[13] = "\u001b2\"JH\b\u001bh*8\u03b5l[5nIGV\u001dmh";
        objectArray[14] = "iW(n\u0004T-V):z\u01deR\u0004yk\u0006\ncEw0\u001ce";
        objectArray[15] = "o43\u0013Z5on;a]Qi(a\u000b\u000e372i\\4l.0i[V248>a";
        objectArray[16] = "7F\u0015dWVp\bVx71S:- \u0006Qs\u0017\u0012gH\u0012o";
        objectArray[17] = "2S\u0001_K84OQ^;\u03de\u000b\u000e_^Kt5KHU@\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0014'wM\u0011:\u0014}\u007f?%^\u0010y>XF.Ky6\u0003";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventImpl5.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                EventImpl5.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = EventImpl5.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventImpl5.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventImpl5.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventImpl5.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventImpl5.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventImpl5.c(clazz3, string2, clazz2)) != null) {
                    EventImpl5.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventImpl5.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventImpl5.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventImpl5.f(810570845274022L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = EventImpl5.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventImpl5.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventImpl5.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventImpl5.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventImpl5.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventImpl5.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventImpl5.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventImpl5.f(810570845274022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventImpl5.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventImpl5.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventImpl5.f(810570845274022L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'd' || c == '\u00cf' || c == 'u' || c == '\u00f1') {
                field = EventImpl5.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventImpl5.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventImpl5.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/EventImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventImpl5.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

