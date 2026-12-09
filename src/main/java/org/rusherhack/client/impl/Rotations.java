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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rotations
extends Module {
    public final BooleanSetting field255;
    public static Rotations field343;
    public final BooleanSetting invoke107;
    private float string156;
    private float invoke56;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public Rotations() {
        super(RusherhackImpl15.string74("OZiTi\\r[n"), "Control global rotation settings", ModuleCategory.CLIENT);
        long l = a ^ 0x298FC0F9518L;
        Rotations module_7CFFA3 = this;
        Rotations module_7CFFA32 = this;
        long unused0 = 0x12E4E6EB57930EAAL ^ l;
        long unused1 = 0x19D6D645035AC300L ^ l;
        Rotations module_7CFFA33 = this;
        long unused2 = 0x370ED9CDDD3CFDEDL ^ l;
        long unused3 = 0x3C279BF5027E4F5CL ^ l;
        module_7CFFA32.invoke107 = new BooleanSetting(RusherhackImpl15.string74("PZkP[\\e"), "Fix rotations on strict servers like 2b2t", (4 ^ 5) != 0);
        Rotations module_7CFFA34 = this;
        long unused4 = 0x5561A151BA65F1CL ^ l;
        long unused5 = 0x643B7400C3C7471L ^ l;
        module_7CFFA32.field255 = new BooleanSetting(RusherhackImpl15.string74("eqT~P[\\e"), "Fix block placements while your rotations are being spoofed", 3 >> 2);
        module_7CFFA32.string156 = -999.0f;
        module_7CFFA3.invoke56 = -999.0f;
        field343 = module_7CFFA3;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.invoke107;
        module_7CFFA3.registerSettings(settingArray);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String a(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A21;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rotations", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            Rotations.c[n2] = Rotations.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rotations.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rotations" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 62;
            case 2 -> 63;
            case 3 -> 49;
            case 4 -> 2;
            case 5 -> 9;
            case 6 -> 51;
            case 7 -> 47;
            case 8 -> 29;
            case 9 -> 3;
            case 10 -> 12;
            case 11 -> 10;
            case 12 -> 1;
            case 13 -> 13;
            case 14 -> 58;
            case 15 -> 42;
            case 16 -> 26;
            case 17 -> 31;
            case 18 -> 14;
            case 19 -> 25;
            case 20 -> 34;
            case 21 -> 32;
            case 22 -> 20;
            case 23 -> 4;
            case 24 -> 8;
            case 25 -> 39;
            case 26 -> 6;
            case 27 -> 36;
            case 28 -> 17;
            case 29 -> 57;
            case 30 -> 56;
            case 31 -> 37;
            case 32 -> 60;
            case 33 -> 61;
            case 34 -> 40;
            case 35 -> 18;
            case 36 -> 43;
            case 37 -> 33;
            case 38 -> 0;
            case 39 -> 44;
            case 40 -> 28;
            case 41 -> 54;
            case 42 -> 52;
            case 43 -> 7;
            case 44 -> 50;
            case 45 -> 59;
            case 46 -> 11;
            case 47 -> 53;
            case 48 -> 48;
            case 49 -> 27;
            case 50 -> 22;
            case 51 -> 21;
            case 52 -> 38;
            case 53 -> 55;
            case 54 -> 45;
            case 55 -> 19;
            case 56 -> 15;
            case 57 -> 46;
            case 58 -> 24;
            case 59 -> 30;
            case 60 -> 35;
            case 61 -> 16;
            case 62 -> 23;
            default -> 5;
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
        Rotations.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = ")R\u001b\u0017n@5H\u0019KtT%KRZp\\#N\b\u0017}E/\u000e\u001a\\}A3R\u0019\u0017qZ\"U\u0010\\2x)D\tUyv'T\u0019^sG?";
        objectArray[1] = "\u0012\u0015\u001d|my\u000e\u000f\u001f wm\u001e\fT1se\u0018\t\u000e|va\r\u000bT\u0506";
        objectArray[2] = "\u0001L~a\"L\u001dV|=8X\rU7,?K\u000b\u0010j*$M\u0007P~a\u0012V\u0001R|.>j\u000bJm&>^";
        objectArray[3] = "(]\u000e\u0000ze#R\u001fO\u0016f-P\u001d\u0000:";
        objectArray[4] = Boolean.TYPE;
        Rotations.g[4] = "java/lang/Boolean";
        objectArray[5] = Float.TYPE;
        Rotations.g[5] = "java/lang/Float";
        objectArray[6] = "]\u001b|#\u001cNA\u0001~\u007f\u0006ZQ\u00025n\u0002RW\u0007o#\u000fK[G}h\u000fOG\u001b~#\u0003TV\u001cwh@v]\rna\u000b";
        objectArray[7] = "/g\u001cI^%\u0006^\u0000S\\y\u001cJ\u0010P\u0017h\u001bY\u0016\u0015Jn\u0000_\u001aU^%'N\u0007OPe\u0013\u0010";
        objectArray[8] = Void.TYPE;
        Rotations.g[8] = "java/lang/Void";
        objectArray[9] = "&R/^wt:H-\u0002m`*Kf\u0013ih,N<^\u03c1";
        objectArray[10] = "\b+7j-S\u0003$&%PK\u0010#/l";
        objectArray[11] = "e{NiiAyaL5sUib\u0007$tFo'L1~Z~'Z2yGi{@%~\u001aY|K4xFckL5YUyl";
        objectArray[12] = "{c${Dspl54%}{g1n";
        objectArray[13] = ",\\C\u0002j}-T\u0014=SU]kha\u0018!fK\u0011Ot n\u001c";
        objectArray[14] = "8o\",\r\u000ea';z|\u051b\u0001e';F\u00059;c!\u001b";
        objectArray[15] = "R\b\u0015d\u0007RT\u001fGrcM\u0003\rJq\u001fZ\u00149Fv\u001fV\b\rP\n^Z\u001e\tQ0\u0019\n\u0011\b+7\u001aE\n\u0007Gn\rRRb";
        objectArray[16] = "\u0014^i\u001e(HM\u0016pHY\u049d-Vk\n9\u0000@\u0000}Hh";
        objectArray[17] = "\u0010\"O1a\\\u0017:F(\u000b@C/Y7LP*p\u001agq\u0005\u001b/Xch>\u0010\"O1a\\\u0017:F(\u000b";
        objectArray[18] = "4\fkh\u0018\u001d6\u001e+~z\u02ca\n\\8k\u0013E6\u0002h4\u0000&5\t=m\u0019\u001akYb~z";
        objectArray[19] = "\u0019+\u0005;Z\u0018@c\u001cm+\u0203 !\u0000,\u0011\u0013\u0018\u007fD6L";
        objectArray[20] = "!j2;y]s+*}\u001f\u000e\u001e(*lvA\"vz3e\"!}/j|\u001e\u007f-py\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "vi Q\u001c0/!9\u0007m\u03c2OaoD\u00063=8']P";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rotations.i(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Rotations.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Rotations.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rotations.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Rotations.i(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Rotations.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rotations.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rotations.e(clazz3, string2, clazz2)) != null) {
                    Rotations.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rotations.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rotations.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rotations.j(867311660104104L, 0L);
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
        Method method = Rotations.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rotations.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Rotations.i(l, l2);
        Object object = f[n];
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
                clazz3 = Rotations.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rotations.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rotations.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rotations.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rotations.j(867311660104104L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rotations.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rotations.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rotations.j(867311660104104L, 0L);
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
            if (c == 'z' || c == 'm' || c == '\u00ba' || c == '\u00c2') {
                field = Rotations.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rotations.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rotations.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rotations" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rotations.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(Rotations.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

