/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import org.rusherhack.client.impl.Ŷ;
import org.rusherhack.core.logging.output.FileOutput;

/*
 * Renamed from org.rusherhack.client.impl.ę
 */
public final class ę_0
extends FileOutput {
    public ę_0(Ŷ ŷ, Path object) {
        ę_0 ę_02 = object2;
        Object object2 = object;
        object = ę_02;
        ((FileOutput)object)((Path)object2);
    }

    @Override
    public SimpleDateFormat getTimestampFormat() {
        return Ŷ.ӑ;
    }
}

