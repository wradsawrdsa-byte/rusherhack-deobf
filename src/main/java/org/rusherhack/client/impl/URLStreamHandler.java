/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.net.URL;
import org.rusherhack.client.impl.URLConnection;
import org.rusherhack.client.impl.URLClassLoaderImpl;

public final class URLStreamHandler
extends java.net.URLStreamHandler {
    public final /* synthetic */ URLClassLoaderImpl field140;

    public URLStreamHandler(URLClassLoaderImpl loader) {
        this.field140 = loader;
    }

    @Override
    public URLConnection openConnection(URL url) {
        return new URLConnection(this, url);
    }
}

