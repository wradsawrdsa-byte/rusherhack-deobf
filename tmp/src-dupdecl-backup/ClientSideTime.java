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
import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ClientSideTime
extends ToggleableModule {
    private final NumberSetting<Integer> field317;
    public static ClientSideTime invoke41;
    private final BooleanSetting string30;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    public ClientSideTime() {
        super("ClientSideTime", "Set the time client-side", ModuleCategory.WORLD);
        long l = a ^ 0x72A28178F24EL;
        long unused0 = 0x5B16AD7959FDD554L ^ l;
        long unused1 = 0x4FA7DDB5844E47AL ^ l;
        ClientSideTime module_8B4286 = this;
        long unused2 = 0x45071970AA9CDDB2L ^ l;
        this.string30 = new BooleanSetting("VbekHnbb", (2 & 5) != 0);
        ClientSideTime module_8B42862 = this;
        long unused3 = 0x687B419C4F163DDEL ^ l;
        module_8B4286.field317 = new NumberSetting<Integer>("Time", (int)6000, 5 >> 3, (int)24000).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x15722ABB91A1L;
                    String[] stringArray = FastBreak.field328();
                    try {
                        try {
                            bl = (Boolean)this.string30.getValue();
                            if (stringArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ClientSideTime.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw ClientSideTime.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        invoke41 = this;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.string30;
        settingArray[4 ^ 5] = this.field317;
        invoke41.registerSettings(settingArray);
    }

    public long field435() {
        int n;
        block5: {
            block6: {
                Object object;
                block7: {
                    Object object2;
                    block8: {
                        long l = a ^ 0x18401B3BF753L;
                        String[] stringArray = FastBreak.field328();
                        try {
                            n = ((Boolean)this.string30.getValue()).booleanValue();
                            if (stringArray == null) break block5;
                            if (n != 0) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ClientSideTime.a(class_1512);
                        }
                        object = object2 = (Duration.between(LocalTime.MIDNIGHT, LocalTime.now()).getSeconds() * ClientSideTime.e("s", (int)5491, (long)(0x53784CB999213B41L ^ l)) / ClientSideTime.e("s", (int)31483, (long)(0x4F6C3CCED56CD4CEL ^ l)) / ClientSideTime.e("s", (int)11696, (long)(0x6B96E17EB1DA0387L ^ l)) - ClientSideTime.e("s", (int)6516, (long)(0x17A9A20B0E9F3747L ^ l))) % ClientSideTime.e("s", (int)21765, (long)(0x14C9C20DB9D97B31L ^ l));
                        try {
                            if (stringArray == null) break block7;
                            if (object >= 0L) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw ClientSideTime.a(class_1513);
                        }
                        object2 = ClientSideTime.e("s", (int)13308, (long)(0x665BF0598DD71DCAL ^ l)) + object2;
                    }
                    object = object2;
                }
                return object;
            }
            n = (Integer)this.field317.getValue();
        }
        return n;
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x626E;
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
                throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime", exception);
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
            ClientSideTime.c[n2] = ClientSideTime.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ClientSideTime.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x35CB;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ClientSideTime.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ClientSideTime.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x550B;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ClientSideTime.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ClientSideTime.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ClientSideTime.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ClientSideTime.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ClientSideTime.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 55;
            case 1 -> 38;
            case 2 -> 47;
            case 3 -> 19;
            case 4 -> 31;
            case 5 -> 41;
            case 6 -> 20;
            case 7 -> 28;
            case 8 -> 63;
            case 9 -> 51;
            case 10 -> 61;
            case 11 -> 6;
            case 12 -> 16;
            case 13 -> 53;
            case 14 -> 21;
            case 15 -> 34;
            case 16 -> 10;
            case 17 -> 44;
            case 18 -> 35;
            case 19 -> 36;
            case 20 -> 1;
            case 21 -> 58;
            case 22 -> 49;
            case 23 -> 24;
            case 24 -> 27;
            case 25 -> 52;
            case 26 -> 15;
            case 27 -> 48;
            case 28 -> 4;
            case 29 -> 12;
            case 30 -> 2;
            case 31 -> 32;
            case 32 -> 60;
            case 33 -> 40;
            case 34 -> 42;
            case 35 -> 30;
            case 36 -> 22;
            case 37 -> 26;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 18;
            case 41 -> 37;
            case 42 -> 9;
            case 43 -> 11;
            case 44 -> 0;
            case 45 -> 59;
            case 46 -> 8;
            case 47 -> 33;
            case 48 -> 43;
            case 49 -> 23;
            case 50 -> 57;
            case 51 -> 5;
            case 52 -> 13;
            case 53 -> 50;
            case 54 -> 25;
            case 55 -> 3;
            case 56 -> 14;
            case 57 -> 17;
            case 58 -> 46;
            case 59 -> 62;
            case 60 -> 54;
            case 61 -> 39;
            case 62 -> 29;
            default -> 45;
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
        ClientSideTime.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "7b[%\b++xYy\u0012?;{\u0012h\u00167=~H%\u00133(|\u0012\u019b";
        objectArray[1] = "]#S`3J(\u0003Xo\"\u0005U\u001bKh+L=";
        objectArray[2] = "D~y\u001c<\u001fGrjS^\u0004M~c){\u0006K";
        objectArray[3] = "M2#\u00038jQ(!_\"~A+jN%mGn7H>kK.#\u0003\u0019zV4-C-";
        objectArray[4] = "\u001e\u007fN(?\u001c\u0015p_g^\u0012\u001e{[=";
        objectArray[5] = "\t\u0018E>\\D\u0015\u0002GbFP\u0005\u0001\fsBX\u0003\u0004V>G\\\u0016\u0006\f\u026e";
        objectArray[6] = "h\u0019\u007f/obh\u0019hscmrRhmcxu#:43";
        objectArray[7] = "h~tj\u0016;tdv6\f/dg='\u000b<b\"`!\u0010:nbtj*;jnv67+sxz*\u0003";
        objectArray[8] = "\u001dL\u0014m*M\u001e@\u0007\"@L\u0005L\u0016ekW";
        objectArray[9] = "{zO\u0015\u001c\u0002xv\\ZF\u0013|kV\u0006S\u001a?O\\\u0019B\u0019czU";
        objectArray[10] = "\u0010L+MG\u000e\u001bC:\u0002 \f\u000eH:I\u001b";
        objectArray[11] = Integer.TYPE;
        ClientSideTime.n[11] = "java/lang/Integer";
        objectArray[12] = "\u0014s5o7V\u001f|$ [U\u0011~&ow";
        objectArray[13] = Boolean.TYPE;
        ClientSideTime.n[13] = "java/lang/Boolean";
        objectArray[14] = Long.TYPE;
        ClientSideTime.n[14] = "java/lang/Long";
        objectArray[15] = "4&A\u000bf\u0014(<CW|\u00008?\bF{\u0013>zU@`\u00152:A\u000bV\u000e48CDz2> RLz\u0006";
        objectArray[16] = "%\u0014\u001c:/99\u000e\u001ef5-)\rUw1%/\b\u000f:<<#H\u000e`4 9H\u0014v7))\u0012\b:\r +\u001f\u001ef\u0010)9\u0015\u001as8";
        objectArray[17] = "O\u00156U\u00132D\u001a'\u001an*W\u001d.S";
        objectArray[18] = "-\u0018 9\u001eJ1\u0002\"e\u0004^!\u0001it\u0000V'\u000439\rO+D!r\rK7\u0018\"9\u0001P&\u001f+rBr-\u000e2{\t|#\u001e\"p\u0003M;";
        objectArray[19] = "96\u001f\u0007sD%,\u001d[iP5/VJmX3*\f\u0007`A?j\u001eL`E#6\u001d\u0007l^21\u0014L/|9 \rEd";
        objectArray[20] = "JfU;pGc_I!r\u001byKY\"9\n~X_gd\fe^S'pGBON=~\u0007v\u0011";
        objectArray[21] = Void.TYPE;
        ClientSideTime.n[21] = "java/lang/Void";
        objectArray[22] = "!8h\u0003\u0013k?0rL[k%:j\u000bRpe\u001bq\rQ{*7M\u0017Mn'0{\u0010";
        objectArray[23] = "~_w\u000fY-bEuSC9rF>BG1tCd\u000fJ(x\u0003bDE<t_>eY9f`\u007fEN";
        objectArray[24] = "yP8RI\u0003;Y} \u028c?6V?A[]8K4 ";
        objectArray[25] = "1<\fL#kqy^UHUJJzk\u0007PW\u0006\u0006\u0010xv`}FU*o";
        objectArray[26] = "\fo\u0004U\n:P:\u000eT39Z1\u0014Ft)3eX\u0016WwV0\u0002D\u000eG\fo\u0004U\n:P:\u000eT3";
        objectArray[27] = "|[jd\u0007W,O0~;S+MRw_A+16o\u000bL|Tvl\u0003BF";
        objectArray[28] = "9\u0011k\u0005\u0003\u00060Wl\u0006q\u0007`\n)\u00156\u0017\t_eD\u0000\u0006d\u001cn\u0018\u001by9\u0011k\u0005\u0003\u00060Wl\u0006q";
        objectArray[29] = "1}s\u0004)Lb,u^SD\ryd\u0004b]dt7H6-1+4\u000b#D<xx_S";
        objectArray[30] = "DEZ{`<_FWg\ry.NA}<dSJ\u0000\"pUDYX(<(@\u0018\u0007d\r";
        objectArray[31] = "Z9<\u001a\u000e\u000f\th:@t\u0275f=}]J\u0014\u0007n,[\u0010";
        objectArray[32] = "]\u001287\u0006c\u000eC>m|\u0295a\u0017}b\u0004:^[.iG";
        objectArray[33] = "?\u000f>\ndak\u00165\u001f^ho\u0017.\u00183d\u0002U+\u001a<<9\u000bm\u0018d\u0002<\u0011>\u0017`9bW<O^?f\u0004.O=k\u007f\u000f;u";
        objectArray[34] = "YH\u0016\u0003\f\u001f\f\\\u001a\ns.uw.>s\u001aWQ\u001b\r\u001dOC]\u0012";
        objectArray[35] = "a\u007f\u0005R A!:WKK\\<:5\u000eq\n=.NN4X$E";
        objectArray[36] = "\u0001d\u000fc~\u0012]1\u0005bG\u000eX\"<t#\u0012S^R,z\u000b\u000e;\u0007v(R>";
        objectArray[37] = "^\u0016zPGVWP}S5C\t\u000e!@\\O0\u0000!PX)_Xy\\JD\u001cS%G5";
        objectArray[38] = "ax\u0016\u007fp\u001f1c_(K\u0007`m\u000e47\u0010wY\u000237\u001ckm\u0014O&Ltd\u001f4uL`ao!rC0o\t\u007fuEk\u0002";
        objectArray[39] = "4~x}M\u001d`gshw\u0011dfLo\u001c\u0019ovl\u0002\u001e\u0014n+u`\u000eA{s\u0017";
        objectArray[40] = ".;\u0001(\u0018x}j\u0007rb\u0199\u0012j\u0004k\u0018#.9\u001ej\b";
        objectArray[41] = ";\u000f2{l5w\\98TqkO\u0007b/klR=b({\u0006]>=lgh\u000fhz>\n;\u000f2{l5w\\98T";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "{p\u001dW#Of%\u0011V[\u0005\u0014 \u0006Rj\u0018i$G\r&)~7\u001f\u0007jTzv@K[";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ClientSideTime.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ClientSideTime.m[n] = clazz = Class.forName(ClientSideTime.n[n]);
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
        Field field = ClientSideTime.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ClientSideTime.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ClientSideTime.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ClientSideTime.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ClientSideTime.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClientSideTime.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClientSideTime.o(clazz3, string2, clazz2)) != null) {
                    ClientSideTime.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClientSideTime.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClientSideTime.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClientSideTime.D(299736556509199L, 0L);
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
        Method method = ClientSideTime.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ClientSideTime.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ClientSideTime.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ClientSideTime.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ClientSideTime.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClientSideTime.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClientSideTime.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClientSideTime.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClientSideTime.D(299736556509199L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClientSideTime.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClientSideTime.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClientSideTime.D(299736556509199L, 0L);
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
            if (c == '\u00f8' || c == 'M' || c == '\u00f2' || c == '$') {
                field = ClientSideTime.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ClientSideTime.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ClientSideTime.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClientSideTime" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ClientSideTime.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClientSideTime.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ClientSideTime.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(ClientSideTime.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
    static <T> T m(Object... args) { return null; }
}

