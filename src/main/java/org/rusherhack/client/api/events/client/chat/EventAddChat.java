/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.chat;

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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventAddChat
extends EventCancellable {
    private class_2561 field213;
    private static Setting[] field111;
    private static final long a;
    private static final Object[] b;
    private static final String[] e;

    public EventAddChat(class_2561 object) {
        long l = a ^ 0x17EEF68DDB25L;
        EventAddChat eventAddChat = object2;
        Object object2 = object;
        object = eventAddChat;
        ((EventAddChat)object).field213 = object2;
        Setting[] settingArray = EventAddChat.invoke128();
        try {
            if (Setting.string140()) {
                EventAddChat.c("H", (Object)new Setting[4], (long)-8588540206786231113L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventAddChat.a(class_1512);
        }
    }

    public void setChatComponent(class_2561 object) {
        long l = a ^ 0x51EF038F9BFFL;
        EventAddChat eventAddChat = object2;
        Object object2 = object;
        object = eventAddChat;
        ((EventAddChat)object).field213 = object2;
    }

    public class_2561 getChatComponent() {
        long l = a ^ 0xDC57E931D68L;
        return this.field213;
    }

    public static void invoke98(Setting[] settingArray) {
        field111 = settingArray;
    }

    public static Setting[] invoke128() {
        return field111;
    }

    static {
        a = RusherhackImpl47.a(3377666559682689768L, 5550207568088060091L, MethodHandles.lookup().lookupClass()).a(50735824835611L);
        long l = a ^ 0x5EC123F6D35EL;
        b = new Object[14];
        e = new String[14];
        EventAddChat.c();
        if (EventAddChat.invoke128() != null) {
            EventAddChat.c("H", (Object)new Setting[4], (long)-9172661459759149876L, (long)l);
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
            case 0 -> 53;
            case 1 -> 28;
            case 2 -> 13;
            case 3 -> 21;
            case 4 -> 37;
            case 5 -> 0;
            case 6 -> 16;
            case 7 -> 51;
            case 8 -> 55;
            case 9 -> 35;
            case 10 -> 33;
            case 11 -> 47;
            case 12 -> 12;
            case 13 -> 38;
            case 14 -> 42;
            case 15 -> 59;
            case 16 -> 50;
            case 17 -> 22;
            case 18 -> 7;
            case 19 -> 14;
            case 20 -> 4;
            case 21 -> 23;
            case 22 -> 24;
            case 23 -> 5;
            case 24 -> 3;
            case 25 -> 30;
            case 26 -> 45;
            case 27 -> 34;
            case 28 -> 56;
            case 29 -> 25;
            case 30 -> 57;
            case 31 -> 1;
            case 32 -> 39;
            case 33 -> 6;
            case 34 -> 32;
            case 35 -> 11;
            case 36 -> 61;
            case 37 -> 19;
            case 38 -> 29;
            case 39 -> 41;
            case 40 -> 9;
            case 41 -> 49;
            case 42 -> 46;
            case 43 -> 20;
            case 44 -> 63;
            case 45 -> 40;
            case 46 -> 8;
            case 47 -> 36;
            case 48 -> 17;
            case 49 -> 60;
            case 50 -> 43;
            case 51 -> 52;
            case 52 -> 26;
            case 53 -> 27;
            case 54 -> 31;
            case 55 -> 48;
            case 56 -> 15;
            case 57 -> 54;
            case 58 -> 2;
            case 59 -> 18;
            case 60 -> 10;
            case 61 -> 62;
            case 62 -> 58;
            default -> 44;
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
        EventAddChat.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "l\u0015k\u001fO<p\u000fiCU(`\f\"RQ f\tx\u001f\\9jIiGX'w\u0014\"RQ f\tx\u001f^!b\u0013\"tK,m\u0013MUY\nk\u0006x";
        objectArray[1] = "\u0010|\u0018,\u001bm9E\u00046\u00191#Q\u00145R $B\u0012p\u000f&?D\u001e0\u001bm\u0018U\u0003*\u0015-,\u000b";
        objectArray[2] = Void.TYPE;
        EventAddChat.e[2] = "java/lang/Void";
        objectArray[3] = "%v\u001d\u0001cX\fO\u0001\u001ba\u0004\u0016[\u0011\u0018*\u0015\u0011H\u0017]w\u0013\nN\u001b\u001dcX-_\u0006\u0007m\u0018\u0019\u0001";
        objectArray[4] = "!#V ]G!#A|QH;hAbQ]<\u0019\u0010;\u0006\u001f";
        objectArray[5] = "\u000e\u000ei+)f\u0012\u0014kw3r\u0002\u0017 f4a\u0004R}`/g\b\u0012i+\bv\u0015\bgk<";
        objectArray[6] = Boolean.TYPE;
        EventAddChat.e[6] = "java/lang/Boolean";
        objectArray[7] = ";L4\u001fp1;L#C|>!\u0007#]|+&vq\u0004,";
        objectArray[8] = "g(k\u0007\u0006@l'zHgNg,~\u0012";
        objectArray[9] = "A\u000b\u0004'i#\u0017\t\t:\u000f\u0546zGJ(d \u0007EF3aG";
        objectArray[10] = ".ThL\u0019#2T:\"\u0184Br\u00031@\u001d/,\u0005kC";
        objectArray[11] = "t!i\"\u007fzh!;Lv\u001b.!8*v'mye.\u001f&.p2%#ev-6L";
        objectArray[12] = "\u0004|jJc\u0007\u0018|8$\u0478fY 9Oz^\u0018q,\u0014\u0003_\u001e k^x[\u001f36$";
        Object[] objectArray2 = objectArray;
        objectArray[13] = ":bKO\u0013x&b\u0019!\u056f\u0019g>\u0018J\n!&o\r\u0011s";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventAddChat.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventAddChat.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventAddChat.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventAddChat.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventAddChat.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventAddChat.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventAddChat.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventAddChat.e(clazz3, string2, clazz2)) != null) {
                    EventAddChat.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventAddChat.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventAddChat.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventAddChat.j(572662575061689L, 0L);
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
        Method method = EventAddChat.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventAddChat.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventAddChat.i(l, l2);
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
                clazz3 = EventAddChat.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventAddChat.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventAddChat.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventAddChat.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventAddChat.j(572662575061689L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventAddChat.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventAddChat.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventAddChat.j(572662575061689L, 0L);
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
            if (c == '\u00e1' || c == 'v' || c == '\u00f4' || c == '\u00f3') {
                field = EventAddChat.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventAddChat.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventAddChat.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/chat/EventAddChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventAddChat.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

