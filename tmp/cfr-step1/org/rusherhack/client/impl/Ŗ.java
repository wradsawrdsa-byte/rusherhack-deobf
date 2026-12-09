/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_2371
 *  net.minecraft.class_3545
 *  net.minecraft.class_8786
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_3545;
import net.minecraft.class_8786;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.Ρ;
import org.rusherhack.client.impl.Ե;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Timer;

public final class Ŗ
extends ModuleCommand {
    private Ρ Ƭ;
    public final /* synthetic */ Ե ϰ;
    private static final Map o = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ε(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : RETURN - null : trying to set 0 previously set to 2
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

    public Ŗ(Ե ե, IModule iFeature) {
        Ŗ ŗ = iFeature2;
        IFeature iFeature2 = iFeature;
        IFeature iFeature3 = iFeature = ŗ;
        ((Ŗ)iFeature).ϰ = ե;
        super((IModule)iFeature2);
        Object var9_3 = null;
        ((Ŗ)iFeature).Ƭ = var9_3;
        String[] stringArray = new String[3 >> 1];
        stringArray[3 & 4] = Timer.$("8])Q:]");
        AbstractCommand.addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"get"})
    @CommandExecutor$Argument(value={"recipe name"})
    private String ҙ(String object) {
        Ρ ρ;
        int n = ͼ.ǘ();
        Ŗ ŗ = class_35452;
        class_3545<class_2371<class_1799>, class_1799> class_35452 = object;
        object = ŗ;
        HashMap<String, class_8786<?>> hashMap = ((Ŗ)object).ϰ.ƈ;
        if ((class_35452 = (class_8786)HashMap.get(class_35452)) == null) {
            return DispatchException.$("%6f)f\f)(");
        }
        class_3545<class_2371<class_1799>, class_1799> class_35453 = class_35452;
        int n2 = 3;
        int n3 = 3;
        class_35452 = Ե.Ƚ(class_8786.comp_1933(), n3, n2);
        String string = "w:]$].8])Q:]";
        Object object2 = object;
        ((Ŗ)object2).Ƭ = ρ = new Ρ(class_35452);
        EventBus.subscribe(object);
        return Timer.$((String)((Object)џ_0.Վ));
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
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

