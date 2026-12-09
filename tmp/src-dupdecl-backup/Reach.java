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
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2885;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundInteractPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$253;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Reach
extends ToggleableModule {
    public final EnumSetting<Rusherhack$253> invoke49;
    public final NumberSetting<Float> field508;
    public static Reach field135;
    public final NumberSetting<Float> method25;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public Reach() {
        super("Reach", "Extends your interaction distance", ModuleCategory.PLAYER);
        long l = a ^ 0x6545B2B4F62BL;
        long unused0 = 0x6E71DD92DF7DBC0DL ^ l;
        long unused1 = 0x4E4F583BA7B8E210L ^ l;
        Reach module_76467B = this;
        long unused2 = 0x323FF2E8C0CD9444L ^ l;
        this.invoke49 = new EnumSetting<Rusherhack$253>("Mode", Rusherhack$253.NORMAL);
        Reach module_76467B2 = this;
        long unused3 = 0x4540B82C8B7B3248L ^ l;
        module_76467B.method25 = new NumberSetting<Float>("EntityReach", Float.valueOf(6.0f), Float.valueOf(0.1f), Float.valueOf(6.0f)).setVisibility(() -> {
            long l = a ^ 0xFC8D9873AFCL;
            try {
                if (this.invoke49.getValue() == Rusherhack$253.NORMAL) {
                    return (5 >> 2) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Reach.a(class_1512);
            }
            return false;
        });
        Reach module_76467B3 = this;
        long unused4 = 0x299423F0CA4E0A65L ^ l;
        this.field508 = new NumberSetting<Float>("BlockReach", Float.valueOf(6.0f), Float.valueOf(0.1f), Float.valueOf(6.0f)).setVisibility(() -> {
            long l = a ^ 0x49727E644703L;
            try {
                if (this.invoke49.getValue() == Rusherhack$253.NORMAL) {
                    return (5 >> 2) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Reach.a(class_1512);
            }
            return false;
        });
        field135 = this;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.invoke49;
        settingArray[5 >> 2] = this.method25;
        settingArray[2] = this.field508;
        field135.registerSettings(settingArray);
    }

    @Subscribe(stage=Stage.ALL)
    private void field527(EventPacket$Send eventPacket$Send) {
        block33: {
            long l;
            block34: {
                Object object;
                double d;
                Object object2;
                block35: {
                    block36: {
                        Object object3;
                        block31: {
                            Object object4;
                            block32: {
                                Object object5;
                                int n;
                                block30: {
                                    boolean bl;
                                    block28: {
                                        block29: {
                                            block24: {
                                                block25: {
                                                    class_2338 class_23382;
                                                    class_2846 class_28462;
                                                    block26: {
                                                        block27: {
                                                            l = a ^ 0x59F1A1142121L;
                                                            n = AutoEat.string85();
                                                            Reach module_76467B = object2;
                                                            try {
                                                                if (module_76467B.invoke49.getValue() != Rusherhack$253.INFINITE) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw Reach.a(class_1512);
                                                            }
                                                            object2 = class_243.field_1353;
                                                            d = 69420.0;
                                                            object4 = eventPacket$Send.getPacket();
                                                            try {
                                                                bl = object4 instanceof class_2846;
                                                                if (n == 0) break block24;
                                                                if (!bl) break block25;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Reach.a(class_1513);
                                                            }
                                                            class_28462 = (class_2846)object4;
                                                            try {
                                                                try {
                                                                    class_23382 = class_28462.method_12362();
                                                                    if (n == 0) break block26;
                                                                    if (class_23382 != class_2338.field_10980) break block27;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Reach.a(class_1514);
                                                                }
                                                                return;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Reach.a(class_1515);
                                                            }
                                                        }
                                                        class_23382 = class_28462.method_12362();
                                                    }
                                                    object2 = GlobalsImpl11.method51(class_23382, (class_2350)((Object)((class_2338)((Object)class_28462.method_12360()))));
                                                    d = PlayerUtils.getBlockReach();
                                                    object = object2;
                                                    break block35;
                                                }
                                                object4 = eventPacket$Send.getPacket();
                                                bl = object4 instanceof class_2885;
                                            }
                                            try {
                                                if (n == 0) break block28;
                                                if (bl) {
                                                }
                                                break block29;
                                            }
                                            catch (class_151 class_1516) {
                                                throw Reach.a(class_1516);
                                            }
                                            object2 = ((class_2885)object4).method_12543().method_17784();
                                            d = PlayerUtils.getBlockReach();
                                            object = object2;
                                            break block35;
                                        }
                                        object5 = object4 = eventPacket$Send.getPacket();
                                        try {
                                            if (n == 0) break block30;
                                            bl = object5 instanceof class_2824;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Reach.a(class_1517);
                                        }
                                    }
                                    if (!bl) break block36;
                                    object5 = object4;
                                }
                                class_2824 class_28242 = (class_2824)object5;
                                object3 = object4 = Reach.d("\u00c7", (Object)Reach.d("\u00c4", (Object)Globals.mc, (long)-529037204221426452L, (long)l), (int)((IMixinServerboundInteractPacket)((Object)class_28242)).getEntityId(), (long)-525557703391116766L, (long)l);
                                try {
                                    if (n == 0) break block31;
                                    if (object3 != null) break block32;
                                }
                                catch (class_151 class_1518) {
                                    throw Reach.a(class_1518);
                                }
                                return;
                            }
                            object3 = object4;
                        }
                        object2 = Reach.d("\u00f4", (Object)object3, (3 ^ 3) != 0, (long)-528633890104390842L, (long)l);
                        d = PlayerUtils.getEntityReach();
                    }
                    object = object2;
                }
                try {
                    try {
                        if (object != class_243.field_1353) {
                            if ((double)GlobalsImpl12.string139((class_243)object2) > d) {
                            }
                        }
                        break block33;
                    }
                    catch (class_151 class_1519) {
                        throw Reach.a(class_1519);
                    }
                    if (eventPacket$Send.getStage() == Stage.POST) {
                    }
                    break block34;
                }
                catch (class_151 class_15110) {
                    throw Reach.a(class_15110);
                }
                object2 = Reach.d("\u00c7", (Object)Reach.d("\u00c4", (Object)Globals.mc, (long)-527319922402907706L, (long)l), (long)-528849135600652903L, (long)l);
            }
            Reach.d("\u00c7", (Object)Reach.d("\u00c4", (Object)Reach.d("\u00c4", (Object)Globals.mc, (long)-527319922402907706L, (long)l), (long)-525320459360914036L, (long)l), (Object)new class_2828.class_2829(((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350, (boolean)Reach.d("\u00c7", (Object)Reach.d("\u00c4", (Object)Globals.mc, (long)-527319922402907706L, (long)l), (long)-527046159520566981L, (long)l), (boolean)Reach.d("\u00c4", (Object)Reach.d("\u00c4", (Object)Globals.mc, (long)-527319922402907706L, (long)l), (long)-527453395694907759L, (long)l)), (long)-528321137880719395L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x531F;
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
                throw new RuntimeException("org/rusherhack/client/impl/Reach", exception);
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
            Reach.c[n2] = Reach.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Reach.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Reach" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 56;
            case 1 -> 63;
            case 2 -> 5;
            case 3 -> 53;
            case 4 -> 30;
            case 5 -> 61;
            case 6 -> 29;
            case 7 -> 2;
            case 8 -> 49;
            case 9 -> 52;
            case 10 -> 37;
            case 11 -> 57;
            case 12 -> 39;
            case 13 -> 62;
            case 14 -> 41;
            case 15 -> 50;
            case 16 -> 25;
            case 17 -> 7;
            case 18 -> 22;
            case 19 -> 47;
            case 20 -> 31;
            case 21 -> 38;
            case 22 -> 33;
            case 23 -> 3;
            case 24 -> 35;
            case 25 -> 40;
            case 26 -> 13;
            case 27 -> 48;
            case 28 -> 27;
            case 29 -> 55;
            case 30 -> 6;
            case 31 -> 19;
            case 32 -> 1;
            case 33 -> 42;
            case 34 -> 0;
            case 35 -> 8;
            case 36 -> 12;
            case 37 -> 36;
            case 38 -> 10;
            case 39 -> 11;
            case 40 -> 54;
            case 41 -> 20;
            case 42 -> 46;
            case 43 -> 45;
            case 44 -> 16;
            case 45 -> 28;
            case 46 -> 18;
            case 47 -> 24;
            case 48 -> 51;
            case 49 -> 59;
            case 50 -> 21;
            case 51 -> 15;
            case 52 -> 34;
            case 53 -> 23;
            case 54 -> 58;
            case 55 -> 32;
            case 56 -> 44;
            case 57 -> 60;
            case 58 -> 9;
            case 59 -> 14;
            case 60 -> 26;
            case 61 -> 17;
            case 62 -> 43;
            default -> 4;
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
        Reach.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "&Wr\u0010.l:MpL4x*N;]0p,Ka\u00105t9I;\u029a";
        objectArray[1] = "M-8\u0004LFQ7:XVRA4qIQAGq,OJGK18\u0004{]W2\fOJGK18";
        objectArray[2] = "A$<2\u0017P]>>n\rDM=u\u007f\tLK8/2\fH^:u\u019f";
        objectArray[3] = "\u0004C<?\u0002\u0011\u000fL-pj\u0011\u0001C>";
        objectArray[4] = Float.TYPE;
        Reach.g[4] = "java/lang/Float";
        objectArray[5] = "18q\u001eT\"-\"sBN6=!8SI%;deUR#7$q\u001eh\"3(sBu2*>\u007f^A";
        objectArray[6] = "\u0012v:*!=\u000el8v;)\u001eosg?!\u0018j)*28\u0014*;a2<\bv8*>'\u0019q1a}\u0005\u0012`(h6";
        objectArray[7] = "H1\u0002'\u0005(a\b\u001e=\u0007t{\u001c\u000e>Le|\u000f\b{\u0011cg\t\u0004;\u0005(@\u0018\u0019!\u000bhtF";
        objectArray[8] = Void.TYPE;
        Reach.g[8] = "java/lang/Void";
        objectArray[9] = "1\u0016\u000f4\u001b\u0000/\u001e\u0015{S\u00005\u0014\r<Z\u001bu5\u0016:Y\u0010:\u0019* E\u00057\u001e\u001c'";
        objectArray[10] = "dL=Aq\u0016xV?\u001dk\u0002hUt\fl\u0011n\u00109\u0000n\u000ejP>As\u0011d]?\u001cp\neYt,l\u000ef_4\u000bS\u0011d]?\u001cp\neY\t\u0006m\b";
        objectArray[11] = "\u0012O\u0011\u0019\f\t\u0019@\u0000Vq\u0011\nG\t\u001f";
        objectArray[12] = "P\u0006ba\u0012\fL\u001c`=\b\u0018\\\u001f+,\f\u0010Z\u001aqa\u0001\tVZc*\u0001\rJ\u0006`a\r\u0016[\u0001i*N4P\u0010p#\u0005:^\u0000`(\u000f\u000bF";
        objectArray[13] = "\u0019p0=Py\u0005j2aJm\u0015iypM~\u0013,\"gK`\u0005,\u0003zOi\u0004";
        objectArray[14] = "k.~Z6qw4|\u0006,eg77\u0017+varj\u00110pm2~Z\u0017ap(p\u001a#";
        objectArray[15] = "\tt2[{b\u0002{#\u0014\u001al\tp'N";
        objectArray[16] = "\u0006\u001fixt\f\u0006\u001f~$x\u0003\u001cT~:x\u0016\u001b%,c(";
        objectArray[17] = "@dY;?'@dNg3(Z/Ny3=]^\u001a!d";
        objectArray[18] = Boolean.TYPE;
        Reach.g[18] = "java/lang/Boolean";
        objectArray[19] = "\u0014\u001e/&u-\u0014\u001e8zy\"\u000eU8dy7\t$h9(";
        objectArray[20] = "V\u0012cL,`J\ba\u00106tZ\u000b*\u00012|\\\u000epL\u001c";
        objectArray[21] = "Z\u001e\"c\u0015\u000eZ\u001e5?\u0019\u0001@U5!\u0019\u0014G$dyK";
        objectArray[22] = "\u0000cy\u001eVa\u001cy{BLu\fz0SH}\n\u007fj\u001eEd\u0006?{FAz\u001bb0^A`\u0018~l[\nQ\u0019tpDtu\fz{D";
        objectArray[23] = "m%3mt\u001am%$1x\u0015wn$/x\u0000p\u001fuv E";
        objectArray[24] = "'t<6\u001f;'t+j\u00134=?+t\u0013!:N~+J";
        objectArray[25] = "4A-\u001eM\u00184A:BA\u0017.\n:\\A\u0002){j\t\u0016D";
        objectArray[26] = Double.TYPE;
        Reach.g[26] = "java/lang/Double";
        objectArray[27] = "\u0015\u0006Hj'V\t\u001cJ6=B\u0019\u001f\u0001'9J\u001f\u001a[j\u0413";
        objectArray[28] = "\bb$\u0012\u0011\u001b\bb3N\u001d\u0014\u0012)3P\u001d\u0001\u0015Xa\u000eEE";
        objectArray[29] = "NN\u0001\".rRT\u0003~4fBWHo0nDR\u0012\"5jQPH\u0214";
        objectArray[30] = Integer.TYPE;
        Reach.g[30] = "java/lang/Integer";
        objectArray[31] = "w~iS$\u000fw~~\u000f(\u0000m5~\u0011(\u0015jD+N}";
        objectArray[32] = "aw1osYaw&3\u007fV{<&-\u007fC|Mwr-\b";
        objectArray[33] = "t\u0002)'Ist\u0002>{E|nI>eEii8o:\u0011*";
        objectArray[34] = "uw\u0002,heim\u0000prqynKaub\u007f+\u0000t\u007f~n+\u0011{ju4@\u0013gtd";
        objectArray[35] = ">6H\u0017\u001f$\",JK\u000502/\u0001Z\u0002#4jJO\b?%j\\M\f64j|M\f64";
        objectArray[36] = "f\u001d\u0002l\u0015zf\u001d\u00150\u0019u|V\u0015.\u0019`{'DzL%";
        objectArray[37] = "5D\rt;&)^\u000f(!29]D9%:?X\u001et(#3\u0018\u000b9*6)E\u0005(:}*W\t1,'t\u007f'31:4e\u000f(?6(T\u0005/'7\u0013X\u001e?;29B:;*8?B";
        objectArray[38] = "wzd\u0004\b\u000bk`fX\u0012\u001f{c-I\u0016\u0017}fw\u0004\u001b\u000eq&v^\u0013\u0012k&SF\u001b\u0007}zV^\u0013\u0012k";
        objectArray[39] = "~\u0012F[a\nb\bD\u0007{\u001er\u000b\u000f\u0016\u007f\u0016t\u000eU[r\u000fxNf\u0019|\u001dp\fR";
        objectArray[40] = "V_J(DHV_]tHGL\u0014]jHRKe\f>\u0011\u0014";
        objectArray[41] = "k\u00020O3pnL3M^y`\u001dk]\t*0O112/z\u0013uT.)e\u0000";
        objectArray[42] = ")RZpG?!\u0016\bx(auS=zLsu/\nk\u0013~sI\u0003cGs\u0018";
        objectArray[43] = "i{9BTQ>r'\roAdx-\u00108\u0016:/u|\u0005]:k$\u001b\u0000\u00139i";
        objectArray[44] = "5ue\b\u001889q%t\u04f3Iim?\u0015\u0001%hl`\u001d";
        objectArray[45] = "F1G_>=Hj\u0001X^\u0549+`\u0019\u001a3\u007f\u0015q\u0003CdC\u0011r\u001dEb&IqES^";
        objectArray[46] = "@T:\u0011R\u001a\u0012X=J#JCO\u001a\u0019HFCOB\u001eRICV:\u0001[HS3";
        objectArray[47] = "i\u0005VR\u0016\u0010lKUP{\u0012n\u000b\tK\u0017 9KY\u0016KwoO\u0012O\u0001\u0012sI\r\\{";
        objectArray[48] = "\u0003\u0010Y\u0016`UT\u0019GY[E\u000e\u0013MD\f\u0012QN\u0016(4V\u000e\u0002G\u0015`\u0014U\u0018";
        objectArray[49] = ")\u007fUO<D/gUBE\u001a${SI)(p8\f\u001ey\u007f$b\bCyA5xQ\u0014E";
        objectArray[50] = "E\u0015DUv[\u0007KX\u0017\u0018S\u0014E]\u0011dD\u0003qQ\u0016dH\u001fEGj%\u0010\u0019OA\nrK\u0004\u0012<T\"P\u0015ZZS%\u0013A*";
        objectArray[51] = "\u0011{Yhcq\u001d\u007f\u0019\u0014w\u0000\u001cg\u0005vtf\u0019?\u0000i\u001ej\u0015b\u0001~xoMg\u001e\u0014";
        objectArray[52] = "0\u001dZ$3L!\u0007\u0003s\u000f\u001c<\u0015\u0005%XKfEXIn\u0010<CQ86\rm\u0012";
        objectArray[53] = "\u0019\\\u0003N\u0016i\u001c\u0012\u0000L{k\u001eR\\W\u0017YL\u0015\u0005\u0000J\u000e\u001eK\u0007]G0\u000fQ^\n{";
        objectArray[54] = "qt(N95t19\u001f]\u02fa\u0010m>\u000f>ama#\u0012 X|7(\u0017'=`17\u0004]5u4>Hc$omit";
        objectArray[55] = "Bgp\u0003O-S})Ts}No/\u0002$*\u0014?sn\u0012qN9{\u001fJl\u001fh";
        objectArray[56] = "\u0011qD\tA\u0012Vh_\u0003,T/3\u001c\u001dCCKe\u001e\u0015Ex\u001f=X\b\u0017\u001cI?P\u000e,";
        objectArray[57] = "f\u0014-se-n\u0010+.\u001b\u038a\u0005\u0019y3f#`E8p`@";
        objectArray[58] = "p\u0015bw5R|\u0011\"\u000b\u0132#p\u0015bw5R|\u0011\"";
        objectArray[59] = "%(\u0013mRL+ \u0015mh+Q\u0007{N2s%(\u0013mRL+ \u0015m";
        objectArray[60] = "\u0000Mx46$\fI8H\u0271U^\u0002/-tn\tJ+-";
        objectArray[61] = "c7\u0016N\u001f\"k.\u0018J >j,INL\f:j\u0016\u0019\u001f[i!EDE#v(DT e=)EYFb:j\u0011)";
        objectArray[62] = "\u000bBy^e>_\u000e,S\n\u0015uhWfNS\u000bBy^e>_\u000e,S";
        objectArray[63] = "bp\u000ef12'wW1Z=1/Cl\u001d-XqA`>\u007f=)B8(Cbp\u000ef12'wW1Z";
        objectArray[64] = "{\u0004wCW|~Af\u00123\u04a6\u001a\u001akI\u0002.%\u0000i\u0010C\u0011|Gt\u0019O|!\u0010w\u00013|\u007fDaE\rme\u001d6y";
        objectArray[65] = "cl+Oe@\u007f/*E\u0007]i-H^n]iQtD8Ia,)Ge\u000b\u0004";
        objectArray[66] = "\u0004GG\u0007\u00133P\u0005\u001c\u001d}k\u0006FF\u001c\u0011Y[\u0006\u0018J}jRB[\u0018\u00186\u0013\u0001]{\u001fc\u0010Y\u001f\u0006\u0013~\rG&";
        objectArray[67] = "\u000f;\u001fJ\fX\u001e!F\u001d0\b\u00033@Kg_Yc\u001e'Q\u0004\u0003e\u0014V\t\u0019R4";
        objectArray[68] = "V$0[5:I.bM\r`C;=UaR\u0017}f\f7\u0005K m\u00032:Q\"4B\r";
        objectArray[69] = "\u0019\u0000lNVP\u0003\u00025\u000fi\u0001\u001d\n8\u0013>VDVlGi\n\u001bWm@V\u0010\u0019\u000e,";
        objectArray[70] = "|!\u000b\tkQp%Ku\u0205  9Q\u0014rL!8\u000e\u001c";
        objectArray[71] = "v#\"-sKsm!/\u001eB}<y?I\u0017-m!SzK#6\"*rR-2";
        objectArray[72] = "wte\u0002\u000b{g2kTh(c4\u0017\\\u0014&r9\u001bVh#70'Y\r\u007fvs!:";
        objectArray[73] = "00-\n\fSd|x\u0007c\u007fO\u000e\u0007=\"bD@\u007f\u000b\bOf-+G]B";
        objectArray[74] = "{/cnZyyktzddo*Gg\u0003`a\f`j\u000fk\u00027ob_;sor3\u000e\u000b";
        objectArray[75] = "Z9X/uXX}O;KEN<{$7K_1l/\"AC@W *\u0011\u00131\u000f={@#";
        objectArray[76] = "_~O\u0004ek^\u007f\u0010\f\u0001|\teq\u0004zf\u000exK\u0004}vd'T\u00039b\u0014hO\u001a9\u0007_~O\u0004ek^\u007f\u0010\f\u0001";
        objectArray[77] = "\u0012\u0013#(ir\tY (\u0010.\u0003(&+`uSVq\"~:";
        objectArray[78] = "y!\u001fQJ\u0001$\"B\u0013/$Y\u001c|*H\u001a!<EW\u0015\u0019|~";
        objectArray[79] = "'L]!d@6V\u0004vX\u0010+D\u0002 \u000fGq\u0014]L5\u001bqDZr$\u0001(\u0013";
        objectArray[80] = "(C.3T\u001ex\u0010p>oW\u0019\u0018v*\u0000@}Nt\"\u0006{)\u00162?T\u001f\u007f\u0014:9o";
        objectArray[81] = "`'\u0005Pm\u0018ke\u0003[]\u0006w!Y\\14#g\u0004\u0007fcz%_Z$X|=_W]";
        Object[] objectArray2 = objectArray;
        objectArray[82] = ">\r=?\u000e'!\u0007o)6}+\u001201ZO\u007fTkh\u000e\u0018 V(6Ju}\u0001+.6";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Reach.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Reach.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Reach.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Reach.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Reach.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Reach.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Reach.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Reach.o(clazz3, string2, clazz2)) != null) {
                    Reach.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Reach.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Reach.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Reach.D(1086435005741742L, 0L);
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
        Method method = Reach.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Reach.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Reach.C(l, l2);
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
                clazz3 = Reach.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Reach.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Reach.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Reach.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Reach.D(1086435005741742L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Reach.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Reach.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Reach.D(1086435005741742L, 0L);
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
            if (c == '\u00c4' || c == 's' || c == 'n' || c == '\u00d5') {
                field = Reach.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Reach.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Reach.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Reach" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Reach.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Reach.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

