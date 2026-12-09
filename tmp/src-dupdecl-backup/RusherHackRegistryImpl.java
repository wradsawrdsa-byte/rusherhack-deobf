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
import java.util.Iterator;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherHackRegistryImpl
implements IRusherHackRegistry {
    private final HashMap<String, IReferenceable> field563;
    private static final long a = RusherhackImpl47.a(4110715209825300116L, -8202744380379229552L, MethodHandles.lookup().lookupClass()).a(163718820328744L);
    private static final Object[] b = new Object[29];
    private static final String[] c = new String[29];

    public RusherHackRegistryImpl() {
        RusherHackRegistryImpl c_9A59AA = this;
        c_9A59AA.field563 = new HashMap();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void register(IReferenceable iterator) {
        block9: {
            Iterator<Setting<?>> iterator2;
            String[] stringArray;
            block8: {
                long l = a ^ 0x1A4530B80E5CL;
                stringArray = FieldRegistryImpl.string134();
                RusherHackRegistryImpl c_9A59AA = iterator5;
                try {
                    try {
                        Iterator<Setting<?>> iterator2 = iterator;
                        iterator2 = iterator2;
                        c_9A59AA.field563.put(iterator.getReferenceKey(), (IReferenceable)((Object)iterator3));
                        if (stringArray != null) break block8;
                        if (!(iterator2 instanceof IFeatureConfigurable)) break block9;
                    }
                    catch (class_151 class_1512) {
                        throw RusherHackRegistryImpl.a(class_1512);
                    }
                    iterator2 = iterator;
                }
                catch (class_151 class_1513) {
                    throw RusherHackRegistryImpl.a(class_1513);
                }
            }
            iterator = ((IFeatureConfigurable)((Object)iterator2)).getSettings().iterator();
            block4: while (true) {
                Iterator<Setting<?>> iterator4 = iterator;
                block5: while (iterator4.hasNext()) {
                    Object object = iterator.next();
                    block6: while (true) {
                        Iterator<Setting<?>> iterator5 = object;
                        RusherhackImpl49.field381.invoke16().register((IReferenceable)((Object)iterator5));
                        Iterator<Setting<?>> iterator6 = iterator5 = ((Setting)((Object)iterator5)).getAllSubSettings().iterator();
                        while (true) {
                            if (!iterator6.hasNext()) continue block4;
                            Setting<?> setting = iterator5.next();
                            RusherhackImpl49.field381.invoke16().register(setting);
                            object = iterator5;
                            if (stringArray != null) continue block6;
                            if (stringArray != null) continue block5;
                        }
                        break;
                    }
                }
                break;
            }
        }
    }

    @Override
    public IReferenceable get(String object) {
        long l = a ^ 0x3AC68CE900BBL;
        RusherHackRegistryImpl c_9A59AA = object2;
        Object object2 = object;
        object = c_9A59AA;
        return ((RusherHackRegistryImpl)object).field563.get(object2);
    }

    static {
        RusherHackRegistryImpl.a();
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
            case 0 -> 48;
            case 1 -> 40;
            case 2 -> 35;
            case 3 -> 8;
            case 4 -> 10;
            case 5 -> 49;
            case 6 -> 26;
            case 7 -> 39;
            case 8 -> 21;
            case 9 -> 33;
            case 10 -> 28;
            case 11 -> 58;
            case 12 -> 7;
            case 13 -> 36;
            case 14 -> 0;
            case 15 -> 57;
            case 16 -> 43;
            case 17 -> 14;
            case 18 -> 23;
            case 19 -> 52;
            case 20 -> 15;
            case 21 -> 22;
            case 22 -> 55;
            case 23 -> 60;
            case 24 -> 2;
            case 25 -> 3;
            case 26 -> 32;
            case 27 -> 38;
            case 28 -> 62;
            case 29 -> 63;
            case 30 -> 12;
            case 31 -> 42;
            case 32 -> 19;
            case 33 -> 61;
            case 34 -> 53;
            case 35 -> 54;
            case 36 -> 5;
            case 37 -> 1;
            case 38 -> 30;
            case 39 -> 18;
            case 40 -> 20;
            case 41 -> 6;
            case 42 -> 51;
            case 43 -> 44;
            case 44 -> 16;
            case 45 -> 56;
            case 46 -> 47;
            case 47 -> 50;
            case 48 -> 45;
            case 49 -> 27;
            case 50 -> 17;
            case 51 -> 13;
            case 52 -> 34;
            case 53 -> 25;
            case 54 -> 37;
            case 55 -> 31;
            case 56 -> 11;
            case 57 -> 59;
            case 58 -> 46;
            case 59 -> 24;
            case 60 -> 9;
            case 61 -> 41;
            case 62 -> 29;
            default -> 4;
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
        RusherHackRegistryImpl.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0015_7)1A\tE5u+U\u0019F~d/]\u001fC$)\u041c";
        objectArray[1] = " f}8^8<|\u007fdD,,\u007f4u@$*zn8E ?x4\u020a";
        objectArray[2] = "\u001f\u0001\u0007\\O \u0001\t\u001d\u0013(!\u0010\u0012\u0010I\u000e'";
        objectArray[3] = ">\u0007y,<b5\bhc]l>\u0003l9";
        objectArray[4] = "*\u000b\bN\u001eZ6\u0011\n\u0012\u0004N&\u0012A\u0003\u0003] W\u0006\u000e\u0018J7\u001f\u000e\u0003\t\\k0=\u0005\nJ7\u001c\u0001\u0003\tN'\u0015\n";
        objectArray[5] = Void.TYPE;
        RusherHackRegistryImpl.c[5] = "java/lang/Void";
        objectArray[6] = "L/8/^1P5:sD%@6qb@-F3+/E)S1q\u01a9";
        objectArray[7] = "f\u0019Tw\n@\u00139_x\u001b\u000fn!L\u007f\u0012F\u0006";
        objectArray[8] = "V%<5;}H-&zYaO0";
        objectArray[9] = "_];=1^TR*rLFGU#;";
        objectArray[10] = "*\\\u0012sT\u000e6F\u0010/N\u001a&E[>I\t \u0000\u00138G\u000f0\\\u0010so= O\u0001(T\u001e\u0006A\u001b;O\u001c0\\\u0014?J\u001e";
        objectArray[11] = "(l\u0001a^U(l\u0016=RZ2'\u0016#RO5VDz\u0002";
        objectArray[12] = Boolean.TYPE;
        RusherHackRegistryImpl.c[12] = "java/lang/Boolean";
        objectArray[13] = "4[\b1}3(A\nmg'8BA|`4>\u0007\u001cz{22G\b1\\#/]\u0006qh";
        objectArray[14] = "\u0000uU\u0013\u001e/\u001e}O\\x;\u0019|n\u0013@";
        objectArray[15] = "e7\u007f7\u0010\u0014o6`V\u010c}%/<2X\u000210~V";
        objectArray[16] = "\u0018gW\u0003O\nE*T\u0007/\u000fDj0\u0001OYQqIP\u0014\u0001I\u0016\n[\u0016\u0018No[\u0000N\u0000)";
        objectArray[17] = "4V?O\u0011|oP1\u001b)k`Z-$\u0013m4R6]B6lJQ";
        objectArray[18] = "mPJ\u000bD\u0006yO\boF\u0014rC\t\u0013Q\u0003\u001d\u0019\u0018\u0002[\u0002#AK\u0005Ey&R\u0000\nR\u0003zN\u000b\u0011<";
        objectArray[19] = "%_1\u007fsYy\u0004%}\u0011\u04d0\u0019\u00079x~\u000fe\u0007$<i?";
        objectArray[20] = "[8\u000e\u00070\u0014\u000fa\u000e\u0004M\b\u001a3\tV1\u000e\u001c^JC#\u0002^/\u0011E-Vf";
        objectArray[21] = "\u0018P\u0011<\u0001v@\u0003\u0016\"z'NF&6\u0014%YW\u001a0\u0017\u000bNK|eK/\u001dC\u001d8\u0014(\u0012:";
        objectArray[22] = "\u0004kY0rmYh\u0011,\u001f?V-;&c,Z7\u000f0\u001fm],X6b9\u0004,[K";
        objectArray[23] = "F\rX,\u0007.R\u0012\u001aH\u0016Q\t\r\u001dyGmT\u0006^&\u007fnD\u0002QpC3OA\u000eH";
        objectArray[24] = "\"_\u001ed\u0003)yY\u00100;8rX6bK$\u001b\u0013\u0001}\u0006bvCA~\u0006X";
        objectArray[25] = "O\u00149Y\u0018=\u0017\u0017+^}5\u0013T\u000b\u0007\u0019\u0001\u0003B\u0019\u000e\u0001&\u001fN-\u0018}g\u0018Uz\u001e\u00003AUyc";
        objectArray[26] = "%K7\u0001fF/J(`\u039e/%K7\u0001fF/J(";
        objectArray[27] = "U\fO}\u00118\bALyq*\u0019\u0001(\u007f\u0011k\u001c\u001aQ.J3\u0004}\u0012%H*\u0003\u0004C~\u00102dGH|\t5\u001d\u0016\u0013$\u0011R";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "I4(*iQ]+jN\u04e9.\b7wvqDUztr";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherHackRegistryImpl.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherHackRegistryImpl.b[n] = clazz = Class.forName(c[n]);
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
        Field field = RusherHackRegistryImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherHackRegistryImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherHackRegistryImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherHackRegistryImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherHackRegistryImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherHackRegistryImpl.a(clazz3, string2, clazz2)) != null) {
                    RusherHackRegistryImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherHackRegistryImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherHackRegistryImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherHackRegistryImpl.b(251213060908745L, 0L);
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
        Method method = RusherHackRegistryImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherHackRegistryImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherHackRegistryImpl.a(l, l2);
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
                clazz3 = RusherHackRegistryImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherHackRegistryImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherHackRegistryImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherHackRegistryImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherHackRegistryImpl.b(251213060908745L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherHackRegistryImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherHackRegistryImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherHackRegistryImpl.b(251213060908745L, 0L);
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
            if (c == '\u00ff' || c == '\u00dc' || c == '\u00e5' || c == 'Y') {
                field = RusherHackRegistryImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherHackRegistryImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherHackRegistryImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherHackRegistryImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherHackRegistryImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

