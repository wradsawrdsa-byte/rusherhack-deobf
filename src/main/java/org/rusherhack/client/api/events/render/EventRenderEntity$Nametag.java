/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity$Nametag
extends EventCancellable {
    private class_2561 invoke22;
    private final class_11659 t;
    private final int field507;
    private final class_1297 field167;
    private final class_4587 field474;
    private static final long a = RusherhackImpl47.a(-1797834176263247418L, 5430092338738651449L, MethodHandles.lookup().lookupClass()).a(175611762789899L);
    private static final Object[] b = new Object[14];
    private static final String[] e = new String[14];

    public class_2561 getDisplayName() {
        long l = a ^ 0x162B661A7C9EL;
        return this.invoke22;
    }

    public EventRenderEntity$Nametag(class_1297 class_12972, class_2561 class_25612, class_4587 class_45872, class_11659 class_116592, int n) {
        EventRenderEntity$Nametag eventRenderEntity$Nametag;
        long l = a ^ 0xCFBDFCDCE1EL;
        int n2 = n;
        EventRenderEntity$Nametag eventRenderEntity$Nametag2 = eventRenderEntity$Nametag = this;
        EventRenderEntity$Nametag eventRenderEntity$Nametag3 = eventRenderEntity$Nametag;
        eventRenderEntity$Nametag.field167 = class_12972;
        eventRenderEntity$Nametag3.invoke22 = class_25612;
        eventRenderEntity$Nametag3.field474 = class_45872;
        eventRenderEntity$Nametag2.t = class_116592;
        eventRenderEntity$Nametag2.field507 = n2;
    }

    public class_11659 getNodeCollector() {
        long l = a ^ 0x2909652C7B47L;
        return this.t;
    }

    public void setDisplayName(class_2561 object) {
        long l = a ^ 0x100D3C4397F8L;
        EventRenderEntity$Nametag eventRenderEntity$Nametag = object2;
        Object object2 = object;
        object = eventRenderEntity$Nametag;
        ((EventRenderEntity$Nametag)object).invoke22 = object2;
    }

    public class_4587 getMatrixStack() {
        long l = a ^ 0x1276A14B1043L;
        return this.field474;
    }

    public class_1297 getEntity() {
        long l = a ^ 0x36BA2FDBB413L;
        return this.field167;
    }

    public int getPackedLight() {
        long l = a ^ 0xD5B8502554BL;
        return this.field507;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0xD7DBF803BA4L;
        return Stage.PRE;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    static {
        EventRenderEntity$Nametag.c();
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
            case 0 -> 30;
            case 1 -> 10;
            case 2 -> 35;
            case 3 -> 48;
            case 4 -> 1;
            case 5 -> 45;
            case 6 -> 11;
            case 7 -> 38;
            case 8 -> 53;
            case 9 -> 17;
            case 10 -> 12;
            case 11 -> 3;
            case 12 -> 4;
            case 13 -> 44;
            case 14 -> 29;
            case 15 -> 47;
            case 16 -> 20;
            case 17 -> 24;
            case 18 -> 15;
            case 19 -> 6;
            case 20 -> 49;
            case 21 -> 32;
            case 22 -> 60;
            case 23 -> 41;
            case 24 -> 43;
            case 25 -> 61;
            case 26 -> 26;
            case 27 -> 56;
            case 28 -> 62;
            case 29 -> 31;
            case 30 -> 54;
            case 31 -> 16;
            case 32 -> 14;
            case 33 -> 9;
            case 34 -> 57;
            case 35 -> 21;
            case 36 -> 52;
            case 37 -> 8;
            case 38 -> 18;
            case 39 -> 23;
            case 40 -> 50;
            case 41 -> 7;
            case 42 -> 33;
            case 43 -> 51;
            case 44 -> 13;
            case 45 -> 58;
            case 46 -> 59;
            case 47 -> 27;
            case 48 -> 55;
            case 49 -> 28;
            case 50 -> 19;
            case 51 -> 37;
            case 52 -> 39;
            case 53 -> 36;
            case 54 -> 22;
            case 55 -> 46;
            case 56 -> 5;
            case 57 -> 0;
            case 58 -> 2;
            case 59 -> 40;
            case 60 -> 42;
            case 61 -> 63;
            case 62 -> 34;
            default -> 25;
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
        EventRenderEntity$Nametag.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "&\"A\u0007I]:8C[SI*;\bJWA,>R\u0007ZX ~C_^F=#\b[^F-5T\u0007~^,>R{^F-5TlU\\ $_\ruI$5RH\\";
        objectArray[1] = "O\u007f\u001c\\z?O\u007f\u000b\u0000v0U4\u000b\u001ev%REZG!g";
        objectArray[2] = "(&s\fs6(&dP\u007f92mdN\u007f,5\u001c3\u0017&h";
        objectArray[3] = Integer.TYPE;
        EventRenderEntity$Nametag.e[3] = "java/lang/Integer";
        objectArray[4] = ")\u000eWV\u0019\u0001)\u000e@\n\u0015\u000e3E@\u0014\u0015\u001b44\u0012IB]~";
        objectArray[5] = "V\u0018%`x\u0006V\u00182<t\tLS2\"t\u001cK\"`|,X";
        objectArray[6] = "\u0010I?\u0015*<\fS=I0(\u001cPvX7;\u001a\u0015=M='\u000b\u0015+O9.\u001a\u0015\u000bO9.\u001a";
        objectArray[7] = "\u0017z\u0002\u001bLf\u001cu\u0013T-h\u0017~\u0017\u000e";
        objectArray[8] = "\fh!O\u001ag_4> \u04b0\u0004\u000f=']KdL$\"\u001a";
        objectArray[9] = "\u0001Mq5M`M\n}6!\u0006g|\u001de]2Q]#)\u001a>R";
        objectArray[10] = "/C\u0019%7\u007f|\u001f\u0006J\u01a4\u001c-\u0000K*{uy\u0015\u001e$";
        objectArray[11] = "J,M\u0010\u0003,\u0019pR\u007fAOHwB\u001aY=McKO";
        objectArray[12] = "m\u0014p\u0015([>Hoz\u01488+\u001bu\u0010,_,L|";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "hQc\r9\u000b;\r|b\u0459hh\u0002f\u0003g\u0015>\u001c1^";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderEntity$Nametag.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderEntity$Nametag.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventRenderEntity$Nametag.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderEntity$Nametag.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRenderEntity$Nametag.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity$Nametag.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity$Nametag.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity$Nametag.e(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity$Nametag.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity$Nametag.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity$Nametag.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity$Nametag.j(515722275423022L, 0L);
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
        Method method = EventRenderEntity$Nametag.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderEntity$Nametag.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRenderEntity$Nametag.i(l, l2);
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
                clazz3 = EventRenderEntity$Nametag.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity$Nametag.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity$Nametag.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity$Nametag.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity$Nametag.j(515722275423022L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity$Nametag.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity$Nametag.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity$Nametag.j(515722275423022L, 0L);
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
            if (c == '\u00c1' || c == 'i' || c == '\u00d0' || c == '\u00d4') {
                field = EventRenderEntity$Nametag.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity$Nametag.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderEntity$Nametag.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderEntity$Nametag" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity$Nametag.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

