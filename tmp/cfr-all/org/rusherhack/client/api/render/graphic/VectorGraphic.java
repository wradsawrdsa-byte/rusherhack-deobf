/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import org.rusherhack.client.api.render.graphic.AbstractGraphic;

@Deprecated
public final class VectorGraphic
extends AbstractGraphic {
    private int Ȇ;
    private int Ƒ;

    public VectorGraphic(String string, int n, int n2) {
        int n3 = n2;
        VectorGraphic vectorGraphic = this;
        vectorGraphic(StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(string), n, n3);
    }

    public VectorGraphic(InputStream inputStream, int n, int n2) {
        int n3 = n2;
        VectorGraphic vectorGraphic = this;
        super(inputStream, n, n3, 2 & 5, 3 & 4);
    }

    public void setSvgHeight(int n) {
        int n2;
        int n3 = n;
        VectorGraphic vectorGraphic = this;
        vectorGraphic.Ƒ = n2 = n3;
    }

    public void setSvgWidth(int n) {
        int n2;
        int n3 = n;
        VectorGraphic vectorGraphic = this;
        vectorGraphic.Ȇ = n2 = n3;
    }
}

