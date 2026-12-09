package org.rusherhack.client.impl;

import com.google.common.collect.Streams;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.fog.FogRenderer.class_4596;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class elementCodec extends ToggleableModule {
   private final BlockListSetting Rusherhack$103;
   private final Timer C_03E7;
   public final EnumSetting<C_04EB> member_039E;
   public static elementCodec Rusherhack$26;
   private static final Map e = new HashMap(13);

   public elementCodec() {
      elementCodec var4 = this;
      this(SubscriberBase.$("\u00105)>"), ItemUtils.$("!S\u0017\u0016\u001dD\u0017ERB\u001aD\u001dC\u0015^RT\u001eY\u0011]\u0001"), ModuleCategory.RENDER);
      field_0370.member_0547();
      (new EnumSetting<C_04EB>(SubscriberBase.$("\u0005(,\""), org.rusherhack.client.impl.C_04EB.NORMAL)).member_039E = EnumSetting.onChange(var1 -> {
         String var4x = field_0370.member_0547();
         if (var4x == null || ToggleableModule.isToggled()) {
            Rusherhack$84();
         }
      });
      BlockListSetting var10003 = new BlockListSetting();
      String var10005 = ItemUtils.$("t\u001eY\u0011]\u0001");
      String var10006 = SubscriberBase.$("\u0005(,..>h3 \"h\u001f:&1g\n+'$#4");
      int var10009 = 1;
      Stream[] var10007 = new Stream[2];
      var10009 = true;
      var10009 = 5 >> 3;
      boolean var10011 = true;
      var10007[var10009] = Arrays.stream(BlockRegistry.getBlocks(ItemUtils.$("Y\u0000S\u0001")));
      boolean var10010 = true;
      var10009 = 2 ^ 3;
      Block[] var17 = new Block[5];
      int var10012 = 1;
      var10012 = 5 >> 3;
      int var10014 = 1;
      var17[var10012] = class_2246.ANCIENT_DEBRIS;
      var10014 = 5 >> 2;
      var17[5 >> 2] = class_2246.WATER;
      boolean var20 = true;
      var17[2] = class_2246.LAVA;
      var20 = true;
      var17[3] = class_2246.NETHER_PORTAL;
      var20 = true;
      var17[4] = class_2246.END_PORTAL;
      var10007[var10009] = Arrays.stream(var17);
      this(var10006, Streams.concat(var10007), Stream.toArray(var0 -> {
         Block[] var10000 = new Block[var0];
         boolean var10002 = true;
         return var10000;
      }));
      var10003.Rusherhack$103 = var10003;
      elementCodec var3 = var4;
      int var8 = 2 ^ 3;
      var4.C_03E7 = new Timer();
      Rusherhack$26 = var4;
      boolean var10 = true;
      Setting[] var9 = new Setting[var8];
      boolean var11 = true;
      int var12 = 3 & 4;
      boolean var13 = true;
      var9[var12] = var4.Rusherhack$103;
      Module.registerSettings(var9);
      ListSetting.onChange(var1 -> Rusherhack$84());
      field_0460 var6 = new field_0460(SubscriberBase.$("05)>"), ItemUtils.$("T\u001eY\u0011]\u0001"));
      if (var3 != null) {
         Configuration.getFile();
         if (!File.exists()) {
            return;
         }

         JsonConfiguration.read(var6);
      }

      JsonConfigurationImpl.member_0256();
      Iterator var7 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
            ConfigManagerImpl.member_0228();
            JsonConfigurationImpl2.C_0401(var4.Rusherhack$103);
            break;
         }

         Rusherhack$131 var5 = (Rusherhack$131)Iterator.next();
         if (var3 == null) {
            break;
         }

         ListSetting.add(Rusherhack$131.member_049E());
      }
   }

   @Subscribe
   private void C_00E5(EventRenderFog var1) {
      EventRenderFog var2 = var1;
      if (EventRenderFog.u() == class_4596.WORLD) {
         float var10002 = 1000000.0F;
         EventRenderFog.Module_5F6448(-1.0F);
         EventRenderFog.Rusherhack$152((float)var2);
      }
   }

   public boolean member_01E1(Block var1) {
      Block var2 = var1;
      return ListSetting.contains(var2);
   }

   @Override
   public void onDisable() {
      int var7 = 5 >> 2;
      Globals.mc.smartCull = (var7 != 0);
      Rusherhack$84();
   }

   private void Rusherhack$84() {
      String var3 = field_0370.member_0547();
      if (Globals.mc.level != null) {
         LevelRenderer.allChanged();
         Timer.reset();
      }
   }

   @Override
   public void onEnable() {
      String var3 = field_0370.member_0547();
      if (Globals.mc.level == null) {
         ToggleableModule.toggle();
      } else {
         int var10001 = 2 & 5;
         boolean var10003 = true;
         int var8 = var10001;
         Globals.mc.smartCull = (var8 != 0);
         Rusherhack$84();
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
