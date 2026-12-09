package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class C_04A0 implements IThemeManager {
   private RusherhackImpl3 j;
   private ITheme ArgImpl;
   private ITheme Rusherhack;
   private member_0468 RusherhackImpl11;
   private final member_0544 C_0247;
   private RusherhackImpl54 field_04AA;
   private ITheme Rusherhack$119;
   private final HashMap<ITheme, JsonConfiguration> Rusherhack$17;
   private final List<GlobalsImpl8> C_00CC;
   private RusherhackImpl39 member_01E4;
   private static int[] member_018F;

   public void RusherhackImpl10(ITheme var1) {
      ITheme var9 = var1;
      C_04A0 var10 = this;
      ITheme var8 = var9;
      var10.ArgImpl = var8;
   }

   public Set<ITheme> gatherChunkSourceStats() {
      return HashMap.keySet();
   }

   @Subscribe(priority = 10)
   private void member_049E(EventRusherHack$PostInit var1) {
      int[] var4 = Module_271E7A();
      C_04A0 var5 = this;
      HashMap.entrySet();
      Iterator var13 = Set.iterator();

      do {
         if (!Iterator.hasNext()) {
            List var10011 = var5.C_00CC;
            List.clear();
            ItemListSetting$4(Rusherhack$106());
            ItemListSetting$4(ListHudElement$ListItem$3());
            ItemListSetting$4(Module_CC6D98());
            boolean var10016 = true;
            member_0468 var11 = new member_0468(3);
            ((C_04A0)var10011).RusherhackImpl11 = var11;
            ScaledElementBaseImpl.member_03DB(C_0221.RIGHT);
            break;
         }

         Entry var12 = (Entry)Iterator.next();
         org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
         Configuration var10007 = (Configuration)Entry.getValue();
         ISerializable var10 = (ISerializable)Entry.getKey();
         ConfigManagerImpl.registerConfig((Configuration)var12, var10);
      } while (var4 != null);
   }

   @Override
   public ITheme getWindowsTheme() {
      return this.Rusherhack$119;
   }

   public void C_0121(ITheme var1) {
      ITheme var9 = var1;
      C_04A0 var10 = this;
      ITheme var8 = var9;
      var10.Rusherhack$119 = var8;
   }

   @Override
   public HudHandlerBase getHudHandler() {
      return ITheme.getHudHandler();
   }

   public C_04A0() {
      Module_271E7A();
      super();
      this.C_0247 = new member_0544();
      this.Rusherhack$17 = new HashMap<>();
      member_0544 var8 = this.C_0247;
      this.Rusherhack = var8;
      member_0544 var9 = this.C_0247;
      this.ArgImpl = var9;
      member_0544 var10 = this.C_0247;
      this.Rusherhack$119 = var10;
      this.C_00CC = new ArrayList<>();
      Object var11 = null;
      this.member_01E4 = (RusherhackImpl39)var11;
      Object var12 = null;
      this.field_04AA = (RusherhackImpl54)var12;
      Object var13 = null;
      this.j = (RusherhackImpl3)var13;
      Object var14 = null;
      this.RusherhackImpl11 = (member_0468)var14;
      registerTheme(this.C_0247);
      C_04A0 var3 = this;
      EventBus.subscribe(this);
      if (var3 == null) {
         Setting.member_01EC(false);
      }
   }

   @Override
   public Screen getClickGuiScreen() {
      return Rusherhack$106();
   }

   public RusherhackImpl39 Rusherhack$106() {
      int[] var3 = Module_271E7A();
      if (this.member_01E4 == null) {
         RusherhackImpl39 var8 = new RusherhackImpl39();
         this.member_01E4 = var8;
      }

      return this.member_01E4;
   }

   public List<GlobalsImpl8> member_0166() {
      return this.C_00CC;
   }

   @Override
   public PanelHandlerBase<?> getClickGuiHandler() {
      return ITheme.getClickGuiHandler();
   }

   public Configuration member_0568(ITheme var1) {
      ITheme var2 = var1;
      return (Configuration)HashMap.get(var2);
   }

   public void CommandImpl18(ITheme var1) {
      ITheme var9 = var1;
      C_04A0 var10 = this;
      ITheme var8 = var9;
      var10.Rusherhack = var8;
   }

   @Override
   public ITheme getHudTheme() {
      return this.ArgImpl;
   }

   @Override
   public WindowHandlerBase getWindowHandler() {
      return ITheme.getWindowHandler();
   }

   @Override
   public Screen getHudEditorScreen() {
      return ListHudElement$ListItem$3();
   }

   public void ItemListSetting$4(GlobalsImpl8 var1) {
      GlobalsImpl8 var2 = var1;
      List.add(var2);
      RusherHackAPI.getRegistry();
      IRusherHackRegistry.register(var2);
   }

   public RusherhackImpl3 Module_CC6D98() {
      int[] var3 = Module_271E7A();
      if (this.j == null) {
         RusherhackImpl3 var8 = new RusherhackImpl3();
         this.j = var8;
      }

      return this.j;
   }

   public RusherhackImpl54 ListHudElement$ListItem$3() {
      int[] var3 = Module_271E7A();
      if (this.field_04AA == null) {
         RusherhackImpl54 var8 = new RusherhackImpl54();
         this.field_04AA = var8;
      }

      return this.field_04AA;
   }

   @Override
   public ITheme getDefaultTheme() {
      return this.C_0247;
   }

   @Override
   public ITheme getClickGuiTheme() {
      return this.Rusherhack;
   }

   @Override
   public Screen getWindowsScreen() {
      return Module_CC6D98();
   }

   @Override
   public void registerTheme(ITheme var1) {
      Module_271E7A();
      Pair.$("<A-D-Z");
      String var10 = INamed.getName();
      JsonConfiguration var11 = JsonConfiguration.createConfiguration((String)var1, var10);
      HashMap.put(var1, var11);
   }

   public member_0468 elementCodec() {
      return this.RusherhackImpl11;
   }

   public static void RusherhackImpl19(int[] var0) {
      member_018F = var0;
   }

   public static int[] Module_271E7A() {
      return member_018F;
   }

   static {
      if (Module_271E7A() == null) {
         RusherhackImpl19(new int[4]);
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
