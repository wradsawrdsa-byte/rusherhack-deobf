/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class Setting$SettingCommand<T extends Setting<?>>
extends AbstractCommand {
    public final T setting;
    private static final long b = RusherhackImpl47.a(4260355495053578123L, 4096404182751560212L, MethodHandles.lookup().lookupClass()).a(79975301484703L);
    private static final Object[] d = new Object[4];
    private static final String[] g = new String[4];

    @Override
    public boolean isHidden() {
        return (2 ^ 3) != 0;
    }

    public Setting$SettingCommand(AbstractCommand abstractCommand, T object) {
        super(abstractCommand, ((Setting)((Object)setting$SettingCommand2)).getFullName().toLowerCase(), ((Setting)((Object)setting$SettingCommand2)).getDescription());
        Setting$SettingCommand setting$SettingCommand = setting$SettingCommand2;
        Setting$SettingCommand<T> setting$SettingCommand2 = object;
        object = setting$SettingCommand;
        ((Setting$SettingCommand)object).setting = setting$SettingCommand2;
    }

    public T getSetting() {
        long l = b ^ 0x459F60C8BB11L;
        return this.setting;
    }

    static {
        Setting$SettingCommand.a();
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 41;
            case 2 -> 21;
            case 3 -> 37;
            case 4 -> 12;
            case 5 -> 19;
            case 6 -> 8;
            case 7 -> 63;
            case 8 -> 58;
            case 9 -> 46;
            case 10 -> 6;
            case 11 -> 38;
            case 12 -> 36;
            case 13 -> 54;
            case 14 -> 24;
            case 15 -> 52;
            case 16 -> 57;
            case 17 -> 15;
            case 18 -> 25;
            case 19 -> 14;
            case 20 -> 3;
            case 21 -> 17;
            case 22 -> 30;
            case 23 -> 39;
            case 24 -> 48;
            case 25 -> 1;
            case 26 -> 32;
            case 27 -> 43;
            case 28 -> 61;
            case 29 -> 10;
            case 30 -> 5;
            case 31 -> 34;
            case 32 -> 31;
            case 33 -> 28;
            case 34 -> 60;
            case 35 -> 9;
            case 36 -> 13;
            case 37 -> 27;
            case 38 -> 18;
            case 39 -> 42;
            case 40 -> 51;
            case 41 -> 59;
            case 42 -> 44;
            case 43 -> 33;
            case 44 -> 47;
            case 45 -> 26;
            case 46 -> 62;
            case 47 -> 7;
            case 48 -> 22;
            case 49 -> 49;
            case 50 -> 35;
            case 51 -> 56;
            case 52 -> 45;
            case 53 -> 16;
            case 54 -> 2;
            case 55 -> 20;
            case 56 -> 11;
            case 57 -> 4;
            case 58 -> 23;
            case 59 -> 55;
            case 60 -> 40;
            case 61 -> 53;
            case 62 -> 29;
            default -> 50;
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
        Setting$SettingCommand.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] = "\u00057\u001bd2|\u0019-\u00198(h\t.R)/{\u000fk\u000f/4}\u0003+\u001bd\u0013l\u001e1\u0015$'-9 \b>)g\r\u0006\u0013'-h\u0004!";
        objectArray[1] = "TW\rfZ8HM\u000f:@,XND+G?^\u000b\u0019-\\9RK\rf{(OQ\u0003&O";
        objectArray[2] = "z'e]\u0002\u0001q(t\u0012c\u000fz#pH";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "\u001b\b2Q<qZM'!5l^\u000f/G!\u0001\u001b\u001f!\\qxCMuS";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Setting$SettingCommand.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Setting$SettingCommand.d[n] = clazz = Class.forName(g[n]);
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
        Field field = Setting$SettingCommand.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Setting$SettingCommand.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Setting$SettingCommand.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Setting$SettingCommand.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Setting$SettingCommand.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Setting$SettingCommand.a(clazz3, string2, clazz2)) != null) {
                    Setting$SettingCommand.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Setting$SettingCommand.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Setting$SettingCommand.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Setting$SettingCommand.b(173546873137943L, 0L);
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
        Method method = Setting$SettingCommand.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Setting$SettingCommand.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Setting$SettingCommand.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = Setting$SettingCommand.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Setting$SettingCommand.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Setting$SettingCommand.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Setting$SettingCommand.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Setting$SettingCommand.b(173546873137943L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Setting$SettingCommand.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Setting$SettingCommand.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Setting$SettingCommand.b(173546873137943L, 0L);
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
            if (c == 'n' || c == '\u00ca' || c == '\u00e5' || c == 'm') {
                field = Setting$SettingCommand.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Setting$SettingCommand.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Setting$SettingCommand.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/Setting$SettingCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Setting$SettingCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

