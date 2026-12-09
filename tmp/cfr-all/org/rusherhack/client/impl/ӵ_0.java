/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.Z;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Ȣ;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.Ӥ;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

/*
 * Renamed from org.rusherhack.client.impl.ӵ
 */
public final class ӵ_0
extends ԁ {
    public Ӥ Ĵ;

    @Override
    public String Ъ() {
        Object t = ((ԁ)this).ƀ;
        return Setting.getDisplayValue();
    }

    public ӵ_0(PanelBase<?> panelBase, ŝ_0 ŝ_02, StringSetting object) {
        ӵ_0 ӵ_02 = object2;
        Object object2 = object;
        object = ӵ_02;
        ((ӵ_0)object)(panelBase, ŝ_02, (Setting)object2, (3 & 5) != 0);
    }

    /*
     * Exception decompiling
     */
    public ӵ_0(PanelBase<?> var1, ŝ_0 var2, Setting var3, boolean var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : ALOAD_1 - null : trying to set 0 previously set to 1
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

    public static Setting ԉ(ӵ_0 ӵ_02) {
        return ((ԁ)ӵ_02).ƀ;
    }

    public static Setting ԑ(ӵ_0 ӵ_02) {
        return ((ԁ)ӵ_02).ƀ;
    }

    public ӵ_0(PanelBase<?> panelBase, ŝ_0 ŝ_02, EnumSetting<?> object) {
        ӵ_0 ӵ_02 = object2;
        Object object2 = object;
        object = ӵ_02;
        ((ӵ_0)object)(panelBase, ŝ_02, (Setting)object2, (3 & 4) != 0);
    }

    public ӵ_0(PanelBase<?> panelBase, ŝ_0 ŝ_02, OptionSetting object) {
        ӵ_0 ӵ_02 = object2;
        Object object2 = object;
        object = ӵ_02;
        ((ӵ_0)object)(panelBase, ŝ_02, (Setting)object2, 5 >> 2);
    }

    @Override
    public void render(RenderContext object, double d2, double d3) {
        int n;
        ӵ_0 ӵ_02 = object2;
        Object object2 = object;
        Object object3 = object = ӵ_02;
        Object object4 = object3;
        Object object5 = object3;
        Object object6 = object3;
        Object object7 = object3;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        PanelBase.getRenderer();
        PanelBase<?> panelBase2 = PanelItemBase.getPanel();
        PanelBase.getFontRenderer();
        ((Ȣ)((Object)panelBase2)).Ƈ = n = Z.ԏ(d2, d3);
        super.render((RenderContext)object2, d2, d3);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        ӵ_0 ӵ_02;
        int n2;
        block7: {
            boolean bl = ȣ_0.Д();
            n2 = n;
            ӵ_0 ӵ_03 = ӵ_02 = this;
            if (!ŝ_0.ͷ(d2, d3)) break block7;
            switch (n2) {
                case 0: {
                    if (((ԁ)ӵ_02).ƀ instanceof EnumSetting) {
                        EnumSetting enumSetting = (EnumSetting)((ԁ)ӵ_02).ƀ;
                        EnumSetting.increment();
                        return 3 >> 1;
                    }
                }
                case 1: {
                    if (((ԁ)ӵ_02).ƀ instanceof EnumSetting) {
                        EnumSetting enumSetting = (EnumSetting)((ԁ)ӵ_02).ƀ;
                        EnumSetting.decrement();
                        return 3 >> 1;
                    }
                    break;
                }
            }
            if (n2 <= 2) {
                ӵ_0 ӵ_04 = ӵ_02;
                ӵ_0 ӵ_05 = ӵ_04;
                ӵ_0 ӵ_06 = ӵ_04;
                ŝ_0.Ŧ((!ŝ_0.ż() ? 3 & 5 : 0) != 0);
                return (2 ^ 3) != 0;
            }
        }
        return super.mouseClicked(d2, d3, n2);
    }

    public static Setting Ӏ(ӵ_0 ӵ_02) {
        return ((ԁ)ӵ_02).ƀ;
    }

    public static Setting γ(ӵ_0 ӵ_02) {
        return ((ԁ)ӵ_02).ƀ;
    }

    @Override
    public void Ǳ(IFontRenderer object) {
        ӵ_0 ӵ_02 = object2;
        Object object2 = object;
        object = ӵ_02;
    }

    private static String b(byte[] byArray) {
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

