/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class StringCapturerArg
implements IArg<StringCapture> {
    private static int ը;

    @Override
    public StringCapture parse(CommandProcessingSink commandProcessingSink, String object) {
        StringCapture stringCapture;
        StringCapturerArg stringCapturerArg = object2;
        Object object2 = object;
        object = stringCapturerArg;
        StringCapture stringCapture2 = stringCapture;
        ((StringCapture)object2)(String.trim());
        return stringCapture;
    }

    @Override
    public boolean captureRemaining() {
        return (3 & 5) != 0;
    }

    public static void Ո(int n) {
        ը = n;
    }

    public static int Ռ() {
        return ը;
    }

    public static int ȷ() {
        int n = StringCapturerArg.Ռ();
        if (n == 0) {
            return 18;
        }
        return 0;
    }

    static {
        if (StringCapturerArg.Ռ() == 0) {
            StringCapturerArg.Ո(120);
        }
    }
}

