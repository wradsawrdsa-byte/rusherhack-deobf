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
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_2190;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$245;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class SelfBlock
extends ToggleableModule {
    private final EnumSetting<Rusherhack$245> field93;
    private long field503;
    private final BooleanSetting invoke54;
    private final BooleanSetting field26;
    private boolean field635;
    private final BooleanSetting invoke101;
    private final BooleanSetting L;
    private final BooleanSetting invoke112;
    private final BooleanSetting field604;
    private class_2338 string89;
    private final BooleanSetting string24;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    @Override
    public void onDisable() {
        long l = a ^ 0x781B76A93C1CL;
        this.field635 = 3 >> 2;
    }

    @Subscribe
    private void method48(EventPacket$Receive object) {
        long l = a ^ 0x6A4A6C6FF4CCL;
        SelfBlock module_B604C7 = object2;
        Object object2 = object;
        object = module_B604C7;
        try {
            if (((EventPacket)object2).getPacket() instanceof class_2708) {
                ((ToggleableModule)object).toggle();
            }
        }
        catch (class_151 class_1512) {
            throw SelfBlock.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke131(EventUpdate eventUpdate) {
        block30: {
            SelfBlock module_B604C7;
            int n;
            block35: {
                long l;
                block36: {
                    int n2;
                    SelfBlock module_B604C72;
                    String[] stringArray;
                    block33: {
                        Object object;
                        block37: {
                            block32: {
                                class_1792 class_17922;
                                block31: {
                                    class_1792 class_17923;
                                    long l2;
                                    long l3;
                                    block29: {
                                        block27: {
                                            block28: {
                                                l3 = a ^ 0x7F25E7E52517L;
                                                stringArray = FastBreak.field328();
                                                module_B604C72 = this;
                                                try {
                                                    try {
                                                        long l2 = System.currentTimeMillis() - module_B604C72.field503 - j;
                                                        l2 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                                                        if (stringArray == null) break block27;
                                                        if (l2 < 0) break block28;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw SelfBlock.a(class_1512);
                                                    }
                                                    SelfBlock module_B604C73 = module_B604C72;
                                                    long unused1 = 0x4477A6C11C97B3A7L ^ l3;
                                                    module_B604C73.sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)"n{Ww^2UgN3"))));
                                                    module_B604C73.toggle();
                                                    return;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw SelfBlock.a(class_1513);
                                                }
                                            }
                                            l2 = (long)((Rusherhack$245)((Object)module_B604C72.field93.getValue())).equals((Object)Rusherhack$245.NORMAL);
                                        }
                                        try {
                                            try {
                                                if (stringArray == null) break block29;
                                                if (l2 == false) break block30;
                                            }
                                            catch (class_151 class_1514) {
                                                throw SelfBlock.a(class_1514);
                                            }
                                            l2 = module_B604C72.invoke99();
                                        }
                                        catch (class_151 class_1515) {
                                            throw SelfBlock.a(class_1515);
                                        }
                                    }
                                    l = l2;
                                    try {
                                        if (l2 == -1) {
                                            SelfBlock module_B604C74 = module_B604C72;
                                            long unused2 = 0x57CE7D7A6104130BL ^ l3;
                                            module_B604C74.sendNotification(NotificationType.INFO, (String)((Object)((NotificationType)((Object)"You do not have any blocks in your hotbar!"))));
                                            module_B604C74.toggle();
                                            return;
                                        }
                                    }
                                    catch (class_151 class_1516) {
                                        throw SelfBlock.a(class_1516);
                                    }
                                    class_17922 = class_17923 = Globals.mc.field_1724.field_7498.method_7611((int)l).method_7677().method_7909();
                                    try {
                                        try {
                                            if (stringArray == null) break block31;
                                            if (!(class_17922 instanceof class_1747)) break block32;
                                        }
                                        catch (class_151 class_1517) {
                                            throw SelfBlock.a(class_1517);
                                        }
                                        class_17922 = class_17923;
                                    }
                                    catch (class_151 class_1518) {
                                        throw SelfBlock.a(class_1518);
                                    }
                                }
                                object = this = ((class_1747)class_17922).method_7711().method_9564().method_26220(Globals.mc.field_1687, (class_2338)((Object)((class_1922)((Object)module_B604C72.string89))));
                                break block37;
                            }
                            object = this = class_259.method_1077();
                        }
                        try {
                            block34: {
                                try {
                                    try {
                                        try {
                                            n2 = ((class_265)object).method_1110();
                                            if (stringArray == null) break block33;
                                            if (n2 != 0) break block34;
                                        }
                                        catch (class_151 class_1519) {
                                            throw SelfBlock.a(class_1519);
                                        }
                                        n2 = Globals.mc.field_1687.method_18026(((class_265)this).method_1107().method_996(module_B604C72.string89)) ? 1 : 0;
                                        if (stringArray == null) break block33;
                                    }
                                    catch (class_151 class_15110) {
                                        throw SelfBlock.a(class_15110);
                                    }
                                    if (n2 == 0) break block30;
                                }
                                catch (class_151 class_15111) {
                                    throw SelfBlock.a(class_15111);
                                }
                            }
                            n2 = module_B604C72.field635;
                        }
                        catch (class_151 class_15112) {
                            throw SelfBlock.a(class_15112);
                        }
                    }
                    try {
                        try {
                            n = n2;
                            module_B604C7 = module_B604C72;
                            if (stringArray == null) break block35;
                            if (n != 0) break block36;
                        }
                        catch (class_151 class_15113) {
                            throw SelfBlock.a(class_15113);
                        }
                        module_B604C7.field635 = 5 >> 2;
                        return;
                    }
                    catch (class_151 class_15114) {
                        throw SelfBlock.a(class_15114);
                    }
                }
                n = l;
            }
            module_B604C7.invoke32(n, (3 ^ 3) != 0);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private class_243 field637() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public SelfBlock() {
        super("SelfBlock", "Glitches you inside of a block", ModuleCategory.WORLD);
        long l = a ^ 0x2D324AA421B7L;
        SelfBlock module_B604C7 = this;
        long unused0 = 0x5C265A777072C983L ^ l;
        long unused1 = 0x3426ABEA76E6D36FL ^ l;
        SelfBlock module_B604C72 = this;
        long unused2 = 0x70D47AEBA73FADE6L ^ l;
        this.field93 = new EnumSetting<Rusherhack$245>("w}^w", Rusherhack$245.INSTANT);
        SelfBlock module_B604C73 = this;
        long unused3 = 0x768AE0586BA2B910L ^ l;
        module_B604C72.invoke112 = new BooleanSetting("InsideCheck", (2 ^ 3) != 0);
        SelfBlock module_B604C74 = this;
        long unused4 = 0x8ED9482D3B19AD7L ^ l;
        this.L = new BooleanSetting("h}NsNw", 3 >> 1);
        SelfBlock module_B604C75 = this;
        long unused5 = 0x1DC963114F81AFFDL ^ l;
        this.string24 = new BooleanSetting("Center", (3 & 4) != 0);
        SelfBlock module_B604C76 = this;
        long unused6 = 0x2A0D4D9C9A6B7A95L ^ l;
        this.field26 = new BooleanSetting("u|Vk", (2 ^ 3) != 0);
        SelfBlock module_B604C77 = this;
        long unused7 = 0x50F48D4A1DFB6267L ^ l;
        this.field604 = new BooleanSetting("Obsidian", 3 >> 1);
        SelfBlock module_B604C78 = this;
        long unused8 = 0x5815BE43A6DA77FFL ^ l;
        this.invoke101 = new BooleanSetting("WTv_`yz_aNa", 5 >> 2);
        SelfBlock module_B604C79 = this;
        long unused9 = 0x753DD7B9B2D74C4CL ^ l;
        this.invoke54 = new BooleanSetting("Skulls", (4 ^ 5) != 0);
        this.field503 = System.currentTimeMillis();
        this.string89 = class_2338.field_10980;
        module_B604C7.field635 = 5 >> 3;
        module_B604C7.setNotify(3 >> 2);
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.field604;
        settingArray[2 ^ 3] = this.invoke101;
        settingArray[2] = this.invoke54;
        SelfBlock.e("\u00cd", (Object)module_B604C7.field26, (Object)settingArray, (long)-2594592486117248901L, (long)l);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[2 & 5] = this.invoke112;
        settingArray2[5 >> 2] = this.L;
        settingArray2[2] = this.string24;
        settingArray2[3] = this.field26;
        SelfBlock.e("\u00cd", (Object)this, (Object)settingArray2, (long)-2598737873521700918L, (long)l);
    }

    private void invoke32(int n, boolean bl) {
        SelfBlock module_B604C7;
        int n2;
        class_1268 class_12682;
        SelfBlock module_B604C72;
        long l;
        block19: {
            block18: {
                boolean bl2;
                block17: {
                    class_1268 class_12683;
                    l = a ^ 0x16C0D835379EL;
                    String[] stringArray = FastBreak.field328();
                    int n3 = n;
                    module_B604C72 = this;
                    try {
                        if (n3 < 45) {
                            class_12683 = class_1268.field_5808;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw SelfBlock.a(class_1512);
                    }
                    class_12683 = class_1268.field_5810;
                    class_12682 = class_12683;
                    n2 = InventoryUtils.getSelectedHotbarSlot();
                    try {
                        if (class_12682 == class_1268.field_5808) {
                            InventoryUtils.setHotbarSlot(n3 - 36);
                        }
                    }
                    catch (class_151 class_1513) {
                        throw SelfBlock.a(class_1513);
                    }
                    try {
                        try {
                            try {
                                bl2 = bl;
                                if (stringArray == null) break block17;
                                if (bl2) break block18;
                            }
                            catch (class_151 class_1514) {
                                throw SelfBlock.a(class_1514);
                            }
                            module_B604C7 = module_B604C72;
                            if (stringArray != null) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1515) {
                            throw SelfBlock.a(class_1515);
                        }
                        bl2 = (Boolean)module_B604C7.L.getValue();
                    }
                    catch (class_151 class_1516) {
                        throw SelfBlock.a(class_1516);
                    }
                }
                try {
                    if (bl2) {
                        SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3604408423451944053L, (long)l), (Object)new class_2828.class_2831((float)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3604120726960116790L, (long)l), 90.0f, (boolean)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3618231921309811750L, (long)l), (boolean)SelfBlock.e("F", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3619904657705595342L, (long)l)), (long)-3617589220047299627L, (long)l);
                    }
                }
                catch (class_151 class_1517) {
                    throw SelfBlock.a(class_1517);
                }
            }
            module_B604C7 = module_B604C72;
        }
        Object object = module_B604C7.string89.method_10074();
        SelfBlock.e("G", (Object)new class_3965(GlobalsImpl11.method51((class_2338)object, (class_2350)((Object)((class_2338)((Object)class_2350.field_11036)))), class_2350.field_11036, (class_2338)object, (2 & 5) != 0), (Object)((Object)class_12682), (boolean)(3 >> 1), (long)-3616715640686407558L, (long)l);
        InventoryUtils.setHotbarSlot(n2);
        object = module_B604C72.field637();
        SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3604408423451944053L, (long)l), (Object)new class_2828.class_2829(((class_243)object).field_1352, ((class_243)object).field_1351, ((class_243)object).field_1350, (3 ^ 3) != 0, (boolean)SelfBlock.e("F", (Object)SelfBlock.e("F", (Object)Globals.mc, (long)-3619696580635271297L, (long)l), (long)-3619904657705595342L, (long)l)), (long)-3617589220047299627L, (long)l);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void onEnable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [36[DOLOOP]], but top level block is 12[TRYBLOCK]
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

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int invoke99() {
        Object object2;
        CallSite callSite;
        long l;
        block34: {
            block33: {
                CallSite callSite2;
                block25: {
                    block26: {
                        CallSite callSite3;
                        block32: {
                            int n;
                            SelfBlock module_B604C7;
                            block29: {
                                block31: {
                                    CallSite callSite4;
                                    block30: {
                                        block27: {
                                            CallSite callSite5;
                                            block28: {
                                                l = a ^ 0x6C4B91F0D22EL;
                                                module_B604C7 = this;
                                                int n2 = -1;
                                                callSite = SelfBlock.e("G", (long)2902609955416930291L, (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            callSite2 = SelfBlock.e("\u00cd", (Object)((Boolean)((Object)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)module_B604C7, (long)2917776126944934830L, (long)l), (long)2911541071936498762L, (long)l))), (long)2916640623351968032L, (long)l);
                                                            if (callSite == null) break block25;
                                                            if (callSite2 == false) break block26;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw SelfBlock.e("G", (Object)class_1512, (long)2918183986913273564L, (long)l);
                                                        }
                                                        object2 = SelfBlock.e("\u00cd", (Object)((Boolean)((Object)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)module_B604C7, (long)2915191858108613814L, (long)l), (long)2911541071936498762L, (long)l))), (long)2916640623351968032L, (long)l);
                                                        if (callSite == null) break block27;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw SelfBlock.e("G", (Object)class_1513, (long)2918183986913273564L, (long)l);
                                                    }
                                                    if (object2 != false) {
                                                    }
                                                    break block28;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw SelfBlock.e("G", (Object)class_1514, (long)2918183986913273564L, (long)l);
                                                }
                                                boolean bl = 3 & 5;
                                                callSite5 = SelfBlock.e("G", (Object)SelfBlock.e("\u00ef", (long)2917070825471167969L, (long)l), (boolean)bl, (boolean)bl, (long)2911466717809478370L, (long)l);
                                            }
                                            object2 = callSite5;
                                        }
                                        try {
                                            try {
                                                try {
                                                    n = -1;
                                                    if (callSite == null) break block29;
                                                    if (object2 != n) break block30;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw SelfBlock.e("G", (Object)class_1515, (long)2918183986913273564L, (long)l);
                                                }
                                                object2 = SelfBlock.e("\u00cd", (Object)((Boolean)((Object)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)module_B604C7, (long)2914354512634928257L, (long)l), (long)2911541071936498762L, (long)l))), (long)2916640623351968032L, (long)l);
                                                if (callSite == null) break block31;
                                            }
                                            catch (class_151 class_1516) {
                                                throw SelfBlock.e("G", (Object)class_1516, (long)2918183986913273564L, (long)l);
                                            }
                                            if (object2 != false) {
                                            }
                                            break block30;
                                        }
                                        catch (class_151 class_1517) {
                                            throw SelfBlock.e("G", (Object)class_1517, (long)2918183986913273564L, (long)l);
                                        }
                                        boolean bl = 2 ^ 3;
                                        callSite4 = SelfBlock.e("G", (Object)SelfBlock.e("\u00ef", (long)2902788999870507874L, (long)l), (boolean)bl, (boolean)bl, (long)2911466717809478370L, (long)l);
                                    }
                                    object2 = callSite4;
                                }
                                try {
                                    if (callSite == null) break block32;
                                    n = -1;
                                }
                                catch (class_151 class_1518) {
                                    throw SelfBlock.e("G", (Object)class_1518, (long)2918183986913273564L, (long)l);
                                }
                            }
                            try {
                                if (object2 != n) break block33;
                                object2 = SelfBlock.e("\u00cd", (Object)((Boolean)((Object)SelfBlock.e("\u00cd", (Object)SelfBlock.e("F", (Object)module_B604C7, (long)2917686061027661903L, (long)l), (long)2911541071936498762L, (long)l))), (long)2916640623351968032L, (long)l);
                            }
                            catch (class_151 class_1519) {
                                throw SelfBlock.e("G", (Object)class_1519, (long)2918183986913273564L, (long)l);
                            }
                        }
                        try {
                            if (callSite == null) break block34;
                            if (object2 != false) {
                            }
                            break block33;
                        }
                        catch (class_151 class_15110) {
                            throw SelfBlock.e("G", (Object)class_15110, (long)2918183986913273564L, (long)l);
                        }
                        boolean bl = 4 ^ 5;
                        object2 = callSite3 = SelfBlock.e("G", object -> {
                            boolean bl;
                            block10: {
                                block11: {
                                    long l = a ^ 0x2753DAC0E7F6L;
                                    String[] stringArray = FastBreak.field328();
                                    class_1799 class_17992 = object;
                                    object = class_17992.method_7909();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    bl = object instanceof class_1747;
                                                    if (stringArray == null) break block10;
                                                    if (bl) {
                                                    }
                                                    break block11;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw SelfBlock.a(class_1512);
                                                }
                                                bl = ((class_1747)object).method_7711() instanceof class_2190;
                                                if (stringArray == null) break block10;
                                            }
                                            catch (class_151 class_1513) {
                                                throw SelfBlock.a(class_1513);
                                            }
                                            if (bl) {
                                            }
                                            break block11;
                                        }
                                        catch (class_151 class_1514) {
                                            throw SelfBlock.a(class_1514);
                                        }
                                        return (3 & 5) != 0;
                                    }
                                    catch (class_151 class_1515) {
                                        throw SelfBlock.a(class_1515);
                                    }
                                }
                                bl = false;
                            }
                            return bl;
                        }, (boolean)bl, (boolean)bl, (long)2914736616015014434L, (long)l);
                        break block34;
                    }
                    boolean bl = 4 ^ 5;
                    callSite2 = SelfBlock.e("G", class_17992 -> {
                        long l = a ^ 0x453A4245386L;
                        return class_17992.method_7909() instanceof class_1747;
                    }, (boolean)bl, (boolean)bl, (long)2914736616015014434L, (long)l);
                }
                CallSite callSite6 = callSite2;
            }
            object2 = var0_6;
        }
        try {
            Object object3;
            try {
                object3 = 36;
                if (callSite == null) return (int)object2;
                if (object2 >= object3) { Object var0_7; }
                return (int)var0_7;
            }
            catch (class_151 class_15111) {
                throw SelfBlock.e("G", (Object)class_15111, (long)2918183986913273564L, (long)l);
            }
            Object object3 = -1;
            object3 = true;
            return (int)object2;
        }
        catch (class_151 class_15112) {
            throw SelfBlock.e("G", (Object)class_15112, (long)2918183986913273564L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9F7;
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
                throw new RuntimeException("org/rusherhack/client/impl/SelfBlock", exception);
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
            SelfBlock.c[n2] = SelfBlock.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SelfBlock.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/SelfBlock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2AAD;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/SelfBlock", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SelfBlock.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SelfBlock.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/SelfBlock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (SelfBlock.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 26;
            case 2 -> 28;
            case 3 -> 48;
            case 4 -> 33;
            case 5 -> 57;
            case 6 -> 58;
            case 7 -> 53;
            case 8 -> 55;
            case 9 -> 13;
            case 10 -> 46;
            case 11 -> 30;
            case 12 -> 25;
            case 13 -> 61;
            case 14 -> 16;
            case 15 -> 1;
            case 16 -> 37;
            case 17 -> 32;
            case 18 -> 40;
            case 19 -> 5;
            case 20 -> 31;
            case 21 -> 49;
            case 22 -> 11;
            case 23 -> 38;
            case 24 -> 19;
            case 25 -> 4;
            case 26 -> 15;
            case 27 -> 63;
            case 28 -> 10;
            case 29 -> 42;
            case 30 -> 3;
            case 31 -> 22;
            case 32 -> 44;
            case 33 -> 18;
            case 34 -> 6;
            case 35 -> 35;
            case 36 -> 2;
            case 37 -> 24;
            case 38 -> 12;
            case 39 -> 14;
            case 40 -> 7;
            case 41 -> 52;
            case 42 -> 17;
            case 43 -> 50;
            case 44 -> 27;
            case 45 -> 21;
            case 46 -> 9;
            case 47 -> 54;
            case 48 -> 29;
            case 49 -> 45;
            case 50 -> 23;
            case 51 -> 39;
            case 52 -> 47;
            case 53 -> 59;
            case 54 -> 56;
            case 55 -> 20;
            case 56 -> 51;
            case 57 -> 43;
            case 58 -> 60;
            case 59 -> 41;
            case 60 -> 8;
            case 61 -> 36;
            case 62 -> 34;
            default -> 62;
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
        SelfBlock.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u0001\u001bFhpk\u0001\u001bQ4|d\u001bPQ*|q\u001c!\u0005r+";
        objectArray[1] = "3d\u0007\u0019]73d\u0010EQ8)/\u0010[Q-.^A\u0004\u0003f";
        objectArray[2] = "#pmbff#pz>ji9;z j|>J+\u007f87ivu-x|\u0012'*\u007f2";
        objectArray[3] = "\u0004:|T@3\u0018 ~\bZ'\b#5\u0019^/\u000e&oT[+\u001b$5\u013a";
        objectArray[4] = Long.TYPE;
        SelfBlock.l[4] = "java/lang/Long";
        objectArray[5] = Integer.TYPE;
        SelfBlock.l[5] = "java/lang/Integer";
        objectArray[6] = Boolean.TYPE;
        SelfBlock.l[6] = "java/lang/Boolean";
        objectArray[7] = "&jL\u0002_C&j[^SL<![@SY;P\u000b\u001d\u0002";
        objectArray[8] = "/j\u000e%0>3p\fy**#sGh-9%6\u001an6?)v\u000e%\u0011.4l\u0000e%";
        objectArray[9] = "\u007f:.tJZt5?;+T\u007f>;a";
        objectArray[10] = "\u001bSX8\u001e\b\u0010\\Iw}\u0005\u0005Z";
        objectArray[11] = Double.TYPE;
        SelfBlock.l[11] = "java/lang/Double";
        objectArray[12] = "jTa7{-jTvkw\"p\u001fvuw7wn#*.";
        objectArray[13] = Void.TYPE;
        SelfBlock.l[13] = "java/lang/Void";
        objectArray[14] = "=\u000b'\u0012^V6\u00046]2U8\u00064\u0012\u001e";
        objectArray[15] = "\u0000\fY\u0004Zz\u001c\u0016[X@n\f\u0015\u0010IG}\nPMO\\{\u0006\u0010Y\u0004j`\u0000\u0012[KF\\\n\nJCFh";
        objectArray[16] = ",+\"l#Y,+50/V6`5./C1\u0011dtv\u0000";
        objectArray[17] = "`_2]b\u000e`_%\u0001n\u0001z\u0014%\u001fn\u0014}ep@;";
        objectArray[18] = "w!q!iBw!f}eMmjfceXj\u001b7:=\u001d";
        objectArray[19] = "X#}p\u000f.D9\u007f,\u0015:T:4=\u0012)R\u007ft1\t2Q8y?\t2X?4\u0010\u0012/^7s=\u001c/^>t\n\u0004+R";
        objectArray[20] = "t>Da\u0017Sh$F=\rGx'\r,\tO~\"Wa\fKk \r\u01df";
        objectArray[21] = "-n)zGEXN\"uV\n%V1r_CM";
        objectArray[22] = "\f\u000bn\u0011\u00182\u0007\u0004\u007f^e'\u0015\u001e}\u001d";
        objectArray[23] = "%mM!T\u001e9wO}N\n)t\u0004lJ\u0002/q^!G\u001b#1LjG\u001f?mO!K\u0004.jFj\b&%{_cC";
        objectArray[24] = "Pu{~=\b[zj1@\u0010H}cx";
        objectArray[25] = "y:z\u001e\\\u0006e xBF\u0012u#3SA\u0001sfnUZ\u0007\u007f&z\u001ek\u001dc%NUZ\u0007\u007f&z";
        objectArray[26] = "[8#T\n\u000f[84\b\u0006\u0000As4\u0016\u0006\u0015F\u0002fOV";
        objectArray[27] = "\u000b\u00181Y\ry\u0017\u00023\u0005\u0017m\u0007\u0001x\u0014\u0013e\u0001\u0004\"Y\u0016a\u0014\u0006x\u0259";
        objectArray[28] = Float.TYPE;
        SelfBlock.l[28] = "java/lang/Float";
        objectArray[29] = "6.&:9n*4$f#z:7ow'r<25:*k0r'q*o,.$:&t=)-qeO6;&x.z;0$Y$\u007f,0$";
        objectArray[30] = "Al\":KR]v fQFMukwVUK0&{TJOp!:\\_M{5`PH@mkWVJC\u007f+p|_M{5`PH@";
        objectArray[31] = "t\u0000=30<h\u001a?o*(x\u0019t~. ~\u001c.3#9r\\\u001dq-+z\u001e)";
        objectArray[32] = "%i.wnE9s,+tQ)pg:pY/u=w}@#5/<}D?i,w\u007f_'v(7x\u001e+i.wL\\+b,+NU,~;<rS/";
        objectArray[33] = "\u0016\u0006(2]\u000b??4(_W%+$+\u0014F\"8\"nI@9>..]\u000b\u001e/34SK*q";
        objectArray[34] = "j7l\"%cv-n~?wf.%o;\u007f`+\u007f\"6flkmi6bp7n\":ya0giy[j!~`2Ud1nk8d|";
        objectArray[35] = "\bBv<Oc!{j&M?;oz%\u0006.<||`[('zp Oc\u0000km:A#45";
        objectArray[36] = "(a\rUbg(a\u001a\tnh2*\u001a\u0017n}5[HL67";
        objectArray[37] = "u|{\u0012V7u|lNZ8o7lPZ-hF>\u000b\u0002l";
        objectArray[38] = "\u0000do\u0010f$\u001c~mL|0\f}&]x8\nx|\u0010u!\u00068}J}=\u001c8APb4\u0001bgLm\u0004\u001b\u007fdM";
        objectArray[39] = "i\u0011xP${i\u0011o\f(tsZo\u0012(at+>Jz";
        objectArray[40] = "wJT6G\tkPVj]\u001d{S\u001d{Y\u0015}VG6\u0473";
        objectArray[41] = "*\u001aDI\u001d(*\u001aS\u0015\u0011'0QS\u000b\u001127 \u0002TEq";
        objectArray[42] = "`<,\u0011\u001fk`<;M\u0013dzw;S\u0013q}\u0006i\rD:";
        objectArray[43] = "b\u0000`8\u0007U~\u001abd\u001dAn\u0019)u\u0019Ih\u001cs8\u00bf";
        objectArray[44] = "q4fn\u0001.q4q2\r!k\u007fq,\r4l\u000e!yZr";
        objectArray[45] = "T~\u007f%\u0003\u0010Hd}y\u0019\u0004Xg6h\u001d\f^bl%\u0010\u0015R\"m\u007f\u0018\tH\"Od\u0003\t_Ylb\u001d\u0016";
        objectArray[46] = "R#IQlAR#^\r`NHh^\u0013`[O\u0019\fF3\u001a";
        objectArray[47] = "'7M8\u0004I'7Zd\bF=|Zz\bS:\r\b.Y\u0012";
        objectArray[48] = "?s W4\u001f!{:\u0018|\u001f;q\"_u\u0004{B$S~\u00036s\"S";
        objectArray[49] = "!V5\u000f\n2!V\"S\u0006=;\u001d\"M\u0006(<lp\u0016Sl";
        objectArray[50] = "[R)qKe[R>-GjA\u0019>3G\u007fFhom\u00124";
        objectArray[51] = "\u001fy\u000e\u001a\u00068\u001fy\u0019F\n7\u00052\u0019X\n\"\u0002CK\u0003Yb";
        objectArray[52] = "D(\u0006p`pD(\u0011,l\u007f^c\u00112ljY\u0012Ci>,";
        objectArray[53] = "`^f3c\u001c`^qoo\u0013z\u0015qqo\u0006}d (7";
        objectArray[54] = "Zpl~\u0012\u0016Zp{\"\u001e\u0019@;{<\u001e\fGJ*fJ";
        objectArray[55] = ")t=(*\u0003)t*t&\f3?*j&\u00194N{5\u007f";
        objectArray[56] = "j1~'3kv+|{)\u007ff(7j-w`-m' nlm|\u007f$pq07g$jr,kbo[s&w}\u0011\u007ff(|}";
        objectArray[57] = "F\u0004\u0016eW\u0007\u0019W\u001dZ\b\u0016\u0004\n\u00146:ADWJgm\u001c\t\u0018C4]\u0011\u0013\u0018s";
        objectArray[58] = "e2#\u0010\u0012S/0~Uh\bx<%\u000e\u0004:*\u007f|Ph\u001f($+\u0000\u0017\u0004i#8i";
        objectArray[59] = "-+)!8\u001c 1)\u00113A6:<}\u0001\u0016wgc*V\u0015.afq&Tsc'\u0011";
        objectArray[60] = "!}UyE]#~U=,\u04fe\u001b!@pS\u0003x*I9\u0013";
        objectArray[61] = "<M`\u0002\u0019R<J\u007f\u0002%\u0001mG@\u001dO3lWg\u0001C\u0007z+|\u0007YQxSp\u0006O\u0004\u0001\u001ar\\\u0019\u0014oVq\u0019\\h";
        objectArray[62] = "zy\u001f_Qlir\u000bF7bb}\ngKaf\u001b\u001f\u0017\fsm+Y^\bh\u0003'\u000b\u001aW=xa\u001c\\W\f?vZF\u0006wya\u001cF77ar\u0003@Sg3x\u0000&";
        objectArray[63] = "k\u001a\u0010WUIk\u001d\u000fWi\u001c;\u00005\\\r\u000e;|UP\u0014O&\u0016\u0002L\fIV";
        objectArray[64] = "%~@yD\r7~\u001aw/\f6ci,H\b8GD3/\u0019gvIqF\u001d0f\u001aHH\u0012)/MxE\b)\u001f";
        objectArray[65] = "\\=FZtLL-N^\u001a\u0015C=B\\v'\u0011\u007f\u001b\u0002\u001aKL(G]~\u001b\u001e\"D;#HLzY\u0007jLJpP;";
        objectArray[66] = "[t@7\u001cOH\u007fT.zTOjy)\u0006EKlb*\u001dS\"-['\u001fIF}\t-\u001c/\u0013\u007f\u0005r\u0006A_|@7z";
        objectArray[67] = "\u0006$nv\u0003\u0005Cbk|\u0011|PsoU\u0007\u0017\\so\r\u0005\u0019R\u007fy0\u0000@\u0002g\u0013";
        objectArray[68] = "Wos\u0006\u00059\b<x9Z(\u0015aqUh\u007fU1,\t?y\u0004=v\bD?\u0013{v9";
        objectArray[69] = ".JN\u0003c6(\u001f\u0019M\f4rH\u0014\u001f[c-\u0015Os<6\"\u001b\tN4>,D";
        objectArray[70] = "C8TT\r6GoD\u00074:Tx]YX\b\u0000<\u0006\u00074o\bfO\u0006L=\u0003e^>\u0004n[v\u0005FVeXg=\u000e\u0005=K<E\\\u000e>Z\u0004G\u0002]5\u0000mCUMf9";
        objectArray[71] = "|W+78ojEh%\u0001}r[p&hqKUp6l\u0017)Q(+0loFn+\u0001";
        objectArray[72] = ";q\u0011ED\u0017gr\b\u0004Qwg%\u0015\u001eH\u001bUqPF\u0010w;r\u0003\u0007\u0012\u0012y!\u0017\u0015\u0012w";
        objectArray[73] = "~f\u001dG\\iz1\r\u0014ene7\u0010A29?gM-U1f(LU\u0007:e9";
        objectArray[74] = "XJ|\u000fh9\u0011Nz\u0005a\u0005\u0004\u001fbTti6M \u000b,\u0005\u0019\u001du\u0005n=\u0007C/S\u0013";
        objectArray[75] = "x\t: y\u0019'Z1\u001f&\b:\u00078s\u0014Z}^o.C\u001fz\u000e5&*\u001b-\u001ef\u001f";
        objectArray[76] = "X\b:\u00184pZ\u000b:\\]\u043cbT$\t8*\u0006\u0004v\u0003;L";
        objectArray[77] = "cQ`y.[9Ip(\u0013E8\\wn\u0013\u001bmYb,kIfZs\u0014#\u001a>I(lq\u0011=X\u0010";
        objectArray[78] = ".6!&QG/b!<;\u0017?d%-lId9xABHev/q\u0004\u0001am";
        objectArray[79] = "-\u000f\u000e\u0000I((\b\n\u000ey?+\u001eT\u0018\u0015\r{X\u000bOFZ-\u0007Y\u001e\u0013g(^\t\u0006yk/^\b\u0003\u0017',\u001bM\u007f";
        objectArray[80] = "g8=jnqv?lo\u0005BQ\u0005KZ\u0005clnfk{rk?c";
        objectArray[81] = "zW\\~L\u0010%\u0004WA\u0013\u00018Y^-!V\u007f\u0002\u0003xv\\u[Ky\u000e\u000e~XZA";
        objectArray[82] = "[&\u001bSgGC,\u000b\r\u0018YF&\u0000\u000eO\n\u0017r\\bdZXz\u001b\u0012|PH$";
        objectArray[83] = "\u00112\u0007%BM\u0015e\u0017v{J\nc\n#,\u001dP3TOK\u0015\t|V7\u0019\u001e\nm";
        objectArray[84] = "=5pB>\u00160/pr5K&$e\u001e\u0007\u001fb~<IP\u001d8-g\u00144Mj'dr";
        objectArray[85] = "\u0014tR_\u00062\u0002f\u0011M?4\u0014{\u0010Nx$}#\u0000\u001f_{\u0006e\u0017Y_J\u0014tR_\u00062\u0002f\u0011M?";
        objectArray[86] = "\u001e%B\u000eMG\u001c&BJ$\u0228$+E\u0017\u001b\u0000Fs\u000fHE";
        objectArray[87] = "\u001fK\ncq\u000f\u0012Q\nSq^\u0015^\u0014\u0004&\u0007I\n@SxN\n\n\u0016cuT\n";
        objectArray[88] = "\u0016\u000b=v\u000f9\u0014\b=2f\u00c4,\u0005:oY~N]p0\u0007";
        objectArray[89] = "R\u0000~<h\u0015\f\u0013s!\u0016\rP\u0005o\u001fq\n\\\rb2\u007f\n\\\u0004eYz\u0011\f\th'k\u0016]\f\u00039(\u001aW\u001eh!j\u0011Qc20*JA\r~3o\u000f=";
        objectArray[90] = "h-\u001e}Wvl$Ni(\u0149\u0015<\tnYm{+\b~S\u000fi,\u000f3W\u007fq&\u001fm(3x}\u00103Suo;\u0010\u0002\u0014b)!AyRuo!p";
        objectArray[91] = "\u001b\u0001RLn\u0000\u0016ZL\u001b\u000b\u0007\u0000EE\u0014pjG]QL{\u0000\u0010AIJ\u000bV\u0014\u0004LAp\u0010\u0003BLp";
        objectArray[92] = "S\u0010'6\u000f^Q\u0013'rf\u015ci\u001772\b\u0001T\u0013a>\b";
        objectArray[93] = "^Fk o\u0011\\Ekd\u0006Dd@qdg\u001dTQ&'x-\u0005G+96\u001d\u0014\u0010h&\u0006";
        objectArray[94] = "G/c?'*_%saX4Z/xb\u000fg\u000bz,\u000e$7Dsc~<=T-";
        objectArray[95] = "K7\u0005>\u0017uFl\u001birxSb\u001ad\u001b{)5\u0019k\u0017yMeKa\u0014\u001f";
        objectArray[96] = "\u0001Q 9{L\u0003R }\u0012\u05f8;\n1}rA@L&;r";
        objectArray[97] = "@5\u0017+p6Mn\t|\u0015\u001aeV,^Q\\@5\u0017+p6Mn\t|";
        objectArray[98] = "g\u0000Z8\u0004\u001doYX7c\fc\u000f\b\"\u000ep5\t[z\u001f\u001ey\n\u001e?c";
        objectArray[99] = "^\u000e:\u0015YN\u0002\r#TL.\u0002Z>NUB0\u000e{\u0017\n.[Z~N\u0003U\u001dM8N2";
        objectArray[100] = "Gp+u\u001f]\u0013~:%$\u0002@3'~H0\u0017q}#\u001cgR,yiM\u0005J/6'$\u0000\\=ww\u0014\rF=G \u001d\u001f\u0016$'|\u001e\u0006W1G";
        objectArray[101] = "J:\u0015\u0010gZ\u0015i\u001e/8K\b4\u0017C\n\u0018LhK/lOHh\fA L\r-p";
        objectArray[102] = "\u0015\r[+\r\u0003A\u0003J{6\\\u0012NW ZnE\f\r|\n9\u0000Q\t7_[\u0018RFy6^\u000e@\u0007)\u0006S\u0014@7{[\u0005\u001f\u0003L=LC\u001f2";
        objectArray[103] = "\n\u001f#z#v\b\u001c#>J\u04c20\u0011$cu1RIn<+";
        objectArray[104] = "dn\u000fG`wi5\u0011\u0010\u0005\\@\f-2CA\u00065H\u00059xl8\u0013\u001bn";
        objectArray[105] = "de&}\u0006fff&9o\u03b2^e+w_4nh1w";
        objectArray[106] = "\u0001MSH[z^\u001eXw\u0004kCCQ\u001b6<\u0004\u0018\u000fHa6\u000eADO\u0019d\u0005BUw";
        objectArray[107] = "0\u00066\u0013@:jJ9\u001c/-U\u001bh\u0000E|>\u0003*\u000bC\u00015E:\u0006Rj-\u00071\u0000/";
        objectArray[108] = "SY?/8t@R+6^zK]*\u0017\"yO;69,,I\u00049hg+*\u0007+j>%QA<,>\u0014\u0016Vz6ooPA<6^/HR#0:\u007f\u001aX V";
        objectArray[109] = "\u0010\u0017aV!j\u001d\raf*7\u000b\u0006t\n\u0018cO^,ZO=\u0006\u0014#\b\u007f0\u001c\u0014\u0013";
        objectArray[110] = "TDeH/lY^ex$1OUp\u0014\u0016e\u000b\u000f)@AgQ\\r\u001e%7\u0003Vqx";
        objectArray[111] = "'\u0018=LyZxK6s-Gt\u00124$~\u0017&HXO.\u001ayG#\t9\\y";
        objectArray[112] = "R~)\u000e\u0010\u001dT+~@\u007f\u001f\u000e|s\u0012(HP++~A\u001f\n.-\u0002\u001eL\u0001";
        objectArray[113] = "\u0013\u0012\u0011M=\fI\n\u0001\u001c\u0000\u0015F\u0003a\u00101\u001e^@\u0019B:\u001dOxQ\u0011b\u000e\u0014\u0000\u0003\u001aa\u001f,";
        objectArray[114] = "D`\t0m(\u001as\u0004-\u00130F\u007f22o*Erti~wK2\u000f/i1K\u0003E</wWm\t?j2+";
        objectArray[115] = "V01\nM\u0005T31N$\u050el>6\u0013\u001bB\u000ef|LE";
        objectArray[116] = "aI\u000bg:09\u001aYx)H=\u001d\u001ev,$\u000fIZ)tHaI\u001a- (=J\u0003l5H";
        objectArray[117] = "\u0016\u007f8Y!T\u0014|8\u001dH\u01c2,#&H-\u000eHstB.h\u0010uxAy\u0013Vb>AHYE$x]&\u0015Fa=!";
        objectArray[118] = "a\u001aNC\f\u001el\u0000Ns\u0007Cz\u000b[\u001f5\u0017>S\fObIw\u0019\f\u001dRDm\u0019<";
        objectArray[119] = "\\bPE\u0001\"G#WVh8C#TL\u0004\n\u001fb\n\u0017h7\u00113X\u0010Rc\u001f\"\b+";
        objectArray[120] = "\u001es\b!QQ@`\u0005</H\u001c\u007f\u0014?S_\u000bK\u00188SS\u0017\u007f\u000eDHU\r)\f<DT\u001b|uuF\u000eMl\u001b9EK\b\u0010";
        objectArray[121] = "[\u0007\u0005\u001bt\bY\u0004\u0005_\u001dpa\t\u0002\u0002\"O\u0003QH]|";
        objectArray[122] = "1w\na\u0006Dn$\u0001^YUsy\b2k\u0005? S^\f\tmkW&^\u0002nzon\rZ}!\u0017<\u0006Yl\u0019_o^J7a\rd][\u000f(\u0006b\u0000Dad\u0005'E8";
        objectArray[123] = "#\u007f@N`\u0014!|@\n\t\u05a2\u0019b\u0000_c\u0011pfWO0(";
        objectArray[124] = "\u0017IP{:W\u0006N\u0001~Qh=`&\u0011=NJD\no,I\u001bA";
        objectArray[125] = "f\u0013\u000b\b\u000edbD\u001b[7c}B\u0006\u000e`4'\u0012Zb\u0007<~]Z\u001aU7}L";
        objectArray[126] = "C:\t\u0010#`]dSF^=V)\u0002F2\u000f\u0004dZ\u0010^!\nn\u001dOngCj\u0006!";
        objectArray[127] = "\u00168\\\u001aR\t\u001e0RE+QK(\rCGc\u0016oW\u001c+SW&]J\u001b^M&mN\u0014XJoW\u001a\u001aI\u001aT";
        objectArray[128] = "J?Z8f=[eXi\n\u02ee'bN9kiFsJdlV";
        objectArray[129] = "\u0005\u0016\u001cr LA\u001dI6\u001a\u049c~\u001bW<*EN\u0016M<\u001aP\u001dM\u0019\u007feG\u001dEWN`\u0017\u0017\u0016\u001f'd@\u0007E&";
        objectArray[130] = "7\u000e,\u0015%\u0010 \u000e$[\u0014\u0001-\u0000yFCVuU&\u0014\u0014\u0014/\\\"\u001bk\u0003/Tl";
        objectArray[131] = "3Nky)y2\u001akcC)\"\u001cor\u0014w\u007fO5\u001e:vx\u000ee.|?|\u0015";
        objectArray[132] = "i*Q\u0001X\u0017csF\n'\u001bz`Y\u0006A\f[{F\u0006b\u0011c~B\u0010'Knk\\\tD@g\"\u001ck";
        objectArray[133] = "\u0002\u0017w\bGT\n\u001fyW>\f_\u0007&QR>\u000bK~\f\u0000i\u000bA,O\u0003\fI\u00128]\u0003i\u000e\u0016zV\u000f\u0012H\u0001<V>";
        objectArray[134] = "\u001e\u0011j\u0016\u0017s\u0013\u000bj&\u001c.\u0005\u0000\u007fJ.zAX&\u001cy$\b\u0012(HI)\u0012\u0012\u0018";
        objectArray[135] = "O_A-Q!\u001bQP}j~H\u001cM&\u0006L\u0018Y\u0016\u007fU\u001b\u0019\r\u0011![`_\u001aW!j";
        objectArray[136] = "n/8qX/1|3N\f2=%1\u0019]oaq]<\u001e71/a,\u000e?5";
        objectArray[137] = "=n\u007f:bA.ek#\u0004N)p].`L/pk/DF8fo9_E#p\u0006xfH!jb(4B\"\f";
        objectArray[138] = "\u0014Nh\u0013'\u001f\u0016MhWN\u04f6.@o\nqXL\u0018%U/";
        objectArray[139] = "U[\u0017\b8E\n\b\u001c7lX\u0006Q\u001e`9\bW\tr\\o\u0003\u0014\u0005\u0000Yh\u0007\u001a";
        objectArray[140] = ";>yf#\u001cdmrY|\ry0{5NZ>k%i\u0019P42naa\u0002?1\u007fY";
        objectArray[141] = "*.84h#(-8p\u0001\u015a\u0010 ?->drxur`";
        objectArray[142] = "N\b'\u000e\u0005;\u0019N/\u0015zZo)S$zcSCq\u0017D4\u0015Kj";
        objectArray[143] = ",n%G< s=.xc1n`'\u0014Qg,<}D\u0006>h:=Ig./<px";
        objectArray[144] = "xHh;9\u0003&[e&G\u001bzMy\u0018 \u001cvEt5.\u001cvLs^+\u0007&A~ :\u0000wD\u0015>y\f}V~&;\u0007{+.<.\u0005qO~n$\u0006\u0017\u001a|b{\u001cyV\u007f'>`";
        objectArray[145] = "?\"7\u0010nw$qnR\u0007%[rnAmt0j,Jk\t;,<Gzb#n7A\u0007";
        objectArray[146] = "\u0019K\u001eO-#\u0012C\u0017^\u0017&\u00169\u0013L)3\u0012U\u0015\u0019~}";
        Object[] objectArray2 = objectArray;
        objectArray[147] = "zCcr\"t8\u0010w`\"\u0011&\u0014ukx}\u0014H85\u001fv2\u000b9e/{(\u000b\t2%{:Dlpvo(D\t";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SelfBlock.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                SelfBlock.k[n] = clazz = Class.forName(SelfBlock.l[n]);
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
        Field field = SelfBlock.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SelfBlock.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = SelfBlock.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = SelfBlock.l[n];
            int n2 = string.indexOf(8);
            Class clazz = SelfBlock.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SelfBlock.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SelfBlock.o(clazz3, string2, clazz2)) != null) {
                    SelfBlock.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SelfBlock.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SelfBlock.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SelfBlock.D(673785804387386L, 0L);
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
        Method method = SelfBlock.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SelfBlock.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = SelfBlock.C(l, l2);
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
                String string2 = SelfBlock.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = SelfBlock.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SelfBlock.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SelfBlock.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        SelfBlock.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SelfBlock.D(673785804387386L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SelfBlock.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SelfBlock.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SelfBlock.D(673785804387386L, 0L);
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
            if (c == 'F' || c == 't' || c == '\u00ef' || c == 'P') {
                field = SelfBlock.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SelfBlock.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = SelfBlock.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/SelfBlock" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SelfBlock.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SelfBlock.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SelfBlock.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

