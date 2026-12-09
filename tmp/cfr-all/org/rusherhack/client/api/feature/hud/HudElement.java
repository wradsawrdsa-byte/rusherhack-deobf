/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 */
package org.rusherhack.client.api.feature.hud;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;

public abstract class HudElement
extends ScaledElementBase
implements IHudElement,
IBindable,
EventListener,
ILoggable,
Globals {
    private double Λ;
    private boolean Ӏ;
    public final ILogger logger;
    public HudElement$SnapPoint snapPoint;
    private final String δ;
    private double ŭ;
    public HudElement$Alignment alignment;
    private final List<Setting<?>> ǵ;
    private String ť;
    private String ˣ;
    public boolean dragging;
    private static int[] Ѓ;
    private static final Map l;

    @Override
    public IFontRenderer getFontRenderer() {
        Fonts fonts = RusherHackAPI.fonts();
        return Fonts.getHudFontRenderer();
    }

    /*
     * Exception decompiling
     */
    public void setStartX(double var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 4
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
    public void setStartY(double var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 4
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

    public void setDescription(String object) {
        Object object2;
        HudElement hudElement = object3;
        Object object3 = object;
        object = hudElement;
        ((HudElement)object).ť = object2 = object3;
    }

    @Override
    public boolean reset() {
        HudElement hudElement;
        HudElement hudElement2 = hudElement = this;
        HudElement hudElement3 = hudElement2;
        HudElement hudElement4 = hudElement2;
        boolean bl = IHudElement.super.reset();
        HudElement.setStartX(100.0);
        HudElement.setStartY(100.0);
        return bl;
    }

    /*
     * Exception decompiling
     */
    public double getStartX() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : DLOAD_3 - null : trying to set 3 previously set to 4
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
    public String getName() {
        return this.δ;
    }

    public HudElement(String object) {
        Object object2;
        double d2;
        double d3;
        HudElement$Alignment hudElement$Alignment;
        String string;
        HudElement hudElement = object3;
        Object object3 = object;
        Object object4 = object = hudElement;
        Object object5 = object;
        Object object6 = object;
        Object object7 = object;
        ((ScaledElementBase)object)();
        int n = 3 & 4;
        ((HudElement)object7).Ӏ = n;
        ((HudElement)object7).ť = string = "";
        Object object8 = object;
        ((HudElement)object6).ǵ = new ArrayList();
        Object var10_4 = null;
        ((HudElement)object6).snapPoint = var10_4;
        ((HudElement)object6).alignment = hudElement$Alignment = HudElement$Alignment.TOP_LEFT;
        int n2 = 5 >> 3;
        ((HudElement)object5).dragging = n2;
        ((HudElement)object5).ŭ = d3 = 0.0;
        ((HudElement)object4).Λ = d2 = 0.0;
        ((HudElement)object4).ˣ = object2 = object3;
        ((HudElement)object4).δ = object2;
        Object object9 = object;
        Object object10 = object9;
        ((HudElement)object).logger = RusherHackAPI.createLogger(HudElement.getName());
        super.setX((double)object);
        super.setY((double)object9);
        IBindManager iBindManager = RusherHackAPI.getBindManager();
        IBindManager.register((IBindable)object);
    }

    /*
     * Exception decompiling
     */
    public static HudElement$Alignment calculateAlignment(HudElement var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl76 : INVOKESTATIC - null : trying to set 5 previously set to 8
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
    public void setToggled(boolean bl) {
        int[] nArray = HudElement.ŗ();
        boolean bl2 = bl;
        HudElement hudElement = this;
        if (hudElement.Ӏ == bl2) {
            return;
        }
        try {
            if (bl2) {
                HudElement hudElement2 = hudElement;
                HudElement.onEnable();
                return;
            }
            HudElement hudElement3 = hudElement;
            HudElement.onDisable();
            return;
        }
        catch (Throwable throwable) {
            HudElement hudElement4 = hudElement;
            ILogger iLogger = HudElement.getLogger();
            String string = BlockReference.$("%%N >2N#0\t;9\tw\"\nw;:9wg");
            Object[] objectArray = new Object[2];
            (2 & 5)[hudElement] = HudElement.getName();
            objectArray[4 ^ 5] = throwable;
            Object[] objectArray2 = objectArray;
            ILog.error((String)objectArray, objectArray2);
            return;
        }
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int[] nArray = HudElement.ŗ();
        int n2 = n;
        HudElement hudElement = this;
        if (n2 == 0) {
            int n3 = 2 ^ 3;
            HudElement hudElement2 = hudElement;
            HudElement hudElement3 = hudElement;
            reference var13_7 = hudElement - HudElement.getStartX();
            ((HudElement)d2).ŭ = (double)var13_7;
            reference var15_8 = hudElement - HudElement.getStartY();
            hudElement3.Λ = (double)var15_8;
            double d4 = d3;
            hudElement3.dragging = d4;
            int n4 = 2 ^ 3;
            hudElement.snapPoint = (HudElement$SnapPoint)n4;
            return null;
        }
        return false;
    }

    @Override
    public void onKeybindEvent() {
        HudElement hudElement = this;
        HudElement.toggle();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static HudElement$Alignment calculateAlignment(double var0, double var2_1) {
        v0 = HudElement.ŗ();
        var7_2 = class_310.method_22683();
        var6_4 = Globals.mc;
        v1 = var0;
        cfr_temp_0 = var7_2 - (double)((float)class_1041.method_4486() / 2.0f);
        v2 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
        if (var6_4 == null) {
            v2 = v2 < 0 ? (Object)(3 >> 1) : (Object)false;
        }
        var1_5 /* !! */  = v2;
        v3 = var2_1;
        cfr_temp_1 = var7_2 - (double)((float)class_1041.method_4502() / 2.0f);
        v4 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 < 0 ? -1 : 1);
        if (var6_4 == null) {
            v4 = v4 <= 0 ? (Object)(4 ^ 5) : (Object)false;
        }
        var7_3 /* !! */  = v4;
        v5 /* !! */  = var1_5 /* !! */ ;
        if (var6_4 == null) {
            if (v5 /* !! */  != false) {
                v5 /* !! */  = var7_3 /* !! */ ;
                if (var6_4 == null) {
                    if (v5 /* !! */  != false) {
                        return HudElement$Alignment.TOP_LEFT;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v5 /* !! */  = var1_5 /* !! */ ;
            }
        }
        if (var6_4 == null) {
            if (v5 /* !! */  != false) {
                return HudElement$Alignment.BOTTOM_LEFT;
            }
            v5 /* !! */  = var7_3 /* !! */ ;
        }
        if (v5 /* !! */  != false) {
            return HudElement$Alignment.TOP_RIGHT;
        }
        return HudElement$Alignment.BOTTOM_RIGHT;
    }

    @Override
    public String getReferenceKey() {
        return "feature.hud_element." + IHudElement.super.getReferenceKey();
    }

    /*
     * Exception decompiling
     */
    @Override
    public JsonElement serialize() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl134 : ALOAD - null : trying to set 15 previously set to 10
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

    public HudElement$SnapPoint getSnapPoint() {
        return this.snapPoint;
    }

    public boolean shouldUpdateAlignment() {
        return (3 & 5) != 0;
    }

    @Override
    public boolean isListening() {
        return this.Ӏ;
    }

    public AbstractCommand createCommand() {
        return new ToggleableFeatureCommand(this);
    }

    @Override
    public void onEnable() {
        int n = 3 >> 1;
        this.Ӏ = n;
    }

    @Override
    public ILogger getLogger() {
        return this.logger;
    }

    @Override
    public boolean isDragging() {
        return this.dragging;
    }

    public HudElement$Alignment getAlignment() {
        return this.alignment;
    }

    @Override
    public void setX(double object) {
        HudElement hudElement = hudElement2;
        class_310 class_3102 = Globals.mc;
        HudElement hudElement2 = class_310.method_22683();
        double d2 = object;
        object = hudElement2 / (double)class_1041.method_4486();
        super.setX((double)object);
    }

    @Override
    public boolean isToggled() {
        return this.Ӏ;
    }

    @Override
    public String getDescription() {
        return this.ť;
    }

    /*
     * Exception decompiling
     */
    public double getStartY() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : DLOAD_3 - null : trying to set 3 previously set to 4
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
    public String getDisplayName() {
        return this.ˣ;
    }

    public void setSnapPoint(HudElement$SnapPoint object) {
        HudElement hudElement = object2;
        Object object2 = object;
        object = hudElement;
        Object object3 = object2;
        ((HudElement)object).snapPoint = object3;
    }

    @Override
    public String getBindReference() {
        String string = CommandUtils.$("+D,U8S(~%T)D!D D#UU\"F*M(~hR");
        Object[] objectArray = new Object[5 >> 2];
        Object[] objectArray2 = objectArray;
        this[HudElement.getName()] = String.toLowerCase();
        int n = 3 >> 2;
        return String.format((String)objectArray, (Object[])n);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl285 : ALOAD - null : trying to set 34 previously set to 26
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
    public double getX() {
        HudElement hudElement = this;
        class_310 class_3102 = Globals.mc;
        class_1041 class_10412 = class_310.method_22683();
        int n = class_1041.method_4486();
        return super.getX() * (double)n;
    }

    @Override
    public double getY() {
        HudElement hudElement = this;
        class_310 class_3102 = Globals.mc;
        class_1041 class_10412 = class_310.method_22683();
        int n = class_1041.method_4502();
        return super.getY() * (double)n;
    }

    /*
     * Exception decompiling
     */
    public void correctPosition(HudElement$Alignment var1, HudElement$Alignment var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl431 : RETURN - null : trying to set 24 previously set to 26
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
    public void onDisable() {
        int n = 3 & 4;
        this.Ӏ = n;
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        block0: {
            HudElement hudElement;
            int[] nArray = HudElement.ŗ();
            int n2 = n;
            HudElement hudElement2 = hudElement = this;
            if (!HudElement.isDragging() || n2 != 0) break block0;
            int n3 = 3 >> 2;
            hudElement.dragging = n3;
        }
    }

    @Override
    public boolean isHovered(double d2, double d3) {
        IThemeManager iThemeManager = RusherHackAPI.getThemeManager();
        HudHandlerBase hudHandlerBase = IThemeManager.getHudHandler();
        double d4 = d3;
        double d5 = d2;
        return HudHandlerBase.isElementHovered(this, d5, d4);
    }

    public void setDisplayName(String object) {
        Object object2;
        HudElement hudElement = object3;
        Object object3 = object;
        object = hudElement;
        ((HudElement)object).ˣ = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void mouseMoved(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : RETURN - null : trying to set 1 previously set to 3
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

    public HudElement(String string, String object) {
        HudElement hudElement = object2;
        Object object2 = object;
        Object object3 = object = hudElement;
        Object object4 = object3;
        ((HudElement)object3)(string);
        HudElement.setDescription((String)object2);
    }

    @Override
    public void setY(double object) {
        HudElement hudElement = hudElement2;
        class_310 class_3102 = Globals.mc;
        HudElement hudElement2 = class_310.method_22683();
        double d2 = object;
        object = hudElement2 / (double)class_1041.method_4502();
        super.setY((double)object);
    }

    @Override
    public double getScale() {
        IHudManager iHudManager = RusherHackAPI.getHudManager();
        return IHudManager.getScale();
    }

    @Override
    public List<Setting<?>> getSettings() {
        return this.ǵ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : ALOAD - null : trying to set 2 previously set to 3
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
    public void toggle() {
        int[] nArray = HudElement.ŗ();
        HudElement hudElement = this;
        HudElement hudElement2 = hudElement;
        HudElement hudElement3 = hudElement;
        HudElement.setToggled((!HudElement.isToggled() ? 2 ^ 3 : 0) != 0);
    }

    public static void ɏ(int[] nArray) {
        Ѓ = nArray;
    }

    public static int[] ŗ() {
        return Ѓ;
    }

    static {
        l = new HashMap(13);
        HudElement.ɏ(null);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

