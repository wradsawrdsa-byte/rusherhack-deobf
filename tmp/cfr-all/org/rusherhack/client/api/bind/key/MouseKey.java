/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  org.lwjgl.glfw.GLFW
 */
package org.rusherhack.client.api.bind.key;

import net.minecraft.class_151;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.impl.render.ԡ;

public final class MouseKey
extends GLFWKey {
    public int hashCode() {
        MouseKey mouseKey = this;
        String string = MouseKey.getLabel(3 >> 1);
        int n = String.hashCode();
        reference v3 = this + GLFWKey.getKeyCode();
        return (int)(this + GLFWKey.getScanCode());
    }

    /*
     * Exception decompiling
     */
    public boolean equals(Object var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ICONST_0 - null : trying to set 2 previously set to 4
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

    public MouseKey(int n) {
        int n2 = n;
        MouseKey mouseKey = this;
        super(n2, -1);
    }

    @Override
    public String getLabel(boolean bl) {
        MouseKey mouseKey;
        boolean bl2 = bl;
        MouseKey mouseKey2 = mouseKey = this;
        return GLFWConstants.getMouseKeyString(GLFWKey.getKeyCode(), bl2);
    }

    @Override
    public String getDisplayLabel() {
        MouseKey mouseKey = this;
        String string = MouseKey.getLabel((3 & 5) != 0);
        String string2 = "";
        return String.replace(ԡ.Ǥ("j"), string2);
    }

    @Override
    public boolean isKeyDown() {
        String[] stringArray = GLFWKey.Z();
        long l = GLFW.glfwGetCurrentContext();
        if (GLFW.glfwGetMouseButton((long)this, (int)GLFWKey.getKeyCode()) == (2 ^ 3)) {
            return 5 >> 2;
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

