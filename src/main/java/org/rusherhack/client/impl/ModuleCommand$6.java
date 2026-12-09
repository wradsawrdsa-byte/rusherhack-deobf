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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$6
extends ModuleCommand {
    public final /* synthetic */ Spammer field341;
    private static final long d = RusherhackImpl47.a(3138300436303151656L, -3296532669551965993L, MethodHandles.lookup().lookupClass()).a(214859055379801L);
    private static final String m;
    private static final Object[] n;
    private static final String[] o;

    @Override
    public boolean isHidden() {
        return (3 ^ 3) != 0;
    }

    @CommandExecutor(subCommand={"reload"})
    public String string90() {
        long l = d ^ 0x65142BBC011L;
        ModuleCommand$6 c_8838FA = this;
        c_8838FA.field341.field287((3 ^ 3) != 0);
        c_8838FA.field341.field349();
        return StringCapture.$(m);
    }

    public ModuleCommand$6(Spammer module_A8CD24, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$6 c_8838FA = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_8838FA;
        ((ModuleCommand$6)iFeature).field341 = module_A8CD24;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = new Object[11];
        o = new String[11];
        ModuleCommand$6.h();
        long l = d ^ 0x5312CCB95288L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("C\u001d\u00d2;=\u00ff\u00d3\u00d7}Z+\u00eb\u00f3'\u00b9\u00b8Y\u0013v\u00ab\u00ea\u0002\u00f9\u000b".getBytes("ISO-8859-1"));
                m = ModuleCommand$6.d(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String d(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = ModuleCommand$6.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 44;
            case 2 -> 1;
            case 3 -> 10;
            case 4 -> 29;
            case 5 -> 11;
            case 6 -> 8;
            case 7 -> 36;
            case 8 -> 32;
            case 9 -> 55;
            case 10 -> 63;
            case 11 -> 40;
            case 12 -> 13;
            case 13 -> 38;
            case 14 -> 20;
            case 15 -> 43;
            case 16 -> 48;
            case 17 -> 14;
            case 18 -> 2;
            case 19 -> 60;
            case 20 -> 49;
            case 21 -> 18;
            case 22 -> 34;
            case 23 -> 50;
            case 24 -> 41;
            case 25 -> 52;
            case 26 -> 47;
            case 27 -> 59;
            case 28 -> 21;
            case 29 -> 42;
            case 30 -> 53;
            case 31 -> 26;
            case 32 -> 35;
            case 33 -> 57;
            case 34 -> 62;
            case 35 -> 9;
            case 36 -> 31;
            case 37 -> 6;
            case 38 -> 22;
            case 39 -> 7;
            case 40 -> 12;
            case 41 -> 0;
            case 42 -> 61;
            case 43 -> 33;
            case 44 -> 5;
            case 45 -> 58;
            case 46 -> 4;
            case 47 -> 30;
            case 48 -> 17;
            case 49 -> 46;
            case 50 -> 23;
            case 51 -> 16;
            case 52 -> 28;
            case 53 -> 19;
            case 54 -> 25;
            case 55 -> 45;
            case 56 -> 27;
            case 57 -> 24;
            case 58 -> 37;
            case 59 -> 39;
            case 60 -> 56;
            case 61 -> 54;
            case 62 -> 51;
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
        ModuleCommand$6.o[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = n;
        n[0] = "7i[\u000b.9+sYW4-;p\u0012F0%=uH\u000b5!(w\u0012\u028c";
        objectArray[1] = "WA62m1K[4nw%[X\u007f\u007fs-]]%2v)H_\u007f\u0235";
        objectArray[2] = Void.TYPE;
        ModuleCommand$6.o[2] = "java/lang/Void";
        objectArray[3] = Boolean.TYPE;
        ModuleCommand$6.o[3] = "java/lang/Boolean";
        objectArray[4] = "yT}8\u0018qeN\u007fd\u0002euM4u\u0005vs\byy\u0007iwH~8\u000bvqSws\u0004p8und\u0003jqe{f\u001eqdC";
        objectArray[5] = "1\u0001x5r\u001e:\u000eiz\u000f\u0006)\t`3";
        objectArray[6] = "L?2,&|G0#cGrL;'9";
        objectArray[7] = "j,B'ig#rW?Q\u023eS,\u001c&(&,m[7.XjvJ%a9!f\u001b0Q";
        objectArray[8] = "Rh\u000b.1\u007fQi\u0013'Nih\"\bd)~RfU6$ES\u007fU8u\u007f\u0017\"\u00075N";
        objectArray[9] = "\u0017d\u0006hr\u001cAs\u0005\f\u037d~H0\u000fp6A\u0001n\u001ah";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "#{36%\"j%&.\u001d\u0386\u001ax7&c-{3'wv\u001d";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$6.C(l, l2);
            object = ModuleCommand$6.n[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$6.n[n] = clazz = Class.forName(o[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ModuleCommand$6.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$6.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$6.C(l, l2);
        Object object = ModuleCommand$6.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$6.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$6.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$6.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$6.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$6.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$6.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$6.D(485254684231188L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ModuleCommand$6.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$6.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$6.C(l, l2);
        Object object = ModuleCommand$6.n[n];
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
                clazz3 = ModuleCommand$6.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$6.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$6.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$6.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$6.D(485254684231188L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$6.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$6.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$6.D(485254684231188L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a5' || c == '\u00eb' || c == 'X' || c == 'B') {
                field = ModuleCommand$6.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$6.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommand$6.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$6.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

