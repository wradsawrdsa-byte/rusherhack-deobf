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
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$3
extends ModuleCommand {
    public final /* synthetic */ ClickGUI string83;
    private static final long d = RusherhackImpl47.a(-4738706127497432823L, -8169842342689991309L, MethodHandles.lookup().lookupClass()).a(123302678784875L);
    private static final String m;
    private static final Object[] n;
    private static final String[] o;

    public ModuleCommand$3(ClickGUI module_653C6C, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$3 c_35E6E6 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_35E6E6;
        ((ModuleCommand$3)iFeature).string83 = module_653C6C;
    }

    @CommandExecutor(subCommand={"reset"})
    private String field192() {
        long l = d ^ 0x5104FF69E74CL;
        this.string83.reset();
        return PlayerMessage.$(m);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = new Object[9];
        o = new String[9];
        ModuleCommand$3.h();
        long l = d ^ 0x4739CEA1596CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00b9\u008a\u008b\u008f4\u00afYG\u0096V\b\u00e9Wv\t+".getBytes("ISO-8859-1"));
                m = ModuleCommand$3.d(byArray3).intern();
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
        Object object = ModuleCommand$3.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 6;
            case 2 -> 28;
            case 3 -> 48;
            case 4 -> 22;
            case 5 -> 19;
            case 6 -> 56;
            case 7 -> 63;
            case 8 -> 54;
            case 9 -> 39;
            case 10 -> 2;
            case 11 -> 26;
            case 12 -> 23;
            case 13 -> 27;
            case 14 -> 15;
            case 15 -> 47;
            case 16 -> 33;
            case 17 -> 43;
            case 18 -> 60;
            case 19 -> 0;
            case 20 -> 21;
            case 21 -> 17;
            case 22 -> 52;
            case 23 -> 50;
            case 24 -> 61;
            case 25 -> 35;
            case 26 -> 51;
            case 27 -> 20;
            case 28 -> 45;
            case 29 -> 42;
            case 30 -> 13;
            case 31 -> 62;
            case 32 -> 29;
            case 33 -> 41;
            case 34 -> 16;
            case 35 -> 44;
            case 36 -> 59;
            case 37 -> 9;
            case 38 -> 3;
            case 39 -> 14;
            case 40 -> 24;
            case 41 -> 37;
            case 42 -> 7;
            case 43 -> 58;
            case 44 -> 53;
            case 45 -> 1;
            case 46 -> 11;
            case 47 -> 10;
            case 48 -> 30;
            case 49 -> 49;
            case 50 -> 38;
            case 51 -> 25;
            case 52 -> 57;
            case 53 -> 8;
            case 54 -> 12;
            case 55 -> 5;
            case 56 -> 34;
            case 57 -> 31;
            case 58 -> 4;
            case 59 -> 36;
            case 60 -> 46;
            case 61 -> 18;
            case 62 -> 32;
            default -> 40;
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
        ModuleCommand$3.o[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = n;
        n[0] = "\u001b\t\u0002\ry\t\u0007\u0013\u0000Qc\u001d\u0017\u0010K@g\u0015\u0011\u0015\u0011\rb\u0011\u0004\u0017K\u0416";
        objectArray[1] = "+z+>,37`)b6''cbs2/!f8>7+4db\u0190";
        objectArray[2] = "|\u0019K>\u000fV`\u0003Ib\u0015Bp\u0000\u0002s\u0011Jv\u0005X>\u001cSzEYd\u0014O`ECr\u0017Fp\u001f_>-Or\u0012Ib0F`\u0018Mw\u0018";
        objectArray[3] = "\u00194r7)F\u0012;cxT^\u0001<j1";
        objectArray[4] = Boolean.TYPE;
        ModuleCommand$3.o[4] = "java/lang/Boolean";
        objectArray[5] = "n!lk;te.}$Zzn%y~";
        objectArray[6] = "\u00045u2\tE\b5wL\u03da<\u0000bw<\u000eDFw$/";
        objectArray[7] = "X#\u0015L\u001c\u0006\u001e6F_{\u0004\f3\u0013@{E\r6FR\u0015\u0018\u0004%\u0003<";
        Object[] objectArray2 = objectArray;
        objectArray[8] = ":\u0015p\n^$dP)\u00198x\u0000\u0016$\u0011A+~\u0015x\bRT:\u001dq\fG*9Ah\u001f8";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$3.C(l, l2);
            object = ModuleCommand$3.n[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$3.n[n] = clazz = Class.forName(o[n]);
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
        Field field = ModuleCommand$3.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$3.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$3.C(l, l2);
        Object object = ModuleCommand$3.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$3.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$3.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$3.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$3.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$3.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$3.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$3.D(392792873065531L, 0L);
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
        Method method = ModuleCommand$3.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$3.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$3.C(l, l2);
        Object object = ModuleCommand$3.n[n];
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
                clazz3 = ModuleCommand$3.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$3.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$3.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$3.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$3.D(392792873065531L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$3.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$3.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$3.D(392792873065531L, 0L);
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
            if (c == 'j' || c == '\u00e8' || c == 'N' || c == '\u00f8') {
                field = ModuleCommand$3.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$3.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModuleCommand$3.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$3.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

