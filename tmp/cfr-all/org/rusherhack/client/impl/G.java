/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.Ҳ;
import org.rusherhack.client.impl.Ӟ;
import org.rusherhack.client.impl.ԍ_0;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class G
extends TextHudElement {
    private final StringSetting ɡ;
    private final EnumSetting<ԍ_0> Ʀ;
    private final BooleanSetting њ;
    private final EnumSetting<Ҳ> ʖ;
    private final BooleanSetting Х;
    private static final Map p = new HashMap(13);

    public G() {
        StringSetting stringSetting;
        G g2 = this;
        g2 = g2;
        super(StringCapture.$("&\"*"));
        G g3 = this;
        g.Ʀ = new EnumSetting<ԍ_0>(ItemReference.$("eL"), ԍ_0.REAL_LIFE);
        G g4 = this;
        g3.ʖ = new EnumSetting<Ҳ>(StringCapture.$("\t =\".;"), Ҳ.TWELVE);
        G g5 = this;
        StringSetting stringSetting = stringSetting;
        stringSetting = new StringSetting(ItemReference.$("k[G"), StringCapture.$("'u\"\"u<<o."));
        ((G)((Object)StringSetting.setNameVisible((2 & 5) != 0))).ɡ = StringSetting.setVisibility(() -> {
            EnumSetting<Ҳ> enumSetting = this.ʖ;
            Ҳ ҳ = (Ҳ)((Object)((Object)((Object)Setting.getValue())));
            return Ҳ.equals((Object)Ҳ.CUSTOM);
        });
        G g6 = this;
        boolean bl = 4 ^ 5;
        G g8 = this;
        g8 = g8;
        ((G)((Object)new BooleanSetting((String)ItemReference.$((String)"%MGL"), (Boolean)Boolean.valueOf((boolean)bl)))).њ = BooleanSetting.setVisibility(() -> {
            String[] stringArray = Ӟ.Ϸ();
            EnumSetting<Ҳ> enumSetting = this.ʖ;
            Ҳ ҳ = (Ҳ)((Object)((Object)((Object)Setting.getValue())));
            if (!Ҳ.equals((Object)Ҳ.CUSTOM)) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        G g9 = this;
        boolean bl2 = 3 >> 1;
        G g11 = this;
        g11 = g11;
        ((G)((Object)new BooleanSetting((String)StringCapture.$((String)"`"), (Boolean)Boolean.valueOf((boolean)bl2)))).Х = BooleanSetting.setVisibility(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ICONST_0 - null : trying to set 2 previously set to 4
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
        });
        G g12 = this;
        int n = 5;
        G g13 = g12;
        HudElement.setDescription(ItemReference.$("{G[V\\MV\\EVAIMVG\b?z:"));
        Setting[] settingArray = new Setting[g12];
        settingArray[2 & 5] = this.Ʀ;
        settingArray[3 >> 1] = this.ʖ;
        settingArray[2] = this.ɡ;
        settingArray[3] = this.њ;
        settingArray[4] = this.Х;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getText() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl144 : ALOAD_0 - null : trying to set 13 previously set to 12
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

    private static MatchException a(MatchException matchException) {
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
}

