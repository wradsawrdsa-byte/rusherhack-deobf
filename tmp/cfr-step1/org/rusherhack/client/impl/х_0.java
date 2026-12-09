/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.Ɇ;
import org.rusherhack.client.impl.ҋ_0;
import org.rusherhack.client.impl.Ҍ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.logging.ILog;

/*
 * Renamed from org.rusherhack.client.impl.х
 */
public final class х_0
extends ResizeableWindow {
    private final TabbedView Ғ;
    private final ArrayList<Ҍ> ъ;
    public final ListView<Ҍ> ѿ;
    public final ListView$Column Ճ;
    public static х_0 я;
    private static final Map q;

    @Override
    public WindowView getRootView() {
        return this.Ғ;
    }

    /*
     * Exception decompiling
     */
    public void є() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : INVOKESTATIC - null : trying to set 8 previously set to 5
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
    private void а(EventRusherHack$PostInit object) {
        х_0 х_02 = object2;
        Object object2 = object;
        Object object3 = object = х_02;
        х_0.є();
    }

    public х_0() {
        ComboContent comboContent;
        ButtonComponent buttonComponent;
        х_0 х_02;
        Object object;
        х_0 х_03 = iScrollable;
        super(ElementBase.$("W*z#}\"g"), 150.0, 310.0, 140.0, 100.0);
        х_03.ъ = new ArrayList();
        я = х_03;
        try {
            object = х_03;
            Window.setIcon(new VectorGraphic(ItemReference.$("Z[M@KZXA[Y_FG[YKFA[)_FG^"), 64, 64));
            х_02 = х_03;
        }
        catch (Exception exception) {
            object = џ_0.Ԥ;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[2 & 5] = exception;
            Object[] objectArray2 = objectArray;
            ILog.error(ElementBase.$("u,x pe`*4){$pe}&{+4#{74{+r,s642}+p*c"), objectArray2);
            х_02 = х_03;
        }
        ResizeableWindow.setMinHeight(100.0);
        х_0 х_04 = х_03;
        х_0 х_05 = х_04;
        х_0 х_06 = х_04;
        ResizeableWindow.setMinWidth(100.0);
        Window.setHidden((boolean)х_04);
        х_0 х_07 = х_03;
        (5 >> 2).ѿ = new ListView<Ҍ>(ItemReference.$("xGAM"), (Window)х_07, (List<Ҍ>)х_07.ъ);
        ListView<Ҍ> listView = х_03.ѿ;
        List<ContextAction> list = WindowContent.getContextMenu();
        List.add(new ContextAction(ElementBase.$("Z c"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            IWindowManager.popupWindow(new ҋ_0(this));
        }));
        ListView<Ҍ> listView2 = х_03.ѿ;
        ListView.setDeleteCallback(var1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : RETURN - null : trying to set 1 previously set to 3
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
        х_0 х_08 = х_03;
        ((х_0)((Object)х_03.ѿ)).Ճ = ListView.addColumn(ItemReference.$("fE"));
        х_0 х_09 = х_03;
        IScrollable iScrollable = new Ɇ(х_09, х_09);
        х_0 х_010 = х_03;
        ButtonComponent buttonComponent2 = new ButtonComponent(х_010, ElementBase.$("f u1q"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            IWindowManager.popupWindow(new ҋ_0(this));
        });
        х_0 х_011 = х_03;
        ButtonComponent buttonComponent3 = buttonComponent = new ButtonComponent(х_011, ItemReference.$("dI"), () -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : RETURN - null : trying to set 1 previously set to 4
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
        ButtonComponent.setPredicate(var1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ICONST_0 - null : trying to set 1 previously set to 3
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
        ComboContent comboContent2 = comboContent = new ComboContent(х_03);
        ButtonComponent buttonComponent4 = buttonComponent2;
        ComboContent comboContent3 = comboContent2;
        ComboContent$AnchorSide comboContent$AnchorSide = ComboContent$AnchorSide.RIGHT;
        ComboContent.addContent(buttonComponent, comboContent$AnchorSide);
        ComboContent$AnchorSide comboContent$AnchorSide2 = ComboContent$AnchorSide.RIGHT;
        ComboContent.addContent(comboContent2, comboContent$AnchorSide2);
        х_0 х_012 = х_03;
        х_03.Ғ = new TabbedView((Window)х_03, List.of(х_03.ѿ, iScrollable, comboContent));
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(х_03);
    }

    static {
        q = new HashMap(13);
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String f(byte[] byArray) {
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

