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
import net.minecraft.IdentifierException;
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

public final class FeatureManagerImpl implements IFeatureManager, JsonSerializable {
   private final HashSet<IModule> member_041E;
   private boolean C_0550;
   private JsonConfiguration field_0240;
   private final List<IModule> C_0104;
   private static int Render$3;
   private static final Map d = new HashMap(13);

   public String member_042F() {
      Configuration.getFile();
      File.getName();
      String var10003 = EnchantReference.$("l[1^,");
      String var7 = "";
      return String.replace(var10003, var7);
   }

   public <T extends IFeature> T member_024E(Class<T> var1) {
      FeatureManagerImpl var5 = this;
      member_056F();
      List var10001 = var5.C_0104;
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
      return ListItemContent$3();
   }

   @Override
   public Optional<IModule> getFeature(String var1) {
      FeatureManagerImpl var6 = this;
      member_056F();
      List var10001 = var6.C_0104;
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

   public FeatureManagerImpl(String var1) {
      String var14 = var1;
      FeatureManagerImpl var15 = this;
      Object var10003 = 4 ^ 5;
      int var10006 = 2 & 5;
      super();
      var15.C_0104 = new ArrayList<>();
      boolean var10008 = true;
      int var9 = var10006;
      var15.C_0550 = (var9 != 0);
      var15.member_041E = new HashSet<>();
      member_04C5();
      boolean var16 = true;
      FeatureManagerImpl var10 = var15;
      ((FeatureManagerImpl)var10003).C_0550 = (boolean)var10;
      String var10002 = WindowViewHandlerBase.$((String)var15);
      String var11 = var14;
      JsonConfiguration var12 = JsonConfiguration.createConfiguration(var10002, var11);
      ((FeatureManagerImpl)"\u0004v\rl\u0005|\u001a").field_0240 = var12;
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      FeatureManagerImpl var13 = var15;
      ConfigManagerImpl.registerConfig(var15.field_0240, var13);
      Rusherhack$107();
      EventBus var10004 = org.rusherhack.client.RusherhackImpl49.field_054E;
      EventBus.subscribe(var15);
      EventBus var4 = var10004;
      if (var4 != false) {
         Setting.member_01EC(true);
      }
   }

   public void Render$20(IModule var1) {
      int var4 = Rusherhack$107();
      IModule var5 = var1;
      if (var4 == 0) {
         Object var10002 = List.add(var5);
         EventBus.subscribe(var5);
         if (((FeatureManagerImpl)var10002).C_0550) {
            HashSet.add(var5);
         }

         org.rusherhack.client.RusherhackImpl49.TextHudElementImpl9();
         member_021C.register(var5);
      }
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return Module_14C56F((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return Rusherhack();
   }

   @Subscribe
   private void ResizeableWindowImpl6(EventRusherHack$PostInit var1) {
      member_056F();
      List var10002 = ListItemContent$3();
      Iterator var8 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         IModule var6;
         AbstractCommand var7;
         if ((var4 == false || (var6 = (IModule)Iterator.next()) instanceof Module) && (var7 = Module.createCommand()) != null) {
            org.rusherhack.client.RusherhackImpl49.member_00FC();
            member_04F8.registerFeature(var7);
            if (var4 == false) {
               break;
            }
         }
      }
   }

   public List<File> member_00DB() {
      Rusherhack$107();
      ArrayList var4 = new ArrayList();
      File var10001 = Module_A8B988.Module_A27211;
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

   public void shutdownCommand(String var1, boolean var2) {
      int var5 = Rusherhack$107();
      FeatureManagerImpl var6 = this;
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
            org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
            org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
            ConfigManagerImpl.saveConfig(ConfigManagerImpl.member_0228());
         }

         org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
         boolean var12 = var2;
         ConfigManagerImpl.Module_4E234A(var6.field_0240, var12);
         JsonConfiguration var13 = var15;
         var6.field_0240 = var13;
         org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
         FeatureManagerImpl var14 = var6;
         ConfigManagerImpl.registerConfig(var6.field_0240, var14);
         org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
         ConfigManagerImpl.reloadConfig(var6.field_0240);
      }

      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      ConfigManagerImpl.reloadConfig(ConfigManagerImpl.member_0228());
      org.rusherhack.client.RusherhackImpl49.member_0130();
      org.rusherhack.client.Rusherhack$125.member_013F(var1);
      RusherHackAPI.schedule(() -> ResizeableWindowImpl6.C_0454());
      if (!Setting.ResizeableWindowImpl3()) {
         EnumSetting$2(++var5);
      }
   }

   public boolean member_041E(IModule var1) {
      IModule var2 = var1;
      return HashSet.contains(var2);
   }

   public JsonElement Rusherhack() {
      int var10000 = member_056F();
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

   public List<IModule> ListItemContent$3() {
      return this.C_0104;
   }

   @Override
   public void registerFeature(IFeature var1) {
      IFeature var2 = var1;
      Render$20((IModule & IModule)var2);
   }

   private void member_04C5() {
      int var3 = Rusherhack$107();
      FeatureManagerImpl var10000 = org.rusherhack.client.RusherhackImpl49.member_056E;
      if (var3 == 0) {
         if (org.rusherhack.client.RusherhackImpl49.member_056E) {
            Render$20(new Module_14C56F());
         }

         var10000 = org.rusherhack.client.RusherhackImpl49.member_01B3;
      }

      if (var3 == 0) {
         if (var10000 != false) {
            Render$20(new Module_D75BB4());
         }

         var10000 = this;
         Render$20(new Module_A8B988());
         Render$20(new member_016E());
         Render$20(new Module_03F45A());
         Render$20(new Module_653C6C());
         Render$20(new member_0166());
         Render$20(new Module_78B2C1());
         Render$20(new Module_704912());
         Render$20(new Module_2F0796());
         Render$20(new Module_A04050());
         Render$20(new X());
         Render$20(new member_0554());
         Render$20(new Module_C30314());
         Render$20(new Module_D18B59());
         Render$20(new field_019D());
         Render$20(new Module_8131F5());
         Render$20(new Module_AEAE70());
         Render$20(new F());
         Render$20(new Module_77BB41());
         Render$20(new Module_EE8105());
         Render$20(new Module_DDD435());
         Render$20(new Module_228DA0());
         Render$20(new field_0147());
         Render$20(new Module_DF8A46());
         Render$20(new Module_AB1B82());
         Render$20(new field_0539());
         Render$20(new Module_A8CD24());
         Render$20(new Module_BA5656());
         Render$20(new Module_46A647());
         Render$20(new member_040C());
         Render$20(new Module_03EAC8());
         Render$20(new Module_4E234A());
         Render$20(new T());
         Render$20(new Module_20654F());
         Render$20(new member_016A());
         Render$20(new field_0232());
         Render$20(new Module_9862F5());
         Render$20(new Module_82CD12());
         Render$20(new member_049C());
         Render$20(new keyCodec());
         Render$20(new member_0424());
         Render$20(new member_0415());
         Render$20(new Module_2B0DD0());
         Render$20(new Module_BE0AEA());
         Render$20(new Module_E96276());
         Render$20(new method_054B());
         Render$20(new member_038F());
         Render$20(new Module_53B461());
      }

      if (var3 == 0) {
         if (var10000 != false) {
            Render$20(new member_0392());
         }

         var10000 = this;
         Render$20(new Module_646CB5());
         Render$20(new Module_B413A4());
         Render$20(new Module_2DCCF9());
         Render$20(new s());
         Render$20(new x());
         Render$20(new Module_3DA9FF());
         Render$20(new field_04EE());
         Render$20(new Module_2A3B58());
         Render$20(new Module_7A6F06());
         Render$20(new Module_812704());
         Render$20(new Module_ADB0EF());
         Render$20(new Module_C1821F());
         if (var3 != 0) {
            return;
         }
      }

      if (var10000 != false) {
         Render$20(new member_0400());
      }

      Render$20(new Module_8EDE0D());
      Render$20(new Module_1091C1());
      Render$20(new member_053C());
      Render$20(new Module_374534());
      Render$20(new Module_43DA93());
      Render$20(new Module_1A2A56());
      Render$20(new Module_BFD738());
      Render$20(new Module_0CA42A());
      Render$20(new member_0112());
      Render$20(new Module_82D0B9());
      Render$20(new field_0533());
      Render$20(new Module_425F2B());
      Render$20(new Module_3FE478());
      Render$20(new Rusherhack$2());
      Render$20(new Module_F69270());
      Render$20(new Module_940F2C());
      Render$20(new Module_7C0FA7());
      Render$20(new method_0170());
      Render$20(new field_0419());
      Render$20(new EventImpl7());
      Render$20(new Module_B6AF48());
      Render$20(new Module_812EEF());
      Render$20(new Module_A373A4());
      Render$20(new Module_E99F29());
      Render$20(new Module_F4BD25());
      Render$20(new member_03EE());
      Render$20(new Module_E23B24());
      Render$20(new Module_CC6D98());
      Render$20(new Module_EA7FD4());
      Render$20(new member_00C8());
      Render$20(new Module_271E7A());
      Render$20(new Module_1ECB3E());
      Render$20(new Module_C74C76());
      Render$20(new Module_474312());
      Render$20(new j());
      Render$20(new Module_DC0F83());
      Render$20(new Module_406737());
      Render$20(new C_015E());
      Render$20(new AutoEat());
      Render$20(new Module_10B7E8());
      Render$20(new Module_8A8ADC());
      Render$20(new EventImpl3());
      Render$20(new member_042A());
      Render$20(new Module_60D6F7());
      Render$20(new Module_5A0BAB());
      Render$20(new Module_150758());
      Render$20(new Module_83DB6A());
      Render$20(new J());
      Render$20(new Module_9F780A());
      Render$20(new Module_CC334E());
      Render$20(new Module_1AAE58());
      Render$20(new Module_AD3BE8());
      Render$20(new member_0404());
      Render$20(new Module_76467B());
      Render$20(new Module_B25C0B());
      Render$20(new Module_0285D3());
      Render$20(new Module_249EE9());
      Render$20(new Module_E56D34());
      Render$20(new Module_AF9E7C());
      Render$20(new Module_A27211());
      Render$20(new Module_C8F3C2());
      Render$20(new v());
      Render$20(new member_0126());
      Render$20(new Module_45F40C());
      Render$20(new Module_F4C8D7());
      Render$20(new field_01D1());
      Render$20(new Module_E42AA4());
      Render$20(new Module_BC2B4C());
      Render$20(new Module_CDEB30());
      Render$20(new Module_7B21D8());
      Render$20(new A());
      Render$20(new field_0498());
      Render$20(new member_051A());
      Render$20(new Module_6562B6());
      Render$20(new Module_0FEF57());
      Render$20(new member_013F());
      Render$20(new field_0370());
      Render$20(new Module_6E2431());
      Render$20(new Module_EA4702());
      Render$20(new member_0502());
      Render$20(new Module_B1E7B6());
      Render$20(new elementCodec());
      Render$20(new member_0216());
      Render$20(new field_0248());
      Render$20(new Module_5F6448());
      Render$20(new Module_7BB173());
      Render$20(new member_01B8());
      Render$20(new member_0395());
      Render$20(new Module_8B4286());
      Render$20(new Render$18());
      Render$20(new member_0190());
      Render$20(new Module_8C7096());
      Render$20(new Module_3A39C1());
      Render$20(new member_017D());
      Render$20(new Module_F870FC());
      Render$20(new Module_F6F54C());
      Render$20(new EventCancellableImpl14());
      Render$20(new member_054F());
      Render$20(new member_0242());
      Render$20(new member_04F3());
      Render$20(new Module_B604C7());
      Render$20(new Module_76BBAF());
      Render$20(new Module_ADEFEA());
      Render$20(new Module_B2AB97());
      List.sort(Comparator.comparing(INamed::getName));
   }

   public boolean Module_14C56F(JsonElement var1) {
      Rusherhack$107();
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

   public static void EnumSetting$2(int var0) {
      Render$3 = var0;
   }

   public static int Rusherhack$107() {
      return Render$3;
   }

   public static int member_056F() {
      int var0 = Rusherhack$107();
      return var0 == 0 ? 41 : 0;
   }

   static {
      EnumSetting$2(0);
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
