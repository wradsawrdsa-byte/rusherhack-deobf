/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.type;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class EventCancellable
extends Event {
    private boolean field253;
    private static String field529;
    private static final long d;
    private static final Object[] g;
    private static final String[] j;

    public void setCancelled(boolean bl) {
        long l = d ^ 0x397CD7667323L;
        boolean bl2 = bl;
        EventCancellable eventCancellable = this;
        eventCancellable.field253 = bl2;
    }

    public EventCancellable() {
        long l = d ^ 0x7E95DAC1B8A4L;
        Setting[] settingArray = Event.decrypt5();
        this.field253 = (2 & 5) != 0;
        Setting[] settingArray2 = settingArray;
        try {
            if (!Setting.string87()) {
                EventCancellable.b("F", (Object)new Setting[1], (long)-761780379379579294L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventCancellable.b(class_1512);
        }
    }

    public boolean isCancelled() {
        long l = d ^ 0x5C44B19FF7EEL;
        return this.field253;
    }

    public EventCancellable(Stage object) {
        super((Stage)((Object)object2));
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = d ^ 0x1417B6231E0EL;
                    EventCancellable eventCancellable = object2;
                    Object object2 = object;
                    object = eventCancellable;
                    Setting[] settingArray = Event.decrypt5();
                    ((EventCancellable)object).field253 = 3 & 4;
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            if (settingArray2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventCancellable.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventCancellable.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public static void string111(String string) {
        field529 = string;
    }

    public static String invoke32() {
        return field529;
    }

    static {
        d = RusherhackImpl47.a(5841526952817595248L, 4102047719889495324L, MethodHandles.lookup().lookupClass()).a(11354887817863L);
        long l = d ^ 0x7CA2225797D3L;
        g = new Object[18];
        j = new String[18];
        EventCancellable.b();
        if (EventCancellable.invoke32() == null) {
            EventCancellable.string111("tJBVUb");
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 27;
            case 2 -> 32;
            case 3 -> 11;
            case 4 -> 52;
            case 5 -> 34;
            case 6 -> 2;
            case 7 -> 5;
            case 8 -> 43;
            case 9 -> 53;
            case 10 -> 40;
            case 11 -> 41;
            case 12 -> 1;
            case 13 -> 21;
            case 14 -> 13;
            case 15 -> 4;
            case 16 -> 46;
            case 17 -> 3;
            case 18 -> 22;
            case 19 -> 18;
            case 20 -> 54;
            case 21 -> 6;
            case 22 -> 48;
            case 23 -> 19;
            case 24 -> 57;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 37;
            case 28 -> 29;
            case 29 -> 28;
            case 30 -> 58;
            case 31 -> 20;
            case 32 -> 47;
            case 33 -> 26;
            case 34 -> 50;
            case 35 -> 60;
            case 36 -> 42;
            case 37 -> 51;
            case 38 -> 63;
            case 39 -> 56;
            case 40 -> 24;
            case 41 -> 8;
            case 42 -> 38;
            case 43 -> 55;
            case 44 -> 33;
            case 45 -> 45;
            case 46 -> 30;
            case 47 -> 44;
            case 48 -> 39;
            case 49 -> 0;
            case 50 -> 25;
            case 51 -> 61;
            case 52 -> 16;
            case 53 -> 14;
            case 54 -> 59;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 62;
            case 58 -> 15;
            case 59 -> 7;
            case 60 -> 36;
            case 61 -> 17;
            case 62 -> 23;
            default -> 31;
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
        EventCancellable.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "MKTYkKQQV\u0005q_AR\u001d\u0014vLG\u0017V\u0001|PV\u0017G\u000ei[\f|E\u0012wJ";
        objectArray[1] = "\u0004w1(\u0012$-N-2\u0010x7Z=1[i0I;t\u0006o+O74\u0012$\f^*.\u001cd8\u0000";
        objectArray[2] = "+yBwn\u00137c@+t\u0007'`\u000b:s\u0014!%@/y\b0%Q l\u0003jNS<r\u0012\u0007jK:y\n(jG5y";
        objectArray[3] = "\u0016c{\u000bPF\u0016clW\\I\f(lI\\\\\u000bY>\u0010\f";
        objectArray[4] = "\u0006~c\u001f0\u001f\u001adaC*\u000b\ng*R-\u0018\f\"wT6\u001e\u0000bc\u001f\u0011\u000f\u001dxm_%";
        objectArray[5] = Boolean.TYPE;
        EventCancellable.j[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        EventCancellable.j[6] = "java/lang/Void";
        objectArray[7] = "k8*`\u007f\n`7;/\u0002\u0012s02f";
        objectArray[8] = "\u0017FYEnX>\u007fE_l\u0004$kU\\'\u0015#xS\u0019z\u00138~_YnX\u001foBC`\u0018+1";
        objectArray[9] = "G`Km\u001a(LoZ\"{&Gd^x";
        objectArray[10] = "j\u0019k\"L\u001fh\u0015gB\u027e`7R&{P\u00031\u0002i 7";
        objectArray[11] = "\u007fHD]\u0005{+\\\u0010Cf\u01b2F\u0011JM](w\u0016DI\u001a\u0018";
        objectArray[12] = "Zgv\u0016wf\u000es\"\b\u0014oc9'Vlu\u0005<u\t\u007f\u0005Y=$\u0013dc\\o{\u0000\u0014";
        objectArray[13] = "^)\"Z\nI\u001elp^{\u01cee-;Z\u001aG\u001ez8G\u0000*Y\u007f9\u001cC\u001aT}$H{";
        objectArray[14] = "\u000f\u0007R9T:\r\u000b^Y\u0572ERL\u001f`H&T\u001cP;/y\u0005\u000f\u001fa\u001ft\u0007\u0012KY";
        objectArray[15] = "kV7Y9p+\u0013e]H\u03c8PR.Y)~+\u0005-D3\u0013";
        objectArray[16] = ")7\u0005R\u0015A}#QLv\u0461\u0010n\u000bBM\u0012!i\u0005F\n\",:\u0012\u0010N\u0012!8\u000fDv";
        Object[] objectArray2 = objectArray;
        objectArray[17] = ",6&e_\u0000x\"r{<\u0257\u0015i3a]\u000en>0|G";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventCancellable.e(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                EventCancellable.g[n] = clazz = Class.forName(j[n]);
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
        Field field = EventCancellable.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventCancellable.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventCancellable.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = EventCancellable.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventCancellable.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventCancellable.c(clazz3, string2, clazz2)) != null) {
                    EventCancellable.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventCancellable.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventCancellable.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventCancellable.f(636458275615090L, 0L);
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
        Method method = EventCancellable.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventCancellable.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventCancellable.e(l, l2);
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
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventCancellable.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventCancellable.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventCancellable.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventCancellable.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventCancellable.f(636458275615090L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventCancellable.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventCancellable.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventCancellable.f(636458275615090L, 0L);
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
            if (c == '\u00eb' || c == 'A' || c == '\u00a4' || c == '\u00e3') {
                field = EventCancellable.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventCancellable.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'F' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventCancellable.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/event/type/EventCancellable" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventCancellable.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

