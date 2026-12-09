/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import org.rusherhack.client.impl.URLConnection;
import org.rusherhack.client.impl.URLClassLoaderImpl;

public final class URLStreamHandler
extends URLStreamHandler {
    public final /* synthetic */ URLClassLoaderImpl field140;

    public URLStreamHandler(URLClassLoaderImpl object) {
        URLStreamHandler c_244795 = object2;
        Object object2 = object;
        object = c_244795;
        ((URLStreamHandler)object).field140 = object2;
    }

    @Override
    public URLConnection openConnection(URL object) {
        URLStreamHandler c_244795 = object2;
        Object object2 = object;
        object = c_244795;
        return new URLConnection((URLStreamHandler)object, (URL)object2);
    }
}

