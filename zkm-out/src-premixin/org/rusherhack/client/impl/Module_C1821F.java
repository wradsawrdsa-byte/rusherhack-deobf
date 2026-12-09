/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.entity.npc.villager.Villager
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.trading.MerchantOffer
 *  net.minecraft.core.NonNullList
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.world.entity.npc.villager.VillagerData
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.class_4185$class_4241
 *  net.minecraft.class_4185$class_7840
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.MerchantScreen
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.item.enchantment.ItemEnchantments
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.f_0;
import org.rusherhack.client.impl.member_00FB005F0030;
import org.rusherhack.client.impl.member_013C005F0030;
import org.rusherhack.client.impl.member_017C005F0030;
import org.rusherhack.client.impl.Rusherhack$123;
import org.rusherhack.client.impl.C_01B2;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RenderImpl8;
import org.rusherhack.client.member_045F005F0030;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_C1821F
extends ToggleableModule {
    private final BooleanSetting C_045C;
    private VillagerData C_0167;
    private int member_015F;
    private final NumberSetting<Float> Module_B6AF48;
    private Button Rusherhack$123;
    private final BooleanSetting member_0211;
    public final Rusherhack$123 EventCancellableImpl5;
    private final EnumSetting<f_0> C_0449;
    public static Module_C1821F member_01E3;
    public final Int2ObjectMap<member_013C005F0030> C_0121;
    private final BooleanSetting Rusherhack$9;
    private final Timer Module_6562B6;
    private String C_026D;
    private final BooleanSetting Module_5A0BAB;
    private final NumberSetting<Integer> g;
    private static final long keyCodec;
    private static final Map e;
    private static final long k;

    private static /* synthetic */ boolean lambda$onUpdate$0(Entity class_12972) {
        return class_12972 instanceof Villager;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    public void Module_B25C0B(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl214 : INVOKESTATIC - null : trying to set 27 previously set to 14
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    @Override
    public void onEnable() {
        Module_C1821F local_00B50032 = this;
        Module_C1821F local_00B50033 = local_00B50032;
        Int2ObjectMap<member_013C005F0030> int2ObjectMap = local_00B50032.C_0121;
        Int2ObjectMap.clear();
        Module_C1821F.B();
    }

    /*
     * Exception decompiling
     */
    private void member_03CC(Object2IntMap<C_01B2> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : INVOKESTATIC - null : trying to set 11 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     * Exception decompiling
     */
    private void member_0479() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : RETURN - null : trying to set 0 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
    private void EventImpl10(EventScreen$BuildButtons object) {
        Button class_41852;
        Object object2;
        long l = keyCodec ^ 0xC391724ED8AL;
        int n = RusherhackImpl33.RusherhackImpl10();
        Module_C1821F local_00B50032 = object2;
        object2 = object;
        object = local_00B50032;
        Object object3 = object2;
        Screen class_4372 = EventScreen.getScreen();
        if (!(class_4372 instanceof MerchantScreen)) {
            return;
        }
        object2 = (MerchantScreen)class_4372;
        int n2 = ((MerchantScreen)object2).width;
        reference var5_5 = ((IMixinAbstractContainerScreen)object2 - IMixinAbstractContainerScreen.getImageWidth()) / 2;
        cfr_ignored_0 = ((MerchantScreen)object2).height;
        reference var6_6 = ((IMixinAbstractContainerScreen)object2 - IMixinAbstractContainerScreen.getImageHeight()) / 2;
        long cfr_ignored_1 = 0x51A061E6695A8FB0L ^ l;
        Object object5 = object;
        object5 = object5;
        Object object6 = object2;
        Object object7 = object4;
        Button.class_4241 class_42412 = arg_0 -> Module_C1821F.lambda$wrap$0((Module_C1821F)object7, (MerchantScreen)object6, arg_0);
        Button.class_7840 class_78403 = Button.builder((Component)((Component)Component.literal((String)CommandException.$("SOfUFHs^w"))), (Button.class_4241)class_42412);
        class_78403 = Button.class_7840.size((int)88, (int)15);
        reference v8 = var5_5 + 5;
        ((Module_C1821F)Button.class_7840.pos((int)var6_6, (int)((IMixinAbstractContainerScreen)object2 + IMixinAbstractContainerScreen.getImageHeight()))).Rusherhack$123 = class_41852 = Button.class_7840.build();
        int n4 = 2 & 5;
        ((Module_C1821F)object).Rusherhack$123.active = n4;
        IMixinScreen iMixinScreen = (IMixinScreen)object2;
        IMixinScreen.invokeAddRenderableWidget((GuiEventListener)((Module_C1821F)object).Rusherhack$123);
    }

    public Module_C1821F() {
        Module_C1821F local_00B50032 = this;
        Module_C1821F local_00B50033 = local_00B50032;
        Module_C1821F local_00B50034 = this;
        super(CommandException.$("{gN}n`[v_`"), member_017C005F0030.C_0121("F s:j4s<d4k9~us'f1b&'\"n!ouq<k9f2b't"), ModuleCategory.MISC);
        Module_C1821F local_00B50035 = this;
        local_00B50034.C_0449 = new EnumSetting<f_0>(CommandException.$("w}^w"), f_0.WHITELIST);
        Module_C1821F local_00B50036 = this;
        local_00B50035.Rusherhack$9 = new BooleanSetting(member_017C005F0030.C_0121("r!hw0i"), 5 >> 2);
        Module_C1821F local_00B50037 = this;
        local_00B50034.Module_B6AF48 = new NumberSetting<Float>(CommandException.$("@[|]w"), Float.valueOf(3.0f), Float.valueOf(0.1f), Float.valueOf(6.0f));
        Module_C1821F local_00B50038 = this;
        local_00B50034.C_045C = new BooleanSetting(member_017C005F0030.C_0121("h!f!b"), 5 >> 2);
        Module_C1821F local_00B50039 = this;
        local_00B50034.member_0211 = new BooleanSetting(CommandException.$("SOfUQV}Iw"), (2 ^ 3) != 0);
        Module_C1821F local_00B500310030 = this;
        local_00B50034.g = new NumberSetting<Integer>(member_017C005F0030.C_0121("C0k4~"), 4 ^ 5, 3 ^ 3, 20);
        Module_C1821F local_00B500310031 = this;
        ((Module_C1821F)((Object)new BooleanSetting((String)CommandException.$((String)"V_pOu"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).Module_5A0BAB = BooleanSetting.setHidden((4 ^ 5) != 0);
        Module_C1821F local_00B500310032 = this;
        local_00B50034.EventCancellableImpl5 = new Rusherhack$123(this, member_017C005F0030.C_0121("\"o<s0k<t!)?t:i"));
        Module_C1821F local_00B500310033 = this;
        local_00B50034.C_0121 = new Int2ObjectOpenHashMap();
        Module_C1821F local_00B500310034 = this;
        local_00B50034.Module_6562B6 = new Timer();
        Module_C1821F local_00B500310035 = local_00B50034;
        ((Module_C1821F)((Object)"")).C_026D = local_00B500310035;
        Module_C1821F local_00B500310036 = this;
        ((Module_C1821F)-1).member_015F = (int)local_00B500310036;
        member_01E3 = local_00B50032;
        BooleanSetting booleanSetting = local_00B500310036.Rusherhack$9;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.Module_B6AF48;
        settingArray[5 >> 2] = this.C_045C;
        Setting.addSubSettings(settingArray);
        Module_C1821F local_00B500310037 = this;
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.C_0449;
        settingArray2[2 ^ 3] = this.Rusherhack$9;
        settingArray2[2] = this.member_0211;
        settingArray2[3] = this.g;
        settingArray2[4] = this.Module_5A0BAB;
        Module.registerSettings(settingArray2);
        member_045F005F0030 local_045F005F00300032 = member_045F005F0030.EventCancellable$4;
        member_00FB005F0030 local_00FB005F00300032 = member_045F005F0030.Module_1ECB3E();
        Module_C1821F local_00B500310038 = this;
        Rusherhack$123 member_0185 = local_00B500310038.EventCancellableImpl5;
        member_00FB005F0030.registerConfig(local_00B500310038.EventCancellableImpl5, member_0185);
    }

    @Subscribe
    private void ResizeableWindowImpl8(EventLoadWorld object) {
        Module_C1821F local_00B50032 = object2;
        Object object2 = object;
        Object object3 = object = local_00B50032;
        Object object4 = object3;
        Int2ObjectMap<member_013C005F0030> int2ObjectMap = ((Module_C1821F)object3).C_0121;
        Int2ObjectMap.clear();
        Module_C1821F.B();
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void lambda$onGuiButtonInit$1(MerchantScreen var1, Button var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl143 : ALOAD_0 - null : trying to set 20 previously set to 22
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void B() {
        int n;
        Module_C1821F local_00B50032 = this;
        local_00B50032.member_015F = n = -1;
        Object var8_2 = null;
        local_00B50032.C_0167 = var8_2;
    }

    public ModuleCommand method_049D() {
        Module_C1821F local_00B50032 = this;
        return new RenderImpl8(local_00B50032, local_00B50032);
    }

    @Override
    public AbstractCommand createCommand() {
        Module_C1821F local_00B50032 = this;
        return Module_C1821F.method_049D();
    }

    /*
     * Exception decompiling
     */
    private boolean Module_AB1B82(MerchantOffer var1, NonNullList<Slot> var2, int var3, int var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : ILOAD - null : trying to set 14 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     * Exception decompiling
     */
    public static Object2IntOpenHashMap<ResourceKey<Enchantment>> member_0536(ItemEnchantments var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : INVOKESTATIC - null : trying to set 10 previously set to 3
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     */
    static {
        keyCodec = 123323743320594L;
        e = new HashMap(13);
        long l = keyCodec ^ 0x794A6C360586L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7746426992342707972L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String keyCodec(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }

    private static /* synthetic */ void lambda$wrap$0(Module_C1821F local_00B50032, MerchantScreen MultiPartGenerator, Button class_41852) {
        local_00B50032.lambda$onGuiButtonInit$1(MultiPartGenerator, class_41852);
    }
}

