/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.item.Item
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.Module_228DA0;
import org.rusherhack.client.impl.C_018A;
import org.rusherhack.client.impl.C_0207;
import org.rusherhack.client.impl.Rusherhack$55;
import org.rusherhack.client.impl.member_028A005F0030;
import org.rusherhack.client.impl.member_043F005F0030;
import org.rusherhack.client.impl.Rusherhack$137;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.ListSetting$ListHolder;
import org.rusherhack.core.setting.Setting;

public final class Module_DF8A46
extends ListHudElement {
    private final BooleanSetting Module_DF8A46;
    private final BooleanSetting member_0266;
    private final EnumSetting<Module_228DA0> Rusherhack$163;
    public final BooleanSetting C_00F5;
    private final EnumSetting<member_043F005F0030> Module_653C6C;
    private final HashMap<EntityType<?>, Rusherhack$137> Module_6E2431;
    private final HashMap<Item, Rusherhack$55> f;
    private final ListSetting<Item> JsonConfigurationImpl;
    private final ListSetting<Item> ColorSetting$7;
    public final HashSet<Entity> BooleanSetting$2;
    public final BooleanSetting R;
    private final ListSetting<EntityType<?>> C_043A;
    private final BooleanSetting member_0395;
    private final BooleanSetting RusherhackImpl32;
    private final ListSetting<EntityType<?>> ArgImpl;
    private final Queue<Entity> Rusherhack$119;
    private boolean CommandImpl16;
    public final BooleanSetting BindManagerBaseImpl;
    public final BooleanSetting member_0198;
    private final EnumSetting<C_018A> Module_E99F29;
    private final C_0207 Rusherhack$98;
    private final Int2ObjectMap<member_028A005F0030> ListItemContent$8;
    public final BooleanSetting Rusherhack$107;
    public final ColorSetting member_0195;
    public final BooleanSetting RusherhackImpl42;
    private static String[] member_02A8;
    private static final Map q;

    @Subscribe
    private void Rusherhack(EventEntity$Remove object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        object = Module_DF8A46_x;
        Object object3 = object2;
        object2 = EventEntity.getEntity();
        Queue<Entity> queue = ((Module_DF8A46)object).Rusherhack$119;
        if (Queue.remove(object2)) {
            return;
        }
    }

    private /* synthetic */ void lambda$new$11(ListSetting$ListHolder object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        Object object3 = object = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((4 ^ 5) != 0);
    }

    private /* synthetic */ void lambda$new$4(ListSetting$ListHolder object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        Object object3 = object = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((3 & 5) != 0);
    }

    private /* synthetic */ void lambda$new$14() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119(3 >> 1);
    }

    private /* synthetic */ void lambda$new$13() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119(3 >> 1);
    }

    /*
     * Exception decompiling
     */
    private void Module_2B0DD0(Entity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl103 : ALOAD - null : trying to set 8 previously set to 10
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

    public static ColorSetting member_0520(Module_DF8A46 Module_DF8A46_x) {
        return ((ListHudElement)Module_DF8A46_x).color;
    }

    private /* synthetic */ void lambda$new$0() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    private boolean RusherhackImpl42(Entity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl172 : ICONST_1 - null : trying to set 10 previously set to 11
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

    private static /* synthetic */ boolean lambda$new$18() {
        String[] stringArray = org.rusherhack.client.impl.Module_DF8A46.Module_82D0B9();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return 5 >> 2;
        }
        return false;
    }

    @Subscribe
    private void member_0587(EventLoadWorld object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        Object object3 = object = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119(5 >> 2);
    }

    @Subscribe
    private void RusherhackImpl42(EventEntity$Add object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        object = Module_DF8A46_x;
        Object object3 = object2;
        Object object4 = object2 = EventEntity.getEntity();
        Object object5 = object;
        RusherHackAPI.schedule(() -> Module_DF8A46.lambda$wrap$0((Module_DF8A46)object5, (Entity)object4));
    }

    private /* synthetic */ void lambda$new$9(ListSetting$ListHolder object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        Object object3 = object = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((2 ^ 3) != 0);
    }

    private /* synthetic */ void lambda$new$6(ListSetting$ListHolder object) {
        Module_DF8A46 Module_DF8A46_x = object2;
        Object object2 = object;
        Object object3 = object = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    public Module_DF8A46() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl874 : INVOKESTATIC - null : trying to set 42 previously set to 38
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

    private /* synthetic */ void lambda$new$2() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((3 & 5) != 0);
    }

    private /* synthetic */ boolean lambda$new$17() {
        String[] stringArray = org.rusherhack.client.impl.Module_DF8A46.Module_82D0B9();
        BooleanSetting booleanSetting = this.member_0395;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return 5 >> 2;
        }
        return false;
    }

    public static EnumSetting Rusherhack$107(Module_DF8A46 Module_DF8A46_x) {
        return ((ListHudElement)Module_DF8A46_x).colorMode;
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void lambda$onEntityAdd$20(Entity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN - null : trying to set 1 previously set to 2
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
     * Exception decompiling
     */
    @Override
    public boolean shouldUpdateAlignment() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ICONST_0 - null : trying to set 0 previously set to 1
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

    private /* synthetic */ void lambda$new$12() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119(3 >> 1);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : CHECKCAST - null : trying to set 7 previously set to 4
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

    public Comparator getComparator() {
        EnumSetting<member_043F005F0030> enumSetting = this.Module_653C6C;
        return ((member_043F005F0030)((Object)Setting.getValue())).comparator;
    }

    private /* synthetic */ boolean lambda$new$10() {
        EnumSetting<C_018A> enumSetting = this.Module_E99F29;
        C_018A local_02570032 = (C_018A)((Object)Setting.getValue());
        return C_018A.equals((Object)C_018A.BLACKLIST);
    }

    @Override
    public void onDisable() {
        Module_DF8A46 Module_DF8A46_x = this;
        Module_DF8A46 local_04DF0032 = Module_DF8A46_x;
        super.onDisable();
        org.rusherhack.client.impl.Module_DF8A46.method_0119((3 & 5) != 0);
    }

    private /* synthetic */ boolean lambda$new$8() {
        EnumSetting<C_018A> enumSetting = this.Module_E99F29;
        C_018A local_02570032 = (C_018A)((Object)Setting.getValue());
        return C_018A.equals((Object)C_018A.WHITELIST);
    }

    private /* synthetic */ void lambda$new$7() {
        Module_DF8A46 Module_DF8A46_x = this;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((3 & 5) != 0);
    }

    public static EnumSetting Rusherhack$81(Module_DF8A46 Module_DF8A46_x) {
        return ((ListHudElement)Module_DF8A46_x).colorMode;
    }

    /*
     * Exception decompiling
     */
    private void method_0119(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : ALOAD_1 - null : trying to set 3 previously set to 6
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

    private static /* synthetic */ boolean lambda$new$19() {
        return (3 & 5) != 0;
    }

    private /* synthetic */ boolean lambda$new$3() {
        EnumSetting<Module_228DA0> enumSetting = this.Rusherhack$163;
        Module_228DA0 Module_228DA0 = (Module_228DA0)((Object)Setting.getValue());
        return Module_228DA0.equals((Object)Module_228DA0.WHITELIST);
    }

    private /* synthetic */ boolean lambda$new$15() {
        String[] stringArray = org.rusherhack.client.impl.Module_DF8A46.Module_82D0B9();
        BooleanSetting booleanSetting = this.member_0395;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public static ColorSetting member_03D1(Module_DF8A46 Module_DF8A46_x) {
        return ((ListHudElement)Module_DF8A46_x).color;
    }

    private /* synthetic */ boolean lambda$new$1() {
        EnumSetting<Module_228DA0> enumSetting = this.Rusherhack$163;
        Module_228DA0 Module_228DA0 = (Module_228DA0)((Object)Setting.getValue());
        return Module_228DA0.equals((Object)Module_228DA0.TARGETS);
    }

    @Override
    public void onEnable() {
        Module_DF8A46 Module_DF8A46_x = this;
        Module_DF8A46 local_04DF0032 = Module_DF8A46_x;
        org.rusherhack.client.impl.Module_DF8A46.method_0119((2 ^ 3) != 0);
        super.onEnable();
    }

    private /* synthetic */ boolean lambda$new$16() {
        String[] stringArray = org.rusherhack.client.impl.Module_DF8A46.Module_82D0B9();
        BooleanSetting booleanSetting = this.member_0395;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return 3 >> 1;
        }
        return false;
    }

    private /* synthetic */ boolean lambda$new$5() {
        EnumSetting<Module_228DA0> enumSetting = this.Rusherhack$163;
        Module_228DA0 Module_228DA0 = (Module_228DA0)((Object)Setting.getValue());
        return Module_228DA0.equals((Object)Module_228DA0.BLACKLIST);
    }

    public static void Module_03F45A(String[] stringArray) {
        member_02A8 = stringArray;
    }

    public static String[] Module_82D0B9() {
        return member_02A8;
    }

    static {
        q = new HashMap(13);
        org.rusherhack.client.impl.Module_DF8A46.Module_03F45A(null);
    }

    private static MatchException keyCodec(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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

    private static /* synthetic */ void lambda$wrap$0(Module_DF8A46 Module_DF8A46_x, Entity class_12972) {
        Module_DF8A46_x.lambda$onEntityAdd$20(class_12972);
    }
}

