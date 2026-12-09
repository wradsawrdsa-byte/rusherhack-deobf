/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.notification;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class RenderableNotification
extends LivingNotification
implements IRenderable2D,
IClickable {
    private final class_2561 field295;
    private static String[] field123;
    private static final long a;
    private static final Object[] p;
    private static final String[] q;

    public RenderableNotification(String string, NotificationType notificationType, int n) {
        int n2 = n;
        RenderableNotification renderableNotification = this;
        renderableNotification(class_2561.method_43470(string), notificationType, n2);
    }

    public class_2561 getComponent() {
        long l = a ^ 0x2B56259DCD32L;
        return this.field295;
    }

    public RenderableNotification(class_2561 object, NotificationType notificationType, int n) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x68ADAF329471L;
                    RenderableNotification renderableNotification = object2;
                    Object object2 = object;
                    object = renderableNotification;
                    ((RenderableNotification)object).field295 = object2;
                    String[] stringArray = RenderableNotification.invoke114();
                    try {
                        try {
                            if (stringArray != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw RenderableNotification.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw RenderableNotification.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public RenderableNotification(String string, NotificationType object) {
        super(class_2561.method_43470(string), (NotificationType)((Object)object2));
        RenderableNotification renderableNotification = object2;
        Object object2 = object;
        object = renderableNotification;
    }

    public RenderableNotification(class_2561 object, NotificationType notificationType) {
        long l = a ^ 0x7BA902EFBC25L;
        RenderableNotification renderableNotification = object2;
        Object object2 = object;
        object = renderableNotification;
        ((RenderableNotification)object).field295 = object2;
        String[] stringArray = RenderableNotification.invoke114();
        try {
            if (Setting.string140()) {
                RenderableNotification.e("W", (Object)new String[1], (long)-1689482466627302985L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RenderableNotification.b(class_1512);
        }
    }

    public static void string159(String[] stringArray) {
        field123 = stringArray;
    }

    public static String[] invoke114() {
        return field123;
    }

    static {
        a = RusherhackImpl47.a(-6142916172664683908L, -7440380521814019901L, MethodHandles.lookup().lookupClass()).a(123241483125203L);
        long l = a ^ 0x530ED4D90492L;
        p = new Object[15];
        q = new String[15];
        RenderableNotification.c();
        if (RenderableNotification.invoke114() == null) {
            RenderableNotification.e("W", (Object)new String[3], (long)5781188167178350848L, (long)l);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 42;
            case 2 -> 25;
            case 3 -> 58;
            case 4 -> 37;
            case 5 -> 56;
            case 6 -> 62;
            case 7 -> 53;
            case 8 -> 5;
            case 9 -> 15;
            case 10 -> 13;
            case 11 -> 43;
            case 12 -> 14;
            case 13 -> 32;
            case 14 -> 2;
            case 15 -> 59;
            case 16 -> 40;
            case 17 -> 30;
            case 18 -> 52;
            case 19 -> 49;
            case 20 -> 27;
            case 21 -> 41;
            case 22 -> 51;
            case 23 -> 23;
            case 24 -> 11;
            case 25 -> 34;
            case 26 -> 12;
            case 27 -> 19;
            case 28 -> 1;
            case 29 -> 39;
            case 30 -> 7;
            case 31 -> 44;
            case 32 -> 46;
            case 33 -> 4;
            case 34 -> 20;
            case 35 -> 31;
            case 36 -> 24;
            case 37 -> 9;
            case 38 -> 63;
            case 39 -> 60;
            case 40 -> 54;
            case 41 -> 0;
            case 42 -> 26;
            case 43 -> 28;
            case 44 -> 33;
            case 45 -> 10;
            case 46 -> 45;
            case 47 -> 55;
            case 48 -> 6;
            case 49 -> 3;
            case 50 -> 61;
            case 51 -> 57;
            case 52 -> 22;
            case 53 -> 38;
            case 54 -> 21;
            case 55 -> 50;
            case 56 -> 35;
            case 57 -> 18;
            case 58 -> 17;
            case 59 -> 8;
            case 60 -> 36;
            case 61 -> 16;
            case 62 -> 29;
            default -> 48;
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
        RenderableNotification.q[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = p;
        p[0] = "\\=\u00052\u0000_@'\u0007n\u001aKP$L\u007f\u001dXVa\u0011y\u0006^Z!\u00052!OG;\u000br\u0015";
        objectArray[1] = Boolean.TYPE;
        RenderableNotification.q[1] = "java/lang/Boolean";
        objectArray[2] = "\u007f\u00112UZ]c\u000b0\t@Is\b{\u0018DAu\r!UIXyM \u0012\u0006F\u007f\u0017<\u001dAKq\u0017<\u0014F\u0006B\u0006;\u001fMZq\u00019\u001efGd\n3\u0012KId\n:\u0015";
        objectArray[3] = "9\u007fsZqAL_xU`\u000e1GkRiGY";
        objectArray[4] = Void.TYPE;
        RenderableNotification.q[4] = "java/lang/Void";
        objectArray[5] = "J%7OF$?\u0005<@WkB\u001d/G^\"*";
        objectArray[6] = "0t#Z\u007f)0t4\u0006s&*?4\u0018s3-NfA#";
        objectArray[7] = "4U\u001e\u0013[r4U\tOW}.\u001e\tQWh)oX\b\u0000*";
        objectArray[8] = "4?\b\u0005BE?0\u0019J#K4;\u001d\u0010";
        objectArray[9] = "\bg\u000b\ts/R2\u001dm\u051dD\u0010bH\u0002}:\u0005~\u0014m";
        objectArray[10] = ";\u0006\u0015b\u000eFr\fZr0\u0559\u0002MZx^\u0019k\u001dI.W&9G\u0014q\u0001Xc\u0011U)0";
        objectArray[11] = "\u001fTjFu`V^%VKj&\u0018(\\weOI.T1\u0000\u001aX>\n.iK^6LK";
        objectArray[12] = "/Ef7f\u0000fO)'X\u048d\u0016\u000e)-6_\u007f^:{?`";
        objectArray[13] = "-8Xx\u000b!wmN\u001c\u0180J5=\u001bs\u00054 !G\u001c_{s2\u001bb\u0005-2j*";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\u0019m\r9\u001d\rPgB)#\u021c  RuH\u0012P\"U$Q";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderableNotification.m(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderableNotification.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = RenderableNotification.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderableNotification.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RenderableNotification.m(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderableNotification.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderableNotification.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderableNotification.g(clazz3, string2, clazz2)) != null) {
                    RenderableNotification.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderableNotification.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderableNotification.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderableNotification.n(606306872131000L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RenderableNotification.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderableNotification.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RenderableNotification.m(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = RenderableNotification.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderableNotification.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderableNotification.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderableNotification.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderableNotification.n(606306872131000L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderableNotification.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderableNotification.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderableNotification.n(606306872131000L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == 'Y' || c == 'm' || c == '\u00ea') {
                field = RenderableNotification.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderableNotification.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RenderableNotification.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/notification/RenderableNotification" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderableNotification.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

