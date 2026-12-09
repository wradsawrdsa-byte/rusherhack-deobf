package org.rusherhack.client.impl;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_303;
import net.minecraft.class_329;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7827;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_8131F5 extends ToggleableModule {
   private final BooleanSetting testCommand;
   private final BooleanSetting X;
   private final BooleanSetting Module_B604C7;
   private final EnumSetting<C_0578> C;
   private final BooleanSetting Ԉ;
   private final NumberSetting<Long> Ӯ;
   private final TextConfiguration ѽ;
   private final TextConfiguration ResizeableHudElementImpl;
   private final BooleanSetting Ĉ;
   private final HashMap<String, Integer> Module_77BB41;
   private final TextConfiguration Rusherhack$17;
   private final StringSetting Module_F4BD25;
   private final BooleanSetting Module_9F780A;
   private final Rusherhack$49 Ö;
   private final Rusherhack$49 Module_3FE478;
   private final NumberSetting<Integer> C_03EC;
   private final NumberSetting<Integer> ũ;
   private final BooleanSetting EventCancellableImpl16;
   private final BooleanSetting Rusherhack$163;
   private final Rusherhack$49 C_0454;
   private final BooleanSetting CommandDispatcherImpl;
   private static final Map e = new HashMap(13);

   private void ω(boolean var1) {
      String var4 = Module_A8CD24.i();
      boolean var5 = var1;
      Module_8131F5 var6 = this;
      if (var4 == null) {
         if (var5) {
            TextConfiguration.write(var6.Module_3FE478);
            TextConfiguration.write(var6.Ö);
            TextConfiguration.write(var6.C_0454);
         }

         TextConfiguration.read(var6.Module_3FE478);
         TextConfiguration.read(var6.Ö);
         TextConfiguration.read(var6.C_0454);
      }
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Override
   public void onEnable() {
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      ω((var10001 != 0));
   }

   @Subscribe
   private void Ɩ(EventPacket$Receive var1) {
      String var4;
      Object var5;
      Module_8131F5 var6;
      label315: {
         var4 = Module_A8CD24.i();
         var6 = this;
         EventPacket$Receive var10001 = (var5 = EventPacket.getPacket()) instanceof class_7439;
         if (var4 == null) {
            if (var10001 != false) {
               class_7439 var29 = (class_7439)var5;
               class_2561 var38 = class_7439.comp_763();
               break label315;
            }

            var10001 = var1;
            boolean var10002 = (var5 = EventPacket.getPacket()) instanceof class_7438;
         }

         label316: {
            if (var4 == null) {
               if (var10001 != false) {
                  class_7438 var7 = (class_7438)var5;
                  if (var4 == null && (var5 = class_7438.comp_1103()) == null) {
                     return;
                  }
                  break label315;
               }

               var10001 = var1;
               Object var43 = var5 = EventPacket.getPacket();
               if (var4 != null) {
                  break label316;
               }

               var43 = var43 instanceof class_7827;
            }

            if (var10001 == false) {
               return;
            }
         }

         class_2561 var8 = class_7827.comp_1097();
      }

      label297: {
         String var10003 = ChatUtils.stripFormatting(class_2561.getString());
         int var20 = 2 ^ 3;
         PlayerMessage var46 = var30 = PlayerMessage.parse(var10003, (var20 != 0));
         if (var4 == null) {
            if (!(var46 instanceof PlayerMessage$Whisper)) {
               PlayerMessage.getSender();
               ColorSetting$3("message: " + var30 + ": " + PlayerMessage.getMessage());
               break label297;
            }

            var46 = var30;
         }

         PlayerMessage$Whisper var36 = (PlayerMessage$Whisper)var46;
         PlayerMessage.getSender();
         String var10007 = PlayerMessage$Whisper.getRecipient();
         String var13 = PlayerMessage.getMessage();
         PlayerMessage$Whisper var14 = var36;
         String var15 = var10007;
         ColorSetting$3("whisper: " + var15 + " -> " + var14 + ": " + var13);
      }

      String var37 = PlayerMessage.getMessage();
      if (var4 == null && var30 instanceof PlayerMessage$Whisper) {
         Boolean var10009 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      BooleanSetting var10012;
      label333: {
         if (var4 != null || (var5 = PlayerMessage.getSender()) != null) {
            class_746.method_5477();
            var10012 = String.equalsIgnoreCase(class_2561.getString());
            label282:
            if (var4 == null) {
               if (var10012 != false) {
                  var10012 = var6.Module_B604C7;
                  Boolean var10013 = (Boolean)Setting.getValue();
                  boolean var10014 = Boolean.booleanValue();
                  if (var4 != null) {
                     break label282;
                  }

                  if (!var10014) {
                     return;
                  }
               }

               var10012 = var6.testCommand;
               Boolean var51 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var4 != null) {
               break label333;
            }

            if (var10012 != false) {
               if (var4 == null) {
                  Boolean var52 = (Boolean)Setting.getValue();
                  if (Boolean.booleanValue()) {
                     RusherHackAPI.getRelationManager();
                     if (IRelationManager.isFriend((String)var5)) {
                        return;
                     }
                  }
               }

               Rusherhack$49.ɦ();
               Iterator var39 = List.iterator();

               while (Iterator.hasNext()) {
                  String var31 = (String)Iterator.next();

                  while (String.equalsIgnoreCase(var31)) {
                     if (var4 == null) {
                        return;
                     }
                  }
               }
            }
         }

         var10012 = false;
         boolean var54 = true;
      }

      Object var40;
      Object var53;
      Object var60;
      label261: {
         label322: {
            var40 = var10012;
            if (var4 == null) {
               if (var5 == null) {
                  break label322;
               }

               Setting.getValue();
            }

            var53 = Boolean.booleanValue();
            if (var4 != null) {
               break label261;
            }

            if (var53 != 0) {
               label252: {
                  int var10017 = 3 & 4;
                  boolean var10019 = true;
                  Integer var10016 = HashMap.getOrDefault(var5, var10017);
                  var10017 = Integer.intValue();
                  var60 = 3 & 5;
                  HashMap.put(var10016, var10017 + (3 & 5));
                  Integer var58 = (Integer)HashMap.get(var5);
                  int var32 = Integer.intValue();
                  var60 = (Integer)Setting.getValue();
                  int var10021 = Integer.intValue();
                  if (var4 == null) {
                     if (var60 <= var10021) {
                        break label252;
                     }

                     var60 = 2 ^ 3;
                     ColorSetting$3(BlockReference.$(":\u000b$\u001d6\t2N1\u000f>\u00022\nw\b%\u000b&\u001b2\u00004\u0017w\r?\u000b4\u0005"));
                     boolean var10022 = true;
                  }

                  var40 = var60;
               }

               var60 = org.rusherhack.client.RusherhackImpl43.GlobalsImpl14;
               Object var27 = var5;
               Module_8131F5 var26 = var6;
               Object _unused = () -> var26.lambda$onChatReceive$2(var27);
               Long var10023 = (Long)Setting.getValue();
               long var10024 = Long.longValue();
               TimeUnit var21 = TimeUnit.SECONDS;
               long var23 = var10024;
               ScheduledThreadPoolExecutor.schedule((Runnable)var10023, var23, var21);
            }
         }

         var53 = var40;
      }

      label244: {
         label323: {
            if (var4 == null) {
               if (var53 != 0) {
                  break label323;
               }

               var53 = var6.Ĉ;
               Boolean var55 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            label331: {
               label324: {
                  label325: {
                     if (var4 == null) {
                        if (var53 == 0) {
                           break label323;
                        }

                        if (var4 != null) {
                           break label325;
                        }

                        var53 = var6.X;
                        Boolean var56 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var53 == 0) {
                        break label324;
                     }
                  }

                  Rusherhack$49.ɦ();
                  List.stream();
                  Stream.map(String::toLowerCase);
                  List var33 = Stream.toList();
                  String[] var9;
                  int var10 = (var9 = String.split(SubscriberBase.$("g"))).length;
                  List var10018 = 5 >> 3;
                  var60 = true;

                  for (List var11 = var10018; var10018 < var10; var60 = ++var11) {
                     String var12 = var9[var11];
                     var10018 = var33;
                     var60 = List.contains(String.toLowerCase());
                     if (var4 != null) {
                        break label331;
                     }

                     if (var60 != 0 || var4 != null) {
                        var60 = var6;
                        int var62 = 3 & 5;
                        ColorSetting$3(BlockReference.$("\u00032\u001d$\u000f0\u000bw\b6\u0007;\u000b3N \u0001%\nw\f;\u000f4\u0005;\u0007$\u001aw\r?\u000b4\u0005"));
                        boolean var68 = true;
                        var40 = var6;
                        break;
                     }
                  }
               }

               Boolean var64 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var60 != 0) {
               var60 = var6.C_0454;
               Rusherhack$49.ɦ();
               Iterator var34 = List.iterator();

               label208:
               while (true) {
                  Iterator var66 = Iterator.hasNext();

                  while (true) {
                     if (var66 == false) {
                        break label208;
                     }

                     var66 = var34;
                     String var41 = (String)Iterator.next();

                     try {
                        Pattern var42 = Pattern.compile(var41);
                     } catch (Exception var28) {
                        ColorSetting$3("invalid regex pattern: " + var41);
                        String var45 = "Invalid regex pattern: " + var41;
                        int var10005 = 3 >> 1;
                        Object[] var47 = new Object[3 >> 1];
                        int var48 = 1;
                        var48 = 3 >> 2;
                        boolean var50 = true;
                        var47[var48] = var28;
                        Object[] var24 = var47;
                        ILog.error(var45, var24);
                        break;
                     }

                     Pattern.matcher(var37);
                     if (!Matcher.find()) {
                        break;
                     }

                     int var10026 = 3 >> 1;
                     ColorSetting$3(SubscriberBase.$("%\";4) -g.&!+-#h5- -?h%$&+,$.;3h$ \"+,"));
                     boolean var10029 = true;
                     var40 = var6;
                     if (var4 == null) {
                        break label244;
                     }
                  }
               }
            }
         }

         var60 = var40;
      }

      Object var65;
      label190: {
         if (var60 != 0) {
            C_0578 var63 = (C_0578)Setting.getValue();
            if (C_0578.equals(C_0578.IGNORE)) {
               var65 = var5;
               if (var4 != null) {
                  break label190;
               }

               if (var5 != null) {
                  var65 = BlockReference.$("K$Nr\u001d");
                  int var69 = 1;
                  Object[] var67 = new Object[2];
                  var69 = true;
                  var69 = 2 & 5;
                  boolean var10027 = true;
                  ((Object[])var69)[var6.Module_F4BD25] = (int)Setting.getValue();
                  int var10028 = 3 & 5;
                  var67[3 & 5] = var5;
                  Object[] var25 = var67;
                  String.format((String)var67, var25);
                  break label190;
               }
            }

            int var10025 = 4 ^ 5;
            EventCancellable.setCancelled(true ^ true);
         }

         return;
      }

      Object var35 = var65;
      class_634.method_45730((String)var35);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Subscribe
   private void Rusherhack$52(EventAddChat var1) {
      String var4 = Module_A8CD24.i();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2561 var14 = EventAddChat.getChatComponent();
         class_2561.getString();
         String var13 = ChatUtils.stripFormatting(String.toLowerCase());
         IMixinChatComponent var7 = (IMixinChatComponent)class_329.method_1743();
         List var8 = IMixinChatComponent.getAllMessages();
         int var10007 = 3 ^ 3;
         boolean var10009 = true;

         for (int var9 = var10007; var8 < List.size() && (Integer)Setting.getValue() < Integer.intValue(); var9++) {
            int var12;
            label102: {
               class_303 var10011 = (class_303)List.get(var9);
               class_303.comp_893();
               List var10 = class_2561.method_10855();
               class_2561.getString();
               String var11 = ChatUtils.stripFormatting(String.toLowerCase());
               var12 = 5 >> 2;
               if (var4 == null) {
                  if (List.isEmpty()) {
                     break label102;
                  }

                  int var10018 = List.size();
                  int var10021 = 3 & 5;
                  List.get(var10018 - (3 & 5));
               }

               class_2561 var6 = (class_2561)var10;
               class_2561.getString();
               label86:
               if (var4 != null || (this = ChatUtils.stripFormatting(String.toLowerCase())) != null) {
                  Object var42 = String.startsWith(SubscriberBase.$("g\u0013?"));
                  if (var4 == null) {
                     if (var42 == 0) {
                        break label86;
                     }

                     var42 = this;
                     String.endsWith(BlockReference.$("3"));
                  }

                  if (var4 == null) {
                     if (var42 == 0) {
                        break label86;
                     }

                     try {
                        int var10019 = 3;
                        int var43 = 1;
                        var43 = String.length();
                        int var10024 = 3 & 5;
                        var12 = Integer.parseInt(String.substring((int)this, var43 - (3 & 5)));
                        int var10020 = 5 >> 3;
                        boolean var10022 = true;
                     } catch (NumberFormatException var23) {
                        String var29 = "Failed to parse counter: " + this;
                        int var10004 = 3 >> 1;
                        Object[] var10002 = new Object[3 >> 1];
                        int var32 = 1;
                        var32 = 3 & 4;
                        boolean var10006 = true;
                        var10002[var32] = var23;
                        Object[] var20 = var10002;
                        ILog.error(var29, var20);
                        break label86;
                     }
                  }

                  try {
                     var11 = String.substring(String.length(), this - String.length());
                  } catch (NumberFormatException var22) {
                     String var30 = "Failed to parse counter: " + this;
                     int var34 = 3 >> 1;
                     Object[] var31 = new Object[3 >> 1];
                     int var35 = 1;
                     var35 = 3 & 4;
                     boolean var37 = true;
                     var31[var35] = var22;
                     Object[] var28 = var31;
                     ILog.error(var30, var28);
                  }
               }
            }

            if (String.equalsIgnoreCase(var13) || var4 != null) {
               var12++;
               class_5250 var25 = class_5250.method_43477(class_2561.method_10851());
               class_5250.method_10862(class_2561.method_10866());
               class_2561.method_10855();
               Iterator var24 = List.iterator();

               while (true) {
                  if (!Iterator.hasNext()) {
                     String var38 = SubscriberBase.$("hb;\u001c0b;\u001a");
                     int var10012 = 1;
                     Object[] var10010 = new Object[2];
                     var10012 = true;
                     var10012 = 3 ^ 3;
                     int var10014 = 1;
                     var10010[var10012] = class_124.field_1080;
                     var10014 = 5 >> 2;
                     var10010[5 >> 2] = var12;
                     Object[] var21 = var10010;
                     class_5250.method_27693(String.format(var38, var21));
                     EventAddChat.setChatComponent(var25);
                     List.remove((int)var1);
                     RusherHackAPI.schedule(var7::invokeRefreshTrimmedMessage);
                     break;
                  }

                  class_2561 var15 = (class_2561)Iterator.next();
                  if (var4 != null) {
                     break;
                  }

                  class_5250.method_10852(var15);
               }

               return;
            }
         }

         return;
      }
   }

   private void ColorSetting$3(String var1) {
      String var2 = var1;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         ChatUtils.print(var2);
      }
   }

   public Module_8131F5() {
      TextConfiguration var47;
      super(SubscriberBase.$("\t)<.\u001b7)*"), BlockReference.$("<2\u00038\u00182N$\u001e6\u0003w\b%\u0001:N4\u00066\u001a"), ModuleCategory.CHAT);
      this.C = new EnumSetting<>(SubscriberBase.$("\u0005(,\""), C_0578.HIDE);
      String var10004 = BlockReference.$("*2\f\"\t");
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      BooleanSetting var10002 = new BooleanSetting(var10004, Boolean.valueOf((var10005 != 0)));
      var10005 = 4 ^ 5;
      var10002.Module_B604C7 = BooleanSetting.setHidden(true ^ true);
      (new StringSetting(SubscriberBase.$("\u0004'*%&&#"), BlockReference.$(">\t9\u0001%\u000b"))).Module_F4BD25 = StringSetting.setVisibility(() -> {
         C_0578 var10001 = (C_0578)Setting.getValue();
         return C_0578.equals(C_0578.IGNORE);
      });
      var10004 = "6\u0000#\u0007$\u001e6\u0003";
      String var10025 = SubscriberBase.$("\r?++=4!(&4");
      int var10028 = 3 & 5;
      this.testCommand = new BooleanSetting(var10025, true & true);
      var10025 = BlockReference.$("(%\u00072\u00003\u001d");
      var10028 = 3 & 5;
      this.Module_9F780A = new BooleanSetting(var10025, true & true);
      String var10024 = SubscriberBase.$("\u001f/!48\":4");
      int var10027 = 4 ^ 5;
      this.EventCancellableImpl16 = new BooleanSetting(var10024, true ^ true);
      String var10023 = BlockReference.$("-8\u00035\u00079\u000b");
      int var10026 = 4 ^ 5;
      this.Ԉ = new BooleanSetting(var10023, true ^ true);
      String var10022 = SubscriberBase.$("\u0003-7</");
      boolean var68 = true;
      Integer var62 = 50;
      var10026 = 5 >> 2;
      Integer var64 = 5 >> 2;
      boolean var71 = true;
      this.ũ = new NumberSetting<>(var10022, var62, var64, 100);
      String var10021 = BlockReference.$("(%\u000b&\u001b2\u00004\u0017");
      int var60 = 3 >> 2;
      boolean var65 = true;
      this.Rusherhack$163 = new BooleanSetting(var10021, Boolean.valueOf((var60 != 0)));
      String var10020 = SubscriberBase.$("\u0005\";4) -4");
      boolean var63 = true;
      Integer var58 = 5;
      int var66 = 3 >> 1;
      Integer var61 = 3 >> 1;
      boolean var69 = true;
      this.C_03EC = new NumberSetting<>(var10020, var58, var61, 20);
      this.Ӯ = new NumberSetting<>(BlockReference.$("\u0003\u0007:\u000b"), 10L, 1L, 60L);
      String var10018 = SubscriberBase.$("\u0005$&+,$.;3");
      int var10019 = 2 & 5;
      boolean var59 = true;
      this.Ĉ = new BooleanSetting(var10018, Boolean.valueOf((var10019 != 0)));
      String var10017 = BlockReference.$("98\u001c3\u001d");
      int var56 = 4 ^ 5;
      this.X = new BooleanSetting(var10017, true ^ true);
      String var10016 = SubscriberBase.$("\u0015- -?");
      var10019 = 5 >> 2;
      this.CommandDispatcherImpl = new BooleanSetting(var10016, Boolean.valueOf((5 >> 2 != 0)));
      this.Module_77BB41 = new HashMap<>();
      this.Module_3FE478 = new Rusherhack$49();
      this.Ö = new Rusherhack$49();
      this.C_0454 = new Rusherhack$49();
      String var10008 = BlockReference.$("6\u0000#\u0007$\u001e6\u0003");
      String var8 = SubscriberBase.$("-?++=4!(&4");
      TextConfiguration.createConfiguration(var10008, var8).Rusherhack$17 = TextConfiguration.allowNewLines();
      String var14 = BlockReference.$((String)this);
      String var9 = SubscriberBase.$("0'5,%$&+,$.;3");
      TextConfiguration.createConfiguration(var14, var9).ResizeableHudElementImpl = TextConfiguration.allowNewLines();
      String var10006 = BlockReference.$("6\u0000#\u0007$\u001e6\u0003");
      String var10 = SubscriberBase.$(":\"/\"0%$&+,$.;3");
      TextConfiguration.createConfiguration(var10006, var10).ѽ = TextConfiguration.allowNewLines();
      int var16 = 5 >> 2;
      Setting[] var13 = new Setting[5 >> 2];
      boolean var17 = true;
      int var18 = 3 >> 2;
      int var10010 = 1;
      var13[var18] = this.Module_9F780A;
      Setting.addSubSettings(var13);
      int var10009 = 1;
      Setting[] var15 = new Setting[2];
      var10009 = true;
      var10009 = 3 >> 2;
      int var10011 = 1;
      var15[var10009] = this.C_03EC;
      var10011 = 5 >> 2;
      var15[5 >> 2] = this.Ӯ;
      Setting.addSubSettings(var15);
      var10010 = true;
      Setting[] var19 = new Setting[2];
      var10010 = true;
      var10010 = 3 >> 2;
      int var10012 = 1;
      var19[var10010] = this.X;
      var10012 = 3 >> 1;
      var19[3 >> 1] = this.CommandDispatcherImpl;
      Setting.addSubSettings(var19);
      Module_A8CD24.i();
      BooleanSetting var22 = this.Ԉ;
      var10012 = 3 >> 1;
      Setting[] var26 = new Setting[3 >> 1];
      int var32 = 1;
      var32 = 2 & 5;
      boolean var10014 = true;
      var26[var32] = this.ũ;
      Setting.addSubSettings(var26);
      BooleanSetting var3 = var22;
      int var34 = 1;
      Setting[] var27 = new Setting[8];
      var34 = true;
      var34 = 3 >> 2;
      boolean var39 = true;
      var27[var34] = this.C;
      int var40 = 2 ^ 3;
      var27[2 ^ 3] = this.Module_B604C7;
      boolean var41 = true;
      var27[2] = this.Module_F4BD25;
      boolean var42 = true;
      var27[3] = this.testCommand;
      boolean var43 = true;
      var27[4] = this.EventCancellableImpl16;
      boolean var44 = true;
      var27[5] = this.Ԉ;
      boolean var45 = true;
      var27[6] = this.Rusherhack$163;
      boolean var46 = true;
      var27[7] = this.Ĉ;
      Module.registerSettings(var27);
      int var10013 = 1;
      String[] var29 = new String[4];
      var10013 = true;
      var10013 = 3 ^ 3;
      int var10015 = 1;
      var29[var10013] = BlockReference.$("\u001d\u0001?\u0000e^gZf^");
      var10015 = 3 >> 1;
      var29[3 >> 1] = SubscriberBase.$("\u0015=4 \":\u0005x\u0013");
      boolean var49 = true;
      var29[2] = BlockReference.$("\u001b\u0001;<>:\u0003\u000b\u0005,8\u001a");
      var49 = true;
      var29[3] = SubscriberBase.$("20v");
      List.addAll(Arrays.asList(var29));
      Configuration.getFile();
      var47 = File.exists();
      label39:
      if (var3 == null) {
         if (var47 != false) {
            var47 = this.ResizeableHudElementImpl;
            Configuration.getFile();
            boolean var51 = File.exists();
            if (var3 != null) {
               break label39;
            }

            label33:
            if (var51) {
               Configuration.getFile();
               boolean var53 = File.exists();
               if (var3 == null) {
                  if (!var53) {
                     break label33;
                  }

                  boolean var54 = false;
               }

               boolean var57 = true;
               break label39;
            }
         }

         var47 = true;
         boolean var52 = true;
      }

      ω((boolean)var47);
   }

   private static Exception a(Exception var0) {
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
