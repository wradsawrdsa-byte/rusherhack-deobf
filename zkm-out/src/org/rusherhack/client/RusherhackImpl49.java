package org.rusherhack.client;

import com.google.common.io.Files;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.tutorial.TutorialSteps;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.isPushedByFluid;
import org.rusherhack.client.impl.method_00C1;
import org.rusherhack.client.impl.ConfigManagerImpl;
import org.rusherhack.client.impl.BindManagerBaseImpl;
import org.rusherhack.client.impl.Module_653C6C;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.member_01BC;
import org.rusherhack.client.impl.RusherhackImpl10;
import org.rusherhack.client.impl.member_01F1;
import org.rusherhack.client.impl.member_021C;
import org.rusherhack.client.impl.C_023F;
import org.rusherhack.client.impl.RusherhackImpl19;
import org.rusherhack.client.impl.FeatureManagerImpl;
import org.rusherhack.client.impl.NotificationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl13;
import org.rusherhack.client.impl.C_04A0;
import org.rusherhack.client.impl.member_04F8;
import org.rusherhack.client.impl.HudManagerImpl;
import org.rusherhack.client.impl.method_0537;
import org.rusherhack.client.impl.render.GlobalsImpl13;
import org.rusherhack.client.impl.render.RenderImpl5;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalResources;
import oshi.SystemInfo;

public final class RusherhackImpl49 {
   public static final long ListView$3;
   private final method_00C1 C_0104;
   private static final File Rusherhack$68;
   private final NotificationManagerImpl C_03EC;
   private final RusherhackImpl19 member_039E;
   public static final boolean member_0554;
   private final member_021C member_0256;
   private final member_01BC field_047A;
   private final Rusherhack$125 member_011A;
   private final JsonConfiguration member_0423;
   public static final SystemInfo member_0105;
   private final C_04A0 member_0420;
   private final BindManagerBaseImpl member_00FD;
   private final member_04F8 C_0578;
   public static RusherhackImpl49 EventCancellable$4;
   private final GlobalsImpl5 member_0216;
   private final ConfigManagerImpl Render$4;
   private final member_01F1 Rusherhack$54;
   public static final boolean member_056E;
   private final HudManagerImpl Module_53B461;
   public static final EventBus field_054E;
   public static final boolean member_01B3;
   private final FeatureManagerImpl ResizeableHudElementImpl;
   public static final File member_02E0;
   private final org.rusherhack.client.impl.RotationManagerImpl GlobalsImpl6;
   private final RusherhackImpl38 Rusherhack$119;
   private final RusherhackImpl10 C_0584;
   private final method_0537 w;
   private final FieldRegistryImpl member_00CF;
   public static final Path Module_6562B6;
   public static final Logger Module_E56D34;
   private static final G member_010D;
   private static final Map d;

   public static void RenderImpl8() {
      int[] var2 = RusherhackImpl15.AutoEat();
      if (var2 == null) {
         if (EventCancellable$4 != null) {
            keyCodec();
            EventCancellable$4 = null;
         }

         EventCancellable$4 = new RusherhackImpl49();
      }

      member_0106();
   }

   public method_0537 member_01FE() {
      return this.w;
   }

   public RusherhackImpl19 Module_8EDE0D() {
      return this.member_039E;
   }

   public member_021C TextHudElementImpl9() {
      return this.member_0256;
   }

   public FeatureManagerImpl member_016A() {
      return this.ResizeableHudElementImpl;
   }

   public Rusherhack$125 member_0130() {
      return this.member_011A;
   }

   public BindManagerBaseImpl Module_A8B988() {
      return this.member_00FD;
   }

   public NotificationManagerImpl Rusherhack$138() {
      return this.C_03EC;
   }

   public member_04F8 member_00FC() {
      return this.C_0578;
   }

   public RusherhackImpl38 C_0450() {
      return this.Rusherhack$119;
   }

   public org.rusherhack.client.impl.RotationManagerImpl member_0410() {
      return this.GlobalsImpl6;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private RusherhackImpl49() {
      File var10010;
      label102: {
         Logger var3;
         RusherhackImpl49 var5;
         label97: {
            var5 = this;
            super();
            var5.member_011A = new Rusherhack$125();
            var5.member_0423 = new JsonConfiguration(Rusherhack$68);
            RusherhackImpl15.AutoEat();
            Logger var10001 = Module_E56D34;
            Logger.info("Initializing rusherhack " + Rusherhack$74.member_00FE);
            var3 = var10001;
            if (var3 == null) {
               if (!File.exists()) {
                  if (File.mkdirs()) {
                     Logger.debug("Created path successfully: " + File.getAbsolutePath());
                     if (var3 == null) {
                        break label97;
                     }
                  }

                  Logger.error("Failed to create path at: " + File.getAbsolutePath());
                  if (var3 == null) {
                     break label97;
                  }
               }

               try {
                  ;
               } catch (Exception var18) {
                  String var21 = PlayerInput.$(
                     "{\u0014T\u0019X\u0011\u001d\u0001RUP\u001cZ\u0007\\\u0001XUQ\u0010Z\u0014^\f\u001d\u0007H\u0006U\u0010O\u001d\\\u0016VU^\u001aS\u0013T\u0012N"
                  );
                  int var10004 = 2 ^ 3;
                  Object[] var10002 = new Object[2 ^ 3];
                  int var25 = 1;
                  var25 = 5 >> 3;
                  boolean var10006 = true;
                  var10002[var25] = var18;
                  Object[] var15 = var10002;
                  ILog.error(var21, var15);
                  break label97;
               }
            }

            try {
               File[] var4;
               int var24 = (var4 = File.listFiles()).length;
               if (var3 != null) {
                  break label102;
               }

               if (var24 > 0) {
                  boolean var10003 = File.exists();
                  if (var3 != null) {
                     break label102;
                  }

                  if (!var10003) {
                     File[] var32;
                     label81: {
                        label104: {
                           var19 = new File(member_02E0, PlayerInput.$("\u0019X\u0012\\\u0016D"));
                           File var30 = File.exists();
                           if (var3 == null) {
                              if (var30 != false) {
                                 break label104;
                              }

                              var30 = var19;
                              File.mkdirs();
                           }

                           if (var30 != false) {
                              Logger.debug("Created legacy folder successfully: " + File.getAbsolutePath());
                              var32 = var4;
                              break label81;
                           }

                           Logger.error("Failed to create legacy folder at: " + File.getAbsolutePath());
                        }

                        var32 = var4;
                     }

                     File[] var6 = var32;
                     int var7 = var6.length;
                     File var33 = 3 >> 2;
                     boolean var10008 = true;
                     File var8 = var33;

                     while (var33 < var7) {
                        File var9 = var6[var8];
                        File var10007 = new File();
                        var33 = var9;
                        var10010 = var9;
                        var8++;
                        this(var9, File.getName());
                        File var14 = var10007;
                        Files.move(var10007, var14);
                        if (var3 != null) {
                           break label102;
                        }
                     }

                     Logger.info(RusherhackImpl15.Rusherhack$125("xtRoTiPy\u0015qPzT~L=Vr[{\\zF=Ar\u0015qPzT~L=SrYyPo"));
                  }
               }
            } catch (Exception var17) {
               String var22 = PlayerInput.$(
                  "{\u0014T\u0019X\u0011\u001d\u0001RUP\u001cZ\u0007\\\u0001XUQ\u0010Z\u0014^\f\u001d\u0007H\u0006U\u0010O\u001d\\\u0016VU^\u001aS\u0013T\u0012N"
               );
               int var27 = 2 ^ 3;
               Object[] var23 = new Object[2 ^ 3];
               int var28 = 1;
               var28 = 5 >> 3;
               boolean var31 = true;
               var23[var28] = var17;
               Object[] var20 = var23;
               ILog.error(var22, var20);
            }
         }

         LocalResources.install();
         RenderImpl5.C_03B5();
         RusherhackImpl37.Module_E42AA4();
         G.member_0188(var5);
         JsonConfiguration var10041 = var5.member_0423;
         JsonConfiguration.read(var5.member_011A);
         var10041.member_0256 = new member_021C();
         EventCancellable$4 = var5;
         ModuleCategory.initializeCategories();
         var5.Render$4 = new ConfigManagerImpl();
         EventCancellable$4 = var5;
         var5.member_00CF = new FieldRegistryImpl();
         EventCancellable$4 = var5;
         var5.member_00FD = new BindManagerBaseImpl();
         EventCancellable$4 = var5;
         var5.member_0216 = new GlobalsImpl5();
         EventCancellable$4 = var5;
         var5.C_03EC = new NotificationManagerImpl();
         EventCancellable$4 = var5;
         var5.GlobalsImpl6 = new org.rusherhack.client.impl.RotationManagerImpl();
         EventCancellable$4 = var5;
         var5.ResizeableHudElementImpl = new FeatureManagerImpl(var5.member_011A.JsonSerializableImpl);
         EventCancellable$4 = var5;
         var5.member_0420 = new C_04A0();
         EventCancellable$4 = var5;
         var5.C_0104 = new method_00C1();
         EventCancellable$4 = var5;
         var5.C_0578 = new member_04F8();
         EventCancellable$4 = var5;
         var5.Module_53B461 = new HudManagerImpl();
         EventCancellable$4 = var5;
         var5.field_047A = new member_01BC();
         EventCancellable$4 = var5;
         var5.w = new method_0537();
         EventCancellable$4 = var5;
         var5.Rusherhack$119 = new RusherhackImpl38();
         EventCancellable$4 = var5;
         var5.C_0584 = new RusherhackImpl10();
         EventCancellable$4 = var5;
         var5.Rusherhack$54 = new member_01F1();
         EventCancellable$4 = var5;
         var5.member_039E = new RusherhackImpl19();
         EventCancellable$4 = var5;
         boolean var34 = true;
         Configuration.setLoadPriority(100);
         Rusherhack$125 var16 = var5.member_011A;
         ConfigManagerImpl.registerConfig(var5.member_0423, var16);
         ConfigManagerImpl.reloadConfig(var5.member_0423);
         EventBus.subscribe(C_023F.field_0463);
         EventBus.subscribe(GlobalsImpl.C_0573);
         EventBus.subscribe(PlayerUtils.class);
         EventBus.subscribe(GlobalsImpl13.class);
         RenderImpl7.RusherhackImpl49 = new RenderImpl7();
         if (var3 != null) {
            return;
         }

         var10010 = member_01B3;
      }

      if (var10010 != false) {
         EventBus.subscribe(RusherhackImpl44.C_02C1);
      }

      RusherhackImpl19.C_03B5();
   }

   public HudManagerImpl C_00DC() {
      return this.Module_53B461;
   }

   public member_01F1 method_0119() {
      return this.Rusherhack$54;
   }

   public GlobalsImpl5 C_0234() {
      return this.member_0216;
   }

   public member_01BC member_04D6() {
      return this.field_047A;
   }

   static {
      String var10001;
      label44: {
         String[] var10000 = new String[3];
         d = new HashMap(13);
         EventCancellable$4 = null;
         ListView$3 = System.currentTimeMillis();
         String var10002 = PlayerInput.$("O\u0000N\u001dX\u0007U\u0014^\u001e\u0013\u0005\\\u0001U");
         String var28 = "rusherhack";
         member_02E0 = new File(System.getProperty(var10002, var28));
         String var34 = "42b17c3c";
         if (!String.isEmpty()) {
            var10001 = System.getProperty(RusherhackImpl15.Rusherhack$125("wTkT3VqTnF3E|Au"));
            if (!String.contains(PlayerInput.$("T\u0011X\u0014b\u0007I[W\u0014O"))) {
               boolean var38 = false;
               boolean var10004 = true;
               break label44;
            }
         }

         var10001 = true;
         boolean var10003 = true;
      }

      member_056E = (boolean)var10001;
      field_054E = new EventBus();
      new File(member_02E0, RusherhackImpl15.Rusherhack$125("YrRn"));
      Module_6562B6 = File.toPath();
      Module_E56D34 = new LoggerImpl(PlayerInput.$("'H\u0006U\u0010O=\\\u0016V"), null, Module_6562B6);
      member_010D = new G();
      member_0105 = new SystemInfo();

      try {
         Class<RusherHackAPI> var40 = RusherHackAPI.class;
         Field var22 = Class.getDeclaredField("İ");
         int var44 = 3 >> 2;
         int var10010 = 2 ^ 3;
         Field.setAccessible(true ^ true);
         Field.set(var22, member_010D);
         boolean var10008 = true;
         Field.setAccessible(null);
      } catch (IllegalAccessException | NoSuchFieldException var32) {
         var10001 = RusherhackImpl15.Rusherhack$125("s|\\qPy\u0015iZ=\\s\\i\\|YtOx\u0015\\eT\u000f=");
         int var46 = 5 >> 2;
         Object[] var39 = new Object[5 >> 2];
         int var47 = 1;
         var47 = 3 ^ 3;
         boolean var10006 = true;
         var39[var47] = var32;
         Object[] var29 = var39;
         ILog.warn(var10001, var29);
      }

      int var33;
      try {
         if (Class.forName(isPushedByFluid.keyCodec(PlayerInput.$("_\u0014O\u001cI\u001aS\u0010\u0013\u0014M\u001c\u0013\u0000I\u001cQ\u0006\u00137X\u0001I\u0010O7Q\u001a^\u001em\u001aN"))) != null) {
            var33 = 3 & 5;
            RusherhackImpl44.C_02C1 = new RusherhackImpl13();
         } else {
            boolean var45 = true;
            var33 = 0;
         }
      } catch (ClassNotFoundException var31) {
         int var35 = 3 ^ 3;
         boolean var41 = true;
         var33 = var35;
      }

      member_01B3 = (var33 != 0);

      int var23;
      try {
         if (Class.forName(isPushedByFluid.keyCodec(RusherhackImpl15.Rusherhack$125("sPi\u001b~T{Sx\\sPpV3XrQn\u001bnZy\\hX3Tm\\3CxGiPe\u001b\u007f@{SxG3cxGiPewhS{Pobo\\iPo"))) != null) {
            var23 = 3 >> 1;
         } else {
            boolean var43 = true;
            var23 = 0;
         }
      } catch (ClassNotFoundException var30) {
         int var36 = 5 >> 3;
         boolean var42 = true;
         var23 = var36;
      }

      member_0554 = (var23 != 0);
      Rusherhack$68 = new File("rusherhack", PlayerInput.$("T\u001bI\u0010O\u001b\\\u0019\u0013\u001fN\u001aS"));
   }

   public void keyCodec() {
      EventQuit var10001 = new EventQuit(EventQuit$Reason.GAME_QUIT);
      Stage var8 = Stage.POST;
      EventBus.post(var10001, var8);
      RusherhackImpl15.AutoEat();
      EventRusherHack$Unload var10003 = new EventRusherHack$Unload();
      Stage var9 = Stage.ON;
      EventBus.post(var10003, var9);
      ConfigManagerImpl.save();
      EventRusherHack$Unload var10004 = new EventRusherHack$Unload();
      Stage var10 = Stage.POST;
      EventBus.post(var10004, var10);
      EventBus.clear();
      Logger.info(RusherhackImpl15.Rusherhack$125("ghFuPo}|Vv\u0015NArEmPy"));
   }

   public FieldRegistryImpl member_0194() {
      return this.member_00CF;
   }

   public RusherhackImpl10 method_021F() {
      return this.C_0584;
   }

   public C_04A0 method_0537() {
      return this.member_0420;
   }

   public ConfigManagerImpl Module_1ECB3E() {
      return this.Render$4;
   }

   public void member_0106() {
      int[] var3;
      label64: {
         Logger.info("rusherhack " + Rusherhack$74.member_00FE + " finished loading.");
         EventBus.post(new EventRusherHack$PostInit());
         int[] var10002 = RusherhackImpl15.AutoEat();
         KeyMapping var4 = Globals.mc.options.keySocialInteractions;
         var3 = var10002;
         member_016A();
         ToggleableModule var12 = FeatureManagerImpl.member_024E(Module_653C6C.class);
         Module_A8B988();
         BindManagerBase.getBindRegistry();
         Object var6;
         Object var10007 = var6 = Object2ObjectMap.get(var12);
         if (var3 == null) {
            if (!(var10007 instanceof GLFWKey)) {
               break label64;
            }

            var10007 = var6;
         }

         GLFWKey var13;
         var10007 = (var13 = (GLFWKey)var10007) instanceof KeyboardKey;
         if (var3 == null) {
            if (var10007 == 0) {
               break label64;
            }

            var10007 = var13;
            GLFWKey.getKeyCode();
         }

         label65: {
            if (var3 == null) {
               boolean var10010 = true;
               if (var10007 != 80) {
                  break label64;
               }

               var10007 = var4;
               if (var3 != null) {
                  break label65;
               }

               KeyMapping.matches(GLFWKey.toKeyEvent());
            }

            if (var10007 == 0) {
               break label64;
            }
         }

         KeyMapping.setKey(InputConstants.UNKNOWN);
      }

      TutorialSteps var11 = TutorialSteps.NONE;
      Globals.mc.options.tutorialStep = var11;
      if (var3 != null) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }
   }

   private static Exception keyCodec(Exception var0) {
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
