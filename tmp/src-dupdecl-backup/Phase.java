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
import java.util.SortedSet;
import java.util.TreeSet;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1776;
import net.minecraft.class_1799;
import net.minecraft.class_1941;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2828;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_5329;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$307;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.events.game.EventCancellableImpl9;
import org.rusherhack.client.impl.events.game.EventCancellableImpl10;
import org.rusherhack.client.impl.events.game.Game$8;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl7;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Phase
extends ToggleableModule {
    private final Timer field560;
    private final EnumSetting<Rusherhack$307> field378;
    private boolean method58;
    private final NumberSetting<Float> string123;
    private boolean field20;
    private final BindSetting field214;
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field573(EventMove$Mount object) {
        Object object2;
        Object object3;
        block9: {
            block10: {
                int n;
                block8: {
                    long l = a ^ 0x1C458155B50AL;
                    n = AutoEat.string85();
                    Phase module_AD3BE8 = object4;
                    Object object4 = object;
                    object = module_AD3BE8;
                    try {
                        try {
                            object3 = object;
                            if (n == 0) break block8;
                            if (((Phase)object3).field378.getValue() != Rusherhack$307.SAND) return;
                        }
                        catch (class_151 class_1512) {
                            throw Phase.a(class_1512);
                        }
                        object3 = object;
                    }
                    catch (class_151 class_1513) {
                        throw Phase.a(class_1513);
                    }
                }
                try {
                    try {
                        object2 = object4;
                        if (n == 0) break block9;
                        if (!((Phase)object3).method32(((EventMove$Mount)object2).getEntity(), (class_238)((Object)((class_1297)((Object)((EventMove$Mount)object4).getEntity().method_5829())))).isEmpty()) break block10;
                        return;
                    }
                    catch (class_151 class_1514) {
                        throw Phase.a(class_1514);
                    }
                }
                catch (class_151 class_1515) {
                    throw Phase.a(class_1515);
                }
            }
            ((EventMove$Mount)object4).getEntity().field_5960 = (5 >> 2) != 0;
            object3 = object;
            object2 = object4;
        }
        ((Phase)object3).field410((EventMove)object2);
    }

    public Phase() {
        super("Phase", "Phase through blocks", ModuleCategory.PLAYER);
        long l = a ^ 0x1BA8DC59A06EL;
        long unused0 = 0x7C4329723044BBC3L ^ l;
        long unused1 = 0x282AFE15FEB630B4L ^ l;
        Phase module_AD3BE8 = this;
        long unused2 = 0x44C9FB3D99F040D8L ^ l;
        this.field378 = new EnumSetting<Rusherhack$307>("Mode", Rusherhack$307.PEARL);
        Phase module_AD3BE82 = this;
        long unused3 = 0x62946A4011610712L ^ l;
        module_AD3BE8.string123 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f)).setVisibility(() -> {
            long l = a ^ 0x64460BF0940EL;
            try {
                if (this.field378.getValue() != Rusherhack$307.PEARL) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Phase.a(class_1512);
            }
            return false;
        });
        Phase module_AD3BE83 = this;
        long unused4 = 0x6425E9A09E1FF865L ^ l;
        long unused5 = 0x4420D901076EEF3AL ^ l;
        this.field214 = new BindSetting("Throw", "Key to throw the pearl", NullKey.INSTANCE).setVisibility(() -> {
            long l = a ^ 0x7D18211F8E65L;
            try {
                if (this.field378.getValue() == Rusherhack$307.PEARL) {
                    return (3 & 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw Phase.a(class_1512);
            }
            return false;
        });
        Phase module_AD3BE84 = this;
        this.field560 = new Timer();
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.field378;
        settingArray[2 ^ 3] = this.string123;
        settingArray[2] = this.field214;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field153(EventMove object) {
        Object object2;
        block9: {
            long l;
            block10: {
                int n;
                block8: {
                    l = a ^ 0x70B3B6124FD9L;
                    n = AutoEat.invoke21();
                    Phase module_AD3BE8 = object3;
                    Object object3 = object;
                    object = module_AD3BE8;
                    try {
                        try {
                            object2 = object;
                            if (n != 0) break block8;
                            if (((Phase)object2).field378.getValue() != Rusherhack$307.SAND) return;
                        }
                        catch (class_151 class_1512) {
                            throw Phase.a(class_1512);
                        }
                        object2 = object;
                    }
                    catch (class_151 class_1513) {
                        throw Phase.a(class_1513);
                    }
                }
                try {
                    try {
                        if (n != 0) break block9;
                        if (!Phase.e("f", (Object)object2, (Object)Phase.e("\u00ed", (Object)Globals.mc, (long)8435707700389028425L, (long)l), (Object)Phase.e("f", (Object)Phase.e("\u00ed", (Object)Globals.mc, (long)8435707700389028425L, (long)l), (long)8437747112598143195L, (long)l), (long)8444049223094236657L, (long)l).isEmpty()) break block10;
                        return;
                    }
                    catch (class_151 class_1514) {
                        throw Phase.a(class_1514);
                    }
                }
                catch (class_151 class_1515) {
                    throw Phase.a(class_1515);
                }
            }
            Phase.e("\u00ed", (Object)Globals.mc, (long)8435707700389028425L, (long)l).setLineWidth((3 & 5) != 0);
            object2 = object;
        }
        ((Phase)object2).field410((EventMove)object3);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL, priority=-997)
    private void decode11(EventPlayerUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 20[SWITCH]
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
    private void field410(EventMove eventMove) {
        boolean bl;
        Phase module_AD3BE8;
        block11: {
            block12: {
                int n;
                block10: {
                    long l = a ^ 0xCF7B31313F1L;
                    module_AD3BE8 = playerInput;
                    int n2 = AutoEat.string85();
                    PlayerInput playerInput = PlayerUtils.getInput();
                    eventMove.setY(0.0);
                    n = n2;
                    try {
                        try {
                            bl = Globals.mc.method_1569();
                            if (n == 0) break block10;
                            if (!bl) return;
                        }
                        catch (class_151 class_1512) {
                            throw Phase.a(class_1512);
                        }
                        bl = playerInput.jumping();
                    }
                    catch (class_151 class_1513) {
                        throw Phase.a(class_1513);
                    }
                }
                try {
                    try {
                        if (n == 0) break block11;
                        if (!bl) break block12;
                    }
                    catch (class_151 class_1514) {
                        throw Phase.a(class_1514);
                    }
                    eventMove.setY(((Float)module_AD3BE8.string123.getValue()).floatValue() / 10.0f);
                }
                catch (class_151 class_1515) {
                    throw Phase.a(class_1515);
                }
            }
            bl = playerInput.sneaking();
        }
        try {
            if (!bl) return;
            eventMove.setY(-((Float)module_AD3BE8.string123.getValue()).floatValue() / 10.0f);
            return;
        }
        catch (class_151 class_1516) {
            throw Phase.a(class_1516);
        }
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x374E62B4FCB3L;
        this.field20 = (2 & 5) != 0;
    }

    private static /* synthetic */ double lambda$getCollidingPositions$3(class_1297 object, class_2338 object2) {
        long l = a ^ 0x643D9443CC77L;
        class_1297 class_12972 = object;
        object = object2;
        object2 = class_12972;
        return ((class_1297)object2).method_5707(class_243.method_24953((class_2382)object));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void string140(EventCancellableImpl9 c_8ADD44) {
        block20: {
            class_1297 class_12972;
            class_310 class_3102;
            Phase module_AD3BE8;
            int n;
            block18: {
                block19: {
                    Phase module_AD3BE82;
                    block17: {
                        long l = a ^ 0x1498021EB8DEL;
                        n = AutoEat.string85();
                        module_AD3BE8 = class_7462;
                        try {
                            try {
                                module_AD3BE82 = module_AD3BE8;
                                if (n != 0) {
                                    if (module_AD3BE82.method58) return;
                                }
                                break block17;
                            }
                            catch (class_151 class_1512) {
                                throw Phase.a(class_1512);
                            }
                            module_AD3BE82 = module_AD3BE8.field378.getValue();
                        }
                        catch (class_151 class_1513) {
                            throw Phase.a(class_1513);
                        }
                    }
                    try {
                        if (module_AD3BE82 != Rusherhack$307.SAND) {
                            return;
                        }
                    }
                    catch (class_151 class_1514) {
                        throw Phase.a(class_1514);
                    }
                    try {
                        try {
                            class_3102 = Globals.mc;
                            if (n == 0) break block18;
                            if (class_3102.field_1724.method_49694() != null) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1515) {
                            throw Phase.a(class_1515);
                        }
                        class_12972 = Globals.mc.field_1724.method_49694();
                    }
                    catch (class_151 class_1516) {
                        throw Phase.a(class_1516);
                    }
                }
                class_3102 = Globals.mc;
            }
            class_12972 = class_3102.field_1724;
            class_746 class_7462 = class_12972;
            try {
                try {
                    if (n == 0) return;
                    class_746 class_7463 = class_7462;
                    if (!module_AD3BE8.method32(class_7463, (class_238)((Object)((class_1297)((Object)class_7463.method_5829())))).isEmpty()) break block20;
                    return;
                }
                catch (class_151 class_1517) {
                    throw Phase.a(class_1517);
                }
            }
            catch (class_151 class_1518) {
                throw Phase.a(class_1518);
            }
        }
        c_8ADD44.invoke7(class_259.method_1073());
    }

    @Subscribe
    private void field284(EventCancellableImpl10 object) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x34976164D87DL;
                int n = AutoEat.invoke21();
                Phase module_AD3BE8 = object3;
                Object object3 = object;
                object = module_AD3BE8;
                try {
                    try {
                        object2 = object3;
                        if (n != 0) break block4;
                        if (((EventCancellableImpl10)object2).field530() == Game$8.BLOCK) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Phase.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw Phase.a(class_1513);
                }
            }
            object2 = object3;
        }
        ((EventCancellable)object2).setCancelled((3 >> 1) != 0);
    }

    private static /* synthetic */ boolean lambda$onPlayerUpdate$2(class_1799 object) {
        boolean bl;
        block9: {
            block10: {
                long l = a ^ 0x3F790D63BB23L;
                int n = AutoEat.invoke21();
                class_1799 class_17992 = object;
                object = class_17992.method_7909();
                try {
                    try {
                        try {
                            try {
                                bl = object instanceof class_1776;
                                if (n != 0) break block9;
                                if (!bl) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw Phase.a(class_1512);
                            }
                            class_1776 unused0 = (class_1776)object;
                            bl = Globals.mc.field_1724.method_7357().method_7904(class_17992);
                            if (n != 0) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw Phase.a(class_1513);
                        }
                        if (!bl) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1514) {
                        throw Phase.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw Phase.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x10F2777E1A81L;
        return this.field378.getDisplayValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke46(EventUpdate object) {
        block23: {
            Object object2;
            int n;
            block20: {
                block21: {
                    long l = a ^ 0x26CA04679A06L;
                    n = AutoEat.invoke21();
                    Phase module_AD3BE8 = object3;
                    Object object3 = object;
                    object = module_AD3BE8;
                    try {
                        if (((Phase)object).field378.getValue() == Rusherhack$307.PEARL) {
                            return;
                        }
                    }
                    catch (class_151 class_1512) {
                        throw Phase.a(class_1512);
                    }
                    try {
                        try {
                            try {
                                try {
                                    object2 = Globals.mc.field_1724;
                                    if (n != 0) break block20;
                                    if (!((class_1297)object2).field_5976) break block21;
                                }
                                catch (class_151 class_1513) {
                                    throw Phase.a(class_1513);
                                }
                                object2 = Globals.mc.field_1690.field_1867;
                                if (n != 0) break block20;
                            }
                            catch (class_151 class_1514) {
                                throw Phase.a(class_1514);
                            }
                            if (!((class_304)object2).method_1434()) break block21;
                        }
                        catch (class_151 class_1515) {
                            throw Phase.a(class_1515);
                        }
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318() - 0.05, Globals.mc.field_1724.method_23321(), (5 >> 2) != 0, Globals.mc.field_1724.field_5976));
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318(), Globals.mc.field_1724.method_23321(), (2 ^ 3) != 0, Globals.mc.field_1724.field_5976));
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318() - 0.05, Globals.mc.field_1724.method_23321(), (3 >> 1) != 0, Globals.mc.field_1724.field_5976));
                    }
                    catch (class_151 class_1516) {
                        throw Phase.a(class_1516);
                    }
                }
                object2 = ((Phase)object).field378.getValue();
            }
            if (object2 == Rusherhack$307.DOOR) {
                Timer timer;
                block24: {
                    boolean bl;
                    double d;
                    double d2;
                    block22: {
                        d2 = (double)Globals.mc.field_1724.method_5735().method_10148() * 0.1;
                        d = (double)Globals.mc.field_1724.method_5735().method_10165() * 0.1;
                        try {
                            try {
                                try {
                                    bl = Globals.mc.field_1724.field_5976;
                                    if (n != 0) break block22;
                                    if (!bl) break block23;
                                }
                                catch (class_151 class_1517) {
                                    throw Phase.a(class_1517);
                                }
                                timer = ((Phase)object).field560;
                                if (n != 0) break block24;
                            }
                            catch (class_151 class_1518) {
                                throw Phase.a(class_1518);
                            }
                            bl = timer.passed(200.0);
                        }
                        catch (class_151 class_1519) {
                            throw Phase.a(class_1519);
                        }
                    }
                    try {
                        if (!bl) break block23;
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318() + 0.05, Globals.mc.field_1724.method_23321(), (4 ^ 5) != 0, Globals.mc.field_1724.field_5976));
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317() + d2 * 4.0, Globals.mc.field_1724.method_23318(), Globals.mc.field_1724.method_23321() + d * 4.0, (2 ^ 3) != 0, Globals.mc.field_1724.field_5976));
                        Globals.mc.field_1724.field_3944.method_52787(new class_2828.class_2829(Globals.mc.field_1724.method_23317(), Globals.mc.field_1724.method_23318(), Globals.mc.field_1724.method_23321(), (4 ^ 5) != 0, Globals.mc.field_1724.field_5976));
                        timer = ((Phase)object).field560;
                    }
                    catch (class_151 class_15110) {
                        throw Phase.a(class_15110);
                    }
                }
                timer.reset();
            }
        }
    }

    private SortedSet<class_2338> method32(class_1297 object, class_238 class_2384) {
        TreeSet<class_2338> treeSet;
        block6: {
            long l = a ^ 0x5508092505E5L;
            Phase module_AD3BE8 = object3;
            Object object3 = object;
            object = module_AD3BE8;
            treeSet = new TreeSet<class_2338>(Comparator.comparingDouble(arg_0 -> Phase.lambda$getCollidingPositions$3((class_1297)object3, arg_0)));
            ((Phase)object).method58 = 2 ^ 3;
            int n = AutoEat.string85();
            object3 = new class_5329<class_2338>((class_1941)Globals.mc.field_1687, (class_1297)object3, class_2384, (3 & 4) != 0, (class_23392, object2) -> {
                block5: {
                    long l = a ^ 0x6588BB00386FL;
                    int n = AutoEat.invoke21();
                    SortedSet sortedSet = treeSet;
                    treeSet = object2;
                    object2 = sortedSet;
                    try {
                        boolean bl;
                        try {
                            bl = ((class_265)((Object)treeSet)).method_1110();
                            if (n == 0 && !bl) {
                            }
                            break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Phase.a(class_1512);
                        }
                        bl = object2.add(class_23392.method_10062());
                    }
                    catch (class_151 class_1513) {
                        throw Phase.a(class_1513);
                    }
                }
                return null;
            });
            Object object4 = object3;
            try {
                while (true) {
                    try {
                        if (!object4.hasNext()) break;
                        if (n == 0) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Phase.a(class_1512);
                    }
                    Object object5 = object3;
                    object4 = object5;
                    object5.next();
                }
            }
            catch (class_151 class_1513) {
                throw Phase.a(class_1513);
            }
            ((Phase)object).method58 = 3 ^ 3;
        }
        return treeSet;
    }

    @Subscribe
    private void invoke115(EventCancellableImpl7 object) {
        long l = a ^ 0x162463809909L;
        Phase module_AD3BE8 = object2;
        Object object2 = object;
        object = module_AD3BE8;
        try {
            if (Globals.mc.field_1724.field_5976) {
                ((EventCancellable)object2).setCancelled((5 >> 2) != 0);
            }
        }
        catch (class_151 class_1512) {
            throw Phase.a(class_1512);
        }
    }

    @Subscribe
    private void field400(EventKeybindPress object) {
        long l = a ^ 0x34E8A2ACD2F3L;
        Phase module_AD3BE8 = object2;
        Object object2 = object;
        object = module_AD3BE8;
        try {
            if (((EventKeybindPress)object2).doesMatch((IKey)((Phase)object).field214.getValue())) {
                ((Phase)object).field20 = 3 & 5;
            }
        }
        catch (class_151 class_1512) {
            throw Phase.a(class_1512);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x34A2;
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
                throw new RuntimeException("org/rusherhack/client/impl/Phase", exception);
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
            Phase.c[n2] = Phase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Phase.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Phase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x20D;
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
                throw new RuntimeException("org/rusherhack/client/impl/Phase", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Phase.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Phase.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Phase" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 45;
            case 1 -> 55;
            case 2 -> 13;
            case 3 -> 9;
            case 4 -> 63;
            case 5 -> 60;
            case 6 -> 33;
            case 7 -> 36;
            case 8 -> 27;
            case 9 -> 0;
            case 10 -> 50;
            case 11 -> 14;
            case 12 -> 2;
            case 13 -> 22;
            case 14 -> 40;
            case 15 -> 25;
            case 16 -> 15;
            case 17 -> 38;
            case 18 -> 29;
            case 19 -> 56;
            case 20 -> 43;
            case 21 -> 23;
            case 22 -> 53;
            case 23 -> 3;
            case 24 -> 54;
            case 25 -> 5;
            case 26 -> 44;
            case 27 -> 6;
            case 28 -> 46;
            case 29 -> 51;
            case 30 -> 24;
            case 31 -> 4;
            case 32 -> 26;
            case 33 -> 21;
            case 34 -> 52;
            case 35 -> 18;
            case 36 -> 42;
            case 37 -> 58;
            case 38 -> 34;
            case 39 -> 59;
            case 40 -> 62;
            case 41 -> 12;
            case 42 -> 41;
            case 43 -> 39;
            case 44 -> 7;
            case 45 -> 8;
            case 46 -> 48;
            case 47 -> 37;
            case 48 -> 20;
            case 49 -> 57;
            case 50 -> 11;
            case 51 -> 28;
            case 52 -> 19;
            case 53 -> 1;
            case 54 -> 16;
            case 55 -> 17;
            case 56 -> 31;
            case 57 -> 10;
            case 58 -> 30;
            case 59 -> 47;
            case 60 -> 35;
            case 61 -> 32;
            case 62 -> 49;
            default -> 61;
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
        Phase.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "+ase\u000en7{q9\u0014z'x:(\u0013i!=g.\bo-}se9u1~G.\bo-}s";
        objectArray[1] = "Z \b1A\u0002Q/\u0019~<\u001aB(\u00107";
        objectArray[2] = "\u001f{R01<\u0003aPl+(\u0013b\u001b}/ \u0015gA0*$\u0000e\u001b\u03a3";
        objectArray[3] = "a\u0004\u0000\u00179\r}\u001e\u0002K#\u0019m\u001dIZ'\u0011k\u0018\u0013\u0017*\bgX\u0014@8\fk\u001bIp\u0019\u0017z\u0017\u0013P$\u0016C\u0017\tX,\u001d|";
        objectArray[4] = Float.TYPE;
        Phase.k[4] = "java/lang/Float";
        objectArray[5] = Void.TYPE;
        Phase.k[5] = "java/lang/Void";
        objectArray[6] = "\u0019\u000ey\u0018\u0007'\u0005\u0014{D\u001d3\u0015\u00170U\u0019;\u0013\u0012j\u0018\u0014\"\u001fRkB\u001c>\u0005RWX\u00037\u0018\bqD\f\u0007\u0002\u0015rE";
        objectArray[7] = Integer.TYPE;
        Phase.k[7] = "java/lang/Integer";
        objectArray[8] = "F3z\u007fPxF3m#\\w\\xm=\\b[\t=h\u000b$";
        objectArray[9] = "\u001f.\u000b}^c\u001f.\u001c!Rl\u0005e\u001c?Ry\u0002\u0014M`\n.\u0012'\u001e @UC\u007fO";
        objectArray[10] = "\u0014-K\u000bf\"\u0014-\\Wj-\u000ef\\Ij8\t\u0017\f\u0014;";
        objectArray[11] = "c?Ec\u0013fc?R?\u001fiytR!\u001f|~\u0005\u0006yH";
        objectArray[12] = "-U(>~}1O*bdi!Lascz'\t<ux|+I(>_m6S&~k";
        objectArray[13] = "7ut/\u000fU<ze`n[7qa:";
        objectArray[14] = "BB\u0012z\u0012|^X\u0010&\bhN[[7\f`H^\u0001z\u0001yD\u001e\u0000=N~D^\u0011;\u0017'zY\u001b0\u000f~{Y\u0010#(hCT\u00191\u0012KLC\u0010";
        objectArray[15] = "!3Q[\u0015|=)S\u0007\u000fh-*\u0018\u0016\u000b`+/B[\u0006y'oS\u0003\u0002g:2\u0018\u0005\u000bh7$D[\"\u007f+/B%\u000bh7$D \u0017m/5S";
        objectArray[16] = "\u000f7by5\u0006\u0013-`%/\u0012\u0003.+4(\u0001\u0005k`!\"\u001d\u0014kv#&\u0014\u0005kV#&\u0014\u0005";
        objectArray[17] = "0D\fO\u0002S0D\u001b\u0013\u000e\\*\u000f\u001b\r\u000eI-~IT^";
        objectArray[18] = "^I\u0019kI\u0006^I\u000e7E\tD\u0002\u000e)E\u001cCs[v\u0012";
        objectArray[19] = "\u0004Y<lh;\u0018C>0r/\b@u!v'\u000eE/ls#\u001bGu\u01b6";
        objectArray[20] = "\u001d\u001d";
        objectArray[21] = "0<+ \"\u00110<<|.\u001e*w<b.\u000b-\u0006n8zO";
        objectArray[22] = " \u000f\"&=p \u000f5z1\u007f:D5d1j=5g:f!";
        objectArray[23] = "!Smm<x!Sz10w;\u0018z/0b<i(qg(";
        objectArray[24] = "}d(ZVDa~*\u0006LPq}a\u0017HXwx;ZEA{8\u001d\u0001WYwd\u0007\u0015GZSF\u0006";
        objectArray[25] = "* *vn}* =*br0k=4bg7\u001alk0,";
        objectArray[26] = "k\t\u001d\r`>k\t\nQl1qB\nOl$v3[\u0017>";
        objectArray[27] = "D@tz]qZHn5 k\\Ug\u007f aZ";
        objectArray[28] = "Og>\u0000\u0001ZS}<\\\u001bNC~wM\u001fFE{-\u0000\u001aBPyw\u0236";
        objectArray[29] = "?Gv\u001clJ#]t@v^3^?QrV5[e\u001c\u007fO9\u001bdFwS#\u001b~PtZ3Ab\u001cM\\\"Z}^|^\"";
        objectArray[30] = Boolean.TYPE;
        Phase.k[30] = "java/lang/Boolean";
        objectArray[31] = "\u000b)\rT?\u0012\u00173\u000f\b%\u0006\u00070D\u0019\"\u0015\u0001u\u0004\u00159\u000e\u00022\t\u001b9\u000e\u000b5D4\"\u0013\r=\u0003\u0019,\u0013\r4\u0004.4\u0017\u0001";
        objectArray[32] = "X\bp\u0001gtX\bg]k{BCgCknE26\u001c2";
        objectArray[33] = Double.TYPE;
        Phase.k[33] = "java/lang/Double";
        objectArray[34] = "\u001c\u001c\u001ce#&\u001c\u001c\u000b9/)\u0006W\u000b'/<\u0001&Yywx";
        objectArray[35] = "35\u0003Z*T//\u0001\u00060@?,J\u00174H9)\u0010Z9Q5i\u0002\u00119U)5\u0001Z5N82\b\u0011vl3#\u0011\u0018=";
        objectArray[36] = "\u0018H\u007f]DB\u0004R}\u0001^V\u0014Q6\u0010Z^\u0012Tl]_Z\u0007V6\u0127";
        objectArray[37] = "/45\u000e.\u00113.7R4\u0005#-|C0\r%(&\u000e=\u0014)h'T5\b3h\u0000O(\u00054/=N\t\u0010)*!";
        objectArray[38] = "m9";
        objectArray[39] = "`\u000b#lDv|\u0011!0^bl\u0012j!Zjj\u00170l_n\u007f\u0015j\u00e8";
        objectArray[40] = "9;\u00160# %!\u0014l945\"_}=<3'\u000500%?g6r>77%\u0002";
        objectArray[41] = "*hf\u0005B[4`|J\n[.jd\r\u0003@nYb\u0001\bG#hd\u0001";
        objectArray[42] = "zAMT\u007fozAZ\bs``\nZ\u0016sug{\u000bO+";
        objectArray[43] = "\t\b{g\u001cn\t\bl;\u0010a\u0013Cl%\u0010t\u00142=\u007fD";
        objectArray[44] = "i\u0011\u0005gu_u\u000b\u0007;oKe\bL*kCc\r\u0016gnGv\u000fL,qOh\u0017\u0011g`Kk\u0006L\u03f5";
        objectArray[45] = "\u00011\u0003\t?\u0007\n>\u0012FW\u0007\u00041\u0001";
        objectArray[46] = "f}\u007f\u0000\u0015 zg}\\\u000f4jd6M\b'l!kK\u0013!`a\u007f\u0000) dm}\\40}{q@\u0000";
        objectArray[47] = "i\r`J{}@4|Py!Z lS20]3j\u0016o6F5fV{}a${Lu=Uz";
        objectArray[48] = "\u0015LA\u0019uV\tVCEoB\u0019U\bTkJ\u001fPR\u0019fS\u0013\u0010URsW\u0013PA\u0019EJ\u0014ZuRsW\u0013PA";
        objectArray[49] = "\u007f)-\u0018\u0015Ra!7W]R{+/\u0010TI;\n4\u0016WBt&\b\fKWy!>\u000b";
        objectArray[50] = "F\u0012DlcnZ\bF0yzJ\u000b\r!~iLNA+\u007f\u007f\u0007\u000bF;?U\\\fO\ttb";
        objectArray[51] = "UU^`g\u0016IO\\<}\u0002YL\u0017-y\n_IM`t\u0013S\t_+t\u0017OU\\`x\f^RU+;.UCL\"p [S\\)z\u0011C";
        objectArray[52] = "n3d\u001d\"#r)fA87b*-P<?d/w\u001d1&hofE58u2-Z>\"d3mR<xD7f]$\u001dd8aZ>2Q3f@#";
        objectArray[53] = "\u00115%M\u001b\n\r/'\u0011\u0001\u001e\u001d,l\u0000\u0006\r\u001bi \n\u0007\u001bP,'\u001aG65\";";
        objectArray[54] = "\u0011?o\u0019h2\u0011?xEd=\u000btx[d(\f\u0005.\u00047b";
        objectArray[55] = "V\u001a6Gb2H\u0012,\b\u000f(Q\u000b!T-3S\t";
        objectArray[56] = "\u0012\nGH\u001e\u0010\f\u0002]\u0007V\u0010\u0016\bE@_\u000bV?^m_\u0010\u001a\u0007ToE\u000b\u001b\u001fXF^";
        objectArray[57] = "5Ta\u001dJ)5TvAF&/\u001fv_F3(n#\u0000\u001f";
        objectArray[58] = "$FR)U\u001c$FEuY\u0013>\rEkY\u00069|\u00170\u0001C";
        objectArray[59] = " fF:E; fQfI4:-QxI!=\\\u0003#\u0011k";
        objectArray[60] = "\u0014Fr\fqH\u0014FeP}G\u000e\reN}R\t|7\u0015%\u0013";
        objectArray[61] = "\u0012Dxk83\u0012Do74<\b\u000fo)4)\u000f~>vmh";
        objectArray[62] = "r\u0000\u0006\u0010)nn\u001a\u0004L3z~\u0019O]7rx\u001c\u0015\u0010:kt\\\u0004H>ui\u0001ON7zd\u0017\u0013\u0010\u001emx\u001c\u0015s4mxV,Q.ui";
        objectArray[63] = "t\u0010\u000f*65h\n\rv,!x\tFg()~\f\u001c*%0rL\rr!.o\u0011Ft(!b\u0007\u001a*\u00016~\f\u001cI+6~";
        objectArray[64] = "\u0003>&6)b\u0003>1j%m\u0019u1t%x\u001e\u0004`+w3I8>y7x2ia+}";
        objectArray[65] = "VGeQ=~VGr\r1qL\fr\u00131dK}'Ld";
        objectArray[66] = "\u0006xy@'n\u0006xn\u001c+a\u001c3n\u0002+t\u001bB?[s1";
        objectArray[67] = "~N\u001efJ:bT\u001c:P.rWW+W=t\u0012\f<Q#b\u0012-!U*c";
        objectArray[68] = "[\u007fJ\u0002S\"[\u007f]^_-A4]@_8FE\f\u001f\u000b{";
        objectArray[69] = "\\sg0$\u000b\\spl(\u0004F8pr(\u0011AI .}";
        objectArray[70] = "\u007f-)\u0015z\u0000\u007f->Iv\u000fef>Wv\u001ab\u0017n\n\"";
        objectArray[71] = "Z?\u0015T7QF%\u0017\b-EV&\\\u0019)MP#\u0006T$T\\c\u0007\u000e,HFc\u001d\u0018/AV9\u0001T\u0015HT4\u0017\b\fJE8\u0006";
        objectArray[72] = "xt[#<hdnY\u007f&|tm\u0012n\"trhH#/m~(Iy'qd(la/drtiy'qd";
        objectArray[73] = "\tq,v\u00118\u0015k.*\u000b,\u0005he;\f?\u0003-..\u0006#\u0012-?!\u0013(HF==\r9%b%;\u0006!\nb)4\u0006";
        objectArray[74] = "\u001e\u0003|3e9\u0002\u0019~o\u007f-\u0012\u001a5~{%\u0014\u001fo3~!\u0001\u001d5xa)\u001f\u0005h3p-\u001c\u00145\u02ae";
        objectArray[75] = "\u001d\u001c!2\t\u0014\u0001\u0006#n\u0013\u0000\u0011\u0005h\u007f\u0017\b\u0017\u000022\u0012\f\u0002\u0002hy\r\u0004\u001c\u001a52\u001c\u0000\u001f\u000bh\u0230";
        objectArray[76] = "\u001eG[F>b^GZ\u0018P\u04e0'\u001d]\u0018`xX\\IB+}";
        objectArray[77] = "_mr4ov\n1$ e\u0018\u0003<1%dt1n|}?\u0018_l$>;i\n+)t3\u0018\u0002h'${a\u0001 )x\u0003";
        objectArray[78] = "\nA|fL\u0016\u000eBr)\u0016iyk^Ski\nA|fL\u0016\u000eBr)\u0016";
        objectArray[79] = "\u0011H\"v7}\u0016F$tGxR\u001e1Q#dQ\fI68?J\u001exu,eQwuu{dDF6a!\u007f-L+w:9DG7a:\u0003";
        objectArray[80] = "e\\^XNm5X@U-f5[]VATa\u0018\u0002\u0001\u0016\u0003fMFQD\u007f2YT_-";
        objectArray[81] = "\u0012CTp\tu^\u0019\u00107tuO\u0007L(\u0018G\u001d@\u0011pt)\u001eD]#\u001a|B\u0012I)t";
        objectArray[82] = "NNav\u0017{\u0002\u0014%1j{\u0013\ny.\u0006ICI\"tj'\u0014\u001bz.\u0006g\u001dNkqj";
        objectArray[83] = "\u0006\u001b9)\u001bM\u0001\u001c/$cAT\u0007 !\u000fs\u0000F~wc@\u0000\u0011!>\u001aCH\u001f}F";
        objectArray[84] = "3V5H'I`['\u0011^JnN\u0014\u0018:Xn2{\u0012'Em\u0003.\u000eg\u0015\u0003";
        objectArray[85] = "Sb_\u000ff!\u0007&E]{C\u0001?_\u001cs9\u000b>U(}>\u0000<Wd#y\u0018\"\u0006\u0002t\"\u0000&]d#y\u000f3F\u0006w=\u0015a[d";
        objectArray[86] = "`\u000e4 \u0007(qX(*{o\tK:'\u001f?s_(a{9j\f=f\u0001-xJY";
        objectArray[87] = "yZup\u001bx~Tsrk}(\u0019^k\u0017l,\u001fEh\fzEYa0\fot\u001auj\u0017\u0006~\u0007cqQou\u001buqk";
        objectArray[88] = "\t2q#T\u0011\u000e *2(\u0136kn7gO\u001bZ-#=Tr";
        objectArray[89] = "7\u0013\t\\\u0015Kv\u0007S\u0017\u00104v\u0013\u0014\u0017\u0002X\u000e\u001c\u0006\f\u001f\u000e\u007f\u0010\u0013\u000e\u00004jC\u0005\r\u0017Mi\u000b\u000bQo";
        objectArray[90] = "\u0007\u0015~#y?\u0000\u0012h.\u00018Y\u0018c Vo\u0007K>Lj4UO|vg2\u0003E";
        objectArray[91] = "G\u001am`\u001e\u0000@\u001d{mf\u0007\u0019\u0017pc1PFJ+\u000f_R\u001fAo>\u0014\u0011\u0004\u001cj";
        objectArray[92] = "\u00118\u000f.\u0006\u0012Tl\u0018fxG\u0000!\by\u0014uTeW%x_\u00070\u000f#BA\rb\u0015\u001e";
        objectArray[93] = "]\n3l0\u0000\t\u001c-h':\n\u0000 h9m]Qs3U\u0003\u000e\u0011r6o_\u001bQ?n";
        objectArray[94] = "~bc\u00104\\sd5\u001aO\u0003x|nM#1/17\u001bO\u000bg:>@?\\dqj*!\tsdqVq\u0003rb\u000eE \u000b|<tO\u007f\u0000)\u0000";
        objectArray[95] = "\u0012pgp.?Ry2aqSNwvs.?|#2*wn+&u/.:\u001aeau5S";
        objectArray[96] = "\u001e\\\u0007y6yJ_\u001d>;G\\\\\u000bJ4!L\\\u0013e0+'UNk<?^V\u0006e`G\u001cS\n|g.\u0017O\u001c|]";
        objectArray[97] = "D^o,\u001f+Y\u0003`:~0I@17\u0012\u0002\u0018\u0002lmNUEU=l\u0004/ZDm(~";
        objectArray[98] = "zbdy\u0013Y%#b'+Ezhbf+\u001axkyt\u001aOd+)\u001a";
        objectArray[99] = "x\u0011wg\rE0H,50rN;@\u0017j*x\u0011wg\rE0H,5";
        objectArray[100] = "C6\u0002NzD\u00036\u0003\u0010\u0014\u0096z1T\u001cu\\\u00032\u001c\u0012)";
        objectArray[101] = "\\\b0&{-\u0014Wh.~@\u0000Ts*c,2\u00045u4\u007fe\u0000f&x=\u0015\b}tnxe\u0002m7yz\f\tq!y@";
        objectArray[102] = "\\x\u0007b^K\u0005d\u0015#:>bF0F:\u0017\\l\tx\u0002N@~H";
        objectArray[103] = "Z\u0006#\u001dP%\u001a\u0006\"C>\u05c9c\u0001uO_=\u001a\u0002=A\u0003";
        objectArray[104] = "\f$\u0000\u001fwjQu\u0003\u001d*\u0017W5\f\u0018tqZH\rY\u007fvM1\u000e\u0011q*5";
        objectArray[105] = "*ef}}Kf?\":\u0000Kw!~%ly f%x9.|4~2:_p!|-\u0000";
        objectArray[106] = "\u0002y6\u0006trRs7\u0000\u000b`\r{4\u000e\\3\\/hbea\nr/\u001e5k\u000bt";
        objectArray[107] = "HX9Cs#\u0004\u0002}\u0004\u000e#\u0015\u001c!\u001bb\u0011DQ\u007fM2F\u001fXyC1+C\u0001=@\u000e";
        objectArray[108] = "?\u000f\u0004C\u001f- \u001eT\u0007e23\u001a\b\u0018\t\u0000dZYB^WgX\u0003\r\u0003:!\u0005\u0001\u0013^W?\u000f\u0004C\u001f- \u001eT\u0007e";
        objectArray[109] = "\n\u0010Fs\nZMD\u0018{J;HM\u0003Rt]Z@\u000f9\u0005QOB\u0010\u0003OYN]EjDEX]\u007f";
        objectArray[110] = "\tzc\rI`Is6\u001c\u0016\fU}r\u000eI`g)6W\u0012<0,qRIe\u0001oe\bR\f";
        objectArray[111] = "Ld&j!\u000e\u0010qf'y4\u0010c*5|X\"7jn'4\u00117<4cM\u0012\u007f2h\u001b";
        objectArray[112] = ",m\rvq -2Ln\u000e,<0\u0014ug/F`\n/i\"w#\u001eurK";
        objectArray[113] = "3j\u000exqNt$\bf4$e8HP,Xk)E\u001d-\u001c2j\u000bpqEvi4";
        objectArray[114] = "\u000f]HVWYS[U\u000b3]\u0005Y\\|TZ\tQQQZZ\tXV:WB\u0018AT\u0002\u000e^\n\u00000@P\u001b\fCJTB]h\u0004RGN\u001c\u0001\u000fNQN&";
        objectArray[115] = "t\u0006\u0005Z\u0019d)_\u001c\u000e}{|\u0018\u0003Y\u0011I*Y^\u0001M\u001ew\r\u0003NGo{\u0018\u0001Q}{s\u0002\u0007Z\u0007&*\u001bS>";
        objectArray[116] = "**[k~Zz Zm\u0001H%(YcV\u001bt}\r\u000foI\"!Bs?C#'";
        objectArray[117] = "3Y;\u0013qotY?X,\u0015\u04bf6=\u000f$knI9\f*$46";
        objectArray[118] = "m\u0015x)&4.\u000e.4L(,7y4/(1\u001cW/L)5Mb224hBtS(p=\u0012f*+83N\u001e";
        objectArray[119] = "\u0001m)-*8\u001fg{7\u0017g\u0011{$-{UE>}r\u0017fEm%2ne\rcyJ";
        objectArray[120] = "uiyNf\u001c)0=MY\u0014\u007f-!\u00165&/nyNY\u0010{=}\u000b#\u000fjm9q?\u0018r!{\u00003\rp>A";
        objectArray[121] = "\u0000;s_L=\u001fah^)D4[UloN?\u0000{\u001eS\u007f\u00178dDH~";
        objectArray[122] = "\u0007x\u0014\u0018%_\u0007-E\u0018BR\u001dz\u0016\n\u001cU\u001d`\u0012vxN\u0005g\u001cI?P\u001cd\u007f";
        objectArray[123] = "\u0006lz_F\u0015\u0017/*A<\u0016\u0014*\u0015FG\f\u00137/F@\u001cy')J\u0002Q@;z\u0016\u0002m\u0006lz_F\u0015\u0017/*A<";
        objectArray[124] = "y\nI\u0011\u0012\\9\nHO|\u024c@\u000e\u001e\u0011C\u0003-RGU@<%\u000b@M\u0018FxRY\u0019|]0\u0014E\u0011\u000e\u0002q\u0012\u001b)";
        objectArray[125] = "?I\u0007e\r{\u007fI\u0006;c\u03f8\u0006\u0013Xd\u0013egT\f:\u001b%\u0006\u0011\n \u001e!o\u001a\u00166\u001e\u001b";
        objectArray[126] = "4uYDKO'tYF:.\u0007Wsy@\u0011(,NCS\u0010(.";
        objectArray[127] = "b\u0004i9@M\"\u0004hg.\u01d3[\u0017eb_N;\u0015kd@";
        objectArray[128] = "\u001dD{'Y\u0012\u001aJ}%)\u0002@\u001d|\u001aU\u0001D{k;I\u0010N\u001c{'QT!\u001f)1H\u0014X\u001ca?\u0014lEBz:Q\u0015F\ntf)P^Gw2\u0018\u0013J\u001dl[";
        objectArray[129] = "vT\u0017's':\u000eS`\u000e'+\u0010\u000f\u007fb\u0015|WT!1B \u0005\u000fh43,\u0010\rw\u000e";
        objectArray[130] = "\u007fPOQc&<K\u0019L\t&=Z@Wd\u0001\"J@Wh<#6\u0013Yu!&\tTGl\"E\f[Ws8zKENp[~TTV32uHBV\t";
        objectArray[131] = "5Y/$\u001d\u001ch\b,&@awS+2\u001c\u0000jZF?F\u000bmM?<\u000e\u000515";
        objectArray[132] = "\u0014_/Q1\u001bH\u0006kR\u000e\u0018\u0012\ns\u0002YKBY/njO\u0019\u0006o\u0017i\u0007\u0017Z";
        objectArray[133] = "~\u001c:a3Q2F~&NZ/I&2\u0019\t\u007f\u001b|^*\r$E:')E*\u0019";
        objectArray[134] = "l&\u0002i\u0005w7`PT\u0016uvW\n/\u0001|cj5=\u001deg\u001b\u00117D|va\u0005%\u0002\u0018";
        objectArray[135] = "F*rLT\u000eA-dA,\t\u0018'oO{^Fp7#\u001c_\u0001uvFP\u0005E2";
        objectArray[136] = "U\t\u001fqz1\u0006V\u0007-)T\tT\u0003)-8;\u0000GqtnlY\u001dw65\u0012D@x T";
        objectArray[137] = "h_(_sG(_)\u0001\u001d\u0393QZz\u000e [>\u0001<\\";
        objectArray[138] = "n_?F7\u001b>X.\u001eP\u001ejF\u0014\u00039\u001ej:%N(\u0014xQ$\u0011i\f\u0007";
        objectArray[139] = "fPs\n4\b&PrTZ\u0001_X%W$\u00056\u000f%]$h4\nyL7\u0001c\nsLZ";
        objectArray[140] = "lXJ\u0017\u0014<,XKIz\u04c5UD\u001f\u001e\u0002&-U\\N\u001c";
        objectArray[141] = "[:\u0012&\u0001!^jC~j\u04ff7?\u00022\u0007dO=\u001b:Q";
        objectArray[142] = "x'\u0010N`F$!\r\u0013\u0004Cr*\tYxTe\u001e\u0005^xXy*\u0013\"t\u0001ot\u0012\u0019t\u0007t5h\u0019fDb\u007f\u0001\u0012zRbE";
        objectArray[143] = "\u001c6GN;[H\"U@RIC1XB\u0005\u001e\u0019g\u0007.lMY<UR8YK2";
        objectArray[144] = ";2Pcp\u0005h-\u000b'L\u0012961|0\u0014(+\f}\t\u00142#\u0004v6}n,\ra&\u0000-7[|L";
        objectArray[145] = "NT?(_ALZ97<ZSK\u00028G@TV88@P>F>4\u0002\u001d\u0007Zmh\u0002!NT?(_ALZ97<";
        objectArray[146] = "O2&w.L\u0003hb0SG\u001eg:$\u0004\u0014N4fH7\u0010\u0015k&14X\u001b7";
        objectArray[147] = "G\u00187\u0010h2@\nl\u0001\u0014\u039b%DqTs8\u0014\u0007e\u000ehQ";
        objectArray[148] = "/\u0011Rs\u00181n\u0005\b8\u001dNl\u0015O.\u001eN-\u001aI>X'&\u0006_>b";
        objectArray[149] = "yEu\u0000OH{VkNt\u000e\u001aTx\u0002\u0010^`@jDtXy\u0013\u007fC\u000eLkU\u001b";
        objectArray[150] = "G1zRJ)\u0012vw\u0018BX\u001baoI\u00154)3\"\u0011CXG1nCH9@b+M\u001fX";
        objectArray[151] = "yLKBv;$\u0015R\u0016\u0012/}CIJEx'\u0014\u0017&t(|^\u0017Wx=~A";
        objectArray[152] = "Ke'sgMK0vs\u0000P\\d1pG@5:>azM\n} xy.Ke'sgMK0vs\u0000";
        objectArray[153] = "\u001f\u0018mj.\\\f\u0019mh_*\";QW%\u0002\u0003Azm6\u0003\u0003C";
        objectArray[154] = "\b\n._\u00190WK(\u0001!#\u001276D]3i\u001ejV@:\u0010\u001d\"X\u001cB";
        objectArray[155] = "\u0019XOv~]QPVw#m@\bUH(\u001d\\aJ7/\fX\u0018I\u007f!P ";
        objectArray[156] = "}+) i_\"j/~QDp7Tr2T|5e'.\u0014,[0z;Ld\"325\u0010\u001c";
        objectArray[157] = "_|&q\u001bUXr skD\u000e?\u0016`\u000fF\b? a+L\u001f)$w0O\u0004?M1\u0014\u0017\u0004*|r\u0000M\u001fC";
        objectArray[158] = "^XVH\u0015xK\u000fCJt\u03d8&QSJ\b'XL\u000eE\u001eF\u001cCM\u000e\u0017y[]T\rt|TMK\u0017K;JTHtI=EXR\u001a\u00199[U1";
        objectArray[159] = "*\fOB(xvU\u000bA\u0017p H\u0017\u001a{Bp\u0004ML\u0017p/R\u0013\u0019m-vKG}";
        objectArray[160] = "W5<>S]\u001boxy.V\u0006` my\u0003V1x\u0001\u0017\tXa;l_V\u0000i>";
        objectArray[161] = "z\u000eB]SQ6T\u0006\u001a.Q'JZ\u0005Bcp\r\u0001[\u001e4,_Z\u0012\u0014E JX\r.";
        objectArray[162] = "h+3$*2$qwcW25o+|;\u0000e#q*W2:u/\u007f-ocl{\u001b";
        objectArray[163] = "\u001fHY\u001dg\r\u0018OO\u0010\u001f\nAED\u001eH]\u001e\u0019\u0018r&\u000f^HEHr\u0019@LR";
        objectArray[164] = "c\f\u0014UZi8\u000fM\u0013D\t6S\u001bR~`&_\u0016)\u00020a\b\u0011DD4eF\u000e)_00U\u000eP\\x>\tv";
        objectArray[165] = "h3\u001d\u000f]\u001f ;\u0004\u000e\u0000/7g\f\u000bf\u001e2s\u001c\u0019WK.3Lw";
        objectArray[166] = "\u0016\u007fL~O\\K&U*+C\u001eaJ}GqJ%\u0012++@\u001a}Z ZL\u000f\u007fE\u001aMO\u0013m\u0010kAZ\u0011r*|BF\u0003'[pWD\u001c\u001dOxMB\u0017g\u0012!T\u0016s";
        objectArray[167] = "8W\u0007t>,,\u0012H0\u00039,\u0015/*\u007f?=\b\u0012+xV \u0000\u0019qy,?\u0011I5\u0003/9\u0010\u0004$}4&\u000b\u0017M";
        objectArray[168] = "y\u000b\u007f[hV0]gD-g/\nq{6\u001f=\u001b\r\u0003<\u000e?\u0005p^m\r=X\r";
        objectArray[169] = "/{(\u000fO\r<z(\r>o\u0018V\u0014v>M1ysC\u0004^0yq";
        objectArray[170] = "^n:YR\rD(-\u000f,VO\u0014j_U\\\\}mXCQ";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "(a!K wdd~\f\u0018\u00fbU}v\u001b\u007f.oc|Ie\u0013nba\u000b\"ze~w\u000b\u0018";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Phase.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Phase.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Phase.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Phase.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Phase.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Phase.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Phase.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Phase.o(clazz3, string2, clazz2)) != null) {
                    Phase.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Phase.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Phase.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Phase.D(972537204861548L, 0L);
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
        Method method = Phase.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Phase.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Phase.C(l, l2);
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
                clazz3 = Phase.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Phase.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Phase.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Phase.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Phase.D(972537204861548L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Phase.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Phase.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Phase.D(972537204861548L, 0L);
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
            if (c == '\u00ed' || c == '\u00f6' || c == '\u00df' || c == '\u00ec') {
                field = Phase.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Phase.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Phase.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Phase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Phase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Phase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Phase.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

