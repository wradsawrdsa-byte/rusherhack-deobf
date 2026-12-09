/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ToggleableModule
extends Module
implements IToggleable,
IBindable {
    private boolean invoke116;
    private static int[] string15;
    private static final long P;
    private static final String[] ib;
    private static final String[] jb;
    private static final Map kb;
    private static final Object[] xb;
    private static final String[] yb;

    @Override
    public void onDisable() {
    }

    @Override
    public boolean deserialize(JsonElement jsonElement) {
        boolean bl;
        block8: {
            block9: {
                long l = P ^ 0x237781B9A34FL;
                ToggleableModule toggleableModule = toggleableModule2;
                JsonElement jsonElement2 = jsonElement;
                boolean bl2 = super.deserialize(jsonElement2);
                ToggleableModule toggleableModule2 = jsonElement2.getAsJsonObject();
                Setting[] settingArray = Module.field406();
                try {
                    try {
                        try {
                            try {
                                bl = bl2;
                                if (settingArray == null) break block8;
                                if (!bl) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw ToggleableModule.b(class_1512);
                            }
                            long unused0 = 0x3D6F1EFF2A0931F0L ^ l;
                            bl = toggleableModule2.has("toggled");
                            if (settingArray == null) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw ToggleableModule.b(class_1513);
                        }
                        if (!bl) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw ToggleableModule.b(class_1514);
                    }
                    long unused1 = 0x2F59BD23D90D28F2L ^ l;
                    toggleableModule.setToggled(toggleableModule2.get("3' /+-#").getAsBoolean());
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw ToggleableModule.b(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void setToggled(boolean var1_3) {

    }
    public ToggleableModule(String string, ModuleCategory iReferenceable) {
        super(string, "", (ModuleCategory)iReferenceable2);
        ToggleableModule toggleableModule = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = toggleableModule;
    }

    public ToggleableModule(String string, String string2, ModuleCategory iReferenceable) {
        super(string, string2, (ModuleCategory)iReferenceable2);
        long l = P ^ 0x4FF5C8835747L;
        ToggleableModule toggleableModule = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = toggleableModule;
        ((ToggleableModule)iReferenceable).invoke116 = 3 & 4;
        RusherHackAPI.getBindManager().register((IBindable)((Object)iReferenceable));
    }

    @Override
    public JsonElement serialize() {
        long l = P ^ 0x43892055A0F9L;
        CallSite callSite = ToggleableModule.h("L", (Object)super.serialize(), (long)1967188265269093669L, (long)l);
        long unused0 = 0x30E66548620C21A9L ^ l;
        ToggleableModule.h("L", (Object)callSite, (Object)ToggleableModule.h("C", "3' /+-#", (long)1969976195626538830L, (long)l), (Object)ToggleableModule.h("C", (boolean)ToggleableModule.h("\u00da", (Object)this, (long)1968020154687009201L, (long)l), (long)1966643025588265738L, (long)l), (long)1969913679209295926L, (long)l);
        return callSite;
    }

    @Override
    public void toggle() {
        boolean bl;
        ToggleableModule toggleableModule;
        block4: {
            block5: {
                long l = P ^ 0x7E829DD7712BL;
                Setting[] settingArray = Module.field406();
                try {
                    try {
                        toggleableModule = this;                        toggleableModule = toggleableModule;
                        bl = toggleableModule2.invoke116;
                        if (settingArray == null) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ToggleableModule.b(class_1512);
                    }
                    bl = (2 ^ 3) != 0;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw ToggleableModule.b(class_1513);
                }
            }
            bl = false;
        }
        toggleableModule.setToggled(bl);
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block10: {
            block11: {
                long l = P ^ 0x115BEBEF06AFL;
                Setting[] settingArray = Module.field406();
                try {
                    try {
                        try {
                            try {
                                bl = super.isListening();
                                if (settingArray == null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ToggleableModule.b(class_1512);
                            }
                            bl = this.invoke116;
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ToggleableModule.b(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ToggleableModule.b(class_1514);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw ToggleableModule.b(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean isToggled() {
        long l = P ^ 0x278266F29095L;
        return this.invoke116;
    }

    @Override
    public void onKeybindEvent() {
        block11: {
            CallSite callSite;
            ToggleableModule toggleableModule;
            long l;
            block14: {
                block13: {
                    CallSite callSite2;
                    block12: {
                        CallSite callSite3;
                        block10: {
                            l = P ^ 0x68F12EE1E173L;
                            callSite3 = ToggleableModule.h("C", (long)6547146284683338654L, (long)l);
                            toggleableModule = object;
                            try {
                                try {
                                    ToggleableModule toggleableModule2 = toggleableModule;
                                    ToggleableModule.h("L", (Object)toggleableModule2, (long)6540055514014914894L, (long)l);
                                    callSite2 = toggleableModule2.shouldNotify();
                                    if (callSite3 == null) break block10;
                                    if (callSite2 == false) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)ToggleableModule.h("C", (Object)class_1512, (long)6539937451894231774L, (long)l);
                                }
                                callSite2 = RusherHackAPI.getNotificationManager().shouldNotifyModuleToggles();
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)ToggleableModule.h("C", (Object)class_1513, (long)6539937451894231774L, (long)l);
                            }
                        }
                        try {
                            try {
                                if (callSite3 == null) break block12;
                                if (callSite2 == false) break block11;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)ToggleableModule.h("C", (Object)class_1514, (long)6539937451894231774L, (long)l);
                            }
                            callSite2 = ToggleableModule.h("\u00da", (Object)toggleableModule, (long)6540885406858735675L, (long)l);
                        }
                        catch (class_151 class_1515) {
                            throw (Throwable)ToggleableModule.h("C", (Object)class_1515, (long)6539937451894231774L, (long)l);
                        }
                    }
                    try {
                        if (callSite2 == false) break block13;
                        long unused0 = 0x7AA0CD1F7CD172CEL ^ l;
                        callSite = SubscriberBase.$("\"&&*+-#");
                        break block14;
                    }
                    catch (class_151 class_1516) {
                        throw (Throwable)ToggleableModule.h("C", (Object)class_1516, (long)6539937451894231774L, (long)l);
                    }
                }
                long unused1 = 0x3E921CBE42D31681L ^ l;
                callSite = Animation.$("disabled");
            }
            Object object = ToggleableModule.h("L", (Object)ToggleableModule.h("C", (Object)callSite, (long)6541085921256929725L, (long)l), (Object)ToggleableModule.h("L", (Object)ToggleableModule.h("O", (long)6547196667619511435L, (long)l), (int)ToggleableModule.h("L", (Object)ToggleableModule.h("L", (Object)ToggleableModule.h("C", (long)6540765796237736201L, (long)l), (boolean)ToggleableModule.h("\u00da", (Object)toggleableModule, (long)6540885406858735675L, (long)l), (long)6539262686827179781L, (long)l), (long)6539381203166882531L, (long)l), (long)6541420675913092059L, (long)l), (long)6541028559680641524L, (long)l);
            long unused2 = 0x2AD615A8F7E7F174L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[2 & 5] = toggleableModule.getDisplayName();
            object = ToggleableModule.h("L", (Object)ToggleableModule.h("C", (Object)ToggleableModule.h("C", (Object)ToggleableModule.h("C", "<enc:70b2819f>", (long)6547364769735628484L, (long)l), (Object)objectArray, (long)6540268578127858704L, (long)l), (long)6541085921256929725L, (long)l), (Object)object, (long)6539559602407333339L, (long)l);
            RusherHackAPI.getNotificationManager().send(ToggleableModule.h("O", (long)6541212841975254260L, (long)l), object, toggleableModule.hashCode());
        }
    }

    @Override
    public void onEnable() {
    }

    @Override
    public String getBindReference() {
        long l = P ^ 0x3F98E9C05317L;
        long unused0 = 0x47A6A50356AD2768L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 >> 2] = this.getName().toLowerCase();
        return ToggleableModule.h("C", "feature_module_toggle_%s", (Object)objectArray, (long)-1682124184381784460L, (long)l);
    }

    public static void string35(int[] nArray) {
        string15 = nArray;
    }

    public static int[] field121() {
        return string15;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable b(Throwable throwable) {
        return throwable;
    }

    private static String f(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1220;
        if (jb[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])kb.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    kb.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ib[n2].getBytes("ISO-8859-1");
            ToggleableModule.jb[n2] = ToggleableModule.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return jb[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModule.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (yb[n3] != null) {
            return n3;
        }
        Object object = xb[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 60;
            case 2 -> 8;
            case 3 -> 52;
            case 4 -> 56;
            case 5 -> 6;
            case 6 -> 21;
            case 7 -> 57;
            case 8 -> 41;
            case 9 -> 33;
            case 10 -> 12;
            case 11 -> 62;
            case 12 -> 27;
            case 13 -> 2;
            case 14 -> 59;
            case 15 -> 16;
            case 16 -> 54;
            case 17 -> 53;
            case 18 -> 13;
            case 19 -> 5;
            case 20 -> 48;
            case 21 -> 7;
            case 22 -> 34;
            case 23 -> 50;
            case 24 -> 39;
            case 25 -> 40;
            case 26 -> 63;
            case 27 -> 28;
            case 28 -> 17;
            case 29 -> 25;
            case 30 -> 32;
            case 31 -> 47;
            case 32 -> 19;
            case 33 -> 55;
            case 34 -> 58;
            case 35 -> 38;
            case 36 -> 30;
            case 37 -> 20;
            case 38 -> 43;
            case 39 -> 22;
            case 40 -> 26;
            case 41 -> 51;
            case 42 -> 29;
            case 43 -> 42;
            case 44 -> 9;
            case 45 -> 37;
            case 46 -> 61;
            case 47 -> 24;
            case 48 -> 36;
            case 49 -> 1;
            case 50 -> 45;
            case 51 -> 31;
            case 52 -> 0;
            case 53 -> 14;
            case 54 -> 3;
            case 55 -> 4;
            case 56 -> 18;
            case 57 -> 35;
            case 58 -> 44;
            case 59 -> 11;
            case 60 -> 10;
            case 61 -> 23;
            case 62 -> 15;
            default -> 46;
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
        ToggleableModule.yb[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = xb;
        xb[0] = ";,qlB<'6s0X(758!\\ 10blQ9=pp'Q=!,sl]&0+z'\u001e\u001d;9q.U(62s\u000f_-!2s";
        objectArray[1] = "\u0015T\u00117\u0005\u0013\u0019\\\u0010|L\u001b\u0005T\u00127(\u000f\u0019U9u\u0007\u0011\u0013U\b";
        objectArray[2] = Boolean.TYPE;
        ToggleableModule.yb[2] = "java/lang/Boolean";
        objectArray[3] = "G\\OX05[FM\u0004*!KE\u0006\u0015.)M@\\X#0A\u0000[\u000f14MC\u0006?\f/\\GN\u001f!!\\GG\u0018\u000f!FOO\u00130";
        objectArray[4] = "v\u0004\u0001kvRv\u0004\u00167z]lO\u0016)zHk>Gp#\b";
        objectArray[5] = Integer.TYPE;
        ToggleableModule.yb[5] = "java/lang/Integer";
        objectArray[6] = "l\u0019r@k%p\u0003p\u001cq1`\u0000;\rv\"fEt\u0000p=b\u001f|\u0001w~B\u0005|\u0003x$j\u0004{";
        objectArray[7] = "\u0013\u001d\bL#U\u0018\u0012\u0019\u0003^M\u000b\u0015\u0010J";
        objectArray[8] = "*\u000f>1P\u00006\u0015<mJ\u0014&\u0016w|N\u001c \u0013-1C\u0005,S?zC\u00010\u000f<1O\u001a!\b5z\f8*\u0019,sG";
        objectArray[9] = "\u00053,U|8\u0019).\tf,\t*e\u0018b$\u000f/?Uo=\u0003o\u0019\u000e}%\u000f3\u0003\u001am&+\u0011\u0002";
        objectArray[10] = "W\u001c\u0016I`#K\u0006\u0014\u0015z7[\u0005_\u0004~?]\u0000\u0005Is&Q@\u0002\u001ea\"]\u0003_.Z#\\#\u0010\ts1]\u001c";
        objectArray[11] = "Z\u00124ILvG\u0007lk\r{_\u0001";
        objectArray[12] = "'\u001b34M ;\u00011hW4+\u0002zyP'-G:uK<.\u00007{K<'\u0007zTP!!\u000f=y^!!\u0006:NF%-";
        objectArray[13] = "eCTa\u0007PeCC=\u000b_\u007f\bC#\u000bJxy\u0012z\\\b";
        objectArray[14] = Void.TYPE;
        ToggleableModule.yb[14] = "java/lang/Void";
        objectArray[15] = "fcMJ\u0006qfcZ\u0016\n~|(Z\b\nk{Y\fV^(";
        objectArray[16] = "K\u00022\"=J@\r#mGNS\f3\"qJD";
        objectArray[17] = "K;\u001eg'V>\u001b\u0015h6\u0019_\u0015\u001ec2C+";
        objectArray[18] = "\u0015\u0001N\u001f\u0012N<8R\u0005\u0010\u0012&,B\u0006[\u0003!?DC\u0006\u0005:9H\u0003\u0012N\u001d(U\u0019\u001c\u000e)v";
        objectArray[19] = "hKeH>CtQg\u0014$WdR,\u0005#Db\u0017g\u0010)Xs\u0017q\u0013.EdKk\u0004)\u0018TL`\u0015/Dn[g\u0014\u000eWt\\";
        objectArray[20] = "\u0004\u0000EZ\u001d;\u0018\u001aG\u0006\u0007/\b\u0019\f\u0017\u0003'\u000e\u001cVZ\u000e>\u0002\\@\u001d\u0001*E;`\u001d\u0001*&\u0013L\u0015\b+\u0019";
        objectArray[21] = "\nM-\u001fU_\u0016W/COK\u0006TdRHX\u0000\u0011(XINKv\bXIN\u0004]&T";
        objectArray[22] = "+[IP\u001ag7AK\f\u0000s'B\u0000\u001d\u0007`!\u0007B\u0011\u000fu-GIP!^+N";
        objectArray[23] = "\u0015HQ@eP`hZOt\u001f\u0001fQDpEu";
        objectArray[24] = "\f\u0007I>\u0004P\u0010\u001dKb\u001eD\u0000\u001e\u0000s\u0019W\u0006[B\u007f\u0011B\n\u001bI>?i\f\u0012Iu\u0004";
        objectArray[25] = "\\\u000e";
        objectArray[26] = "T)= G\nX!<k\u000e\u0002D)> j\u0016X(\u001flJ\u0000T2";
        objectArray[27] = "v+1T\u0011\u0000}$ \u001b}\u0003s&\"TQ";
        objectArray[28] = ":\\rS3%1Sc\u001cR+:XgF";
        objectArray[29] = "W\u0019\u001c\t}jRI\u001d\b\u0013a\rN\r\n\u007f\\\nU\u0011\u0000b_\nE\r\n~F\nF\u001f\n~am\u0010\bU*\"R\u0016\b^-\u001a";
        objectArray[30] = "\u001c\u001fGH\u0014'B\u0005\u0007y\u0010-Y9\u0010\u0016\u0004$H\tw@\u0013{\u001c]HF\u0013p\u001be\u001e\u0010\u0002~_[\u0017\u0003S=%";
        objectArray[31] = "G>\u001c(z\u0007W{\u0015h\u001f\u0017GmMmc\u0000P\u0002B-n\u0013V9]nq\u0003*kE\u007f!\u0017\u0014bV.bm";
        objectArray[32] = "5M&\u0016P]kWf'H\\@VmNE^a7\u007fNF\u0004v\tv]\u0017G\f";
        objectArray[33] = "(KZ}FbkFY=*i{\u0007o\"LjS\u0012C*Ekl{H\u007f\u001a8s\u0011X:\u0013x\u0016";
        objectArray[34] = "Om]\u001bE.\b-JB\u007f%\u001c)h\u001c\u00042\u0015<U;\u0016/\u001cU\u0019\u0011\u0014/Io\u0018\u0013\u000e q";
        objectArray[35] = "[\u0015T\b\u0007P\u0005\u000f\u00149\u01d17\u0002\u001d\u0002\u0006\u0013J\u001bT\u0016Hx^\u000b\u0006ZCFW\u0018W\u00199";
        objectArray[36] = "!V-\tBHb[.I.Cr\u001a\u0012JBiv\u0000;XCV\u001fY<L\u0012\u0013|\u001f(T\u0016,";
        objectArray[37] = "&\u001c9Zd1a\\.\u0003^:uX\u0006U;8\u0018\u0019,W;m\"\u0018.M4U";
        objectArray[38] = "\u001d\b:@G=C\u0012zq\u04d8Z\u001d\n1H\u0000e\u001b\n:O";
        objectArray[39] = "C*\u007fy\u0016m\u0000'|9zf\u0010fF \u0006h\u0013{k.\u0006h\u001a|E.\u001c`\u0012wzG@9\u0011}n7Ei\u0010|\u0000";
        objectArray[40] = "w\u0016?F}\u000ep\u0005\"\u0000\f[s\u001b$\\`i$Xz\n2>$\u00155\u0003gF\"];K\fWo\u001c9J<P|\u0001\u007f;";
        objectArray[41] = "\u0012\u001bN#-3U[Yz\u00178A_s\"x8AY7*efJG],)-]#";
        objectArray[42] = "\\/\u000b\u0019\u0015pCo\u0007\u007f\u0005,^Z\u0010=\u0011&DT\u0001\u001d\u0007*^\u0013\nF\u00043Sq\u0007\u001b\rq\"";
        objectArray[43] = "Id)hc5\u0012}$0\u0011)\u0015x6f}\u001bD?j>)LEh=d)vDj'k\u0011%\t\u007f+p!\"\u001abm\u0001";
        objectArray[44] = "\u0016xv3_\u001dHb6\u0002L\u0017To<cI\u001eNp+\u0002^FOd93A\u0006C\u0002\u007fz\u001bC\u0017=yz\u0010D/";
        objectArray[45] = "e\u0004\u0014]\u0019h4\u001dI^rO\u0013:m!B~k\bAG\u0013g6\u000b";
        objectArray[46] = "3[06\u0014\u001c5\u0013>~\u007f\u0001dU!i\u001332\u0017x5Nd2L'e\u0007\rqT<k\u007f^{Xye\u0007X3V1\u000e";
        objectArray[47] = "}#et(v}u<iQ*i>2\u007fQz\u007f/0=k{}5?\u0005?5(+;c=*.}Ul8.->ke+\u007fnD";
        objectArray[48] = ":\u00023~\u007fMz\f2>@\u001f\u0006[9)%\u000b<Z;3*3;\n>'x\t:\b$(@";
        objectArray[49] = "~}M\rmS8iU\tR_,osV>M%~jV=_%~}V6W;\u0013\u000fIi\ty,\tIb\u000eA#\u0006Ck[.~SZ70";
        objectArray[50] = "K+;<\"\\\u0012.<:ZXC3&/\u001dH*n#yc\u001e\u0015h#rd&K+;<\"\\\u0012.<:Z";
        objectArray[51] = "wD\u001eG?L*\u0011\u0007\u001bTL*\b61\u001e#|\u0011\n\u0015,J?\t\u0011\u001bT";
        objectArray[52] = "^:wPc1[jvQ\r:\tlw7=1ZvpQl(\u0007u\u001b\u0006m>\rxb]t3U\n Rk*\u001cccJp$dcr^3;Zja\u000fpA";
        objectArray[53] = "\r\u0017@\u0012&P\n\u0004]TW\u0005\t\u001a[\b;7]^\u000bRm`U\u0006D\u0006%\u0019\u000e\u001fI^W\t\u0015\u001dF\u001eg\u000e\u0006\u0000\u0000o";
        objectArray[54] = ";N~=br:Ld2Z4afr'72MKn5ZujIp``thS\u007fX";
        objectArray[55] = "%\u001e \u000ff=(C)M\u00170)[N@{4!\u001ftAy..'0Aw9;\u0016/\u0001{_";
        objectArray[56] = "u|t,NO2<cutP+#p.\u0018m,8l$\u0005+r<6sL\u0014t<=tt";
        objectArray[57] = "R!\\I I\f;\u001cx$C\u0011:\u0005\u001c>\\\u0006[\u0012D?H\u0014j\r\u00043.";
        objectArray[58] = "o\u001fR\u001c\u001a\u00071\u0005\u0012-\u0019\u00079\n\u0006@e\t?\f\\W[\u0000,]\u001f-";
        objectArray[59] = "O\fXyuk\u0011\u0016\u0018H`\f\u001c\u001aT$75\u0011\u0016\r*\nf\u001aJ\u0004u3k\u0016\u0013\nH";
        objectArray[60] = "6\u0005/,Jo;X&n;m>GAcWf2\u0004{bU|=<x&\u00004o\u0003~&\u000b3W";
        objectArray[61] = "q\r\u001fTWf/\u0017_eOg\u0005\u0011F\u000fLlH\u001eF\f\u0016{v\u0017U]U\u0001";
        objectArray[62] = "K(^\u007fm7ThR\u0019}kI]ESuaQyW\u007f\u0012?M/\u0007!-9M$\u0000\u0019";
        objectArray[63] = "*\u000b#q+x+\t9~\u0013,p\u001d-}oB*\u000b#q+x+\t9~\u0013,e\\'zu.zZq\u0014..|\u0002p./,f\rH";
        objectArray[64] = "\u0014'ML\u0018f\u0012oC\u0004spO8X\u0018$$\u0012n\u0002Ls$\\$\u0004\u001f\u000b\"\u0014*L";
        objectArray[65] = ">q}@S-y1j\u0019i\u03a7\u0000\"g\u0019X 0uoJWI";
        objectArray[66] = "W]](>{[GPxSo;\u0003Q*6{\u0001\u0002S09C\u0006RV$ky\u0007PL+S";
        Object[] objectArray2 = objectArray;
        objectArray[67] = "\u000b\u001c\u0007'5\f\u0006A\u000eeD\u0007\u0006I1/#\u0016\u0007_\u0015$DS\u0006N\fm~R\u0004T\u0003U%\u0012\n[\u0011/|\u0017\r]i<-\u0007T_W5>V\u0017%";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ToggleableModule.i(l, l2);
            object = xb[n];
            try {
                if (!(object instanceof String)) break block2;
                ToggleableModule.xb[n] = clazz = Class.forName(yb[n]);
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
        Field field = ToggleableModule.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ToggleableModule.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ToggleableModule.i(l, l2);
        Object object = xb[n];
        if (object instanceof String) {
            String string = yb[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModule.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModule.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModule.e(clazz3, string2, clazz2)) != null) {
                    ToggleableModule.xb[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModule.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModule.xb[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModule.j(1988223435451009L, 0L);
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
        Method method = ToggleableModule.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ToggleableModule.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ToggleableModule.i(l, l2);
        Object object = xb[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = yb[n];
                int n3 = string2.indexOf(8);
                clazz3 = ToggleableModule.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModule.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModule.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModule.xb[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModule.j(1988223435451009L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModule.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModule.xb[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModule.j(1988223435451009L, 0L);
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
            if (c == '\u00da' || c == '\u00d3' || c == 'O' || c == '\u00c5') {
                field = ToggleableModule.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ToggleableModule.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ToggleableModule.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModule.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModule.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T h(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

