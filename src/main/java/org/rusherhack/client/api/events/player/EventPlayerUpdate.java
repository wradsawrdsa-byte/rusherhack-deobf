/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerUpdate
extends EventCancellable {
    private double field339;
    private float field403;
    private double field400;
    private boolean field514;
    private final class_746 field225;
    private float string136;
    private boolean field428;
    private double method42;
    private static final long a = RusherhackImpl47.a(1413612735870597274L, 6723151121491758463L, MethodHandles.lookup().lookupClass()).a(260379729681122L);
    private static final Object[] b = new Object[34];
    private static final String[] e = new String[34];

    public double getZ() {
        long l = a ^ 0x2E60DF96C902L;
        return this.field400;
    }

    public void setOnGround(boolean bl) {
        long l = a ^ 0x3D41B404BC7L;
        boolean bl2 = bl;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.field428 = bl2;
    }

    public void setZ(double d) {
        long l = a ^ 0x2FE92E1CE162L;
        this.field400 = d;
    }

    public void setHorizontalCollision(boolean bl) {
        long l = a ^ 0x7834917EC6C2L;
        boolean bl2 = bl;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.field514 = bl2;
    }

    public float getPitch() {
        long l = a ^ 0x385E52FC539BL;
        return this.string136;
    }

    public void setYaw(float f) {
        long l = a ^ 0x3398C51A2B44L;
        float f2 = f;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.field403 = f2;
    }

    public void setY(double d) {
        long l = a ^ 0x59B3E2D8486BL;
        this.method42 = d;
    }

    public float getYaw() {
        long l = a ^ 0x4E4EAD49DECFL;
        return this.field403;
    }

    public double getX() {
        long l = a ^ 0x28340F39C0CFL;
        return this.field339;
    }

    public void setPitch(float f) {
        long l = a ^ 0x60C08F79B50CL;
        float f2 = f;
        EventPlayerUpdate eventPlayerUpdate = this;
        eventPlayerUpdate.string136 = f2;
    }

    public EventPlayerUpdate(class_746 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x192466973377L;
                    EventPlayerUpdate eventPlayerUpdate = object2;
                    Object object2 = object;
                    object = eventPlayerUpdate;
                    Object object3 = object;
                    Object object4 = object2;
                    Object object5 = object;
                    ((EventPlayerUpdate)object5).field225 = object2;
                    class_243 class_2432 = ((class_1297)object4).method_73189();
                    ((EventPlayerUpdate)object5).field403 = ((class_1297)object4).method_36454();
                    ((EventPlayerUpdate)object3).string136 = ((class_1297)object2).method_36455();
                    ((EventPlayerUpdate)object3).field339 = class_2432.field_1352;
                    ((EventPlayerUpdate)object3).method42 = class_2432.field_1351;
                    ((EventPlayerUpdate)object3).field400 = class_2432.field_1350;
                    ((EventPlayerUpdate)object3).field428 = ((class_1297)object2).method_24828();
                    ((EventPlayerUpdate)object3).field514 = ((class_1297)object2).field_5976;
                    String string = EventMove.invoke6();
                    try {
                        try {
                            if (string == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventPlayerUpdate.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventPlayerUpdate.a(class_1513);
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

    public boolean isOnGround() {
        long l = a ^ 0x3D6CDB2808B2L;
        return this.field428;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x4A028F2DB650L;
        return Stage.PRE;
    }

    public class_746 getPlayer() {
        long l = a ^ 0x7388B3D1192FL;
        return this.field225;
    }

    public void setX(double d) {
        long l = a ^ 0x3242941675A7L;
        this.field339 = d;
    }

    public double getY() {
        long l = a ^ 0x68F5A992B077L;
        return this.method42;
    }

    public boolean getHorizontalCollision() {
        long l = a ^ 0x66F328284FCCL;
        return this.field514;
    }

    static {
        EventPlayerUpdate.c();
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
            case 0 -> 49;
            case 1 -> 41;
            case 2 -> 47;
            case 3 -> 55;
            case 4 -> 38;
            case 5 -> 62;
            case 6 -> 63;
            case 7 -> 0;
            case 8 -> 18;
            case 9 -> 34;
            case 10 -> 54;
            case 11 -> 8;
            case 12 -> 25;
            case 13 -> 30;
            case 14 -> 11;
            case 15 -> 24;
            case 16 -> 46;
            case 17 -> 60;
            case 18 -> 28;
            case 19 -> 43;
            case 20 -> 5;
            case 21 -> 1;
            case 22 -> 19;
            case 23 -> 31;
            case 24 -> 61;
            case 25 -> 10;
            case 26 -> 36;
            case 27 -> 37;
            case 28 -> 56;
            case 29 -> 4;
            case 30 -> 32;
            case 31 -> 58;
            case 32 -> 16;
            case 33 -> 27;
            case 34 -> 23;
            case 35 -> 15;
            case 36 -> 52;
            case 37 -> 50;
            case 38 -> 40;
            case 39 -> 42;
            case 40 -> 45;
            case 41 -> 3;
            case 42 -> 2;
            case 43 -> 51;
            case 44 -> 17;
            case 45 -> 13;
            case 46 -> 57;
            case 47 -> 21;
            case 48 -> 7;
            case 49 -> 35;
            case 50 -> 26;
            case 51 -> 39;
            case 52 -> 22;
            case 53 -> 33;
            case 54 -> 9;
            case 55 -> 59;
            case 56 -> 14;
            case 57 -> 53;
            case 58 -> 29;
            case 59 -> 20;
            case 60 -> 44;
            case 61 -> 12;
            case 62 -> 6;
            default -> 48;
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
        EventPlayerUpdate.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "bv'\u0005\u0006B~l%Y\u001cVnonH\u0018^hj4\u0005\u0015Gd*%]\u0011Yywn[\u0018Vta2\u00051Ahj4{\u0018Vta2~\u0004Slp%";
        objectArray[1] = Float.TYPE;
        EventPlayerUpdate.e[1] = "java/lang/Float";
        objectArray[2] = "*qU&p.*qBz|!0:Bd|47K\u0016<+";
        objectArray[3] = Double.TYPE;
        EventPlayerUpdate.e[3] = "java/lang/Double";
        objectArray[4] = "s\u000b%\u0015\u0001\u0017s\u000b2I\r\u0018i@2W\r\rn1`\u000e]";
        objectArray[5] = "i\b)cv\u0001u\u0012+?l\u0015e\u0011`.k\u0006cT=(p\u0000o\u0014)cW\u0011r\u000e'#c";
        objectArray[6] = Boolean.TYPE;
        EventPlayerUpdate.e[6] = "java/lang/Boolean";
        objectArray[7] = "`yl\\-\u001d`y{\u0000!\u0012z2{\u001e!\u0007}C*Fs";
        objectArray[8] = ")\u00183N@\u00025\u00021\u0012Z\u0016%\u0001z\u0003^\u001e#\u0004 NS\u0007/D1\u0016W\u00192\u0019z\u0010^\u0016?\u000f&Nw\u0001#\u0004 -]\u0001#";
        objectArray[9] = "s\u0016rF\u0004%x\u0019c\ty=k\u001ej@";
        objectArray[10] = Void.TYPE;
        EventPlayerUpdate.e[10] = "java/lang/Void";
        objectArray[11] = "%\u001dalyq9\u0007c0ce)\u0004(!dv/Ac4nj>Au6jc/AU6jc/";
        objectArray[12] = "<o2E\u001dN7`#\n|@<k'P";
        objectArray[13] = "\"BB\u0007Sk=HX{\u0317\u0015x@Z\u001b\u0002-8^\u0017J";
        objectArray[14] = "TBpY\u001b\fKHj%Ir\u000eTm\u001b]\u0012KHh_ HOV*X@\rSSn%";
        objectArray[15] = "8rX@\u0015+eyP\u001e%\u051b\u0003?\n\u0007I|il\r\u001cG\u001a";
        objectArray[16] = "\u001d\u000e9\u000bA(\u0002\u0004#w\u0275VD\u00079\u001e\u00003D\u0006l\u0011";
        objectArray[17] = "E\u0006\u001aK&'Z\f\u00007\u04e6Y]S\u0001Nm<\u001eRB";
        objectArray[18] = "uDVp)Ex\u000bR\"\u0019B)\u0018]\u007fN\u0015sH\u0003\u0013#C4\u0015S+c]yD";
        objectArray[19] = "@@A3ME\u001bW\u0002r?\"%t9wF\u0002\u0004K\u0006,QAE";
        objectArray[20] = "\b\"BS<\bRb\u001fSG\u00a16\"M\u0005w\u001eSnS\u0004\u007ft";
        objectArray[21] = "h:,E(\th;yJR\u000203,@\u0005Q`av,nS(2.F=T3<";
        objectArray[22] = "\u007f,.Mo}\u007f-{B\u0015}+4*CyO}vv\u0019(\u0018>p5]e}}qv$";
        objectArray[23] = "P\n<O\u0013<P\u000bi@i<\u0004\u00128A\u0005\u000eSRh\u001cYYUQ!J\u000f3\u0006V:Di";
        objectArray[24] = "N%\u0001!R(Q/\u001b]\u0469V\u0012w\u001c1\u000f<Ap\u0007?";
        objectArray[25] = "fg.`c*ff{o\u0019*2\u007f*nu\u0018d=v4%O';5pi*d:v\t";
        objectArray[26] = "iX0)vjvR*U\u039b\u00143Z(5',sDed";
        objectArray[27] = "\bC0hdk\u0017I*\u0014\u04ff\u0015T\u0011-x9\u007f\u0007\u00166v";
        objectArray[28] = "_*\u001bSd@@ \u0001/\u0460>\u0005(\u0003O5\u0006E6N\u001e";
        objectArray[29] = "JA_\u0016W\u001d\u0017JWHg\u01c8q\f\rQ\u000bJ\u001b_\nJ\u0005,NYWU\u0000U\u001e^LWg";
        objectArray[30] = "mqT5lc`>Pg\\d1-_:\u000b3k}\u0002Vfe, Qn&{aq";
        objectArray[31] = "\u001b\\^~)&\u001b]\u000bqS&ODZp?\u0014\u001d\u0003\u0003'bC\u001f\tUtc*\u0012FQ&S";
        objectArray[32] = "qiSw,`|&W%\u001cg-5XxK0we\u0004\u0014&f08V,fx}i";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "var\ro\u0007ikhq\u03bfyn4i\b$\u001c-5*";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventPlayerUpdate.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                EventPlayerUpdate.b[n] = clazz = Class.forName(e[n]);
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
        Field field = EventPlayerUpdate.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventPlayerUpdate.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventPlayerUpdate.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPlayerUpdate.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPlayerUpdate.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPlayerUpdate.e(clazz3, string2, clazz2)) != null) {
                    EventPlayerUpdate.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPlayerUpdate.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPlayerUpdate.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPlayerUpdate.j(888836223055064L, 0L);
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
        Method method = EventPlayerUpdate.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventPlayerUpdate.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventPlayerUpdate.i(l, l2);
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
                clazz3 = EventPlayerUpdate.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPlayerUpdate.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPlayerUpdate.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPlayerUpdate.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPlayerUpdate.j(888836223055064L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPlayerUpdate.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPlayerUpdate.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPlayerUpdate.j(888836223055064L, 0L);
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
            if (c == '\u00f1' || c == 'h' || c == 'X' || c == '\u00ca') {
                field = EventPlayerUpdate.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventPlayerUpdate.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventPlayerUpdate.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventPlayerUpdate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventPlayerUpdate.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

