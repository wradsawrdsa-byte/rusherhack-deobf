package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_151;
import net.minecraft.class_437;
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

public final class Ҡ implements IThemeManager {
   private ͺ j;
   private ITheme Π;
   private ITheme ϕ;
   private Ѩ ҿ;
   private final Մ ɇ;
   private ń Ҫ;
   private ITheme ԛ;
   private final HashMap<ITheme, JsonConfiguration> ҕ;
   private final List<ē> Ì;
   private Ⱦ Ǥ;
   private static int[] Ə;

   public void ǘ(ITheme var1) {
      ITheme var9 = var1;
      Ҡ var10 = this;
      ITheme var8 = var9;
      var10.Π = var8;
   }

   public Set<ITheme> P() {
      return HashMap.keySet();
   }

   @Subscribe(priority = 10)
   private void Ҟ(EventRusherHack$PostInit var1) {
      int[] var4 = ʟ();
      Ҡ var5 = this;
      HashMap.entrySet();
      Iterator var13 = Set.iterator();

      do {
         if (!Iterator.hasNext()) {
            List var10011 = var5.Ì;
            List.clear();
            ʧ(ċ());
            ʧ(Ƒ());
            ʧ(Ζ());
            boolean var10016 = true;
            Ѩ var11 = new Ѩ(3);
            ((Ҡ)var10011).ҿ = var11;
            Ӳ.ϛ(ȡ.RIGHT);
            break;
         }

         Entry var12 = (Entry)Iterator.next();
         org.rusherhack.client.џ.ʬ();
         Configuration var10007 = (Configuration)Entry.getValue();
         ISerializable var10 = (ISerializable)Entry.getKey();
         û.registerConfig((Configuration)var12, var10);
      } while (var4 != null);
   }

   @Override
   public ITheme getWindowsTheme() {
      return this.ԛ;
   }

   public void ġ(ITheme var1) {
      ITheme var9 = var1;
      Ҡ var10 = this;
      ITheme var8 = var9;
      var10.ԛ = var8;
   }

   @Override
   public HudHandlerBase getHudHandler() {
      return ITheme.getHudHandler();
   }

   public Ҡ() {
      ʟ();
      super();
      this.ɇ = new Մ();
      this.ҕ = new HashMap<>();
      Մ var8 = this.ɇ;
      this.ϕ = var8;
      Մ var9 = this.ɇ;
      this.Π = var9;
      Մ var10 = this.ɇ;
      this.ԛ = var10;
      this.Ì = new ArrayList<>();
      Object var11 = null;
      this.Ǥ = (Ⱦ)var11;
      Object var12 = null;
      this.Ҫ = (ń)var12;
      Object var13 = null;
      this.j = (ͺ)var13;
      Object var14 = null;
      this.ҿ = (Ѩ)var14;
      registerTheme(this.ɇ);
      Ҡ var3 = this;
      EventBus.subscribe(this);
      if (var3 == null) {
         Setting.Ǭ(false);
      }
   }

   @Override
   public class_437 getClickGuiScreen() {
      return ċ();
   }

   public Ⱦ ċ() {
      int[] var3 = ʟ();
      if (this.Ǥ == null) {
         Ⱦ var8 = new Ⱦ();
         this.Ǥ = var8;
      }

      return this.Ǥ;
   }

   public List<ē> Ŧ() {
      return this.Ì;
   }

   @Override
   public PanelHandlerBase<?> getClickGuiHandler() {
      return ITheme.getClickGuiHandler();
   }

   public Configuration ը(ITheme var1) {
      ITheme var2 = var1;
      return (Configuration)HashMap.get(var2);
   }

   public void ϐ(ITheme var1) {
      ITheme var9 = var1;
      Ҡ var10 = this;
      ITheme var8 = var9;
      var10.ϕ = var8;
   }

   @Override
   public ITheme getHudTheme() {
      return this.Π;
   }

   @Override
   public WindowHandlerBase getWindowHandler() {
      return ITheme.getWindowHandler();
   }

   @Override
   public class_437 getHudEditorScreen() {
      return Ƒ();
   }

   public void ʧ(ē var1) {
      ē var2 = var1;
      List.add(var2);
      RusherHackAPI.getRegistry();
      IRusherHackRegistry.register(var2);
   }

   public ͺ Ζ() {
      int[] var3 = ʟ();
      if (this.j == null) {
         ͺ var8 = new ͺ();
         this.j = var8;
      }

      return this.j;
   }

   public ń Ƒ() {
      int[] var3 = ʟ();
      if (this.Ҫ == null) {
         ń var8 = new ń();
         this.Ҫ = var8;
      }

      return this.Ҫ;
   }

   @Override
   public ITheme getDefaultTheme() {
      return this.ɇ;
   }

   @Override
   public ITheme getClickGuiTheme() {
      return this.ϕ;
   }

   @Override
   public class_437 getWindowsScreen() {
      return Ζ();
   }

   @Override
   public void registerTheme(ITheme var1) {
      ʟ();
      Pair.$("<A-D-Z");
      String var10 = INamed.getName();
      JsonConfiguration var11 = JsonConfiguration.createConfiguration((String)var1, var10);
      HashMap.put(var1, var11);
   }

   public Ѩ b() {
      return this.ҿ;
   }

   public static void ɠ(int[] var0) {
      Ə = var0;
   }

   public static int[] ʟ() {
      return Ə;
   }

   static {
      if (ʟ() == null) {
         ɠ(new int[4]);
      }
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
