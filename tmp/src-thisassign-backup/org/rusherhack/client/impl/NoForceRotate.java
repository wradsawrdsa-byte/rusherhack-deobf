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
import net.minecraft.class_151;
import net.minecraft.class_2708;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$148;
import org.rusherhack.client.impl.Rusherhack$314;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class NoForceRotate
extends ToggleableModule {
    private float field260;
    private float field329;
    private final EnumSetting<Rusherhack$314> string34;
    private static final long a = RusherhackImpl47.a(-1076216207844902293L, 1953015587434841727L, MethodHandles.lookup().lookupClass()).a(94330390928058L);
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public NoForceRotate() {
        super("NoForceRotate", RenderImpl4.invoke117("Prevents the server from rotating you"), ModuleCategory.MISC);
        long l = a ^ 0xCF12AD05494L;
        long unused0 = 0x4A16D527566B1841L ^ l;
        long unused1 = 0x5E0D9DDC7C53FAF6L ^ l;
        NoForceRotate module_82D0B9 = this;
        long unused2 = 0x1F22BC68E05AF3CEL ^ l;
        module_82D0B9.string34 = new EnumSetting<Rusherhack$314>("Mode", Rusherhack$314.NORMAL);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void string13(EventPacket$Receive eventPacket$Receive) {
        int n;
        NoForceRotate module_82D0B9;
        block24: {
            class_746 class_7462;
            int n2;
            block23: {
                Object object;
                block22: {
                    long l = a ^ 0x2CBD396BFF83L;
                    n2 = RusherhackImpl33.field192();
                    module_82D0B9 = this;
                    object = this = eventPacket$Receive.getPacket();
                    try {
                        try {
                            if (n2 != 0) break block22;
                            if (!(object instanceof class_2708)) return;
                        }
                        catch (class_151 class_1512) {
                            throw NoForceRotate.a(class_1512);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw NoForceRotate.a(class_1513);
                    }
                }
                try {
                    class_2708 unused0 = (class_2708)object;
                    if (n2 != 0) {
                        return;
                    }
                }
                catch (class_151 class_1514) {
                    throw NoForceRotate.a(class_1514);
                }
                try {
                    try {
                        class_7462 = Globals.mc.field_1724;
                        if (n2 != 0) break block23;
                        if (class_7462 == null) return;
                    }
                    catch (class_151 class_1515) {
                        throw NoForceRotate.a(class_1515);
                    }
                    class_7462 = Globals.mc.field_1724;
                }
                catch (class_151 class_1516) {
                    throw NoForceRotate.a(class_1516);
                }
            }
            try {
                try {
                    n = class_7462.field_6012;
                    if (n2 != 0) break block24;
                    if (n < (int)f) {
                        return;
                    }
                }
                catch (class_151 class_1517) {
                    throw NoForceRotate.a(class_1517);
                }
            }
            catch (class_151 class_1518) {
                throw NoForceRotate.a(class_1518);
            }
            n = Rusherhack$148.field483[eventPacket$Receive.getStage().ordinal()];
        }
        switch (n) {
            case 1: {
                NoForceRotate module_82D0B92 = module_82D0B9;
                try {
                    module_82D0B92.field260 = Globals.mc.field_1724.method_36454();
                    module_82D0B92.field329 = Globals.mc.field_1724.method_36455();
                    return;
                }
                catch (class_151 class_1519) {
                    throw NoForceRotate.a(class_1519);
                }
            }
            case 2: {
                RusherHackAPI.schedule(() -> {
                    long l = a ^ 0x54B651A359D7L;
                    Globals.mc.field_1724.method_36456(this.field260);
                    Globals.mc.field_1724.field_5982 = this.field260;
                    Globals.mc.field_1724.method_36457(this.field329);
                    Globals.mc.field_1724.field_6004 = this.field329;
                });
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[43];
        i = new String[43];
        NoForceRotate.b();
        e = new HashMap(13);
        long l = a ^ 0x49DCFB6E4547L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0017\u00ee\u00d2\u00fa\u00b6\u00d1!/\u001a\u009d\u00d5\u0000\u00d1\u0006\u00dc\u00b6 \u00c7\u00ec\u001e\u00ae\u0095\u00a6&i\u00c7\u001d\u0098\u00a8\u00c2\u00d7`\u007fW\u00e0\u00c6\u00e4\u00d2\u00b6\u000f\u00bb2qZ\u00d3\u00db\u0019\u0019\u00fa@\u0007\u0010v51\u00f8\u001d\u0087gT\u00fd\u00970\u00b4\u0000?\u00e2>\u001a\u00d1Q\u00c8P\u00ce\f-\u00dd0\u00a0!\u0017\u00019\u0013\u0094\n\u0090\u00d3\\\u00d1\u00945GCc\u00a7 m\u00f3\u00b7\u0007}\u00db\u00dc\u00d9\u001e\u00d9;\u00b6L\u007f\u00c9G\u00b2";
        int n2 = "\u0017\u00ee\u00d2\u00fa\u00b6\u00d1!/\u001a\u009d\u00d5\u0000\u00d1\u0006\u00dc\u00b6 \u00c7\u00ec\u001e\u00ae\u0095\u00a6&i\u00c7\u001d\u0098\u00a8\u00c2\u00d7`\u007fW\u00e0\u00c6\u00e4\u00d2\u00b6\u000f\u00bb2qZ\u00d3\u00db\u0019\u0019\u00fa@\u0007\u0010v51\u00f8\u001d\u0087gT\u00fd\u00970\u00b4\u0000?\u00e2>\u001a\u00d1Q\u00c8P\u00ce\f-\u00dd0\u00a0!\u0017\u00019\u0013\u0094\n\u0090\u00d3\\\u00d1\u00945GCc\u00a7 m\u00f3\u00b7\u0007}\u00db\u00dc\u00d9\u001e\u00d9;\u00b6L\u007f\u00c9G\u00b2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = NoForceRotate.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 2424601884825736884L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4CE;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoForceRotate", exception);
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
            NoForceRotate.c[n2] = NoForceRotate.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoForceRotate.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoForceRotate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 20;
            case 1 -> 46;
            case 2 -> 59;
            case 3 -> 25;
            case 4 -> 22;
            case 5 -> 0;
            case 6 -> 48;
            case 7 -> 9;
            case 8 -> 1;
            case 9 -> 35;
            case 10 -> 49;
            case 11 -> 6;
            case 12 -> 17;
            case 13 -> 16;
            case 14 -> 36;
            case 15 -> 39;
            case 16 -> 45;
            case 17 -> 2;
            case 18 -> 41;
            case 19 -> 53;
            case 20 -> 44;
            case 21 -> 26;
            case 22 -> 11;
            case 23 -> 15;
            case 24 -> 55;
            case 25 -> 58;
            case 26 -> 61;
            case 27 -> 4;
            case 28 -> 10;
            case 29 -> 13;
            case 30 -> 24;
            case 31 -> 38;
            case 32 -> 54;
            case 33 -> 29;
            case 34 -> 3;
            case 35 -> 43;
            case 36 -> 23;
            case 37 -> 5;
            case 38 -> 14;
            case 39 -> 62;
            case 40 -> 63;
            case 41 -> 51;
            case 42 -> 21;
            case 43 -> 47;
            case 44 -> 33;
            case 45 -> 34;
            case 46 -> 50;
            case 47 -> 37;
            case 48 -> 30;
            case 49 -> 27;
            case 50 -> 12;
            case 51 -> 57;
            case 52 -> 42;
            case 53 -> 56;
            case 54 -> 31;
            case 55 -> 18;
            case 56 -> 28;
            case 57 -> 52;
            case 58 -> 8;
            case 59 -> 60;
            case 60 -> 19;
            case 61 -> 32;
            case 62 -> 7;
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
        NoForceRotate.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "tT]BJ{tTJ\u001eFtn\u001fJ\u0000Fain\u001a]\u0017";
        objectArray[1] = "8Fjk2\u00008F}7>\u000f\"\r})>\u001a%|)qi";
        objectArray[2] = Float.TYPE;
        NoForceRotate.i[2] = "java/lang/Float";
        objectArray[3] = Void.TYPE;
        NoForceRotate.i[3] = "java/lang/Void";
        objectArray[4] = "g[aW\u0014~{Ac\u000b\u000ejkB(\u001a\nbmGrW\u000ffxE(\u0381";
        objectArray[5] = "\u0010\u0014Y\rT\r\f\u000e[QN\u0019\u001c\r\u0010@J\u0011\u001a\bJ\rG\b\u0016HyOI\u001a\u001e\nM";
        objectArray[6] = "^\\'>\u0004kBF%b\u001e\u007fREns\u001awT@4>\u0017nX\u0000&u\u0017jD\\%>\u001bqU[,uXS^J5|\u0013]PZ%w\u0019lH";
        objectArray[7] = "FDOWFaZ^M\u000b\\uJ]\u0006\u001aX}LX\\W]yYZ\u0006\u017d";
        objectArray[8] = "p.:7|\u0014l48kf\u0000|7szb\bz2)7o\u0011vr/|`\u0005z.s]|\u0000h\u00112}k";
        objectArray[9] = "Y\u0005$:$CR\n5uY[A\r<<";
        objectArray[10] = "-\u001c\u001b2V\r1\u0006\u0019nL\u0019!\u0005R\u007fK\n'@\u0019jA\u00166@\beT\u001dl+\nyJ\f";
        objectArray[11] = "t{[}MohaY!W{xb\u00120Ph~'Y%Zto'O'^}~'o'^}~";
        objectArray[12] = "-o\u0001FcD-o\u0016\u001aoK7$\u0016\u0004o^0UD]?";
        objectArray[13] = Integer.TYPE;
        NoForceRotate.i[13] = "java/lang/Integer";
        objectArray[14] = "UULvsIION*i]YL\u0005;mU_I_v`LS\ty-rT_Uc9bW{wb";
        objectArray[15] = "1\u0019L\u0001Q\u001f:\u0016]N-\u00065\u0016[\u0002\u0013\u0016";
        objectArray[16] = "\u0010IGo[e\fSE3Aq\u001cP\u000e\"Ey\u001aUTo@}\u000fW\u000e\u033d";
        objectArray[17] = "l0`\u0004kGp*bXqS`))Iu[f,s\u0004xBjlb\\|\\w1)D|Ft-uA7wu'i^IS`)b^";
        objectArray[18] = "\u001c\u0007\u007f!\"\u0018\u001c\u0007h}.\u0017\u0006Lhc.\u0002\u0001=9:vG";
        objectArray[19] = "\u001d\u000b\u0006X=q\u0001\u0011\u0004\u0004'e\u0011\u0012O\u0015#m\u0017\u0017\u0015X&i\u0002\u0015O\u04a4";
        objectArray[20] = "x\u0005";
        objectArray[21] = "G\u0019qk\u0017ML\u0016`$vCG\u001dd~";
        objectArray[22] = "fR\u0013\u0007KZ&U\u001e[4V4\u0016u\u001a]V4j\u001e_X_`WV\u0014RHY";
        objectArray[23] = "[v\u001aik\u0004\u0011l\u0016,\u0000\u000b`,In=]\u001f`\rmgbQ%Ik?\u001d\u001daJ1\u0000";
        objectArray[24] = "b1~{1q}-\u0018imne0O>39=\\!nb>1\"ew}~";
        objectArray[25] = "Q]\u0000\u0011b\u0005\u0015D\u001fQR\u0015\tY\n@\u0005EP\fR,hC\u0011K\u0016^c@XT";
        objectArray[26] = "25\f\u000b5\u001d3;IZ\u0005#O\u0000<f9\bu6G\u001d8\u00060g";
        objectArray[27] = "\u0016@\\q\u0002yRYC12bBUR+^P\u0014\u0017\u000eq\u000f\u0007\u0015\u0011K3Ju\u001e\u0012\u0002,2";
        objectArray[28] = "DecbJN\f.ius\u0014\u000e0nb\u001a\u0017tmla\u000fM\f=\u007fv\u0016s";
        objectArray[29] = "xnh~\u00056{/z:w1z2fi\n.|Rb{\u0013tv9{>\nu\u0011hf\u007fM{a)pyGJ";
        objectArray[30] = "z\b3s(\nj\t/>Z\u01a3\u0010_2g&Mh\u000f!p?s";
        objectArray[31] = "\u0005e^\u0003\u0018\r\u0005wTQj\f\u0002eaS\u0001\u0000\u0002e9Q\u0018\u0013\u0006`\u0000X\u0013\u0013\u0002\u0019";
        objectArray[32] = "<\u000e-Q\u001c,x\u00172\u0011,7h\u001b#\u000b@\u0005>Y\u007fQ\u0013R?_:\u0013T 4\\s\f,hh\u001dy]\\)~\u001bsl";
        objectArray[33] = "7febP4v7i{6\u0002M\u0004@JrD7febP4v7i{";
        objectArray[34] = ";TXIj7\u007fMG\tZ,oAV\u00136\u001e9\u0003\nIfI8\u0005O\u000b\";3\u0006\u0006\u0014Z";
        objectArray[35] = "oN\\x,\u0001+WC8\u001c\u001a;[R\"p(m\u0019\u000ex\"\u007fl\u001fK:d\rg\u001c\u0002%\u001cE;]\btl\u0004-[\u0002E";
        objectArray[36] = "\u001dnr^Za\u0012fvO6\u0463qi YN>Ng/X\r";
        objectArray[37] = "$\u000bR9bF`\u0012MyRV|\u000fXh\u0005\u0006%[\u0006\u0004c[x\u001e\u0002|3Ho\u0007";
        objectArray[38] = "!\b\u001fh-\u0014k\u0012\u0013-F\u02c8\u001aYL.9\nhROg&";
        objectArray[39] = "\u0015sEmg\u0018QjZ-W\bMwO<\u0000[\u001d*\u0011Pm^UeS\"f]\u001cz";
        objectArray[40] = "}\u0011  I\"7\u000b,e\"\u0204F@sf]<4Kp/B";
        objectArray[41] = "X\u001d(\u001f#\u001cYDqA@\u0001\b{+C&\u0018^\t4_";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "e\u0018\"K-~>Os^H([\u001f|\u00138|gSrIv\u0004eB \\08)Lz\u0012H";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NoForceRotate.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                NoForceRotate.g[n] = clazz = Class.forName(i[n]);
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
        Field field = NoForceRotate.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NoForceRotate.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NoForceRotate.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = NoForceRotate.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoForceRotate.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoForceRotate.o(clazz3, string2, clazz2)) != null) {
                    NoForceRotate.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoForceRotate.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoForceRotate.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoForceRotate.D(1510593463215152L, 0L);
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
        Method method = NoForceRotate.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NoForceRotate.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NoForceRotate.C(l, l2);
        Object object = g[n];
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
                clazz3 = NoForceRotate.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoForceRotate.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoForceRotate.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoForceRotate.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoForceRotate.D(1510593463215152L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoForceRotate.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoForceRotate.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoForceRotate.D(1510593463215152L, 0L);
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
            if (c == '\u00c3' || c == 'D' || c == 'b' || c == '\u00ed') {
                field = NoForceRotate.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NoForceRotate.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NoForceRotate.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NoForceRotate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NoForceRotate.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoForceRotate.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

