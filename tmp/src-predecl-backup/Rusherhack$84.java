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
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_5321;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$84
/* [decompilation] original superclass was java.lang.Record */ 
implements TextSerializable {
    private final class_243 field491;
    private final class_5321<class_1937> B;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$84.class, "B;\u0477", "B", "\u0477"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$84.class, "B;\u0477", "B", "\u0477"}, this);
    }

    private Rusherhack$84(class_5321<class_1937> class_53212, class_243 object) {
        Rusherhack$84 c_799EE1 = object2;
        Object object2 = object;
        Object object3 = object = c_799EE1;
        ((Rusherhack$84)object3).B = class_53212;
        ((Rusherhack$84)object3).field491 = object2;
    }

    public class_5321<class_1937> invoke19() {
        long l = a ^ 0x263567A1B3D1L;
        return this.B;
    }

    public String string145() {
        Rusherhack$84 c_799EE1;
        long l;
        block6: {
            Object object;
            boolean bl;
            block4: {
                block5: {
                    l = a ^ 0x4B7992FD56D4L;
                    String string = Search.field608();
                    c_799EE1 = object;
                    try {
                        bl = c_799EE1.B.equals(class_1937.field_25181);
                        if (string == null) break block4;
                        if (!bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$84.a(class_1512);
                    }
                    long unused0 = 0x2F0F51EF2F5C0D2EL ^ l;
                    object = RusherhackImpl31.p("'$&");
                    break block6;
                }
                bl = c_799EE1.B.equals(class_1937.field_25180);
            }
            if (bl) {
                long unused1 = 0x68BD2D536EE302F9L ^ l;
                object = "nether";
            } else {
                long unused2 = 0x66C3639885841720L ^ l;
                object = RusherhackImpl31.p("-<'85%0&&");
            }
        }
        long unused3 = 0x58FF651880E7FEF0L ^ l;
        Object[] objectArray = new Object[4];
        objectArray[3 & 4] = object;
        objectArray[3 & 5] = c_799EE1.field491.method_10216();
        objectArray[2] = c_799EE1.field491.method_10214();
        objectArray[3] = c_799EE1.field491.method_10215();
        return Rusherhack$84.b("T", "%s:%s:%s:%s", (Object)objectArray, (long)2945798103297549063L, (long)l);
    }

    public boolean field57(String object) {
        Rusherhack$84 c_799EE1 = object2;
        Object object2 = object;
        object = c_799EE1;
        return (2 & 5) != 0;
    }

    @Override
    public boolean equals(Object object) {
        boolean bl;
        block19: {
            block20: {
                boolean bl2;
                block21: {
                    block22: {
                        Object object2;
                        Object object3;
                        String string;
                        block17: {
                            block18: {
                                long l = a ^ 0x1217A841402DL;
                                string = Search.field608();
                                Rusherhack$84 c_799EE1 = object3;
                                object3 = object;
                                object = c_799EE1;
                                try {
                                    try {
                                        object2 = object;
                                        if (string == null) break block17;
                                        if (object2 == object3) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$84.a(class_1512);
                                    }
                                    return (3 & 5) != 0;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$84.a(class_1513);
                                }
                            }
                            object2 = object3;
                        }
                        try {
                            bl = object2 instanceof Rusherhack$84;
                            if (string == null) break block19;
                            if (!bl) break block20;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$84.a(class_1514);
                        }
                        object3 = (Rusherhack$84)object3;
                        try {
                            try {
                                try {
                                    try {
                                        bl2 = ((Rusherhack$84)object3).B.equals(((Rusherhack$84)object).B);
                                        if (string == null) break block21;
                                        if (bl2) {
                                        }
                                        break block22;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Rusherhack$84.a(class_1515);
                                    }
                                    bl2 = ((Rusherhack$84)object3).field491.equals(((Rusherhack$84)object).field491);
                                    if (string == null) break block21;
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$84.a(class_1516);
                                }
                                if (bl2) {
                                }
                                break block22;
                            }
                            catch (class_151 class_1517) {
                                throw Rusherhack$84.a(class_1517);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1518) {
                            throw Rusherhack$84.a(class_1518);
                        }
                    }
                    bl2 = false;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public class_243 field517() {
        long l = a ^ 0x16601A164604L;
        return this.field491;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6C48;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$84", exception);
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
            Rusherhack$84.c[n2] = Rusherhack$84.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$84.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$84" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 41;
            case 2 -> 17;
            case 3 -> 14;
            case 4 -> 20;
            case 5 -> 21;
            case 6 -> 29;
            case 7 -> 12;
            case 8 -> 55;
            case 9 -> 13;
            case 10 -> 54;
            case 11 -> 28;
            case 12 -> 36;
            case 13 -> 44;
            case 14 -> 15;
            case 15 -> 62;
            case 16 -> 43;
            case 17 -> 45;
            case 18 -> 49;
            case 19 -> 22;
            case 20 -> 18;
            case 21 -> 25;
            case 22 -> 34;
            case 23 -> 2;
            case 24 -> 23;
            case 25 -> 40;
            case 26 -> 1;
            case 27 -> 10;
            case 28 -> 3;
            case 29 -> 52;
            case 30 -> 11;
            case 31 -> 50;
            case 32 -> 57;
            case 33 -> 58;
            case 34 -> 0;
            case 35 -> 63;
            case 36 -> 53;
            case 37 -> 32;
            case 38 -> 39;
            case 39 -> 48;
            case 40 -> 35;
            case 41 -> 38;
            case 42 -> 4;
            case 43 -> 24;
            case 44 -> 26;
            case 45 -> 47;
            case 46 -> 27;
            case 47 -> 33;
            case 48 -> 42;
            case 49 -> 31;
            case 50 -> 60;
            case 51 -> 37;
            case 52 -> 16;
            case 53 -> 61;
            case 54 -> 9;
            case 55 -> 5;
            case 56 -> 46;
            case 57 -> 59;
            case 58 -> 7;
            case 59 -> 56;
            case 60 -> 51;
            case 61 -> 8;
            case 62 -> 6;
            default -> 30;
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
        Rusherhack$84.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u001c\u001ewvXB\u0000\u0004u*BV\u0010\u0007>;F^\u0016\u0002dvCZ\u0003\u0000>\u05da";
        objectArray[1] = ">FaW'Z>Fv\u000b+U$\rv\u0015+@#| Jx\u0002";
        objectArray[2] = "O\u001eB@^\"D\u0011S\u000f4!P\u001dXD";
        objectArray[3] = Double.TYPE;
        Rusherhack$84.f[3] = "java/lang/Double";
        objectArray[4] = "%f~D\u0010\u00189||\u0018\n\f)\u007f7\t\u000e\u0004/zmD\u000b\u0000:x7\u03e2";
        objectArray[5] = "\\7T_iFW8E\u0010\u0014^D?LY";
        objectArray[6] = "**&\u0002'\u000e60$^=\u001a&3oO9\u0012 65\u00024\u000b,v4X<\u00176v.N?\u001e&,2\u0002\u0005\u0017$!$^\u001c\u00155-5";
        objectArray[7] = "Yar\u00195\u0019YaeE9\u0016C*e[9\u0003D[4\u0003k";
        objectArray[8] = "g^S`@\f{DQ<Z\u0018kG\u001a-^\u0010mB@`[\u0014x@\u001a\u033e";
        objectArray[9] = "\u0002}~}g1\u0002}i!k>\u00186i?k+\u001fG;j9o";
        objectArray[10] = "\u001f\u001c'J\u001c3j<,E\r|\u000b2'N\t&\u007f";
        objectArray[11] = "<&5\u0015\u0011l<&\"I\u001dc&m\"W\u001dv!\u001cp\u000eM";
        objectArray[12] = "v \u0012\u001cE`}/\u0003S$nv$\u0007\t";
        objectArray[13] = Boolean.TYPE;
        Rusherhack$84.f[13] = "java/lang/Boolean";
        objectArray[14] = "\rDk~6D\b\u0004d%NF]Pz/\tV4\u000ej\u007fvZ\u0005Uh p8\rDk~6D\b\u0004d%N";
        objectArray[15] = "\u0012\u000f\u0010[GvBAJ\\?7(KP\u0006_(H\u001f\u0018\u0004YO\u0013\bH\u0006X/G@J\u0000?";
        objectArray[16] = "\f=\u0014d\u001b/Or\u000e>z\"I>\u0006`\u0001O\u0000$\u0013j\u00041\n~T;z~\u000ex\u0006~\u0000wB)\u0013\u0004";
        objectArray[17] = "Ef\u0004P=\u0011\u00049E\u001aZ\u0000y<D\b:K\u0019h\f\n<,B\u007f\\\b=L\u00167^\u000eZ";
        objectArray[18] = "\u001cNb7\u001bp_\u0001xmzuMLy0\u0016G\u0019\b#nD\u0010\u001a]$o\u0018!A_{iz";
        objectArray[19] = "\\D*G-K\u001f\u000b0\u001dLN\rF1@ |Y\u0002k\u001eq+ZWl\u001f.\u001a\u0001U3\u0019L";
        objectArray[20] = "N@ \u001b\tvC\u0002\"\\c\u0504s\u0002d\u0001\u0003,\u0013V,\u0003\u0005K";
        objectArray[21] = "v_T\u0012\t;*J\u0014\u0012e')LJ\u00042su\u0018\u001eQeprFD\u0007\\**@O";
        objectArray[22] = "47\u001aP\t\u001a/7M\";knkLH\u001eR43JC";
        objectArray[23] = "`@\u007fD\u0012S{@(6\u0094\"8^.V\rBl\u0016,Pj\u0013=\u001d'L\u0010\u001aqL26";
        objectArray[24] = "_iU\tk\f\u0003|\u0015\t\u0007\u0010\u0000zK\u001fPD\\.\u001fK\u0007G[pE\u001c>\u001d\u0003vN";
        objectArray[25] = "\u0007I=\u0000~t\u001cIjr\u0479\u0005XQw\u0012ge\u001b\u001emH";
        objectArray[26] = "~A\u001aY2N*\t\u0018_U@\"C\u001fP).~A\u001aY2N*\t\u0018_U\u0011\u007f\u0004\u0015\u0003:\u0011}\u0004\u00069nV%Y\u001dY:\u001e'_z";
        objectArray[27] = "Y&\f{\u0007\rB&[\t\u0556|\u00018]i\u0018\u001cUp_o\u007f";
        objectArray[28] = "q_]j>q2\u0010G0_t ]Fm3Ft\u0019\u001c3c\u0011wL\u001b2= ,ND4_";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "\u001ewq=m.\u0005w&O|_M,}5\u007fg\u0007s\"4\u0015o@,:%-%\u001fs;O";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$84.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$84.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$84.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$84.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$84.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$84.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$84.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$84.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$84.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$84.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$84.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$84.b(882493430239555L, 0L);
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
        Method method = Rusherhack$84.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$84.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$84.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$84.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$84.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$84.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$84.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$84.b(882493430239555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$84.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$84.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$84.b(882493430239555L, 0L);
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
            if (c == '\u00d8' || c == 'z' || c == '\u00e4' || c == '\u00cd') {
                field = Rusherhack$84.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$84.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$84.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$84" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$84.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$84.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

