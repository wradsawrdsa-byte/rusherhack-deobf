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
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.client.impl.Ѯ;
import org.rusherhack.client.impl.ӽ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;

public final class ˣ
extends ResizeableWindow {
    private final Ѯ у;
    private final List<ӽ> ɤ;
    private final Ѯ ȱ;
    private final TabbedView Λ;
    public final List<ӽ> Ь;
    public static ˣ Ҡ;
    private static final Map q;

    public ˣ() {
        ˣ ˣ2;
        Object object;
        ˣ ˣ3;
        ˣ ˣ4 = ˣ3 = this;
        super(Έ.p("/.+6#-$1"), 300.0, 310.0, 150.0, 100.0);
        ˣ ˣ5 = ˣ3;
        ˣ4.Ь = new ArrayList<ӽ>();
        ˣ ˣ6 = ˣ3;
        ˣ5.ɤ = new ArrayList<ӽ>();
        Ҡ = ˣ4;
        try {
            object = ˣ3;
            Window.setIcon(new VectorGraphic(DispatchException.$("45#.%i\r46/\t5E1()5E4*2)551()h0\r"), 64, 64));
            ˣ2 = ˣ3;
        }
        catch (Exception exception) {
            object = џ_0.Ԥ;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 & 4] = exception;
            Object[] objectArray2 = objectArray;
            ILog.error(Έ.p("\f##./&j6%b&-+&j+)-$b,-8b'&#>+%,9b=+$&%5"), objectArray2);
            ˣ2 = ˣ3;
        }
        ResizeableWindow.setMinWidth(100.0);
        ˣ ˣ7 = ˣ3;
        ResizeableWindow.setMinHeight(100.0);
        ˣ ˣ8 = ˣ3;
        ˣ ˣ9 = ˣ3;
        ˣ3.у = new Ѯ(ˣ9, DispatchException.$(",4#\""), ˣ9, ˣ9.Ь);
        ˣ ˣ10 = ˣ3;
        ˣ ˣ11 = ˣ3;
        ˣ8.ȱ = new Ѯ(ˣ11, Έ.p("$''+/1"), ˣ11, ˣ11.ɤ);
        ˣ ˣ12 = ˣ3;
        ˣ ˣ13 = ˣ3;
        ˣ3.Λ = new TabbedView((Window)ˣ13, List.of(ˣ3.у, ˣ13.ȱ));
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(ˣ3);
    }

    @Override
    public WindowView getRootView() {
        return this.Λ;
    }

    @Subscribe
    private void Ӹ(EventRusherHack$PostInit object) {
        ˣ ˣ2 = object2;
        Object object2 = object;
        Object object3 = object = ˣ2;
        ˣ.յ();
    }

    /*
     * Exception decompiling
     */
    public void յ() {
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

