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
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.Safewalk;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Parkour
extends ToggleableModule {
    private final BooleanSetting field586;
    private final BooleanSetting field117;
    private boolean invoke108;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public Parkour() {
        super("Parkour", RenderImpl3.field201("Jumps when on the edge of blocks"), ModuleCategory.MOVEMENT);
        long l = a ^ 0x7A3B2996EB2L;
        long unused0 = 0x68AF03780E0DE6B5L ^ l;
        long unused1 = 0x23C89CE2EBAD8E69L ^ l;
        Parkour module_EA7FD4 = this;
        long unused2 = 0x5BDF110B947DDA20L ^ l;
        long unused3 = 0x36821E2471B3170EL ^ l;
        this.field586 = new BooleanSetting("OnlySprinting", RenderImpl3.field201("<enc:255d68d5>"), (2 ^ 3) != 0);
        Parkour module_EA7FD42 = this;
        long unused4 = 0x5D5C753B7115F3EBL ^ l;
        long unused5 = 0x4C6D09B878F85AAL ^ l;
        this.field117 = new BooleanSetting("Slabs", RenderImpl3.field201("<enc:2cca15d8>"), 5 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.field586;
        settingArray[3 & 5] = this.field117;
        Parkour.d("\u00cc", (Object)this, (Object)settingArray, (long)7366507622822367214L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field321(EventInputTick var1_1) {

    }
    @Subscribe(priority=-50)
    public void string118(EventMove object) {
        double d;
        Object object2;
        Setting[] settingArray;
        Parkour module_EA7FD4;
        long l;
        block20: {
            block21: {
                block19: {
                    block18: {
                        l = a ^ 0x2E8F6B13D2B8L;
                        module_EA7FD4 = this;
                        module_EA7FD4.invoke108 = 3 & 4;
                        settingArray = ElytraFly.field22();
                        try {
                            try {
                                object2 = Parkour.d("\u00cc", (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (long)-2723699231699723839L, (long)l);
                                if (settingArray == null) break block18;
                                if (object2 != false) {
                                }
                                break block19;
                            }
                            catch (class_151 class_1512) {
                                throw Parkour.a(class_1512);
                            }
                            double d2 = ((EventMove)object).getY() - 0.0;
                            object2 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                        }
                        catch (class_151 class_1513) {
                            throw Parkour.a(class_1513);
                        }
                    }
                    try {
                        if (settingArray == null) break block20;
                        if (object2 <= 0) break block21;
                    }
                    catch (class_151 class_1514) {
                        throw Parkour.a(class_1514);
                    }
                }
                return;
            }
            object2 = (Boolean)module_EA7FD4.field117.getValue();
        }
        try {
            d = object2 != false ? -0.5 : -1.0;
        }
        catch (class_151 class_1515) {
            throw Parkour.a(class_1515);
        }
        double d3 = d;
        EventMove eventMove = object;
        double d4 = eventMove.getX();
        double d5 = eventMove.getZ();
        module_EA7FD4.invoke108 = Parkour.d("\u00cc", (Object)Safewalk.field116, (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (double)d4, (double)d3, (double)d5, (long)-2722560472145269677L, (long)l);
        if (!module_EA7FD4.invoke108) {
            double d6;
            double d7;
            double d8;
            Object object3;
            block24: {
                CallSite callSite;
                block25: {
                    CallSite callSite2;
                    block22: {
                        CallSite callSite3;
                        block23: {
                            object = Parkour.d("$", (Object)Parkour.d("\u00cc", (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (long)-2724146824087085008L, (long)l), (Object)new class_243(d4, 0.0, d5), (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (int)(3 >> 1), (long)-2722687625837659354L, (long)l);
                            callSite2 = Parkour.d("\u00cc", (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (long)-2723659471913000601L, (long)l);
                            try {
                                try {
                                    object3 = object;
                                    d8 = d4;
                                    if (settingArray == null) break block22;
                                    callSite3 = callSite2;
                                    if (!(d8 > 0.0)) break block23;
                                }
                                catch (class_151 class_1516) {
                                    throw Parkour.a(class_1516);
                                }
                                d8 = (double)callSite3;
                                break block22;
                            }
                            catch (class_151 class_1517) {
                                throw Parkour.a(class_1517);
                            }
                        }
                        d8 = (double)(-callSite3);
                    }
                    try {
                        try {
                            d7 = (double)Parkour.d("\u00cc", (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (long)-2723791849737147941L, (long)l);
                            d6 = d5;
                            if (settingArray == null) break block24;
                            callSite = callSite2;
                            if (!(d6 > 0.0)) break block25;
                        }
                        catch (class_151 class_1518) {
                            throw Parkour.a(class_1518);
                        }
                        d6 = (double)callSite;
                        break block24;
                    }
                    catch (class_151 class_1519) {
                        throw Parkour.a(class_1519);
                    }
                }
                d6 = (double)(-callSite);
            }
            class_243 class_2432 = ((class_243)object3).method_1031(d8, d7, d6);
            module_EA7FD4.invoke108 = Parkour.d("\u00cc", (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2724596969339325662L, (long)l), (Object)Parkour.d("\u00eb", (Object)Globals.mc, (long)-2723975284575561776L, (long)l), (Object)new class_238((class_243)object, class_2432).method_989(0.0, d3, 0.0), (long)-2723151717346971627L, (long)l);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x69D0;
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
                throw new RuntimeException("org/rusherhack/client/impl/Parkour", exception);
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
            Parkour.c[n2] = Parkour.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Parkour.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Parkour" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 53;
            case 1 -> 56;
            case 2 -> 0;
            case 3 -> 42;
            case 4 -> 31;
            case 5 -> 23;
            case 6 -> 37;
            case 7 -> 17;
            case 8 -> 43;
            case 9 -> 33;
            case 10 -> 21;
            case 11 -> 26;
            case 12 -> 45;
            case 13 -> 29;
            case 14 -> 62;
            case 15 -> 36;
            case 16 -> 1;
            case 17 -> 19;
            case 18 -> 9;
            case 19 -> 47;
            case 20 -> 55;
            case 21 -> 25;
            case 22 -> 50;
            case 23 -> 5;
            case 24 -> 41;
            case 25 -> 16;
            case 26 -> 12;
            case 27 -> 13;
            case 28 -> 59;
            case 29 -> 40;
            case 30 -> 38;
            case 31 -> 3;
            case 32 -> 60;
            case 33 -> 58;
            case 34 -> 6;
            case 35 -> 63;
            case 36 -> 24;
            case 37 -> 35;
            case 38 -> 30;
            case 39 -> 28;
            case 40 -> 39;
            case 41 -> 51;
            case 42 -> 20;
            case 43 -> 32;
            case 44 -> 8;
            case 45 -> 7;
            case 46 -> 18;
            case 47 -> 2;
            case 48 -> 48;
            case 49 -> 10;
            case 50 -> 4;
            case 51 -> 54;
            case 52 -> 57;
            case 53 -> 27;
            case 54 -> 22;
            case 55 -> 61;
            case 56 -> 49;
            case 57 -> 11;
            case 58 -> 34;
            case 59 -> 44;
            case 60 -> 46;
            case 61 -> 14;
            case 62 -> 15;
            default -> 52;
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
        Parkour.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "el6`>8el!<27\u007f'!\"2\"xVuze";
        objectArray[1] = Boolean.TYPE;
        Parkour.g[1] = "java/lang/Boolean";
        objectArray[2] = "PD'\u0018<fPD0D0iJ\u000f0Z0|M~`\u0007a";
        objectArray[3] = "DL\u0018m\u0015/XV\u001a1\u000f;HUQ \b(N\u0010\f&\u0013.BP\u0018m4?_J\u0016-\u0000";
        objectArray[4] = "\"$bWO5)+s\u0018.;\" wB";
        objectArray[5] = "\u000bp`:\u0000B\u0017jbf\u001aV\u0007i)w\u001e^\u0001ls:\u001bZ\u0014n)\u0133";
        objectArray[6] = "\u001d\u0010IgGc\u0001\nK;]w\u0011\t\u0000*Y\u007f\u0017\fZgTf\u001bL[=\\z\u0001LA+_s\u0011\u0016]gez\u0013\u001bK;|x\u0002\u0017Zmwc\u001b\u000eJ,G";
        objectArray[7] = "y[e8\u0016UeAgd\fAuB,u\u000bRs\u0007qs\u0010T\u007fGe8&OyEgw\nss]v\u007f\nG";
        objectArray[8] = "2LA\u000f%79CP@I47AR\u000fe";
        objectArray[9] = "_\u0012(N}%C\b*\u0012g1S\u000ba\u0003c9U\u000e;Nf=@\fa\u0110";
        objectArray[10] = "\u0002n\u0012sDH+W\u000eiF\u00141C\u001ej\r\u00056P\u0018/P\u0003-V\u0014oDH\nG\tuJ\b>\u0019";
        objectArray[11] = "C^A oaC^V|cnY\u0015Vbc{^d\u0004;3";
        objectArray[12] = "=17H1H!+5\u0014+\\1(~\u0005/T7-$H\"M;m\u0017\n,_3/#";
        objectArray[13] = "C\u0018\f6\u001a\\_\u0002\u000ej\u0000HO\u0001E{\u0004@I\u0004\u001f6\tYED\u000en\rGX\u0019E{\u0004@I\u0004\u001f6\u0001G\\\u001f\u001f6-_I\u0004\u001fQ\u0006YY\u001e?q\u000bB";
        objectArray[14] = "\u0000NBLbi\u001cT@\u0010x}\fW\u000b\u0001|u\nRQLql\u0006\u0012C\u0007qh\u001aN@L}s\u000bII\u0007>Q\u0000XP\u000eu_\u000eH@\u0005\u007fn\u0016";
        objectArray[15] = "\u0013a\u0014\u001eD%\u000f{\u0016B^1\u001fx]SZ9\u0019}\u0007\u001e_=\f\u007f]BS>\u0018v\u0001\u001e\u0517";
        objectArray[16] = "}\bhibjv\u0007y&\u001fre\u0000po";
        objectArray[17] = "\u0017\u000bbO^l\u000b\u0011`\u0013Dx\u001b\u0012+\u0002@p\u001d\u0017qOMi\u0011Wc\u0004Mm\r\u000b`OAv\u001c\fi\u0004\u0002T\u0017\u001dp\rI";
        objectArray[18] = "(\u0000b2<o\u00019~(>3\u001b-n+u\"\u001c>hn($\u00078d.<o )y42/\u0014w";
        objectArray[19] = Void.TYPE;
        Parkour.g[19] = "java/lang/Void";
        objectArray[20] = "!6\u000f$\u0006\u0012=,\rx\u001c\u0006-/Fi\u0018\u000e+*\u001c$\u0015\u0017'j\u001dcZ\u0010'*\fe\u0003I\u0019-\u0006n\u001b\u0010\r+\u0006~\u0011\t:\f\td\u0010\u000b+6*k\u0007\u0002";
        objectArray[21] = "_\u0010\u0005\t m_\u0010\u0012U,bE[\u0012K,wB*C\u0014u";
        objectArray[22] = Double.TYPE;
        Parkour.g[22] = "java/lang/Double";
        objectArray[23] = "<Ry1gh H{m}|0K0|yt6Nj1\u0403";
        objectArray[24] = "5x\u0017\u001aw\u000f5x\u0000F{\u0000/3\u0000X{\u0015(BQ\u0000)";
        objectArray[25] = "rUpeTPrUg9X_h\u001eg'XJoo5x\t\u0000";
        objectArray[26] = Integer.TYPE;
        Parkour.g[26] = "java/lang/Integer";
        objectArray[27] = Float.TYPE;
        Parkour.g[27] = "java/lang/Float";
        objectArray[28] = "\u001bvGi\"_\u0007lE58K\u0017o\u000e$<C\u0011jTi9G\u0004h\u000e\u008f";
        objectArray[29] = "r*w\u0012\u001e0r*`N\u0012?ha`P\u0012*o\u00102\u000eJn";
        objectArray[30] = "8#ZF`?$9X\u001az+4:\u0013\u000b~#2?IFs:>\u007fX\u001ew$#\"\u0013\u0018~+.4OFW<2?I%}<2";
        objectArray[31] = "VO8o]9VO/3Q6L\u0004/-Q#Kuzr\b";
        objectArray[32] = "ByUfl0\u0011)\u0002a\u0000\nl\u0016tCM\twHP7l/G7\u0003g;(";
        objectArray[33] = "-:)rBq{?d+{$u70#,s+`hOKuq$((D.(";
        objectArray[34] = "\u0018ck#mJ\u001aj*)U[O{\f11IO\u0007h*dJXn;9k\f\"";
        objectArray[35] = "_\u0000\" \u0017xU\u0019-0'\u01a46\u000f#<^&T\u001e.)\u001aH\\T`7I*MYus'";
        objectArray[36] = ",C\u0012\u000b9(#\u0018Ku \"`\u001c\u0010\u0019\u0012v#BGOE.f\u0000\u0010N&5g\u000e\u0005u";
        objectArray[37] = "S=1L8/\\fh2!%\u001fb3^\u0013r_2n\u0002D2\tr?\bu2\u0012?T";
        objectArray[38] = "\u00021 q'U\rjy\u000f>_Nn\"c\f\u000b\r0u6[SHr\"48HI|7\u000f";
        objectArray[39] = "<\rUFU:l\bK@2\u0492\u0000MX\rYc1MC@";
        objectArray[40] = "\u0015aM)\u0007<Y A(b1T:\u0005\u0012\u00189Y4G#\u0018\"\u0014_A,RhL0\rm^i)";
        objectArray[41] = "\u0004^\u0002P`$R[O\tYq\\S\u001b\u0001\u000e&\u0003\u000e@m=oL\u0004F\f+|Z_";
        objectArray[42] = "\n5\u0014;{\u001a\u0004:N~\t\u0005\b;Kae7\\\u007f\u0010?\t\u000e\u000b#Qkf\u001f\u0002?D\u0006g\u000e\u0001=Fiv\u0007\u001d(+hg\u0004\u001f*Dyn\u0018\nGDt6]\u0017=J{l\u0018e";
        objectArray[43] = "4K\u007fa\u001f\u0018kVa~&JnNcpOFW@c`K sCwv\u001c\u0011sX:\u001d";
        objectArray[44] = "HTv1]x@@|&>3NTg2B$Y`k5B(ET}IU)@\u0007:$D B_\u0006%Pw[Pe3\u0007)J;";
        objectArray[45] = "\u001a<S\u001e\u001ca\u001b9\u0001Sq\u0152x$\u0018_\u0001o\u001b%\u001d\rL";
        objectArray[46] = "29\u0017;\u0006:b<\t=a0\u000e<\u0001d\u000f<l}\f9\u0001Y1r\u0014n\u0004;p\u007fI`a";
        objectArray[47] = "\u001b8ZP&\u0007\u0014c\u0003.?\rWgXB\r_\u0010>\u000f\u001fZ\u000fY8\u0002\\ \u0001VbG.";
        objectArray[48] = "6\u0003m\u0011>3 \u00005\u0017A\u007f[\u000b:\u00078=9\u001a7\u0012|S1Py\f/1 ]lHA";
        objectArray[49] = "3\u0004\u0006:|\t<__De\u0003\u007f[\u0004(WS=\u0001_Dz\u0004sPYuz\u001f>;";
        objectArray[50] = "k\u001bO0\u001b%;\u001eQ6|\u0117W\u001c\u0016i\u0011&/\u001c\u0010t\u0000";
        objectArray[51] = "RvQR\u000eaG`\u000f\n6zRqPTZH\u000e=\u00013Xq[w]\\IxGb0]X{E`_LQgP\r^]ReRbOTNp?`KRW'Au]\f\u000f\u001f";
        objectArray[52] = "S\u0007\u0004xx\u0004N\u0011Kb\u0015\u01c6<\fH%(\rF\u0002G\u007fm\u007fS\u0011\u0005'g\u0005]\u001e_b\u0015\u001fX\u001cXfz\u0018F\u0006H\u001at\u0014E\u001dEzp\u0013N\u0019:ug@\u0001\u0011@{h\u001aDc";
        objectArray[53] = "f\u0013wa:x9\u000ei~\u0003>2\u0015rpD.[\u000bemhzj\u000b~ \u0003}9\ts$;\"$\u0017l\u001d";
        objectArray[54] = "\u0007\u001aceHA\u0006\u001f1(%\u025ce\u0003;p\u001fI\u0001\u00078zZ\"\u000b\u000e6oHM\u001a\u0007*z%L\u000b\u0004(xJ]\u0002\u0018=\u0015KL\u0001\u001a?zZE\u001d\u000fRoOR\u000eZcoT\u001fe";
        objectArray[55] = "Yy>\\S*\ra\u007f[/ Pl\u001ceA!Yj#\nP(E\u007fN";
        objectArray[56] = "HY\u0014\u0011%^\u0018\\\n\u0017B\u052et^MH/]\f^KU>";
        objectArray[57] = "\u0000i\nZ,tTqK]P~\t|*c>\u007f\u0000z\u0017\f/v\u001coz";
        objectArray[58] = "\u001f[|*\u0016\u0003PX)\u007fs\u00aa!Vv O]LG\u007f\"\u0017a";
        objectArray[59] = "}\u001fF.r\u0004/\u001dX|C^&a\u001bq>\u0006tZMts_";
        objectArray[60] = "pL\u001ezC/$T_}?%yY?CQ$p_\u0003,@-lJn";
        objectArray[61] = "RF\u000bu\u001aoDU\u001d.#k[J\u001a(OY\u0006\u000bJp#m_S@$Gi\\Y\u0005ONuWWB1[c\t\u000fz5I~]\fK5R36";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "g\u001a\t\u0005?\t2\u0006\u0015\u0000\u0000\u0003;\u0002+_x\u0011*~V\u00070W3\u0011\u001aF<VV";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Parkour.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Parkour.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Parkour.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Parkour.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Parkour.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Parkour.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Parkour.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Parkour.o(clazz3, string2, clazz2)) != null) {
                    Parkour.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Parkour.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Parkour.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Parkour.D(302633167700088L, 0L);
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
        Method method = Parkour.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Parkour.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Parkour.C(l, l2);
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
                clazz3 = Parkour.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Parkour.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Parkour.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Parkour.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Parkour.D(302633167700088L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Parkour.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Parkour.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Parkour.D(302633167700088L, 0L);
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
            if (c == '\u00eb' || c == '\u00de' || c == 'N' || c == '\u00c2') {
                field = Parkour.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Parkour.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Parkour.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Parkour" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Parkour.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Parkour.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

