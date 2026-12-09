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
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_2824;
import net.minecraft.class_2846;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Swing
extends ToggleableModule {
    private final BooleanSetting field38;
    private boolean field214;
    private final BooleanSetting method39;
    public final NumberSetting<Float> field212;
    public static Swing field397;
    private final BooleanSetting string88;
    private final BooleanSetting field483;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public Swing() {
        super(RenderImpl3.field201("f/\\6R"), "Modify swinging", ModuleCategory.PLAYER);
        long l = a ^ 0x2ADD35676CC0L;
        Swing module_0285D3 = this;
        long unused0 = 0x4B503C814AB07C1AL ^ l;
        long unused1 = 0x6873B08840ECE663L ^ l;
        Swing module_0285D32 = this;
        long unused2 = 0x126DCB60273FA3DEL ^ l;
        module_0285D3.field212 = new NumberSetting<Float>(RenderImpl3.field201("f(P=Q"), Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(2.0f)).incremental(0.1f);
        Swing module_0285D33 = this;
        long unused3 = 0x6EAACEA263E9A5BAL ^ l;
        module_0285D32.field483 = new BooleanSetting("NoSwing", 5 >> 2);
        Swing module_0285D34 = this;
        long unused4 = 0x4D7EFE04300E062AL ^ l;
        module_0285D3.method39 = new BooleanSetting("Swing", (2 & 5) != 0);
        Swing module_0285D35 = this;
        long unused5 = 0x49D0C6E8D8EB1E8EL ^ l;
        module_0285D3.string88 = new BooleanSetting("Strict", (3 ^ 3) != 0);
        Swing module_0285D36 = this;
        long unused6 = 0x5734F643BEA5D461L ^ l;
        module_0285D3.field38 = new BooleanSetting(RenderImpl3.field201("z>S0T6Q"), 3 >> 2);
        field397 = module_0285D3;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.method39;
        settingArray[2 ^ 3] = this.string88;
        module_0285D3.field483.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.field212;
        settingArray2[3 >> 1] = this.field483;
        settingArray2[2] = this.field38;
        this.registerSettings(settingArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field368(EventUpdate object) {
        boolean bl;
        block6: {
            block7: {
                long l = a ^ 0x15D7D2CED36DL;
                int n = AutoEat.string85();
                Swing module_0285D3 = object2;
                Object object2 = object;
                object = module_0285D3;
                try {
                    try {
                        bl = (Boolean)((Swing)object).field483.getValue();
                        if (n == 0) break block6;
                        if (!bl) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw Swing.a(class_1512);
                    }
                    Globals.mc.field_1724.field_6279 = 3 >> 2;
                    Globals.mc.field_1724.field_6252 = (3 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw Swing.a(class_1513);
                }
            }
            bl = (Boolean)((Swing)object).field38.getValue();
        }
        try {
            if (!bl) return;
            Globals.mc.field_1724.field_6266 = class_1268.field_5810;
            return;
        }
        catch (class_151 class_1514) {
            throw Swing.a(class_1514);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field132(EventPacket$Send var1_1) {

    }
    static {
        block11: {
            block10: {
                Swing.a = RusherhackImpl47.a(-203129162662169854L, -4859946190193437509L, MethodHandles.lookup().lookupClass()).a(63153505594870L);
                Swing.f = new Object[60];
                Swing.g = new String[60];
                Swing.b();
                Swing.e = new HashMap<K, V>(13);
                var0 = Swing.a ^ 2480713448673L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00f2L8I\u00a6\u008f\u00e5\u00fd#\u00b6[\tb\u00cf\u00ca\u00ccy\u00be\u00fb\u00f9\u00c5s\u00055 P\u00a1ts\u00ff\u0005\u00d3\u0089\u0013\u00d1H\u00eb\u00a3\u001b\u00b6V\u00f3O\u00966M\u00ee\u00d8\u00c9\u0084\u00d2N9\u00bb\u00d7\u00be\u001f\u0010\u0018_1\u0089^\u0097Wt\u00e8MbA\u00b1\u00e8\u0016\u00e5\u0010\u0085\u00e58>ar\u0000\u00e9\u00c3\u00ea\u00e1\u00d0\u00ee\u00b1\u00809\u0010\u009b~]\u00a6r\u000f\u00d9\u0099\u00ce\u00acyR\u0098\u00b1H\u00f3";
                var8_6 = "\u00f2L8I\u00a6\u008f\u00e5\u00fd#\u00b6[\tb\u00cf\u00ca\u00ccy\u00be\u00fb\u00f9\u00c5s\u00055 P\u00a1ts\u00ff\u0005\u00d3\u0089\u0013\u00d1H\u00eb\u00a3\u001b\u00b6V\u00f3O\u00966M\u00ee\u00d8\u00c9\u0084\u00d2N9\u00bb\u00d7\u00be\u001f\u0010\u0018_1\u0089^\u0097Wt\u00e8MbA\u00b1\u00e8\u0016\u00e5\u0010\u0085\u00e58>ar\u0000\u00e9\u00c3\u00ea\u00e1\u00d0\u00ee\u00b1\u00809\u0010\u009b~]\u00a6r\u000f\u00d9\u0099\u00ce\u00acyR\u0098\u00b1H\u00f3".length();
                var5_7 = 24;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = Swing.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    var6_5 = "\u00d9d\u0090:\u0099Af\u00ec\u00b5(\u001dR5\u00c7\u00e9\u00ad\u0010@Ff\u0096\u00aa\u00ab\u00dc\u00c7\u00c7\u0086d\u00f4>\u00e5n\u00a4";
                    var8_6 = "\u00d9d\u0090:\u0099Af\u00ec\u00b5(\u001dR5\u00c7\u00e9\u00ad\u0010@Ff\u0096\u00aa\u00ab\u00dc\u00c7\u00c7\u0086d\u00f4>\u00e5n\u00a4".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = Swing.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    break;                }
                case 0:
lbl54:
                // 1 sources

                break;            }
        }
        Swing.b = var9_3;
        Swing.c = new String[7];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A1E;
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
                throw new RuntimeException("org/rusherhack/client/impl/Swing", exception);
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
            Swing.c[n2] = Swing.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Swing.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Swing" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 55;
            case 2 -> 49;
            case 3 -> 29;
            case 4 -> 16;
            case 5 -> 59;
            case 6 -> 37;
            case 7 -> 13;
            case 8 -> 14;
            case 9 -> 33;
            case 10 -> 9;
            case 11 -> 24;
            case 12 -> 58;
            case 13 -> 8;
            case 14 -> 2;
            case 15 -> 15;
            case 16 -> 10;
            case 17 -> 43;
            case 18 -> 44;
            case 19 -> 41;
            case 20 -> 22;
            case 21 -> 40;
            case 22 -> 20;
            case 23 -> 28;
            case 24 -> 62;
            case 25 -> 11;
            case 26 -> 60;
            case 27 -> 39;
            case 28 -> 42;
            case 29 -> 51;
            case 30 -> 63;
            case 31 -> 46;
            case 32 -> 1;
            case 33 -> 38;
            case 34 -> 57;
            case 35 -> 26;
            case 36 -> 19;
            case 37 -> 54;
            case 38 -> 25;
            case 39 -> 3;
            case 40 -> 5;
            case 41 -> 0;
            case 42 -> 47;
            case 43 -> 35;
            case 44 -> 27;
            case 45 -> 23;
            case 46 -> 18;
            case 47 -> 36;
            case 48 -> 6;
            case 49 -> 61;
            case 50 -> 53;
            case 51 -> 50;
            case 52 -> 56;
            case 53 -> 7;
            case 54 -> 4;
            case 55 -> 30;
            case 56 -> 31;
            case 57 -> 32;
            case 58 -> 52;
            case 59 -> 12;
            case 60 -> 34;
            case 61 -> 17;
            case 62 -> 48;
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
        Swing.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "R\u0013(9\u0007\u0015N\t*e\u001d\u0001^\nat\u001a\u0012XO<r\u0001\u0014T\u000f(9&\u0005I\u0015&y\u0012";
        objectArray[1] = "K=\u0003\\>2@2\u0012\u0013_<K9\u0016I";
        objectArray[2] = "&\u001bjC)&:\u0001h\u001f32*\u0002#\u000e7:,\u0007yC2>9\u0005#\u039c";
        objectArray[3] = "8\u00177&\n\u001a$\r5z\u0010\u000e4\u000e~k\u0017\u001d2K#m\f\u001b>\u000b7&:\u00008\t5i\u0016<2\u0011$a\u0016\b";
        objectArray[4] = "\u001d\"f\u0013p\u0000\u001d\"qO|\u000f\u0007iqQ|\u001a\u0000\u0018#\b,";
        objectArray[5] = "\u0007\u0010ev%(\u0007\u0010r*)'\u001d[r4)2\u001a*#`|wM\u0016}9;26G)l\u007f";
        objectArray[6] = ".s%\"\r:2i'~\u0017.\"jlo\u0013&$o6\"\u001e?(/'z\u001a!5rlb\u001a;6n0gQ\n7d,x/.\"j'x";
        objectArray[7] = "k\u001e\u0007\n>!k\u001e\u0010V2.qU\u0010H2;v$A\u0011j~";
        objectArray[8] = "&\ti\u0002\tv:\u0013k^\u0013b*\u0010 O\u0017j,\u0015z\u0002\u0012n9\u0017 \u0234";
        objectArray[9] = Integer.TYPE;
        Swing.g[9] = "java/lang/Integer";
        objectArray[10] = "\u000b\u0001;Z\u0016s\u000b\u0001,\u0006\u001a|\u0011J,\u0018\u001ai\u0016;}LO,";
        objectArray[11] = "6E\u001a\u001b\u0014f=J\u000bTxe3H\t\u001bT";
        objectArray[12] = Boolean.TYPE;
        Swing.g[12] = "java/lang/Boolean";
        objectArray[13] = "\u007fB@\b\u0005icXBT\u001f}s[\tE\u0018nu\u001eBP\u0012rd\u001eS_\u0007y>uQC\u0019hSQIE\u0012p|QEJ\u0012";
        objectArray[14] = Void.TYPE;
        Swing.g[14] = "java/lang/Void";
        objectArray[15] = "pVWV^&pV@\nR)j\u001d@\u0014R<ml\u0012J\u0005w";
        objectArray[16] = "WM~CUvWMi\u001fYyM\u0006i\u0001YlJw=Y\u000e";
        objectArray[17] = "'BWJ:\u0010'B@\u00166\u001f=\t@\b6\n:x\u0010Ug";
        objectArray[18] = "86CTO+$,A\bU?4/\n\u0019Q72*PT\\.>jc\u0016R<6(W";
        objectArray[19] = "@-,Vj\u001eK\"=\u0019\u0002\u001eE-.";
        objectArray[20] = Float.TYPE;
        Swing.g[20] = "java/lang/Float";
        objectArray[21] = "f+pUWjO\u0012lOU6U\u0006|L\u001e'R\u0015z\tC!I\u0013vIWjn\u0002kSY*Z\\";
        objectArray[22] = "IZ'p%HU@%,?\\ECn=;TCF4p>PVDn,2SBM2p\u0576";
        objectArray[23] = "TZJ3XT_U[|%LLRR5";
        objectArray[24] = "\u0002J#WdM\u001eP!\u000b~Y\u000eSj\u001ayJ\b\u00167\u001cbL\u0004V#WXM\u0000Z!\u000bE]\u0019L-\u0017q";
        objectArray[25] = Double.TYPE;
        Swing.g[25] = "java/lang/Double";
        objectArray[26] = "\u001aq-\u001dQJ\u0006k/AK^\u0016hdPOV\u0010m>\u001dBO\u001c-,VBK\u0000q/\u001dNP\u0011v&V\rr\u001ag?_F";
        objectArray[27] = "WQ9I \u007f~h%S\"#d|5Pi2co3\u001544xi?U \u007f_x\"O.?k&";
        objectArray[28] = "\u007f\b4\u0017q>c\u00126Kk*s\u0011}Zl9uT0Vn&q\u00147\u0017b9w\u000f>\\m?>)'Kj%w92Iw>b\u001f";
        objectArray[29] = "d`d\u000fkfxzfSqrhy-Buzn|w\u000fxcb<eDxg~`f\u000ft|ogoD7^dvvM|PjffFvar";
        objectArray[30] = "5O[\u001et(:^\u0013%d=5y\u0017OV<%^\u000bCb*Y@WXv:2\u0013VWuQhS\u0013\u001e2`$DVD\r";
        objectArray[31] = "A4\u000f\u000b;<N%G0-(Q\u0007WT?(-'CA2\u007fD(]\fB";
        objectArray[32] = "%\u0007pJrd%\u0013mP\u0015l/\u0005jZB;qR26\u007fk~X>\u000byc,\u001a";
        objectArray[33] = "=rMG\u0005\to|LPn_\u0004'JA\u0013Jkp\u0007\u0003\r6>aKA\u0012Yi,\t_n";
        objectArray[34] = ";\u001d\u0000~}Zh\u0001\u0001s\u0003\u01cdU\nR=3\u001f-\n\u0014<x!:Z\u0013s=Y:\u001c\u00128\u0003";
        objectArray[35] = "T]\u001e3;P\u0018\bO`\u000bN\u0005Nzf`B\u0005N\"22EWW\u001dj;^P2";
        objectArray[36] = "]\u0002|G\u0015\u001a\u0004Wx\u0006z\u0120c\f/\u0011\u0005X\u0011Pz\u0016\bd";
        objectArray[37] = "':nu9Pu4obR\u0193\u001e5.i2\u001fcijl6";
        objectArray[38] = "G\u0015`\u0002m4@\u001c}\n\u000b>\u0015\ny]g\fAL\"\u00040[C\n~\u00064&\u001b\u0007#\\\u000b";
        objectArray[39] = "?X5l\rG{[;0gGgD/0\u000eK^J/ \n-0Zs!\u000b@q\u001bt2g";
        objectArray[40] = "9Wi\\G[kYhK,\u00b2\u0000\u0002uKM\u001e`VxJK";
        objectArray[41] = "\u0012\u0003'\u0002Wf\u000f\u0003r\u00113l\u001eV(\u0012O{\tb$\u0015Ow\u0015V2iQ+\u000eB\"\u0002\u0002*\u0001AIXBoH\u0006x\u0014U*\u00129";
        objectArray[42] = "\u0003\u0013L[> \u0013\u001fL\u001bT4a\u001aO[d&\u0019\u001a\tZ/\u0018\u000eJ\u000e\u0015j`\u000e\f\u000f^T";
        objectArray[43] = "+\b7v\u0019=|\u0003}|(=w\u0012FsN-w\niwDF*\u00175fD+kV2u(wk\u00176%\u0019;|Rl\u001a";
        objectArray[44] = "O*\u001f>hu\u0016\u007f\u001b\u007f\u0007\u03c1q$Lhx7\u0003x\u0019ou\u000b";
        objectArray[45] = "L:\\W\u0005\u0006_yM\f{1k\tb%!iL:\\W\u0005\u0006_yM\f";
        objectArray[46] = "JNOU~#BZ\f\u0016C#OW\t\t\u00043&^H\u0004$,\u001e\n\u0005\b)]JNOU~#BZ\f\u0016C";
        objectArray[47] = "\u000e\u0016X\u001et>\u001d\u0005\f\u0010\tn\u0006\u0001P\u0011^=WU\f}`z\u000b\u000fICsi_\u0001";
        objectArray[48] = "\u0006\u0013N\u001dV2\u0000\u001b\u001c_fa\r\u0017\u001aA11VEO-Xd\n\u0005B_\u00041\r\b";
        objectArray[49] = "M_zFvd\u001fQ{Q\u001d\u03f2t\nfQ|!\u0014^kPz";
        objectArray[50] = "eS\u001f\u000bvNc[MIF\u001dnWKW\u0011M5\u0007\u0015;v\n7FCV7K0U";
        objectArray[51] = "nUY\u0005H\u0012*VWY\"\u00068JZYe\u0016Q\u001e^\f^\u0014<_\u001f\u000bMxnUY\u0005H\u0012*VWY\"";
        objectArray[52] = "P\"DrS!\b/\u0019(l2\n3G\";eQo\u001culg\u00179\u001fq\u0011?\u001adE";
        objectArray[53] = "u-d\t~\u0016)ia\r\u000e\ns}y\u0004k\u0006sjj\r\u000e\u000bqp8\u00161W{p\u007finPrvs\u00142\u0014wr\u0003";
        objectArray[54] = "^'dX/OX/6\u001a\u001f\u001cU#0\u0004HL\u000epjhv\bX-)Ve\u001b\f#";
        objectArray[55] = "o\u0014Ixy\u000f=\u001aHo\u0012\u03e1VAUosJ6\u0015Xnu";
        objectArray[56] = "4\u0017' _cf\u0019&74\u038e\rA3 O72\u0013=!X";
        objectArray[57] = "cWvC\u0011`1YwTz\u01a1Z\bt\u0000\u000637I5\u0007\u0015";
        objectArray[58] = "Q\u001d\u0005\u0011\u001eSFZ^\u0005e\tQbT\u000f\u001b\u0010]\u0004T\u001b\u0006\n";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "\t[ 67 [U!!\\\u047f0\u000e<!=ePZ1 ;";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Swing.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Swing.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Swing.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Swing.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Swing.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Swing.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Swing.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Swing.o(clazz3, string2, clazz2)) != null) {
                    Swing.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Swing.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Swing.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Swing.D(89881341907828L, 0L);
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
        Method method = Swing.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Swing.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Swing.C(l, l2);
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
                clazz3 = Swing.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Swing.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Swing.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Swing.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Swing.D(89881341907828L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Swing.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Swing.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Swing.D(89881341907828L, 0L);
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
            if (c == 'o' || c == 'P' || c == '\u00c8' || c == 'Y') {
                field = Swing.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'o' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Swing.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Swing.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Swing" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Swing.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Swing.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

