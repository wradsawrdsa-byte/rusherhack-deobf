/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1646
 *  net.minecraft.class_1735
 *  net.minecraft.class_1887
 *  net.minecraft.class_1914
 *  net.minecraft.class_2371
 *  net.minecraft.class_2561
 *  net.minecraft.class_364
 *  net.minecraft.class_3850
 *  net.minecraft.class_4185
 *  net.minecraft.class_4185$class_4241
 *  net.minecraft.class_4185$class_7840
 *  net.minecraft.class_437
 *  net.minecraft.class_492
 *  net.minecraft.class_5321
 *  net.minecraft.class_9304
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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1646;
import net.minecraft.class_1735;
import net.minecraft.class_1887;
import net.minecraft.class_1914;
import net.minecraft.class_2371;
import net.minecraft.class_2561;
import net.minecraft.class_364;
import net.minecraft.class_3850;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_492;
import net.minecraft.class_5321;
import net.minecraft.class_9304;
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
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.ļ_0;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.Ƅ;
import org.rusherhack.client.impl.Ʋ;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.Ѫ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class µ
extends ToggleableModule {
    private final BooleanSetting ќ;
    private class_3850 Ŧ;
    private int ş;
    private final NumberSetting<Float> У;
    private class_4185 Ƅ;
    private final BooleanSetting ȑ;
    public final Ƅ Ѓ;
    private final EnumSetting<f_0> щ;
    public static µ ǣ;
    public final Int2ObjectMap<ļ_0> ġ;
    private final BooleanSetting ĳ;
    private final Timer Č;
    private String ɭ;
    private final BooleanSetting ȼ;
    private final NumberSetting<Integer> g;
    private static final long a;
    private static final Map e;
    private static final long k;

    private static /* synthetic */ boolean lambda$onUpdate$0(class_1297 class_12972) {
        return class_12972 instanceof class_1646;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    public void І(EventUpdate var1) {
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
        µ µ2 = this;
        µ µ3 = µ2;
        Int2ObjectMap<ļ_0> int2ObjectMap = µ2.ġ;
        Int2ObjectMap.clear();
        µ.B();
    }

    /*
     * Exception decompiling
     */
    private void ό(Object2IntMap<Ʋ> var1) {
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
    private void ѹ() {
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
    private void Ľ(EventScreen$BuildButtons object) {
        class_4185 class_41852;
        Object object2;
        long l = a ^ 0xC391724ED8AL;
        int n = ͼ.ǘ();
        µ µ2 = object2;
        object2 = object;
        object = µ2;
        Object object3 = object2;
        class_437 class_4372 = EventScreen.getScreen();
        if (!(class_4372 instanceof class_492)) {
            return;
        }
        object2 = (class_492)class_4372;
        int n2 = ((class_492)object2).field_22789;
        reference var5_5 = ((IMixinAbstractContainerScreen)object2 - IMixinAbstractContainerScreen.getImageWidth()) / 2;
        cfr_ignored_0 = ((class_492)object2).field_22790;
        reference var6_6 = ((IMixinAbstractContainerScreen)object2 - IMixinAbstractContainerScreen.getImageHeight()) / 2;
        long cfr_ignored_1 = 0x51A061E6695A8FB0L ^ l;
        Object object5 = object;
        object5 = object5;
        Object object6 = object2;
        Object object7 = object4;
        class_4185.class_4241 class_42412 = arg_0 -> µ.lambda$wrap$0((µ)object7, (class_492)object6, arg_0);
        class_4185.class_7840 class_78403 = class_4185.method_46430((class_2561)((class_2561)class_2561.method_43470((String)CommandException.$("SOfUFHs^w"))), (class_4185.class_4241)class_42412);
        class_78403 = class_4185.class_7840.method_46437((int)88, (int)15);
        reference v8 = var5_5 + 5;
        ((µ)class_4185.class_7840.method_46433((int)var6_6, (int)((IMixinAbstractContainerScreen)object2 + IMixinAbstractContainerScreen.getImageHeight()))).Ƅ = class_41852 = class_4185.class_7840.method_46431();
        int n4 = 2 & 5;
        ((µ)object).Ƅ.field_22763 = n4;
        IMixinScreen iMixinScreen = (IMixinScreen)object2;
        IMixinScreen.invokeAddRenderableWidget((class_364)((µ)object).Ƅ);
    }

    public µ() {
        µ µ2 = this;
        µ µ3 = µ2;
        µ µ4 = this;
        super(CommandException.$("{gN}n`[v_`"), ż_0.ġ("F s:j4s<d4k9~us'f1b&'\"n!ouq<k9f2b't"), ModuleCategory.MISC);
        µ µ5 = this;
        µ4.щ = new EnumSetting<f_0>(CommandException.$("w}^w"), f_0.WHITELIST);
        µ µ6 = this;
        µ5.ĳ = new BooleanSetting(ż_0.ġ("r!hw0i"), 5 >> 2);
        µ µ7 = this;
        µ4.У = new NumberSetting<Float>(CommandException.$("@[|]w"), Float.valueOf(3.0f), Float.valueOf(0.1f), Float.valueOf(6.0f));
        µ µ8 = this;
        µ4.ќ = new BooleanSetting(ż_0.ġ("h!f!b"), 5 >> 2);
        µ µ9 = this;
        µ4.ȑ = new BooleanSetting(CommandException.$("SOfUQV}Iw"), (2 ^ 3) != 0);
        µ µ10 = this;
        µ4.g = new NumberSetting<Integer>(ż_0.ġ("C0k4~"), 4 ^ 5, 3 ^ 3, 20);
        µ µ11 = this;
        ((µ)((Object)new BooleanSetting((String)CommandException.$((String)"V_pOu"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).ȼ = BooleanSetting.setHidden((4 ^ 5) != 0);
        µ µ12 = this;
        µ4.Ѓ = new Ƅ(this, ż_0.ġ("\"o<s0k<t!)?t:i"));
        µ µ13 = this;
        µ4.ġ = new Int2ObjectOpenHashMap();
        µ µ14 = this;
        µ4.Č = new Timer();
        µ µ15 = µ4;
        ((µ)((Object)"")).ɭ = µ15;
        µ µ16 = this;
        ((µ)-1).ş = (int)µ16;
        ǣ = µ2;
        BooleanSetting booleanSetting = µ16.ĳ;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.У;
        settingArray[5 >> 2] = this.ќ;
        Setting.addSubSettings(settingArray);
        µ µ17 = this;
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.щ;
        settingArray2[2 ^ 3] = this.ĳ;
        settingArray2[2] = this.ȑ;
        settingArray2[3] = this.g;
        settingArray2[4] = this.ȼ;
        Module.registerSettings(settingArray2);
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        µ µ18 = this;
        Ƅ ƅ = µ18.Ѓ;
        û_0.registerConfig(µ18.Ѓ, ƅ);
    }

    @Subscribe
    private void ȧ(EventLoadWorld object) {
        µ µ2 = object2;
        Object object2 = object;
        Object object3 = object = µ2;
        Object object4 = object3;
        Int2ObjectMap<ļ_0> int2ObjectMap = ((µ)object3).ġ;
        Int2ObjectMap.clear();
        µ.B();
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void lambda$onGuiButtonInit$1(class_492 var1, class_4185 var2) {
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
        µ µ2 = this;
        µ2.ş = n = -1;
        Object var8_2 = null;
        µ2.Ŧ = var8_2;
    }

    public ModuleCommand ҝ() {
        µ µ2 = this;
        return new Ѫ(µ2, µ2);
    }

    @Override
    public AbstractCommand createCommand() {
        µ µ2 = this;
        return µ.ҝ();
    }

    /*
     * Exception decompiling
     */
    private boolean ë(class_1914 var1, class_2371<class_1735> var2, int var3, int var4) {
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
    public static Object2IntOpenHashMap<class_5321<class_1887>> Զ(class_9304 var0) {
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
        a = 123323743320594L;
        e = new HashMap(13);
        long l = a ^ 0x794A6C360586L;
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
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

    private static /* synthetic */ void lambda$wrap$0(µ µ2, class_492 class_4922, class_4185 class_41852) {
        µ2.lambda$onGuiButtonInit$1(class_4922, class_41852);
    }
}

