package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl53 extends RusherhackImpl41<BindSetting> {
   private boolean C_00E5;
   private final Animation C_0122;
   private static final long j = 67210481939146L;
   private static final long m;

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      boolean var6 = ResizeableWindow$2.İ();
      int var12 = var1;
      RusherhackImpl53 var13 = this;
      if (!var13.C_00E5) {
         return var13.keyTyped(var12, var2, var3);
      }

      RusherhackImpl53 var10001 = switch (var12) {
         case 256, 259, 261 -> {
            while (false) {
            }

            Setting.setValue(NullKey.INSTANCE);
            yield var13;
         }
         default -> {
            Setting.setValue(new KeyboardKey(var12));
            yield var13;
         }
      };
      boolean var10004 = true;
      boolean var11 = false;
      var10001.C_00E5 = var11;
      int var10003 = 4 ^ 5;
      return true ^ true;
   }

   @Override
   public String Қ() {
      boolean var3 = ResizeableWindow$2.Д();
      RusherhackImpl53 var4 = this;
      if (var4.C_00E5) {
         double var5;
         String var12;
         if ((var5 = Animation.get()) < 0.25) {
            var12 = BindManagerBase.$("T");
         } else if (var5 < 0.5) {
            var12 = RusherhackImpl31.p("o");
         } else if (var5 < 0.75) {
            var12 = BindManagerBase.$("'");
         } else {
            var12 = RusherhackImpl31.p(">");
         }

         String var10001 = BindManagerBase.$("7+\b6\u001e,\u0012,\u001cb[g\b");
         int var10004 = 3 >> 1;
         Object[] var10002 = new Object[3 >> 1];
         int var13 = 1;
         var13 = 5 >> 3;
         boolean var10006 = true;
         var10002[var13] = var12;
         Object[] var11 = var10002;
         return String.format(var10001, var11);
      } else {
         return var4.Қ();
      }
   }

   @Subscribe
   private void Module_812EEF(EventMouse$Key var1) {
      label29: {
         boolean var4 = ResizeableWindow$2.İ();
         var10 = var1;
         var11 = this;
         int var10001 = EventMouse$Key.getAction();
         if (!var4) {
            int var10002 = 3 & 5;
            int var10004 = 3 & 5;
            if (var10001 != var10002) {
               return;
            }

            if (var4) {
               break label29;
            }

            var10001 = var11.C_00E5;
         }

         if (var10001 == 0) {
            return;
         }
      }

      MouseKey var10003 = new MouseKey();
      this(EventMouse$Key.getButton());
      Setting.setValue(var10003);
      int var10005 = 3 ^ 3;
      int var10007 = 3 & 5;
      int var9 = var10005;
      var11.C_00E5 = (var9 != 0);
      boolean var10006 = true;
      EventCancellable.setCancelled((var10007 != 0));
   }

   @Override
   public boolean BooleanSetting$2() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public String Ъ() {
      boolean var3 = ResizeableWindow$2.İ();
      return this.C_00E5 ? "" : BindSetting.getDisplayValue();
   }

   public RusherhackImpl53(PanelBase<?> var1, PanelItemBaseImpl var2, BindSetting var3) {
      BindSetting var11 = var3;
      RusherhackImpl53 var12 = this;
      int var10002 = 3 & 4;
      this(var1, var2, var11);
      int var10004 = 1;
      int var10 = var10002;
      var12.C_00E5 = (var10 != 0);
      new Animation(Easing.LINEAR, m);
      var10004 = 2 ^ 3;
      Animation.setLoop(true ^ true).C_0122 = Animation.play();
      EventBus.subscribe(var12);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8;
      int var10001;
      var8 = ResizeableWindow$2.Д();
      var15 = var5;
      var16 = this;
      var10001 = PanelItemBaseImpl.CommandImpl14(var1, var3);
      label47:
      if (var8) {
         if (var10001 != 0) {
            var10001 = var15;
            if (!var8) {
               break label47;
            }

            if (var15 == 0) {
               var10001 = var16.C_00E5;
               if (!var8) {
                  break label47;
               }

               if (!var16.C_00E5) {
                  int var13 = 4 ^ 5;
                  var16.C_00E5 = (var13 != 0);
                  return var16.mouseClicked(var1, var3, var15);
               }
            }
         }

         var10001 = var16.C_00E5;
      }

      if (!var8) {
         return (var10001 != 0);
      } else if (var10001 != 0) {
         BindSetting var18 = (BindSetting)var16.Module_653C6C;
         Setting.setValue(new MouseKey(var15));
         int var10003 = 3 >> 2;
         int var10005 = 3 >> 1;
         int var14 = var10003;
         var16.C_00E5 = (var14 != 0);
         boolean var10004 = true;
         return (boolean)var18;
      } else {
         return var16.mouseClicked(var1, var3, var15);
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RenderContext var6 = var1;
      PanelItemBase.getPanel();
      PanelBase.getRenderer();
      PanelBase var10004 = PanelItemBase.getPanel();
      PanelBase.getFontRenderer();
      var10004.render(var6, var2, var4);
   }

   static {
      long var5 = j ^ 71490296341265L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7369715333976588010L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      m = var7;
   }

   private static class_151 a(class_151 var0) {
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
