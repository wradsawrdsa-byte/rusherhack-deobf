/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ł_0;
import org.rusherhack.client.impl.ˣ;
import org.rusherhack.client.impl.ӽ;

/*
 * Exception performing whole class analysis ignored.
 */
public final class Ѯ
extends ListView<ӽ> {
    public final /* synthetic */ ˣ մ;
    private static final Map h = new HashMap(13);

    /*
     * Exception decompiling
     */
    private static /* synthetic */ void lambda$new$1(boolean var0, ӽ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : RETURN - null : trying to set 0 previously set to 3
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
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    public Ѯ(ˣ iScrollable, String string, Window window, List list) {
        void var3_5;
        void var2_4;
        void var4_6;
        Ѯ iScrollable2;
        Ѯ ѯ;
        void bl = ѯ;
        ѯ = iScrollable2;
        void v0 = var4_6;
        Ѯ ѯ2 = ѯ;
        ѯ.մ = bl;
        super((String)var2_4, (Window)var3_5, var4_6);
        ListView.addColumn(DrawMode.$("Qtaujfib"));
        boolean bl2 = bl == ((ˣ)((Object)ѯ2)).Ь ? 5 >> 2 : false;
        Ѯ ѯ3 = ѯ;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[3 ^ 3] = bl2 ? DrawMode.$("Bumbjc") : PlayerInput.$("xXD");
        Object[] objectArray2 = objectArray;
        boolean bl3 = bl2;
        Ѯ ѯ4 = ѯ;
        WindowContent.setContextMenu(List.of(new ContextAction(String.format(PlayerInput.$(";XPN"), objectArray2), () -> ѯ4.lambda$new$0(bl3))));
        Ѯ ѯ5 = ѯ;
        boolean bl4 = bl2;
        ListView.setDeleteCallback(object -> Ѯ.lambda$new$1(bl3, (ӽ)object));
    }

    private /* synthetic */ void lambda$new$0(boolean bl) {
        boolean bl2 = bl;
        Ѯ ѯ = this;
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IWindowManager.popupWindow(new ł_0(ѯ.մ, bl2));
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

