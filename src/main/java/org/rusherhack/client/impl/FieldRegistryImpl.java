/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import net.minecraft.class_151;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FieldRegistryImpl
implements IFieldRegistry {
    private final HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> field200;
    private static String[] field339;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void registerField(Object object, String string, IFieldRegistry$Accessor iFieldRegistry$Accessor) {
        Object object2;
        HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> hashMap;
        long l;
        block6: {
            block7: {
                l = a ^ 0x7AF184ACFFDAL;
                String[] stringArray = FieldRegistryImpl.string134();
                FieldRegistryImpl c_95D639 = object3;
                Object object3 = object;
                object = c_95D639;
                try {
                    try {
                        hashMap = ((FieldRegistryImpl)object).field200;
                        object2 = object3;
                        if (stringArray != null) break block6;
                        if (hashMap.containsKey(object2)) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw FieldRegistryImpl.a(class_1512);
                    }
                    ((FieldRegistryImpl)object).field200.put(object3, new HashMap());
                }
                catch (class_151 class_1513) {
                    throw FieldRegistryImpl.a(class_1513);
                }
            }
            hashMap = ((FieldRegistryImpl)object).field200;
            object2 = object3;
        }
        try {
            hashMap.get(object2).put(string, iFieldRegistry$Accessor);
            if (Setting.string87()) return;
            FieldRegistryImpl.a("K", (Object)new String[3], (long)1600256075249935203L, (long)l);
            return;
        }
        catch (class_151 class_1514) {
            throw FieldRegistryImpl.a(class_1514);
        }
    }

    public FieldRegistryImpl() {
        FieldRegistryImpl c_95D639 = this;
        c_95D639.field200 = new HashMap();
    }

    @Override
    public <T> T accessField(Object object, String string) {
        String string2;
        HashMap<String, IFieldRegistry$Accessor> hashMap;
        block10: {
            block11: {
                HashMap<String, IFieldRegistry$Accessor> hashMap2;
                HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> hashMap3;
                String[] stringArray;
                block8: {
                    block9: {
                        long l = a ^ 0xB55B71F6F03L;
                        stringArray = FieldRegistryImpl.string134();
                        FieldRegistryImpl c_95D639 = hashMap4;
                        HashMap<String, IFieldRegistry$Accessor> hashMap4 = object;
                        object = c_95D639;
                        try {
                            try {
                                hashMap3 = ((FieldRegistryImpl)object).field200;
                                hashMap2 = hashMap4;
                                if (stringArray != null) break block8;
                                if (hashMap3.containsKey(hashMap2)) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw FieldRegistryImpl.a(class_1512);
                            }
                            return null;
                        }
                        catch (class_151 class_1513) {
                            throw FieldRegistryImpl.a(class_1513);
                        }
                    }
                    hashMap3 = ((FieldRegistryImpl)object).field200;
                    hashMap2 = hashMap4;
                }
                hashMap = hashMap4 = hashMap3.get(hashMap2);
                try {
                    try {
                        string2 = string;
                        if (stringArray != null) break block10;
                        if (hashMap.containsKey(string2)) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw FieldRegistryImpl.a(class_1514);
                    }
                    return null;
                }
                catch (class_151 class_1515) {
                    throw FieldRegistryImpl.a(class_1515);
                }
            }
            hashMap = hashMap4;
            string2 = string;
        }
        return (T)hashMap.get(string2).getValue();
    }

    public static void field297(String[] stringArray) {
        field339 = stringArray;
    }

    public static String[] string134() {
        return field339;
    }

    static {
        a = RusherhackImpl47.a(-7647044923165626325L, -1588303696242076394L, MethodHandles.lookup().lookupClass()).a(235238895935942L);
        long l = a ^ 0x71C05D142B0DL;
        b = new Object[19];
        c = new String[19];
        FieldRegistryImpl.a();
        if (FieldRegistryImpl.string134() != null) {
            FieldRegistryImpl.a("K", (Object)new String[2], (long)-4403874619131021388L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 3;
            case 2 -> 46;
            case 3 -> 36;
            case 4 -> 51;
            case 5 -> 0;
            case 6 -> 40;
            case 7 -> 57;
            case 8 -> 47;
            case 9 -> 34;
            case 10 -> 18;
            case 11 -> 22;
            case 12 -> 12;
            case 13 -> 33;
            case 14 -> 23;
            case 15 -> 26;
            case 16 -> 62;
            case 17 -> 45;
            case 18 -> 25;
            case 19 -> 20;
            case 20 -> 60;
            case 21 -> 41;
            case 22 -> 32;
            case 23 -> 38;
            case 24 -> 49;
            case 25 -> 19;
            case 26 -> 35;
            case 27 -> 58;
            case 28 -> 4;
            case 29 -> 52;
            case 30 -> 30;
            case 31 -> 54;
            case 32 -> 24;
            case 33 -> 10;
            case 34 -> 29;
            case 35 -> 50;
            case 36 -> 61;
            case 37 -> 16;
            case 38 -> 8;
            case 39 -> 53;
            case 40 -> 7;
            case 41 -> 31;
            case 42 -> 55;
            case 43 -> 15;
            case 44 -> 42;
            case 45 -> 6;
            case 46 -> 63;
            case 47 -> 27;
            case 48 -> 37;
            case 49 -> 21;
            case 50 -> 1;
            case 51 -> 13;
            case 52 -> 2;
            case 53 -> 11;
            case 54 -> 17;
            case 55 -> 9;
            case 56 -> 56;
            case 57 -> 43;
            case 58 -> 28;
            case 59 -> 5;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 14;
            default -> 59;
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
        FieldRegistryImpl.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "[Kl0`\u0014GQnlz\u0000WR%}~\bQW\u007f0{\fDU%\u01b6";
        objectArray[1] = "i\u0011\u001f\u001a{Rw\u0019\u0005U\u001dFp\u0018$\u001a%";
        objectArray[2] = "-,O+2)-,Xw>&7gXi>30\u0016\n0n";
        objectArray[3] = "*f.[\u0017g6|,\u0007\rs&\u007fg\u0016\n` ::\u0010\u0011f,z.[6w1` \u001b\u0002";
        objectArray[4] = Boolean.TYPE;
        FieldRegistryImpl.c[4] = "java/lang/Boolean";
        objectArray[5] = "M=1\u0017_JF2 X>DM9$\u0002";
        objectArray[6] = "!BX\u001f\u0018DTbS\u0010\t\u000b)z@\u0017\u0000BA";
        objectArray[7] = "w~ag,|\u0002^jh=3\u007fFyo4z\u0017";
        objectArray[8] = Void.TYPE;
        FieldRegistryImpl.c[8] = "java/lang/Void";
        objectArray[9] = "W\u0004\b5GGK\u001e\ni]S[\u001dAxY[]\u0018\u001b5TBQX\u001cbFF]\u001bARs[]\u001a\u000bIPUQ\u0005\u001biL\u0016y\u0015\f~FAW\u0004";
        objectArray[10] = "H^2-%@SQ$\\\u04b3-\u0017\\yb>\u0010\u0014\u0002p;\\";
        objectArray[11] = "]y\u0006d\u0004\bZqZl{\u0011\u0003sB}\u001a\u001c\u001fVSe{A\u0016d_r@\u0017\u001d.C\u0014@\u0013^eGh@\u0003\u0000%>";
        objectArray[12] = "[8U\u0015\"N@7Cd\u01b0#\u00004\u0017\u0014$Q\u0007<K\u001c";
        objectArray[13] = "\u00171j!1\u0017P:6 X\u0002D(\u00047<\u0010DTa,)\fOo7'c\u0010)";
        objectArray[14] = "\u0010Sv5\u0016)\u000b\\`D\u0006DKJ=9\u0015tJ\u000fb<o}\u000b\u0002q>_|N]tD";
        objectArray[15] = "Cd>Y\u000fW\u0003>z\u0016e\u03eeya,\u0013\u0015L\u0005a<MU5";
        objectArray[16] = "\bs>=JF\u0013|(L\u0245+WqurQ\u0016T/|+3\u0016\t,ut\r\u0016Zv.L";
        objectArray[17] = "xIziK\u0017\u007fA&a4\n,YB\"F\u0014 CytM^<%ykE\u0004'\u001e/`\u000f\u0018A";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "q}R-I\u0013vu\u000e%6\u00195mjfD\u0010)wQ0OZ5\u0011Q/G\u0000.*\u0007$\r\u001cH*\u0018,W\u0007s|\u0013fKa";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FieldRegistryImpl.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                FieldRegistryImpl.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = FieldRegistryImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FieldRegistryImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = FieldRegistryImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = FieldRegistryImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FieldRegistryImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FieldRegistryImpl.a(clazz3, string2, clazz2)) != null) {
                    FieldRegistryImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FieldRegistryImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FieldRegistryImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FieldRegistryImpl.b(406123676875434L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = FieldRegistryImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FieldRegistryImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = FieldRegistryImpl.a(l, l2);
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
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = FieldRegistryImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FieldRegistryImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FieldRegistryImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        FieldRegistryImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FieldRegistryImpl.b(406123676875434L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FieldRegistryImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FieldRegistryImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FieldRegistryImpl.b(406123676875434L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'B' || c == 'y' || c == '\u00c9') {
                field = FieldRegistryImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FieldRegistryImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FieldRegistryImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FieldRegistryImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FieldRegistryImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

