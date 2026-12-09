/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class StringCapture
/* [decompilation] original superclass was java.lang.Record */ {
    private final String w;
    private static Setting[] invoke85;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public StringCapture(String object) {
        long l = a ^ 0xE0972CCC1C0L;
        Setting[] settingArray = StringCapture.field213();
        StringCapture stringCapture = object2;
        Object object2 = object;
        object = stringCapture;
        ((StringCapture)object).w = object2;
        if (settingArray == null) {
            boolean bl;
            try {
                bl = !Setting.string87();
            }
            catch (class_151 class_1512) {
                throw StringCapture.a(class_1512);
            }
            Setting.field206(bl);
        }
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{StringCapture.class, "w", "w"}, this);
    }

    public static String $(String string) {
        long l = a ^ 0x6D922B0BAFF8L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (2 ^ 3);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (3 << 2 ^ 3);
        int unused0 = 5 << 4 ^ (3 ^ 5) << (3 >> 1);
        int n4 = n2;
        int n5 = 4 << 4 ^ (3 << 2 ^ 3);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw StringCapture.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw StringCapture.a(class_1513);
        }
        return new String(cArray);
    }

    @Override
    public final boolean equals(Object object) {
        StringCapture stringCapture = object2;
        Object object2 = object;
        object = stringCapture;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{StringCapture.class, "w", "w"}, object, object2);
    }

    public String string() {
        long l = a ^ 0x52F4C2AF18AFL;
        return this.w;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{StringCapture.class, "w", "w"}, this);
    }

    public static void field568(Setting[] settingArray) {
        invoke85 = settingArray;
    }

    public static Setting[] field213() {
        return invoke85;
    }

    static {
        a = RusherhackImpl47.a(-2012375149310745388L, -2146005695195683425L, MethodHandles.lookup().lookupClass()).a(148101989210628L);
        long l = a ^ 0x26B9C67044DCL;
        b = new Object[19];
        c = new String[19];
        StringCapture.a();
        if (StringCapture.field213() == null) {
            StringCapture.a("D", (Object)new Setting[1], (long)7034316666311741725L, (long)l);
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
            case 0 -> 30;
            case 1 -> 34;
            case 2 -> 1;
            case 3 -> 18;
            case 4 -> 14;
            case 5 -> 59;
            case 6 -> 9;
            case 7 -> 31;
            case 8 -> 27;
            case 9 -> 22;
            case 10 -> 52;
            case 11 -> 61;
            case 12 -> 7;
            case 13 -> 60;
            case 14 -> 5;
            case 15 -> 16;
            case 16 -> 62;
            case 17 -> 25;
            case 18 -> 23;
            case 19 -> 11;
            case 20 -> 58;
            case 21 -> 43;
            case 22 -> 32;
            case 23 -> 8;
            case 24 -> 26;
            case 25 -> 57;
            case 26 -> 38;
            case 27 -> 35;
            case 28 -> 41;
            case 29 -> 20;
            case 30 -> 10;
            case 31 -> 3;
            case 32 -> 45;
            case 33 -> 28;
            case 34 -> 0;
            case 35 -> 4;
            case 36 -> 17;
            case 37 -> 21;
            case 38 -> 29;
            case 39 -> 19;
            case 40 -> 39;
            case 41 -> 56;
            case 42 -> 15;
            case 43 -> 46;
            case 44 -> 33;
            case 45 -> 49;
            case 46 -> 6;
            case 47 -> 53;
            case 48 -> 13;
            case 49 -> 51;
            case 50 -> 44;
            case 51 -> 63;
            case 52 -> 54;
            case 53 -> 50;
            case 54 -> 36;
            case 55 -> 12;
            case 56 -> 42;
            case 57 -> 47;
            case 58 -> 48;
            case 59 -> 37;
            case 60 -> 2;
            case 61 -> 40;
            case 62 -> 24;
            default -> 55;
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
        StringCapture.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "Yw\u0012$\u0016SEm\u0010x\fGUn[i\u000bTS+\u0016e\tKWk\u0011$\u0005TQp\u0018o\nR\u0018V\u0001x\rHQF\u0014z\u0010SD`";
        objectArray[1] = ":R97\u0001\u0016\u0013k%-\u0003J\t\u007f5.H[\u000el3k\u0015]\u0015j?+\u0001\u00162{\"1\u000fV\u0006%";
        objectArray[2] = "}j4F \u0017TS(\\\"KNG8_iZIT>\u001a4\\RR2Z \u0017uC/@.WA\u001d";
        objectArray[3] = Void.TYPE;
        StringCapture.c[3] = "java/lang/Void";
        objectArray[4] = "\u0013\u0014LmA!\u000f\u000eN1[5\u001f\r\u0005 \\&\u0019HX&G \u0015\bLm`1\b\u0012B-T";
        objectArray[5] = Boolean.TYPE;
        StringCapture.c[5] = "java/lang/Boolean";
        objectArray[6] = "\n\u0007\u0003,4\u0013\n\u0007\u0014p8\u001c\u0010L\u0014n8\t\u0017=F7h";
        objectArray[7] = "T\u0011*C\u001b\u0006_\u001e;\ff\u001eL\u00192E";
        objectArray[8] = Integer.TYPE;
        StringCapture.c[8] = "java/lang/Integer";
        objectArray[9] = Character.TYPE;
        StringCapture.c[9] = "java/lang/Character";
        objectArray[10] = "u\nF\u0005]\t~\u0005WJ<\u0007u\u000eS\u0010";
        objectArray[11] = "\u00166Iz[2G+NE\u04c0QN)K!\u000f-\u001a7\u0017x1k\u00148\u001a)W?\u0006,\u0015E";
        objectArray[12] = "Y\u00037i\u001d\u0019\b\u001e0V\u018az\u0001\u001c52I\u0006U\u0002ikw";
        objectArray[13] = "}\u0015i\b)f*X?\u0006Oo A.\"3\u0004~\u0014-\t3a|Dl\u0014O:%F-\u0005>}%F3k";
        objectArray[14] = "\u0017P>\u007fu'@\u001dhq\u0013!G\u000bl`sE\u0014Qz~o \u0016\u0001;c\u0013";
        objectArray[15] = "\u001c-\u0006lD[Z\u007f\\n\u007f\u0180'/F=\u001f\u0000\u0018.Z!Bd\u001dwT8\u0013\u0002Ie@7\u007f";
        objectArray[16] = "+\u001f/Nr'mMuLI\u03c3\u0010\u001do\u001f)|/\u001cs\u0003t\u0018";
        objectArray[17] = "\u007fROG\u0002h.OHx\u0001\u000b\"WND\u000e6!N\u0006\u0007h7x\bK\u001eU4a@\bx";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "u\u0015%CH+$\b\"|]H)K \u001fD*~\u0006v\u0011";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringCapture.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                StringCapture.b[n] = clazz = Class.forName(c[n]);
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
        Field field = StringCapture.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringCapture.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = StringCapture.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = StringCapture.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringCapture.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringCapture.a(clazz3, string2, clazz2)) != null) {
                    StringCapture.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringCapture.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringCapture.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringCapture.b(754718561570963L, 0L);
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
        Method method = StringCapture.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringCapture.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = StringCapture.a(l, l2);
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
                clazz3 = StringCapture.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringCapture.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringCapture.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringCapture.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringCapture.b(754718561570963L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringCapture.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringCapture.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringCapture.b(754718561570963L, 0L);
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
            if (c == '$' || c == '\u00d4' || c == '\u00eb' || c == '\u00e1') {
                field = StringCapture.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringCapture.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringCapture.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/StringCapture" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringCapture.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

