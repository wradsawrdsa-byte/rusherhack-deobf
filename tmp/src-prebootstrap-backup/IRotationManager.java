/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IRotationManager {
    public static final long a = RusherhackImpl47.a(-7269224321120843144L, 2194924500308606571L, MethodHandles.lookup().lookupClass()).a(52372109740565L);
    public static final Object[] c = new Object[19];
    public static final String[] d = new String[19];

    default public void updateRotation(class_2338 class_23382, float f) {
        long l = a ^ 0x44CC26AAA4E2L;
        float f2 = f;
        IRotationManager iRotationManager = this;
        IRotationManager.a("\u00d8", (Object)iRotationManager, (Object)class_23382, null, (float)f2, (long)2255402562134847224L, (long)l);
    }

    public boolean isLookingAt(class_1297 var1);

    public void updateRotation(float var1, float var2, float var3);

    public void updateRotation(class_2338 var1, class_2350 var2, float var3);

    public void updateRotation(class_1297 var1, float var2);

    public class_3965 getLookRaycast(class_2338 var1);

    public boolean isLookingAt(class_2338 var1, class_2350 var2);

    default public void updateRotation(class_2338 object) {
        long l = a ^ 0x268372D51040L;
        IRotationManager iRotationManager = object2;
        Object object2 = object;
        object = iRotationManager;
        IRotationManager.a("\u00d8", (Object)object, (Object)object2, (float)180.0f, (long)-6057886450947984389L, (long)l);
    }

    default public void updateRotation(class_1297 object) {
        long l = a ^ 0x7AB992C1CB32L;
        IRotationManager iRotationManager = object2;
        Object object2 = object;
        object = iRotationManager;
        IRotationManager.a("\u00d8", (Object)object, (Object)object2, (float)180.0f, (long)8114192396979190805L, (long)l);
    }

    default public void updateRotation(float f, float f2) {
        long l = a ^ 0x3C72A4A1756DL;
        float f3 = f2;
        IRotationManager iRotationManager = this;
        iRotationManager.updateRotation(f, f3, 180.0f);
    }

    default public boolean isLookingAt(class_3965 object, boolean bl) {
        CallSite callSite = null;
        CallSite callSite2 = null;
        Object object2 = null;
        long l = a ^ 0x606A90A8E0D5L;
        IRotationManager iRotationManager = object3;
        Object object3 = object;
        object = iRotationManager;
        try {
            object2 = object;
            callSite2 = IRotationManager.a("\u00d8", (Object)object3, (long)6592019844440062080L, (long)l);
            callSite = bl ? IRotationManager.a("\u00d8", (Object)object3, (long)6592192656883507648L, (long)l) : null;
        }
        catch (class_151 class_1512) {
            throw IRotationManager.a("C", (Object)class_1512, (long)6591771652361530425L, (long)l);
        }
        return (boolean)IRotationManager.a("\u00d8", (Object)object2, (Object)callSite2, (Object)callSite, (long)6592423897113718358L, (long)l);
    }

    default public boolean isLookingAt(class_2338 object) {
        long l = a ^ 0x24BE60C5B0B2L;
        IRotationManager iRotationManager = object2;
        Object object2 = object;
        object = iRotationManager;
        return (boolean)IRotationManager.a("\u00d8", (Object)object, (Object)object2, null, (long)800438210545008177L, (long)l);
    }

    default public boolean isLookingAt(class_3965 object) {
        long l = a ^ 0x18ED2B3190CFL;
        IRotationManager iRotationManager = object2;
        Object object2 = object;
        object = iRotationManager;
        return (boolean)IRotationManager.a("\u00d8", (Object)object, (Object)object2, (2 ^ 3) != 0, (long)3125677164343919288L, (long)l);
    }

    public void updateRotation(class_3965 var1, float var2);

    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 a(class_151 class_1512) {
        return class_1512 = null;
    }

    private static int e(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3 = null;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 51;
            case 2 -> 46;
            case 3 -> 54;
            case 4 -> 31;
            case 5 -> 25;
            case 6 -> 61;
            case 7 -> 8;
            case 8 -> 17;
            case 9 -> 45;
            case 10 -> 43;
            case 11 -> 57;
            case 12 -> 38;
            case 13 -> 23;
            case 14 -> 41;
            case 15 -> 35;
            case 16 -> 60;
            case 17 -> 12;
            case 18 -> 24;
            case 19 -> 32;
            case 20 -> 21;
            case 21 -> 59;
            case 22 -> 33;
            case 23 -> 28;
            case 24 -> 29;
            case 25 -> 36;
            case 26 -> 13;
            case 27 -> 37;
            case 28 -> 14;
            case 29 -> 58;
            case 30 -> 56;
            case 31 -> 9;
            case 32 -> 42;
            case 33 -> 39;
            case 34 -> 26;
            case 35 -> 4;
            case 36 -> 49;
            case 37 -> 22;
            case 38 -> 0;
            case 39 -> 30;
            case 40 -> 40;
            case 41 -> 20;
            case 42 -> 16;
            case 43 -> 27;
            case 44 -> 53;
            case 45 -> 2;
            case 46 -> 6;
            case 47 -> 11;
            case 48 -> 44;
            case 49 -> 1;
            case 50 -> 50;
            case 51 -> 48;
            case 52 -> 52;
            case 53 -> 34;
            case 54 -> 10;
            case 55 -> 18;
            case 56 -> 19;
            case 57 -> 15;
            case 58 -> 5;
            case 59 -> 63;
            case 60 -> 62;
            case 61 -> 55;
            case 62 -> 3;
            default -> 47;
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
        IRotationManager.d[n3] = new String(cArray);
        return n3 = null;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "c\u000b/JK%\u007f\u0011-\u0016Q1o\u0012f\u0007U9i\u0017<JX eW;\u001dJ$i\u0014f-k?x\u0018<\rV>A\u0018&\u0005^5~";
        objectArray[1] = "3KLTiK3K[\beD)\u0000[\u0016eQ.q\u000bC2\u0017";
        objectArray[2] = Boolean.TYPE;
        IRotationManager.d[2] = "java/lang/Boolean";
        objectArray[3] = "e\u0019j\u0019=Me\u0019}E1B\u007fR}[1Wx#,\u0004c\u001c";
        objectArray[4] = Float.TYPE;
        IRotationManager.d[4] = "java/lang/Float";
        objectArray[5] = Void.TYPE;
        IRotationManager.d[5] = "java/lang/Void";
        objectArray[6] = "!\u007f\b$;\f!\u007f\u001fx7\u0003;4\u001ff7\u0016<EN9cU";
        objectArray[7] = "!\u001b+!y\u0003!\u001b<}u\f;P<cu\u0019<!n=-]";
        objectArray[8] = "oLq\"\u0011\u001boLf~\u001d\u0014u\u0007f`\u001d\u0001rv49M";
        objectArray[9] = "TG\u001b\"|5_H\nm\u001d;TC\u000e7";
        objectArray[10] = ",9~\u0019OrrnyxV5Xnf\u001bV(s@}xO\u007fus?FT6e\t8\bT*qvj\u001e\t#\u001c0q\u001bS#cbgFZN";
        objectArray[11] = "\"h[>J9|?\\_[\u0005,b]:\u0002`}8\u001b42;(!AoWjrgO_";
        objectArray[12] = "14N[u_ocI:p\u001bmmMWW\u0004}mM[j\u0005\u0001>RD}Yx5@Swc:9\rJc_>e\t\\\r_9cVW1\u0002hvX:";
        objectArray[13] = "m.Gv)P3y@\u0017,\u00141wDz\u000b\u000b!wDv6\n]%\u0005+!\u0002a!Y/7lf#\u0004g?Pb\u007f\u0000qQW`\"HymS<&^\u0017mT:yU+0\u0005/w8";
        objectArray[14] = "u\bf]=\u0015+_a<8Q)QeQ\u001fN9Qe]\"OE\u0002zB5\u0013<\thU?)y_\"AuNtR%\u0004E\u0012x\u0004iRy\u0016$\u0000\u007f<y\u0011\"_t\u0000$@7Q\u0019";
        objectArray[15] = "3D=z?\f(\r-\u0000d_7\u00153lV\u000btJk?\u0001\b(\u000b$:x\u0003:\u001c.\u0000";
        objectArray[16] = "X7NMb7\u0006`I,gs\u0004nMA@l\u0014nMM}mh:[\u0013df\u000ef\fPp\u000bS:\r\\t7Wf\tJ\u001a7P`VA&j\u0001uX,";
        objectArray[17] = "&Z\"{V\u0015=\u00132\u0001\rF\"\u000b,m?\u0012aT{9h\u00179P61\u000f\u001a4Ws\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "?kX;00a<_Z)wK<@9)j`\u0012[Zroq+\u001d#y}f!'f/7rk@k\"07[\u001e*+hb$L<va\u000f";
    }

    private static Class f(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IRotationManager.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                IRotationManager.c[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = IRotationManager.c(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IRotationManager.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = IRotationManager.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = IRotationManager.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRotationManager.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IRotationManager.c(clazz3, string2, clazz2)) != null) {
                    IRotationManager.c[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRotationManager.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRotationManager.c[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRotationManager.f(653778585269230L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IRotationManager.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IRotationManager.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = IRotationManager.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = IRotationManager.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRotationManager.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRotationManager.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRotationManager.c[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRotationManager.f(653778585269230L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRotationManager.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRotationManager.c[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRotationManager.f(653778585269230L, 0L);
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
            if (c == 'r' || c == 'W' || c == '\u00d1' || c == '\u00cb') {
                field = IRotationManager.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IRotationManager.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IRotationManager.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/system/IRotationManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IRotationManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

