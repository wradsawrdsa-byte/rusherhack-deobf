/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.Settings$Setting
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Baritone;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting$4
extends BooleanSetting {
    public final /* synthetic */ Settings.Setting field139;
    private static final long a = RusherhackImpl47.a(-7499312690938280670L, -4860103575528047280L, MethodHandles.lookup().lookupClass()).a(219414532817120L);
    private static final Object[] b = new Object[11];
    private static final String[] h = new String[11];

    public Boolean field570() {
        long l = a ^ 0x5A47524A7AD5L;
        return (Boolean)((Object)BooleanSetting$4.b("\u00c8", (Object)this.field139, (long)-2948600221464065589L, (long)l));
    }

    public Boolean field86() {
        long l = a ^ 0x7B80895B408EL;
        return (Boolean)((Object)BooleanSetting$4.b("\u00c8", (Object)this.field139, (long)-1347435997482286755L, (long)l));
    }

    public BooleanSetting$4(Baritone module_D75BB4, String string, Boolean bl, Settings.Setting object) {
        super(string, bl);
        BooleanSetting$4 booleanSetting_6C21DD = booleanSetting_6C21DD2;
        BooleanSetting$4 booleanSetting_6C21DD2 = object;
        object = booleanSetting_6C21DD;
        object.field139 = booleanSetting_6C21DD2;
    }

    public void field234(Boolean object) {
        long l = a ^ 0x43DAB1254903L;
        BooleanSetting$4 booleanSetting_6C21DD = object2;
        Object object2 = object;
        object = booleanSetting_6C21DD;
        BooleanSetting$4.b("I", (Object)((BooleanSetting$4)object).field139, (Object)object2, (long)-1963065572035884848L, (long)l);
    }

    static {
        BooleanSetting$4.c();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 32;
            case 1 -> 49;
            case 2 -> 5;
            case 3 -> 44;
            case 4 -> 17;
            case 5 -> 58;
            case 6 -> 61;
            case 7 -> 60;
            case 8 -> 46;
            case 9 -> 53;
            case 10 -> 37;
            case 11 -> 20;
            case 12 -> 14;
            case 13 -> 7;
            case 14 -> 40;
            case 15 -> 38;
            case 16 -> 41;
            case 17 -> 54;
            case 18 -> 35;
            case 19 -> 31;
            case 20 -> 62;
            case 21 -> 3;
            case 22 -> 4;
            case 23 -> 43;
            case 24 -> 23;
            case 25 -> 13;
            case 26 -> 48;
            case 27 -> 2;
            case 28 -> 63;
            case 29 -> 16;
            case 30 -> 28;
            case 31 -> 25;
            case 32 -> 11;
            case 33 -> 29;
            case 34 -> 55;
            case 35 -> 22;
            case 36 -> 36;
            case 37 -> 34;
            case 38 -> 50;
            case 39 -> 19;
            case 40 -> 18;
            case 41 -> 9;
            case 42 -> 21;
            case 43 -> 24;
            case 44 -> 47;
            case 45 -> 57;
            case 46 -> 15;
            case 47 -> 26;
            case 48 -> 56;
            case 49 -> 8;
            case 50 -> 6;
            case 51 -> 39;
            case 52 -> 45;
            case 53 -> 10;
            case 54 -> 30;
            case 55 -> 27;
            case 56 -> 12;
            case 57 -> 1;
            case 58 -> 51;
            case 59 -> 0;
            case 60 -> 42;
            case 61 -> 59;
            case 62 -> 33;
            default -> 52;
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
        BooleanSetting$4.h[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "~-H:J[b7JfPOr4\u0001wTGt1[:QCa3\u0001\u01aa";
        objectArray[1] = "EvM\t5UNy\\FYV@{^\tu";
        objectArray[2] = ")A%\u001djX%Ey\u0015n^es2\u0000j^%G$PMR?T>\u001ay";
        objectArray[3] = "->pg,:&1a(M4-:er";
        objectArray[4] = Void.TYPE;
        BooleanSetting$4.h[4] = "java/lang/Void";
        objectArray[5] = "i\u001cf\u001c=\u0000y\u00101p\u04fe\u007fq\u0006b\u0001|O\u007f\u001d3p";
        objectArray[6] = "|H\u001fG$<%\n[KEs/\u0014\u001eCE7{\u001cZ\u0016|v9\u0016\u0012";
        objectArray[7] = ",f.r0\u0003<jy\u001e\u0212|4|*oqL:g{\u001e;M~3k~j\u000446\u0017";
        objectArray[8] = "\u0012\u001bq_a\u0011KY5S\u0000LEMdKd\\vJiKm \u0012\u001ea\u000f8\u0019S\\kG";
        objectArray[9] = "NN3\u0018e&^Bdt\u012aY\u001d\u001cv\u001d4hD^2\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "24d<}z\"83P\u0163\u0005*.`!<5$51P";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BooleanSetting$4.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                BooleanSetting$4.b[n] = clazz = Class.forName(h[n]);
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
        Field field = BooleanSetting$4.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BooleanSetting$4.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BooleanSetting$4.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting$4.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting$4.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting$4.e(clazz3, string2, clazz2)) != null) {
                    BooleanSetting$4.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting$4.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting$4.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting$4.j(218246376818014L, 0L);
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
        Method method = BooleanSetting$4.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BooleanSetting$4.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BooleanSetting$4.i(l, l2);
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
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = BooleanSetting$4.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting$4.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting$4.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting$4.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting$4.j(218246376818014L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting$4.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting$4.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting$4.j(218246376818014L, 0L);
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
            if (c == '\u00c8' || c == 'I' || c == 'H' || c == '\u00ec') {
                field = BooleanSetting$4.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BooleanSetting$4.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BooleanSetting$4.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BooleanSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting$4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

