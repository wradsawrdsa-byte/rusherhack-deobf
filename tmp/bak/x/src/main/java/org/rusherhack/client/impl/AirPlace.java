/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_151;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.Rusherhack$47;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Reach;
import org.rusherhack.client.impl.events.game.EventImpl3;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AirPlace
extends ToggleableModule {
    private boolean string129;
    private final ColorSetting field196;
    public static AirPlace D;
    private long field404;
    private class_3965 field267;
    private final BooleanSetting string40;
    private final BooleanSetting invoke79;
    private class_3965 e;
    private class_1268 V;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map f;
    private static final long g;
    private static final long i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void string86(EventImpl3 object) {
        double d;
        block45: {
            block44: {
                Reach module_76467B;
                block43: {
                    boolean bl;
                    block41: {
                        String[] stringArray;
                        block42: {
                            class_310 class_3102;
                            block36: {
                                block37: {
                                    block38: {
                                        Object object2;
                                        block39: {
                                            class_239 class_2393;
                                            block40: {
                                                class_239 class_2395;
                                                long l = a ^ 0x300ED4B43532L;
                                                stringArray = FastBreak.field328();
                                                AirPlace module_E4D625 = object3;
                                                Object object3 = object;
                                                object = module_E4D625;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    class_3102 = Globals.mc;
                                                                    if (stringArray == null) break block36;
                                                                    if (class_3102.field_1765 != null) {
                                                                    }
                                                                    break block37;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw AirPlace.a(class_1512);
                                                                }
                                                                class_3102 = Globals.mc;
                                                                if (stringArray != null) {
                                                                }
                                                                break block36;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw AirPlace.a(class_1513);
                                                            }
                                                            if (class_3102.field_1765.method_17783() == class_239.class_240.field_1333) break block37;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw AirPlace.a(class_1514);
                                                        }
                                                        object2 = object;
                                                        if (stringArray != null) {
                                                        }
                                                        break block38;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw AirPlace.a(class_1515);
                                                    }
                                                    if (((AirPlace)object2).e != null) {
                                                    }
                                                    break block39;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw AirPlace.a(class_1516);
                                                }
                                                class_2393 = class_2395 = Globals.mc.field_1765;
                                                try {
                                                    try {
                                                        if (stringArray == null) break block40;
                                                        if (!(class_2393 instanceof class_3965)) break block39;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AirPlace.a(class_1517);
                                                    }
                                                    class_2393 = class_2395;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw AirPlace.a(class_1518);
                                                }
                                            }
                                            class_3965 class_39652 = (class_3965)class_2393;
                                            try {
                                                if (class_39652.method_17777().equals(((AirPlace)object).e.method_17777())) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_1519) {
                                                throw AirPlace.a(class_1519);
                                            }
                                        }
                                        object2 = object;
                                    }
                                    ((AirPlace)object2).e = null;
                                    return;
                                }
                                Object object4 = object;
                                ((AirPlace)object4).e = null;
                                ((AirPlace)object4).field267 = null;
                                ((AirPlace)object).V = null;
                                class_3102 = Globals.mc;
                            }
                            try {
                                try {
                                    try {
                                        bl = class_3102.field_1724.method_6047().method_7909() instanceof class_1747;
                                        if (stringArray == null) break block41;
                                        if (!bl) {
                                        }
                                        break block42;
                                    }
                                    catch (class_151 class_15110) {
                                        throw AirPlace.a(class_15110);
                                    }
                                    bl = Globals.mc.field_1724.method_6079().method_7909() instanceof class_1747;
                                    if (stringArray == null) break block41;
                                }
                                catch (class_151 class_15111) {
                                    throw AirPlace.a(class_15111);
                                }
                                if (bl) break block42;
                            }
                            catch (class_151 class_15112) {
                                throw AirPlace.a(class_15112);
                            }
                            return;
                        }
                        try {
                            module_76467B = Reach.field135;
                            if (stringArray == null) break block43;
                            bl = module_76467B.isToggled();
                        }
                        catch (class_151 class_15113) {
                            throw AirPlace.a(class_15113);
                        }
                    }
                    try {
                        if (bl) {
                            module_76467B = Reach.field135.field508.getValue();
                        }
                        break block44;
                    }
                    catch (class_151 class_15114) {
                        throw AirPlace.a(class_15114);
                    }
                }
                d = ((Float)((Object)module_76467B)).floatValue();
                break block45;
            }
            d = PlayerUtils.getBlockReach();
        }
        double d2 = d;
        float f = ((EventImpl3)object3).field448();
        class_243 class_2432 = Globals.mc.field_1724.method_5836(f);
        Object object5 = Globals.mc.field_1724.method_5828(f);
        object5 = class_2432.method_1031(((class_243)object5).field_1352 * d2, ((class_243)object5).field_1351 * d2, ((class_243)object5).field_1350 * d2);
        object5 = GlobalsImpl11.method18(new class_3959((class_243)object5, class_2432, class_3959.class_3960.field_17559, class_3959.class_242.field_1347, Globals.mc.field_1724), (Predicate<class_2338>)((Object)((class_3959)((Object)((Predicate<class_2338>)class_23382 -> {
            long l = a ^ 0x5FB8F5C752FAL;
            return Globals.mc.field_1687.method_8320((class_2338)class_23382).method_45474();
        })))));
        try {
            if (((class_3965)object5).method_17783() != class_239.class_240.field_1333) {
                ((AirPlace)object).e = object5;
                Globals.mc.field_1765 = ((AirPlace)object).e;
            }
        }
        catch (class_151 class_15115) {
            throw AirPlace.a(class_15115);
        }
    }

    public AirPlace() {
        super("AirPlace", "Place blocks in midair", (ModuleCategory)((Object)AirPlace.d("\u00db", (long)-8582457708037282255L, (long)l)));
        long l = a ^ 0x55F9B8AAE94L;
        AirPlace module_E4D625 = this;
        AirPlace module_E4D6252 = this;
        AirPlace module_E4D6253 = this;
        module_E4D6253.string40 = new BooleanSetting((String)((Object)AirPlace.d("j", (Object)AirPlace.c("j", (int)19538, (long)(0x31F7331DE3C9F79FL ^ l)), (long)-8584516660320034791L, (long)l)), (Boolean)((Object)AirPlace.d("j", (2 ^ 3) != 0, (long)-8584245989281210086L, (long)l)));
        AirPlace module_E4D6254 = this;
        this.invoke79 = new BooleanSetting((String)((Object)AirPlace.d("j", (Object)AirPlace.c("j", (int)7602, (long)(0x235EF48B0B8C267CL ^ l)), (long)-8584573743493283662L, (long)l)), (Boolean)((Object)AirPlace.d("j", (4 ^ 5) != 0, (long)-8584245989281210086L, (long)l)));
        AirPlace module_E4D6255 = this;
        this.field196 = new ColorSetting((String)((Object)AirPlace.d("j", (Object)AirPlace.c("j", (int)7317, (long)(0x1B77EF954647A75AL ^ l)), (long)-8584516660320034791L, (long)l)), (Color)((Object)AirPlace.d("j", (Object)AirPlace.d("\u00db", (long)-8581771942287410182L, (long)l), (int)((int)g), (long)-8582261220738495961L, (long)l)));
        AirPlace.d("J", (Object)this, null, (long)-8584894128172972874L, (long)l);
        AirPlace.d("J", (Object)module_E4D6252, null, (long)-8582380129957341818L, (long)l);
        AirPlace.d("J", (Object)module_E4D6252, (long)0L, (long)-8585519114293136979L, (long)l);
        AirPlace.d("\u00cb", (AirPlace)module_E4D625, (long)-8586910985010179635L, (long)l);
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = AirPlace.d("\u00de", (Object)this, (long)-8584490809652507245L, (long)l);
        AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)module_E4D625, (long)-8586448656046984856L, (long)l), (Object)settingArray, (long)-8586249539656136331L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = AirPlace.d("\u00de", (Object)this, (long)-8581738135988362386L, (long)l);
        settingArray2[3 >> 1] = AirPlace.d("\u00de", (Object)this, (long)-8586448656046984856L, (long)l);
        AirPlace.d("\u00c3", (Object)this, (Object)settingArray2, (long)-8584999499533772390L, (long)l);
        AirPlace.d("\u00c3", (Object)AirPlace.d("j", (long)-8587456926119341382L, (long)l), (Object)new Rusherhack$47(this), (long)-8585320555883344055L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void invoke91(EventRender3D eventRender3D) {
        AirPlace module_E4D625;
        long l;
        block14: {
            boolean bl;
            block13: {
                AirPlace module_E4D6252;
                CallSite callSite;
                block12: {
                    l = a ^ 0x4491B95B97FEL;
                    callSite = AirPlace.d("j", (long)-5653055521257685520L, (long)l);
                    module_E4D625 = this;
                    try {
                        try {
                            module_E4D6252 = module_E4D625;
                            if (callSite == null) break block12;
                            if (AirPlace.d("\u00c3", (Object)((Boolean)((Object)AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)module_E4D6252, (long)-5639474584670353406L, (long)l), (long)-5638834481692119788L, (long)l))), (long)-5640335446842814280L, (long)l) == false) return;
                        }
                        catch (class_151 class_1512) {
                            throw AirPlace.d("j", (Object)class_1512, (long)-5639253927397425352L, (long)l);
                        }
                        module_E4D6252 = module_E4D625;
                    }
                    catch (class_151 class_1513) {
                        throw AirPlace.d("j", (Object)class_1513, (long)-5639253927397425352L, (long)l);
                    }
                }
                try {
                    if (AirPlace.d("\u00de", (Object)module_E4D6252, (long)-5640513033162222217L, (long)l) == null) {
                        return;
                    }
                }
                catch (class_151 class_1514) {
                    throw AirPlace.d("j", (Object)class_1514, (long)-5639253927397425352L, (long)l);
                }
                try {
                    try {
                        bl = AirPlace.d("\u00c3", (Object)AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)AirPlace.d("\u00db", (long)-5654141593710150563L, (long)l), (long)-5643008900064877539L, (long)l), (long)-5652528240870149397L, (long)l), (long)-5642106437167865343L, (long)l) instanceof class_1747;
                        if (callSite == null) break block13;
                        if (bl) break block14;
                    }
                    catch (class_151 class_1515) {
                        throw AirPlace.d("j", (Object)class_1515, (long)-5639253927397425352L, (long)l);
                    }
                    bl = AirPlace.d("\u00c3", (Object)AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)AirPlace.d("\u00db", (long)-5654141593710150563L, (long)l), (long)-5643008900064877539L, (long)l), (long)-5638748481859614750L, (long)l), (long)-5642106437167865343L, (long)l) instanceof class_1747;
                }
                catch (class_151 class_1516) {
                    throw AirPlace.d("j", (Object)class_1516, (long)-5639253927397425352L, (long)l);
                }
            }
            if (!bl) {
                return;
            }
        }
        Object object = this = AirPlace.d("\u00c3", (Object)eventRender3D, (long)-5639933394487026711L, (long)l);
        AirPlace.d("\u00c3", (Object)object, (Object)AirPlace.d("\u00c3", (Object)eventRender3D, (long)-5641863554091696255L, (long)l), (long)-5652969066924182903L, (long)l);
        AirPlace.d("\u00c3", (Object)object, (Object)AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)module_E4D625, (long)-5640513033162222217L, (long)l), (long)-5652095460471417971L, (long)l), (2 & 5) != 0, (boolean)(5 >> 2), (int)AirPlace.d("\u00c3", (Object)AirPlace.d("\u00de", (Object)module_E4D625, (long)-5640896137660484359L, (long)l), (long)-5640714365654093503L, (long)l), (long)-5642294511751373797L, (long)l);
        AirPlace.d("\u00c3", (Object)object, (long)-5639175897983396522L, (long)l);
    }

    public void invoke115() {
        long l = a ^ 0x454E7ADC961EL;
        this.string129 = 2 ^ 3;
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void field163(EventPacket$Send var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [36[DOLOOP]], but top level block is 15[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void field271(class_1268 class_12682, class_3965 class_39652, class_1269 object) {
        long l = a ^ 0x7BFC1B5D5D69L;
        AirPlace module_E4D625 = object2;
        Object object2 = object;
        object = module_E4D625;
        try {
            if (object2.equals(class_1269.field_5812)) {
                Object object3 = object;
                ((AirPlace)object3).field267 = class_39652;
                ((AirPlace)object3).V = class_12682;
                ((AirPlace)object3).field404 = System.currentTimeMillis();
            }
        }
        catch (class_151 class_1512) {
            throw AirPlace.a(class_1512);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x330B;
        if (c[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/AirPlace", exception);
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
            AirPlace.c[n2] = AirPlace.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AirPlace.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AirPlace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 42;
            case 2 -> 27;
            case 3 -> 50;
            case 4 -> 34;
            case 5 -> 45;
            case 6 -> 48;
            case 7 -> 16;
            case 8 -> 60;
            case 9 -> 35;
            case 10 -> 23;
            case 11 -> 43;
            case 12 -> 0;
            case 13 -> 22;
            case 14 -> 21;
            case 15 -> 12;
            case 16 -> 38;
            case 17 -> 28;
            case 18 -> 6;
            case 19 -> 63;
            case 20 -> 53;
            case 21 -> 4;
            case 22 -> 9;
            case 23 -> 49;
            case 24 -> 39;
            case 25 -> 40;
            case 26 -> 47;
            case 27 -> 29;
            case 28 -> 10;
            case 29 -> 7;
            case 30 -> 44;
            case 31 -> 3;
            case 32 -> 17;
            case 33 -> 5;
            case 34 -> 19;
            case 35 -> 32;
            case 36 -> 33;
            case 37 -> 62;
            case 38 -> 46;
            case 39 -> 24;
            case 40 -> 20;
            case 41 -> 13;
            case 42 -> 26;
            case 43 -> 59;
            case 44 -> 11;
            case 45 -> 2;
            case 46 -> 57;
            case 47 -> 1;
            case 48 -> 31;
            case 49 -> 51;
            case 50 -> 18;
            case 51 -> 8;
            case 52 -> 36;
            case 53 -> 58;
            case 54 -> 41;
            case 55 -> 25;
            case 56 -> 30;
            case 57 -> 54;
            case 58 -> 61;
            case 59 -> 56;
            case 60 -> 14;
            case 61 -> 55;
            case 62 -> 52;
            default -> 15;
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
        AirPlace.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "BWOU\u0004{^MM\t\u001eoNN\u0006\u0018\u001agHK\\U\u001fc]I\u0006\u0233";
        objectArray[1] = Boolean.TYPE;
        AirPlace.k[1] = "java/lang/Boolean";
        objectArray[2] = "G9Tn7\u0006G9C2;\t]rC,;\u001cZ\u0003\u0011uk";
        objectArray[3] = "a\u007fg\u00009\u0014a\u007fp\\5\u001b{4pB5\u000e|E!\u001dgE";
        objectArray[4] = "\u007fUAtHctZP;)m\u007fQTa";
        objectArray[5] = Long.TYPE;
        AirPlace.k[5] = "java/lang/Long";
        objectArray[6] = "\u0004\u000b@\u0015\u001fZ\u0004\u000bWI\u0013U\u001e@WW\u0013@\u00191\u0007\nB";
        objectArray[7] = "fppV\u0015;fpg\n\u00194|;g\u0014\u0019!{J3LN";
        objectArray[8] = "\u001bE\u0019D\u000f\b\u0007_\u001b\u0018\u0015\u001c\u0017\\P\t\u0012\u000f\u0011\u0019\r\u000f\t\t\u001dY\u0019D.\u0018\u0000C\u0017\u0004\u001a";
        objectArray[9] = "4+nbB~(1l>Xj82'/\\b>7}bQ{2wh/Sn(*f>C%+8j'U\u007fu\u0010D%Hb5\nl>Fn);f9^o\u000e*l\u0005Dn6\u0016g\u001cQh0<}";
        objectArray[10] = "\u0003t\u001c8\u000fF\u0003t\u000bd\u0003I\u0019?\u000bz\u0003\\\u001eNY$T\u0017";
        objectArray[11] = Void.TYPE;
        AirPlace.k[11] = "java/lang/Void";
        objectArray[12] = "1FziAr1Fm5M}+\rm+Mh,|<\u007f\u0018-{@b&_h\u0000\u00116s\u001b";
        objectArray[13] = "l+*M%Tp1(\u0011?@`2c\u0000;Hf79M6Qjw(\u00152Ow*c\r2Ut6?\bydu<#\u0017\u0007@`2(\u0017";
        objectArray[14] = "qt^7FYqtIkJVk?IuJClN\u0018,\u0012\u0006";
        objectArray[15] = "l\u007fTaA\u0016l\u007fC=M\u0019v4C#M\fqE\u0012y\u0014O";
        objectArray[16] = "*BGn\u0019\u001f*BP2\u0015\u00100\tP,\u0015\u00057x\u0005sL";
        objectArray[17] = "\u001cj8G/e\u0017e)\bCf\u0019g+Go";
        objectArray[18] = "y\u001b*\u001avoe\u0001(Fl{u\u0002cWhss\u00079\u001amwf\u0005c\u017a";
        objectArray[19] = "S\u0019";
        objectArray[20] = "b1!6 [~+#j:On(h{>Gh-26\u0414";
        objectArray[21] = "NkHI\bbNk_\u0015\u0004mT _\u000b\u0004xSQ\u000eTP;";
        objectArray[22] = ";|\u0011K0S;|\u0006\u0017<\\!7\u0006\t<I&FSVi";
        objectArray[23] = "S*G\u001d,pO0EA6d_3\u000eP2lY6T\u001d7hL4\u000e\u01a3";
        objectArray[24] = "5\u000blj@m@+geQ\"=3tbXkU";
        objectArray[25] = "c$&=u%\u007f>$ao1o=oph\"ix$eb>xx5jw5\"\u00137vi$";
        objectArray[26] = "l\u0015-\f\r1p\u000f/P\u0017%`\fdA\u00106fI/T\u001a*wI9V\u001e#fI\u0019V\u001e#f";
        objectArray[27] = "\u001a)0eI`\u0011&!*4u\u0003<#i";
        objectArray[28] = "\u001bg8Rr.\u001bg/\u000e~!\u0001,/\u0010~4\u0006]~D'r";
        objectArray[29] = "C\u007f\rVf(_e\u000f\n|<OfD\u001b{/I#\u0019\u001d`)Ec\rVV2Ca\u000f\u0019z\u000eIy\u001e\u0011z:";
        objectArray[30] = Integer.TYPE;
        AirPlace.k[30] = "java/lang/Integer";
        objectArray[31] = "sp\"M)psp5\u0011%\u007fi;5\u000f%jnJeZr,";
        objectArray[32] = "\u0019\"x\u001c@X\u00058z@ZL\u0015;1Q^D\u0013>k\u001cS]\u001f~X^]O\u0017<l";
        objectArray[33] = "lF\t|Zip\\\u000b @}`_@1Gnf\u001a\u001b&App\u001a>3An";
        objectArray[34] = "\u0015j2\u0006\bi\u001ee#Iuq\rb*\u0000";
        objectArray[35] = "Y\f#\u0014J%E\u0016!HP1U\u0015jYT9S\u00100\u0014Y _P7_L$_\u0010#\u0014{?Z\u00116i]$B\u0017*]";
        objectArray[36] = "\u0002\u0010ZE3d+)F_181=V\\z)6.P\u0019'/-(\\Y3d\n9AC=$>g";
        objectArray[37] = "X&DY]ME3\u001c{\u001c@]5";
        objectArray[38] = "\u0019Z\u0013kRL\u0005@\u00117HX\u0015CZ&OK\u0013\u0006\u00113EW\u0002\u0006=\u0000V\\\u0018\\60S";
        objectArray[39] = "<ix]\b\u001c sz\u0001\u0012\b0p1\u0010\u0016\u00006uk]\u001b\u0019:5M\u0006\t\u00016iW\u0012\u0019\u0002\u0012KV";
        objectArray[40] = "B>\u0014V\t9^$\u0016\n\u0013-N']\u001b\u0017%H\"\u0007V\u001a<Db\u0015\u001d\u001a8X>\u0016V\u0016#I9\u001f\u001dU\u0001B(\u0006\u0014\u001e\u000fL8\u0016\u001f\u0014>T";
        objectArray[41] = "\u0004D\fO]s\u0018^\u000e\u0013Gg\b]E\u0002Co\u000eX\u001fONv\u0002\u0018\r\u0004Nr\u001eD\u000eOBi\u000fC\u0007\u0004\u0001K\u0004R\u001e\rJ";
        objectArray[42] = "dAY3u\u001aMxE)wFWlU*<WP\u007fSoaQKy_/u\u001alhB5{ZX6";
        objectArray[43] = "w\u0014r(;)k\u000ept!={\r;e&.}H`r 0kHVi%3j3ao%/";
        objectArray[44] = "g/E<lD{5G`vPk6\fqrXm3V<\u007fAasDw\u007fE}/G<}^e0C|z\u001fi/E<N]i$G`LTn8PwpRm";
        objectArray[45] = "\u001dAi\u000f9Z\u001dA~S5U\u0007\n~M5@\u0000{/\u0012m\u0017\u0010H|R'lA\u0010-";
        objectArray[46] = "\u0013z0T\"\u0002\u0013z'\b.\r\t1'\u0016.\u0018\u000e@wCzR";
        objectArray[47] = "RKR\u00000\u0003LCHOx\u0003VIP\bq\u0018\u0016zV\u0004z\u001f[KP\u0004";
        objectArray[48] = "$\"wH\u001dV$\"`\u0014\u0011Y>i`\n\u0011L9\u00182QI\u0006";
        objectArray[49] = "SXq\u0004#yOBsX9m_A8I=eYDb\u00048aLF8\u028e";
        objectArray[50] = "c[~I\u0006\u0019\u007fA|\u0015\u001c\roB7\u0004\u001b\u001ei\u0007j\u0002\u0000\u0018eG~I:\u0019aK|\u0015'\tx]p\t\u0013";
        objectArray[51] = Float.TYPE;
        AirPlace.k[51] = "java/lang/Float";
        objectArray[52] = "(?\u0010]&\u0017(?\u0007\u0001*\u00182t\u0007\u001f*\r5\u0005VGx";
        objectArray[53] = Double.TYPE;
        AirPlace.k[53] = "java/lang/Double";
        objectArray[54] = "F:{&NFF:lzBI\\qldB\\[\u0000<1\u0016\u0016\f<ciP\\wm;:";
        objectArray[55] = "\u001f\u0005\u000f9\u007f]\u001f\u0005\u0018esR\u0005N\u0018{sG\u0002?I$+";
        objectArray[56] = "\u000bj\u0019$\u001b\u007f\u000bj\u000ex\u0017p\u0011!\u000ef\u0017e\u0016P\\=O$";
        objectArray[57] = "<48v\u0005M<4/*\tB&\u007f/4\tW!\u000e\u007fa]\u001dv2 9\u001bW\rbunX";
        objectArray[58] = "Q'hf\u000bMM=j:\u0011Y]>!+\u0015Q[;{f\u0010UN9!-\u000f]P!|f\u001eYS0!\u01d4";
        objectArray[59] = "-\u0001y!\u001b$1\u001b{}\u00010!\u00180l\u00058'\u001dj!\b!+]k{\u0000=1]Nc\b('\u0001K{\u0000=1";
        objectArray[60] = "\"M#F?O>W!\u001a%[.Tj\u000b!S(Q0F,J$\u0011\"\r,N8M!F U)J(\rcn\"X#\u0004([/S!%\"^8S!";
        objectArray[61] = "\u0002~\u0002o\u0004(\tq\u0013 l(\u0007~\u0000";
        objectArray[62] = "\u0017-A6LM\u0017-Vj@B\rfVt@W\n\u0017\u0004*\u0017\u001d";
        objectArray[63] = ")(oK\u000e\u001d)(x\u0017\u0002\u00123cx\t\u0002\u00074\u0012*WUMc.w\u0004\u0010\u0007\u0018t#SS";
        objectArray[64] = "W\u0000\n],ZK\u001a\b\u00016N[\u0019C\u00102F]\u001c\u0019]?_Q\\\u001f\u00160K]\u0000C:\fJV\u0016\b\u0001;]\u000b6";
        objectArray[65] = " v/\u0017a0 v8Km?:=8Um*=Lo\f4n";
        objectArray[66] = "3o\u00138u\u0018/u\u0011do\f?vZuk\u00049s\u00008f\u001d53\u0011`b\u0003(nZdb\u00038x\u00068B\u001b9s\u0000Db\u00038x\u0006%C";
        objectArray[67] = "<%y\u001bQs1.(p\u03b9\u00178{8\u001d\\-;l-\u0002";
        objectArray[68] = "n!?\u00053\u0011c*nngu0j7\riHmpc\u000b\u000eLy*d\t3\u0011c~bn";
        objectArray[69] = ">X\\h1=y\fF+[0}\u0014R~ ]?R\u0006%0?8\u0007^|[d5S[+7lc\u0005G\u001a";
        objectArray[70] = "gE\u0019G\u0016\u0010;FC\u0012pI6Px\u0005\u001a{7@_\u0019\u0016O!<_\u0001\u0000La\u0005B\u0012M\u0011Z\f\u001a\u0013\u0014YjAL\u001c\r ";
        objectArray[71] = "pc#%)r;hd,xJ$55G)s\"7 wd%-.Y";
        objectArray[72] = "MJ\u001f1VDR\u000f\u0010-4EE\f\u001d-Xw\u0011OBz\u000f V\u001e\u0005/T\u001e\u0010N\u0007 4";
        objectArray[73] = "\r~\u0007pd^\u0005/J`[\u01f5`?PpeU\u0005\"[%?;\u0010p^ee][<Vi[^Z\"A{?A\u001f-]\u0019";
        objectArray[74] = ".\u0010$1B\u0013r\u0013~d$L~\u0015@g@^~i%5\u0019\u001cx\u000b\"`AE\u0013";
        objectArray[75] = "?<(\u0019i/k1eC\u000e-l#\u001a\u0014h:\u0001`b\u0011qg9:6\u0003>V1f1\u0019wf|0>\u0000\u000e";
        objectArray[76] = "\r\bm377\u0000\u0003<XFS\r\bm377\u0000\u0003<";
        objectArray[77] = "8d\f\u000f\n >4F]`'h%\u001c\u0001\f\u0015;aCW`2k9\u0006\u000b\u0001(=;Af";
        objectArray[78] = "}g\u0010\u0000N\u001c7'I\t/H,{\u0017\u0002x\u001fw'M_/\u0016<u\u001d\u000f\u0015\\|,\u0014";
        objectArray[79] = "\u001e\u0004+]\\\u000f\u0018Ta\u000f6\bNE;SZ:\u001e\t`\n6\u001fYS7WQ\u0006XZ'4\u000fUD\u0001;DF\fG\u0000%4";
        objectArray[80] = "^}hb\u0001)\u0011</!a|\u0002<J3\np\u0002<\u0012k\u001b,\f<(?]m\u0017@";
        objectArray[81] = "h\u0007.\u0004\u001c\u0003p\u00036Vp\u0003b\u0018\u000f\u000e\u0014\u0011b>\u001e-p\b0T \u0001\u001d\u000emYkg";
        objectArray[82] = "-K\u0019\u0002;L @Hik(/JC\u0012dL0\u000fL\u000e";
        objectArray[83] = "@*\rjY4\u0005fZx(c\u001d:\u0002w\u007f4BgY\u001bBfM%\u0005vY7\u00075";
        objectArray[84] = "\u0014,M\n+\u0014\u000e3T\u0019\u0011\u0006\u0003?d\u001a|\u000f\u0012\tT\u001f\u0011\u0010\u0000x@\u0004o\nSxFd";
        objectArray[85] = "(j1k\u001ec.:{9tdx+!e\u0018V(g{2tso=-a\u0013jn4=\u0002M9ro!r\u0004`qn?\u0002";
        objectArray[86] = "\u001841-N\u000bQm2,P{Da*uI\u0017v5n.\u0017{\u00185o/\u0010\u0017Mp6y\u0015{\u00185o/\u0010\u0017Mp6y\u0015{\u00185o/\u0010\u0017Mp6y\u0015{\u001841-N\u000bQm2,P{";
        objectArray[87] = "\u001d\fxM\u0000c\u0011\u00178\r<d\u0011\u0002f\u001aUh(\ff\nQ\u000eOT8\u0017\rbG\u0002n\u000b<";
        objectArray[88] = "\u001e}O2.\u001fW$L30oI$En\"8\u001e~\u00153NV\u001e|\u00124\"\u0003[%D1";
        objectArray[89] = "\\\u001e\u007fbAt\u0019R(p0#\u0001\u000ep\u007fgt_])\u0013\tw\t\u000e(\"\f4\u000e\u0012k";
        objectArray[90] = "r\u001c\u00105F@)EH>P%$\u0018V\u000bYC'\u0018P<N%rEP3\u0004\u001d9N\u0017:U%";
        objectArray[91] = "\u0010\u000e6\u0003\"8\u0018_{\u0013\u001d\u0415}\n:\ro7\u001dMn\u0017,]\u0010K2\u0017ga\u0019\u000beQ\u001ddL\nk[ql\u001a\\wj";
        objectArray[92] = "1Gy:\u0006y`Oxy\u007fx2_!c\u0013Jb\u0019~4@\u001dnY~g\u0003':\u001f?|\u007f-fH%}O`0G<\u0004";
        objectArray[93] = "/\u0006!\u0017\u007f^uH#\u0014@\u0001\"\bDS)\u0001\"t~E;\u00023H}\u0012:VO";
        objectArray[94] = ") Kd\u007f\u0013stY+NEwuCw\u0019\u0016&!\u001f\u001bq\u0013zg\u0016#+Gh(";
        objectArray[95] = "[0\u0004P7-RpS\u0016M\u007fW&YA\u001a(\u000fs\u0006\u0016M|Mr@Wqu\r%\u0006";
        objectArray[96] = "6`WU\\R\u007f9TTB\"a9]\tPu6c\rW<\u001b6a\nSPNs8\\V";
        objectArray[97] = "\u0012\u0010M\u0007\u000fkII\u0015\f\u0019\u000eD\u0014\u000b&\u0014rQ\u0018\u00078\u0001g@\u001awZLaWD\n\n\u001d?\u0012\u0015w";
        objectArray[98] = "\u0010|x\\\u0006^\u001cg8\u001c:M\u0012q\u007f\u000b}]{,3\\Z\u0002\u0017$e\nF3\u0010|x\\\u0006^\u001cg8\u001c:";
        objectArray[99] = "0}i(8Qw)skR_k!j6\u0005\b2}>bR\u000b;+|02Lo1?";
        objectArray[100] = "9W\f=-!:\u0000\riQz\"Q\u001678yXYHa {5_\u0015lk\u001d";
        objectArray[101] = "O%FP\u0000J\u001a\u007f\u001b\\\u0013(\u0018{H\u0005\u001e\u007fK*\u001c[r\u0011IcE\u001a\u001f\u0010JpE\u0003";
        objectArray[102] = "\u000bk\n+8\u0007Q?\u0018d\tQU>\u00028^\u0002\u0004kVT6\u0007X,WllSJc";
        objectArray[103] = "[f'v\u0018TR *+_e\u0442Z80\f\t\u0001=!1\u0005\u0019b";
        objectArray[104] = "\u00041X?\u0004T\ri]-K+RaE\u0005\u001eLVoc\"\u0013@]\f\u0000vC\u0011\u0003`U3\u001aG\u0006\f";
        objectArray[105] = "\u0013\u0013^ZE$\u001e\u0018\u000f1\u0220@\u0011\u0012\u0004J\u001a$\u000eW\u000bV";
        objectArray[106] = ")\u001dG\u001cTc \u0018K\u0011E\u0007~GA\u0012BYyG[\u0016>ujIJ\u0018Ylk@Z{";
        objectArray[107] = "/\\;MD_&XzN9\u0002 @\"HU0t\u0006\u007f\u0013\u0002g(\u0006 T[\u00037C/H9";
        objectArray[108] = "3F's=8i\u00125<\fmu\u0003\"hw\u00007Ev3gb0\u0010.j\f9=D+=`1k\u00127\f";
        objectArray[109] = "Hf{\u0007F/\na2\u001f||5y5\r\u00032\u000e.e\u000b\u0001PR!e\u001d\u001ek\u0005qc\u001f|";
        objectArray[110] = "^\u000ebkV\u0004X\u000ftk+\u00158W%=T[\u0003\u0000u;V9_\u000fu-I\u0002\b_s/+";
        objectArray[111] = "/~#\rI+\"urf\u01a3O/&d\u0005\u0018 7\"|W";
        objectArray[112] = "/\\\u0001pn8\"WP\u001b\u03bf\\s\u001dXg/fp\u001f\u0004v";
        objectArray[113] = "\u0006yXzX\u0016C5\u000fh)A[iWg~\u0016\u0005>\u000f\u000b\u0014\u0012JmYi\u0012B\u0000?";
        objectArray[114] = "v\u0012\u001d~\n\u001c:\u001aA|6\u04f3\u0007\rY R\tf\u0005\u001avL";
        objectArray[115] = "ueE\u001e\u0019\u0007o6E\u0018y\u0002qa\u0005\u001c\u0003\u0018ff~LBD3`\u001cK\u0017\u001cj\u000bNN\u0012\u001du;\u0003\u0018\u001d\u0004\f";
        objectArray[116] = "dhgvidic6\u001d\u04e5\u0000:be}el243a";
        objectArray[117] = "y xi<\u0015sue+\\O~d~>0}/%\"f`**)$9mF\"\u007fr%\\";
        objectArray[118] = "\u001160\u0016l3D(5AW\u00b4z mR-/\u001f,2T5";
        objectArray[119] = "\u001c\u0005\u0019oY]\u001aZ\u001a#g[\n\bFh\u001bL\u001d<Jo\u001b@\u0001\b\\\u0013\u001bX\u0017\u000b\u001c*\u0006KZV'#^J\u0003\u001e\u0017n\bE\u001ag";
        objectArray[120] = "&v~a(I`&|nH\u00199ubh\u001fNc#=\u00046\u0019 }f:pI\"r";
        objectArray[121] = "$h\u0016u\u001d5m1\u0015t\u0003Es1\u001c)\u0011\u0012$kLu}|$iKs\u0011)a0\u001dv";
        objectArray[122] = "`}\u000e\u00165,;*RI+J7%\u0003H<\u001d`\u007fR\u0013Ps`$TI6(7x\u000bW";
        objectArray[123] = "q\u0012V\u0015\u001f3:\u0019\u0011\u001cN\u000b$XE\bel8\"\u0016FHy\"BQ\u0012R:H\u001b\u001dMO:$\u0013K\u001bS\u000bq\u0013\u0016\u0017\u001egyE@\u000b/ow\u0012]\u0011Bi*\u001f\u0016w\u001f2#FUGRd,_,";
        objectArray[124] = "\u0013rV$\u0017w_z\n&+\u0174bm\u0005 \u00122\u001b!\r|\u0010";
        objectArray[125] = "Cln|nxY:l;\u0003|^~naoN\f367\u0003 \bok?<#Ch`y\u0003";
        objectArray[126] = "|it'J\u0010g8>7)\u0018{~%2E*&9\u007fm)G'e7?I\u0000s\u007ftUCEp2%jI\u0010mpE";
        objectArray[127] = "TW\"uE'\u0013\u000386/\"\u0003\u001a%`C\u0010W^}6\u0014G\u0003\u001d|zU{\n]+</}_\u00017mO:\u000b\u001bt\u0007";
        objectArray[128] = "8HA\u0012h\"+O\u001f\u0005\u0004\u02e0W\u001a\u001a\u0018oe)M\u001a\u0000iX";
        objectArray[129] = "(DO@#\u0014+T\u0012\u0001R\u001a4DU\u00164\r\u0015_J\u0016\u0017\u0010-ZN\u0000RJ3_S\u0007hI1\u0003B{";
        objectArray[130] = "x.\u000bE\b]}m\fYKl$y\u001eHS\u0000\u0016-]\u0017\u0004WAj\fPQ\f\u007f,\\R^l";
        objectArray[131] = ">exIv]un?@'em8mJ e>dmW{\u0018n53\u0012*e7liO?Uz:fVF";
        objectArray[132] = "B\u0001\u0005&\"=K\u0005D%_`M\u001d\u001c#3R\u0019[Axa\u0005\u001fY\u0010;n=E\r\u0002t_";
        objectArray[133] = "6KtQ;Zw\u0015w\u0000Ud\u000f1P'UBt\b7\u00044\u0003*\u000bf";
        objectArray[134] = "P`\u0005\u0014+\u0003]kT\u007f\u01b1gT>D\u0012&]W)Q\r";
        objectArray[135] = "-u}\u0007\u0011q20r\u001bsp%3\u007f\u001b\u001fBqp LK\u0015%4&\u0001\t),tqGs";
        objectArray[136] = "\rXqXnP\u000b\b;\n\u0004\\Q\be]S\t\u0001Y=1jV\b[xU;^\t\u0018";
        objectArray[137] = "\u0001|vx7|\u0007,<*]{Q=fv1I\u0002y:.]nR!||<t\u0004#;\u0011";
        objectArray[138] = "\u001e.Ll\u007fgBu^x.\u001fItBp)H\u001e*\u0012)t\u001f\u001e.Ll\u007fgBu^x.";
        objectArray[139] = "R.!DdXI}(\b]8n\u001f\tu]\u001cB)0\u0000b\u0007\u0011 |";
        objectArray[140] = "\u00076\u0007 jf\u0003f\u000b3(\u0003_p'8|lZf\u0017_*2\u0004kJ3\"dRw{";
        objectArray[141] = "\u001esC%\u0005Z\u0013x\u0012Nf>Fp\u00171\t\u0006\u001c$\u0005~";
        objectArray[142] = "-Lc^\nz3\u000ev\ne=*\u0018}K\u001d(*\u001c}[\u0014A)Jc\u000b\u000b h\u0014`Ze%oAjV\b#2L!0\u001cz(JuQ]$+\u001b\u001b";
        objectArray[143] = "I\u00137\u001cXcVV8\u0000:bAU5\u0000VP\u0015\u0016jX\u0005\u0007\u0016\u00182\u0015PgQL(V:";
        Object[] objectArray2 = objectArray;
        objectArray[144] = "\u000b\u001a\r\\\u0005?\u000b\u0012T\u001cy*\u0005xX\u0019\u0012>\u001fA\u001dUE,";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AirPlace.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AirPlace.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AirPlace.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AirPlace.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AirPlace.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AirPlace.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AirPlace.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AirPlace.o(clazz3, string2, clazz2)) != null) {
                    AirPlace.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AirPlace.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AirPlace.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AirPlace.D(313551015738143L, 0L);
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
        Method method = AirPlace.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AirPlace.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AirPlace.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = AirPlace.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AirPlace.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AirPlace.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AirPlace.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AirPlace.D(313551015738143L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AirPlace.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AirPlace.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AirPlace.D(313551015738143L, 0L);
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
            if (c == '\u00de' || c == 'J' || c == '\u00db' || c == '\u00cb') {
                field = AirPlace.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AirPlace.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AirPlace.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AirPlace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AirPlace.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AirPlace.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

