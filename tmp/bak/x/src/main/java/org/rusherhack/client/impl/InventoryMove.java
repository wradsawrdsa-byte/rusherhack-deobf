/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2645;
import net.minecraft.class_2813;
import net.minecraft.class_304;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_408;
import net.minecraft.class_433;
import net.minecraft.class_465;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl39;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl54;
import org.rusherhack.client.impl.Rusherhack$186;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class InventoryMove
extends ToggleableModule {
    private final BooleanSetting invoke48;
    private final BooleanSetting field103;
    private final NullSetting string98;
    private final Queue<class_2813> invoke127;
    private final BooleanSetting field234;
    private final BooleanSetting field185;
    private long decrypt10;
    private final BooleanSetting field522;
    private final BooleanSetting field122;
    public static InventoryMove invoke81;
    private final NumberSetting<Float> string16;
    private final EnumSetting<Rusherhack$186> method29;
    private final BooleanSetting field588;
    public static final List<class_304> string39;
    private final BooleanSetting field380;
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
    @Subscribe
    private void x(EventPacket$Send var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 15[SWITCH]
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

    private boolean field607(class_2813 object) {
        Object object2;
        block30: {
            boolean bl;
            block31: {
                Object object4;
                CallSite callSite;
                long l;
                block28: {
                    block29: {
                        Object object3;
                        block26: {
                            block27: {
                                block24: {
                                    block25: {
                                        l = a ^ 0x1BB6408CA267L;
                                        callSite = InventoryMove.e("k", (long)2876945957294647651L, (long)l);
                                        InventoryMove module_E99F29 = object4;
                                        object4 = object;
                                        object = module_E99F29;
                                        try {
                                            try {
                                                object3 = object4;
                                                if (callSite == null) break block24;
                                                if (InventoryMove.e("\u00c0", (Object)object3, (long)2871102176777175440L, (long)l) < 0) {
                                                }
                                                break block25;
                                            }
                                            catch (class_151 class_1512) {
                                                throw InventoryMove.e("k", (Object)class_1512, (long)2869717259148674504L, (long)l);
                                            }
                                            return 5 >> 3;
                                        }
                                        catch (class_151 class_1513) {
                                            throw InventoryMove.e("k", (Object)class_1513, (long)2869717259148674504L, (long)l);
                                        }
                                    }
                                    object3 = object4;
                                }
                                try {
                                    try {
                                        if (callSite == null) break block26;
                                        if (InventoryMove.e("\u00c0", (Object)object3, (long)2876201140185880196L, (long)l) != InventoryMove.e("\u00d5", (long)2870864576362583522L, (long)l)) {
                                        }
                                        break block27;
                                    }
                                    catch (class_151 class_1514) {
                                        throw InventoryMove.e("k", (Object)class_1514, (long)2869717259148674504L, (long)l);
                                    }
                                    return (2 & 5) != 0;
                                }
                                catch (class_151 class_1515) {
                                    throw InventoryMove.e("k", (Object)class_1515, (long)2869717259148674504L, (long)l);
                                }
                            }
                            object3 = object4;
                        }
                        try {
                            try {
                                object2 = InventoryMove.e("\u00c0", (Object)object3, (long)2872598506730299870L, (long)l).equals(InventoryMove.e("\u00d5", (long)2871293682480088131L, (long)l));
                                if (callSite == null) break block28;
                                if (object2) {
                                }
                                break block29;
                            }
                            catch (class_151 class_1516) {
                                throw InventoryMove.e("k", (Object)class_1516, (long)2869717259148674504L, (long)l);
                            }
                            return (2 & 5) != 0;
                        }
                        catch (class_151 class_1517) {
                            throw InventoryMove.e("k", (Object)class_1517, (long)2869717259148674504L, (long)l);
                        }
                    }
                    object2 = InventoryMove.e("\u00c0", (Object)object4, (long)2872877682374727577L, (long)l);
                }
                try {
                    try {
                        try {
                            try {
                                bl = 3 & 5;
                                if (callSite == null) break block30;
                                if (object2 != bl) break block31;
                            }
                            catch (class_151 class_1518) {
                                throw InventoryMove.e("k", (Object)class_1518, (long)2869717259148674504L, (long)l);
                            }
                            object2 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)2876127063128114782L, (long)l), (long)2869911653169054217L, (long)l), (long)2864430637006852188L, (long)l), (int)InventoryMove.e("\u00c0", (Object)object4, (long)2871102176777175440L, (long)l), (long)2876855419939512103L, (long)l), (long)2872152625876607135L, (long)l), (Object)InventoryMove.e("\u00d5", (long)2872016010950007751L, (long)l), (long)2877424824822205858L, (long)l);
                            if (callSite == null) break block30;
                        }
                        catch (class_151 class_1519) {
                            throw InventoryMove.e("k", (Object)class_1519, (long)2869717259148674504L, (long)l);
                        }
                        if (object2) {
                        }
                        break block31;
                    }
                    catch (class_151 class_15110) {
                        throw InventoryMove.e("k", (Object)class_15110, (long)2869717259148674504L, (long)l);
                    }
                    return (3 & 4) != 0;
                }
                catch (class_151 class_15111) {
                    throw InventoryMove.e("k", (Object)class_15111, (long)2869717259148674504L, (long)l);
                }
            }
            bl = true;
            object2 = true;
        }
        return object2;
    }

    public InventoryMove() {
        super("InventoryMove", RusherhackImpl25.field83((String)((Object)InventoryMove.c("p", (int)5839, (long)(0x4E8C7C15387CCA13L ^ l)))), (ModuleCategory)((Object)InventoryMove.e("\u00d5", (long)-2721437605746657744L, (long)l)));
        long l = a ^ 0x793304F95F83L;
        InventoryMove module_E99F29 = this;
        InventoryMove.c("p", (int)27503, (long)(0xA2275EF0D5637B2L ^ l));
        InventoryMove module_E99F292 = this;
        module_E99F29.method29 = new EnumSetting<CallSite>((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)10628, (long)(0x32D60ED33C38F55FL ^ l)), (long)-2720349490658310016L, (long)l)), InventoryMove.e("\u00d5", (long)-2724080811672799281L, (long)l));
        InventoryMove module_E99F293 = this;
        module_E99F292.field522 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)22721, (long)(0x5253682096770412L ^ l)), (long)-2733724038177000075L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (4 ^ 5) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F294 = this;
        module_E99F29.field103 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)30055, (long)(0x6C270F427451A9BEL ^ l)), (long)-2720349490658310016L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (2 & 5) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F295 = this;
        module_E99F29.string16 = new NumberSetting<CallSite>((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)1058, (long)(0x1A4A4E0D32F5D8FDL ^ l)), (long)-2733724038177000075L, (long)l)), InventoryMove.e("k", (float)8.0f, (long)-2723305052223523004L, (long)l), InventoryMove.e("k", (float)1.0f, (long)-2723305052223523004L, (long)l), InventoryMove.e("k", (float)20.0f, (long)-2723305052223523004L, (long)l));
        InventoryMove module_E99F296 = this;
        module_E99F29.string98 = new NullSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)22863, (long)(0x59BBA1D16FCA859AL ^ l)), (long)-2720349490658310016L, (long)l)));
        InventoryMove module_E99F297 = this;
        module_E99F29.field234 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)2868, (long)(0x45444AFB9E02D7EAL ^ l)), (long)-2733724038177000075L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (2 ^ 3) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F298 = this;
        module_E99F29.field588 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)17726, (long)(0x2243DE2DE82319E9L ^ l)), (long)-2720349490658310016L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (boolean)(5 >> 2), (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F299 = this;
        module_E99F29.invoke48 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)17065, (long)(0x429944A3F5461E73L ^ l)), (long)-2733724038177000075L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (2 ^ 3) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F2910 = this;
        module_E99F29.field185 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)25179, (long)(0x61381F7309B13E8FL ^ l)), (long)-2720349490658310016L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (boolean)(5 >> 3), (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F2911 = this;
        module_E99F29.field122 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)7648, (long)(0x1F6E4AD4796B4136L ^ l)), (long)-2733724038177000075L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (2 ^ 3) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F2912 = this;
        module_E99F29.field380 = new BooleanSetting((String)((Object)InventoryMove.e("k", (Object)InventoryMove.c("p", (int)20310, (long)(0xABAE6A99DE6138EL ^ l)), (long)-2720349490658310016L, (long)l)), (Boolean)((Object)InventoryMove.e("k", (3 & 4) != 0, (long)-2720778573944862561L, (long)l)));
        InventoryMove module_E99F2913 = this;
        module_E99F29.invoke127 = new ArrayDeque<class_2813>();
        InventoryMove.e("K", (Object)module_E99F29, (long)InventoryMove.e("k", (long)-2734930206975185543L, (long)l), (long)-2722876754718689649L, (long)l);
        InventoryMove.e("\u00a3", (InventoryMove)module_E99F29, (long)-2723542226506030285L, (long)l);
        Setting[] settingArray = new Setting[InventoryMove.d("l", (int)26170, (long)(0x3BC695FC9E6EEAAFL ^ l))];
        settingArray[2 & 5] = InventoryMove.e("\u00de", (Object)this, (long)-2735332445514342980L, (long)l);
        settingArray[4 ^ 5] = InventoryMove.e("\u00de", (Object)this, (long)-2721047339369145166L, (long)l);
        settingArray[2] = InventoryMove.e("\u00de", (Object)this, (long)-2721513097516013463L, (long)l);
        settingArray[3] = InventoryMove.e("\u00de", (Object)this, (long)-2734030585316213786L, (long)l);
        settingArray[4] = InventoryMove.e("\u00de", (Object)this, (long)-2722754572576310158L, (long)l);
        settingArray[5] = InventoryMove.e("\u00de", (Object)this, (long)-2720574650015383340L, (long)l);
        InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-2724570987611435827L, (long)l), (Object)settingArray, (long)-2721503147698019722L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = InventoryMove.e("\u00de", (Object)this, (long)-2722411157288307186L, (long)l);
        settingArray2[3 >> 1] = InventoryMove.e("\u00de", (Object)this, (long)-2734840875353269338L, (long)l);
        InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)this, (long)-2724629799265112705L, (long)l), (Object)settingArray2, (long)-2721503147698019722L, (long)l);
        Setting[] settingArray3 = new Setting[3];
        settingArray3[3 & 4] = InventoryMove.e("\u00de", (Object)this, (long)-2735918345500330752L, (long)l);
        settingArray3[5 >> 2] = InventoryMove.e("\u00de", (Object)this, (long)-2724629799265112705L, (long)l);
        settingArray3[2] = InventoryMove.e("\u00de", (Object)this, (long)-2724570987611435827L, (long)l);
        InventoryMove.e("\u00c0", (Object)this, (Object)settingArray3, (long)-2723244927321876907L, (long)l);
    }

    @Subscribe
    private void field99(EventRender3D object) {
        long l;
        block45: {
            double d;
            double d2;
            block44: {
                Object object2;
                block43: {
                    CallSite callSite;
                    block41: {
                        double d3;
                        block42: {
                            block39: {
                                block40: {
                                    block37: {
                                        block38: {
                                            block35: {
                                                block36: {
                                                    Object object3;
                                                    block34: {
                                                        Object object4;
                                                        block31: {
                                                            block32: {
                                                                CallSite callSite2;
                                                                block33: {
                                                                    l = a ^ 0xFFB4BE763A0L;
                                                                    callSite = InventoryMove.e("k", (long)-1861144054060750684L, (long)l);
                                                                    InventoryMove module_E99F29 = object3;
                                                                    object3 = object;
                                                                    object = module_E99F29;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        object4 = object;
                                                                                        if (callSite == null) break block31;
                                                                                        if (InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object4, (long)-1868046709217177252L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1865649990583319094L, (long)l) == false) break block32;
                                                                                    }
                                                                                    catch (class_151 class_1512) {
                                                                                        throw InventoryMove.e("k", (Object)class_1512, (long)-1867765787403058161L, (long)l);
                                                                                    }
                                                                                    callSite2 = InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-1865761617348982227L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1865649990583319094L, (long)l);
                                                                                    if (callSite == null) break block33;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw InventoryMove.e("k", (Object)class_1513, (long)-1867765787403058161L, (long)l);
                                                                                }
                                                                                if (callSite2 != false) break block34;
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw InventoryMove.e("k", (Object)class_1514, (long)-1867765787403058161L, (long)l);
                                                                            }
                                                                            object4 = object;
                                                                            if (callSite != null) {
                                                                            }
                                                                            break block31;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw InventoryMove.e("k", (Object)class_1515, (long)-1867765787403058161L, (long)l);
                                                                        }
                                                                        callSite2 = InventoryMove.e("\u00c0", (Object)object4, (boolean)(3 >> 1), (long)-1860861316443473035L, (long)l);
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw InventoryMove.e("k", (Object)class_1516, (long)-1867765787403058161L, (long)l);
                                                                    }
                                                                }
                                                                if (callSite2 != false) break block34;
                                                            }
                                                            object4 = object;
                                                        }
                                                        InventoryMove.e("K", (Object)object4, (long)InventoryMove.e("k", (long)-1861985834180538022L, (long)l), (long)-1867567998545638740L, (long)l);
                                                        return;
                                                    }
                                                    object3 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00d5", (long)-1860802353309399143L, (long)l), (long)-1868672390891723345L, (long)l);
                                                    d2 = 0.0;
                                                    d = 0.0;
                                                    try {
                                                        object2 = InventoryMove.e("k", (Object)object3, (int)InventoryMove.d("l", (int)66, (long)(0x138C8D71FE1A30F6L ^ l)), (long)-1861014900233656380L, (long)l);
                                                        if (callSite == null) break block35;
                                                        if (object2 == false) break block36;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw InventoryMove.e("k", (Object)class_1517, (long)-1867765787403058161L, (long)l);
                                                    }
                                                    d -= (double)InventoryMove.e("\u00c0", (Object)((Float)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-1862077371821611131L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1868344446098270250L, (long)l);
                                                }
                                                object2 = InventoryMove.e("k", (Object)object3, (int)InventoryMove.d("l", (int)17347, (long)(0x6E3D917E906E7376L ^ l)), (long)-1861014900233656380L, (long)l);
                                            }
                                            try {
                                                if (callSite == null) break block37;
                                                if (object2 == false) break block38;
                                            }
                                            catch (class_151 class_1518) {
                                                throw InventoryMove.e("k", (Object)class_1518, (long)-1867765787403058161L, (long)l);
                                            }
                                            d += (double)InventoryMove.e("\u00c0", (Object)((Float)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-1862077371821611131L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1868344446098270250L, (long)l);
                                        }
                                        object2 = InventoryMove.e("k", (Object)object3, (int)InventoryMove.d("l", (int)23521, (long)(0x55D07AEA85C2EB56L ^ l)), (long)-1861014900233656380L, (long)l);
                                    }
                                    try {
                                        if (callSite == null) break block39;
                                        if (object2 == false) break block40;
                                    }
                                    catch (class_151 class_1519) {
                                        throw InventoryMove.e("k", (Object)class_1519, (long)-1867765787403058161L, (long)l);
                                    }
                                    d2 -= (double)InventoryMove.e("\u00c0", (Object)((Float)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-1862077371821611131L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1868344446098270250L, (long)l);
                                }
                                object2 = InventoryMove.e("k", (Object)object3, (int)InventoryMove.d("l", (int)20029, (long)(0x3DFD2CA13B4FFE8EL ^ l)), (long)-1861014900233656380L, (long)l);
                            }
                            try {
                                if (callSite == null) break block41;
                                if (object2 == false) break block42;
                            }
                            catch (class_151 class_15110) {
                                throw InventoryMove.e("k", (Object)class_15110, (long)-1867765787403058161L, (long)l);
                            }
                            d2 += (double)InventoryMove.e("\u00c0", (Object)((Float)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-1862077371821611131L, (long)l), (long)-1866350676332924458L, (long)l))), (long)-1868344446098270250L, (long)l);
                        }
                        object2 = (d3 = d - 0.0) == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    }
                    try {
                        try {
                            if (callSite == null) break block43;
                            if (object2 != false) break block44;
                        }
                        catch (class_151 class_15111) {
                            throw InventoryMove.e("k", (Object)class_15111, (long)-1867765787403058161L, (long)l);
                        }
                        double d4 = d2 - 0.0;
                        object2 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                    }
                    catch (class_151 class_15112) {
                        throw InventoryMove.e("k", (Object)class_15112, (long)-1867765787403058161L, (long)l);
                    }
                }
                if (object2 == false) break block45;
            }
            float f = (float)(InventoryMove.e("k", (long)-1861985834180538022L, (long)l) - InventoryMove.e("\u00de", (Object)object, (long)-1867567998545638740L, (long)l)) / 1000.0f;
            InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)-1860802353309399143L, (long)l), (long)-1867607101811031090L, (long)l), (double)(d2 * 100.0 * (double)f), (double)(d * 100.0 * (double)f), (long)-1867726220116175648L, (long)l);
        }
        InventoryMove.e("K", (Object)object, (long)InventoryMove.e("k", (long)-1861985834180538022L, (long)l), (long)-1867567998545638740L, (long)l);
    }

    private void invoke70() {
        long l = a ^ 0xC6F1F169A96L;
        InventoryMove module_E99F29 = this;
        try {
            while (InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)2244427444891395153L, (long)l), (long)2245159721875137013L, (long)l) == false) {
                InventoryMove.e("k", (Object)((class_2596)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)this, (long)2244427444891395153L, (long)l), (long)2244657454557202215L, (long)l))), (long)2241853106486893297L, (long)l);
                module_E99F29 = this;
            }
        }
        catch (class_151 class_1512) {
            throw InventoryMove.e("k", (Object)class_1512, (long)2243460558395768121L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean field403(boolean bl) {
        Object object;
        InventoryMove module_E99F29;
        long l;
        block50: {
            CallSite callSite;
            block48: {
                block49: {
                    block46: {
                        block47: {
                            block44: {
                                block45: {
                                    block42: {
                                        block43: {
                                            block40: {
                                                block41: {
                                                    block38: {
                                                        Object object2;
                                                        block37: {
                                                            l = a ^ 0x70E9A5082584L;
                                                            callSite = InventoryMove.e("k", (long)-6913135082369732992L, (long)l);
                                                            module_E99F29 = this;
                                                            object2 = this = InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)-6914884647630995011L, (long)l), (long)-6903230090580925300L, (long)l);
                                                            try {
                                                                if (callSite == null) break block37;
                                                                if (object2 == null) return false;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw InventoryMove.e("k", (Object)class_1512, (long)-6903978666056105429L, (long)l);
                                                            }
                                                            object2 = this;
                                                        }
                                                        try {
                                                            try {
                                                                object = object2 instanceof class_408;
                                                                if (callSite == null) break block38;
                                                                if (object) {
                                                                    return false;
                                                                }
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw InventoryMove.e("k", (Object)class_1513, (long)-6903978666056105429L, (long)l);
                                                            }
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw InventoryMove.e("k", (Object)class_1514, (long)-6903978666056105429L, (long)l);
                                                        }
                                                        object = bl;
                                                    }
                                                    try {
                                                        if (callSite == null) break block40;
                                                        if (!object) break block41;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw InventoryMove.e("k", (Object)class_1515, (long)-6903978666056105429L, (long)l);
                                                    }
                                                    CallSite callSite2 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00c0", (Object)this, (long)-6902771814205641370L, (long)l), (long)-6899566495814525196L, (long)l);
                                                    block32: while (InventoryMove.e("\u00c0", (Object)callSite2, (long)-6903272649130279520L, (long)l) != false) {
                                                        boolean bl2;
                                                        class_364 class_3642 = (class_364)((Object)InventoryMove.e("\u00c0", (Object)callSite2, (long)-6903549748901633560L, (long)l));
                                                        Object object3 = class_3642 instanceof class_342;
                                                        do {
                                                            if (callSite != null) {
                                                                if (!object3) continue block32;
                                                                object3 = InventoryMove.e("\u00c0", (Object)((class_342)class_3642), (long)-6913700094955727828L, (long)l);
                                                            }
                                                            if (!object3) continue block32;
                                                            bl2 = 3 >> 2;
                                                        } while (callSite == null);
                                                        return bl2;
                                                    }
                                                    try {
                                                        try {
                                                            object = InventoryMove.e("\u00d5", (long)-6901390709355544203L, (long)l);
                                                            if (callSite == null) break block40;
                                                            if (object) {
                                                                return (2 & 5) != 0;
                                                            }
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw InventoryMove.e("k", (Object)class_1516, (long)-6903978666056105429L, (long)l);
                                                        }
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw InventoryMove.e("k", (Object)class_1517, (long)-6903978666056105429L, (long)l);
                                                    }
                                                }
                                                object = this instanceof class_465;
                                            }
                                            try {
                                                try {
                                                    if (callSite == null) break block42;
                                                    if (!object) break block43;
                                                    return (boolean)InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6913820955891128389L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
                                                }
                                                catch (class_151 class_1518) {
                                                    throw InventoryMove.e("k", (Object)class_1518, (long)-6903978666056105429L, (long)l);
                                                }
                                            }
                                            catch (class_151 class_1519) {
                                                throw InventoryMove.e("k", (Object)class_1519, (long)-6903978666056105429L, (long)l);
                                            }
                                        }
                                        object = this instanceof RusherhackImpl39;
                                    }
                                    try {
                                        try {
                                            if (callSite == null) break block44;
                                            if (!object) break block45;
                                            return (boolean)InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6900662492728383819L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
                                        }
                                        catch (class_151 class_15110) {
                                            throw InventoryMove.e("k", (Object)class_15110, (long)-6903978666056105429L, (long)l);
                                        }
                                    }
                                    catch (class_151 class_15111) {
                                        throw InventoryMove.e("k", (Object)class_15111, (long)-6903978666056105429L, (long)l);
                                    }
                                }
                                object = this instanceof RusherhackImpl54;
                            }
                            try {
                                try {
                                    if (callSite == null) break block46;
                                    if (!object) break block47;
                                    return (boolean)InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6900579388382948754L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
                                }
                                catch (class_151 class_15112) {
                                    throw InventoryMove.e("k", (Object)class_15112, (long)-6903978666056105429L, (long)l);
                                }
                            }
                            catch (class_151 class_15113) {
                                throw InventoryMove.e("k", (Object)class_15113, (long)-6903978666056105429L, (long)l);
                            }
                        }
                        object = this instanceof RusherhackImpl3;
                    }
                    try {
                        try {
                            if (callSite == null) break block48;
                            if (!object) break block49;
                            return (boolean)InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6914770964247150111L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
                        }
                        catch (class_151 class_15114) {
                            throw InventoryMove.e("k", (Object)class_15114, (long)-6903978666056105429L, (long)l);
                        }
                    }
                    catch (class_151 class_15115) {
                        throw InventoryMove.e("k", (Object)class_15115, (long)-6903978666056105429L, (long)l);
                    }
                }
                object = this instanceof class_433;
            }
            try {
                try {
                    if (callSite == null) return object;
                    if (!object) break block50;
                    return (boolean)InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6903493766092044683L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
                }
                catch (class_151 class_15116) {
                    throw InventoryMove.e("k", (Object)class_15116, (long)-6903978666056105429L, (long)l);
                }
            }
            catch (class_151 class_15117) {
                throw InventoryMove.e("k", (Object)class_15117, (long)-6903978666056105429L, (long)l);
            }
        }
        object = InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)module_E99F29, (long)-6901315493868078381L, (long)l), (long)-6900327304317962254L, (long)l))), (long)-6899622221501873170L, (long)l);
        return object;
    }

    @Subscribe
    private void field395(EventPacket$Receive eventPacket$Receive) {
        block13: {
            long l = a ^ 0xE9B03865FB6L;
            CallSite callSite = InventoryMove.e("k", (long)-2720769870831430478L, (long)l);
            Object object = this;
            if (InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)object, (long)-2720904892103953099L, (long)l), (long)-2733858065446302272L, (long)l) == InventoryMove.e("\u00d5", (long)-2736102493737453574L, (long)l)) {
                CallSite callSite2;
                block14: {
                    Object object2;
                    block12: {
                        object2 = this = InventoryMove.e("\u00c0", (Object)eventPacket$Receive, (long)-2734746599415781840L, (long)l);
                        try {
                            try {
                                if (callSite == null) break block12;
                                if (!(object2 instanceof class_2645)) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryMove.e("k", (Object)class_1512, (long)-2737522777034082279L, (long)l);
                            }
                            object2 = this;
                        }
                        catch (class_151 class_1513) {
                            throw InventoryMove.e("k", (Object)class_1513, (long)-2737522777034082279L, (long)l);
                        }
                    }
                    class_2645 class_26452 = (class_2645)object2;
                    try {
                        try {
                            callSite2 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)-2721551321472074865L, (long)l), (long)-2737365742852784168L, (long)l), (long)-2720964213388658785L, (long)l);
                            if (callSite == null) break block14;
                            if (callSite2 != false) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw InventoryMove.e("k", (Object)class_1514, (long)-2737522777034082279L, (long)l);
                        }
                        callSite2 = InventoryMove.e("\u00c0", (Object)class_26452, (long)-2734699620867827434L, (long)l);
                    }
                    catch (class_151 class_1515) {
                        throw InventoryMove.e("k", (Object)class_1515, (long)-2737522777034082279L, (long)l);
                    }
                }
                try {
                    if (callSite2 == false) {
                        InventoryMove.e("\u00c0", (Object)eventPacket$Receive, (boolean)(3 >> 1), (long)-2735196360775500271L, (long)l);
                        InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)-2721551321472074865L, (long)l), (long)-2737365742852784168L, (long)l), (long)-2733239320868491891L, (long)l), (Object)InventoryMove.e("\u00de", (Object)InventoryMove.e("\u00d5", (long)-2721551321472074865L, (long)l), (long)-2737365742852784168L, (long)l), (long)-2722289700527433904L, (long)l);
                    }
                }
                catch (class_151 class_1516) {
                    throw InventoryMove.e("k", (Object)class_1516, (long)-2737522777034082279L, (long)l);
                }
            }
        }
    }

    public void method29(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = a ^ 0x6843EEF2DC5BL;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable3;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        try {
            if (InventoryMove.e("\u00c0", (Object)((Boolean)((Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00de", callbackInfoReturnable, (long)6478492741688913575L, (long)l), (long)6476743930452381229L, (long)l))), (long)6476324214927768113L, (long)l) != false) {
                CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable3;
                InventoryMove.e("\u00c0", callbackInfoReturnable4, (Object)InventoryMove.e("k", (boolean)(3 >> 2), (long)6477807104203574087L, (long)l), (long)6479438104359948027L, (long)l);
                InventoryMove.e("\u00c0", callbackInfoReturnable4, (long)6476868065218930544L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw InventoryMove.e("k", (Object)class_1512, (long)6480463608477334516L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe(stage=Stage.PRE)
    private void field38(EventUpdate object) {
        long l = a ^ 0x68D60D771B97L;
        CallSite callSite = InventoryMove.e("k", (long)-7053617253837664109L, (long)l);
        InventoryMove module_E99F29 = object2;
        Object object2 = object;
        object = module_E99F29;
        if (InventoryMove.e("\u00c0", (Object)object, (2 ^ 3) != 0, (long)-7053900008645557438L, (long)l) != false) {
            Object object3 = object2 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00d5", (long)-7051298362039173792L, (long)l), (long)-7049038398912798489L, (long)l);
            while (InventoryMove.e("\u00c0", (Object)object3, (long)-7052146469447121997L, (long)l) != false) {
                class_304 class_3042;
                block14: {
                    class_304 class_3043;
                    block15: {
                        class_3042 = (class_304)((Object)InventoryMove.e("\u00c0", (Object)object2, (long)-7051878165013848069L, (long)l));
                        try {
                            try {
                                if (callSite == null) break block14;
                                if (InventoryMove.e("\u00c0", (Object)class_3042, (long)-7054136785012527308L, (long)l) == false) break block15;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryMove.e("k", (Object)class_1512, (long)-7051726875300266952L, (long)l);
                            }
                            object3 = object2;
                            continue;
                        }
                        catch (class_151 class_1513) {
                            throw InventoryMove.e("k", (Object)class_1513, (long)-7051726875300266952L, (long)l);
                        }
                    }
                    class_3042 = class_3043;
                }
                CallSite callSite2 = InventoryMove.e("\u00c0", (Object)((IMixinKeyMapping)((Object)class_3042)), (long)-7048186145862589472L, (long)l);
                object3 = object2;
                CallSite callSite3 = callSite2;
                InventoryMove.e("k", (Object)callSite3, (boolean)InventoryMove.e("k", (Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00d5", (long)-7054188207866888274L, (long)l), (long)-7050874013089669736L, (long)l), (int)InventoryMove.e("\u00c0", (Object)callSite3, (long)-7051121994918475060L, (long)l), (long)-7053974144281649165L, (long)l), (long)-7052428088837303467L, (long)l);
            }
            return;
        }
        object2 = InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00d5", (long)-7051298362039173792L, (long)l), (long)-7049038398912798489L, (long)l);
        while (true) {
            block18: {
                class_304 class_3044;
                block16: {
                    class_304 class_3045;
                    block17: {
                        Object object4 = object2;
                        while (InventoryMove.e("\u00c0", (Object)object4, (long)-7052146469447121997L, (long)l) != false) {
                            class_3044 = (class_304)((Object)InventoryMove.e("\u00c0", (Object)object2, (long)-7051878165013848069L, (long)l));
                            try {
                                try {
                                    if (callSite == null) break block16;
                                    if (InventoryMove.e("\u00c0", (Object)class_3044, (long)-7054136785012527308L, (long)l) == false) break block17;
                                }
                                catch (class_151 class_1514) {
                                    throw InventoryMove.e("k", (Object)class_1514, (long)-7051726875300266952L, (long)l);
                                }
                                object4 = object2;
                            }
                            catch (class_151 class_1515) {
                                throw InventoryMove.e("k", (Object)class_1515, (long)-7051726875300266952L, (long)l);
                            }
                        }
                        return;
                    }
                    class_3044 = class_3045;
                }
                CallSite callSite4 = InventoryMove.e("\u00c0", (Object)((IMixinKeyMapping)((Object)class_3044)), (long)-7048186145862589472L, (long)l);
                try {
                    if (callSite == null) break block18;
                    if (InventoryMove.e("k", (Object)InventoryMove.e("\u00c0", (Object)InventoryMove.e("\u00d5", (long)-7054188207866888274L, (long)l), (long)-7050874013089669736L, (long)l), (int)InventoryMove.e("\u00c0", (Object)callSite4, (long)-7051121994918475060L, (long)l), (long)-7053974144281649165L, (long)l) != false) continue;
                }
                catch (class_151 class_1516) {
                    throw InventoryMove.e("k", (Object)class_1516, (long)-7051726875300266952L, (long)l);
                }
                InventoryMove.e("k", (Object)callSite4, (3 ^ 3) != 0, (long)-7052428088837303467L, (long)l);
            }
            if (callSite == null) return;
        }
    }

    @Subscribe
    private void field439(EventCancellableImpl20 object) {
        long l = a ^ 0x3CAE558CD667L;
        InventoryMove module_E99F29 = object2;
        Object object2 = object;
        object = module_E99F29;
        InventoryMove.e("\u00c0", (Object)object, (long)6041281083442154447L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6F4;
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
                throw new RuntimeException("org/rusherhack/client/impl/InventoryMove", exception);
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
            InventoryMove.c[n2] = InventoryMove.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = InventoryMove.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/InventoryMove" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56BF;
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
                throw new RuntimeException("org/rusherhack/client/impl/InventoryMove", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InventoryMove.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = InventoryMove.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/InventoryMove" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 53;
            case 1 -> 11;
            case 2 -> 27;
            case 3 -> 19;
            case 4 -> 54;
            case 5 -> 38;
            case 6 -> 5;
            case 7 -> 23;
            case 8 -> 24;
            case 9 -> 43;
            case 10 -> 39;
            case 11 -> 42;
            case 12 -> 6;
            case 13 -> 33;
            case 14 -> 62;
            case 15 -> 22;
            case 16 -> 15;
            case 17 -> 7;
            case 18 -> 31;
            case 19 -> 32;
            case 20 -> 48;
            case 21 -> 59;
            case 22 -> 36;
            case 23 -> 8;
            case 24 -> 55;
            case 25 -> 13;
            case 26 -> 14;
            case 27 -> 3;
            case 28 -> 25;
            case 29 -> 35;
            case 30 -> 12;
            case 31 -> 47;
            case 32 -> 50;
            case 33 -> 16;
            case 34 -> 4;
            case 35 -> 29;
            case 36 -> 61;
            case 37 -> 28;
            case 38 -> 17;
            case 39 -> 44;
            case 40 -> 63;
            case 41 -> 45;
            case 42 -> 20;
            case 43 -> 10;
            case 44 -> 51;
            case 45 -> 56;
            case 46 -> 30;
            case 47 -> 60;
            case 48 -> 9;
            case 49 -> 34;
            case 50 -> 41;
            case 51 -> 40;
            case 52 -> 37;
            case 53 -> 18;
            case 54 -> 1;
            case 55 -> 58;
            case 56 -> 21;
            case 57 -> 26;
            case 58 -> 46;
            case 59 -> 52;
            case 60 -> 49;
            case 61 -> 57;
            case 62 -> 2;
            default -> 0;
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
        InventoryMove.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "=R0Opv!H2\u0013jb1Ky\u0002nj7N#Okn\"Ly\u04b8";
        objectArray[1] = "\n\u0013<SKn\u0016\t>\u000fQz\u0006\nu\u001eVi\u0000O(\u0018Mo\f\u000f<S{t\n\r>\u001cWH\u0000\u0015/\u0014W|";
        objectArray[2] = "#LZ7h\n#LMkd\u00059\u0007Mud\u0010>v\u001f,4";
        objectArray[3] = "\u0017\"*zC\u0014\u000b8(&Y\u0000\u001b;c7^\u0013\u001d~>1E\u0015\u0011>*zb\u0004\f$$:V";
        objectArray[4] = "H4\u0017KyRC;\u0006\u0004\u0018\\H0\u0002^";
        objectArray[5] = "=}\u001bT'3=a\u001b\u001f$,%j\u000e\u001f0m3|\u0011T9**f\u0012T=-8j\u001f\u000e=,<!\u001f\u001b8/0n\u001f\u0011z\u00003c\u0010\u00185 9F\u0012\u001c;\u00117{\t\b:\"0c\u0019";
        objectArray[6] = Void.TYPE;
        InventoryMove.k[6] = "java/lang/Void";
        objectArray[7] = "~zE0C.uuT\u007f/-{wV0\u0003";
        objectArray[8] = Boolean.TYPE;
        InventoryMove.k[8] = "java/lang/Boolean";
        objectArray[9] = "IV9Y<QW^#\u0016CQFB*";
        objectArray[10] = "pOXkAwlUZ7[c|V\u0011&_kzSKkZooQ\u0011\u03ad";
        objectArray[11] = "\u001e8WO;/\u001e8@\u00137 \u0004s@\r75\u0003\u0002\u0011Top";
        objectArray[12] = "wV4^(2wV#\u0002$=m\u001d#\u001c$(jlwDs";
        objectArray[13] = "RQ\n\u0012\u0013dRQ\u001dN\u001fkH\u001a\u001dP\u001f~OkO\u000bN>";
        objectArray[14] = "\u001chka@\r\u001ch|=L\u0002\u0006#|#L\u0017\u0001R,~\u001d";
        objectArray[15] = ".\u00147[\u0015\u001f.\u0014 \u0007\u0019\u00104_ \u0019\u0019\u00053.qCLC";
        objectArray[16] = Integer.TYPE;
        InventoryMove.k[16] = "java/lang/Integer";
        objectArray[17] = "E<\u0019\u007fv\u0017Y&\u001b#l\u0003I%P2h\u000bO \n\u007fe\u0012C`\u001b'a\f^=P?a\u0016]!\f:*'\\+\u0010%T\u0003I%\u001b%";
        objectArray[18] = "Sf\u0002W64O|\u0000\u000b, _\u007fK\u001a+3Y:\u0016\u001c05Uz\u0002W\u0001/Iy6\u001c05Uz\u0002";
        objectArray[19] = "G5%{J\u0002[/''P\u0016K,l6T\u001eM)6{Q\u001aX+l\u0125";
        objectArray[20] = "\u0018viZC/1Ou@As+[eC\nb,Hc\u0006Wd7NoFC/\u0010_r\\Mo$\u0001";
        objectArray[21] = "`o0:B\"|u2fX6lvyw\\>js#:Y:\u007fqy\u0239";
        objectArray[22] = "\n\u0012>\bOQ\u0016\b<TUE\u0006\u000bwERV\u0000N<PXJ\u0011N-_MAK%/CSP&\u00017EXH\t\u0001;JX";
        objectArray[23] = "_]?\u0002McCG=^WwSDvOS\u007fUA,\u0002^fY\u0001\u001f@PtQC+";
        objectArray[24] = "Nz\u0011\u001d`5Nz\u0006Al:T1\u0006_l/S@T\u00058k";
        objectArray[25] = "Jr+H~hJr<\u0014rgP9<\nrrWHlV'";
        objectArray[26] = "cVCj]ecVT6Qjy\u001dT(Q\u007f~l\u0004r\u00079)P[%C\u007fR\u0000\u0007r";
        objectArray[27] = "W8K`@%I0Q/\"9N-";
        objectArray[28] = "v)\u0001\\.%j3\u0003\u000041z0H\u001109|5\u0012\\= pu\u0007\u0011?5j(\t\u0000/~z7\u000f\u00172$7\u0012+\u001b$9w\u0010\u0003\u000b\u00111i+\u000f\u001c;";
        objectArray[29] = "^.V`N\u0012@&L/)\u0013Q=Au\u000f\u0015";
        objectArray[30] = "aidE\u0001Iais\u0019\rF{\"s\u0007\rS|S#][\u0015";
        objectArray[31] = "&\u0011-\u0007o\u0000&\u0011:[c\u000f<Z:Ec\u001a;+h\u00196X";
        objectArray[32] = "E.S\u000fB|N!B@*|@.Q";
        objectArray[33] = Float.TYPE;
        InventoryMove.k[33] = "java/lang/Float";
        objectArray[34] = ")av54w\u0000Xj/6+\u001aLz,}:\u001d_|i <\u0006Yp)4w!Hm3:7\u0015\u0016";
        objectArray[35] = "KaYC[\u0011W{[\u001fA\u0005Gx\u0010\u000eF\u0016A=M\b]\u0010M}YCg\u0011H\u007fm\b]\u0010M}Y";
        objectArray[36] = "c*\u0011~^.\u007f0\u0013\"D:o3X3@2i6\u0002~M+ev\u00105M/y*\u0013~A4h-\u001a5\u0002\u0016c<\u0003<I\u0018m,\u00137C)u";
        objectArray[37] = "$8\u0006QNs/7\u0017\u001e3f=-\u0015]";
        objectArray[38] = Long.TYPE;
        InventoryMove.k[38] = "java/lang/Long";
        objectArray[39] = ".0<F\u0005d2*>\u001a\u001fp\")u\u000b\u0018c$l(\r\u0003e(,<F9d, >\u001a$t562\u0006\u0010";
        objectArray[40] = "\u001f\u001c+%R\u007f\u0003\u0006)yHk\u0013\u0005bhLc\u0015\u00008%Az\u0019@*nA~\u0005\u001c)%Me\u0014\u001b n\u000eG\u001f\n9gE";
        objectArray[41] = "a$SY(RH\u001dOC*\u000eR\t_@a\u001fU\u001aY\u0005<\u0019N\u001cUE(Ri\rH_&\u0012]S";
        objectArray[42] = "Z_\u001b\u001ck\u0003FE\u0019@q\u0017VFRQv\u0004P\u0003\u001f]t\u001bTC\u0018\u001cx\u0004RX\u0011Ww\u0002\u001b~\b@p\u0018Rn\u001dBm\u0003GH";
        objectArray[43] = "\u0016\u007f\rteu\u001dp\u001c;\u0018m\u000ew\u0015r";
        objectArray[44] = "1ge3z\b-}go`\u001c=~,~d\u0014;{v3a\u0010.y,\u0161";
        objectArray[45] = Double.TYPE;
        InventoryMove.k[45] = "java/lang/Double";
        objectArray[46] = "]\u00131S\u00018]\u0013&\u000f\r7GX&\u0011\r\"@)wEXi\u0017\u0015)\u001c\u001f\"lD}IU";
        objectArray[47] = "E5YfX\fE5N:T\u0003_~N$T\u0016X\u000f\u001b{\u0001";
        objectArray[48] = "F\u000b\u001fB\u0013#Z\u0011\u001d\u001e\t7J\u0012V\u000f\r?L\u0017\fB\u0000&@W\u000b\u0015\u0012\"L\u0014V%23[\u000f\u001d\u001e2\"H\r\u001d";
        objectArray[49] = "Zb\u007fZ\"tZbh\u0006.{@)h\u0018.nGX9L~.";
        objectArray[50] = "0/uW%L,5w\u000b?X<6<\u001a;P:3fW6I6s@\f$Q:/Z\u00184R\u001e\r[";
        objectArray[51] = "Nx!;eKNx6giDT36yiQSBf$=";
        objectArray[52] = Byte.TYPE;
        InventoryMove.k[52] = "java/lang/Byte";
        objectArray[53] = "a+.*:\fa+9v6\u0003{`9h6\u0016|\u0011k3n\\";
        objectArray[54] = "#LvuI^#La)EQ9\u0007a7ED>v4c\u0012\u0005";
        objectArray[55] = Short.TYPE;
        InventoryMove.k[55] = "java/lang/Short";
        objectArray[56] = "*\u0003\u0005\u0018AN*\u0003\u0012DMA0H\u0012ZMT79@\u0006\u0015\u0014|";
        objectArray[57] = "~\b.lQ\f~\b90]\u0003dC9.]\u0016c2ku\rV";
        objectArray[58] = "/OavxC/Ov*tL5\u0004v4tY2u$o&\u001f";
        objectArray[59] = "\"!8W\u0011Z\"!/\u000b\u001dU8j/\u0015\u001d@?\u001b\u007fMD\n";
        objectArray[60] = "n\re};\u0001r\u0017g!!\u0015b\u0014,0%\u001dd\u0011v} \u0019q\u0013,\u026d";
        objectArray[61] = "\u0016@{\u0017G8\u0016@lKK7\f\u000blUK\"\u000bz<\r\u0018";
        objectArray[62] = "Yh\u0001j\u000f\u0003Yh\u00166\u0003\fC#\u0016(\u0003\u0019DRAwU";
        objectArray[63] = "E\\1\f~\u0016\u0007\u0007>_B\b\u0014S*_\u0015YH\u0007t3s\u000f\u000eD~X-\tLR";
        objectArray[64] = "\u001bsPoaL\u0010&TT\u027f'S.\u000f*(\u0018@ ]";
        objectArray[65] = "CeYm\u007f\r\u0007wD>E[\u0015`x!/i\u0014p_=#]\u0002\fX2!\u0002G<Ga%Ty0CfzTG1C282";
        objectArray[66] = "\u001d^\u0001-DQ\u0004\u0002@/-%\"c4W`&9=\u0001qU_\f\f\u0018-\u0014]";
        objectArray[67] = "e\u001aT`!\u001c{\u0000\u001ffBIj\u001blm3&fZVj{\u001a=\u0018\u0016=B";
        objectArray[68] = "\u001d\"\u0015_6\u0004Y0\b\f\fTJ71\u0007hFJKTPuA\u001a0\u0010\b~W'";
        objectArray[69] = "\tt\u0003T.+C<\u0012OJ+[c\u0017[.@\u000eeF\t,~\u000fe\u0012KJ";
        objectArray[70] = "\u001e\bg?om\u0001\n}&\u0013:\u0000Zc:Dm[\u00067k\u0013+^Wn**4\\Mw";
        objectArray[71] = "Q~]CHW_vX\u001e3RG+B-\b\t\u001cs:C\u000bAL<KBVRL*:";
        objectArray[72] = "tu`R\u000f\u0014}|j_f\u001dplq\b\n/&.(SVxwz`\u0003\u0001\tl`!\u0006f";
        objectArray[73] = "t\u0007\u001aP:\u0010z\t\u0012\u001eA\u0018r\u0016 \u0006*\u0014r\u0016x_z\u0006a\u0012\u001d\u000eq\u0017zj";
        objectArray[74] = "bPNo@\u0017 \u000bA<|\u0002?NQ7\u00100h\u000e\u0001jLgl\u000bA;\u0007\f1I\\*|";
        objectArray[75] = "\u0005w\u0001?\t\u0019\u000b\u007f\u0004br\u001c\u0013\"\u001eQIGHwf?IN\u0004&\fk\u0000O\u000b+f";
        objectArray[76] = "\u0005qHFrl\u000e$L}\u0101\u0007M,\u0017\u0003;8^\"E";
        objectArray[77] = "t\fZ0\u001bMj\u000b\u00181 Ig\u001fB'w\u001e6L\u0019K@G=\u0014H-MF}\u0012";
        objectArray[78] = "`?`w#a?x4h\u0012w:d;g{{\u0003j;w\u007f\u001dc:/aiv>x2p\u0012";
        objectArray[79] = "D\u0011N6!\u0013I\u001fK;GCZMU.;E\\ L.;RCX]-7\u0019&";
        objectArray[80] = "\u001fN2)\u000f\t\u001f\u00030e\u0002xH\u0012=?\u0004/\u001bOjjTx\u001fJ\"2\u000bEH\u001350\u0016";
        objectArray[81] = "HW\u0018`\u001a\u0013W\u0006Z2}_4\u0017\u001a0M\u0002\u0004\u000b]>\u0007sH\u0016\u0006a\fCTQ\b+}";
        objectArray[82] = "\u0013U}:c'VW{o3\u001cO\u0004g6=p}V%ie\u001c\u0013P =gz\u0013\u0010g'f\u001c";
        objectArray[83] = "l*\u0004OOB2{\u0000O&\u0006ogvG@\u0016o\u007fYCJ}<\"ME]\u0016a`PT&Ab!\u0002H\u0018@bu@.";
        objectArray[84] = "\u0000`lX\u0004YF k\f?\f\u0012li\u0006S>B*6Q\u0000iO+x\u001fG\f\u001e i\u0004?U\u001f*6\u0007\u0001T\u001f~ta";
        objectArray[85] = "\\.f<I:\u0004* $[^\u01e6\u0010elG5\u001e{8.Z$";
        objectArray[86] = "\u007fm4uF#t80N\u03c8H70k0\u000fw$>9";
        objectArray[87] = "?g3)\u0019&}<<z%3by,qI\u00012;v*%h6u'mN5th6\u0016";
        objectArray[88] = "\u0015!6\u0005kRW#?M[HP\r+\r'X+~w\u00050R@#5\u0018!)";
        objectArray[89] = "\\\n<1U3\u001eQ3bi&\u0001\u0014#i\u0005\u0014VSx4PC\u0012\u0003r2\u0005(\u0012\u0013-ji";
        objectArray[90] = "eLHE\u0018\u0005{K\nD#\u0001v_PRtV&\n\u000f>C\u000f,TZXN\u000elR";
        objectArray[91] = "3]e/Nrl\u001a10\u007fpg\u0005'?8`\u000e_c\"\u0014ue\u0002!?\u0005\u000e3]e/Nrl\u001a10\u007f";
        objectArray[92] = "~|(rLx>*1r=)uK+dL%tH7w\\.rr)b=v7c$vV+u~5\r";
        objectArray[93] = "gcBxL4ikG%71q6]\u0016\fj*o%x\r=-\"K{J;/#%";
        objectArray[94] = "\u001f\u0010m?};KYl0pQHJ9+p\u0006\u001b\u001bmp\"Q\u001f\u0010m?};KYl0p";
        objectArray[95] = "\rN9;Kd\u0006\u001b=\u0000\u0566\u000fE\u0013f~\u00020V\u001d4";
        objectArray[96] = "*g\u0010#7*qa\u0006{\"\u0012}=\u000fy5E,cS%Y+(.\\sap.8\u0004f";
        objectArray[97] = "\u000b/mT+;Wj-\u0012h\u0007W}/\t0ke*nRf92rb\b&a\u0003\u007fl\r+\u0007";
        objectArray[98] = "|k\u0017\u0016\u001a36#\u0006\r~#*f2\u0019\u0002%=|6\u001d\u001a%*\u001aSJ\u0007\"za\u0017\u0012\f4G&\bNA>y'\b\u001a\u0003X";
        objectArray[99] = "\u000b\r\u007f0.\fI\u000fvx\u001e\u000fR\bc@%IL\u0016:;a\u0011G\u0000\u0007";
        objectArray[100] = "\u0013z\u0004`@\t\u0012f\u0006p9t3\\/Ucs;\u0003\u0015cEH\u00078\u0014\u007fGX";
        objectArray[101] = "A<w\u0013gENrp\u0006X\u001d\u001d?/\u00054/JyqRcx\u0014</Rh\u0002\u0002z*\u0018X";
        objectArray[102] = "c/y'\u0010\u0013hz}\u001c\u0297xn~##NFo~wa(";
        objectArray[103] = "\u0005N\u0016%N\u0010GL\u001fm~\u0002WCnn@\u0012A\u0012\u0015*\u0018\u0019W/Pl\u000e\u0000@D\r.\u0013\u0011;";
        objectArray[104] = "8E\f\u000e}94\u001b^\t@%9E\u000b\f\u001e\"9_\u000fp&%`\u001e_\u001f1%,\u001ab";
        objectArray[105] = "\u0007b94+P\\ yc\u0012\t\u000b# 9~;_c|b\u0012\u0006\f.,9c\u001d\u0016o)^";
        objectArray[106] = ")icQ$I6kyHX\u001e7;gT\u000fIlg3\u0001X\u000fi6jDa\u0010k,s";
        objectArray[107] = "\u000eN\u0017'\tXL\u0015\u0018t5MSP\b\u007fY\u007f\u0004\u0017S!\n(@GY$YC@W\u0006|5";
        objectArray[108] = "=b\u0001XY,67\u0005c\u04daGu?^\u001d\u0010xf1\f";
        objectArray[109] = "\u0017<\u0014+MU\u001ci\u0010\u0010\u046f>Ag\u001ab\u0018[HjMa";
        objectArray[110] = "0_(\u0019B\b;\n,\"\u0560c?\u000f0RJ\u0018}\r9\u001a";
        objectArray[111] = "`a\rq\u0001)k4\tJ\u019bB3a\f;_s>o\t6";
        objectArray[112] = "\ra8\u000b\u000fa\u00064<0^\n\u0005)9RNg^6fI73E1:IZhZn!0";
        objectArray[113] = "x{\u001c\u0012-': \u0013A\u00119)t\u0007AFjy&]-/n8r\u0018Fr,%c";
        objectArray[114] = "V\u0018\u001c0\u0000\u0007YV\u001b%?T\u0006\n@-h\u0003X]\u0018A\u000fX\u0018X\u00181M\u0003\u0017\u000b";
        objectArray[115] = ".i3\u001dw>l2<NK+sw,E'\u0019#;s\u0018K0u:pN 0ee(\"5%/7 I55poL\u001e+t!mr\u001f+ c\u000b";
        objectArray[116] = "q\u0015Y]+\u001ep\t[MRBf\u0000DA;A\u001c\u0006OV>Bm\u001dU\u0017;%";
        objectArray[117] = ";to*.\n0!k\u0011\u04a5as5}m,\u0013z{mv";
        objectArray[118] = ",\u000e\u001f\u0001+w=\r\u0013JNi\"\u0017\u001fqu16\u001d^\n1i=\u000bc";
        objectArray[119] = "\u0006SB@\u0002\\\r\u0006F{\u016d7N\u000e\u001d\u0005K\b]\u0000O";
        objectArray[120] = "\u001e\u0006J4\t<\u0003NLke!\bXT \u00196\u001flX'\u0019:\u0003XN[\u001e5\u0001\u0007\u000bk\u0001f\u0005Q5g\u0005aZQ\u000bf\u00055\u00187";
        objectArray[121] = "$\n`xU7:\r\"yn37\u0019xo9dfH-\u0003\u000e=m\u0012re\u0003<-\u0014";
        objectArray[122] = "2*\\3b\u0010#)Px\u0007\b88f.w\u0014Q}\u00193l\u0013: [.}h";
        objectArray[123] = "\u001f0)agR\u0010~.tX\u0001O\"u|\u000fV\u0011r,\u0010aP\u0010rm,=\u0015P4.";
        objectArray[124] = "\u001eP8=\u00049\u0015\u0005<\u0006\u03d9R\u001eP8=\u00049\u0015\u0005<";
        objectArray[125] = "{EFJvNeB\u0004KMJhV^]\u001a\u001d9\u000b\u00031-D2]TW Er[";
        objectArray[126] = "=Y\u0019J\bP0XYLfS0EBK\nad\u0005\u001b\u0012fW`@H\u0015Z\f\"\u0000\u001f,X\u000f-RYG\u0005M0C\"\u0010\u0006\fb_\u001c\u0011\u0006X 9";
        objectArray[127] = " 8\u0006N\u00000,fTI=<,;\u0015]z,E9\u0006\r\u0001\u007f*.\u0006A\u0005B 8\u0006N\u00000,fTI=";
        objectArray[128] = "O\u0004\u001cxt,Q\u0003^yO(\\\u0017\u0004o\u0018\u007f\rK\\\u0003/&\u0006\u001c\u000ee\"'F\u001a";
        objectArray[129] = "7$R97k)#\u00108\fo$7J.[8tc\u0015Bla~<@$a`>:";
        objectArray[130] = "$\u000fW3\u001dx6\f\u0012n'p!\bQ=Ag\u0000\u0013N=bz8\u0016J+'b,\u0000WjUkb\u0010LP";
        objectArray[131] = "`!\u001cTA\u0018kt\u0018o\u0159s+!\u0019QAK,}\u0013T";
        objectArray[132] = "\u001a\u0003J[Y\u0012\u0011VN`\u0273yR^\u0015\u001e\u0010FAPG";
        objectArray[133] = "8\u0017P \u0005\u001d5\u0019U-cK4&\no\u001aVg]N7\u0011@Z\u001d\u000f(\u0019\u0011!YW#\u000f,a\u0018H+^W%@C=c\u0017d_Kl\u0018S<T]QX\u0012#\\\f*\u001cJ(J1j]U \u001bJ.\u0005^6&S`\u0002]<\u0017^n\u0007PZ";
        objectArray[134] = "zQ@*N2}\u0011O&BI&\u0002L$F%\u0014U\r\u007f\u001eqCQ\t4J2(\fK)[I";
        objectArray[135] = "F\u00021\u0001g\u0005FBv\u001bfc\u001aVv\n=\u000f(\u00003WeX\u007f\u00023\u00183\u0000BUj\u000f1\u001d\u007f\u00053\u001a1\u0018\u0014Xq\u0007 c";
        objectArray[136] = "B\u0007S_'\u0007\u0000\\\\\f\u001b\u0019\u0013\bH\fLLCY\u0010`d\u0007\u0017\\\u0017P\"G\u0010\b";
        objectArray[137] = "zh\u0007yr\u001783\b*N\u0002'v\u0018!\"0p1C\u007f~g4aIz\"\f4q\u0016\"N";
        objectArray[138] = "v\u000f4p5\u0010yA3e\nC&\u001dhm]\u0014yA4\u0001xS;\u000b7kfTy\n";
        objectArray[139] = "\u0005LO\u0018-yW\u001c\u0014\n_\u04e9:\u0010\u0012\n!k_A\u0019\u001b:\u0013\u0006@\u0013D9-\u0007@G\u0006_";
        objectArray[140] = "tj\u0013mvp\u007f?\u0017V\u0218\u001b.9\u0013o2#7&\ng";
        objectArray[141] = ";c\u0006\u001b\f&y8\tH03f}\u0019C\\\u000110D\u001c\fV58\tOK=hz\u0014^0";
        objectArray[142] = "E\u007fz[@\rG}'Dx\u00bc)~x[HI\u0019a+_\u001ew";
        objectArray[143] = "E\nzh\u0000L\u001b\f8~0B\u0019\u001fau\\pK]8+0M\u001e\u0012muAV\u0004Sh\u0012\t\u001b\u0012\u000f8)L\u0019\u0014Zh\u0012";
        objectArray[144] = "Jv\u0007\u000e\u0004TJdCOdXC`\u001b\u0013\bj\u0017!JD[=Jc\u001bDTG\\%\u001e\u000edWDm\u0017\u0013\u0015L^,\u0012tZ\u0004^w\u0000\u001f\u0007FCf{";
        objectArray[145] = "th\u0004lc\u007f\u007f=\u0000W\u0515\u00144i\u0003n z:a\u00063[*|)\u000f,0w>4\u001eW";
        objectArray[146] = "UbEnK]^7AU\u03986ZjU>\b]\u0007(H/s\b]#N.\u0018U\u001f>_U";
        objectArray[147] = "KbR2DM\tzF.\"\u010b6`A7\u0012S\u0006|\u00069X\"Ja]fS\u0012V&S,\"";
        objectArray[148] = "\u001f1\u007f]^p\u00119z\u0000%u\td`3\u001e.R?\u0018]\u001elPo \u0006\u0018z\bz\u0018";
        objectArray[149] = "9agWTg8j1\r3d<\u0010;I\u000bph-4\u0007\fe";
        objectArray[150] = "S\u0003\u001d{8i^\u0002]}Vj^\u001fFz:X\n_\u001f V1\n\u0013Mf=lH\u000e\\\u001d";
        objectArray[151] = "6\u0001TF:w=TP}\u01c5\u001c~\\\u000b\u0003s#mRY";
        objectArray[152] = "YW|\u0005<[\u0007Q>\u0013\fU\u0005Bg\u0018`gW\u00036B\f_\u0012O8\u001ej_\u0003\u0002y\u007f0PR\u0001aA1P\u0006C\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[153] = "\f\u0010o05!\u0004\u0006dwG5\u0010\nYd=$\u0010\fYu.&\u0010vrf %\fF209%}";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = InventoryMove.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                InventoryMove.j[n] = clazz = Class.forName(k[n]);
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
        Field field = InventoryMove.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = InventoryMove.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = InventoryMove.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = InventoryMove.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InventoryMove.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InventoryMove.o(clazz3, string2, clazz2)) != null) {
                    InventoryMove.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InventoryMove.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InventoryMove.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InventoryMove.D(323703121723753L, 0L);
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
        Method method = InventoryMove.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = InventoryMove.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = InventoryMove.C(l, l2);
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
                clazz3 = InventoryMove.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InventoryMove.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InventoryMove.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        InventoryMove.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InventoryMove.D(323703121723753L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InventoryMove.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InventoryMove.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InventoryMove.D(323703121723753L, 0L);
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
            if (c == '\u00de' || c == 'K' || c == '\u00d5' || c == '\u00a3') {
                field = InventoryMove.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = InventoryMove.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = InventoryMove.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/InventoryMove" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryMove.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InventoryMove.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(InventoryMove.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

