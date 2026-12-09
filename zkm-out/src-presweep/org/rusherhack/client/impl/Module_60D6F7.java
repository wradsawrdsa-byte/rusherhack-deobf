package org.rusherhack.client.impl;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_745;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_60D6F7 extends ToggleableModule {
   public static Module_60D6F7 Ҵ;
   private final Timer EventCancellableImpl19;
   private final Queue<class_2596<?>> C_01DC;
   public class_745 Rusherhack$43;
   private final NumberSetting<Float> Module_53B461;
   private static final long a = 138432158326030L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Override
   public void onDisable() {
   }

   @Subscribe
   private void EventCancellableImpl18(org.rusherhack.client.impl.events.game.C_0448 var1) {
      ToggleableModule.toggle();
   }

   @Subscribe
   private void CommandImpl9(EventQuit var1) {
      ToggleableModule.toggle();
   }

   @Subscribe
   private void ArgImpl2(EventUpdate var1) {
      label29: {
         int var4 = AutoEat.Rusherhack$107();
         Module_60D6F7 var5 = this;
         Float var10001 = (Float)Setting.getValue();
         float var6;
         Timer var10002 = (var6 = Float.floatValue() - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (var4 != 0) {
            if (var10002 == 0) {
               return;
            }

            if (var4 == 0) {
               break label29;
            }

            var10002 = var5.EventCancellableImpl19;
            Float var10004 = (Float)Setting.getValue();
            Timer.passed(Float.floatValue() * 1000.0F);
         }

         if (var10002 == 0) {
            return;
         }
      }

      ToggleableModule.toggle();
   }

   @Override
   public void onEnable() {
      int var3 = AutoEat.Rusherhack$107();
      if (var3 != 0) {
         if (Globals.mc.field_1687 != null && !class_310.method_1542()) {
            org.rusherhack.client.GlobalsImpl4 var8 = new org.rusherhack.client.GlobalsImpl4(Globals.mc.field_1724);
            this.Rusherhack$43 = var8;
            int var10003 = (int)f;
            boolean var10005 = true;
            class_745.method_5838(var10003);
            class_638.method_53875(this.Rusherhack$43);
            Timer.reset();
            return;
         }

         ToggleableModule.toggle();
      }
   }

   public Module_60D6F7() {
      int var10001 = 3 & 5;
      super(StringUtils.$("\u0013\b8\n:"), CommandUtils.$("i\"M)RmX\"T?\u0001=@.J(U>\u00018O9H!\u00014N8\u0001)H>@/M(\u0001$U"), ModuleCategory.PLAYER);
      this.Module_53B461 = new NumberSetting<>(
         StringUtils.$("\u0005\r<\u0001\u001d\r<\r%"),
         CommandUtils.$("\u001eD.N#E>\u0001,G9D?\u0001(O,C!H#FmH#\u0001:I$B%\u0001/M$O&\u0001:H!MmC(\u0001)H>@/M(E"),
         0.0F,
         0.0F,
         15.0F
      );
      this.C_01DC = new ArrayDeque<>();
      this.EventCancellableImpl19 = new Timer();
      Ҵ = this;
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 2 & 5;
      boolean var10005 = true;
      var1[var10003] = this.Module_53B461;
      Module.registerSettings(var1);
   }

   @Override
   public String getMetadata() {
      int var3 = AutoEat.Ō();
      if (var3 == 0) {
         Float var10001 = (Float)Setting.getValue();
         if (Float.floatValue() != 0.0F) {
            Float var10003 = (Float)Setting.getValue();
            float var10004 = Float.floatValue() * 1000.0F;
            return (long)(this.EventCancellableImpl19 - (float)Timer.getTime()) + "ms";
         }
      }

      return Timer.getTime() + "ms";
   }

   @Subscribe(priority = -1002, ignoreCancelled = true)
   private void Rusherhack$52(EventPacket$Send var1) {
      int var4 = AutoEat.Rusherhack$107();
      List var10001 = class_746.method_5805();
      if (var4 != 0) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_425F2B.ShortListHudElementImpl2.C_0401;
         EventPacket.getPacket();
         List.contains(class_2596.method_65080());
      }

      if (var4 != 0 && var10001 != false) {
         Queue.add(EventPacket.getPacket());
         int var10007 = 3 & 5;
         EventCancellable.setCancelled(true & true);
      }
   }

   @Override
   public void setToggled(boolean var1) {
      Object var12;
      label65: {
         label64: {
            label63: {
               int var4 = AutoEat.Rusherhack$107();
               var10 = var1;
               var11 = this;
               boolean var10001 = ToggleableModule.isToggled();
               if (var4 != 0) {
                  if (!var10001) {
                     break label63;
                  }

                  var10001 = var10;
               }

               label58:
               if (!var10001) {
                  var12 = Globals.mc;
                  if (var4 != 0) {
                     var12 = Globals.mc.field_1687;
                     if (Globals.mc.field_1687 == null) {
                        break label64;
                     }

                     var12 = Globals.mc;
                  }

                  if (class_310.method_1542()) {
                     break label64;
                  }

                  Object var10002 = var11;

                  Object var10004;
                  do {
                     var10002 = ((Module_60D6F7)var10002).C_01DC;
                     if (Queue.isEmpty()) {
                        break;
                     }

                     Module_425F2B.ScaledElementBaseImpl((class_2596<?> & class_2596)Queue.poll());
                     var10004 = var11;
                  } while (var4 != 0);

                  if (var4 != 0) {
                     if (((Module_60D6F7)var10004).Rusherhack$43 == null) {
                        break label58;
                     }

                     var10004 = Globals.mc.field_1687;
                     class_638.method_2945(class_745.method_5628(), class_5529.field_26999);
                  }

                  Object var9 = null;
                  ((Module_60D6F7)var10004).Rusherhack$43 = (class_745)var9;
               }
            }

            var12 = var11;
            break label65;
         }

         Queue.clear();
      }

      ((ToggleableModule)var12).setToggled(var10);
   }

   static {
      long var5 = a ^ 136939127792046L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5815731912167534587L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
