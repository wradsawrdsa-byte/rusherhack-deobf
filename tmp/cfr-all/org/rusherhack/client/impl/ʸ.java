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
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ś;
import org.rusherhack.client.impl.ǘ_0;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.client.impl.Ѽ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ʸ
extends ListItemContent {
    public final Ѽ A;
    private static final Map f = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Override
    public String getAsString(ListView$Column var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : ARETURN - null : trying to set 5 previously set to 6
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

    public ʸ(Ѽ object, ListView<ʸ> listView) {
        Object object2;
        String string;
        ʸ ʸ2 = arrayList;
        ArrayList arrayList = object;
        object = ʸ2;
        ((ListItemContent)object)(Ś.ƈ, listView);
        ((ʸ)object).A = arrayList;
        ArrayList arrayList2 = arrayList = new ArrayList();
        List.add(new ContextAction(CommandProcessingSink.$("=& "), () -> {
            џ_0 џ_02 = џ_0.π;
            ǘ_0 ǘ_02 = џ_0.ȟ();
            ǘ_0.Ĩ(this.A);
        }));
        ArrayList arrayList3 = arrayList;
        List.add(new ContextAction(ԡ.Ǥ("P4P,P"), () -> {
            џ_0 џ_02 = џ_0.π;
            ǘ_0 ǘ_02 = џ_0.ȟ();
            ǘ_0.ѫ(this.A);
        }));
        ArrayList arrayList4 = arrayList;
        if (((ʸ)object).A.Ķ) {
            string = CommandProcessingSink.$("#,&,Q/&i(& ,");
            object2 = object;
        } else {
            string = ԡ.Ǥ("Q<,ZxS9C7G1A=F");
            object2 = object;
        }
        boolean bl = List.add(new ContextAction(string, () -> {
            boolean bl = ϓ.ę();
            int n = !this.A.Ķ ? 5 >> 2 : 0;
            this.A.Ķ = n;
            Ś ś = Ś.ƈ;
            Ś.ʱ();
        }));
        WindowContent.setContextMenu(arrayList);
    }

    @Override
    public void onDoubleClick() {
        џ_0 џ_02 = џ_0.π;
        ǘ_0 ǘ_02 = џ_0.ȟ();
        ǘ_0.Ĩ(this.A);
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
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

