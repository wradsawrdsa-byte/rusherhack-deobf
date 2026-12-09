/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.DataOutput;
import java.io.UTFDataFormatException;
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
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class DataOutputImpl
implements DataOutput {
    private int field548;
    public static final DataOutputImpl field586;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @Override
    public void writeBoolean(boolean bl) {
        long l = a ^ 0x4500EC381E8FL;
        boolean bl2 = bl;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(5 >> 2);
    }

    @Override
    public void write(byte[] object) {
        long l = a ^ 0x98A291DD3B1L;
        DataOutputImpl c_3105C0 = object2;
        Object object2 = object;
        object = c_3105C0;
        Object object3 = object2;
        Objects.requireNonNull(object3, "\u0018");
        ((DataOutputImpl)object).string150(((Object)object3).length);
    }

    public void invoke70() {
        long l = a ^ 0x3F844C716666L;
        this.field548 = 3 >> 2;
    }

    @Override
    public void writeByte(int n) {
        long l = a ^ 0x29AA2137D3F4L;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(3 >> 1);
    }

    @Override
    public void writeDouble(double d) {
        long l = a ^ 0x2EA7EEC4149CL;
        this.string150((int)8);
    }

    @Override
    public void writeFloat(float f) {
        long l = a ^ 0x4D752F865D91L;
        float f2 = f;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(4);
    }

    @Override
    public void writeShort(int n) {
        long l = a ^ 0xFAC7555D56FL;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(2);
    }

    @Override
    public void writeBytes(String object) {
        long l = a ^ 0x3B521C46DFFCL;
        DataOutputImpl c_3105C0 = object2;
        Object object2 = object;
        object = c_3105C0;
        Objects.requireNonNull(object2, "\t");
        ((DataOutputImpl)object).string150(((String)object2).length());
    }

    @Override
    public void writeInt(int n) {
        long l = a ^ 0x1B3CFBC6FD4EL;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(4);
    }

    public int invoke105() {
        long l = a ^ 0x9C4ECC22075L;
        return this.field548;
    }

    @Override
    public void writeChars(String object) {
        long l = a ^ 0x64605AC03A41L;
        DataOutputImpl c_3105C0 = object2;
        Object object2 = object;
        object = c_3105C0;
        Objects.requireNonNull(object2, "\u0002");
        ((DataOutputImpl)object).string150(Math.multiplyExact(((String)object2).length(), 2));
    }

    @Override
    public void writeChar(int n) {
        long l = a ^ 0x28F7C6D6CD1BL;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(2);
    }

    @Override
    public void writeUTF(String string) {
        Object object;
        int n;
        int n2;
        DataOutputImpl c_3105C0;
        long l;
        block23: {
            l = a ^ 0x3DE057986D88L;
            c_3105C0 = this;
            int[] nArray = AutoCloseableImpl.invoke39();
            Objects.requireNonNull(string, "\t");
            n2 = 2 & 5;
            int n3 = 3 & 4;
            int[] nArray2 = nArray;
            int n4 = n3;
            while (true) {
                block26: {
                    block24: {
                        char c;
                        block25: {
                            boolean bl;
                            block28: {
                                block27: {
                                    if (n4 >= string.length()) break;
                                    n = string.charAt(n3);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                object = 4 ^ 5;
                                                                if (nArray2 == null) break block23;
                                                                if (nArray2 == null) break block24;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw DataOutputImpl.a(class_1512);
                                                            }
                                                            if (n < object) break block25;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw DataOutputImpl.a(class_1513);
                                                        }
                                                        n = c;
                                                        object = 127;
                                                        if (nArray2 == null) break block24;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw DataOutputImpl.a(class_1514);
                                                    }
                                                    if (n > object) break block25;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw DataOutputImpl.a(class_1515);
                                                }
                                                ++n2;
                                                if (nArray2 == null) {
                                                }
                                                break block26;
                                            }
                                            catch (class_151 class_1516) {
                                                throw DataOutputImpl.a(class_1516);
                                            }
                                            if (!Setting.string87()) break block27;
                                        }
                                        catch (class_151 class_1517) {
                                            throw DataOutputImpl.a(class_1517);
                                        }
                                        bl = false;
                                        break block28;
                                    }
                                    catch (class_151 class_1518) {
                                        throw DataOutputImpl.a(class_1518);
                                    }
                                }
                                bl = true;
                            }
                            Setting.field206(bl);
                        }
                        n = c;
                        object = 2047;
                    }
                    try {
                        block29: {
                            try {
                                if (n <= object) break block29;
                                n2 += 3;
                                if (nArray2 != null) break block26;
                            }
                            catch (class_151 class_1519) {
                                throw DataOutputImpl.a(class_1519);
                            }
                        }
                        n2 += 2;
                    }
                    catch (class_151 class_15110) {
                        throw DataOutputImpl.a(class_15110);
                    }
                }
                n4 = ++n3;
            }
            n = n2;
            object = 65535;
        }
        try {
            if (n > object) {
                long unused0 = 0x50A1BC3AF8A9BADEL ^ l;
                long unused1 = 0x5A5FB88FE7665C7DL ^ l;
                throw new UTFDataFormatException("encoded string too long: " + n2 + " bytes");
            }
        }
        catch (class_151 class_15111) {
            throw DataOutputImpl.a(class_15111);
        }
        c_3105C0.string150(2 + n2);
    }

    @Override
    public void write(int n) {
        long l = a ^ 0x2FD89EA1F95FL;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.string150(2 ^ 3);
    }

    private void string150(int n) {
        long l = a ^ 0x480AA372E7AEL;
        int n2 = n;
        DataOutputImpl c_3105C0 = this;
        c_3105C0.field548 = Math.addExact(c_3105C0.field548, n2);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void writeLong(long l) {
        long l2 = a ^ 0x7B37499783DDL;
        this.string150((int)DataOutputImpl.b("i", (int)1691, (long)(0x60D6710CB6B7928CL ^ l2)));
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        long l = a ^ 0x2834F6E1527DL;
        int n3 = n2;
        DataOutputImpl c_3105C0 = this;
        Objects.requireNonNull(byArray, "\u0013");
        Objects.checkFromIndexSize(n, n3, byArray.length);
        c_3105C0.string150(n3);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BAC;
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
                throw new RuntimeException("org/rusherhack/client/DataOutputImpl", exception);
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
            DataOutputImpl.c[n2] = DataOutputImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = DataOutputImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/DataOutputImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x732;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/DataOutputImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DataOutputImpl.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = DataOutputImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/DataOutputImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 38;
            case 2 -> 51;
            case 3 -> 61;
            case 4 -> 27;
            case 5 -> 60;
            case 6 -> 4;
            case 7 -> 63;
            case 8 -> 31;
            case 9 -> 58;
            case 10 -> 46;
            case 11 -> 21;
            case 12 -> 29;
            case 13 -> 55;
            case 14 -> 48;
            case 15 -> 56;
            case 16 -> 6;
            case 17 -> 39;
            case 18 -> 16;
            case 19 -> 34;
            case 20 -> 3;
            case 21 -> 30;
            case 22 -> 19;
            case 23 -> 18;
            case 24 -> 47;
            case 25 -> 15;
            case 26 -> 8;
            case 27 -> 36;
            case 28 -> 7;
            case 29 -> 37;
            case 30 -> 49;
            case 31 -> 50;
            case 32 -> 40;
            case 33 -> 24;
            case 34 -> 1;
            case 35 -> 32;
            case 36 -> 13;
            case 37 -> 11;
            case 38 -> 52;
            case 39 -> 62;
            case 40 -> 9;
            case 41 -> 12;
            case 42 -> 57;
            case 43 -> 26;
            case 44 -> 41;
            case 45 -> 44;
            case 46 -> 33;
            case 47 -> 28;
            case 48 -> 45;
            case 49 -> 20;
            case 50 -> 0;
            case 51 -> 35;
            case 52 -> 43;
            case 53 -> 25;
            case 54 -> 5;
            case 55 -> 23;
            case 56 -> 53;
            case 57 -> 22;
            case 58 -> 54;
            case 59 -> 42;
            case 60 -> 59;
            case 61 -> 2;
            case 62 -> 10;
            default -> 17;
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
        DataOutputImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "O\u001e\u0000\u001eM0S\u0004\u0002BW$C\u0007ISS,E\u0002\u0013\u001e\u0123";
        objectArray[1] = Integer.TYPE;
        DataOutputImpl.i[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        DataOutputImpl.i[2] = "java/lang/Void";
        objectArray[3] = "DOL\u001cJYO@]S)TZF";
        objectArray[4] = "A}\u0012g8\u0004Jr\u0003(E\u001cYu\na";
        objectArray[5] = Character.TYPE;
        DataOutputImpl.i[5] = "java/lang/Character";
        objectArray[6] = "~Ce|K\bbYg Q\u001crZ,1V\u000ft\u001fq7M\tx_e|j\u0018eEk<^";
        objectArray[7] = Boolean.TYPE;
        DataOutputImpl.i[7] = "java/lang/Boolean";
        objectArray[8] = "B&cPRd\\.y\u001f3sB\"vE\u000f";
        objectArray[9] = "\u001fM\nm\r\u0002\u0014B\u001b\"l\f\u001fI\u001fx";
        objectArray[10] = "E MT\r6Y:O\b\u0017\"I9\u0004\u0019\u0013*O<^T\u0264";
        objectArray[11] = "/\f";
        objectArray[12] = "\nmHIbF\nm_\u0015nI\u0010&_\u000bn\\\u0017W\rR>";
        objectArray[13] = "\u001bo([fG\u0007u*\u0007|S\u0017va\u0016x[\u0011s;[uB\u001d3:\u001c:E\u001ds+\u001ac\u001c#t!\u0011{E7r!\u0001q\\\u0000U.\u001bp^\u0011o\r\u0014gW";
        objectArray[14] = "DgB4\u000f\u0017X}@h\u0015\u0003H~\u000by\u0011\u000bN{Q4\u001c\u0012B;PsS\u0015B{Au\nLHzKn\u0018\u001a_;fu\u0013\u0016NmQ[\u001e\u0016BzK";
        objectArray[15] = "\u0014AT[KX\u0014S]DtPNW\u0017w\b;R[\r\u0000\u0019D\\\u000e\u0002>OAI\u0006\u0003N\u0004\n\\Xm";
        objectArray[16] = "\u0010[w\u0001f>\u0017D;?\u04c4\u0003\u000eQ&\u0001y|\u0000\u0004)";
        objectArray[17] = "\u0018\u0018\u0012;&@\u001b\u0006_$\u0017\u03fd$@O{g\u0019NGL(s&";
        objectArray[18] = "k\u0014\\~[\u0004{EVb#A\u0002BL>FRaB^7Ym8\u0007\nb\u001c\u000e8\u0015\u0003}#";
        objectArray[19] = "\u0003\fT\u0003|O\t\u0007\u0002B\u001dAD\u0001\u0015\u001be@H(\u0019\u0013vX9\u0019\f\u001a#IF\u0017Y\u0015\u001dX\\\u0005W\u0017bV\t\ni\u0006xD\u0007\b\u0016\b-K9";
        objectArray[20] = "Ei$,\b\u0018\u001ae/<f\u0012\u0016,+\"\u001c\u0005=20\u0005\u001b\f\u001fUh!\u0006\u0016\u00009n-\fT{o)z\u0003W\u0018o;s\u001chE76=\u001d\u0004C;<\u007ff";
        objectArray[21] = "\n>SLgE\n,ZSXB]'\u0005U8&L$\n\u00175YBq\u0005)";
        objectArray[22] = ",'1\b\b\u0001/9|\u00179\u0183\u0010\u007flHIXzxo\u001b]g)?i\u0012P\u000e|/5\b9";
        objectArray[23] = ":W\u000eAHYe[\u0005Q&Bd\u0006\u0017MhSc\u000e=HJDt0\u001d\\K)x\u000e\u001c\u0010KVv[\u0013.ZLdU\u0011QT\u0019kk\u0000KF\u0017i\u0014\u000e\u001eI)x\u000e\u001c\u0010KVv[\u0013.";
        objectArray[24] = "`\u001be<I`e\u0019&9 \u021a_J'1@yc\u0019a\"_\u001b";
        objectArray[25] = "\u0018\u0019ZGg}\u001f\u0006\u0016y|@J\u0012\u001a@*$\u0018N\u0007\u0007\u0015p\u001e\u0007RFq\"B\u001a\u0015y";
        objectArray[26] = "L`T`t}Fk\u0002!\u0015\u007f\u001ae$i|}\n\t\u0015|u(\u001bv\u001b)z\u0016\nl\t'xi\u00049\u0006\u0019is\u00167\u0004fg&\u0019\t";
        objectArray[27] = "\nvG05y\ri\u000b\u000e\u050dD\u0014|\u00160*;\u001a)\u0019\u000e~9\r}\u001fg+)Qgv";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "n\u001c.{\u0011K$\u0016/d,\f_C3?I\u001f<C!6V e\u0006uc\u0013Ce\u0014||,";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = DataOutputImpl.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                DataOutputImpl.h[n] = clazz = Class.forName(i[n]);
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
        Field field = DataOutputImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = DataOutputImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = DataOutputImpl.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = DataOutputImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = DataOutputImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = DataOutputImpl.a(clazz3, string2, clazz2)) != null) {
                    DataOutputImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = DataOutputImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        DataOutputImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = DataOutputImpl.b(664362214201984L, 0L);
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
        Method method = DataOutputImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = DataOutputImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = DataOutputImpl.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = DataOutputImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = DataOutputImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = DataOutputImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        DataOutputImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = DataOutputImpl.b(664362214201984L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = DataOutputImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        DataOutputImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = DataOutputImpl.b(664362214201984L, 0L);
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
            if (c == 'W' || c == 'R' || c == 'D' || c == '\u00da') {
                field = DataOutputImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = DataOutputImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = DataOutputImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/DataOutputImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(DataOutputImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DataOutputImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(DataOutputImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T c(Object... args) { return null; }
}

