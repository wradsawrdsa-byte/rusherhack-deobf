package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class BindManagerBaseImpl extends BindManagerBase implements IBindManager {
   private final JsonConfiguration Rusherhack$12;
   private final Rusherhack$146 k;
   private final JsonConfiguration RusherhackImpl53;
   private final JsonConfiguration member_04CB;
   private final Rusherhack$43 member_0158;
   private final member_040B member_053A;
   private static Setting[] Rusherhack$24;
   private static final Map f = new HashMap(13);

   @Override
   public IKey createKeyboardKey(int var1) {
      int var2 = var1;
      return new KeyboardKey(var2);
   }

   @Subscribe
   private void member_0145(EventKeybindPress var1) {
      EventKeybindPress var2 = var1;
      BindManagerBase.getBindRegistry();
      Object2ObjectMap.object2ObjectEntrySet();
      ObjectSet.stream();
      Stream.filter(var1x -> lambda$onKeybindPress$0(var2, (Entry)var1x));
      Stream.forEach(var0 -> {
         IBindable var10001 = (IBindable)Entry.getKey();
         IBindable.onKeybindEvent();
      });
   }

   @Subscribe(stage = Stage.ALL)
   private void ShortListHudElementImpl6(EventKeyboard var1) {
      Setting[] var4 = member_0456();
      EventKeyboard var11 = var1;
      Object var10001 = EventKeyboard.getAction();
      if (var4 != null) {
         int var10002 = 3 >> 1;
         int var10004 = 3 >> 1;
         if (var10001 != var10002) {
            return;
         }

         var10001 = var11;
         EventKeyboard.getStage();
         Stage.equals(Stage.POST);
      }

      if (var4 != null) {
         if (var10001 != 0) {
            return;
         }

         var10001 = var11;
         EventKeyboard.getKey();
      }

      label30: {
         if (var4 != null) {
            boolean var13 = true;
            if (var10001 == 292) {
               break label30;
            }

            var10001 = Minecraft.getInstance();
            Window var12 = Minecraft.getWindow();
            boolean var10005 = true;
            int var9 = 292;
            InputConstants.isKeyDown(var12, var9);
         }

         if (var10001 != 0) {
            return;
         }
      }

      new EventKeybindPress(var11);
      Stage var10 = EventKeyboard.getStage();
      EventBus.post(var11, var10);
   }

   @Override
   public IKey parseKey(String var1) {
      String var2 = var1;
      return GLFWConstants.fromLabel(var2);
   }

   @Override
   public IKey createMouseKey(int var1) {
      int var2 = var1;
      return new MouseKey(var2);
   }

   public BindManagerBaseImpl() {
      member_0456();
      super();
      String var10008 = ItemUtils.$("\u0010_\u001cR\u0001");
      String var8 = WindowViewHandlerBase.$("\u0004v\rl\u0005|\u001a");
      this.member_04CB = JsonConfiguration.createConfiguration(var10008, var8);
      String var10006 = ItemUtils.$("\u0010_\u001cR\u0001");
      String var9 = WindowViewHandlerBase.$("t\bz\u001bv\u001a");
      this.RusherhackImpl53 = JsonConfiguration.createConfiguration(var10006, var9);
      String var10004 = ItemUtils.$("\u0010_\u001cR\u0001");
      String var10 = WindowViewHandlerBase.$("\u0006m\u0001|\u001b");
      this.Rusherhack$12 = JsonConfiguration.createConfiguration(var10004, var10);
      this.member_053A = new member_040B(this);
      this.member_0158 = new Rusherhack$43(this);
      this.k = new Rusherhack$146(this);
      EventBus var10001 = org.rusherhack.client.RusherhackImpl49.field_054E;
      EventBus.subscribe(this);
      EventBus var3 = var10001;
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      member_040B var11 = this.member_053A;
      ConfigManagerImpl.registerConfig(this.member_04CB, var11);
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      Rusherhack$43 var12 = this.member_0158;
      ConfigManagerImpl.registerConfig(this.RusherhackImpl53, var12);
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      Rusherhack$146 var13 = this.k;
      ConfigManagerImpl.registerConfig(this.Rusherhack$12, var13);
      if (var3 == null) {
         Setting.member_01EC(true);
      }
   }

   @Subscribe
   private void member_03AD(EventMouse$Key var1) {
      Setting[] var4 = member_0456();
      EventMouse$Key var10 = var1;
      EventMouse$Key var10001 = EventMouse$Key.getAction();
      if (var4 != null) {
         int var10002 = 3 & 5;
         int var10004 = 3 & 5;
         if (var10001 != var10002) {
            return;
         }

         var10001 = var10;
         EventMouse$Key.getStage();
         Stage.equals(Stage.POST);
      }

      if (var10001 == 0) {
         new EventKeybindPress(var10);
         Stage var9 = EventMouse$Key.getStage();
         EventBus.post(var10, var9);
      }
   }

   public static void Rusherhack$42(Setting[] var0) {
      Rusherhack$24 = var0;
   }

   public static Setting[] member_0456() {
      return Rusherhack$24;
   }

   static {
      Setting[] var10000 = new Setting[2];
      Rusherhack$42(var10000);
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
