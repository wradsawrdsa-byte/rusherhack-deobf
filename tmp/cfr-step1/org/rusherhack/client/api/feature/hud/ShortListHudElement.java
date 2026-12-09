/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement$1;
import org.rusherhack.client.api.feature.hud.ShortListHudElement$TextAxis;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public abstract class ShortListHudElement
extends HudElement {
    private double ѭ;
    private final ColorSetting Ȑ;
    private class_2561[] ī;
    public static final double PADDING = 1.0;
    public final EnumSetting<ShortListHudElement$TextAxis> axis;
    private double Ŕ;
    public static final class_2561 COMMA_SEPARATOR_COMPONENT;
    private static final Map n;

    @Override
    public void tick() {
        ShortListHudElement shortListHudElement = this;
        class_2561[] class_2561Array = ShortListHudElement.getComponents();
        this.ī = class_2561Array;
    }

    @Override
    public double getWidth() {
        int[] nArray = HudElement.ŗ();
        if (this.Ŕ <= 0.0 && (Globals.mc.field_1724 == null || Globals.mc.field_1687 == null)) {
            ShortListHudElement shortListHudElement = this;
            IFontRenderer iFontRenderer = HudElement.getFontRenderer();
            ShortListHudElement shortListHudElement2 = this;
            return IFontRenderer.getStringWidth(HudElement.getDisplayName());
        }
        return this.Ŕ;
    }

    public abstract class_2561[] getComponents();

    private static /* synthetic */ boolean lambda$new$0() {
        int[] nArray = HudElement.ŗ();
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        if (!IHudManager.isThemeColorSynced()) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderContent(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ALOAD_1 - null : trying to set 10 previously set to 7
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
    public double getHeight() {
        int[] nArray = HudElement.ŗ();
        if (this.ѭ <= 0.0 && (Globals.mc.field_1724 == null || Globals.mc.field_1687 == null)) {
            ShortListHudElement shortListHudElement = this;
            IFontRenderer iFontRenderer = HudElement.getFontRenderer();
            return IFontRenderer.getFontHeight() + 2.0;
        }
        return this.ѭ;
    }

    static {
        n = new HashMap(13);
        COMMA_SEPARATOR_COMPONENT = class_2561.method_43470((String)ɭ.ȭ("<?"));
    }

    public ShortListHudElement(String object) {
        ShortListHudElement$1 shortListHudElement$1;
        ShortListHudElement shortListHudElement = object2;
        Object object2 = object;
        object = shortListHudElement;
        ((HudElement)object)((String)object2);
        Object object3 = object;
        Object object4 = object;
        ShortListHudElement$1 shortListHudElement$12 = shortListHudElement$1;
        Object object5 = object4;
        shortListHudElement$1 = new ShortListHudElement$1((ShortListHudElement)object4, ɭ.ȭ("\\sm"), new Color(255, 255, 255));
        ((ShortListHudElement)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)()))).Ȑ = ColorSetting.setAlphaAllowed(5 >> 3);
        Object object6 = object;
        Object object7 = object;
        ((ShortListHudElement)object).axis = new EnumSetting<ShortListHudElement$TextAxis>(StringUtils.$("%)\r\""), ShortListHudElement$TextAxis.X);
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = ((ShortListHudElement)object).Ȑ;
        settingArray[3 >> 1] = ((ShortListHudElement)object).axis;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String d(byte[] byArray) {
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

