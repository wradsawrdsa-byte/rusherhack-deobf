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
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventChatCommand
extends EventCancellable {
    private String field340;
    private static final long a = RusherhackImpl47.a(571232655971947880L, 1917267561212827951L, MethodHandles.lookup().lookupClass()).a(153911784459169L);
    private static final Object[] b = new Object[14];
    private static final String[] e = new String[14];

    public String getCommand() {
        long l = a ^ 0x5335933AEC16L;
        return this.field340;
    }

    public void setCommand(String object) {
        long l = a ^ 0x7ABABC4E8D09L;
        EventChatCommand eventChatCommand = object2;
        Object object2 = object;
        object = eventChatCommand;
        ((EventChatCommand)object).field340 = object2;
    }

    public EventChatCommand(String object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x7A03DCC633FBL;
                    EventChatCommand eventChatCommand = object2;
                    Object object2 = object;
                    object = eventChatCommand;
                    ((EventChatCommand)object).field340 = object2;
                    Setting[] settingArray = EventAddChat.invoke128();
                    try {
                        try {
                            if (settingArray == null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventChatCommand.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventChatCommand.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    static {
        EventChatCommand.c();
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
            case 0 -> 57;
            case 1 -> 5;
            case 2 -> 38;
            case 3 -> 55;
            case 4 -> 10;
            case 5 -> 4;
            case 6 -> 0;
            case 7 -> 16;
            case 8 -> 21;
            case 9 -> 28;
            case 10 -> 26;
            case 11 -> 51;
            case 12 -> 33;
            case 13 -> 39;
            case 14 -> 58;
            case 15 -> 53;
            case 16 -> 46;
            case 17 -> 15;
            case 18 -> 62;
            case 19 -> 36;
            case 20 -> 19;
            case 21 -> 35;
            case 22 -> 32;
            case 23 -> 40;
            case 24 -> 30;
            case 25 -> 42;
            case 26 -> 48;
            case 27 -> 63;
            case 28 -> 44;
            case 29 -> 22;
            case 30 -> 52;
            case 31 -> 23;
            case 32 -> 12;
            case 33 -> 24;
            case 34 -> 59;
            case 35 -> 61;
            case 36 -> 54;
            case 37 -> 37;
            case 38 -> 27;
            case 39 -> 14;
            case 40 -> 34;
            case 41 -> 41;
            case 42 -> 17;
            case 43 -> 25;
            case 44 -> 6;
            case 45 -> 7;
            case 46 -> 18;
            case 47 -> 11;
            case 48 -> 43;
            case 49 -> 50;
            case 50 -> 49;
            case 51 -> 47;
            case 52 -> 2;
            case 53 -> 8;
            case 54 -> 29;
            case 55 -> 3;
            case 56 -> 1;
            case 57 -> 60;
            case 58 -> 56;
            case 59 -> 31;
            case 60 -> 13;
            case 61 -> 45;
            case 62 -> 20;
            default -> 9;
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
        EventChatCommand.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "\u0014(q2S.\b2snI:\u001818\u007fM2\u001e4b2@+\u0012tsjD5\u000f)8\u007fM2\u001e4b2B3\u001a.8YW>\u0015.Ut@/85{q@5\u001f";
        objectArray[1] = "583~nn>7\"1\u0013v-0+x";
        objectArray[2] = "@\f4E#2@\f#\u0019/=ZG#\u0007/(]6q^\u007f";
        objectArray[3] = "jt\u00163Zdvn\u0014o@pfm_~Gc`(\u0002x\\elh\u00163{tqr\u0018sO";
        objectArray[4] = Boolean.TYPE;
        EventChatCommand.e[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        EventChatCommand.e[5] = "java/lang/Void";
        objectArray[6] = "\u001c;l\b\u001d \u0000!nT\u00074\u0010\"%E\u0003<\u0016'\u007f\b\u000e%\u001agnP\n;\u0007:%E\u0003<\u0016'\u007f\b\f=\u0012=%c\u00190\u001d=JB\u000b\u0016\u001b(\u007f";
        objectArray[7] = "\u000b/m,\u0005b\"\u0016q6\u0007>8\u0002a5L/?\u0011gp\u0011)$\u0017k0\u0005b\u0003\u0006v*\u000b\"7X";
        objectArray[8] = "@]ecI\u001fKRt,(\u0011@Ypv";
        objectArray[9] = "1\u0007\\7\u0000\u00019\u0003OM\u00070c\u000fY7\u000e\u000e(Q\u0000vn\t5\tJ-PBkP\u000bM";
        objectArray[10] = "%t7UB5xj\u007f]x\u01bd\u001f)v\u000f\u00065 n6\f\u001bY$h$\u0000I<{#tTx";
        objectArray[11] = "\\\u0015Y\u0015\"P\u0001\u000b\u0011\u001d\u0018\u03e7fH\u0018OfPY\u000fXL{<";
        objectArray[12] = "<AqKq\u00194Eb1\u036d((\\b\n/\u0011:\u001de";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "!dz&ua\u007fvk~\u0014\u0542\u001d0f,h#-uuvf^";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventChatCommand.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventChatCommand.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventChatCommand.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventChatCommand.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventChatCommand.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventChatCommand.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventChatCommand.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventChatCommand.e(clazz3, string2, clazz2)) != null) {
                    EventChatCommand.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventChatCommand.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventChatCommand.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventChatCommand.j(579508013780778L, 0L);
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
        Method method = EventChatCommand.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventChatCommand.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventChatCommand.i(l, l2);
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
                clazz3 = EventChatCommand.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventChatCommand.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventChatCommand.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventChatCommand.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventChatCommand.j(579508013780778L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventChatCommand.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventChatCommand.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventChatCommand.j(579508013780778L, 0L);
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
            if (c == '\u00c8' || c == '\u00c3' || c == 'U' || c == '\u00c9') {
                field = EventChatCommand.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventChatCommand.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventChatCommand.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/chat/EventChatCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventChatCommand.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

