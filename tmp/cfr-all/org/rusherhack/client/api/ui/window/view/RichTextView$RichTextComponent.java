/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_309
 *  net.minecraft.class_5348
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_309;
import net.minecraft.class_5348;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;

public final class RichTextView$RichTextComponent
extends ParagraphComponent {
    private final class_2561 ә;

    public RichTextView$RichTextComponent(Window window, class_2561 object) {
        RichTextView$RichTextComponent richTextView$RichTextComponent = richTextView$RichTextComponent2;
        RichTextView$RichTextComponent richTextView$RichTextComponent2 = object;
        object = richTextView$RichTextComponent;
        super(window, ChatUtils.stripFormatting(richTextView$RichTextComponent2.getString()));
        object.ә = richTextView$RichTextComponent2;
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        RichTextView$RichTextComponent richTextView$RichTextComponent = this;
        Object object = this = new ArrayList();
        List.add(new ContextAction(ItemUtils.$("uF"), () -> {
            class_309 class_3092 = Globals.mc.field_1774;
            RichTextView$RichTextComponent richTextView$RichTextComponent = this;
            class_309.method_1455((String)TextComponent.getText());
        }));
        return this;
    }

    public RichTextView$RichTextComponent(Window window, String object) {
        RichTextView$RichTextComponent richTextView$RichTextComponent = object2;
        Object object2 = object;
        object = richTextView$RichTextComponent;
        ((ParagraphComponent)object)(window, (String)object2);
        ((RichTextView$RichTextComponent)object).ә = null;
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        boolean bl = WindowView.Ť();
        RichTextView$RichTextComponent richTextView$RichTextComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = richTextView$RichTextComponent;
        if (((RichTextView$RichTextComponent)windowContent).ә != null) {
            double d4;
            WindowContent windowContent3 = windowContent;
            WindowContent windowContent4 = windowContent2;
            ((ParagraphComponent)windowContent).parent = windowContent4;
            WindowContent windowContent5 = windowContent;
            IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
            WindowContent windowContent6 = windowContent5;
            WindowContent windowContent7 = windowContent;
            double d5 = ((ParagraphComponent)windowContent).lineSpacing;
            double d6 = WindowView.getViewWidth();
            WindowView windowView = ((ParagraphComponent)windowContent7).parent;
            int n = ((ParagraphComponent)windowContent7).color;
            double d7 = windowContent.y;
            ((ParagraphComponent)((RichTextView$RichTextComponent)windowContent).ә).heightCache = d4 = IFontRenderer.drawWrappedText((class_5348)windowContent5.x, d7, (double)n, (int)windowView, d6, d5);
            return;
        }
        super.renderContent(d2, d3, (WindowView)windowContent2);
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

