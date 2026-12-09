/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import org.rusherhack.client.impl.ÿ_0;
import org.rusherhack.client.impl.Ή;

public final class Ξ
extends URLStreamHandler {
    public final /* synthetic */ ÿ_0 Ÿ;

    public Ξ(ÿ_0 object) {
        Ξ ξ = object2;
        Object object2 = object;
        object = ξ;
        ((Ξ)object).Ÿ = object2;
        ((URLStreamHandler)object)();
    }

    @Override
    public URLConnection openConnection(URL object) {
        Ξ ξ = object2;
        Object object2 = object;
        object = ξ;
        return new Ή((Ξ)object, (URL)object2);
    }
}

