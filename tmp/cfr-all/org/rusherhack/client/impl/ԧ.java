/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.E;
import org.rusherhack.client.impl.G;
import org.rusherhack.client.impl.d;
import org.rusherhack.client.impl.h;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.Ď;
import org.rusherhack.client.impl.Ĕ;
import org.rusherhack.client.impl.Ĥ;
import org.rusherhack.client.impl.ķ;
import org.rusherhack.client.impl.ů_0;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.Ɔ;
import org.rusherhack.client.impl.ƍ;
import org.rusherhack.client.impl.ǐ_0;
import org.rusherhack.client.impl.Ǘ;
import org.rusherhack.client.impl.Ǜ;
import org.rusherhack.client.impl.ǵ_0;
import org.rusherhack.client.impl.Ȝ;
import org.rusherhack.client.impl.ɛ_0;
import org.rusherhack.client.impl.ɣ;
import org.rusherhack.client.impl.ɵ;
import org.rusherhack.client.impl.ʦ;
import org.rusherhack.client.impl.Ͳ;
import org.rusherhack.client.impl.ά_0;
import org.rusherhack.client.impl.ϒ;
import org.rusherhack.client.impl.Ϲ;
import org.rusherhack.client.impl.Л;
import org.rusherhack.client.impl.П;
import org.rusherhack.client.impl.Х;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.ұ_0;
import org.rusherhack.client.impl.ӕ_0;
import org.rusherhack.client.impl.Ӝ;
import org.rusherhack.client.impl.Ӟ;
import org.rusherhack.client.impl.Ӱ;
import org.rusherhack.client.impl.ӿ;
import org.rusherhack.client.impl.մ_0;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class ԧ
implements IHudManager,
JsonSerializable {
    private final JsonConfiguration ɬ;
    private final CopyOnWriteArrayList<HudElement> Ą;
    private static boolean ѳ;
    private static final Map d;

    @Override
    public boolean deserialize(Object object) {
        ԧ ԧ2 = object2;
        Object object2 = object;
        Object object3 = object = ԧ2;
        return ԧ.Ƽ((JsonElement)object2);
    }

    @Override
    public Object serialize() {
        ԧ ԧ2 = this;
        return ԧ.ʥ();
    }

    @Override
    public double getScale() {
        NumberSetting<Double> numberSetting = ӿ.ƃ;
        Double d2 = (Double)Setting.getValue();
        return Double.doubleValue();
    }

    @Override
    public Color getSecondaryColor() {
        BooleanSetting booleanSetting = ӿ.ɷ;
        Boolean bl = (Boolean)Setting.getValue();
        if (Boolean.booleanValue()) {
            џ_0 џ_02 = џ_0.π;
            Ҡ ҡ = џ_0.Է();
            ITheme iTheme = Ҡ.getHudTheme();
            return ITheme.getPrimaryColor();
        }
        ColorSetting colorSetting = ӿ.Ƴ;
        return ColorSetting.getValue();
    }

    @Override
    public boolean isGlobalColorSynced() {
        BooleanSetting booleanSetting = ӿ.č;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    public CopyOnWriteArrayList<HudElement> K() {
        return this.Ą;
    }

    /*
     * Exception decompiling
     */
    public boolean Ƽ(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : INVOKESTATIC - null : trying to set 6 previously set to 3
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
    public <T extends IFeature> T ϙ(Class<T> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : ALOAD_0 - null : trying to set 3 previously set to 1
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

    public ԧ() {
        boolean bl = ԧ.ɻ();
        this.ɬ = JsonConfiguration.createConfiguration(ż_0.ġ("o c"));
        this.Ą = new CopyOnWriteArrayList();
        ԧ.ϑ();
        ԧ ԧ2 = this;
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        ԧ ԧ3 = this;
        û_0.registerConfig(this.ɬ, ԧ3);
        if (ԧ2 != false) {
            Setting.Ǭ(true);
        }
    }

    @Override
    public void moveToTop(HudElement jsonSerializable) {
        ԧ ԧ2 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = ԧ2;
        CopyOnWriteArrayList<HudElement> copyOnWriteArrayList = ((ԧ)jsonSerializable).Ą;
        boolean bl = CopyOnWriteArrayList.remove(jsonSerializable2);
        CopyOnWriteArrayList<HudElement> cfr_ignored_0 = ((ԧ)jsonSerializable).Ą;
        CopyOnWriteArrayList.add(jsonSerializable2);
    }

    @Override
    public Color getModuleToggleColor(boolean bl) {
        boolean bl2 = bl;
        ԧ ԧ2 = this;
        if (bl2) {
            ColorSetting colorSetting = ӿ.î;
            return ColorSetting.getValue();
        }
        ColorSetting colorSetting = ӿ.ƙ;
        return ColorSetting.getValue();
    }

    private void ϑ() {
        ԧ ԧ2 = this;
        ԧ ԧ3 = ԧ2;
        ԧ ԧ4 = ԧ2;
        ԧ ԧ5 = ԧ2;
        ԧ ԧ6 = ԧ2;
        ԧ ԧ7 = ԧ2;
        ԧ ԧ8 = ԧ2;
        ԧ ԧ9 = ԧ2;
        ԧ ԧ10 = ԧ2;
        ԧ ԧ11 = ԧ2;
        ԧ ԧ12 = ԧ2;
        ԧ ԧ13 = ԧ2;
        ԧ ԧ14 = ԧ2;
        ԧ ԧ15 = ԧ2;
        ԧ ԧ16 = ԧ2;
        ԧ ԧ17 = ԧ2;
        ԧ ԧ18 = ԧ2;
        ԧ ԧ19 = ԧ2;
        ԧ ԧ20 = ԧ2;
        ԧ ԧ21 = ԧ2;
        ԧ ԧ22 = ԧ2;
        ԧ ԧ23 = ԧ2;
        ԧ ԧ24 = ԧ2;
        ԧ ԧ25 = ԧ2;
        ԧ ԧ26 = ԧ2;
        ԧ ԧ27 = ԧ2;
        ԧ ԧ28 = ԧ2;
        ԧ ԧ29 = ԧ2;
        ԧ ԧ30 = ԧ2;
        ԧ ԧ31 = ԧ2;
        ԧ ԧ32 = ԧ2;
        ԧ.դ(new П());
        ԧ ԧ33 = this;
        ԧ ԧ34 = this;
        ԧ.դ(new ů_0());
        ԧ ԧ35 = this;
        ԧ.դ(new Ĥ());
        ԧ ԧ36 = this;
        ԧ.դ(new Ӱ());
        ԧ ԧ37 = this;
        ԧ.դ(new Ď());
        ԧ ԧ38 = this;
        ԧ.դ(new ʦ());
        ԧ ԧ39 = this;
        ԧ.դ(new ǵ_0());
        ԧ ԧ40 = this;
        ԧ.դ(new Ӝ());
        ԧ ԧ41 = this;
        ԧ.դ(new մ_0());
        ԧ ԧ42 = this;
        ԧ.դ(new d());
        ԧ ԧ43 = this;
        ԧ.դ(new ķ());
        ԧ ԧ44 = this;
        ԧ.դ(new ɛ_0());
        ԧ ԧ45 = this;
        ԧ.դ(new ά_0());
        ԧ ԧ46 = this;
        ԧ.դ(new ɣ());
        ԧ ԧ47 = this;
        ԧ.դ(new h());
        ԧ ԧ48 = this;
        ԧ.դ(new ɵ());
        ԧ ԧ49 = this;
        ԧ.դ(new Х());
        ԧ ԧ50 = this;
        ԧ.դ(new ƍ());
        ԧ ԧ51 = this;
        ԧ.դ(new Л());
        ԧ ԧ52 = this;
        ԧ.դ(new ӕ_0());
        ԧ ԧ53 = this;
        ԧ.դ(new Ϲ());
        ԧ ԧ54 = this;
        ԧ.դ(new Ǜ());
        ԧ ԧ55 = this;
        ԧ.դ(new Ӟ());
        ԧ ԧ56 = this;
        ԧ.դ(new Ͳ());
        ԧ ԧ57 = this;
        ԧ.դ(new Ĕ());
        ԧ ԧ58 = this;
        ԧ.դ(new E());
        ԧ ԧ59 = this;
        ԧ.դ(new Ɔ());
        ԧ ԧ60 = this;
        ԧ.դ(new ϒ());
        ԧ ԧ61 = this;
        ԧ.դ(new Ǘ());
        ԧ ԧ62 = this;
        ԧ.դ(new G());
        ԧ ԧ63 = this;
        ԧ.դ(new ұ_0());
        ԧ ԧ64 = this;
        ԧ.դ(new ǐ_0());
    }

    @Override
    public boolean isThemeColorSynced() {
        BooleanSetting booleanSetting = ӿ.ɷ;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    /*
     * Exception decompiling
     */
    public JsonElement ʥ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : ALOAD_0 - null : trying to set 6 previously set to 1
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

    public Configuration Ȫ() {
        return this.ɬ;
    }

    @Override
    public Iterable getFeatures() {
        ԧ ԧ2 = this;
        return ԧ.K();
    }

    /*
     * Exception decompiling
     */
    @Override
    public Optional<HudElement> getFeature(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ILOAD - null : trying to set 6 previously set to 5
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
    public Color getBackgroundColor() {
        ColorSetting colorSetting = ӿ.Ē;
        return ColorSetting.getValue();
    }

    private /* synthetic */ void lambda$deserialize$0(JsonObject jsonObject, HudElement jsonSerializable) {
        ԧ ԧ2 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = ԧ2;
        JsonSerializable jsonSerializable3 = jsonSerializable2;
        boolean bl = HudElement.deserialize((JsonElement)jsonObject);
        ԧ.moveToTop((HudElement)jsonSerializable2);
    }

    public void դ(HudElement jsonSerializable) {
        ԧ ԧ2 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = ԧ2;
        boolean bl = ԧ.ɻ();
        CopyOnWriteArrayList<HudElement> copyOnWriteArrayList = ((ԧ)jsonSerializable).Ą;
        boolean bl2 = CopyOnWriteArrayList.add(jsonSerializable2);
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(jsonSerializable2);
        џ_0.π.Ĥ();
        Ȝ.register((IReferenceable)((Object)jsonSerializable2));
    }

    @Override
    public void registerFeature(IFeature object) {
        ԧ ԧ2 = object2;
        Object object2 = object;
        Object object3 = object = ԧ2;
        ԧ.դ((HudElement)object2);
    }

    @Override
    public Color getPrimaryColor() {
        BooleanSetting booleanSetting = ӿ.ɷ;
        Boolean bl = (Boolean)Setting.getValue();
        if (Boolean.booleanValue()) {
            џ_0 џ_02 = џ_0.π;
            Ҡ ҡ = џ_0.Է();
            ITheme iTheme = Ҡ.getHudTheme();
            return ITheme.getPrimaryColor();
        }
        ColorSetting colorSetting = ӿ.с;
        return ColorSetting.getValue();
    }

    public static void Լ(boolean bl) {
        ѳ = bl;
    }

    public static boolean ɻ() {
        return ѳ;
    }

    public static boolean է() {
        boolean bl = ԧ.ɻ();
        return !bl;
    }

    static {
        d = new HashMap(13);
        ԧ.Լ(false);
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

    private static /* synthetic */ void lambda$wrap$0(ԧ ԧ2, JsonObject jsonObject, Object object) {
        ԧ2.lambda$deserialize$0(jsonObject, (HudElement)object);
    }
}

