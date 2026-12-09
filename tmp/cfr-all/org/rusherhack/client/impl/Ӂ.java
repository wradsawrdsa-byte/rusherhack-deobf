/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ӂ
extends ToggleableModule {
    private final NumberSetting<Float> ƌ;
    private final NumberSetting<Float> ѐ;
    private final NumberSetting<Integer> Ҍ;
    private int Թ;
    private final ȇ Ǔ;
    private final BooleanSetting Պ;
    private static final File Ԧ;
    private TextureGraphic î;
    private static final Map e;

    public Ӂ() {
        Ӂ ӂ = this;
        Ӂ ӂ2 = ӂ;
        super(ItemReference.$("`\\ICZ"), PlayerMessage.$(" (,\t3$2H'.a+ -H.a,48"), ModuleCategory.RENDER);
        Ӂ ӂ3 = this;
        this.Ҍ = new NumberSetting<Integer>(ItemReference.$("|E"), 15, 3 >> 1, 20);
        Ӂ ӂ4 = this;
        ӂ3.ѐ = new NumberSetting<Float>(PlayerMessage.$(" $"), Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(5.0f));
        Ӂ ӂ5 = this;
        this.Պ = new BooleanSetting(ItemReference.$("%GF"), (4 ^ 5) != 0);
        Ӂ ӂ6 = this;
        this.ƌ = new NumberSetting<Float>(PlayerMessage.$(">.4$"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        Ӂ ӂ7 = this;
        ((Ӂ)((Object)new ȇ())).Ǔ = ȇ.Є(3 >> 2, (3 & 5) != 0);
        Ӂ ӂ8 = ӂ;
        ((Ӂ)null).î = ӂ8;
        BooleanSetting booleanSetting = ӂ.Պ;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[3 >> 2] = this.ƌ;
        Setting.addSubSettings(settingArray);
        Ӂ ӂ9 = this;
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.Ҍ;
        settingArray2[2 ^ 3] = this.ѐ;
        settingArray2[2] = this.Ǔ;
        Module.registerSettings(settingArray2);
        try {
            TextureGraphic textureGraphic;
            this.î = textureGraphic = new TextureGraphic(ItemReference.$("Z[M@KZXA[YE[AEZMF"), 32, 32);
            return;
        }
        catch (Throwable throwable) {
            Ӂ ӂ10 = this;
            ILogger iLogger = Module.getLogger();
            ILog.error(PlayerMessage.$(". -\r%H5a.\t%H)5 *\r3H& )\""));
            return;
        }
    }

    @Override
    public void onEnable() {
        int n;
        this.Թ = n = 5 >> 3;
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-420)
    private void ȧ(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : I2F - null : trying to set 1 previously set to 13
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

    static {
        File file;
        e = new HashMap(13);
        File file2 = file;
        ((File)((Object)RusherHackAPI.getConfigPath()))(Path.toFile(), ItemReference.$("`\\ICZ"));
        Ԧ = file;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    public void ΐ(EventInteract var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : RETURN - null : trying to set 3 previously set to 7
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
}

