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
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_2848;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AntiHunger
extends ToggleableModule {
    private boolean field365;
    private final BooleanSetting field167;
    private final BooleanSetting field422;
    private final BooleanSetting string25;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void B(EventPacket$Send var1_1) {

    }
    @Subscribe
    private void string14(EventPlayerUpdate eventPlayerUpdate) {
        int n;
        block40: {
            AntiHunger module_2DCCF9;
            AntiHunger module_2DCCF92;
            block41: {
                int n2;
                block42: {
                    int n3;
                    int n4;
                    block37: {
                        block38: {
                            class_239 class_2393;
                            block39: {
                                block35: {
                                    block36: {
                                        block33: {
                                            block34: {
                                                long l = a ^ 0x69086CC7D0DAL;
                                                n4 = RusherhackImpl33.field535();
                                                module_2DCCF92 = this;
                                                try {
                                                    n3 = (((Boolean)module_2DCCF92.field167.getValue()).booleanValue()) ? 1 : 0;
                                                    if (n4 == 0) break block33;
                                                    if (n3 != 0) break block34;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw AntiHunger.a(class_1512);
                                                }
                                                return;
                                            }
                                            n3 = (((Boolean)module_2DCCF92.string25.getValue()).booleanValue()) ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (n4 == 0) break block35;
                                                    if (n3 != 0) {
                                                    }
                                                    break block36;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw AntiHunger.a(class_1513);
                                                }
                                                n3 = Globals.mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833) ? 1 : 0;
                                                if (n4 == 0) break block35;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AntiHunger.a(class_1514);
                                            }
                                            if (n3 == 0) break block36;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AntiHunger.a(class_1515);
                                        }
                                        return;
                                    }
                                    n3 = (Globals.mc.field_1690.field_1886.method_1434()) ? 1 : 0;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n4 == 0) break block37;
                                                if (n3 != 0) {
                                                }
                                                break block38;
                                            }
                                            catch (class_151 class_1516) {
                                                throw AntiHunger.a(class_1516);
                                            }
                                            class_2393 = Globals.mc.field_1765;
                                            if (n4 == 0) break block39;
                                        }
                                        catch (class_151 class_1517) {
                                            throw AntiHunger.a(class_1517);
                                        }
                                        if (class_2393 != null) {
                                        }
                                        break block38;
                                    }
                                    catch (class_151 class_1518) {
                                        throw AntiHunger.a(class_1518);
                                    }
                                    class_2393 = Globals.mc.field_1765;
                                }
                                catch (class_151 class_1519) {
                                    throw AntiHunger.a(class_1519);
                                }
                            }
                            try {
                                n3 = class_2393.method_17783().equals((Object)class_239.class_240.field_1332) ? 1 : 0;
                                if (n4 == 0) break block37;
                                if (n3 == 0) break block38;
                            }
                            catch (class_151 class_15110) {
                                throw AntiHunger.a(class_15110);
                            }
                            return;
                        }
                        n3 = (eventPlayerUpdate.isOnGround()) ? 1 : 0;
                    }
                    n = n3;
                    try {
                        try {
                            try {
                                try {
                                    module_2DCCF9 = module_2DCCF92;
                                    if (n4 == 0) break block40;
                                    if (!module_2DCCF9.field365) break block41;
                                }
                                catch (class_151 class_15111) {
                                    throw AntiHunger.a(class_15111);
                                }
                                n2 = n;
                                if (n4 == 0) break block42;
                            }
                            catch (class_151 class_15112) {
                                throw AntiHunger.a(class_15112);
                            }
                            if (n2 != 0) {
                            }
                            break block41;
                        }
                        catch (class_151 class_15113) {
                            throw AntiHunger.a(class_15113);
                        }
                        float f = PlayerUtils.getFallDistance() - 3.0f;
                        n2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    catch (class_151 class_15114) {
                        throw AntiHunger.a(class_15114);
                    }
                }
                try {
                    if (n2 < 0) {
                        eventPlayerUpdate.setOnGround((3 ^ 3) != 0);
                    }
                }
                catch (class_151 class_15115) {
                    throw AntiHunger.a(class_15115);
                }
            }
            module_2DCCF9 = module_2DCCF92;
        }
        module_2DCCF9.field365 = n;
    }

    public AntiHunger() {
        super("AntiHunger", RenderImpl4.invoke117("Reduces hunger loss"), ModuleCategory.MISC);
        long l = a ^ 0x3EEA1C80F91BL;
        long unused0 = 0x51C7AB245878CCB7L ^ l;
        long unused1 = 0x381024DADDEE9EBL ^ l;
        AntiHunger module_2DCCF9 = this;
        long unused2 = 0x6A238EC66ECA293BL ^ l;
        this.string25 = new BooleanSetting("ElytraCheck", 3 >> 2);
        AntiHunger module_2DCCF92 = this;
        long unused3 = 0x3570B6D326D6222FL ^ l;
        module_2DCCF9.field167 = new BooleanSetting("AntiHunger", (4 ^ 5) != 0);
        AntiHunger module_2DCCF93 = this;
        long unused4 = 0x7F1B0A8BAC50ADFCL ^ l;
        this.field422 = new BooleanSetting("Sprint", 5 >> 2);
        this.field365 = (5 >> 3) != 0;
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.string25;
        settingArray[3 & 5] = this.field167;
        settingArray[2] = this.field422;
        this.registerSettings(settingArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6A2A;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiHunger", exception);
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
            AntiHunger.c[n2] = AntiHunger.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiHunger.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiHunger" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 4;
            case 2 -> 62;
            case 3 -> 20;
            case 4 -> 60;
            case 5 -> 53;
            case 6 -> 25;
            case 7 -> 31;
            case 8 -> 14;
            case 9 -> 42;
            case 10 -> 35;
            case 11 -> 43;
            case 12 -> 37;
            case 13 -> 56;
            case 14 -> 55;
            case 15 -> 6;
            case 16 -> 7;
            case 17 -> 1;
            case 18 -> 24;
            case 19 -> 63;
            case 20 -> 51;
            case 21 -> 15;
            case 22 -> 22;
            case 23 -> 26;
            case 24 -> 9;
            case 25 -> 12;
            case 26 -> 11;
            case 27 -> 19;
            case 28 -> 38;
            case 29 -> 54;
            case 30 -> 34;
            case 31 -> 18;
            case 32 -> 3;
            case 33 -> 45;
            case 34 -> 28;
            case 35 -> 2;
            case 36 -> 47;
            case 37 -> 46;
            case 38 -> 23;
            case 39 -> 41;
            case 40 -> 58;
            case 41 -> 52;
            case 42 -> 39;
            case 43 -> 17;
            case 44 -> 5;
            case 45 -> 27;
            case 46 -> 8;
            case 47 -> 0;
            case 48 -> 50;
            case 49 -> 36;
            case 50 -> 21;
            case 51 -> 33;
            case 52 -> 10;
            case 53 -> 44;
            case 54 -> 61;
            case 55 -> 29;
            case 56 -> 40;
            case 57 -> 16;
            case 58 -> 32;
            case 59 -> 49;
            case 60 -> 57;
            case 61 -> 59;
            case 62 -> 13;
            default -> 48;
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
        AntiHunger.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "+GoRNJ+Gx\u000eBE1\fx\u0010BP6},H\u0015";
        objectArray[1] = "]XHX{k]X_\u0004wdG\u0013_\u001awq@b\rE&6";
        objectArray[2] = "8zB\u0018!w8zUD-x\"1UZ-m%@\u0007\u0001u'";
        objectArray[3] = "k!?I\b?w;=\u0015\u0012+g8v\u0004\u0016#a=,I\u0013't?v\u031b";
        objectArray[4] = Integer.TYPE;
        AntiHunger.g[4] = "java/lang/Integer";
        objectArray[5] = "('(MW)('?\u0011[&2l?\u000f[35\u001dnP\u0003";
        objectArray[6] = "B;-\u00145HB;:H9GXp:V9R_\u0001k\ta\u0005O28I+~\u001eji";
        objectArray[7] = "x\u0011I\u0011M\u0013x\u0011^MA\u001cbZ^SA\te+\u000e\u000f\u0014";
        objectArray[8] = Boolean.TYPE;
        AntiHunger.g[8] = "java/lang/Boolean";
        objectArray[9] = "8QLBD\u00068Q[\u001eH\t\"\u001a[\u0000H\u001c%k\u000b]\u0019";
        objectArray[10] = "Qv04J\"Ml2hP6]oyyW%[*$\u007fL#Wj04k2Jp>t_";
        objectArray[11] = ")\u0016j#Hf\"\u0019{l)h)\u0012\u007f6";
        objectArray[12] = "\u0003os\u0014\u0011\f\u001fuqH\u000b\u0018\u000fv:Y\u000f\u0010\ts`\u0014\n\u0014\u001cq:\u0246";
        objectArray[13] = "n9aK\u001b\br#c\u0017\u0001\u001cb (\u0006\u0006\u000fdeu\u0000\u001d\th%aK+\u0012n'c\u0004\u0007.d?r\f\u0007\u001a";
        objectArray[14] = "?W\u0000\u0004f\u001f?W\u0017Xj\u0010%\u001c\u0017Fj\u0005\"mE\u0012;D";
        objectArray[15] = "\u0001R\u0003k_A\u0001R\u00147SN\u001b\u0019\u0014)S[\u001chFr\u000b\u001a";
        objectArray[16] = "\u00196,<a)\u0005,.`{=\u0015/eq\u007f5\u0013*?<r,\u001fj.dv2\u00027eb\u007f=\u000f!9<V*\u0013*?B\u007f=\u000f!9Gc8\u00170.";
        objectArray[17] = "`Ad;\f\u0003`Asg\u0000\fz\nsy\u0000\u0019}{#$T";
        objectArray[18] = "'v\u000e]~~,y\u001f\u0012\u0012}\"{\u001d]>";
        objectArray[19] = ";$\u000bL6S;$\u001c\u0010:\\!o\u001c\u000e:I&\u001eNWj";
        objectArray[20] = Void.TYPE;
        AntiHunger.g[20] = "java/lang/Void";
        objectArray[21] = "PF.6%tL\\,j?`\\_g{;hZZ=66qV\u001a<l>mL\u001a\u0019t6xZF\u001cl>mL";
        objectArray[22] = Float.TYPE;
        AntiHunger.g[22] = "java/lang/Float";
        objectArray[23] = "V?X6\f*J%Zj\u0016>Z&\u0011{\u00126\\#K6\u001f/Pcxt\u0011=X!L";
        objectArray[24] = "\u001do_wkB\u0001u]+qV\u0011v\u0016:u^\u0017sLwpZ\u0002q\u0016+|Y\u0016xJw\u0100";
        objectArray[25] = ";\u001cxJ~g0\u0013i\u0005\u0003\u007f#\u0014`L";
        objectArray[26] = ">8\u0015jQ#\"\"\u00176K72!\\'O?4$\u0006jB&8d\u0014!B\"$8\u0017jN95?\u001e!\r\u001b>.\u0007(F\u00150>\u0017#L$(";
        objectArray[27] = "hh2\u0007\u0000Gtr0[\u001aSdq{J\u001e[bt!\u0007\u0013Bn43L\u0013Frh0\u0007\u001f]co9L\\\u007fh~ E\u0017";
        objectArray[28] = "e85M\brL\u0001)W\n.V\u00159TA?Q\u0006?\u0011\u001c9J\u00003Q\brm\u0011.K\u00062YO";
        objectArray[29] = "\u000f\u0004nn\u0002k\u0013\u001el2\u0018\u007f\u0003\u001d'#\u001fl\u0005Xj/\u001ds\u0001\u0018mn\u0000l\u000f\u0015l3\u0003w\u000e\u0011'\u0003\u001fs\r\u0017g$ l\u000f\u0015l3\u0003w\u000e\u0011Z)\u001eu";
        objectArray[30] = "$oF@B5$oQ\u001cN:>$Q\u0002N/9U\u0000V\u001bd";
        objectArray[31] = "\u0015\u0018.\\\u0011b\u0015\u00189\u0000\u001dm\u000fS9\u001e\u001dx\b\"hJH3_\u001e6\u0013\u000fx$ObFE";
        objectArray[32] = "\u001c\u001dQ/cf\u0000\u0007Ssyr\u0010\u0004\u0018b}z\u0016\u0001B/pc\u001aASwt}\u0007\u001c\u0018otg\u0004\u0000Dj?V\u0005\nXuAr\u0010\u0004Su";
        objectArray[33] = "VK\\nalVKK2mcL\u0000K,mvKq\u001au53";
        objectArray[34] = "d#l1^Cx9nmDWh:%|CDn\u007fniIX\u007f\u007f\u007ff\\S%\u0014}zBBH0e|IZg0isI";
        objectArray[35] = "\u000bNj;\u001ah\u0014\n&!bv\u0005N:,\u000eDQ\bau_\u0013\fQ9%\tp\u0005Lc b";
        objectArray[36] = "T8M6Z@\u0005>\u0006WXAG&\u0010;j\u0011\u0004wFW\u0003\u0016U|I%[FE4w";
        objectArray[37] = "\u001f{4AQM\u0011s<Fk\u04c4pc1KS_\u0014<-\u0016Q!\u0010`1\u0010\u0015EO|l\u0012k";
        objectArray[38] = "\nt?[\u0015\u001dIk7T|\u0017Ub#H+@\u000b5{$\u0013\u0007\u000en HB\u0001E";
        objectArray[39] = "\u001d\u0002\u00103\u0006l[F\u0019|=|OCvdYnO?\u0017t^qS\u0002Fd\u0004i\"";
        objectArray[40] = "Ss\f\u0002d\u0001M T\b\u000b;sDz8j\u0012\u000f%^GtAW/";
        objectArray[41] = "Z\u001dy\u0004\u0004\u0004S\u0000#\u0001o\t_\u0013~\u00068^\u0004O*Wo\u0003]\u001dt\u0001\f\n@Gq";
        objectArray[42] = "2\u001ap\u0004iy)\u0015'\u0006U #7x%/&%\u0016rjk{6J \u00183+&\u0002\u001e";
        objectArray[43] = "fEia\u0014\u0006-\u001c}ns\u01a6\\\u0018-3\r\u001d?\\i'\u001fv";
        objectArray[44] = "s\u001b<pkZq\u000b\"p\rQ{\n\u0004rf]{\n\\}4\u000fg\u000fb&tOmv";
        objectArray[45] = "E-Q\u0004E9\r'\r^z4\u001dz\b\t-dE(PeC`AvS\u0006\u000bj\u001d,";
        objectArray[46] = "36/^&B(0qR\u0018A?/rZqM\u0006!rJu+frx\r&Y>\"hE\u0018";
        objectArray[47] = "o!28\u007f7.?|v\u0016>;>l z\fm{1x*[?<t-,!j=v+\u0016el,6yd=<<~G";
        objectArray[48] = "k\u0012R1\u001f9{\u0014J9g8g\u0007P'\u001b/p3\\ \u001b#l\u0007J\\\u0004{m\u0003A-\t<e\u001a11_sh\u0013^=\\/eh";
        objectArray[49] = "\u0014p\u000f2s\tH|\n}\u0016\u001e$}Q<v\u0019Zk\t&)wHvJ x\t^.P\u007f\u0016";
        objectArray[50] = "C9\u001b$c\u0016\u001a8\u0004\"Y\u0011H>4w?\u0001H&\u001bs5j\u001bx\u0011$g\u0018C(\u0001lY\u0007\u001ds\u001de6\u000b\u001e/\u0010\u001e";
        objectArray[51] = "\nz,R8#\u000bet\u000fU6\n\u007f[V1=+bnC<?\fn\u0015Q?\"\u0003m~\u0005?h\u0016\u0003";
        objectArray[52] = "r_\u00181BB1@\u0010>+H-I\u0004\"|\u001fs\u001a]N\u0010B#J] K\u001dwV";
        objectArray[53] = "\u001fBssr,DCyn\u0002{|\u001eui:)\u0018Ai48W\u001c\u001du2|3C\u0001(0\u0002";
        objectArray[54] = "\u0002?y\"\t_S92C\u000b^\u0011!$/9\rTxsCW\tP | \u001f\u0003\fzCz\r\r\u0012(/;\u0013C\\A";
        objectArray[55] = "\u0000Q/_:\u0019\\]*\u0010_\u03930\u0001vJe\u0006\fT(\u0016c";
        objectArray[56] = "v=\u001b\u001cM(=d\u000f\u0013*\u0495L`_NT3/$\u001bZFX";
        objectArray[57] = "w<5`?5,ca|\u0002>!$:in\fuge>9[ph06i*.;+0\u0002";
        objectArray[58] = "=\"\u007f.5tz|f\u007fR m?b&>\u00129\u007f9}R{:-8\u007f #j=pA";
        objectArray[59] = "\f\u0014vk\u001b!RGmmp>QIx?'i\u000b\u001f&SL`Z\u001cw\"\u00123A\u001a";
        objectArray[60] = "'@[JpY<F\u0005FNN%Z\u001fN\t^L\u0000XMt\u000e>X\b]<0'@[JpY<F\u0005FN";
        objectArray[61] = "F\u000ez\u00154\"\u001a\u0002\u007fZQ\u01f1v^#\u0000k=J\u000b}\\m";
        objectArray[62] = "\u001e:<9\u001e\u0004\fob<`\u0004\u0016ii,7ZG?6@\t\u0014\u000fn7:\\\u0015\rh";
        objectArray[63] = "#\u001f\u0003>+@}L\u00188@\\fR\u0000b;1 V\nd1\fqFP|@\u000f%AS82WuQ\u001b\u0006";
        objectArray[64] = ",FsKRupJv\u00047\u03a9\u001c\u0019pW\r5nA GE";
        objectArray[65] = "`v'#UR#i/,<X?`;0k\u000f`<g\\W\u000ea5?lFY<a";
        objectArray[66] = "atMw/[p#\u0010#O\u0005k!\u0016#\u0018R:|LOr\nw#\u0015~5Tnr";
        objectArray[67] = "\u0011\u0002~\u007fS\\\n\r)}o\u001f\u0016\u0014Ww \u001e\u001c\u0015v}oZA\u0006*/\u001d\u0002\u0011\u0016b\u0011\u0002\\J\nk~\u000e_\u0016\u0007\u0010";
        objectArray[68] = "N;\u0019#WDZa\u001a%6JJ\u000bG%NPHo\u0004:F_";
        objectArray[69] = "\u00131\\/61O=Y`S\u0115#a\u0005:i.\u001f4[fo";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "1bo\u0004O-8\u007f5\u0001$ 4lh\u0006swo0<S$*6bb\u0001G#+8g";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiHunger.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiHunger.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AntiHunger.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiHunger.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiHunger.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiHunger.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiHunger.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiHunger.o(clazz3, string2, clazz2)) != null) {
                    AntiHunger.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiHunger.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiHunger.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiHunger.D(785879261379999L, 0L);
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
        Method method = AntiHunger.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiHunger.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiHunger.C(l, l2);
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
                clazz3 = AntiHunger.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiHunger.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiHunger.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiHunger.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiHunger.D(785879261379999L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiHunger.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiHunger.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiHunger.D(785879261379999L, 0L);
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
            if (c == '\u00f9' || c == 'x' || c == '\u00cd' || c == 'R') {
                field = AntiHunger.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiHunger.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiHunger.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiHunger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiHunger.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiHunger.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

