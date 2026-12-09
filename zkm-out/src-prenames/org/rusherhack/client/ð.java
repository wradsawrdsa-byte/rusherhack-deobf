package org.rusherhack.client;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.core.logging.ILog;

public final class ð implements ILog {
   private AtomicBoolean Ł;
   private final List<Runnable> ѭ = new CopyOnWriteArrayList<>();

   @Override
   public void error(String var1) {
      int[] var4 = ț.ȉ();
      String var12 = var1;
      ð var13 = this;
      if (var4 != null) {
         if (ϓ.ƹ != null) {
            Š();
            ϓ.ǝ();
            Color var10004 = Color.RED;
            int var9 = Color.getRGB();
            RichTextView.add((String)var10004, var9);
            return;
         }

         String var11 = var12;
         ð var10 = var13;
         List.add(() -> var10.lambda$error$2(var11));
      }
   }

   public ð() {
      AtomicBoolean var7 = new AtomicBoolean();
      this.Ł = var7;
   }

   private void Š() {
      label30: {
         int[] var3 = ț.ȉ();
         AtomicBoolean var10001 = List.isEmpty();
         if (var3 != null) {
            if (var10001 != false) {
               return;
            }

            var10001 = this.Ł;
            if (var3 == null) {
               break label30;
            }

            AtomicBoolean.get();
         }

         if (var10001 != false) {
            return;
         }

         int var10005 = 4 ^ 5;
         AtomicBoolean.set(true ^ true);
         List.forEach(Runnable::run);
         List.clear();
      }

      int var4 = 3 >> 2;
      boolean var10007 = true;
      AtomicBoolean.set((var4 != 0));
   }

   @Override
   public void warn(String var1) {
      int[] var4 = ț.ȉ();
      String var12 = var1;
      ð var13 = this;
      if (var4 != null) {
         if (ϓ.ƹ != null) {
            Š();
            ϓ.ǝ();
            Color var10004 = Color.ORANGE;
            int var9 = Color.getRGB();
            RichTextView.add((String)var10004, var9);
            return;
         }

         String var11 = var12;
         ð var10 = var13;
         List.add(() -> var10.lambda$warn$1(var11));
      }
   }

   @Override
   public void debug(String var1) {
      int[] var4 = ț.ȉ();
      String var12 = var1;
      ð var13 = this;
      if (var4 != null) {
         if (ϓ.ƹ != null) {
            Š();
            ϓ.ǝ();
            Color var10004 = Color.BLUE;
            int var9 = Color.getRGB();
            RichTextView.add((String)var10004, var9);
            return;
         }

         String var11 = var12;
         ð var10 = var13;
         List.add(() -> var10.lambda$debug$3(var11));
      }
   }

   @Override
   public void info(String var1) {
      int[] var4 = ț.ȉ();
      String var12 = var1;
      ð var13 = this;
      if (var4 != null) {
         if (ϓ.ƹ != null) {
            Š();
            ϓ.ǝ();
            Color var10004 = Color.LIGHT_GRAY;
            int var9 = Color.getRGB();
            RichTextView.add((String)var10004, var9);
            return;
         }

         String var11 = var12;
         ð var10 = var13;
         List.add(() -> var10.lambda$info$0(var11));
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
