package org.rusherhack.client.api.ui.window.content;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.WindowView;

public abstract class ListItemContent extends WindowContent {
   public final ListView<?> listView;
   private long Е;
   private static final long a = 66046960697789L;
   private static final long g;

   public void onDoubleClick() {
   }

   public boolean isSelected() {
      if (ListView.getSelectedItem() == this) {
         int var1 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public double getWidth() {
      return WindowView.getWidth();
   }

   @Override
   public double getHeight() {
      WindowContent.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public ListView<?> getListView() {
      return this.listView;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = WindowContent.ǭ();
      Object var15 = var5;
      ListItemContent var16 = this;
      boolean var10001 = WindowContent.isHovered(var1, var3);
      if (var8 == null) {
         if (var10001) {
            var21 = (ListItemContent)var15;
            label50:
            if (var8 == null) {
               if (var15 == 0) {
                  var21 = var16;
                  int var10002 = isSelected();
                  if (var8 != null) {
                     break label50;
                  }

                  if (var10002) {
                     long var20;
                     var10002 = (var20 = System.currentTimeMillis() - var16.Е - g) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                     if (var8 != null) {
                        break label50;
                     }

                     if (var10002 < 0) {
                        onDoubleClick();
                     }
                  }
               }

               var21 = var16;
               ListView var18 = var16.listView;
               ListView.setSelectedItem(var16);
               long var13 = System.currentTimeMillis();
               ((ListItemContent)var18).Е = var13;
            }

            if (var8 != null) {
               return (boolean)var21;
            }

            if (var21 == false) {
               int var19 = 3 & 5;
               return true & true;
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public abstract String getAsString(ListView$Column var1);

   public ListItemContent(Window var1, ListView<?> var2) {
      ListView var11 = var2;
      ListItemContent var12 = this;
      this(var1);
      long var9 = 0L;
      var12.Е = var9;
      var12.listView = var11;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   static {
      long var0 = a ^ 107587460272628L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8986161116089182800L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      g = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
