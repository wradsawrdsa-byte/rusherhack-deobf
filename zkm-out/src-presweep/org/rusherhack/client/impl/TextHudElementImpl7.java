package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class TextHudElementImpl7 extends TextHudElement {
   private final BooleanSetting ArgImpl;
   private int AutoEat;
   private int RusherhackImpl44;
   private final BooleanSetting Module_0CA42A;
   private static final long Ĭ;
   private final LinkedList<Long> Ȑ;
   private final IntList Ȩ;
   private int ņ;
   private int RusherhackImpl36;
   private static final long e = 17556706315585L;
   private static final long q;

   @Override
   public String getText() {
      boolean var3 = ListHudElementImpl4.AutoEat();
      TextHudElementImpl7 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      class_310 var10002 = Boolean.booleanValue();
      if (!var3) {
         if (var10002 != 0) {
            var10002 = var5.RusherhackImpl44;
         } else {
            var10002 = Globals.mc;
            class_310.method_47599();
         }
      }

      String var4 = String.valueOf((int)var10002);
      String var11 = "";
      Boolean var10003 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         String var10004 = Pair.$("hr\t_/\u0013h\f;\u0005hd!Gr\tmZd\t\u0005H0\u0013h\f;t");
         int var10007 = 1;
         Object[] var10005 = new Object[3];
         var10007 = true;
         var10007 = 3 & 4;
         int var10009 = 1;
         var10005[var10007] = var5.ņ;
         var10009 = 2 ^ 3;
         var10005[2 ^ 3] = var5.AutoEat;
         boolean var15 = true;
         var10005[2] = var5.RusherhackImpl36;
         Object[] var10 = var10005;
         var11 = String.format(var10004, var10);
      }

      return var4 + var11;
   }

   @Subscribe
   private void Ȃ(EventUpdate var1) {
      TextHudElementImpl7 var17 = this;
      ListHudElementImpl4.Module_46A647();
      class_310 var10001 = Globals.mc;
      this = class_310.method_47599();
      class_310 var4 = var10001;
      IntList.add((int)this);
      if (var4 != false) {
         int var10003 = IntList.size();
         int var10004 = (int)q;
         boolean var10006 = true;
         if (var10003 > var10004) {
            var10004 = 3 >> 2;
            var10006 = true;
            IntList.removeInt(var10004);
         }

         var10004 = 3 ^ 3;
         Object var11 = this;
         var17.AutoEat = (int)var11;
         Object var12 = this;
         var17.RusherhackImpl36 = (int)var12;
         var10006 = true;
         this = var10004;
      }

      IntListIterator var5 = IntList.iterator();

      label51:
      while (true) {
         IntListIterator var20 = Iterator.hasNext();

         while (var20 != false) {
            var20 = var5;
            Integer var10005 = (Integer)Iterator.next();
            Object var6 = Integer.intValue();
            this += var6;
            if (var4 == false) {
               return;
            }

            Object var23 = var6;
            int var10007 = var17.RusherhackImpl36;
            if (var4 != false) {
               if (var6 > var17.RusherhackImpl36) {
                  Object var13 = var6;
                  var17.RusherhackImpl36 = (int)var13;
               }

               var23 = var6;
               if (var4 == false) {
                  continue;
               }

               var10007 = var17.AutoEat;
            }

            if (var23 >= var10007) {
               continue label51;
            }

            Object var14 = var6;
            var17.AutoEat = (int)var14;
            if (var4 != false) {
               continue label51;
            }
            break;
         }

         int var15 = var17.Ȩ / IntList.size();
         this.ņ = var15;
         return;
      }
   }

   static {
      long var14 = e ^ 19293138029545L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4162484040183077349L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      q = var16;
      Ĭ = TimeUnit.toNanos(1L);
   }

   @Subscribe
   private void ϭ(EventRender3D var1) {
      boolean var4 = ListHudElementImpl4.AutoEat();
      if (!var4) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      RusherhackImpl8();
   }

   private void RusherhackImpl8() {
      boolean var10000 = ListHudElementImpl4.AutoEat();
      long var4 = System.nanoTime();
      boolean var3 = var10000;
      LinkedList var10001 = this.Ȑ;
      LinkedList.add(var4);

      TextHudElementImpl7 var10003;
      while (true) {
         var10001 = ((TextHudElementImpl7)var10001).Ȑ;
         Long var10002 = (Long)LinkedList.getFirst();
         long var6 = Long.longValue();
         if (var4 - var6 > Ĭ) {
            var10003 = this;
            LinkedList.remove();
            if (!var3) {
               continue;
            }
            break;
         }

         var10003 = this;
         break;
      }

      LinkedList var10004 = var10003.Ȑ;
      int var12 = LinkedList.size();
      ((TextHudElementImpl7)var10004).RusherhackImpl44 = var12;
   }

   public TextHudElementImpl7() {
      int var10001 = 2;
      int var10004 = 3 & 5;
      int var10008 = 2 & 5;
      super(Pair.$("o\u0018z"));
      String var10015 = WindowViewHandlerBase.$("8l\u0000z\u0002L\u0019}\bm\f");
      String var10016 = Pair.$("\u001dY,H<L;\t<A-\t.Y;\t+F=G<L:\t)]hHhO)Z<L:\t:H<L");
      int var10019 = 3 >> 1;
      this.ArgImpl = new BooleanSetting(var10015, var10016, Boolean.valueOf((3 >> 1 != 0)));
      String var10014 = WindowViewHandlerBase.$("J\u001dx\u001dp\u001am\u0000z\u001a");
      var10015 = Pair.$("z F?ZhD!G!D=Dd\t%H0@%\\%\u0005hH&MhH>L:H/L");
      int var14 = 3 >> 2;
      boolean var10018 = true;
      this.Module_0CA42A = new BooleanSetting(var10014, var10015, Boolean.valueOf((var14 != 0)));
      this.Ȑ = new LinkedList<>();
      this.Ȩ = new IntArrayList();
      boolean var10010 = true;
      int var7 = var10008;
      this.RusherhackImpl44 = var7;
      HudElement.setDescription(WindowViewHandlerBase.$("/k\bt\fjIi\fkIj\fz\u0006w\r"));
      boolean var10007 = true;
      HudElement.setToggled((boolean)this);
      HudElement.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
      int var10006 = 1;
      Setting[] var8 = new Setting[var10004];
      var10006 = true;
      var10006 = 3 >> 2;
      int var11 = 1;
      var8[var10006] = this.ArgImpl;
      var11 = 3 >> 1;
      var8[3 >> 1] = this.Module_0CA42A;
      IFeatureConfigurable.registerSettings(var8);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
