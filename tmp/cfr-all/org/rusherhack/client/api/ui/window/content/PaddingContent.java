/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IScrollable;

public final class PaddingContent
extends WindowContent {
    private final double α;
    private final double ҷ;

    @Override
    public double getWidth() {
        return this.α;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return 5 >> 3;
    }

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        PaddingContent paddingContent = this;
        return (2 & 5) != 0;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        PaddingContent paddingContent = this;
        return 5 >> 3;
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        PaddingContent paddingContent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = paddingContent;
    }

    @Override
    public double getHeight() {
        return this.ҷ;
    }

    public PaddingContent(Window iScrollable, double d2, double d3) {
        PaddingContent paddingContent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = paddingContent;
        super((Window)iScrollable2);
        ((PaddingContent)iScrollable3).α = d2;
        ((PaddingContent)iScrollable3).ҷ = d3;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        PaddingContent paddingContent = this;
        return (2 & 5) != 0;
    }
}

