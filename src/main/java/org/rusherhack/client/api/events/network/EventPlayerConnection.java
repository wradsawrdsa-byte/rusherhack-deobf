/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.events.network;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerConnection
extends Event {
    private final String field435;
    private final EventPlayerConnection$Action field148;
    private final UUID field124;
    @Nullable
    private final class_640 string121;
    private static final long a = RusherhackImpl47.a(-8738250830280247408L, -6748016537143516350L, MethodHandles.lookup().lookupClass()).a(54937116794373L);
    private static final Object[] b = new Object[19];
    private static final String[] d = new String[19];

    public EventPlayerConnection$Action getAction() {
        long l = a ^ 0x353B9620DF56L;
        return this.field148;
    }

    public UUID getUUID() {
        long l = a ^ 0x444049DAFE7EL;
        return this.field124;
    }

    public EventPlayerConnection(EventPlayerConnection$Action eventPlayerConnection$Action, UUID uUID, String string, @Nullable class_640 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x89953EDEF3CL;
                    EventPlayerConnection eventPlayerConnection = object2;
                    Object object2 = object;
                    object = eventPlayerConnection;
                    Object object3 = object;
                    Object object4 = object;
                    ((EventPlayerConnection)object4).field148 = eventPlayerConnection$Action;
                    ((EventPlayerConnection)object4).field124 = uUID;
                    ((EventPlayerConnection)object3).field435 = string;
                    ((EventPlayerConnection)object3).string121 = object2;
                    String string2 = EventPacket.invoke9();
                    try {
                        try {
                            if (string2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventPlayerConnection.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventPlayerConnection.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public String getName() {
        long l = a ^ 0x4E1374284BDCL;
        return this.field435;
    }

    @Nullable
    public class_640 getPlayerInfo() {
        long l = a ^ 0x6D5A7E926FAEL;
        return this.string121;
    }

    static {
        EventPlayerConnection.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 30;
            case 2 -> 20;
            case 3 -> 33;
            case 4 -> 5;
            case 5 -> 54;
            case 6 -> 1;
            case 7 -> 53;
            case 8 -> 42;
            case 9 -> 41;
            case 10 -> 13;
            case 11 -> 45;
            case 12 -> 37;
            case 13 -> 29;
            case 14 -> 40;
            case 15 -> 8;
            case 16 -> 52;
            case 17 -> 31;
            case 18 -> 49;
            case 19 -> 32;
            case 20 -> 50;
            case 21 -> 6;
            case 22 -> 44;
            case 23 -> 4;
            case 24 -> 23;
            case 25 -> 56;
            case 26 -> 7;
            case 27 -> 12;
            case 28 -> 16;
            case 29 -> 2;
            case 30 -> 21;
            case 31 -> 17;
            case 32 -> 28;
            case 33 -> 43;
            case 34 -> 47;
            case 35 -> 51;
            case 36 -> 57;
            case 37 -> 63;
            case 38 -> 27;
            case 39 -> 62;
            case 40 -> 15;
            case 41 -> 59;
            case 42 -> 10;
            case 43 -> 25;
            case 44 -> 48;
            case 45 -> 36;
            case 46 -> 39;
            case 47 -> 58;
            case 48 -> 46;
            case 49 -> 9;
            case 50 -> 38;
            case 51 -> 19;
            case 52 -> 14;
            case 53 -> 60;
            case 54 -> 0;
            case 55 -> 35;
            case 56 -> 34;
            case 57 -> 22;
            case 58 -> 18;
            case 59 -> 24;
            case 60 -> 11;
            case 61 -> 3;
            case 62 -> 55;
            default -> 61;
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
        EventPlayerConnection.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "XTby\u001c\u0018DN`%\u0006\fTM+4\u0002\u0004RHqy\u000f\u001d^\b`!\u000b\u0003CU+9\u000b\u0019@Iw<@(ACk#>\u0001V_`%-\u0002YH`4\u001a\u0004XH";
        objectArray[1] = "x4J\u001b8\\f<PTC|[\u0011";
        objectArray[2] = "\u0005\u0006$w\u0015s\u0019\u001c&+\u000fg\t\u001fm:\u000bo\u000f\u001a7w\u0006v\u0003Z&/\u0002h\u001e\u0007m7\u0002r\u001d\u001b12IC\u001c\u0011--7g\t\u001f&-";
        objectArray[3] = "P%\u0007:X;[*\u0016u%#H-\u001f<";
        objectArray[4] = "\u00064WMM\u0003\u001a.U\u0011W\u0017\n-\u001e\u0000P\u0004\fhC\u0006K\u0002\u0000(WMl\u0013\u001d2Y\rX";
        objectArray[5] = Boolean.TYPE;
        EventPlayerConnection.d[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        EventPlayerConnection.d[6] = "java/lang/Void";
        objectArray[7] = "%\u0011?x'5%\u0011($+:?Z(:+/8+zc{";
        objectArray[8] = "X>]Q\u0006%X>J\r\n*BuJ\u0013\n?E\u0004\u001fK[";
        objectArray[9] = "' 9\u0004fe;:;X|q+9pIxy-<*\u0004u`!|;\\q~<!pDqd?=,A:U>70^D|)+;XW\u007f&<;I`y'<zkwd!=0";
        objectArray[10] = "df@\u001d?coiQR^mdbU\b";
        objectArray[11] = "a)\u001e\u0018\fO&:\u001e\u0018v\u0091X}\u001c\u0012\u0006\u00072~\u001fINw";
        objectArray[12] = "?\u001f|+7WxTrT\u048en>_w;e\u001f;\u0016}$";
        objectArray[13] = "8\f\u001cPJ\u0017\u007fG\u0012/\u0110.=\u000e\bL\u001c\u001f8V\nC";
        objectArray[14] = "r\u000eM@\u0014{5EC?\u043fBtMAOT(wN\u001a\u0007";
        objectArray[15] = "eUM\u001a\u0010o \u0003S\u0015o\u01b6^\u0002M\u001fVi,P^\u001b\u0013Rb\u0006L\fV/3RV\u001fo";
        objectArray[16] = "\u001e\bk#.\u0012[^u,Q\u03f4%_k&h\u0014W\rx\"-/";
        objectArray[17] = "_\u00044\u00015\u0005\u0018O:~l<_Bd\u000fuZ\u0013E#D\u0005\u0000\u001c\u0007/\u000ecL\u001b@d~";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u001fG?a~jX\f1\u001e\u01c0S\u001d\u0013:%)3RAea";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPlayerConnection.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPlayerConnection.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventPlayerConnection.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPlayerConnection.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventPlayerConnection.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPlayerConnection.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPlayerConnection.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPlayerConnection.c(clazz3, string2, clazz2)) != null) {
                    EventPlayerConnection.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPlayerConnection.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPlayerConnection.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPlayerConnection.f(739874296746014L, 0L);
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
        Method method = EventPlayerConnection.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPlayerConnection.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventPlayerConnection.e(l, l2);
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
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventPlayerConnection.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPlayerConnection.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPlayerConnection.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPlayerConnection.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPlayerConnection.f(739874296746014L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPlayerConnection.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPlayerConnection.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPlayerConnection.f(739874296746014L, 0L);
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
            if (c == '\u00cd' || c == '\u00c7' || c == 'X' || c == 'g') {
                field = EventPlayerConnection.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPlayerConnection.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventPlayerConnection.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/network/EventPlayerConnection" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPlayerConnection.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

