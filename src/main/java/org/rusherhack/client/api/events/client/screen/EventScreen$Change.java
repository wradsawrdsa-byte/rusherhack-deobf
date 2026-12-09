/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client.screen;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventScreen$Change
extends EventCancellable {
    private class_437 invoke76;
    private final class_437 field47;
    private static final long a = RusherhackImpl47.a(-3985964064083796275L, -1882350290184409421L, MethodHandles.lookup().lookupClass()).a(78929011402698L);
    private static final Object[] b = new Object[17];
    private static final String[] e = new String[17];

    public EventScreen$Change(class_437 class_4372, class_437 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x45B5FD56250BL;
                    EventScreen$Change eventScreen$Change = object2;
                    Object object2 = object;
                    object = eventScreen$Change;
                    Object object3 = object;
                    ((EventScreen$Change)object3).field47 = class_4372;
                    ((EventScreen$Change)object3).invoke76 = object2;
                    String string = EventScreen.invoke82();
                    try {
                        try {
                            if (string == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventScreen$Change.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventScreen$Change.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public class_437 getFrom() {
        long l = a ^ 0x7FD1A74C5B7L;
        return this.field47;
    }

    public class_437 getTo() {
        long l = a ^ 0x40F5A0084F29L;
        return this.invoke76;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x353D05998AB9L;
        return Stage.PRE;
    }

    public void setScreen(class_437 object) {
        long l = a ^ 0x412AF91122B8L;
        EventScreen$Change eventScreen$Change = object2;
        Object object2 = object;
        object = eventScreen$Change;
        ((EventScreen$Change)object).invoke76 = object2;
    }

    static {
        EventScreen$Change.c();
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
            case 0 -> 40;
            case 1 -> 26;
            case 2 -> 34;
            case 3 -> 12;
            case 4 -> 3;
            case 5 -> 50;
            case 6 -> 1;
            case 7 -> 59;
            case 8 -> 32;
            case 9 -> 29;
            case 10 -> 6;
            case 11 -> 17;
            case 12 -> 55;
            case 13 -> 18;
            case 14 -> 61;
            case 15 -> 42;
            case 16 -> 63;
            case 17 -> 22;
            case 18 -> 51;
            case 19 -> 57;
            case 20 -> 19;
            case 21 -> 4;
            case 22 -> 62;
            case 23 -> 35;
            case 24 -> 16;
            case 25 -> 5;
            case 26 -> 23;
            case 27 -> 53;
            case 28 -> 9;
            case 29 -> 24;
            case 30 -> 38;
            case 31 -> 25;
            case 32 -> 47;
            case 33 -> 58;
            case 34 -> 60;
            case 35 -> 30;
            case 36 -> 45;
            case 37 -> 54;
            case 38 -> 7;
            case 39 -> 15;
            case 40 -> 20;
            case 41 -> 39;
            case 42 -> 46;
            case 43 -> 36;
            case 44 -> 0;
            case 45 -> 37;
            case 46 -> 11;
            case 47 -> 48;
            case 48 -> 33;
            case 49 -> 52;
            case 50 -> 41;
            case 51 -> 44;
            case 52 -> 8;
            case 53 -> 31;
            case 54 -> 27;
            case 55 -> 56;
            case 56 -> 2;
            case 57 -> 49;
            case 58 -> 43;
            case 59 -> 10;
            case 60 -> 21;
            case 61 -> 14;
            case 62 -> 13;
            default -> 28;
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
        EventScreen$Change.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "+0c\u0018j\t7*aDp\u001d')*Uw\u000e!la@}\u00120lwBy\u001b!lWBy\u001b!";
        objectArray[1] = "L\u001b};\r\u0003P\u0001\u007fg\u0017\u0017@\u00024v\u0013\u001fF\u0007n;\u001e\u0006JG\u007fc\u001a\u0018W\u001a4v\u0013\u001fF\u0007n;\f\u0015Q\f\u007f{Q3U\fta,\u0015Q\f\u007f{[5K\btr\u001a";
        objectArray[2] = "\r\u001dIq4I\r\u001d^-8F\u0017V^38S\u0010'\tln";
        objectArray[3] = "{$6s\u0016kg>4/\f\u007fw=\u007f>\u000blqx\"8\u0010j}86s7{`\"83\u0003";
        objectArray[4] = Boolean.TYPE;
        EventScreen$Change.e[4] = "java/lang/Boolean";
        objectArray[5] = "\u0012(\u000faeK\u0012(\u0018=iD\bc\u0018#iQ\u000f\u0012Jz9";
        objectArray[6] = "<Rlq\u0000T Hn-\u001a@0K%<\u001eH6N\u007fq\u0013Q:\u000en)\u0017O'S%<\u001eH6N\u007fq\u0001B!En1\\d%Ee+!B!En1";
        objectArray[7] = "ElPCq\bNcA\f\f\u0010]dHE";
        objectArray[8] = Void.TYPE;
        EventScreen$Change.e[8] = "java/lang/Void";
        objectArray[9] = "@#XQ\u0000)K,I\u001ea'@'MD";
        objectArray[10] = "N]Z\"f\u0012\r\r\u000ew\u001c\u0528tWH'%\u0012K\u0003S(w)";
        objectArray[11] = ".M7\u000e#N.\u0010l\u000eN\u00d1\u0017M7N1KiL1\u0005 ";
        objectArray[12] = "\u0012\u000b\u0012A+KJSNy\u0010n64KFx\f\u0018K\u0013\u001e$";
        objectArray[13] = "P(CJ\f\u0013\\,\u0015\u00075\u03dalm\u0013H\t@\nn\u0014]K+";
        objectArray[14] = "e/\"bf\u001f&\u007fv7\u001c\u01c0_%0g%\u001f`q+hw$bd2t`Ifd90\u001c";
        objectArray[15] = "\rr:ORf\r/aO?s4scXE~M.:\t[\u001a\u000f(mL[cRq<R?";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "5GJ&\fD5\u001a\u0011&a\u03f7\fGJf\u001eArFL-\u000f";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventScreen$Change.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventScreen$Change.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventScreen$Change.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventScreen$Change.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventScreen$Change.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventScreen$Change.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventScreen$Change.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventScreen$Change.e(clazz3, string2, clazz2)) != null) {
                    EventScreen$Change.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventScreen$Change.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventScreen$Change.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventScreen$Change.j(674535190649290L, 0L);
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
        Method method = EventScreen$Change.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventScreen$Change.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventScreen$Change.i(l, l2);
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
                clazz3 = EventScreen$Change.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventScreen$Change.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventScreen$Change.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventScreen$Change.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventScreen$Change.j(674535190649290L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventScreen$Change.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventScreen$Change.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventScreen$Change.j(674535190649290L, 0L);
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
            if (c == '\u00e3' || c == 'S' || c == '\u00ee' || c == 'j') {
                field = EventScreen$Change.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventScreen$Change.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventScreen$Change.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/screen/EventScreen$Change" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventScreen$Change.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

