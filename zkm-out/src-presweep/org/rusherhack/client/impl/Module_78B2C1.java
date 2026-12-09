package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10583;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1420;
import net.minecraft.class_1429;
import net.minecraft.class_1480;
import net.minecraft.class_1493;
import net.minecraft.class_1501;
import net.minecraft.class_151;
import net.minecraft.class_1569;
import net.minecraft.class_1588;
import net.minecraft.class_1628;
import net.minecraft.class_1676;
import net.minecraft.class_1688;
import net.minecraft.class_1690;
import net.minecraft.class_2596;
import net.minecraft.class_3988;
import net.minecraft.class_4836;
import net.minecraft.class_4838;
import net.minecraft.class_5354;
import net.minecraft.class_7298;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import net.minecraft.class_9866;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_78B2C1 extends Module implements Entities {
   public final BooleanSetting ColorSetting$9;
   private final BooleanSetting Rusherhack$130;
   private final BooleanSetting ClickableImpl;
   private final BooleanSetting C_03F3;
   private final BooleanSetting RenderImpl6;
   private final BooleanSetting ResizeableWindowImpl3;
   private final BooleanSetting Ǒ;
   private final BooleanSetting ƒ;
   private final BooleanSetting ResizeableHudElementImpl5;
   private final BooleanSetting C_04A7;
   private final BooleanSetting Ɵ;
   private final BooleanSetting TextHudElementImpl14;
   public static Module_78B2C1 Rusherhack$46;
   private final BooleanSetting ý;
   private final BooleanSetting ʋ;
   private final BooleanSetting Module_812704;
   private final BooleanSetting PopupWindowImpl;
   private final BooleanSetting C_04A5;
   private final BooleanSetting c;
   private final BooleanSetting shutdownCommand;
   private final BooleanSetting Rusherhack$115;
   private final BooleanSetting ϴ;
   private final BooleanSetting Ԡ;
   private final BooleanSetting ң;
   public final NumberSetting<Float> Module_BA5656;
   private final BooleanSetting C_014A;
   private final BooleanSetting Я;
   private final BooleanSetting C_0293;
   private final BooleanSetting Ȉ;
   private final BooleanSetting Ѝ;
   private final BooleanSetting Ӄ;
   private final BooleanSetting Rusherhack$54;
   private final BooleanSetting C_027A;
   private final BooleanSetting Η;
   private final BooleanSetting Ώ;
   private final BooleanSetting Ě;
   private final BooleanSetting Module_F6F54C;
   private final BooleanSetting C_01B2;
   private final BooleanSetting Ǹ;
   private final BooleanSetting Module_2DCCF9;
   private final BooleanSetting Module_7C0FA7;
   public final NumberSetting<Float> Module_228DA0;
   private final BooleanSetting C_045C;
   private final BooleanSetting J;
   private final BooleanSetting C_0183;
   private final BooleanSetting C_0104;
   private final BooleanSetting Α;
   private final BooleanSetting Module_F4C8D7;
   private final BooleanSetting ɧ;
   private final BooleanSetting Module_5F6448;
   private final BooleanSetting ϰ;
   private final BooleanSetting C_0201;
   private final BooleanSetting ƅ;
   private final BooleanSetting i;
   public final NullSetting ListHudElementImpl2;
   private final BooleanSetting ө;
   private final BooleanSetting ÿ;
   private final BooleanSetting Ά;
   public final EnumSetting<Ы> C_0430;
   private final BooleanSetting RusherhackImpl44;
   private final BooleanSetting Ͷ;
   private final NullSetting Module_3DA9FF;
   private final BooleanSetting RusherhackImpl55;
   private final BooleanSetting Rusherhack$67;
   private final BooleanSetting Ս;
   private final BooleanSetting Ċ;
   private static final long a = 88745059372795L;
   private static final Map f = new HashMap(13);
   private static final long g;

   @Override
   public boolean isNeutralMob(class_1297 var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      class_1297 var5 = var1;
      if (isHostileMob(var5)) {
         int var10001 = 3 ^ 3;
         boolean var8 = true;
         return (var10001 != 0);
      } else if (var5 instanceof class_1501) {
         int var7 = 5 >> 2;
         return (5 >> 2 != 0);
      } else if (!(var5 instanceof class_5354) && !(var5 instanceof class_1628) && !(var5 instanceof class_4836)) {
         boolean var6 = true;
         return false;
      } else {
         boolean var10003 = true;
         return true;
      }
   }

   @Subscribe
   private void ŋ(EventPacket$Receive var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      class_2596 var5;
      class_2596 var10001 = var5 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_8143)) {
            return;
         }

         var10001 = var5;
      }

      class_8143 var6 = (class_8143)var10001;
      if (var4 != null) {
         class_8143.comp_1267();
         if (Globals.mc.field_1724 != class_746.method_5628()) {
            return;
         }
      }

      class_1282 var8;
      if (var4 == null || (var8 = class_8143.method_49071(Globals.mc.field_1687)) != null) {
         class_1297 var9;
         class_1297 var10003 = var9 = class_1282.method_5529();
         if (var4 != null) {
            if (!(var10003 instanceof class_5354)) {
               return;
            }

            var10003 = var9;
         }

         class_5354 var7 = (class_5354)var10003;
         if (var4 != null && !class_5354.method_29511()) {
            class_5354.method_75131(g);
         }

         if (var4 == null || class_5354.method_29508() == null) {
            class_5354.method_29513(class_10583.method_73299(Globals.mc.field_1724));
         }
      }
   }

   @Override
   public boolean isProjectileEntity(class_1297 var1) {
      class_1297 var2 = var1;
      return var2 instanceof class_1676;
   }

   @Override
   public boolean isVehicleEntity(class_1297 var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      class_1297 var5 = var1;
      if (!(var5 instanceof class_1688) && !(var5 instanceof class_1690)) {
         boolean var6 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   @Override
   public boolean isPassiveMob(class_1297 var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      class_1297 var5 = var1;
      if (isHostileMob(var5)) {
         int var6 = 2 & 5;
         boolean var9 = true;
         return (var6 != 0);
      } else if (var5 instanceof class_1501) {
         int var10001 = 3 ^ 3;
         boolean var8 = true;
         return (var10001 != 0);
      } else if (!(var5 instanceof class_1429)
         && !(var5 instanceof class_1480)
         && !(var5 instanceof class_9866)
         && !(var5 instanceof class_3988)
         && !(var5 instanceof class_7298)
         && !(var5 instanceof class_1420)) {
         boolean var7 = true;
         return false;
      } else {
         boolean var10003 = true;
         return true;
      }
   }

   @Override
   public boolean isHostileMob(class_1297 var1) {
      Setting[] var4;
      class_1588 var10000;
      var4 = Rusherhack$6.ʋ();
      var7 = var1;
      var10000 = var7 instanceof class_1628;
      label138:
      if (var4 != null) {
         if (var10000 != false) {
            class_1628 var5;
            var10000 = var5 = (class_1628)var7;
            float var21;
            int var10001 = (var21 = class_1628.method_5718() - 0.5F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
            if (var4 == null) {
               break label138;
            }

            if (var10001 < 0) {
               int var10003 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var10000 = var7 instanceof class_4836;
      }

      label131:
      if (var4 != null) {
         if (var10000 != false) {
            class_4836 var8;
            var10000 = var8 = (class_4836)var7;
            boolean var11 = class_4836.method_6109();
            if (var4 == null) {
               break label131;
            }

            if (!var11) {
               var11 = class_4838.method_63665(Globals.mc.field_1724);
               if (var4 == null) {
                  break label131;
               }

               if (!var11) {
                  int var17 = 2 ^ 3;
                  return true ^ true;
               }
            }
         }

         var10000 = var7 instanceof class_5354;
      }

      if (var4 != null) {
         if (var10000 != false) {
            label144: {
               class_1297 var14;
               label145: {
                  class_5354 var9 = (class_5354)var7;
                  boolean var13 = class_746.method_33190();
                  if (var4 != null) {
                     if (!var13) {
                        int var16 = 3 & 4;
                        boolean var20 = true;
                        return (var16 != 0);
                     }

                     var14 = var7;
                     if (var4 == null) {
                        break label145;
                     }

                     var13 = var7 instanceof class_1493;
                  }

                  if (!var13) {
                     break label144;
                  }

                  var14 = var7;
               }

               class_1493 var6 = (class_1493)var14;
               if (var4 != null && class_1493.method_6171(Globals.mc.field_1724) && var4 != null && class_1493.method_6181()) {
                  int var19 = 2 & 5;
                  boolean var10005 = true;
                  return (var19 != 0);
               }
            }

            class_10583 var10002 = class_5354.method_29508();
            if (var4 == null) {
               return class_10583.method_66256(Globals.mc.field_1724);
            }

            if (var10002 != null) {
               class_5354.method_29508();
               return class_10583.method_66256(Globals.mc.field_1724);
            }
         }

         var10000 = var7 instanceof class_1308;
      }

      if (var4 != null) {
         if (var10000 != false) {
            class_1308 var10;
            var10000 = var10 = (class_1308)var7;
            boolean var15 = class_1308.method_6510();
            if (var4 == null) {
               return (boolean)var10000;
            }

            if (var15) {
               int var18 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         var10000 = var7 instanceof class_1569;
      }

      return (boolean)var10000;
   }

   public Module_78B2C1() {
      super(CommandUtils.$("\bO9H9H(R"), Scrollbar.$("\rS H<S\"\u001c+R:U:EnL<Y(Y<Y _+O"), ModuleCategory.CLIENT);
      String var10054 = CommandUtils.$("\u001d@>R$W(R");
      int var10057 = 3 & 5;
      this.ϴ = new BooleanSetting(var10054, true & true);
      String var10053 = Scrollbar.$("\u000fP\"]7O");
      int var10056 = 5 >> 2;
      this.Module_2DCCF9 = new BooleanSetting(var10053, Boolean.valueOf((5 >> 2 != 0)));
      String var10052 = CommandUtils.$("\fY\"M\"U!R");
      int var10055 = 5 >> 2;
      this.ϰ = new BooleanSetting(var10052, Boolean.valueOf((5 >> 2 != 0)));
      String var10051 = Scrollbar.$("\f]:O");
      int var81 = 3 & 5;
      this.C_03F3 = new BooleanSetting(var10051, true & true);
      String var10050 = CommandUtils.$("\u000e@ D!R");
      int var80 = 3 >> 1;
      this.RusherhackImpl44 = new BooleanSetting(var10050, Boolean.valueOf((3 >> 1 != 0)));
      String var10049 = Scrollbar.$("\rT'_%Y O");
      int var79 = 5 >> 2;
      this.C_0183 = new BooleanSetting(var10049, Boolean.valueOf((5 >> 2 != 0)));
      String var10048 = CommandUtils.$("\u000eN:R");
      int var78 = 2 ^ 3;
      this.ƒ = new BooleanSetting(var10048, true ^ true);
      String var10047 = Scrollbar.$("z!D+O");
      int var77 = 4 ^ 5;
      this.Ȉ = new BooleanSetting(var10047, true ^ true);
      String var10046 = CommandUtils.$("n.D!N9R");
      int var76 = 3 >> 1;
      this.PopupWindowImpl = new BooleanSetting(var10046, Boolean.valueOf((3 >> 1 != 0)));
      String var10045 = Scrollbar.$("\u001e] X/O");
      int var75 = 3 >> 1;
      this.Ս = new BooleanSetting(var10045, Boolean.valueOf((3 >> 1 != 0)));
      String var10044 = CommandUtils.$("\u001dH*R");
      int var74 = 5 >> 2;
      this.Α = new BooleanSetting(var10044, Boolean.valueOf((5 >> 2 != 0)));
      String var10043 = Scrollbar.$("n/^,U:O");
      int var73 = 3 & 5;
      this.Rusherhack$130 = new BooleanSetting(var10043, true & true);
      String var10042 = CommandUtils.$("r%D(Q");
      int var72 = 2 ^ 3;
      this.C_0293 = new BooleanSetting(var10042, true ^ true);
      String var10041 = Scrollbar.$("h;N:P+O");
      int var71 = 3 & 5;
      this.Ѝ = new BooleanSetting(var10041, true & true);
      String var10040 = CommandUtils.$("w$M!@*D?R");
      int var70 = 2 ^ 3;
      this.Ώ = new BooleanSetting(var10040, true ^ true);
      String var10039 = Scrollbar.$("\u0006S<O+O");
      int var69 = 2 ^ 3;
      this.Rusherhack$54 = new BooleanSetting(var10039, true ^ true);
      String var10038 = CommandUtils.$("e\"O&D4R");
      int var68 = 2 ^ 3;
      this.Ͷ = new BooleanSetting(var10038, true ^ true);
      String var10037 = Scrollbar.$("q;P+O");
      int var67 = 5 >> 2;
      this.RenderImpl6 = new BooleanSetting(var10037, Boolean.valueOf((5 >> 2 != 0)));
      String var10036 = CommandUtils.$("\u0001M,L,R");
      int var66 = 3 & 5;
      this.Ǹ = new BooleanSetting(var10036, true & true);
      String var10035 = Scrollbar.$("l/N<S:O");
      int var65 = 4 ^ 5;
      this.Ӄ = new BooleanSetting(var10035, true ^ true);
      String var10034 = CommandUtils.$("n.D,O$B");
      int var64 = 2 ^ 3;
      this.ý = new BooleanSetting(var10034, true ^ true);
      String var10033 = Scrollbar.$("\u001dM;U*O");
      int var63 = 3 & 5;
      this.J = new BooleanSetting(var10033, true & true);
      String var10032 = CommandUtils.$("\u0003D8U?@!R");
      int var62 = 2 ^ 3;
      this.Ě = new BooleanSetting(var10032, true ^ true);
      String var10031 = Scrollbar.$("\fY+O");
      int var61 = 4 ^ 5;
      this.ң = new BooleanSetting(var10031, true ^ true);
      String var10030 = CommandUtils.$("\u001aN!W(R");
      int var60 = 3 >> 1;
      this.Ά = new BooleanSetting(var10030, Boolean.valueOf((3 >> 1 != 0)));
      String var10029 = Scrollbar.$("\u0007N!R\tS\"Y#O");
      int var59 = 3 >> 1;
      this.Module_F4C8D7 = new BooleanSetting(var10029, Boolean.valueOf((3 >> 1 != 0)));
      String var10028 = CommandUtils.$("\bO)D?L(O");
      int var58 = 4 ^ 5;
      this.RusherhackImpl55 = new BooleanSetting(var10028, true ^ true);
      String var10027 = Scrollbar.$("\u0014S#^'Y\u001eU)Q+R");
      int var57 = 4 ^ 5;
      this.Module_812704 = new BooleanSetting(var10027, true ^ true);
      String var10026 = CommandUtils.$("\u001dN!@?c(@?R");
      int var56 = 2 ^ 3;
      this.c = new BooleanSetting(var10026, true ^ true);
      String var10025 = Scrollbar.$("\u0006S=H'P+O");
      int var55 = 3 & 5;
      this.ɧ = new BooleanSetting(var10025, true & true);
      String var10024 = CommandUtils.$("{\"L/H(R");
      int var54 = 3 & 5;
      this.ClickableImpl = new BooleanSetting(var10024, true & true);
      String var10023 = Scrollbar.$("\rN+Y>Y<O");
      int var53 = 3 & 5;
      this.ÿ = new BooleanSetting(var10023, true & true);
      String var10022 = CommandUtils.$("\u000eS(D=D?R");
      int var52 = 4 ^ 5;
      this.Ɵ = new BooleanSetting(var10022, true ^ true);
      String var10021 = Scrollbar.$("o>U*Y<O");
      int var51 = 3 >> 1;
      this.Module_F6F54C = new BooleanSetting(var10021, Boolean.valueOf((3 >> 1 != 0)));
      String var10020 = CommandUtils.$("v$U%D?r&D!D9N#R");
      int var50 = 3 >> 1;
      this.ʋ = new BooleanSetting(var10020, Boolean.valueOf((3 >> 1 != 0)));
      String var10019 = Scrollbar.$("\fP/F+O");
      int var49 = 3 & 5;
      this.ResizeableWindowImpl3 = new BooleanSetting(var10019, true & true);
      String var10018 = CommandUtils.$("\u0004M!@*D?R");
      int var48 = 5 >> 2;
      this.Ċ = new BooleanSetting(var10018, Boolean.valueOf((5 >> 2 != 0)));
      String var10017 = Scrollbar.$("j+D+O");
      int var47 = 3 & 5;
      this.ƅ = new BooleanSetting(var10017, true & true);
      String var10016 = CommandUtils.$("v$U.I(R");
      int var46 = 5 >> 2;
      this.Rusherhack$67 = new BooleanSetting(var10016, Boolean.valueOf((5 >> 2 != 0)));
      String var10015 = Scrollbar.$("\u001dP'Q+O");
      int var45 = 2 ^ 3;
      this.Η = new BooleanSetting(var10015, true ^ true);
      String var10014 = CommandUtils.$("\u001eH!W(S+H>I");
      int var42 = 4 ^ 5;
      this.C_014A = new BooleanSetting(var10014, true ^ true);
      String var10013 = Scrollbar.$("{;]<X'] O");
      int var40 = 2 ^ 3;
      this.Module_7C0FA7 = new BooleanSetting(var10013, true ^ true);
      String var10012 = CommandUtils.$("d#E(S H9D");
      int var38 = 2 ^ 3;
      this.C_045C = new BooleanSetting(var10012, true ^ true);
      String var10011 = Scrollbar.$("\tT/O:O");
      int var34 = 5 >> 2;
      this.C_04A7 = new BooleanSetting(var10011, Boolean.valueOf((5 >> 2 != 0)));
      String var10010 = CommandUtils.$("\u001eI8M&D?R");
      int var31 = 4 ^ 5;
      this.Ԡ = new BooleanSetting(var10010, true ^ true);
      String var10009 = Scrollbar.$("\u001dH<]7O");
      int var28 = 2 ^ 3;
      this.C_027A = new BooleanSetting(var10009, true ^ true);
      this.Module_3DA9FF = new NullSetting(CommandUtils.$("`#F?X\u0003D8U?@!R"));
      String var10007 = Scrollbar.$("\u0019S\"J+O");
      int var24 = 4 ^ 5;
      this.ResizeableHudElementImpl5 = new BooleanSetting(var10007, true ^ true);
      String var10006 = CommandUtils.$("\u0017N C$D\u001dH*L(O");
      int var21 = 2 ^ 3;
      this.Ǒ = new BooleanSetting(var10006, true ^ true);
      String var10005 = Scrollbar.$("\u000bR*Y<Q+R");
      int var10008 = 2 ^ 3;
      this.TextHudElementImpl14 = new BooleanSetting(var10005, true ^ true);
      String var10004 = CommandUtils.$("\u0004S\"O\nN!D R");
      int var14 = 2 ^ 3;
      this.i = new BooleanSetting(var10004, true ^ true);
      String var10003 = Scrollbar.$("\fS=O+O");
      int var9 = 2 ^ 3;
      this.Rusherhack$115 = new BooleanSetting(var10003, true ^ true);
      Rusherhack$6.ʋ();
      var10014 = CommandUtils.$("d#E(S\tS,F\"O");
      int var43 = 3 >> 1;
      this.shutdownCommand = new BooleanSetting(var10014, Boolean.valueOf((3 >> 1 != 0)));
      var10014 = Scrollbar.$("k'H&Y<O");
      int var44 = 2 ^ 3;
      this.Module_5F6448 = new BooleanSetting(var10014, true ^ true);
      var10013 = CommandUtils.$("q?N'D.U$M(R");
      int var41 = 3 >> 1;
      this.C_04A5 = new BooleanSetting(var10013, Boolean.valueOf((3 >> 1 != 0)));
      var10012 = Scrollbar.$("o&I\"W+N\fI\"P+H");
      int var39 = 3 & 5;
      this.C_0104 = new BooleanSetting(var10012, true & true);
      var10011 = CommandUtils.$("g$S(C,M!R");
      int var37 = 2 ^ 3;
      this.ө = new BooleanSetting(var10011, true ^ true);
      var10010 = Scrollbar.$("\u0018Y&U-P+O");
      int var33 = 2 ^ 3;
      this.C_01B2 = new BooleanSetting(var10010, true ^ true);
      var10009 = CommandUtils.$("c\"@9R");
      int var30 = 3 >> 1;
      this.C_0201 = new BooleanSetting(var10009, Boolean.valueOf((3 >> 1 != 0)));
      String var19 = Scrollbar.$("q'R+_/N:O");
      int var27 = 5 >> 2;
      this.Я = new BooleanSetting(var19, Boolean.valueOf((5 >> 2 != 0)));
      this.ListHudElementImpl2 = new NullSetting(CommandUtils.$("g,J(q!@4D?R"));
      var10006 = Scrollbar.$("\n]#])Y");
      int var23 = 5 >> 2;
      this.ColorSetting$9 = new BooleanSetting(var10006, Boolean.valueOf((5 >> 2 != 0)));
      this.C_0430 = new EnumSetting<>(CommandUtils.$("\u0000N;D D#U"), Ы.OFF);
      (new NumberSetting<Float>(Scrollbar.$("\u001c]*U;O"), 5.0F, 0.1F, 10.0F)).Module_228DA0 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == Ы.CIRCLE) {
            int var1 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      Module_78B2C1 var3 = this;
      (new NumberSetting<Float>(CommandUtils.$("r=D(E"), 1.0F, 0.1F, 5.0F)).Module_BA5656 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() != Ы.OFF) {
            int var1 = 3 & 5;
            return true & true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      Rusherhack$46 = this;
      boolean var6 = true;
      Setting[] var4 = new Setting[4];
      boolean var7 = true;
      int var8 = 3 & 4;
      boolean var15 = true;
      var4[var8] = this.ColorSetting$9;
      int var16 = 4 ^ 5;
      var4[4 ^ 5] = this.C_0430;
      boolean var17 = true;
      var4[2] = this.Module_228DA0;
      boolean var18 = true;
      var4[3] = this.Module_BA5656;
      Setting.addSubSettings(var4);
      int var11 = 2 ^ 3;
      Setting[] var5 = new Setting[2 ^ 3];
      boolean var12 = true;
      int var13 = 3 >> 2;
      boolean var20 = true;
      var5[var13] = this.ListHudElementImpl2;
      Module.registerSettings(var5);
      if (var3 == null) {
         Setting.Ǭ(true);
      }
   }

   static {
      long var5 = a ^ 9489330050907L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4015318866551232115L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      g = var7;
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
