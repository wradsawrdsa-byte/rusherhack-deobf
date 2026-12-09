/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 */
package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_4E234A
extends ToggleableModule {
    private final BooleanSetting Module_7B21D8;
    private final BooleanSetting C_0515;
    public static Module_4E234A Rusherhack$24;
    private final BooleanSetting EventImpl11;
    private final NumberSetting<Integer> E;
    private boolean Module_653C6C;
    private final BooleanSetting field_048E;
    private EquipmentSlot Module_7C0FA7;
    private final BooleanSetting FieldRegistryImpl;
    private final Queue<Integer> field_01A1;
    private final WeakHashMap<Integer, Long> Rusherhack$123;
    private final BooleanSetting C_0450;
    private final BooleanSetting TextHudElementImpl13;
    private final Timer member_03C9;
    private final NumberSetting<Integer> ArgImpl5;
    private final NumberSetting<Double> ArgImpl5_2;
    private final BooleanSetting Module_B2AB97;
    private static final long keyCodec;
    private static final Map e;
    private static final long j;

    /*
     * Exception decompiling
     */
    private boolean member_02A6(int var1, ItemStack var2, EquipmentSlot var3, double var4, AtomicInteger var6, AtomicReference<ItemStack> var7, AtomicDouble var8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl292 : ICONST_0 - null : trying to set 17 previously set to 20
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

    private /* synthetic */ Boolean lambda$findArmorSlot$1(EquipmentSlot class_13042, double d2, AtomicInteger atomicInteger, AtomicReference atomicReference, AtomicDouble atomicDouble, Integer n, ItemStack object) {
        Module_4E234A local_021F0032 = local_021F0033;
        Module_4E234A local_021F0033 = object;
        Object object2 = object = local_021F0032;
        Integer n2 = n;
        AtomicDouble atomicDouble2 = atomicDouble;
        AtomicReference atomicReference2 = atomicReference;
        AtomicInteger atomicInteger2 = atomicInteger;
        double d3 = d2;
        EquipmentSlot class_13043 = class_13042;
        return Module_4E234A.member_02A6(Integer.intValue(), (ItemStack)local_021F0033, class_13043, d3, atomicInteger2, atomicReference2, atomicDouble2);
    }

    /*
     * Exception decompiling
     */
    private double HudManagerImpl(ItemStack var1, EquipmentSlot var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl128 : GETSTATIC - null : trying to set 11 previously set to 13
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
    @Subscribe
    private void C_043C(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl120 : IFEQ - null : trying to set 13 previously set to 6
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
    private int method_00C7(EquipmentSlot var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl105 : ILOAD - null : trying to set 11 previously set to 12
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
    private void member_056E(EventQuit object) {
        Module_4E234A local_021F0032 = object2;
        Object object2 = object;
        Object object3 = object = local_021F0032;
        int n = 3 >> 2;
        ((Module_4E234A)object3).Module_653C6C = n;
        Object var9_3 = null;
        ((Module_4E234A)object3).Module_7C0FA7 = var9_3;
    }

    @Override
    public void onEnable() {
        Module_4E234A local_021F0032 = this;
        int n = 5 >> 3;
        local_021F0032.Module_653C6C = n;
        Object var8_2 = null;
        local_021F0032.Module_7C0FA7 = var8_2;
    }

    /*
     * Exception decompiling
     */
    private boolean ShortListHudElementImpl4(ItemStack var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : ICONST_1 - null : trying to set 3 previously set to 4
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
    @Subscribe
    private void disconnectCommand(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl79 : RETURN - null : trying to set 5 previously set to 6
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
    private void Rusherhack$123(int var1, int var2, boolean var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62 : RETURN - null : trying to set 2 previously set to 3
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

    public Module_4E234A() {
        Module_4E234A local_021F0032 = this;
        Module_4E234A local_021F0033 = local_021F0032;
        super(SubscriberBase.$("=3':*'5"), RenderContext.$("1e(k1c&k)f<* {0c5yes*7*'o6~ek7g*x"), ModuleCategory.COMBAT);
        Module_4E234A local_021F0034 = this;
        local_021F0032.ArgImpl5 = new NumberSetting<Integer>(SubscriberBase.$("-+)>"), 2, 3 & 4, 20);
        Module_4E234A local_021F0035 = this;
        local_021F0034.Module_B2AB97 = new BooleanSetting(RenderContext.$("e#~"), SubscriberBase.$("\t-1-5h5-7$&+\"h&:*'5h&$5-&,>h.&g</-g;+'3"), 5 >> 3);
        Module_4E234A local_021F0036 = this;
        local_021F0032.Module_7B21D8 = new BooleanSetting(RenderContext.$("C+| d1e7s"), SubscriberBase.$("$+'0h=3':*'5h0 .$\"h.&4!#-g'!h.&1-)<(:>"), (4 ^ 5) != 0);
        Module_4E234A local_021F0037 = this;
        local_021F0032.FieldRegistryImpl = new BooleanSetting(RenderContext.$("c+n,d\"I0x6o"), (2 & 5) != 0);
        Module_4E234A local_021F0038 = this;
        local_021F0032.EventImpl11 = new BooleanSetting(SubscriberBase.$("$><5)4"), (4 ^ 5) != 0);
        Module_4E234A local_021F0039 = this;
        ((Module_4E234A)((Object)new BooleanSetting((String)RenderContext.$((String)" f<~7kx,e7c1s"), (Boolean)Boolean.valueOf((3 ^ 3) != 0)))).C_0515 = BooleanSetting.setVisibility(this.EventImpl11::getValue);
        Module_4E234A local_021F00310030 = this;
        Module_4E234A local_021F00310031 = local_021F00310030;
        Module_4E234A local_021F00310032 = this;
        local_021F00310032.field_048E = new BooleanSetting(SubscriberBase.$("$&;35!(:.<>"), (3 & 5) != 0);
        Module_4E234A local_021F00310033 = this;
        this.C_0450 = new BooleanSetting(RenderContext.$("7k'c)c1s"), (3 ^ 3) != 0);
        Module_4E234A local_021F00310034 = this;
        local_021F00310033.E = new NumberSetting<Integer>(SubscriberBase.$(" 5-4 ($#"), 5, 3 >> 1, 100);
        Module_4E234A local_021F00310035 = this;
        this.TextHudElementImpl13 = new BooleanSetting(RenderContext.$("c\"f,de)n"), SubscriberBase.$(":.'5!3!=-g?\")5!)/g)g8.-$-g'!h '+,g)5%(:g?/-)h)-&:g)g8./+!)"), 5 >> 3);
        Module_4E234A local_021F00310036 = this;
        ((Module_4E234A)((Object)new NumberSetting<Double>((String)RenderContext.$((String)"X$d\"o"), Double.valueOf((double)20.0), Double.valueOf((double)0.0), Double.valueOf((double)100.0)))).ArgImpl5 = NumberSetting.incremental(0.1);
        Module_4E234A local_021F00310037 = this;
        this.member_03C9 = new Timer();
        Module_4E234A local_021F00310038 = this;
        this.Rusherhack$123 = new WeakHashMap();
        Module_4E234A local_021F00310039 = this;
        this.field_01A1 = new ConcurrentLinkedQueue<Integer>();
        Module_4E234A local_021F00320030 = this;
        ((Module_4E234A)(2 & 5)).Module_653C6C = local_021F00320030;
        Module_4E234A local_021F00320031 = this;
        ((Module_4E234A)null).Module_7C0FA7 = local_021F00320031;
        Rusherhack$24 = local_021F00310030;
        BooleanSetting booleanSetting = local_021F00320031.C_0450;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.E;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.TextHudElementImpl13;
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 >> 2] = this.ArgImpl5;
        Setting.addSubSettings(settingArray2);
        Module_4E234A local_021F00320032 = this;
        Setting[] settingArray3 = new Setting[9];
        settingArray3[3 ^ 3] = this.ArgImpl5;
        settingArray3[3 >> 1] = this.Module_B2AB97;
        settingArray3[2] = this.Module_7B21D8;
        settingArray3[3] = this.FieldRegistryImpl;
        settingArray3[4] = this.EventImpl11;
        settingArray3[5] = this.C_0515;
        settingArray3[6] = this.field_048E;
        settingArray3[7] = this.C_0450;
        settingArray3[8] = this.TextHudElementImpl13;
        Module.registerSettings(settingArray3);
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ boolean lambda$onUpdate$0(Entity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : ICONST_0 - null : trying to set 1 previously set to 4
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        keyCodec = 81177586099786L;
        e = new HashMap(13);
        long l = keyCodec ^ 0x17857EBADE5BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6037844836898619088L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static MatchException keyCodec(MatchException matchException) {
        return matchException;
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

    private static /* synthetic */ Boolean lambda$wrap$0(Module_4E234A local_021F0032, EquipmentSlot class_13042, double d2, AtomicInteger atomicInteger, AtomicReference atomicReference, AtomicDouble atomicDouble, Object object, Object object2) {
        return local_021F0032.lambda$findArmorSlot$1(class_13042, d2, atomicInteger, atomicReference, atomicDouble, (Integer)object, (ItemStack)object2);
    }
}

