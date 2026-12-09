/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2813;
import net.minecraft.class_2815;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class XCarry
extends ToggleableModule {
    private final BooleanSetting method12;
    public final BooleanSetting field427;
    private final BooleanSetting c;
    public static XCarry string156;
    private static final long a;
    private static final String[] b;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string50(EventPacket$Send var1_1) {

    }
    public XCarry() {
        super("XCarry", "Hold items in your crafting table slots", ModuleCategory.PLAYER);
        long l = a ^ 0x2BDC74ED42F7L;
        XCarry module_E56D34 = this;
        long unused0 = 0x188B3DFCB87D421DL ^ l;
        long unused1 = 0x409DFF6FC5B29DF5L ^ l;
        XCarry module_E56D342 = this;
        long unused2 = 0x62B95B1D0B7B228AL ^ l;
        this.c = new BooleanSetting("Cancel", (3 ^ 3) != 0);
        XCarry module_E56D343 = this;
        long unused3 = 0x6E0BF1049128C732L ^ l;
        module_E56D342.method12 = new BooleanSetting("ShiftClick", 3 >> 2);
        XCarry module_E56D344 = this;
        long unused4 = 0x7CEA986C98AB139AL ^ l;
        module_E56D34.field427 = new BooleanSetting("ArmorSlots", 3 >> 2);
        string156 = module_E56D34;
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.c;
        settingArray[4 ^ 5] = this.method12;
        settingArray[2] = this.field427;
        module_E56D34.registerSettings(settingArray);
    }

    private boolean string22(int n) {
        int n2;
        block11: {
            block12: {
                boolean bl;
                block9: {
                    long l = a ^ 0xE12303A2680L;
                    int n3 = AutoEat.string85();
                    XCarry module_E56D34 = class_17992;
                    class_1799 class_17992 = Globals.mc.field_1724.field_7498.method_7611(n).method_7677();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl = class_17992.method_7960();
                                        if (n3 == 0) break block9;
                                        if (bl) break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw XCarry.a(class_1512);
                                    }
                                    n2 = n;
                                    if (n3 != 0) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw XCarry.a(class_1513);
                                }
                                if (InventoryUtils.getEquipmentSlot(n2) != Globals.mc.field_1724.method_32326(class_17992)) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw XCarry.a(class_1514);
                            }
                        }
                        bl = true;
                    }
                    catch (class_151 class_1515) {
                        throw XCarry.a(class_1515);
                    }
                }
                return bl;
            }
            n2 = 0;
        }
        return n2 != 0;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x293F;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/XCarry", exception);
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
            XCarry.e[n2] = XCarry.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = XCarry.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/XCarry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x11CD;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/XCarry", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            XCarry.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = XCarry.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/XCarry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (XCarry.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 13;
            case 2 -> 52;
            case 3 -> 14;
            case 4 -> 57;
            case 5 -> 15;
            case 6 -> 51;
            case 7 -> 20;
            case 8 -> 33;
            case 9 -> 31;
            case 10 -> 4;
            case 11 -> 46;
            case 12 -> 0;
            case 13 -> 25;
            case 14 -> 63;
            case 15 -> 27;
            case 16 -> 54;
            case 17 -> 12;
            case 18 -> 17;
            case 19 -> 28;
            case 20 -> 44;
            case 21 -> 3;
            case 22 -> 43;
            case 23 -> 47;
            case 24 -> 10;
            case 25 -> 55;
            case 26 -> 49;
            case 27 -> 2;
            case 28 -> 11;
            case 29 -> 24;
            case 30 -> 21;
            case 31 -> 1;
            case 32 -> 40;
            case 33 -> 59;
            case 34 -> 32;
            case 35 -> 39;
            case 36 -> 41;
            case 37 -> 19;
            case 38 -> 60;
            case 39 -> 61;
            case 40 -> 7;
            case 41 -> 5;
            case 42 -> 48;
            case 43 -> 56;
            case 44 -> 50;
            case 45 -> 18;
            case 46 -> 53;
            case 47 -> 6;
            case 48 -> 35;
            case 49 -> 34;
            case 50 -> 9;
            case 51 -> 38;
            case 52 -> 37;
            case 53 -> 58;
            case 54 -> 36;
            case 55 -> 22;
            case 56 -> 16;
            case 57 -> 42;
            case 58 -> 23;
            case 59 -> 8;
            case 60 -> 29;
            case 61 -> 26;
            case 62 -> 62;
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
        XCarry.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u000etqZ\u00191\u0012ns\u0006\u0003%\u0002m8\u0017\u0007-\u0004hbZ\u0002)\u0011j8\u0550";
        objectArray[1] = "ZyDns\u0012FcF2i\u0006V`\r#n\u0015P%P%u\u0013\\eDnC\bZgF!o4P\u007fW)o\u0000";
        objectArray[2] = "/\u001d08r\u0005$\u0012!w\u001e\u0006*\u0010#82";
        objectArray[3] = Boolean.TYPE;
        XCarry.l[3] = "java/lang/Boolean";
        objectArray[4] = "\u001aS\u0017\u0018Bi\u0006I\u0015DX}\u0016J^U_n\u0010\u000f\u0013Y]q\u0014O\u0014\u0018ss\u0018L\u0011XTI\u0001H\u001cE";
        objectArray[5] = "Z!\u0013\u001aUXQ.\u0002U(@B)\u000b\u001c";
        objectArray[6] = "\u00135\t\u0013/\u0018\u000f/\u000bO5\f\u001f,@^1\u0004\u0019)\u001a\u0013<\u001d\u0015i\bX<\u0019\t5\u000b\u00130\u0002\u00182\u0002Xs \u0013#\u001bQ8";
        objectArray[7] = "V\u0003\u0018~rv\u007f:\u0004dp*e.\u0014g;;b=\u0012\"f=y;\u001ebrv^*\u0003x|6jt";
        objectArray[8] = Void.TYPE;
        XCarry.l[8] = "java/lang/Void";
        objectArray[9] = "'>AD%\u0014;$C\u0018?\u0000+'\b\t;\b-\"RD6\u0011!b@\u000f6\u0015=>CD:\u000e,9J\u000fy,'(S\u00062\")8C\r8\u00131";
        objectArray[10] = "RxI8\fSNbKd\u0016G^a\u0000u\u0012OXdZ8\u001fVT$[b\u0017JN$gx\bCS~Ad\u0007sIcBe";
        objectArray[11] = Integer.TYPE;
        XCarry.l[11] = "java/lang/Integer";
        objectArray[12] = "l0\ryy p*\u000f%c4`)D4g<f,\u001eyj%jl\u001f#b9pl##n8V6\u0003;x";
        objectArray[13] = "bFpx\u0017\u0016bFg$\u001b\u0019x\rg:\u001b\f\u007f|5aCF";
        objectArray[14] = "65\"\u001c\u000fK655@\u0003D,~5^\u0003Q+\u000fe\u0003R";
        objectArray[15] = "H}!GJNH}6\u001bFAR66\u0005FTUGb]\u0011";
        objectArray[16] = "J*`L6gV0b\u0010,sF3)\u0001+`@vt\u00070fL6`L\u0017wQ,n\f#";
        objectArray[17] = "(Z\u000bD\u0013q#U\u001a\u000br\u007f(^\u001eQ";
        objectArray[18] = "&>-_\u0016Z&>:\u0003\u001aU<u:\u001d\u001a@;\u0004kIJ\u0006";
        objectArray[19] = "\u0007\u00026|\u0010+\u0007\u0002! \u001c$\u001dI!>\u001c1\u001a8seOq";
        objectArray[20] = "[u\u000b\u001b y[u\u001cG,vA>\u001cY,cFON\u0002~%";
        objectArray[21] = "]3-\u0018;\u0018]3:D7\u0017Gx:Z7\u0002@\tk\u000egB";
        objectArray[22] = Byte.TYPE;
        XCarry.l[22] = "java/lang/Byte";
        objectArray[23] = "K\u001c>$m%W\u0006<xw1G\u0005wis9A\u0000-$~ M@<|z>P\u001dwdz$S\u0001+a1\u0015R\u000b7~O1G\u0005<~";
        objectArray[24] = "s\u000b\u0002&][s\u000b\u0015zQTi@\u0015dQAn1D=\t\u0004";
        objectArray[25] = "\u0004_B\f\u001cS\u0018E@P\u0006G\bF\u000bA\u0002O\u000eCQ\f\u0007K\u001bA\u000b\u023a";
        objectArray[26] = "\rtE\u001e]%\rtRBQ*\u0017?R\\Q?\u0010N\u0000\u0007\u0001\u007f";
        objectArray[27] = "\u001b;Y\fp#\u0007![Pj7\u0017\"\u0010An?\u0011'J\fk;\u0004%\u0010\u00f1";
        objectArray[28] = "LQ";
        objectArray[29] = "\u001b\u0019{\u0000-b\u0007\u0003y\\7v\u0017\u00002M0e\u0011EyX:y\u0000EhW/rZ.jK1c7\nrM:{\u0018\n~B:";
        objectArray[30] = "q~n\u000fooq~ySc`k5yMculD+\u00143";
        objectArray[31] = Short.TYPE;
        XCarry.l[31] = "java/lang/Short";
        objectArray[32] = "z\u0001\tX\fgf\u001b\u000b\u0004\u0016sv\u0018@\u0015\u0012{p\u001d\u001aX\u001fb|])\u001a\u0011pt\u001f\u001d";
        objectArray[33] = "tKjm2\u0010jCp\"z\u0010pIhes\u000b0znix\f}Khi";
        objectArray[34] = "m1I\u001de/m1^Ai wz^_i5p\u000b\f\u00008r";
        objectArray[35] = "*\bZPmgzIXP\nurH@\u0002pIruL\u0015QqrH*TmjsNA\u0007ixr4\u0015\fuso_F\bgr\u0015";
        objectArray[36] = "ou\u000b\u001f#\u0003?4\t\u001fD\n/ \u0003\u007f \u0016,2{\u001b#\u000e63\u0010H'\u001c7IDC;\u0017*\"\u0017G)\u0016PwDMu\fj/\tJ9q";
        objectArray[37] = "\u001d4f;\t\rJ'<;h\u0016V\u0001& \u000f\r-ye\u007f\u0016GD#.(\u0004w\u0017s= \u0002GU77;h";
        objectArray[38] = "F.qR\u0007RN 6Z`ZNs,Q7\r\u0010$t=\tH\u0012lyXP\u0004Rf";
        objectArray[39] = "lzqUvBcmo\u0017\u001dBkjNCyPk\u0016{\u0017r\u0014{i(MsG\u0006";
        objectArray[40] = "V\u0019[\u001a:mR\u0017Bg\u0117]\u0000[C\u0007#a\u0006\\\u0006\u001b";
        objectArray[41] = "C[w\u007f&l\u0013\u001au\u007fA\u007f\u001a\u0019[#\u0001y\u0000\rn>\u001az\u001b\u001b\u0007{&a\u001a\u001dl(\"s\u001bg8#>x\u0006\fk',y|";
        objectArray[42] = "D$:yPXU!o{;\u0002Ed1$W0\u0013&h}\u000bg\u0017\u007f.%A\fD{<$;";
        objectArray[43] = "Z<1T\u000b{\n9r]{%[)*]\u0017\u0017\tks\u0003{\u007fQ*,@\u0010,U8-:\u0017>H$:\u0005\u0006q\\4J";
        objectArray[44] = "-s\u001dIg]*q[L\rO'f\\q6\u0014|>$Hq\u0015qj\u001aE`I*\u0003";
        objectArray[45] = "\t\u001e@opM\u0018GS&\u000fE\u000b[t~dI\u000b[,xsZ\u0003UH+o[\u0004'";
        objectArray[46] = "$+S\u0001=-,uX\u000e@\u0100E,]\u001b&>.\u007fY\t'D";
        objectArray[47] = "[\f|#\u001e\u0012_\u0018<kx\u000f@\u0005-t\u0011\f:V+m\u001e\u0012Q\u0005/\u007f\u001fh";
        objectArray[48] = "-{f5&\u0014}ll6\u0016\u020eLay5r\u0014,iz?r";
        objectArray[49] = " {[_g\rv#\u0019\u000b\u0019\u001c}%\u0000Xp\u0010D+\u0000Htv y\u0005PsFb=\u000fK\u0019";
        objectArray[50] = "cz/S\u0001k>-s\t{j2y(B\u0007}%M$E\u0007q9y29F)0r;X\u0007`:rI\u0007Dynks_\t~\"\u0016";
        objectArray[51] = "\u0014\u001e\"\u0014>\fD_ \u0014Y\u0015OC9L\u0002\u001aL^R\u0010>\u0001MX9C:\u0013L\"h\u00148\u001bA\u0012*P2\u0000+\u001cmFh\u0003\u0011D A$~";
        objectArray[52] = "8wT)a3<yMTq\u0003n5L4x?h2\t(";
        objectArray[53] = "\u0014 /R<I\u0005o;BL\u0013\u0015\"1D !G`n\u001cLGAd/\u0013%\u001d\n3=#";
        objectArray[54] = "\u0018\")RKo\u0005l)N%d\u0016o\u0010ACt\u0016w?EI\u001fA(:MO/\u0003l0V%!DzjU\u001fy\t}&(";
        objectArray[55] = "Au%NN\u000fE{<3\\?J3<\tZC\u0015w&Z5[\u0014r}\\I\u0004Ph.3";
        objectArray[56] = "\u001c\u0018\u0011y'G\u0014F\u001avZ\u03e4}\u001f\u001fc<T\u0016L\u001bq=.";
        objectArray[57] = "3\b\u001d\u0016,Un\u001fJA\u001d5I,!1Gm3\b\u001d\u0016,Un\u001fJA";
        objectArray[58] = "fj)C@(bd0>\u055c\u0018fj)C@(bd0";
        objectArray[59] = "=~\u000b)m\u000b9p\u0012T\u0418;k<\u00134t\u0007m;V(";
        objectArray[60] = "r-vjP'u/0o:5x87R\u0001n#gO:]!y'$iY3x]";
        objectArray[61] = "v\u0018#_F4 @a\u000b81%EaX\u007f!L\u001b'T]%|Yc^FOv\u0018#_F4 @a\u000b8";
        objectArray[62] = "\u0013|\u000fQY*J0O[h!\u001bmVO?pF1\u0002#\u0004&\u0001nB\u0018T#Bg";
        objectArray[63] = "*j=\u0017f s&}\u001dW .j`\u0002;\u0012x,;_iEr/:\u001bg,(dm\tW\"\u007fs>U))9hke";
        objectArray[64] = "}\u001d\u0010?J[/Z\by%\u000fF\u001c\u000e+[\u0019|HZx^#}B\u0001?\u001f\u0019)\u0016R:%";
        objectArray[65] = ")\u001ay(O9-\u0014`U\u0101\ty\u0001d3Nb*\u0005v243}\u0007~?\u0004q9\reU";
        objectArray[66] = "u(\u0010\u0006\nQr*V\u0003`C\u007f=Q>[\u0018$d)\r\u0002Yw\"L\t[I)X";
        objectArray[67] = "@t;aND\u001a?ls~H\u001c1ax\u0012zN|?'~\u0017J,duNU\u000e&\u007f\u001f";
        objectArray[68] = "\u0016)\u0017VMF\u0011+QS'T\u001c<Vn\u001c\u000fGg.XB\u000fJ?T\\VO\u0002Y";
        objectArray[69] = "+#\rBY\f 8\b\u0000#\u0003%_]\t\u001a\t)9U\u0007]\u0001";
        objectArray[70] = "J2aF#T\u001ascFDI\u0018r\\\u00049G\rk|\u001b8}\u0011im}{A\nhk\u0016(E\u0018i\u0011\u001axCK>o\u0011>X\u001e\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[71] = "Y \u001cp\u0018;\ta\u001ep\u007f'\u0007z\u0000\n\u0003$\u0003\u001c\nq\u0016x\u0014|\u0014{\u0010)f&W*\u001a#Vd\u0013 \u0001I\\'\r.\u0015y\u001ec\u00075\u007fv\u0001c\n1\u0014%\u0005q\u000bK";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = XCarry.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                XCarry.k[n] = clazz = Class.forName(XCarry.l[n]);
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
        Field field = XCarry.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = XCarry.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = XCarry.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = XCarry.l[n];
            int n2 = string.indexOf(8);
            Class clazz = XCarry.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = XCarry.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = XCarry.o(clazz3, string2, clazz2)) != null) {
                    XCarry.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = XCarry.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        XCarry.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = XCarry.D(1234082900730791L, 0L);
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
        Method method = XCarry.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = XCarry.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = XCarry.C(l, l2);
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
                String string2 = XCarry.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = XCarry.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = XCarry.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = XCarry.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        XCarry.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = XCarry.D(1234082900730791L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = XCarry.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        XCarry.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = XCarry.D(1234082900730791L, 0L);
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
            if (c == '\u00e1' || c == '\u00fb' || c == 'w' || c == 'm') {
                field = XCarry.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = XCarry.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = XCarry.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/XCarry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(XCarry.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(XCarry.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(XCarry.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
}

