/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_11231
 *  net.minecraft.class_11244
 *  net.minecraft.class_332
 *  net.minecraft.class_4588
 *  net.minecraft.class_8030
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;

public final class Ȼ
extends Record
implements class_11244 {
    private final class_8030 ǩ;
    private final class_11231 Ú;
    private final RenderPipeline ʤ;
    private final class_8030 շ;
    private final Consumer<class_4588> ͳ;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ȼ.class, "ʤ;Ú;շ;ǩ;ͳ", "ʤ", "Ú", "շ", "ǩ", "ͳ"}, this);
    }

    public Ȼ(RenderPipeline renderPipeline, class_11231 class_112312, class_332 class_3322, class_8030 class_80302, Consumer<class_4588> object) {
        Ȼ ȼ = object2;
        Object object2 = object;
        object = ȼ;
        ((Ȼ)object)(renderPipeline, class_112312, ((IMixinGuiGraphics)class_3322).getScissorStack().method_70863(), class_80302, (Consumer<class_4588>)object2);
    }

    public Ȼ(RenderPipeline renderPipeline, class_11231 class_112312, class_8030 class_80302, class_8030 class_80303, Consumer<class_4588> object) {
        Ȼ ȼ = object2;
        Object object2 = object;
        Object object3 = object = ȼ;
        Object object4 = object;
        ((Record)object)();
        ((Ȼ)object).ʤ = renderPipeline;
        ((Ȼ)object4).Ú = class_112312;
        ((Ȼ)object4).շ = class_80302;
        ((Ȼ)object3).ǩ = class_80303;
        ((Ȼ)object3).ͳ = object2;
    }

    public RenderPipeline comp_4055() {
        return this.ʤ;
    }

    public void method_70917(class_4588 object) {
        Ȼ ȼ = ȼ2;
        Ȼ ȼ2 = object;
        object = ȼ;
        Consumer<class_4588> consumer = ((Ȼ)object).ͳ;
        Consumer.accept(ȼ2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ȼ.class, "ʤ;Ú;շ;ǩ;ͳ", "ʤ", "Ú", "շ", "ǩ", "ͳ"}, this);
    }

    public class_8030 comp_4069() {
        return this.շ;
    }

    @Override
    public final boolean equals(Object object) {
        Ȼ ȼ = object2;
        Object object2 = object;
        object = ȼ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ȼ.class, "ʤ;Ú;շ;ǩ;ͳ", "ʤ", "Ú", "շ", "ǩ", "ͳ"}, object, object2);
    }

    public class_8030 comp_4274() {
        return this.ǩ;
    }

    public Consumer<class_4588> ƍ() {
        return this.ͳ;
    }

    public class_11231 comp_4056() {
        return this.Ú;
    }
}

