package org.rusherhack.client.impl;

import java.text.SimpleDateFormat;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class RichTextView$2 extends RichTextView {
   private static final SimpleDateFormat M = new SimpleDateFormat(MathUtils.$("Tn&Kq\u001coU2uOu"));

   @Override
   public void add(String var1, int var2) {
      int var10 = var2;
      class_5250 var10001 = class_2561.method_43470(var1);
      int var9 = var10;
      add(var10001, var9);
   }

   public RichTextView$2(ResizeableWindowImpl3 var1, String var2, Window var3) {
      Window var4 = var3;
      RichTextView$2 var5 = this;
      var5.Module_2F0796 = var1;
      this(var2, var4);
   }

   public RichTextView$2(ResizeableWindowImpl3 var1, Window var2) {
      Window var3 = var2;
      RichTextView$2 var4 = this;
      var4.Module_2F0796 = var1;
      this(var3);
   }

   @Override
   public void add(class_2561 var1, int var2) {
      boolean var5 = ResizeableWindowImpl3.Σ();
      class_2561 var6 = var1;
      RichTextView$2 var7 = this;
      RichTextView$2 var8 = var7.Module_2F0796.Module_C1821F;
      if (var5) {
         if (var7.Module_2F0796.Module_C1821F) {
            return;
         }

         var8 = var6;
         class_2561.getString();
         String.contains(MathUtils.$("@S,\u0016,\u0016"));
      }

      label37: {
         if (var5) {
            if (var8 != 0) {
               var6 = class_2561.method_43470(DrawMode.$("8rjffka'ph$uai`bv'pomt$tpumic9"));
            }

            var8 = var7;
            if (!var5) {
               break label37;
            }

            var8 = var7.Module_2F0796.EventCancellableImpl14;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var8 != 0) {
            Module_BA5656.Rusherhack$2();
            var6 = class_5250.method_10852(var6);
         }

         var8 = var7;
      }

      var8.add(var6, var2);
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
