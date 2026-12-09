/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10185
 *  net.minecraft.class_151
 *  net.minecraft.class_241
 *  net.minecraft.class_746
 */
package org.rusherhack.client.api.utils.objects;

import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.setting.Setting;

public final class PlayerInput$Builder {
    private boolean Ļ;
    private boolean É;
    private boolean ӑ;
    private boolean ñ;
    private boolean Ɵ;
    private boolean ӵ;

    public boolean right() {
        return this.ñ;
    }

    public boolean forward() {
        return this.Ɵ;
    }

    public PlayerInput$Builder forward(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.Ɵ = bl2 = bl3;
        return playerInput$Builder;
    }

    public PlayerInput$Builder backwards(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.É = bl2 = bl3;
        return playerInput$Builder;
    }

    public boolean jump() {
        return this.ӵ;
    }

    public PlayerInput$Builder sneak(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.ӑ = bl2 = bl3;
        return playerInput$Builder;
    }

    public PlayerInput build() {
        PlayerInput$Builder playerInput$Builder = this;
        PlayerInput$Builder playerInput$Builder2 = this;
        PlayerInput$Builder playerInput$Builder3 = this;
        return new PlayerInput(playerInput$Builder.Ɵ, playerInput$Builder.É, playerInput$Builder2.Ļ, playerInput$Builder2.ñ, playerInput$Builder3.ӵ, playerInput$Builder3.ӑ);
    }

    public PlayerInput$Builder right(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.ñ = bl2 = bl3;
        return playerInput$Builder;
    }

    public boolean left() {
        return this.Ļ;
    }

    public boolean sneak() {
        return this.ӑ;
    }

    public PlayerInput$Builder jump(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.ӵ = bl2 = bl3;
        return playerInput$Builder;
    }

    public PlayerInput$Builder(class_10185 object) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        PlayerInput$Builder playerInput$Builder = playerInput$Builder2;
        PlayerInput$Builder playerInput$Builder2 = object;
        object = playerInput$Builder;
        String string = PlayerInput.Օ();
        Object object2 = object;
        Object object3 = object2;
        PlayerInput$Builder playerInput$Builder3 = playerInput$Builder2;
        Object object4 = object2;
        PlayerInput$Builder playerInput$Builder4 = playerInput$Builder2;
        Object object5 = object;
        PlayerInput$Builder playerInput$Builder5 = playerInput$Builder4;
        Object object6 = object;
        PlayerInput$Builder playerInput$Builder6 = playerInput$Builder2;
        Object object7 = object;
        Object object8 = object;
        Object object9 = object;
        int n = 5 >> 3;
        ((PlayerInput$Builder)object9).Ɵ = n;
        int n2 = 3 ^ 3;
        ((PlayerInput$Builder)object9).É = n2;
        int n3 = n2;
        ((PlayerInput$Builder)object8).Ļ = n3;
        int n4 = 2 & 5;
        ((PlayerInput$Builder)object8).ñ = n4;
        int n5 = n4;
        ((PlayerInput$Builder)object7).ӵ = n5;
        int n6 = 3 & 4;
        ((PlayerInput$Builder)object7).ӑ = n6;
        playerInput$Builder6.Ɵ = bl6 = class_10185.comp_3159();
        ((PlayerInput$Builder)object).É = bl5 = class_10185.comp_3160();
        playerInput$Builder6.Ļ = bl4 = class_10185.comp_3161();
        ((PlayerInput$Builder)object6).ñ = bl3 = class_10185.comp_3162();
        playerInput$Builder2.ӵ = bl2 = class_10185.comp_3163();
        ((PlayerInput$Builder)object6).ӑ = bl = class_10185.comp_3164();
        PlayerInput$Builder playerInput$Builder7 = playerInput$Builder4;
        if (playerInput$Builder7 != null) {
            Setting.Ǭ(true);
        }
    }

    public boolean backwards() {
        return this.É;
    }

    public void release() {
        PlayerInput$Builder playerInput$Builder = this;
        PlayerInput$Builder playerInput$Builder2 = PlayerInput$Builder.forward((3 & 4) != 0);
        PlayerInput$Builder playerInput$Builder3 = PlayerInput$Builder.backwards((2 & 5) != 0);
        PlayerInput$Builder playerInput$Builder4 = PlayerInput$Builder.left((2 & 5) != 0);
        PlayerInput$Builder playerInput$Builder5 = PlayerInput$Builder.right((3 ^ 3) != 0);
        PlayerInput$Builder playerInput$Builder6 = PlayerInput$Builder.jump((3 & 4) != 0);
        PlayerInput$Builder.sneak((3 ^ 3) != 0);
    }

    public PlayerInput$Builder left(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.Ļ = bl2 = bl3;
        return playerInput$Builder;
    }

    public PlayerInput$Builder(class_746 object) {
        PlayerInput$Builder playerInput$Builder = playerInput$Builder2;
        PlayerInput$Builder playerInput$Builder2 = object;
        object = playerInput$Builder;
        super(((class_746)playerInput$Builder2).field_3913.field_54155);
    }

    public PlayerInput$Builder() {
        PlayerInput$Builder playerInput$Builder = this;
        PlayerInput$Builder playerInput$Builder2 = this;
        PlayerInput$Builder playerInput$Builder3 = this;
        int n = 5 >> 3;
        playerInput$Builder3.Ɵ = n;
        int n2 = 2 & 5;
        playerInput$Builder3.É = n2;
        int n3 = n2;
        playerInput$Builder2.Ļ = n3;
        int n4 = 3 >> 2;
        playerInput$Builder2.ñ = n4;
        int n5 = n4;
        playerInput$Builder.ӵ = n5;
        int n6 = 3 & 4;
        playerInput$Builder.ӑ = n6;
    }

    /*
     * Exception decompiling
     */
    public float y() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : IFEQ - null : trying to set 2 previously set to 3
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

    public class_241 movementVector() {
        class_241 class_2412;
        class_241 class_2413 = class_2412;
        class_241 class_2414 = class_2412;
        PlayerInput$Builder.x()((float)this, PlayerInput$Builder.y());
        return this;
    }

    /*
     * Exception decompiling
     */
    public float x() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : IFEQ - null : trying to set 2 previously set to 3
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

