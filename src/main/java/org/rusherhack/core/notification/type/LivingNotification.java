/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification.type;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class LivingNotification
extends Notification
implements ITickable {
    private boolean invoke28;
    private final Timer decode10;
    private final long field341;
    private static final long c = RusherhackImpl47.a(-8069849164849414031L, 5333552899760373277L, MethodHandles.lookup().lookupClass()).a(229366946148566L);
    private static final Object[] n = new Object[23];
    private static final String[] o = new String[23];

    public void kill() {
        long l = c ^ 0x6D81FDDA1A9CL;
        this.invoke28 = (2 ^ 3) != 0;
    }

    public boolean shouldKillSelf() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = c ^ 0x3F5D08314612L;
                    String string = Notification.field601();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        LivingNotification livingNotification = this;
                                        bl2 = livingNotification.decode10.passed(livingNotification.field341);
                                        if (string == null) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw LivingNotification.c(class_1512);
                                    }
                                    bl = this.invoke28;
                                    if (string == null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw LivingNotification.c(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw LivingNotification.c(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw LivingNotification.c(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public long getLifeSpan() {
        long l = c ^ 0x4961BD12469EL;
        return this.field341;
    }

    public Timer getTimer() {
        long l = c ^ 0xE265CA6799AL;
        return this.decode10;
    }

    public LivingNotification(String string, NotificationType object) {
        super(string, notificationType);
        long l = c ^ 0x3AD76F1F5048L;
        LivingNotification livingNotification = notificationType;
        NotificationType notificationType = object;
        object = livingNotification;
        String string2 = Notification.field601();
        Object object2 = object;
        ((LivingNotification)object2).invoke28 = (3 >> 2) != 0;
        Object object3 = object;
        ((LivingNotification)object2).decode10 = new Timer();
        ((LivingNotification)object2).field341 = notificationType.getLifeSpan();
        String string3 = string2;
        try {
            if (!Setting.string87()) {
                Notification.decode2("l9Kfcb");
            }
        }
        catch (class_151 class_1512) {
            throw LivingNotification.c(class_1512);
        }
    }

    public LivingNotification(String string, NotificationType object, int n) {
        super(string, notificationType, n);
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x130ED0D125C9L;
                    LivingNotification livingNotification = notificationType;
                    NotificationType notificationType = object;
                    object = livingNotification;
                    String string2 = Notification.field601();
                    Object object2 = object;
                    ((LivingNotification)object2).invoke28 = (3 >> 2) != 0;
                    Object object3 = object;
                    ((LivingNotification)object2).decode10 = new Timer();
                    ((LivingNotification)object2).field341 = notificationType.getLifeSpan();
                    String string3 = string2;
                    try {
                        try {
                            if (string3 != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw LivingNotification.c(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw LivingNotification.c(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    static {
        LivingNotification.b();
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = LivingNotification.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 48;
            case 2 -> 21;
            case 3 -> 62;
            case 4 -> 60;
            case 5 -> 52;
            case 6 -> 3;
            case 7 -> 38;
            case 8 -> 13;
            case 9 -> 35;
            case 10 -> 50;
            case 11 -> 2;
            case 12 -> 19;
            case 13 -> 11;
            case 14 -> 56;
            case 15 -> 25;
            case 16 -> 43;
            case 17 -> 1;
            case 18 -> 32;
            case 19 -> 12;
            case 20 -> 7;
            case 21 -> 5;
            case 22 -> 16;
            case 23 -> 22;
            case 24 -> 4;
            case 25 -> 24;
            case 26 -> 63;
            case 27 -> 53;
            case 28 -> 46;
            case 29 -> 59;
            case 30 -> 18;
            case 31 -> 40;
            case 32 -> 6;
            case 33 -> 39;
            case 34 -> 41;
            case 35 -> 57;
            case 36 -> 61;
            case 37 -> 8;
            case 38 -> 14;
            case 39 -> 42;
            case 40 -> 26;
            case 41 -> 51;
            case 42 -> 31;
            case 43 -> 17;
            case 44 -> 44;
            case 45 -> 0;
            case 46 -> 20;
            case 47 -> 28;
            case 48 -> 23;
            case 49 -> 27;
            case 50 -> 55;
            case 51 -> 29;
            case 52 -> 37;
            case 53 -> 58;
            case 54 -> 33;
            case 55 -> 47;
            case 56 -> 36;
            case 57 -> 34;
            case 58 -> 54;
            case 59 -> 30;
            case 60 -> 49;
            case 61 -> 9;
            case 62 -> 10;
            default -> 15;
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
        LivingNotification.o[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = n;
        n[0] = "6\b\u0018YT~*\u0012\u001a\u0005Nj:\u0011Q\u0014Iy<T\u0011\u0018Rb?\u0013\u001c\u0016Rb6\u0014Q\u0003_{<T1\u0018Rb?\u0013\u001c\u0016Rb6\u0014";
        objectArray[1] = "Of\u0005h\tHDi\u0014'tPWn\u001dn";
        objectArray[2] = "\u000f\u0011\u001f I\"\u0013\u000b\u001d|S6\u0003\bVmT%\u0005M\u000bkO#\t\r\u001f h2\u0014\u0017\u0011`\\";
        objectArray[3] = Boolean.TYPE;
        LivingNotification.o[3] = "java/lang/Boolean";
        objectArray[4] = "g\u00192X~F{\u00030\u0004dRk\u0000{\u0015cAmE;\u0019xZn\u00026\u0017xZg\u0005{\u0002uCmE\u0019\u001fzZf\f\u001b\u0019xZn\u00026\u0017xZg\u0005";
        objectArray[5] = ".8>g-b2\"<;7v\"!w*0e$d7&+~'#:(+~.$w\u00070c(,0*>c(%7\u001d&g$";
        objectArray[6] = Long.TYPE;
        LivingNotification.o[6] = "java/lang/Long";
        objectArray[7] = ",\"mXR9,\"z\u0004^66iz\u001a^#1\u0018(C\u000e";
        objectArray[8] = Void.TYPE;
        LivingNotification.o[8] = "java/lang/Void";
        objectArray[9] = "\u0006[>)fP\u001aA<u|D\nBwd{W\f\u0007,s}I\u001a\u0007\rny@\u001b";
        objectArray[10] = Double.TYPE;
        LivingNotification.o[10] = "java/lang/Double";
        objectArray[11] = "qtR\u0010\u0001Rz{C_`\\qpG\u0005";
        objectArray[12] = "j_G?|V!FT7\u001b\u056cS\u001aGl\"\u001d1\u001fU}'m";
        objectArray[13] = "f\u0000TM\fo#\r@\u0018=<0\u0003z\u0010S>\u0006\u0007W\u0017=omC\u000e\u0000@>`\u0016^q";
        objectArray[14] = "D2$~\u0011@\u001ev5\u0018\u051c~_s3\"\u001f\u0012Gb-\u0018";
        objectArray[15] = "@g>1,eC5lpFg{dd$8cF??uv\fFi>0)1\u001d2o~F";
        objectArray[16] = "F17J2\u0013Ece\u000bX\u0309}3m\th\u000b\u0000b`\\8";
        objectArray[17] = "~Xv\u0002]V5Ae\n:\u0189G\u001dvQ\u0003\u001d%\u0018d@\u0006mz@x\bBV.FvM:";
        objectArray[18] = "\u0013\u001dg\t0JX\u0004t\u0001W\u03aa*XgZn\u0001H]uKkq";
        objectArray[19] = "C\u0017\u0006K\u001a\b@ET\np\u0116x\u0013\u0002WI\u0011\u001a\u0016\u0010FL";
        objectArray[20] = "4n\u001fP\u0014'7<M\u0011~\u04d3\u000fn\u0010F\u0019~o+OB\u001e";
        objectArray[21] = "/N=J\u0011\fu\n,,\u016924\u000f*\u0016\u001f^,\u001e4,\u0012U*M.\u0017FS$\bV";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "yM\nCZ><\u0012\u000eDj&.S\u0018I\u0006^x\u0012\u0001A[%=\u0012\\Bjd)KZT\ba;Z_$";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LivingNotification.e(l, l2);
            object = LivingNotification.n[n];
            try {
                if (!(object instanceof String)) break block2;
                LivingNotification.n[n] = clazz = Class.forName(o[n]);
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
        Field field = LivingNotification.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LivingNotification.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = LivingNotification.e(l, l2);
        Object object = LivingNotification.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = LivingNotification.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LivingNotification.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LivingNotification.c(clazz3, string2, clazz2)) != null) {
                    LivingNotification.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LivingNotification.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LivingNotification.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LivingNotification.f(820840111928052L, 0L);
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
        Method method = LivingNotification.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LivingNotification.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = LivingNotification.e(l, l2);
        Object object = LivingNotification.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = LivingNotification.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LivingNotification.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LivingNotification.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        LivingNotification.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LivingNotification.f(820840111928052L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LivingNotification.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LivingNotification.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LivingNotification.f(820840111928052L, 0L);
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
            if (c == 'I' || c == 'a' || c == 'G' || c == 'n') {
                field = LivingNotification.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LivingNotification.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = LivingNotification.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/notification/type/LivingNotification" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LivingNotification.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

