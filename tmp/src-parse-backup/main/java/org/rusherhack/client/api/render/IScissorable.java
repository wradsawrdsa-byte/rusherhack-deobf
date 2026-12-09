/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render;

public interface IScissorable {
    @Deprecated
    default public void endScissor() {
    }

    public void scissorBox(double var1, double var3, double var5, double var7);

    @Deprecated
    default public void beginScissor() {
    }

    public void popScissorBox();
}

