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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ξ_0;
import org.rusherhack.client.impl.ҽ;
import org.rusherhack.client.impl.Է;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.logging.ILog;

public final class ԓ
extends ResizeableWindow {
    public final ListView$Column c;
    public final ListView<ҽ> ħ;
    public static ԓ Օ;
    public final ListView$Column յ;
    public final ListView$Column ɑ;
    private final TabbedView Ϸ;
    private final ArrayList<ҽ> ľ;
    private static final Map r;

    public ԓ() {
        ComboContent comboContent;
        ԓ ԓ2;
        Object object;
        ԓ ԓ3 = iScrollable;
        super(DrawMode.$("Pe~thmipt"), 460.0, 310.0, 250.0, 100.0);
        ԓ3.ľ = new ArrayList();
        Օ = ԓ3;
        try {
            object = ԓ3;
            Window.setIcon(new VectorGraphic(StringCapture.$("=:<'*='.,$`(=.?'&,<`8&!+ 8<`8.6? &!;<8&!+ 8a<9("), 64, 64));
            ԓ2 = ԓ3;
        }
        catch (Exception exception) {
            object = џ_0.Ԥ;
            Object[] objectArray = new Object[3 & 5];
            objectArray[3 ^ 3] = exception;
            Object[] objectArray2 = objectArray;
            ILog.error(DrawMode.$("Bfmkac$sk'hhec$pe~thmipt$pmi`hs'mdki"), objectArray2);
            ԓ2 = ԓ3;
        }
        ResizeableWindow.setMinWidth(200.0);
        ԓ ԓ4 = ԓ3;
        ResizeableWindow.setMinHeight(100.0);
        ԓ ԓ5 = ԓ3;
        ԓ3.ħ = new ListView<ҽ>(StringCapture.$(".6? &!;<"), (Window)ԓ5, (List<ҽ>)ԓ5.ľ);
        ListView<ҽ> listView = ԓ3.ħ;
        List<ContextAction> list = WindowContent.getContextMenu();
        List.add(new ContextAction(DrawMode.$("Iap"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            IWindowManager.popupWindow(new ξ_0(this, null));
        }));
        ListView<ҽ> listView2 = ԓ3.ħ;
        ListView.setDeleteCallback(ҽ2 -> {
            џ_0 џ_02 = џ_0.π;
            Է է = џ_0.Ǿ();
            Է.removeWaypoint(ҽ2.Ӌ);
        });
        ԓ ԓ6 = ԓ3;
        ԓ ԓ7 = ԓ6;
        ԓ ԓ8 = ԓ6;
        ԓ ԓ9 = ԓ6;
        ((ԓ)((Object)ԓ6.ħ)).յ = ListView.addColumn(StringCapture.$(".\"*"));
        ((ԓ)((Object)ԓ6.ħ)).c = ListView.addColumn(DrawMode.$("Wbvqau"));
        double d2 = 0.75;
        ((ԓ)((Object)ԓ6.ħ)).ɑ = ListView.addColumn(StringCapture.$(" ((#*+"), d2);
        ԓ ԓ10 = ԓ3;
        IScrollable iScrollable = new ButtonComponent(ԓ10, DrawMode.$("F`c"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            IWindowManager.popupWindow(new ξ_0(this, null));
        });
        ComboContent comboContent2 = comboContent = new ComboContent(ԓ3);
        ComboContent$AnchorSide comboContent$AnchorSide = ComboContent$AnchorSide.RIGHT;
        ComboContent.addContent((WindowContent)iScrollable, comboContent$AnchorSide);
        ԓ ԓ11 = ԓ3;
        ԓ3.Ϸ = new TabbedView((Window)ԓ3, List.of(ԓ3.ħ, comboContent));
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(ԓ3);
    }

    @Subscribe
    private void ɿ(EventRusherHack$PostInit object) {
        ԓ ԓ2 = object2;
        Object object2 = object;
        Object object3 = object = ԓ2;
        ԓ.ę();
    }

    /*
     * Exception decompiling
     */
    public void ę() {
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

    @Override
    public WindowView getRootView() {
        return this.Ϸ;
    }

    static {
        r = new HashMap(13);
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

