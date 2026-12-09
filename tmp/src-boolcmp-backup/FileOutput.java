/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging.output;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public class FileOutput
implements ILog {
    public static final SimpleDateFormat DATE_FORMAT;
    private File invoke119;
    private static String field69;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    public FileOutput(Path object) {
        long l = b ^ 0x6CF9F69AC906L;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        object();
        ((FileOutput)object).invoke119 = null;
        ((FileOutput)object).field490((Path)object2);
    }

    @Override
    public void debug(String object) {
        long l = b ^ 0x17D3FABEEB7CL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long unused0 = 0x45B95479F6911C9L ^ l;
        ((FileOutput)object).field292(RenderImpl7.field245("[U]EX"), (String)object2);
    }

    @Override
    public void error(String object) {
        long l = b ^ 0x34BBC8AE355EL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long unused0 = 0x3F80223E16B1756EL ^ l;
        ((FileOutput)object).field292(Notification.$("ERROR"), (String)object2);
    }

    /*
     * Loose catch block
     */
    private void field292(String object, String object2) {
        Object object3;
        long l;
        block19: {
            Object object4;
            block20: {
                CallSite callSite;
                block18: {
                    block17: {
                        Object object5;
                        block16: {
                            CallSite callSite2;
                            block14: {
                                block15: {
                                    l = b ^ 0x62418B77FE29L;
                                    callSite = FileOutput.c("M", (long)4113091534137391145L, (long)l);
                                    FileOutput fileOutput = object3;
                                    object3 = object;
                                    object = fileOutput;
                                    try {
                                        callSite2 = FileOutput.c("H", (Object)object, (long)4114858580470725247L, (long)l);
                                        if (callSite != null) break block14;
                                        if (callSite2 != null) break block15;
                                    }
                                    catch (Exception exception) {
                                        throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                                    }
                                    return;
                                }
                                try {
                                    object5 = object;
                                    if (callSite != null) break block16;
                                    callSite2 = FileOutput.c("H", (Object)object5, (long)4114858580470725247L, (long)l);
                                }
                                catch (Exception exception) {
                                    throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                                }
                            }
                            try {
                                if (FileOutput.c("\u00ec", (Object)callSite2, (long)4114772105480016884L, (long)l) != false) break block17;
                                object5 = object;
                            }
                            catch (Exception exception) {
                                throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                            }
                        }
                        FileOutput.c("\u00ec", (Object)object5, (Object)FileOutput.c("\u00ec", (Object)FileOutput.c("\u00ec", (Object)FileOutput.c("H", (Object)object5, (long)4114858580470725247L, (long)l), (long)4114097730713489691L, (long)l), (long)4114711078136155943L, (long)l), (long)4113827890405821300L, (long)l);
                    }
                    try {
                        object4 = object3;
                        if (callSite != null) break block18;
                        if (object4 == null) break block19;
                    }
                    catch (Exception exception) {
                        throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                    }
                    object4 = object3;
                }
                if (callSite != null) break block20;
                try {
                    block21: {
                        if (FileOutput.c("\u00ec", (Object)object4, (long)4115646649708416416L, (long)l) != false) break block19;
                        break block21;
                        try {} catch (Exception exception) {
                            throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                        }
                    }
                    long unused0 = 0x118B0A0BB712CFBAL ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 & 4] = object3;
                    objectArray[3 >> 1] = object2;
                    object4 = FileOutput.c("M", (Object)FileOutput.c("M", "[%s] %s", (long)4115691916194600166L, (long)l), (Object)objectArray, (long)4115201829856203071L, (long)l);
                }
                catch (Exception exception) {
                    throw (Throwable)FileOutput.c("M", (Object)exception, (long)4113597025412584988L, (long)l);
                }
            }
            object2 = object4;
        }
        object3 = FileOutput.c("M", (Object)FileOutput.c("M", (long)4113987628845882860L, (long)l), (long)4115325051808845405L, (long)l);
        long unused1 = 0x4F7BF8ED6527EBABL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = FileOutput.c("\u00ec", (Object)FileOutput.c("\u00ec", (Object)object, (long)4114219282795159971L, (long)l), (Object)object3, (long)4113715203663167092L, (long)l);
        objectArray[2 ^ 3] = object2;
        object2 = FileOutput.c("M", (Object)FileOutput.c("M", "[%s] %s", (long)4115051608545597162L, (long)l), (Object)objectArray, (long)4115201829856203071L, (long)l);
        try {
            IOUtils.writeStringToFile(FileOutput.c("H", (Object)object, (long)4114858580470725247L, (long)l), object2, (3 & 5) != 0, ((3 >> 2) != 0));
            return;
        }
        catch (Exception exception) {
            FileOutput.c("\u00ec", (Object)exception, (long)4115152705776606481L, (long)l);
            return;
        }
    }

    public SimpleDateFormat getTimestampFormat() {
        long l = b ^ 0x4463B56D230CL;
        return DATE_FORMAT;
    }

    @Override
    public void info(String object) {
        long l = b ^ 0x5146B72415DEL;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        long unused0 = 0x6D7B661DC718707CL ^ l;
        ((FileOutput)object).field292(Notification.$("INFO"), (String)object2);
    }

    public FileOutput(File object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x66437E22ECCEL;
                    FileOutput fileOutput = object2;
                    Object object2 = object;
                    object = fileOutput;
                    Object object3 = object;
                    object();
                    ((FileOutput)object3).invoke119 = null;
                    ((FileOutput)object3).invoke119 = object2;
                    String string = FileOutput.string5();
                    try {
                        try {
                            if (string == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw FileOutput.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw FileOutput.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public void warn(String object) {
        long l = b ^ 0x698D11575D1L;
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        String string = FileOutput.string5();
        long unused0 = 0x4ACD91CAEEE608F1L ^ l;
        ((FileOutput)object).field292(RenderImpl7.field245("G^BQ"), (String)object2);
        String string2 = string;
        try {
            if (Setting.string140()) {
                FileOutput.field412("iWsM7");
            }
        }
        catch (class_151 class_1512) {
            throw FileOutput.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private void field490(Path var1_2) {
        block23: {
            var2_4 = FileOutput.b ^ 110418417784273L;
            var4_5 = this;
            if (var1_2 != null) {
                block22: {
                    var1_2 = var1_2.toFile();
                    try {
                        if (var1_2.exists()) break block22;
                        if (!var1_2.mkdirs()) break block23;
                    }
                    catch (class_151 v0) {
                        throw FileOutput.a(v0);
                    }
                }
                Notification.$("4B,F+WvO7D");
                if (this.exists()) {
                    v1 = new Object[2 ^ 3];
                    v1[3 ^ 3] = this.lastModified();
                    var5_6 = FileOutput.c("M", Notification.$("}PvO7D"), (Object)v1, (long)5972939067350563527L, (long)var2_4);
                    var6_7 /* !! */  = new File((File)var1_2, (String)var5_6);
                    try {
                        try {
                            if (!this.renameTo((File)var6_7 /* !! */ )) {}
                            if (!IOUtils.createFile(this)) {}
                        }
                        catch (class_151 v2) {
                            throw FileOutput.a(v2);
                        }
                        var4_5.invoke119 = this;
                    }
                    catch (class_151 v3) {
                        throw FileOutput.a(v3);
                    }
                } else {
                    try {
                        if (IOUtils.createFile(this)) {
                            var4_5.invoke119 = this;
                        }
                    }
                    catch (class_151 v4) {
                        throw FileOutput.a(v4);
                    }
                }
lbl86:
                // 4 sources

                var5_6 = new File((File)var1_2, RenderImpl7.field245("~b|xvfz"));
                try {
                    if (var5_6.exists()) {}
                    if (var5_6.mkdirs()) {
                    }
                    break block23;
                }
                catch (class_151 v5) {
                    throw FileOutput.a(v5);
                }
lbl105:
                // 2 sources

                var6_7 /* !! */  = var1_2.listFiles();
                var1_3 = var6_7 /* !! */ .length;
                v6 = var0_1 = 2 & 5;
                while (v6 < var1_3) {
                    block24: {
                        var7_8 = var6_7 /* !! */ [var0_1];
                        var8_9 = System.currentTimeMillis() - var7_8.lastModified();
                        try {
                            try {
                                if (var7_8.getName().endsWith(Notification.$("vO7D"))) {
                                    if (var8_9 > TimeUnit.DAYS.toMillis(FileOutput.j)) {
                                    }
                                }
                                break block24;
                            }
                            catch (class_151 v7) {
                                throw FileOutput.a(v7);
                            }
                            var7_8.renameTo(new File((File)var5_6, var7_8.getName()));
                        }
                        catch (class_151 v8) {
                            throw FileOutput.a(v8);
                        }
                    }
                    v6 = ++var0_1;
                }
            }
        }
    }

    public static void field412(String string) {
        field69 = string;
    }

    public static String string5() {
        return field69;
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String b(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7F45;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            FileOutput.h[n2] = FileOutput.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FileOutput.b(n, l);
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
            throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (FileOutput.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 14;
            case 2 -> 28;
            case 3 -> 31;
            case 4 -> 0;
            case 5 -> 58;
            case 6 -> 6;
            case 7 -> 34;
            case 8 -> 7;
            case 9 -> 53;
            case 10 -> 39;
            case 11 -> 10;
            case 12 -> 36;
            case 13 -> 26;
            case 14 -> 54;
            case 15 -> 30;
            case 16 -> 17;
            case 17 -> 40;
            case 18 -> 29;
            case 19 -> 35;
            case 20 -> 56;
            case 21 -> 63;
            case 22 -> 24;
            case 23 -> 59;
            case 24 -> 37;
            case 25 -> 15;
            case 26 -> 46;
            case 27 -> 9;
            case 28 -> 51;
            case 29 -> 12;
            case 30 -> 44;
            case 31 -> 62;
            case 32 -> 23;
            case 33 -> 42;
            case 34 -> 19;
            case 35 -> 33;
            case 36 -> 27;
            case 37 -> 47;
            case 38 -> 13;
            case 39 -> 4;
            case 40 -> 18;
            case 41 -> 8;
            case 42 -> 52;
            case 43 -> 21;
            case 44 -> 5;
            case 45 -> 49;
            case 46 -> 11;
            case 47 -> 60;
            case 48 -> 20;
            case 49 -> 45;
            case 50 -> 38;
            case 51 -> 22;
            case 52 -> 50;
            case 53 -> 55;
            case 54 -> 16;
            case 55 -> 57;
            case 56 -> 43;
            case 57 -> 32;
            case 58 -> 1;
            case 59 -> 25;
            case 60 -> 61;
            case 61 -> 48;
            case 62 -> 3;
            default -> 2;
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
        FileOutput.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] = "23\u0010\u0005 \u0014.)\u0012Y:\u0000>*YH=\u00138o\u001bD5\u00064/\u0010\u0005=\u0014)1\u0002_|'4-\u0012d'\u0015-4\u0003";
        objectArray[1] = "J&1tC\u0004E?3;>\u0019M7+p)\u0011T\"\u0001z\u001f\u001dA3";
        objectArray[2] = "bUb\u001d\u0007B~O`A\u001dVnL+P\u001aEh\tvV\u0001CdIb\u001d&RySl]\u0012";
        objectArray[3] = Boolean.TYPE;
        FileOutput.l[3] = "java/lang/Boolean";
        objectArray[4] = "N} \n1\u0002Er1EL\u001aVu8\f";
        objectArray[5] = "g\u000fy 4lb@I(v`";
        objectArray[6] = "oB.,U\u0012dM?c>\u0006fF(9\u0012\u0011k";
        objectArray[7] = Void.TYPE;
        FileOutput.l[7] = "java/lang/Void";
        objectArray[8] = "t+\u001c>\u0005\u0004h1\u001eb\u001f\u0010x2Us\u001b\u0018~7\u000f>\u001e\u001ck5Ub\u0012\u001f\u007f<\t>\u021a";
        objectArray[9] = "\u0018STm\u0000V\u001b]\fjGT\u0017\u001crmZP";
        objectArray[10] = "\u0014}`J\u0000'\bgb\u0016\u001a3\u0018d)\u0007\u001d \u001e!i\u000b\u0006;\u001dfd\u0005\u0006;\u0014a)\u0010\u000b\"\u001e!I\u000b\u0006;\u001dfd\u0005\u0006;\u0014a";
        objectArray[11] = "pi\u0010We6se\u0003\u0018\u0002,i|\u0007X?";
        objectArray[12] = "K6\u001cHo\u0003W,\u001e\u0014u\u0017G/U\u0005r\u0004Aj\u000e\u0012t\u001aWj2)H\u0002M(\b";
        objectArray[13] = "2OC\u0016\u0016T,GYY|@,K";
        objectArray[14] = "=\u00033n2\u000fH#8a#@)-3j'\u001a]";
        objectArray[15] = "c\u0003&\"\bLh\f7muYz\u00165.";
        objectArray[16] = Long.TYPE;
        FileOutput.l[16] = "java/lang/Long";
        objectArray[17] = "|c\u001bW:\u0000bk\u0001\u0018w\u001axa\u0018Df\u0010xvCb}\u0018sW\u0003_`";
        objectArray[18] = ".j(+\u001f\u0010[O-d/\u0018\u0019Cy";
        objectArray[19] = "`Fq@#EkI`\u000fAFd@";
        objectArray[20] = "\r;\u001dvUp\u00064\f94~\r?\bc";
        objectArray[21] = "E\u0018#\u0017s\u001c\u0003\u0004{C\u0012\u001a\u001d\u0005\u007f\\i\u007fD\f!\u0017b\u0016E\b.H\u0012";
        objectArray[22] = "+\u0007v)6g(A{Q\u0094\u0006tM(,jt*Vb-P";
        objectArray[23] = "(^yAN>nB!\u0015/2~S\u0002\u0019J0\u0013\u00154ARgaK/\u000bS]";
        objectArray[24] = "ZmgZ#w\u001cq?\u000eBp\bg&.%x\u0000r;\u0006.\u0014\u000bx?RzqPp7PB";
        objectArray[25] = "A\u0011\u001d ;?BW\u0010X\u0423^\u001aV\u001b#&%\u001a\u0011\u0018?]c\u001c\u001a\u000f(9oC\u0010\u0000X";
        objectArray[26] = "MR\u0013xw\rM\u0015\u0010d\f\n\u0014a\u001bgavH^G2m\u0015\u000eB\u001ff\f";
        objectArray[27] = "Wv;G(9\u0018q5@\u0011#\u000fuY\u0000m'\u00103%Oj)\u0017\n";
        objectArray[28] = "fA 5&m8Zj4\u001cr:]j\u0017}c<1+8-bfCu#gc\\\u000btw-o5\npxr\u001f";
        objectArray[29] = "6.\u001a+/\u00195h\u0017S xou\u001bi6C5+O4ID2zO,r\u001el.\u0012S";
        objectArray[30] = "2\u0003\\u`y1EQ\r\u027b\u0018mI\u0002p<j3RHq\u0006\"'\bN7t|<BO\r; fDCi7\u007flK3";
        objectArray[31] = "\u0011(\f\u000eu\u001b\u0010<Ccj\f\u001b2T\u001f\u0004Z\u000f'F\u001cc\b\u001ffGc>\u001bP*\u0007\u0011`\u0000\u001a+=";
        objectArray[32] = "\u0006\u0014KW\u001e]\u0005RF/4u?csa?f&gx/\bCRCU_\tW\u001d";
        objectArray[33] = "\u0002\u0010\t\rHFT\u0001V\u00073G\u000e8\u000f\u0003WZ\u0012}\u0004\u0003V\u0002Q\u0018_\u000b^\u0000i\u0017\n\u0002\n\u0003\fL\u0002\n\b;";
        objectArray[34] = "K]\u0007\u001e\u0011\u0010\rA_Jp\u0017\u0011WFa\u0011\u0017\u001dW:D\u0011\u0003\u001fSKEK\nK,";
        objectArray[35] = "X}POu+\u0004a\u001f\u001dI\u01f5a6EIxa\b7AF'\u0011\\4\u0011\u000b9uPk\u001b\u0004I";
        objectArray[36] = "_\u0019z%9a\u0019\u0005\"qXm\t\u0014\u001f}\"o\u0002\u0014\tu<odS6)ic\u0007\u0015*q=\u0002";
        objectArray[37] = "H\u0013Iu&(DQ\u0010lX,\u0002\fAs5\t\u0019\u0005E\u000fc6EPIl%*\u001d\u0004(5=xI\u0011A49w\u0016a";
        objectArray[38] = "N+j.trMmgV}~WMd3\u007fhWx`.\\tQtl*\u0012cT h'bb@o\u0005";
        objectArray[39] = "nb]\f\u000fn8s\u0002\u0006t_L^af\u001f~beA\u001bIo=o";
        objectArray[40] = "&$K\n\u0016M%bFr\u0396,yn\u0015\u000fJ^'u_\u000ep\u0011{/Y\u0002\u0014\u001d$%Vr";
        objectArray[41] = "[pZs\u000f^\u0007l\u0015!3\u0565b;Ou\u0002\u0014\u000b:Kz]d";
        objectArray[42] = "k\u000b\u0005\u0014\u0017\f2\b\u0014\u0006+\u0212VW\u001eGV\r$\t\u0005\rW7l\u001d_\u000b\u0011E2\u0006\u0015\n+";
        objectArray[43] = "^O\naa}\u0004\u0011^<\u001e>\u0018O\u0002'E:\u000bE\u0007\u0007d/\tCdf&w\u001f^\u0000jy}\u0010.";
        objectArray[44] = "x5\u0013\u0014\f\u001b|7\r\u00145\rl1\u0010HS\u001aM*\u000fHp\u0007u/\u000b^5\fu.S\u001dPW}&Q%";
        objectArray[45] = "\u0018f|O-e^z$\u001bLzDO(\u0002,\u0006\u001dj(\u00057}\u001d-+\u0019L";
        objectArray[46] = "4b[\u0007pBr~\u0003S\u0011L\u007fr\u001dJj!5vY\u0007aH4rVX\u0011";
        objectArray[47] = ";\u0012:\u001d\u001e18T7e\u0481PeYhT\u00193#E0\u0000";
        objectArray[48] = "\u0018\\YXz\b^@\u0001\f\u001b\u0011NK\r\fv7D-_\u0018&ZBN\u0019\u0004~\u000e#\u0017\u0001V*\u001bJ\u0016\u0005Yuk";
        objectArray[49] = "\u001eA}\u001d`u\u0012\u0003$\u0004\u001eeTR`\nEfTRz\bB}`Rx\n\u001e!_\u000e-\u0006}gCVyg$j\u001fN&\u0015zqUO\u001c]{%\u001fCu\\\u007f*@3&\u0002!+^Z'\u0006.t.\u000e$VcjJ\u0002{\\l\u001a";
        objectArray[50] = "kpy~|l5k3\u007fF\u007f*M-{:oQ:-<wn8;)3(\u001e";
        objectArray[51] = "y>F,2\u0017v;J%PPF`Vm-F4>M',||*\u0017!j\u000e\"1] P";
        objectArray[52] = "ja+LpZ4zaMJF7k\u007fX6(ja+LpZ4zaMJA;\u007f$[{\u00194+j1pXal C.C+m\u001a";
        objectArray[53] = "\t7\u0007\u0006*%\u0019~\u0005T\u0015=\fb\u001cSR-el\u0005[,{\u00007\rS.C\t7\u0007\u0006*%\u0019~\u0005T\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "\nv\u0015@JtXfTA5}A\u007f\u0000;\noY`\\GEhWge\n[c@g\u0002XK\"A\u0018";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FileOutput.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                FileOutput.k[n] = clazz = Class.forName(FileOutput.l[n]);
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
        Field field = FileOutput.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FileOutput.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = FileOutput.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = FileOutput.l[n];
            int n2 = string.indexOf(8);
            Class clazz = FileOutput.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileOutput.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileOutput.a(clazz3, string2, clazz2)) != null) {
                    FileOutput.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileOutput.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileOutput.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileOutput.b(1469948332562642L, 0L);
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
        Method method = FileOutput.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FileOutput.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = FileOutput.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = FileOutput.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = FileOutput.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileOutput.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileOutput.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileOutput.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileOutput.b(1469948332562642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileOutput.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileOutput.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileOutput.b(1469948332562642L, 0L);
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
            if (c == 'H' || c == 'u' || c == 'h' || c == 'w') {
                field = FileOutput.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FileOutput.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FileOutput.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FileOutput.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FileOutput.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

