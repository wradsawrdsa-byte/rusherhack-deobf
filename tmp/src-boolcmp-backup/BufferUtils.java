/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.system.MemoryUtil$MemoryAllocator
 */
package org.rusherhack.client.api.utils;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.OpenOption;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class BufferUtils {
    public static final MemoryUtil.MemoryAllocator ALLOCATOR;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;

    public static ByteBuffer resize(ByteBuffer byteBuffer, int n) {
        long l;
        int n2;
        block5: {
            long l2;
            block6: {
                long l3 = a ^ 0x2CC70BCAB674L;
                String string = ItemUtils.invoke107();
                n2 = n;
                ByteBuffer byteBuffer2 = byteBuffer;
                l = l2 = ALLOCATOR.realloc(MemoryUtil.memAddress0((Buffer)byteBuffer2), (long)n2);
                try {
                    try {
                        if (string != null) break block5;
                        if (l == 0L) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw BufferUtils.a(class_1512);
                    }
                    long unused0 = 0x4E861C950F589BC4L ^ l3;
                    long unused1 = 0x3094DA1DB8D71717L ^ l3;
                    long unused2 = 0x4B07E80AFAAB5464L ^ l3;
                    throw new OutOfMemoryError("Failed to resize buffer from " + byteBuffer2.capacity() + " bytes to " + n2 + " bytes");
                }
                catch (class_151 class_1513) {
                    throw BufferUtils.a(class_1513);
                }
            }
            l = l2;
        }
        return MemoryUtil.memByteBuffer((long)l, (int)n2);
    }

    public static ByteBuffer resourceToByteBuffer(ClassLoader object, String object2) {
        long l = a ^ 0x4B3078236693L;
        ClassLoader classLoader = object;
        object = object2;
        object2 = classLoader;
        return BufferUtils.inputStreamToByteBuffer(((ClassLoader)object2).getResourceAsStream((String)object));
    }

    public static ByteBuffer fileToByteBuffer(File file) {
        long l = a ^ 0x788B29BCC9F2L;
        return BufferUtils.inputStreamToByteBuffer((InputStream)((Object)BufferUtils.b("\u00eb", (Object)file.toPath(), (Object)new OpenOption[5 >> 3], (long)-627515015477024472L, (long)l)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ByteBuffer inputStreamToByteBuffer(InputStream object) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block12: {
            block11: {
                l = a ^ 0xA539D5DC493L;
                Object object2 = object;
                callSite2 = BufferUtils.b("\u00eb", (int)((int)e), (long)-422198482717676446L, (long)l);
                object = BufferUtils.b("\u00eb", (Object)object2, (long)-422015185936185648L, (long)l);
                try {
                    while (true) {
                        CallSite callSite3 = BufferUtils.b("M", (Object)object, (Object)callSite2, (long)-420561458819363299L, (long)l);
                        try {
                            if (callSite3 == -1) break;
                            if (callSite3 != false) continue;
                        }
                        catch (Throwable throwable) {
                            throw (Throwable)BufferUtils.b("\u00eb", (Object)throwable, (long)-422124853969168260L, (long)l);
                        }
                        CallSite callSite4 = callSite2;
                        callSite2 = BufferUtils.b("\u00eb", (Object)callSite4, (int)(BufferUtils.b("M", (Object)callSite4, (long)-420218054381997769L, (long)l) * 3 >> (2 ^ 3)), (long)-421739295337933502L, (long)l);
                    }
                }
                catch (Throwable throwable) {
                    Throwable throwable2;
                    if (object != null) {
                        try {
                            BufferUtils.b("M", (Object)object, (long)-421402546062133873L, (long)l);
                            throwable2 = throwable;
                            throw throwable2;
                        }
                        catch (Throwable throwable3) {
                            BufferUtils.b("M", (Object)throwable, (Object)throwable3, (long)-421678830530223222L, (long)l);
                        }
                    }
                    throwable2 = throwable;
                    throw throwable2;
                }
                try {
                    if (object == null) break block11;
                    callSite = callSite2;
                    BufferUtils.b("M", (Object)object, (long)-421402546062133873L, (long)l);
                    break block12;
                }
                catch (Throwable throwable) {
                    throw (Throwable)BufferUtils.b("\u00eb", (Object)throwable, (long)-422124853969168260L, (long)l);
                }
            }
            callSite = callSite2;
        }
        BufferUtils.b("M", (Object)callSite, (byte)0, (long)-420485277311195261L, (long)l);
        BufferUtils.b("M", (Object)callSite2, (long)-421842640663865624L, (long)l);
        return callSite2;
    }

    public static ByteBuffer create(int n) {
        long l;
        block4: {
            long l2;
            block5: {
                long l3 = a ^ 0x52E55EF5662L;
                String string = ItemUtils.invoke107();
                l = l2 = ALLOCATOR.malloc((long)n);
                try {
                    try {
                        if (string != null) break block4;
                        if (l != 0L) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw BufferUtils.a(class_1512);
                    }
                    long unused0 = 0x2FD0B12C1D79A3F2L ^ l3;
                    long unused1 = 0x1228E7C31304B791L ^ l3;
                    throw new OutOfMemoryError("Failed to allocate " + n + " bytes");
                }
                catch (class_151 class_1513) {
                    throw BufferUtils.a(class_1513);
                }
            }
            l = l2;
        }
        return MemoryUtil.memByteBuffer((long)l, (int)n);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3874;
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
                throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils", exception);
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
            BufferUtils.c[n2] = BufferUtils.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BufferUtils.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 53;
            case 2 -> 57;
            case 3 -> 58;
            case 4 -> 48;
            case 5 -> 0;
            case 6 -> 28;
            case 7 -> 34;
            case 8 -> 52;
            case 9 -> 43;
            case 10 -> 27;
            case 11 -> 56;
            case 12 -> 55;
            case 13 -> 21;
            case 14 -> 23;
            case 15 -> 30;
            case 16 -> 12;
            case 17 -> 49;
            case 18 -> 45;
            case 19 -> 33;
            case 20 -> 39;
            case 21 -> 22;
            case 22 -> 19;
            case 23 -> 18;
            case 24 -> 42;
            case 25 -> 37;
            case 26 -> 4;
            case 27 -> 5;
            case 28 -> 50;
            case 29 -> 13;
            case 30 -> 51;
            case 31 -> 59;
            case 32 -> 63;
            case 33 -> 7;
            case 34 -> 9;
            case 35 -> 6;
            case 36 -> 14;
            case 37 -> 61;
            case 38 -> 2;
            case 39 -> 60;
            case 40 -> 35;
            case 41 -> 10;
            case 42 -> 15;
            case 43 -> 36;
            case 44 -> 17;
            case 45 -> 26;
            case 46 -> 40;
            case 47 -> 11;
            case 48 -> 20;
            case 49 -> 46;
            case 50 -> 29;
            case 51 -> 8;
            case 52 -> 1;
            case 53 -> 25;
            case 54 -> 3;
            case 55 -> 38;
            case 56 -> 54;
            case 57 -> 47;
            case 58 -> 16;
            case 59 -> 32;
            case 60 -> 44;
            case 61 -> 31;
            case 62 -> 41;
            default -> 62;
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
        BufferUtils.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "s`c%oAvuh%pOofaf-{y\u007fkyzch{h";
        objectArray[1] = Boolean.TYPE;
        BufferUtils.g[1] = "java/lang/Boolean";
        objectArray[2] = "\nhYFTz\u000f}RFKt\u0016n[\u0005\u0016@\u0000wQ\u001aAX\u0011sRLuh\buL\u0011ya\tu]\tLb\u0017";
        objectArray[3] = "I4y\u000fN-U.{ST9E-0BP1C(j\u000f](OhkUU4Uh\\TZ>C4KUU4U";
        objectArray[4] = "@c\fE\u000e=E,3JP!^Q\u000eVE5G";
        objectArray[5] = "'\u0005c6\u001f\u001e$\u000b;\u0015H\u0004(&`1W\u0015?";
        objectArray[6] = "TG2\u001dGL_H#R*L_U70\u0006AZC6";
        objectArray[7] = "\u0006z\u001dX\u0002\n\ru\f\u0017\u007f\u0012\u001er\u0005^";
        objectArray[8] = "w\b_D>\u0013k\u0012]\u0018$\u0007{\u0011\u0016\t \u000f}\u0014LD-\u0016qTM\u001e%\nkTq\u001e)\u000bM\u000eQ\u0006?";
        objectArray[9] = Integer.TYPE;
        BufferUtils.g[9] = "java/lang/Integer";
        objectArray[10] = Long.TYPE;
        BufferUtils.g[10] = "java/lang/Long";
        objectArray[11] = ")\u0013\u000bY*7\"\u001c\u001a\u0016P31\u001d\nYf7&";
        objectArray[12] = "\"*\u0016.\u0002s!$N\rY{..\u0012";
        objectArray[13] = "S\u0014t\u0011Z?P\u001a,\u0013\u001c0W\u001bg\u001c\u0007\u007fk\u0010c\u0014\u00153U\u0010@\t\u00004z\u001dc\u001e\u001a4U";
        objectArray[14] = Byte.TYPE;
        BufferUtils.g[14] = "java/lang/Byte";
        objectArray[15] = "\t\u001c\u000eIW+\n\u0012VK\u0011$\r\u0013\u001dD\nk \u0015\u0019F\u0017 \u000f\u000e";
        objectArray[16] = Void.TYPE;
        BufferUtils.g[16] = "java/lang/Void";
        objectArray[17] = "Q'yJ;cThIByo";
        objectArray[18] = "\u0006A5\f\u00014\u0005Om\u000bF6\t\u000e\u0013\f[2";
        objectArray[19] = "Ex\u001c?N9FvD8\t;J7,7\f2\\";
        objectArray[20] = "-7O>]UX\u0015L0\u0005R\u001f\u0017@qdD\u0013\u0015j/_]\u0019\u0015\u001e";
        objectArray[21] = "\u001f~ZO\tL\u0014qK\u0000hB\u001fzOZ";
        objectArray[22] = "H7\u0016\u001f.{\u00004\u0016WH{\u00147\u0018gt9\u000be\u001aY#}\u0012/tY3<\u0002'\u0014X+e\u0019^";
        objectArray[23] = "6\f\\$*L1\u0005\u001a'RIf\u001a@.9,0@\u0014',WaN\u001bqR\u00131NJ7)B?A\u001cI";
        objectArray[24] = "M\u0010)xs4H\u00042~\u0003\u001439\t\\J\u00010'N.q%\u001a\u0005.)xc\u0019";
        objectArray[25] = "\u000b//KlH\\k6\u0001\u0002\u000eJk]A~G[.\"Lo\u0014O\u0017aHpMY)6\fi\u00077";
        objectArray[26] = "*hw`L\u0001/|lf<\tv}msg\u0014jhyj`\u000fZtlbv\u0015~k}u<S :\u007fp]\u0014ouz\u000f\u0000Pb>~1W\u0014{t\u0010";
        objectArray[27] = ",\u007fNJc)unVI\u001a\u04f7\u00118\u0012\u001e$1.xLMdP";
        objectArray[28] = "M#\u0016Lx\u007fFhU\u0002B}@\u0000\u0000@\"\u0001Ke\u0015Z-aC\"R\rB";
        objectArray[29] = "Q+4Q\u0002_\u0006o-\u001bl\n\u0004k/\u0001\r\u001d\u001c\u0013x\u0011Q\u001a\u0014sy\t\b\u0001m";
        objectArray[30] = "P\u0019aWY:N\u0010\u007f\t;2Q\b_\u000eC)@,b\u0012V=YwrUG2S\u0017z\u0012\u0000e<\u001a\u007f\t\u0007;S\f}T\u0001T\u0007G!\u0007D5@\bn\u0002;";
        objectArray[31] = "\u000f\u0018%1g\u0006\b\u0011c2\u001f\u001c[\u000398x\r6Uclq\u0018M\u0004mc'f\tTm2a\u001dXZbd\u001fY\bZ3\"d\b\u0006Ue\\";
        objectArray[32] = "q%\nJQTt1\u0011L!TKw\u0012A@R2u\u0007F\\=t7\tDNDv\"\u000eX!";
        objectArray[33] = "T yhF)Xs5VE/T\u0006-2G)1q2k[;Qp*2@B\rw;mN|Z3\"' ";
        objectArray[34] = "t\u000b\t>\u0005S-U\r5gN%\u0019()\u001cF5\u001f\u0019).Z\u0013\u0019\b)\u000eDHXHzY@w\u0018\u0016)\u0019!sUM+\u0018@4\u001a\u0002.g";
        objectArray[35] = "L\u0016}/\t\nK\u0019~bh\rH\u0017\u000b~\u0001\rC\u0005$\u001eS[\u001a\u0007?\u007f\u0014\u0014U\u0002@/\u0001\t]\u000e:g\u0002\t\u0015h";
        objectArray[36] = "?OWA\"\u0019h\u000bN\u000bLIg\u0016]zp\u001fqLKD'[h\u0006%";
        objectArray[37] = "(R!^_*$\u0001m`\\,(w`\u001cT\u000b0S\u007f\rCAr\u0003!\u000eG:#\r.X9\u007f6\u0000j\u0019Y~.Yq`\u0005y?\u0006\u007f^R=&L\u0011";
        objectArray[38] = "ub\n\u0013\u0013\u0016ww\r\u000f|\u0006&q5\u000f\u0004\u00170p\u0015\t\u0011\u0003J\"\u0011\u0016\u001d\u00003 \u0004\u0011\u0001o e\u0010IG_ua\n\u0002|";
        objectArray[39] = ".\u007f)\u0010/2\",e.,4.JtG-=,{\u0019\u0012q+p~'E52:\u0010'Ut\"2p&M-9K,!\\r7u{eE8Y";
        objectArray[40] = "NvY\tyeB%\u00157pcWP\rSxeBe\u000eM\u001f|P!\fI&oP)i\u000emvFa\t\td0E\u0019";
        objectArray[41] = "4PX&\u0013_8\u0003\u0014\u0018\u0010Y4v\u0004t\u000fY*DP\u0018EM+[V \u001cK7Th'K\u0004?A\u0013vE\u000bi?";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "\b\u0004%\u0013vn@\u0007%[\u0010\u007f]\n<\u0006\u0010~A\u0013|P +E\t7k";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BufferUtils.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                BufferUtils.f[n] = clazz = Class.forName(g[n]);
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
        Field field = BufferUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BufferUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BufferUtils.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = BufferUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BufferUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BufferUtils.a(clazz3, string2, clazz2)) != null) {
                    BufferUtils.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BufferUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BufferUtils.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BufferUtils.b(1534998883523117L, 0L);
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
        Method method = BufferUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BufferUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BufferUtils.a(l, l2);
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
                clazz3 = BufferUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BufferUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BufferUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BufferUtils.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BufferUtils.b(1534998883523117L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BufferUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BufferUtils.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BufferUtils.b(1534998883523117L, 0L);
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
            if (c == 'K' || c == 'D' || c == 'd' || c == '\u00e4') {
                field = BufferUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BufferUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BufferUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BufferUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BufferUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

