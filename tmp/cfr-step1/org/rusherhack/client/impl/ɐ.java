/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_239
 *  net.minecraft.class_243
 *  net.minecraft.class_3965
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.client.impl.events.game.Ŭ;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class ɐ
extends ToggleableModule {
    public static class_2338 ӗ;
    public static class_243 ц;
    private final BlockListSetting ə;

    public ɐ() {
        super(Á.Ӿ("\"520"), ModuleCategory.CLIENT);
        ɐ ɐ2 = this;
        ɐ2.ə = new BlockListSetting(CommandProcessingSink.$("3%*:@"), Á.Ӿ("$8)1.02%\"w%;(4,$"), new class_2248[3 >> 2]);
        ɐ ɐ3 = this;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[3 ^ 3] = this.ə;
        Module.registerSettings(settingArray);
    }

    @Subscribe
    private void Э(Ŭ object) {
        ɐ ɐ2 = object2;
        Object object2 = object;
        object = ɐ2;
        Object object3 = object2;
        ӗ = ì.ͳ();
    }

    @Subscribe
    private void ã(EventRender3D eventRender3D) {
        IRenderer3D iRenderer3D;
        Setting[] settingArray = ə_0.ʋ();
        ɐ ɐ2 = ɐ3;
        if (Globals.mc.field_1765 == null) {
            return;
        }
        ɐ ɐ3 = Globals.mc.field_1765;
        if (ɐ3 instanceof class_3965) {
            iRenderer3D = (class_3965)ɐ3;
        }
        EventRender3D eventRender3D2 = eventRender3D;
        iRenderer3D = EventRender3D.getRenderer();
        class_239 class_2392 = Globals.mc.field_1765;
        ɐ3 = class_239.method_17784();
        IRenderer3D iRenderer3D2 = iRenderer3D;
        IRenderer3D iRenderer3D3 = iRenderer3D2;
        IRenderer3D iRenderer3D4 = iRenderer3D2;
        IRenderer3D iRenderer3D5 = iRenderer3D2;
        EventRender3D eventRender3D3 = eventRender3D;
        IRenderer3D.begin(EventRender3D.getMatrixStack());
        float f = 0.3f;
        Color color = ColorUtils.transparency(Color.RED, f);
        int n = Color.getRGB();
        class_746 class_7462 = Globals.mc.field_1724;
        class_243 class_2432 = class_746.method_73189();
        class_243 class_2433 = class_2432;
        class_243 class_2434 = class_2432;
        class_243 class_2435 = class_2432;
        iRenderer3D = class_243.method_1031((double)1.0, (double)0.0, (double)0.0);
        ɐ3 = class_243.method_1031((double)1.0, (double)0.0, (double)1.0);
        class_243 class_2436 = class_243.method_1031((double)0.0, (double)0.0, (double)1.0);
        int n2 = n;
        class_243 class_2437 = class_2436;
        ɐ ɐ4 = ɐ3;
        IRenderer3D iRenderer3D6 = iRenderer3D;
        IRenderer3D.drawQuad(class_2432, (class_243)iRenderer3D6, (class_243)ɐ4, class_2437, n2);
        IRenderer3D.end();
    }

    @Subscribe
    private void Ӂ(EventUpdate object) {
        ɐ ɐ2 = object2;
        Object object2 = object;
        object = ɐ2;
    }

    static {
        ц = null;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

