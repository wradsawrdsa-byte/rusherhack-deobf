package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;

public class RichTextView extends ScrollableView {
   private final List<RichTextView$RichTextComponent> JsonConfigurationImpl2;
   private final Queue<RichTextView$RichTextComponent> C_03F3;

   public RichTextView(String var1, Window var2) {
      Window var3 = var2;
      RichTextView var4 = this;
      this(var1, var3, null);
      var4.JsonConfigurationImpl2 = new ArrayList<>();
      var4.C_03F3 = new ConcurrentLinkedQueue<>();
      WindowView.setContentList(var4.JsonConfigurationImpl2);
   }

   public void add(Component var1, int var2) {
      Component var10 = var1;
      RichTextView var12 = this;
      RichTextView$RichTextComponent var10001 = new RichTextView$RichTextComponent();
      this(WindowContent.getWindow(), var10);
      RichTextView$RichTextComponent var11 = var10001;
      int var9 = var2;
      newComponent(var11, var9);
   }

   public void newComponent(RichTextView$RichTextComponent var1, int var2) {
      RichTextView$RichTextComponent var3 = var1;
      ParagraphComponent.setColor(var2);
      Queue.add(var3);
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      Object var10000 = this;
      super.renderViewContent(var1, var3);

      while (true) {
         var10000 = ((RichTextView)var10000).C_03F3;
         if (Queue.isEmpty()) {
            return;
         }

         List.add((RichTextView$RichTextComponent)Queue.poll());
      }
   }

   public void add(String var1, int var2) {
      boolean var5 = WindowView.Rusherhack$155();
      String var12 = var1;
      RichTextView var14 = this;
      if (var5) {
         if (!String.contains("§")) {
            RichTextView$RichTextComponent var15 = new RichTextView$RichTextComponent();
            this(WindowContent.getWindow(), var12);
            RichTextView$RichTextComponent var13 = var15;
            int var11 = var2;
            newComponent(var13, var11);
            return;
         }

         MutableComponent var10002 = Component.literal(var12);
         int var10 = var2;
         add(var10002, var10);
      }
   }

   @Override
   public boolean shouldAutoJumpToBottom() {
      int var10002 = 4 ^ 5;
      return true ^ true;
   }

   public RichTextView(Window var1) {
      Window var2 = var1;
      RichTextView var3 = this;
      this(var2, null);
      var3.JsonConfigurationImpl2 = new ArrayList<>();
      var3.C_03F3 = new ConcurrentLinkedQueue<>();
      WindowView.setContentList(var3.JsonConfigurationImpl2);
   }

   public void clear() {
      synchronized (WindowView.getContent()) {
         List.clear();
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
