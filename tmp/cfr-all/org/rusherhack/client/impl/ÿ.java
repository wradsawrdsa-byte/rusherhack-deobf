/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.impl.ʫ;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ÿ
extends RenderableNotification {
    private double Ҭ;
    private double ʣ;
    private final ʫ ѹ;
    private long ƍ;
    private static final int Ͱ;
    private double ę;
    private double Ȣ;
    private static final int ȩ;
    private static Setting[] ο;
    private static final long b;
    private static final Map h;

    private double Ԧ() {
        ÿ ÿ2 = this;
        ÿ ÿ3 = this;
        ÿ ÿ4 = ÿ3;
        IFontRenderer iFontRenderer = ÿ.getFontRenderer();
        ÿ ÿ5 = ÿ3;
        double d2 = IFontRenderer.getStringWidth(Notification.getText());
        if (ÿ.Ѡ()) {
            d2 += 30.0;
        }
        return d2 += 10.0;
    }

    private boolean Ѡ() {
        return (4 ^ 5) != 0;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        ÿ ÿ2;
        Setting[] settingArray = ÿ.Ɗ();
        int n2 = n;
        ÿ ÿ3 = ÿ2 = this;
        if (ÿ.isHovered(d2, d3)) {
            int n3 = 4 ^ 5;
            ÿ ÿ4 = ÿ2;
            Timer timer = LivingNotification.getTimer();
            long l = System.currentTimeMillis();
            Timer.setTime((long)(ÿ2 - LivingNotification.getLifeSpan() + 700L));
            return (boolean)l;
        }
        return false;
    }

    public ÿ(class_2561 object, NotificationType notificationType, int n, ʫ ʫ2) {
        double d2;
        long l;
        Object ÿ3;
        ÿ ÿ2 = ÿ3;
        ÿ3 = object;
        object = ÿ2;
        Setting[] settingArray = ÿ.Ɗ();
        Object object2 = object;
        Object object3 = object;
        ((RenderableNotification)object)((class_2561)ÿ3, notificationType, n);
        ((ÿ)object).ƍ = l = System.currentTimeMillis();
        ((ÿ)object).ѹ = ʫ2;
        class_310 class_3102 = Globals.mc;
        ÿ3 = class_310.method_22683();
        reference var14_6 = object + ÿ.Ԧ();
        ((ÿ)((double)class_1041.method_4486())).Ҭ = (double)var14_6;
        ((ÿ)ÿ3).ʣ = d2 = (double)class_1041.method_4502();
        class_1041 class_10412 = ÿ3;
    }

    @Override
    public IFontRenderer getFontRenderer() {
        ʫ ʫ2 = this.ѹ;
        return IRenderable2D.getFontRenderer();
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHovered(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl90 : ICONST_0 - null : trying to set 3 previously set to 5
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
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Can only pop computation category 1
         *     at org.benf.cfr.reader.bytecode.opcode.OperationFactoryPop.getStackDelta(OperationFactoryPop.java:22)
         *     at org.benf.cfr.reader.bytecode.opcode.JVMInstr.getStackDelta(JVMInstr.java:315)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:199)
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
    private void Ȟ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl57 : ALOAD - null : trying to set 8 previously set to 4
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
    public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        ÿ ÿ2 = this;
    }

    public ÿ(class_2561 class_25612, NotificationType notificationType, ʫ iRenderable2D) {
        ÿ ÿ2 = iRenderable2D2;
        IRenderable2D iRenderable2D2 = iRenderable2D;
        iRenderable2D = ÿ2;
        NotificationType notificationType2 = notificationType;
        super(class_25612, notificationType2, notificationType2.getTypeID(), (ʫ)iRenderable2D2);
    }

    public static void Ð(Setting[] settingArray) {
        ο = settingArray;
    }

    public static Setting[] Ɗ() {
        return ο;
    }

    static {
        b = 131416563835282L;
        h = new HashMap(13);
        ÿ.Ð(null);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

