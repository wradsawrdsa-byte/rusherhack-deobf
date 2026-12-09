/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl2 {
    private final class_243 field144;
    private final class_2350 field416;
    private final class_243 decrypt9;
    private final class_243 field490;
    private final class_243 decode3;
    private static final DecimalFormat string132;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public class_243[] field238() {
        long l = a ^ 0x5F00DB2FC6FL;
        class_243[] class_243Array = new class_243[4];
        class_243Array[3 >> 2] = this.decrypt9;
        class_243Array[2 ^ 3] = this.field490;
        class_243Array[2] = this.field144;
        class_243Array[3] = this.decode3;
        return class_243Array;
    }

    public class_243 U() {
        long l = a ^ 0x5FA2057CB44EL;
        return this.field490;
    }

    private boolean method26(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, class_243 class_2436, class_243 class_2437, class_243 class_2438, class_243 object) {
        boolean bl;
        block20: {
            block21: {
                long l = a ^ 0x153E7DCCE67FL;
                String[] stringArray = RenderImpl3.field48();
                RenderImpl2 c_151FDE = object2;
                Object object2 = object;
                object = c_151FDE;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = class_2432.equals(class_2433);
                                                if (stringArray != null) break block20;
                                                if (bl) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RenderImpl2.a(class_1512);
                                            }
                                            bl = class_2434.equals(class_2435);
                                            if (stringArray != null) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RenderImpl2.a(class_1513);
                                        }
                                        if (bl) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RenderImpl2.a(class_1514);
                                    }
                                    bl = class_2436.equals(class_2437);
                                    if (stringArray != null) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw RenderImpl2.a(class_1515);
                                }
                                if (bl) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw RenderImpl2.a(class_1516);
                            }
                            bl = class_2438.equals(object2);
                            if (stringArray != null) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw RenderImpl2.a(class_1517);
                        }
                        if (bl) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw RenderImpl2.a(class_1518);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw RenderImpl2.a(class_1519);
                }
            }
            bl = false;
        }
        return bl;
    }

    public String toString() {
        long l = a ^ 0x6F9B84BAF1B4L;
        String string = this.field144.toString();
        String string2 = this.decode3.toString();
        String string3 = this.field490.toString();
        String string4 = this.decrypt9.toString();
        long unused0 = 0x56ED9A175788A518L ^ l;
        long unused1 = 0x358B5A9D23A0C930L ^ l;
        long unused2 = 0x115B8638D07B09FAL ^ l;
        long unused3 = 0x2AB9F78A6C1B42C7L ^ l;
        return super.toString() + "{topLeft=" + string4 + ", topRight=" + string3 + ", bottomLeft=" + string2 + ", bottomRight=" + string + "}";
    }

    public class_243 field236() {
        long l = a ^ 0x4BAEBF2A7CD9L;
        return this.field144;
    }

    public RenderImpl2(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 class_2435, class_2350 object) {
        RenderImpl2 c_151FDE = object2;
        Object object2 = object;
        Object object3 = object = c_151FDE;
        Object object4 = object;
        object();
        ((RenderImpl2)object).decrypt9 = class_2432;
        ((RenderImpl2)object4).field490 = class_2433;
        ((RenderImpl2)object4).decode3 = class_2434;
        ((RenderImpl2)object3).field144 = class_2435;
        ((RenderImpl2)object3).field416 = object2;
    }

    public class_2350 field586() {
        long l = a ^ 0x5D4D5B312320L;
        return this.field416;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public int hashCode() {
        CallSite callSite;
        long l = a ^ 0x51125C9C0364L;
        String[] stringArray = RenderImpl3.field48();
        try {
            Object[] objectArray = new Object[4];
            objectArray[2 & 5] = this.decrypt9;
            objectArray[5 >> 2] = this.field490;
            objectArray[2] = this.field144;
            objectArray[3] = this.decode3;
            callSite = RenderImpl2.b("d", (Object)objectArray, (long)8338211708045002114L, (long)l);
            if (Setting.string140()) {
                RenderImpl2.b("d", (Object)new String[2], (long)8337655682015486271L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RenderImpl2.a(class_1512);
        }
        return (int)callSite;
    }

    public class_243 field637() {
        long l = a ^ 0x761B82547A5BL;
        return this.decode3;
    }

    private boolean invoke52(RenderImpl2 c_151FDE) {
        boolean bl;
        block21: {
            block22: {
                boolean bl2;
                block19: {
                    long l = a ^ 0x7A3FBF6D60A4L;
                    String[] stringArray = RenderImpl3.field48();
                    RenderImpl2 c_151FDE2 = c_151FDE3;
                    RenderImpl2 c_151FDE3 = c_151FDE;
                    c_151FDE = c_151FDE2;
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        RenderImpl2 c_151FDE4 = c_151FDE;
                                                        bl2 = c_151FDE4.method26(c_151FDE.decrypt9, c_151FDE3.decrypt9, c_151FDE4.field490, c_151FDE3.field490, c_151FDE.decode3, c_151FDE3.decode3, c_151FDE.field144, c_151FDE3.field144);
                                                        if (stringArray != null) break block19;
                                                        if (!bl2) {
                                                        }
                                                        break block20;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw RenderImpl2.a(class_1512);
                                                    }
                                                    RenderImpl2 c_151FDE5 = c_151FDE;
                                                    bl2 = c_151FDE5.method26(c_151FDE.decrypt9, c_151FDE3.field490, c_151FDE5.field490, c_151FDE3.field144, c_151FDE.decode3, c_151FDE3.decode3, c_151FDE.field144, c_151FDE3.decrypt9);
                                                    if (stringArray != null) break block19;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw RenderImpl2.a(class_1513);
                                                }
                                                if (!bl2) {
                                                }
                                                break block20;
                                            }
                                            catch (class_151 class_1514) {
                                                throw RenderImpl2.a(class_1514);
                                            }
                                            RenderImpl2 c_151FDE6 = c_151FDE;
                                            bl2 = c_151FDE6.method26(c_151FDE.decrypt9, c_151FDE3.decode3, c_151FDE6.field490, c_151FDE3.field144, c_151FDE.decode3, c_151FDE3.decrypt9, c_151FDE.field144, c_151FDE3.field490);
                                            if (stringArray != null) break block19;
                                        }
                                        catch (class_151 class_1515) {
                                            throw RenderImpl2.a(class_1515);
                                        }
                                        if (!bl2) {
                                        }
                                        break block20;
                                    }
                                    catch (class_151 class_1516) {
                                        throw RenderImpl2.a(class_1516);
                                    }
                                    RenderImpl2 c_151FDE7 = c_151FDE;
                                    bl = c_151FDE7.method26(c_151FDE.decrypt9, c_151FDE3.field144, c_151FDE7.field490, c_151FDE3.decrypt9, c_151FDE.decode3, c_151FDE3.field490, c_151FDE.field144, c_151FDE3.decode3);
                                    if (stringArray != null) break block21;
                                }
                                catch (class_151 class_1517) {
                                    throw RenderImpl2.a(class_1517);
                                }
                                if (!bl) break block22;
                            }
                            catch (class_151 class_1518) {
                                throw RenderImpl2.a(class_1518);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1519) {
                        throw RenderImpl2.a(class_1519);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public class_243 invoke84() {
        long l = a ^ 0xEA5767743EFL;
        return this.decrypt9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        Object object2;
        Object object3;
        block14: {
            Object object4;
            String[] stringArray;
            block12: {
                long l = a ^ 0x74917BEEEC10L;
                stringArray = RenderImpl3.field48();
                RenderImpl2 c_151FDE = object3;
                object3 = object;
                object = c_151FDE;
                try {
                    try {
                        object4 = object;
                        if (stringArray != null) break block12;
                        if (object4 == object3) {
                            return 3 >> 1 != 0;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl2.a(class_1512);
                    }
                }
                catch (class_151 class_1513) {
                    throw RenderImpl2.a(class_1513);
                }
                object4 = object3;
            }
            try {
                try {
                    try {
                        if (object4 == null) return false;
                        object2 = object.getClass();
                        if (stringArray != null) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw RenderImpl2.a(class_1514);
                    }
                    if (object2 != object3.getClass()) {
                        return false;
                    }
                }
                catch (class_151 class_1515) {
                    throw RenderImpl2.a(class_1515);
                }
            }
            catch (class_151 class_1516) {
                throw RenderImpl2.a(class_1516);
            }
            object2 = object3;
        }
        object3 = (RenderImpl2)object2;
        return ((RenderImpl2)object).invoke52((RenderImpl2)object3);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x46CE;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl2", exception);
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
            RenderImpl2.c[n2] = RenderImpl2.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RenderImpl2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl2" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 8;
            case 2 -> 22;
            case 3 -> 41;
            case 4 -> 40;
            case 5 -> 51;
            case 6 -> 54;
            case 7 -> 33;
            case 8 -> 14;
            case 9 -> 52;
            case 10 -> 9;
            case 11 -> 49;
            case 12 -> 63;
            case 13 -> 53;
            case 14 -> 15;
            case 15 -> 6;
            case 16 -> 25;
            case 17 -> 61;
            case 18 -> 47;
            case 19 -> 16;
            case 20 -> 26;
            case 21 -> 0;
            case 22 -> 28;
            case 23 -> 31;
            case 24 -> 38;
            case 25 -> 11;
            case 26 -> 4;
            case 27 -> 32;
            case 28 -> 7;
            case 29 -> 45;
            case 30 -> 18;
            case 31 -> 1;
            case 32 -> 27;
            case 33 -> 24;
            case 34 -> 3;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 37;
            case 38 -> 62;
            case 39 -> 42;
            case 40 -> 20;
            case 41 -> 23;
            case 42 -> 10;
            case 43 -> 5;
            case 44 -> 50;
            case 45 -> 2;
            case 46 -> 60;
            case 47 -> 17;
            case 48 -> 57;
            case 49 -> 35;
            case 50 -> 30;
            case 51 -> 59;
            case 52 -> 56;
            case 53 -> 44;
            case 54 -> 36;
            case 55 -> 46;
            case 56 -> 34;
            case 57 -> 19;
            case 58 -> 48;
            case 59 -> 58;
            case 60 -> 12;
            case 61 -> 13;
            case 62 -> 29;
            default -> 21;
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
        RenderImpl2.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "g3]\u0017I\u0014{)_KS\u0000k*\u0014ZW\bm/N\u0017R\fx-\u0014K^\u000fl$H\u0017\u0247";
        objectArray[1] = "\u001f\u001c\u000f2{&\u001f\u001c\u0018nw)\u0005W\u0018pw<\u0002&I/#\u007f";
        objectArray[2] = "\r\u000eCI\\\\\r\u000eT\u0015PS\u0017ET\u000bPF\u00104\u0005S\u0002";
        objectArray[3] = "x|9nl\u0013ss(!\r\u001dxx,{";
        objectArray[4] = Boolean.TYPE;
        RenderImpl2.f[4] = "java/lang/Boolean";
        objectArray[5] = "q\u0001)C.bm\u001b+\u001f4v}\u0018`\u000e0~{\u001d:C5zn\u001f`\u001f9yz\u0016<C\u057d";
        objectArray[6] = "-\u0015IF~}X5BIo2%-QNf{M";
        objectArray[7] = "\\\u000fc\u0013X8\\\u000ftOT7FDtQT\"A5&\b\u0004";
        objectArray[8] = "\u000f\u0006I\u001d<:\u0013\u001cKA&.\u0003\u001f\u0000P!=\u0005Z]V:;\t\u001aI\u001d\u001d*\u0014\u0000G])";
        objectArray[9] = "\u0011\u0003vKI\u0003d#}DXL\u0019;nCQ\u0005q";
        objectArray[10] = Void.TYPE;
        RenderImpl2.f[10] = "java/lang/Void";
        objectArray[11] = "o\f*-\\\u0004q\u00040b=\u0013o\b?8\u0001";
        objectArray[12] = ".3fW\u0015b[\u0013mX\u0004-:\u001dfS\u0000wN";
        objectArray[13] = Integer.TYPE;
        RenderImpl2.f[13] = "java/lang/Integer";
        objectArray[14] = " MI}C\f+BX2>\u00148EQ{";
        objectArray[15] = "\ffV3ZHJ9K28\u052b1?\u000f>\u0000OV?\u000e%B*";
        objectArray[16] = "O4w%8G\f? tR\u0013\u000f;s~)~Lwh'o\u001b\u001a8h`REJ;\"\u007f5EK `\u001a";
        objectArray[17] = "\u0001X9~wp^X7u\u0012\u00d0:\u00027hkvAX.c|\u000b\u0005X1tsg\u0004E3t\u0012";
        objectArray[18] = "<ZjZ\b\u001f#@$0\u0135rcK7\u000f\u0007K @`^";
        objectArray[19] = "P7\u0006)\u000b\u0001O-HC\u0222lP7\u0006)\u000b\u0001O-HCUPKlS$UQP.6";
        objectArray[20] = "ial_qyv{\"5\u019c\u00146p1\n~-u{f[";
        objectArray[21] = "G;b\u0016\\IX!,|\u0200$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0000VLg8EC]\u001b6REKI\u001e2k\u0006@\u001eOXk\u000eT\u001bKa(\u0005\u0003J!a \u0011\u0006N\u0018\"+FW$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0002\u0018\\`7\u001b\u0002\u0019G\"R";
        objectArray[22] = "*4|Q+\u00145.2;\u0423yu%!\u0004$@6.vU";
        objectArray[23] = "`\"9$\u0018Z?\"7/}\u00c5[x72\u0004\\ \".9\u0013!";
        objectArray[24] = "\u0001KRH\u0016\u0000\u001eQ\u001c\"\u0388m^\u0011\u001a\u001f\u0018T\\U\u0001\u001f";
        objectArray[25] = "{s\u0016V|e,-\u0018\u0017D{\"2\u0013gtktw\u001d\u0001{v,(sV \"%w\u0001\u0000%bsI";
        objectArray[26] = "58=`xq*\"s\nt\u001cn:s5x,(8=4\u001d!2%2o-g0k3\n";
        objectArray[27] = "Zqw\u0004DHEk9n\u045f%\u0005`*QK\u001cFk}\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[28] = ",s\u0012D[\u0006oxE\u00151CrZ\u0003\u0001PYz\u0001\u0016\u0011\rU.{\u0019FNT\u0015";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl2.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl2.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RenderImpl2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl2.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl2.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl2.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl2.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl2.b(231263872089399L, 0L);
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
        Method method = RenderImpl2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl2.a(l, l2);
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
                clazz3 = RenderImpl2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl2.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl2.b(231263872089399L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl2.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl2.b(231263872089399L, 0L);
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
            if (c == '\u00cc' || c == 'I' || c == '\u00a2' || c == 'G') {
                field = RenderImpl2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

