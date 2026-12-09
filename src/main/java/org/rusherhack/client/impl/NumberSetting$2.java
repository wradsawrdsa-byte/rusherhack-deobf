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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl34;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NumberSetting$2
extends NumberSetting<Integer> {
    public final /* synthetic */ ColorSetting field127;
    private static final long a = RusherhackImpl47.a(-2136138002282763436L, 6429449459732919843L, MethodHandles.lookup().lookupClass()).a(3332497708572L);
    private static final Object[] i = new Object[13];
    private static final String[] j = new String[13];

    public void decode2(Integer object) {
        long l = a ^ 0x154F8AF83F33L;
        NumberSetting$2 numberSetting_89D3F6 = object2;
        Object object2 = object;
        Object object3 = object = numberSetting_89D3F6;
        super.setValue(object2);
        ((NumberSetting$2)object3).field127.setRainbowOffset((Integer)object2);
    }

    public NumberSetting$2(RusherhackImpl34 c_9C50B3, String string, Integer n, Integer n2, Integer n3, ColorSetting setting) {
        super(string, n, n2, n3);
        NumberSetting$2 numberSetting_89D3F6 = setting2;
        Setting setting2 = setting;
        setting = numberSetting_89D3F6;
        ((NumberSetting$2)setting).field127 = setting2;
    }

    public Integer invoke60() {
        long l = a ^ 0x647B9E4AAA1DL;
        return this.field127.getRainbowOffset();
    }

    static {
        NumberSetting$2.c();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 23;
            case 1 -> 10;
            case 2 -> 38;
            case 3 -> 9;
            case 4 -> 15;
            case 5 -> 56;
            case 6 -> 24;
            case 7 -> 53;
            case 8 -> 19;
            case 9 -> 40;
            case 10 -> 1;
            case 11 -> 6;
            case 12 -> 8;
            case 13 -> 32;
            case 14 -> 7;
            case 15 -> 31;
            case 16 -> 21;
            case 17 -> 47;
            case 18 -> 28;
            case 19 -> 22;
            case 20 -> 43;
            case 21 -> 37;
            case 22 -> 34;
            case 23 -> 20;
            case 24 -> 11;
            case 25 -> 54;
            case 26 -> 52;
            case 27 -> 33;
            case 28 -> 14;
            case 29 -> 48;
            case 30 -> 18;
            case 31 -> 41;
            case 32 -> 42;
            case 33 -> 4;
            case 34 -> 46;
            case 35 -> 16;
            case 36 -> 35;
            case 37 -> 36;
            case 38 -> 26;
            case 39 -> 63;
            case 40 -> 27;
            case 41 -> 50;
            case 42 -> 39;
            case 43 -> 17;
            case 44 -> 45;
            case 45 -> 44;
            case 46 -> 60;
            case 47 -> 61;
            case 48 -> 51;
            case 49 -> 0;
            case 50 -> 55;
            case 51 -> 2;
            case 52 -> 62;
            case 53 -> 5;
            case 54 -> 3;
            case 55 -> 57;
            case 56 -> 59;
            case 57 -> 30;
            case 58 -> 49;
            case 59 -> 13;
            case 60 -> 58;
            case 61 -> 25;
            case 62 -> 29;
            default -> 12;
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
        NumberSetting$2.j[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "]nr^\u000e1Vac\u0011i3CjcZR";
        objectArray[1] = Integer.TYPE;
        NumberSetting$2.j[1] = "java/lang/Integer";
        objectArray[2] = "O\u0004\u0002 \u0006\"S\u001e\u0000|\u001c6C\u001dKm\u0018>E\u0018\u0011 \u001d:P\u001aK\u023b";
        objectArray[3] = "V]\u007fk:}JG}7 iZD6&$a\\Alk)xP\u0001k <|PA\u007fk\u000bgU@j\u0016-|MFv\"";
        objectArray[4] = Void.TYPE;
        NumberSetting$2.j[4] = "java/lang/Void";
        objectArray[5] = "Rs\u000e\u001a\u0013PY|\u001fUr^Rw\u001b\u000f";
        objectArray[6] = "`35l,\u00165.vdA\u02ffY.>cp\u0015%=dcA";
        objectArray[7] = "pYSK:|c\u0003Sz9fc6G\u001e%m\u001f\u0010R\u00012a&PI\u001aX";
        objectArray[8] = "%Qho\u001a\\pL+gw\u017b\u001cLc`F_`_9`w\u0006w\u0019*t\u0018TdD \u001d";
        objectArray[9] = "z3!q\"\u001eii!@>\u000bq\u007f1\u0007.bm~'*![-e<@/Sh3><<\th\u0002";
        objectArray[10] = "W^a}Vy\u0002C\"u;\u0176n\u00169wJq\r\u0010\"s\u0006";
        objectArray[11] = "$iv\r\u0005J\"rrAlRswT\u0015\rOtlq;\u0002Gefr|\u0014UeaoETN~\u000b5\u0017VQwdg\u0004\u000b[\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\"<\u000b\r\u0010\u001a$'\u000fAy\u0016u\")\u0015\u0018\u001fr9\f;\u0017\u0017c3\u000f|\u0001\u0005c4\u0012EA\u001ex^";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NumberSetting$2.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                NumberSetting$2.i[n] = clazz = Class.forName(j[n]);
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
        Field field = NumberSetting$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NumberSetting$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = NumberSetting$2.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = NumberSetting$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NumberSetting$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NumberSetting$2.e(clazz3, string2, clazz2)) != null) {
                    NumberSetting$2.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NumberSetting$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NumberSetting$2.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NumberSetting$2.j(415968677554126L, 0L);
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
        Method method = NumberSetting$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NumberSetting$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = NumberSetting$2.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = NumberSetting$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NumberSetting$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NumberSetting$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        NumberSetting$2.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NumberSetting$2.j(415968677554126L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NumberSetting$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NumberSetting$2.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NumberSetting$2.j(415968677554126L, 0L);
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
            if (c == 'u' || c == '\u00c2' || c == '\u00d3' || c == 'h') {
                field = NumberSetting$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'u' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NumberSetting$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NumberSetting$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NumberSetting$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NumberSetting$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

