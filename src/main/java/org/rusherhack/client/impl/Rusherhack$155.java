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
import net.minecraft.class_2561;
import net.minecraft.class_357;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoReconnect;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$155
extends class_357 {
    public final /* synthetic */ AutoReconnect field60;
    private static final long a = RusherhackImpl47.a(2954391209181823623L, -5240586187687930004L, MethodHandles.lookup().lookupClass()).a(269002124406158L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public void method_25346() {
        long l = a ^ 0x6FBB1EDED2A7L;
        Rusherhack$155 c_E8B4E7 = this;
        c_E8B4E7.method_25355(class_2561.method_43470(b + this.field60.field188.format(c_E8B4E7.field60.field72.getValue()) + "s"));
    }

    public Rusherhack$155(AutoReconnect module_7A6F06, int n, int n2, int n3, int n4, class_2561 object, double d) {
        Rusherhack$155 c_E8B4E7 = object2;
        Object object2 = object;
        object = c_E8B4E7;
        ((Rusherhack$155)object).field60 = module_7A6F06;
    }

    @Override
    public void method_25344() {
        long l = a ^ 0x4248070AF32CL;
        this.field60.invoke14 = System.currentTimeMillis();
        double d = this.field60.field72.getMaximum();
        this.field60.field72.setValue(MathUtils.clamp(this.field_22753 * d, this.field60.field72.getMinimum(), this.field60.field72.getMaximum()));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[31];
        d = new String[31];
        Rusherhack$155.a();
        long l = a ^ 0x26B30A39D26AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0084\u00ff\u00c9\u00aa\u00fe\u00ac\b\u00e7".getBytes("ISO-8859-1"));
                b = Rusherhack$155.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 10;
            case 2 -> 39;
            case 3 -> 36;
            case 4 -> 15;
            case 5 -> 7;
            case 6 -> 40;
            case 7 -> 16;
            case 8 -> 26;
            case 9 -> 0;
            case 10 -> 57;
            case 11 -> 58;
            case 12 -> 38;
            case 13 -> 12;
            case 14 -> 1;
            case 15 -> 51;
            case 16 -> 2;
            case 17 -> 21;
            case 18 -> 27;
            case 19 -> 56;
            case 20 -> 19;
            case 21 -> 28;
            case 22 -> 35;
            case 23 -> 53;
            case 24 -> 14;
            case 25 -> 45;
            case 26 -> 31;
            case 27 -> 54;
            case 28 -> 8;
            case 29 -> 29;
            case 30 -> 11;
            case 31 -> 17;
            case 32 -> 44;
            case 33 -> 5;
            case 34 -> 9;
            case 35 -> 30;
            case 36 -> 4;
            case 37 -> 23;
            case 38 -> 43;
            case 39 -> 22;
            case 40 -> 13;
            case 41 -> 59;
            case 42 -> 24;
            case 43 -> 20;
            case 44 -> 33;
            case 45 -> 60;
            case 46 -> 25;
            case 47 -> 55;
            case 48 -> 42;
            case 49 -> 61;
            case 50 -> 47;
            case 51 -> 48;
            case 52 -> 49;
            case 53 -> 32;
            case 54 -> 37;
            case 55 -> 50;
            case 56 -> 41;
            case 57 -> 62;
            case 58 -> 6;
            case 59 -> 18;
            case 60 -> 46;
            case 61 -> 34;
            case 62 -> 52;
            default -> 3;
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
        Rusherhack$155.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "]'h\u0013\u0006\u0006R>j\\l\u0017T/s\u0013D4X4s\u0013\\";
        objectArray[1] = "\u0006op*Jh\r`ae+f\u0006ke?";
        objectArray[2] = "ht\u0015LZPc{\u0004\u0003'Hp|\rJ";
        objectArray[3] = "Hg\nW\u0004\"T}\b\u000b\u001e6D~C\u001a\u001a>B{\u0019W\u001f:WyC\u0204";
        objectArray[4] = "\u001d\u0004F7Y\u0013\u0001\u001eDkC\u0007\u0011\u001d\u000fzG\u000f\u0017\u0018U7B\u000b\u0002\u001a\u000f\u012c";
        objectArray[5] = "@O/eJE\\U-9PQLVf(WBJ\u0013;.LDFS/ekU[I!%_";
        objectArray[6] = "ms\u0006`Rlqi\u0004<HxajO-Okg/\u0012+Tmko\u0006`nloc\u0004<s|vu\b G";
        objectArray[7] = "h\u00018\u0016`\u0004h\u0001/Jl\u000brJ/Tl\u001eu;~\r;\\";
        objectArray[8] = "(*F-D\u001c(*QqH\u00132aQoH\u00065\u0010\u00071\u001cE";
        objectArray[9] = Void.TYPE;
        Rusherhack$155.d[9] = "java/lang/Void";
        objectArray[10] = "e|tBh~nse\r\bgb\u007fgQ";
        objectArray[11] = "\u0011\n~*\u0017\u001b\u001a\u0005oej\u000e\b\u001fm&";
        objectArray[12] = Long.TYPE;
        Rusherhack$155.d[12] = "java/lang/Long";
        objectArray[13] = "gNCpn\u001b{TA,t\u000fkW\n=s\u001cm\u0012Q*u\u0002{\u0012i?h\u0006]HM2o";
        objectArray[14] = Double.TYPE;
        Rusherhack$155.d[14] = "java/lang/Double";
        objectArray[15] = "\u0011Eh\u0019\u001f^\u001aJyVu]\u000eFr\u001d";
        objectArray[16] = "g\u0002P_FL;\\OB%H6NjNCF>OJ/\u001aNj\u000e\u0011S\\\u001c8L/";
        objectArray[17] = "\u0018\u0006R7\u000f+\u0003\u001bML\\\"\u000b\u0002A02|IVJsQ~\u0012\u0017LL\u000b#\n\u0002Q!\r.@\u0015(";
        objectArray[18] = "3\u0019\u0002.]H~\u0019\u0007z2[~\t\u0012~TL_\u0012\r~wQg\u0017\th2\u0000aI\u0014*HBq\u001d\u0015\u0013";
        objectArray[19] = "M]7\u000bV*\u0016[cA3\u00bdwY5HUw\t\t0O\r";
        objectArray[20] = "T3!`v\u0011R1.:LB\u00021\u0001n(P\u0002Mf?}OP.dd<Io";
        objectArray[21] = "L}\fA*:\u0007)SZS.\u0019$\bSSt\fp\u0013\u001bh~\u001f\"\u0000+b4@3]\u0010h'\u0012 m\u001a\"x\u0003}V\u00101*\u0010M\\Zn;MvVI<(}";
        objectArray[22] = "\\\tQ\u0007*h\u0000WN\u001aIl\rEk\u001e9b\u0005DKwvjQ\u0005\u0010\u000b08\u0003G.";
        objectArray[23] = "\u00191/QuVI4(\tJ\u0132\"7gH:KIk9W'";
        objectArray[24] = "EL?kc!\u0019\u001b/t\u0000)\u0015^4}l\u001bD\u0019h%8LAD/\u007fy!GIeh\u0000q\u001aGlwju\u0005F+\u001a";
        objectArray[25] = "t\u0017yK45/\u0011-\u0001Q9/E%\u001c\u0006mt\u0017|KQf?\u0015?@jl,G,";
        objectArray[26] = "W\u0004g\u0017_zR\u0012b\u0013cmY\u0002rK\u000e_W\u001beBc0OBf\u001fX:\\\u0010u/";
        objectArray[27] = "F!\u0013Kld\u001d'G\u0001\tc\u0011bK\u0017eQF#\u0010M4\u0006Ap@\u0001jk\u001d'P\u001e\t8\u001feS\u001aq}\u0004eNp";
        objectArray[28] = "g~\\6197{[n\u000e\u019d\\-E*uz26X5";
        objectArray[29] = "Q\u001e<6\b5\u0001\u001b;n7\u0152j\u0014&jKr\u0010V6>J";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "qMM\\L^-\u0013RA/N \u0001lEKH }\u0003]\u0012K}F\tN@XMCQWW_5\u0006JWJ5";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$155.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$155.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$155.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$155.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$155.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$155.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$155.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$155.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$155.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$155.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$155.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$155.b(102307050032313L, 0L);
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
        Method method = Rusherhack$155.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$155.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$155.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$155.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$155.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$155.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$155.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$155.b(102307050032313L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$155.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$155.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$155.b(102307050032313L, 0L);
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
            if (c == '\u00e0' || c == '\u00ec' || c == 'V' || c == '\u00d2') {
                field = Rusherhack$155.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$155.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$155.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$155" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$155.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

