/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.animation;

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
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Animation {
    private boolean P;
    private boolean field457;
    private long field392;
    private double field254;
    private boolean string90;
    private long field496;
    private long string68;
    private Easing field580;
    private static String[] string121;
    private static final long a;
    private static final long[] b;
    private static final Long[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public Animation restart() {
        long l = a ^ 0x7C8091484A60L;
        this.string68 = System.nanoTime();
        this.field496 = 0L;
        return this;
    }

    public Animation play() {
        long l = a ^ 0x3A6CA5EAF9C0L;
        this.string90 = (5 >> 2) != 0;
        this.string68 = System.nanoTime();
        return this;
    }

    public Animation setDirection(boolean bl) {
        long l = a ^ 0x3DBBE5E639B7L;
        boolean bl2 = bl;
        Animation animation = this;
        animation.field457 = bl2;
        return animation;
    }

    public boolean isReversed() {
        long l = a ^ 0x4891D8F8BDEAL;
        return this.field457;
    }

    public double get() {
        Animation animation;
        block19: {
            block20: {
                Animation animation2;
                block28: {
                    block25: {
                        block26: {
                            Animation animation3;
                            block27: {
                                int n;
                                block23: {
                                    String[] stringArray;
                                    block21: {
                                        long l;
                                        block22: {
                                            long l2 = a ^ 0x5682079E95CAL;
                                            stringArray = Animation.string83();
                                            try {
                                                animation = this;
                                                if (stringArray == null) break block19;
                                                if (animation.string90) {
                                                }
                                                break block20;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Animation.a(class_1512);
                                            }
                                            l = System.nanoTime() - this.string68;
                                            try {
                                                n = this.field457;
                                                if (stringArray == null) break block21;
                                                if (n == 0) break block22;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Animation.a(class_1513);
                                            }
                                            l *= Animation.a("w", (int)24480, (long)(0xC9819EAED3C25A0L ^ l2));
                                        }
                                        Animation animation4 = this;
                                        animation4.field496 += l;
                                        long l3 = animation4.field496 - this.field392;
                                        n = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                    }
                                    try {
                                        try {
                                            block24: {
                                                try {
                                                    try {
                                                        try {
                                                            if (stringArray == null) break block23;
                                                            if (n < 0) {
                                                            }
                                                            break block24;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw Animation.a(class_1514);
                                                        }
                                                        long l = this.field496 - 0L;
                                                        n = l == 0L ? 0 : (l < 0L ? -1 : 1);
                                                        if (stringArray == null) break block23;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw Animation.a(class_1515);
                                                    }
                                                    if (n > 0) break block25;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw Animation.a(class_1516);
                                                }
                                            }
                                            animation3 = this;
                                            if (stringArray != null) {
                                            }
                                            break block26;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Animation.a(class_1517);
                                        }
                                        n = animation3.P ? 1 : 0;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Animation.a(class_1518);
                                    }
                                }
                                try {
                                    if (n == 0) break block27;
                                    animation2 = this;
                                    this.field496 = 0L;
                                    break block28;
                                }
                                catch (class_151 class_1519) {
                                    throw Animation.a(class_1519);
                                }
                            }
                            animation3 = this;
                        }
                        this.field496 = MathUtils.clamp(this.field496, 0L, this.field392);
                        animation3.string90 = 3 & 4;
                    }
                    animation2 = this;
                }
                double d = (double)animation2.field496 / (double)this.field392;
                this.field254 = this.field580.apply(d);
                this.string68 = System.nanoTime();
            }
            animation = this;
        }
        return animation.field254;
    }

    public Animation setDuration(long l) {
        long l2 = a ^ 0x1D9A711A8507L;
        this.field392 = l * Animation.a("w", (int)31138, (long)(0x7B72B077AAD9936DL ^ l2));
        return this;
    }

    public boolean isPlaying() {
        long l = a ^ 0x68549CFA3356L;
        return this.string90;
    }

    public Animation() {
        long l = a ^ 0x579B350D39D6L;
        String[] stringArray = Animation.string83();
        Animation animation = this;
        Animation animation2 = this;
        Animation animation3 = this;
        this.field580 = Easing.LINEAR;
        this.string90 = (5 >> 3) != 0;
        animation3.field457 = this.string90;
        animation3.P = (3 >> 2) != 0;
        animation2.field392 = 0L;
        animation2.string68 = 0L;
        animation.field496 = 0L;
        animation.field254 = 0.0;
        String[] stringArray2 = stringArray;
        try {
            if (!Setting.string87()) {
                Animation.b("\u00ef", (Object)new String[3], (long)6157346820228906778L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw Animation.a(class_1512);
        }
    }

    public Animation setLoop(boolean bl) {
        long l = a ^ 0x41B576649FA6L;
        boolean bl2 = bl;
        Animation animation = this;
        animation.P = bl2;
        return animation;
    }

    public Animation(Easing object, long l) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l2 = a ^ 0x106D84DF482FL;
                    Animation animation = object2;
                    Object object2 = object;
                    object = animation;
                    Object object3 = object;
                    Object object4 = object;
                    Object object5 = object;
                    Object object6 = object;
                    object();
                    ((Animation)object).field580 = Easing.LINEAR;
                    ((Animation)object).string90 = 3 ^ 3;
                    ((Animation)object6).field457 = ((Animation)object).string90;
                    ((Animation)object6).P = (3 >> 2) != 0;
                    ((Animation)object5).field392 = 0L;
                    ((Animation)object5).string68 = 0L;
                    ((Animation)object4).field496 = 0L;
                    ((Animation)object4).field254 = 0.0;
                    ((Animation)object3).field580 = object2;
                    ((Animation)object3).field392 = l * Animation.a("w", (int)7075, (long)(0x6332E1C6C46BBC47L ^ l2));
                    String[] stringArray = Animation.string83();
                    try {
                        try {
                            if (stringArray != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Animation.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw Animation.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public Animation setTween(Easing object) {
        long l = a ^ 0x7A675C2ACB39L;
        Animation animation = object2;
        Object object2 = object;
        object = animation;
        ((Animation)object).field580 = object2;
        return object;
    }

    public Animation reverse() {
        int n;
        block4: {
            block5: {
                long l = a ^ 0x5C89CE6767A3L;
                String[] stringArray = Animation.string83();
                try {
                    try {
                        Animation animation = this;
                        Animation animation2 = animation;
                        n = animation.field457;
                        if (stringArray == null) break block4;
                        if (n != 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Animation.a(class_1512);
                    }
                    n = 4 ^ 5;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw Animation.a(class_1513);
                }
            }
            n = 0;
        }
        animation2.field457 = n;
        return this;
    }

    public static String $(String string) {
        long l = a ^ 0x2016DE463D9AL;
        String string2 = string;
        int n = 3 & 5;
        int n2 = string2.length();
        int n3 = n2 - (3 >> 1);
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ n << n;
        int unused0 = 2 << 3;
        int n5 = n3;
        int n6 = 3 << 3 ^ 5;
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw Animation.a(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw Animation.a(class_1513);
        }
        return new String(cArray);
    }

    public static void field402(String[] stringArray) {
        string121 = stringArray;
    }

    public static String[] string83() {
        return string121;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-212262503676934660L, -7884673224491379004L, MethodHandles.lookup().lookupClass()).a(260482760625866L);
        long l = a ^ 0x53045F79921AL;
        e = new Object[39];
        f = new String[39];
        Animation.a();
        d = new HashMap(13);
        Animation.b("\u00ef", (Object)new String[3], (long)-90266811443227434L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u00a8~\u00c7\u00c7\u0000\u00e4\u00a5E<\u00dc\b\u0092\u00ccI!\u00cf\"\u00b0gi\u008d\u00f9\u00c6\u0084";
        int n2 = "\u00a8~\u00c7\u00c7\u0000\u00e4\u00a5E<\u00dc\b\u0092\u00ccI!\u00cf\"\u00b0gi\u008d\u00f9\u00c6\u0084".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Long[3];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static long a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x367;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/animation/Animation", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Animation.c[n2] = l4;
        }
        return c[n2];
    }

    private static long a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Animation.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/animation/Animation" + " : " + string + " : " + methodType.toString(), exception);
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
            case 1 -> 52;
            case 2 -> 45;
            case 3 -> 25;
            case 4 -> 56;
            case 5 -> 34;
            case 6 -> 43;
            case 7 -> 26;
            case 8 -> 39;
            case 9 -> 17;
            case 10 -> 46;
            case 11 -> 16;
            case 12 -> 4;
            case 13 -> 40;
            case 14 -> 32;
            case 15 -> 0;
            case 16 -> 36;
            case 17 -> 49;
            case 18 -> 31;
            case 19 -> 63;
            case 20 -> 12;
            case 21 -> 8;
            case 22 -> 48;
            case 23 -> 54;
            case 24 -> 50;
            case 25 -> 41;
            case 26 -> 23;
            case 27 -> 61;
            case 28 -> 14;
            case 29 -> 15;
            case 30 -> 30;
            case 31 -> 38;
            case 32 -> 7;
            case 33 -> 37;
            case 34 -> 10;
            case 35 -> 60;
            case 36 -> 9;
            case 37 -> 47;
            case 38 -> 29;
            case 39 -> 21;
            case 40 -> 22;
            case 41 -> 55;
            case 42 -> 42;
            case 43 -> 5;
            case 44 -> 53;
            case 45 -> 35;
            case 46 -> 18;
            case 47 -> 44;
            case 48 -> 62;
            case 49 -> 28;
            case 50 -> 11;
            case 51 -> 33;
            case 52 -> 1;
            case 53 -> 2;
            case 54 -> 58;
            case 55 -> 59;
            case 56 -> 20;
            case 57 -> 51;
            case 58 -> 13;
            case 59 -> 24;
            case 60 -> 57;
            case 61 -> 6;
            case 62 -> 27;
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
        Animation.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "=\u0000B\u0003\u0015v6\u000fSLhc$\u0015Q\u000f";
        objectArray[1] = Long.TYPE;
        Animation.f[1] = "java/lang/Long";
        objectArray[2] = "'N(\nnW;T*VtC+WaGsP-\u0012.JuO)H&Kr\f\tR&I}V!S!";
        objectArray[3] = Boolean.TYPE;
        Animation.f[3] = "java/lang/Boolean";
        objectArray[4] = "8l\u0018\u0002?\\$v\u001a^%H4uQO\"[20\fI9]>p\u0018\u0002\u001eL#j\u0016B*";
        objectArray[5] = Double.TYPE;
        Animation.f[5] = "java/lang/Double";
        objectArray[6] = "N\u007fW\u0004N_;_\\\u000b_\u0010FGO\fVY.";
        objectArray[7] = "B+\u0002`\u0001A^1\u0000<\u001bUN2K-\u001cFHw\u0004 \u001aYL-\f!\u001d\u001ah8\u0016'\u001dS";
        objectArray[8] = "I\u0018i&.OI\u0018~z\"@SS~d\"UT\",=r";
        objectArray[9] = Void.TYPE;
        Animation.f[9] = "java/lang/Void";
        objectArray[10] = "^\u001dXN!5+=SA0zV%@F93>";
        objectArray[11] = "'x\\'jp,wMh\u0017h?pD!";
        objectArray[12] = Integer.TYPE;
        Animation.f[12] = "java/lang/Integer";
        objectArray[13] = Character.TYPE;
        Animation.f[13] = "java/lang/Character";
        objectArray[14] = "a,3'<>j#\"hV=~/)#";
        objectArray[15] = "\u0018\by\u0014\na\u0004\u0012{H\u0010u\u0014\u00110Y\u0017f\u0012TkN\u0011x\u0004TS[\f|\"\u000ewV\u000b";
        objectArray[16] = "P\u000b>\t1L[\u0004/FPBP\u000f+\u001c";
        objectArray[17] = "{DI\u0006$\u0014;\u0016V\u0016\u0014\u0458B\u0013ZK$\u0013{\u0019\u000fJ+";
        objectArray[18] = "ue jvo+2gwO\u0500Nfs!\u007f~wl& p\u0001";
        objectArray[19] = "sIws\u007fF3\u001bhcO\u020bJ\u001fht._(A;`)";
        objectArray[20] = "\u0005*9\f_NEx&\u001co\u0385<x{O\u0016V\u0000+u\b\u00136";
        objectArray[21] = "z#5\u000f!Pyv$\f\u001fZ?62D\u001f\u0002<*=Tg\u000e,\u007f15.H#%7M\"Xv)V";
        objectArray[22] = ".7\u00125O$ep\u00162)v~b\u0012\u001cU\u001d.z\biDoej\u001ae),{4\u000biIlur\u0003U";
        objectArray[23] = "%HK,b1)X\u001e \u00037}WR*D'\u0014\bM<b(vV\u001e(eI%HK,b1)X\u001e \u0003";
        objectArray[24] = "!\u0016\u007fLxO\u007fA8QA\u03fa\u001a\u0015,\u0007q^#\u001fy\u0006~!";
        objectArray[25] = ">ek=rgf;fTe?f;H5f;\u0000e($;4f5d22V";
        objectArray[26] = "\b@[s\u0018SH\u0012Dc(s1\u0017H>\u0018T\b\u001d\u001d?\u0017";
        objectArray[27] = "av{$8fb#j'\u0006A\u001d]UW\\\u0005av{$8fb#j'";
        objectArray[28] = "`+~PS& ya@c\u0558Y{nOY`:x;^Z";
        objectArray[29] = "\u001d;i_\u0011\u0007]ivO!\u02fa$o(S\u0019\u001dB?dE\u0010";
        objectArray[30] = "\u001d;`2v5]i\u007f\"F$$kc\u007fy.Aje~)M\u0019(,q%(\u0018.-!F";
        objectArray[31] = "\u0016}\u0014\u0003P\u001dV/\u000b\u0013`\u0412/)U\u000fX\u0007Iy\u0019\u0019Q";
        objectArray[32] = "vkM\u007f@l=,Ix&1+1XcFUv&W#K'=6E/&";
        objectArray[33] = "5gQc\u0005:u5Ns5\u03a8\f5\u0013 L\"0f\u001dgIB2tGaE==wHb5";
        objectArray[34] = "*rtXS,j kHc\u03b6\u0013%g\u0015S+*/2\u0014\\";
        objectArray[35] = "\u001d,=\u0016p|C{z\u000bI\u01f6&/n]ym\u001f%;\\v\u0012\u0018kk\u00129m\u0017hd\u0011I";
        objectArray[36] = "+9\"(0>')w$Q*}?,'<\u0018s&;.Q}x9'\"3#+- C";
        objectArray[37] = "_\u001d\u0010>\u0000E\u001fO\u000f.0\u03e1fIQ2\b_\u0000\u0019\u001d$\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "r<xs<Dp'f!DI\u007f)fhD\u001b'0;r\"Kk&2\u0010}\u001ekxav-R}q\u0003)xR#\"ey4D*@:,4\u001ay&j`\"\u0013\u001b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Animation.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Animation.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Animation.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Animation.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Animation.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Animation.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Animation.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Animation.a(clazz3, string2, clazz2)) != null) {
                    Animation.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Animation.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Animation.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Animation.b(1151054679023810L, 0L);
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
        Method method = Animation.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Animation.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Animation.a(l, l2);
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
                clazz3 = Animation.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Animation.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Animation.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Animation.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Animation.b(1151054679023810L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Animation.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Animation.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Animation.b(1151054679023810L, 0L);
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
            if (c == 'R' || c == '\u00e4' || c == 'j' || c == 'T') {
                field = Animation.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Animation.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Animation.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/animation/Animation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Animation.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Animation.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

