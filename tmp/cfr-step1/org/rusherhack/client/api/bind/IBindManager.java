/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 */
package org.rusherhack.client.api.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;

public interface IBindManager {
    public void register(IBindable var1, IKey var2);

    default public void register(IBindable object) {
        IBindManager iBindManager = object2;
        Object object2 = object;
        Object object3 = object = iBindManager;
        NullKey nullKey = NullKey.INSTANCE;
        IBindManager.register((IBindable)object2, nullKey);
    }

    public void setBind(String var1, IKey var2);

    public Object2ObjectMap<IBindable, IKey> getBindRegistry();

    public IKey createMouseKey(int var1);

    public IKey getBind(IBindable var1);

    public IKey createKeyboardKey(int var1);

    public IKey parseKey(String var1);

    public void setBind(IBindable var1, IKey var2);

    public void unregister(IBindable var1);
}

