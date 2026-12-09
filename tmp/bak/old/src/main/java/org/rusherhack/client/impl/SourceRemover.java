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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2402;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$192;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.string33;
import org.rusherhack.client.impl.string54;
import org.rusherhack.client.field463;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class SourceRemover
extends ToggleableModule {
    private HashMap<class_2338, class_3965> field547;
    private final ColorSetting field288;
    private final BooleanSetting field541;
    private final BooleanSetting field363;
    private final BooleanSetting field538;
    private final EnumSetting<Rusherhack$192> string123;
    private final NumberSetting<Float> method34;
    private long field373;
    private class_3965 field177;
    private final BooleanSetting field206;
    private final BooleanSetting field203;
    private final Timer invoke138;
    private class_2338 field539;
    private final BooleanSetting string61;
    private final NumberSetting<Integer> string26;
    private final BooleanSetting invoke26;
    private final BooleanSetting invoke36;
    private final BooleanSetting invoke3;
    private final NumberSetting<Float> string114;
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

    public SourceRemover() {
        super("SourceRemover", "Fills water and lava sources with blocks", ModuleCategory.WORLD);
        block5: {
            Setting[] settingArray;
            SourceRemover module_76BBAF;
            long l;
            block4: {
                l = a ^ 0x256D7E6F65A0L;
                String[] stringArray = string33.field328();
                SourceRemover module_76BBAF2 = this;
                SourceRemover module_76BBAF3 = this;
                long unused0 = 0x23325C7C6A1F0FE3L ^ l;
                long unused1 = 0x4BF8DF82BD47190AL ^ l;
                SourceRemover module_76BBAF4 = this;
                long unused2 = 0x1C54429A53060EECL ^ l;
                module_76BBAF3.string123 = new EnumSetting<string54>("Priority", string54.LOWEST);
                SourceRemover module_76BBAF5 = this;
                long unused3 = 0x3211EB96D5F3874FL ^ l;
                module_76BBAF4.string114 = new NumberSetting<Float>("Range", Float.valueOf(4.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
                SourceRemover module_76BBAF6 = this;
                long unused4 = 0x36FF02C20865AA73L ^ l;
                module_76BBAF3.string26 = new NumberSetting<Integer>("Delay", 4 ^ 5, 3 >> 2, (int)20);
                SourceRemover module_76BBAF7 = this;
                long unused5 = 0x189C40B75AE808E5L ^ l;
                module_76BBAF3.field203 = new BooleanSetting("Rotate", 5 >> 2);
                SourceRemover module_76BBAF8 = this;
                long unused6 = 0x61DCF73DAB77A3C5L ^ l;
                module_76BBAF3.method34 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                SourceRemover module_76BBAF9 = this;
                long unused7 = 0x3466742A7376B46EL ^ l;
                module_76BBAF3.field206 = new BooleanSetting("Raytrace", (2 ^ 3) != 0);
                SourceRemover module_76BBAF10 = this;
                long unused8 = 0x3900A0102657B4CDL ^ l;
                module_76BBAF3.field541 = new BooleanSetting("o:N'_:x'N", (2 ^ 3) != 0);
                SourceRemover module_76BBAF11 = this;
                long unused9 = 0x5068AB39A9F985A6L ^ l;
                module_76BBAF3.invoke26 = new BooleanSetting("Swap", 5 >> 2);
                SourceRemover module_76BBAF12 = this;
                long unused10 = 0x18C0E803DBB3D7CDL ^ l;
                module_76BBAF3.string61 = new BooleanSetting("Water", 3 >> 1);
                SourceRemover module_76BBAF13 = this;
                long unused11 = 0x513E6BAD5CA33A03L ^ l;
                module_76BBAF3.field363 = new BooleanSetting("BubbleColumns", (3 & 5) != 0);
                SourceRemover module_76BBAF14 = this;
                long unused12 = 0x16047A94C086EA86L ^ l;
                module_76BBAF3.invoke36 = new BooleanSetting("Lava", 5 >> 2);
                SourceRemover module_76BBAF15 = this;
                long unused13 = 0x11A57FB6F1CE2B0FL ^ l;
                module_76BBAF3.field538 = new BooleanSetting("Render", (4 ^ 5) != 0);
                SourceRemover module_76BBAF16 = this;
                long unused14 = 0x4FAB049114553D3L ^ l;
                module_76BBAF3.field288 = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync(3 >> 1);
                SourceRemover module_76BBAF17 = this;
                long unused15 = 0x15D7FAE94B9EF23CL ^ l;
                module_76BBAF3.invoke3 = new BooleanSetting("PauseBaritone", 3 >> 2);
                SourceRemover module_76BBAF18 = this;
                module_76BBAF3.invoke138 = new Timer();
                SourceRemover.e("\u00a2", (Object)module_76BBAF3, (long)System.currentTimeMillis(), (long)-427740240743650607L, (long)l);
                SourceRemover module_76BBAF19 = this;
                SourceRemover.e("\u00a2", (Object)module_76BBAF3, new HashMap(), (long)-420971980290440940L, (long)l);
                SourceRemover.e("\u00a2", (Object)module_76BBAF2, null, (long)-423894854291708941L, (long)l);
                SourceRemover.e("\u00a2", (Object)module_76BBAF2, null, (long)-423577940792891588L, (long)l);
                Setting[] settingArray2 = new Setting[5 >> 2];
                settingArray2[5 >> 3] = SourceRemover.e("U", (Object)this, (long)-426063948360119865L, (long)l);
                SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)module_76BBAF2, (long)-423538747923331780L, (long)l), (Object)settingArray2, (long)-422096760108239522L, (long)l);
                String[] stringArray2 = stringArray;
                try {
                    try {
                        Setting[] settingArray3 = new Setting[3 & 5];
                        settingArray3[5 >> 3] = SourceRemover.e("U", (Object)this, (long)-418867115956982639L, (long)l);
                        SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)this, (long)-418972223770433003L, (long)l), (Object)settingArray3, (long)-422096760108239522L, (long)l);
                        Setting[] settingArray4 = new Setting[4 ^ 5];
                        settingArray4[3 & 4] = SourceRemover.e("U", (Object)this, (long)-423123857971980843L, (long)l);
                        SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)this, (long)-423928884689513875L, (long)l), (Object)settingArray4, (long)-422096760108239522L, (long)l);
                        module_76BBAF = this;
                        Setting[] settingArray5 = new Setting[10];
                        settingArray5[3 >> 2] = SourceRemover.e("U", (Object)this, (long)-419446950886675165L, (long)l);
                        settingArray5[5 >> 2] = SourceRemover.e("U", (Object)this, (long)-426528622492452525L, (long)l);
                        settingArray5[2] = SourceRemover.e("U", (Object)this, (long)-427435204830514713L, (long)l);
                        settingArray5[3] = SourceRemover.e("U", (Object)this, (long)-423538747923331780L, (long)l);
                        settingArray5[4] = SourceRemover.e("U", (Object)this, (long)-427596926592233887L, (long)l);
                        settingArray5[5] = SourceRemover.e("U", (Object)this, (long)-419184645497292676L, (long)l);
                        settingArray5[6] = SourceRemover.e("U", (Object)this, (long)-422623848552079631L, (long)l);
                        settingArray5[7] = SourceRemover.e("U", (Object)this, (long)-423928884689513875L, (long)l);
                        settingArray5[8] = SourceRemover.e("U", (Object)this, (long)-421971149728452741L, (long)l);
                        settingArray = settingArray5;
                        settingArray5[9] = SourceRemover.e("U", (Object)this, (long)-418972223770433003L, (long)l);
                        if (stringArray2 == null) break block4;
                        SourceRemover.e("S", (Object)module_76BBAF, (Object)settingArray, (long)-419805995874815865L, (long)l);
                        if (!field479.field173) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw SourceRemover.e("\u00cf", (Object)class_1512, (long)-424716276927706759L, (long)l);
                    }
                    module_76BBAF = this;
                    Setting[] settingArray6 = new Setting[4 ^ 5];
                    settingArray = settingArray6;
                    settingArray6[2 & 5] = SourceRemover.e("U", (Object)this, (long)-427323779832228546L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw SourceRemover.e("\u00cf", (Object)class_1513, (long)-424716276927706759L, (long)l);
                }
            }
            SourceRemover.e("S", (Object)module_76BBAF, (Object)settingArray, (long)-419805995874815865L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private HashMap<class_2338, class_3965> invoke126() {
        long l = a ^ 0x2B70F05BC058L;
        SourceRemover module_76BBAF = class_23382;
        HashMap<class_2338, class_3965> hashMap = new HashMap<class_2338, class_3965>();
        Iterator<class_2338> iterator = WorldUtils.getSphere((class_2382)((Object)SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6910327901021788370L, (long)l), (long)6912192782494179673L, (long)l)), (float)((class_2382)((Float)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6912080293750398123L, (long)l))).getValue()).floatValue())).iterator();
        String[] stringArray = string33.field328();
        block32: while (true) {
            Iterator<class_2338> iterator2 = iterator;
            while (true) {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                block47: {
                    block48: {
                        block43: {
                            block44: {
                                CallSite callSite;
                                block45: {
                                    block46: {
                                        block41: {
                                            block42: {
                                                block39: {
                                                    block40: {
                                                        Object object5 = iterator2.hasNext();
                                                        do {
                                                            if (!object5) {
                                                                return hashMap;
                                                            }
                                                            class_2338 class_23382 = iterator.next();
                                                            object4 = SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6911725282001631268L, (long)l), (Object)class_23382, (long)6904386850680065822L, (long)l);
                                                            object3 = SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6911725282001631268L, (long)l), (Object)class_23382, (long)6910738140446389788L, (long)l);
                                                            callSite = SourceRemover.e("S", (Object)object4, (long)6905577955269828955L, (long)l);
                                                            if (SourceRemover.e("S", (Object)object3, (long)6905788791363257232L, (long)l) == false) continue block32;
                                                            object5 = SourceRemover.e("S", (Object)object4, (long)6910437872560446560L, (long)l);
                                                        } while (stringArray == null);
                                                        try {
                                                            try {
                                                                if (stringArray == null) break block39;
                                                                if (object5) break block40;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw SourceRemover.e("\u00cf", (Object)class_1512, (long)6909389164036320385L, (long)l);
                                                            }
                                                            iterator2 = iterator;
                                                            continue;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw SourceRemover.e("\u00cf", (Object)class_1513, (long)6909389164036320385L, (long)l);
                                                        }
                                                    }
                                                    object2 = WorldUtils.checkCollision(class_23382);
                                                }
                                                try {
                                                    try {
                                                        if (stringArray == null) break block41;
                                                        if (object2) break block42;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw SourceRemover.e("\u00cf", (Object)class_1514, (long)6909389164036320385L, (long)l);
                                                    }
                                                    iterator2 = iterator;
                                                    continue;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw SourceRemover.e("\u00cf", (Object)class_1515, (long)6909389164036320385L, (long)l);
                                                }
                                            }
                                            object2 = SourceRemover.e("S", (Object)object3, class_3486.field_15517, (long)6909192143222026076L, (long)l);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (stringArray == null) break block43;
                                                        if (!object2) break block44;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw SourceRemover.e("\u00cf", (Object)class_1516, (long)6909389164036320385L, (long)l);
                                                    }
                                                    object2 = (Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6910185326736144277L, (long)l))).getValue();
                                                    if (stringArray == null) break block45;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw SourceRemover.e("\u00cf", (Object)class_1517, (long)6909389164036320385L, (long)l);
                                                }
                                                if (object2) break block46;
                                            }
                                            catch (class_151 class_1518) {
                                                throw SourceRemover.e("\u00cf", (Object)class_1518, (long)6909389164036320385L, (long)l);
                                            }
                                            iterator2 = iterator;
                                            continue;
                                        }
                                        catch (class_151 class_1519) {
                                            throw SourceRemover.e("\u00cf", (Object)class_1519, (long)6909389164036320385L, (long)l);
                                        }
                                    }
                                    object2 = (Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6906495472540774445L, (long)l))).getValue();
                                }
                                try {
                                    try {
                                        try {
                                            if (stringArray == null) break block43;
                                            if (object2) break block44;
                                        }
                                        catch (class_151 class_15110) {
                                            throw SourceRemover.e("\u00cf", (Object)class_15110, (long)6909389164036320385L, (long)l);
                                        }
                                        if (callSite != SourceRemover.e("h", (long)6906459442599530217L, (long)l)) break block44;
                                    }
                                    catch (class_151 class_15111) {
                                        throw SourceRemover.e("\u00cf", (Object)class_15111, (long)6909389164036320385L, (long)l);
                                    }
                                    iterator2 = iterator;
                                    continue;
                                }
                                catch (class_151 class_15112) {
                                    throw SourceRemover.e("\u00cf", (Object)class_15112, (long)6909389164036320385L, (long)l);
                                }
                            }
                            object2 = SourceRemover.e("S", (Object)object3, class_3486.field_15518, (long)6909192143222026076L, (long)l);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (stringArray == null) break block47;
                                        if (!object2) break block48;
                                    }
                                    catch (class_151 class_15113) {
                                        throw SourceRemover.e("\u00cf", (Object)class_15113, (long)6909389164036320385L, (long)l);
                                    }
                                    object2 = (Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6907630554301876867L, (long)l))).getValue();
                                    if (stringArray == null) break block47;
                                }
                                catch (class_151 class_15114) {
                                    throw SourceRemover.e("\u00cf", (Object)class_15114, (long)6909389164036320385L, (long)l);
                                }
                                if (object2) break block48;
                            }
                            catch (class_151 class_15115) {
                                throw SourceRemover.e("\u00cf", (Object)class_15115, (long)6909389164036320385L, (long)l);
                            }
                            iterator2 = iterator;
                            continue;
                        }
                        catch (class_151 class_15116) {
                            throw SourceRemover.e("\u00cf", (Object)class_15116, (long)6909389164036320385L, (long)l);
                        }
                    }
                    object2 = ((ToggleableModule)((Object)SourceRemover.e("h", (long)6912127005601910046L, (long)l))).isToggled();
                }
                if (object2) {
                    object3 = ((class_243)((Object)SourceRemover.e("S", (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6910327901021788370L, (long)l), (long)6911420226529568040L, (long)l))).method_1023(class_23382.method_10263(), class_23382.method_10264(), class_23382.method_10260());
                    object3 = class_2350.method_10142(((class_243)object3).field_1352, ((class_243)object3).field_1351, ((class_243)object3).field_1350).method_10153();
                    object = object4 = new class_3965(field463.decode10(class_23382, (class_2350)object3, (boolean)((class_2338)((Object)((class_2350)(5 >> 3))))), (class_2350)object3, class_23382, (3 & 4) != 0);
                } else {
                    object = object4 = SourceRemover.e("\u00cf", (Object)class_23382, (boolean)((Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6905935590808706436L, (long)l))).getValue()), (boolean)((Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6911003159127092121L, (long)l))).getValue()), (double)((Float)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)6912080293750398123L, (long)l))).getValue()).floatValue(), (long)6906952981857912356L, (long)l);
                }
                try {
                    if (object == null) {
                        iterator2 = iterator;
                        continue;
                    }
                }
                catch (class_151 class_15117) {
                    throw SourceRemover.e("\u00cf", (Object)class_15117, (long)6909389164036320385L, (long)l);
                }
                hashMap.put(class_23382, (class_3965)object4);
                iterator2 = iterator;
            }
            break;
        }
    }

    @Subscribe
    private void field586(EventRender3D object) {
        block7: {
            Iterator iterator;
            long l = a ^ 0x56F51AE70088L;
            String[] stringArray = string33.field328();
            SourceRemover module_76BBAF = iRenderer3D;
            try {
                if (!((Boolean)((Setting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)-6987350889004527811L, (long)l))).getValue()).booleanValue()) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw SourceRemover.e("\u00cf", (Object)class_1512, (long)-6975115589510648751L, (long)l);
            }
            IRenderer3D iRenderer3D = ((EventRender3D)object).getRenderer();
            SourceRemover module_76BBAF2 = module_76BBAF;
            iRenderer3D.begin(((EventRender3D)object).getMatrixStack());
            object = SourceRemover.e("U", (Object)module_76BBAF2, (long)-6974011476615806444L, (long)l);
            Iterator iterator2 = iterator = ((HashMap)((Object)SourceRemover.e("U", (Object)module_76BBAF2, (long)-6989556184404646852L, (long)l))).keySet().iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                class_2338 class_23382 = (class_2338)iterator.next();
                try {
                    if (stringArray != null) {
                        iterator2 = iterator;
                        class_2338 class_23383 = class_23382;
                        iRenderer3D.drawBox(class_23383, class_23383.equals(object), (2 ^ 3) != 0, (int)((class_2338)((ColorSetting)((Object)SourceRemover.e("U", (Object)module_76BBAF, (long)-6987456817496143431L, (long)l))).getValueRGB()));
                        continue;
                    }
                    break block7;
                }
                catch (class_151 class_1513) {
                    throw SourceRemover.e("\u00cf", (Object)class_1513, (long)-6975115589510648751L, (long)l);
                }
            }
            iRenderer3D.end();
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field136(EventUpdate var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 27[SWITCH]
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
    private void field177(EventBaritoneControl object) {
        long l = a ^ 0x69697CB3D26L;
        SourceRemover module_76BBAF = object2;
        Object object2 = object;
        object = module_76BBAF;
        try {
            if (System.currentTimeMillis() - ((SourceRemover)object).field373 <= j) {
                ((EventCancellable)object2).setCancelled(5 >> 2);
            }
        }
        catch (class_151 class_1512) {
            throw SourceRemover.a(class_1512);
        }
    }

    private static /* synthetic */ boolean lambda$onUpdate$0(class_1799 object) {
        Object object2;
        block22: {
            block23: {
                String[] stringArray;
                long l;
                block20: {
                    block21: {
                        boolean bl;
                        block18: {
                            l = a ^ 0x7608F134CAA5L;
                            stringArray = FastBreak.field328();
                            class_1799 class_17992 = object;
                            object = SourceRemover.e("S", (Object)class_17992, (long)6131957202846825433L, (long)l);
                            try {
                                bl = object instanceof class_1747;
                                if (stringArray == null) break block18;
                                if (bl) {
                                }
                            }
                            catch (class_151 class_1512) {
                                throw SourceRemover.a(class_1512);
                            }
                            bl = false;
                        }
                        return bl;
                        class_1747 class_17472 = (class_1747)object;
                        object = SourceRemover.e("S", (Object)class_17472, (long)6134163581581713729L, (long)l);
                        try {
                            try {
                                object2 = SourceRemover.e("S", (Object)SourceRemover.e("S", (Object)object, (long)6136595981480754776L, (long)l), (Object)SourceRemover.e("h", (long)6132737106407142002L, (long)l), (long)6131931720201784972L, (long)l);
                                if (stringArray == null) break block20;
                                if (object2 != false) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1513) {
                                throw SourceRemover.a(class_1513);
                            }
                            return 5 >> 3;
                        }
                        catch (class_151 class_1514) {
                            throw SourceRemover.a(class_1514);
                        }
                    }
                    object2 = object instanceof class_2402;
                }
                try {
                    try {
                        try {
                            try {
                                if (stringArray == null) break block22;
                                if (object2 != false) {
                                }
                                break block23;
                            }
                            catch (class_151 class_1515) {
                                throw SourceRemover.a(class_1515);
                            }
                            object2 = SourceRemover.e("S", (Object)((class_2402)object), (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6132556774495015471L, (long)l), (Object)SourceRemover.e("U", (Object)Globals.mc, (long)6131155005063049945L, (long)l), (Object)class_2338.field_10980, (Object)SourceRemover.e("S", (Object)object, (long)6136595981480754776L, (long)l), (Object)SourceRemover.e("h", (long)6132737106407142002L, (long)l), (long)6133783748809753633L, (long)l);
                            if (stringArray == null) break block22;
                        }
                        catch (class_151 class_1516) {
                            throw SourceRemover.a(class_1516);
                        }
                        if (object2 != false) {
                        }
                        break block23;
                    }
                    catch (class_151 class_1517) {
                        throw SourceRemover.a(class_1517);
                    }
                    return (3 & 4) != 0;
                }
                catch (class_151 class_1518) {
                    throw SourceRemover.a(class_1518);
                }
            }
            object2 = true;
        }
        return (boolean)object2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3923;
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
                throw new RuntimeException("org/rusherhack/client/impl/SourceRemover", exception);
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
            SourceRemover.c[n2] = SourceRemover.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SourceRemover.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/SourceRemover" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4160;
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
                throw new RuntimeException("org/rusherhack/client/impl/SourceRemover", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SourceRemover.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SourceRemover.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/SourceRemover" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (SourceRemover.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 10;
            case 2 -> 29;
            case 3 -> 17;
            case 4 -> 13;
            case 5 -> 31;
            case 6 -> 48;
            case 7 -> 20;
            case 8 -> 37;
            case 9 -> 9;
            case 10 -> 7;
            case 11 -> 14;
            case 12 -> 6;
            case 13 -> 38;
            case 14 -> 2;
            case 15 -> 42;
            case 16 -> 55;
            case 17 -> 40;
            case 18 -> 26;
            case 19 -> 49;
            case 20 -> 52;
            case 21 -> 34;
            case 22 -> 16;
            case 23 -> 46;
            case 24 -> 54;
            case 25 -> 21;
            case 26 -> 1;
            case 27 -> 58;
            case 28 -> 19;
            case 29 -> 24;
            case 30 -> 15;
            case 31 -> 45;
            case 32 -> 61;
            case 33 -> 51;
            case 34 -> 56;
            case 35 -> 27;
            case 36 -> 44;
            case 37 -> 43;
            case 38 -> 5;
            case 39 -> 39;
            case 40 -> 3;
            case 41 -> 28;
            case 42 -> 22;
            case 43 -> 25;
            case 44 -> 59;
            case 45 -> 63;
            case 46 -> 32;
            case 47 -> 41;
            case 48 -> 57;
            case 49 -> 60;
            case 50 -> 0;
            case 51 -> 23;
            case 52 -> 36;
            case 53 -> 18;
            case 54 -> 33;
            case 55 -> 53;
            case 56 -> 30;
            case 57 -> 4;
            case 58 -> 35;
            case 59 -> 47;
            case 60 -> 50;
            case 61 -> 8;
            case 62 -> 11;
            default -> 12;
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
        SourceRemover.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "V\u0001>Z\u001e)H\t$\u0015x=O\b\u0005Z@";
        objectArray[1] = Boolean.TYPE;
        SourceRemover.l[1] = "java/lang/Boolean";
        objectArray[2] = "dU~\bRyxO|THmhL7EO~n\tjCTxbI~\bsi\u007fSpHG";
        objectArray[3] = "GA\u0015s$8LN\u0004<E6GE\u0000f";
        objectArray[4] = "\u001bMF0'\u0003\u0007WDl=\u0017\u0017T\u000f}9\u001f\u0011QU0<\u001b\u0004S\u000f\u0256";
        objectArray[5] = "746]8_+.4\u0001\"K;-\u007f\u0010&C=(%]+Z1h$\u0007#F+h\u0018\u001d<O62>\u00013\u007f,/=\u0000";
        objectArray[6] = Integer.TYPE;
        SourceRemover.l[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        SourceRemover.l[7] = "java/lang/Void";
        objectArray[8] = "X>Y-NcD$[qTwT'\u0010`P\u007fR\"J-U{G \u0010\u03e2";
        objectArray[9] = "f2q+\u001f]z(sw\u0005Ij+8f\u0002Zlncq\u0004DznBl\u0000M{";
        objectArray[10] = "Aq$+k'J~5d\u0007$D|7++";
        objectArray[11] = "<\bsy,\u0002\"\u0000i6Q\u0012\"";
        objectArray[12] = "8(\u0011][Y$2\u0013\u0001AM41X\u0010F^2t\u0005\u0016]X>4\u0011]gY:8\u0013\u0001zI#.\u001f\u001dN";
        objectArray[13] = "\u0011g\u00056X\u0019\r}\u0007jB\r\u001d~L{E\u001e\u001b;\u0011}^\u0018\u0017{\u00056h\u0003\u0011y\u0007yD?\u001ba\u0016qD\u000b";
        objectArray[14] = "})\u0013>`\u0014})\u0004bl\u001bgb\u0004|l\u000e`\u0013U#>E";
        objectArray[15] = "3,OYL!/6M\u0005V5?5\u0006\u0014R=90\\Y\u00f4";
        objectArray[16] = "+\u0010h\u00077I+\u0010\u007f[;F1[\u007fE;S6*/\u0010l\u0015";
        objectArray[17] = "L\u000b||WHL\u000bk [GV@k>[RQ19`\f\u0019";
        objectArray[18] = "B\u0006\u000f>@\u0016^\u001c\rbZ\u0002N\u001fFs^\nH\u001a\u001c>[\u000e]\u0018F\u0207";
        objectArray[19] = Long.TYPE;
        SourceRemover.l[19] = "java/lang/Long";
        objectArray[20] = "q*\u000eE\u001a\bz%\u001f\nr\bt*\f";
        objectArray[21] = Float.TYPE;
        SourceRemover.l[21] = "java/lang/Float";
        objectArray[22] = " ClNEO>Kv\u0001&[:\u0006_A\u001fH3";
        objectArray[23] = ")cL8e/)c[di 3([zi54Y\n%=v";
        objectArray[24] = "#\r\u00074^%?\u0017\u0005hD1/\u0014NyC\")Q\u0013\u007fX$%\u0011\u00074i>9\u00123\u007fX$%\u0011\u0007";
        objectArray[25] = "zFH<v8zF_`z7`\r_~z\"g|\u000f#+";
        objectArray[26] = ".N0x\u000f\u001e.N'$\u0003\u00114\u0005':\u0003\u00043tsbT";
        objectArray[27] = "n\u0018\b!;\u000ep\u0010\u0012n\\\u000fa\u000b\u001f4z\t";
        objectArray[28] = "\u0006jxhcI\rei'\u0004K\u0018nil?";
        objectArray[29] = "h#*\u0018\",t9(D88d:cU<0b?9\u00181)n\u007f\u001fC#1b#\u0005W32F\u0001\u0004";
        objectArray[30] = "D,\u0011v&\u0007X6\u0013*<\u0013H5X;8\u001bN0\u0002v5\u0002Bp\u0005!'\u0006N3X\u0011\u0006\u001d_?\u00021;\u001cf?\u001893\u0017Y";
        objectArray[31] = "]\u001e\u0005\u0014wkC\u0016\u001f[?kY\u001c\u0007\u001c6p\u0019/\u0001\u0010=wT\u001e\u0007\u0010";
        objectArray[32] = "~v6(l\u0012~v!t`\u001dd=!j`\bcLs18B";
        objectArray[33] = "gXZO-=gXM\u0013!2}\u0013M\r!'zb\u001fVyf";
        objectArray[34] = "'\u001f4KJ\t;\u00056\u0017P\u001d+\u0006}\u0006T\u0015-\u0003'KQ\u00118\u0001}\u01f5";
        objectArray[35] = "?\u001cf]?yJ<mR.67$~U'\u007f_";
        objectArray[36] = "y$SsAPr+B<<E`1@\u007f";
        objectArray[37] = "^b|y\u0004\u0015^bk%\b\u001aD)k;\b\u000fCX9bX";
        objectArray[38] = "\u001cKdMMp\u0000Qf\u0011Wd\u0010R-\u0000Sl\u0016WwM\u0460";
        objectArray[39] = "Lz0`h\u001fP`2<r\u000b@cy-v\u0003Ff#`{\u001aJ&1+{\u001eVz2`w\u0005G};+4>Lo0\"\u007f\u000bAd2\u0003u\u000eVd2";
        objectArray[40] = "d 8/:8x::s ,h9qb$$n<+/)=b|\u0018m'/j>,";
        objectArray[41] = Double.TYPE;
        SourceRemover.l[41] = "java/lang/Double";
        objectArray[42] = "BIJ\u0010/<_\\\u00122n1GZ";
        objectArray[43] = "'vB7{K\u000eO^-y\u0017\u0014[N.2\u0006\u0013HHko\u0000\bND+{K/_Y1u\u000b\u001b\u0001";
        objectArray[44] = "%$4OsY9>6\u0013iM)=}\u0002mE/8'O`\\#x \u0004uX#84OBC&9!2dX>?=\u0006";
        objectArray[45] = "\fS\u0015l\u001fG\u0010I\u00170\u0005S\u0000J\\!\u0001[\u0006O\u0006l\fB\n\u000f\u0014'\fF\u0016S\u0017l\u0000]\u0007T\u001e'C\u007f\fE\u0007.\b";
        objectArray[46] = "\u0003\u0002C%It*;_?K(0/O<\u000097<Iy]?,:E9It\u000b+X#G4?u";
        objectArray[47] = "N1\u0006\u0007\u000f)R+\u0004[\u0015=B(OJ\u00115D-\u0015\u0007\u001c,Hm\u0014]\u00140Rm\u000eK\u00179B7\u0012\u0007.?S,\rE\u001f=S";
        objectArray[48] = "@\n\u0000TpsK\u0005\u0011\u001b\rkX\u0002\u0018R";
        objectArray[49] = "\\z}F>%@`\u007f\u001a$1Pc4\u000b 9VfnF- Z&|\r-$Fz\u007fF!?W}v\rb\u001d\\lo\u0004)\u0013R|\u007f\u000f#\"J";
        objectArray[50] = "zz\u001e:\u00189f`\u001cf\u0002-vcWw\u0006%pf\r:\u000b<|&\u001fq\u000b8`z\u001c:\t#xe\u0018z\u000ebtz\u001e:#8pe+q\f)gm\u0017w\u000f";
        objectArray[51] = "\u0006u \t7\u0004\u001ao\"U-\u0010\nliD*\u0003\f)2S,\u001d\u001a)\u0004H)\u001e\u001bR3N)\u0002";
        objectArray[52] = "P\\KypjP\\\\%|eJ\u0017\\;|pMf\td%";
        objectArray[53] = "9a/YY-9a8\u0005U\"#*8\u001bU7$[hA\u0005t";
        objectArray[54] = "2:\u0016$:o2:\u0001x6`(q\u0001f6u/\u0000P<o6";
        objectArray[55] = "Un8wOBUn/+CMO%/5CXHT~k\u0016\u0013";
        objectArray[56] = "\u0010\bQV\u0011h\u000e\u0000K\u0019st\t\u001d";
        objectArray[57] = "E\"9]]hE\".\u0001Qg_i.\u001fQrX\u0018\u007fG\u0003";
        objectArray[58] = "h\u0015wuxNt\u000fu)bZd\f>8fRb\tdukKnIe/cWtIG4xWc2d2fH";
        objectArray[59] = "B\u001bd\u000fd'B\u001bsSh(XPsMh=_!#\u00151x";
        objectArray[60] = "os\u001bdX>os\f8T1u8\f&T$rIYr\u0003e";
        objectArray[61] = ";D_\u001a\"S;DHF.\\!\u000fHX.I&~\u0019\u0006{\f";
        objectArray[62] = "z07\n \u0001f*5V:\u0015v)~G>\u001dp,$\n\u0414";
        objectArray[63] = "5, XtE5,7\u0004xJ/g7\u001ax_(\u0016fE!\u001e";
        objectArray[64] = "&\u001f4tYx:\u00056(Cl*\u0006}9D\u007f,C6,Nc=C'#[hg(%?Ey\n\f=9Na%\f16N";
        objectArray[65] = "\u0017'\u0016M6G\u0017'\u0001\u0011:H\rl\u0001\u000f:]\n\u001dSTo\u0019";
        objectArray[66] = "Jd1\f\u0016 Jd&P\u001a/P/&N\u001a:W^v\u0014J{";
        objectArray[67] = "]She*T]S\u007f9&[G\u0018\u007f'&N@i/}w\u0004";
        objectArray[68] = "%\u001e\u000fS#x%\u001e\u0018\u000f/w?U\u0018\u0011/b8$II~#";
        objectArray[69] = "O-\u0019\t\u0019BO-\u000eU\u0015MUf\u000eK\u0015XR\u0017\\\u0014D\u0012";
        objectArray[70] = "\u0016\u001a1\u0004!M\u0016\u001a&X-B\fQ&F-W\u000b t\u0013~\u0016";
        objectArray[71] = "-(\"\u0000GP-(5\\K_7c5BKJ0\u0012e\u0018\u001b\b";
        objectArray[72] = "}n(\\ yat*\u0000:mqwa\u0011>ewr;\\3|{2=\u0017<hwna;\u0000i|x*\u00007~!X";
        objectArray[73] = "'\u001c\u001a\u0017\u0017m'\u001c\rK\u001bb=W\rU\u001bw:&Z\fB3";
        objectArray[74] = "3\u001b\u0002\\4,/\u0001\u0000\u0000.8?\u0002K\u0011*09\u0007\u0011\\')5G\u0000\u0004#7(\u001aK\u0000#78\f\u0017\\\u0003/9\u0007\u0011 #78\f\u0017A\u0002";
        objectArray[75] = "\u0017Q*:D\u000eIZ,y]?K\r2&CSy_q\u007f\u001d?\u0017Z#*ABG^$'G?";
        objectArray[76] = "Ed\u0007K&)@~\fV\u0019=\u0010x3Ys\u000f\u0011h\u0014E\u007f;\u0007\u0014\u0017Ir5M)\b_a4|(\u0018^r7\u0005j\u000eCzT";
        objectArray[77] = "\u001a\n\u0000<SPLD\u0017l<v6% [`2\u001a\n\u0000<SPLD\u0017l";
        objectArray[78] = "srLr@'(>\u001e8/\u01a4N>B&@!$l\u000f'N";
        objectArray[79] = "l sU,K86q\u000fKU:&XR7D> CQ,RWfsY,H:0wK .k*b^(W)<\u007fVK";
        objectArray[80] = "irvN\u0010j,0uKbiyrL\u001a\u0006{yT]9b:\u007fbu\u0015\u000fl{pys";
        objectArray[81] = "m\u0007\u0003/G26KQe(\u0520PDBvM&6\u000bReD";
        objectArray[82] = "Z'8J[\b\u0015p;\u0013?\u0003\u0002~5\u0017V\u000f;p5\u0007Ri\\sk\u0004VQ\u001c$hD?";
        objectArray[83] = "+u\u007fh'T+&=-j0|(*19g+rzlUL+sw98Msp*";
        objectArray[84] = "p*r\u000be\r{:w\u0002\u000b\u027a\u0019='\fmAy1b@:3 >&\u000eb\u000b`i%N\u000b\nsnb\u00193J$m\"pw\n#dp\u001dvR 9\u001c\u001alT$=$\u000b7A`T";
        objectArray[85] = "\u0019_nv57G\u0004.q-YN\u0002|m#\u000e\u0019^,0\u007fY\u0019])ct=G\fvx*";
        objectArray[86] = "3D\u0013\u000fUM|T\u0000\u0006'WlP\u0012\u0011\u007fBv@\u001c\u0006'\u0017fW\u0016\fJAbE\u001aj\u001eA7E\u0018R^\u00164\u0005q";
        objectArray[87] = "^!Y\u001dpz\u0005m\u000bW\u001f\u017ecmWIp|\t?\u001aH~";
        objectArray[88] = "L7Zy\u001c\u0004@r\u0016.n\u0001HpFx\u00023\u001c4\u001c!Ud\u0019gJx\b\tOcXtn";
        objectArray[89] = "<\u0003`%\u000bxo\u0002gt^\u0013j\u0000d\n\u0006o\u007f\fh\u0014\u0013zn\u000e\u0018v\u0001+?\\#,S-<\t\u0018";
        objectArray[90] = "4T\u0006~w){\u0003\u0005'\u00136b\u000e\u0012#T&\u000bS\u0005tm!3\u0013Rw-H4T\u0006~w){\u0003\u0005'\u0013";
        objectArray[91] = "\u0011/2=#3\u001dj~jQ=\u0019y*7\u0006j@%~cQ:Ch()16\u0006$\u007f";
        objectArray[92] = "V\u000boS)4]\u001bjZG\u014c?\u001ffOzc\u0007\u000e=Z>\nT\u001ckCx1\u0007\u00148NG3UO\u007fA\u007fs\u0002L?(~`\u0005\u000bh\u0010>7\u0006K\u0001";
        objectArray[93] = "<f\u0000vi\u0019onS{VL6b\u000eq\u0001\u001fg7Z\u001d=K=dU&nCni";
        objectArray[94] = "\u0011:\u0010mX,JvB'7\u03e5,v\u001e9X*F$S8V";
        objectArray[95] = "}JO[nb9\u001dT@b\r*\u0015A^eZ}L\u0010\u00003\r}NAVlp-JF[j";
        objectArray[96] = "Bu\u0016?? \u0003wTcU,\u0014b\u001440 \u0014u\u0007=U1K3^580\u00130\u0003Ye1\no\u00044$3H3n";
        objectArray[97] = "[Eo5G.EY:4!>*R),YiZGh(P\u0012ZZ14ZbO\u001b5=!";
        objectArray[98] = "Z_m;OO\u0001\u0013?q \u024eg_/d\u001d[\u000b\u001amg\u0018";
        objectArray[99] = "[l0Hry\u0000 b\u0002\u001d\u04def >\u001cr\u007f\frs\u001d|";
        objectArray[100] = "4\u001e-Hh\u0001=W`\n>=hK-\u0014aQZ\u001flK9\u0004\r\u001f;NxT5_lM8=";
        objectArray[101] = "hKC@k;z\u0016LH\u0007!jVSBk\u0013>\u0012\n\u0019=D{\u0013\t\u0015k)zK\nH\u00078>\u0010\u0003Ij9f\u0013^%{}=\u001a_Hz%>G3Jf4bFLX;;j*";
        objectArray[102] = "J\u0014\u0012c\u0003E\u0011X@)l\u04e6wX\u001c7\u0003C\u001d\nQ6\r";
        objectArray[103] = "\u001d\u0018\u0015W+\u0004@\u001d\n<nHQg^EiJK[\u0001Bd\t-]\u001dCiS\u0011\u0002\u001aN*5\u0017\u001e\u001bCp\tH\u0019\u0016\u0000\u0016";
        objectArray[104] = "\u001aV\u0018.\u0010u\u0016H\u0006/ub\u0019R'9\u0011p\u0019.C)\nr\u0012\u0012\u001c.\u00071t";
        objectArray[105] = "!3ND\u001eP3nALrJ#.^F\u001exwj\u0007\u001cI/!3ND\u001eP3nALr";
        objectArray[106] = "\u001e\u000b\u0014\u0017\u007f\u0010EGF]\u0010\u04ef#\u0019R\u001d.OC\tKIa";
        objectArray[107] = "\u001a\f?\u001dDoR[d\u0004\u0005\u0000FX&\u0000\u001elt\u000fdZA<#\f`\r\u0015e^\\d\n\u0018c#";
        objectArray[108] = "\u000e\u001bg\\=F\n\u001ap\u0002A_\u0002\u0010}9{@\u0010\u001fg\u0005$G\u001d\\\u0001";
        objectArray[109] = "0u\\>[\u001au7_;)\r udcD\u0013 RIeBvtc\u0002}@N44\u0001=)\u000b1m\u0005qENsn\u0000\u0003";
        objectArray[110] = "j\u001a$r[?:\u001e#\u007f]B6M5~Y.\u0004\u0011t \u0002Bj\u0019,c\u0003-\"NwzBB";
        objectArray[111] = "]\u001fM}?\u001dI\u0016\u000b{\u0005ZN@\u0011yyMYt\u001d~yAE@\u000b\u0002zMHNA?e[[Op>uZHL\t|cG@/";
        objectArray[112] = "\u0002Qz'&Q\u0010GhtM\u000e\fDJ\"1\b\u001dYw#\b\b\u0007Q\u007f(7a\u0005Qy=\"\u0010\u001c[i7M";
        objectArray[113] = "K{w{\u000f?\u001fmu!h4\u0011gpZ\u00147\u0015A{g\u00023\n\u0001xf\u00125\u001c:q!\rfp=ww\u000f<\u001dkse\u0003Z";
        objectArray[114] = "\u000bWH\u0014\u0015\u001b\u000fV_Ji\u0004\u0003Wh\u001c\u0019\u0018j\u0015DK\u0017\rRU\u0013HWd";
        objectArray[115] = "\n=xtC)\u0005+(t(:I+n`T<OFurN>I9qsY`5";
        objectArray[116] = "vGctVEv\u0014!1\u001b!!\u001a6-Hvv@fq$]vAk%I\\.B6";
        objectArray[117] = "O\u0003\u0018\u0017;=\u0014\u0007Q\\0\u0000\u001a\u0014HQ\ng\u0006nH\u0015<f\u0004\u000eDPp1vWK\u0014>iN\u0017\u001c\u0017~\u0000O\u0004\u001bP)8\u000fS\u0018\u0010@<\u001d\u0002FH-j\u0019\u0010J.|p\f\u0005BW>f\u0011\r!";
        objectArray[118] = "QC aA|\u001eS3h3`\u0002G/x3&\u001fF)gJd\t[!\u0004";
        objectArray[119] = "w6K\u001e\u0013}{s\u0007IaxsqW\u001f\rJ'5\u000fIZ\u001dqlG\u001d\rbc1H\u0015at%qQ\n\u0001x`=\u0006x";
        objectArray[120] = ":Zd9(|c\u00109ffGf\u000fx8p+TR?b/GjYx>e'f\u001c4i\u0017~:\u0007yex6m\\`$\u0017";
        objectArray[121] = "<D;e\u000f :F;g}\u02a9[\u0019>{Fm!A?qF\u0011";
        objectArray[122] = ":)AG\"8g=ILH*>!NL\u000f:W+\u000b\u001b\"3i4WSwT:)AG\"8g=ILH";
        objectArray[123] = "M=}V\u007fV\u001694\u001dtk\u001e=+\u000ebkM>|U5P\u0017lzV`kH >\u0004g\u0012\n6#\f\u0004";
        objectArray[124] = "&\u0004z\u0016\u000ex}H(\\a\u04c1\u001bI;\\\n#*\u0014>C";
        objectArray[125] = "\u0005*Ew>\u0010Q<G-Y\u001aS,uz=\u0018U,C{\u0019\u0012B:Gm\u0002\u0011Y,.+2\u0019Y6C}6\u000bUP";
        objectArray[126] = "EjPLmHT1E\b\u0004\u0015BqW\u0016h'\u00162\bA<p@lG\u0014h\u000fR1H\u001c\u0004";
        objectArray[127] = "%G=&+\u0019}\u0019gb=`\u0481xog'\u0006n\u0018c\"kQ\u001c\u0017g,>\fc\u0005:#6`%\u0012<\"2XeE?b[Y @;.?Ys\u0002~c[";
        objectArray[128] = ":6xkj\u0005;#\"h\u000b\u0007;\u0007%dd\u0002-7B2a\\>2zr6_~[";
        objectArray[129] = "}C\rg\"X6\u0016\u0002f#e+\u0012\u0015\u0002!\u0005)\u0005\u0004Y`Z\"\u0018\u0018b#\u0006;\u0018TY7]~\u0015\u000eg(\u00016@i`b\f\u007f\u0019Xe<\t\"\u0001i";
        objectArray[130] = "m\u001cea\b\u0000a\u001ct\u007f1\u0012e\u0014bdI\u0007e\u0010bt@nc\u0019gbC\u0002.\f<z1Rt\u0011cy\\\u0004p\u0003o\u001fM\n|\u0000vs\u0000\u001f'\u0018\u0004";
        objectArray[131] = "xp\u001b\tQa#<IC>\u051eE=ZCU:t`_\\>";
        objectArray[132] = "KgD\u001f\u0007\u0007\u0010+\u0016Uh\u02ccv*\u0006\\\u000e\u000b\u001bk\u0004\u001eR";
        objectArray[133] = "%>o\u0001%[4c=\u001a\u0014\u0001)|e\u001cx3y>9J\u0014\u0018}:5\u0017y\u0019%9h{h]~0i\u0016i\u0005}m\u0005\u0007-^tlh\u0006u])\u0000yB.T(mx\u001a-\tD";
        objectArray[134] = "BdC\u0000\f1N!\u000fW~4F#_\u0001\u0012\u0006\u0012g\u0005XBQ\u00174S\u0001\u0018<A0A\r~";
        objectArray[135] = "q\u0003.NBR<\u0016uV0u\\.\u000b3LZn\u001a?_\u0001O5\u0002";
        objectArray[136] = "b/\u0002\u0000-\u0017?*\u001dkq]\u001f5\u000b\u0017a&k:I\u0015y\u001e+mJU\u0010";
        objectArray[137] = "oC8\u0004i^~\u001ej\u001fX\u0004c\u00012\u0019464AoGeagF.\u0018*\u0001k\u0003bOX";
        objectArray[138] = "^%\u000e\u0005\\\t\u0005!GNW4\n.[<\u001bD\u001d#TEYR\u0000+7";
        objectArray[139] = "MNpv9\u0006A\u000b<!K\u000b]\bet0f\u001e\fso-ZA\u000b~,K_NOrys\u001f\u0019L2\u0010";
        objectArray[140] = "\"ZQk.>}C\u0013aO8)D\u0017}\b(@\u001c\u0001|( -J\u0005n$F\"ZQk.>}C\u0013aO";
        objectArray[141] = "\n|:7SG\u000ff1*lU^p\u000b1\bG^\fo!\u0013EU00&\u001e\u00063";
        objectArray[142] = "*d\n\u0006g\tabT\u0007\ru\u0011cU[3S!(S\u00052";
        objectArray[143] = "pfvC\u0005.+*$\tj\u0418M+4\u0000\f\" j6BP";
        objectArray[144] = "^lWMV?U>\u001f\t8*_o\u0002^o}\u00002Y2\u0001|^cY\tX6\u0003<\u0017";
        objectArray[145] = "H6\u0007\u001a\u0014bMh\u0002G\fS\u0010q\u0003[\u001b/\u0016wn@\t5\u0014q\u0011D\b\"J\r";
        objectArray[146] = "(]$6Snv\u0006+?T\u0001j\u0000:\u001a@gz\u0000\"5Dm\u0011T,kWh)\u0014{h\u0017\u0001-\u001d<:Jxo\u000b!2)";
        objectArray[147] = "\u000bi}_\u0010\u001fVlb4NCJMaH-\u0011@zq__\u001eV*q4";
        objectArray[148] = "\fE\u0006\u007fJR\u001d\u0018Td{\b\u0000\u0007\fb\u0017:R@U5JmTGT8\t\tT\u0014\u0016}Dm";
        objectArray[149] = "\b\u0011k@`w[\u0010l\u00115\u001c^\u0012opiz]\u0012iG~\u001c\b\u0012*\u0013\u007f!S\u0016cXt\u001c";
        objectArray[150] = "\u0014MSv.\u000fIHL\u001d~XXHSF~B$\rYqnUV\u0002O!n>";
        objectArray[151] = "\u0012\u001aI\u00011ZLA\t\u0006)4EG[\u001a'c\u0012\u001b\u000bGt4\u0012\u0018\u000e\u0014pPLIQ\u000f.";
        objectArray[152] = "Na/k\u001d]\u0015-}!r\u0142s,m(\u0014Q\u001emojH";
        objectArray[153] = "W\u0011\u001c}X]WB^8\u00159\u0000LI$FnW\u0016\u0019z*EW\u0017\u0014,GD\u000f\u0014I";
        objectArray[154] = "\u0003\u001bo$\"\u001eXW=nM\u00a3>Wap\"\u0018T\u0005,q,";
        objectArray[155] = "!]\u0013E\u0005\u0016w\u0013\u0004\u0015j\u00130A\u001f\u001f\u0003\u0010J\u0011\u0015\u0015\r\u0012'G\u0011\u0007\u0001t";
        objectArray[156] = "\u00189y[\u007f3Cu+\u0011\u0010\u03ee%(-\u0006ii\u001at!\u0012r";
        objectArray[157] = ":\u0010\nwAW:CH2\f3fAN*T_T\u0015\np\b3\u007f\u0015\bz_^~M\u000b'3O:\u0016\u0002&^Nb\u0015_JO\n9\u001c^'NR:A2s\u000f\u000b>^Vs\\I{\u00132";
        objectArray[158] = "TOc_+T\u000f\u00031\u0015D\u01d6i\u0003m\u000b+R\u0003Q \n%";
        objectArray[159] = "S-4y\\\b\u000e9<r6\nZ&/ch\rZ<+\u001fX\\\u0004+!!G\u0000L~F";
        objectArray[160] = "-gM4\u001fkv+\u001f~p\u01e3\u0010+C`\u001fmzy\u000ea\u0011";
        objectArray[161] = "\u0002\u0002\f&k3YN^l\u0004\u0497?\u0016\tab'_\u001aL-5";
        objectArray[162] = "MxuY\n\u000e\u00142(\u0006D5\u0011-iXRY#p.\u0001\u000b5\u001d{i^GU\u0011>%\t5\fL<)V\t\u0005\u0005qk\u00005";
        objectArray[163] = "n\u00163l\u0004\u007fbS\u007f;vzjQ/m\u001aH>\u0015u4N\u001f;F#m\u0010rmB1av";
        objectArray[164] = "Ja\u0018\u0001\u001czA3PEroKbM\u0012%8\u00155\u0015~\u0013?@u\u0018A\u0002b\u0012n";
        objectArray[165] = "X\u0016q\u000fay\u0003Z#E\u000e\u01ade\u0001(S3v]\u0010sFw";
        objectArray[166] = " \u0006t\u001cRhhQ/\u0005\u0013\u0007|Rm\u0001\bkN\u0003,]P;\u0019\u0006{[\u0011n!F,XQ\u0007";
        objectArray[167] = "5eU(\u007fz`k\u0001|)\u0006bm\u0005wxQ51Y*,\u00065e\u0016m}{5cTo\u007f";
        objectArray[168] = "QU\u001ci\u0013\u0010\u000eL^cr\tUSy{\u0016\u0015^/\u001by\u001e\u000fUBM}\f\u00033";
        objectArray[169] = ".e'(<Z\"{9)YM-a\u0005;(\"zd9)?\u001e%c4jY";
        objectArray[170] = "aCeZN]:\u000f7\u0010!\u0271\\\u000fk\u000eN[6]&\u000f@";
        objectArray[171] = "$|'\u0001\u0010Kl+|\u0018Q$x(>\u001cJHJ\u007f|E\u001d\u0014\u001d|.\u0015]Xax \u0010T\u001d\u001d|(FSM%<\u007fE\u0013$";
        objectArray[172] = "\u0003v3\u0018\u0004+\u0017yd\u0007;,\u000bw:\u001cW\u001eY:bJ;/\u00045*\u0018\u0007r\u0017s&{";
        objectArray[173] = "\n+\b\u000er\u000f\u00185K\n\u0000Xu=\u000e\rx\u000f\u0005(O\tqt\u00055\u0016\u0015{\u0004\u0010t\u0012\u001c\u0000";
        objectArray[174] = "0~7\u0000~s{+8\u0001\u007fNb\">Uf\u0005n&7_~/n$SW>2o03[{~8BjT?0`z*\u0003<p\t";
        objectArray[175] = "5H\u001e3Tfw\u0016O(jf0\f\b#\fq\u0011\u0017\u0017#/l)\u0012\u00135ja'\u0010\u000brU=+\u0004\u0010N";
        objectArray[176] = "\u0007kyZ<n\u001eaiPS~\u0018FwE0~\u0005mY^SvX~vP3z\u001d2!\"<~\u0013g|].#\u001co\u0010\u001b9%\u001dk([n&]\u0002";
        objectArray[177] = "|\r-IWv'A\u007f\u00038yA\t\"\u0013Ss1\u0016i\u0013Z\u00108Ar\u0019[`'\nr\u00108";
        objectArray[178] = "\u0005aif\u0018E\u0014<;})\u001f\t#c{E-Zg?#)\u001f\u00196`#K\u000b\u0016a\u007f\u001c";
        objectArray[179] = "|R\u0004\u0018\u000b+<E\u001e];\u0014Jm;,;:hL\u0007P[z\u007fVB";
        objectArray[180] = "\u0003G#\u000e$@\n\u000enLr|_\u0012#R-\u0010mFb\rtC:Fa\n G^\u00180U;\u0019:F5\b4\u0015\u0002\u0006b\u000bt|";
        objectArray[181] = "J\u0000#n8\u0018X\tkbQ\u01923I9e/@\u000b\tnfo";
        objectArray[182] = "!-;vd\u001da67$1{}*\"{m\u0017O~f 3C\u0018~4jq\u0002xyedvK\u0018~5|s\u0016()ekm\u0004\u0018.egl\tx\" +;{!~;f7\u0014i)`\u007fv{!+7kv\u0007%%2b3{!-decCazg%\n";
        objectArray[183] = "\u0012\u000bm\u007fI~\u000b\u0001}u&r\u000e\u000em{KU\u0011\u001em{Gh\u0010bm<Zi\u0004\u0002ay\u0016>v\rewCc\t\u001f8xK\u000f\u0018Z>mA1\u0007\u0006v8&3\u0006\u0018od_q\u0010\u0005g\u0007";
        objectArray[184] = "\r\u0015&p\u000b\t\u001cN34bT\n\u000e!*\u000ef^M~r]1\u000eI=+\u0010Q\u0002\fq|b";
        Object[] objectArray2 = objectArray;
        objectArray[185] = "^iT\u0015bWN?\\\u000fRBNP\r\u001dcXK+\u0006O+\u001c";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SourceRemover.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                SourceRemover.k[n] = clazz = Class.forName(SourceRemover.l[n]);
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
        Field field = SourceRemover.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SourceRemover.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = SourceRemover.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = SourceRemover.l[n];
            int n2 = string.indexOf(8);
            Class clazz = SourceRemover.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SourceRemover.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SourceRemover.o(clazz3, string2, clazz2)) != null) {
                    SourceRemover.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SourceRemover.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SourceRemover.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SourceRemover.D(279047479724896L, 0L);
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
        Method method = SourceRemover.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SourceRemover.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = SourceRemover.C(l, l2);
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
                String string2 = SourceRemover.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = SourceRemover.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SourceRemover.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SourceRemover.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        SourceRemover.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SourceRemover.D(279047479724896L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SourceRemover.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SourceRemover.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SourceRemover.D(279047479724896L, 0L);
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
            if (c == 'U' || c == '\u00a2' || c == 'h' || c == '\u00f6') {
                field = SourceRemover.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SourceRemover.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = SourceRemover.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/SourceRemover" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SourceRemover.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SourceRemover.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SourceRemover.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

