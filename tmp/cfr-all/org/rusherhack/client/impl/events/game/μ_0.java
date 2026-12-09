/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_265
 *  net.minecraft.class_2680
 *  net.minecraft.class_3726
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.events.game.μ
 */
public final class μ_0
extends EventCancellable {
    private final class_2338 ʦ;
    private final class_2680 ʡ;
    private class_265 Ņ;
    private final class_3726 ϖ;

    public class_2338 Р() {
        return this.ʦ;
    }

    public class_3726 Ļ() {
        return this.ϖ;
    }

    public μ_0(class_2338 class_23382, class_2680 class_26802, class_3726 class_37262, class_265 object) {
        μ_0 μ_02 = μ_03;
        μ_0 μ_03 = object;
        object = μ_02;
        Setting[] settingArray = ì.j();
        Object object2 = object;
        Object object3 = object;
        object3.ʦ = class_23382;
        object3.ʡ = class_26802;
        object2.ϖ = class_37262;
        μ_0 μ_04 = μ_03;
        ((μ_0)object2).Ņ = μ_04;
        Setting[] settingArray2 = settingArray;
    }

    public class_2680 ϗ() {
        return this.ʡ;
    }

    public void à(class_265 object) {
        μ_0 μ_02 = μ_03;
        μ_0 μ_03 = object;
        object = μ_02;
        μ_0 μ_04 = μ_03;
        ((μ_0)object).Ņ = μ_04;
    }

    public class_265 ы() {
        return this.Ņ;
    }
}

