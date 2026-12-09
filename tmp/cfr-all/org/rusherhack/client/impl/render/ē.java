/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.core.interfaces.INamed;

public final class ē
extends Record
implements INamed {
    public final Font Ȣ;
    private final Path ŏ;

    public ē(Font font, Path object) {
        ē ē2 = object2;
        Object object2 = object;
        Object object3 = object = ē2;
        ((Record)object)();
        ((ē)object3).Ȣ = font;
        ((ē)object3).ŏ = object2;
    }

    @Override
    public String getName() {
        Font font = this.Ȣ;
        return Font.getFontName();
    }

    public Path ī() {
        return this.ŏ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ē.class, "Ȣ;ŏ", "Ȣ", "ŏ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ē.class, "Ȣ;ŏ", "Ȣ", "ŏ"}, this);
    }

    public Font Ĺ() {
        return this.Ȣ;
    }

    @Override
    public final boolean equals(Object object) {
        ē ē2 = object2;
        Object object2 = object;
        object = ē2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ē.class, "Ȣ;ŏ", "Ȣ", "ŏ"}, object, object2);
    }
}

