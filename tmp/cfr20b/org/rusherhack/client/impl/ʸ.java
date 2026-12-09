/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  org.rusherhack.client.api.feature.window.Window
 *  org.rusherhack.client.api.ui.window.content.ListItemContent
 *  org.rusherhack.client.api.ui.window.content.WindowContent
 *  org.rusherhack.client.api.ui.window.context.ContextAction
 *  org.rusherhack.client.api.ui.window.view.ListView
 *  org.rusherhack.client.api.ui.window.view.ListView$Column
 *  org.rusherhack.client.impl.render.ԡ
 *  org.rusherhack.client.impl.Ś
 *  org.rusherhack.client.impl.ǘ
 *  org.rusherhack.client.impl.ϓ
 *  org.rusherhack.client.impl.Ѽ
 *  org.rusherhack.client.џ
 *  org.rusherhack.core.command.processing.CommandProcessingSink
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ś;
import org.rusherhack.client.impl.ǘ;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.client.impl.Ѽ;
import org.rusherhack.client.џ;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ʸ
extends ListItemContent {
    public final Ѽ A;
    private static final Map f = new HashMap(13);

    /*
     * Exception decompiling
     */
    public String getAsString(ListView.Column var1) {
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
        ʸ ʸ2 = object3;
        Object object3 = object;
        object = ʸ2;
        super((Window)Ś.ƈ, listView);
        object.A = object3;
        Object object4 = object3 = new ArrayList();
        List.add(new ContextAction(CommandProcessingSink.$((String)"=& "), () -> {
            џ џ2 = џ.π;
            ǘ ǘ2 = џ.ȟ();
            ǘ.Ĩ((Ѽ)this.A);
        }));
        Object object5 = object3;
        List.add(new ContextAction(ԡ.Ǥ((String)"P4P,P"), () -> {
            џ џ2 = џ.π;
            ǘ ǘ2 = џ.ȟ();
            ǘ.ѫ((Ѽ)this.A);
        }));
        Object object6 = object3;
        if (((ʸ)((Object)object)).A.Ķ) {
            string = CommandProcessingSink.$((String)"#,&,Q/&i(& ,");
            object2 = object;
        } else {
            string = ԡ.Ǥ((String)"Q<,ZxS9C7G1A=F");
            object2 = object;
        }
        boolean bl = List.add(new ContextAction(string, () -> {
            boolean bl = ϓ.ę();
            int n = !this.A.Ķ ? 5 >> 2 : 0;
            this.A.Ķ = n;
            Ś ś = Ś.ƈ;
            Ś.ʱ();
        }));
        WindowContent.setContextMenu((List)((List)object3));
    }

    public void onDoubleClick() {
        џ џ2 = џ.π;
        ǘ ǘ2 = џ.ȟ();
        ǘ.Ĩ((Ѽ)this.A);
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

