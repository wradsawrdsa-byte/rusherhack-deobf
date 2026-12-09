/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class BadSyntaxException
extends CommandException {
    private static final Map e = new HashMap(13);

    public BadSyntaxException(String object) {
        BadSyntaxException badSyntaxException = object2;
        Object object2 = object;
        object = badSyntaxException;
        ((CommandException)object)("Syntax error: " + (String)object2);
    }

    @Override
    public boolean shouldPrintSyntax() {
        BadSyntaxException badSyntaxException = this;
        if (CommandException.getContext() != null) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public BadSyntaxException(String string, CommandProcessingSink object) {
        BadSyntaxException badSyntaxException = object2;
        Object object2 = object;
        object = badSyntaxException;
        ((CommandException)object)("Syntax error: " + string, (CommandProcessingSink)object2);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

