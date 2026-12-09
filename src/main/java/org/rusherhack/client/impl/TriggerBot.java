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
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1934;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class TriggerBot
extends ToggleableModule {
    private final Timer field588;
    private final BooleanSetting invoke28;
    private final NullSettingImpl string22;
    private final NumberSetting<Float> string52;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public TriggerBot() {
        super("TriggerBot", "Automatically attack entities that are on your crosshair", ModuleCategory.COMBAT);
        long l = a ^ 0x4C4C4FD3B1D5L;
        long unused0 = 0x21672C37C95F267FL ^ l;
        long unused1 = 0x7BFD40CC5229988CL ^ l;
        TriggerBot module_53B461 = this;
        long unused2 = 0x59FEFA6D675BEC6FL ^ l;
        this.invoke28 = new BooleanSetting("WeaponCheck", (2 & 5) != 0);
        TriggerBot module_53B4612 = this;
        long unused3 = 0x28EA3B7E94BB15B5L ^ l;
        module_53B461.string52 = new NumberSetting<Float>("FpsedoTtbac", Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(20.0f));
        TriggerBot module_53B4613 = this;
        this.string22 = new NullSettingImpl().field425((4 ^ 5) != 0, (2 & 5) != 0);
        TriggerBot module_53B4614 = this;
        this.field588 = new Timer();
        Setting[] settingArray = new Setting[3];
        settingArray[3 & 4] = this.invoke28;
        settingArray[3 & 5] = this.string52;
        settingArray[2] = this.string22;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    public void method57(EventUpdate object) {
        Timer timer;
        block33: {
            boolean bl;
            block32: {
                class_239 class_2393;
                Object object2;
                int[] nArray;
                block31: {
                    class_239 class_2395;
                    block30: {
                        class_310 class_3102;
                        block28: {
                            block29: {
                                block27: {
                                    long l = a ^ 0x5C72649D3F2L;
                                    nArray = AutoTotem.field156();
                                    TriggerBot module_53B461 = object2;
                                    object2 = object;
                                    object = module_53B461;
                                    try {
                                        try {
                                            class_3102 = Globals.mc;
                                            if (nArray == null) {
                                                if (class_3102.field_1724.method_7325()) return;
                                            }
                                            break block27;
                                        }
                                        catch (class_151 class_1512) {
                                            throw TriggerBot.a(class_1512);
                                        }
                                        class_3102 = Globals.mc;
                                    }
                                    catch (class_151 class_1513) {
                                        throw TriggerBot.a(class_1513);
                                    }
                                }
                                try {
                                    try {
                                        if (nArray != null) break block28;
                                        if (class_3102.field_1761.method_2920() != class_1934.field_9219) break block29;
                                        return;
                                    }
                                    catch (class_151 class_1514) {
                                        throw TriggerBot.a(class_1514);
                                    }
                                }
                                catch (class_151 class_1515) {
                                    throw TriggerBot.a(class_1515);
                                }
                            }
                            class_3102 = Globals.mc;
                        }
                        try {
                            try {
                                if (class_3102.field_1755 != null) return;
                                if (((TriggerBot)object).field243(Globals.mc.field_1724.method_6047())) break block30;
                                return;
                            }
                            catch (class_151 class_1516) {
                                throw TriggerBot.a(class_1516);
                            }
                        }
                        catch (class_151 class_1517) {
                            throw TriggerBot.a(class_1517);
                        }
                    }
                    class_2393 = class_2395 = Globals.mc.field_1765;
                    try {
                        try {
                            if (nArray != null) break block31;
                            if (!(class_2393 instanceof class_3966)) return;
                        }
                        catch (class_151 class_1518) {
                            throw TriggerBot.a(class_1518);
                        }
                        class_2393 = class_2395;
                    }
                    catch (class_151 class_1519) {
                        throw TriggerBot.a(class_1519);
                    }
                }
                object2 = (class_3966)class_2393;
                try {
                    try {
                        try {
                            try {
                                if (((class_3966)object2).method_17783() != class_239.class_240.field_1331) return;
                                bl = ((TriggerBot)object).string22.f(((class_3966)object2).method_17782());
                                if (nArray != null) break block32;
                            }
                            catch (class_151 class_15110) {
                                throw TriggerBot.a(class_15110);
                            }
                            if (!bl) return;
                        }
                        catch (class_151 class_15111) {
                            throw TriggerBot.a(class_15111);
                        }
                        timer = ((TriggerBot)object).field588;
                        if (nArray == null) {
                        }
                        break block33;
                    }
                    catch (class_151 class_15112) {
                        throw TriggerBot.a(class_15112);
                    }
                    bl = timer.passed(1000.0f / ((Float)((TriggerBot)object).string52.getValue()).floatValue());
                }
                catch (class_151 class_15113) {
                    throw TriggerBot.a(class_15113);
                }
            }
            if (!bl) {
                return;
            }
            Globals.mc.field_1761.method_2918(Globals.mc.field_1724, (class_1657)((class_3966)object2).method_17782());
            Globals.mc.field_1724.method_6104(class_1268.field_5808);
            timer = ((TriggerBot)object).field588;
        }
        timer.reset();
    }

    private boolean field243(class_1799 object) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x31086D421E5L;
                int[] nArray = AutoTotem.field156();
                TriggerBot module_53B461 = object2;
                Object object2 = object;
                object = module_53B461;
                try {
                    try {
                        bl = (Boolean)((TriggerBot)object).invoke28.getValue();
                        if (nArray != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw TriggerBot.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw TriggerBot.a(class_1513);
                }
            }
            bl = ItemUtils.isMeleeWeapon((class_1799)object2);
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA36;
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
                throw new RuntimeException("org/rusherhack/client/impl/TriggerBot", exception);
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
            TriggerBot.c[n2] = TriggerBot.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TriggerBot.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TriggerBot" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 40;
            case 1 -> 38;
            case 2 -> 9;
            case 3 -> 36;
            case 4 -> 32;
            case 5 -> 31;
            case 6 -> 47;
            case 7 -> 12;
            case 8 -> 28;
            case 9 -> 6;
            case 10 -> 25;
            case 11 -> 18;
            case 12 -> 44;
            case 13 -> 63;
            case 14 -> 55;
            case 15 -> 51;
            case 16 -> 60;
            case 17 -> 22;
            case 18 -> 4;
            case 19 -> 48;
            case 20 -> 27;
            case 21 -> 62;
            case 22 -> 37;
            case 23 -> 0;
            case 24 -> 54;
            case 25 -> 2;
            case 26 -> 13;
            case 27 -> 39;
            case 28 -> 16;
            case 29 -> 49;
            case 30 -> 17;
            case 31 -> 42;
            case 32 -> 46;
            case 33 -> 8;
            case 34 -> 7;
            case 35 -> 30;
            case 36 -> 11;
            case 37 -> 35;
            case 38 -> 45;
            case 39 -> 53;
            case 40 -> 43;
            case 41 -> 59;
            case 42 -> 19;
            case 43 -> 10;
            case 44 -> 34;
            case 45 -> 21;
            case 46 -> 3;
            case 47 -> 52;
            case 48 -> 57;
            case 49 -> 5;
            case 50 -> 26;
            case 51 -> 20;
            case 52 -> 14;
            case 53 -> 33;
            case 54 -> 24;
            case 55 -> 41;
            case 56 -> 15;
            case 57 -> 23;
            case 58 -> 29;
            case 59 -> 61;
            case 60 -> 56;
            case 61 -> 58;
            case 62 -> 50;
            default -> 1;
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
        TriggerBot.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "^e7N<IB\u007f5\u0012&]R|~\u0003\"UTy$N'QA{~\u04ff";
        objectArray[1] = "\u0001N.Np=\u001dT,\u0012j)\rWg\u0003m:\u000b\u0012<\u0014k$\u001d\u0012\u001d\to-\u001c";
        objectArray[2] = "@}8GPx@}/\u001b\\wZ6/\u0005\\b]G\u007fP\u000b'";
        objectArray[3] = "k(\u0012U*Ik(\u0005\t&Fqc\u0005\u0017&Sv\u0012WI~\u0017";
        objectArray[4] = "?k>\\\u0015Z?k)\u0000\u0019U% )\u001e\u0019@\"QyCH";
        objectArray[5] = "\u0004W\n{?Z\u0004W\u001d'3U\u001e\u001c\u001d93@\u0019mIad";
        objectArray[6] = "\u0006a187Q\u001a{3d-E\nxxu*V\f=%s1P\u0000}18\u0016A\u001dg?x\"";
        objectArray[7] = "i\f[>h\u0004b\u0003Jq\t\ni\bN+";
        objectArray[8] = Boolean.TYPE;
        TriggerBot.g[8] = "java/lang/Boolean";
        objectArray[9] = Double.TYPE;
        TriggerBot.g[9] = "java/lang/Double";
        objectArray[10] = "nakpS%r{i,I1bx\"=M9d}xpH=q\u007f\"\u0259";
        objectArray[11] = "PNms|\tPNz/p\u0006J\u0005z1p\u0013Mt/n'";
        objectArray[12] = "4`x7'o4`ok+`.+ou+u)Z= y2";
        objectArray[13] = "\u0017!a<lJ\u000b;c`v^\u001b8(qrV\u001d=r<wR\b?(\u01bf";
        objectArray[14] = " 1";
        objectArray[15] = "Fq.b\u0005yFq9>\tv\\:9 \tc[Kn\u007f_";
        objectArray[16] = "Xg2C[\u007fXg%\u001fWpB,%\u0001WeE]w_\u0000.";
        objectArray[17] = Void.TYPE;
        TriggerBot.g[17] = "java/lang/Void";
        objectArray[18] = "^\u0000\u0004}M\u000e^\u0000\u0013!A\u0001DK\u0013?A\u0014C:Ad\u0019^";
        objectArray[19] = "\ttRVz[\ttE\nvT\u0013?E\u0014vA\u0014N\u0014K.";
        objectArray[20] = "\u007fI\rS\u001bo\u007fI\u001a\u000f\u0017`e\u0002\u001a\u0011\u0017ubsKNO\"r@\u0018\u000e\u0005Y#\u0018I";
        objectArray[21] = "\u0012U4e,\u0001\u000eO696\u0015\u001eL}(1\u0006\u0018\t .*\u0000\u0014I4e\u0010\u0001\u0010E69\r\u0011\tS:%9";
        objectArray[22] = "\u0013uV*9I\u0013uAv5F\t>Ah5S\u000eO\u00131e";
        objectArray[23] = "\u0014g]x\u0000f\u001fhL7hf\u0011g_";
        objectArray[24] = Float.TYPE;
        TriggerBot.g[24] = "java/lang/Float";
        objectArray[25] = "\u0001\u001fl\u001b\u0007v\u001d\u0005nG\u001db\r\u0006%V\u0019j\u000b\u0003\u007f\u001b\u0014s\u0007CLY\u001aa\u000f\u0001x";
        objectArray[26] = "\u007fF\u0017\u001crZ\u007fF\u0000@~Ue\r\u0000^~@b|R\u0004*\u0004";
        objectArray[27] = "&\u0014C|M :\u000eA W4*\r\n1S<,\bP|^% HB7^!<\u0014A|R:-\u0013H7\u0011\u0018&\u0002Q>Z\u0016(\u0012A5P'0";
        objectArray[28] = "y=&F\u0019%r27\tu&|05FY";
        objectArray[29] = ":\u0003'(vm&\u0019%tly6\u001anekj0_5rmt&_\rgpp\u0000\u0005)jw";
        objectArray[30] = "5\u007f8 \u000fo>p)orw-w &";
        objectArray[31] = "\u0007+\\V)N\u001b1^\n3Z\u000b2\u0015\u001b7R\r7OV:K\u0001w]\u001d:O\u001d+^V6T\f,W\u001duv\u0007=N\u0014>";
        objectArray[32] = "\u0003RaKmY*k}Qo\u00050\u007fmR$\u00147lk\u0017y\u0012,jgWmY\u000b{zMc\u0019?%";
        objectArray[33] = "LO\u001e7T\u001cPU\u001ckN\b@VWzI\u001bF\u0013\n|R\u001dJS\u001e7d\u0006LQ\u001cxH:FI\rpH\u000e";
        objectArray[34] = "T*M`\u001a\u0007H0O<\u0000\u0013X3\u0004-\u0004\u001b^6^`\t\u0002RvX+\u0006\u0016^*\u0004\n\u001a\u0013L\u0015E*\r";
        objectArray[35] = " \u0006||\u0013g<\u001c~ \ts,\u001f51\r{*\u001ao|\u0000b&Zn&\b~<ZR&\u0004\u007f\u001a\u0000r>\u0012";
        objectArray[36] = "&yl\u0018\u000fd}aes\u0520X`nrCXgd,<";
        objectArray[37] = "c3R\u0006Dg?rV\u0005+373\r\rG\u0001cpRZ\u0011V`\"\u0007\u0001H;$v\n\u0012+";
        objectArray[38] = "\u0017\u0002>L8L\n\u0007:P\u0003j2\u007fLu_!\u0017\u0002>L8L\n\u0007:P";
        objectArray[39] = "y\b#^;E(Y+EY\u0012#\u000ewH\u000eE}Y/$b\u0005s\flT%\u0000 \u0018";
        objectArray[40] = "nJjVH0bH9R!c?L[CEq?08ACg#HnL\u0011hR";
        objectArray[41] = "iZPJ4\u0005._\u0003^K\u0010?_\u0001B'\"m\u0018[\u0018KH4\u0018\u001c@$\fj\u001b\u0004%";
        objectArray[42] = "\u001bVb=8l\u001f\u0014,\r-:\u001c_qaUm\f\u001c!rd2]@b\rh5\\Yyb,k_A\u001c";
        objectArray[43] = "/p..\fB+x.-<\u0011\u0010!|)W\u001c}e($D\u007f-}*>Y\u0010i#)&<";
        objectArray[44] = "]Gb\u0019rj\f\u0016j\u0002\u0010=\u0007A6\u000fGjY\u0012kc h]\u0016l\u0006to\u000b\u0011";
        objectArray[45] = "<\u000eAkCOn\u0012Ij&Xm\u001b\u0015gq\u00076O@\u000b\u0016N<\u0016\u0014rDR4\u0017";
        objectArray[46] = "WT`s]+\bZg{#4Km`pN8oEdlD30Cr~FlS\u0010bkRU\rN6iF:I\u00105q#";
        objectArray[47] = "\u000e)8\u0016'/\u00176xY\u0018*\u000b1eFq&2?eVu@Q0:V}/\u0015n9N\u0018";
        objectArray[48] = "N3&jXGA{,agOG%\"!\u001bXP\u0011.&\u001bTL%8Z\u0002\u000b\u0015 s>]\nV0C0\u0016UHr\u007f1\u000e[FJ";
        objectArray[49] = "\u0013rd#\u0006b\u0012~ &d\u0198\"ut!\u0016fArr,X\u0002";
        objectArray[50] = "\u001f%\u0014\u0014*GNt\u001c\u000fH\u0010E#@\u0002\u001fG\u001bs\u0019n!\u0010O%UT*F\u001c\u007f";
        objectArray[51] = "do>+\u0015U#jm?j@2jo#\u0006ra/7xjO9.2zWO1nbD\u0000T?t7x\u0001L1z\u000f";
        objectArray[52] = ")'\u000bsR(r?\u0002\u0018\u0249\u0014x=\u0001}Qw+-\u0014ih)uy\u0016}\u0007m+z\u000e\u0018";
        objectArray[53] = "7\ft<\u0002\u0011f]|'`Fm\n *7\u00113YyF\fDh\f'\u007fZZw\u0018";
        objectArray[54] = "\u007fk\u00071O\r{)I\u0001X_xt\u0005\u0001HCc{A=I[muy";
        objectArray[55] = "f9aR`\u0019uf\u007fU\u0002\u0007`<zGE\u0017\t7xD2Gi!{Nsyf9aR`\u0019uf\u007fU\u0002";
        objectArray[56] = "\u00154O\u0016\u0017I\u0011<O\u0015'\u0478*b\u0016@Z\u0011E&HCBt\u00179K\u0006B\u001bSgH\u001e'KA`\u001dK\u001aOI`\u001e{";
        objectArray[57] = "cp\r~\u007f\u00187>\u0019s\u0004Ko\"\u0016~S\u001c5tK\u0012i\u001aq#\t/=Te.";
        objectArray[58] = "T6KBQ5\u000f.B)\u015e\tQ8\u0014D[4U0\u0014G";
        objectArray[59] = "v7OG;oo(\u000f\b\u0004~},\u000b\u0017Cn\u0014u\u0010Aye{1NBa\u0000v7OG;oo(\u000f\b\u0004";
        objectArray[60] = "l\tq\u001bG\u00007\u0011xp\u0279<;\u001esN\u0004N6\u0002l\b";
        objectArray[61] = "=P8xxl:Pmw\u0005y^Yke\u007f-c[x-jU:Qum}h8B=x\u0005";
        objectArray[62] = "^+\u000bx\u001f\u0010^#K(!CU W)v\u0010\u0004u\u0003EKK\fp\rxKCL ";
        objectArray[63] = "G <A,g\u0000%oUSr\u0011%mI?@Ba1\u0011S|\u00033h\u00170/\u0013&|.";
        objectArray[64] = "WYYbl\u001e\u000b\u0018]a\u0003J\u0003Y\u0006ioxW\u001aY>8/\u0003\u001a\u0019bx\u0012WT\ro\u0003";
        objectArray[65] = ",F\u0000:T?xAV=j?q\u0001[g\u0006\r&L\u00018jjdM[e\u00138xEZ\u0000";
        objectArray[66] = "h4c\u0005\t\u00193,jn\u0144%4i~P]\u001e)lz\u001e";
        objectArray[67] = "i#\u00049\u0014e2;\rRGY=*\u001e+\u001eh<v\u001d7.7?<\u001db\u001f6c?\u0001R";
        objectArray[68] = "v\u0006\t-K7eY\u0017*)9}\u0000\u0006)w>}\u001a\u0002UF(wWQ5P+}\u0016o";
        objectArray[69] = "|\u0011\u0015\u0016Uj \u0002\u001dY94wh\\\u0003\t+~Q\rR\u00010";
        objectArray[70] = "\rysD\u000f\u0003Y~%C1\u0003P>(\u0019]1\u0007sqN1\u0007\u00063u\u0002\u000b\tP-1~\u000b\u000bW)+\u0013O_Z:H\u0014@\u0006_zt\u0015X\bQB";
        Object[] objectArray2 = objectArray;
        objectArray[71] = "\u0017n\u000e=\u0018&\u0010dO?~fp:\u001e,\u00042M8\rd\u0011J\u00142\u0000$\u0006w\u0016!H1~";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TriggerBot.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                TriggerBot.f[n] = clazz = Class.forName(g[n]);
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
        Field field = TriggerBot.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TriggerBot.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = TriggerBot.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = TriggerBot.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TriggerBot.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TriggerBot.o(clazz3, string2, clazz2)) != null) {
                    TriggerBot.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TriggerBot.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TriggerBot.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TriggerBot.D(543170241167781L, 0L);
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
        Method method = TriggerBot.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TriggerBot.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = TriggerBot.C(l, l2);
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
                clazz3 = TriggerBot.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TriggerBot.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TriggerBot.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        TriggerBot.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TriggerBot.D(543170241167781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TriggerBot.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TriggerBot.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TriggerBot.D(543170241167781L, 0L);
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
            if (c == '\u00c2' || c == 'M' || c == '\u00c4' || c == '\u00d0') {
                field = TriggerBot.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TriggerBot.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TriggerBot.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TriggerBot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TriggerBot.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TriggerBot.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

