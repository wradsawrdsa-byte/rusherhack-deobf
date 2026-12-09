/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_9779
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_9779;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.impl.Ŧ;
import org.rusherhack.client.impl.Ǒ;
import org.rusherhack.client.impl.ѝ;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ư
 */
public final class ư_0
implements ѝ {
    public final /* synthetic */ Ǒ Ӥ;
    private final class_1297 ʳ;

    @Override
    public class_243 È() {
        class_1297 class_12972 = this.ʳ;
        class_310 class_3102 = Globals.mc;
        float f = class_9779.method_60637((3 ^ 3) != 0);
        return EntityUtils.interpolateEntityVec((class_1297)class_310.method_61966(), f);
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_238 b() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : ALOAD - null : trying to set 6 previously set to 7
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

    public ư_0(Ǒ ǒ, class_1297 object) {
        ư_0 ư_02 = ư_03;
        ư_0 ư_03 = object;
        object = ư_02;
        object.Ӥ = ǒ;
        object.ʳ = ư_03;
    }

    @Override
    public String getName() {
        return EntityUtils.getNameForEntity(this.ʳ);
    }

    @Override
    public int ը() {
        Ŧ ŧ = Ŧ.ü;
        ư_0 ư_02 = this;
        class_1297 class_12972 = ư_02.ʳ;
        Colors$ColorMode colors$ColorMode = (Colors$ColorMode)((Object)Setting.getValue());
        Color color = Ŧ.getEntityColor((class_1297)ư_02.Ӥ.ɑ, colors$ColorMode);
        return Color.getRGB();
    }

    public class_1297 ú() {
        return this.ʳ;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

