/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;

public interface IGraphic {
    @Deprecated
    default public InputStream getInputStream() {
        IGraphic iGraphic = this;
        return IGraphic.openInputStream();
    }

    public InputStream openInputStream();

    public int getYOffset();

    public int getXOffset();

    public int getHeight();

    public int getWidth();
}

