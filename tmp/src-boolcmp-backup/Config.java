/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.AbstractCommand$3;
import org.rusherhack.client.impl.FeatureCommand$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Config
extends Module {
    private final NumberSetting<Integer> field413;
    public static final File decode3;
    private final AtomicBoolean field65;
    private final Timer field601;
    private final BooleanSetting string39;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    @Subscribe
    private void field202(EventRusherHack$Unload object) {
        Config module_A8B988 = object2;
        Object object2 = object;
        object = module_A8B988;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe(stage=Stage.PRE)
    private void field278(EventUpdate object) {
        block14: {
            CallSite callSite;
            long l;
            block16: {
                CallSite callSite2;
                block15: {
                    CallSite callSite3;
                    block13: {
                        l = a ^ 0x26636609EAEL;
                        callSite3 = Config.c("\u00d5", (long)-4247443789905214731L, (long)l);
                        Config module_A8B988 = object2;
                        Object object2 = object;
                        object = module_A8B988;
                        try {
                            try {
                                callSite2 = Config.c("H", (Object)((Boolean)((Object)Config.c("H", (Object)Config.c("\u00f3", (Object)object, (long)-4248795684827534296L, (long)l), (long)-4247511290844289351L, (long)l))), (long)-4246948979517233651L, (long)l);
                                if (callSite3 == null) break block13;
                                if (callSite2 == false) break block14;
                            }
                            catch (class_151 class_1512) {
                                throw (Throwable)Config.c("\u00d5", (Object)class_1512, (long)-4248263214623347313L, (long)l);
                            }
                            callSite2 = Config.c("H", (Object)Config.c("\u00f3", (Object)object, (long)-4249109742213340971L, (long)l), (double)((double)Config.c("H", (Object)Config.c("\u00e1", (long)-4248188576798028676L, (long)l), (long)((long)Config.c("H", (Object)((Integer)((Object)Config.c("H", (Object)Config.c("\u00f3", (Object)object, (long)-4248930903649907772L, (long)l), (long)-4247511290844289351L, (long)l))), (long)-4247148047498282284L, (long)l)), (long)-4247011958389480880L, (long)l)), (long)-4247262132075911294L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw (Throwable)Config.c("\u00d5", (Object)class_1513, (long)-4248263214623347313L, (long)l);
                        }
                    }
                    try {
                        try {
                            try {
                                if (callSite3 == null) break block15;
                                if (callSite2 == false) break block14;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)Config.c("\u00d5", (Object)class_1514, (long)-4248263214623347313L, (long)l);
                            }
                            callSite = Config.c("\u00f3", (Object)object, (long)-4248129277100231269L, (long)l);
                            if (callSite3 == null) break block16;
                        }
                        catch (class_151 class_1515) {
                            throw (Throwable)Config.c("\u00d5", (Object)class_1515, (long)-4248263214623347313L, (long)l);
                        }
                        callSite2 = Config.c("H", (Object)callSite, (long)-4247564677950965885L, (long)l);
                    }
                    catch (class_151 class_1516) {
                        throw (Throwable)Config.c("\u00d5", (Object)class_1516, (long)-4248263214623347313L, (long)l);
                    }
                }
                try {
                    if (callSite2 == false) {
                        Object object3 = object;
                        Config.c("H", (Object)Config.c("\u00f3", (Object)object3, (long)-4248129277100231269L, (long)l), (3 & 5) != 0, (long)-4247951344996028878L, (long)l);
                        Config.c("H", (Object)Config.c("H", (Object)Config.c("\u00e1", (long)-4248088681994171328L, (long)l), (long)-4247058644013239003L, (long)l), (4 ^ 5) != 0, (long)-4245669051215456169L, (long)l);
                        Config.c("H", (Object)Config.c("\u00f3", (Object)object3, (long)-4249109742213340971L, (long)l), (long)-4248966051422452343L, (long)l);
                        callSite = Config.c("\u00f3", (Object)object3, (long)-4248129277100231269L, (long)l);
                    }
                    break block14;
                }
                catch (class_151 class_1517) {
                    throw (Throwable)Config.c("\u00d5", (Object)class_1517, (long)-4248263214623347313L, (long)l);
                }
            }
            Config.c("H", (Object)callSite, (3 & 4) != 0, (long)-4247951344996028878L, (long)l);
        }
    }

    @Override
    public AbstractCommand createCommand() {
        Config module_A8B988;
        long l = a ^ 0x3879B7B19DAL;
        Config module_A8B9882 = module_A8B988 = iFeature;
        FeatureCommand$2 c_63D051 = new FeatureCommand$2(module_A8B9882, module_A8B9882);
        IFeature iFeature = new AbstractCommand$3(module_A8B988, (String)((Object)Config.c("\u00d5", (Object)Config.b("t", (int)26305, (long)(0xAE96B4D1046CCF8L ^ l)), (long)4791354791243286162L, (long)l)), (String)((Object)Config.c("\u00d5", (Object)Config.b("t", (int)11792, (long)(0x3E02E05AF0F9842CL ^ l)), (long)4790367663286586604L, (long)l)));
        FeatureCommand$2 c_63D0512 = c_63D051;
        c_63D0512.registerSubCommand(iFeature);
        return c_63D0512;
    }

    public Config() {
        super("Config", RenderImpl7.field245((String)((Object)Config.b("t", (int)18276, (long)(0xE20E185A84649F8L ^ l)))), (ModuleCategory)((Object)ModuleCategory.CLIENT));
        long l = a ^ 0x34F2E1DE3D7CL;
        Config module_A8B988 = this;
        Config.b("t", (int)14817, (long)(0x1F749D52AC0B3778L ^ l));
        Config module_A8B9882 = this;
        module_A8B988.string39 = new BooleanSetting((String)((Object)Config.c("\u00d5", (Object)Config.b("t", (int)10061, (long)(0xE314E57FD1C29D6L ^ l)), (long)7412073376695593034L, (long)l)), (Boolean)((Object)Config.c("\u00d5", (boolean)((3 >> 1)) != 0, (long)7410936519233385425L, (long)l)));
        Config module_A8B9883 = this;
        module_A8B9882.field413 = Config.c("H", new NumberSetting<CallSite>((String)((Object)Config.c("\u00d5", (Object)"Yqdzbiqs", (long)7410805924921156148L, (long)l)), (String)((Object)Config.c("\u00d5", (Object)Config.b("t", (int)20781, (long)(0x6C15D27A0A4F5FB0L ^ l)), (long)7412073376695593034L, (long)l)), Config.c("\u00d5", (int)5, (long)7412566939531519466L, (long)l), Config.c("\u00d5", (int)(5 >> 2), (long)7412566939531519466L, (long)l), Config.c("\u00d5", (int)((int)f), (long)7412566939531519466L, (long)l)), (long)7411620523695952470L, (long)l);
        Config module_A8B9884 = this;
        module_A8B988.field601 = new Timer();
        Config module_A8B9885 = this;
        module_A8B988.field65 = new AtomicBoolean((3 ^ 3) != 0);
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = Config.c("\u00f3", (Object)this, (long)7411505852340381718L, (long)l);
        Config.c("\u00f3", (Object)module_A8B988, (long)7411526687656693754L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = Config.c("\u00f3", (Object)this, (long)7411526687656693754L, (long)l);
        this.registerSettings(settingArray2);
        Config.c("H", (Object)Config.c("H", (Object)Config.c("H", (Object)Config.c("\u00e1", (long)7411226572048297874L, (long)l), (long)7412181985510561527L, (long)l), (long)7412705381676532246L, (long)l), (Object)this, (long)7411767924082628289L, (long)l);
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x684A;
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
                throw new RuntimeException("org/rusherhack/client/impl/Config", exception);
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
            Config.c[n2] = Config.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Config.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Config" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 39;
            case 2 -> 52;
            case 3 -> 6;
            case 4 -> 43;
            case 5 -> 20;
            case 6 -> 44;
            case 7 -> 50;
            case 8 -> 29;
            case 9 -> 49;
            case 10 -> 22;
            case 11 -> 41;
            case 12 -> 30;
            case 13 -> 38;
            case 14 -> 33;
            case 15 -> 55;
            case 16 -> 19;
            case 17 -> 36;
            case 18 -> 58;
            case 19 -> 63;
            case 20 -> 10;
            case 21 -> 1;
            case 22 -> 62;
            case 23 -> 3;
            case 24 -> 9;
            case 25 -> 11;
            case 26 -> 5;
            case 27 -> 31;
            case 28 -> 35;
            case 29 -> 0;
            case 30 -> 15;
            case 31 -> 45;
            case 32 -> 25;
            case 33 -> 28;
            case 34 -> 23;
            case 35 -> 53;
            case 36 -> 12;
            case 37 -> 2;
            case 38 -> 8;
            case 39 -> 32;
            case 40 -> 51;
            case 41 -> 61;
            case 42 -> 17;
            case 43 -> 7;
            case 44 -> 26;
            case 45 -> 13;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 16;
            case 49 -> 40;
            case 50 -> 14;
            case 51 -> 4;
            case 52 -> 59;
            case 53 -> 60;
            case 54 -> 48;
            case 55 -> 47;
            case 56 -> 18;
            case 57 -> 24;
            case 58 -> 56;
            case 59 -> 21;
            case 60 -> 34;
            case 61 -> 54;
            case 62 -> 37;
            default -> 57;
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
        Config.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "<q\u001a:7) k\u0018f-=0hSw)56m\t:,1#oSf 27f\u000f:\u0228";
        objectArray[1] = "hWw\u000f^\u0003cXf@#\u001bp_o\t";
        objectArray[2] = "?E\u001aU[\r#_\u0018\tA\u00193\\S\u0018E\u00115Y\tUH\b9\u0019/\u000eZ\u00105E5\u001aJ\u0013\u0011g4";
        objectArray[3] = "L>_Au\u007fO0\u0007F2}CqyA/y";
        objectArray[4] = "dk9TqLa$\t\\3@";
        objectArray[5] = "+/)+\u0006%5'3dK?/-*8Z5/:q+\\?,'<di$.#6)j?.\":+F";
        objectArray[6] = Boolean.TYPE;
        Config.i[6] = "java/lang/Boolean";
        objectArray[7] = Void.TYPE;
        Config.i[7] = "java/lang/Void";
        objectArray[8] = "~G\u0001\u0007H\u001fb]\u0003[R\u000br^HJU\u0018t\u001b\u0015LN\u001ex[\u0001\u0007i\u000feA\u000fG]";
        objectArray[9] = "DXHX7\u000eOWY\u0017V\u0000D\\]M";
        objectArray[10] = "YC0A(XEY2\u001d2LUZy\f6DS_#A3@F]y\u0236";
        objectArray[11] = "EC\u001a1\u0003_lz\u0006+\u0001\u0003vn\u0016(J\u0012q}\u0010m\u0017\u0014j{\u001c-\u0003_Mj\u00017\r\u001fy4";
        objectArray[12] = "\u0013\u007f\u0014}\rr\u000fe\u0016!\u0017f\u001ff]0\u0010u\u0019#\u0006'\u0016k\u000f#':\u0012b\u000e";
        objectArray[13] = Double.TYPE;
        Config.i[13] = "java/lang/Double";
        objectArray[14] = "V\u007f\u0003=4{Je\u0001a.oZfJp*g\\c\u0010=\u0419";
        objectArray[15] = "\u0007a$SR#\u001b{&\u000fH7\u000bxm\u001eL?\r}7SI;\u0018\u007fm\u0086";
        objectArray[16] = "$1\u0006\u000f\u000e\u007f/>\u0017@i}:5\u0017\u000bR";
        objectArray[17] = Integer.TYPE;
        Config.i[17] = "java/lang/Integer";
        objectArray[18] = ",\u0018Jm9H'\u0017[\"UK)\u0015Ymy";
        objectArray[19] = "[ %@%^E(?\u000fhD_\"&SyN_5}ubFT\u0014=H\u007f";
        objectArray[20] = Long.TYPE;
        Config.i[20] = "java/lang/Long";
        objectArray[21] = "\u0016 9B@\"\n:;\u001eZ6\u001a9p\u000f^>\u001c<*B[:\t>p\u048d";
        objectArray[22] = "\u0018\u0013\u0003\u0007[+\u0018\u0013\u0014[W$\u0002X\u0014EW1\u0005)F\u001c\u0007";
        objectArray[23] = "=d ']\u001b!~\"{G\u000f1}ij@\u001c784l[\u001a;x 'a\u001b?t\"{|\u000b&b.gH";
        objectArray[24] = "ybcZ&}exa\u0006<iu{*\u0017;zs>w\u0011 |\u007f~cZ\u0016gy|a\u0015:[sdp\u001d:o";
        objectArray[25] = ".2~WR52(|\u000bH!\"+7\u001aO2$nz\u0016M- .}Wa\"24k\u0018C4\u0002/t\u0014A.%";
        objectArray[26] = "L`j6J_PzhjPK@y#{WXF<nwUGB|i6]R@w}lQEMa#\\QYSsy{Po[qhhLCL|";
        objectArray[27] = "iph\u000biAujjWsUei!Fw]cl{\u000brYvn!\u0279";
        objectArray[28] = "i<h\u0010D*u&jL^>e%!]Y-c`fPB:t(n]S,(\u0007][P:t+a]S>d\"j";
        objectArray[29] = "4&R63U(<Pj)A8?\u001b{-I>:A6 P2zS} T.&P6,O?!Y}om40@t$c: P\u007f.R\"";
        objectArray[30] = "h\u0004'\u0019#eA=;\u0003!9[)+\u0000j(\\:-E7.G<!\u0005#e`-<\u001f-%Ts";
        objectArray[31] = "\u001c\u0015vry\u0010\u0000\u000ft.c\u0004\u0010\f??g\f\u0016\terj\u0015\u001aIw9j\u0011\u0006\u0015trf\n\u0017\u0012}9%(\u001c\u0003d0n";
        objectArray[32] = "\\f#h0iu_?r25oK/qy$hX)4$\"s^%t0iTO8n>)`\u0011";
        objectArray[33] = "\u000f'\u0016lYb]2E;!zY?{a]pU$K3Bk]CF7SfPy\u000b#N{4";
        objectArray[34] = "o\fc`K2>W 39c=ZE!SQ<Jb=_e*6{'Xn=P.-_aQ\u000bt.^nkF`3C\n";
        objectArray[35] = "FM>yzPC[0)\nNEE2*M^,K2>hLJ\u001d#.x0FM>yzPC[0)\n";
        objectArray[36] = "?-\u0001&\u0013t'<\u00030v02#\u0019\"\n'%\u0017\u00053=-:)\u0011?\u001aJ?-\u0001&\u0013t'<\u00030vw5>\u001f=L:!#\u0002Y";
        objectArray[37] = "Muvbdr\u001bd-&\u0002\u0229$lg\u007fdkKs\u007fa}\t";
        objectArray[38] = "\u000fV2\u000bh8^\rqX\u001ao\\\u0010\u0011^~}\\lq\\dr]W$^ho1";
        objectArray[39] = "~`\u0011bF3,uB5>?(x|oB!$cL=]:,\u0004";
        objectArray[40] = "a\u0014q\u000e\u0006\rkM{^?J<dt\u0001R6aQt\tO_=Zx\u000f?";
        objectArray[41] = "Iu\n\u0001fGG`\u0011VX\u02b9v~\u001aX<V\u0010+\u0010_3:";
        objectArray[42] = "qPGl\r\u0003\u007f\u0000D\"`C\u0010\u0000\u001b,\u0005\u0012+\u0006An[o)\b\u001ay\u001dT/RX'`";
        objectArray[43] = "X\\\u001f*P\u000fU\u000e\u001fy+\u0014\u0001K\u000e.GlYP\r)\u0016]\bS\rx+P\u0014A\u0014$\u001b\u0002\u000bZ\u001cC";
        objectArray[44] = "/YEf9d<\u001b\njB\u02a7F\t\u0002h;e=_\u00133\u007f\u0003";
        objectArray[45] = ">ZKt9z;LE$I{2Jd#-g96P70x(P\u0006& hT";
        objectArray[46] = ",X(cul,\u0001 a\u00196'\u0002.~p:\u001e\f.nt\\|\u0019;r~l.\u0006 z\u0019";
        objectArray[47] = "=ty.wk-gm:\u001al6Re4~q*\u0017ik~q.ky0vmQz?4{o-jd<g\u0010";
        objectArray[48] = "7qt\u0006}h7lpG\u001e}>d,Lbj)P Kbf5d67{|2o!Q.v5`M\ntu4owG`h)\u000b";
        objectArray[49] = "k%Qd-~x6BjJ\u0573\u0006eBm#;eh\u0010mp";
        objectArray[50] = "T&L;k\u0011G5_5\f\u03c899\u000e?`\u001fW7_%}";
        objectArray[51] = "\u0003>l=\u001c\u0010\u000ellng\t^)k(gNY a0]\u0003M=|T";
        objectArray[52] = "]D=\u001ek\fS\u0015'\u0003[\tV\u0010?\n\u001e\u0003Ty5O<\u000e\u0002\u0017;\u001e&\u00132";
        objectArray[53] = "[ \rVJIH3\u001eX-\u01d56?\u0000LV\u0005P/\bG\u001c";
        objectArray[54] = "}}e 4rbe{9V\u0414\u001ce`v(sv?jw8\u001d {p'1-rdk/V";
        objectArray[55] = " j>Zm\u000f1~mO\t|\u0007@\u001aqU7 j>Zm\u000f1~mO";
        objectArray[56] = "\t\f\u0014j01\u0005\u000e\u0002\u0017\u022eT_COrvoY\u0019\r,\u000bmWB\u001aj0k\r\u0000D\u0017";
        objectArray[57] = "TFvL~/\u001cBcW\u0015.\u0000UGSs/\fFT]i!m\u00132P~xV\u0019kZ.A";
        objectArray[58] = "`WR\u0001FG`\u000eZ\u0003*\te\u000eM\u001cm\u0019\fVL\u0000K\u0010<\u0004S\u001bCw`WR\u0001FG`\u000eZ\u0003*";
        objectArray[59] = "\u0015\f.gAr\u001fU$7x3BI-h\u0006$/\u000b{<\u001d4\u0014\r!~CI\u0015\f.gAr\u001fU$7x";
        objectArray[60] = "Y\u0016\\\u0001\u00044I\u0005H\u0015i\nt3|#$\u00145\u0019B\u0002\u0017\"N\tQ\u0016\u0003";
        objectArray[61] = ",~~\t'4?mm\u0007@cA`{\f?p\"k\u007f\u0006'\n/tg\u0015:i$pm\r@";
        objectArray[62] = "\u0010\u001f\u0007\b\nD\u0003]H\u0004q\u03ebyO\u0001R\u0014X\u001e\\C\u001d\u0018";
        objectArray[63] = "\u0018t \"]F\u000bg3,:\u0173u?;,\u000b\u0000\u0016m.\u007f\\";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "3\u007ffe`Ten=!\u0006\u03c9Z;qmgHjinvo/gm\u007f{b\u0015*ybf\u0006";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Config.i(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Config.g[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = Config.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Config.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Config.i(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Config.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Config.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Config.e(clazz3, string2, clazz2)) != null) {
                    Config.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Config.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Config.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Config.j(645719327041948L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Config.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Config.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Config.i(l, l2);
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
                clazz3 = Config.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Config.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Config.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Config.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Config.j(645719327041948L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Config.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Config.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Config.j(645719327041948L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00dc' || c == '\u00e1' || c == '\u00e7') {
                field = Config.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Config.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Config.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Config" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Config.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Config.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

