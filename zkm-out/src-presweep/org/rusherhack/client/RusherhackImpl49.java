package org.rusherhack.client;

import com.google.common.io.Files;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1157;
import net.minecraft.class_304;
import net.minecraft.class_3675;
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
import org.rusherhack.client.impl.db;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.ConfigManagerImpl;
import org.rusherhack.client.impl.BindManagerBaseImpl;
import org.rusherhack.client.impl.Module_653C6C;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.Ƽ;
import org.rusherhack.client.impl.RusherhackImpl10;
import org.rusherhack.client.impl.Ǳ;
import org.rusherhack.client.impl.Ȝ;
import org.rusherhack.client.impl.C_023F;
import org.rusherhack.client.impl.RusherhackImpl19;
import org.rusherhack.client.impl.FeatureManagerImpl;
import org.rusherhack.client.impl.NotificationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl13;
import org.rusherhack.client.impl.C_04A0;
import org.rusherhack.client.impl.Ӹ;
import org.rusherhack.client.impl.HudManagerImpl;
import org.rusherhack.client.impl.Է;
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
   private final Á C_0104;
   private static final File Rusherhack$68;
   private final NotificationManagerImpl C_03EC;
   private final RusherhackImpl19 Ξ;
   public static final boolean Ք;
   private final Ȝ ɖ;
   private final Ƽ Ѻ;
   private final Rusherhack$125 Ě;
   private final JsonConfiguration У;
   public static final SystemInfo ą;
   private final C_04A0 Р;
   private final BindManagerBaseImpl ý;
   private final Ӹ C_0578;
   public static RusherhackImpl49 EventCancellable$4;
   private final GlobalsImpl5 Ȗ;
   private final ConfigManagerImpl Render$4;
   private final Ǳ Rusherhack$54;
   public static final boolean ծ;
   private final HudManagerImpl Module_53B461;
   public static final EventBus Վ;
   public static final boolean Ƴ;
   private final FeatureManagerImpl ResizeableHudElementImpl;
   public static final File ˠ;
   private final org.rusherhack.client.impl.RotationManagerImpl GlobalsImpl6;
   private final RusherhackImpl38 Rusherhack$119;
   private final RusherhackImpl10 C_0584;
   private final Է w;
   private final FieldRegistryImpl Ï;
   public static final Path Module_6562B6;
   public static final Logger Module_E56D34;
   private static final G č;
   private static final Map d;

   public static void RenderImpl8() {
      int[] var2 = RusherhackImpl15.AutoEat();
      if (var2 == null) {
         if (EventCancellable$4 != null) {
            a();
            EventCancellable$4 = null;
         }

         EventCancellable$4 = new RusherhackImpl49();
      }

      Ć();
   }

   public Է Ǿ() {
      return this.w;
   }

   public RusherhackImpl19 Module_8EDE0D() {
      return this.Ξ;
   }

   public Ȝ TextHudElementImpl9() {
      return this.ɖ;
   }

   public FeatureManagerImpl Ū() {
      return this.ResizeableHudElementImpl;
   }

   public Rusherhack$125 İ() {
      return this.Ě;
   }

   public BindManagerBaseImpl Module_A8B988() {
      return this.ý;
   }

   public NotificationManagerImpl Rusherhack$138() {
      return this.C_03EC;
   }

   public Ӹ ü() {
      return this.C_0578;
   }

   public RusherhackImpl38 ѐ() {
      return this.Rusherhack$119;
   }

   public org.rusherhack.client.impl.RotationManagerImpl А() {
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
            var5.Ě = new Rusherhack$125();
            var5.У = new JsonConfiguration(Rusherhack$68);
            RusherhackImpl15.AutoEat();
            Logger var10001 = Module_E56D34;
            Logger.info("Initializing rusherhack " + Rusherhack$74.þ);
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
                           var19 = new File(ˠ, PlayerInput.$("\u0019X\u0012\\\u0016D"));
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
         G.ƈ(var5);
         JsonConfiguration var10041 = var5.У;
         JsonConfiguration.read(var5.Ě);
         var10041.ɖ = new Ȝ();
         EventCancellable$4 = var5;
         ModuleCategory.initializeCategories();
         var5.Render$4 = new ConfigManagerImpl();
         EventCancellable$4 = var5;
         var5.Ï = new FieldRegistryImpl();
         EventCancellable$4 = var5;
         var5.ý = new BindManagerBaseImpl();
         EventCancellable$4 = var5;
         var5.Ȗ = new GlobalsImpl5();
         EventCancellable$4 = var5;
         var5.C_03EC = new NotificationManagerImpl();
         EventCancellable$4 = var5;
         var5.GlobalsImpl6 = new org.rusherhack.client.impl.RotationManagerImpl();
         EventCancellable$4 = var5;
         var5.ResizeableHudElementImpl = new FeatureManagerImpl(var5.Ě.JsonSerializableImpl);
         EventCancellable$4 = var5;
         var5.Р = new C_04A0();
         EventCancellable$4 = var5;
         var5.C_0104 = new Á();
         EventCancellable$4 = var5;
         var5.C_0578 = new Ӹ();
         EventCancellable$4 = var5;
         var5.Module_53B461 = new HudManagerImpl();
         EventCancellable$4 = var5;
         var5.Ѻ = new Ƽ();
         EventCancellable$4 = var5;
         var5.w = new Է();
         EventCancellable$4 = var5;
         var5.Rusherhack$119 = new RusherhackImpl38();
         EventCancellable$4 = var5;
         var5.C_0584 = new RusherhackImpl10();
         EventCancellable$4 = var5;
         var5.Rusherhack$54 = new Ǳ();
         EventCancellable$4 = var5;
         var5.Ξ = new RusherhackImpl19();
         EventCancellable$4 = var5;
         boolean var34 = true;
         Configuration.setLoadPriority(100);
         Rusherhack$125 var16 = var5.Ě;
         ConfigManagerImpl.registerConfig(var5.У, var16);
         ConfigManagerImpl.reloadConfig(var5.У);
         EventBus.subscribe(C_023F.ѣ);
         EventBus.subscribe(GlobalsImpl.C_0573);
         EventBus.subscribe(PlayerUtils.class);
         EventBus.subscribe(GlobalsImpl13.class);
         RenderImpl7.RusherhackImpl49 = new RenderImpl7();
         if (var3 != null) {
            return;
         }

         var10010 = Ƴ;
      }

      if (var10010 != false) {
         EventBus.subscribe(RusherhackImpl44.C_02C1);
      }

      RusherhackImpl19.C_03B5();
   }

   public HudManagerImpl C_00DC() {
      return this.Module_53B461;
   }

   public Ǳ ę() {
      return this.Rusherhack$54;
   }

   public GlobalsImpl5 C_0234() {
      return this.Ȗ;
   }

   public Ƽ Ӗ() {
      return this.Ѻ;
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
         ˠ = new File(System.getProperty(var10002, var28));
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

      ծ = (boolean)var10001;
      Վ = new EventBus();
      new File(ˠ, RusherhackImpl15.Rusherhack$125("YrRn"));
      Module_6562B6 = File.toPath();
      Module_E56D34 = new LoggerImpl(PlayerInput.$("'H\u0006U\u0010O=\\\u0016V"), null, Module_6562B6);
      č = new G();
      ą = new SystemInfo();

      try {
         Class<RusherHackAPI> var40 = RusherHackAPI.class;
         Field var22 = Class.getDeclaredField("İ");
         int var44 = 3 >> 2;
         int var10010 = 2 ^ 3;
         Field.setAccessible(true ^ true);
         Field.set(var22, č);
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
         if (Class.forName(db.a(PlayerInput.$("_\u0014O\u001cI\u001aS\u0010\u0013\u0014M\u001c\u0013\u0000I\u001cQ\u0006\u00137X\u0001I\u0010O7Q\u001a^\u001em\u001aN"))) != null) {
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

      Ƴ = (var33 != 0);

      int var23;
      try {
         if (Class.forName(db.a(RusherhackImpl15.Rusherhack$125("sPi\u001b~T{Sx\\sPpV3XrQn\u001bnZy\\hX3Tm\\3CxGiPe\u001b\u007f@{SxG3cxGiPewhS{Pobo\\iPo"))) != null) {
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

      Ք = (var23 != 0);
      Rusherhack$68 = new File("rusherhack", PlayerInput.$("T\u001bI\u0010O\u001b\\\u0019\u0013\u001fN\u001aS"));
   }

   public void a() {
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

   public FieldRegistryImpl Ɣ() {
      return this.Ï;
   }

   public RusherhackImpl10 ȟ() {
      return this.C_0584;
   }

   public C_04A0 Է() {
      return this.Р;
   }

   public ConfigManagerImpl Module_1ECB3E() {
      return this.Render$4;
   }

   public void Ć() {
      int[] var3;
      label64: {
         Logger.info("rusherhack " + Rusherhack$74.þ + " finished loading.");
         EventBus.post(new EventRusherHack$PostInit());
         int[] var10002 = RusherhackImpl15.AutoEat();
         class_304 var4 = Globals.mc.field_1690.field_26845;
         var3 = var10002;
         Ū();
         ToggleableModule var12 = FeatureManagerImpl.Ɏ(Module_653C6C.class);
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

               class_304.method_1417(GLFWKey.toKeyEvent());
            }

            if (var10007 == 0) {
               break label64;
            }
         }

         class_304.method_1422(class_3675.field_16237);
      }

      class_1157 var11 = class_1157.field_5653;
      Globals.mc.field_1690.field_1875 = var11;
      if (var3 != null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }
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
