/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import org.rusherhack.client.api.render.graphic.AbstractGraphic;

public final class TextureGraphic
extends AbstractGraphic {
    public TextureGraphic(String string, int n, int n2) {
        int n3 = n2;
        TextureGraphic textureGraphic = this;
        AbstractGraphic.ԝ();
        textureGraphic(StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(string), n, n3);
    }

    public TextureGraphic(InputStream inputStream, int n, int n2, int n3, int n4) {
        int n5 = n4;
        TextureGraphic textureGraphic = this;
        super(inputStream, n3, n5, n, n2);
    }

    public TextureGraphic(InputStream inputStream, int n, int n2) {
        int n3 = n2;
        TextureGraphic textureGraphic = this;
        textureGraphic(inputStream, 3 ^ 3, 2 & 5, n, n3);
        boolean bl = AbstractGraphic.Ⱦ();
    }
}

