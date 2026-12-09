/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.g_0;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ѯ
 */
public final class ѯ_0<T>
extends ԁ<ListSetting<T>> {
    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl88 : ALOAD - null : trying to set 1 previously set to 2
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

    public static Setting Ԋ(ѯ_0 ѯ_02) {
        return ((ԁ)ѯ_02).ƀ;
    }

    public ѯ_0(PanelBase<?> panelBase, ŝ_0 ŝ_02, ListSetting<T> ԁ2) {
        ѯ_0 ѯ_02 = ԁ3;
        ԁ<Object> ԁ3 = ԁ2;
        ԁ2 = ѯ_02;
        ԁ2(panelBase, ŝ_02, ԁ3);
    }

    @Override
    public void ы(List<Setting<?>> object) {
        ѯ_0 ѯ_02 = object2;
        Object object2 = object;
        Object object3 = object = ѯ_02;
        Object object4 = object3;
        Object object5 = object;
        Object object6 = object;
        PanelItemBase.addSubItem((IPanelItem)new g_0((ѯ_0)object6, ((PanelItemBase)object).panel, (ŝ_0)object6));
        super.ы((List<Setting<?>>)object3);
    }

    @Override
    public boolean ф() {
        ListSetting listSetting = (ListSetting)((ԁ)this).ƀ;
        return ListSetting.isToggled();
    }

    public static Setting Ř(ѯ_0 ѯ_02) {
        return ((ԁ)ѯ_02).ƀ;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

