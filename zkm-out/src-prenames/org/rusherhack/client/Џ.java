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
import org.rusherhack.client.impl.û;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.ƀ;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.Ƽ;
import org.rusherhack.client.impl.ǘ;
import org.rusherhack.client.impl.Ǳ;
import org.rusherhack.client.impl.Ȝ;
import org.rusherhack.client.impl.ȿ;
import org.rusherhack.client.impl.ɠ;
import org.rusherhack.client.impl.ʁ;
import org.rusherhack.client.impl.ʫ;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.client.impl.υ;
import org.rusherhack.client.impl.э;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.Ӹ;
import org.rusherhack.client.impl.ԧ;
import org.rusherhack.client.impl.Է;
import org.rusherhack.client.impl.render.Į;
import org.rusherhack.client.impl.render.Ƭ;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalResources;
import oshi.SystemInfo;

public final class џ {
   public static final long ӣ;
   private final Á Ą;
   private static final File Ù;
   private final ʫ Ϭ;
   private final ɠ Ξ;
   public static final boolean Ք;
   private final Ȝ ɖ;
   private final Ƽ Ѻ;
   private final ˤ Ě;
   private final JsonConfiguration У;
   public static final SystemInfo ą;
   private final Ҡ Р;
   private final Ā ý;
   private final Ӹ ո;
   public static џ π;
   private final Ĺ Ȗ;
   private final û ǿ;
   private final Ǳ ϼ;
   public static final boolean ծ;
   private final ԧ ҟ;
   public static final EventBus Վ;
   public static final boolean Ƴ;
   private final ʁ Ī;
   public static final File ˠ;
   private final org.rusherhack.client.impl.Ŕ γ;
   private final Ω ԛ;
   private final ǘ ք;
   private final Է w;
   private final ƨ Ï;
   public static final Path Č;
   public static final Logger Ԥ;
   private static final G č;
   private static final Map d;

   public static void Ѫ() {
      int[] var2 = τ.Ș();
      if (var2 == null) {
         if (π != null) {
            a();
            π = null;
         }

         π = new џ();
      }

      Ć();
   }

   public Է Ǿ() {
      return this.w;
   }

   public ɠ ҁ() {
      return this.Ξ;
   }

   public Ȝ Ĥ() {
      return this.ɖ;
   }

   public ʁ Ū() {
      return this.Ī;
   }

   public ˤ İ() {
      return this.Ě;
   }

   public Ā ӡ() {
      return this.ý;
   }

   public ʫ Ֆ() {
      return this.Ϭ;
   }

   public Ӹ ü() {
      return this.ո;
   }

   public Ω ѐ() {
      return this.ԛ;
   }

   public org.rusherhack.client.impl.Ŕ А() {
      return this.γ;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private џ() {
      File var10010;
      label102: {
         Logger var3;
         џ var5;
         label97: {
            var5 = this;
            super();
            var5.Ě = new ˤ();
            var5.У = new JsonConfiguration(Ù);
            τ.Ș();
            Logger var10001 = Ԥ;
            Logger.info("Initializing rusherhack " + љ.þ);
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

                     Logger.info(τ.ˤ("xtRoTiPy\u0015qPzT~L=Vr[{\\zF=Ar\u0015qPzT~L=SrYyPo"));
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
         Ƭ.ε();
         Ĩ.ʜ();
         G.ƈ(var5);
         JsonConfiguration var10041 = var5.У;
         JsonConfiguration.read(var5.Ě);
         var10041.ɖ = new Ȝ();
         π = var5;
         ModuleCategory.initializeCategories();
         var5.ǿ = new û();
         π = var5;
         var5.Ï = new ƨ();
         π = var5;
         var5.ý = new Ā();
         π = var5;
         var5.Ȗ = new Ĺ();
         π = var5;
         var5.Ϭ = new ʫ();
         π = var5;
         var5.γ = new org.rusherhack.client.impl.Ŕ();
         π = var5;
         var5.Ī = new ʁ(var5.Ě.Ѽ);
         π = var5;
         var5.Р = new Ҡ();
         π = var5;
         var5.Ą = new Á();
         π = var5;
         var5.ո = new Ӹ();
         π = var5;
         var5.ҟ = new ԧ();
         π = var5;
         var5.Ѻ = new Ƽ();
         π = var5;
         var5.w = new Է();
         π = var5;
         var5.ԛ = new Ω();
         π = var5;
         var5.ք = new ǘ();
         π = var5;
         var5.ϼ = new Ǳ();
         π = var5;
         var5.Ξ = new ɠ();
         π = var5;
         boolean var34 = true;
         Configuration.setLoadPriority(100);
         ˤ var16 = var5.Ě;
         û.registerConfig(var5.У, var16);
         û.reloadConfig(var5.У);
         EventBus.subscribe(ȿ.ѣ);
         EventBus.subscribe(Ȓ.ճ);
         EventBus.subscribe(PlayerUtils.class);
         EventBus.subscribe(Į.class);
         ɭ.џ = new ɭ();
         if (var3 != null) {
            return;
         }

         var10010 = Ƴ;
      }

      if (var10010 != false) {
         EventBus.subscribe(υ.ˁ);
      }

      ɠ.ε();
   }

   public ԧ Ü() {
      return this.ҟ;
   }

   public Ǳ ę() {
      return this.ϼ;
   }

   public Ĺ ȴ() {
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
         π = null;
         ӣ = System.currentTimeMillis();
         String var10002 = PlayerInput.$("O\u0000N\u001dX\u0007U\u0014^\u001e\u0013\u0005\\\u0001U");
         String var28 = "rusherhack";
         ˠ = new File(System.getProperty(var10002, var28));
         String var34 = "42b17c3c";
         if (!String.isEmpty()) {
            var10001 = System.getProperty(τ.ˤ("wTkT3VqTnF3E|Au"));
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
      new File(ˠ, τ.ˤ("YrRn"));
      Č = File.toPath();
      Ԥ = new Ç(PlayerInput.$("'H\u0006U\u0010O=\\\u0016V"), null, Č);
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
         var10001 = τ.ˤ("s|\\qPy\u0015iZ=\\s\\i\\|YtOx\u0015\\eT\u000f=");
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
            υ.ˁ = new э();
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
         if (Class.forName(db.a(τ.ˤ("sPi\u001b~T{Sx\\sPpV3XrQn\u001bnZy\\hX3Tm\\3CxGiPe\u001b\u007f@{SxG3cxGiPewhS{Pobo\\iPo"))) != null) {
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
      Ù = new File("rusherhack", PlayerInput.$("T\u001bI\u0010O\u001b\\\u0019\u0013\u001fN\u001aS"));
   }

   public void a() {
      EventQuit var10001 = new EventQuit(EventQuit$Reason.GAME_QUIT);
      Stage var8 = Stage.POST;
      EventBus.post(var10001, var8);
      τ.Ș();
      EventRusherHack$Unload var10003 = new EventRusherHack$Unload();
      Stage var9 = Stage.ON;
      EventBus.post(var10003, var9);
      û.save();
      EventRusherHack$Unload var10004 = new EventRusherHack$Unload();
      Stage var10 = Stage.POST;
      EventBus.post(var10004, var10);
      EventBus.clear();
      Logger.info(τ.ˤ("ghFuPo}|Vv\u0015NArEmPy"));
   }

   public ƨ Ɣ() {
      return this.Ï;
   }

   public ǘ ȟ() {
      return this.ք;
   }

   public Ҡ Է() {
      return this.Р;
   }

   public û ʬ() {
      return this.ǿ;
   }

   public void Ć() {
      int[] var3;
      label64: {
         Logger.info("rusherhack " + љ.þ + " finished loading.");
         EventBus.post(new EventRusherHack$PostInit());
         int[] var10002 = τ.Ș();
         class_304 var4 = Globals.mc.field_1690.field_26845;
         var3 = var10002;
         Ū();
         ToggleableModule var12 = ʁ.Ɏ(ƀ.class);
         ӡ();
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
         Setting.Ǭ(!Setting.ϓ());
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
