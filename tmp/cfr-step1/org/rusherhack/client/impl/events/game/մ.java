/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.core.event.stage.Stage;

public final class մ
extends ì {
    private final int n;
    private final class_2680 Ǿ;

    public int ʣ() {
        return this.n;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public մ(class_2338 class_23382, class_2680 class_26802, int n) {
        մ մ2;
        int n2 = n;
        մ մ3 = մ2 = this;
        super(class_23382, null);
        մ3.Ǿ = class_26802;
        մ3.n = n2;
    }

    public class_2680 Ʊ() {
        return this.Ǿ;
    }
}

