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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_7439;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.RelationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoAccept
extends ToggleableModule {
    private final BooleanSetting field444;
    private final BooleanSetting field478;
    private final BooleanSetting field244;
    private final BooleanSetting field266;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public AutoAccept() {
        super(RusherhackImpl38.U("^SkI^E|CoR"), "Automatically accept tpa requests and duel requests", ModuleCategory.MISC);
        long l = a ^ 0x7DCAEB4AFE0AL;
        long unused0 = 0x7CC9791E26811E2AL ^ l;
        long unused1 = 0x438AF0FA1F299ED7L ^ l;
        AutoAccept module_3DA9FF = this;
        long unused2 = 0x5E5258E2EE944382L ^ l;
        this.field244 = new BooleanSetting(RusherhackImpl38.U("[Cq_"), 3 >> 1);
        AutoAccept module_3DA9FF2 = this;
        long unused3 = 0x376D419315D4376L ^ l;
        module_3DA9FF.field478 = new BooleanSetting("Friends", (2 ^ 3) != 0);
        AutoAccept module_3DA9FF3 = this;
        long unused4 = 0x636CC9F3C8CC9579L ^ l;
        this.field444 = new BooleanSetting(RusherhackImpl38.U("rOg"), (2 ^ 3) != 0);
        AutoAccept module_3DA9FF4 = this;
        long unused5 = 0x5F8C478464E29A26L ^ l;
        this.field266 = new BooleanSetting("Duels", (3 & 5) != 0);
        Setting[] settingArray = new Setting[4];
        settingArray[5 >> 3] = this.field244;
        settingArray[3 & 5] = this.field478;
        settingArray[2] = this.field444;
        settingArray[3] = this.field266;
        AutoAccept.d("\u00f8", (Object)this, (Object)settingArray, (long)5205241971754304861L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string129(EventPacket$Receive object) {
        block34: {
            String string;
            String string2;
            CallSite callSite;
            long l;
            block47: {
                String string3;
                block46: {
                    int n;
                    Object object2;
                    int n2;
                    block48: {
                        block45: {
                            int n3;
                            int n4;
                            block44: {
                                int n5;
                                int n6;
                                block43: {
                                    block42: {
                                        block38: {
                                            block39: {
                                                String string4;
                                                CallSite callSite2;
                                                block41: {
                                                    block40: {
                                                        block35: {
                                                            block36: {
                                                                int n7;
                                                                block37: {
                                                                    Object object3;
                                                                    Object object4;
                                                                    block33: {
                                                                        l = a ^ 0x96DF98CC560L;
                                                                        n6 = RusherhackImpl33.field192();
                                                                        AutoAccept module_3DA9FF = object4;
                                                                        object4 = object;
                                                                        object = module_3DA9FF;
                                                                        object3 = object4 = ((EventPacket)object4).getPacket();
                                                                        try {
                                                                            try {
                                                                                if (n6 != 0) break block33;
                                                                                if (!(object3 instanceof class_7439)) break block34;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw AutoAccept.a(class_1512);
                                                                            }
                                                                            object3 = object4;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw AutoAccept.a(class_1513);
                                                                        }
                                                                    }
                                                                    object4 = ((class_7439)object3).comp_763().getString();
                                                                    try {
                                                                        n5 = ((Boolean)((AutoAccept)object).field478.getValue()).booleanValue();
                                                                        if (n6 != 0) break block35;
                                                                        if (n5 == 0) break block36;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw AutoAccept.a(class_1514);
                                                                    }
                                                                    int n8 = 5 >> 3;
                                                                    Iterator<PlayerRelation> iterator = ((RelationManagerImpl)((Object)AutoAccept.d("\u00f8", (Object)field479.field381, (long)8310153505266216344L, (long)l))).getFriends().iterator();
                                                                    while (iterator.hasNext()) {
                                                                        PlayerRelation playerRelation = iterator.next();
                                                                        n7 = ((String)object4).contains(playerRelation.username()) ? 1 : 0;
                                                                        while (n7 != 0) {
                                                                            int n7 = 2 ^ 3;
                                                                            n7 = n8;
                                                                            if (n6 != 0) continue;
                                                                            break block37;
                                                                        }
                                                                    }
                                                                    n7 = n8;
                                                                }
                                                                if (n7 == 0) {
                                                                    return;
                                                                }
                                                            }
                                                            n5 = ((Boolean)((AutoAccept)object).field444.getValue()).booleanValue();
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (n6 != 0) break block38;
                                                                            if (n5 == 0) break block39;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw AutoAccept.a(class_1515);
                                                                        }
                                                                        long unused1 = 0x76DC7FFC2052E5C4L ^ l;
                                                                        n5 = ((String)object4).contains(RusherhackImpl38.U("<enc:78e1625f>"));
                                                                        if (n6 != 0) break block38;
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw AutoAccept.a(class_1516);
                                                                    }
                                                                    if (n5 == 0) break block39;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw AutoAccept.a(class_1517);
                                                                }
                                                                callSite2 = AutoAccept.d("k", (Object)AutoAccept.d("k", (Object)Globals.mc, (long)8310709783700158891L, (long)l), (long)8309382137353435130L, (long)l);
                                                                if (!((Boolean)((AutoAccept)object).field244.getValue()).booleanValue()) break block40;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw AutoAccept.a(class_1518);
                                                            }
                                                            long unused2 = 0xB134EA373EC7466L ^ l;
                                                            string4 = "tpdeny";
                                                            break block41;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw AutoAccept.a(class_1519);
                                                        }
                                                    }
                                                    long unused3 = 0x4A5429088C2C1DAAL ^ l;
                                                    string4 = RusherhackImpl38.U("kV~E|CoR");
                                                }
                                                AutoAccept.d("\u00f8", (Object)callSite2, (Object)string4, (long)8309336701691534920L, (long)l);
                                                return;
                                            }
                                            n5 = ((Boolean)((AutoAccept)object).field266.getValue()).booleanValue();
                                        }
                                        try {
                                            try {
                                                if (n6 != 0) break block42;
                                                if (n5 == 0) break block34;
                                            }
                                            catch (class_151 class_15110) {
                                                throw AutoAccept.a(class_15110);
                                            }
                                            long unused4 = 0x251907C8E77D4639L ^ l;
                                            n5 = ((String)object4).contains("Duel request received from");
                                        }
                                        catch (class_151 class_15111) {
                                            throw AutoAccept.a(class_15111);
                                        }
                                    }
                                    try {
                                        try {
                                            if (n6 != 0) break block43;
                                            if (n5 == 0) break block34;
                                        }
                                        catch (class_151 class_15112) {
                                            throw AutoAccept.a(class_15112);
                                        }
                                        n5 = ((String)object4).lastIndexOf(RusherhackImpl38.U("\u0006")) + (4 ^ 5);
                                    }
                                    catch (class_151 class_15113) {
                                        throw AutoAccept.a(class_15113);
                                    }
                                }
                                try {
                                    try {
                                        Object object5 = object4;
                                        n2 = n5;
                                        object2 = object5;
                                        int n3 = ((String)object5).charAt(((String)object5).length() - (4 ^ 5));
                                        n3 = (int)f;
                                        if (n6 != 0) break block44;
                                        if (n4 != n3) break block45;
                                    }
                                    catch (class_151 class_15114) {
                                        throw AutoAccept.a(class_15114);
                                    }
                                    int n3 = ((String)object4).length();
                                    n3 = 3 >> 1;
                                }
                                catch (class_151 class_15115) {
                                    throw AutoAccept.a(class_15115);
                                }
                            }
                            n = n4 - n3;
                            break block48;
                        }
                        n = ((String)object4).length();
                    }
                    string3 = ((String)object2).substring(n2, n);
                    try {
                        callSite = AutoAccept.d("k", (Object)AutoAccept.d("k", (Object)Globals.mc, (long)8310709783700158891L, (long)l), (long)8309382137353435130L, (long)l);
                        if (!((Boolean)((AutoAccept)object).field244.getValue()).booleanValue()) break block46;
                        long unused5 = 0x73C6A363A74EE742L ^ l;
                        String string = " deny ";
                        string = string3;
                        break block47;
                    }
                    catch (class_151 class_15116) {
                        throw AutoAccept.a(class_15116);
                    }
                }
                long unused6 = 0x625119DF8B1BCC3BL ^ l;
                String string = RusherhackImpl38.U("<enc:596792bc>");
                string = string3;
            }
            String string5 = string;
            String string6 = string2;
            long unused7 = 0x6CD4ED98FA879292L ^ l;
            AutoAccept.d("\u00f8", (Object)callSite, (Object)("duel" + string6 + string5), (long)8309336701691534920L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7AD6;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoAccept", exception);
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
            AutoAccept.c[n2] = AutoAccept.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoAccept.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoAccept" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 23;
            case 1 -> 45;
            case 2 -> 7;
            case 3 -> 10;
            case 4 -> 58;
            case 5 -> 9;
            case 6 -> 4;
            case 7 -> 63;
            case 8 -> 17;
            case 9 -> 1;
            case 10 -> 31;
            case 11 -> 42;
            case 12 -> 40;
            case 13 -> 11;
            case 14 -> 22;
            case 15 -> 21;
            case 16 -> 34;
            case 17 -> 30;
            case 18 -> 56;
            case 19 -> 55;
            case 20 -> 6;
            case 21 -> 39;
            case 22 -> 20;
            case 23 -> 47;
            case 24 -> 27;
            case 25 -> 48;
            case 26 -> 52;
            case 27 -> 46;
            case 28 -> 51;
            case 29 -> 49;
            case 30 -> 60;
            case 31 -> 12;
            case 32 -> 26;
            case 33 -> 14;
            case 34 -> 25;
            case 35 -> 57;
            case 36 -> 8;
            case 37 -> 5;
            case 38 -> 18;
            case 39 -> 37;
            case 40 -> 13;
            case 41 -> 19;
            case 42 -> 36;
            case 43 -> 3;
            case 44 -> 54;
            case 45 -> 33;
            case 46 -> 24;
            case 47 -> 35;
            case 48 -> 15;
            case 49 -> 53;
            case 50 -> 61;
            case 51 -> 29;
            case 52 -> 38;
            case 53 -> 50;
            case 54 -> 16;
            case 55 -> 41;
            case 56 -> 28;
            case 57 -> 43;
            case 58 -> 2;
            case 59 -> 0;
            case 60 -> 44;
            case 61 -> 32;
            case 62 -> 62;
            default -> 59;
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
        AutoAccept.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "}Yf=oqaCdaueq@/pqmwEu=tibG/\u0565";
        objectArray[1] = "\u0016ls$-)\nvqx7=\u001au:i0.\u001c0go+(\u0010ps$\u001d3\u0016rqk1\u000f\u001cj`c1;";
        objectArray[2] = "&'0d/P:=285D*>y)2W,{6$4H(!>%3\u000b\b;>'<Q :9";
        objectArray[3] = "m WLJtf/F\u00037lu(OJ";
        objectArray[4] = ">\u001b\u007fU\u0018#5\u0014n\u001at ;\u0016lUX";
        objectArray[5] = Boolean.TYPE;
        AutoAccept.i[5] = "java/lang/Boolean";
        objectArray[6] = "'=_\u000bPS;']WJG+$\u0016FNO-!L\u000bCV!a^@CR==]\u000bOI,:T@\fk'+MIGe);]BMT1";
        objectArray[7] = "nG.\u000b\u0016vr],W\fbb^gF\bjd[=\u000b\rnqYg\u038c";
        objectArray[8] = "M\u000f%eMVQ\u0015'9WBA\u0016l(SJG\u00136e^SKS$.^WW\u000f'eRLF\b..\u0011nM\u00197'Z";
        objectArray[9] = "lSKJy\u0003EjWP{__~GS0NXmA\u0016mHCkMVy\u0003dzPLwCP$";
        objectArray[10] = Void.TYPE;
        AutoAccept.i[10] = "java/lang/Void";
        objectArray[11] = Integer.TYPE;
        AutoAccept.i[11] = "java/lang/Integer";
        objectArray[12] = Character.TYPE;
        AutoAccept.i[12] = "java/lang/Character";
        objectArray[13] = "F\u00028\u0019K^Z\u0018:EQJJ\u001bqTUBL\u001e+\u0019X[@^*CPGZ^0USNJ\u0004,\u0019iGH\t:EkNE\u0011+^VE";
        objectArray[14] = "b\u0018s\u0017Afb\u0018dKMixSdUM|\u007f\"0\r\u001f6";
        objectArray[15] = "=7|*Y|=7kvUs'|khUf \r:1\u0002$";
        objectArray[16] = "7zw[Y*7z`\u0007U%-1`\u0019U0*@0D\u0004";
        objectArray[17] = "\u0006\rgq\fK\u0006\rp-\u0000D\u001cFp3\u0000Q\u001b7$kW";
        objectArray[18] = "+\u0007\u0019\u0005Ho7\u001d\u001bYR{'\u001ePHUh![\rNNn-\u001b\u0019\u0005i\u007f0\u0001\u0017E]";
        objectArray[19] = "}8uL\\nv7d\u0003=`}<`Y";
        objectArray[20] = "-G6)fY3O,f\u0001X\"T!<'^";
        objectArray[21] = "ih,\u001c{<ur.@a(eqeQe ct?\u001c`$vve\u034e";
        objectArray[22] = "\u001f\u0007\u0014(x*\u0003\u001d\u0016tb>\u0013\u001e]ef6\u0015\u001b\u0007(k/\u0019[\u0016po1\u0004\u0006]ho+\u0007\u001a\u0001m$\u001a\u0006\u0010\u001drZ>\u0013\u001e\u0016r";
        objectArray[23] = "`p\u000eu \u0015`p\u0019),\u001az;\u00197,\u000f}JHntJ";
        objectArray[24] = "oh\u007fcZ>q`e,8\"v}";
        objectArray[25] = "*\u000ejk\\\t*\u000e}7P\u00060E})P\u001374/p\u0000";
        objectArray[26] = ",2)iZO0(+5@[ +`$DS&.:iAW3,`\u01fb";
        objectArray[27] = "*\u0001\u000elV2*\u0001\u00190Z=0J\u0019.Z(7;Lq\u000f";
        objectArray[28] = " mG\u000bT\u000f+bVD9\u000b+~b\u000f\u000b\u0016/bR\u000f";
        objectArray[29] = "a\u007fh2\u0003\r}ejn\u0019\u0019mf!\u007f\u001d\u0011kc{2\u042e";
        objectArray[30] = "#<Ag\"/?&C;8;/%\b*<3) Rg1*%`a%?8-\"U";
        objectArray[31] = "\u0017*Z\u000bH\\\fm\u0005`\u0272lE>U]Q\u0013\u00184@\\";
        objectArray[32] = "y-\b@!I<0\u001bC\\N#<\u0013c %sm\u001b\u0010lL/$\n\u0010\\\u0015;3\u0010[5\u0015%+\u0003*";
        objectArray[33] = "]>K5wJ\u000f;\u0013+JZ\u00170\n0#B\u0001]J.+M\u00111\u000f38Nl";
        objectArray[34] = "E\u0001qx(X\u0010\u0005-1HWKYe]w\u0002\u0017<tm1\u0005TAlm&\r,";
        objectArray[35] = "`*E>J6q ^<p?k#]*'h5t\u0005F\u001a/h1\ty\u001741#";
        objectArray[36] = "EP\u0010\u0000X\u007fTUQ\u0005* CKs\u0011N2C7A\u001cV>DG\u0016\bO4.";
        objectArray[37] = "M.\u000e\u001d\b<H{\f[3G0\u0010&a\u000fg\u00127V_\n2\u0010q";
        objectArray[38] = "\u00198\u001a@~+\u0002\u007fE+\u042a\u001bK,\u0015\u0016gd\u0016&\u0000\u0017";
        objectArray[39] = "j\u0001H\u007f@^dVB.?_jJRNS]{KD>\u0004IbA.";
        objectArray[40] = "G*UBp\u0017O+\u001fZO\u01a5*b]KuEC>\u0014Zuu";
        objectArray[41] = "l9 \u001eE;n:?\u0007zmo)\b\t\u0011ao)P\u000f\u0019md$-\u0012\u0016gcU";
        objectArray[42] = "\"U@c/\u001cgHS`R\u0014qV]H4\u001cu]fgRJ`LKt>\u000f}_H\tbHj\u0017\u0011`>\u0001{\u0017!";
        objectArray[43] = "!o\u0006\u0017\"Ydr\u0015\u0014_Nf}\u001c\u0001%T}xgMgG!'\u000e\u0011.V!\u0017WE-\u000f+~\u000b\f<\u000f\u001b-\u001f\u001c5Hwh\u0002\u000f65";
        objectArray[44] = "\u0016S\u0016w;;]SU{Z*J\u0004\b\u007f3&s\n\bo7@\u0016\u001cT|+*O\u001c\u0010hZ";
        objectArray[45] = "54p|wyd.{!Fw&(g%:q Epw '%\"~ *vZ";
        objectArray[46] = "*\u00039Dk\u0016tF>G\u001a\u0010yU=\\f\u0007na1[f\u000brU''$\tr^0N~\u0006n\u0002\\\u0018#\u0004uJc\u001csTl:";
        objectArray[47] = "G+ \u0005Zs\\l\u007fn\u0472C\u0015?/SC<H5:R";
        objectArray[48] = "I)+V\u000b(G~!\u0007t/Mi\u000b\n\u00043$)2_\u001a>Np2\u001b\u000eO";
        objectArray[49] = "<7+mC_'pt\u0006Wo7-p?\u000e\rkw1>>\u000f2qp6\\Sh0q\u0006";
        objectArray[50] = "\u0007#c\u001am8\\#'\u001e\u0015l\u000b'\u0013]tn\u00007&'zr\u000bklH+h\u00006]";
        objectArray[51] = "AJ'b;\u000f\u0011Zk.\nCx\u000e.s`\u0012\u0014K3`coBL7xw\u0003\u0007Q${\n";
        objectArray[52] = "\u001e[P~zDU[\u0013r\u001bAL\u000fWv\\Q%PU#uNO\tUga?\u001e[P~zDU[\u0013r\u001b";
        objectArray[53] = "n(XM\u0007}9c@S6CRc@I\\c>&]Z_\u001eh!YBKr-<JA6";
        objectArray[54] = "C?C%C.N$\u001a7s\u007fH,E6$*\u0018}\u001dZ\u0011-WxFj\r!\u0014 ";
        objectArray[55] = "\u0013\\E&5-\u000fP\u0006~Rx\u001c\u001c[x>JM]\u0004$j\u001dK\u0018Zu/q\u000e\u0005IvR\"H\u000eZom&\u0018^C\u001f";
        objectArray[56] = ".+Pn\u0007{k6Cmzsy5^x\u001a\u0017$kC>J~x\"R>z";
        objectArray[57] = "mE\u0002g&l(X\u0011d[k0[\u001fd:f,=\u0001|:|(V\b}??W\u0006\u001c55q=_\u001cq!\u0000";
        objectArray[58] = "C\u0006\u0018wP\u0000XAG\u001c\u020e0\u0011\u0012\u0017!IOL\u0018\u0002 ";
        objectArray[59] = "Cv&\u0013:']$+\u001b\u0000\u04c6 (5F=`\u001bs5\u00029\u0018";
        objectArray[60] = "\u0004f0PpqX|j\u0016\u0011d\f\u0019=\fmy]~,\u0006v{";
        objectArray[61] = "\u000e'670<\u0010u;?\n\u03cbm{b7a9Re0:i";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "^H|q3nFHkyK|ZS^41rQ@\u0005r3r]Ri7.a^/";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoAccept.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoAccept.g[n] = clazz = Class.forName(i[n]);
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
        Field field = AutoAccept.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoAccept.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoAccept.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoAccept.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoAccept.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoAccept.o(clazz3, string2, clazz2)) != null) {
                    AutoAccept.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoAccept.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoAccept.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoAccept.D(1381870036843012L, 0L);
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
        Method method = AutoAccept.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoAccept.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoAccept.C(l, l2);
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
                clazz3 = AutoAccept.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoAccept.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoAccept.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoAccept.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoAccept.D(1381870036843012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoAccept.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoAccept.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoAccept.D(1381870036843012L, 0L);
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
            if (c == 'k' || c == '\u00ef' || c == 'q' || c == '\u00db') {
                field = AutoAccept.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoAccept.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'O' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoAccept.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoAccept" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoAccept.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoAccept.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

