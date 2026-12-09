/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.parser;

import com.github.weisj.jsvg.rh.parser.impl.ListSplitter;
import com.github.weisj.jsvg.rh.parser.impl.SeparatorMode;
import org.jetbrains.annotations.NotNull;

public final class NumberListSplitter
implements ListSplitter {
    public static final NumberListSplitter INSTANCE = new NumberListSplitter();

    @Override
    public boolean splitOnWhitespace() {
        return true;
    }

    @Override
    public ListSplitter.SplitResult testChar(char c2, int subwordIndex, @NotNull String s2, int stringIndex) {
        int signIndex;
        ListSplitter.SplitResult result = SeparatorMode.COMMA_AND_WHITESPACE.testChar(c2, subwordIndex, s2, stringIndex);
        if (result.shouldSplit()) {
            return result;
        }
        if (subwordIndex > 0 && (signIndex = "+-".indexOf(c2)) != -1 && stringIndex > 0 && s2.charAt(stringIndex - 1) != 'e') {
            return ListSplitter.SplitResult.YES_INCLUDING_CHAR;
        }
        return ListSplitter.SplitResult.NO;
    }
}

