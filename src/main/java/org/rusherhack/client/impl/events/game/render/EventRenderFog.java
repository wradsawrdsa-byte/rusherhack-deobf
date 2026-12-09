/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_758;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl11;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderFog
extends Event {
    private float field278;
    private float field60;
    private float field409;
    private float field452;
    private float decrypt9;
    private float field465;
    private float field183;
    private float field309;
    private float field128;
    private float field316;
    private final class_758.class_4596 string87;
    private static final long a = RusherhackImpl47.a(8413097274806148480L, -4723598881331003125L, MethodHandles.lookup().lookupClass()).a(99406353097443L);
    private static final Object[] b = new Object[25];
    private static final String[] d = new String[25];

    public float getSkyEnd() {
        long l = a ^ 0x3E0DAE17D50DL;
        return this.field128;
    }

    public float getEnvironmentalStart() {
        long l = a ^ 0x3FBA6A739618L;
        return this.field465;
    }

    public float getRed() {
        long l = a ^ 0x40947BE453E3L;
        return this.field452;
    }

    public float getRenderDistanceStart() {
        long l = a ^ 0x71F26ADA2855L;
        return this.field316;
    }

    public float field588() {
        long l = a ^ 0x2C6987F2F4A7L;
        return this.field465;
    }

    public void field284(float f) {
        long l = a ^ 0x5022DECDCA7EL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field128 = f2;
    }

    public float getGreen() {
        long l = a ^ 0x56E4AD2E81EBL;
        return this.field409;
    }

    public float getAlpha() {
        long l = a ^ 0x4D1E5A0F07F1L;
        return this.field60;
    }

    public void field432(float f) {
        long l = a ^ 0x387E10E65B3CL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field60 = f2;
    }

    public void field185(float f) {
        long l = a ^ 0x1954678C1C72L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field452 = f2;
    }

    public class_758.class_4596 u() {
        long l = a ^ 0x624940983417L;
        return this.string87;
    }

    public void field74(float f) {
        long l = a ^ 0x10DA48101601L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field409 = f2;
    }

    public void field541(float f) {
        EventRenderFog eventRenderFog;
        long l = a ^ 0x11EFD3A5D3ACL;
        float f2 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog.field183 = f2;
        eventRenderFog.decrypt9 = f2;
        eventRenderFog2.field128 = eventRenderFog.decrypt9;
        eventRenderFog2.field278 = f2;
    }

    public void field93(float f) {
        long l = a ^ 0x3D5E5392E720L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field183 = f2;
    }

    public float getRenderDistanceEnd() {
        long l = a ^ 0x29A8830DC189L;
        return this.decrypt9;
    }

    public void field101(float f) {
        long l = a ^ 0x5F8BA1CFB3AL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.decrypt9 = f2;
    }

    public float getBlue() {
        long l = a ^ 0x15F89FD0E707L;
        return this.field309;
    }

    public float field369() {
        long l = a ^ 0x2336597B446FL;
        return this.field183;
    }

    public void field119(float f) {
        long l = a ^ 0x9EE4ED935B2L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field309 = f2;
    }

    public float getEnvironmentalEnd() {
        long l = a ^ 0x51B84BAD0BD6L;
        return this.field183;
    }

    public float getCloudEnd() {
        long l = a ^ 0x4A92CCD5670BL;
        return this.field278;
    }

    public EventRenderFog(class_758.class_4596 class_45962, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0xAC7F9374B55L;
                    float f11 = f10;
                    EventRenderFog eventRenderFog = this;
                    String[] stringArray = EventCancellableImpl11.invoke5();
                    EventRenderFog eventRenderFog2 = eventRenderFog;
                    EventRenderFog eventRenderFog3 = eventRenderFog;
                    EventRenderFog eventRenderFog4 = eventRenderFog;
                    EventRenderFog eventRenderFog5 = eventRenderFog;
                    EventRenderFog eventRenderFog6 = eventRenderFog;
                    eventRenderFog.string87 = class_45962;
                    eventRenderFog6.field465 = f;
                    eventRenderFog6.field183 = f2;
                    eventRenderFog5.field316 = f3;
                    eventRenderFog5.decrypt9 = f4;
                    eventRenderFog4.field128 = f5;
                    eventRenderFog4.field278 = f6;
                    eventRenderFog3.field452 = f7;
                    eventRenderFog3.field409 = f8;
                    eventRenderFog2.field309 = f9;
                    eventRenderFog2.field60 = f11;
                    String[] stringArray2 = stringArray;
                    try {
                        try {
                            if (stringArray2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventRenderFog.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventRenderFog.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public void field198(float f) {
        long l = a ^ 0x184C36AA6E9DL;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field316 = f2;
    }

    public void field391(float f) {
        long l = a ^ 0x113505D3D5E1L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field278 = f2;
    }

    public void field583(float f) {
        long l = a ^ 0x488FE96DAC86L;
        float f2 = f;
        EventRenderFog eventRenderFog = this;
        eventRenderFog.field465 = f2;
    }

    public void field485(float f) {
        EventRenderFog eventRenderFog;
        long l = a ^ 0x3C3D0E15AAF7L;
        float f2 = f;
        EventRenderFog eventRenderFog2 = eventRenderFog = this;
        eventRenderFog2.field465 = f2;
        eventRenderFog2.field316 = f2;
    }

    static {
        EventRenderFog.b();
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
            case 0 -> 35;
            case 1 -> 7;
            case 2 -> 40;
            case 3 -> 18;
            case 4 -> 50;
            case 5 -> 5;
            case 6 -> 63;
            case 7 -> 43;
            case 8 -> 47;
            case 9 -> 45;
            case 10 -> 60;
            case 11 -> 34;
            case 12 -> 61;
            case 13 -> 58;
            case 14 -> 26;
            case 15 -> 4;
            case 16 -> 48;
            case 17 -> 21;
            case 18 -> 0;
            case 19 -> 62;
            case 20 -> 51;
            case 21 -> 28;
            case 22 -> 44;
            case 23 -> 52;
            case 24 -> 13;
            case 25 -> 39;
            case 26 -> 53;
            case 27 -> 32;
            case 28 -> 57;
            case 29 -> 9;
            case 30 -> 38;
            case 31 -> 42;
            case 32 -> 31;
            case 33 -> 15;
            case 34 -> 10;
            case 35 -> 54;
            case 36 -> 12;
            case 37 -> 27;
            case 38 -> 59;
            case 39 -> 33;
            case 40 -> 25;
            case 41 -> 29;
            case 42 -> 37;
            case 43 -> 8;
            case 44 -> 23;
            case 45 -> 19;
            case 46 -> 11;
            case 47 -> 46;
            case 48 -> 14;
            case 49 -> 56;
            case 50 -> 1;
            case 51 -> 17;
            case 52 -> 49;
            case 53 -> 6;
            case 54 -> 30;
            case 55 -> 55;
            case 56 -> 2;
            case 57 -> 20;
            case 58 -> 24;
            case 59 -> 22;
            case 60 -> 16;
            case 61 -> 3;
            case 62 -> 36;
            default -> 41;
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
        EventRenderFog.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "5{\u001a`Zx)a\u0018<@l9bS-Dd?g\t`A`*eS+^h4}\u000e`Ol7lS<Mc>l\u000f`m{?g\t\u001cMc>l\u000f\bGj";
        objectArray[1] = Float.TYPE;
        EventRenderFog.d[1] = "java/lang/Float";
        objectArray[2] = ")vw\"\u001d\u0014)v`~\u0011\u001b3=``\u0011\u000e4L49HY$\u007fb\u007f\u0003\"s&::";
        objectArray[3] = "NbRX\u0002\u0013RxP\u0004\u0018\u0007B{\u001b\u0015\u001f\u0014D>F\u0013\u0004\u0012H~RX#\u0003Ud\\\u0018\u0017";
        objectArray[4] = Boolean.TYPE;
        EventRenderFog.d[4] = "java/lang/Boolean";
        objectArray[5] = "\u001doqxGm\u001dof$Kb\u0007$f:Kw\u0000U4c\u001b";
        objectArray[6] = Void.TYPE;
        EventRenderFog.d[6] = "java/lang/Void";
        objectArray[7] = "jM(TwLvW*\bmXfTa\u0019iP`Q;TlTuSa\u001fs\\kK<TbXhZa\b`WaZ=T\u0273";
        objectArray[8] = "aiW:\u001d\"\u0014I\\5\fmiQO2\u0005$\u0001";
        objectArray[9] = "<E(|\u000bU7J93j[<A=i";
        objectArray[10] = "\u00121Ss\u0015\u0000BaI\u0011\u022ez\u0012h\u001bo\t\u001dQ=\u0018h";
        objectArray[11] = "r/\r\u000bvv\"\u007f\u0017i\u03c1\fr!\u001c\u0016#<z>\u0001U";
        objectArray[12] = "[xn\\/f\u000b(t>\u02d5\u001c[!&@3{\u0018t%G";
        objectArray[13] = "\u0007!\\Zi\u0010\u0007{\rU\u0019\u03ba=x\fZy\u000bP;[Rxa";
        objectArray[14] = "wtN\fj\u0014'$Tn\u03e7nw-\u0006\u0010v\t4x\u0005\u0017";
        objectArray[15] = "]JvJbv\r\u001al(\u0463\f]\u0013>V~k\u001eF=Q";
        objectArray[16] = "\b]=*tCX\r'H\u02829\b\u0004u6h^KQv1";
        objectArray[17] = "EEP/x1\u0015\u0015JM\u0455KE\u001c\u00183d,\u0006I\u001b4";
        objectArray[18] = "`}~Z\u001fR0-d8\u011c(`$6F\u0003O#q5A";
        objectArray[19] = "\u0010@Cr\u001cp@\u0010Y\u0010\u01b2\n\u0010\u0019\u000bn\u0000mSL\bi";
        objectArray[20] = "V;l\u000ep?\u0006kvl\u00e9EVb$\u0012l\"\u00157'\u0015";
        objectArray[21] = "qcT\u000e\"\u0014!3Nl'nsfW\u001d!\u0011t?I\u0011NU,pT\u00031RunXl";
        objectArray[22] = "_v5\bi[\u000f&/j\u0422!_/}\u0014uF\u001cz~\u0013";
        objectArray[23] = "\u000fx;\rM{\u000f\"j\u0002=\u01ee5!k\r]`Xb<\u0005\\\n\twf@\u0001pUez\u0004=";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "\u0006[XdhaFYZ#X\u00d6;\u0007J'2aIFY!7\u0002";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventRenderFog.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventRenderFog.b[n] = clazz = Class.forName(d[n]);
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
        Field field = EventRenderFog.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventRenderFog.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = EventRenderFog.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EventRenderFog.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventRenderFog.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventRenderFog.c(clazz3, string2, clazz2)) != null) {
                    EventRenderFog.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventRenderFog.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventRenderFog.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventRenderFog.f(651243512147052L, 0L);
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
        Method method = EventRenderFog.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventRenderFog.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = EventRenderFog.e(l, l2);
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
                clazz3 = EventRenderFog.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventRenderFog.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventRenderFog.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventRenderFog.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventRenderFog.f(651243512147052L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventRenderFog.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventRenderFog.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventRenderFog.f(651243512147052L, 0L);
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
            if (c == 'Q' || c == 'X' || c == '\u00e1' || c == '\u00e0') {
                field = EventRenderFog.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventRenderFog.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventRenderFog.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventRenderFog" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventRenderFog.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

