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
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventScreen$BuildButtons
extends EventScreen {
    private final List<class_4068> X;
    private static final long b = RusherhackImpl47.a(-5938993371402768563L, 85135743815355200L, MethodHandles.lookup().lookupClass()).a(29089777098326L);
    private static final Object[] g = new Object[16];
    private static final String[] i = new String[16];

    public EventScreen$BuildButtons(class_437 class_4372, List<class_4068> object) {
        long l = b ^ 0x1DFC7DAB4C2FL;
        EventScreen$BuildButtons eventScreen$BuildButtons = object2;
        Object object2 = object;
        object = eventScreen$BuildButtons;
        ((EventScreen$BuildButtons)object).X = object2;
        String string = EventScreen.invoke82();
        try {
            if (Setting.string140()) {
                EventScreen.string90("ntJKDb");
            }
        }
        catch (class_151 class_1512) {
            throw EventScreen$BuildButtons.a(class_1512);
        }
    }

    public List<class_4068> getElements() {
        long l = b ^ 0x5D78E3E70BE3L;
        return this.X;
    }

    @Override
    public Stage getPreferredStage() {
        long l = b ^ 0x247477F49765L;
        return Stage.POST;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventScreen$BuildButtons.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 43;
            case 1 -> 5;
            case 2 -> 25;
            case 3 -> 13;
            case 4 -> 27;
            case 5 -> 4;
            case 6 -> 56;
            case 7 -> 8;
            case 8 -> 63;
            case 9 -> 39;
            case 10 -> 23;
            case 11 -> 49;
            case 12 -> 7;
            case 13 -> 55;
            case 14 -> 37;
            case 15 -> 1;
            case 16 -> 31;
            case 17 -> 48;
            case 18 -> 40;
            case 19 -> 35;
            case 20 -> 2;
            case 21 -> 52;
            case 22 -> 6;
            case 23 -> 15;
            case 24 -> 33;
            case 25 -> 9;
            case 26 -> 10;
            case 27 -> 18;
            case 28 -> 51;
            case 29 -> 11;
            case 30 -> 61;
            case 31 -> 57;
            case 32 -> 22;
            case 33 -> 14;
            case 34 -> 28;
            case 35 -> 42;
            case 36 -> 54;
            case 37 -> 38;
            case 38 -> 21;
            case 39 -> 3;
            case 40 -> 24;
            case 41 -> 30;
            case 42 -> 32;
            case 43 -> 60;
            case 44 -> 26;
            case 45 -> 0;
            case 46 -> 46;
            case 47 -> 20;
            case 48 -> 62;
            case 49 -> 12;
            case 50 -> 19;
            case 51 -> 47;
            case 52 -> 36;
            case 53 -> 45;
            case 54 -> 41;
            case 55 -> 16;
            case 56 -> 29;
            case 57 -> 44;
            case 58 -> 34;
            case 59 -> 53;
            case 60 -> 59;
            case 61 -> 50;
            case 62 -> 58;
            default -> 17;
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
        EventScreen$BuildButtons.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = g;
        g[0] = "#D36*q?^1j0e/]z{7v)\u00181n=j8\u0018'l9c)\u0018\u0007l9c)";
        objectArray[1] = "Y*\t3=bE0\u000bo'vU3@~#~S6\u001a3.g_v\u000bk*yB+@~#~S6\u001a3<tD=\u000bsaR@=\u0000i\u001ctD=\u000bskUC1\u0002y\rbB,\u0001s<";
        objectArray[2] = "S\"W!y3M*Mn\u001b/J7";
        objectArray[3] = "e~\u0004\u0014\u00027yd\u0006H\u0018#igMY\u001f0o\"\u0010_\u00046cb\u0004\u0014#'~x\nT\u0017";
        objectArray[4] = Boolean.TYPE;
        EventScreen$BuildButtons.i[4] = "java/lang/Boolean";
        objectArray[5] = "8Yk \u0016\u0018$Ci|\f\f4@\"m\b\u00042Ex \u0005\u001d>\u0005ix\u0001\u0003#X\"m\b\u00042Ex \u0017\u000e%Ni`J(!Nbz7\u000e%Ni`";
        objectArray[6] = "A[2i1\u0018JT#&L\u0000YS*o";
        objectArray[7] = Void.TYPE;
        EventScreen$BuildButtons.i[7] = "java/lang/Void";
        objectArray[8] = "u\u001a\"\u0000[\u0013u\u001a5\\W\u001coQ5BW\th g\u001b\u0007";
        objectArray[9] = "\u0005p\u0015(\u0016E\u000e\u007f\u0004gwK\u0005t\u0000=";
        objectArray[10] = "LR7P/3O\u00195LJ\u055dvY,U{=\u0014[o\u0017)\\";
        objectArray[11] = "DG!#afAIr.\u0001\u03f8\u007f\t{vxd\u0007Xd-f\u001aB\\w7;{C\n$,\u0001";
        objectArray[12] = "D{SZ$2\u00038SEU8}}\u0017H48\u0002xO^1QC\u007fWU<.F'APU";
        objectArray[13] = ");]%\u0011U,5\u000e(q\u03d8\u0012u\u0007p\bWj$\u0018+\u0016)";
        objectArray[14] = "m7\u000fbC?x \b\u0019e\u0007Q\u0001t~W;q#\u000bk@<";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "6\u00021xeQqA1g\u0014b\u000f\u0003.)*WoXp\u007ff";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventScreen$BuildButtons.i(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                EventScreen$BuildButtons.g[n] = clazz = Class.forName(i[n]);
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
        Field field = EventScreen$BuildButtons.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventScreen$BuildButtons.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventScreen$BuildButtons.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventScreen$BuildButtons.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventScreen$BuildButtons.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventScreen$BuildButtons.e(clazz3, string2, clazz2)) != null) {
                    EventScreen$BuildButtons.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventScreen$BuildButtons.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventScreen$BuildButtons.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventScreen$BuildButtons.j(663733461573423L, 0L);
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
        Method method = EventScreen$BuildButtons.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventScreen$BuildButtons.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventScreen$BuildButtons.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventScreen$BuildButtons.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventScreen$BuildButtons.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventScreen$BuildButtons.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventScreen$BuildButtons.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventScreen$BuildButtons.j(663733461573423L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventScreen$BuildButtons.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventScreen$BuildButtons.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventScreen$BuildButtons.j(663733461573423L, 0L);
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
            if (c == '\u00ed' || c == '\u00e8' || c == 'J' || c == '\u00a4') {
                field = EventScreen$BuildButtons.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventScreen$BuildButtons.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventScreen$BuildButtons.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventScreen$BuildButtons.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

