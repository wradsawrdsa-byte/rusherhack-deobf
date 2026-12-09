package org.rusherhack.client.impl;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Files;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Base64.Encoder;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_329;
import net.minecraft.class_338;
import net.minecraft.class_5250;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_46A647 extends ToggleableModule {
   private boolean Ʒ;
   private final BooleanSetting C_0578;
   private final BooleanSetting ListItemContent$4;
   private final StringSetting B;
   private final ModeSetting<Language> Render$20;
   private final ModeSetting<Language> Ƀ;
   private final BooleanSetting Ƶ;
   private final BooleanSetting Ҋ;
   private final StringSetting Rusherhack$154;
   private final BooleanSetting C_04C4;
   private final AtomicBoolean Ƹ;
   private final BooleanSetting Α;
   private final BooleanSetting Ƞ;
   private static final long a = 10307116997512L;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("PkY8Pk");
      int var10003 = 1;
      Object[] var10001 = new Object[2];
      var10003 = true;
      var10003 = 2 & 5;
      boolean var10005 = true;
      ((Object[])var10003)[this.Ƀ] = (int)ModeSetting.getDisplayValue();
      Object var10004 = 3 & 5;
      int var10006 = 3 & 5;
      ModeSetting var10 = this.Render$20;
      ((Object[])ModeSetting.getDisplayValue())[this.Ҋ] = (Boolean)Setting.getValue() + (Boolean.booleanValue() ? RusherhackImpl25.C_0121("'}d t!h8.") : "");
      ModeSetting var7 = var10;
      return String.format((String)var10004, (Object[])var7);
   }

   private Rusherhack$106 Rusherhack$98(String var1, Language var2) {
      String var5 = Module_A8CD24.i();
      String var16 = var1;
      Module_46A647 var19 = this;
      URI.create((String)Setting.getValue() + "/translate");
      WebUtils$FormBuilder.create();
      String var10003 = RusherhackImpl25.C_0121("v");
      String var10 = var16;
      WebUtils$FormBuilder.add(var10003, var10);
      String var10004 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0006w\u0000j\u0016}");
      String var11 = RusherhackImpl25.C_0121("4r!h");
      WebUtils$FormBuilder.add(var10004, var11);
      org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0001y\u0007\u007f\u0010l");
      String var12 = Language.getName();
      WebUtils$FormBuilder.add((String)var2, var12);
      String var10007 = RusherhackImpl25.C_0121("f%n\nl0~");
      StringSetting var10008 = var19.B;
      String var13 = (String)Setting.getValue();
      WebUtils$FormBuilder var14 = WebUtils$FormBuilder.add((String)var10008, var13);
      WebUtils.newFormPostRequest((URI)var10007, var14);
      HttpRequest var21 = Builder.build();
      BodyHandler var15 = WebUtils.ofJson(JsonObject.class);
      HttpResponse var17 = WebUtils.sendRequest(var21, var15);
      if (var5 == null) {
         int var10009 = HttpResponse.statusCode();
         boolean var10012 = true;
         if (var10009 != 200) {
            throw new Exception(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("M\u001b}\rh\u0010{\u0001}\u00118\u0007}\u0006h\u001av\u0006}"));
         }

         HttpResponse.body();
      }

      JsonObject.get(RusherhackImpl25.C_0121("!u4i&k4s0c\u0001b-s"));
      String var18 = JsonElement.getAsString();
      JsonObject.get(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0011}\u0001}\u0016l\u0010|9y\u001b\u007f\u0000y\u0012}"));
      JsonElement.getAsJsonObject();
      JsonObject.get(RusherhackImpl25.C_0121("9f;` f2b"));
      String var20 = JsonElement.getAsString();
      return new Rusherhack$106(var18, var20);
   }

   @Subscribe
   private void ϴ(EventChatMessage var1) {
      String var4 = Module_A8CD24.i();
      Module_46A647 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      AtomicBoolean var10002 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var5.Ƹ;
         AtomicBoolean.get();
      }

      if (var10002 == false) {
         String var8 = EventChatMessage.getMessage();
         Language var10004 = (Language)Setting.getValue();
         Object var10006 = Language.equals(Setting.getValue());
         if (var4 == null) {
            if (var10006 != 0) {
               return;
            }

            var10006 = var8;
            String.startsWith(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("9"));
         }

         if (var4 == null) {
            if (var10006 != 0) {
               return;
            }

            var10006 = var8;
            String.startsWith(RusherhackImpl25.C_0121("$"));
         }

         if (var4 == null) {
            if (var10006 != 0) {
               return;
            }

            var10006 = var8;
            String.startsWith(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("6"));
         }

         if (var4 == null) {
            if (var10006 != 0) {
               return;
            }

            var10006 = var1;
            int var10009 = 3 >> 1;
            EventCancellable.setCancelled((3 >> 1 != 0));
            Boolean var10008 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10006 != 0) {
            class_329.method_1743();
            class_2561.method_43470("Translating \"" + (Language)Setting.getValue() + "\" to " + Language.getDisplayName());
            class_338.method_1812(class_5250.method_27692(class_124.field_1080));
         }

         String var9 = var8;
         String var7 = var9;
         Module_46A647 var6 = var5;
         ExecutorService.execute(() -> var6.lambda$onChatSend$2(var7));
      }
   }

   @Subscribe
   private void ŕ(EventChatCommand var1) {
      String var4 = Module_A8CD24.i();
      Module_46A647 var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var6.C_04C4;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var6.Ƹ;
         AtomicBoolean.get();
      }

      if (var4 == null) {
         if (var10002 != 0) {
            return;
         }

         var10002 = var6.Render$20;
         Language var20 = (Language)Setting.getValue();
         Language.equals(Setting.getValue());
      }

      if (var10002 == 0) {
         EventChatCommand.getCommand();
         String var5 = String.trim();
         Object var8 = null;
         String[] var7;
         String[] var10005 = var7 = String.split(RusherhackImpl25.C_0121("'"));
         int var10006 = 3 >> 2;
         int var10008 = 1;
         String var21 = var10005[var10006];
         String var15 = String.toLowerCase();
         HashSet var10007 = HashSet.contains(var15);
         if (var4 == null) {
            if (var10007 == false) {
               return;
            }

            var10007 = ChatUtils.REPLY_COMMANDS;
            HashSet.contains(var15);
         }

         label79: {
            var16 = var10007;
            var22 = var7.length;
            var24 = var16;
            if (var4 == null) {
               if (var16 != false) {
                  var24 = 2;
                  boolean var30 = true;
                  break label79;
               }

               var24 = 3;
            }

            boolean var10010 = true;
         }

         if (!(var22 < var24)) {
            int var10009 = 1;
            int var9 = 0;
            int var23 = 3 & 4;
            var10009 = true;
            int var10 = var23;

            while (true) {
               label71: {
                  if (var16 != false) {
                     var10008 = 3 & 5;
                     int var31 = 3 & 5;
                     if (var4 == null) {
                        break label71;
                     }
                  } else {
                     var10008 = 2;
                  }

                  boolean var32 = true;
               }

               if (var23 >= var10008) {
                  var10009 = 3 >> 2;
                  boolean var10011 = true;
                  var8 = String.substring(var10009, var9);
                  var10009 = (int)String.substring(var9);
                  if (var4 == null) {
                     var10009 = (int)var6;
                     int var10013 = 5 >> 2;
                     EventCancellable.setCancelled((5 >> 2 != 0));
                     Boolean var34 = (Boolean)Setting.getValue();
                     if (Boolean.booleanValue()) {
                        class_329.method_1743();
                        class_2561.method_43470("Translating \"" + (Language)Setting.getValue() + "\" to " + Language.getDisplayName());
                        class_338.method_1812(class_5250.method_27692(class_124.field_1080));
                     }
                  }

                  Object var18 = var10009;
                  String var19 = (String)var8;
                  String var14 = var19;
                  Object var13 = var18;
                  Module_46A647 var12 = var6;
                  ExecutorService.execute(() -> var12.lambda$onSendCommand$5(var13, var14));
                  return;
               }

               String var11 = var7[var10];
               var23 = var9;
               var10009 = String.length();
               int var33 = 5 >> 2;
               int var10012 = 5 >> 2;
               var10++;
               var9 = var11 + var10009 + var33;
            }
         }
      }
   }

   @Subscribe
   private void ѽ(EventAddChat var1) {
      String var4 = Module_A8CD24.i();
      Module_46A647 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var4 == null) {
         if (!var10002) {
            return;
         }

         var10002 = var5.Ʒ;
      }

      if (!var10002) {
         AtomicReference var10003 = new AtomicReference();
         this(EventAddChat.getChatComponent());
         AtomicReference var7 = var10003;
         class_2561 var10004 = (class_2561)AtomicReference.get();
         String var8;
         String var10005 = var8 = ChatUtils.stripFormatting(class_2561.getString());
         int var13 = 5 >> 2;
         PlayerMessage var19;
         PlayerMessage var20 = var19 = PlayerMessage.parse(var10005, (var13 != 0));
         if (var4 == null) {
            if (var20 == null) {
               return;
            }

            var20 = var19;
         }

         if (var4 != null || PlayerMessage.getSender() != null) {
            if (var4 == null && var20 instanceof PlayerMessage$Whisper && var4 == null) {
               Boolean var10006 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  return;
               }
            }

            Object var10007;
            label74: {
               Object var21 = PlayerMessage.getSender();
               if (var4 == null) {
                  if (var21 != null) {
                     var10007 = PlayerMessage.getSender();
                     class_310.method_1548();
                     String var10010 = class_320.method_1676();
                     if (var4 != null) {
                        break label74;
                     }

                     if (String.equalsIgnoreCase(var10010)) {
                        return;
                     }
                  }

                  var21 = var19;
                  PlayerMessage.getMessage();
               }

               var10007 = var21;
            }

            Object var6 = var10007;
            var10007 = String.length();
            if (var4 == null) {
               boolean var23 = true;
               if (var10007 <= 2) {
                  return;
               }

               var10007 = var5.Ƶ;
               Boolean var10008 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10007 == 0) {
               int var24 = 3 >> 1;
               EventCancellable.setCancelled((3 >> 1 != 0));
            }

            AtomicReference var18 = var7;
            PlayerMessage var17 = var19;
            String var16 = var8;
            Object var15 = var6;
            Module_46A647 var14 = var5;
            ExecutorService.execute(() -> var14.lambda$onChatReceive$6(var15, var16, var17, var18));
         }
      }
   }

   public Module_46A647() {
      Module_46A647 var6 = this;
      this(RusherhackImpl25.C_0121("S'f;t9f!b"), org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("L\u0007y\u001bk\u0019y\u0001}\u00068\u0018}\u0006k\u0014\u007f\u0010kUq\u001b8\u0016p\u0014l"), ModuleCategory.CHAT);
      String var10003 = RusherhackImpl25.C_0121("J,'\u0019f;` f2b");
      String var10004 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
         "!p\u00108\u0019y\u001b\u007f\u0000y\u0012}Ua\u001amUm\u001b|\u0010j\u0006l\u0014v\u00118\u0017}\u0006l"
      );
      int var10006 = 2 & 5;
      int var10008 = 1;
      Language[] var42 = new Language[var10006];
      var10008 = true;
      var6.Ƀ = new ModeSetting<>(var10003, var10004, null, var42);
      String var10005 = RusherhackImpl25.C_0121("\u0005u<q4s0'\u0018b&t4`0t");
      String var43 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("!j\u0014v\u0006t\u0014l\u00108\u0005j\u001cn\u0014l\u00108\u0018}\u0006k\u0014\u007f\u0010k");
      int var10009 = 5 >> 2;
      var6.C_04C4 = new BooleanSetting(var10005, var43, Boolean.valueOf((5 >> 2 != 0)));
      var10005 = RusherhackImpl25.C_0121("T0i1n;`");
      String var44 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("L\u0007y\u001bk\u0019y\u0001}Uu\u0010k\u0006y\u0012}\u00068\fw\u00008\u0006}\u001b|");
      int var10007 = 3 & 4;
      boolean var67 = true;
      var6.ListItemContent$4 = new BooleanSetting(var10005, var44, Boolean.valueOf((var10007 != 0)));
      var10004 = RusherhackImpl25.C_0121("\u001bh!n6b");
      var10007 = 5 >> 2;
      var6.Α = new BooleanSetting(var10004, Boolean.valueOf((5 >> 2 != 0)));
      var10003 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("9y\u001b\u007f\u0000y\u0012}");
      var10004 = RusherhackImpl25.C_0121("S=buk4i2r4`0'!hut0i1',h uuj0t&f2b&'4t");
      var10006 = 5 >> 3;
      var10008 = true;
      Language[] var46 = new Language[var10006];
      var10008 = true;
      var6.Render$20 = new ModeSetting<>(var10003, var10004, null, var46);
      Module_A8CD24.i();
      int var20 = 3 >> 2;
      String var10012 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("J\u0010{\u0010q\u0003q\u001b\u007f");
      String var10013 = RusherhackImpl25.C_0121("\u0001u4i&k4s0'8b&t4`0tu~:ruu0d0n#b");
      int var10014 = 3 ^ 3;
      boolean var10016 = true;
      var6.Ƞ = new BooleanSetting(var10012, var10013, Boolean.valueOf((var10014 != 0)));
      var10012 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(";w\u0001q\u0016}");
      int var10015 = 3 >> 1;
      var6.C_0578 = new BooleanSetting(var10012, Boolean.valueOf((3 >> 1 != 0)));
      String var10011 = RusherhackImpl25.C_0121("\u001eb0w\u001au<`<i4k");
      var10014 = 3 & 5;
      var6.Ƶ = new BooleanSetting(var10011, true & true);
      String var10010 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("9q\u0017j\u0010L\u0007y\u001bk\u0019y\u0001}");
      var10011 = RusherhackImpl25.C_0121("\u0000t0'4'6r&s:juK<e'b\u0001u4i&k4s0'&b'q0u");
      int var71 = 5 >> 3;
      boolean var75 = true;
      var6.Ҋ = new BooleanSetting(var10010, var10011, Boolean.valueOf((var71 != 0)));
      var6.Rusherhack$154 = new StringSetting(
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("M'T"),
         RusherhackImpl25.C_0121("\u0001o0'&b'q0uuR\u0007K"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("p\u0001l\u0005kO7Zt\u001cz\u0007}\u0001j\u0014v\u0006t\u0014l\u00106\u0016w\u00187")
      );
      var6.B = new StringSetting(
         RusherhackImpl25.C_0121("S:l0i"), org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("4H<8\u001e}\f8\u0013w\u00078\u0001p\u00108\u0006}\u0007n\u0010j"), RusherhackImpl25.C_0121("4e6cd5f3")
      );
      var10007 = 3 ^ 3;
      var67 = true;
      var6.Ƹ = new AtomicBoolean((var10007 != 0));
      boolean var32 = true;
      int var11 = var20;
      var6.Ʒ = (var11 != 0);
      boolean var26 = true;
      Setting[] var10002 = new Setting[2];
      boolean var27 = true;
      int var28 = 3 >> 2;
      int var47 = 1;
      var10002[var28] = var6.Α;
      var47 = 3 >> 1;
      var10002[3 >> 1] = var6.Render$20;
      Setting.addSubSettings(var10002);
      BooleanSetting var17 = var6.Ƞ;
      boolean var33 = true;
      Setting[] var21 = new Setting[2];
      boolean var34 = true;
      int var35 = 5 >> 3;
      int var54 = 1;
      var21[var35] = var6.C_0578;
      var54 = 4 ^ 5;
      var21[4 ^ 5] = var6.Ƶ;
      Setting.addSubSettings(var21);
      BooleanSetting var3 = var17;
      boolean var36 = true;
      Setting[] var22 = new Setting[2];
      boolean var37 = true;
      int var38 = 3 ^ 3;
      int var56 = 1;
      var22[var38] = var6.Rusherhack$154;
      var56 = 5 >> 2;
      var22[5 >> 2] = var6.B;
      Setting.addSubSettings(var22);
      int var49 = 1;
      Setting[] var29 = new Setting[5];
      var49 = true;
      var49 = 3 >> 2;
      var10008 = true;
      var29[var49] = var6.Ƀ;
      var10008 = 5 >> 2;
      var29[5 >> 2] = var6.ListItemContent$4;
      boolean var64 = true;
      var29[2] = var6.Ƞ;
      var64 = true;
      var29[3] = var6.C_04C4;
      var64 = true;
      var29[4] = var6.Ҋ;
      Module.registerSettings(var29);

      try {
         URI var30 = URI.create(
            org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
               "\u001dl\u0001h\u0006\"Z7\u001b}\u0002y\u0000l\u001d6\u0007m\u0006p\u0010j\u001dy\u0016s[v\u0010lZy\u0005qZl\u0007y\u001bk\u0019y\u0001}Zt\u0014v\u0012m\u0014\u007f\u0010k"
            )
         );
         BodyHandler var12 = WebUtils.ofJson(JsonObject.class);
         WebUtils.sendGetRequest(var30, var12);
         JsonObject var4 = (JsonObject)HttpResponse.body();
         JsonObject.entrySet();
         Iterator var5 = Set.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               OptionSetting.sort(Comparator.comparing(Language::getDisplayName));
               break;
            }

            Entry var15 = (Entry)Iterator.next();
            new Language();
            var10012 = (String)Entry.getKey();
            this((JsonElement)Entry.getValue(), JsonElement.getAsString());
            String var16 = var10012;
            if (var3 != null) {
               break;
            }

            var10013 = var16;
            if (var3 == null) {
               OptionSetting.addOption(var16);
               var10013 = var16;
               OptionSetting.addOption(var16);
               Language.getLocale();
               Locale.getLanguage();
               Locale.getDefault();
               if (!String.equalsIgnoreCase(Locale.getLanguage())) {
                  continue;
               }

               Setting.setValue(var16);
            }

            Setting.setValue(var10013);
         }

         OptionSetting.sort(Comparator.comparing(Language::getDisplayName));
      } catch (Throwable var14) {
         Module.getLogger();
         String var18 = RusherhackImpl25.C_0121("\u0013f<k0cus:'9h4cuk4i2r4`0t");
         int var39 = 3 >> 1;
         Object[] var23 = new Object[3 >> 1];
         boolean var40 = true;
         int var41 = 3 ^ 3;
         boolean var58 = true;
         var23[var41] = var14;
         Object[] var13 = var23;
         ILog.error(var18, var13);
      }
   }

   private Rusherhack$106 C_0175(String var1, Language var2) {
      label38: {
         Language var18 = var2;
         String var10001 = new String();
         this(Files.readAllBytes(File.toPath()));
         String var6 = var10001;
         String var10002 = new String();
         this(Files.readAllBytes(File.toPath()));
         String var7 = var10002;
         var6 = var6 + ":" + var7;
         Module_A8CD24.i();
         Base64.getEncoder();
         String var23 = Encoder.encodeToString(String.getBytes());
         String var5 = var6;
         URI.create(
            org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
               "\u001dl\u0001h\u0006\"Z7\u001b}\u0002y\u0000l\u001d6\u0007m\u0006p\u0010j\u001dy\u0016s[v\u0010lZy\u0005qZl\u0007y\u001bk\u0019y\u0001}"
            )
         );
         WebUtils$FormBuilder.create();
         String var10006 = RusherhackImpl25.C_0121("t:r'd0X!b-s");
         String var12 = var1;
         WebUtils$FormBuilder.add(var10006, var12);
         String var10007 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("l\u0014j\u0012}\u0001G\u0019y\u001b\u007f\u0000y\u0012}");
         String var13 = Language.getName();
         WebUtils$FormBuilder var14 = WebUtils$FormBuilder.add((String)var18, var13);
         WebUtils.newFormPostRequest((URI)var10007, var14);
         String var10008 = RusherhackImpl25.C_0121("F s=h'n/f!n:i");
         String var15 = "Basic " + var23;
         Builder.header(var10008, var15);
         HttpRequest var10009 = Builder.build();
         BodyHandler var16 = BodyHandlers.ofString();
         HttpResponse var19 = WebUtils.sendRequest(var10009, var16);
         HttpResponse var10010 = HttpResponse.statusCode();
         int var10011 = 202;
         boolean var10013 = true;
         if (var5 == null) {
            if (var10010 == 202) {
               return new Rusherhack$106(var1, org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("m\u001bs\u001bw\u0002v"));
            }

            var10010 = var19;
            if (var5 != null) {
               break label38;
            }

            var10011 = HttpResponse.statusCode();
            int var10012 = 200;
            boolean var10014 = true;
         }

         if (var10010 != var10011) {
            if (var5 != null) {
               break label38;
            }

            var10011 = HttpResponse.statusCode();
            boolean var27 = true;
            if (var10011 != 201) {
               Exception var26 = new Exception();
               this("Unexpected response: " + HttpResponse.statusCode());
               throw var26;
            }
         }

         String var25 = (String)HttpResponse.body();
         Class<JsonObject> var17 = JsonObject.class;
         Gson.fromJson(var25, var17);
      }

      JsonObject.get(RusherhackImpl25.C_0121("s4u2b!X!b-s"));
      var1 = JsonElement.getAsString();
      JsonObject.get(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("k\u001am\u0007{\u0010G\u0019y\u001b\u007f\u0000y\u0012}"));
      String var20 = JsonElement.getAsString();
      return new Rusherhack$106(var1, var20);
   }

   private static Throwable a(Throwable var0) {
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
