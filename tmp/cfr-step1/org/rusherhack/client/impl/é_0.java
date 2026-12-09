/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_2378
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2586
 *  net.minecraft.class_2960
 *  net.minecraft.class_5250
 *  net.minecraft.class_7923
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2960;
import net.minecraft.class_5250;
import net.minecraft.class_7923;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.Ŧ;
import org.rusherhack.client.impl.Ǒ;
import org.rusherhack.client.impl.ѝ;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.é
 */
public final class é_0
implements ѝ {
    public final /* synthetic */ Ǒ Є;
    private final class_2586 ջ;

    @Override
    public int ը() {
        Ŧ ŧ = Ŧ.ü;
        é_0 é_02 = this;
        class_2586 class_25862 = é_02.ջ;
        Colors$ColorMode colors$ColorMode = (Colors$ColorMode)((Object)Setting.getValue());
        Color color = Ŧ.getBlockEntityColor((class_2586)é_02.Є.с, colors$ColorMode);
        return Color.getRGB();
    }

    public class_2586 П() {
        return this.ջ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_238 b() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : INVOKESTATIC - null : trying to set 4 previously set to 5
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
        class_2378 class_23782 = class_7923.field_41181;
        class_2586 class_25862 = this.ջ;
        class_2960 class_29602 = class_2378.method_10221((Object)class_2586.method_11017());
        class_5250 class_52502 = class_2561.method_43471((String)class_2960.method_42094());
        return class_5250.getString();
    }

    @Override
    public class_243 È() {
        class_2586 class_25862 = this.ջ;
        class_2338 class_23382 = class_2586.method_11016();
        return class_2338.method_46558();
    }

    public é_0(Ǒ ǒ, class_2586 object) {
        é_0 é_02 = é_03;
        é_0 é_03 = object;
        object = é_02;
        object.Є = ǒ;
        object.ջ = é_03;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

