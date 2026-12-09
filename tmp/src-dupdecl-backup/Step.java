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
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_2244;
import net.minecraft.class_243;
import net.minecraft.class_2490;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$175;
import org.rusherhack.client.impl.Rusherhack$270;
import org.rusherhack.client.impl.Speed;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.events.game.Game$2;
import org.rusherhack.client.impl.events.game.EventImpl5;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Step
extends ToggleableModule {
    private final BooleanSetting field159;
    private final NumberSetting<Float> invoke5;
    private boolean field262;
    private boolean method53;
    private final ConcurrentLinkedQueue<class_2596<?>> field57;
    private final BooleanSetting decrypt;
    private final BooleanSetting string103;
    private final double[] field351;
    private final NumberSetting<Integer> invoke131;
    private final BooleanSetting field426;
    private int field273;
    private final double[] field281;
    private final NumberSetting<Float> field219;
    private final double[] invoke115;
    private final NumberSetting<Float> field300;
    private double field587;
    private final double[] field278;
    private final EnumSetting<Rusherhack$175> string133;
    private final BooleanSetting field448;
    private float k;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] l;

    public Step() {
        super("Step", "Quickly step on blocks", ModuleCategory.MOVEMENT);
        long l = a ^ 0x284FAFB1D52CL;
        long unused0 = 0x5791CDFEDACCE0L ^ l;
        long unused1 = 0x6607A64528F45CFFL ^ l;
        Step module_C74C76 = this;
        long unused2 = 0x195BDC92D4EA39D6L ^ l;
        this.field426 = new BooleanSetting("Upwards", 5 >> 2);
        Step module_C74C762 = this;
        long unused3 = 0x79FC80DBAC7A716AL ^ l;
        module_C74C76.field219 = new NumberSetting<Float>("Height", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(2.5f)).incremental(0.5);
        Step module_C74C763 = this;
        long unused4 = 0x3C8B0BC443983B6FL ^ l;
        this.string103 = new BooleanSetting("Riding", (2 ^ 3) != 0);
        Step module_C74C764 = this;
        long unused5 = 0xFC81CFC462950FCL ^ l;
        this.string133 = new EnumSetting<Rusherhack$175>("Mode", Rusherhack$175.NCP);
        Step module_C74C765 = this;
        long unused6 = 0x64C5D35F009E7922L ^ l;
        this.field448 = new BooleanSetting("Timer", (2 & 5) != 0).setVisibility(() -> {
            long l = a ^ 0x4794A4198A05L;
            try {
                if (this.string133.getValue() == Rusherhack$175.NCP) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Step.a(class_1512);
            }
            return false;
        });
        Step module_C74C766 = this;
        long unused7 = 0x21715D70A27A0E6EL ^ l;
        this.invoke131 = new NumberSetting<Integer>("PacketRate", 4, 2, (int)10).setVisibility(() -> {
            long l = a ^ 0x1AACC5777F3AL;
            try {
                if (this.string133.getValue() == Rusherhack$175.NCP) {
                    return (3 & 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Step.a(class_1512);
            }
            return false;
        });
        Step module_C74C767 = this;
        Step module_C74C768 = this;
        long unused8 = 0xE1E5D658855DCL ^ l;
        module_C74C768.field159 = new BooleanSetting("Reverse", 5 >> 3);
        Step module_C74C769 = this;
        long unused9 = 0x368A78BCEEFE7E08L ^ l;
        module_C74C767.decrypt = new BooleanSetting("Strict", 5 >> 3);
        Step module_C74C7610 = this;
        long unused10 = 0x6DA39A9DBEF1C7BFL ^ l;
        module_C74C769.invoke5 = new NumberSetting<Float>("Height", Float.valueOf(2.0f), Float.valueOf(0.5f), Float.valueOf(10.0f)).incremental(0.5);
        Step module_C74C7611 = this;
        long unused11 = 0x79517311C2D15B4AL ^ l;
        module_C74C767.field300 = new NumberSetting<Float>("Speed", Float.valueOf(10.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).incremental(0.1).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x58BEA35DF95AL;
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            bl = (Boolean)this.decrypt.getValue();
                            if (settingArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Step.a(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Step.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Step module_C74C7612 = this;
        Step module_C74C7613 = this;
        double[] dArray = new double[3];
        dArray[2 & 5] = 0.42;
        dArray[3 & 5] = 0.75;
        dArray[2] = 1.0;
        module_C74C7613.field278 = dArray;
        double[] dArray2 = new double[6];
        dArray2[3 ^ 3] = 0.42;
        dArray2[3 & 5] = 0.75;
        dArray2[2] = 1.0;
        dArray2[3] = 1.16;
        dArray2[4] = 1.23;
        dArray2[5] = 1.2;
        module_C74C7613.field351 = dArray2;
        double[] dArray3 = new double[8];
        dArray3[5 >> 3] = 0.42;
        dArray3[5 >> 2] = 0.78;
        dArray3[2] = 0.63;
        dArray3[3] = 0.51;
        dArray3[4] = 0.9;
        dArray3[5] = 1.21;
        dArray3[6] = 1.45;
        dArray3[7] = 1.43;
        module_C74C7612.invoke115 = dArray3;
        double[] dArray4 = new double[10];
        dArray4[2 & 5] = 0.42;
        dArray4[5 >> 2] = 0.821;
        dArray4[2] = 0.699;
        dArray4[3] = 0.599;
        dArray4[4] = 1.022;
        dArray4[5] = 1.372;
        dArray4[6] = 1.652;
        dArray4[7] = 1.869;
        dArray4[8] = 2.019;
        dArray4[9] = 1.907;
        module_C74C7612.field281 = dArray4;
        Step module_C74C7614 = this;
        this.field57 = new ConcurrentLinkedQueue();
        this.k = 1.0f;
        Setting[] settingArray = new Setting[5];
        settingArray[2 & 5] = this.field219;
        settingArray[4 ^ 5] = this.string103;
        settingArray[2] = this.string133;
        settingArray[3] = this.field448;
        settingArray[4] = this.invoke131;
        this.field426.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.decrypt;
        settingArray2[2 ^ 3] = this.invoke5;
        settingArray2[2] = this.field300;
        this.field159.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.field426;
        settingArray3[5 >> 2] = this.field159;
        this.registerSettings(settingArray3);
    }

// [decompilation] body replaced: obfuscated control flow
    private void field174(double[] var1_2, double var2_3) {

    }
    @Override
    public void onDisable() {
        long l = a ^ 0x6374E0741B52L;
        this.k = 1.0f;
        RusherhackImpl44.string72.field254((3 >> 2) != 0);
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x44C8F5BEFD60L;
        return this.string133.getDisplayValue();
    }

    @Subscribe
    private void field213(EventTimerSpeed object) {
        block5: {
            float f;
            block4: {
                long l = a ^ 0x3DBE057B18D2L;
                Setting[] settingArray = ElytraFly.field22();
                Step module_C74C76 = object2;
                Object object2 = object;
                object = module_C74C76;
                try {
                    try {
                        float f2 = ((Step)object).k - 1.0f;
                        f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                        if (settingArray == null) break block4;
                        if (f == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Step.a(class_1512);
                    }
                    f = 3 & 5;
                }
                catch (class_151 class_1513) {
                    throw Step.a(class_1513);
                }
            }
            Object object3 = object2;
            ((EventTimerSpeed)object3).setSpeed(((Step)object).k);
            ((EventTimerSpeed)object3).setOverrideTimer((boolean)f);
        }
    }

    @Subscribe
    private void invoke84(EventImpl9 object) {
        long l = a ^ 0x379911EEBB03L;
        Step module_C74C76 = object2;
        Object object2 = object;
        object = module_C74C76;
        ((Step)object).field57.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void C(Game$2 c_42E663) {
        Step module_C74C76;
        block22: {
            Object object;
            block23: {
                boolean bl;
                Setting[] settingArray;
                block21: {
                    Object object2;
                    block19: {
                        block20: {
                            long l = a ^ 0x10A8652367BBL;
                            settingArray = ElytraFly.field22();
                            module_C74C76 = class_13092;
                            class_1309 class_13092 = c_42E663.field92();
                            try {
                                try {
                                    if (class_13092 == null) return;
                                    object2 = Globals.mc.field_1724;
                                    if (settingArray == null) break block19;
                                }
                                catch (class_151 class_1512) {
                                    throw Step.a(class_1512);
                                }
                                if (object2 != null) break block20;
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw Step.a(class_1513);
                            }
                        }
                        object2 = class_13092;
                    }
                    try {
                        try {
                            bl = ((class_1297)object2).equals(Globals.mc.field_1724);
                            if (settingArray == null) break block21;
                            if (!bl) {
                            }
                            break block22;
                        }
                        catch (class_151 class_1514) {
                            throw Step.a(class_1514);
                        }
                        bl = (Boolean)module_C74C76.string103.getValue();
                    }
                    catch (class_151 class_1515) {
                        throw Step.a(class_1515);
                    }
                }
                try {
                    try {
                        try {
                            if (!bl) return;
                            object = Globals.mc.field_1724;
                            if (settingArray != null) {
                            }
                            break block23;
                        }
                        catch (class_151 class_1516) {
                            throw Step.a(class_1516);
                        }
                        if (((class_1297)object).method_49694() == null) break block22;
                    }
                    catch (class_151 class_1517) {
                        throw Step.a(class_1517);
                    }
                    object = class_13092;
                }
                catch (class_151 class_1518) {
                    throw Step.a(class_1518);
                }
            }
            try {
                if (!((class_1297)object).equals(Globals.mc.field_1724.method_49694())) {
                    return;
                }
            }
            catch (class_151 class_1519) {
                throw Step.a(class_1519);
            }
        }
        c_42E663.invoke59(((Float)module_C74C76.field219.getValue()).floatValue());
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x4CD81E571E73L;
        this.field57.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field566(EventMove$FallOnBlock object) {
        Object object2;
        block17: {
            int n;
            Setting[] settingArray;
            block16: {
                block15: {
                    long l = a ^ 0x4BBAA267D082L;
                    settingArray = ElytraFly.field22();
                    Step module_C74C76 = object3;
                    Object object3 = object;
                    object = module_C74C76;
                    try {
                        try {
                            n = ((Step)object).field262;
                            if (settingArray == null) break block15;
                            if (n == 0) return;
                        }
                        catch (class_151 class_1512) {
                            throw Step.a(class_1512);
                        }
                        double d = ((EventMove)object3).getY() - 0.0;
                        n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    catch (class_151 class_1513) {
                        throw Step.a(class_1513);
                    }
                }
                try {
                    if (settingArray == null) break block16;
                    if (n >= 0) {
                        return;
                    }
                }
                catch (class_151 class_1514) {
                    throw Step.a(class_1514);
                }
                try {
                    ((Step)object).field262 = 3 ^ 3;
                    object2 = object3;
                    if (settingArray == null) break block17;
                    n = ((EventMove$FallOnBlock)object2).getBlock() instanceof class_2490;
                }
                catch (class_151 class_1515) {
                    throw Step.a(class_1515);
                }
            }
            try {
                block18: {
                    try {
                        try {
                            if (n != 0) break block18;
                            object2 = object3;
                            if (settingArray == null) break block17;
                        }
                        catch (class_151 class_1516) {
                            throw Step.a(class_1516);
                        }
                        if (!(((EventMove$FallOnBlock)object2).getBlock() instanceof class_2244)) return;
                    }
                    catch (class_151 class_1517) {
                        throw Step.a(class_1517);
                    }
                }
                object2 = object3;
            }
            catch (class_151 class_1518) {
                throw Step.a(class_1518);
            }
        }
        ((EventMove)object2).setY(0.0);
    }

    @Subscribe
    private void string72(EventPacket$Send eventPacket$Send) {
        block13: {
            boolean bl;
            block14: {
                Object object;
                Step module_C74C76;
                Setting[] settingArray;
                block12: {
                    long l = a ^ 0x6E666F29182DL;
                    settingArray = ElytraFly.field22();
                    module_C74C76 = this;
                    object = this = eventPacket$Send.getPacket();
                    try {
                        try {
                            if (settingArray == null) break block12;
                            if (!(object instanceof class_2828)) break block13;
                        }
                        catch (class_151 class_1512) {
                            throw Step.a(class_1512);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw Step.a(class_1513);
                    }
                }
                class_2828 class_28282 = (class_2828)object;
                try {
                    try {
                        bl = module_C74C76.field57.isEmpty();
                        if (settingArray == null) break block14;
                        if (!bl) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw Step.a(class_1514);
                    }
                    bl = module_C74C76.field57.contains(class_28282);
                }
                catch (class_151 class_1515) {
                    throw Step.a(class_1515);
                }
            }
            try {
                if (!bl) {
                    eventPacket$Send.setCancelled((2 ^ 3) != 0);
                }
            }
            catch (class_151 class_1516) {
                throw Step.a(class_1516);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void field454(EventImpl5 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [50[DOLOOP]], but top level block is 10[TRYBLOCK]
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

    @Subscribe
    private void string82(EventQuit object) {
        long l = a ^ 0x5343E9AAEEDEL;
        Step module_C74C76 = object2;
        Object object2 = object;
        object = module_C74C76;
        ((Step)object).field57.clear();
    }

    @Subscribe(stage=Stage.ALL)
    private void field131(EventPlayerUpdate eventPlayerUpdate) {
        class_243 class_2432;
        Step module_C74C76;
        block130: {
            Step module_C74C762;
            double d;
            double d2;
            double d3;
            Setting[] settingArray;
            block128: {
                block129: {
                    block125: {
                        double d4;
                        double d5;
                        block127: {
                            block122: {
                                block124: {
                                    Rusherhack$270 enum_BED472;
                                    Speed module_271E7A;
                                    block123: {
                                        block121: {
                                            double d6;
                                            block119: {
                                                block120: {
                                                    block115: {
                                                        block118: {
                                                            block117: {
                                                                block116: {
                                                                    block114: {
                                                                        class_746 class_7462;
                                                                        block113: {
                                                                            block134: {
                                                                                block111: {
                                                                                    int n;
                                                                                    block112: {
                                                                                        block110: {
                                                                                            block106: {
                                                                                                Object object;
                                                                                                block108: {
                                                                                                    block107: {
                                                                                                        int n2;
                                                                                                        block102: {
                                                                                                            block133: {
                                                                                                                block105: {
                                                                                                                    Step module_C74C763;
                                                                                                                    int n3;
                                                                                                                    block103: {
                                                                                                                        block104: {
                                                                                                                            long l = a ^ 0x2EFA1BD2133CL;
                                                                                                                            settingArray = ElytraFly.field22();
                                                                                                                            module_C74C76 = this;
                                                                                                                            try {
                                                                                                                                if (module_C74C76.method53) {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            catch (class_151 class_1512) {
                                                                                                                                throw Step.a(class_1512);
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (eventPlayerUpdate.getStage() != Stage.POST) break block102;
                                                                                                                                        n3 = module_C74C76.field273;
                                                                                                                                        if (settingArray == null) break block103;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_1513) {
                                                                                                                                        throw Step.a(class_1513);
                                                                                                                                    }
                                                                                                                                    if (n3 > 0) {
                                                                                                                                    }
                                                                                                                                    break block104;
                                                                                                                                }
                                                                                                                                catch (class_151 class_1514) {
                                                                                                                                    throw Step.a(class_1514);
                                                                                                                                }
                                                                                                                                module_C74C76.field273 -= 3 >> 1;
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            catch (class_151 class_1515) {
                                                                                                                                throw Step.a(class_1515);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            module_C74C763 = module_C74C76;
                                                                                                                            if (settingArray == null) break block105;
                                                                                                                            n3 = ((Boolean)module_C74C763.field448.getValue()).booleanValue() ? 1 : 0;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1516) {
                                                                                                                            throw Step.a(class_1516);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (n3 == 0) break block133;
                                                                                                                    module_C74C763 = module_C74C76;
                                                                                                                }
                                                                                                                module_C74C763.k = 1.0f;
                                                                                                            }
                                                                                                            return;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    RusherhackImpl44.string72.field254((4 ^ 5) != 0);
                                                                                                                    n = module_C74C76.field57.isEmpty();
                                                                                                                    if (settingArray == null) break block106;
                                                                                                                    if (n == 0) {
                                                                                                                    }
                                                                                                                    break block107;
                                                                                                                }
                                                                                                                catch (class_151 class_1517) {
                                                                                                                    throw Step.a(class_1517);
                                                                                                                }
                                                                                                                n = module_C74C76.field273;
                                                                                                                if (settingArray == null) break block106;
                                                                                                            }
                                                                                                            catch (class_151 class_1518) {
                                                                                                                throw Step.a(class_1518);
                                                                                                            }
                                                                                                            if (n <= 0) {
                                                                                                            }
                                                                                                            break block107;
                                                                                                        }
                                                                                                        catch (class_151 class_1519) {
                                                                                                            throw Step.a(class_1519);
                                                                                                        }
                                                                                                        int n4 = n2 = 3 & 4;
                                                                                                        while (true) {
                                                                                                            block109: {
                                                                                                                if (n4 >= (Integer)module_C74C76.invoke131.getValue()) break;
                                                                                                                object = module_C74C76.field57.peek();
                                                                                                                try {
                                                                                                                    class_2596<?> class_25962;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (settingArray == null) break block108;
                                                                                                                            if (settingArray == null) break block109;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15110) {
                                                                                                                            throw Step.a(class_15110);
                                                                                                                        }
                                                                                                                        if (object != null) {
                                                                                                                        }
                                                                                                                        break block109;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15111) {
                                                                                                                        throw Step.a(class_15111);
                                                                                                                    }
                                                                                                                    Globals.mc.field_1724.field_3944.method_52787(class_25962);
                                                                                                                    object = module_C74C76.field57.poll();
                                                                                                                }
                                                                                                                catch (class_151 class_15112) {
                                                                                                                    throw Step.a(class_15112);
                                                                                                                }
                                                                                                            }
                                                                                                            n4 = ++n2;
                                                                                                        }
                                                                                                    }
                                                                                                    object = module_C74C76.field159.getValue();
                                                                                                }
                                                                                                n = ((Boolean)object).booleanValue() ? 1 : 0;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (settingArray == null) break block110;
                                                                                                    if (n != 0) {
                                                                                                    }
                                                                                                    break block111;
                                                                                                }
                                                                                                catch (class_151 class_15113) {
                                                                                                    throw Step.a(class_15113);
                                                                                                }
                                                                                                n = ((IMixinLocalPlayer)((Object)Globals.mc.field_1724)).wasLastOnGround() ? 1 : 0;
                                                                                            }
                                                                                            catch (class_151 class_15114) {
                                                                                                throw Step.a(class_15114);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (settingArray == null) break block112;
                                                                                                    if (n != 0) {
                                                                                                    }
                                                                                                    break block111;
                                                                                                }
                                                                                                catch (class_151 class_15115) {
                                                                                                    throw Step.a(class_15115);
                                                                                                }
                                                                                                class_7462 = Globals.mc.field_1724;
                                                                                                if (settingArray != null) {
                                                                                                }
                                                                                                break block113;
                                                                                            }
                                                                                            catch (class_151 class_15116) {
                                                                                                throw Step.a(class_15116);
                                                                                            }
                                                                                            n = class_7462.method_24828() ? 1 : 0;
                                                                                        }
                                                                                        catch (class_151 class_15117) {
                                                                                            throw Step.a(class_15117);
                                                                                        }
                                                                                    }
                                                                                    if (n == 0) break block134;
                                                                                }
                                                                                return;
                                                                            }
                                                                            class_7462 = Globals.mc.field_1724;
                                                                        }
                                                                        class_2432 = class_7462.method_18798();
                                                                        try {
                                                                            try {
                                                                                double d7 = class_2432.field_1351 - 0.0;
                                                                                d6 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                                                                if (settingArray == null) break block114;
                                                                                if (d6 <= 0) {
                                                                                }
                                                                                break block115;
                                                                            }
                                                                            catch (class_151 class_15118) {
                                                                                throw Step.a(class_15118);
                                                                            }
                                                                            d6 = (double)PlayerUtils.getInput().jumping();
                                                                        }
                                                                        catch (class_151 class_15119) {
                                                                            throw Step.a(class_15119);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block116;
                                                                            if (d6 == false) {
                                                                            }
                                                                            break block115;
                                                                        }
                                                                        catch (class_151 class_15120) {
                                                                            throw Step.a(class_15120);
                                                                        }
                                                                        d6 = (double)Globals.mc.field_1724.method_5799();
                                                                    }
                                                                    catch (class_151 class_15121) {
                                                                        throw Step.a(class_15121);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block117;
                                                                        if (d6 == false) {
                                                                        }
                                                                        break block115;
                                                                    }
                                                                    catch (class_151 class_15122) {
                                                                        throw Step.a(class_15122);
                                                                    }
                                                                    d6 = (double)Globals.mc.field_1724.method_5771();
                                                                }
                                                                catch (class_151 class_15123) {
                                                                    throw Step.a(class_15123);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (settingArray == null) break block118;
                                                                    if (d6 == false) {
                                                                    }
                                                                    break block115;
                                                                }
                                                                catch (class_151 class_15124) {
                                                                    throw Step.a(class_15124);
                                                                }
                                                                d6 = (double)Globals.mc.field_1724.method_6101();
                                                            }
                                                            catch (class_151 class_15125) {
                                                                throw Step.a(class_15125);
                                                            }
                                                        }
                                                        try {
                                                            if (settingArray == null) break block119;
                                                            if (d6 == false) break block120;
                                                        }
                                                        catch (class_151 class_15126) {
                                                            throw Step.a(class_15126);
                                                        }
                                                    }
                                                    return;
                                                }
                                                try {
                                                    module_271E7A = Speed.field107;
                                                    if (settingArray == null) break block121;
                                                    d6 = (double)module_271E7A.isToggled();
                                                }
                                                catch (class_151 class_15127) {
                                                    throw Step.a(class_15127);
                                                }
                                            }
                                            try {
                                                if (d6 == false) break block122;
                                                module_271E7A = Speed.field107.field259.getValue();
                                            }
                                            catch (class_151 class_15128) {
                                                throw Step.a(class_15128);
                                            }
                                        }
                                        try {
                                            try {
                                                enum_BED472 = Rusherhack$270.STRAFE;
                                                if (settingArray == null) break block123;
                                                if (module_271E7A != enum_BED472) {
                                                }
                                                break block124;
                                            }
                                            catch (class_151 class_15129) {
                                                throw Step.a(class_15129);
                                            }
                                            module_271E7A = Speed.field107.field259.getValue();
                                            enum_BED472 = Rusherhack$270.ON_GROUND;
                                        }
                                        catch (class_151 class_15130) {
                                            throw Step.a(class_15130);
                                        }
                                    }
                                    if (module_271E7A != enum_BED472) break block122;
                                }
                                return;
                            }
                            d3 = 0.0;
                            double d8 = d2 = 0.0;
                            while (true) {
                                block126: {
                                    try {
                                        try {
                                            if (!(d8 <= (double)((Float)module_C74C76.invoke5.getValue()).floatValue() + 0.1)) break;
                                            d = (double)Globals.mc.field_1687.method_18026(Globals.mc.field_1724.method_5829().method_989(0.0, -d2, 0.0));
                                            if (settingArray == null) break block125;
                                        }
                                        catch (class_151 class_15131) {
                                            throw Step.a(class_15131);
                                        }
                                        if (d != false) break block126;
                                    }
                                    catch (class_151 class_15132) {
                                        throw Step.a(class_15132);
                                    }
                                    d5 = d3 = d2;
                                    break block127;
                                }
                                d8 = d2 + 0.1;
                            }
                            d5 = d3;
                        }
                        d = (d4 = d5 - 0.5) == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                    }
                    try {
                        if (settingArray == null) break block128;
                        if (d >= 0) break block129;
                    }
                    catch (class_151 class_15133) {
                        throw Step.a(class_15133);
                    }
                    return;
                }
                try {
                    module_C74C762 = module_C74C76;
                    if (settingArray == null) break block130;
                    d = (double)((Boolean)module_C74C762.decrypt.getValue()).booleanValue();
                }
                catch (class_151 class_15134) {
                    throw Step.a(class_15134);
                }
            }
            if (d != false) {
                block132: {
                    int n;
                    module_C74C76.method53 = (4 ^ 5) != 0;
                    ((IMixinLocalPlayer)((Object)Globals.mc.field_1724)).invokeSendPosition();
                    class_243 class_2433 = class_2432;
                    eventPlayerUpdate.setCancelled((3 >> 1) != 0);
                    d2 = class_2433.field_1352;
                    d3 = class_2433.field_1350;
                    int n5 = n = 2 & 5;
                    try {
                        while (true) {
                            try {
                                if (n5 >= 2) break;
                                Globals.mc.field_1724.method_18800(0.0, class_2432.field_1351, 0.0);
                                ++n;
                                Globals.mc.field_1724.method_5773();
                                if (settingArray == null) break block132;
                            }
                            catch (class_151 class_15135) {
                                throw Step.a(class_15135);
                            }
                            n5 = n;
                        }
                    }
                    catch (class_151 class_15136) {
                        throw Step.a(class_15136);
                    }
                    Globals.mc.field_1724.method_18800(d2, class_2432.field_1351, d3);
                    module_C74C76.method53 = (2 & 5) != 0;
                }
                return;
            }
            module_C74C762 = module_C74C76;
        }
        module_C74C762.field262 = 2 ^ 3;
        Globals.mc.field_1724.method_18800(class_2432.field_1352, -((Float)module_C74C76.field300.getValue()).floatValue(), class_2432.field_1350);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x49E6;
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
                throw new RuntimeException("org/rusherhack/client/impl/Step", exception);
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
            Step.c[n2] = Step.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Step.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Step" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x69C1;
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
                throw new RuntimeException("org/rusherhack/client/impl/Step", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Step.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Step.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Step" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Step.l[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 17;
            case 2 -> 40;
            case 3 -> 50;
            case 4 -> 42;
            case 5 -> 57;
            case 6 -> 41;
            case 7 -> 53;
            case 8 -> 8;
            case 9 -> 11;
            case 10 -> 44;
            case 11 -> 51;
            case 12 -> 1;
            case 13 -> 13;
            case 14 -> 20;
            case 15 -> 3;
            case 16 -> 9;
            case 17 -> 54;
            case 18 -> 28;
            case 19 -> 39;
            case 20 -> 0;
            case 21 -> 37;
            case 22 -> 36;
            case 23 -> 21;
            case 24 -> 14;
            case 25 -> 29;
            case 26 -> 16;
            case 27 -> 24;
            case 28 -> 38;
            case 29 -> 55;
            case 30 -> 35;
            case 31 -> 31;
            case 32 -> 10;
            case 33 -> 48;
            case 34 -> 45;
            case 35 -> 4;
            case 36 -> 33;
            case 37 -> 52;
            case 38 -> 56;
            case 39 -> 7;
            case 40 -> 61;
            case 41 -> 19;
            case 42 -> 46;
            case 43 -> 63;
            case 44 -> 12;
            case 45 -> 59;
            case 46 -> 6;
            case 47 -> 2;
            case 48 -> 23;
            case 49 -> 32;
            case 50 -> 60;
            case 51 -> 47;
            case 52 -> 5;
            case 53 -> 26;
            case 54 -> 18;
            case 55 -> 58;
            case 56 -> 34;
            case 57 -> 43;
            case 58 -> 22;
            case 59 -> 15;
            case 60 -> 62;
            case 61 -> 30;
            case 62 -> 49;
            default -> 25;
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
        Step.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = ">\u000fz\u001e}y \u0007`Q0c:\ry\r!i:\u001a\"<<b7\u001b~\r6b \"e\u00118i0?y\u001a&i";
        objectArray[1] = Void.TYPE;
        Step.l[1] = "java/lang/Void";
        objectArray[2] = "@Cx7KE\\YzkQQLZ1zUYJ_k7P]_]1\u03d6";
        objectArray[3] = "C$&JsU_>$\u0016iAO=o\u0007mII85JhM\\:o\u0197";
        objectArray[4] = Boolean.TYPE;
        Step.l[4] = "java/lang/Boolean";
        objectArray[5] = Float.TYPE;
        Step.l[5] = "java/lang/Float";
        objectArray[6] = "L\u0013r:.eP\tpf4q@\n;w0yF\u000fa:5}S\r;\u03d1";
        objectArray[7] = "I\"PB\u0007#I\"G\u001e\u000b,SiG\u0000\u000b9T\u0018\u0012_^";
        objectArray[8] = "G0h\u001ch;G0\u007f@d4]{\u007f^d!Z\n.\u0007<d";
        objectArray[9] = Integer.TYPE;
        Step.l[9] = "java/lang/Integer";
        objectArray[10] = "6Hu\n$k*RwV>\u007f:Q<G9l<\u0014aA\"j0Tu\n\u0014q6VwE8M<NfM8y";
        objectArray[11] = "F\u001a\u0018\u0016jvF\u001a\u000fJfy\\Q\u000fTfl[ [\f1";
        objectArray[12] = Double.TYPE;
        Step.l[12] = "java/lang/Double";
        objectArray[13] = "\u001dy/\u0016j\u0010\u001dy8Jf\u001f\u000728Tf\n\u0000Ch\t7";
        objectArray[14] = "e~p0J\u0007ydrlP\u0013ig9}W\u0000o\"d{L\u0006cbp0k\u0017~x~p_";
        objectArray[15] = "\fI \u000euC\u0007F1A\u0014M\fM5\u001b";
        objectArray[16] = "\u00137um\u0007H\u00188d\"dE\r>";
        objectArray[17] = "ZlEq\u0019}FvG-\u0003iVu\f<\u0004zP0Q:\u001f|\\pEq%}X|G-8mAjK1\f";
        objectArray[18] = ">*\u007f}QL>*h!]C$ah?]V#\u0010:f\r";
        objectArray[19] = "\u001br\u0001Q\u0017\t\u0010}\u0010\u001ep\u000b\u0005v\u0010UK";
        objectArray[20] = "DIF\u001f\u001e9OFWPr:ADU\u001f^";
        objectArray[21] = ">^\u001b`8\"\"D\u0019<\"62GR-&>4B\b`#:!@R\u013e";
        objectArray[22] = "R\u001fb0i\u0002{&~*k^a2n) Of!hl}I}'d,i\u0002Z6y6gBnh";
        objectArray[23] = "*<*&x?6&(zb+&%ckf#  9&k:,`\nde($\">";
        objectArray[24] = "N\bUnq#R\u0012W2k7B\u0011\u001c#o?D\u0014Fnb&HTW6f8U\t\u001c0o7X\u001f@nF D\u0014F\rl D";
        objectArray[25] = "\u0002~jYp'\u001edh\u0005j3\u000eg#\u0014n;\bbyYc\"\u0004\"h\u0001g<\u0019\u007f#\u0007n3\u0014i\u007fYG$\bby:m$\b(K\u0016n>\"bO\u001bm1\u0006";
        objectArray[26] = "CboR=qCbx\u000e1~Y)x\u00101k^X)Nd ";
        objectArray[27] = "\u0017CBx\u0018J\u000bY@$\u0002^\u001bZ\u000b5\u0005M\u001d\u001fV3\u001eK\u0011_Bx/Q\r\\v3\u001eK\u0011_B";
        objectArray[28] = "I\u001cJrS_U\u0006H.IKE\u0005\u0003?MCC\u0000YrHGV\u0002\u0003\u0129";
        objectArray[29] = "5s@P\u0003c)iB\f\u0019w9j\t\u001d\u001d\u007f?oSP\u0010f3/B\b\u0014x.r\t\u001d\u001d\u007f?oSP4`?oS*\u0018{?st\u000e\u0014s>";
        objectArray[30] = "ENK\u0006:EEN\\Z6J_\u0005\\D6_Xt\u000e\u001an\u001b";
        objectArray[31] = "L\r\u001bM}dP\u0017\u0019\u0011gp@\u0014R\u0000cxF\u0011\bMf|S\u0013R\u0006ytM\u000b\u000fMhpN\u001aR\u0433";
        objectArray[32] = "\u0000\u001ak\u0015\u007f\u0018\u0000\u001a|Is\u0017\u001aQ|Ws\u0002\u001d .\b\"H";
        objectArray[33] = "MM\f-XXQW\u000eqBLATE`FDGQ\u001f-C@RSEf\\HLK\u0018-MLOZE\u00ec";
        objectArray[34] = "\\\rb\u000b\f\u0002W\u0002sDd\u0002Y\r`";
        objectArray[35] = "\u0010@\u000eT2C\fZ\f\b(W\u001cYG\u0019,_\u001a\\\u001dT!F\u0016\u001c\f\f%X\u000bAG\u0014%B\b]\u001b\u0011ns\tW\u0007\u000e\u0010W\u001cY\f\u000e";
        objectArray[36] = "{YS\u0001k\u0013gCQ]q\u0007w@\u001aLv\u0014q\u0005QY|\b`\u0005@Vi\u0003:nBJw\u0012WJZL|\nxJVC|";
        objectArray[37] = "K\t1H4.K\t&\u00148!QB&\n84V3wRj";
        objectArray[38] = "l\f\u00014@Up\u0016\u0003hZA`\u0015Hy^If\u0010\u00124[Ms\u0012H\u0230";
        objectArray[39] = ",6\\`i/,6K<e 6}K\"e51\f\u001e}<";
        objectArray[40] = "\u001eJ6%{ \u0002P4ya4\u0012S\u007fhe<\u0014V%%`8\u0001T\u007f\u0294";
        objectArray[41] = "8%2&\r98%%z\u00016\"n%d\u0001#%\u001ft;X";
        objectArray[42] = "~*m5xnb0oibzr3$xfrt6~5kkxv\u007focwbvey`~r,y5Zwp!oiCua-~";
        objectArray[43] = "\u0000\u0010K5,p\u001c\nIi6d\f\t\u0002x1w\nLIm;k\u001bL_o?b\nL\u007fo?b\n";
        objectArray[44] = "3\\\u001dKv;/F\u001f\u0017l/?ET\u0006h'9@\u000eKe>5\u0000\u001f\u0013a (]T\u0015h/%K\bKA89@\u000e5h/%K\b0t*=Z\u001f";
        objectArray[45] = "\np\u0001Iu3\u0016j\u0003\u0015o'\u0006iH\u0004k/\u0000l\u0012If6\f,\u0007\u0004d#\u0016q\t\u0015th\u0000l\u0012\u000es?KK+\u000e\u007f/\u000bN\t\u0004f*5n\u0007\u001eb4";
        objectArray[46] = "b4\"rX\u0015~. .B\u0001n-k?F\th(1rK\u0010dh#9K\u0014x4 rG\u000fi3)9\u00044b!\"0O\u0001o* \u0011E\u0004x* ";
        objectArray[47] = ".k.\"];2q,~G/\"rgoC'$w=\"N>(7<xF\"27\u0019`N7$k\u001cxF\"2";
        objectArray[48] = "\u0001e\f7\u0013E(\\\u0010-\u0011\u00192H\u0000.Z\b5[\u0006k\u0007\u000e.]\n+\u0013E\tL\u00171\u001d\u0005=\u0012";
        objectArray[49] = "OXT =@SBV|'TCA\u001dm#\\EDG .EI\u0004Uk.AUXV \"ZD__kaxONFb*vA^Vi GY";
        objectArray[50] = "\u001a\u0000\u001fX8N\u0006\u001a\u001d\u0004\"Z\u0016\u0019V\u0015&R\u0010\u001c\fX+K\u001c\\\r\u0002#W\u0006\\1\u0002/V \u0006\u0011\u001a9";
        objectArray[51] = "/\u000b\u0007OsY$\u0004\u0016\u0000\u000eA7\u0003\u001fI";
        objectArray[52] = "a\u001eC/\u0017|}\u0004As\rhm\u0007\nb\t`k\u0002P/\u0004ygBQu\fe}BKc\u000flm\u0018W/5eo\u0015As(l}\u001fEf\u0000";
        objectArray[53] = "3#V-\\i-+Lb\u0014i7!T%\u001drw\u0000O#\u001ey8,s9\u0002l5+E>";
        objectArray[54] = "{ONU28gUL\t(,wV\u0007\u0018,$qS]U!=}\u0013O\u001e!9aOLU-\"pHE\u001en\u0000{Y\\\u0017%";
        objectArray[55] = "N@#:Htgy? J(}m/#\u00019z~)f\\?ax%&HtFi8<F4r7";
        objectArray[56] = "-svn\b\u0005-sa2\u0004\n78a,\u0004\u001f0I4x]\\";
        objectArray[57] = "(\u0019";
        objectArray[58] = "^\u001a";
        objectArray[59] = "n1";
        objectArray[60] = "\t/";
        objectArray[61] = "7; M\u0003\u0015+!\"\u0011\u0019\u0001;\"i\u0000\u001e\u0012=g\"\u0015\u0014\u000e,g3\u001a\u0001\u0005v\f1\u0006\u001f\u0014";
        objectArray[62] = ".l\u007f%kW.lhygX4'hggM3V>:5\n";
        objectArray[63] = "\u000f\u001e";
        objectArray[64] = "_tJM7`CnH\u0011-tSm\u0003\u0000)|UhYM,x@j\u0003\u01f0";
        objectArray[65] = "a<";
        objectArray[66] = "(?F5e]!\u007f\u0016/\u0018\u000b-c#3r9,s\u0004/~\r:\u000fAt{Z%q\np)\\q\u000f\bt(\t m\u0001,db";
        objectArray[67] = "r)r\u0018/R; 6V\u0016\u04e8K01\u0019hB-mvQn";
        objectArray[68] = "\u001176Jm%X>r\u0004T\u024c(&>\n?-Fq4\u0013+";
        objectArray[69] = "$!;(r2x&}vCn,6\"\u007f/\\}wy\"~\u000bxp3i*j~18jy\u000bq,>h.wqz0zC";
        objectArray[70] = "\u007f\u001bw:\u000bVrOz^\u001c\u0003}\u007ft>\rU.\u0001p8\u0007\u0001\u0011D!:\u0013\u0013{\u001fy1Ko";
        objectArray[71] = ".N\fG7f\u007f\u000b\u0019DNzs\u000b\u0002J\"H$KR\u0017~\u001f%K\u0006K2u~\u0013\r\u0013N";
        objectArray[72] = "h\u0005b+X\t)\u0001\"y6<M2\u0012\u0007{gh\u0005b+X\t)\u0001\"y";
        objectArray[73] = "0\b\"qY~a\u0000so3,:\u0003yyZ \u0003\ryi^FfXyrO,=\u0000r*3";
        objectArray[74] = ".I\u001a\u0014\\7=P[\u00125`7]\u0002\u0000b7m\r_l\u0005h*@\u000b\u0010\u0005>$R";
        objectArray[75] = "q8P\n\u0011>h7DQ),p1V\u000fO!\ro\u0012\nO2g4J\u0001\u0017N";
        objectArray[76] = "5\u001c5\u001b~=dY \u0018\u0007!hY;\u0016k\u0013?\u001e`K>D5C'\u0001j85\u0015)\u0013\u0007";
        objectArray[77] = "lPV\u00048~.\u0004@^:\u001b:\u0003Rg6r:\u0003.@:~>U\u0017\fsz.n";
        objectArray[78] = "\u0011:fdxx\n?hi\u0013}\u001f%\u0011j~|\b8:yOg\u00174,\u0014(:\u0016?*~sb\u001dgVd)6\u001984mqzr";
        objectArray[79] = "w\u0007\u001f4rZwQX+6( YM(`\u007fr\u0007\u001fr5(w\u0002Q=eIqCZ>6";
        objectArray[80] = "f8R7_\u0016/1\u0016yf\u047a_|Fx^J$8\u0011l\n";
        objectArray[81] = "F\u0016r41J\u0017\u001e#*[\fB\u001e0<\u001c\u001c+Aq5=\u000eA\u001a)>erF\u0016r41J\u0017\u001e#*[";
        objectArray[82] = "n#[#SK\"j_3h\u0015h?_.\u0001\u0016\u0012mW#\u0018\u0017t.Y\"\u0012r";
        objectArray[83] = "q\u0003\u001b;$\u0007-\u0004]e\u0015[y\u0014\u0002lyi.TR1%>/T\u0006miTt\f\r5\u0015";
        objectArray[84] = ",%bc\u0014.e,&--\u03d2\u0015g+h\u0015=x5\"4O>";
        objectArray[85] = "|\u0003!=y4qW,Yljt\u001b\"8av\u0012\u000e+!=2l\n-+i\r)[/?{gr\u0003$g\u0007";
        objectArray[86] = "xoH\u001b\b1/eQ\u000fa>tuB\u001d\u00042tbQ\u0014aotbH\u001d\u001do\"lZp\u000b.buQ\u001e\\${a8";
        objectArray[87] = "F;7V u\u0017~\"UYi\u001b~9[5[O2i\u0004a\fFd%L4pF2+^Y<\u0010~)Q%<Fp;<ij\nr4@i<\u0004`YLc<\u001dc;E;pv";
        objectArray[88] = ")\u0016X?]s~\u001cA+4f.\u001bv5O|)\u0006L5HlC^\u0011iTx=\u0001H>VaC\rY$_t-ZS=K\u001d";
        objectArray[89] = "$$DL\u0016Dhm@\\-%\u001f\u000f}'Q\r=?\u001a\u001e\u001dD9/";
        objectArray[90] = "|-BQ\u0006Y-hWR\u007fE!hL\\\u0013wv/\u0017\u0002@ |rPK\u0012\\|$^Y\u007f";
        objectArray[91] = "D\u0003\u0010A't\u0015F\u0005B^h\u0019F\u001eL2ZJ\u0003F\u0012^6H^\u0018W4m\u0010U@+";
        objectArray[92] = "y:o+A\u001c$}'-0\u0015v|\u00124K\u0002\u007fi/\u000bY\u001efm^'U\u0018g~f3T\u0011$\u0000";
        objectArray[93] = "\u00050\u001d\u0017g4\u0003+\u001d\u0017\u001cc\b7/\u001e{g\u0006K\u0004\u0010 l\u0007w\u0000\u0007\u007fse";
        objectArray[94] = "y\u0016\u000f2\u007f5tB\u0002V`wZ\u0017\u001d*p\f,N\u00010}fw\u0016\nh\u0001";
        objectArray[95] = "\u0015YI\u0004\u0019_\bYM\u001c`\u024cq\u001aI\t\u0003\u0002N\u0019W\u001f\f9\u0001\u001b\u0002\r\u0001[\bCNf";
        objectArray[96] = "\u00117u\u001c\u0011X\n-5AwQ\u0001(VX\u001eQ\u0001TqT\u0012UWm=\u001d\u0016El";
        objectArray[97] = "\u0001+%y6*\f\u007f(\u001d0~\u0002,Ot(kUp1p.a\u0001O";
        objectArray[98] = "p\u0015\u0019dJ\"7RY6M\u001d3A\u000f:]a$V;6Za(J\u000f &$sOX?Xow\u001d^k&ms\u001c\u000b:Dd+P`";
        objectArray[99] = "Z)\u0012,uPNu\r2\u000e\u010c<u\u00023>\u0006\u0005)\u0005u`7";
        objectArray[100] = ",WO[fs?N\u000e]\u000f$5CWOXso\u0013\u000b#?,(^^_?z&L";
        objectArray[101] = "^\u007fVH7l\u0017v\u0012\u0006\u000e\u01b0g=\u001fC6\u007f\no\u0016\u001fl|g4I\u0004~`\u001b4\u001f\nl\r\u0017>\u001f\u0013oo\u001efSx";
        objectArray[102] = "f;Z;\u007fR$/X:C\u02a1Zh\u0017:|\u0003k(M-z";
        objectArray[103] = "[)@MK;Fk\u0015\u00137\"T1\u0003\u001fp2=n\u0005\u001dTg\u0002m\u001b\u000b[\\[)@MK;Fk\u0015\u00137";
        objectArray[104] = "\u00048Gn\boG?Q8rp\u0013 h:\ts==c)\u0015r\u001c7,hNk\u001c'F3\u0016`D[";
        objectArray[105] = "V\n\u0001`@^\u0015\r\u00176:_N\u0017\r>WeE\u000f\u0006\u0005]EI\u0015\u000b:\\>XSZ6[\\Q\u000b\u0016]";
        objectArray[106] = "\u0017,G9\u000f1FiR:v-JiI4\u001a\u001f\u001a*\u0016hv8\u001d%B2\u00141Ei)";
        objectArray[107] = "b\\h\u0003\u001aT>[.]+\u0000~JxWPmnWi\t\u0014\u0013jQc]+V;SwOA\rcX/3";
        objectArray[108] = "N 3<={Ct>X(&M-#X3x\u0010/8:: \\D";
        objectArray[109] = ")?P\u001dQ<`6\u0014Sh\u0089\u0010.X]\u00034~yRD\u0017";
        objectArray[110] = "eC&\u0000\u0003yy\u0017&\u0001z\u008f\u000bJ\u007f\u0007B u\u0001{UDt\u000b";
        objectArray[111] = ">\u0001S\beoz\u001aS\u000e\u001at;#L_uq-\u0013+\u000b&q&\u0003AP~z~\u007f";
        objectArray[112] = "L'\u0002@\n}Re\u001f\u001e;lQk>\u001aC~@\u0017\u0003\u0010Eg\u0004g\u001a\u001fQ<<";
        objectArray[113] = "aA]A\u001a^0\u0004HBcB<\u0004SL\u000fphH\f\u001aS')\u0001OS\n\u001e:\u0018\u000eUc";
        objectArray[114] = "@N50C\u0017\tGq~z\u0228y\u000b%k\n\u0013\u001fH+j\u0000";
        objectArray[115] = "6\u0015\u001bsTl;P\u001fr)[\u0000w(\u0006dX\u001b)\u0014\u007fW.:[\u0019:S/";
        objectArray[116] = "MP\u0013}7UJ^\u0017'OBHW\u0004)\bR!\r\u0010/?YGN\u001e.5<MP\u0013}7UJ^\u0017'O";
        objectArray[117] = "02W\u0000t)&$\u0016F\u001a\u007fA8\rZf-y,\fS%S3/\nDdk'.\u0003\u0007\u001a";
        objectArray[118] = "%\u0007\u0017\u0014;G,GG\u000eF\u0017!Kw\u0006\"\u0005!7@\u000f>BsID\t4\u0016L";
        objectArray[119] = "0zS\u0005\u0005\u0011ys\u0017K<\u0013\t:QZ_K69OLP";
        objectArray[120] = "r`1]Ju)n}T;,yd\r\u001f]5hoq\u001f\u000b;z\u0002=IG9u~=\u001fI+\u00182kSK$d2=]YI";
        objectArray[121] = "TFH!Mz\u001dO\fot\u04f5m\u0004\u0001*Li\u0000V\bv\u0016j";
        objectArray[122] = "$\u0010j.)%e\u0014*|G\f\u001b*\u001c\u0016\u0000\u0016\u001b1S5*r?\u0013=t.2m";
        objectArray[123] = "]/Y_\u0014=\u0004?\u0002\u000e*4W=kXA8W=3\f[k\u0002q\u0003\u000e\u0015kVA";
        objectArray[124] = "\u0004_\u000f]\u0019T\\V\u0011DI-\u0011g\u0011D\u001aQC_\u0005E\u0013\u0012=\u0015\u0006C\u0004S\u0005\u0001\u0007JG-";
        objectArray[125] = ",\"[\u001b]Ne+\u001fUd\u0244\u0015`\u0012\u0010\\]x2\u001bL\u0006^";
        objectArray[126] = "\u001eN5-\u0019A\u0011\f8'uUN\u001e`$\"\u0002\u0011C;H\u000f\u0004P\bg8\u0012ZN\u0001";
        objectArray[127] = "4=p&aJ(`r*_\n!zZ$9\u001a!bu 3qw:u+#\u001b,b~s_\u0001v6z,=\b.z\u0011";
        objectArray[128] = "z|\u001fz\u0010{q2Kq!\u0156\u0000wTq\u0010(b|\u001a%\u001b";
        objectArray[129] = "\u0001l<0j@[c9$\u000eKP`e:by\u0000&:m1.\u0000m5e>\u001e\u0002#51\u000e^\u0007,n<lW_`\u0005";
        objectArray[130] = "gOAru\rq\f\u001dq\u000e\u000bqA\u001dtb9-\rL\u0013>\b`M\u0010o>^n_}#h\u0012lP\u0001#>\u001c~=Mur\u001eqAM#|\f\u001cF\u000f/o\u0015\u007fPLsln";
        objectArray[131] = "S\\\u000f{\u001fBY\u001fMhpV^\u001b`\u0015@KO\u0017\\i@\u001dA\u00051eJ\u001dX\u0006Sl\u0012Q3";
        objectArray[132] = "b4cu\u0013C3qvvj_?qmx\u0006mn<3.V:1p\u007fp\u0016\u0004/v1tj";
        objectArray[133] = "+p=yf<8i|\u007f\u000fk2d%mX<h4{\u0001?c/y,}?5!k";
        objectArray[134] = "\u0006\u001fedj\u0004\u000bKh\u0000lZ\f\u001f\u000fitERDqmrO\u0006{";
        objectArray[135] = "lQc`:\u0017\u007f\u0011>;\u00000EuY=|L1\u00178.<\u0011j";
        objectArray[136] = "\u00104\u001e qPY=ZnH\u01af)p\nop\fR4]{$";
        objectArray[137] = "/|\u0014\u0007\u001b=; \u000b\u0019`\u01bdI~\u0014\u000e\u0003av}\n\u0018\fZ";
        objectArray[138] = "\"t[<QY9qU1:\\,k04WJ-\u0017P7UDz(S)CKAgQ|QF#n\t0:";
        objectArray[139] = "\\D\u0014^6\u001f\u0015MP\u0010\u000f\u0089e\u0000\u0000\u00117C\u001eDW\u0005c";
        objectArray[140] = "E\t3nQr\f^59\\\u001b\u05f49kn\f&\fP16\u0006y\u0007";
        objectArray[141] = "oGl4&\u0001r\u00059jZ\bm\\;w\u0004\u000fmF?\u000ba\u001dfXi4b\u0003pWR";
        objectArray[142] = "\\\u0014U\u0016,+\u0015\u001d\u0011X\u0015\u00b4e\u0001HLq4\\\f\u001cA";
        objectArray[143] = "\u0013\u001a\u0018\u001cI1B_\r\u001f0-N_\u0016\u0011\\\u001f\u001e\u001cGG0s\u001fG\u0010\nZ(GLHv";
        objectArray[144] = "\u0001<L\u0004j<PyY\u0007\u0013+PhF\u0002Dx\u0000:\u001cn(yUc^\u0004s!^;";
        objectArray[145] = "\u001fC&ey'\u0010\u0001+o\u00153O\u0013slBd\u0011D+\u0000%d@\u0014nyt!U\u0017";
        objectArray[146] = "Y\u0010(W\fb\u0010\u0019l\u00195\u028d`\u0001 \u0017^j\u000eV*\u000eJ";
        objectArray[147] = " \n+QS:i\u0003o\u001fj\u0519\u0019\u001b#\u0011\u00012wL)\b\u0015";
        objectArray[148] = "\u000f\u000b\u0019.%[F\u0002]`\u001cS6\u001c[`#\u000b\u000e\u0010\u000frz:ZK\u001e!-\u0002V\u001f\fx\u001c";
        objectArray[149] = "\u001f+dNP<NnqM) BnjCE\u0012\u0012-5\u001d)~\u0013vlXC%K}4$";
        objectArray[150] = "\tE+\"\r\u0016\u000eK/xu\u001e\u0003Z\u001fr\u0011\u0002\b&\u007fr\u001e\u000f\u0000@<|\u001f\u0005e";
        objectArray[151] = "\u0015\u001f0&g\u001bQH$rZ\u001bG\u000e\u0011\u007f!\u0001@\u0013+\u007f&\u0011*Kv#:\u0005T\u0014/t8\u001c*M\"ab]Q\tuu6`";
        objectArray[152] = "552bz\u001buo%d\u0011\u021f\u000f?i9wVed12/*\u007f>e6pHvf)]";
        objectArray[153] = "\u001eYVV:\bWP\u0012\u0018\u0003\u023e'\u001b\u001f];\u001bJI\u0016\u0001a\u0018";
        objectArray[154] = "\u0003Atp#YJH0>\u001a\u0418:\u0005`?\"\u0005AA7+v";
        objectArray[155] = "pWOqd)9^\u000b?]\u020aI\u0017\n%;4#LR.c";
        objectArray[156] = "J X\u0000\u0015\u007fW~F\tvj]cG\u001c\u001aX\t/\u001fAH\u000fKm\u001b\u001a\rl].G\u0019v4\f{A\u0007\u001coTp\u0019{";
        objectArray[157] = "H|\u0018\u000bbM\u00199\r\b\u001bZ\u0019(\u0012\rL\u000fIyJa'DA(\u0012\u000f}KD<";
        objectArray[158] = "?\u0016Z\u001fvPnSO\u001c\u000fLbST\u0012c~5\u0014\u000fL?)?IH\u0005bU?\u001fF\u0017\u000f";
        objectArray[159] = "YW)m\u0002J\u0010^m#;\u0409`\u0013=\"\u0003\u0016\u001bWj6W";
        objectArray[160] = "\u001d@oi{Z\u0016\u000e;bJ\u0277gSoi4I\u0001\u000e(!2";
        objectArray[161] = "7&7]pTfc\"^\tHjc9Pez:/c\u0006\tVu#8Lj@6\u007f;7";
        objectArray[162] = "T]c\fE'\u001dT'B|\u0557m\u001d&X\u001a:\u0007F~SB";
        objectArray[163] = "o^\u001dP\u0012\u0003&WY\u001e+\u0576V\u0015\u0002\u001c[\u000f*\u0015T\u0012I";
        objectArray[164] = "\u0005@_ a\u0016\u0016@T`]\u0003\u0001-\u0003al\u0003\u0006W\f#a\t";
        Object[] objectArray2 = objectArray;
        objectArray[165] = "\u0011\rn\n.A\u001bN,\u0019AA\u001cJ\u0001dqH\rF=\u0018q\u001e\u0003TP";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Step.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Step.j[n] = clazz = Class.forName(Step.l[n]);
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
        Field field = Step.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Step.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Step.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = Step.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Step.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Step.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Step.o(clazz3, string2, clazz2)) != null) {
                    Step.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Step.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Step.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Step.D(1065522368793579L, 0L);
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
        Method method = Step.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Step.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Step.C(l, l2);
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
                String string2 = Step.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Step.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Step.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Step.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Step.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Step.D(1065522368793579L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Step.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Step.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Step.D(1065522368793579L, 0L);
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
            if (c == 'Q' || c == '\u00ec' || c == '\u00e7' || c == '\u00c4') {
                field = Step.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Step.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Step.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Step" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Step.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Step.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Step.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

