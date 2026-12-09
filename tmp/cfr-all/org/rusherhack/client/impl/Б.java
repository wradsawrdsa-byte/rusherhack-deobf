/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.impl.Ա;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Б
extends BindSetting {
    public final /* synthetic */ ToggleableModule ń;
    private static int Ĝ;

    public IKey Ͽ() {
        IBindManager iBindManager = RusherHackAPI.getBindManager();
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = IBindManager.getBindRegistry();
        return (IKey)Object2ObjectMap.get((Object)this.ń);
    }

    @Override
    public Object getValue() {
        Б б = this;
        return Б.Ͽ();
    }

    @Override
    public void setValue(Object object) {
        Б б = object2;
        Object object2 = object;
        Object object3 = object = б;
        Б.տ((IKey)object2);
    }

    public Б(Ա ա, String string, String string2, IKey iKey, ToggleableModule jsonSerializable) {
        Б б = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = б;
        ((Б)jsonSerializable).ń = jsonSerializable2;
        super(string, string2, iKey);
    }

    public void տ(IKey object) {
        Б б = object2;
        Object object2 = object;
        object = б;
        IBindManager iBindManager = RusherHackAPI.getBindManager();
        Object object3 = object2;
        IBindManager.setBind(((Б)object).ń, (IKey)object3);
        super.setValue(object2);
    }

    public static void Ɍ(int n) {
        Ĝ = n;
    }

    public static int Ȁ() {
        return Ĝ;
    }

    public static int ʲ() {
        int n = Б.Ȁ();
        if (n == 0) {
            return 109;
        }
        return 0;
    }

    static {
        if (Б.ʲ() != 0) {
            Б.Ɍ(126);
        }
    }
}

