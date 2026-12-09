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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1934;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2404;
import net.minecraft.class_265;
import net.minecraft.class_3965;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl2;
import org.rusherhack.client.impl.Rusherhack$131;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$209;
import org.rusherhack.client.impl.Rusherhack$223;
import org.rusherhack.client.impl.Rusherhack$227;
import org.rusherhack.client.impl.Rusherhack$284;
import org.rusherhack.client.impl.Rusherhack$291;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Nuker
extends ToggleableModule {
    private final Timer invoke50;
    private final ColorSetting field33;
    private final BooleanSetting field317;
    private final BooleanSetting field405;
    private final NumberSetting<Float> field194;
    private final ListSetting<class_2248> invoke28;
    private final NumberSetting<Integer> field596;
    private final EnumSetting<Rusherhack$284> field347;
    private class_2338 string125;
    private final BooleanSetting string61;
    private final EnumSetting<Rusherhack$223> field217;
    private final NumberSetting<Float> field327;
    private final List<class_2338> field564;
    private class_2248 string59;
    private final BooleanSetting field102;
    private final EnumSetting<Rusherhack$227> field143;
    private final EnumSetting<Rusherhack$291> field72;
    private final EnumSetting<Rusherhack$209> field182;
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
    private void field179(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[SWITCH]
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

    public Nuker() {
        super("Nuker", RenderImpl4.invoke117((String)((Object)Nuker.c("j", (int)17147, (long)(0x5FC57B785E29D4AAL ^ l)))), (ModuleCategory)((Object)Nuker.e("h", (long)9083057515398556631L, (long)l)));
        block9: {
            Object object;
            CallSite callSite;
            Nuker module_C2B813;
            long l;
            block8: {
                l = a ^ 0x33C305BD49BL;
                module_C2B813 = this;
                CallSite callSite2 = Nuker.e("\u00ce", (long)9086897458106873064L, (long)l);
                Nuker module_C2B8132 = module_C2B813;
                module_C2B813.field72 = new EnumSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)1543, (long)(0x10822EA61B761055L ^ l)), (long)9089431465131546879L, (long)l)), Nuker.e("h", (long)9087153604039517024L, (long)l));
                Nuker module_C2B8133 = module_C2B813;
                module_C2B8132.field143 = new EnumSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)9315, (long)(0x270B7E8C633FB23CL ^ l)), (long)9092462207521387022L, (long)l)), Nuker.e("h", (long)9092725804889684520L, (long)l));
                Nuker module_C2B8134 = module_C2B813;
                module_C2B813.invoke28 = Nuker.e("\u00df", (Object)new BlockListSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)26993, (long)(0x593EB1959891FF2FL ^ l)), (long)9089431465131546879L, (long)l)), (String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)29981, (long)(0x681497D973ED6347L ^ l)), (long)9092462207521387022L, (long)l)), new class_2248[3 & 4]), () -> {
                    long l = a ^ 0x5E7907AE18FAL;
                    return ((Rusherhack$227)((Object)((Object)this.field143.getValue()))).equals((Object)Rusherhack$227.WHITELIST);
                }, (long)9085578195119193234L, (long)l);
                Nuker module_C2B8135 = module_C2B813;
                module_C2B8135.field182 = new EnumSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)13956, (long)(0xABB15167EDF20D7L ^ l)), (long)9089431465131546879L, (long)l)), Nuker.e("h", (long)9088819436665372274L, (long)l));
                Nuker module_C2B8136 = module_C2B813;
                module_C2B8135.field347 = Nuker.e("\u00df", new EnumSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)25791, (long)(0x88E43958757F2FAL ^ l)), (long)9092462207521387022L, (long)l)), Nuker.e("h", (long)9081802775900867562L, (long)l)), () -> {
                    long l = a ^ 0x10CFA8D125A9L;
                    return ((Rusherhack$209)((Object)((Object)this.field182.getValue()))).equals((Object)Rusherhack$209.LEFT);
                }, (long)9088427836704888090L, (long)l);
                callSite = callSite2;
                Nuker module_C2B8137 = module_C2B813;
                Nuker module_C2B8138 = module_C2B813;
                module_C2B8138.field217 = new EnumSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)6887, (long)(0x40E11EA93C120CBEL ^ l)), (long)9089431465131546879L, (long)l)), Nuker.e("h", (long)9089502207297224515L, (long)l));
                Nuker module_C2B8139 = module_C2B813;
                module_C2B8137.field327 = new NumberSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)25102, (long)(0x3026FCB55053744AL ^ l)), (long)9092462207521387022L, (long)l)), Nuker.e("\u00ce", (float)4.5f, (long)9086973373168999748L, (long)l), Nuker.e("\u00ce", (float)1.0f, (long)9086973373168999748L, (long)l), Nuker.e("\u00ce", (float)6.0f, (long)9086973373168999748L, (long)l));
                Nuker module_C2B81310 = module_C2B813;
                module_C2B8139.field596 = new NumberSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)8544, (long)(0x798541438D27B736L ^ l)), (long)9089431465131546879L, (long)l)), Nuker.e("\u00ce", (int)(2 ^ 3), (long)9084121474717566208L, (long)l), Nuker.e("\u00ce", (int)(2 & 5), (long)9084121474717566208L, (long)l), Nuker.e("\u00ce", (int)20, (long)9084121474717566208L, (long)l));
                Nuker module_C2B81311 = module_C2B813;
                module_C2B8137.string61 = new BooleanSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)3526, (long)(0x3A1AB3955D39B9BL ^ l)), (long)9092462207521387022L, (long)l)), (Boolean)((Object)Nuker.e("\u00ce", (2 ^ 3) != 0, (long)9089336029501958678L, (long)l)));
                Nuker module_C2B81312 = module_C2B813;
                module_C2B8137.field317 = new BooleanSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)15121, (long)(0x698692D47C27AD41L ^ l)), (long)9089431465131546879L, (long)l)), (Boolean)((Object)Nuker.e("\u00ce", (3 & 4) != 0, (long)9089336029501958678L, (long)l)));
                Nuker module_C2B81313 = module_C2B813;
                module_C2B8137.field405 = new BooleanSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)24840, (long)(0x2FCD299878F4775CL ^ l)), (long)9092462207521387022L, (long)l)), (Boolean)((Object)Nuker.e("\u00ce", (boolean)(3 >> 1), (long)9089336029501958678L, (long)l)));
                Nuker module_C2B81314 = module_C2B813;
                module_C2B8137.field194 = Nuker.e("\u00df", new NumberSetting<CallSite>((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)9927, (long)(0x5A04F77B12663090L ^ l)), (long)9089431465131546879L, (long)l)), Nuker.e("\u00ce", (float)180.0f, (long)9086973373168999748L, (long)l), Nuker.e("\u00ce", (float)20.0f, (long)9086973373168999748L, (long)l), Nuker.e("\u00ce", (float)180.0f, (long)9086973373168999748L, (long)l)), (double)1.0, (long)9089739104978331684L, (long)l);
                Nuker module_C2B81315 = module_C2B813;
                module_C2B8137.field102 = new BooleanSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)26951, (long)(0x1AF95E941713FF00L ^ l)), (long)9092462207521387022L, (long)l)), (Boolean)((Object)Nuker.e("\u00ce", (boolean)(3 >> 1), (long)9089336029501958678L, (long)l)));
                Nuker module_C2B81316 = module_C2B813;
                module_C2B8137.field33 = new ColorSetting((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)25021, (long)(0x45499D4C1DECF7E6L ^ l)), (long)9089431465131546879L, (long)l)), (Color)((Object)Nuker.e("\u00ce", (Object)Nuker.e("h", (long)9086560548101699925L, (long)l), (int)35, (long)9088133916146522005L, (long)l)));
                Nuker module_C2B81317 = module_C2B813;
                module_C2B813.invoke50 = new Timer();
                Nuker module_C2B81318 = module_C2B813;
                module_C2B813.field564 = new ArrayList<class_2338>();
                Nuker.e("U", (Object)module_C2B813, null, (long)9087512260530028358L, (long)l);
                Nuker module_C2B81319 = module_C2B813;
                Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)Nuker.e("h", (long)9089814289059797505L, (long)l), (long)9084836830533464087L, (long)l), (Object)module_C2B81319, (Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)6084, (long)(0x5DDA13BE2D11819CL ^ l)), (long)9092462207521387022L, (long)l), () -> {
                    int n;
                    block9: {
                        block10: {
                            long l = a ^ 0x7251D2DD4985L;
                            String[] stringArray = FastBreak.field328();
                            try {
                                try {
                                    try {
                                        try {
                                            n = this.isToggled();
                                            if (stringArray == null) break block9;
                                            if (n != 0) {
                                            }
                                            break block10;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Nuker.a(class_1512);
                                        }
                                        n = this.field564.isEmpty();
                                        if (stringArray == null) break block9;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Nuker.a(class_1513);
                                    }
                                    if (n != 0) break block10;
                                }
                                catch (class_151 class_1514) {
                                    throw Nuker.a(class_1514);
                                }
                                n = 2 ^ 3;
                                break block9;
                            }
                            catch (class_151 class_1515) {
                                throw Nuker.a(class_1515);
                            }
                        }
                        n = 0;
                    }
                    return n != 0;
                }, (long)9082333201287696471L, (long)l);
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[2 & 5] = Nuker.e("Z", (Object)module_C2B813, (long)9085924658183918935L, (long)l);
                Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)module_C2B813, (long)9083773837824740198L, (long)l), (Object)settingArray, (long)9092295266079780896L, (long)l);
                Setting[] settingArray2 = new Setting[2 ^ 3];
                settingArray2[2 & 5] = Nuker.e("Z", (Object)module_C2B813, (long)9092248428041726428L, (long)l);
                Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)module_C2B813, (long)9082049378151701726L, (long)l), (Object)settingArray2, (long)9092295266079780896L, (long)l);
                Setting[] settingArray3 = new Setting[12];
                settingArray3[5 >> 3] = Nuker.e("Z", (Object)module_C2B813, (long)9086011833528422416L, (long)l);
                settingArray3[2 ^ 3] = Nuker.e("Z", (Object)module_C2B813, (long)9088525913233425448L, (long)l);
                settingArray3[2] = Nuker.e("Z", (Object)module_C2B813, (long)9083161221939237681L, (long)l);
                settingArray3[3] = Nuker.e("Z", (Object)module_C2B813, (long)9085836374411479967L, (long)l);
                settingArray3[4] = Nuker.e("Z", (Object)module_C2B813, (long)9083573977180812702L, (long)l);
                settingArray3[5] = Nuker.e("Z", (Object)module_C2B813, (long)9082278965038525392L, (long)l);
                settingArray3[6] = Nuker.e("Z", (Object)module_C2B813, (long)9087629367828262325L, (long)l);
                settingArray3[7] = Nuker.e("Z", (Object)module_C2B813, (long)9085388525721477225L, (long)l);
                settingArray3[8] = Nuker.e("Z", (Object)module_C2B813, (long)9081965779370962163L, (long)l);
                settingArray3[9] = Nuker.e("Z", (Object)module_C2B813, (long)9082704671966250813L, (long)l);
                settingArray3[10] = Nuker.e("Z", (Object)module_C2B813, (long)9083773837824740198L, (long)l);
                settingArray3[11] = Nuker.e("Z", (Object)module_C2B813, (long)9082049378151701726L, (long)l);
                Nuker.e("\u00df", (Object)module_C2B813, (Object)settingArray3, (long)9086108193944013364L, (long)l);
                object = this = new RusherhackImpl2((String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)15422, (long)(0x4746497A645AAA62L ^ l)), (long)9089431465131546879L, (long)l)), (String)((Object)Nuker.e("\u00ce", (Object)Nuker.c("j", (int)32193, (long)(0x24B652E343F06B87L ^ l)), (long)9092462207521387022L, (long)l)));
                try {
                    try {
                        if (callSite == null) break block8;
                        if (Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)object, (long)9082414737934555612L, (long)l), (long)9085204089922957074L, (long)l) == false) break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Nuker.e("\u00ce", (Object)class_1512, (long)9088954299511645060L, (long)l);
                    }
                    Object object2 = this;
                    object = object2;
                    Nuker.e("\u00df", (Object)object2, (Object)object2, (long)9084513264800942303L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw Nuker.e("\u00ce", (Object)class_1513, (long)9088954299511645060L, (long)l);
                }
            }
            Object object3 = this = Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)object, (long)9082829436037215716L, (long)l), (long)9084536726632290857L, (long)l);
            while (Nuker.e("\u00df", (Object)object3, (long)9086251179174643834L, (long)l) != false) {
                Rusherhack$131 c_BA9177 = (Rusherhack$131)((Object)Nuker.e("\u00df", (Object)this, (long)9090367715037626189L, (long)l));
                try {
                    if (callSite != null) {
                        object3 = this;
                        Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)module_C2B813, (long)9083161221939237681L, (long)l), (Object)Nuker.e("\u00df", (Object)c_BA9177, (long)9088335297779012715L, (long)l), (long)9086667884251593429L, (long)l);
                        continue;
                    }
                    break block9;
                }
                catch (class_151 class_1514) {
                    throw Nuker.e("\u00ce", (Object)class_1514, (long)9088954299511645060L, (long)l);
                }
            }
            Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)Nuker.e("h", (long)9089814289059797505L, (long)l), (long)9090397494678296049L, (long)l), (long)9084183311745569281L, (long)l), (Object)Nuker.e("Z", (Object)module_C2B813, (long)9083161221939237681L, (long)l), (long)9086741619046590993L, (long)l);
        }
    }

    @Subscribe
    private void invoke133(EventRender3D object) {
        block14: {
            CallSite callSite;
            long l;
            block15: {
                block13: {
                    CallSite callSite2;
                    block12: {
                        l = a ^ 0x605625A1860AL;
                        callSite = Nuker.e("\u00ce", (long)3209455191051363961L, (long)l);
                        Nuker module_C2B813 = object2;
                        Object object2 = object;
                        object = module_C2B813;
                        try {
                            try {
                                callSite2 = Nuker.e("\u00df", (Object)((Boolean)((Object)Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object, (long)3213468556996922959L, (long)l), (long)3206735163943350906L, (long)l))), (long)3220183050713641690L, (long)l);
                                if (callSite == null) break block12;
                                if (callSite2 == false) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw Nuker.e("\u00ce", (Object)class_1512, (long)3220936496531697941L, (long)l);
                            }
                            callSite2 = Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object, (long)3214129361442665634L, (long)l), (long)3213833313377511396L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw Nuker.e("\u00ce", (Object)class_1513, (long)3220936496531697941L, (long)l);
                        }
                    }
                    if (callSite2 == false) break block15;
                }
                return;
            }
            CallSite callSite3 = Nuker.e("\u00df", (Object)object2, (long)3208002686996695101L, (long)l);
            Nuker.e("\u00df", (Object)callSite3, (Object)Nuker.e("\u00df", (Object)object2, (long)3220880502953980647L, (long)l), (long)3210292310741254720L, (long)l);
            Object object3 = object2 = Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object, (long)3214129361442665634L, (long)l), (long)3207584859041171640L, (long)l);
            while (Nuker.e("\u00df", (Object)object3, (long)3209300874993572587L, (long)l) != false) {
                class_2338 class_23382 = (class_2338)((Object)Nuker.e("\u00df", (Object)object2, (long)3221791360541879772L, (long)l));
                try {
                    if (callSite != null) {
                        object3 = object2;
                        class_2338 class_23383 = class_23382;
                        Nuker.e("\u00df", (Object)callSite3, (Object)class_23383, (boolean)Nuker.e("\u00df", (Object)class_23383, (Object)Nuker.e("Z", (Object)object, (long)3210001291176340951L, (long)l), (long)3206687329950452556L, (long)l), (boolean)(5 >> 2), (int)Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object, (long)3224371380237482829L, (long)l), (long)3224271084704174800L, (long)l), (long)3209083478955486079L, (long)l);
                        continue;
                    }
                    break block14;
                }
                catch (class_151 class_1514) {
                    throw Nuker.e("\u00ce", (Object)class_1514, (long)3220936496531697941L, (long)l);
                }
            }
            Nuker.e("\u00df", (Object)callSite3, (long)3206997185083213141L, (long)l);
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x3448F41F69D8L;
        Nuker module_C2B813 = this;
        module_C2B813.string125 = null;
        module_C2B813.string59 = null;
    }

    private List<class_2338> field605() {
        long l = a ^ 0x33F0F5EC3E39L;
        return WorldUtils.getSphere(Globals.mc.field_1724.method_24515(), ((Float)this.field327.getValue()).floatValue(), (Predicate<class_2338>)((Object)((class_2382)((Object)((Predicate<class_2338>)object -> {
            int n;
            block76: {
                block77: {
                    Object object3;
                    String[] stringArray;
                    long l;
                    block75: {
                        class_1934 class_19342;
                        block73: {
                            block74: {
                                CallSite callSite;
                                block71: {
                                    int n2;
                                    block72: {
                                        block70: {
                                            CallSite callSite2;
                                            block68: {
                                                block69: {
                                                    block66: {
                                                        block67: {
                                                            block64: {
                                                                block65: {
                                                                    Object object2;
                                                                    block62: {
                                                                        l = a ^ 0x520787A05BEAL;
                                                                        stringArray = FastBreak.field328();
                                                                        Nuker module_C2B813 = object3;
                                                                        object3 = object;
                                                                        object = module_C2B813;
                                                                        callSite = Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)Globals.mc, (long)-1052946656330346029L, (long)l), (Object)object3, (long)-1050596575135817583L, (long)l);
                                                                        callSite2 = Nuker.e("\u00df", (Object)callSite, (long)-1056207730673390967L, (long)l);
                                                                        try {
                                                                            block63: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    object2 = Nuker.e("\u00df", (Object)callSite, (long)-1050321411140557024L, (long)l);
                                                                                                    if (stringArray == null) break block62;
                                                                                                    if (object2 != false) break block63;
                                                                                                }
                                                                                                catch (class_151 class_1512) {
                                                                                                    throw Nuker.a(class_1512);
                                                                                                }
                                                                                                object2 = callSite2 instanceof class_2404;
                                                                                                if (stringArray == null) break block62;
                                                                                            }
                                                                                            catch (class_151 class_1513) {
                                                                                                throw Nuker.a(class_1513);
                                                                                            }
                                                                                            if (object2 == false) {
                                                                                            }
                                                                                            break block63;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw Nuker.a(class_1514);
                                                                                        }
                                                                                        n2 = ((class_265)((Object)Nuker.e("\u00df", (Object)callSite, (Object)Nuker.e("Z", (Object)Globals.mc, (long)-1052946656330346029L, (long)l), (Object)object3, (long)-1049401918911934364L, (long)l))).method_1110();
                                                                                        if (stringArray == null) break block64;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw Nuker.a(class_1515);
                                                                                    }
                                                                                    if (n2 == 0) break block65;
                                                                                }
                                                                                catch (class_151 class_1516) {
                                                                                    throw Nuker.a(class_1516);
                                                                                }
                                                                            }
                                                                            object2 = false;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw Nuker.a(class_1517);
                                                                        }
                                                                    }
                                                                    return (boolean)object2;
                                                                }
                                                                n2 = ((Boolean)((Nuker)object).string61.getValue()).booleanValue();
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (stringArray == null) break block66;
                                                                            if (n2 != 0) {
                                                                            }
                                                                            break block67;
                                                                        }
                                                                        catch (class_151 class_1518) {
                                                                            throw Nuker.a(class_1518);
                                                                        }
                                                                        n2 = GlobalsImpl11.string48((class_2338)object3);
                                                                        if (stringArray == null) break block66;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw Nuker.a(class_1519);
                                                                    }
                                                                    if (n2 != 0) {
                                                                    }
                                                                    break block67;
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw Nuker.a(class_15110);
                                                                }
                                                                return (2 & 5) != 0;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw Nuker.a(class_15111);
                                                            }
                                                        }
                                                        n2 = ((Rusherhack$227)((Object)((Object)((Nuker)object).field143.getValue()))).equals((Object)Rusherhack$227.SELECTIVE) ? 1 : 0;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (stringArray == null) break block68;
                                                                    if (n2 != 0) {
                                                                    }
                                                                    break block69;
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw Nuker.a(class_15112);
                                                                }
                                                                n2 = callSite2.equals(((Nuker)object).string59);
                                                                if (stringArray == null) break block68;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw Nuker.a(class_15113);
                                                            }
                                                            if (n2 == 0) {
                                                            }
                                                            break block69;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw Nuker.a(class_15114);
                                                        }
                                                        return 3 >> 2;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Nuker.a(class_15115);
                                                    }
                                                }
                                                n2 = ((Rusherhack$227)((Object)((Object)((Nuker)object).field143.getValue()))).equals((Object)Rusherhack$227.WHITELIST) ? 1 : 0;
                                            }
                                            try {
                                                try {
                                                    if (stringArray == null) break block70;
                                                    if (n2 != 0) {
                                                    }
                                                    break block71;
                                                }
                                                catch (class_151 class_15116) {
                                                    throw Nuker.a(class_15116);
                                                }
                                                n2 = ((Nuker)object).invoke28.contains((class_2248)((Object)callSite2)) ? 1 : 0;
                                            }
                                            catch (class_151 class_15117) {
                                                throw Nuker.a(class_15117);
                                            }
                                        }
                                        try {
                                            try {
                                                if (stringArray == null) break block72;
                                                if (n2 != 0) break block71;
                                            }
                                            catch (class_151 class_15118) {
                                                throw Nuker.a(class_15118);
                                            }
                                            n2 = 5 >> 3;
                                        }
                                        catch (class_151 class_15119) {
                                            throw Nuker.a(class_15119);
                                        }
                                    }
                                    return n2 != 0;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                class_19342 = Globals.mc.field_1761.method_2920();
                                                if (stringArray == null) break block73;
                                                if (class_19342 == class_1934.field_9215) {
                                                }
                                                break block74;
                                            }
                                            catch (class_151 class_15120) {
                                                throw Nuker.a(class_15120);
                                            }
                                            reference tmp0 = Nuker.e("\u00df", (Object)callSite, (Object)Nuker.e("Z", (Object)Globals.mc, (long)-1052946656330346029L, (long)l), (Object)object3, (long)-1057031015382392486L, (long)l) - 0.0f;
                                            n = tmp0 == 0 ? 0 : (tmp0 < 0 ? -1 : 1);
                                            if (stringArray == null) break block75;
                                        }
                                        catch (class_151 class_15121) {
                                            throw Nuker.a(class_15121);
                                        }
                                        if (n < 0) {
                                        }
                                        break block74;
                                    }
                                    catch (class_151 class_15122) {
                                        throw Nuker.a(class_15122);
                                    }
                                    return (3 ^ 3) != 0;
                                }
                                catch (class_151 class_15123) {
                                    throw Nuker.a(class_15123);
                                }
                            }
                            class_19342 = ((Nuker)object).field317.getValue();
                        }
                        n = ((Boolean)((Object)class_19342)).booleanValue();
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (stringArray == null) break block76;
                                    if (n != 0) {
                                    }
                                    break block77;
                                }
                                catch (class_151 class_15124) {
                                    throw Nuker.a(class_15124);
                                }
                                double d = (double)((class_2382)object3).method_10264() - Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)Globals.mc, (long)-1052040489463468564L, (long)l), (long)-1045950415976153687L, (long)l);
                                n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                if (stringArray == null) break block76;
                            }
                            catch (class_151 class_15125) {
                                throw Nuker.a(class_15125);
                            }
                            if (n < 0) {
                            }
                            break block77;
                        }
                        catch (class_151 class_15126) {
                            throw Nuker.a(class_15126);
                        }
                        return (2 & 5) != 0;
                    }
                    catch (class_151 class_15127) {
                        throw Nuker.a(class_15127);
                    }
                }
                n = 1;
            }
            return n != 0;
        })))));
    }

// [decompilation] body replaced: obfuscated control flow
    private class_2338 field389() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void field414(EventQuit object) {
        long l = a ^ 0x140293F25A83L;
        Nuker module_C2B813 = object2;
        Object object2 = object;
        object = module_C2B813;
        ((Nuker)object).string59 = null;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x3C581FF68ACBL;
        return this.field72.getDisplayValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field576(EventMouse$Key object) {
        CallSite callSite;
        Object object2;
        long l;
        block19: {
            CallSite callSite2;
            Object object3;
            CallSite callSite3;
            block18: {
                CallSite callSite4;
                block17: {
                    l = a ^ 0x56D4CBC97B6EL;
                    callSite3 = Nuker.e("\u00ce", (long)-3319591634683913443L, (long)l);
                    Nuker module_C2B813 = object2;
                    object2 = object;
                    object = module_C2B813;
                    try {
                        try {
                            try {
                                callSite4 = Nuker.e("\u00df", (Object)object2, (long)-3327426783359465790L, (long)l);
                                if (callSite3 == null) break block17;
                                if (callSite4 != false) return;
                            }
                            catch (class_151 class_1512) {
                                throw Nuker.e("\u00ce", (Object)class_1512, (long)-3326147815247967119L, (long)l);
                            }
                            object3 = object2;
                            if (callSite3 == null) break block18;
                        }
                        catch (class_151 class_1513) {
                            throw Nuker.e("\u00ce", (Object)class_1513, (long)-3326147815247967119L, (long)l);
                        }
                        callSite4 = Nuker.e("\u00df", (Object)object3, (long)-3327292594338245562L, (long)l);
                    }
                    catch (class_151 class_1514) {
                        throw Nuker.e("\u00ce", (Object)class_1514, (long)-3326147815247967119L, (long)l);
                    }
                }
                try {
                    if (callSite4 != (3 & 5)) return;
                    object3 = Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object, (long)-3326546304529290275L, (long)l), (long)-3322343541384933602L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw Nuker.e("\u00ce", (Object)class_1515, (long)-3326147815247967119L, (long)l);
                }
            }
            try {
                if (object3 != Nuker.e("h", (long)-3325191334718302755L, (long)l)) {
                    return;
                }
            }
            catch (class_151 class_1516) {
                throw Nuker.e("\u00ce", (Object)class_1516, (long)-3326147815247967119L, (long)l);
            }
            callSite = callSite2 = Nuker.e("Z", (Object)Nuker.e("h", (long)-3315861599786728672L, (long)l), (long)-3323292174781155559L, (long)l);
            try {
                try {
                    if (callSite3 == null) break block19;
                    if (!(callSite instanceof class_3965)) return;
                }
                catch (class_151 class_1517) {
                    throw Nuker.e("\u00ce", (Object)class_1517, (long)-3326147815247967119L, (long)l);
                }
                callSite = callSite2;
            }
            catch (class_151 class_1518) {
                throw Nuker.e("\u00ce", (Object)class_1518, (long)-3326147815247967119L, (long)l);
            }
        }
        object2 = (class_3965)((Object)callSite);
        try {
            if (Nuker.e("\u00df", (Object)object2, (long)-3325217361145574374L, (long)l) != Nuker.e("h", (long)-3323204865041805630L, (long)l)) return;
            Nuker.e("U", (Object)object, (class_2248)((Object)Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)Nuker.e("h", (long)-3315861599786728672L, (long)l), (long)-3321639698390601385L, (long)l), (Object)Nuker.e("\u00df", (Object)object2, (long)-3315831189680145137L, (long)l), (long)-3319290190435942379L, (long)l), (long)-3327143654306756083L, (long)l)), (long)-3316443945988104153L, (long)l);
            Object object4 = object;
            Nuker.e("\u00df", (Object)object4, (Object)Nuker.e("h", (long)-3314920074182577757L, (long)l), (Object)((String)((Object)"Set Nuker selective block to ") + (String)((Object)Nuker.e("\u00df", (Object)Nuker.e("\u00df", (Object)Nuker.e("Z", (Object)object4, (long)-3316443945988104153L, (long)l), (long)-3320899510184262118L, (long)l), (long)-3321937715836985971L, (long)l))), (int)object.hashCode(), (long)-3315954845358636659L, (long)l);
            return;
        }
        catch (class_151 class_1519) {
            throw Nuker.e("\u00ce", (Object)class_1519, (long)-3326147815247967119L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private void field631(class_3965 var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x686F;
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
                throw new RuntimeException("org/rusherhack/client/impl/Nuker", exception);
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
            Nuker.c[n2] = Nuker.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Nuker.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Nuker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43A3;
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
                throw new RuntimeException("org/rusherhack/client/impl/Nuker", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Nuker.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Nuker.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Nuker" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 44;
            case 1 -> 47;
            case 2 -> 16;
            case 3 -> 45;
            case 4 -> 31;
            case 5 -> 54;
            case 6 -> 6;
            case 7 -> 51;
            case 8 -> 56;
            case 9 -> 29;
            case 10 -> 24;
            case 11 -> 55;
            case 12 -> 13;
            case 13 -> 34;
            case 14 -> 4;
            case 15 -> 2;
            case 16 -> 49;
            case 17 -> 26;
            case 18 -> 37;
            case 19 -> 43;
            case 20 -> 60;
            case 21 -> 58;
            case 22 -> 35;
            case 23 -> 32;
            case 24 -> 12;
            case 25 -> 46;
            case 26 -> 57;
            case 27 -> 38;
            case 28 -> 36;
            case 29 -> 52;
            case 30 -> 53;
            case 31 -> 0;
            case 32 -> 28;
            case 33 -> 5;
            case 34 -> 25;
            case 35 -> 50;
            case 36 -> 61;
            case 37 -> 42;
            case 38 -> 48;
            case 39 -> 18;
            case 40 -> 59;
            case 41 -> 39;
            case 42 -> 33;
            case 43 -> 27;
            case 44 -> 9;
            case 45 -> 15;
            case 46 -> 8;
            case 47 -> 3;
            case 48 -> 19;
            case 49 -> 62;
            case 50 -> 17;
            case 51 -> 40;
            case 52 -> 23;
            case 53 -> 63;
            case 54 -> 22;
            case 55 -> 30;
            case 56 -> 20;
            case 57 -> 7;
            case 58 -> 14;
            case 59 -> 21;
            case 60 -> 1;
            case 61 -> 41;
            case 62 -> 10;
            default -> 11;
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
        Nuker.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "bm6h\r\u0017bm!4\u0001\u0018x&!*\u0001\r\u007fWp~TH(k.'\u0013\rS:zrW";
        objectArray[1] = "Q\nf\t\u0010[M\u0010dU\nO]\u0013/D\u000eG[\u0016u\t\u000bCN\u0014/\u0217";
        objectArray[2] = Integer.TYPE;
        Nuker.k[2] = "java/lang/Integer";
        objectArray[3] = "H>*9[\u0017T$(eA\u0003D'ctE\u000bB\"99H\u0012Nb,tJ\u0007T?\"eZLP#?{MLn\u0001$o@\fd $rG\u0016k);rE";
        objectArray[4] = "^\u0003\u001f5kH^\u0003\bigGDH\bwgRC9\\)6\u0013";
        objectArray[5] = "Y%ei\u0005 Y%r5\t/Cnr+\t:D\u001f\"vX";
        objectArray[6] = "\u001fQe'\u0002/\u001fQr{\u000e \u0005\u001are\u000e5\u0002k&=Y";
        objectArray[7] = "{cu\u000f\u0004}gywS\u001eiwz<B\u001aaq\u007ff\u000f\u001fed}<\u0263";
        objectArray[8] = "\u000eH;\u0000m\u0000\u0012R9\\w\u0014\u0002QrMp\u0007\u0004\u0014/Kk\u0001\bT;\u0000Z\u001b\u0014W\u000fKk\u0001\bT;";
        objectArray[9] = "\u0013v~>j]\u000fl|bpI\u001fo7swZ\u0019*jul\\\u0015j~>KM\bpp~\u007f";
        objectArray[10] = "`\\\u001e]D-kS\u000f\u0012%#`X\u000bH";
        objectArray[11] = "b^b3\"Xb^uo.Wx\u0015uq.B\u007fd .y";
        objectArray[12] = "c.\"Jz\tc.5\u0016v\u0006ye5\bv\u0013~\u0014`W/";
        objectArray[13] = "J;PB\u0005YJ;G\u001e\tVPpG\u0000\tCW\u0001\u0015^^\b";
        objectArray[14] = Void.TYPE;
        Nuker.k[14] = "java/lang/Void";
        objectArray[15] = "?M\u0019y!V?M\u000e%-Y%\u0006\u000e;-L\"w^nz\n";
        objectArray[16] = "\u00144xxD^\u00144o$HQ\u000e\u007fo:HD\t\u000e=d\u001f\u000e";
        objectArray[17] = "FPHFSPFP_\u001a__\\\u001b_\u0004_J[j\r]\u000f";
        objectArray[18] = "JIsC(4JId\u001f$;P\u0002d\u0001$.Ws1^q";
        objectArray[19] = "<\u0013i\n\f\u0005<\u0013~V\u0000\n&X~H\u0000\u001f!)/\u0011XZ";
        objectArray[20] = "\u0014\u0006R\u0005n!\b\u001cPYt5\u0018\u001f\u001bHp=\u001e\u001aA\u0005u9\u000b\u0018\u001b\u01bb";
        objectArray[21] = "d`2HA\u001b\u0011@9GPTlX*@Y\u001d\u0004";
        objectArray[22] = "\u0014j[c\u00189\u0014jL?\u00146\u000e!L!\u0014#\tP\u001d~@`";
        objectArray[23] = "|/\fX4S|/\u001b\u00048\\fd\u001b\u001a8Ia\u0015JEj\u0002";
        objectArray[24] = Boolean.TYPE;
        Nuker.k[24] = "java/lang/Boolean";
        objectArray[25] = "3V\u001a/`\u000f/L\u0018sz\u001b?OSb~\u00139J\t/{\u0017,HS\u0240";
        objectArray[26] = "\u001e_i\u0006;F\u0002EkZ!R\u0012F K%Z\u0014Cz\u0006(C\u0018\u0003ID&Q\u0010A}";
        objectArray[27] = "m\u001ae2rRm\u001arn~]wQrp~Hp #/&\u001f`\u0013pold1K!";
        objectArray[28] = ":gJ}jv&}H!pb6~\u00030wq0;X'qo&;y:uf'";
        objectArray[29] = "1\u0005g\u0018\u007f!/\r}W\u001d=(\u0010";
        objectArray[30] = "I\u0011C\u001f^eW\u0019YP9dF\u0002T\n\u001fb";
        objectArray[31] = "t{IRP#haK\u000eJ7xb\u0000\u001fM$~']\u0019V\"rgIRl#vkK\u000eq3o}G\u0012E";
        objectArray[32] = "%^\u001a-\u001c`.Q\u000bb{b;Z\u000b)@";
        objectArray[33] = "\u0018\tM\u0014\u001eV\u0013\u0006\\[rU\u001d\u0004^\u0014^";
        objectArray[34] = "|)\u0007~6ab!\u001d1[{z$\u0014|l}y&";
        objectArray[35] = "\u0002\u001d >Pw\u001e\u0007\"bJc\u000e\u0004isNk\b\u00013>Cr\u0004A\u0015eQj\b\u001d\u000fqAi,?\u000e";
        objectArray[36] = "aJ\u00127-\u000f}P\u0010k7\u001bmS[z3\u0013kV\u00017>\ng\u0016\u0006`,\u000ekU[P\r\u0015zY\u0001p0\u0014CY\u001bx8\u001f|";
        objectArray[37] = "!X0!-\u000b!X'}!\u0004;\u0013'c!\u0011<bv;s";
        objectArray[38] = "3t7\u0007D<3t [H3)? EH&.Nq\u001a\u0011g";
        objectArray[39] = Float.TYPE;
        Nuker.k[39] = "java/lang/Float";
        objectArray[40] = "@p\u0012 <TK\u007f\u0003oTTEp\u0010";
        objectArray[41] = "1\u00004_z\u0017-\u001a6\u0003`\u0003=\u0019}\u0012g\u0010;\\ \u0014|\u00167\u001c4_J\r1\u001e6\u0010f1;\u0006'\u0018f\u0005";
        objectArray[42] = ")Gm(\bm5]ot\u0012y%^$e\u0016q#[~(\u0013u6Y$\u03b6";
        objectArray[43] = "L7)|T'P-+ N3@.`1J;F+:|G\"Jk=7R&J+)|e=O*<\u0001C&W, 5";
        objectArray[44] = "5#s^|p\u001c\u001aoD~,\u0006\u000e\u007fG5=\u0001\u001dy\u0002h;\u001a\u001buB|p=\nhXr0\tT";
        objectArray[45] = "XJ\u0011{(SDP\u0013'2GTSX66ORV\u0002{3KGTX'?HS]\u0004{\u0143";
        objectArray[46] = "Od\u001d\u0012RwDk\f]/oWl\u0005\u0014";
        objectArray[47] = "j8\u000e\u0003fvv\"\f_|bf!GNxj`$\u001d\u0003}nu&G\u00d6";
        objectArray[48] = "\u0019\u0010\u0000\u00168;\u0005\n\u0002J\"/\u0015\tI[&'\u0013\f\u0013\u0016##\u0006\u000eI\u0264";
        objectArray[49] = "u@N v\u0001iZL|l\u0015yY\u0007mh\u001d\u007f\\] m\u0019j^\u0007\u03fd";
        objectArray[50] = "\u0005RC%\r \u0019HAy\u00174\tK\nh\u0013<\u000fNP%\u001e%\u0003\u000eGd\u00113\u0003G\nA\f:\u0004cKe\u0019<\rUVj\u000b<\u0005N";
        objectArray[51] = "0k>=s],q<aiI<rwpnZ:7*vsA>u0id\u0006\u0016J<ahI3p#rcD:";
        objectArray[52] = "6$\"2w\"*> nm6:=k\u007fi><812l:):k\u03d6";
        objectArray[53] = "8Bv\u0003\u0019\f8Ba_\u0015\u0003\"\taA\u0015\u0016%x0\u001f@]";
        objectArray[54] = "]\u0017\u0001<\u001ftC\u001f\u001bsWtY\u0015\u00034^o\u00194\u00182]dV\u0018$(Aq[\u001f\u0012/";
        objectArray[55] = "t|x66\u000ehfzj,\u001axe1{(\u0012~`k6\u041b";
        objectArray[56] = "N\u0014\u0018$J\u0013R\u000e\u001axP\u0007B\rQiT\u000fD\b\u000b$Q\u000bQ\nQ\u01a2";
        objectArray[57] = "F{C\r'>C4s\u0005e2";
        objectArray[58] = ";\u0002cO[|'\u0018a\u0013Ah7\u001b*\u0002E`1\u001epOHy=^q\b\u0007~=\u001e`\u000e^'7\u001fj\u0015Lq ^G\u000eG}1\bp J}=\u001fj";
        objectArray[59] = "\u001b\u000f<Lv\u0013\u0007\u0015>\u0010l\u0007\u0017\u0016u\u0001h\u000f\u0011\u0013/Lm\u000b\u0004\u0011u\u0575";
        objectArray[60] = Double.TYPE;
        Nuker.k[60] = "java/lang/Double";
        objectArray[61] = "r\u0002A\u001akXn\u0018CFqL~\u001b\bWv_x^UQmYt\u001eA\u001aUDn\u0004uQmYt\u001eA";
        objectArray[62] = "*GoeM\u000e6]m9W\u001a&^&(S\u0012 [|e^\u000b,\u001bn.^\u000f0GmeR\u0014!@d.\u00116*Q}'Z";
        objectArray[63] = "u@\u001cD\u000f]\\y\u0000^\r\u0001Fm\u0010]F\u0010A~\u0016\u0018\u001b\u0016Zx\u001aX\u000f]}i\u0007B\u0001\u001dI7";
        objectArray[64] = "\u0012;V\r=f\u000f.\u000e/|k\u0017(";
        objectArray[65] = "m\u00141Q'jq\u000e3\r=~a\rx\u001c:mgH?\u0011!zp\u00007\u001c0l,/\u0004\u001a3zp\u00038\u001c0~`\n3";
        objectArray[66] = "=Yjk\u0003\r!Ch7\u0019\u00191@#&\u001d\u00117Eyk\u0010\b;\u0005~<\u0002\f7F#\f7\u00117Gi\u0017\u0014\u001f;Xy7\b\\\u0013Hn \u0002\u000b=Y";
        objectArray[67] = "(\u000f\u0015\u0019\u0011Q4\u0015\u0017E\u000bE$\u0016\\T\u000fM\"\u0013\u0006\u0019\u0002T.S\u0011X\rB.\u001a\\t\fJ!\u0014\u0015B\u0011E3\u0014\u001dY";
        objectArray[68] = "/\u001dx\"}J3\u0007z~g^#\u00041ocV%\u0001k\"fR0\u00031\u028c";
        objectArray[69] = "*gR\u0011Z\b6}PM@\u001c&~\u001b\\D\u0014 {A\u0011I\r,;SZI\t0gP\u0011E\u0012!`YZ\u00060*q@SM>$aPXG\u000f<";
        objectArray[70] = "r<0Lj.n&2\u0010p:~%y\u0001w)x`\"\u0016q7n`\u0014\rt4o\u001b#\u000bt(";
        objectArray[71] = "}`\u0000v8U}`\u0017*4Zg+\u001744O`ZFnm\f";
        objectArray[72] = "k\u001f#Idgw\u0005!\u0015~sg\u0006j\u0004z{a\u00030I\u0450";
        objectArray[73] = "0B>\u0014\u001e\u000b0B)H\u0012\u0004*\t)V\u0012\u0011-x{\u0003@V";
        objectArray[74] = "\u000en\u00020=\t\u000en\u0015l1\u0006\u0014%\u0015r1\u0013\u0013TG'bR";
        objectArray[75] = "M\u000f\u001cq@^M\u000f\u000b-LQWD\u000b3LDP5Zi\u0018";
        objectArray[76] = "C2r\u000e\u0005\u001e_(pR\u001f\nO+;C\u001b\u0002I.a\u000e\u0016\u001bEn`T\u001e\u0007_nBO\u0005\u0007H\u0015aI\u001b\u0018";
        objectArray[77] = "_::\u001eZIA2 Q\u0012I[88\u0016\u001bR\u001b\u000b>\u001a\u0010UV:8\u001a";
        objectArray[78] = "usfNT}iid\u0012Niyj/\u0003Ja\u007fouNGxs/g\u0005G|osdNKg~tm\u0005\b\\uff\fCixmd-Ilomd";
        objectArray[79] = "\u000f\u00056Zq+\u0013\u001f4\u0006k?\u0003\u001c\u007f\u0017o7\u0005\u0019%Zb.\tY4\u0002f0\u0014\u0004\u007f\u0017o7\u0005\u0019%Zj0\u0010\u0002%ZF(\u0005\u0019%9l+\u0013\u0012u?f'";
        objectArray[80] = "0o\u0003m@(0o\u00141L'*$\u0014/L2-UBq\u0018q";
        objectArray[81] = "X\u0015}@\u001b<D\u000f\u007f\u001c\u0001(T\f4\r\u0006;RIt\u0001\u001d Q\u000ey\u000f\u001d X\t4 \u0006=^\u0001s\r\b=^\bt:\u00109R";
        objectArray[82] = "\u0000+xZ\u0018&\u0000+o\u0006\u0014)\u001a`o\u0018\u0014<\u001d\u0011>GL";
        objectArray[83] = "M-\u0019d\u000ejQ7\u001b8\u0014~A4P)\u0010vG1\nd\u001doKq\f/\u0012{G-P\u0003.zL;\u001b8\u0019m\u0011\u001b";
        objectArray[84] = "u+\fn\u0018Nu+\u001b2\u0014Ao`\u001b,\u0014Th\u0011LuM\u0010";
        objectArray[85] = "?nffz\t#td:`\u001d3w/+d\u00155rufi\f92d>m\u0012$o/:m\u00124ysfM\n5ru\u001am\u00124ys{L";
        objectArray[86] = "\u0002T*|]\u0005\u001eN( G\u0011\u000eMc1C\u0019\bH9|m";
        objectArray[87] = "qc\u001a\u0007\b\u001f#t\u001e\u0014\u0002v\u0014\u0004Y\u0005\u0015L1o\u0010\t\u0003IH~L\u0006\r\u0010\"t\u0010\u000f\u0003v";
        objectArray[88] = "0ua\u001cE\u00193k!X#\u00b2\rffVZ\u0004ca [C";
        objectArray[89] = "9~9*\u0001]yy`%y\fkt[9\u0013>jd|%\u001f\n|\u00189{\u0000\u000fxy:9H]w\u001816\u001e^gt85\u001d\u001a\u0007";
        objectArray[90] = "\u001a\u0019\u001ad\f~\u0013J\u001a\u001d\u0000`\u001a\u001fIJW;FE\u0015\u001d\u0003cH\u0002Gb\n0H";
        objectArray[91] = "x9.Y\u0018}|k6Ug\u04e0\u0006(yP\u0016cg/*X\u0016\u0005yfq\u0018\u0001d~5y\u0018g";
        objectArray[92] = "^}<\u001f\flS/|C18Zo#\u001d]\n\u000e,|J\n]U#s\u0015\f2Qby\u00191";
        objectArray[93] = "\b\u0016)&m?\u000b\bib\u000b\u05065\u001a(\";?Q\u00183edN";
        objectArray[94] = "|\u001eIO6){XDVZ(m\u001e'_>:m86|Z~q\u001cA\u000bj#yX\u00166";
        objectArray[95] = "h\u007fw==&&{\u007f0B\u0001T_J\u0004\u001e\u001bGV\u0007>&*kd{p\"\"f";
        objectArray[96] = "F*SD4I\f{F\u0013RN\u0010mL\u0013>|A(\u001dHh+D`RLo\u001b\u0019h\u0016\u001bR";
        objectArray[97] = "yK40NQ)J:'\u0007;\u04d6sap\u0004F!\u001940MA;s";
        objectArray[98] = "cVj#I</R:!5z3U_yN`4HeyIp^\u00108cIb=Sx{Rz^\u0014~s\u000e}cXz#\f\u0001";
        objectArray[99] = "\u0006\u000f\rF\u001dv\u0005\u0011M\u0002{\u0172;]\tW@{\u0006\u0011\r\u0007B";
        objectArray[100] = "P\u0010\u0002ej:U\u0002B<\u0001\"Q\u0015\u00168h.h\u001b\u0016(lHY\u000eN/<y]\u0014\u001e:\u0001";
        objectArray[101] = "`M\u0017>e*.I\u001f3\u001a\tQh;\u0001^\u0017Jug=~&cV\u001bsz.n";
        objectArray[102] = "[\u0014]\u001f]D\rLX\u001d \u001f\nUA\u0003L-Y\u0010\u0019X K\u000eIA\u0014\u001fC\u000eE_d\u0011\b\u0000\u0012A\b\u0018\u000b\u0003V!";
        objectArray[103] = ">A\u001eON$>ENw5\u0006\rb\u007f\n\u000e*{\u0001\u0010\n\nz";
        objectArray[104] = "wMX!S]-\u0018\u000f;\\9%\u0014W<XX(\b1\u007fXC%\u0001@q\f^%s^<\rCsBZ&]VN";
        objectArray[105] = "Vl\n#{oUrJg\u001dwki\u00038-~\u000bhL%}\u001e\u0001q\u0010i}~\u0000>\r9\u001d";
        objectArray[106] = "\u001a'Z\u0006a\u0016\u0007eZY\nR\u00190D\u0012RG\u0003 J\u0005\n\u0017\t%\u001fT:J\u0001aHieRD!\u001aXaH\u00144'";
        objectArray[107] = "\u0002\\\u0019j\u000f\u007f\u001dA\u000ens*\u0017A!r\u0014& T\u0014~\u001a>\u0006=\nq\u001c{\u0002MZzH=zT\u000bj\u0016xKYY*JE";
        objectArray[108] = "@\u0004^ux\u001bB\u0005\u0019u\u0013\u000eU\u0005Bm\u007f<\u0002E\u00137(kA\u0016[0j\u0000\b\u001aM5\u0013\u0013E\u0005]ac\u0011DB]\n";
        objectArray[109] = "G9^~).M=\t#P\u04ac+(Qtn4[xZ (LD;\tam}@!YtP";
        objectArray[110] = "XH\u0013Dp$\u0001H\u0017\u001e8\u001b\u000eC\u000e:`g\u001bO\u0002$ur\nMrFlc\fP\u0000\u001chg\u0005Wr";
        objectArray[111] = "v{{Drmsi;\u001d\u0019ay}v\u0019^q\u0010vwHc\"!rm\u0018v\u001fv{{Drmsi;\u001d\u0019";
        objectArray[112] = "t]#m-40\u001d'?<Kaa6bx:+\u000011p:M\u001exj0-,\u0019+b0K";
        objectArray[113] = "L\u0012\u0011w\u007fpJ]\u0013a$N>knT\b\u0015)/\u00102}6O\u0011\u0016}\u007f \u0014";
        objectArray[114] = "\u0002mav\u0018\u0016\u0004\"c`C(\\*5oDA_P`\u007f\\\u0010\u0006`=w\u0018G;";
        objectArray[115] = "\u0003!X@&K\u000b!T^V\u001aS%\\L\u0001I\u0002p\b g\u001dR(H\u001fo\u001d^6";
        objectArray[116] = "d\u0003\u001f4C\n\u007f\u001a]n|\rf\u0016\u001dg\u0019\u0001f\u0001\u000en|U=\u0004\np\r\u0007?G\u001es|\b~\u0005Y5\u001a\u0013gG\u0003\n";
        objectArray[117] = "CyF\u0018\u0011XAf\\OK6\u001f{^E\u0011Z-/\u001b\u001cN6\u0015j\u001e_K\u0007\u0011pNJv";
        objectArray[118] = "\u000b\u00135=D\u0015\f\u0016<;\u0007/\u03fa)`zRRH\u0013g\u007f[T\u000b";
        objectArray[119] = "\u0012IEP{uRF_Dj\u0004NHR]vh|\u001f\u0010\u0007(8+\u001c@P\u007f5[\u0018GV,9+JJR/|[\u001aA\u0006i\u0004QIB\\wn[\u0015KR\u0011";
        objectArray[120] = "@x5<kf\fq.+\u0014~Fw45}}<\"$-,$\f\u007f,i{\u0019";
        objectArray[121] = "}5\u0012\u000b\u000e\u0018{mQ\u0004Rc+:S?\b\u001f%0IvZ\u0012:o\u0012F\u0007\u001a~8/";
        objectArray[122] = "w||\u0012\u000b_+.!\r5\\+9y\u0016Xr ;T\u0011RV.\u001cb\u001cIP\u0015=s\u0019TV1&y\u0013uT++z\u0018O=v|aES_<-t\u00125";
        objectArray[123] = "5wrd\u001axuxhp\u000b\tivei\u0017e[!'3H5\f\" 1\rhfw`x\nr\f";
        objectArray[124] = "\u0000-4hHDL)dj4\u0016P.\u00132O\u0001Y;.\r]\u001d@?_,\u0005@L4>+VHLR";
        objectArray[125] = "@\u000eM\u001092C\u001b\u0011\u0004\\)N\u0002\u000bkc&Y\u0019\u0005\u001amrD\u0019w";
        objectArray[126] = "Po\b+L\u0002Wj\u0001-\u000f8\u02cdU\u001b-D\u0003\u000b%\u001b/\u0006\u0002i";
        objectArray[127] = "MC}Ir\u000bK\u001b>F.p\u001bL<~b\f\bF&4&\u0001\n\u0019}\u0004{\tNN@";
        objectArray[128] = "=WQ\u0006W'h\u0017\u0018\u0001MMa\u0003\u0015\u001bQ!S_TE\nM=\u0002\u0002\u0016\\<}\r\u0018\u0002MM";
        objectArray[129] = "Ea\u0007H:\n\u001b;B\r0o\u00063TS0\u0013\u0011$`_7\u0013\u001d8TIKVC'QM*U\u0001o\u0003BK^\u000e9\u0000R'W\r:D2";
        objectArray[130] = "P|\tBwDV*\u0011UJ\u0016Zl\"C6\u0010Kq\u001fB\u000f\u0010Qy\u0017I0yOq\u0004[6CPl\u0013_J";
        objectArray[131] = "q\u001booCqr\u000e3{&l{\u001c\u0013yVp\u0012\b)(\\1#\f3xI\f";
        objectArray[132] = "\u0007jo\u0014_\u001d\u0005q(K.\u0012\u0000}x^.H\u0016w*DBA\u0015tn$";
        objectArray[133] = "F\f\u0004L\u0013wF\bTtAaF\u001a\u0001\u000f,'R\t\u000e\u0006])\u0006\u0014\u000etCd\u0007\tXEG~W\u001ce";
        objectArray[134] = "IW~r\u001dD\u0014W'&\u001d5\u001cIr74R\u00003t,\u0011\u000b\bC$'EMp\\gt\u0004\bAX}$\u00115\u001fO'2C\u0004\u001bUw'~\f\u0001M#uNQ\t\ttHOG\u0017\b{$FD\u0014L\u001b";
        objectArray[135] = ">=\u000btL!<h\u001d3\u001cP]@:HH`z1K9J5lv\u001b";
        objectArray[136] = "N_|>Q{S\u001d|a:9AXl-:r^D:1V{]G~Q";
        objectArray[137] = "bUB1\u000e$8\u0000\u0015+\u0001@2\u0007GPS)!\u0000Y!]}<\u0000+?\u0010|!V\u001a;\n,4k";
        objectArray[138] = "y6\u000f/bj9/U7\u0007\u0411\tjT3u!u/\u0018*e)\t<\u0019n}%88\u0003>h\u0018";
        objectArray[139] = " [^zqr,TE\"\u001a*}EN{v\u0018 \u0002\u0014$\u001a tV\u0010djp\u007f\u0002V\u001c##{TDmc,a@U\u001c";
        objectArray[140] = "+G\u0007t`&!CP)\u0019\u02fcGT\u0014j{u,\u0004Ri D";
        objectArray[141] = "s<ug&:uzs=\u001a>`'vk].\t9gj{&c3;cu@s<ug&:uzs=\u001a";
        objectArray[142] = "\u0019)S\"po\u00119Tve\u0016\u01c0D^+e(X4\u000e 1n +Msp+\u0011/W#e\u0016";
        objectArray[143] = "h\t-8C2,\u000eot\u0010\u000f?\u0006~-\u001eX`]*tr6?YbxOr8\u001b.+";
        objectArray[144] = "eo8SlN)f#D\u0013jDV\u0006}Mx]\f$_s^fshVhI";
        objectArray[145] = "\u0007&\b_GAZ&Q\u000bG0T/\u0002\u0004B0\u0007'\u0015\bZB]#\u0011\u0001]0\u000f0\n^D\\\u00063\t\u001a$";
        objectArray[146] = "60K%zYcp\u0002\"`3jd\u000f8|_X8Na+36k\u0015i'Z3c\u0010b|3";
        objectArray[147] = "(0\\\b`H%b\u001cT]\u001c,\"C\n1.xa\u001c]ey/'\u001dW<\u001a$!\u001d\u000f]";
        objectArray[148] = "\u000f&\u0001plJ\u0006u\u0001\t`T\u000f R^7\u000fS{\u0005\tcW]=\\vj\u0004]";
        objectArray[149] = "aEw\"3 b[7fU\u04c6\\Eh7k),\u0015cc-";
        objectArray[150] = "[MFj\u0002+XS\u0006.d\u02fdfFChZe\u0000]Z*\u0000";
        objectArray[151] = "XaM%f8\u0018nW1wI\u0004`Z(k%67\u0018r5tabZtvtPf@$cI";
        objectArray[152] = "6r\u0002D#B} \nN\u0018\u001ek5\u0012Xt,<xH\u0007\u0018Bhw\u0003\u000e%\u0006o5O]\u0018";
        objectArray[153] = "'?\rGrT+0\u0016\u001f\u0019\fz!\u001dFu>-gF\u001d&ix9\u0012\u001fa\u0019(2FY\u0019\u0006ka\u0007\u001c(\u0002q1\u0012!";
        objectArray[154] = "\\P\u0018\u001fKm\u001c_\u0002\u000bZ\u001c\u0000Q\u000f\u0012Fp2\u0006MH\u0018,e\u0005\u001d\u001fO-\u0015\u0001\u001a\u0019\u001c!eS\u0017\u001d\u001fd\u0015\u0003\u001cIY\u001c\\S\u0017OFr^L\r\u0018\u001c\u001c";
        objectArray[155] = " HR.D?&C\u0004gJPxR4xJ?}D\u0004\u001fJ,%SU.N6uFh";
        objectArray[156] = "A:\u0003\u0019i6[ [\u0005\f<[1Z\u0006e?!dJ\u001e4f\u00119BZc[";
        objectArray[157] = "\n;.9'\fAi&3\u001cPW|>%pb\u00001d\u007f\u001c\u0004Hge\"p\rKd!B";
        objectArray[158] = "*\u0017?k^fv\u0005+a\u001a\u000bo\u0006-fZsz\u0006)fJz\u0013Et}\u001d6bG!kZf\u0013E5~\u00196#\u0018=:N\u000b*L9<\u001cz(\u0019/{L\u000b";
        objectArray[159] = "<2&\\\u001a\u0018=,$\u0019\u0007hj0'y\u0002\bh'6\"\u0003\u0007|g\"IJ\u000bjb[X\u0016\u0004d;1RJ\rj]bB\u0005\u0007}6eA\u0000Tz]8X\u0004Xt9:CC\u0007\u0005";
        objectArray[160] = "`\u0019`!%Fc\u0007 eC\u03da]\n krTlNq\"*";
        objectArray[161] = "A\u0012(O7.\u0011\u0019|\tO;C\n'\u0016#\t\u0017N}Os^\u0017\u00079IrnJ\u000f}\u001eO";
        objectArray[162] = "\u0014O)?\u0007wB\u0017,=z,E\u000e5#\u0016\u001e\u0012Nh}GIG\u0016:z\u00029\u0017\u001dn<z";
        objectArray[163] = "(rq)A*ur(}A[|px\u0013\u0013)v-t\u007f\u001a*ui\u0014";
        objectArray[164] = "lB\n\"R@<I^d*]z[\fxQ0<O\u001fwXA2\u001b\u0002w*_\u007f\u001a\u001f!\u001b[eJ\n\u001c";
        objectArray[165] = "-nG~NL2qA&4\b!wYus\u0018H*Uf\fKxw]\"[v-nG~NL2qA&4";
        objectArray[166] = "&S?i,_&Q}hN\u020fYX(83J+\u00181b+/";
        objectArray[167] = "Bzx5Y\u000f\u0002}!:!X\u0011`\u001f2EJ\u0011\u001c~2[\\\u000empfF\\|";
        objectArray[168] = "y\u0016\u0015-Z\u0011\"Q_|jF#\u0006I!=\u0011}U\u0014MZ\u00132\u0010\u0016t\u0011A:\u001a";
        objectArray[169] = "J\u001c\"\u0005\r?\u0011[hT=h\u0010\f~\tj?OQ%e\rd\u0001\u0007qX\u0001k\u001a_";
        objectArray[170] = "!*@1\u0017-\"h\u000e<l,>ySM\u001e,>\u007fX\"\u000el5r?|\u001e1hpSu\u001d2,\u0010";
        objectArray[171] = "xsE\u0016S\u001fzh\u0002I\"\u001agdAO^\u001ca\tXZ\u0018\u0000~t[OD\u0014\u001b";
        objectArray[172] = "WFsi\rqU]46||XPD=\u0018\u0015RAd$\u0000oP\u0004`2|zH\u0000wdM~RPbY";
        objectArray[173] = "^\u001cL\u0013he[\u0014I\u00183\f\b\u0013Vy(v\u0006\u0018E\"+=^\u000fLC,nV\u000f*";
        objectArray[174] = "Y\u007flQ\u0012|\u0012-d[) \u00048|ME\u0012St-\u0014)yT8gW\u0017/\f=e*\u0018,\t$l\u0015\u0010,\u0005:\u001cCG:\fy-N\u0015zPDvNV(\r#-\u0013E:i";
        objectArray[175] = "6K0d\u000651N9bE\u000f\u0193qe\"FhkIet\u0015rlq";
        objectArray[176] = "Hz|.\u0019\u0019\u0013=6\u007f)N\u0012j \"~\u0019L9yN\u0010D\u001ca(*C^\u00186&";
        objectArray[177] = "\u0017.\u0013\u001cL?N.\u0017F\u0004\u0000A%\u000e}XfB%\bJO\u0000\u0017,\u0017\u001dVqJ,NIV\u0000";
        objectArray[178] = "n5+' `<hp`]eh+r91W8m-nb\u0000i;b&49;%)0]1w0)>18t3m^";
        objectArray[179] = "\u0014\u0012i<\u0012\u001f\u0010Sc0/\u001e\u0017O=?xIM\u0019cSM@FMd<I\u0001LA";
        objectArray[180] = "]Gz>VO\u001c\u0012&,K \t\u000b'>T[d\u0014:yR\u001dU\u0010 )G ";
        objectArray[181] = "\\\u001a1\u0004L4\u0016K$S*=\u0003F5Y*g\u0015FuTFn\u0016E14";
        objectArray[182] = "C15WvQI5b\n\u000f\u0270/ :]1K_p1\tw3@3bH2\u0002D)2]\u000f";
        objectArray[183] = "\u0012Hly\u0013k\u0011V,=u\u0527/Ci{K%IXp9\u0011";
        objectArray[184] = "h?\u000em\u001dlny\b7!xv'\u0019p\u007f\u007fv=\u001d\f[z~!\u0016fQ&w/p";
        objectArray[185] = ",\t<\t&\u001dv\\k\u0013)ynZ)6%\u0002t]4\f%\u0005d7lQ?\u0005vT/\u0011'\u001en7lV-\u0018wS6\u0003z\u0002x7";
        objectArray[186] = "\u0014[\u007fgpu\u0014_/_(`\u0005Ex6+\u001aPU`gr*\r]$0O";
        objectArray[187] = "\u0013\"\u0011Ew;\u0010<Q\u0001\u0011\u0276./\u0016B~!\u00162TB!";
        objectArray[188] = "Z\u0007(]\u0019<\u0001@b\f)k\u0000\u0017tQ~<^@,=\u00158\u001d\u0001m\u0003C`\u0018\u0003";
        objectArray[189] = "E\u001e}e\u0005^F\u0000=!c\u01eexLytXSE\u0000}$Z";
        objectArray[190] = "UsH5U-Vm\bq3\u018ehxM7\rc\u000ecTuW";
        objectArray[191] = "[NzW&mXP:\u0013@\u0106f\u001c~F{`[Pz\u0016y";
        objectArray[192] = "iJli%D'NddZUaSu\u007f!8'Gfp(I)\u0013{pZWd\u0012f&kS~Bs\u001b";
        objectArray[193] = "\"AW\u001b&(=^QC\\s!@j\u00148o*<\r\f\"*z\fP\u0004f}G";
        objectArray[194] = "\u001d\u0011a&\f@\u001f\n&y}E\u0005&zn\u0001U~\u0004c*\u0007\u0019O\u0000yz\u0012$";
        objectArray[195] = "MT($q\"NJh`\u0017\u0521pR=!rnA_oa.SAI4ew?HJ7!\u0017";
        objectArray[196] = "#N=?Xy9Te#=R\u0004s@\u000fy\u0014#N=?Xy9Te#";
        objectArray[197] = "YHV\u001dS4]\t\\\u0011n5Z\u0015\u0002\u001e9b\u0000C]r\fk\u000b\u0017[\u001d\b*\u0001\u001b";
        objectArray[198] = "X)4@gV[7t\u0004\u0001\u026de:t\n0DT~%Ch";
        objectArray[199] = "j$hnrDi:(*\u0014\u017fW7($%Vfsym}";
        objectArray[200] = "n\u00172|TX$F'+2_8P-+^mi\u0015|w\r:n\u00172|TX$F'+2";
        objectArray[201] = "rJW\";\b2\u0014Q$m5\no{\u001d\u0007\f(KMf:LvMK0";
        objectArray[202] = "\u0012Dp*\u001eT\u0011Z0nx\u01d1/\u0016t;CY\u0012ZpkA";
        objectArray[203] = "z$.x7^zr}b0f9r{~(\u001a.eZ~>\u0002/\u001f+v)\r1n%\"4\rC`%&\"\u0000\"gv.\"fzvyg8\u0016\u007f}.u=frms$3\n{np`S";
        objectArray[204] = "g`tnD?#6>2TO1g3D[+3\nv6\u00064 e7cZ&=\n";
        objectArray[205] = "/Qhccy$Wh;\u0002t E25U#x\u0010mg\u0002t8\u0016l8a\u007f>\u00164";
        objectArray[206] = "#>W]p\u0000  \u0017\u0019\u0016\u048b\u001e2VY&\u0000z0M\u001ey";
        objectArray[207] = "$cM2%(.g\u001ao\\\u01b7HqX<93*{\\kd";
        objectArray[208] = "d\u000b\u0007vT4g\u0015G22\u02d2Y\u0018G<\u0003&h\\\u0016u[";
        objectArray[209] = "9[aF\u0002$r\tiL9xd\u001cqZUJ3Q)\u00079rm\u000f/EI\"f[i=Wd7Zp^\\b7\u0002\u0011RE!s] V_qf`";
        objectArray[210] = "\ny%H\u001a)\u000f-rSNI\u026d\u0013)R\nyBw+IM&3";
        objectArray[211] = "C3-\u001dJR@-mY,\u021c~eo_QB\u00140/\u0016VX";
        objectArray[212] = "1+\b\u0006$Kgs\r\u0004Y\u001bl{\u0010\u0011\u000eN<*H}2\u00174o\t\u001d`Jo(";
        objectArray[213] = "|\u0018;X\np*@>Zw+-Y'D\u001b\u0019z\u001e|\u001aGNy\u0018>N\r?+\u001a}Z\u000eN";
        objectArray[214] = "c}z[i1?)x\u001euU\u0005QL$]Uc}z[i1?)x\u001eu";
        objectArray[215] = "KYRF)\u000fHG\u0012\u0002O\u0109v\u000f\u0017U.\u001c\u0012UB\u00024\u0013";
        objectArray[216] = "\u0013\b\u00018\u0013gMRD}\u0019\u0002QZ[.$eVVS#\tkVVZ$b;IUE~_{\u0017SC(b}\u001b\u000eL$\u0003zH\u0006LB[sT\u000f\u0000r\u0006{\u0010X=s\u0010e\u0011WQz\u0013fU7";
        objectArray[217] = ":q65\";%l!1^|:|#63[%l#6?f$\u0010%.1?:`u%eyBj&&?g(`z/1\u0001sb-q>mza.5^";
        objectArray[218] = "\u000b5\u007f\u001fa\u0004\u0006g?C\\P\u000f'`\u001d0b[d?Ec5\r?oD$E]4;\u0002\\";
        objectArray[219] = "1&\u0013t~\u0012!2Q%\u0013\u000e;@U6+\u000b`y\u000eqaZ";
        objectArray[220] = ")>wvKl* 72-\u03c5\u0014>hc\u0013ednc7U\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[221] = "-vP\u001a\u001cx.h\u0010^z\u0390\u0010$T\u000bAu-hP[C";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Nuker.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Nuker.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Nuker.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Nuker.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Nuker.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Nuker.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Nuker.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Nuker.o(clazz3, string2, clazz2)) != null) {
                    Nuker.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Nuker.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Nuker.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Nuker.D(741274923422460L, 0L);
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
        Method method = Nuker.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Nuker.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Nuker.C(l, l2);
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
                clazz3 = Nuker.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Nuker.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Nuker.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Nuker.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Nuker.D(741274923422460L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Nuker.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Nuker.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Nuker.D(741274923422460L, 0L);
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
            if (c == 'Z' || c == 'U' || c == 'h' || c == '\u00f4') {
                field = Nuker.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Nuker.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Nuker.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Nuker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Nuker.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Nuker.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Nuker.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

