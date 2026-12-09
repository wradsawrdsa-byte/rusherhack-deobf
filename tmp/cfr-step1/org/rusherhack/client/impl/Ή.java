/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import org.rusherhack.client.impl.Ξ;

public final class Ή
extends URLConnection {
    public final /* synthetic */ Ξ Ɲ;

    public Ή(Ξ ξ, URL object) {
        Ή ή = object2;
        Object object2 = object;
        object = ή;
        ((Ή)object).Ɲ = ξ;
        ((URLConnection)object)((URL)object2);
    }

    @Override
    public InputStream getInputStream() {
        ByteArrayInputStream byteArrayInputStream;
        Ή ή = string;
        URL uRL = ή.url;
        String string = URL.getFile();
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        ((ByteArrayInputStream)((Object)ή.Ɲ.Ÿ.Z))((byte[])HashMap.get(string));
        return byteArrayInputStream;
    }

    @Override
    public void connect() {
    }

    @Override
    public long getContentLengthLong() {
        Ή ή;
        Ή ή2 = ή = string;
        Ή ή3 = ή2;
        String string = URL.getFile();
        HashMap<String, byte[]> hashMap = ((Ή)((Object)ή2.url)).Ɲ.Ÿ.Z;
        return ((byte[])HashMap.get(string)).length;
    }
}

