/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_2586
 */
package org.rusherhack.client.api.system;

import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_2586;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors$ColorMode;

public interface Colors {
    public ColorSetting primaryColor();

    public int getRainbowColor(ColorSetting var1, int var2);

    public Color getBlockEntityColor(class_2586 var1, Colors$ColorMode var2);

    public Color getEntityColor(class_1297 var1, Colors$ColorMode var2);
}

