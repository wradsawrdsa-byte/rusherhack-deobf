package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;

public class RichTextView extends ScrollableView {
   private final List<RichTextView$RichTextComponent> ɜ;
   private final Queue<RichTextView$RichTextComponent> ϳ;

   public RichTextView(String var1, Window var2) {
      Window var3 = var2;
      RichTextView var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3, null);
      var4.ɜ = new ArrayList<>();
      var4.ϳ = new ConcurrentLinkedQueue<>();
      WindowView.setContentList(var4.ɜ);
   }

   public void add(class_2561 var1, int var2) {
      class_2561 var10 = var1;
      RichTextView var12 = this;
      RichTextView$RichTextComponent var10001 = new RichTextView$RichTextComponent;
      var12./* $VF: Unable to resugar constructor */<init>(WindowContent.getWindow(), var10);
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
         var10000 = ((RichTextView)var10000).ϳ;
         if (Queue.isEmpty()) {
            return;
         }

         List.add((RichTextView$RichTextComponent)Queue.poll());
      }
   }

   public void add(String var1, int var2) {
      boolean var5 = WindowView.ɽ();
      String var12 = var1;
      RichTextView var14 = this;
      if (var5) {
         if (!String.contains("§")) {
            RichTextView$RichTextComponent var15 = new RichTextView$RichTextComponent;
            var14./* $VF: Unable to resugar constructor */<init>(WindowContent.getWindow(), var12);
            RichTextView$RichTextComponent var13 = var15;
            int var11 = var2;
            newComponent(var13, var11);
            return;
         }

         class_5250 var10002 = class_2561.method_43470(var12);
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
      var3./* $VF: Unable to resugar constructor */<init>(var2, null);
      var3.ɜ = new ArrayList<>();
      var3.ϳ = new ConcurrentLinkedQueue<>();
      WindowView.setContentList(var3.ɜ);
   }

   public void clear() {
      synchronized (WindowView.getContent()) {
         List.clear();
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
