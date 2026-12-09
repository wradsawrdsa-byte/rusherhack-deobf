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
import net.minecraft.class_10042;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1671;
import net.minecraft.class_1799;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_2743;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_2851;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.Rusherhack$33;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$238;
import org.rusherhack.client.impl.Rusherhack$239;
import org.rusherhack.client.impl.Rusherhack$269;
import org.rusherhack.client.impl.Rusherhack$287;
import org.rusherhack.client.impl.ElytraTweaks;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.events.game.EventCancellableImpl5;
import org.rusherhack.client.impl.field134;
import org.rusherhack.client.impl.field190;
import org.rusherhack.client.impl.field282;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ElytraFly
extends ToggleableModule {
    public final BooleanSetting field581;
    public final BooleanSetting string69;
    private boolean string35;
    public int string98;
    private final NumberSetting<Integer> method53;
    private final Timer field99;
    public boolean string17;
    private final NumberSetting<Float> field275;
    private final NumberSetting<Double> field600;
    public final BooleanSetting field352;
    private final NullSetting field277;
    private class_1671 field20;
    private final BooleanSetting decrypt7;
    private final NullSetting field37;
    private final NumberSetting<Double> field284;
    private final BooleanSetting method36;
    private final NumberSetting<Float> field186;
    private final BooleanSetting field229;
    private final NumberSetting<Integer> method37;
    private class_10185 field570;
    private final BooleanSetting field215;
    public final NumberSetting<Double> string14;
    public int field638;
    private final NumberSetting<Integer> invoke77;
    private final NullSetting invoke79;
    private final BooleanSetting field410;
    private final NumberSetting<Double> string131;
    private final BooleanSetting field626;
    private final Timer string32;
    public final BooleanSetting field172;
    public final NumberSetting<Double> method47;
    private float invoke84;
    private final BooleanSetting field204;
    private final NullSetting field424;
    private final ConcurrentLinkedQueue<class_2596<?>> string126;
    private final NumberSetting<Double> field448;
    private final BooleanSetting field304;
    private double field387;
    private final NumberSetting<Float> field577;
    private final BooleanSetting invoke101;
    public final NumberSetting<Integer> field290;
    private final NullSetting field592;
    private final NumberSetting<Integer> invoke136;
    private final EnumSetting<Rusherhack$238> string159;
    private final NullSetting invoke2;
    private final BooleanSetting invoke75;
    private final NumberSetting<Integer> field543;
    private final BooleanSetting field493;
    private final NumberSetting<Integer> field611;
    private final NumberSetting<Float> method16;
    private final BooleanSetting field628;
    private final Timer J;
    public final NumberSetting<Integer> field461;
    private final NumberSetting<Double> field205;
    public final EnumSetting<Rusherhack$239> field121;
    private final BooleanSetting invoke85;
    private final BooleanSetting string86;
    private final EnumSetting<Rusherhack$287> field42;
    private final NumberSetting<Float> field571;
    public final NumberSetting<Integer> field351;
    public final NumberSetting<Double> field178;
    private final BindSetting field468;
    private final NumberSetting<Float> v;
    private float field586;
    private final BooleanSetting field523;
    private final BooleanSetting field373;
    private boolean field33;
    private final BooleanSetting string100;
    private int method41;
    private final BooleanSetting method38;
    private final BooleanSetting invoke32;
    private final BooleanSetting field564;
    private final BooleanSetting field219;
    private final EnumSetting<Rusherhack$269> field531;
    private final BooleanSetting invoke62;
    private final ConcurrentLinkedQueue<Long> field179;
    public final NumberSetting<Float> invoke87;
    private final NullSetting string66;
    private boolean field228;
    private final NumberSetting<Integer> invoke29;
    private final NumberSetting<Float> field144;
    private final BooleanSetting string19;
    private final NumberSetting<Double> field243;
    private final BooleanSetting field53;
    private final Rusherhack$33 method10;
    private final BooleanSetting field548;
    public static ElytraFly field539;
    private final NumberSetting<Double> invoke57;
    public final NumberSetting<Double> string76;
    private float field246;
    private final BooleanSetting string122;
    public final BooleanSetting string40;
    public boolean field51;
    private final NumberSetting<Integer> string73;
    public Timer invoke69;
    public int string56;
    private final BooleanSetting invoke102;
    private int field57;
    private final BooleanSetting field444;
    private final BooleanSetting field77;
    private boolean string10;
    private final NumberSetting<Double> field566;
    public boolean string22;
    public final BooleanSetting field193;
    private final NumberSetting<Float> t;
    private final BooleanSetting field115;
    public int field168;
    private final NumberSetting<Float> string54;
    public final BooleanSetting field136;
    private static Setting[] field185;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean r() {
        double d;
        block57: {
            double d2;
            ElytraFly module_C7F15E;
            Setting[] settingArray;
            block55: {
                block56: {
                    block54: {
                        int n;
                        block51: {
                            block53: {
                                block49: {
                                    block50: {
                                        block47: {
                                            long l = a ^ 0x20FB0487A0A1L;
                                            settingArray = ElytraFly.field22();
                                            module_C7F15E = this;
                                            try {
                                                try {
                                                    n = ((Boolean)module_C7F15E.method36.getValue()).booleanValue();
                                                    if (settingArray == null) break block47;
                                                    if (n == 0) {
                                                        return 5 >> 3 != 0;
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            n = ((Boolean)module_C7F15E.field628.getValue()).booleanValue();
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (settingArray == null) break block49;
                                                        if (n == 0) break block50;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    float f = Globals.mc.field_1724.method_36455() - 0.0f;
                                                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                                                    if (settingArray == null) break block49;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (n < 0) {
                                                    return (3 & 4) != 0;
                                                }
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    n = ItemUtils.isGlideable(Globals.mc.field_1724.method_6118(class_1304.field_6174)) ? 1 : 0;
                                }
                                try {
                                    block52: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (settingArray == null) break block51;
                                                            if (n != 0) break block52;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        n = ((Boolean)ElytraTweaks.q.field49.getValue()).booleanValue() ? 1 : 0;
                                                        if (settingArray == null) break block51;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    if (n == 0) break block53;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                n = ElytraTweaks.q.field476 ? 1 : 0;
                                                if (settingArray == null) break block51;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (n == 0) break block53;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    n = 1;
                                    break block51;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            n = 0;
                        }
                        int n2 = n;
                        try {
                            int n3;
                            try {
                                n3 = n2;
                                if (settingArray == null) return n3 != 0;
                                if (n3 != 0) break block54;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            n3 = 2 & 5;
                            return n3 != 0;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    d2 = module_C7F15E.field429((4 ^ 5) != 0);
                    try {
                        try {
                            double d = d2 - 4.0;
                            d = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                            if (settingArray == null) break block55;
                            if (d <= 0) break block56;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        module_C7F15E.string10 = 3 & 5;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                d = (double)module_C7F15E.invoke69.passed(500.0);
            }
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (settingArray == null) return (boolean)d;
                                    if (d == false) break block57;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                double d = d2 - 4.0;
                                d = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                if (settingArray == null) return (boolean)d;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            if (d > 0) break block57;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        d = (double)module_C7F15E.string10;
                        if (settingArray == null) return (boolean)d;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    if (d == false) {
                        return (2 ^ 3) != 0;
                    }
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        d = 0.0;
        return (boolean)d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double field429(boolean bl) {
        int n;
        long l = a ^ 0x7A993D1F88B1L;
        ElytraFly module_C7F15E = class_243Array;
        class_243[] class_243Array = Globals.mc.field_1724.method_5829();
        class_243[] class_243Array2 = new class_243[5];
        class_243Array2[3 ^ 3] = new class_243(class_243Array.field_1323, class_243Array.field_1322, class_243Array.field_1321);
        class_243Array2[3 & 5] = new class_243(class_243Array.field_1320, class_243Array.field_1322, class_243Array.field_1321);
        class_243Array2[2] = new class_243(class_243Array.field_1320, class_243Array.field_1322, class_243Array.field_1324);
        class_243Array2[3] = new class_243(class_243Array.field_1323, class_243Array.field_1322, class_243Array.field_1324);
        class_243Array2[4] = Globals.mc.field_1724.method_73189();
        class_243Array = class_243Array2;
        Setting[] settingArray = ElytraFly.field22();
        double d = 999.0;
        int n2 = class_243Array.length;
        int n3 = n = 3 & 4;
        while (true) {
            block13: {
                class_3965 class_39652;
                class_243 class_2432;
                block12: {
                    class_3959.class_242 class_2422;
                    class_3959.class_3960 class_39602;
                    class_243 class_2433;
                    class_243 class_2434;
                    class_3959 class_39592;
                    class_3959 class_39593;
                    block11: {
                        block10: {
                            if (n3 >= n2) {
                                return d;
                            }
                            class_2432 = class_243Array[n];
                            try {
                                class_3959 class_39594;
                                class_39593 = class_39594;
                                class_39592 = class_39594;
                                class_243 class_2435 = class_2432;
                                class_2434 = class_2435;
                                class_2433 = class_2435.method_1023(0.0, 5.0, 0.0);
                                class_39602 = class_3959.class_3960.field_17558;
                                if (!bl) break block10;
                                class_2422 = class_3959.class_242.field_1348;
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                        }
                        class_2422 = class_3959.class_242.field_1347;
                    }
                    class_39593(class_2434, class_2433, class_39602, class_2422, Globals.mc.field_1724);
                    class_39652 = GlobalsImpl11.string82(class_39592);
                    try {
                        class_3965 class_39653;
                        try {
                            if (settingArray == null) break block12;
                            if (class_39652.method_17783() != class_239.class_240.field_1332) break block13;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        class_39652 = class_39653;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                double d2 = class_39652.method_17784().method_1022(class_2432);
                try {
                    n3 = d2 == d ? 0 : (d2 < d ? -1 : 1);
                    if (settingArray == null) continue;
                    if (n3 >= 0) break block13;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                d = d2;
            }
            n3 = ++n;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(stage=Stage.PRE)
    private void T(EventUpdate var1_1) {

    }
    @Subscribe(stage=Stage.ALL)
    private void string29(EventMove var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [32[TRYBLOCK]], but top level block is 131[SWITCH]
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

    private boolean invoke103() {
        double d;
        block19: {
            block20: {
                class_746 class_7462;
                ElytraFly module_C7F15E;
                Setting[] settingArray;
                block17: {
                    block18: {
                        boolean bl;
                        block15: {
                            long l = a ^ 0x14D4935F9DACL;
                            settingArray = ElytraFly.field22();
                            module_C7F15E = class_2432;
                            try {
                                block16: {
                                    try {
                                        try {
                                            try {
                                                bl = (Boolean)module_C7F15E.field204.getValue();
                                                if (settingArray == null) break block15;
                                                if (bl) {
                                                }
                                                break block16;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            class_7462 = Globals.mc.field_1724;
                                            if (settingArray != null) {
                                            }
                                            break block17;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (class_7462.method_6128()) break block18;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                bl = false;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                        }
                        return bl;
                    }
                    class_7462 = Globals.mc.field_1724;
                }
                class_243 class_2432 = class_7462.method_18798();
                try {
                    try {
                        double unused1 = Math.sqrt(class_2432.field_1352 * class_2432.field_1352 + class_2432.field_1350 * class_2432.field_1350) * 20.0;
                        double d2 = module_C7F15E.field429((3 & 5) != 0) - 1.0;
                        d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                        if (settingArray == null) break block19;
                        if (d < 0) {
                        }
                        break block20;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            d = 0.0;
        }
        return (boolean)d;
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field422(EventInputTick var1_2) {

    }
    private boolean field575() {
        int n;
        block54: {
            block55: {
                Setting[] settingArray;
                block52: {
                    ElytraFly module_C7F15E;
                    block53: {
                        int n2;
                        block50: {
                            block51: {
                                block48: {
                                    block49: {
                                        int n3;
                                        block45: {
                                            block46: {
                                                long l = a ^ 0x15003DE700AL;
                                                settingArray = ElytraFly.field22();
                                                module_C7F15E = this;
                                                try {
                                                    block47: {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        n3 = ((Boolean)module_C7F15E.field548.getValue()).booleanValue();
                                                                        if (settingArray == null) break block45;
                                                                        if (n3 != 0) {
                                                                        }
                                                                        break block46;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw ElytraFly.a(matchException);
                                                                    }
                                                                    n3 = module_C7F15E.invoke69.passed(300.0);
                                                                    if (settingArray == null) break block45;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw ElytraFly.a(matchException);
                                                                }
                                                                if (n3 != 0) {
                                                                }
                                                                break block47;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            if (module_C7F15E.field121.getValue() != Rusherhack$239.BOOST) break block46;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                    }
                                                    n3 = 1;
                                                    break block45;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            n3 = 0;
                                        }
                                        n2 = n3;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n = Globals.mc.field_1690.field_1903.method_1434();
                                                        if (settingArray == null) break block48;
                                                        if (n != 0) break block49;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    n = n2;
                                                    if (settingArray == null) break block48;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (n == 0) {
                                                }
                                                break block49;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            return 5 >> 3;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    n = Globals.mc.field_1724.method_31549().field_7479;
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block50;
                                        if (n != 0) {
                                        }
                                        break block51;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    return 3 >> 2;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            n = ((Boolean)module_C7F15E.field564.getValue()).booleanValue();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (settingArray == null) break block52;
                                                if (n != 0) {
                                                }
                                                break block53;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            double d = Globals.mc.field_1724.method_18798().field_1351 - 0.0;
                                            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                            if (settingArray == null) break block52;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (n < 0) break block53;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    n = n2;
                                    if (settingArray == null) break block52;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                if (n == 0) {
                                }
                                break block53;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            return (3 & 4) != 0;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    module_C7F15E.field246 = ((Float)module_C7F15E.field275.getValue()).floatValue();
                    n = Globals.mc.field_1724.method_23668() ? 1 : 0;
                }
                try {
                    try {
                        if (settingArray == null) break block54;
                        if (n != 0) {
                        }
                        break block55;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    Globals.mc.field_1724.field_3944.method_52787(new class_2848(Globals.mc.field_1724, class_2848.class_2849.field_12982));
                    return (4 ^ 5) != 0;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    private void field194(String object) {
        long l = a ^ 0x28AF79B33161L;
        ElytraFly module_C7F15E = object2;
        Object object2 = object;
        object = module_C7F15E;
        try {
            if (((Boolean)((ElytraFly)object).field304.getValue()).booleanValue()) {
                ChatUtils.print((String)object2);
            }
        }
        catch (MatchException matchException) {
            throw ElytraFly.a(matchException);
        }
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void g(EventPacket$Receive eventPacket$Receive) {
        block31: {
            int n;
            ElytraFly module_C7F15E;
            long l;
            block32: {
                Setting[] settingArray;
                block30: {
                    int n2;
                    block29: {
                        int n3;
                        block27: {
                            block28: {
                                l = a ^ 0x71426FFD8FA0L;
                                settingArray = ElytraFly.field22();
                                module_C7F15E = class_25962;
                                class_2596<?> class_25962 = eventPacket$Receive.getPacket();
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n2 = class_25962 instanceof class_2743;
                                                        if (settingArray == null) break block27;
                                                        if (n2 != 0) {
                                                        }
                                                        break block28;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    n2 = ((class_2743)class_25962).method_11818();
                                                    n3 = Globals.mc.field_1724.method_5628();
                                                    if (settingArray == null) break block29;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (n2 == n3) {
                                                }
                                                break block28;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            n2 = eventPacket$Receive.isCancelled() ? 1 : 0;
                                            if (settingArray == null) break block27;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (n2 != 0) break block28;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    n2 = 2 ^ 3;
                                    break block29;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            n2 = 0;
                        }
                        n3 = 1;
                    }
                    int n4 = n2;
                    try {
                        try {
                            n = n4;
                            if (settingArray == null) break block30;
                            if (n != 0) {
                            }
                            break block31;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        n = ((Rusherhack$239)((Object)module_C7F15E.field121.getValue())).equals((Object)Rusherhack$239.BOUNCE) ? 1 : 0;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                try {
                    try {
                        if (settingArray == null) break block32;
                        if (n != 0) {
                        }
                        break block31;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    n = ((Boolean)module_C7F15E.field548.getValue()).booleanValue() ? 1 : 0;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            try {
                if (n != 0) {
                    long unused0 = 0x88042C9FB3A82BBL ^ l;
                    module_C7F15E.string56 = (int)20;
                    module_C7F15E.field194(ItemUtils.$("g\\u001Fl\\u0014z\\u001Ae\\u0001}\\u0011j\\u0016z"));
                }
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
    }

    @Subscribe
    private void i(EventEntity$Remove object) {
        block17: {
            long l = a ^ 0x3D5D3CA29803L;
            Setting[] settingArray = ElytraFly.field22();
            ElytraFly module_C7F15E = object3;
            if (((Rusherhack$239)((Object)module_C7F15E.field121.getValue())).equals((Object)Rusherhack$239.FIREWORK)) {
                Object object2;
                block16: {
                    object2 = object3 = ((EventEntity)object).getEntity();
                    try {
                        try {
                            if (settingArray == null) break block16;
                            if (!(object2 instanceof class_1671)) break block17;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        object2 = object3;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                object = (class_1671)object2;
                if (((Rusherhack$287)((Object)module_C7F15E.field42.getValue())).equals((Object)Rusherhack$287.DYNAMIC)) {
                    boolean bl;
                    block19: {
                        class_1309 class_13092;
                        block18: {
                            Object object3 = (IMixinFireworkRocketEntity)object;
                            try {
                                try {
                                    class_13092 = object3.getAttachedEntity();
                                    if (settingArray == null) break block18;
                                    if (class_13092 != null) {
                                    }
                                    break block17;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                class_13092 = object3.getAttachedEntity();
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                        }
                        try {
                            try {
                                bl = class_13092.equals(Globals.mc.field_1724);
                                if (settingArray == null) break block19;
                                if (!bl) break block17;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            ElytraFly module_C7F15E2 = module_C7F15E;
                            bl = module_C7F15E2.field172((Boolean)module_C7F15E2.method38.getValue());
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    if (bl) {
                        // empty if block
                    }
                }
            }
        }
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block9: {
            block10: {
                long l = a ^ 0x1CE8BA99FAA3L;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                bl = this.string17;
                                if (settingArray == null) break block9;
                                if (bl) break block10;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            bl = super.isListening();
                            if (settingArray == null) break block9;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        if (bl) {
                        }
                        break block10;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    return 3 >> 1;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x17BC5D5F67DBL;
        return this.field121.getDisplayValue();
    }

    private void string132() {
        ElytraFly module_C7F15E;
        block16: {
            ElytraFly module_C7F15E2;
            float f;
            float f2;
            block17: {
                float f3;
                block14: {
                    long l = a ^ 0x30E1A0E8D67DL;
                    module_C7F15E = this;
                    ElytraFly module_C7F15E3 = module_C7F15E;
                    f2 = module_C7F15E3.field601();
                    f = ((Float)module_C7F15E3.method16.getValue()).floatValue();
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            block15: {
                                try {
                                    try {
                                        float f4 = module_C7F15E.field586 - f2;
                                        f3 = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                                        if (settingArray == null) break block14;
                                        if (f3 < 0) {
                                        }
                                        break block15;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    module_C7F15E.field586 = Math.min(module_C7F15E.field586 + f, f2);
                                    if (settingArray != null) break block16;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            module_C7F15E2 = module_C7F15E;
                            if (settingArray != null) {
                            }
                            break block17;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        float f5 = module_C7F15E2.field586 - f2;
                        f3 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                if (f3 <= 0) break block16;
                module_C7F15E2 = module_C7F15E;
            }
            module_C7F15E2.field586 = Math.max(module_C7F15E2.field586 - f, f2);
        }
        Globals.mc.field_1724.method_36457(module_C7F15E.field586);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void method35(EventUpdate var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[TRYBLOCK]], but top level block is 69[SWITCH]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void string115(EventCancellableImpl5 object) {
        boolean bl;
        block42: {
            Setting[] settingArray;
            block36: {
                block37: {
                    block38: {
                        Object object2;
                        block39: {
                            block41: {
                                int n;
                                block40: {
                                    long l = a ^ 0x3C9B41B9039EL;
                                    settingArray = ElytraFly.field22();
                                    ElytraFly module_C7F15E = object3;
                                    Object object3 = object;
                                    object = module_C7F15E;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl = ((Event)object3).getStage().equals((Object)Stage.ON);
                                                                        if (settingArray == null) break block36;
                                                                        if (!bl) break block37;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw ElytraFly.a(matchException);
                                                                    }
                                                                    bl = ((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).equals((Object)Rusherhack$239.BOUNCE);
                                                                    if (settingArray == null) break block36;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw ElytraFly.a(matchException);
                                                                }
                                                                if (!bl) break block37;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            object2 = object;
                                                            if (settingArray == null) break block38;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        if (!((ElytraFly)object2).field51) break block39;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    n = ((EventCancellableImpl5)object3).m();
                                                    if (settingArray == null) break block40;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (n != 0) break block39;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            object2 = object;
                                            if (settingArray == null) break block38;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        n = ((ElytraFly)object2).string56;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n > 0) break block39;
                                                        if (settingArray == null) return;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    if (!ElytraFly.invoke32((4 ^ 5) != 0, (3 & 4) != 0, 5 >> 3, (3 & 5) != 0)) break block39;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                Globals.mc.field_1724.method_23669();
                                                if (settingArray == null) return;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (Globals.mc.method_1542()) break block39;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (!((Boolean)((ElytraFly)object).field215.getValue()).booleanValue()) break block41;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    Globals.mc.field_1724.field_3944.method_52787(new class_2848(Globals.mc.field_1724, class_2848.class_2849.field_12982));
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            Globals.mc.field_1724.field_3944.method_52787(new class_2848(Globals.mc.field_1724, class_2848.class_2849.field_12982));
                        }
                        object2 = object;
                    }
                    ((ElytraFly)object2).field51 = ((EventCancellableImpl5)object3).m();
                    return;
                }
                bl = Globals.mc.field_1724.method_24828();
            }
            try {
                try {
                    if (settingArray == null) break block42;
                    if (bl) return;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                bl = ((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).equals((Object)Rusherhack$239.PACKET);
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        try {
            if (!bl) return;
            ((EventCancellable)object3).setCancelled((2 ^ 3) != 0);
            return;
        }
        catch (MatchException matchException) {
            throw ElytraFly.a(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void field547(EventPacket$Send object) {
        block13: {
            ElytraFly module_C7F15E;
            Setting[] settingArray;
            block12: {
                Object object2;
                block11: {
                    long l = a ^ 0x51CEDAE08CA5L;
                    settingArray = ElytraFly.field22();
                    module_C7F15E = object3;
                    object2 = object3 = ((EventPacket)object).getPacket();
                    try {
                        try {
                            if (settingArray == null) break block11;
                            if (!(object2 instanceof class_2848)) return;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        object2 = object3;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                try {
                    if (((class_2848)object2).method_12365() != class_2848.class_2849.field_12982) return;
                    if (!((Event)object).getStage().equals((Object)Stage.PRE)) break block12;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                Object object3 = ServerStateImpl.field482.getInput();
                if (!((class_10185)object3).comp_3163()) return;
                object = new InputBuilder(ServerStateImpl.field482.getInput());
                ((InputBuilder)object).jump(3 >> 2);
                Globals.mc.field_1724.field_3944.method_52787(new class_2851(((InputBuilder)object).build()));
                module_C7F15E.field570 = object3;
                return;
            }
            try {
                ElytraFly module_C7F15E2;
                try {
                    module_C7F15E2 = module_C7F15E;
                    if (settingArray == null) break block13;
                    if (module_C7F15E2.field570 == null) return;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                Globals.mc.field_1724.field_3944.method_52787(new class_2851(module_C7F15E.field570));
                module_C7F15E2 = module_C7F15E;
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        module_C7F15E2.field570 = null;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void string137(EventTravel var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 17[SWITCH]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        float f;
        block6: {
            block5: {
                class_746 class_7462;
                block4: {
                    long l = a ^ 0x1FACB6B684C8L;
                    Setting[] settingArray = ElytraFly.field22();
                    try {
                        try {
                            ElytraFly module_C7F15E = this;
                            ElytraFly module_C7F15E2 = module_C7F15E;
                            ElytraFly module_C7F15E3 = this;
                            module_C7F15E3.string98 = 3 >> 2;
                            module_C7F15E3.field387 = 0.0;
                            module_C7F15E.method10.field439((3 ^ 3) != 0);
                            class_7462 = Globals.mc.field_1724;
                            if (settingArray == null) break block4;
                            if (class_7462 == null) break block5;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        class_7462 = Globals.mc.field_1724;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                f = class_7462.method_36455();
                break block6;
            }
            f = 0.0f;
        }
        module_C7F15E2.field586 = f;
        ElytraFly module_C7F15E = this;
        ElytraFly module_C7F15E4 = this;
        this.string35 = 3 >> 2;
        this.method41 = 3 & 4;
        module_C7F15E4.field228 = this.method41;
        module_C7F15E4.field168 = 3 ^ 3;
        module_C7F15E.field179.clear();
        module_C7F15E.field99.reset();
        module_C7F15E.field20 = null;
    }

    private boolean field341() {
        int n;
        block20: {
            block21: {
                long l = a ^ 0x13101DD4E1CAL;
                Setting[] settingArray = ElytraFly.field22();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n = ((Boolean)this.invoke85.getValue()).booleanValue();
                                                if (settingArray == null) break block20;
                                                if (n != 0) {
                                                }
                                                break block21;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            n = Globals.mc.field_1724.method_6128();
                                            if (settingArray == null) break block20;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (n != 0) {
                                        }
                                        break block21;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    double d = Globals.mc.field_1724.method_23318() - (double)((Integer)this.invoke136.getValue()).intValue();
                                    n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                    if (settingArray == null) break block20;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                if (n < 0) {
                                }
                                break block21;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            n = this.string59() ? 1 : 0;
                            if (settingArray == null) break block20;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        if (n == 0) {
                        }
                        break block21;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void invoke128(EventPlayerUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 20[SWITCH]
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
    private void field619(EventTimerSpeed object) {
        long l = a ^ 0x44F877E5B7EL;
        ElytraFly module_C7F15E = object2;
        Object object2 = object;
        object = module_C7F15E;
        try {
            if (((Boolean)((ElytraFly)object).string19.getValue()).booleanValue()) {
                ((EventTimerSpeed)object2).setSpeed(((ElytraFly)object).field246);
            }
        }
        catch (MatchException matchException) {
            throw ElytraFly.a(matchException);
        }
    }

    public void field506() {
        ElytraFly module_C7F15E;
        long l = a ^ 0x70C40B85E4A3L;
        ElytraFly module_C7F15E2 = module_C7F15E = class_25962;
        while (true) {
            class_2596<?> class_25962 = module_C7F15E2.string126.poll();
            try {
                if (class_25962 == null) break;
                class_2596<?> class_25963 = class_25962;
                PingSpoof.field564(class_25963);
                long unused0 = 0x22AD3D9BE70BD870L ^ l;
                module_C7F15E.field194("sent queued packet " + class_25963.getClass().getSimpleName());
                module_C7F15E2 = module_C7F15E;
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private float field601() {
        block43: {
            Object object;
            block44: {
                int n;
                long l;
                block42: {
                    ElytraFly module_C7F15E;
                    Setting[] settingArray;
                    block38: {
                        block41: {
                            int n2;
                            int n3;
                            block40: {
                                ElytraFly module_C7F15E2;
                                block39: {
                                    boolean bl;
                                    block35: {
                                        block37: {
                                            block36: {
                                                block33: {
                                                    block34: {
                                                        l = a ^ 0x76FBC115811FL;
                                                        settingArray = ElytraFly.field22();
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl = (Boolean)this.invoke85.getValue();
                                                                        if (settingArray == null) break block33;
                                                                        if (!bl) break block34;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw ElytraFly.a(matchException);
                                                                    }
                                                                    bl = this.string59();
                                                                    if (settingArray == null) break block33;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw ElytraFly.a(matchException);
                                                                }
                                                                if (!bl) break block34;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            this.string35 = 5 >> 2;
                                                            this.method41 = 5 >> 3;
                                                            return ((Float)this.field577.getValue()).floatValue();
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                    }
                                                    ElytraFly module_C7F15E3 = this;
                                                    module_C7F15E3.method41 += 2 ^ 3;
                                                    bl = module_C7F15E3.string35;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block35;
                                                                if (!bl) break block36;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            module_C7F15E2 = this;
                                                            if (settingArray == null) break block37;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        if (module_C7F15E2.method41 < (Integer)module_C7F15E2.field543.getValue()) break block36;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    this.string35 = 3 ^ 3;
                                                    this.method41 = 3 & 4;
                                                    long unused1 = 0x7E6334C4C2AE988FL ^ l;
                                                    this.field194("DIVING AT Y LEVEL " + Globals.mc.field_1724.method_23318());
                                                    module_C7F15E = this;
                                                    break block38;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            module_C7F15E2 = this;
                                        }
                                        try {
                                            if (settingArray == null) break block39;
                                            bl = module_C7F15E2.string35;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    if (bl) break block41;
                                    module_C7F15E2 = this;
                                }
                                try {
                                    try {
                                        int n2 = module_C7F15E2.method41;
                                        n2 = (Integer)module_C7F15E2.field611.getValue();
                                        if (settingArray == null) break block40;
                                        if (n3 < n2) break block41;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    int n2 = 3;
                                    n2 = 3;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            this.string35 = 3 & 5;
                            this.method41 = n3 ^ n2;
                            long unused2 = 0x7257DE6CBB768E98L ^ l;
                            this.field194("CLIMBING AT Y LEVEL " + Globals.mc.field_1724.method_23318());
                        }
                        module_C7F15E = this;
                    }
                    try {
                        try {
                            try {
                                n = module_C7F15E.string35;
                                if (settingArray == null) break block42;
                                if (n == 0) break block43;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            object = Globals.mc.field_1724.method_18798();
                            if (settingArray == null) break block44;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        double d = ((class_243)object).field_1351 - 0.2;
                        n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                try {
                    if (n < 0) {
                        if (this.method41 >= 20) {
                            // empty if block
                        }
                    }
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                object = this.v.getValue();
            }
            return ((Float)object).floatValue();
        }
        return ((Float)this.field571.getValue()).floatValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ElytraFly() {
        super("ElytraFly", "Fly easier with elytras", ModuleCategory.MOVEMENT);
        block10: {
            boolean bl;
            block12: {
                block11: {
                    Setting[] settingArray;
                    block9: {
                        long l;
                        block8: {
                            l = a ^ 0x3C525BC270CL;
                            long unused0 = 0xD550C0D0F84037DL ^ l;
                            long unused1 = 0x9F5AFC84207E64DL ^ l;
                            ElytraFly module_C7F15E = this;
                            long unused2 = 0x4A739A259750C53CL ^ l;
                            this.field121 = new EnumSetting<Rusherhack$239>("Mode", Rusherhack$239.CONTROL);
                            ElytraFly module_C7F15E2 = this;
                            long unused3 = 0x14D69F6C1A491672L ^ l;
                            long unused4 = 0xD0F14DE9F01A56BL ^ l;
                            module_C7F15E.string100 = new BooleanSetting("TakeOff", "Automatically take off when you jump", (3 & 5) != 0).setVisibility(() -> {
                                long l = a ^ 0x133EDB7826A0L;
                                try {
                                    if (this.field121.getValue() != Rusherhack$239.PACKET) {
                                        return (4 ^ 5) != 0;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                return false;
                            });
                            ElytraFly module_C7F15E3 = this;
                            long unused5 = 0x42B80A066800C682L ^ l;
                            long unused6 = 0x7D77861510035D7L ^ l;
                            module_C7F15E3.field564 = new BooleanSetting("Descending", "Only activate when you are falling back down; Useful for 1.12.2 servers", (4 ^ 5) != 0);
                            ElytraFly module_C7F15E4 = this;
                            long unused7 = 0x1E5B60CCF2D972AL ^ l;
                            module_C7F15E3.field275 = new NumberSetting<Float>("Timer", Float.valueOf(1.0f), Float.valueOf(0.05f), Float.valueOf(1.0f)).incremental(0.05f);
                            ElytraFly module_C7F15E5 = this;
                            long unused8 = 0x1C72E73D3F4EF1CL ^ l;
                            long unused9 = 0x3FB27C2C570148B0L ^ l;
                            module_C7F15E4.field548 = new BooleanSetting("AutoRedeploy", "Automatically redeploy into elytra if the server un-deploys you", (2 ^ 3) != 0).setVisibility(() -> {
                                long l = a ^ 0x4A183470E6E8L;
                                try {
                                    if (this.field121.getValue() != Rusherhack$239.PACKET) {
                                        return (4 ^ 5) != 0;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                return false;
                            });
                            ElytraFly module_C7F15E6 = this;
                            long unused10 = 0xCE91E2BED5CD97L ^ l;
                            module_C7F15E6.string19 = new BooleanSetting("UseTimer", (3 & 5) != 0);
                            ElytraFly module_C7F15E7 = this;
                            long unused11 = 0x203C7341BA802C4DL ^ l;
                            module_C7F15E6.invoke102 = new BooleanSetting("PauseInLiquids", 5 >> 2).setVisibility(() -> {
                                block9: {
                                    Rusherhack$239 enum_99D23D;
                                    Object t;
                                    block8: {
                                        long l = a ^ 0x377CF79AEBE7L;
                                        Setting[] settingArray = ElytraFly.field22();
                                        try {
                                            try {
                                                t = this.field121.getValue();
                                                enum_99D23D = Rusherhack$239.OFF;
                                                if (settingArray == null) break block8;
                                                if (t != enum_99D23D) {
                                                }
                                                break block9;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            t = this.field121.getValue();
                                            enum_99D23D = Rusherhack$239.BOUNCE;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    try {
                                        if (t != enum_99D23D) {
                                            return (4 ^ 5) != 0;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                return false;
                            });
                            ElytraFly module_C7F15E8 = this;
                            long unused12 = 0x2E0ED243BED77C7CL ^ l;
                            this.field37 = new NullSetting("Control Settings").setVisibility(() -> {
                                long l = a ^ 0x766CF02EBA84L;
                                try {
                                    if (this.field121.getValue() == Rusherhack$239.CONTROL) {
                                        return 3 >> 1;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                return false;
                            });
                            ElytraFly module_C7F15E9 = this;
                            ElytraFly module_C7F15E10 = this;
                            long unused13 = 0x2F158E562FA503D3L ^ l;
                            module_C7F15E10.field600 = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0).incremental(0.01);
                            ElytraFly module_C7F15E11 = this;
                            long unused14 = 0x3536F7F68C8418A1L ^ l;
                            module_C7F15E9.invoke57 = new NumberSetting<Double>("VerticalSpeed", 1.0, 0.1, 10.0).incremental(0.1);
                            ElytraFly module_C7F15E12 = this;
                            long unused15 = 0x4B786F2EF2678204L ^ l;
                            module_C7F15E11.field531 = new EnumSetting<Rusherhack$269>("Ascend", Rusherhack$269.JUMP);
                            ElytraFly module_C7F15E13 = this;
                            long unused16 = 0x39C58E335A23D04AL ^ l;
                            module_C7F15E9.field566 = new NumberSetting<Double>("GlideSpeed", 0.0, 0.0, 0.1);
                            ElytraFly module_C7F15E14 = this;
                            long unused17 = 0x3BA121FACAAAEA05L ^ l;
                            module_C7F15E9.field592 = new NullSetting("Firework Settings").setVisibility(() -> {
                                long l = a ^ 0x2D68A68E1DB3L;
                                try {
                                    if (this.field121.getValue() == Rusherhack$239.FIREWORK) {
                                        return (4 ^ 5) != 0;
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                return false;
                            });
                            ElytraFly module_C7F15E15 = this;
                            ElytraFly module_C7F15E16 = this;
                            long unused18 = 0x777D91DC6CB4FE64L ^ l;
                            module_C7F15E16.string86 = new BooleanSetting("Control", 5 >> 2);
                            ElytraFly module_C7F15E17 = this;
                            long unused19 = 0x7F5D2B4BAF5A3A51L ^ l;
                            module_C7F15E15.string122 = new BooleanSetting("Strict", (2 ^ 3) != 0);
                            ElytraFly module_C7F15E18 = this;
                            long unused20 = 0x2A4C50629A0140A2L ^ l;
                            long unused21 = 0x30EFDF247219E00L ^ l;
                            module_C7F15E17.method38 = new BooleanSetting("Inventory", "Pulls fireworks from the inventory instead of just hotbar", 5 >> 2);
                            ElytraFly module_C7F15E19 = this;
                            long unused22 = 0x4FC036E74E1B88DBL ^ l;
                            module_C7F15E15.field42 = new EnumSetting<Rusherhack$287>("DelayMode", Rusherhack$287.DYNAMIC);
                            ElytraFly module_C7F15E20 = this;
                            long unused23 = 0x23382919B8A8CE47L ^ l;
                            module_C7F15E15.invoke29 = new NumberSetting<Integer>("StaticDelay", (int)30, (int)10, (int)52).setVisibility(() -> {
                                long l = a ^ 0x346F4EB311D4L;
                                return ((Rusherhack$287)((Object)((Object)this.field42.getValue()))).equals((Object)Rusherhack$287.STATIC);
                            });
                            settingArray = ElytraFly.field22();
                            try {
                                try {
                                    ElytraFly module_C7F15E21 = this;
                                    long unused24 = 0x79EE5727CA7528EFL ^ l;
                                    this.invoke79 = new NullSetting("Boost Settings").setVisibility(() -> {
                                        long l = a ^ 0x1587691D0CEAL;
                                        try {
                                            if (this.field121.getValue() == Rusherhack$239.BOOST) {
                                                return (2 ^ 3) != 0;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        return false;
                                    });
                                    ElytraFly module_C7F15E22 = this;
                                    ElytraFly module_C7F15E23 = this;
                                    long unused25 = 0x320A6D24C0572CFEL ^ l;
                                    module_C7F15E23.invoke32 = new BooleanSetting("Automatic", 3 >> 1);
                                    ElytraFly module_C7F15E24 = this;
                                    long unused26 = 0x7AF52C7115AB9464L ^ l;
                                    long unused27 = 0x4E9D35789B42887EL ^ l;
                                    module_C7F15E22.string73 = new NumberSetting<Integer>("BoostTicks", "Number of ticks to boost for", (int)50, 3 >> 2, (int)60);
                                    ElytraFly module_C7F15E25 = this;
                                    long unused28 = 0x5ED05E96FBADAB2L ^ l;
                                    long unused29 = 0x522DF4DF54FC00FFL ^ l;
                                    module_C7F15E24.method53 = new NumberSetting<Integer>("TargetY", "The minimum Y level to ascend to", (int)200, (int)100, (int)400);
                                    ElytraFly module_C7F15E26 = this;
                                    long unused30 = 0x3A38A4439CBB2E1CL ^ l;
                                    long unused31 = 0x27C3CE0DD21BAF57L ^ l;
                                    module_C7F15E22.invoke77 = new NumberSetting<Integer>("MaximumY", "The maximum Y level to ascend to", (int)300, (int)200, (int)500);
                                    ElytraFly module_C7F15E27 = this;
                                    long unused32 = 0x141D4479D28B8FC9L ^ l;
                                    long unused33 = 0x1C491FC136C40379L ^ l;
                                    module_C7F15E22.field144 = new NumberSetting<Float>("EmergeSpeed", "Speed required to start ascending in km/h", Float.valueOf(140.0f), Float.valueOf(10.0f), Float.valueOf(140.0f)).incremental(0.5);
                                    ElytraFly module_C7F15E28 = this;
                                    long unused34 = 0x17B16224F8CA02D0L ^ l;
                                    long unused35 = 0x2AE76BA310D074F2L ^ l;
                                    module_C7F15E22.field115 = new BooleanSetting("Stabilize", "Hold glide while above TargetY", 5 >> 3);
                                    ElytraFly module_C7F15E29 = this;
                                    long unused36 = 0x15457EA6AF2A38EL ^ l;
                                    long unused37 = 0x3E881EE9DD346E49L ^ l;
                                    module_C7F15E22.field373 = new BooleanSetting("Constant", "Boost constantly", (2 & 5) != 0);
                                    ElytraFly module_C7F15E30 = this;
                                    long unused38 = 0x8ABB83BEC7B6769L ^ l;
                                    module_C7F15E22.string54 = new NumberSetting<Float>("EmergePitch", Float.valueOf(-40.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0).setHidden((3 & 5) != 0);
                                    ElytraFly module_C7F15E31 = this;
                                    long unused39 = 0x23238175B9F63884L ^ l;
                                    module_C7F15E22.field186 = new NumberSetting<Float>("GainPitch", Float.valueOf(40.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0).setHidden(3 >> 1);
                                    ElytraFly module_C7F15E32 = this;
                                    long unused40 = 0x711BA58E19A384BCL ^ l;
                                    module_C7F15E22.field448 = new NumberSetting<Double>("Speed", 0.5, 0.1, 3.0).incremental(0.1);
                                    ElytraFly module_C7F15E33 = this;
                                    long unused41 = 0x6A0C03C3ACA7B6DFL ^ l;
                                    long unused42 = 0x649F54EB864DBA0CL ^ l;
                                    module_C7F15E22.field205 = new NumberSetting<Double>("SpeedLimit", "Maximum speed to reach in km/h", 190.0, 60.0, 300.0).incremental(1.0);
                                    ElytraFly module_C7F15E34 = this;
                                    long unused43 = 0x765613E06E70545EL ^ l;
                                    long unused44 = 0x3ADFC6FD375F4759L ^ l;
                                    module_C7F15E22.invoke62 = new BooleanSetting("PitchCheck", "Only boost while looking down", (4 ^ 5) != 0).setVisibility(() -> {
                                        boolean bl;
                                        block5: {
                                            block6: {
                                                long l = a ^ 0x52CCB810F467L;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        bl = (Boolean)this.invoke32.getValue();
                                                        if (settingArray == null) break block5;
                                                        if (!bl) {
                                                        }
                                                        break block6;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    return (4 ^ 5) != 0;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            bl = false;
                                        }
                                        return bl;
                                    });
                                    ElytraFly module_C7F15E35 = this;
                                    long unused45 = 0x6F792021088FA6B9L ^ l;
                                    long unused46 = 0x11FD8365BA5171D5L ^ l;
                                    this.decrypt7 = new BooleanSetting("UseForward", "Boost while holding forward", 3 >> 1).setVisibility(() -> {
                                        boolean bl;
                                        block5: {
                                            block6: {
                                                long l = a ^ 0x5FA1DF8D5E5CL;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        bl = (Boolean)this.invoke32.getValue();
                                                        if (settingArray == null) break block5;
                                                        if (!bl) {
                                                        }
                                                        break block6;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    return (3 & 5) != 0;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            bl = false;
                                        }
                                        return bl;
                                    });
                                    ElytraFly module_C7F15E36 = this;
                                    long unused47 = 0x74A4EBB544D5E764L ^ l;
                                    long unused48 = 0x105058E6D179C0AFL ^ l;
                                    module_C7F15E36.field626 = new BooleanSetting("UpdatedNCP", "Increase speed after a rubberband", 3 >> 2);
                                    ElytraFly module_C7F15E37 = this;
                                    long unused49 = 0x43019C5292AE84FBL ^ l;
                                    module_C7F15E36.field468 = new BindSetting("Pause", NullKey.INSTANCE);
                                    ElytraFly module_C7F15E38 = this;
                                    long unused50 = 0x74AB765DFC9A5902L ^ l;
                                    module_C7F15E37.string66 = new NullSetting("Packet Settings").setVisibility(() -> {
                                        long l = a ^ 0x35DB5B875653L;
                                        try {
                                            if (this.field121.getValue() == Rusherhack$239.PACKET) {
                                                return 5 >> 2;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        return false;
                                    });
                                    ElytraFly module_C7F15E39 = this;
                                    ElytraFly module_C7F15E40 = this;
                                    long unused51 = 0x349D0B6E91A0A20FL ^ l;
                                    module_C7F15E40.field243 = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0).incremental(0.1);
                                    ElytraFly module_C7F15E41 = this;
                                    long unused52 = 0x4CB527328E5C1827L ^ l;
                                    module_C7F15E39.field219 = new BooleanSetting("OnGround", (4 ^ 5) != 0);
                                    ElytraFly module_C7F15E42 = this;
                                    long unused53 = 0x301E2CDFCACB35F5L ^ l;
                                    module_C7F15E41.field523 = new BooleanSetting("AutoRestart", 5 >> 3);
                                    ElytraFly module_C7F15E43 = this;
                                    long unused54 = 0x784C3647AACC5E62L ^ l;
                                    module_C7F15E39.field444 = new BooleanSetting("AntiAFK", (3 & 4) != 0);
                                    ElytraFly module_C7F15E44 = this;
                                    long unused55 = 0x3434989334FFDBD1L ^ l;
                                    module_C7F15E39.invoke2 = new NullSetting("PitchPilot Settings").setVisibility(() -> {
                                        long l = a ^ 0x64F130C2512EL;
                                        try {
                                            if (this.field121.getValue() == Rusherhack$239.PITCH_PILOT) {
                                                return 3 >> 1;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        return false;
                                    });
                                    ElytraFly module_C7F15E45 = this;
                                    ElytraFly module_C7F15E46 = this;
                                    long unused56 = 0x3EAF020C2AAF7764L ^ l;
                                    long unused57 = 0x7B486BBF4C6304A5L ^ l;
                                    module_C7F15E46.v = new NumberSetting<Float>("ClimbPitch", "Pitch to hold when converting speed into height", Float.valueOf(-40.0f), Float.valueOf(-60.0f), Float.valueOf(-35.0f)).incremental(1.0);
                                    ElytraFly module_C7F15E47 = this;
                                    long unused58 = 0x498BF5AC463E1ADEL ^ l;
                                    long unused59 = 0x330FB231BBA4E0A7L ^ l;
                                    module_C7F15E45.field571 = new NumberSetting<Float>("DivePitch", "Pitch to hold when building speed", Float.valueOf(40.0f), Float.valueOf(25.0f), Float.valueOf(40.0f)).incremental(1.0);
                                    ElytraFly module_C7F15E48 = this;
                                    long unused60 = 0x64004223A82784DL ^ l;
                                    long unused61 = 0x525BE760A1B604A4L ^ l;
                                    module_C7F15E47.field543 = new NumberSetting<Integer>("ClimbTicks", "Ticks to climb before diving", (int)60, (int)20, (int)200);
                                    ElytraFly module_C7F15E49 = this;
                                    long unused62 = 0x13C857A0835A92E7L ^ l;
                                    long unused63 = 0x7C868CFD959E0A4DL ^ l;
                                    module_C7F15E45.field611 = new NumberSetting<Integer>("DiveTicks", "Ticks to dive before climbing", (int)170, (int)20, (int)200);
                                    ElytraFly module_C7F15E50 = this;
                                    long unused64 = 0x468EA7EDFD15462FL ^ l;
                                    long unused65 = 0x4BD469C4E2752F45L ^ l;
                                    module_C7F15E45.method16 = new NumberSetting<Float>("Step", "Maximum pitch adjustment per tick", Float.valueOf(10.0f), Float.valueOf(0.1f), Float.valueOf(20.0f)).incremental(0.1f);
                                    ElytraFly module_C7F15E51 = this;
                                    long unused66 = 0x7C5DDEAA7A163D9AL ^ l;
                                    long unused67 = 0x7DE4C75288DF6864L ^ l;
                                    module_C7F15E45.invoke85 = new BooleanSetting("Fireworks", "Use firework rockets when PitchPilot is below altitude", (2 & 5) != 0);
                                    ElytraFly module_C7F15E52 = this;
                                    long unused68 = 0x5299265C9503AA8L ^ l;
                                    long unused69 = 0x2DE934493A488EE1L ^ l;
                                    module_C7F15E45.invoke136 = new NumberSetting<Integer>("Altitude", "The altitude PitchPilot will use fireworks to reach", (int)400, (int)-64, (int)512);
                                    ElytraFly module_C7F15E53 = this;
                                    long unused70 = 0x7FF0D6B2DAC2C6DCL ^ l;
                                    long unused71 = 0x26C9A97D6DF62DCDL ^ l;
                                    module_C7F15E45.invoke75 = new BooleanSetting("Inventory", "Pulls fireworks from the inventory instead of just hotbar", (2 ^ 3) != 0);
                                    ElytraFly module_C7F15E54 = this;
                                    long unused72 = 0x1B30BE3BD78BA21CL ^ l;
                                    long unused73 = 0x1893D0E4F434DD06L ^ l;
                                    module_C7F15E45.field577 = new NumberSetting<Float>("Pitch", "Pitch to hold while a firework rocket is gaining altitude", Float.valueOf(-40.0f), Float.valueOf(-90.0f), Float.valueOf(0.0f)).incremental(1.0);
                                    ElytraFly module_C7F15E55 = this;
                                    long unused74 = 0x305B885FF8CE5D17L ^ l;
                                    module_C7F15E45.field277 = new NullSetting("Bounce Settings").setVisibility(() -> {
                                        long l = a ^ 0x2A66A068EDA4L;
                                        try {
                                            if (this.field121.getValue() == Rusherhack$239.BOUNCE) {
                                                return (2 ^ 3) != 0;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        return false;
                                    });
                                    ElytraFly module_C7F15E56 = this;
                                    ElytraFly module_C7F15E57 = this;
                                    long unused75 = 0x219CBBB1F7B6414BL ^ l;
                                    long unused76 = 0x2893C6441C12AE60L ^ l;
                                    module_C7F15E57.method36 = new BooleanSetting("PitchSpoof", "Fake your pitch while flying", 3 >> 1);
                                    ElytraFly module_C7F15E58 = this;
                                    long unused77 = 0x186EE1FD373A2B5AL ^ l;
                                    module_C7F15E56.invoke87 = new NumberSetting<Float>("Pitch", Float.valueOf(75.0f), Float.valueOf(0.0f), Float.valueOf(90.0f)).incremental(1.0);
                                    ElytraFly module_C7F15E59 = this;
                                    long unused78 = 0x2AF81939E21F569BL ^ l;
                                    long unused79 = 0x768250478C881E92L ^ l;
                                    module_C7F15E58.field628 = new BooleanSetting("Control", "Only activate while looking down", 3 >> 2);
                                    ElytraFly module_C7F15E60 = this;
                                    long unused80 = 0x65CC110BB1AE6BF0L ^ l;
                                    long unused81 = 0x36C61D4705F5B035L ^ l;
                                    module_C7F15E56.field204 = new BooleanSetting("YawSpoof", "Fake your yaw while flying", (2 & 5) != 0);
                                    ElytraFly module_C7F15E61 = this;
                                    long unused82 = 0x61E94875ADFB94EFL ^ l;
                                    module_C7F15E56.t = new NumberSetting<Float>("Offset", Float.valueOf(0.0f), Float.valueOf(-1.0f), Float.valueOf(1.0f)).incremental(0.5);
                                    ElytraFly module_C7F15E62 = this;
                                    long unused83 = 0x107BC7509ABEBB9DL ^ l;
                                    long unused84 = 0x7FA54E2FADAA345DL ^ l;
                                    module_C7F15E56.field215 = new BooleanSetting("Packet", "Prevent durability loss", 5 >> 3);
                                    ElytraFly module_C7F15E63 = this;
                                    long unused85 = 0x79BF518D85AA0D38L ^ l;
                                    long unused86 = 0x67AE31029F6087B2L ^ l;
                                    module_C7F15E56.field77 = new BooleanSetting("Boost", "Fly faster while bouncing", (2 & 5) != 0);
                                    ElytraFly module_C7F15E64 = this;
                                    long unused87 = 0x533D41E25404FC95L ^ l;
                                    module_C7F15E56.string159 = new EnumSetting<Rusherhack$238>("Mode", Rusherhack$238.MULTIPLIER);
                                    ElytraFly module_C7F15E65 = this;
                                    long unused88 = 0x20ED7E4220BE4964L ^ l;
                                    module_C7F15E56.field284 = ((NumberSetting)new NumberSetting<Double>("Speed", 0.5, 0.1, 0.5).setVisibility(() -> {
                                        long l = a ^ 0x608B7FCC28ACL;
                                        return ((Rusherhack$238)((Object)((Object)this.string159.getValue()))).equals((Object)Rusherhack$238.MULTIPLIER);
                                    })).incremental(0.01);
                                    ElytraFly module_C7F15E66 = this;
                                    long unused89 = 0x4118D1017749684L ^ l;
                                    long unused90 = 0x29042839BAC517D9L ^ l;
                                    this.string131 = ((NumberSetting)new NumberSetting<Double>("SpeedLimit", "Max speed for Grim", 105.0, 50.0, 250.0).setVisibility(() -> {
                                        boolean bl;
                                        block5: {
                                            block6: {
                                                long l = a ^ 0x26E9EE12180BL;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        bl = ((Rusherhack$238)((Object)((Object)this.string159.getValue()))).equals((Object)Rusherhack$238.MULTIPLIER);
                                                        if (settingArray == null) break block5;
                                                        if (!bl) {
                                                        }
                                                        break block6;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    return (2 ^ 3) != 0;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            bl = false;
                                        }
                                        return bl;
                                    })).incremental(0.1);
                                    ElytraFly module_C7F15E67 = this;
                                    ElytraFly module_C7F15E68 = this;
                                    long unused91 = 0x6C3E38CAD325C4B0L ^ l;
                                    long unused92 = 0x386F1F5288C1DB1EL ^ l;
                                    module_C7F15E68.method37 = new NumberSetting<Integer>("Delay", "Ticks to wait before applying boost", 3 >> 2, 3 >> 2, (int)100);
                                    ElytraFly module_C7F15E69 = this;
                                    long unused93 = 0x37352FF90C91675DL ^ l;
                                    long unused94 = 0x7858ED156C4E55L ^ l;
                                    module_C7F15E67.field229 = new BooleanSetting("CollisionCheck", "Only boost when colliding against a wall", (2 & 5) != 0);
                                    ElytraFly module_C7F15E70 = this;
                                    long unused95 = 0x76D7172E6C95AC16L ^ l;
                                    long unused96 = 0x4D766F5DCBEE042DL ^ l;
                                    module_C7F15E69.field410 = new BooleanSetting("Delay", "Old bypass for 2b2t's anticheat (not needed anymore)", 3 >> 2);
                                    ElytraFly module_C7F15E71 = this;
                                    long unused97 = 0x67EFF1D018911D6BL ^ l;
                                    module_C7F15E67.field53 = new BooleanSetting("AutoJump", 3 >> 1);
                                    ElytraFly module_C7F15E72 = this;
                                    long unused98 = 0x3FC63CC5B568F2DCL ^ l;
                                    module_C7F15E67.field493 = new BooleanSetting("AutoWalk", 3 >> 2);
                                    ElytraFly module_C7F15E73 = this;
                                    long unused99 = 0x5021B8EC4CE4B501L ^ l;
                                    long unused100 = 0x3085FB5C49127429L ^ l;
                                    module_C7F15E67.invoke101 = new BooleanSetting("In Flight", "Only while in flight", 5 >> 3);
                                    ElytraFly module_C7F15E74 = this;
                                    long unused101 = 0x16E0DE996A780758L ^ l;
                                    long unused102 = 0x1542B678BB07330AL ^ l;
                                    module_C7F15E67.field352 = new BooleanSetting("HighwayObstaclePasser", "Uses baritone to pass obstacles that get in your way", (3 ^ 3) != 0);
                                    ElytraFly module_C7F15E75 = this;
                                    long unused103 = 0x2976B4179A817271L ^ l;
                                    module_C7F15E67.field424 = new NullSetting("Detection Settings");
                                    ElytraFly module_C7F15E76 = this;
                                    long unused104 = 0x432348D5C354B8CAL ^ l;
                                    long unused105 = 0xACAA1A6C64CA163L ^ l;
                                    module_C7F15E67.field136 = new BooleanSetting("RoundYaw", "Round the player's yaw to the nearest axis when determining the direction", 5 >> 3);
                                    ElytraFly module_C7F15E77 = this;
                                    long unused106 = 0xC3CD71121E4B7E7L ^ l;
                                    long unused107 = 0x3280DF7B4DBF73E0L ^ l;
                                    module_C7F15E67.field581 = new BooleanSetting("Entities", "Avoid colliding with entities", 5 >> 3);
                                    ElytraFly module_C7F15E78 = this;
                                    long unused108 = 0x720D7A2CC8CF0002L ^ l;
                                    module_C7F15E67.string76 = new NumberSetting<Double>("Height", 3.0, 2.0, 3.0).incremental(0.5);
                                    ElytraFly module_C7F15E79 = this;
                                    long unused109 = 0x4C235F3BAE79B4CFL ^ l;
                                    module_C7F15E67.field178 = new NumberSetting<Double>("Width", 0.75, 0.5, 3.0).incremental(0.1);
                                    ElytraFly module_C7F15E80 = this;
                                    long unused110 = 0x7384885F82AEACE8L ^ l;
                                    module_C7F15E67.method47 = new NumberSetting<Double>("Distance", 3.0, 2.0, 5.0).incremental(0.1);
                                    ElytraFly module_C7F15E81 = this;
                                    long unused111 = 0x4938A1664B398497L ^ l;
                                    long unused112 = 0x624D6FE0AE04D39CL ^ l;
                                    module_C7F15E67.string14 = new NumberSetting<Double>("Distance", "The distance that baritone will travel to bypass the obstacle", 10.0, 1.0, 20.0).incremental(0.5);
                                    ElytraFly module_C7F15E82 = this;
                                    long unused113 = 0x2010E47E188F4B1BL ^ l;
                                    long unused114 = 0x1FAE88E980110842L ^ l;
                                    module_C7F15E67.string40 = new BooleanSetting("AxisAlign", "Attempts to align with the main 8 axis highways", 3 >> 2);
                                    ElytraFly module_C7F15E83 = this;
                                    long unused115 = 0x7D095FF627BF0174L ^ l;
                                    module_C7F15E67.field172 = new BooleanSetting("XAlign", 5 >> 3).setVisibility(() -> {
                                        boolean bl;
                                        block5: {
                                            block6: {
                                                long l = a ^ 0x422DD3F5F478L;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        bl = (Boolean)this.string40.getValue();
                                                        if (settingArray == null) break block5;
                                                        if (!bl) {
                                                        }
                                                        break block6;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    return 3 >> 1;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            bl = false;
                                        }
                                        return bl;
                                    });
                                    ElytraFly module_C7F15E84 = this;
                                    ElytraFly module_C7F15E85 = this;
                                    long unused116 = 0x557BE993DE4DB94BL ^ l;
                                    module_C7F15E85.field351 = new NumberSetting<Integer>("Coord", 3 & 4, 2 & 5, 3 ^ 3);
                                    ElytraFly module_C7F15E86 = this;
                                    long unused117 = 0xED19DD3843BFA79L ^ l;
                                    module_C7F15E84.field193 = new BooleanSetting("YAlign", 5 >> 3);
                                    ElytraFly module_C7F15E87 = this;
                                    long unused118 = 0x4D50378796F341BL ^ l;
                                    module_C7F15E86.field461 = new NumberSetting<Integer>("Level", (int)120, 5, (int)128);
                                    ElytraFly module_C7F15E88 = this;
                                    long unused119 = 0x4EBA3FB8CD5A3C4AL ^ l;
                                    module_C7F15E84.string69 = new BooleanSetting("ZAlign", (3 & 4) != 0).setVisibility(() -> {
                                        boolean bl;
                                        block5: {
                                            block6: {
                                                long l = a ^ 0xF51C411A78CL;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        bl = (Boolean)this.string40.getValue();
                                                        if (settingArray == null) break block5;
                                                        if (!bl) {
                                                        }
                                                        break block6;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    return (2 ^ 3) != 0;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            bl = false;
                                        }
                                        return bl;
                                    });
                                    ElytraFly module_C7F15E89 = this;
                                    ElytraFly module_C7F15E90 = this;
                                    ElytraFly module_C7F15E91 = this;
                                    ElytraFly module_C7F15E92 = this;
                                    ElytraFly module_C7F15E93 = this;
                                    long unused120 = 0x3F98DF2E004CEF91L ^ l;
                                    module_C7F15E92.field290 = new NumberSetting<Integer>("Coord", 2 & 5, 5 >> 3, 3 & 4);
                                    ElytraFly module_C7F15E94 = this;
                                    long unused121 = 0x40600416F730A6DEL ^ l;
                                    module_C7F15E92.field304 = new BooleanSetting("Debug", 5 >> 3).setHidden((3 & 5) != 0);
                                    module_C7F15E92.string98 = 3 ^ 3;
                                    this.field246 = 1.0f;
                                    ElytraFly module_C7F15E95 = this;
                                    this.invoke69 = new Timer();
                                    this.string17 = 5 >> 3;
                                    module_C7F15E91.field228 = this.string17;
                                    module_C7F15E91.field387 = 0.0;
                                    ElytraFly module_C7F15E96 = this;
                                    module_C7F15E90.field179 = new ConcurrentLinkedQueue();
                                    ElytraFly module_C7F15E97 = this;
                                    module_C7F15E96.J = new Timer();
                                    ElytraFly module_C7F15E98 = this;
                                    module_C7F15E90.field99 = new Timer();
                                    ElytraFly module_C7F15E99 = this;
                                    this.string32 = new Timer();
                                    ElytraFly.e("a", (Object)this, null, (long)6982653395585957083L, (long)l);
                                    ElytraFly module_C7F15E100 = this;
                                    this.method10 = new Rusherhack$33(this);
                                    this.field586 = 0.0f;
                                    this.string35 = 3 >> 2;
                                    this.method41 = this.string35;
                                    this.field57 = 2 & 5;
                                    this.field168 = this.field57;
                                    this.field51 = 3 >> 2;
                                    this.string56 = this.field51;
                                    this.field33 = 2 & 5;
                                    module_C7F15E89.string22 = this.field33;
                                    module_C7F15E89.field638 = 5 >> 3;
                                    ElytraFly module_C7F15E101 = this;
                                    module_C7F15E89.string126 = new ConcurrentLinkedQueue();
                                    this.invoke84 = Float.MIN_VALUE;
                                    this.field570 = null;
                                    field539 = this;
                                    long unused122 = 0x51E44F08C4F2FD7FL ^ l;
                                    ElytraFly module_C7F15E102 = this;
                                    ((FieldRegistryImpl)((Object)ElytraFly.e("X", (Object)field479.field381, (long)6956151188062040797L, (long)l))).registerField(module_C7F15E102, ItemUtils.$("isObstaclePasserRunning"), (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
                                        int n;
                                        block9: {
                                            block10: {
                                                long l = a ^ 0xD1AB6CA6504L;
                                                Setting[] settingArray = ElytraFly.field22();
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                n = this.isToggled();
                                                                if (settingArray == null) break block9;
                                                                if (n != 0) {
                                                                }
                                                                break block10;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            n = this.string17;
                                                            if (settingArray == null) break block9;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        if (n == 0) break block10;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    n = 4 ^ 5;
                                                    break block9;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            n = 0;
                                        }
                                        return n != 0;
                                    })))));
                                    Setting[] settingArray2 = new Setting[2];
                                    settingArray2[2 & 5] = this.field564;
                                    settingArray2[2 ^ 3] = this.field275;
                                    ElytraFly.e("X", (Object)this.string100, (Object)settingArray2, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray3 = new Setting[8];
                                    settingArray3[2 & 5] = this.string73;
                                    settingArray3[4 ^ 5] = this.method53;
                                    settingArray3[2] = this.invoke77;
                                    settingArray3[3] = this.field144;
                                    settingArray3[4] = this.field373;
                                    settingArray3[5] = this.field115;
                                    settingArray3[6] = this.string54;
                                    settingArray3[7] = this.field186;
                                    ElytraFly.e("X", (Object)this.invoke32, (Object)settingArray3, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray4 = new Setting[8];
                                    settingArray4[3 ^ 3] = Rusherhack$239.BOOST.acceleration;
                                    settingArray4[4 ^ 5] = this.invoke32;
                                    settingArray4[2] = this.field448;
                                    settingArray4[3] = this.field205;
                                    settingArray4[4] = this.field626;
                                    settingArray4[5] = this.invoke62;
                                    settingArray4[6] = this.decrypt7;
                                    settingArray4[7] = this.field468;
                                    ElytraFly.e("X", (Object)this.invoke79, (Object)settingArray4, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray5 = new Setting[5];
                                    settingArray5[3 ^ 3] = Rusherhack$239.CONTROL.acceleration;
                                    settingArray5[4 ^ 5] = this.field600;
                                    settingArray5[2] = this.invoke57;
                                    settingArray5[3] = this.field531;
                                    settingArray5[4] = this.field566;
                                    ElytraFly.e("X", (Object)this.field37, (Object)settingArray5, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray6 = new Setting[1];
                                    settingArray6[0] = this.string122;
                                    ElytraFly.e("X", (Object)this.string86, (Object)settingArray6, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray7 = new Setting[4];
                                    settingArray7[0] = this.string86;
                                    settingArray7[1] = this.method38;
                                    settingArray7[2] = this.field42;
                                    settingArray7[3] = this.invoke29;
                                    ElytraFly.e("X", (Object)this.field592, (Object)settingArray7, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray8 = new Setting[5];
                                    settingArray8[0] = Rusherhack$239.PACKET.acceleration;
                                    settingArray8[1] = this.field243;
                                    settingArray8[2] = this.field219;
                                    settingArray8[3] = this.field523;
                                    settingArray8[4] = this.field444;
                                    ElytraFly.e("X", (Object)this.string66, (Object)settingArray8, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray9 = new Setting[3];
                                    settingArray9[0] = this.invoke136;
                                    settingArray9[1] = this.invoke75;
                                    settingArray9[2] = this.field577;
                                    ElytraFly.e("X", (Object)this.invoke85, (Object)settingArray9, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray10 = new Setting[6];
                                    settingArray10[0] = this.v;
                                    settingArray10[1] = this.field571;
                                    settingArray10[2] = this.field543;
                                    settingArray10[3] = this.field611;
                                    settingArray10[4] = this.method16;
                                    settingArray10[5] = this.invoke85;
                                    ElytraFly.e("X", (Object)this.invoke2, (Object)settingArray10, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray11 = new Setting[2];
                                    settingArray11[0] = this.invoke87;
                                    settingArray11[1] = this.field628;
                                    ElytraFly.e("X", (Object)this.method36, (Object)settingArray11, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray12 = new Setting[1];
                                    settingArray12[0] = this.t;
                                    ElytraFly.e("X", (Object)this.field204, (Object)settingArray12, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray13 = new Setting[5];
                                    settingArray13[0] = this.string159;
                                    settingArray13[1] = this.field284;
                                    settingArray13[2] = this.string131;
                                    settingArray13[3] = this.method37;
                                    settingArray13[4] = this.field229;
                                    ElytraFly.e("X", (Object)this.field77, (Object)settingArray13, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray14 = new Setting[1];
                                    settingArray14[0] = this.invoke101;
                                    ElytraFly.e("X", (Object)this.field493, (Object)settingArray14, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray15 = new Setting[8];
                                    settingArray15[0] = Rusherhack$239.BOUNCE.acceleration;
                                    settingArray15[1] = this.method36;
                                    settingArray15[2] = this.field204;
                                    settingArray15[3] = this.field215;
                                    settingArray15[4] = this.field77;
                                    settingArray15[5] = this.field410;
                                    settingArray15[6] = this.field53;
                                    settingArray15[7] = this.field493;
                                    ElytraFly.e("X", (Object)this.field277, (Object)settingArray15, (long)6987317791162155863L, (long)l);
                                    Setting[] settingArray16 = new Setting[11];
                                    settingArray16[0] = this.field121;
                                    settingArray16[1] = this.string100;
                                    settingArray16[2] = this.field548;
                                    settingArray16[3] = this.invoke102;
                                    settingArray16[4] = this.field37;
                                    settingArray16[5] = this.field592;
                                    settingArray16[6] = this.invoke79;
                                    settingArray16[7] = this.string66;
                                    settingArray16[8] = this.invoke2;
                                    settingArray16[9] = this.field277;
                                    settingArray16[10] = this.field304;
                                    ElytraFly.e("X", (Object)this, (Object)settingArray16, (long)6982065476151744560L, (long)l);
                                    if (settingArray == null) break block8;
                                    if (!field479.field173) break block9;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                field479.invoke132.subscribe(field282.string103);
                                Setting[] settingArray17 = new Setting[1];
                                settingArray17[0] = this.field351;
                                ElytraFly.e("X", (Object)this.field172, (Object)settingArray17, (long)6987317791162155863L, (long)l);
                                Setting[] settingArray18 = new Setting[1];
                                settingArray18[0] = this.field461;
                                ElytraFly.e("X", (Object)this.field193, (Object)settingArray18, (long)6987317791162155863L, (long)l);
                                Setting[] settingArray19 = new Setting[1];
                                settingArray19[0] = this.field290;
                                ElytraFly.e("X", (Object)this.string69, (Object)settingArray19, (long)6987317791162155863L, (long)l);
                                Setting[] settingArray20 = new Setting[5];
                                settingArray20[0] = this.field136;
                                settingArray20[1] = this.field581;
                                settingArray20[2] = this.string76;
                                settingArray20[3] = this.field178;
                                settingArray20[4] = this.method47;
                                ElytraFly.e("X", (Object)this.field424, (Object)settingArray20, (long)6987317791162155863L, (long)l);
                                Setting[] settingArray21 = new Setting[6];
                                settingArray21[0] = this.field424;
                                settingArray21[1] = this.string14;
                                settingArray21[2] = this.string40;
                                settingArray21[3] = this.field172;
                                settingArray21[4] = this.field193;
                                settingArray21[5] = this.string69;
                                ElytraFly.e("X", (Object)this.field352, (Object)settingArray21, (long)6987317791162155863L, (long)l);
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                        }
                        Setting[] settingArray22 = new Setting[1];
                        settingArray22[0] = this.field352;
                        ElytraFly.e("X", (Object)this, (Object)settingArray22, (long)6982065476151744560L, (long)l);
                    }
                    try {
                        try {
                            if (settingArray != null) break block10;
                            if (!Setting.string87()) break block11;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean invoke32(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        boolean bl5;
        boolean bl6;
        Setting[] settingArray;
        block53: {
            block55: {
                boolean bl7;
                class_1799 class_17992;
                block48: {
                    block49: {
                        block50: {
                            block51: {
                                block46: {
                                    long l = a ^ 0x7A54157E26E9L;
                                    boolean bl8 = bl;
                                    bl = bl2;
                                    bl2 = bl8;
                                    class_17992 = Globals.mc.field_1724.method_6118(class_1304.field_6174);
                                    settingArray = ElytraFly.field22();
                                    try {
                                        block47: {
                                            try {
                                                try {
                                                    try {
                                                        bl7 = bl2;
                                                        if (settingArray == null) break block46;
                                                        if (bl7) break block47;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    bl7 = Globals.mc.field_1724.method_24828();
                                                    if (settingArray == null) break block48;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (bl7) break block49;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                        }
                                        bl7 = Globals.mc.field_1724.method_5765();
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (settingArray == null) break block48;
                                                    if (bl7) break block49;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                bl7 = bl4;
                                                if (settingArray == null) break block50;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (bl7) break block51;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        bl7 = Globals.mc.field_1724.method_6101();
                                        if (settingArray == null) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    if (bl7) break block49;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            bl7 = bl;
                        }
                        try {
                            block52: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (settingArray == null) break block48;
                                                    if (bl7) break block52;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                bl7 = Globals.mc.field_1724.method_5799();
                                                if (settingArray == null) break block48;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (bl7) break block49;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        bl7 = Globals.mc.field_1724.method_5771();
                                        if (settingArray == null) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    if (bl7) break block49;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            bl7 = true;
                            break block48;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    bl7 = false;
                }
                bl6 = bl7;
                try {
                    block54: {
                        try {
                            try {
                                try {
                                    bl5 = bl3;
                                    if (settingArray == null) break block53;
                                    if (bl5) break block54;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                bl5 = ItemUtils.isGlideable(class_17992);
                                if (settingArray == null) break block53;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            if (!bl5) break block55;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    bl5 = true;
                    break block53;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            bl5 = false;
        }
        bl = bl5;
        try {
            try {
                boolean bl9;
                try {
                    try {
                        bl9 = bl6;
                        if (settingArray == null) return bl9;
                        if (!bl9) return false;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    bl9 = bl;
                    if (settingArray == null) return bl9;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                if (!bl9) return false;
                return (2 ^ 3) != 0;
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        catch (MatchException matchException) {
            throw ElytraFly.a(matchException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private boolean string59() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private boolean field172(boolean bl) {
        Object object;
        Object object22;
        ElytraFly module_C7F15E;
        long l;
        block48: {
            class_1268 class_12682;
            CallSite callSite;
            class_636 class_6363;
            Object object3;
            Setting[] settingArray;
            block47: {
                block46: {
                    CallSite callSite2;
                    block42: {
                        Object object4;
                        Object object5;
                        block43: {
                            block45: {
                                block44: {
                                    block41: {
                                        Object object6;
                                        block39: {
                                            block40: {
                                                Object object7;
                                                block37: {
                                                    Object object22;
                                                    Object object8;
                                                    block35: {
                                                        l = a ^ 0x11BB0C923EEL;
                                                        settingArray = ElytraFly.field22();
                                                        module_C7F15E = this;
                                                        try {
                                                            try {
                                                                object8 = module_C7F15E.string32.passed(500.0);
                                                                if (settingArray == null) break block35;
                                                                if (object8 == 0) {
                                                                    return 3 >> 2 != 0;
                                                                }
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        boolean bl2 = 5 >> 2;
                                                        object8 = ElytraFly.e("\u00c4", (Object)ElytraFly.e("\u00a2", (long)7212758589778763886L, (long)l), (boolean)bl2, (boolean)bl2, (long)7223132578884372069L, (long)l);
                                                    }
                                                    object7 = object22 = object8;
                                                    try {
                                                        try {
                                                            if (settingArray == null) break block37;
                                                            if (object7 == -1) {
                                                                return 5 >> 3 != 0;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    object7 = ElytraFly.e("X", (Object)ElytraFly.e("X", (Object)ElytraFly.e("l", (Object)Globals.mc, (long)7233546429385478343L, (long)l), (long)7213161378217851092L, (long)l), (Object)ElytraFly.e("\u00a2", (long)7212758589778763886L, (long)l), (long)7214733605478994911L, (long)l);
                                                }
                                                object3 = object7;
                                                callSite2 = ElytraFly.e("X", (Object)ElytraFly.e("X", (Object)ElytraFly.e("l", (Object)Globals.mc, (long)7233546429385478343L, (long)l), (long)7212238776661946667L, (long)l), (Object)ElytraFly.e("\u00a2", (long)7212758589778763886L, (long)l), (long)7214733605478994911L, (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                object6 = object3;
                                                                if (settingArray == null) break block39;
                                                                if (object6 != 0) break block40;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            object6 = callSite2;
                                                            if (settingArray == null) break block39;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                        if (object6 != 0) break block40;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                    object6 = 2 ^ 3;
                                                    break block39;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                            }
                                            object6 = 0;
                                        }
                                        object3 = object6;
                                        try {
                                            object5 = object3;
                                            if (settingArray == null) break block41;
                                            if (object5 == 0) break block42;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        object5 = object22;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    object4 = 36;
                                                    if (settingArray == null) break block43;
                                                    if (object5 >= object4) break block44;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                object5 = bl;
                                                if (settingArray == null) break block45;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (object5 == 0) {
                                                return (3 & 4) != 0;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                object5 = object22;
                            }
                            object4 = InventoryUtils.getSelectedHotbarSlot();
                        }
                        InventoryUtils.swapSlots(object5, (int)object4);
                    }
                    try {
                        class_6363 = Globals.mc.field_1761;
                        callSite = ElytraFly.e("l", (Object)Globals.mc, (long)7233546429385478343L, (long)l);
                        if (callSite2 == false) break block46;
                        class_12682 = class_1268.field_5810;
                        break block47;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                class_12682 = class_1268.field_5808;
            }
            try {
                try {
                    ElytraFly.e("X", (Object)class_6363, (Object)callSite, (Object)((Object)class_12682), (long)7236935173985413257L, (long)l);
                    object = object3;
                    if (settingArray == null) return (boolean)object;
                    if (object == 0) break block48;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                InventoryUtils.swapSlots(object22, InventoryUtils.getSelectedHotbarSlot());
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        long unused0 = 0xE4D158C108DAC9L ^ l;
        module_C7F15E.field194(System.currentTimeMillis() + " fire work!" + object22);
        object = 3 >> 1;
        module_C7F15E.string32.reset();
        return (boolean)object;
    }

    private float field219(PlayerInput playerInput, float f) {
        float f2;
        block49: {
            float f3;
            block46: {
                float f4;
                block47: {
                    Setting[] settingArray;
                    float f5;
                    block48: {
                        block33: {
                            block34: {
                                float f6;
                                float f7;
                                block45: {
                                    block50: {
                                        float f8;
                                        block41: {
                                            float f9;
                                            float f10;
                                            float f11;
                                            block44: {
                                                float f12;
                                                block42: {
                                                    block43: {
                                                        block40: {
                                                            float f13;
                                                            block35: {
                                                                block36: {
                                                                    float f14;
                                                                    float f15;
                                                                    float f16;
                                                                    block39: {
                                                                        float f17;
                                                                        block37: {
                                                                            block38: {
                                                                                long l = a ^ 0x6D6228728520L;
                                                                                f3 = f;
                                                                                ElytraFly module_C7F15E = this;
                                                                                PlayerInput playerInput2 = playerInput;
                                                                                f8 = playerInput2.y();
                                                                                f5 = playerInput2.x();
                                                                                settingArray = ElytraFly.field22();
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        float f18 = f8 - 0.0f;
                                                                                                        f4 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                                                                                                        if (settingArray == null) break block33;
                                                                                                        if (f4 == false) break block34;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw ElytraFly.a(matchException);
                                                                                                    }
                                                                                                    float f19 = f5 - 0.0f;
                                                                                                    f13 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
                                                                                                    if (settingArray == null) break block35;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw ElytraFly.a(matchException);
                                                                                                }
                                                                                                if (f13 <= 0) break block36;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw ElytraFly.a(matchException);
                                                                                            }
                                                                                            f16 = f3;
                                                                                            f15 = 90.0f;
                                                                                            float f20 = f8 - 0.0f;
                                                                                            f17 = f20 == 0.0f ? 0 : (f20 > 0.0f ? 1 : -1);
                                                                                            if (settingArray == null) break block37;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw ElytraFly.a(matchException);
                                                                                        }
                                                                                        if (f17 <= 0) break block38;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw ElytraFly.a(matchException);
                                                                                    }
                                                                                    f14 = -0.5f;
                                                                                    break block39;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw ElytraFly.a(matchException);
                                                                                }
                                                                            }
                                                                            try {
                                                                                f14 = f8;
                                                                                if (settingArray == null) break block39;
                                                                                float f21 = f14 - 0.0f;
                                                                                f17 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw ElytraFly.a(matchException);
                                                                            }
                                                                        }
                                                                        f14 = f17 < 0 ? 0.5f : 0.0f;
                                                                    }
                                                                    f3 = f16 + f15 * f14;
                                                                    f7 = f8;
                                                                    break block50;
                                                                }
                                                                try {
                                                                    f11 = f5;
                                                                    f10 = 0.0f;
                                                                    if (settingArray == null) break block40;
                                                                    float f22 = f11 - f10;
                                                                    f13 = f22 == 0.0f ? 0 : (f22 < 0.0f ? -1 : 1);
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw ElytraFly.a(matchException);
                                                                }
                                                            }
                                                            try {
                                                                if (f13 >= 0) break block41;
                                                                f11 = f3;
                                                                f10 = -90.0f;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                float f23 = f8 - 0.0f;
                                                                f12 = f23 == 0.0f ? 0 : (f23 > 0.0f ? 1 : -1);
                                                                if (settingArray == null) break block42;
                                                                if (f12 <= 0) break block43;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ElytraFly.a(matchException);
                                                            }
                                                            f9 = -0.5f;
                                                            break block44;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ElytraFly.a(matchException);
                                                        }
                                                    }
                                                    try {
                                                        f9 = f8;
                                                        if (settingArray == null) break block44;
                                                        float f24 = f9 - 0.0f;
                                                        f12 = f24 == 0.0f ? 0 : (f24 < 0.0f ? -1 : 1);
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ElytraFly.a(matchException);
                                                    }
                                                }
                                                f9 = f12 < 0 ? 0.5f : 0.0f;
                                            }
                                            f3 = f11 + f10 * f9;
                                        }
                                        f7 = f8;
                                    }
                                    try {
                                        try {
                                            f6 = 0.0f;
                                            if (settingArray == null) break block45;
                                            if (!(f7 < f6)) break block46;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        float f25 = f3 + 180.0f;
                                        f6 = f25;
                                        f7 = f25;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                f3 = f6;
                                return f7;
                            }
                            float f26 = f5 - 0.0f;
                            f4 = f26 == 0.0f ? 0 : (f26 > 0.0f ? 1 : -1);
                        }
                        try {
                            if (settingArray == null) break block47;
                            if (f4 <= 0) break block48;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        return f3 -= 90.0f;
                    }
                    try {
                        f2 = f5;
                        if (settingArray == null) break block49;
                        float f27 = f2 - 0.0f;
                        f4 = f27 == 0.0f ? 0 : (f27 < 0.0f ? -1 : 1);
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                if (f4 < 0) {
                    f3 += 90.0f;
                }
            }
            f2 = f3;
        }
        return f2;
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(priority=-1001)
    private void field450(EventPacket$Send var1_1) {

    }
    @Subscribe
    private void field451(EventRenderEntity$State eventRenderEntity$State) {
        block26: {
            boolean bl;
            ElytraFly module_C7F15E;
            Setting[] settingArray;
            block25: {
                block23: {
                    block24: {
                        long l = a ^ 0x1FD8ADDF630FL;
                        settingArray = ElytraFly.field22();
                        module_C7F15E = object;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            bl = ((Rusherhack$239)((Object)module_C7F15E.field121.getValue())).equals((Object)Rusherhack$239.BOOST);
                                            if (settingArray == null) break block23;
                                            if (!bl) break block24;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        bl = (Boolean)module_C7F15E.invoke32.getValue();
                                        if (settingArray == null) break block23;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    if (!bl) break block24;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                bl = Globals.mc.field_1724.method_6128();
                                if (settingArray == null) break block23;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            if (!bl) break block24;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        Object object = eventRenderEntity$State.getRenderState();
                        try {
                            try {
                                bl = object instanceof class_10042;
                                if (settingArray == null) break block23;
                                if (!bl) break block24;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            class_10042 unused0 = (class_10042)object;
                            ((class_10042)object).field_53448 = module_C7F15E.method10.field139();
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    bl = ((Rusherhack$239)((Object)module_C7F15E.field121.getValue())).equals((Object)Rusherhack$239.PITCH_PILOT);
                }
                try {
                    try {
                        if (settingArray == null) break block25;
                        if (!bl) break block26;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    bl = Globals.mc.field_1724.method_6128();
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            if (bl) {
                Object object;
                block27: {
                    object = object = eventRenderEntity$State.getRenderState();
                    try {
                        try {
                            if (settingArray == null) break block27;
                            if (!(object instanceof class_10042)) break block26;
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                        object = object;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                class_10042 unused1 = (class_10042)object;
                ((class_10042)object).field_53448 = module_C7F15E.field586;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private float field500(PlayerInput object, float f) {
        int n;
        block42: {
            Setting[] settingArray;
            block41: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        long l = a ^ 0x5CCE1F9F337FL;
                                        settingArray = ElytraFly.field22();
                                        ElytraFly module_C7F15E = object2;
                                        Object object2 = object;
                                        object = module_C7F15E;
                                        try {
                                            try {
                                                try {
                                                    n = ((PlayerInput)object2).jumping();
                                                    if (settingArray == null) break block35;
                                                    if (n != 0) {
                                                    }
                                                    break block36;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                if (!((PlayerInput)object2).hasHorizontalInput()) return -90.0f;
                                                return -35.0f;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                    }
                                    n = ((PlayerInput)object2).sneaking();
                                }
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block37;
                                            if (n != 0) {
                                            }
                                            break block38;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (!((PlayerInput)object2).hasHorizontalInput()) return 90.0f;
                                        return 35.0f;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            n = ((PlayerInput)object2).hasHorizontalInput();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (settingArray == null) break block39;
                                        if (n != 0) {
                                        }
                                        break block40;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    n = ((ElytraFly)object).string98;
                                    if (settingArray == null) break block39;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                if (n < 0) break block40;
                                return -1.0547f;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    n = ((Boolean)((ElytraFly)object).string86.getValue()).booleanValue() ? 1 : 0;
                }
                try {
                    try {
                        if (settingArray != null) {
                            if (n == 0) return f;
                        }
                        break block41;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                    n = ((Boolean)((ElytraFly)object).string122.getValue()).booleanValue() ? 1 : 0;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
            }
            try {
                try {
                    if (settingArray != null) {
                        if (n == 0) return -90.0f;
                    }
                    break block42;
                }
                catch (MatchException matchException) {
                    throw ElytraFly.a(matchException);
                }
                n = Globals.mc.field_1724.field_6012 % 2;
            }
            catch (MatchException matchException) {
                throw ElytraFly.a(matchException);
            }
        }
        try {
            if (n <= 0) return 90.0f;
            return -90.0f;
        }
        catch (MatchException matchException) {
            throw ElytraFly.a(matchException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void onDisable() {

    }
    private double field428(PlayerInput object, double d) {
        double d2;
        block10: {
            Object object2;
            block11: {
                block16: {
                    block17: {
                        block15: {
                            double d3;
                            double d4;
                            block14: {
                                Setting[] settingArray;
                                block12: {
                                    block13: {
                                        long l = a ^ 0x2B737411DF31L;
                                        ElytraFly module_C7F15E = object3;
                                        Object object3 = object;
                                        object = module_C7F15E;
                                        d2 = d;
                                        settingArray = ElytraFly.field22();
                                        try {
                                            try {
                                                try {
                                                    object2 = object;
                                                    if (settingArray == null) break block10;
                                                    if (!((Boolean)((Rusherhack$239)((Object)((ElytraFly)object2).field121.getValue())).acceleration.getValue()).booleanValue()) break block11;
                                                }
                                                catch (MatchException matchException) {
                                                    throw ElytraFly.a(matchException);
                                                }
                                                double d5 = ((ElytraFly)object).field387 - d;
                                                d4 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                                if (settingArray == null) break block12;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            if (d4 <= 0) break block13;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        d = ((ElytraFly)object).field387;
                                    }
                                    d4 = (double)((PlayerInput)object3).hasHorizontalInput();
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block14;
                                        if (d4 == false) break block15;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    d4 = (double)Globals.mc.field_1724.method_24828();
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                            }
                            if (d4 != false) break block15;
                            d += (Double)((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).accelerationSpeed.getValue() / 20.0;
                            if (!(d3 > (Double)((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).accelerationMaxSpeed.getValue())) break block16;
                            break block17;
                        }
                        ((ElytraFly)object).field387 = d2;
                        return d2;
                    }
                    d = (Double)((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).accelerationMaxSpeed.getValue();
                }
                ((ElytraFly)object).field387 = d;
                return d;
            }
            object2 = object;
        }
        ((ElytraFly)object2).field387 = d2;
        return d;
    }

    @Subscribe(stage=Stage.PRE)
    private void invoke7(EventPacket$Receive object) {
        block29: {
            Object object2;
            block28: {
                int n;
                block26: {
                    Setting[] settingArray;
                    block27: {
                        long l;
                        block24: {
                            block25: {
                                Object object3;
                                l = a ^ 0x1967F250857CL;
                                settingArray = ElytraFly.field22();
                                ElytraFly module_C7F15E = object3;
                                object3 = object;
                                object = module_C7F15E;
                                try {
                                    n = ((EventPacket)object3).getPacket() instanceof class_2708;
                                    if (settingArray == null) break block24;
                                    if (n != 0) break block25;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                return;
                            }
                            Object object3 = object;
                            ((ElytraFly)object3).field179.add(System.currentTimeMillis());
                            long unused0 = 0x1766A49B0FE390B6L ^ l;
                            ((ElytraFly)object3).field194("rubberband " + ((ElytraFly)object3).field179.size());
                            n = ((Rusherhack$239)((Object)((ElytraFly)object).field121.getValue())).equals((Object)Rusherhack$239.PACKET) ? 1 : 0;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (settingArray == null) break block26;
                                                if (n != 0) {
                                                }
                                                break block27;
                                            }
                                            catch (MatchException matchException) {
                                                throw ElytraFly.a(matchException);
                                            }
                                            n = ((Boolean)((ElytraFly)object).field523.getValue()).booleanValue();
                                            if (settingArray == null) break block26;
                                        }
                                        catch (MatchException matchException) {
                                            throw ElytraFly.a(matchException);
                                        }
                                        if (n != 0) {
                                        }
                                        break block27;
                                    }
                                    catch (MatchException matchException) {
                                        throw ElytraFly.a(matchException);
                                    }
                                    n = ((ElytraFly)object).field179.size();
                                    if (settingArray != null) {
                                    }
                                    break block26;
                                }
                                catch (MatchException matchException) {
                                    throw ElytraFly.a(matchException);
                                }
                                if (n >= 5) {
                                }
                                break block27;
                            }
                            catch (MatchException matchException) {
                                throw ElytraFly.a(matchException);
                            }
                            ((ElytraFly)object).field168 = (int)30;
                            ((ElytraFly)object).field179.clear();
                        }
                        catch (MatchException matchException) {
                            throw ElytraFly.a(matchException);
                        }
                    }
                    try {
                        object2 = object;
                        if (settingArray == null) break block28;
                        ((ElytraFly)object).invoke69.reset();
                        ((ElytraFly)object2).field387 = 0.0;
                        n = Globals.mc.field_1724.method_6128() ? 1 : 0;
                    }
                    catch (MatchException matchException) {
                        throw ElytraFly.a(matchException);
                    }
                }
                if (n == 0) break block29;
                object2 = object;
            }
            ((ElytraFly)object2).method10.field439((4 ^ 5) != 0);
        }
    }

    public static void field404(Setting[] settingArray) {
        field185 = settingArray;
    }

    public static Setting[] field22() {
        return field185;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1DAC;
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
                throw new RuntimeException("org/rusherhack/client/impl/ElytraFly", exception);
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
            ElytraFly.c[n2] = ElytraFly.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ElytraFly.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ElytraFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43CA;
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
                throw new RuntimeException("org/rusherhack/client/impl/ElytraFly", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraFly.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ElytraFly.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ElytraFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ElytraFly.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 55;
            case 2 -> 19;
            case 3 -> 53;
            case 4 -> 6;
            case 5 -> 40;
            case 6 -> 41;
            case 7 -> 14;
            case 8 -> 21;
            case 9 -> 15;
            case 10 -> 38;
            case 11 -> 37;
            case 12 -> 8;
            case 13 -> 24;
            case 14 -> 51;
            case 15 -> 28;
            case 16 -> 2;
            case 17 -> 58;
            case 18 -> 49;
            case 19 -> 39;
            case 20 -> 30;
            case 21 -> 44;
            case 22 -> 54;
            case 23 -> 18;
            case 24 -> 9;
            case 25 -> 12;
            case 26 -> 4;
            case 27 -> 26;
            case 28 -> 17;
            case 29 -> 16;
            case 30 -> 52;
            case 31 -> 23;
            case 32 -> 11;
            case 33 -> 13;
            case 34 -> 43;
            case 35 -> 0;
            case 36 -> 50;
            case 37 -> 1;
            case 38 -> 5;
            case 39 -> 57;
            case 40 -> 60;
            case 41 -> 25;
            case 42 -> 42;
            case 43 -> 36;
            case 44 -> 27;
            case 45 -> 10;
            case 46 -> 7;
            case 47 -> 63;
            case 48 -> 29;
            case 49 -> 3;
            case 50 -> 35;
            case 51 -> 20;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 47;
            case 55 -> 59;
            case 56 -> 56;
            case 57 -> 46;
            case 58 -> 61;
            case 59 -> 62;
            case 60 -> 32;
            case 61 -> 33;
            case 62 -> 34;
            default -> 22;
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
        ElytraFly.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "+H\u0013eAR7R\u00119[F'QZ(_N!T\u0000eZJ4VZ\u013b";
        objectArray[1] = "\"\r#_My>\u0017!\u0003Wm.\u0014j\u0012P~(Q7\u0014Kx$\u0011#_zb8\u0012\u0017\u0014Kx$\u0011#";
        objectArray[2] = ",9\u0001/\u0016%0#\u0003s\f1  Hb\u000b\"&e\u0015d\u0010$*%\u0001/757?\u000fo\u0003";
        objectArray[3] = "yK%Q\u0001(rD4\u001e`&yO0D";
        objectArray[4] = "s@PX7\\xOA\u0017TQmBN|aS|QRPv^";
        objectArray[5] = "i+;;%lu19g?xe2rv;pc7(;>tv5r\u01c3";
        objectArray[6] = "VjCEcP]eR\n\u000eP]xF";
        objectArray[7] = "2.PfJ\t9!A)7\u0011*&H`";
        objectArray[8] = "<=\u0019\u0017&}\"5\u0003Xkg8?\u001a\u0004zm8(A5gf5)\u001d\u0004mf\"\u0010\u0006\u0018cm2\r\u001a\u0013}m";
        objectArray[9] = "Nv\u001es\u0004RRl\u001c/\u001eFBoW>\u001aNDj\rs\u001fJQhW\u03b5";
        objectArray[10] = "\ro\nEX\u0014\ro\u001d\u0019T\u001b\u0017$\u001d\u0007T\u000e\u0010UL^\fK";
        objectArray[11] = Void.TYPE;
        ElytraFly.l[11] = "java/lang/Void";
        objectArray[12] = Boolean.TYPE;
        ElytraFly.l[12] = "java/lang/Boolean";
        objectArray[13] = "3vUi\fJ\u001aOIs\u000e\u0016\u0000[YpE\u0007\u0007H_5\u0018\u0001\u001cNSu\fJ;_No\u0002\n\u000f\u0001";
        objectArray[14] = Integer.TYPE;
        ElytraFly.l[14] = "java/lang/Integer";
        objectArray[15] = "\u001d+T6=\u007f\u00011Vj'k\u00112\u001d{ x\u0017wVn*d\u0006w@l.m\u0017w`l.m\u0017";
        objectArray[16] = "u\u0006y8[\u001eu\u0006ndW\u0011oMnzW\u0004h<:\"\u0000";
        objectArray[17] = "K)2=\u0017\"W30a\r6G0{p\n%Au g\f;Wu\u0001z\b2V";
        objectArray[18] = Double.TYPE;
        ElytraFly.l[18] = "java/lang/Double";
        objectArray[19] = "z\u007f\"Y\u000fife \u0005\u0015}vfk\u0014\u0012np#6\u0012\th|c\"Y?sza \u0016\u0013Opy1\u001e\u0013{";
        objectArray[20] = "f\u000ffc\u0018qf\u000fq?\u0014~|Dq!\u0014k{5 yF";
        objectArray[21] = "4\u0013\"8\u001fO?\u001c3wsL1\u001e18_";
        objectArray[22] = "cDd\u0016:l\u007f^fJ xo]-[$piXw\u0016!t|Z-o";
        objectArray[23] = "RdH\u0007\u0011\u0017N~J[\u000b\u0003^}\u0001J\u000f\u000bXx[\u0007\u0002\u0012T8Z]\n\u000eN8@K\t\u0007^b\\\u00073\u000e\\oJ[*\fMc[";
        objectArray[24] = "S\\<v\u000eTOF>*\u0014@_Eu;\u0013SY\u0000>.\u0019OH\u0000/!\fD\u0012k-=\u0012U";
        objectArray[25] = "1[e\u000e_D1[rRSK+\u0010rLS^,a#\u0018\u0006\u0015{]}AA^\u0000\f)\u0014\u000b";
        objectArray[26] = Float.TYPE;
        ElytraFly.l[26] = "java/lang/Float";
        objectArray[27] = "Y\u001d\u001e1t\u0004E\u0007\u001cmn\u0010U\u0004W|j\u0018S\u0001\r1o\u001cF\u0003W\u04b8";
        objectArray[28] = "{1O\u0002IQg+M^SEw(\u0006OWMq-\\\u0002ZT}mMZ^J`0\u0006\\WEm&Z\u0002~Rq-\\aTRq";
        objectArray[29] = "j\u0005%b\\nv\u001f'>Fzf\u001cl/Ai`Y1)Zol\u0019%b`nh\u0015'>}~q\u0003+\"I";
        objectArray[30] = "/S\u0006\u0012Y~3I\u0004NCj#JO_Gb%O\u0015\u0012Bf0MO\u03e8";
        objectArray[31] = Long.TYPE;
        ElytraFly.l[31] = "java/lang/Long";
        objectArray[32] = "dj\fg?qxp\u000e;%ehsE*!mnv\u001fg,tb6\u0018,9pbv\fg\u000fme|8,9pbv\f";
        objectArray[33] = "xtuc\u000etdnw?\u0014`tm<.\u0010hrhfc\u0015lgj<\u02d2";
        objectArray[34] = "\u0017m#{B`\u0017m4'No\r&49Nz\nWdd\u001f";
        objectArray[35] = "\u0010\u001c&H\u000eB\u0010\u001c1\u0014\u0002M\nW1\n\u0002X\r&aWV";
        objectArray[36] = "\u0005\u0002\u0003\f\u0014a\u0019\u0018\u0001P\u000eu\t\u001bJA\n}\u000f\u001e\u0010\f\u0007d\u0003^\u0002G\u0007`\u001f\u0002\u0001\f\u000b{\u000e\u0005\bGH@\u0005\u0017\u0003N\u0003u\b\u001c\u0001o\tp\u001f\u001c\u0001";
        objectArray[37] = "]v\u001aUn#Al\u0018\tt7QoS\u0018p?Wj\tU}&[*\b\u000fu:A*-\u0017}/Wv(\u000fu:A";
        objectArray[38] = "%\u0007i\u0002c\u001c9\u001dk^y\b)\u001e O~\u001b/[lE\u007f\rd\u001ekU? \u0001\u0010w";
        objectArray[39] = "o!gA3Dd.v\u000eYGp\"}E";
        objectArray[40] = "\u0011p\u001c\u0002s \u0011p\u000b^\u007f/\u000b;\u000b@\u007f:\fJ^\u001f*";
        objectArray[41] = "D@-6?eOO<y\\hZI";
        objectArray[42] = "\u001a\u0017KP>r\u0004\u001fQ\u001fBf\u001e\u0012R\\";
        objectArray[43] = ",(Q@\u000f\b,(F\u001c\u0003\u00076cF\u0002\u0003\u00121\u0012\u0016^V";
        objectArray[44] = "\b\u001e";
        objectArray[45] = "8U5\u000b#&3Z$DD$&Q$\u000f\u007f";
        objectArray[46] = "Q\fv\u0016e/M\u0016tJ\u007f;]\u0015?[{3[\u0010e\u0016~7N\u0012?\u0421";
        objectArray[47] = "tX3&\u001b?\u007fW\"if*mM *";
        objectArray[48] = "w\u0005*Ft;k\u001f(\u001an/{\u001cc\u000bj'}\u00199Fg>qY\n\u0004i,y\u001b>";
        objectArray[49] = "\u0018$Z/aj\u0013+K`\tj\u001d$X";
        objectArray[50] = "p3x\u0000^~l)z\\Dj|*1M@bz/k\u0000M{vozXIek21M@bz/k\u0000i}z/kzEfz3L^In{";
        objectArray[51] = "\"k\u000fp\b:>q\r,\u0012..rF=\u0016&(w\u001cp\u0013\"=uF\u023a";
        objectArray[52] = "DWE&\u001f\fDWRz\u0013\u0003^\u001cRd\u0013\u0016Ym\u0000>ET";
        objectArray[53] = "y\u001c\u0000|\u001a\ry\u001c\u0017 \u0016\u0002cW\u0017>\u0016\u0017d&BaO";
        objectArray[54] = "\u0001\u0012l|3U\u001d\bn )A\r\u000b%1-I\u000b\u000e\u007f| P\u0007N~&(L\u001dNB<7E\u0000\u0014d 8u\u001a\tg!";
        objectArray[55] = "?\b\u001c\u000eG\"?\b\u000bRK-%C\u000bLK8\"2Y\u0018\u001ay";
        objectArray[56] = "]\u0000!G\u001fX]\u00006\u001b\u0013WGK6\u0005\u0013B@:d^K\u0003";
        objectArray[57] = "\u0002n\"B\u0001P\u0002n5\u001e\r_\u0018%5\u0000\rJ\u001fTg^Z\u0001";
        objectArray[58] = "\r0V@X`\r0A\u001cTo\u0017{A\u0002Tz\u0010\n\u0013Y\f0";
        objectArray[59] = "s$\u0014\u000b[\u0012s$\u0003WW\u001dio\u0003IW\bn\u001eV\u0016\u0000";
        objectArray[60] = "\u0005\u0000hf\u000fO\u0005\u0000\u007f:\u0003@\u001fK\u007f$\u0003U\u0018:-~W\u0011";
        objectArray[61] = "\u0013[(\u0004\u000e\u0002\u0013[?X\u0002\r\t\u0010?F\u0002\u0018\u000eam\u0018UR";
        objectArray[62] = "-t>xrQ-t)$~^7?):~K0Nyo*\u0001gr&7lK\u001c\"s`/";
        objectArray[63] = "1\r$G\u0004o1\r3\u001b\b`+F3\u0005\bu,7cP\\?{\u000b<\b\u001au\u0000Zd[";
        objectArray[64] = "xhsB(Kxhd\u001e$Db#d\u0000$QeR5_}";
        objectArray[65] = "Wcm\bD0WczTH?M(zJH*JY*\u001f\u001fl";
        objectArray[66] = "d};\n\u0016/d},V\u001a ~6,H\u001a5yG}\u0017Bbit.W\b\u00198,\u007f";
        objectArray[67] = "#x\u0005=z\r?b\u0007a`\u0019/aLpd\u0011)d\u0016=\u044e";
        objectArray[68] = ":V2A,\u0013:V%\u001d \u001c \u001d%\u0003 \t'luVtC";
        objectArray[69] = ".\u000f_[2&2\u0015]\u0007(2\"\u0016\u0016\u0016,:$\u0013L[!#(SM\u0001)?2So\u001a2?%(L\u001c, ";
        objectArray[70] = "0^\u001e\fib.V\u0004C\u000b~)K";
        objectArray[71] = "Ey4&Cn[q.i$oJj#3\u0002i";
        objectArray[72] = "]\u007f\u0000\u0013\trAe\u0002O\u0013fQfI^\u0017nWc\u0013\u0013\u001aw[#\u0006^\u0018bA~\bO\b)Wc\u0013T\u000f~\u001cD*T\u0003n\\K\u000eO\u001ep]\u007f\fo\u0014dYh\u0013x\u0015s[y\u001e";
        objectArray[73] = "`\u0005\u0017\u0014%/`\u0005\u0000H) zN\u0000V)5}?R\tx\u007f";
        objectArray[74] = "\"BYi:Y>X[5 M.[\u0010$$E(^Ji)\\$\u001eK3!@>\u001e}/)X\u0018DW+;";
        objectArray[75] = "7sH$X37s_xT<-8_fT)*I\r:\u0005nk";
        objectArray[76] = "\u001e#E\u0017\\t\u00029GKF`\u0012:\fZBh\u0014?V\u0017Oq\u0018\u007fGOKo\u0005\"\fKKo\u00154P\u0017kw\u0014?VkKo\u00154P|@u\u0018%[\u001d}u\u0010%G";
        objectArray[77] = "B<\b8/5B<\u001fd#:Xw\u001fz#/_\u0006M&rm\u001b";
        objectArray[78] = "b#\u0004\b\u001eC~9\u0006T\u0004Wn:ME\u0000_h?\u0017\b\rFd\u007f\u0006P\tXy\"MQ\u0003Da5Mc\u001aSc%&H\u0018_y(";
        objectArray[79] = "\u000b\u0007b\u0011vJ\u000b\u0007uMzE\u0011LuSzP\u0016='\r\"\u0014";
        objectArray[80] = "%3M3\u0006\"9)Oo\u001c6)*\u0004~\u0018>//^3\u001d::-\u0004\u01c2";
        objectArray[81] = "JyYA\u0005yJyN\u001d\tvP2N\u0003\tcWC\u001fW\\(";
        objectArray[82] = "8)9P>t$3;\f$`40p\u001d h25*P%l'7p\u0241";
        objectArray[83] = "~C)l!=~C>0-2d\b>.-'cylr}l%";
        objectArray[84] = "Cp'\tK)_j%UQ=OinDU5Il4\tX,E,%Q\\2XqnI\\([m2L\u0017\u0019Zg.Si=Oi%S";
        objectArray[85] = "%W{cjo9My?p{)N2.ts/Khcyj#\u000bi9qv9\u000bU#ho>gi$t~/W";
        objectArray[86] = "N0im8\u0016R*k1\"\u0002B)  &\nD,zm+\u0013Hlo )\u0006R1a19MQ#m(/\u0017\u000f\u000bC*2\nO\u0011k1<\u0006S a6$\u0007l-x&\u001a\u000f@;k1\u001a\u0002B)k7";
        objectArray[87] = "\u001al]pf\u001d\u001alJ,j\u0012\u0000'J2j\u0007\u0007V\u001bf9L";
        objectArray[88] = "W\u0003\u001d\u000fA\u0001K\u0019\u001fS[\u0015[\u001aTB\\\u0006]_\u001fWV\u001aL_\u000eXC\u0011\u00164\fD]\u0000{\u0010\u0014BV\u0018T\u0010\u0018MV";
        objectArray[89] = "_`y\u0005_\u007fCz{YEkSy0HAcU|j\u0005LzY<k_DfC<qIGoSfm\u0005}fQk{Ydd@gj\u000fo\u007fY~zN_";
        objectArray[90] = "\u0000QM\u0018U]\u001cKODOI\fH\u0004UKA\nM^\u0018FX\u0006\rKUDM\u001cPEDT\u0006\nM^_SQAjg__A\u0001oC@NF\bfDBN\\\u0016";
        objectArray[91] = "%P.QKI9J,\rQ])Ig\u001cUU/L=QXL#\f,\t\\R>Qg\u001cUU/L=QPR:W=Q|J/L=6WL?V\u001d\u0016ZW";
        objectArray[92] = "z}0(V\u0019fg2tL\rvdyeH\u0005pa#(M\u0001ecycR\t{{$(C\rxjy\u0405";
        objectArray[93] = "_4?6<z_4(j0uE\u007f(t0`B\u000ey/e ";
        objectArray[94] = "\u0014[\bD 7\bA\n\u0018:#\u0018BA\t>+\u001eG\u001bD32\u0012\u0007\u001a\u001e;.\b\u0007&\u001e7/.]\u0006\u0006!";
        objectArray[95] = "\u0002xe6e>+Ay,gb1Ui/,s6Fojqu-@c*e>\nQ~0k~>\u000f";
        objectArray[96] = "z\"9S<6f8;\u000f&\"v;p\u001e\"*p>*S/3|~+\u0014`4|>:\u00129mB90\u0019!4C9;\n\u0006\"{42\u0018<\u0001t#;";
        objectArray[97] = "x\u0012-\u0017\u001frd\b/K\u0005ft\u000bdZ\u0002urN9\\\u0019s~\u000e-\u0017#r{\f\u0019\\\u0019s~\u000e-";
        objectArray[98] = "\u001fm|f(&\u0001ef)`&\u001bo~ni=[Nehj6\u0014bYrv#\u0019eou";
        objectArray[99] = "H?-bRXT%/>HLD&d/LDB#>b\u047f";
        objectArray[100] = "*\u001cA\u0000h\t6\u0006C\\r\u001d&\u0005\bMv\u0015 \u0000R\u0000{\f,@@K{\b0\u001cC\u0000w\u0013!\u001bJK41*\nSB\u007f";
        objectArray[101] = "Af?b2eh_#x09rK3{{(uX5>&.n^9~2eIO$d<%}\u0011";
        objectArray[102] = "w4\u0018H\u001bHk.\u001a\u0014\u0001\\{-Q\u0005\u0005T}(\u000bH\bMqh\u0019\u0003\bIm4\u001aH\u0004R|3\u0013\u0003Gpw\"\n\n\f~y2\u001a\u0001\u0006Oa";
        objectArray[103] = "$Sr><x8Ipb&l(J;s!\u007f.\u000fpf+c?\u000fPf+c?c`c";
        objectArray[104] = "\u007f#\u0002I>|c9\u0000\u0015$hs:K\u0004 `u?\u0011I%d`=K\u01cf";
        objectArray[105] = "\u0001\u000fTjC\b\u001d\u0015V6Y\u001c\r\u0016\u001d'^\u000f\u000bSQ-_\u0019@\u0016V=\u001f3\u001b\u0011_\u000fT\u0004";
        objectArray[106] = "hqw%\\JtkuyF^dh>hBVbmd%OOn-cr]Kbn>BhVbotYKXnpdyW\u001bF`sn]Lhq";
        objectArray[107] = "\u0000W({Ph\u0000W?'\\g\u001a\u001c?9\\r\u001dmmf\r5";
        objectArray[108] = "`\u0004n\")#k\u000b\u007fmK d\u0002";
        objectArray[109] = "$p\u001bl|c\rI\u0007v~?\u0017]\u0017u5.\u0010N\u00110h(\u000bH\u001dp|c,Y\u0000jr#\u0018\u0007";
        objectArray[110] = "\t\u0001ID0l\t\u0001^\u0018<c\u0013J^\u0006<v\u0014;\f\\h3";
        objectArray[111] = ":X<>]X&B>bGL6AusCD0D/>N]<\u0004>fJC!Yu`CL,O)>j[0D/@CL,O)E_I4^>";
        objectArray[112] = "\b\u0018z\u007fy>\u0014\u0002x#c*\u0004\u000132g\"\u0002\u0004i\u007fj;\u000eDx'n%\u0013\u00193!g*\u001e\u000fo\u007fN=\u0002\u0004i\u0005y*\u0011\u000fq";
        objectArray[113] = ";obq1Md6kh-&y)rb\nBe*`\u001a8Le3%*(_~+\u001bs;Agh+c(Z\u007fV+!:Vfkta;Y\u0002";
        objectArray[114] = "+<\u0016\u001e\u001c\u0007.2Kr\u0469:-)H\u0017^\n=:S\u000f";
        objectArray[115] = "(\u0001;]mB)\u0004<@l3|\u001b|ImH\u0011XaFuVk_fEp3!\u0003c\u0018j\ta\\`M\t";
        objectArray[116] = "\u001c5o[s,\u00162e\u0005Hy\u001c\"l_$KHf6\u0002Hq\u001a=o\u0003x{\u001d718#\u007fJ16X0z\u000b:\f";
        objectArray[117] = "\u0011\u001e%JN(\u0014\u0010x&\u0521\u0015\u001f\u0003,[B{\u001c\u0010l^";
        objectArray[118] = "\f>5\u00125S\t0h~\u0558n\u0000|tD1\u0010S\u007f2\u0002";
        objectArray[119] = "\u0015I\u000e\u0014\u0005jA\u000e\u000b\u0012\u001fZ\u00004WY^6\u0012E\u0006S\t=,\b\u0019\u001b\u0002d]Y\u0013L\tZ";
        objectArray[120] = "n\u0007x\\7mk\t%0\u00b5Ph\u0012&Uu`x\u0001=M";
        objectArray[121] = "4\u0010+=(\u0000p\u000f<9*ah\u001a0?(\rZLrfp[\rG-=w\u00027\u0007r>\"a";
        objectArray[122] = "\u0006L\u0006\u0000 ?\fK\f^\u001bj\u0006[\u0005\u0004wXR\u001f^Z\u001bd\b\u001c\nY{w\r]\u0001cplPH_\u0003ci\u0011Ce\bx4\u0004\u001d\u0005\u001b}u\u000f'\b\bxlP\u0017\u0002\u000fr2k";
        objectArray[123] = "N\u0010\u0002*:o@\u0002\u0019(@gD\u0014\u00149)k}\u001a\u0014)-\r\u0013\u0012\u0012l#7SM\u00119@";
        objectArray[124] = ";\u0011z@)_>\u001f',\u052eb8\u000e?I([*U#\u0017";
        objectArray[125] = "\u00034-`jd\u0006:p\f\u0464Y\u0000+hik`\u0012pt7";
        objectArray[126] = ")vi0B\t#qcnyW%pn?.\u0000\u007f 3S\u0012Z\u007fr03\u0001_>y";
        objectArray[127] = "\u0010\u0013HR $\u0015\u001d\u0015>\u009c\u0019F\u0012\u0012S?)\u0016]A\u0004l";
        objectArray[128] = "yw1cd}~f32]TJY\nY3}t&k24lvw";
        objectArray[129] = "E\u0018\u007fYenLS\u007f\u001c\tiBTe\u0004e[\u0012\u0017?S\t<NJ=\u00003|\u0011Ihc97DXa^fwEW\u0005";
        objectArray[130] = "89G($?f3E-\u001e6*gS%x;W2J&&7mr\u0015%sT";
        objectArray[131] = "056.7J5y7iVY28\u0002.?Y2D0(k\u000e.(b\"$\b_";
        objectArray[132] = "\u0004\u000f\u001a,m\u0006\u0017BM\"\u0017\u0018\u000eTE3O\r\u0014DK$\u0017\r\u0005XCv'\u001d\u0016C[H'\u0005\r\u0007ErgZ\u000eR&";
        objectArray[133] = "Y1\u00172$\u0000PiNnB\u0011_:\u0017?\u0015F\u000foHS?A\\g\u0002/~\u001bOn";
        objectArray[134] = "1QjH\u0017GnLpVz\u00120SeA-Ek\u000f1\u0017z\u001c>Ud@AC#Oz";
        objectArray[135] = "'\u0005Xj)\f\"\u000b\u0005\u0006)1+G\u0019<-OxD_z";
        objectArray[136] = "HI\u0006.6DF[\u001d,LXLN\t=\u000bH%\u001a\u00152tE\u001fZJ1!&HI\u0006.6DF[\u001d,L";
        objectArray[137] = "MPY\t\\YH^\u0004e\u04e7d\u0012\u0014\u000b\u0015DYMT\n\u001a ";
        objectArray[138] = "\u0014\u001b\u0007Wb\u0018P\bHBr|HaH[lDN[\b\u0004o\u0011-";
        objectArray[139] = "xF|\u000bE\u0001}H!gG<t\u0004=]AB'\u0007{\u001b";
        objectArray[140] = "8\u0007\fZ{->\u0007\rI;]o]\u0004F(\n<\fQ\u0012Dd:Y\u0011\u001d4b:X\u0002]";
        objectArray[141] = "\u001c-.&H/\u001bn\u007fw5_$R\u000b%5r@svc\nu\u0003\"'";
        objectArray[142] = ">:\u0016\u0006A\u001d`0\u0014\u0003{\u00186{\u0005\u0003\u0001\u001aQ1\u001b\bC\u0015kqD\u000b\u0016v";
        objectArray[143] = "}+<ON}x%a#[@)o;\u001bX}x:hF2{)j=I\u000f*|9`#";
        objectArray[144] = "%\u001dyx=},Vy=Qz\"Qc%=Hv\u001d3zi\u001f$N8-k\u007f7Ky&Qt,\u0016lx1g)WgB:|tB9\")y5I\u0003rjt?I>-*u0-";
        objectArray[145] = "};w1a.x5*]\u0530\u0013+:-0~#{u~g-";
        objectArray[146] = "(\fcp,-t\u0004)g]\u0004T;\u000eO\u001a\u000b\u0013F#$8>q\u001a+n/";
        objectArray[147] = "v.WM+Gqm\u0006\u001cV\u0015mm^\u0011-x.pQ\t3\u0002)wR\fVHur\u000f\u0016l\b*qZu";
        objectArray[148] = "\u0006e#8\u001f8\u0003k~T\u051c\u0005P*a,\u0011i\u0006'q(";
        objectArray[149] = "cY4{iA7\\05085_r\u0006mD;No&p8cYs73CbNj$08";
        objectArray[150] = "\u0001\rkl\u0016QW\u0000{hdRUA\\u\u001fE\\TaJ\rYEP\u0010(\u0016\rT\u0003ay\u001cZ_=";
        objectArray[151] = "\u0011~Z1IgJj\u001a0\u0018\u0000N\u007fV1%:HtZ(_=Ow_M";
        objectArray[152] = "p\n;!Su3\fk4(nj\u0015W?J;v\u00039<Y{ss6<\u0018v{\u001d5/Xs\u000b\u00125nU{e\u0011&.P\u000b";
        objectArray[153] = "=NkM\t\u0006i\u000fwKnDn\u001eh-T\\e\u000fnWS[f\n\u000b";
        objectArray[154] = "';\u007fGZ-{35P+\u0017U\u0001\rowO';\u007fGZ-{35P";
        objectArray[155] = " Xv\u0012\u0006S3\u0015!\u001c|^&\u0014\u0016\u0017\u0019\\K\f.\u001d\u0013\t!\u0010q\u0013\u001d1";
        objectArray[156] = "<`u\u0019|25+u\\\u00105;,oD|\u0007o`0\u0012!P;;l@+`1<f\u001e\u0010`m;\u007fG-?-:p#";
        objectArray[157] = "O]\u001b0!VJSF\\\u0168k\u0010C@d>QP\u001cC1";
        objectArray[158] = ":\twgV\u001fa\u001d7f\u0007xc\fp]W\b\u007fe;zX@`_{%[\u0015\u0003";
        objectArray[159] = "\u0005$izv@\u0000*4\u0016\u0488}\u0006;,swD\u0014`0-";
        objectArray[160] = "S7*\u0002\u0000DV9wn\u048fy\u0005-(P\fI\u0006,(\u000e\f";
        objectArray[161] = "\n/2p|(\u000f!o\u001c\u0533\u0015\u00042;ap{\u0007!{d\u0000";
        objectArray[162] = "\u0007zgua@\r}m+Z\u001e\u000b|`z\rIQ,<\u00161\u0013Q~>v\"\u0016\u0010u";
        objectArray[163] = "\u000bBS\rJm\u0018\u000f\u0004\u00030u\r\t\u0002\u00150?[\u0019\u001f\r\r`\u001b\u0018\u0010i";
        objectArray[164] = "\u000389!Y6\u00066dM\u03e4\u000b\u000fzxw]u\\y>1";
        objectArray[165] = "7|=R\u0003z2r`>\u01d5Ghbf\u0006\u001c}(=eS\u007fw9a<]E7fbi>O&:;g\u0004\u000fy9n\u0004\u000e\u001e%``>NA&5\u00034_\u001d\u007f;9t\u0000\u001e*X";
        objectArray[166] = "}K0'c\\xEmK\u01e0a~Tu.bXl\u000fip";
        objectArray[167] = "z<.IL\u000f\u007f2s%\u01652,sl]B^z~|Y";
        objectArray[168] = ":xU\\]/dz\u0016Q\u0002_m'JWQ\b:y\u001a\u000e\r_:xU\\]/dz\u0016Q\u0002";
        objectArray[169] = "O{w\u0019.=E4b\rO%W!g\r\b5>$xP2+P'k\u00107[O{w\u0019.=E4b\rO";
        objectArray[170] = "vq\b&(#s\u007fUJ\u018c\u001ez3Ip,`)0\u000f6";
        objectArray[171] = "oK`'yqjE=K\u0537Lc\t!q}20\ng7";
        objectArray[172] = "Ao\b^q\u0007C \u000fA6=\u0000?Kq B{3U\u00104M\u00150FP1=Ki\\P-\u0000\u0014)]_I";
        objectArray[173] = "\u0000.\u0014-~p_w\u001d4b\u001bVz\u0011\u001ds\u007fT|\u0011+r[^k\u0007/d@]p\u0011Fwq^rSvgbEjm";
        objectArray[174] = "AyCG\u0016zH~\u000eRm\u0138%s\u001d\u000f\u00107Kp\u000eO\u0015G";
        objectArray[175] = "\b7\u00196\u001d9\u0004f\u0019kek\u0006q&[\u000egPbN;\u001db\u0011it";
        objectArray[176] = "Fx4\nIG\u0005~d\u001f2\\TqX\u0014P\t@q6\u0017CIE\u00019\u0017\u0002DMo:\u0004BA=`:EOISc)\u0005J9";
        objectArray[177] = ",T`b{\u007f \u00117i\u0000k*\u0002=bW<u^a\u000egc/\u000e?qn;vR";
        objectArray[178] = "F>p6ww\u001e?h~\u0005\u04e4xo+-d`\b! x<\u001eHk{7a#\u0017+z8\u0005";
        objectArray[179] = "\u0002aj$#H\u0007o7H\u027eu\u000e#+r'\u000b] m4";
        objectArray[180] = "tUoA`Gq[2-\u021az+K4\u0015\u007f@k\u00147@";
        objectArray[181] = " \u0001IA\u00021%\u000f\u0014-\u00b5\fuE\u0000\u0014Fl3\u0007\u0001PG\f";
        objectArray[182] = "x]?P S}NvJ\u0010_{k*Y\u007fZm[M\u0006q\\8TwF._m7";
        objectArray[183] = "JS\u000eJ\u0007\u001aJHIC8\u000e_Q2\\@\u001cN-\u001c\u0001T\r\bFB\u000bV\b2";
        objectArray[184] = ":)\u001c\u000f\u000fH?'Ac\u008bue7G[\u0010O%hD\u000e";
        objectArray[185] = "AE3!:(DKnM\u0380\u0015BZv(;,P\u0001jv";
        objectArray[186] = "i$\u0012lXR5,X{)z\u0015\beBd0i$\u0012lXR5,X{";
        objectArray[187] = ".\r%A\u0013/r\u0005oVb\u0003T&Y{%\u0017V|/US(d\u001es]\u0019?";
        objectArray[188] = "3!\u00033/[0 \u0003m/ka#]u\bP3z\u0003\ro\nh|[7/Uk)8";
        objectArray[189] = "L-0\u001eq\bI#mr\u04f05@oqHuK\u0013l7\u000e";
        objectArray[190] = "\u000eM&<a \u0007\u0006&y\r'\t\u0001<aa\u0015YCf6\r+\u000e\u001a98=;\u001d\u0001!\u0006";
        objectArray[191] = "7|\"B\u001e\u001f/$r\u001c}\u000f5X\"T1\t1}O\u0015\u001c\fvxuUC\u000f#\u001b";
        objectArray[192] = "\u0000[j\u001agt[Bi\u00124\u001a\\Ul\u00110vn\u0001*Ji'9X\u007f\u001a2w\u0002\u0007b\u0000,\u001a";
        objectArray[193] = "U=K\u0015?\u001dP3\u0016y\u03af \u0000y\u0002@{@F;\u0003\u0004z \ny\u0019\t'\u001dU9\u0018\u0006C";
        objectArray[194] = "\u001dj7\u001as\u001b\u0018djv\u0415&\u001b\u007fi\u00131\u0016\u000blr\u000b";
        objectArray[195] = "G\"oV(\t\u0011?bM2e;\u0017\r}\t(8\fS\t>Y\u00184?_#T\u0003.";
        objectArray[196] = "{\u0001!rhBuZ;kVFl\u00048y\u0011V\u0005\t/s3\u00065\u0019<h+8{\u0001!rhBuZ;kV";
        objectArray[197] = "<.PS@\u0010e;\u0007_Yu)R\nF\u0015\u0019;#[LB\u0012\u0005nD\u0004IKt?NSBu";
        objectArray[198] = "8tN\u0019@{`j\u0010Y?-llsM[?l\u0010\u0017DY>dj\u0010CZ;\u0001";
        objectArray[199] = "`V\u0000*hgeX]F\u03f7ZcIE#icq\u0012Y}";
        objectArray[200] = "[?e\u0018~-Rte]\u0012*\\s\u007fE~\u0018\u000b4!\u001c\"O\u0001n}\u001aquA1~O\u0012";
        objectArray[201] = "W\u00159b7 \u0003T%dPa\bZ4\u00029p\u000eMg2)c\u0015UY";
        objectArray[202] = "d3LP{AmxL\u0015\u0017Fc\u007fV\r{t5=\nW(#oa\u0006\u0017gMlrF\u0012\u0017\u00135hF\u000e*LuiIj";
        objectArray[203] = "c>Q}\u0012wf0\f\u0011\u04e9Jcz\u0004}T!=p\u0006xn+nq\u0015a\u0000(}1\u0010\u0011\u000f(<<\u0018\u007f\f;|9h";
        objectArray[204] = "$P`\u0019X\u0018(\u00157\u0012#\f\"\u0006=\u0019t[|U`u\u001a_,\u00134\r]X>\u0016e";
        objectArray[205] = "\na06^B\u0006$g=%V\f7m6r\u0001Sj6Z\u001c\u0001W$i9\u001e\u0007\u0006(0";
        objectArray[206] = "\u0010Mv\u0018\u0017#\u0015C+t\u052f\u001e\u001c\u000f7N\u0013`O\fq\b";
        objectArray[207] = "_\u000e8h\u001dC\u0018\t*mL;\u0003^+p\u0017W1\tf)A;_\u000e4o\rV\u001cUk-\u000e;_\b2hOKY\b3{\u000f;_\r,\u007fLR\u0006S.h\u0017;";
        objectArray[208] = "u~\u000fH\u0017\nppR$\u01c17vaJA\u0016\u000ed:V\u001f";
        objectArray[209] = "\u0016^P==5@NJ94MTJR\u00015\u000fRBV\u000b?)FV..8*J\u0019\u001e>+1R'\u001e|9=K\u001aA<82/";
        objectArray[210] = "\\JU\"(u\\SQfEpA^D=(BOGS4EwE\u0018Ac%d@YJY";
        objectArray[211] = "\u0017\u0018?\u0005?\u000fO\u0006aE@\u01d2.L=ZxU\u0014\fbY-6\u001eG7H$\u000bA\u00076G@";
        objectArray[212] = "\riQTl\bPs\u000bM6kO|Nv8\r_|VY<\u00074!S_i\b\u000ea\f\\<k\u0004*YM5V[jXBQ";
        objectArray[213] = "!\u0018\u0010X|\u0010*B\u0005\u0006@\u0125GOE_#V=D\u001fJ}";
        objectArray[214] = "\u0018_(/<1\u0019Z/2=@z`[\u000e\u0019\u000b!\u0005qh%$P\u0004to8%";
        objectArray[215] = "A=]%\u007f\u001dMl]x\u0007[O{u/{AEa0%lCA<\u0000/kI\u001f\u0007\u0000slPF:_3m_\"";
        objectArray[216] = "(3\u007fh\u0018V.*1vA=\u018dC{3\u0018F*,3t\u0006\u0002nC";
        objectArray[217] = "(u\u0005u3\f6}Le^\u0004?s\u0014m26o5K:aam4\u001ek \u0011#?K3^Qid\u0004nc\u000e)e\u000b\n";
        objectArray[218] = "\u0014\u0015\u0014y1\u0000RD\u001f/8>JIH|\u0000WJSC\u0013:ZEA\u0016y&\u0005KO.";
        objectArray[219] = "\u0010n\u0018|Y\u0001ShHi\"\u0004\nqthAD\u0004-\u0014{D\u0005\u000f\u0017\u001f`\u0019\u0010Qw\feX\u001bk";
        objectArray[220] = "d^.>':aPsR\u0458\u0007gAk7&>u\u001awi";
        objectArray[221] = "w-\u0017`'>r#J\f\u01fa\u0003q8Iie3a+Rq";
        objectArray[222] = "j f>9GfqfcA\u0015dfN4=\u001bn|\u000b>*\u0019j!;4-\u00134\u001a";
        objectArray[223] = "(0Y)-;\"7Sw\u0016e$6^&A2~f\u0000J}h~4\u0000*nm??";
        objectArray[224] = "`?tj8\u001b0p'=k+\",kY:P8+vc:W(A.x0Dd0(}%Q`A.y8F:q~6k\u0011iA";
        objectArray[225] = "y)ob\"X!71\"]\u03ba@}m=e\u0002z=2>0a";
        objectArray[226] = "'\u0019\fc \t\"\u0017Q\u000f\u05534x\u0007W7?\u000e8XTb\\";
        objectArray[227] = "rt[+T~wz\u0006G\u049eC$;\u0019?Z/r6\t;";
        objectArray[228] = "\u0006ZR\r>(V\u0014P\u0017?WQ\nF\u000b?\u0000\u0006P\u0010USn\u000e\u0012I\u0002,>@\u0010S\u0003";
        objectArray[229] = "(nQ\u0012{!zd\u001e\u0014\n\n\u0007\u0014\u0005P7u0xWZxs";
        objectArray[230] = "\u0019*\u001a0\u001b|XcMn\u0005\u0002N{\u001bk\u000fU\u0019!L7ciC!\u00195\u0003zF`\u0012";
        objectArray[231] = "nX3{ YkVn\u0017\u01e6d1Fh/?^q\u0019kz\\T`E2tf\u0014?Fg\u0017";
        objectArray[232] = ",0ozM\u000b)>2\u0016\u04f36,0ozM\u000b)>2";
        objectArray[233] = "db \u0002Apz`)W<o{!\n\u0016Qyz]0\f\fif33\u001fLl\u0016mj\u0005Lp+2*\u0004C\u0014";
        objectArray[234] = "2ZNm|\u001eq\\\u001ex\u0007\u001b0Y^\u0012l\u0003rL\u0018r\u007f\u00063G\"yd[&\u0019Bja\u001a-#";
        objectArray[235] = "SvC\u0010(UZ=CUDYX+]F\u0013\t\u0001\u007f\u0003*-]^#\u0007\u001a=NE;";
        objectArray[236] = "OJbr)\u0004JD?\u001e\u04ff9\u001e\b;~2\u0003JI'x";
        objectArray[237] = "krC(\u001d6ki\u0004!\"\"~pr9X xp_?D$wWF5O!\u0013g]cMwstX\"FMniW>C1.oB;\"";
        objectArray[238] = "~\u0005K\u0014W\u001b{\u000b\u0016x\u0421&p\u0018B\u0005[Hs\u000b\u0002\u0000";
        objectArray[239] = "%+kmuN|><al+},BnqGq>gn}+%kqwm\u0013gkw0w+,6o2s\u0011lilg\u0010";
        objectArray[240] = "~\u0001\u0001LP\u0004tN\u0014X1\fkX\u0005Io\u000bkB\u00015P\u0000?B\u001c[S\u0013\u007fGl";
        objectArray[241] = "J\u000e\u000b\f~\n\u0017\u0014Q\u0015$i\u0012\r#\f%\u0002\u001e\u0012\f\b/iC\u0017\n] S\u0003H\t\bC";
        objectArray[242] = "JI*vq:\r\u001ey$5E16\u001bA\u0005\u0003;=@'u/\u001bM?`\"|I\t";
        objectArray[243] = "v$[>D-s*\u0006R\u034d\u0010zf\u001ah@n)e\\.";
        objectArray[244] = "R]5E ,\u000bZ8\u0010&@\u0004Juh*8\u0016[\t\u00105+[EcC-0\u0013K\t";
        objectArray[245] = "\u0011\f'\u0003vIM\u0004m\u0014\u0007ld3\u0016]v\u001aO\ft\u0001~PX";
        objectArray[246] = "s\u000f8o\u0011\bzD8*}\u000ftC\"2\u0011=$\u0000sd}Zx]z6G\u001a'^/U";
        objectArray[247] = ".QE[JU}I^\u0013D?uUK\u0013(\u000fvJ\u0016\b\u0012O)ICk";
        objectArray[248] = "\u001b\u00130B\u0010(E\u00192G*8\u0012E5MK%\u001b(lOH{\u0017\u0012,\u0010K.t";
        objectArray[249] = "N,TH*\u000f\u0016:\u000f^{c\u0019\"\u0000C*4JxQ\u001bvc\u0016!]Z6\r\u00152\u001d_";
        objectArray[250] = "s{'\u000b\u000e0vuzg\u01c6\r\u007f9f]\ns,: \u001b";
        objectArray[251] = "g\u0018[pHFnS[5$JlEE&s\u0019<\u0017\u001fJ\u0014Eo\u0010BpT\u001alE";
        objectArray[252] = "~]G>\u007f$!ALpzK<VBV}7,[>o~{:KPlm;?;\u000e5w;#\u0006Quv4G";
        objectArray[253] = "Ka=i=\u0011\u0017iw~L\u001a\u001b{ah!\t\u0019lmk*6\u0019`Wt!\u001e\u001c\u0010o14I\bn<2r\u000f";
        objectArray[254] = "\"5@!\u001ah.p\u0017*a|$c\u001d!6+z4EM\u000b\"?4\u0015/\u0002i?q";
        objectArray[255] = "JT\u007f\u00160\u0004\tR/\u0003K\u0011VV\u0013\u0002(A^\u0017s\u0011-\u0000U-x\np\u0015\u000bMk\u000f1\u001e1";
        objectArray[256] = "\u001d0]jC]A3TnY,IkT5D{\u00193\u0006m(\u0016\u001dn\u0002:YJ\u001eg\u0006 ";
        objectArray[257] = "\n\u00058\u0001aF\u000f\u000bem\u0166{\t\u001a}\b`B\u001bAaV";
        objectArray[258] = "\u0018\u0015\u0011`qo\u0011^\u0011%\u001dh\u001fY\u000b=qZO\u001aTc\u001d=\u0013GS9'}LD\u0006Z";
        objectArray[259] = "\u000303;x#\u000254&yRv\u0002O\u000fY\u0013qS0%&/^\"1 !2_";
        objectArray[260] = ",6E\u0013mG*7\u001e\u0016h%pjY\u00146IB>\u001aKa\u0019\u0015jN\u00172\u001e%`I\u001dl%";
        objectArray[261] = "w\u001aGdrupY\u00165\u000f\u000fH`{\u001dW\u000eTi}\\mtu\u001cZcj7$M";
        objectArray[262] = "\u0013L8|3X\u001d\u0017\"e\rC\u000bQ\u0002si_\u0000-5pjGS\u001d%cq_m";
        objectArray[263] = "8h\u001c\u001c\u0013r`vB\\l*zL\u001eM\u0000&g\fO@\u000esb6\u000f\u001f\r&\u0001";
        objectArray[264] = "vH\rdk\u000b>J\f~*o\u0424,Y}=\u0012tH\u0011\u007f<\b5";
        objectArray[265] = "!?^/3n\u007f/\u000b/2Vw2\u001aK90t2\u001cJ(?d2f(40'>\u0016,*n)2f";
        objectArray[266] = "\"-v\f;m0vjRF/#1T\b=5$,n\b:%Ntu\u0002)i?rp\u0017<mN!j\u0015#)w31\t}T";
        objectArray[267] = "f1w\u000f%S$1qH?k:`w\u0012?\u0007\b62OgW_40\u001c'\u0014=\u007ftO9\u0000_=j\u0010`\be}5\u00135k";
        objectArray[268] = "\u000b\u0013qA^R\u000e\u001d,-\u046eo\u0007Q0\u0017Z\u0011TRvQ";
        objectArray[269] = "_2=Sg4Z<`?\u0483\t\u0000,f\u0007x3@seR\u001b";
        objectArray[270] = "Qk0MP[\u0002s+\u0005^1\u0006u!\u0002[K\u0004\u0012k\u001cP\t\u000b(+CS\\h+\"\u0016\u0002S\u0002x:\rJ]h";
        objectArray[271] = "x\u000f\u001bo\u0019\b}\u0001F\u0003\u01e15|@\u001eg\u001fWo\rIi";
        objectArray[272] = "\u0006sC:c\u0007\u0003}\u001eV\u0361:\n1\u0002lgDY2D*";
        objectArray[273] = "DBR(RQAL\u000fD\u052clH\u0000\u0013~V\u0012\u001b\u0003U8";
        objectArray[274] = "RO\u0010\u0002+k\u001a\b\u000eFo\u0004\u0012\u001a\u0018\u0018kx\u0005\r9\u0018}`\u0004wM\u0019vx\r\rJ\u001eu}hK\u0005I|:\u0019\u001a\u000f\u001ew\u0004RN\u0005D}y\u0004\u0017NBm\u0004XL\u001c\tt9\u0007\f\u001d\u0006\u0010";
        objectArray[275] = "f\u001e\u0018t]L~HG9/\u0093\u0019\u001b\u0018zJ\u000b \tCf\u0014";
        objectArray[276] = "\u0003L\u0014B(^B\u0005C\u001c6 T\u001d\u0015\u0019<w\u0003GBGPKYG\u0017G0X\\\u0006\u001c";
        objectArray[277] = "u8N-n\u0013p6\u0013A\u0412.u|\u001b-(E+v\u0019(\u0012Ey|\u0018{rV|=\u0013AyM!(M!jH`#w";
        objectArray[278] = "D.)~p\u001e\f,(d1z\u0012'8B-\u0002\u00006D:.AC:t9/A\u001d:D";
        objectArray[279] = "p\u000e}\\'\u00198S`\u0012z~'Uj\u0004/)y\n<QCGrZx\u001f!\f6\tf\u000b";
        objectArray[280] = "$>e=HIx6/*9Ff2=<B+%/2$\\Q\"(1!9\u001b~-l;\u0003[!.9X";
        objectArray[281] = "1(`fBo4&=\nDRn6;2]h.i8g>";
        objectArray[282] = "qb(\u0001sIs-/\u001e4s02k'*\u000f ?\u0017\u001e)C6/y\u001d:\u00033_'D \u0003/bx\u0004!\fK";
        objectArray[283] = "+`T|}=.n\t\u0010\u0111\u0000(\u007f\u0011u|9:$\r+";
        objectArray[284] = "T?\u0005Qg^]t\u0005\u0014\u000bYSs\u001f\fgk\u00044DR;<UlD\u00041\\Fi\u0005\u000f\u000b";
        objectArray[285] = "veXpa?\u007f.X5\r8q)B-a\n\"m\u001eu\rd )_75& /\u0018-\r";
        objectArray[286] = "\u001cKnd\u0006r\u0015\u001378`c\u001a@ni74J\u00156\u0005\u001d3\u0019\u001d{y\\i\n\u0014";
        objectArray[287] = "&^),Mh#Pt@\u00cbU%Al%Ll7\u001ap{";
        objectArray[288] = ",\u0014rUZ\u0001)\u001a/9\u0521</\u000b7\\[\u0005=P+\u0002";
        objectArray[289] = "@x\u0017@\u000e\u0001L)\u0017\u001dvSN>+-\u001d_\u0018-@M\u000eZY&z";
        objectArray[290] = "KS\r0YlN]P\\\u022dQK\u0017X0\u001f:\u0015\u001dZ5%0F\u001cI,K3U\\L\\D3\u0014QD2G TT4";
        objectArray[291] = "N]\u000b\u00163T\u0016CUVL\u0004\u001bU3V&6\u001aE\u0014J*\u0002\f9R\u0010<TOY\u0014R=\u0010N9X\u0010'\u001d\u0013\u0004\u0007P&\u0012w";
        objectArray[292] = "\u0012DK%F1\u0012]Oa+&\u0001IM3l6hFSeDb\bUV$OX\u0012DK%F1\u0012]Oa+";
        objectArray[293] = "R\u00076z\u0017aT\u0006m\u007f\u0012\u0003\u000e[*}Lo<\u000fi\"\u001b8k\u000fgdIn\u0014_)fSok";
        objectArray[294] = "s\u001fqaNz!\u0015>g?N@(L0E+\"\u0014 bOd$";
        objectArray[295] = "\u0018{5\u0002\u0000]Ds\u007f\u0015qVHai\u0003\u001cEJve\u0000\u0017d[gi\u000bq\\\u001er>\u001f\u000f\u000f\u001d4x";
        objectArray[296] = "-\u000e\u0014UF\u0004$E\u0014\u0010*\u0003*B\u000e\bF1y\u0006Q^*_{B\u0013\u0012\u0012\u001d{DT\b*";
        objectArray[297] = "4\u001b\u001d\u0013F\u0012uRJMXlcJ\u001cHR;4\u0010K\u0010>\u0007n\u0010\u001e\u0016^\u0014kQ\u0015";
        objectArray[298] = "::\u0001zVw?4\\\u0016\u05a1J</_s\u0014z,<Dk";
        objectArray[299] = "\rC\b\u00183h\u0004DE\rH\u01bfiB\u0004\u001ar9\u000bKO\u001a7UY\u0013_\u0010,h\u0006S^\u001fH";
        objectArray[300] = "(d\u007f\u000f#\u007f|%c\tD,z5\u001fU$#j<eR# oY/\u000e&}ucoQ%(\u0016";
        objectArray[301] = "nrBw;2g9B2W5i>X*;\u0007>~\bwgP4#Zu4jt|Y W";
        objectArray[302] = "\u001f$F\u0018\u0016[\fi\u0011\u0016lA\u001do\u0001\u0011\u00009\u001fwA\u0013VY\fr\u0000\u0018l\t\u0015vB\u001fVIJu\u0017|";
        objectArray[303] = "<R\u0005oD0oJ\u001e'JZgV\u000b'&jdIV<\u001c*;J\u0003_\u001f#n\u001b\f5L;uS\u0002_";
        objectArray[304] = "s\t%}X\u0016v\u0007x\u0011\u040d+p\u0016`tY\u0012bM|*";
        objectArray[305] = "Y\u000ez5)S\\\u0000'Y\u0252nZ\u0011?<(WHJ#b";
        objectArray[306] = "B\u000fsj]kG\u0001.\u0006\u0197V\u0013M*fFlG\f6`";
        objectArray[307] = "t](|I0qSu\u0010\u055a\rx\u001fi*Ms+\u001c/l";
        objectArray[308] = "98~;\u000e\"c?v>KOxk;T_0\u0003g%5K?md6uNO3=,uRrl}-z6";
        objectArray[309] = "\u0018{\u0003AzS\u001du^-\u04dfn\u00149B\u0017~\u0010G:\u0004Q";
        objectArray[310] = "s|F(5Qvr\u001bD\u04bfl\u007f>\u0007~1\u0012,=A8";
        objectArray[311] = "n\u0006&\f7\u000bvPyAE\u0460\u0011_'\u001c}R+\u001fx\u001f(";
        objectArray[312] = "\u001b5\"\u0019\nb\u001e;\u007fu\u0197_\u0018*g\u0010\u000bf\nq{N";
        objectArray[313] = ";2?m\u000ei><b\u0001\u02f6T8-zd\u000fm*vf:";
        objectArray[314] = "\u0012-\u0002>\u0018C\u0017#_R\u0177~\u001eoCh\u001c\u0000Ml\u0005.";
        objectArray[315] = "\u0014)\u0018\nks\u0011'Ef\u02b3N\u0010f\u001d\u0002m,\u0003+J\f";
        objectArray[316] = "0)&D\u0000#9b&\u0001l$7e<\u0019\u0000\u0016d eNl{`}g\u0015\u001d'ctc\u000flxfe!\u0003T:fcf\u0019l";
        objectArray[317] = "W@9^s&RNd2\u00fe\u001b\b^b\nl!H\u0001a_";
        objectArray[318] = "!*9\u0018\u0006]$$dt\u0140`\"5|\u0011\u0007Y0n`O";
        objectArray[319] = "\u0002Y\u001eJ\u0011\u0002\u0007WC&\u00b7?]GE\u001e\u000e\u0005\u001d\u0018FK";
        objectArray[320] = "\u0016D>H\b-\u0013Jc$\u0220\u0010@EdI\u0017 \u0010\n7\u001eD";
        objectArray[321] = "\u0014\u0003\u0004VIq\u0011\rY:\u0102L\u0010L\u0001^O.\u0003\u0001VP";
        objectArray[322] = "WMDmB/\tGFhx58\u0017J1\u00054V\u0014Yq\u0000D";
        objectArray[323] = "\bmb\nST\rc?f\u0208i\u0006pk\u001b_\u0007\u0005c+\u001e";
        objectArray[324] = "\u0016\u0002N\u000fLw\u0013\f\u0013c\u0292J\u0015\u001d\u000b\u0006Ms\u0007F\u0017X";
        objectArray[325] = ":\t-_*3?\u0007p3\u01ec\u000e9\u0016hV+7+Mt\b";
        objectArray[326] = "eD4-\u0010v`JiA\u03f3Kf[q$\u0011rt\u0000mz";
        objectArray[327] = "GK+?X:BEvS\u039f\u0007DTn6Y>V\u000frh";
        objectArray[328] = "\u0002y_L\u0013>\u0007w\u0002 \u023e\u0003\u000e;\u001e\u001a\u0017}]8X\\";
        objectArray[329] = "K+M\u0015D;B`MP(<LgWHD\u000e\u001c$\t\u0012(i@y\u000fL\u0012)\u001fzZ/";
        objectArray[330] = "|j1\b(Ip;1UP\u001br,\fe;\u0017$?f\u0005(\u0012e4\\";
        objectArray[331] = "sh\u0013_9\u001d kU\u0019A\u0002v>\u0011\b$\u000ev)\u0002\u0001A\bsn\u0004_!\u001bv/\u000fe\"^ho\u0013\u001bq].)k";
        objectArray[332] = "ph_\u0012:_#k\u0019TBZ~)gI.M~3'\u0018#C+6\u001dX|@~UD\u0015:\u001bk+\u0017\u0016|]\u0013";
        objectArray[333] = "mk\u0013v\u0003ia:\u0013+{/c-,\u001b\u001075>D{\u00032t5~+@?~5Ct\u0000>qQ";
        objectArray[334] = "f9!fe /;i1k\u001c\u03e1Pa6%~8:)6*f?Pamu{c2gl.~fP";
        objectArray[335] = "\u001atU\r\u0017\u001aLn\u000b\u0014\u0005fAo\u000b\rjVBpV\u0016P\u0016\u001ds\u0003uS\u0000\u0018j\u0013\t\u0005\u001aFs\u0001u";
        objectArray[336] = "kZ<u\bZnTa\u0019\u01a6g8W5uJ\u0016i]b~tW?Nu}I\b\u007fOz\u0019";
        objectArray[337] = "\u001bU$Ju\bG]n]\u0004 gcNs\u0004QQ\u0015p^f\rY_g";
        objectArray[338] = "\t-taR Z.2'*%\u0007lR:Q?\u0000qh:V/j)s0Ec\u001b/v%Pgjs1#\u0010&\u0014 2eV^";
        objectArray[339] = "NJmoWwHS#q\u000e\u001c\u03bf:j|\u000e\u007f\u0010Qle@aI";
        objectArray[340] = "yXK|b@|V\u0016\u0010\u04dd}u\u001a\n*f\u0003&\u0019Ll";
        objectArray[341] = "V+\u00064JB\u0017bQjT<\u0001z\u0007o^kV P02W\f \u00051RD\ta\u000e";
        objectArray[342] = "y!\rtn@p&@a\u0015\u0469\u001dzPn-\u001e':\u000fmx}-qZ|q@r1[s\u0015";
        objectArray[343] = "lICzg\u0015fNI$\\K`ODu\u000b\u001c:\u001f\u001b\u00191NbA\u001b);Ih\u001f";
        objectArray[344] = "u\u0013P:\fP+\u0019R?6[sS|1LZhOZ*__[ND+J;*I^nU\u0001j\u0016];6";
        objectArray[345] = "\u001f\rg\u00182&\u001a\u0003:t\u033d\u001b@\u0013<L-!\u0000L?\u0019N";
        objectArray[346] = "5!\fM\u0018-0/Q!\u04b4\u00106>ID\u0019)$eU\u001a";
        objectArray[347] = "rU3(<W:Q;)f8.C(0gT\u001c\u0017m`9\bKG>7e\u0006{W-,}8";
        objectArray[348] = "\u001f\u0018N[,\u000fM\u001fX\u001a/jHF_A*=\u001f\u001c\u000e\u0015FS\u0019[LO#\u0001\u001eM\rL";
        objectArray[349] = "\u007f'CG,Uz)\u001e+\u01cchse\u0002\u0011(\u0016 fDW";
        objectArray[350] = "/\u0019_[\u000ea&R_\u001ebf(UE\u0006\u000eT{\u0010\u001dXb3$K\u001d\u0002Xs{HHa";
        objectArray[351] = "\u001e\u0002 F\u0010A\rOwHjX\u0018N@C\u000fNuVxI\u0005\u001b\u001fJ'G\u000b#E\twR\u000e\u001e\u001aIv]j";
        objectArray[352] = "\u0010UQ\u0018bZ\u0015[\ft\u01b9g\u0013J\u0014\u0011c^\u0001\u0011\bO";
        objectArray[353] = "1$\u0005p@U4*X\u001c\u008ehgc\\z\u0007\u001051Ul\u0003";
        objectArray[354] = "]Q\u001e[\u0001$\t\u0010\u0002]f\u007f\u0018!\u001bC\u001aoc\\\u001fY^}Y\u001c@Z\u000b\u001e";
        objectArray[355] = "?\u0014xR\u0007::\u001a%>\u0470\u0007i\u0015\"S\u001879Zq\u0004K";
        objectArray[356] = "rXQ5\u0012ewV\fY\u0251X-F\na\rbm\u0019\t4n";
        objectArray[357] = "d[>'z^aUcK\u04bacgD{.{Zu\u001fgp";
        objectArray[358] = "[\u0015sgi\u000b^\u001b.\u000b\u01bc6\u0004\u000b(3v\fDT+f";
        objectArray[359] = ":FI\nlR?H\u0014f\u0493o9Y\f\u0003mV+\u0002\u0010]";
        objectArray[360] = "\u0012w$\u001c{\u0002\u0014,e\u0010#aF*0\u001as6\u0017wbO\u001fQI)e\u001d%\u0011\u0016*0";
        objectArray[361] = "c\u0019:\u0002\u0018\u0015 Yn\u001e\u001av \u00048\u0001\u0013\n7\u0013\f\r\u0014\n;\u000f8\u001bhLa\u0019nX\b\n#\u0018*YhFa\u0002'\u0004U\u0019!\u0003(`";
        objectArray[362] = "-U(\u0003}I([uo\u02b8t.Jm\n|M<\u0011qT";
        objectArray[363] = "VY\u0011#\u0014zSWLO\u042eG\\[\u0012pS*F\u001eI(";
        objectArray[364] = "\u001d\f_Eo\b\u0018\u0002\u0002)\u04805BH\rYw\b\u001d\b\fV\u0013";
        objectArray[365] = "B\u0006\u0004\u001d\u000f\u0001G\bYq\u0459<A\u0019A\u0014\u000e\u0005SB]J";
        objectArray[366] = "i\f\u0019g-ekC\u001exj_<\\ZH| SPD)h/=SWim_";
        objectArray[367] = "1\u0013\u0014\u0014L\u0015m\u001b^\u0003=\u001ea\tH\u0015P\rc\u001eD\u0016[wf\u0002Y\u0014@NtYEJ";
        objectArray[368] = "\u0007-d+8M\fwqu\u0004]awcsk\r\u0001df2`7";
        objectArray[369] = "] \u0004jE/X.Y\u0006\u025b\u0012QbE<Al\u0002a\u0003z";
        objectArray[370] = "\u00008'\r\f2\u00056za\u02f2\u000f\u0003'b\u0004\r6\u0011|~Z";
        objectArray[371] = "K\u0018#\u000b4oBS#NXhLT9V4Z\u001b\u0013g\u000fi\r\u0011\u00132A<0NS3NX";
        objectArray[372] = "-u\u0015@41({H,\u04c0\f.jPI55<1L\u0017";
        objectArray[373] = "#d\u001dR\u001d{b-J\f\u0003\u0005t5\u001c\t\tR#oKTenyo\u001eW\u0005}|.\u0015";
        objectArray[374] = "c&8\u0019xgf(eu\u0159Z`9}\u0010ycrbaN";
        objectArray[375] = "i\r\u0016F\r\u0018l\u0003K*\u046f%eOW\u0010\t[6L\u0011V";
        objectArray[376] = "ER'Y\u0016\u0019ML+C\u0014e\u0011EgRJ\u001e|\u0006z]R\u0000\u0006\u0001}^WeL]x\u0003M_\f\u0002{V.";
        objectArray[377] = "M.+$I~H vH\u03e0C\u001b/q%VsK`\"r\u0005";
        objectArray[378] = "*_k3\b;~\u001ew5ojp\u000fb)o1/\t{7Rno\btS";
        objectArray[379] = "Ur(-O\\\u0003hv4] \u0006ir1^ Uq(kB\u0010Vp(5B ";
        objectArray[380] = "r\u0005RrQCw\u000b\u000f\u001e\u01a5~~G\u0013$U\u0000-DUb";
        objectArray[381] = "\u001e\u0010#\u0019sPB\u0018i\u000e\u0002U_\rs\u001akV%\bx\u001bg\f\u0015\u0018k\u0000\u007f2";
        objectArray[382] = "\u0000\u0007x\u0019i=FVsO`\u0003DU&\u000ekDT<&\u0017ml\u0002V:Hcb:\u0006yIll\u0004@(B:e:";
        objectArray[383] = "?0tWLM6{t\u0012 J8|n\nLxn93Q\u0011/o<w\u000fDLig6\u0003\u001c/";
        objectArray[384] = "x5i'\u001dMq~ibqJ\u007fysz\u001dx+5,,A/\u007fnp~J\u001fuiz q";
        objectArray[385] = "\u0001*8OQ;Z8e\b\nAC%0\r\u0005;Y27vT!^$?\fS&]!ZFU*H<g\u0019\u0015+GX";
        objectArray[386] = "a?!3,[>f(*006g>4\rL5cXaw^'y:*3\r9mXh-R`eb(rQ5\u0006h9.\b;<(f-]Xo2?)\u000eh\u007f!$10";
        objectArray[387] = "p0*P~Ou>w<\u04f8rs/oY\u007fKats\u0007";
        objectArray[388] = "/G\r]WV*IP1\u01c9k#\u0005L\u000bS\u0015p\u0006\nM";
        objectArray[389] = "H\u0019\u0019(B\u0012AR\u0019m.\u0015OU\u0003uB'\u001c\u0010Y\".@CK[q\u0014\u0000\u001cH\u000e\u0012";
        objectArray[390] = "Qc\u0005P\u000fNTmX<\u00a0s\u0007b_Q\u0010CW-\f\u0006C";
        objectArray[391] = "\bJT63\u000f\rD\tZ\u038d2\fVV5uR\u001fS\u0017>";
        objectArray[392] = "Z\u0006#SLC_\b~?\u0431~\u0005\u0018x\u0007SDEG{R0\u0015VBu\u0005P\u0006S\u0003~?";
        objectArray[393] = "'p\u000b>#wsx\tyq\u0014qx\u0018]w\u007f}x\u0018\u0005!/tt\u001auo$!,d";
        objectArray[394] = "e\u0011AN\bQd\u0006X]\u000b*=\u0006QHYV;\u0000<\u000b\\V \u0016[PH\u0016!G<";
        objectArray[395] = "Z\u001at'$DU\u001di4D\u0414(\rc+:VZ\u0002d6)";
        objectArray[396] = "\u001aa\u0006C}|\u001fo[/\u03b0A\u0019~CJ|x\u000b%_\u0014";
        objectArray[397] = "?Q\u001eUWk6\u001a\u001e\u0010;l8\u001d\u0004\bW^jZ]_\n\t8\n\u0007\f\u000092\r\rR;";
        objectArray[398] = "n3Xzs\u001co6_grm0*\u000efq\u00043P\u000bmp\bi`\u001b~k\u0010W";
        objectArray[399] = "\"af\u000f;x$x(\u0011b\u0013\u055d\u0011a\u001e>*$k:\fcm\u007f";
        objectArray[400] = "<}+Z\u001a#9sv6\u0249\u001e:huSX.*{nK";
        objectArray[401] = "vBR\u000e\u000e\u0007sL\u000fb\u0306:u]\u0017\u0007\u000f\u0003g\u0006\u000bY";
        objectArray[402] = "\u001c wU)C\u0010'6S\u0013\u001e\rns`t\u0005\nzb,x\u001b[q5Lk\u001e\u001az\u000f";
        objectArray[403] = "[\b(\\)}]\b)Oi\r\fR @zZ_\u0003t\u001c\u00164YV5\u001bf2YW&[";
        objectArray[404] = "\f\u0001\u0017\u0004SfV\u0006\u001f\u0001\u0016\u000bMRRb\nw]_.[\t;KO@X\u001a{N?\u001e\u0001\u0000{R\u0002AA\u0001t6";
        objectArray[405] = "UZ\u0004\u0000lwY\u000b\u0004]\u00141[\u001c8m\u007f)\r\u000fS\rl,L\u0004i]/!F\u0004T\u0002o I`";
        objectArray[406] = "C`\u0015H<\t\u0017!\tN[K\u001a9\u0011(aS\u001b!\u0010RfT\u0018$u";
        objectArray[407] = "C\u0014\u001b+\f5\u0002N\b\"},SV\u0019|\u0011\u001e\u0007\u0016B'}y_HAxG9\u0000K\u0014\u001b";
        objectArray[408] = "\u001f^su3y\u001aP.\u0019\u019eD\u001cA6|2}\u000e\u001a*\"";
        objectArray[409] = "\u0010\u0003266c\u0015\roZ\u0532^\u0013\u001cw?7g\u0001Gka";
        objectArray[410] = "V\u0019.\u0007\u0006\fS\u0017sk\u00971\u0000Vl\u0013\b]V[|\u0017";
        objectArray[411] = "7\b\u001cOkU2\u0006A#\u0136hh\u0016G\u001btR(IDN";
        objectArray[412] = "bnp@\u0014>g`-,\u02e2\u00034o*A\u000b3d y\u0016X";
        objectArray[413] = "Y\nZ\u0007 \u0001\u000b\u0000\u0015\u0001Q\u0000I\r\u000e[*m\n\u0010\u0001C4\u0017\r\u0017\u0002FQ]Q\u0012_\\k\u001d\u000e\u0011\n?";
        objectArray[414] = "\u0004\u0007Y}H;X\u000f\u0013j9\u0001~*#Xn\u0001~2/D9bNG\ri[>F\r\u001a";
        objectArray[415] = "\nR),p}\u0000U#rK(\nE*('\u001a^\u0001ptK&\u0004\u0002%u+5\u0001C.O .\\Vp/3+\u001d]J$(v\b\u0003*7-7\u00039'$(.\\\t-#\"pg";
        objectArray[416] = "\u001dt\td*\u0016\u000f/\u0015:WT\u001ch5`;C\u001cru16MIwOqiN\u001c\u0014\u0019a+J\f-\u000b:7\u0014q";
        objectArray[417] = "Dls\u0010% Ab.|\u0479\u001dH.2F!c\u001b-t\u0000";
        objectArray[418] = "3\u0005X9c\u001c6\u000b\u0005U]!7J]1eC$\u0007\n?";
        objectArray[419] = "ETSZJh\u0000VTIK\r\u0013XWh]q\u001dIZ%\u0002l\rX\u0011ZI6\u001c\\B%";
        objectArray[420] = "?\rB\u000b6\u0018|\u000b\u0012\u001eM\u000f.\u000f.\u001f.]+NN\f+\u001c tE\u0017v\t~\u0014V\u00127\u0002D";
        objectArray[421] = " vKI\u0011\u0003~|IL+\u0018O,E\u0015V\u0018!/VUSh";
        objectArray[422] = "I\u001a(lr<L\u0014u\u0000\u01a8\u0001EXi:v\u007f\u0016[/|";
        objectArray[423] = "zN\u0017\u0005\u0019Q~\\VE]j,NW1[\u0016*HK\u0015K'%_J\u0004VjzM\u0016\u001a\u001f\u0016rS\u001a\u0000\u001dj";
        objectArray[424] = "\u001eU\u0007\u001fi&\u001b[Zs\u020a\u001b\u0012\u0017FImeA\u0014\u0000\u000f";
        objectArray[425] = "V/t\fs\u000eS!)`\u02ae3U01\u0005r\nGk-[";
        objectArray[426] = "I^^\u0005?\u0003\u0013YV\u0000zn\u001c\r\u001bjn\u0011s\u0001\u0005\u000bz\u001e\u001d\u0002\u0016K\u007fn";
        objectArray[427] = "\u0010\b\r!:<\u0019C\rdV;\u0017D\u0017|:\tD\u0001N&Vn\u001bZOxl.DY\u001a\u001b";
        objectArray[428] = "Z$?\u0012B Vah\u00199?Pcf\u0019U\r\u0004\":D9j\\}>\u001d\u0003*\u0003~k~";
        objectArray[429] = "{ \"g<\u0015~.\u007f\u000b\u023a(wbc18V$a%w";
        objectArray[430] = "\u0010\u0013Z\t\u001f\u0012\u0015\u001d\u0007e\u020c/\u001cQ\u001b_\u001bQOR]\u0019";
        objectArray[431] = "Y1=-('\u000b6+l+B\u000eo,7.\u0015Y5}lB{_r?9')Xd~:";
        objectArray[432] = "@B=\u001cP)GS?Mi/WT7B\u0012B\u0014I8Z\f8\u0013N;_irOKfES2\u0010H3&";
        objectArray[433] = "S=>aI-\u0001o7wMU\u000fh\"g\u00159=>g;Moj5el\u00021Wj%m\rU";
        objectArray[434] = "/\u0003c1P+*\u0004x4<u~\u0011DlYbw\u0000YdYw\u0013Qm=P$b\u0000gj[\u001a";
        objectArray[435] = "b&z\u0017JRpaxL6\bog|\u001eP\u001fN|c\u001es\u0002vyg\b6\u0007vviK\\\u001b)xgs";
        objectArray[436] = "\njZ5:N\u000fd\u0007Y\u0150s\u0001~_!=N\by\u00124";
        objectArray[437] = "L]\u0013|\u001e)\u000f[Cie+P~\u0016o\u0004>Q_\u007fh\u0006lX\u001e\u001f{\u0003-S$\u0014`^8\rD\u0007e\u001f37";
        objectArray[438] = "r4D/\u0010F}3Y<p\u023a\u0000a\r:\u0000P=>M;\u000f4";
        objectArray[439] = "\u00023\u0005{#\u001a\u000bx\u0005>O\u001d\u0005\u007f\u001f&#/S=C|rx\taO<?\u0016\nr\u000f9O";
        objectArray[440] = "n \r\u0006V@k.Pj\u03b7}bbLPR\u00031a\n\u0016";
        objectArray[441] = "\"]\u0003]+i+\u0016\u0003\u0018Ge)\u0000\u001d\u000b\u00100yQEg=q9\u0012\u0014\n#yp\u0002";
        objectArray[442] = "Y\bTb\"$^\u0019V3\u001b\u0006v&76p,\rZ\\1a.\\";
        objectArray[443] = "mg-\u0001MDd,-D!Cj+7\\Mq:gm\n!\u001f7;hC_^~l6]!";
        objectArray[444] = "Zx\u001d=;bS3\u001dxWe]4\u0007`;W\u000bv[:k\u0000Q*Wz'nR9\u0017\u007fW";
        objectArray[445] = "Y|\u0007<P\u001a\\rZP\u047f'U>FjTY\u0006=\u0000,";
        objectArray[446] = "\u0011u[b> \u001d$[?Ff\u001f3f\u000f-~I \fo>{\b+6?}v\u0002+\u000b`=w\rO";
        objectArray[447] = "5\ny>'F0\u0004$R\u02b2{9H8h#\u0005jK~.";
        objectArray[448] = "\"K\b\\9M$RFB`&\u01a0;\u0006^<\u001ex\u0001F\u0001?K";
        objectArray[449] = ")\u00194X/\u0004,\u0017i4\u025b9*\u0006qQ.\u00008]m\u000f";
        objectArray[450] = "\u001b;qp\u0013P\u0003m.=a\u0013d-xb\u0013\u0018^5.=^";
        objectArray[451] = "7l5y0\u0017by .%zvx$s'z2puye\u000bcz\"r[J5i5qf\u0015uh:\u0015";
        objectArray[452] = "\u000b8Kq\f\"\u001d>\u001fw28\u0010]F&\u000b1\u0000'Jc\\:";
        objectArray[453] = "\u0002$g\u001b\u001d4\u000eugFer\fbO\u0011\u0019h\u0006x\n\u001d\u00062\u000e$j\u000e\u0003s\u0005\u001ea\u0015^f[~r\u0010\u001fmauiM\n3\u0001fl\f\u0001\tQ%a\u0006\u00014\u000ee`\te";
        Object[] objectArray2 = objectArray;
        objectArray[454] = "V\u0003\u00046\u001d\"\t\u001f\u000fx\u0018M\u0014\b\u0001W\u00172o\u0004\u001f6\u0003=\u0001\u0007\fv\u0006M_^\u0016v\u001ap\u0000\u001e\u0017y~";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ElytraFly.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ElytraFly.k[n] = clazz = Class.forName(ElytraFly.l[n]);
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
        Field field = ElytraFly.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ElytraFly.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ElytraFly.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ElytraFly.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ElytraFly.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElytraFly.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElytraFly.o(clazz3, string2, clazz2)) != null) {
                    ElytraFly.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElytraFly.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElytraFly.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElytraFly.D(252945660096242L, 0L);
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
        Method method = ElytraFly.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ElytraFly.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ElytraFly.C(l, l2);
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
                String string2 = ElytraFly.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ElytraFly.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElytraFly.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElytraFly.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElytraFly.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElytraFly.D(252945660096242L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElytraFly.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElytraFly.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElytraFly.D(252945660096242L, 0L);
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
            if (c == 'l' || c == 'a' || c == '\u00a2' || c == '\u00aa') {
                field = ElytraFly.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ElytraFly.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ElytraFly.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ElytraFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraFly.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraFly.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ElytraFly.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

