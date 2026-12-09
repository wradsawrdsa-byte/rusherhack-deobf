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
import net.minecraft.class_11954;
import net.minecraft.class_151;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderBlockEntity
extends EventCancellable {
    private final boolean invoke11;
    private final float field487;
    private class_11659 field128;
    private final int invoke58;
    private final class_11954 field472;
    private final class_4587 field48;
    private final class_2586 field105;
    private static final long a = RusherhackImpl47.a(8807861200564414705L, 8238400764244684173L, MethodHandles.lookup().lookupClass()).a(281203437748771L);
    private static final Object[] b = new Object[28];
    private static final String[] e = new String[28];

    public int getPackedLight() {
        long l = a ^ 0x2935B5EA1818L;
        return this.invoke58;
    }

    public boolean isWorldRender() {
        long l = a ^ 0x5BE8A4DEF40L;
        return this.invoke11;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public void setNodeCollector(class_11659 object) {
        long l = a ^ 0x1EB7A473E4B7L;
        EventRenderBlockEntity eventRenderBlockEntity = object2;
        Object object2 = object;
        object = eventRenderBlockEntity;
        ((EventRenderBlockEntity)object).field128 = object2;
    }

    public class_11954 getRenderState() {
        long l = a ^ 0x4D6EEA8289E7L;
        return this.field472;
    }

    public class_2586 getBlockEntity() {
        long l = a ^ 0x7CF56B1BADC5L;
        return this.field105;
    }

    public class_11659 getNodeCollector() {
        long l = a ^ 0x4C74A0C2383BL;
        return this.field128;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x77C780558D60L;
        return Stage.PRE;
    }

    public class_4587 getPoseStack() {
        long l = a ^ 0x437F501CF6E5L;
        return this.field48;
    }

    public float getPartialTicks() {
        long l = a ^ 0x4950BC0C06C7L;
        return this.field487;
    }

    public EventRenderBlockEntity(class_2586 class_25862, class_11954 class_119542, float f, class_4587 class_45872, class_11659 class_116592, int n, boolean bl) {
        long l = a ^ 0x5B064EA8041CL;
        boolean bl2 = bl;
        EventRenderBlockEntity eventRenderBlockEntity = this;
        int[] nArray = EventRender.invoke100();
        EventRenderBlockEntity eventRenderBlockEntity2 = eventRenderBlockEntity;
        EventRenderBlockEntity eventRenderBlockEntity3 = eventRenderBlockEntity;
        EventRenderBlockEntity eventRenderBlockEntity4 = eventRenderBlockEntity;
        eventRenderBlockEntity.field105 = class_25862;
        eventRenderBlockEntity4.field472 = class_119542;
        eventRenderBlockEntity4.field487 = f;
        eventRenderBlockEntity3.field48 = class_45872;
        eventRenderBlockEntity3.field128 = class_116592;
        eventRenderBlockEntity2.invoke58 = n;
        eventRenderBlockEntity2.invoke11 = bl2;
        int[] nArray2 = nArray;
        try {
            if (Setting.string140()) {
                EventRenderBlockEntity.c("\u00ec", (Object)new int[2], (long)-3191776338313105587L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw EventRenderBlockEntity.a(class_1512);
        }
    }

    static {
        EventRenderBlockEntity.c();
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
            case 0 -> 16;
            case 1 -> 37;
            case 2 -> 2;
            case 3 -> 11;
            case 4 -> 21;
            case 5 -> 5;
            case 6 -> 9;
            case 7 -> 44;
            case 8 -> 4;
            case 9 -> 28;
            case 10 -> 48;
            case 11 -> 59;
            case 12 -> 57;
            case 13 -> 35;
            case 14 -> 6;
            case 15 -> 18;
            case 16 -> 62;
            case 17 -> 36;
            case 18 -> 63;
            case 19 -> 22;
            case 20 -> 54;
            case 21 -> 38;
            case 22 -> 43;
            case 23 -> 29;
            case 24 -> 60;
            case 25 -> 15;
            case 26 -> 26;
            case 27 -> 61;
            case 28 -> 34;
            case 29 -> 24;
            case 30 -> 8;
            case 31 -> 10;
            case 32 -> 27;
            case 33 -> 39;
            case 34 -> 19;
            case 35 -> 13;
            case 36 -> 20;
            case 37 -> 1;
            case 38 -> 32;
            case 39 -> 12;
            case 40 -> 51;
            case 41 -> 33;
            case 42 -> 25;
            case 43 -> 7;
            case 44 -> 47;
            case 45 -> 0;
            case 46 -> 49;
            case 47 -> 53;
            case 48 -> 46;
            case 49 -> 55;
            case 50 -> 14;
            case 51 -> 3;
            case 52 -> 52;
            case 53 -> 41;
            case 54 -> 40;
            case 55 -> 23;
            case 56 -> 50;
            case 57 -> 58;
            case 58 -> 56;
            case 59 -> 17;
            case 60 -> 42;
            case 61 -> 45;
            case 62 -> 31;
            default -> 30;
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
        EventRenderBlockEntity.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "%\u000bVj/\b9\u0011T65\u001c)\u0012\u001f'2\u000f/WT28\u0013>WB0<\u001a/Wb0<\u001a/";
        objectArray[1] = "\u0007.$ [@\u001b4&|AT\u000b7mmE\\\r27 HE\u0001r&xL[\u001c/m|L[\f91 lC\r27\\L[\f91LEZ\u000b7\u0006`]\\\u001c%";
        objectArray[2] = Boolean.TYPE;
        EventRenderBlockEntity.e[2] = "java/lang/Boolean";
        objectArray[3] = "l4b{MXp.`'WL`-+6P_fhv0KYj(b{lHw2l;X";
        objectArray[4] = "\u00184!\u0017~\u0007\u0004.#Kd\u0013\u0014-hZ`\u001b\u0012(2\u0017m\u0002\u001eh#Oi\u001c\u00035hKi\u001c\u0013#4\u0017I\u0004\u0012(2ki\u001c\u0013#4";
        objectArray[5] = "51";
        objectArray[6] = Void.TYPE;
        EventRenderBlockEntity.e[6] = "java/lang/Void";
        objectArray[7] = "\u0015-[n]9\u0015-L2Q6\u000ffL,Q#\b\u0017\u001eq\u0006eB";
        objectArray[8] = "^a";
        objectArray[9] = "2@\b@aK2@\u001f\u001cmD(\u000b\u001f\u0002mQ/zM[=";
        objectArray[10] = "fBB\u0001\u0003\u0016fBU]\u000f\u0019|\tUC\u000f\f{x\u0004\u001aVI";
        objectArray[11] = Integer.TYPE;
        EventRenderBlockEntity.e[11] = "java/lang/Integer";
        objectArray[12] = Float.TYPE;
        EventRenderBlockEntity.e[12] = "java/lang/Float";
        objectArray[13] = "B\u001f\"\u001a\u0016YB\u001f5F\u001aVXT5X\u001aC_%b\u0001C\u0007";
        objectArray[14] = "dk\u0014x<\rdk\u0003$0\u0002~ \u0003:0\u0017yQQghQ>";
        objectArray[15] = "=#\u0012Qdk6,\u0003\u001e\u0005e='\u0007D";
        objectArray[16] = "\b\u0005\u0003{+\u0011V\u001f^0F\u05772Z\u0002w;HL\u0018\u001c{\u007fv";
        objectArray[17] = "#cmB\u0016\u001cp.z\u0011p\u0089\u001aep\u000e\rCd'n\u0002I";
        objectArray[18] = "TG{\u0001W\n\u0007\nlR1\u0002mFmA_\u0012Q\u001fdBJkS\u0015q^HW\n\u001crK1";
        objectArray[19] = "}Mg \u0010M.\u0000psv\u0470D\u001b&\u007f\u0014U<\u0011nr\u0010";
        objectArray[20] = "eNHD?Y6\u0003_\u0017Y\u00dc\\@\t\u000e)V$\u0014\u000bD6";
        objectArray[21] = "\u00064\u001b&P\u0005\u0019i\t\u00162b+\u000e\u0005,\u0014\b\\3\u001aq\u0006";
        objectArray[22] = "wD-\u00033h$\t:PU\u0144ND2Q0e6E7Nm";
        objectArray[23] = "%^<\u0018ad}B!\u0013Y\u042b\u001f\u0019=\u0015$9n^,G6\\#B$J`-eH9\u0012Y";
        objectArray[24] = "`9H\u001c\u001613t_Op\u0233Y6ZA\u001e*!:R_\u0002";
        objectArray[25] = "\u0016X5\u0006\f\u0002E\u0015\"Uj\u0404/W1O\u0015\u0003U_5^\u0000";
        objectArray[26] = "6\u001fP\t>peRGZX\u017e\u000f\u001d\u0011E<-oC\u0015\u0004i";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "J`YDs\u0015\u0012|DOK\u045bp'XI6H\u0001`I\u001b$-";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderBlockEntity.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderBlockEntity.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventRenderBlockEntity.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderBlockEntity.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventRenderBlockEntity.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderBlockEntity.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderBlockEntity.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderBlockEntity.e(clazz3, string2, clazz2)) != null) {
                    EventRenderBlockEntity.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderBlockEntity.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderBlockEntity.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderBlockEntity.j(1077550146550192L, 0L);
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
        Method method = EventRenderBlockEntity.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderBlockEntity.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventRenderBlockEntity.i(l, l2);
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
                clazz3 = EventRenderBlockEntity.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderBlockEntity.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderBlockEntity.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderBlockEntity.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderBlockEntity.j(1077550146550192L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderBlockEntity.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderBlockEntity.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderBlockEntity.j(1077550146550192L, 0L);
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
            if (c == 'L' || c == 't' || c == '\u00e3' || c == '\u00c3') {
                field = EventRenderBlockEntity.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderBlockEntity.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderBlockEntity.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderBlockEntity" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderBlockEntity.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

