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
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity
extends EventCancellable {
    private final double field402;
    private final float decode2;
    private final class_4587 field508;
    private final float string43;
    private final class_1297 string132;
    private final double field295;
    private final double field375;
    private final class_10017 field322;
    private class_11659 field401;
    private final int field210;
    private boolean o;
    private static final long a = RusherhackImpl47.a(4442955109164122932L, -4804037528311631223L, MethodHandles.lookup().lookupClass()).a(73113032165551L);
    private static final Object[] b = new Object[32];
    private static final String[] e = new String[32];

    public float getRotationYaw() {
        long l = a ^ 0x25523E105484L;
        return this.decode2;
    }

    public double getZ() {
        long l = a ^ 0x4195968586E0L;
        return this.field295;
    }

    public double getX() {
        long l = a ^ 0x31C51CD661C1L;
        return this.field402;
    }

    public class_4587 getMatrixStack() {
        long l = a ^ 0x4881AD6B0F44L;
        return this.field508;
    }

    public double getY() {
        long l = a ^ 0x47849B7C405L;
        return this.field375;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public void setNodeCollector(class_11659 object) {
        long l = a ^ 0x49184536C40FL;
        EventRenderEntity eventRenderEntity = object2;
        Object object2 = object;
        object = eventRenderEntity;
        ((EventRenderEntity)object).field401 = object2;
    }

    public int getPackedLight() {
        long l = a ^ 0x24DCD2A06528L;
        return this.field210;
    }

    public class_10017 getRenderState() {
        long l = a ^ 0x75988CED9349L;
        return this.field322;
    }

    public void setRenderModel(boolean bl) {
        long l = a ^ 0x3C8DC36F6560L;
        boolean bl2 = bl;
        EventRenderEntity eventRenderEntity = this;
        eventRenderEntity.o = bl2;
    }

    public EventRenderEntity(class_1297 class_12972, class_10017 class_100172, double d, double d2, double d3, float f, float f2, class_4587 class_45872, class_11659 class_116592, int n) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x7F581C3CD4F4L;
                    int n2 = n;
                    EventRenderEntity eventRenderEntity = this;
                    int[] nArray = EventRender.invoke100();
                    EventRenderEntity eventRenderEntity2 = eventRenderEntity;
                    EventRenderEntity eventRenderEntity3 = eventRenderEntity;
                    EventRenderEntity eventRenderEntity4 = eventRenderEntity;
                    EventRenderEntity eventRenderEntity5 = eventRenderEntity;
                    EventRenderEntity eventRenderEntity6 = eventRenderEntity;
                    eventRenderEntity.o = (3 & 5) != 0;
                    eventRenderEntity6.string132 = class_12972;
                    eventRenderEntity6.field322 = class_100172;
                    eventRenderEntity5.field402 = d;
                    eventRenderEntity5.field375 = d2;
                    eventRenderEntity4.field295 = d3;
                    eventRenderEntity4.decode2 = f;
                    eventRenderEntity3.string43 = f2;
                    eventRenderEntity3.field508 = class_45872;
                    eventRenderEntity2.field401 = class_116592;
                    eventRenderEntity2.field210 = n2;
                    int[] nArray2 = nArray;
                    try {
                        try {
                            if (nArray2 == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventRenderEntity.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventRenderEntity.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public class_11659 getNodeCollector() {
        long l = a ^ 0xBD03672E4ECL;
        return this.field401;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x5F2AA10155B3L;
        return Stage.PRE;
    }

    public boolean shouldRenderModel() {
        long l = a ^ 0x579C60186156L;
        return this.o;
    }

    public class_1297 getEntity() {
        long l = a ^ 0x71B14C86B772L;
        return this.string132;
    }

    public float getPartialTicks() {
        long l = a ^ 0x75B3937AEE0AL;
        return this.string43;
    }

    static {
        EventRenderEntity.c();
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
            case 0 -> 27;
            case 1 -> 37;
            case 2 -> 29;
            case 3 -> 55;
            case 4 -> 15;
            case 5 -> 12;
            case 6 -> 56;
            case 7 -> 20;
            case 8 -> 38;
            case 9 -> 11;
            case 10 -> 46;
            case 11 -> 31;
            case 12 -> 51;
            case 13 -> 49;
            case 14 -> 23;
            case 15 -> 7;
            case 16 -> 17;
            case 17 -> 26;
            case 18 -> 14;
            case 19 -> 32;
            case 20 -> 42;
            case 21 -> 9;
            case 22 -> 30;
            case 23 -> 52;
            case 24 -> 4;
            case 25 -> 61;
            case 26 -> 45;
            case 27 -> 1;
            case 28 -> 28;
            case 29 -> 24;
            case 30 -> 19;
            case 31 -> 53;
            case 32 -> 39;
            case 33 -> 62;
            case 34 -> 50;
            case 35 -> 13;
            case 36 -> 59;
            case 37 -> 6;
            case 38 -> 3;
            case 39 -> 63;
            case 40 -> 16;
            case 41 -> 41;
            case 42 -> 57;
            case 43 -> 60;
            case 44 -> 36;
            case 45 -> 8;
            case 46 -> 10;
            case 47 -> 0;
            case 48 -> 22;
            case 49 -> 35;
            case 50 -> 2;
            case 51 -> 33;
            case 52 -> 40;
            case 53 -> 18;
            case 54 -> 43;
            case 55 -> 5;
            case 56 -> 25;
            case 57 -> 47;
            case 58 -> 58;
            case 59 -> 44;
            case 60 -> 34;
            case 61 -> 48;
            case 62 -> 21;
            default -> 54;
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
        EventRenderEntity.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "`\u0014\nO>\u0002|\u000e\b\u0013$\u0016l\rC\u0002 \u001ej\b\u0019O-\u0007fH\b\u0017)\u0019{\u0015C\u0013)\u0019k\u0003\u001fO\t\u0001j\b\u00193)\u0019k\u0003\u001f$\"\u0003f\u0012\u0014";
        objectArray[1] = Boolean.TYPE;
        EventRenderEntity.e[1] = "java/lang/Boolean";
        objectArray[2] = "\u00131k9\u0012o\u00131|e\u001e`\tz|{\u001eu\u000e\u000b.'O7J";
        objectArray[3] = Float.TYPE;
        EventRenderEntity.e[3] = "java/lang/Float";
        objectArray[4] = Double.TYPE;
        EventRenderEntity.e[4] = "java/lang/Double";
        objectArray[5] = "+]`\u0018z@+]wDvO1\u0016wZvZ6g%\u0007!\u001c|";
        objectArray[6] = "NUBu8xRO@)\"lBL\u000b8%\u007fD\t@-/cU\tV/+jD\tv/+jD";
        objectArray[7] = "Oi*z~8Ss(&d,Cpc7c?E5>1x9Iu*z_(To$:k";
        objectArray[8] = "b\u0006%McUb\u00062\u0011oZxM2\u000foO\u007f<`V?";
        objectArray[9] = "M\"_(17Q8]t+#A;\u0016e/+G>L(\"2K~]p&,V#\u0016t&,F5J(\u00064G>LT&,F5J";
        objectArray[10] = "i\u0019";
        objectArray[11] = Void.TYPE;
        EventRenderEntity.e[11] = "java/lang/Void";
        objectArray[12] = "\u0007Z,9Y,\u0007Z;eU#\u001d\u0011;{U6\u001a`l\"\fr";
        objectArray[13] = "(1xi/ (1o5#/2zo+#:5\u000b=u{~";
        objectArray[14] = Integer.TYPE;
        EventRenderEntity.e[14] = "java/lang/Integer";
        objectArray[15] = "Oor\u0007ZmD`cH;cOkg\u0012";
        objectArray[16] = "l\u0004\u001cWD<#\u0004\\V$\u0506QS\\S_j;\u0014Q\u0017Z\u0007";
        objectArray[17] = "b\u0001@\u0013A\u001f:\u0016[x\u020c$>\u0016@\u0000\u0018D<[\u0004\u0006";
        objectArray[18] = "*-\"\u0010x\br:9{\u03fb3v:\"\u0003!Stwf\u0005";
        objectArray[19] = "8x\u000eWu:`o\u0015<\u03a0\u0001en\bRr>et\u0001A";
        objectArray[20] = "\u0015&\u000700FM1\u001c[\u03e6}I1\u0007#i\u001dK|C%";
        objectArray[21] = "\u0007\u0011\u000eX\u0011^\u0006MMMmta06\u0016\u0001\u0014I\u0001D\u0017]W\\";
        objectArray[22] = "4\u0012\u0011R=,l\u0005\n9\u01b4\u0017hDRH:z2M\u0005\t";
        objectArray[23] = "q@m]\u0004:)Wv6_\u0001.\u001bnMUki\u0016*H";
        objectArray[24] = "5Rp1dsmEkZ1HnKk\";-n\b03Xu,Qv9=uo\ngZ";
        objectArray[25] = "Q\u0002R\tq\r\u0016P\u0010[@\u044aoTJSyL^\rF\u0001z<";
        objectArray[26] = "D\\\t}\fA\u001cK\u0012\u0016\u04a6z\u0012D\u0007/Z\u0004A\u0007\u001do";
        objectArray[27] = "\u0006Wzx\n*^@a\u0013\u0299\u0011Y\\o.[,[\tc\u007f";
        objectArray[28] = "\u000b]\u0015\u001ey\u0018SJ\u000eu\u01bc#\u0004\u0006\rO:\u0019\u0003\u0001\u0002\u0014";
        objectArray[29] = "\u0012xE\u001f\tX]x\u0005\u001ei\u0187//\u0005\u001b\u0012\u000eEh\b_\u0017c\u0010kCY\u0019\r^+_Wi";
        objectArray[30] = "s&K\u0000\u000e|+1Pk\u0174G/p\b\u001a\t*uy_[";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "t34\u0014;Z,$/\u007f\u04c0a#4#\u0012j\nj0$\u0012";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderEntity.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderEntity.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventRenderEntity.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderEntity.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRenderEntity.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderEntity.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderEntity.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderEntity.e(clazz3, string2, clazz2)) != null) {
                    EventRenderEntity.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderEntity.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderEntity.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderEntity.j(1071143178062498L, 0L);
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
        Method method = EventRenderEntity.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderEntity.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRenderEntity.i(l, l2);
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
                clazz3 = EventRenderEntity.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderEntity.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderEntity.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderEntity.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderEntity.j(1071143178062498L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderEntity.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderEntity.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderEntity.j(1071143178062498L, 0L);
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
            if (c == '\u00e6' || c == 'I' || c == '\u00a4' || c == 'q') {
                field = EventRenderEntity.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderEntity.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderEntity.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderEntity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderEntity.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

