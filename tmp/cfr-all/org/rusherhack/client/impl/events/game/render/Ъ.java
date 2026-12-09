/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_5684
 *  net.minecraft.class_8000
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl.events.game.render;

import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class Ъ
extends EventCancellable {
    private final int ǘ;
    private final class_8000 Ʋ;
    private final int Ֆ;
    private final class_332 Ȗ;
    private final List<class_5684> Ј;

    public int ӏ() {
        return this.ǘ;
    }

    public Ъ(class_332 class_3322, List<class_5684> list, int n, int n2, class_8000 object) {
        Ъ ъ = ъ2;
        Ъ ъ2 = object;
        Object object2 = object = ъ;
        Object object3 = object;
        object.Ȗ = class_3322;
        object3.Ј = list;
        object3.ǘ = n;
        object2.Ֆ = n2;
        object2.Ʋ = ъ2;
    }

    public class_332 ƾ() {
        return this.Ȗ;
    }

    public Matrix3x2fStack θ() {
        class_332 class_3322 = this.Ȗ;
        return class_332.method_51448();
    }

    public int Ȇ() {
        return this.Ֆ;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public class_8000 Ժ() {
        return this.Ʋ;
    }

    public List<class_5684> Ա() {
        return this.Ј;
    }
}

