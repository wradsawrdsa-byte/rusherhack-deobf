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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1723;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_310;
import net.minecraft.class_4174;
import net.minecraft.class_9334;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$213;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.events.game.EventCancellableImpl8;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoEat
extends ToggleableModule {
    private final NumberSetting<Integer> field594;
    private final NumberSetting<Integer> string82;
    private final BooleanSetting invoke40;
    private final BooleanSetting field175;
    private final BooleanSetting invoke135;
    private final BooleanSetting field611;
    public static AutoEat field70;
    private int field497;
    private final BooleanSetting field571;
    private class_1268 invoke17;
    private final BooleanSetting string159;
    public boolean field607;
    private final BooleanSetting field635;
    private final BooleanSetting string77;
    private final BooleanSetting field619;
    private final BooleanSetting field519;
    private final EnumSetting<Rusherhack$213> field521;
    private int field214;
    private static int Q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Exception decompiling
     */
    private boolean string92(class_1799 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    private boolean field150(class_1799 object) {
        block25: {
            boolean bl;
            block23: {
                long l = a ^ 0x36030B45BB7BL;
                int n = AutoEat.string85();
                AutoEat module_9EA2A6 = object2;
                Object object2 = object;
                object = module_9EA2A6;
                try {
                    block24: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl = (Boolean)((AutoEat)object).invoke135.getValue();
                                                        if (n == 0) break block23;
                                                        if (bl) {
                                                        }
                                                        break block24;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw AutoEat.a(class_1512);
                                                    }
                                                    if (((AutoEat)object).invoke17 != null) {
                                                    }
                                                    break block24;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw AutoEat.a(class_1513);
                                                }
                                                bl = ((class_1799)object2).method_7960();
                                                if (n == 0) break block23;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoEat.a(class_1514);
                                            }
                                            if (!bl) {
                                            }
                                            break block24;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoEat.a(class_1515);
                                        }
                                        bl = Globals.mc.field_1724.method_6115();
                                        if (n == 0) break block23;
                                    }
                                    catch (class_151 class_1516) {
                                        throw AutoEat.a(class_1516);
                                    }
                                    if (bl) {
                                    }
                                    break block24;
                                }
                                catch (class_151 class_1517) {
                                    throw AutoEat.a(class_1517);
                                }
                                if (((IMixinLocalPlayer)((Object)Globals.mc.field_1724)).getUsingItemHand() == ((AutoEat)object).invoke17) {
                                }
                                break block24;
                            }
                            catch (class_151 class_1518) {
                                throw AutoEat.a(class_1518);
                            }
                            if (((class_1799)object2).method_7909() == Globals.mc.field_1724.method_5998(((AutoEat)object).invoke17).method_7909()) break block25;
                        }
                        catch (class_151 class_1519) {
                            throw AutoEat.a(class_1519);
                        }
                    }
                    bl = false;
                }
                catch (class_151 class_15110) {
                    throw AutoEat.a(class_15110);
                }
            }
            return bl;
        }
        return ((AutoEat)object).field336((class_1799)object2);
    }

// [decompilation] body replaced: obfuscated control flow
    private static /* synthetic */ Boolean lambda$findFoodSlot$6(Predicate var0, AtomicInteger var1_1, Comparator var2_2, AtomicReference var3_3, Integer var4_4, class_1799 var5_5) {
        block25: {
            block26: {
                block27: {
                    block28: {
                        var6_6 = AutoEat.a ^ 36544261396867L;
                        var8_7 = AutoEat.invoke21();
                        v0 = var0;
                        var0 = var5_5;
                        var5_5 = v0;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v1 = var5_5.test(var0);
                                                        if (var8_7 != 0) break block25;
                                                        if (v1 == 0) break block26;
                                                    }
                                                    catch (class_151 v2) {
                                                        throw AutoEat.a(v2);
                                                    }
                                                    v3 = var1_1;
                                                    if (var8_7 == 0) {
                                                    }
                                                    break block27;
                                                }
                                                catch (class_151 v4) {
                                                    throw AutoEat.a(v4);
                                                }
                                                if (v3.get() != -1) {
                                                }
;
                                            }
                                            catch (class_151 v5) {
                                                throw AutoEat.a(v5);
                                            }
                                            v1 = var2_2.compare(var0, (class_1799)var3_3.get());
                                            if (var8_7 != 0) break block25;
                                        }
                                        catch (class_151 v6) {
                                            throw AutoEat.a(v6);
                                        }
                                        if (v1 > 0) {
                                        }
                                        break block26;
                                    }
                                    catch (class_151 v7) {
                                        throw AutoEat.a(v7);
                                    }
                                    v1 = (int)class_1723.method_36211(var4_4);
                                    if (var8_7 != 0) break block28;
                                }
                                catch (class_151 v8) {
                                    throw AutoEat.a(v8);
                                }
                                if (v1 == 0) {
                                }
;
                            }
                            catch (class_151 v9) {
                                throw AutoEat.a(v9);
                            }
                            v1 = (int)class_1723.method_36211(var1_1.get());
                        }
                        catch (class_151 v10) {
                            throw AutoEat.a(v10);
                        }
                    }
                    try {
                        try {
                            if (var8_7 != 0) break block25;
                            if (v1 == 0) {
                            }
                            break block26;
                        }
                        catch (class_151 v11) {
                            throw AutoEat.a(v11);
                        }
lbl86:
                        // 3 sources

                        var3_3.set(var0);
                        v3 = var1_1;
                    }
                    catch (class_151 v12) {
                        throw AutoEat.a(v12);
                    }
                }
                v3.set(var4_4);
            }
            v1 = 0;
        }
        return (boolean)v1;
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string156(EventCancellableImpl8 var1_1) {

    }
    @Subscribe
    private void field254(EventBaritoneControl object) {
        block14: {
            boolean bl;
            block15: {
                int n;
                block13: {
                    long l = a ^ 0x3C5E2AD7869EL;
                    n = AutoEat.invoke21();
                    AutoEat module_9EA2A6 = object2;
                    Object object2 = object;
                    object = module_9EA2A6;
                    try {
                        try {
                            bl = field479.field173;
                            if (n != 0) break block13;
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1512) {
                            throw AutoEat.a(class_1512);
                        }
                        bl = (Boolean)((AutoEat)object).string77.getValue();
                    }
                    catch (class_151 class_1513) {
                        throw AutoEat.a(class_1513);
                    }
                }
                try {
                    try {
                        if (n != 0) break block15;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw AutoEat.a(class_1514);
                    }
                    bl = ((AutoEat)object).invoke133();
                }
                catch (class_151 class_1515) {
                    throw AutoEat.a(class_1515);
                }
            }
            try {
                if (bl) {
                    ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
                }
            }
            catch (class_151 class_1516) {
                throw AutoEat.a(class_1516);
            }
        }
    }

    private boolean field336(class_1799 object) {
        long l = a ^ 0x25C0A1F4A4DL;
        AutoEat module_9EA2A6 = object2;
        Object object2 = object;
        object = module_9EA2A6;
        return object2.method_57826(class_9334.field_53964);
    }

    private int field586() {
        Comparator comparator;
        AutoEat module_9EA2A6;
        Predicate<class_1799> predicate;
        block13: {
            int n;
            block12: {
                int n2;
                long l;
                block10: {
                    block11: {
                        l = a ^ 0x424D591C35B7L;
                        module_9EA2A6 = predicate;
                        predicate = module_9EA2A6::string92;
                        n2 = invoke43.invoke21();
                        comparator = (class_17992, object) -> {
                            long l = a ^ 0x660B1041A6DBL;
                            AutoEat module_9EA2A6 = object2;
                            Object object2 = object;
                            object = module_9EA2A6;
                            return Float.compare(((AutoEat)object).field32((class_1799)class_17992), ((AutoEat)object).field32((class_1799)object2));
                        };
                        try {
                            try {
                                n = predicate.test((class_1799)((Object)AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2431856897061469051L, (long)l), (long)2415288317204248290L, (long)l)));
                                if (n2 != 0) break block10;
                                if (n != 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw invoke43.a(class_1512);
                            }
                            return (int)45;
                        }
                        catch (class_151 class_1513) {
                            throw invoke43.a(class_1513);
                        }
                    }
                    n = predicate.test((class_1799)((Object)AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2431856897061469051L, (long)l), (long)2424463586102195843L, (long)l))) ? 1 : 0;
                }
                try {
                    try {
                        if (n2 != 0) break block12;
                        if (n != 0) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw invoke43.a(class_1514);
                    }
                    n = InventoryUtils.getSelectedHotbarSlot() + 36;
                }
                catch (class_151 class_1515) {
                    throw invoke43.a(class_1515);
                }
            }
            return n;
        }
        AtomicReference atomicReference = new AtomicReference();
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        boolean bl = 3 >> 1;
        InventoryUtils.loopInventory((arg_0, arg_1) -> AutoEat.lambda$findFoodSlot$6(predicate, atomicInteger, comparator, atomicReference, arg_0, arg_1), (Boolean)((invoke43)((Object)module_9EA2A6)).field519.getValue(), 3 >> 2, bl, (boolean)((BiFunction)bl));
        return atomicInteger.get();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field327(int n, class_1268 object) {
        block56: {
            long l;
            block58: {
                CallSite callSite;
                block57: {
                    CallSite callSite2;
                    class_310 class_3102;
                    int n2;
                    block54: {
                        CallSite callSite3;
                        block50: {
                            AutoEat module_9EA2A6;
                            block51: {
                                block53: {
                                    AutoEat module_9EA2A62;
                                    block52: {
                                        AutoEat module_9EA2A63;
                                        block45: {
                                            block39: {
                                                block40: {
                                                    int n3;
                                                    int n4;
                                                    Object object2;
                                                    block48: {
                                                        int n5;
                                                        block49: {
                                                            CallSite callSite4;
                                                            CallSite callSite5;
                                                            block46: {
                                                                block47: {
                                                                    int n6;
                                                                    block43: {
                                                                        block44: {
                                                                            block41: {
                                                                                block42: {
                                                                                    l = a ^ 0x37A1A21C3145L;
                                                                                    n2 = AutoEat.string85();
                                                                                    var0_1 = module_9EA2A6;
                                                                                    module_9EA2A6 = this;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (n2 == 0) break block39;
                                                                                                    if (var0_1 != class_1268.field_5808) break block40;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw AutoEat.a(class_1512);
                                                                                                }
                                                                                                n6 = module_9EA2A6.field214;
                                                                                                if (n2 == 0) break block41;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw AutoEat.a(class_1513);
                                                                                            }
                                                                                            if (n6 != -1) break block42;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw AutoEat.a(class_1514);
                                                                                        }
                                                                                        module_9EA2A6.field214 = InventoryUtils.getSelectedHotbarSlot();
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw AutoEat.a(class_1515);
                                                                                    }
                                                                                }
                                                                                n6 = class_1723.method_36211((int)var1_2) ? 1 : 0;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (n2 == 0) break block43;
                                                                                    if (n6 == 0) break block44;
                                                                                }
                                                                                catch (class_151 class_1516) {
                                                                                    throw AutoEat.a(class_1516);
                                                                                }
                                                                                InventoryUtils.setHotbarSlot((int)(var1_2 % 9));
                                                                                module_9EA2A63 = module_9EA2A6;
                                                                                break block45;
                                                                            }
                                                                            catch (class_151 class_1517) {
                                                                                throw AutoEat.a(class_1517);
                                                                            }
                                                                        }
                                                                        n6 = var1_2;
                                                                    }
                                                                    n5 = n6;
                                                                    try {
                                                                        callSite5 = AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (long)2687695333706927435L, (long)l);
                                                                        if (n2 == 0) break block46;
                                                                        if (callSite5 == false) break block47;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw AutoEat.a(class_1518);
                                                                    }
                                                                    n5 -= 9;
                                                                    n5 += ContainerUtils.getMenuSize((class_1703)((Object)AutoEat.e("\u00c1", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (long)2697769439009221504L, (long)l)));
                                                                }
                                                                callSite5 = AutoEat.e("\u00e1", (Object)AutoEat.e("\u00cb", (long)2701711045447570425L, (long)l), (long)2701331199765670765L, (long)l);
                                                            }
                                                            object2 = callSite4 = callSite5;
                                                            try {
                                                                n4 = -1;
                                                                if (n2 == 0) break block48;
                                                                if (object2 != n4) break block49;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw AutoEat.a(class_1519);
                                                            }
                                                            n3 = InventoryUtils.getSelectedHotbarSlot();
                                                            module_9EA2A6.field497 = var1_2;
                                                        }
                                                        object2 = n5;
                                                        n4 = n3;
                                                    }
                                                    InventoryUtils.swapSlots((int)object2, n4);
                                                    InventoryUtils.setHotbarSlot(n3);
                                                    module_9EA2A63 = module_9EA2A6;
                                                    break block45;
                                                }
                                                AutoEat module_9EA2A64 = module_9EA2A6;
                                                module_9EA2A64.field497 = -1;
                                                module_9EA2A64.field214 = -1;
                                            }
                                            module_9EA2A63 = module_9EA2A6;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        callSite3 = AutoEat.e("\u00ee", (Object)module_9EA2A63, (Object)AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (Object)var0_1, (long)2688008442172139784L, (long)l), (long)2689612968648339166L, (long)l);
                                                        if (n2 == 0) break block50;
                                                        if (callSite3 != false) break block51;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw AutoEat.a(class_15110);
                                                    }
                                                    module_9EA2A62 = module_9EA2A6;
                                                    if (n2 == 0) break block52;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw AutoEat.a(class_15111);
                                                }
                                                if (((Boolean)module_9EA2A62.invoke135.getValue()).booleanValue()) break block53;
                                            }
                                            catch (class_151 class_15112) {
                                                throw AutoEat.a(class_15112);
                                            }
                                            module_9EA2A62 = module_9EA2A6;
                                        }
                                        catch (class_151 class_15113) {
                                            throw AutoEat.a(class_15113);
                                        }
                                    }
                                    module_9EA2A62.field114();
                                }
                                return;
                            }
                            try {
                                Globals.mc.field_1690.field_1904.method_23481((3 & 4) != 0);
                                AutoEat module_9EA2A65 = module_9EA2A6;
                                module_9EA2A65.field607 = 5 >> 2;
                                module_9EA2A65.invoke17 = var0_1;
                                class_3102 = Globals.mc;
                                if (n2 == 0) break block54;
                                callSite3 = AutoEat.e("\u00ee", (Object)AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)class_3102, (long)2688021269796798345L, (long)l), (long)2686651551439568696L, (long)l), (long)2684253655013937213L, (long)l);
                            }
                            catch (class_151 class_15114) {
                                throw AutoEat.a(class_15114);
                            }
                        }
                        try {
                            block55: {
                                try {
                                    try {
                                        if (callSite3 != false) break block55;
                                        class_3102 = Globals.mc;
                                        if (n2 == 0) break block54;
                                    }
                                    catch (class_151 class_15115) {
                                        throw AutoEat.a(class_15115);
                                    }
                                    if (((IMixinLocalPlayer)((Object)AutoEat.e("\u00c1", (Object)class_3102, (long)2688021269796798345L, (long)l))).getUsingItemHand() == var0_1) break block56;
                                }
                                catch (class_151 class_15116) {
                                    throw AutoEat.a(class_15116);
                                }
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (class_151 class_15117) {
                            throw AutoEat.a(class_15117);
                        }
                    }
                    callSite = callSite2 = AutoEat.e("\u00ee", (Object)class_3102.field_1761, (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (Object)var0_1, (long)2685422984216398904L, (long)l);
                    try {
                        try {
                            if (n2 == 0) break block57;
                            if (!(callSite instanceof class_1269.class_9860)) break block58;
                        }
                        catch (class_151 class_15118) {
                            throw AutoEat.a(class_15118);
                        }
                        callSite = callSite2;
                    }
                    catch (class_151 class_15119) {
                        throw AutoEat.a(class_15119);
                    }
                }
                class_1269.class_9860 class_98602 = (class_1269.class_9860)((Object)callSite);
                try {
                    if (class_98602.comp_2909() == class_1269.class_9861.field_52427) {
                        AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (Object)var0_1, (long)2698926702738084364L, (long)l);
                    }
                }
                catch (class_151 class_15120) {
                    throw AutoEat.a(class_15120);
                }
                Globals.mc.field_1773.field_4012.method_3215((class_1268)var0_1);
            }
            AutoEat.e("\u00ee", (Object)AutoEat.e("\u00c1", (Object)Globals.mc, (long)2688021269796798345L, (long)l), (Object)var0_1, (long)2698912598898107673L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-50)
    private void invoke70(EventUpdate object) {
        Object object2;
        block50: {
            int n;
            block46: {
                int n2;
                block47: {
                    class_1268 class_12682;
                    int n3;
                    Object object3;
                    block49: {
                        block48: {
                            int n4;
                            int n5;
                            long l;
                            block38: {
                                block39: {
                                    Object object4;
                                    block42: {
                                        block43: {
                                            Object object5;
                                            block44: {
                                                Object object6;
                                                block41: {
                                                    Object object7;
                                                    block40: {
                                                        block37: {
                                                            l = a ^ 0x1B53FA40ACBAL;
                                                            n2 = AutoEat.invoke21();
                                                            AutoEat module_9EA2A6 = object6;
                                                            object6 = object;
                                                            object = module_9EA2A6;
                                                            try {
                                                                block36: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (n2 != 0) return;
                                                                                if (AutoTotem.field318.field305()) break block36;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw AutoEat.a(class_1512);
                                                                            }
                                                                            if (AutoSurround.field245.invoke83()) break block36;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw AutoEat.a(class_1513);
                                                                        }
                                                                        if (Aura.field410.string87() == null) break block37;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw AutoEat.a(class_1514);
                                                                    }
                                                                }
                                                                Object object8 = object;
                                                                ((AutoEat)object8).field497 = -1;
                                                                ((AutoEat)object8).field214 = -1;
                                                                ((AutoEat)object).field114();
                                                                return;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw AutoEat.a(class_1515);
                                                            }
                                                        }
                                                        try {
                                                            if (Globals.mc.field_1761.method_2920() != class_1934.field_9215) {
                                                                return;
                                                            }
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw AutoEat.a(class_1516);
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        n5 = ((AutoEat)object).field607;
                                                                        if (n2 != 0) break block38;
                                                                        if (n5 == 0) break block39;
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw AutoEat.a(class_1517);
                                                                    }
                                                                    object7 = object;
                                                                    if (n2 != 0) break block40;
                                                                }
                                                                catch (class_151 class_1518) {
                                                                    throw AutoEat.a(class_1518);
                                                                }
                                                                if (((AutoEat)object7).invoke17 != null) break block41;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw AutoEat.a(class_1519);
                                                            }
                                                            object7 = object;
                                                        }
                                                        catch (class_151 class_15110) {
                                                            throw AutoEat.a(class_15110);
                                                        }
                                                    }
                                                    ((AutoEat)object7).field114();
                                                    return;
                                                }
                                                object6 = Globals.mc.field_1724.method_5998(((AutoEat)object).invoke17);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                object4 = object;
                                                                if (n2 != 0) break block42;
                                                                if (((AutoEat)object4).string92((class_1799)object6)) break block43;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw AutoEat.a(class_15111);
                                                            }
                                                            object5 = object;
                                                            if (n2 != 0) break block44;
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw AutoEat.a(class_15112);
                                                        }
                                                        if (((AutoEat)object5).field150((class_1799)object6)) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_15113) {
                                                        throw AutoEat.a(class_15113);
                                                    }
                                                }
                                                catch (class_151 class_15114) {
                                                    throw AutoEat.a(class_15114);
                                                }
                                                object5 = object;
                                            }
                                            ((AutoEat)object5).field114();
                                            return;
                                        }
                                        object4 = object;
                                    }
                                    ((AutoEat)object4).field327(InventoryUtils.hotbarToInvSlot(InventoryUtils.getSelectedHotbarSlot()), ((AutoEat)object).invoke17);
                                }
                                n5 = ((AutoEat)object).field586();
                            }
                            n = n4 = n5;
                            try {
                                try {
                                    try {
                                        if (n2 != 0) break block46;
                                        if (n == -1) break block47;
                                    }
                                    catch (class_151 class_15115) {
                                        throw AutoEat.a(class_15115);
                                    }
                                    object3 = object;
                                    int n6 = n4;
                                    n3 = n6;
                                    if (n6 >= 45) break block48;
                                }
                                catch (class_151 class_15116) {
                                    throw AutoEat.a(class_15116);
                                }
                                class_12682 = class_1268.field_5808;
                                break block49;
                            }
                            catch (class_151 class_15117) {
                                throw AutoEat.a(class_15117);
                            }
                        }
                        class_12682 = class_1268.field_5810;
                    }
                    ((AutoEat)object3).field327(n3, class_12682);
                    return;
                }
                try {
                    object2 = object;
                    if (n2 != 0) break block50;
                    n = ((AutoEat)object2).field607 ? 1 : 0;
                }
                catch (class_151 class_15118) {
                    throw AutoEat.a(class_15118);
                }
            }
            if (n == 0) return;
            object2 = object;
        }
        ((AutoEat)object2).field114();
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x3BF204CA344EL;
        return this.field521.getDisplayValue();
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(stage=Stage.POST)
    private void field232(EventImpl12 var1_2) {

    }
    private float field32(class_1799 object) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x40CFBD897ECBL;
                int n = AutoEat.string85();
                AutoEat module_9EA2A6 = object3;
                Object object3 = object;
                object = module_9EA2A6;
                object2 = object3 = object3.method_58694(class_9334.field_50075);
                try {
                    try {
                        if (n == 0) break block4;
                        if (object2 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoEat.a(class_1512);
                    }
                    return -1.0f;
                }
                catch (class_151 class_1513) {
                    throw AutoEat.a(class_1513);
                }
            }
            object2 = object3;
        }
        return (float)((class_4174)object2).comp_2491() * ((class_4174)object3).comp_2492();
    }

    public boolean invoke133() {
        long l = a ^ 0x7F04FEAE6F7EL;
        return this.field244(5 >> 3);
    }

    private void field114() {
        block32: {
            block38: {
                AutoEat module_9EA2A6;
                AutoEat module_9EA2A62;
                block33: {
                    block43: {
                        AutoEat module_9EA2A63;
                        AutoEat module_9EA2A64;
                        block39: {
                            block40: {
                                int n;
                                block41: {
                                    int n2;
                                    block42: {
                                        int n3;
                                        int n4;
                                        block36: {
                                            block37: {
                                                int n5;
                                                block34: {
                                                    block35: {
                                                        class_1799 class_17992;
                                                        long l = a ^ 0x68C8A75C7A5EL;
                                                        n4 = AutoEat.invoke21();
                                                        module_9EA2A62 = class_17992;
                                                        try {
                                                            if (n4 != 0) break block32;
                                                            if (Globals.mc.field_1724 != null) {
                                                            }
                                                            break block33;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw AutoEat.a(class_1512);
                                                        }
                                                        class_17992 = Globals.mc.field_1724.method_6030();
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        n5 = class_17992.method_7960();
                                                                        if (n4 != 0) break block34;
                                                                        if (n5 == 0) {
                                                                        }
                                                                        break block35;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw AutoEat.a(class_1513);
                                                                    }
                                                                    n5 = Globals.mc.field_1724.method_24518(class_17992.method_7909());
                                                                    if (n4 != 0) break block34;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw AutoEat.a(class_1514);
                                                                }
                                                                if (n5 == 0) break block35;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw AutoEat.a(class_1515);
                                                            }
                                                            n5 = 3 & 5;
                                                            break block34;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw AutoEat.a(class_1516);
                                                        }
                                                    }
                                                    n5 = 0;
                                                }
                                                int n6 = n5;
                                                try {
                                                    try {
                                                        n3 = n6;
                                                        if (n4 != 0) break block36;
                                                        if (n3 != 0) {
                                                        }
                                                        break block37;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw AutoEat.a(class_1517);
                                                    }
                                                    Globals.mc.field_1724.method_6075();
                                                }
                                                catch (class_151 class_1518) {
                                                    throw AutoEat.a(class_1518);
                                                }
                                            }
                                            try {
                                                module_9EA2A6 = module_9EA2A62;
                                                if (n4 != 0) break block38;
                                                n3 = ((Boolean)module_9EA2A6.field571.getValue()).booleanValue();
                                            }
                                            catch (class_151 class_1519) {
                                                throw AutoEat.a(class_1519);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n3 == 0) break block33;
                                                        module_9EA2A6 = module_9EA2A62;
                                                        if (n4 == 0) {
                                                        }
                                                        break block38;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw AutoEat.a(class_15110);
                                                    }
                                                    if (module_9EA2A6.field214 == -1) break block33;
                                                }
                                                catch (class_151 class_15111) {
                                                    throw AutoEat.a(class_15111);
                                                }
                                                module_9EA2A64 = module_9EA2A62;
                                                if (n4 == 0) {
                                                }
                                                break block39;
                                            }
                                            catch (class_151 class_15112) {
                                                throw AutoEat.a(class_15112);
                                            }
                                            if (module_9EA2A64.field497 != -1) {
                                            }
                                            break block40;
                                        }
                                        catch (class_151 class_15113) {
                                            throw AutoEat.a(class_15113);
                                        }
                                        n2 = module_9EA2A62.field497;
                                        try {
                                            n = Globals.mc.field_1724.method_45015();
                                            if (n4 != 0) break block41;
                                            if (n == 0) break block42;
                                        }
                                        catch (class_151 class_15114) {
                                            throw AutoEat.a(class_15114);
                                        }
                                        n2 -= 9;
                                        n2 += ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
                                    }
                                    n = n2;
                                }
                                InventoryUtils.swapSlots(n, module_9EA2A62.field214);
                                module_9EA2A63 = module_9EA2A62;
                                break block43;
                            }
                            module_9EA2A64 = module_9EA2A62;
                        }
                        module_9EA2A63 = module_9EA2A64;
                        InventoryUtils.setHotbarSlot(module_9EA2A64.field214);
                    }
                    module_9EA2A62.field497 = -1;
                    module_9EA2A63.field214 = -1;
                }
                module_9EA2A6 = module_9EA2A62;
            }
            module_9EA2A62.field607 = 5 >> 3;
            module_9EA2A6.invoke17 = null;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean field244(boolean bl) {
        boolean bl2;
        AutoEat module_9EA2A6;
        int n;
        block19: {
            boolean bl3;
            block20: {
                long l = a ^ 0xDDDF25BCA5AL;
                n = AutoEat.invoke21();
                bl3 = bl;
                module_9EA2A6 = this;
                try {
                    boolean bl4;
                    try {
                        try {
                            bl2 = module_9EA2A6.isToggled();
                            if (n != 0) break block19;
                            if (bl2) {
                            }
                            break block20;
                        }
                        catch (class_151 class_1512) {
                            throw AutoEat.a(class_1512);
                        }
                        bl4 = module_9EA2A6.field607;
                        if (n != 0) return bl4;
                    }
                    catch (class_151 class_1513) {
                        throw AutoEat.a(class_1513);
                    }
                    if (bl4) return true;
                }
                catch (class_151 class_1514) {
                    throw AutoEat.a(class_1514);
                }
            }
            bl2 = bl3;
        }
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (n != 0) return bl2;
                                if (bl2) return false;
                            }
                            catch (class_151 class_1515) {
                                throw AutoEat.a(class_1515);
                            }
                            bl2 = Globals.mc.field_1724.method_6115();
                            if (n != 0) return bl2;
                        }
                        catch (class_151 class_1516) {
                            throw AutoEat.a(class_1516);
                        }
                        if (!bl2) return false;
                    }
                    catch (class_151 class_1517) {
                        throw AutoEat.a(class_1517);
                    }
                    bl2 = module_9EA2A6.field336(Globals.mc.field_1724.method_6030());
                    if (n != 0) return bl2;
                }
                catch (class_151 class_1518) {
                    throw AutoEat.a(class_1518);
                }
                if (!bl2) return false;
                return true;
            }
            catch (class_151 class_1519) {
                throw AutoEat.a(class_1519);
            }
        }
        catch (class_151 class_15110) {
            throw AutoEat.a(class_15110);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x33E2EF23D75DL;
        AutoEat module_9EA2A6 = this;
        this.field607 = 3 ^ 3;
        module_9EA2A6.invoke17 = null;
        module_9EA2A6.field497 = -1;
        module_9EA2A6.field214 = -1;
    }

    public AutoEat() {
        super(RusherhackImpl31.p("AutoEat"), "Automatically eat when you are hungry", ModuleCategory.PLAYER);
        block10: {
            boolean bl;
            block12: {
                block11: {
                    int n;
                    block9: {
                        Setting[] settingArray;
                        AutoEat module_9EA2A6;
                        long l;
                        block8: {
                            l = a ^ 0x3D7FAB4E525CL;
                            int n2 = AutoEat.string85();
                            long unused0 = 0x54AB8F663FA6D4D0L ^ l;
                            long unused1 = 0x65CD44E79188CAA6L ^ l;
                            AutoEat module_9EA2A62 = this;
                            long unused2 = 0x2F24AAB4D5D6C755L ^ l;
                            this.field521 = new EnumSetting<Rusherhack$213>(RusherhackImpl31.p("<enc:787031a>"), Rusherhack$213.HUNGER);
                            AutoEat module_9EA2A63 = this;
                            long unused3 = 0x4711FC2D960087E0L ^ l;
                            module_9EA2A62.field594 = new NumberSetting<Integer>("Lrj`au", (int)14, 3 ^ 3, (int)19).clampMax().setVisibility(() -> {
                                long l = a ^ 0x84905DB5AEBL;
                                try {
                                    if (this.field521.getValue() != Rusherhack$213.HEALTH) {
                                        return 5 >> 2;
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw AutoEat.a(class_1512);
                                }
                                return false;
                            });
                            n = n2;
                            try {
                                try {
                                    AutoEat module_9EA2A64 = this;
                                    long unused4 = 0x25CC4F685D6EEAD8L ^ l;
                                    this.string82 = new NumberSetting<Integer>(RusherhackImpl31.p("<enc:1f0bf0d0>"), (int)14, 3 & 4, (int)36).setVisibility(() -> {
                                        long l = a ^ 0x5AAF7CFADAAAL;
                                        try {
                                            if (this.field521.getValue() != Rusherhack$213.HUNGER) {
                                                return (2 ^ 3) != 0;
                                            }
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoEat.a(class_1512);
                                        }
                                        return false;
                                    });
                                    AutoEat module_9EA2A65 = this;
                                    AutoEat module_9EA2A66 = this;
                                    long unused5 = 0x794F31198E3520E4L ^ l;
                                    long unused6 = 0x248617BBA2B53C77L ^ l;
                                    module_9EA2A66.field635 = new BooleanSetting("RjsmkBrhk", RusherhackImpl31.p("<enc:1c0d92e5>"), 3 >> 2);
                                    AutoEat module_9EA2A67 = this;
                                    long unused7 = 0xFFFC424FB94D238L ^ l;
                                    long unused8 = 0x7643C8DBC90CD128L ^ l;
                                    module_9EA2A65.field571 = new BooleanSetting("Vbprvi", RusherhackImpl31.p("<enc:4c499190>"), (4 ^ 5) != 0);
                                    AutoEat module_9EA2A68 = this;
                                    long unused9 = 0x210B8C4897BA4EEDL ^ l;
                                    module_9EA2A67.field519 = new BooleanSetting("Njqaiphv~", 5 >> 3);
                                    AutoEat module_9EA2A69 = this;
                                    long unused10 = 0x556DB0A4F4039310L ^ l;
                                    long unused11 = 0x16912514C8FDE6BDL ^ l;
                                    module_9EA2A65.invoke135 = new BooleanSetting(RusherhackImpl31.p("<enc:73e9d4d0>"), "Plbj'ghjtqjmic'bhkc('eksf}t$amimtl'afpnj`$brbj'ma$~kr$ik'hhj`au$iab`'ph", (3 & 4) != 0);
                                    AutoEat module_9EA2A610 = this;
                                    long unused12 = 0x4C8E1BC20263C69EL ^ l;
                                    module_9EA2A65.field611 = new BooleanSetting(RusherhackImpl31.p("<enc:3324270d>"), 3 >> 2);
                                    AutoEat module_9EA2A611 = this;
                                    long unused13 = 0x268D45CA7E8CA64EL ^ l;
                                    long unused14 = 0x8EE8A4243C8A2EEL ^ l;
                                    module_9EA2A65.invoke40 = new BooleanSetting("ChhcaiEwtkat", RusherhackImpl31.p("<enc:434e0136>"), 3 >> 2);
                                    AutoEat module_9EA2A612 = this;
                                    long unused15 = 0x50550B576498D92EL ^ l;
                                    long unused16 = 0x25152A8F5E418BD2L ^ l;
                                    module_9EA2A65.string159 = new BooleanSetting("Equjnj`", RusherhackImpl31.p("<enc:438bcdde>"), (2 & 5) != 0);
                                    AutoEat module_9EA2A613 = this;
                                    long unused17 = 0x71BF28FCBB0C9CDL ^ l;
                                    module_9EA2A65.field175 = new BooleanSetting("Gokuqt", 3 >> 2).setVisibility(() -> {
                                        long l = a ^ 0x7F87DB3CB6E9L;
                                        try {
                                            if (this.field521.getValue() != Rusherhack$213.HEALTH) {
                                                return (4 ^ 5) != 0;
                                            }
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoEat.a(class_1512);
                                        }
                                        return false;
                                    });
                                    AutoEat module_9EA2A614 = this;
                                    long unused18 = 0x776760E451378036L ^ l;
                                    this.field619 = new BooleanSetting(RusherhackImpl31.p("<enc:7ef9ce2b>"), (3 & 4) != 0).setVisibility(() -> {
                                        long l = a ^ 0x370D64C8A630L;
                                        try {
                                            if (this.field521.getValue() != Rusherhack$213.HEALTH) {
                                                return (2 ^ 3) != 0;
                                            }
                                        }
                                        catch (class_151 class_1512) {
                                            throw AutoEat.a(class_1512);
                                        }
                                        return false;
                                    });
                                    AutoEat module_9EA2A615 = this;
                                    long unused19 = 0x1612BEA1580811D1L ^ l;
                                    module_9EA2A615.string77 = new BooleanSetting("WerwbFfvnphjb", (3 & 5) != 0);
                                    this.field214 = -1;
                                    this.field497 = -1;
                                    field70 = this;
                                    long unused20 = 0x2FC51C4CF85D180CL ^ l;
                                    AutoEat module_9EA2A616 = this;
                                    ((FieldRegistryImpl)((Object)AutoEat.e("\u00ee", (Object)field479.field381, (long)5066550393502771347L, (long)l))).registerField(module_9EA2A616, RusherhackImpl31.p("<enc:6cf782b6>"), (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
                                        long l = a ^ 0xC45818D92L;
                                        return this.field244(5 >> 2);
                                    })))));
                                    Setting[] settingArray2 = new Setting[4 ^ 5];
                                    settingArray2[3 & 4] = this.string159;
                                    AutoEat.e("\u00ee", (Object)this.invoke40, (Object)settingArray2, (long)5075022377643656880L, (long)l);
                                    module_9EA2A6 = this;
                                    Setting[] settingArray3 = new Setting[11];
                                    settingArray3[3 & 4] = this.field521;
                                    settingArray3[3 >> 1] = this.field594;
                                    settingArray3[2] = this.string82;
                                    settingArray3[3] = this.field635;
                                    settingArray3[4] = this.field571;
                                    settingArray3[5] = this.field519;
                                    settingArray3[6] = this.invoke135;
                                    settingArray3[7] = this.field611;
                                    settingArray3[8] = this.invoke40;
                                    settingArray3[9] = this.field175;
                                    settingArray = settingArray3;
                                    settingArray3[10] = this.field619;
                                    if (n == 0) break block8;
                                    AutoEat.e("\u00ee", (Object)module_9EA2A6, (Object)settingArray, (long)5072595208288698870L, (long)l);
                                    if (!field479.field173) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoEat.a(class_1512);
                                }
                                module_9EA2A6 = this;
                                Setting[] settingArray4 = new Setting[4 ^ 5];
                                settingArray = settingArray4;
                                settingArray4[3 ^ 3] = this.string77;
                            }
                            catch (class_151 class_1513) {
                                throw AutoEat.a(class_1513);
                            }
                        }
                        AutoEat.e("\u00ee", (Object)module_9EA2A6, (Object)settingArray, (long)5072595208288698870L, (long)l);
                    }
                    try {
                        try {
                            if (n != 0) break block10;
                            if (!Setting.string87()) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw AutoEat.a(class_1514);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw AutoEat.a(class_1515);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x1C4E1100D27CL;
        this.field114();
    }

    public static void string117(int n) {
        Q = n;
    }

    public static int invoke21() {
        return Q;
    }

    public static int string85() {
        int n = AutoEat.invoke21();
        try {
            if (n == 0) {
                return 107;
            }
        }
        catch (class_151 class_1512) {
            throw AutoEat.a(class_1512);
        }
        return 0;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x690;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoEat", exception);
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
            AutoEat.c[n2] = AutoEat.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoEat.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoEat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7B65;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoEat", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoEat.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoEat.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoEat" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 28;
            case 1 -> 42;
            case 2 -> 62;
            case 3 -> 55;
            case 4 -> 51;
            case 5 -> 11;
            case 6 -> 13;
            case 7 -> 25;
            case 8 -> 2;
            case 9 -> 58;
            case 10 -> 18;
            case 11 -> 17;
            case 12 -> 1;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 54;
            case 16 -> 7;
            case 17 -> 0;
            case 18 -> 24;
            case 19 -> 9;
            case 20 -> 3;
            case 21 -> 8;
            case 22 -> 19;
            case 23 -> 23;
            case 24 -> 33;
            case 25 -> 32;
            case 26 -> 41;
            case 27 -> 36;
            case 28 -> 16;
            case 29 -> 6;
            case 30 -> 30;
            case 31 -> 14;
            case 32 -> 48;
            case 33 -> 22;
            case 34 -> 57;
            case 35 -> 52;
            case 36 -> 31;
            case 37 -> 56;
            case 38 -> 50;
            case 39 -> 27;
            case 40 -> 10;
            case 41 -> 26;
            case 42 -> 63;
            case 43 -> 49;
            case 44 -> 46;
            case 45 -> 12;
            case 46 -> 39;
            case 47 -> 37;
            case 48 -> 15;
            case 49 -> 60;
            case 50 -> 21;
            case 51 -> 20;
            case 52 -> 29;
            case 53 -> 53;
            case 54 -> 47;
            case 55 -> 4;
            case 56 -> 5;
            case 57 -> 45;
            case 58 -> 61;
            case 59 -> 44;
            case 60 -> 40;
            case 61 -> 34;
            case 62 -> 59;
            default -> 43;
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
        AutoEat.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0018j\u0004wf\u001d\u0004p\u0006+|\t\u0014sM:x\u0001\u0012v\u0017w}\u0005\u0007tM\u0241";
        objectArray[1] = "\u00130%\u0014'\u0010\u001302H+\u001f\t{2V+\n\u000e\n`\u000f{";
        objectArray[2] = "~_m\tP[bEoUJOrF$DNGtC~\tKCaA$\u027f";
        objectArray[3] = "SC/q4MOY--.Y_Zf<)JY\u001f;:2LU_/q\u0015]HE!1!";
        objectArray[4] = "\u001e\u000f-:H9\u0015\u0000<u)7\u001e\u000b8/";
        objectArray[5] = "{~Q\u0000asgdS\\{gwg\u0018M|tq\"EKgr}bQ\u0000VhaaeKgr}bQ";
        objectArray[6] = "\u001e\u0005D\u0011\tN\u0002\u001fFM\u0013Z\u0012\u001c\r\\\u0017R\u0014\u0019W\u0011\u0012V\u0001\u001b\rZ\r^\u001f\u0003P\u0011\u001cZ\u001c\u0012\r\u015c";
        objectArray[7] = "sR;I\u0018usR,\u0015\u0014zi\u0019,\u000b\u0014onh~PL%";
        objectArray[8] = Void.TYPE;
        AutoEat.k[8] = "java/lang/Void";
        objectArray[9] = "[R~1[\u0003[RimW\fA\u0019isW\u0019Fh;(\u0006X";
        objectArray[10] = Integer.TYPE;
        AutoEat.k[10] = "java/lang/Integer";
        objectArray[11] = "{tR\u00195mgnPE/ywm\u001bT(jq(FR3l}hR\u0019\u0005w{jPV)KqrA^)\u007f";
        objectArray[12] = Boolean.TYPE;
        AutoEat.k[12] = "java/lang/Boolean";
        objectArray[13] = "\u0015)y}|0\u0015)n!p?\u000fbn?p*\b\u0013:g'";
        objectArray[14] = Float.TYPE;
        AutoEat.k[14] = "java/lang/Float";
        objectArray[15] = "\u0012}}9 ^\u0012}je,Q\b6j{,D\u000fG:&}";
        objectArray[16] = "X=or4AX=x.8NBvx08[E\u0007*oi\u0011";
        objectArray[17] = "\u001d/SHC5\u0016 B\u0007/6\u0018\"@H\u0003";
        objectArray[18] = "O27\bMCO2 TALUy JAYR\br\u001e\u0010\u0018";
        objectArray[19] = "~>\u0006\u0015 y~>\u0011I,vdu\u0011W,cc\u0004C\ft\"";
        objectArray[20] = "\"i]`~\u0016>s_<d\u0002.p\u0014-`\n(uN`m\u0013$5}\"c\u0001,wI";
        objectArray[21] = "\u0006+\u00167\u0004!\r$\u0007xy9\u001e#\u000e1";
        objectArray[22] = "\u007f3NQ\u0012\u000bt<_\u001ez\u000bz3L";
        objectArray[23] = "*\f\u000e~h9*\f\u0019\"d60G\u0019<d#76Kg5c";
        objectArray[24] = "V>p\u0005\u00152V>gY\u0019=LugG\u0019(K\u00045\u001cJh";
        objectArray[25] = "`\rz \u0016h|\u0017x|\f|l\u00143m\btj\u0011i \u0005mfQhz\rq|QT`\u0012xa\u000br|\u001dH{\u0016q}";
        objectArray[26] = "\u0000B};\u0011k\u001cX\u007fg\u000b\u007f\f[4v\u000fw\n^n;\u0002n\u0006\u001eoa\nr\u001c\u001eYz\rj\u000eYtp\u0011K\u001bYvf";
        objectArray[27] = "2 C\u0013a&2 TOm)(kTQm</\u001a\u0006\u000f:w";
        objectArray[28] = ">%\u001b=\u0012\u0017\"?\u0019a\b\u00032<Rp\f\u000b49\b=\u0001\u00128y\u001dp\u0003\u0007\"$\u0013a\u0013L49\bz\u0014\u001b\u007f\u001e1z\u0018\u000b?\u001b\u0013p\u0001\u000e\u0001;\u001dj\u0005\u0010";
        objectArray[29] = "\u001eT9\u00130#\u001eT.O<,\u0004\u001f.Q<9\u0003nz\bj";
        objectArray[30] = "(`\u001dfXG(`\n:TH2+\n$T]5Z^}\f";
        objectArray[31] = "2lEr\u0007Q2lR.\u000b^('R0\u000bK/V\u0007o\\";
        objectArray[32] = "p\u000bn9\n\u0013p\u000bye\u0006\u001cj@y{\u0006\tm1+!RM";
        objectArray[33] = ",r\u00117P ,r\u0006k\\/69\u0006u\\:1HT+\u000bp";
        objectArray[34] = "\r()\u0013ae\r(>Omj\u0017c>Qm\u007f\u0010\u0012l\u000f:5G.1\\\u007f\u007f<te\u000b<";
        objectArray[35] = "-q\u000fY\bN-q\u0018\u0005\u0004A7:\u0018\u001b\u0004T0KJES\u001egw\u0017\u0016\u0016T\u001c-CAT";
        objectArray[36] = "50umt\u000350b1x\f/{b/x\u0019(\n2r,";
        objectArray[37] = "\u000bi\u0015\u0005R\u001d\u000bi\u0002Y^\u0012\u0011\"\u0002G^\u0007\u0016SR\u001b\u000b";
        objectArray[38] = "X\t\f\u000fN\u0018F\u0001\u0016@\u0003\u0002\\\u000b\u000f\u001c\u0012\b\\\u001cT\u000f\u0014\u0002_\u0001\u0019@!\u0019]\u0005\u0013\r)\u0003F\r\u001d\u000b\u0012";
        objectArray[39] = "YNJA*zRA[\u000eMxGJ[Ev";
        objectArray[40] = "\u0015&M$CN\u000b.Wk\u000eT\u0011$N7\u001f^\u00113\u0015$\u0019T\u0012.Xk,O\u0010*R&?^\u0019\"I \u0003X\u001a";
        objectArray[41] = "+\u0013.tbn5\u001b4;*n/\u0011,|#uo\"*p(r\"\u0013,p";
        objectArray[42] = "S\\9<;\u0018MT#sV\u0002TM./t\u0019VO";
        objectArray[43] = "2[\n7~t.A\bkd`>BCz`h8G\u00197el-EC\u022b";
        objectArray[44] = "/Q\u0016?C#3K\u0014cY7#H_r]?%M\u0005?X;0O_\u01e1";
        objectArray[45] = "%Y\u0014\u0007nT%Y\u0003[b[?\u0012\u0003EbN8cQ\u001b:\n";
        objectArray[46] = "v\\hGU\u0012v\\\u007f\u001bY\u001dl\u0017\u007f\u0005Y\bkf-P\u000bO";
        objectArray[47] = "R\u000f1Vt\u0003N\u00153\nn\u0017^\u0016x\u001bj\u001fX\u0013\"Vo\u001bM\u0011x\u01d5";
        objectArray[48] = "\u001aimfA>\u0004aw)\t>\u001ekon\u0000%^JrA\u001a%\u0013|rh\u0001";
        objectArray[49] = "\u000bpydRs\u000bpn8^|\u0011;n&^i\u0016J4y\f+";
        objectArray[50] = "\u0002\u0016@\r\"\u0002\u0002\u0016WQ.\r\u0018]WO.\u0018\u001f,\r\u0010|_";
        objectArray[51] = "@3re\bj@3e9\u0004eZxe'\u0004p]\t2zR7";
        objectArray[52] = "t:QA\u00018h S\u001d\u001b,x#\u0018\f\u001f$~&BA\u0012=rfP\n\u00129n:SA\u001e\"\u007f=Z\n]\u0019t/Q\u0003\u0016,y$S\"\u001c)n$S";
        objectArray[53] = ",x\tr\u000e\u00190b\u000b.\u0014\r a@?\u0013\u001e&$\u000b*\u0019\u00027$\u001a%\f\tmO\u00189\u0012\u0018\u0000k\u0000?\u0019\u0000/k\f0\u0019";
        objectArray[54] = "A[wj'khbkp%7rv{sn&ue}63 ncqv'kIrll)+},";
        objectArray[55] = "7\u000b\u0012yP4+\u0011\u0010%J ;\u0012[4N(=\u0017\u0001yK,(\u0015[\u03df";
        objectArray[56] = "Z)(uOyF3*)UmV0a8R~Pu<>Ix\\5(usyX9*)niA/&5Z";
        objectArray[57] = "\u001aRX:cd\u0004ZBu+d\u001ePZ2\"\u007f^qA4!t\u0011]}.=a\u001cZK)";
        objectArray[58] = "\u0010:z\u001c+F\f x@1R\u001c#3Q5Z\u001a&i\u001c8C\u0016f{W8G\n:x\u001c4\\\u001b=qWw~\u0010,h^<";
        objectArray[59] = "eo-fN\u007fLV1|L#VB!\u007f\u00072QQ':Z4JW+zN\u007fmF6`@?Y\u0018";
        objectArray[60] = "?[H\u000e?\u0005#AJR%\u00113B\u0001C!\u00195G[\u000e\u0412";
        objectArray[61] = "T\";%PqH89yJeX;rhNm^>(%KiK<r\u01a3";
        objectArray[62] = "Kmp49GWwrh#SGt9y'[Aqc4*BM1q\u007f*FQmr4&]@j{\u007fe\u007fK{bv.qEkr}$@]";
        objectArray[63] = "\u007fntPjqctv\fpesw=\u001dtmurgPyty2`\u0007kpuq=7^mupw,}cyog\fa Q\u007fp\u001bkw\u007fn";
        objectArray[64] = ">\u0005x0\f\u0003\"\u001fzl\u0016\u00172\u001c1}\u0012\u001f4\u0019k0\u001f\u00068Ym{\u0010\u00124\u00051Z\f\u0017&:pz\u001b";
        objectArray[65] = "\u0019T\t\u0018\u0005T\u0007\\\u0013WgH\u0000A";
        objectArray[66] = "F\u0019K[b~X\u0011Q\u0014\u0005\u007fI\n\\N#y";
        objectArray[67] = "o\rn.?dd\u0002\u007fa\\iq\u0004";
        objectArray[68] = "e9\u001bLL8e9\f\u0010@7\u007fr\f\u000e@\"x\u0003^P\u0018`";
        objectArray[69] = "\u001c\tX@o-\u001c\tO\u001cc\"\u0006BO\u0002c7\u00013\u001aV:t";
        objectArray[70] = "Ki-\u0014JNUa7['TMd>\u0016\u0010RNf";
        objectArray[71] = "_b\u001d2=\u000b_b\nn1\u0004E)\np1\u0011BXX.iQ";
        objectArray[72] = "74\u0000:x?74\u0017ft0-\u007f\u0017xt%*\u000eE&,b";
        objectArray[73] = "\n-\t%@L\n-\u001eyLC\u0010f\u001egLV\u0017\u0017L;\u001c\u0017P";
        objectArray[74] = "T?*\u001e'\u0014T?=B+\u001bNt=\\+\u000eI\u0005o\u0000{N\b";
        objectArray[75] = "|h<\u0006~I=n'\u000f\u0011<@<x\u0005n\u0012!m&\u0007ux";
        objectArray[76] = "%t8a\u0017\u0017sc!\u0001\u05aey#b4:W\u0019v=89";
        objectArray[77] = "f=\u000enwy)2\bq\r-6a\u0011~Z|j5O\u0012bs8o\u000emg1(b";
        objectArray[78] = "\u0015\u0003X\u001eD\\FA_G(Z\u0017\rE@DhAO\u001f\u001e\u0011?E\u0015\u0015\u0019YB\u0006\u0016GX(\u000f\n\u0014\u001dZKU\u001f\tX'";
        objectArray[79] = "^*N\u000e<\u001f\u000e>]\u0012G\nA1\\+#\u0016B#$O#A\u0000)Y\f \u0013AX\u001b\u0014wOO%X\u0017%\u000e>eX\u001e&\u000fOcJ\u0010|q";
        objectArray[80] = "\u000e`u\u0016.sQv2\u0014CuXg\u0016\u0005)GYw1\u0019%sO\u000btE(fO6-\u0004 d]\u000bp\u0004-}Jzv\u0016#'4";
        objectArray[81] = "H\u001b\u001b\u0002'jJ\u0019\u0007\u0000]:J\u0015\u0005\r\nh\u0013A[a>+YI\u001c\b#(\u0016\n";
        objectArray[82] = "Kxx7#9\u0006:#w\u001c\u03ab6v8,$!U,-1a\\";
        objectArray[83] = "iD\u0005\u00003qa\u0002\r\u0001:\u0017(~X\u000e++?GL\u0019o{P\u0013P\u0013oxi\u0007GW?\u0017";
        objectArray[84] = "\u0019P\u0001i\u0003 OG\u0018\t\u055cN\u001fF\r2C.J\u0019\u00011";
        objectArray[85] = "SsWIN\n\u0005dN)\u03c1dS8UJAZ\u0007bDI\u001e";
        objectArray[86] = "'U/C\u0007\bhZ)\\}W{\u00184X\u0011e(\\k\u000e}\u000f)\u0004+U\u001c^w\u00060?";
        objectArray[87] = "oMD,\u0015\u0012?YW0n\u0007bCn5\u0012\u0016fEu6\t\u0000\u000f\u0000JbP\rrCI0\u0011|2C@3\u0010\r4QNin";
        objectArray[88] = "F\u0005\u0006jLc\u0010\u0012\u001f\n\u0547\rFN\u0004iC3\u0012\u0014\u0015j\u001c";
        objectArray[89] = "S$y\u0004[\u001e\\(/\u0012e\u0019_.!\u0015\f\u0015f !\u0005\bs\b9 @\u0018\u0010R,=\u0005e";
        objectArray[90] = "!\r*\u0011:\u001fw\u001a3q\u0545q(\f3Iv\u0012r\u0019.\f";
        objectArray[91] = "\\qmmb[Nu|e]_Uh{~'Y2<\u007fo9USk:r?4\u0003q{s<UT4fu]\u000bV==f HUo|\u0017";
        objectArray[92] = "$!\u0000,:T%<FvSZ%4\u0007@i\u0000z`\u007fp2X-*\u0007t#\u000b~Q";
        objectArray[93] = "\u0017aJp\u001fUXnLoe\nK,Qk\t8\u0018h\b=e\r\u001f3_3\u0005_@!K\fX\u0013H1O}^\u0001Fk1";
        objectArray[94] = "\fO{\u0017O\fC@}\b5SP\u0002`\fYa\u0003G8W5T\u0004\u001dnTU\u0006[\u000fzk\bJS\u001f~\u001a\u000eX]E\u0000";
        objectArray[95] = "\u0018\n\u0000\\DU\u001d\u0005\\\u0015)T\u000e\u001f`_WN\\\u000f\u000b\u0015\u0011U\\c]\u0019GN\u001d\u0012[\u000bI\u0014c";
        objectArray[96] = ",l8d;\\ne>j;>pd:\u001adZ%;-g'Ywz\\%?\u000e+t!f<\\j\u0005c~k\u0000dx }9A\u0015";
        objectArray[97] = "4 \u001c\u00176\u00041/@^[\u0011\"5|\u0014%\u001fp%\u0017^c\u0004pI";
        objectArray[98] = "2\u00101ChVjTkJ{+Sk\u001ayWq\u000b\u0016lJqYvN(\u0010xJ";
        objectArray[99] = "e)`A=Zlx`^n!9.eB1M\u000b~$\u001dm!l3|\u001a+B6&a_V";
        objectArray[100] = "*3LV\u0010`{mNMzdzpLN\u0016V*3\u001c\u0013D\u0001fm@I\u00170~q\u0016\u0013z1gi\u0014T\u0019krtQ)";
        objectArray[101] = "LEgzs\u0018\u0003Jae\tG\u0010\b|aeuCL'<\t\u0013\u0001\fxghDD\u0011~\u0006";
        objectArray[102] = "\u0000X\u0002\t\u0019y\u000fTT\u001f'j\u0002QC\u0018`zk\u0005N\u0010\u001fi\b_[\rZ\u0014\u0000X\u0002\t\u0019y\u000fTT\u001f'";
        objectArray[103] = "k}~w%]=jg\u0017\u056b3mkr,eS84~/";
        objectArray[104] = "c$\u00173Qw1{\u0005'ny`p\u001019*1%D]\f.bsK=^qpg";
        objectArray[105] = "aUC_\u0011leD\u0010\fjzgYN\\=)<\b\u0010\u000fjsg]EK\u0012wv\u000e\u0016";
        objectArray[106] = "\u0002b*98?\u0002k&1W>\bt(l\u0000`R's\u0000;3\u0011s<eh0\u0000$";
        objectArray[107] = "uX\u001a\u001f1Yn\u0018Z\u001f\n\u02a7\u0005R\u0011D2\\f\b\u0004Yw!";
        objectArray[108] = "YvK\u0014u@\r,Z\u0017*~\u001b!I)*\u0005\u0001&T\u0013*\u0002\u0011L\fL4F\u001as\u0005\u000bv\u0002\fL\fM5\u001d^rX\u0017$\u001e\u0001L";
        objectArray[109] = "ZK\u0018X4~\u001eK\u0000Z~\u0015\u03abvP\u001e~nX\u001d\u0014\u001efl\u0012";
        objectArray[110] = "g:,\u0006M+1-5f\u048aEa, ]\r%4s,^";
        objectArray[111] = "|B\"~\u0015:3M$aoe \u000f9e\u0003WsKd3o9&\u0019$yWd&\teao0=\u0016a\u007f\fj(\u000b$\u0002";
        objectArray[112] = "]h\u001dG\u0019fMl\u0002\u0015fvFn\u001d\u0017\u001cp!1\u001b\u001fYqJ{]\u0004Y\u001d\u001bu\u0004A\nvQ3\u001fAf\"E;[\u000f\u001baFi\u001a~";
        objectArray[113] = "?|\f\u0001\u001d\u00059*\u001fBL<*L\r\u001d]\u0000iu\u0019\n\u0019P\u0006!\u0005\u0000\u0019S?5\u0012DI<";
        objectArray[114] = "\u001b\u0012vQ\u000f~D[x\u0003pn\u0015WL\u0014\u0011g\u0017jm\u0002\u0015A\u0011M}o\u00128\u001bE.\u000f@g\tQ\u0011";
        objectArray[115] = "Kevf#[Nbe'QK\u001dgVx*\\\u0014rkG8@\rv\u001at4\\Lt#`#\u0018\u001c\u001b";
        objectArray[116] = ">dq\u0015\u0017chshu\u04a2\r8q=KWp{ro\n";
        objectArray[117] = "0c~22e0jr:]d:u|g\n:b&\"\u000b1i#rhnbj2%";
        objectArray[118] = "(H\u001dZ@\u007f0C\u0002A0{8B\u0003Ug(a\u0017X\u00040d8C\u0007T\u0001|$\u0015]";
        objectArray[119] = "EzZ(\u0004S\u0019uJ?Cj\u001a&Q2;P\u0002*\u001e\"P\u001aD1\u001eN";
        objectArray[120] = "0Q\f!ij`E\u001f=\u0012j1E\n\u001eni5c\u0001#xm*#\n<jn FY?{9P\u001c\u0002o,u-_\u0001=m\u0004";
        objectArray[121] = "\u0001w;\u001c[\u0018W`\"|\u0579v\u0007bwB\u001b\u000bDa%\u0003j";
        objectArray[122] = "!4e@\u0004F`z0\u00144\u03fe\\;f\u0014JBf!!\u0012_%";
        objectArray[123] = "S\u007f/398\u0011v)=9Z\u000f\u007f;Mf>Z(:0%=\biKr=jTg61>8\u0015\u0016t)id\u001bk7*;%j";
        objectArray[124] = "N|BFO*\u0001sDY5u\u00121Y]YG@v\u0005\u00065.\u0003-W\u0000LvO1B:";
        objectArray[125] = "Z$%\"\u0001\r\u0001dh9I}\u0019uz!\u000b\u0001\u000ebN-\f\u0001\u0002~z;pD^so;M\u001d\u001f{m)p@\u001fvt>\u0001F\rx.@";
        objectArray[126] = "-\u0000fu[\u000fq\u000fvb\u001c6tXfU\tFh1-c\u0001\u000eiRwv\u001cK\u0014";
        objectArray[127] = "}\u0004\u0015?Ts}\r\u00197;rw\u0012\u0017jl,*AH\u0006W\u007fn\u0015\u0003c\u0004|\u007fB";
        objectArray[128] = "j7?4\u0019\u007f%89+c 6z$/\u000f\u0012e>zwct'~ )\u0002#bc&H";
        objectArray[129] = "\u000e\u000b\u00173bcX\u001c\u000eS\u04e9\r\f\u0004\u0007,!r\t\u0003\u0014m";
        objectArray[130] = "\u0006UI(YOTZ\\`G!ZTZq^Mh\u0004\u001b.\b!\u0006RLlB\u0019[R\\-Z!";
        objectArray[131] = "A3\u0012 .r\t6\u0011t@\n%\b2\b\u001aJA3\u0012 .r\t6\u0011t";
        objectArray[132] = "\fN%\u0010\nwDK&Dd\u000fxz\u000e)$O\fN%\u0010\nwDK&D";
        objectArray[133] = "\u000b*]@$s]=D \u0110\u001d\u000b*]@$s]=D";
        objectArray[134] = "\f\u0011\u0011\u0000 eZ\u0006\b`\u0472\u000b\n\u0004]^`vI\u0007\u000f\u001f\u00116I\u000e\f\u001e`0[\u0000V`";
        objectArray[135] = "?/\u0010kY=i8\t\u000b\u0196S9:\\5\u0019.z9\u000et";
        objectArray[136] = "\u0011xyt+g\u0007q{rE0\u000f~'w\u0012oT*~\u001b:5T|-\",<Vz";
        objectArray[137] = "((p9 }x<c%[|%&A*?~#&w+\u001bt40s=\u0000w/&\u001ax?#v+g;<q7Z";
        objectArray[138] = "'$\u001ds\u001372'H$sh/.@r$?pr\u001c\u001e\u0014t \"\\\u007f\u0002cr&";
        objectArray[139] = "}T\u007f6\u0005!&Q,m:5u\u0013slV\u0007\"^)3:/sU|e\u00039zWz\u000b";
        objectArray[140] = "a6\"LRgj?;X*6r!,ZQ[1\"$\u0001F0{d?\u0001*k{9}CI1n$8>";
        objectArray[141] = "z?cg\u0003<+aa|i8*|c\u007f\u0005\nx1= im7e;e\n7\"x~\u0018";
        objectArray[142] = "r3\u001b\u001d\f\u00031zKK\ts*pv\u0011Z\u001c/fFv\u0005\u0003.3W\u0015_\u00163v*";
        objectArray[143] = "KfNM\u0006/Ve\u0001\u000e{#Ee\\\u001b\u0017\u0011\u0013#\u0005A{$\u0011zRC\u001bvNhF|F:FxB\r@(H\"<";
        objectArray[144] = "J8rw3w\u001c/k\u0017\u055c\u0019L.~,sy\u0019qr/";
        objectArray[145] = "m#\u001boEhd7\u001dh85x%\u00183T\u0007/bDd\u0001P%)\u001dlE3\u007f<\u0000)8mi7\u0019*Ik{9CT";
        objectArray[146] = "Tqc@\u007fU\u0002fz \u04e8;Rgo\u001b?[\u00078c\u0018";
        objectArray[147] = "=\u0003Ik&/=\nEcI.7\u0015K>\u001epo@\u0014R%#.\u0012_7v ?E";
        objectArray[148] = "fFrX`+d\u0012e\u0002|R4LoAKig\u001b;9%c8Ro_'b/Tt9";
        objectArray[149] = "I#`AdF\u001f4y!\u008c(Mm|^?I\u001c3~EU\u0019\f*x@4NI7~!";
        objectArray[150] = "0-NZpdf:W:(\n0m\u0003\u0005pib P\u0001A38m\r\u000b\"au>\t:";
        objectArray[151] = "tQ#\u001b#o-DtIQ;x@\u0001\u00147)N]6\u0014Q;%S'\u0002.>gC*yn0%\u00025\u0004-3wCD";
        objectArray[152] = "!E\u00031[?wR\u001aQ\u01d5Q'S\u000fj\u001b1r\f\u0003i";
        objectArray[153] = "Snzb\u001d\u0011\u0017lp)'\u0004@6|\u007f`\u0014)me\"\u0019\u000bT.fpXzSnzb\u001d\u0011\u0017lp)'";
        objectArray[154] = "&\u0007\u0014(G:wY\u00163->vD\u00140A\f&\bJf\u0011[jY\u00187@jrENm-aeYK;F+#BKW";
        objectArray[155] = "(QbN\u000b0wG%Lf0\u007fF\u0004I\u0002\"\u007f:`^\u0007`~Q*\u0018\u001c`\u0012";
        objectArray[156] = "M\u0000C'7>\u001b\u0017ZG\u0142PK\u0015\u000fyw-\b\u0016]8\u0006";
        objectArray[157] = "f'@\"\u000f\u0014s$\u0015uoKn-\u001d#8\u001c0~@O\n\u001ec}F>Q\u001b0&";
        objectArray[158] = "c!4F\u000f88$g\u001d0,kf8\u001c\\\u001e<+aJ0,jtf\tI*eha{Rpetg\u001b\u0000/w`X\u001d]4bh;F\t(?\u001a";
        objectArray[159] = "=CrZC+?Be\\XMe\u000exYO1c\b\u0015\u001a\u00176bM,F\u0018&u\n\u0015";
        objectArray[160] = "e~/\u001ae\u0019$x4\u0013\n\u03c9Y}>\u001exPev7\u0007l(";
        objectArray[161] = "W%7\u0003BT\u001aglC}\u0214*f9M\u0003\u000eO+{\u0016C";
        objectArray[162] = "Lo\u000eAv/\u0013yIC\u001b\u01a4v4FJ#=\u0015nSWf@KxXNe1MjV\u0014\u001b";
        objectArray[163] = "\b\u0001\u0007{\u0004I\u001e\u0006\u001a9v\u001b\u001d\u001a\u0000\u0010LLKExv\n\b\u001e\u001e\u0019!O\u0015\u0018\u007f";
        objectArray[164] = "D\\JaL$\u0017X\u00115\u0015A\u0006\b\\\u0014\u0019'\u0016\bD;\u001d-}UP:H<\u001e\u000fE'\rA@\u0019N>\u000e0F\u000b@dp";
        objectArray[165] = "uu\u0019+-ggsZ\"\u0011gaoavu,2b\u001c5v~s\u0013\\5\u007f}rbZ'q'\f";
        objectArray[166] = "6.Yi\u0015\tf:Jun\u00031;KV\b\u0019;:Op\u0014\u0016V,OjV\u0007f=\tj\u0016gf,V/\u0013\u0004<9KjnW&9\u000bj\r\r3$N\u0017^\u00173dNt\u0004\u0002.!3'\u001e\u0002n!P}\u000b\u001f+\\\u000ek\u0000\u0006(-\by\u000e\\V";
        objectArray[167] = "\t4\u0017\bMg\u0011?\b\u0013=c\u0019>\t\u0007j0CbSW=|\u0019?\r\u0006\fd\u0005iW";
        objectArray[168] = "\u0010rr\u0000\u0010LTrj\u0002Z'\u01b5O:EBKF2{\n\u001aNKO";
        objectArray[169] = "{Y\u0004\u0019W'-N\u001dy\u013aI\u007fT\u0016\u0018\u00188yF\u0018Bf";
        objectArray[170] = ">G\u0005*/\u0002f\u000b\u0019?\u0015\u001emG\u0005#y,?\u0006Uz\u0015Dd\u000b[5h\u0007gY\u001aD";
        objectArray[171] = "\b`R`:2^wK\u0000\u0228\\\u0001aK8v?[tV}\u000blAt\u0016}h6TiS\u0000";
        objectArray[172] = "\u0005gg\"8|Jha=B#Y*|9.\u0011\u000bm'dBvD3$#!,Q.a^r6Qna=(#L+\u001c";
        objectArray[173] = "\u00187\u001b>\u0000TJh\t*?Z\u001bc\u001c<h\tJ7@P]\r\u0019`G0\u000fR\u000bt";
        objectArray[174] = "V\u001ccXz\u001c\t\n$Z\u0017\u03a8lG+S/\u000e\u000f\u001d>Njs";
        objectArray[175] = "^!mQmt\u0011.kN\u0017+\u0002lvJ{\u0019Q(-\u0015\u0017sPpiGv\"\u000err-";
        objectArray[176] = "oN4\u001fi(;\u0014%\u001c6\u0016=\u0010#\u0019/S?\u0004JEmh5Jt\u00117y6\u0015J";
        objectArray[177] = "b=Za\u0016\u00154*C\u0001\u01a6{fsF~M\u001a7-De'K+)\u001e|D\u0011>4[\u0001";
        objectArray[178] = "A%C_t&S#\u0000VH2U?;\u0002,m\u00062FA/?GC";
        objectArray[179] = "O\rEzx5TM\u0005zC\u02e5?G\u0004?}vG\\D\u007f}";
        objectArray[180] = "\u0010&\u0004\u007fqo\u0005%Q(\u00110\u0018,Y~FgF~\u0006\u0012r=\u0003\"G,p?\u001f ";
        objectArray[181] = "j|_}\u0010!\u007fgFqjl|cY\u001cPnp'Iw\u001a(k'%,\u001au)eFv\u000fhl\u0018";
        objectArray[182] = "AV5\nAI\u0017A,j\u0269'G@9Q\u0001G\u0012\u001f5R";
        objectArray[183] = "\u0003@YEisUW@%\u03cc\u001d\u0005VU\u001e)}P\tY\u001d";
        objectArray[184] = "U\f\u0018(\u0011{\u0005\u0018\u000b4juR\u0002\u0018?\u0010IR?\u0014(1qR\u0002ri\u000e%\u000b\u000f\u000f*\rwJ~M2Z+D\u0003\u000e1\bj5";
        objectArray[185] = "T\u00032HZ\u000b\t\u0003\"\tB3\u0006\u000f=Mv\bQYX\u000f_RR\u00043E\u0019IRh";
        objectArray[186] = ";(\u0019\u0003\u0012\u0001t'\u001f\u001ch^ge\u0002\u0018\u0004l7(SOhY3z\f@\b\u000blh\u0018\u007fU\u0004jf\b\u001e\u0004Zh}b";
        objectArray[187] = "\u00168\u0004\u0018\u0010\u0014\u0003;QOpK\u001e2Y\u0019'\u001c@e\u0001uA\u0014\u0004#GO\u000e\u001b\u0002<";
        objectArray[188] = "d` \"Q|+o&=+#8-;9G\u0011omfg\u001bF92#4[#j12c+v%4c#H,0)&^";
        objectArray[189] = ")\u001bI2s(m\u0019CyI\"5[l+->>'\r&y}\"ZN%+<S";
        objectArray[190] = "m^tTPH\"QrK*\u00171\u0013oOF%`R7\u0011\u0017rl\u001fj\u0010W\u00116\nwU*";
        objectArray[191] = "_O\"\u001bZ(\n\u0010.\u0018+3\rT\fAP)\nI6AW9`\u0011i_\u00132_\u0018.\u001dW$`\u00175P\u00109\u0000Bj\\\u0013H";
        objectArray[192] = "\u0017\u0007X=Z7E\u0014\u001bo\u0019[O\u0010K~M'I\u0016&=\u0015 HS\u001fa\u001a0_\u0014&";
        objectArray[193] = "H(fV)P\u001e?\u007f6\u03ea>LfzIr_\u001d8xR\u0018\u000e\u0001<\"K{T\u0014!g6";
        objectArray[194] = "\u001aXz\u000e[DUW|\u0011!\u001bF\u0015a\u0015M)\u0015P8O!N[\f9\u000fB\u0014N\u0011|r";
        objectArray[195] = "Lt\u0004p/#\u001ac\u001d\u0010\u013dM\u0017<\u001b~!-Ec\tj";
        objectArray[196] = "& \tRBkp7\u00102\u0528\u0005/!\u0010\n\u000efu4\rOs";
        objectArray[197] = "*:[z\u007f4<=F8\rf?!\\\u001171i}$yi=f5Y:jo'D";
        objectArray[198] = "-]\u0006.?P{J\u001fN\u03c4>+HJp\u007fChK\u00181\u000e";
        objectArray[199] = "J#,\u0017y\u0007\u001b}.\f\u0013\u0003\u001a`,\u000f\u007f1H-tY\u0013\n\u0014d&\u0018vY\u0017uqh";
        objectArray[200] = "-\u0019DZ3(lV\u001c_>UnJBW')y]cW11x'\u0017H=jxL]\u000e&j\u0014JHN`:-^_\n0U-\u0017\u0016D3$kJ@HaU)[CW\"$/IM\r\\";
        objectArray[201] = "\u0006A\u000f\u0000W\u001dPV\u0016`\u028ds\u0002\u000f\u0013\u001f\f\u0012SQ\u0011\u0004fCOUK\u001d\u0005\u0019ZH\u000e`";
        objectArray[202] = "\u0013`\u0019('Y\u0013i\u0015 HX\u0019v\u001b}\u001f\u0006B D\u0011$U\u0000q\u000ftwV\u0011&";
        objectArray[203] = "A}c\u0012\u0019C\u000036F)\u03c3<q.\u0015\u0012\u0010_0`@F";
        objectArray[204] = "B[1VU;\rT7I/d\u001e\u0016*MCVMRp\u0014/8\u0018\u0014sTCj\u000bW!\u0017/";
        objectArray[205] = ",\u001fK\u0015NMc\u0010M\n4\u0012pRP\u000eX  \u001e\bX4GmK\b\u0014W\u001dxVMi";
        objectArray[206] = "%\\N\u0015k+jSH\n\u0011ty\u0011U\u000e}F*U\nT\u0011,h\u0003T\u0017`*z\r\u000ei";
        objectArray[207] = "\u001d'\u0000[C\u0018U/\u0000[\u0005cJ+\u0003E\u00134\u0019{W\u0011\u007fZO \u0013ZG\u0007O0RB";
        objectArray[208] = "4zk$z^{um;\u0000\u0001h7p?l3;s,g\u0000Y:+o2a\bd)tX";
        objectArray[209] = "yPI\u0006\u0010ToG\u001b\u0002h[\u007fOC\u000b?\f/\u001a\u001bg\u0010O}\u0019Z_\u0019[{\u001e";
        objectArray[210] = "X8eCe\u001d\u001c8}A/v\u01da\u0005$H;N\u001cf~]&\u000b";
        objectArray[211] = "-hS_MN{\u007fJ?\u02db +}\u001f\u0001\r]h~M@|B-zA\u0000\u001c\u0010rhU?A\\zxQNGNt\"/";
        objectArray[212] = "\t\fd:V%\u001f\u000byx$w\u001c\u0017cQ\u001e JI\u001b6TyC\u000fxlAd\u0006r";
        objectArray[213] = "2A\u0014xN*dV\r\u0018\u053bD4W\u0018#\u000e$a\b\u0014 ";
        objectArray[214] = "\u0001/b,d\u0003\u0000.r\"^\u000b\u0007Nb5g\u0003\f\u007fw62T";
        Object[] objectArray2 = objectArray;
        objectArray[215] = "\u0011\u007f{\u001c%xC/$_$\u0007Cvy\u001bL<\u0010  c\"6Ohy\u0005 7Xnbc";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoEat.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoEat.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoEat.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoEat.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoEat.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoEat.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoEat.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoEat.o(clazz3, string2, clazz2)) != null) {
                    AutoEat.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoEat.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoEat.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoEat.D(292000920654355L, 0L);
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
        Method method = AutoEat.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoEat.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoEat.C(l, l2);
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
                clazz3 = AutoEat.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoEat.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoEat.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoEat.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoEat.D(292000920654355L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoEat.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoEat.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoEat.D(292000920654355L, 0L);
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
            if (c == '\u00c1' || c == 'P' || c == '\u00cb' || c == '\u00c5') {
                field = AutoEat.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoEat.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoEat.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoEat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEat.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEat.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoEat.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

