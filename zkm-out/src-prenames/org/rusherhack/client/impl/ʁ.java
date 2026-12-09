package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class ʁ implements IFeatureManager, JsonSerializable {
   private final HashSet<IModule> О;
   private boolean Ր;
   private JsonConfiguration ɀ;
   private final List<IModule> Ą;
   private static int Ј;
   private static final Map d = new HashMap(13);

   public String Я() {
      Configuration.getFile();
      File.getName();
      String var10003 = EnchantReference.$("l[1^,");
      String var7 = "";
      return String.replace(var10003, var7);
   }

   public <T extends IFeature> T Ɏ(Class<T> var1) {
      ʁ var5 = this;
      կ();
      List var10001 = var5.Ą;
      Iterator var7 = List.iterator();
      List var4 = var10001;

      while (Iterator.hasNext()) {
         IModule var6;
         IModule var10003 = var6 = (IModule)Iterator.next();

         while (var10003.getClass() == var1) {
            var10003 = var6;
            if (var4 != false) {
               return (T)var6;
            }
         }
      }

      return null;
   }

   @Override
   public Iterable getFeatures() {
      return ҽ();
   }

   @Override
   public Optional<IModule> getFeature(String var1) {
      ʁ var6 = this;
      կ();
      List var10001 = var6.Ą;
      Iterator var5 = List.iterator();
      List var4 = var10001;

      label43:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         label41:
         while (var10002 != false) {
            var10002 = var5;
            IModule var9 = (IModule)Iterator.next();
            String[] var7;
            int var8 = (var7 = INamed.getAliases()).length;
            String var10004 = 3 ^ 3;
            boolean var10006 = true;

            while (true) {
               String var10 = var10004;

               while (true) {
                  if (!(var10004 < var8)) {
                     continue label43;
                  }

                  var10004 = var7[var10];
                  boolean var10005 = String.equalsIgnoreCase(var1);
                  if (var4 == false) {
                     break;
                  }

                  if (var4 == false) {
                     continue label41;
                  }

                  if (var4 != false) {
                     if (var10005) {
                        return Optional.of(var9);
                     }

                     var10++;
                  }
               }
            }
         }

         return Optional.empty();
      }
   }

   public ʁ(String var1) {
      String var14 = var1;
      ʁ var15 = this;
      Object var10003 = 4 ^ 5;
      int var10006 = 2 & 5;
      super();
      var15.Ą = new ArrayList<>();
      boolean var10008 = true;
      int var9 = var10006;
      var15.Ր = (var9 != 0);
      var15.О = new HashSet<>();
      Ӆ();
      boolean var16 = true;
      ʁ var10 = var15;
      ((ʁ)var10003).Ր = (boolean)var10;
      String var10002 = WindowViewHandlerBase.$((String)var15);
      String var11 = var14;
      JsonConfiguration var12 = JsonConfiguration.createConfiguration(var10002, var11);
      ((ʁ)"\u0004v\rl\u0005|\u001a").ɀ = var12;
      org.rusherhack.client.џ.ʬ();
      ʁ var13 = var15;
      û.registerConfig(var15.ɀ, var13);
      ς();
      EventBus var10004 = org.rusherhack.client.џ.Վ;
      EventBus.subscribe(var15);
      EventBus var4 = var10004;
      if (var4 != false) {
         Setting.Ǭ(true);
      }
   }

   public void Ο(IModule var1) {
      int var4 = ς();
      IModule var5 = var1;
      if (var4 == 0) {
         Object var10002 = List.add(var5);
         EventBus.subscribe(var5);
         if (((ʁ)var10002).Ր) {
            HashSet.add(var5);
         }

         org.rusherhack.client.џ.Ĥ();
         Ȝ.register(var5);
      }
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return ɐ((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return ϕ();
   }

   @Subscribe
   private void х(EventRusherHack$PostInit var1) {
      կ();
      List var10002 = ҽ();
      Iterator var8 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         IModule var6;
         AbstractCommand var7;
         if ((var4 == false || (var6 = (IModule)Iterator.next()) instanceof Module) && (var7 = Module.createCommand()) != null) {
            org.rusherhack.client.џ.ü();
            Ӹ.registerFeature(var7);
            if (var4 == false) {
               break;
            }
         }
      }
   }

   public List<File> Û() {
      ς();
      ArrayList var4 = new ArrayList();
      File var10001 = ӡ.Ő;
      File[] var8;
      int var7 = (var8 = File.listFiles()).length;
      File var3 = var10001;
      var10001 = 3 >> 2;
      boolean var10003 = true;
      File var9 = var10001;

      while (var10001 < var7) {
         File var5;
         var10001 = var5 = var8[var9];
         boolean var10002 = File.isDirectory();
         if (var3 == false) {
            if (!var10002) {
               File.getName();
               if (var3 == false && (String.endsWith(EnchantReference.$("l[1^,")) || var3 != false)) {
                  List.add(var5);
               }
            }

            var9++;
         }
      }

      return var4;
   }

   public void Ƕ(String var1, boolean var2) {
      int var5 = ς();
      ʁ var6 = this;
      String var10000 = WindowViewHandlerBase.$("\u0004v\rl\u0005|\u001a");
      String var11 = var1;
      JsonConfiguration var15 = JsonConfiguration.createConfiguration(var10000, var11);
      Configuration.getFile();
      boolean var10002 = File.exists();
      if (var5 == 0) {
         if (!var10002) {
            JsonConfiguration.write(var6);
         }

         var10002 = var2;
      }

      if (var5 == 0) {
         if (var10002) {
            org.rusherhack.client.џ.ʬ();
            org.rusherhack.client.џ.ʬ();
            û.saveConfig(û.Ȩ());
         }

         org.rusherhack.client.џ.ʬ();
         boolean var12 = var2;
         û.ȟ(var6.ɀ, var12);
         JsonConfiguration var13 = var15;
         var6.ɀ = var13;
         org.rusherhack.client.џ.ʬ();
         ʁ var14 = var6;
         û.registerConfig(var6.ɀ, var14);
         org.rusherhack.client.џ.ʬ();
         û.reloadConfig(var6.ɀ);
      }

      org.rusherhack.client.џ.ʬ();
      org.rusherhack.client.џ.ʬ();
      û.reloadConfig(û.Ȩ());
      org.rusherhack.client.џ.İ();
      org.rusherhack.client.ˤ.Ŀ(var1);
      RusherHackAPI.schedule(() -> х.є());
      if (!Setting.ϓ()) {
         ɚ(++var5);
      }
   }

   public boolean О(IModule var1) {
      IModule var2 = var1;
      return HashSet.contains(var2);
   }

   public JsonElement ϕ() {
      int var10000 = կ();
      JsonArray var4 = new JsonArray();
      int var3 = var10000;
      Iterator var7 = List.iterator();

      Object var10002;
      while (true) {
         if (!Iterator.hasNext()) {
            var10002 = var4;
            break;
         }

         var10002 = var7;
         IModule var6 = (IModule)Iterator.next();
         if (var3 == 0) {
            break;
         }

         JsonArray.add((JsonElement & JsonElement)ISerializable.serialize());
      }

      return (JsonElement)var10002;
   }

   public List<IModule> ҽ() {
      return this.Ą;
   }

   @Override
   public void registerFeature(IFeature var1) {
      IFeature var2 = var1;
      Ο((IModule & IModule)var2);
   }

   private void Ӆ() {
      int var3 = ς();
      ʁ var10000 = org.rusherhack.client.џ.ծ;
      if (var3 == 0) {
         if (org.rusherhack.client.џ.ծ) {
            Ο(new ɐ());
         }

         var10000 = org.rusherhack.client.џ.Ƴ;
      }

      if (var3 == 0) {
         if (var10000 != false) {
            Ο(new ț());
         }

         var10000 = this;
         Ο(new ӡ());
         Ο(new Ů());
         Ο(new ρ());
         Ο(new ƀ());
         Ο(new Ŧ());
         Ο(new Ч());
         Ο(new ú());
         Ο(new ӿ());
         Ο(new μ());
         Ο(new X());
         Ο(new Ք());
         Ο(new ǆ());
         Ο(new ј());
         Ο(new Ɲ());
         Ο(new ƶ());
         Ο(new Ϋ());
         Ο(new F());
         Ο(new ş());
         Ο(new Ǡ());
         Ο(new Ƥ());
         Ο(new œ());
         Ο(new Ň());
         Ο(new ӟ());
         Ο(new ë());
         Ο(new Թ());
         Ο(new ȩ());
         Ο(new ѓ());
         Ο(new Ԟ());
         Ο(new Ќ());
         Ο(new ǰ());
         Ο(new ȟ());
         Ο(new T());
         Ο(new ɹ());
         Ο(new Ū());
         Ο(new Ȳ());
         Ο(new ƭ());
         Ο(new ɯ());
         Ο(new Ҝ());
         Ο(new a());
         Ο(new Ф());
         Ο(new Е());
         Ο(new ɑ());
         Ο(new я());
         Ο(new Â());
         Ο(new Ջ());
         Ο(new Ώ());
         Ο(new ҟ());
      }

      if (var3 == 0) {
         if (var10000 != false) {
            Ο(new Β());
         }

         var10000 = this;
         Ο(new ƌ());
         Ο(new ɓ());
         Ο(new ɼ());
         Ο(new s());
         Ο(new x());
         Ο(new ն());
         Ο(new Ӯ());
         Ο(new đ());
         Ο(new ĵ());
         Ο(new ь());
         Ο(new Þ());
         Ο(new µ());
         if (var3 != 0) {
            return;
         }
      }

      if (var10000 != false) {
         Ο(new Ѐ());
      }

      Ο(new ҁ());
      Ο(new Ե());
      Ο(new Լ());
      Ο(new ø());
      Ο(new ѱ());
      Ο(new ӭ());
      Ο(new Ը());
      Ο(new ɥ());
      Ο(new Ē());
      Ο(new ϸ());
      Ο(new Գ());
      Ο(new Ϩ());
      Ο(new ѡ());
      Ο(new ͽ());
      Ο(new ͱ());
      Ο(new ʕ());
      Ο(new с());
      Ο(new Ű());
      Ο(new Й());
      Ο(new Ϣ());
      Ο(new у());
      Ο(new ɻ());
      Ο(new ʣ());
      Ο(new ә());
      Ο(new փ());
      Ο(new Ϯ());
      Ο(new ˡ());
      Ο(new Ζ());
      Ο(new ħ());
      Ο(new È());
      Ο(new ʟ());
      Ο(new ʬ());
      Ο(new Ϗ());
      Ο(new ɲ());
      Ο(new j());
      Ο(new ս());
      Ο(new α());
      Ο(new Ş());
      Ο(new Ș());
      Ο(new ɉ());
      Ο(new ɶ());
      Ο(new Ɯ());
      Ο(new Ъ());
      Ο(new գ());
      Ο(new ȼ());
      Ο(new Æ());
      Ο(new ǎ());
      Ο(new J());
      Ο(new ʷ());
      Ο(new ц());
      Ο(new Ң());
      Ο(new ν());
      Ο(new Є());
      Ο(new ʤ());
      Ο(new І());
      Ο(new ϱ());
      Ο(new ҵ());
      Ο(new Ԥ());
      Ο(new ù());
      Ο(new Ő());
      Ο(new Ȋ());
      Ο(new v());
      Ο(new Ħ());
      Ο(new Ý());
      Ο(new պ());
      Ο(new Ǒ());
      Ο(new ʜ());
      Ο(new ʝ());
      Ο(new ĝ());
      Ο(new Ӂ());
      Ο(new A());
      Ο(new Ҙ());
      Ο(new Ԛ());
      Ο(new Č());
      Ο(new ʪ());
      Ο(new Ŀ());
      Ο(new Ͱ());
      Ο(new җ());
      Ο(new ă());
      Ο(new Ԃ());
      Ο(new լ());
      Ο(new b());
      Ο(new Ȗ());
      Ο(new Ɉ());
      Ο(new ѭ());
      Ο(new ԥ());
      Ο(new Ƹ());
      Ο(new Ε());
      Ο(new ɾ());
      Ο(new Ҁ());
      Ο(new Ɛ());
      Ο(new ԣ());
      Ο(new ñ());
      Ο(new Ž());
      Ο(new Ѿ());
      Ο(new ш());
      Ο(new Ў());
      Ο(new Տ());
      Ο(new ɂ());
      Ο(new ӳ());
      Ο(new ŀ());
      Ο(new ϡ());
      Ο(new ձ());
      Ο(new φ());
      List.sort(Comparator.comparing(INamed::getName));
   }

   public boolean ɐ(JsonElement var1) {
      ς();
      JsonArray var10002 = JsonElement.getAsJsonArray();
      Iterator var15 = JsonArray.iterator();
      JsonArray var4 = var10002;

      while (Iterator.hasNext()) {
         JsonElement var13 = (JsonElement)Iterator.next();

         try {
            JsonObject var14 = JsonElement.getAsJsonObject();
            JsonObject.get(EnchantReference.$("_#\\'"));
            String var6 = JsonElement.getAsString();
            getFeature(var6);
            Optional.ifPresent(var1x -> lambda$deserialize$0(var14, (IModule)var1x));
         } catch (Throwable var12) {
            String var10001 = WindowViewHandlerBase.$("_\bp\u0005|\r9\u001dvI}\fj\fk\u0000x\u0005p\u0013|It\u0006}\u001cu\f");
            int var10004 = 2 ^ 3;
            Object[] var16 = new Object[2 ^ 3];
            int var17 = 1;
            var17 = 3 ^ 3;
            boolean var10006 = true;
            var16[var17] = var12;
            Object[] var11 = var16;
            ILog.error(var10001, var11);
            if (var4 != false) {
               break;
            }
         }
      }

      boolean var10005 = true;
      return true;
   }

   public static void ɚ(int var0) {
      Ј = var0;
   }

   public static int ς() {
      return Ј;
   }

   public static int կ() {
      int var0 = ς();
      return var0 == 0 ? 41 : 0;
   }

   static {
      ɚ(0);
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
