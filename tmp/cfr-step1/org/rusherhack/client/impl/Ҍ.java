/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ʁ;
import org.rusherhack.client.impl.х_0;
import org.rusherhack.client.џ_0;

public final class Ҍ
extends ListItemContent {
    public final /* synthetic */ х_0 Ų;
    public final File Õ;
    private static final Map f = new HashMap(13);

    private /* synthetic */ void lambda$getContextMenu$1() {
        File file = this.Õ;
        boolean bl = File.delete();
        Ҍ ҍ = this;
        ҍ.Ų.є();
    }

    private /* synthetic */ void lambda$getContextMenu$0() {
        String string;
        Ҍ ҍ;
        Ҍ ҍ2 = ҍ = string;
        string = Ҍ.Ԟ();
        џ_0 џ_02 = џ_0.π;
        ʁ ʁ2 = џ_0.Ū();
        boolean bl = 3 & 5;
        ʁ.Ƕ(string, bl);
    }

    public boolean ґ() {
        Ҍ ҍ = this;
        String string = Ҍ.Ԟ();
        џ_0 џ_02 = џ_0.π;
        ʁ ʁ2 = џ_0.Ū();
        return String.equalsIgnoreCase(ʁ.Я());
    }

    public Ҍ(х_0 х_02, Window window, File object) {
        Ҍ ҍ = object2;
        Object object2 = object;
        object = ҍ;
        ((Ҍ)object).Ų = х_02;
        ((ListItemContent)object)(window, ((Ҍ)object).Ų.ѿ);
        ((Ҍ)object).Õ = object2;
    }

    public String Ԟ() {
        File file = this.Õ;
        String string = File.getName();
        String string2 = "";
        return String.replace(PlayerInput.$("NS"), string2);
    }

    @Override
    public void onDoubleClick() {
        String string;
        Ҍ ҍ;
        Ҍ ҍ2 = ҍ = string;
        string = Ҍ.Ԟ();
        џ_0 џ_02 = џ_0.π;
        ʁ ʁ2 = џ_0.Ū();
        boolean bl = 3 & 5;
        ʁ.Ƕ(string, bl);
    }

    @Override
    public String getAsString(ListView$Column object) {
        Ҍ ҍ = object2;
        Object object2 = object;
        object = ҍ;
        if (object2 == ((Ҍ)object).Ų.Ճ) {
            Object object3 = object;
            return Ҍ.Ԟ();
        }
        return ItemReference.$("FD");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : ALOAD_0 - null : trying to set 2 previously set to 3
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

