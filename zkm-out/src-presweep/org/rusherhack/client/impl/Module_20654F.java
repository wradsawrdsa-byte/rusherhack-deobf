package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1657;
import net.minecraft.class_1934;
import net.minecraft.class_2338;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2661;
import net.minecraft.class_2749;
import net.minecraft.class_2868;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_419;
import net.minecraft.class_424;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_20654F extends ToggleableModule {
   private final BooleanSetting ѽ;
   private final BooleanSetting Ք;
   private final BooleanSetting Rusherhack$144;
   private final NumberSetting<Float> G;
   private final BooleanSetting C_016B;
   public final BooleanSetting Ҝ;
   private final BooleanSetting ˢ;
   private final NumberSetting<Integer> e;
   private final NumberSetting<Float> Module_03EAC8;
   private double TextHudElementImpl16;
   private final BooleanSetting à;
   public final BooleanSetting Ӻ;
   private final BooleanSetting C_028F;
   private final NumberSetting<Integer> П;
   private final BooleanSetting ʲ;
   private final BooleanSetting C_00F5;
   private final BooleanSetting ϛ;
   public double a;
   private final BooleanSetting Rusherhack$98;
   private final BooleanSetting NumberSetting$2;
   public final BooleanSetting Ѭ;
   private final NumberSetting<Integer> ѣ;
   private final BooleanSetting C_0234;
   public static Module_20654F RusherhackImpl25;
   private final NumberSetting<Integer> И;
   private final NumberSetting<Integer> Rusherhack$134;
   private String Rusherhack$128;
   private final NumberSetting<Float> ա;
   public final BooleanSetting ListHudElement$ListItem$4;
   private final SimpleDateFormat Module_45F40C;
   private final BooleanSetting C_03CE;
   private final C_0207 Rusherhack$123;
   private final BooleanSetting Ш;
   public double Module_F69270;
   private final BooleanSetting C_038C;
   public final BooleanSetting C;
   private final BooleanSetting Rusherhack$133;
   private final DecimalFormat Û;
   public final BooleanSetting Rusherhack$17;
   public boolean Module_14C56F;
   private static final Map g = new HashMap(13);

   public void BindManagerBaseImpl() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      if (var3 == null) {
         label24: {
            Boolean var10001 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               if (var3 != null) {
                  break label24;
               }

               class_310.method_1548();
               class_320.method_1676();
               class_310.method_1562();
               class_634.method_2879();
               if (!String.equals(GameProfile.name())) {
                  return;
               }
            }

            int var10003 = 3 >> 2;
            boolean var10005 = true;
            class_634.method_45729(String.valueOf((char)var10003));
            boolean var10008 = true;
            class_634.method_52787(new class_2868(10));
         }

         class_634.method_48296();
         class_2535.method_10754();
      }
   }

   private boolean Ҧ() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      boolean var10001 = class_746.method_7325();
      if (var3 == null) {
         if (!var10001 && class_636.method_2920() != class_1934.field_9219) {
            boolean var10004 = true;
            return false;
         }

         var10001 = true;
         boolean var10003 = true;
      }

      return var10001;
   }

   private void ե(String var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_20654F var6 = this;
      if (var6.Module_14C56F) {
      }

      class_2338 var5;
      Object var10002;
      Serializable var10003;
      label77: {
         int var13 = 3 >> 1;
         var6.Module_14C56F = (var13 != 0);
         var5 = class_746.method_24515();
         var10002 = var6;
         if (var4 == null) {
            var10002 = var6.C_038C;
            var10003 = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
               String var10004 = "";
               break label77;
            }
         }

         var10002 = ((Module_20654F)var10002).Module_45F40C;
         var10003 = "\n" + SimpleDateFormat.format(new Date());
      }

      label81: {
         Serializable var7 = var10003;
         Object var8 = var10002;
         class_5250 var21 = class_2561.method_43470("[rusherhack] " + (var1 = "AutoDisconnect has disconnected you because " + var8 + var7));
         BooleanSetting var23 = class_310.method_1542();
         if (var4 == null) {
            if (var23 != false) {
               class_638.method_8525(class_638.field_61021);
               class_310.method_52703(new class_424(var21));
               class_310.method_1507(new class_442());
               break label81;
            }

            if (var4 != null) {
               break label81;
            }

            var23 = var6.ListHudElement$ListItem$4;
            Boolean var25 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var23 != false) {
            BindManagerBaseImpl();
         }

         try {
            class_634.method_48296();
            class_2535.method_10747(var21);
         } catch (Exception var20) {
            class_310.method_1507(
               new class_419(
                  new class_500(new class_442()),
                  class_2561.method_43470(
                     Version.$("6\n\u0018\u000b\u0005\u001d\u001f\u0010\f\u001b\u0006%M9\u0018\f\u0002<\u0004\u000b\u000e\u0017\u0003\u0016\b\u001b\u0019")
                  ),
                  var21
               )
            );
         }
      }

      String var14 = var1;
      Module.sendNotification(NotificationType.DEBUG, var14);
      var10003 = (Boolean)Setting.getValue();
      BooleanSetting var26 = Boolean.booleanValue();
      if (var4 == null) {
         if (var26 != false) {
            Module.getLogger();
            DrawMode.$("Erph@nwdkijbgsac$fp'\\'!t$^$\"w'^'!t");
            int var10009 = 1;
            Object[] var10007 = new Object[3];
            var10009 = true;
            var10009 = 3 ^ 3;
            boolean var10011 = true;
            ((Object[])var10009)[var5] = class_2338.method_10263();
            int var10012 = 3 >> 1;
            ((Object[])(3 >> 1))[var5] = class_2338.method_10264();
            boolean var10013 = true;
            ((Object[])2)[var5] = (Object)class_2338.method_10260();
            Object[] var15 = var10007;
            ILog.info(String.format((String)var10007, var15));
         }

         var26 = var6.ʲ;
         Boolean var10005 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var26 != false) {
            ToggleableModule.toggle();
            double var27 = -1.0;
            Module_20654F var16;
            Module_20654F var10006 = var16 = var6;
            ((Module_20654F)-1.0).a = (double)var16;
            Module_20654F var18 = var6;
            var10006.Module_F69270 = (double)var18;
         }

         var26 = var6.C;
         Boolean var28 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var26 != false) {
         int var29 = 3 >> 2;
         boolean var30 = true;
         ToggleableModule.setToggled((var29 != 0));
      }
   }

   public Module_20654F() {
      Object var10003 = null;
      super(
         Version.$("9\u0018\f\u0002<\u0004\u000b\u000e\u0017\u0003\u0016\b\u001b\u0019"),
         DrawMode.$("Fqskjesmdekh~$kk`w'}hq'krp'soai$~kr$oeqa'hhs'lbekpo"),
         ModuleCategory.COMBAT
      );
      String var10046 = Version.$("9\u0018\f\u0002,\u0002\u001f\n\u0014\b");
      String var10047 = DrawMode.$("Cmteehb$fbsau$cmtghjiadpnj`");
      int var10050 = 3 >> 1;
      this.ʲ = new BooleanSetting(var10046, var10047, Boolean.valueOf((3 >> 1 != 0)));
      String var10045 = Version.$("$\u0014\u0001\u001d\n\u0019\u0001<\u0004\u000b\u000e\u0017\u0003\u0016\b\u001b\u0019");
      var10046 = DrawMode.$("Cmtghjiadpt$e}'onglmic'poa'tke~au$avhi'poa'wbvqau");
      int var191 = 5 >> 3;
      boolean var10049 = true;
      this.ListHudElement$ListItem$4 = new BooleanSetting(var10045, var10046, Boolean.valueOf((var191 != 0)));
      String var10044 = Version.$("9\u0001\u000f\f\u0001\u001e7\u0003");
      int var186 = 3 >> 2;
      boolean var192 = true;
      this.Rusherhack$17 = new BooleanSetting(var10044, Boolean.valueOf((var186 != 0)));
      String var10043 = DrawMode.$("@nwffkaHjWvh|~");
      int var183 = 3 & 4;
      boolean var189 = true;
      this.C_00F5 = new BooleanSetting(var10043, Boolean.valueOf((var183 != 0)));
      String var10042 = Version.$("+\u0019\u0017\u001d9\u0018\f\u0002*.");
      var10043 = DrawMode.$("Cmteehb$FqskUadkijbgs");
      int var184 = 3 >> 2;
      boolean var190 = true;
      this.C = new BooleanSetting(var10042, var10043, Boolean.valueOf((var184 != 0)));
      String var10041 = Version.$("9\u0011\u0000\u001d\u001e\f\f\u0015\u001d");
      var10042 = DrawMode.$("F`cw'e'pnibwsejt'ph$slb$cmtghjiadp'wdvbai");
      int var187 = 3 >> 1;
      this.C_038C = new BooleanSetting(var10041, var10042, Boolean.valueOf((3 >> 1 != 0)));
      String var10040 = Version.$("!\u0017\n;\u0002\u0017\u001f\u001c\u001e");
      var10041 = DrawMode.$("Hhct$slb$dkhvcmiesat$~kr$cmtghjiadpb`'es");
      int var179 = 3 & 4;
      boolean var185 = true;
      this.Ш = new BooleanSetting(var10040, var10041, Boolean.valueOf((var179 != 0)));
      String var10039 = Version.$("0\b\u0019\u0001\f\u0005");
      int var180 = 5 >> 2;
      this.C_016B = new BooleanSetting(var10039, Boolean.valueOf((5 >> 2 != 0)));
      this.ա = new NumberSetting<>(DrawMode.$("Ejkrjs"), 6.0F, 0.0F, 19.0F);
      String var10037 = Version.$(",\u0002\f\b\u0015.\u0010\b\u001b\u0006");
      String var10038 = DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj");
      int var176 = 4 ^ 5;
      this.C_0234 = new BooleanSetting(var10037, var10038, true ^ true);
      String var10036 = Version.$("9\u0010\u001f\u001d\u001e\u0010\u0002\u0014\t");
      var10037 = DrawMode.$("Jrieau$hb'phpbit$slfp'irws$ea'mi$njqaiphv~");
      int var174 = 4 ^ 5;
      Integer var170 = 4 ^ 5;
      int var172 = 3 >> 2;
      boolean var177 = true;
      Integer var173 = var172;
      boolean var181 = true;
      this.e = new NumberSetting<>(var10036, var10037, var170, var173, 36);
      String var10035 = Version.$(",\u0002\f\b\u0015=\u0017\u001d");
      int var166 = 3 ^ 3;
      boolean var171 = true;
      this.C_03CE = new BooleanSetting(var10035, Boolean.valueOf((var166 != 0)));
      String var10034 = DrawMode.$("KaslfhDv~wsek");
      int var168 = 5 >> 2;
      this.C_028F = new BooleanSetting(var10034, Boolean.valueOf((5 >> 2 != 0)));
      String var10033 = Version.$(",\u0002\f\b\u0015.\u0010\b\u001b\u0006");
      var10034 = DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj");
      int var164 = 3 >> 2;
      boolean var169 = true;
      this.ϛ = new BooleanSetting(var10033, var10034, Boolean.valueOf((var164 != 0)));
      String var10032 = Version.$(",\u0005\r\u0003\u001c\b\n\u0004\u0016\n");
      int var158 = 5 >> 3;
      boolean var165 = true;
      this.Rusherhack$144 = new BooleanSetting(var10032, Boolean.valueOf((var158 != 0)));
      String var10031 = DrawMode.$("Ak}svf");
      int var153 = 3 & 4;
      boolean var161 = true;
      this.ˢ = new BooleanSetting(var10031, Boolean.valueOf((var153 != 0)));
      String var10030 = Version.$("<\u0018\n\f\u001a\u0004\u0014\u0004\f\u0014");
      var10031 = DrawMode.$("Kk`$plbj'ekh'ak}svfw'mi$njqaiphv~$uqi$kkp");
      int var154 = 2 & 5;
      boolean var162 = true;
      this.à = new BooleanSetting(var10030, var10031, Boolean.valueOf((var154 != 0)));
      String var10029 = Version.$("9\u0010\u001f\u001d\u001e\u0010\u0002\u0014\t");
      boolean var155 = true;
      Integer var145 = 5;
      int var159 = 4 ^ 5;
      Integer var150 = 4 ^ 5;
      boolean var163 = true;
      this.Rusherhack$134 = new NumberSetting<>(var10029, var145, var150, 99);
      String var10028 = DrawMode.$("Amuapkuot");
      var10029 = Version.$("4\u0002\u001fM\u000f\u0005\u001d\u0003X\u000b\u0011\u001f\u001d\u001a\u0017\u001f\u0013\u001eX\u001f\r\u0003X\u0001\u0017\u001a");
      int var146 = 3 ^ 3;
      boolean var156 = true;
      this.ѽ = new BooleanSetting(var10028, var10029, Boolean.valueOf((var146 != 0)));
      String var10027 = DrawMode.$("Sluatlhhc");
      int var131 = 3 >> 2;
      boolean var147 = true;
      Integer var132 = var131;
      int var139 = 5 >> 3;
      boolean var151 = true;
      Integer var140 = var139;
      boolean var157 = true;
      this.И = new NumberSetting<>(var10027, var132, var140, 64);
      String var10026 = Version.$("!!\u001d\u001b\u001d\u0001");
      int var123 = 3 >> 2;
      boolean var141 = true;
      this.Ք = new BooleanSetting(var10026, Boolean.valueOf((var123 != 0)));
      String var10025 = DrawMode.$("Kaqak");
      var10026 = Version.$("4\u0002\u001fM\u000f\u0005\u001d\u0003X\n\u0017\u0004\u0016\nX\u000f\u001d\u0001\u0017\u001aX\u001b\u0019\u0001\r\b");
      boolean var142 = true;
      Integer var124 = -128;
      int var133 = 2 & 5;
      boolean var148 = true;
      Integer var134 = var133;
      boolean var152 = true;
      this.ѣ = new NumberSetting<>(var10025, var10026, var124, var134, 320);
      String var10024 = DrawMode.$("Danhnj`");
      int var93 = 3 & 4;
      boolean var125 = true;
      this.Rusherhack$98 = new BooleanSetting(var10024, Boolean.valueOf((var93 != 0)));
      String var10023 = Version.$("!\u001d\u001b\u001d\u0001");
      var10024 = DrawMode.$("Hhc'soai$`knj`$ffhrb$qekqb");
      boolean var126 = true;
      Integer var94 = 320;
      boolean var135 = true;
      Integer var104 = 320;
      boolean var143 = true;
      this.П = new NumberSetting<>(var10023, var10024, var94, var104, 1000);
      C_0573 var10020 = new C_0573(this, Version.$("=\n\u0002\u0000\u0004\u0015\u0004\f\u0014"), "");
      int var10022 = 1;
      var10022 = true;
      int var10021 = 2 ^ 3;
      int var73 = 2 ^ 3;
      int var74 = 3 ^ 3;
      boolean var105 = true;
      int var95 = 5 >> 3;
      boolean var127 = true;
      C_0207 var57 = C_0207.ό((var74 != 0), (var74 != 0), (var10021 != 0), (var74 != 0), (var95 != 0));
      var10022 = 3 >> 2;
      boolean var83 = true;
      C_0207 var65 = C_0207.Ѷ((var10022 != 0));
      int var75 = 3 ^ 3;
      boolean var96 = true;
      C_0207 var76 = C_0207.C_016B((var75 != 0));
      int var84 = 3 ^ 3;
      boolean var106 = true;
      int var97 = 3 & 4;
      boolean var128 = true;
      C_0207 var85 = C_0207.C_03EC((var84 != 0), (var97 != 0));
      int var98 = 3 ^ 3;
      boolean var129 = true;
      var85.Rusherhack$123 = C_0207.Module_2F0796((var98 != 0));
      var10026 = DrawMode.$("Bjbinat");
      int var130 = 3 ^ 3;
      boolean var144 = true;
      var76.Ӻ = new BooleanSetting(var10026, Boolean.valueOf((var130 != 0)));
      var10025 = Version.$(":\u0019\u001f\u001c\b\u0016\u001e");
      int var108 = 5 >> 3;
      boolean var136 = true;
      var65.Ѭ = new BooleanSetting(var10025, Boolean.valueOf((var108 != 0)));
      var10024 = DrawMode.$("Thvsek");
      var10025 = Version.$(
         ")\u0011\u001e\u001b\u0002\u0016\u0003\u001d\u000e\fM\u001a\b\u001e\u0002\n\bX\b\u0016\u0019\u001d\u001f\u0011\u0003\u001fM\u0019M\b\u0002\n\u0019\u0019\u0001"
      );
      int var109 = 3 >> 2;
      boolean var137 = true;
      var57.NumberSetting$2 = new BooleanSetting(var10024, var10025, Boolean.valueOf((var109 != 0)));
      var10023 = DrawMode.$("PIPJmiadeupt");
      int var87 = 3 >> 2;
      boolean var110 = true;
      var10020.Ҝ = new BooleanSetting(var10023, Boolean.valueOf((var87 != 0)));
      this.G = new NumberSetting<>(Version.$("?\u0019\u0003\u001f\b"), 6.0F, 0.0F, 20.0F);
      String var58 = DrawMode.$("Dkhvcmiesat");
      var10022 = 3 >> 2;
      boolean var88 = true;
      this.Rusherhack$133 = new BooleanSetting(var58, Boolean.valueOf((var10022 != 0)));
      this.Module_03EAC8 = new NumberSetting<>(Version.$("?\u0019\u0003\u001f\b"), 500.0F, 0.0F, 1000.0F);
      this.Module_45F40C = new SimpleDateFormat(DrawMode.$("~}~}*IJ)c`'lo>ji=wt$f"));
      this.Û = new DecimalFormat(Version.$("NVN"));
      Module_20654F var8 = this;
      this.Module_F69270 = (double)var8;
      Module_20654F var10 = this;
      this.a = (double)var10;
      Module_20654F var12 = this;
      ((Module_20654F)-1.0).TextHudElementImpl16 = (double)var12;
      Module_20654F var14 = this;
      ((Module_20654F)-1.0).Rusherhack$128 = var14;
      RusherhackImpl25 = this;
      int var10008 = 1;
      Setting[] var10006 = new Setting[2];
      var10008 = true;
      var10008 = 2 & 5;
      int var10010 = 1;
      var10006[var10008] = this.ա;
      var10010 = 4 ^ 5;
      var10006[4 ^ 5] = this.C_0234;
      Setting.addSubSettings(var10006);
      int var10009 = 5 >> 2;
      Setting[] var10007 = new Setting[5 >> 2];
      int var18 = 1;
      var18 = 3 & 4;
      boolean var10011 = true;
      var10007[var18] = this.e;
      Setting.addSubSettings(var10007);
      int var21 = 1;
      Setting[] var17 = new Setting[4];
      var21 = true;
      var21 = 5 >> 3;
      int var10012 = 1;
      var17[var21] = this.NumberSetting$2;
      var10012 = 4 ^ 5;
      var17[4 ^ 5] = this.Ҝ;
      int var26 = 1;
      var17[2] = this.G;
      var26 = true;
      var17[3] = this.Rusherhack$133;
      Setting.addSubSettings(var17);
      C_0207.Rusherhack$30();
      var26 = 2 ^ 3;
      Setting[] var24 = new Setting[2 ^ 3];
      int var29 = 1;
      var29 = 3 ^ 3;
      int var10014 = 1;
      var24[var29] = this.Ӻ;
      Setting.addSubSettings(var24);
      C_0207.C_0171();
      var10014 = 2 ^ 3;
      Setting[] var31 = new Setting[2 ^ 3];
      int var33 = 1;
      var33 = 5 >> 3;
      int var10016 = 1;
      var31[var33] = this.Ѭ;
      Setting.addSubSettings(var31);
      int var10015 = 5 >> 2;
      Setting[] var10013 = new Setting[5 >> 2];
      int var36 = 1;
      var36 = 3 ^ 3;
      int var10017 = 1;
      var10013[var36] = this.Module_03EAC8;
      Setting.addSubSettings(var10013);
      var10016 = true;
      Setting[] var35 = new Setting[2];
      var10016 = true;
      var10016 = 3 >> 2;
      int var10018 = 1;
      var35[var10016] = this.ѣ;
      var10018 = 3 >> 1;
      var35[3 >> 1] = this.Rusherhack$98;
      Setting.addSubSettings(var35);
      var10017 = 4 ^ 5;
      Setting[] var38 = new Setting[4 ^ 5];
      int var44 = 1;
      var44 = 3 >> 2;
      boolean var10019 = true;
      var38[var44] = this.П;
      Setting.addSubSettings(var38);
      var10018 = 4 ^ 5;
      Setting[] var42 = new Setting[4 ^ 5];
      int var48 = 1;
      var48 = 2 & 5;
      boolean var52 = true;
      var42[var48] = this.ϛ;
      Setting.addSubSettings(var42);
      org.rusherhack.client.impl.Module_9862F5.ƒ();
      boolean var53 = true;
      Setting[] var50 = new Setting[2];
      boolean var54 = true;
      int var55 = 2 & 5;
      int var67 = 1;
      var50[var55] = this.à;
      var67 = 3 & 5;
      var50[3 & 5] = this.ѽ;
      Setting.addSubSettings(var50);
      var10021 = 4 ^ 5;
      Setting[] var51 = new Setting[4 ^ 5];
      int var60 = 1;
      var60 = 3 ^ 3;
      boolean var78 = true;
      var51[var60] = this.Rusherhack$134;
      Setting.addSubSettings(var51);
      var67 = 3 >> 1;
      Setting[] var56 = new Setting[3 >> 1];
      int var70 = 1;
      var70 = 2 & 5;
      boolean var89 = true;
      var56[var70] = this.И;
      Setting.addSubSettings(var56);
      boolean var79 = true;
      Setting[] var62 = new Setting[2];
      boolean var80 = true;
      int var81 = 5 >> 3;
      boolean var101 = true;
      var62[var81] = this.Rusherhack$17;
      int var102 = 3 >> 1;
      var62[3 >> 1] = this.C_00F5;
      Setting.addSubSettings(var62);
      boolean var90 = true;
      Setting[] var72 = new Setting[12];
      boolean var91 = true;
      int var92 = 2 & 5;
      boolean var111 = true;
      var72[var92] = this.ʲ;
      boolean var112 = true;
      var72[1] = this.ListHudElement$ListItem$4;
      boolean var113 = true;
      var72[2] = this.C;
      boolean var114 = true;
      var72[3] = this.C_038C;
      boolean var115 = true;
      var72[4] = this.Ш;
      boolean var116 = true;
      var72[5] = this.C_016B;
      boolean var117 = true;
      var72[6] = this.C_03CE;
      boolean var118 = true;
      var72[7] = this.C_028F;
      boolean var119 = true;
      var72[8] = this.Rusherhack$144;
      boolean var120 = true;
      var72[9] = this.Ք;
      boolean var121 = true;
      var72[10] = this.ˢ;
      boolean var122 = true;
      var72[11] = this.Rusherhack$123;
      Module.registerSettings(var72);
      RusherHackAPI.getEventBus();
      IEventBus.subscribe(new Rusherhack$138(this));
   }

   public ModuleCommand Module_646CB5() {
      return new ModuleCommand$2(this, this);
   }

   @Subscribe(stage = Stage.POST, priority = -900)
   private void Module_8EDE0D(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00c: aload 4
      // 00e: ifnonnull 031
      // 011: checkcast net/minecraft/class_310
      // 014: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 017: ifnull 03a
      // 01a: goto 024
      // 01d: checkcast java/lang/Exception
      // 020: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 023: athrow
      // 024: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 027: goto 031
      // 02a: checkcast java/lang/Exception
      // 02d: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 030: athrow
      // 031: checkcast net/minecraft/class_310
      // 034: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 037: ifnonnull 042
      // 03a: return
      // 03b: checkcast java/lang/Exception
      // 03e: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 041: athrow
      // 042: aload 1
      // 043: aload 4
      // 045: ifnonnull 072
      // 048: invokestatic org/rusherhack/client/impl/Module_20654F.Ҧ ()Z
      // 04b: ifeq 060
      // 04e: goto 058
      // 051: checkcast java/lang/Exception
      // 054: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 057: athrow
      // 058: return
      // 059: checkcast java/lang/Exception
      // 05c: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05f: athrow
      // 060: aload 1
      // 061: dup
      // 062: bipush 2
      // 063: bipush 5
      // 064: iand
      // 065: bipush 1
      // 066: dup
      // 067: pop2
      // 068: istore 11
      // 06a: checkcast org/rusherhack/client/impl/Module_20654F
      // 06d: iload 11
      // 06f: putfield org/rusherhack/client/impl/Module_20654F.Module_14C56F Z
      // 072: checkcast org/rusherhack/client/impl/Module_20654F
      // 075: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$128 Ljava/lang/String;
      // 078: aload 4
      // 07a: ifnonnull 0c6
      // 07d: ifnull 0ac
      // 080: goto 08a
      // 083: checkcast java/lang/Exception
      // 086: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 089: athrow
      // 08a: aconst_null
      // 08b: aload 1
      // 08c: dup
      // 08d: dup_x2
      // 08e: checkcast org/rusherhack/client/impl/Module_20654F
      // 091: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$128 Ljava/lang/String;
      // 094: checkcast java/lang/String
      // 097: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 09a: astore 12
      // 09c: checkcast org/rusherhack/client/impl/Module_20654F
      // 09f: aload 12
      // 0a1: putfield org/rusherhack/client/impl/Module_20654F.Rusherhack$128 Ljava/lang/String;
      // 0a4: return
      // 0a5: checkcast java/lang/Exception
      // 0a8: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: dup
      // 0ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b1: checkcast net/minecraft/class_310
      // 0b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b7: invokestatic net/minecraft/class_746.method_6032 ()F
      // 0ba: invokestatic org/rusherhack/client/impl/Module_20654F.Ȉ (F)V
      // 0bd: checkcast org/rusherhack/client/impl/Module_20654F
      // 0c0: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$133 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c6: checkcast java/lang/Boolean
      // 0c9: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0cc: aload 4
      // 0ce: ifnonnull 224
      // 0d1: ifeq 214
      // 0d4: goto 0de
      // 0d7: checkcast java/lang/Exception
      // 0da: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dd: athrow
      // 0de: aload 1
      // 0df: checkcast org/rusherhack/client/impl/Module_20654F
      // 0e2: getfield org/rusherhack/client/impl/Module_20654F.Module_F69270 D
      // 0e5: ldc2_w -1.0
      // 0e8: dcmpl
      // 0e9: aload 4
      // 0eb: ifnonnull 141
      // 0ee: goto 0f8
      // 0f1: checkcast java/lang/Exception
      // 0f4: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f7: athrow
      // 0f8: ifne 12c
      // 0fb: goto 105
      // 0fe: checkcast java/lang/Exception
      // 101: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 104: athrow
      // 105: aload 1
      // 106: checkcast org/rusherhack/client/impl/Module_20654F
      // 109: getfield org/rusherhack/client/impl/Module_20654F.a D
      // 10c: ldc2_w -1.0
      // 10f: dcmpl
      // 110: aload 4
      // 112: ifnonnull 224
      // 115: goto 11f
      // 118: checkcast java/lang/Exception
      // 11b: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11e: athrow
      // 11f: ifeq 214
      // 122: goto 12c
      // 125: checkcast java/lang/Exception
      // 128: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12b: athrow
      // 12c: aload 1
      // 12d: checkcast org/rusherhack/client/impl/Module_20654F
      // 130: getfield org/rusherhack/client/impl/Module_20654F.Module_F69270 D
      // 133: ldc2_w -1.0
      // 136: dcmpl
      // 137: goto 141
      // 13a: checkcast java/lang/Exception
      // 13d: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 140: athrow
      // 141: aload 4
      // 143: ifnonnull 17f
      // 146: ifne 174
      // 149: goto 153
      // 14c: checkcast java/lang/Exception
      // 14f: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 152: athrow
      // 153: aload 1
      // 154: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 157: checkcast net/minecraft/class_310
      // 15a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15d: invokestatic net/minecraft/class_746.method_23317 ()D
      // 160: dstore 13
      // 162: checkcast org/rusherhack/client/impl/Module_20654F
      // 165: dload 13
      // 167: putfield org/rusherhack/client/impl/Module_20654F.Module_F69270 D
      // 16a: goto 174
      // 16d: checkcast java/lang/Exception
      // 170: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 173: athrow
      // 174: aload 1
      // 175: checkcast org/rusherhack/client/impl/Module_20654F
      // 178: getfield org/rusherhack/client/impl/Module_20654F.a D
      // 17b: ldc2_w -1.0
      // 17e: dcmpl
      // 17f: aload 4
      // 181: ifnonnull 1ea
      // 184: ifne 1b2
      // 187: goto 191
      // 18a: checkcast java/lang/Exception
      // 18d: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 190: athrow
      // 191: aload 1
      // 192: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 195: checkcast net/minecraft/class_310
      // 198: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19b: invokestatic net/minecraft/class_746.method_23321 ()D
      // 19e: dstore 15
      // 1a0: checkcast org/rusherhack/client/impl/Module_20654F
      // 1a3: dload 15
      // 1a5: putfield org/rusherhack/client/impl/Module_20654F.a D
      // 1a8: goto 1b2
      // 1ab: checkcast java/lang/Exception
      // 1ae: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b1: athrow
      // 1b2: new net/minecraft/class_243
      // 1b5: dup
      // 1b6: aload 1
      // 1b7: checkcast org/rusherhack/client/impl/Module_20654F
      // 1ba: getfield org/rusherhack/client/impl/Module_20654F.Module_F69270 D
      // 1bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c0: checkcast net/minecraft/class_310
      // 1c3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c6: invokestatic net/minecraft/class_746.method_23318 ()D
      // 1c9: aload 1
      // 1ca: checkcast org/rusherhack/client/impl/Module_20654F
      // 1cd: getfield org/rusherhack/client/impl/Module_20654F.a D
      // 1d0: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1d3: checkcast net/minecraft/class_243
      // 1d6: invokestatic org/rusherhack/client/B.Render$20 (Lnet/minecraft/class_243;)F
      // 1d9: aload 1
      // 1da: checkcast org/rusherhack/client/impl/Module_20654F
      // 1dd: getfield org/rusherhack/client/impl/Module_20654F.Module_03EAC8 Lorg/rusherhack/core/setting/NumberSetting;
      // 1e0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e3: checkcast java/lang/Float
      // 1e6: invokestatic java/lang/Float.floatValue ()F
      // 1e9: fcmpg
      // 1ea: aload 4
      // 1ec: ifnonnull 224
      // 1ef: ifgt 214
      // 1f2: goto 1fc
      // 1f5: checkcast java/lang/Exception
      // 1f8: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1fb: athrow
      // 1fc: aload 1
      // 1fd: ldc_w "}hq'eua'mi$ueicb$hb'}hqu$dkhvcmiesat"
      // 200: checkcast java/lang/String
      // 203: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 206: checkcast java/lang/String
      // 209: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 20c: return
      // 20d: checkcast java/lang/Exception
      // 210: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 213: athrow
      // 214: aload 1
      // 215: checkcast org/rusherhack/client/impl/Module_20654F
      // 218: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$144 Lorg/rusherhack/core/setting/BooleanSetting;
      // 21b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21e: checkcast java/lang/Boolean
      // 221: invokestatic java/lang/Boolean.booleanValue ()Z
      // 224: aload 4
      // 226: ifnonnull 27f
      // 229: ifeq 26f
      // 22c: goto 236
      // 22f: checkcast java/lang/Exception
      // 232: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 235: athrow
      // 236: invokestatic org/rusherhack/client/api/utils/WorldUtils.isThundering ()Z
      // 239: aload 4
      // 23b: ifnonnull 27f
      // 23e: goto 248
      // 241: checkcast java/lang/Exception
      // 244: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 247: athrow
      // 248: ifeq 26f
      // 24b: goto 255
      // 24e: checkcast java/lang/Exception
      // 251: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 254: athrow
      // 255: aload 1
      // 256: ldc_w "\u0004\fM\u0010\f\u000bM\u000b\u0019\u0019\u001f\f\b\u001cM\f\u0002X\u0019\u0010\u0018\u0016\t\u001d\u001f"
      // 259: checkcast java/lang/String
      // 25c: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 25f: checkcast java/lang/String
      // 262: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 265: goto 26f
      // 268: checkcast java/lang/Exception
      // 26b: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 26e: athrow
      // 26f: aload 1
      // 270: checkcast org/rusherhack/client/impl/Module_20654F
      // 273: getfield org/rusherhack/client/impl/Module_20654F.Ք Lorg/rusherhack/core/setting/BooleanSetting;
      // 276: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 279: checkcast java/lang/Boolean
      // 27c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 27f: aload 4
      // 281: ifnonnull 36b
      // 284: ifeq 35b
      // 287: goto 291
      // 28a: checkcast java/lang/Exception
      // 28d: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 290: athrow
      // 291: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 294: checkcast net/minecraft/class_310
      // 297: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 29a: invokestatic net/minecraft/class_746.method_23318 ()D
      // 29d: d2i
      // 29e: aload 4
      // 2a0: ifnonnull 36b
      // 2a3: goto 2ad
      // 2a6: checkcast java/lang/Exception
      // 2a9: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2ac: athrow
      // 2ad: aload 1
      // 2ae: checkcast org/rusherhack/client/impl/Module_20654F
      // 2b1: getfield org/rusherhack/client/impl/Module_20654F.ѣ Lorg/rusherhack/core/setting/NumberSetting;
      // 2b4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b7: checkcast java/lang/Integer
      // 2ba: invokestatic java/lang/Integer.intValue ()I
      // 2bd: if_icmpge 35b
      // 2c0: goto 2ca
      // 2c3: checkcast java/lang/Exception
      // 2c6: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c9: athrow
      // 2ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cd: checkcast net/minecraft/class_310
      // 2d0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d3: invokestatic net/minecraft/class_746.method_23318 ()D
      // 2d6: aload 1
      // 2d7: checkcast org/rusherhack/client/impl/Module_20654F
      // 2da: getfield org/rusherhack/client/impl/Module_20654F.TextHudElementImpl16 D
      // 2dd: dcmpg
      // 2de: ifge 344
      // 2e1: goto 2eb
      // 2e4: checkcast java/lang/Exception
      // 2e7: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2ea: athrow
      // 2eb: aload 1
      // 2ec: ldc_w "}hq'sbjs$eakkp$^$kaqak$\"w',\"w."
      // 2ef: checkcast java/lang/String
      // 2f2: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2f5: bipush 2
      // 2f6: bipush 1
      // 2f7: dup
      // 2f8: pop2
      // 2f9: anewarray 378
      // 2fc: bipush 1
      // 2fd: dup
      // 2fe: pop2
      // 2ff: dup
      // 300: bipush 3
      // 301: bipush 4
      // 302: iand
      // 303: bipush 1
      // 304: dup
      // 305: pop2
      // 306: aload 1
      // 307: checkcast org/rusherhack/client/impl/Module_20654F
      // 30a: getfield org/rusherhack/client/impl/Module_20654F.ѣ Lorg/rusherhack/core/setting/NumberSetting;
      // 30d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 310: aastore
      // 311: dup
      // 312: bipush 3
      // 313: bipush 5
      // 314: iand
      // 315: dup
      // 316: dup
      // 317: pop2
      // 318: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 31b: checkcast net/minecraft/class_310
      // 31e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 321: invokestatic net/minecraft/class_746.method_23318 ()D
      // 324: d2i
      // 325: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 328: aastore
      // 329: astore 17
      // 32b: checkcast java/lang/String
      // 32e: aload 17
      // 330: checkcast [Ljava/lang/Object;
      // 333: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 336: checkcast java/lang/String
      // 339: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 33c: return
      // 33d: checkcast java/lang/Exception
      // 340: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 343: athrow
      // 344: aload 1
      // 345: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 348: checkcast net/minecraft/class_310
      // 34b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 34e: invokestatic net/minecraft/class_746.method_23318 ()D
      // 351: dstore 18
      // 353: checkcast org/rusherhack/client/impl/Module_20654F
      // 356: dload 18
      // 358: putfield org/rusherhack/client/impl/Module_20654F.TextHudElementImpl16 D
      // 35b: aload 1
      // 35c: checkcast org/rusherhack/client/impl/Module_20654F
      // 35f: getfield org/rusherhack/client/impl/Module_20654F.Ք Lorg/rusherhack/core/setting/BooleanSetting;
      // 362: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 365: checkcast java/lang/Boolean
      // 368: invokestatic java/lang/Boolean.booleanValue ()Z
      // 36b: aload 4
      // 36d: ifnonnull 483
      // 370: ifeq 473
      // 373: goto 37d
      // 376: checkcast java/lang/Exception
      // 379: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 37c: athrow
      // 37d: aload 1
      // 37e: checkcast org/rusherhack/client/impl/Module_20654F
      // 381: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$98 Lorg/rusherhack/core/setting/BooleanSetting;
      // 384: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 387: checkcast java/lang/Boolean
      // 38a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 38d: aload 4
      // 38f: ifnonnull 483
      // 392: goto 39c
      // 395: checkcast java/lang/Exception
      // 398: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 39b: athrow
      // 39c: ifeq 473
      // 39f: goto 3a9
      // 3a2: checkcast java/lang/Exception
      // 3a5: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3a8: athrow
      // 3a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ac: checkcast net/minecraft/class_310
      // 3af: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3b2: invokestatic net/minecraft/class_746.method_23318 ()D
      // 3b5: d2i
      // 3b6: aload 4
      // 3b8: ifnonnull 483
      // 3bb: goto 3c5
      // 3be: checkcast java/lang/Exception
      // 3c1: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3c4: athrow
      // 3c5: aload 1
      // 3c6: checkcast org/rusherhack/client/impl/Module_20654F
      // 3c9: getfield org/rusherhack/client/impl/Module_20654F.П Lorg/rusherhack/core/setting/NumberSetting;
      // 3cc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3cf: checkcast java/lang/Integer
      // 3d2: invokestatic java/lang/Integer.intValue ()I
      // 3d5: if_icmple 473
      // 3d8: goto 3e2
      // 3db: checkcast java/lang/Exception
      // 3de: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3e1: athrow
      // 3e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e5: checkcast net/minecraft/class_310
      // 3e8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3eb: invokestatic net/minecraft/class_746.method_23318 ()D
      // 3ee: aload 1
      // 3ef: checkcast org/rusherhack/client/impl/Module_20654F
      // 3f2: getfield org/rusherhack/client/impl/Module_20654F.TextHudElementImpl16 D
      // 3f5: dcmpl
      // 3f6: ifle 45c
      // 3f9: goto 403
      // 3fc: checkcast java/lang/Exception
      // 3ff: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 402: athrow
      // 403: aload 1
      // 404: ldc_w "\u0001\u0002\rM\u000f\b\u0016\u0019X\f\u001a\u0002\u000e\bX4X\u0001\u001d\u001b\u001d\u0001XH\u000bMPH\u000bD"
      // 407: checkcast java/lang/String
      // 40a: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 40d: bipush 2
      // 40e: bipush 1
      // 40f: dup
      // 410: pop2
      // 411: anewarray 378
      // 414: bipush 1
      // 415: dup
      // 416: pop2
      // 417: dup
      // 418: bipush 3
      // 419: bipush 4
      // 41a: iand
      // 41b: bipush 1
      // 41c: dup
      // 41d: pop2
      // 41e: aload 1
      // 41f: checkcast org/rusherhack/client/impl/Module_20654F
      // 422: getfield org/rusherhack/client/impl/Module_20654F.П Lorg/rusherhack/core/setting/NumberSetting;
      // 425: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 428: aastore
      // 429: dup
      // 42a: bipush 3
      // 42b: bipush 5
      // 42c: iand
      // 42d: dup
      // 42e: dup
      // 42f: pop2
      // 430: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 433: checkcast net/minecraft/class_310
      // 436: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 439: invokestatic net/minecraft/class_746.method_23318 ()D
      // 43c: d2i
      // 43d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 440: aastore
      // 441: astore 20
      // 443: checkcast java/lang/String
      // 446: aload 20
      // 448: checkcast [Ljava/lang/Object;
      // 44b: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 44e: checkcast java/lang/String
      // 451: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 454: return
      // 455: checkcast java/lang/Exception
      // 458: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45b: athrow
      // 45c: aload 1
      // 45d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 460: checkcast net/minecraft/class_310
      // 463: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 466: invokestatic net/minecraft/class_746.method_23318 ()D
      // 469: dstore 21
      // 46b: checkcast org/rusherhack/client/impl/Module_20654F
      // 46e: dload 21
      // 470: putfield org/rusherhack/client/impl/Module_20654F.TextHudElementImpl16 D
      // 473: aload 1
      // 474: checkcast org/rusherhack/client/impl/Module_20654F
      // 477: getfield org/rusherhack/client/impl/Module_20654F.ˢ Lorg/rusherhack/core/setting/BooleanSetting;
      // 47a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 47d: checkcast java/lang/Boolean
      // 480: invokestatic java/lang/Boolean.booleanValue ()Z
      // 483: aload 4
      // 485: ifnonnull 607
      // 488: ifeq 5f7
      // 48b: goto 495
      // 48e: checkcast java/lang/Exception
      // 491: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 494: athrow
      // 495: aload 1
      // 496: checkcast org/rusherhack/client/impl/Module_20654F
      // 499: getfield org/rusherhack/client/impl/Module_20654F.à Lorg/rusherhack/core/setting/BooleanSetting;
      // 49c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 49f: checkcast java/lang/Boolean
      // 4a2: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4a5: aload 4
      // 4a7: ifnonnull 58c
      // 4aa: goto 4b4
      // 4ad: checkcast java/lang/Exception
      // 4b0: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4b3: athrow
      // 4b4: ifeq 57c
      // 4b7: goto 4c1
      // 4ba: checkcast java/lang/Exception
      // 4bd: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4c0: athrow
      // 4c1: getstatic net/minecraft/class_1802.field_8833 Lnet/minecraft/class_1792;
      // 4c4: bipush 3
      // 4c5: bipush 4
      // 4c6: iand
      // 4c7: bipush 1
      // 4c8: dup
      // 4c9: pop2
      // 4ca: bipush 5
      // 4cb: bipush 2
      // 4cc: ishr
      // 4cd: dup
      // 4ce: dup
      // 4cf: pop2
      // 4d0: istore 23
      // 4d2: istore 24
      // 4d4: checkcast net/minecraft/class_1792
      // 4d7: iload 24
      // 4d9: iload 23
      // 4db: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getItemCount (Lnet/minecraft/class_1792;ZZ)I
      // 4de: aload 4
      // 4e0: ifnonnull 58c
      // 4e3: goto 4ed
      // 4e6: checkcast java/lang/Exception
      // 4e9: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4ec: athrow
      // 4ed: ifle 57c
      // 4f0: goto 4fa
      // 4f3: checkcast java/lang/Exception
      // 4f6: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4f9: athrow
      // 4fa: aload 1
      // 4fb: invokedynamic test (Lorg/rusherhack/client/impl/Module_20654F;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_20654F.lambda$onUpdate$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 500: dup
      // 501: astore 0
      // 502: bipush 2
      // 503: bipush 5
      // 504: iand
      // 505: bipush 1
      // 506: dup
      // 507: pop2
      // 508: bipush 4
      // 509: bipush 5
      // 50a: ixor
      // 50b: dup
      // 50c: dup
      // 50d: pop2
      // 50e: istore 25
      // 510: istore 26
      // 512: checkcast java/util/function/Predicate
      // 515: iload 26
      // 517: iload 25
      // 519: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 51c: aload 4
      // 51e: ifnonnull 58c
      // 521: bipush -1
      // 522: bipush 1
      // 523: dup
      // 524: pop2
      // 525: if_icmpne 57c
      // 528: goto 532
      // 52b: checkcast java/lang/Exception
      // 52e: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 531: athrow
      // 532: aload 0
      // 533: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 536: checkcast net/minecraft/class_310
      // 539: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 53c: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 53f: checkcast net/minecraft/class_1304
      // 542: invokestatic net/minecraft/class_746.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 545: invokestatic java/util/function/Predicate.test (Ljava/lang/Object;)Z
      // 548: aload 4
      // 54a: ifnonnull 58c
      // 54d: goto 557
      // 550: checkcast java/lang/Exception
      // 553: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 556: athrow
      // 557: ifne 57c
      // 55a: goto 564
      // 55d: checkcast java/lang/Exception
      // 560: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 563: athrow
      // 564: aload 1
      // 565: ldc_w "fhk$~krv'ak}svfw'eua'fbhhs'poa'`rvffnhnp~$sluatlhhc"
      // 568: checkcast java/lang/String
      // 56b: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 56e: checkcast java/lang/String
      // 571: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 574: return
      // 575: checkcast java/lang/Exception
      // 578: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 57b: athrow
      // 57c: aload 1
      // 57d: checkcast org/rusherhack/client/impl/Module_20654F
      // 580: getfield org/rusherhack/client/impl/Module_20654F.ѽ Lorg/rusherhack/core/setting/BooleanSetting;
      // 583: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 586: checkcast java/lang/Boolean
      // 589: invokestatic java/lang/Boolean.booleanValue ()Z
      // 58c: aload 4
      // 58e: ifnonnull 607
      // 591: ifeq 5f7
      // 594: goto 59e
      // 597: checkcast java/lang/Exception
      // 59a: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 59d: athrow
      // 59e: getstatic net/minecraft/class_1802.field_8639 Lnet/minecraft/class_1792;
      // 5a1: bipush 2
      // 5a2: bipush 5
      // 5a3: iand
      // 5a4: bipush 1
      // 5a5: dup
      // 5a6: pop2
      // 5a7: bipush 3
      // 5a8: bipush 1
      // 5a9: ishr
      // 5aa: dup
      // 5ab: dup
      // 5ac: pop2
      // 5ad: istore 27
      // 5af: istore 28
      // 5b1: checkcast net/minecraft/class_1792
      // 5b4: iload 28
      // 5b6: iload 27
      // 5b8: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getItemCount (Lnet/minecraft/class_1792;ZZ)I
      // 5bb: dup
      // 5bc: istore 0
      // 5bd: aload 4
      // 5bf: ifnonnull 607
      // 5c2: aload 1
      // 5c3: checkcast org/rusherhack/client/impl/Module_20654F
      // 5c6: getfield org/rusherhack/client/impl/Module_20654F.И Lorg/rusherhack/core/setting/NumberSetting;
      // 5c9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5cc: checkcast java/lang/Integer
      // 5cf: invokestatic java/lang/Integer.intValue ()I
      // 5d2: if_icmpgt 5f7
      // 5d5: goto 5df
      // 5d8: checkcast java/lang/Exception
      // 5db: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5de: athrow
      // 5df: aload 1
      // 5e0: ldc_w "\u0014\u0017\u0018X\u001a\u001d\u0003\fM\u001a\b\u0014\u0002\u000fM\f\u0005\u001dM\u001e\u0004\n\b\u000f\u0002\n\u0006X\u0019\u0010\u001f\u001d\u001e\u0010\u0002\u0014\t"
      // 5e3: checkcast java/lang/String
      // 5e6: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 5e9: checkcast java/lang/String
      // 5ec: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 5ef: return
      // 5f0: checkcast java/lang/Exception
      // 5f3: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5f6: athrow
      // 5f7: aload 1
      // 5f8: checkcast org/rusherhack/client/impl/Module_20654F
      // 5fb: getfield org/rusherhack/client/impl/Module_20654F.NumberSetting$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 5fe: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 601: checkcast java/lang/Boolean
      // 604: invokestatic java/lang/Boolean.booleanValue ()Z
      // 607: ifeq 703
      // 60a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 60d: checkcast net/minecraft/class_310
      // 610: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 613: invokestatic net/minecraft/class_746.method_24515 ()Lnet/minecraft/class_2338;
      // 616: astore 0
      // 617: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61a: checkcast net/minecraft/class_310
      // 61d: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 620: aload 0
      // 621: checkcast net/minecraft/class_2338
      // 624: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 627: getstatic net/minecraft/class_2246.field_10316 Lnet/minecraft/class_2248;
      // 62a: checkcast net/minecraft/class_2248
      // 62d: invokestatic net/minecraft/class_2680.method_27852 (Lnet/minecraft/class_2248;)Z
      // 630: aload 4
      // 632: ifnonnull 688
      // 635: ifne 67a
      // 638: goto 642
      // 63b: checkcast java/lang/Exception
      // 63e: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 641: athrow
      // 642: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 645: checkcast net/minecraft/class_310
      // 648: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 64b: aload 0
      // 64c: invokestatic net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 64f: checkcast net/minecraft/class_2338
      // 652: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 655: getstatic net/minecraft/class_2246.field_10316 Lnet/minecraft/class_2248;
      // 658: checkcast net/minecraft/class_2248
      // 65b: invokestatic net/minecraft/class_2680.method_27852 (Lnet/minecraft/class_2248;)Z
      // 65e: aload 4
      // 660: ifnonnull 68c
      // 663: goto 66d
      // 666: checkcast java/lang/Exception
      // 669: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 66c: athrow
      // 66d: ifeq 68b
      // 670: goto 67a
      // 673: checkcast java/lang/Exception
      // 676: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 679: athrow
      // 67a: bipush 1
      // 67b: dup
      // 67c: dup
      // 67d: pop2
      // 67e: goto 688
      // 681: checkcast java/lang/Exception
      // 684: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 687: athrow
      // 688: goto 68f
      // 68b: bipush 0
      // 68c: bipush 1
      // 68d: dup
      // 68e: pop2
      // 68f: istore 5
      // 691: aload 0
      // 692: fconst_1
      // 693: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_20654F.lambda$onUpdate$1 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 698: astore 29
      // 69a: fstore 30
      // 69c: checkcast net/minecraft/class_2382
      // 69f: fload 30
      // 6a1: aload 29
      // 6a3: checkcast java/util/function/Predicate
      // 6a6: invokestatic org/rusherhack/client/api/utils/WorldUtils.getSphere (Lnet/minecraft/class_2382;FLjava/util/function/Predicate;)Ljava/util/List;
      // 6a9: invokestatic java/util/List.isEmpty ()Z
      // 6ac: aload 4
      // 6ae: ifnonnull 6cf
      // 6b1: ifne 6ce
      // 6b4: goto 6be
      // 6b7: checkcast java/lang/Exception
      // 6ba: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6bd: athrow
      // 6be: bipush 4
      // 6bf: bipush 5
      // 6c0: ixor
      // 6c1: dup
      // 6c2: dup
      // 6c3: pop2
      // 6c4: goto 6d2
      // 6c7: checkcast java/lang/Exception
      // 6ca: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6cd: athrow
      // 6ce: bipush 0
      // 6cf: bipush 1
      // 6d0: dup
      // 6d1: pop2
      // 6d2: istore 6
      // 6d4: aload 4
      // 6d6: ifnonnull 702
      // 6d9: iload 6
      // 6db: ifeq 703
      // 6de: goto 6e8
      // 6e1: checkcast java/lang/Exception
      // 6e4: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6e7: athrow
      // 6e8: aload 1
      // 6e9: ldc_w "}hq'eua'jbeu$f$iaslbv'thvsek"
      // 6ec: checkcast java/lang/String
      // 6ef: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6f2: checkcast java/lang/String
      // 6f5: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 6f8: goto 702
      // 6fb: checkcast java/lang/Exception
      // 6fe: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 701: athrow
      // 702: return
      // 703: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 706: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 709: astore 0
      // 70a: aload 0
      // 70b: invokestatic java/util/Iterator.hasNext ()Z
      // 70e: ifeq 8db
      // 711: aload 0
      // 712: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 715: checkcast net/minecraft/class_1297
      // 718: astore 5
      // 71a: aload 1
      // 71b: checkcast org/rusherhack/client/impl/Module_20654F
      // 71e: getfield org/rusherhack/client/impl/Module_20654F.C_028F Lorg/rusherhack/core/setting/BooleanSetting;
      // 721: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 724: checkcast java/lang/Boolean
      // 727: invokestatic java/lang/Boolean.booleanValue ()Z
      // 72a: aload 4
      // 72c: ifnonnull 82e
      // 72f: ifeq 81f
      // 732: goto 73c
      // 735: checkcast java/lang/Exception
      // 738: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 73b: athrow
      // 73c: aload 5
      // 73e: instanceof net/minecraft/class_1511
      // 741: aload 4
      // 743: ifnonnull 82e
      // 746: goto 750
      // 749: checkcast java/lang/Exception
      // 74c: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 74f: athrow
      // 750: ifeq 81f
      // 753: goto 75d
      // 756: checkcast java/lang/Exception
      // 759: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 75c: athrow
      // 75d: aload 5
      // 75f: checkcast net/minecraft/class_1511
      // 762: dup
      // 763: astore 6
      // 765: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 768: checkcast net/minecraft/class_310
      // 76b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 76e: bipush 1
      // 76f: dup
      // 770: pop2
      // 771: bipush 3
      // 772: bipush 4
      // 773: iand
      // 774: bipush 3
      // 775: bipush 5
      // 776: iand
      // 777: dup_x1
      // 778: dup
      // 779: pop2
      // 77a: istore 31
      // 77c: istore 32
      // 77e: astore 33
      // 780: checkcast net/minecraft/class_1511
      // 783: aload 33
      // 785: checkcast net/minecraft/class_1309
      // 788: iload 32
      // 78a: iload 31
      // 78c: invokestatic org/rusherhack/client/AbstractCommand$5.ColorSetting$10 (Lnet/minecraft/class_1511;Lnet/minecraft/class_1309;ZI)F
      // 78f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 792: checkcast net/minecraft/class_310
      // 795: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 798: invokestatic net/minecraft/class_746.method_6032 ()F
      // 79b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 79e: checkcast net/minecraft/class_310
      // 7a1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7a4: invokestatic net/minecraft/class_746.method_6067 ()F
      // 7a7: fadd
      // 7a8: fcmpl
      // 7a9: aload 4
      // 7ab: ifnonnull 82e
      // 7ae: iflt 81f
      // 7b1: goto 7bb
      // 7b4: checkcast java/lang/Exception
      // 7b7: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7ba: athrow
      // 7bb: aload 1
      // 7bc: aload 4
      // 7be: ifnonnull 80f
      // 7c1: goto 7cb
      // 7c4: checkcast java/lang/Exception
      // 7c7: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7ca: athrow
      // 7cb: checkcast org/rusherhack/client/impl/Module_20654F
      // 7ce: getfield org/rusherhack/client/impl/Module_20654F.ϛ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7d1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7d4: checkcast java/lang/Boolean
      // 7d7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 7da: ifeq 80e
      // 7dd: goto 7e7
      // 7e0: checkcast java/lang/Exception
      // 7e3: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7e6: athrow
      // 7e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7ea: checkcast net/minecraft/class_310
      // 7ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7f0: getstatic net/minecraft/class_1802.field_8288 Lnet/minecraft/class_1792;
      // 7f3: checkcast net/minecraft/class_1792
      // 7f6: invokestatic net/minecraft/class_746.method_24518 (Lnet/minecraft/class_1792;)Z
      // 7f9: ifeq 80e
      // 7fc: goto 806
      // 7ff: checkcast java/lang/Exception
      // 802: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 805: athrow
      // 806: return
      // 807: checkcast java/lang/Exception
      // 80a: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 80d: athrow
      // 80e: aload 1
      // 80f: ldc_w "\u0019M\b\u0002\f\b\u0016\u0019\u0011\f\u0014\u0001\u0001M\u0014\b\f\u0005\u0019\u0001X\u000e\n\u0014\u000b\u0019\u0019\u0001X\u0004\u000bM\u0011\u0003X\u001f\u0019\u0003\u001f\b"
      // 812: checkcast java/lang/String
      // 815: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 818: checkcast java/lang/String
      // 81b: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 81e: return
      // 81f: aload 1
      // 820: checkcast org/rusherhack/client/impl/Module_20654F
      // 823: getfield org/rusherhack/client/impl/Module_20654F.Rusherhack$123 Lorg/rusherhack/client/impl/C_0207;
      // 826: aload 5
      // 828: checkcast net/minecraft/class_1297
      // 82b: invokestatic org/rusherhack/client/impl/C_0207.f (Lnet/minecraft/class_1297;)Z
      // 82e: aload 4
      // 830: ifnonnull 845
      // 833: ifeq 70a
      // 836: goto 840
      // 839: checkcast java/lang/Exception
      // 83c: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 83f: athrow
      // 840: aload 5
      // 842: instanceof org/rusherhack/client/ListHudElementImpl5
      // 845: aload 4
      // 847: ifnonnull 884
      // 84a: ifeq 862
      // 84d: goto 857
      // 850: checkcast java/lang/Exception
      // 853: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 856: athrow
      // 857: aload 0
      // 858: goto 70b
      // 85b: checkcast java/lang/Exception
      // 85e: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 861: athrow
      // 862: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 865: checkcast net/minecraft/class_310
      // 868: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 86b: aload 5
      // 86d: checkcast net/minecraft/class_1297
      // 870: invokestatic net/minecraft/class_746.method_5739 (Lnet/minecraft/class_1297;)F
      // 873: aload 1
      // 874: checkcast org/rusherhack/client/impl/Module_20654F
      // 877: getfield org/rusherhack/client/impl/Module_20654F.G Lorg/rusherhack/core/setting/NumberSetting;
      // 87a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 87d: checkcast java/lang/Float
      // 880: invokestatic java/lang/Float.floatValue ()F
      // 883: fcmpg
      // 884: aload 4
      // 886: ifnonnull 89b
      // 889: ifgt 70a
      // 88c: goto 896
      // 88f: checkcast java/lang/Exception
      // 892: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 895: athrow
      // 896: aload 5
      // 898: invokestatic net/minecraft/class_1297.method_5805 ()Z
      // 89b: ifeq 70a
      // 89e: aload 5
      // 8a0: instanceof net/minecraft/class_1657
      // 8a3: aload 4
      // 8a5: ifnonnull 70e
      // 8a8: aload 5
      // 8aa: swap
      // 8ab: ifeq 8c1
      // 8ae: checkcast net/minecraft/class_1657
      // 8b1: invokestatic net/minecraft/class_1657.method_5476 ()Lnet/minecraft/class_2561;
      // 8b4: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 8b7: goto 8c7
      // 8ba: checkcast java/lang/Exception
      // 8bd: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 8c0: athrow
      // 8c1: checkcast net/minecraft/class_1297
      // 8c4: invokestatic org/rusherhack/client/api/utils/EntityUtils.getNameForEntity (Lnet/minecraft/class_1297;)Ljava/lang/String;
      // 8c7: astore 6
      // 8c9: aload 1
      // 8ca: aload 6
      // 8cc: ldc_w " is in range"
      // 8cf: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 8d4: checkcast java/lang/String
      // 8d7: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 8da: return
      // 8db: return
   }

   private void Ȉ(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 003: astore 4
      // 005: aload 0
      // 006: fload 1
      // 007: fstore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/Module_20654F
      // 00d: getfield org/rusherhack/client/impl/Module_20654F.C_016B Lorg/rusherhack/core/setting/BooleanSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast java/lang/Boolean
      // 016: invokestatic java/lang/Boolean.booleanValue ()Z
      // 019: aload 4
      // 01b: ifnonnull 047
      // 01e: ifeq 0a0
      // 021: goto 02b
      // 024: checkcast java/lang/Exception
      // 027: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02a: athrow
      // 02b: fload 0
      // 02c: aload 1
      // 02d: checkcast org/rusherhack/client/impl/Module_20654F
      // 030: getfield org/rusherhack/client/impl/Module_20654F.ա Lorg/rusherhack/core/setting/NumberSetting;
      // 033: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 036: checkcast java/lang/Float
      // 039: invokestatic java/lang/Float.floatValue ()F
      // 03c: fcmpl
      // 03d: goto 047
      // 040: checkcast java/lang/Exception
      // 043: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 046: athrow
      // 047: aload 4
      // 049: ifnonnull 066
      // 04c: ifgt 0a0
      // 04f: goto 059
      // 052: checkcast java/lang/Exception
      // 055: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 058: athrow
      // 059: fload 0
      // 05a: fconst_0
      // 05b: fcmpg
      // 05c: goto 066
      // 05f: checkcast java/lang/Exception
      // 062: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 065: athrow
      // 066: aload 4
      // 068: ifnonnull 08e
      // 06b: ifle 0a0
      // 06e: goto 078
      // 071: checkcast java/lang/Exception
      // 074: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 077: athrow
      // 078: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07b: checkcast net/minecraft/class_310
      // 07e: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 081: instanceof net/minecraft/class_418
      // 084: goto 08e
      // 087: checkcast java/lang/Exception
      // 08a: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08d: athrow
      // 08e: aload 4
      // 090: ifnonnull 0c0
      // 093: ifeq 0a1
      // 096: goto 0a0
      // 099: checkcast java/lang/Exception
      // 09c: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09f: athrow
      // 0a0: return
      // 0a1: aload 1
      // 0a2: aload 4
      // 0a4: ifnonnull 12e
      // 0a7: checkcast org/rusherhack/client/impl/Module_20654F
      // 0aa: getfield org/rusherhack/client/impl/Module_20654F.C_0234 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ad: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b0: checkcast java/lang/Boolean
      // 0b3: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0b6: goto 0c0
      // 0b9: checkcast java/lang/Exception
      // 0bc: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bf: athrow
      // 0c0: ifeq 12d
      // 0c3: getstatic net/minecraft/class_1802.field_8288 Lnet/minecraft/class_1792;
      // 0c6: bipush 3
      // 0c7: bipush 4
      // 0c8: iand
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: bipush 5
      // 0cd: bipush 2
      // 0ce: ishr
      // 0cf: dup
      // 0d0: dup
      // 0d1: pop2
      // 0d2: istore 10
      // 0d4: istore 11
      // 0d6: checkcast net/minecraft/class_1792
      // 0d9: iload 11
      // 0db: iload 10
      // 0dd: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getItemCount (Lnet/minecraft/class_1792;ZZ)I
      // 0e0: istore 5
      // 0e2: aload 4
      // 0e4: ifnonnull 14c
      // 0e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ea: checkcast net/minecraft/class_310
      // 0ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f0: getstatic net/minecraft/class_1802.field_8288 Lnet/minecraft/class_1792;
      // 0f3: checkcast net/minecraft/class_1792
      // 0f6: invokestatic net/minecraft/class_746.method_24518 (Lnet/minecraft/class_1792;)Z
      // 0f9: ifeq 12d
      // 0fc: goto 106
      // 0ff: checkcast java/lang/Exception
      // 102: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 105: athrow
      // 106: iload 5
      // 108: aload 1
      // 109: checkcast org/rusherhack/client/impl/Module_20654F
      // 10c: getfield org/rusherhack/client/impl/Module_20654F.e Lorg/rusherhack/core/setting/NumberSetting;
      // 10f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 112: checkcast java/lang/Integer
      // 115: invokestatic java/lang/Integer.intValue ()I
      // 118: if_icmplt 12d
      // 11b: goto 125
      // 11e: checkcast java/lang/Exception
      // 121: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 124: athrow
      // 125: return
      // 126: checkcast java/lang/Exception
      // 129: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12c: athrow
      // 12d: aload 1
      // 12e: dup
      // 12f: checkcast org/rusherhack/client/impl/Module_20654F
      // 132: getfield org/rusherhack/client/impl/Module_20654F.Û Ljava/text/DecimalFormat;
      // 135: fload 0
      // 136: f2d
      // 137: invokestatic java/text/DecimalFormat.format (D)Ljava/lang/String;
      // 13a: ldc_w "you only have "
      // 13d: swap
      // 13e: ldc_w " health left"
      // 141: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 146: checkcast java/lang/String
      // 149: invokestatic org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 14c: return
   }

   @Subscribe
   private void Rusherhack$65(EventLoadWorld var1) {
      Module_20654F var10 = this;
      double var8 = 65.0;
      var10.TextHudElementImpl16 = var8;
   }

   @Override
   public AbstractCommand createCommand() {
      return Module_646CB5();
   }

   private void C_0492(String var1) {
      String var9 = var1;
      Module_20654F var10 = this;
      String var8 = var9;
      var10.Rusherhack$128 = var8;
   }

   @Override
   public void onEnable() {
      double var7 = 65.0;
      this.TextHudElementImpl16 = var7;
   }

   @Override
   public String getMetadata() {
      return String.valueOf(Setting.getValue());
   }

   @Subscribe
   private void Mixin(EventPacket$Receive var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_20654F var6 = this;
      class_2596 var12;
      EventPacket$Receive var10001 = (var12 = EventPacket.getPacket()) instanceof class_2749;
      if (var4 == null) {
         if (var10001 != false) {
            class_2749 var5 = (class_2749)var12;
            if (var4 == null && Ҧ()) {
               return;
            }

            Ȉ(class_2749.method_11833());
            return;
         }

         var10001 = var1;
         boolean var10002 = EventPacket.getPacket() instanceof class_2661;
      }

      if (var10001 != false) {
         int var11 = 3 >> 1;
         var6.Module_14C56F = (var11 != 0);
      }
   }

   @Subscribe
   private void Ȗ(EventImpl10 var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      EventImpl10 var5 = var1;
      Module_20654F var6 = this;
      Object var10001 = Ҧ();
      if (var4 == null) {
         if (var10001 != 0) {
            return;
         }

         var10001 = var5;
         EventImpl10.Ä();
         class_1657.equals(Globals.mc.field_1724);
      }

      label40: {
         if (var4 == null) {
            if (var10001 == 0) {
               return;
            }

            if (var4 != null) {
               break label40;
            }

            var10001 = var6.C_03CE;
            Boolean var10002 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10001 == 0) {
            return;
         }
      }

      C_0492(DrawMode.$("~kr$oeqa'thtwac$f$sksaj"));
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
