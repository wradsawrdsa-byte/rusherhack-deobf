/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.Ď;
import org.rusherhack.client.impl.ǻ_0;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ʦ
extends ListHudElement {
    public final BooleanSetting Ż;
    private static final Map p = new HashMap(13);

    public ʦ() {
        ʦ ʦ2 = this;
        int n = 2 ^ 3;
        ʦ ʦ3 = ʦ2;
        super(Scrollbar.$("q/_<SU=H"));
        ʦ ʦ4 = this;
        ʦ4.Ż = new BooleanSetting(ElementBase.$("{(y$z!g"), (2 ^ 3) != 0);
        HudElement.setDescription(Scrollbar.$("p'O:On]\"PnS(7S;NnQ/_<S=/R*:T+U<%Y7^'R*O"));
        Setting[] settingArray = new Setting[ʦ2];
        settingArray[5 >> 3] = this.Ż;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    public boolean ƅ(ǻ_0 jsonSerializable) {
        boolean bl = Ď.Ԟ();
        ʦ ʦ2 = object;
        Object object = jsonSerializable;
        jsonSerializable = ʦ2;
        IBindManager iBindManager = RusherHackAPI.getBindManager();
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = IBindManager.getBindRegistry();
        if ((object = (IKey)Object2ObjectMap.get((Object)object)) != null && object != NullKey.INSTANCE) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : INVOKESTATIC - null : trying to set 13 previously set to 10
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

    private /* synthetic */ boolean lambda$tick$0(ǻ_0 jsonSerializable) {
        boolean bl = Ď.Ԟ();
        ʦ ʦ2 = iNamed;
        INamed iNamed = jsonSerializable;
        JsonSerializable jsonSerializable2 = jsonSerializable = ʦ2;
        if (!ʦ.ƅ((ǻ_0)iNamed)) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    @Override
    public HudElement$Alignment getAlignment() {
        return super.getAlignment();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

