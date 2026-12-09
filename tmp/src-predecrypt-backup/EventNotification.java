/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.internal;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventNotification
extends EventCancellable {
    private final boolean field551;
    private final NotificationType method19;
    private final class_2561 field32;
    private final boolean string151;
    private static String[] field621;
    private static final long a;
    private static final Object[] b;
    private static final String[] e;

    public EventNotification(NotificationType notificationType, class_2561 class_25612, boolean bl, boolean bl2) {
        block4: {
            boolean bl3;
            block6: {
                block5: {
                    long l = a ^ 0x7A8D22D295EDL;
                    boolean bl4 = bl2;
                    EventNotification eventNotification = this;
                    String[] stringArray = EventNotification.invoke35();
                    EventNotification eventNotification2 = eventNotification;
                    EventNotification eventNotification3 = eventNotification;
                    eventNotification3.method19 = notificationType;
                    eventNotification3.field32 = class_25612;
                    eventNotification2.string151 = bl;
                    eventNotification2.field551 = bl4;
                    String[] stringArray2 = stringArray;
                    try {
                        try {
                            if (stringArray2 == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventNotification.a(class_1512);
                        }
                        bl3 = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventNotification.a(class_1513);
                    }
                }
                bl3 = true;
            }
            Setting.field206(bl3);
        }
    }

    public NotificationType getType() {
        long l = a ^ 0x1B7F022521AEL;
        return this.method19;
    }

    public class_2561 getText() {
        long l = a ^ 0x322F7204A958L;
        return this.field32;
    }

    public boolean isChat() {
        long l = a ^ 0x2E64B05EEEA5L;
        return this.string151;
    }

    public boolean isHud() {
        long l = a ^ 0x613188FEC802L;
        return this.field551;
    }

    public static void string37(String[] stringArray) {
        field621 = stringArray;
    }

    public static String[] invoke35() {
        return field621;
    }

    static {
        a = RusherhackImpl47.a(-7812049528924600157L, -7674161103217094745L, MethodHandles.lookup().lookupClass()).a(91295629594651L);
        long l = a ^ 0x6D7C3E792510L;
        b = new Object[19];
        e = new String[19];
        EventNotification.c();
        if (EventNotification.invoke35() != null) {
            EventNotification.c("\u00ee", (Object)new String[1], (long)-2028014475117615659L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 37;
            case 2 -> 12;
            case 3 -> 31;
            case 4 -> 54;
            case 5 -> 4;
            case 6 -> 60;
            case 7 -> 25;
            case 8 -> 16;
            case 9 -> 59;
            case 10 -> 1;
            case 11 -> 38;
            case 12 -> 53;
            case 13 -> 50;
            case 14 -> 48;
            case 15 -> 62;
            case 16 -> 40;
            case 17 -> 0;
            case 18 -> 7;
            case 19 -> 10;
            case 20 -> 21;
            case 21 -> 26;
            case 22 -> 24;
            case 23 -> 43;
            case 24 -> 32;
            case 25 -> 51;
            case 26 -> 9;
            case 27 -> 19;
            case 28 -> 44;
            case 29 -> 2;
            case 30 -> 29;
            case 31 -> 45;
            case 32 -> 58;
            case 33 -> 5;
            case 34 -> 41;
            case 35 -> 55;
            case 36 -> 23;
            case 37 -> 30;
            case 38 -> 14;
            case 39 -> 34;
            case 40 -> 20;
            case 41 -> 18;
            case 42 -> 13;
            case 43 -> 15;
            case 44 -> 35;
            case 45 -> 11;
            case 46 -> 3;
            case 47 -> 42;
            case 48 -> 47;
            case 49 -> 22;
            case 50 -> 27;
            case 51 -> 61;
            case 52 -> 49;
            case 53 -> 52;
            case 54 -> 46;
            case 55 -> 8;
            case 56 -> 57;
            case 57 -> 56;
            case 58 -> 17;
            case 59 -> 36;
            case 60 -> 28;
            case 61 -> 39;
            case 62 -> 33;
            default -> 6;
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
        EventNotification.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "0'p\u001b~\t,=rGd\u001d<>9V`\u0015:;c\u001bm\f6{rCi\u0012+&9V`\u0015:;c\u001be\u0012+0e[m\u0010q\u0010aPb\b\u0011:c\\j\u0015<4c\\c\u0012";
        objectArray[1] = Boolean.TYPE;
        EventNotification.e[1] = "java/lang/Boolean";
        objectArray[2] = "\f4B\u0019\u001cky\u0014I\u0016\r$\u0004\fZ\u0011\u0004ml";
        objectArray[3] = Void.TYPE;
        EventNotification.e[3] = "java/lang/Void";
        objectArray[4] = "-o5Bo*XO>M~e%W-Jw,M";
        objectArray[5] = "kFz_YCw\\x\u0003CWg_3\u0012DDa\u001an\u0014_BmZz_xSp@t\u001fL";
        objectArray[6] = "tT\u0016!:\ttT\u0001}6\u0006n\u001f\u0001c6\u0013inS:f";
        objectArray[7] = "CV\u0010\u00115ZCV\u0007M9UY\u001d\u0007S9@^lV\nn\u0002";
        objectArray[8] = "$C\u0012D\u007f+8Y\u0010\u0018e?(Z[\tb,.\u001f\u001b\u0005y7-X\u0016\u000by7$_[$b*\"W\u001c\tl*\"^\u001b>t..";
        objectArray[9] = "lk\u0012g\u001eygd\u0003(\u007fwlo\u0007r";
        objectArray[10] = "Y35=&\u0002\rq<T\u0517|K%ko8\u0004\f5i";
        objectArray[11] = "O}`Sa\u0012\u001b?i:\u01c0l\u001e??Zc\u0007Bxd\\";
        objectArray[12] = "d$(B#!0f!+\u01f1_05/A5%w!4O^eo'/V;524-+";
        objectArray[13] = "Lm{W. \u0016i=G\u0013\u01bcwwi\u0013(;\u000f0y\u0011\u0013b\u0013sgUv2N`e(";
        objectArray[14] = "28\n[RJh<LKo\u03e9\t\"\u0018\u001fTQqe\b\u001do";
        objectArray[15] = "\u0013%\u001f|QpGg\u0016\u0015E\u000e@n\u001eoE7\u0018d\u0005m,2M;\u0000|\u0015jG \u0002\u0015";
        objectArray[16] = "&\u0011\u007f\u0004+grSvm\u0485\u00194\u0007!V5as\u0017#";
        objectArray[17] = "cw:?_\u0004753V\u00fbz1m2nI@}q'n";
        Object[] objectArray2 = objectArray;
        objectArray[18] = ";)\u0003=:!ok\nT\u01a8_o8\u0004>,%(,\u001f0G";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventNotification.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventNotification.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventNotification.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventNotification.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventNotification.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventNotification.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventNotification.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventNotification.e(clazz3, string2, clazz2)) != null) {
                    EventNotification.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventNotification.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventNotification.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventNotification.j(687827772550721L, 0L);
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
        Method method = EventNotification.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventNotification.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventNotification.i(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventNotification.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventNotification.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventNotification.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventNotification.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventNotification.j(687827772550721L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventNotification.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventNotification.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventNotification.j(687827772550721L, 0L);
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
            if (c == 'q' || c == '\u00e8' || c == '\u00db' || c == '\u00a4') {
                field = EventNotification.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventNotification.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventNotification.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/internal/EventNotification" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventNotification.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

