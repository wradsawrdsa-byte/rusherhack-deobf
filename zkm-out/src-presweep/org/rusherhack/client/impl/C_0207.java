package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1321;
import net.minecraft.class_1496;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_6025;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;

public class C_0207 extends NullSetting implements Globals {
   public BooleanSetting Module_3DA9FF;
   public BooleanSetting Rusherhack$44;
   public BooleanSetting C_03D8;
   public BooleanSetting Ɉ;
   public BooleanSetting testCommand;
   public BooleanSetting C_0221;
   public boolean Ë;
   public BooleanSetting Render$18;
   public BooleanSetting Ҥ;
   public BooleanSetting Ċ;
   public BooleanSetting Module_F6F54C;
   public BooleanSetting Ѩ;
   public BooleanSetting Rusherhack$113;
   public BooleanSetting Ɏ;
   public BooleanSetting Module_E23B24;
   public BooleanSetting ResizeableHudElementImpl5;
   public BooleanSetting C_00CC;
   private static int[] Module_271E7A;
   private static final Map k = new HashMap(13);

   public C_0207 Ѷ(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.Ѩ != null) {
            Setting.getSubSettings();
            List.remove(var11.Ѩ);
         }

         var12 = var11;
         int var10001 = 3 >> 1;
         BooleanSetting var9 = new BooleanSetting(RusherhackImpl31.p("\u0002-96#./1"), var10);
         var11.Ѩ = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 3 >> 2;
         boolean var10005 = true;
         var13[var10003] = var11.Ѩ;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   public C_0207 Є(boolean var1, boolean var2) {
      int[] var5;
      int var8;
      int var10001;
      int var10002;
      label82: {
         var5 = CommandImpl14();
         var6 = var1;
         var7 = this;
         var10001 = 5 >> 2;
         var8 = 5 >> 2;
         var10002 = var6;
         if (var5 == null) {
            if (var6 == 0) {
               var10002 = 5 >> 2;
               int var10 = 5 >> 2;
               var8 = var6;
               break label82;
            }

            var10002 = 0;
            boolean var10004 = true;
         }

         var8 = var6;
      }

      int var11;
      label76: {
         ό((var10001 != 0), (var10002 != 0), (var8 != 0), (var6 != 0), (var6 != 0));
         int var10005 = 4 ^ 5;
         Ѷ(true ^ true);
         var8 = var6;
         if (var5 == null) {
            if (var6 == 0) {
               var8 = 5 >> 2;
               var10005 = 5 >> 2;
               var11 = var6;
               break label76;
            }

            var8 = 0;
            boolean var13 = true;
         }

         var11 = var6;
      }

      label70: {
         C_03EC((var8 != 0), (var11 != 0));
         var11 = var6;
         if (var5 == null) {
            if (var6 == 0) {
               var11 = 3 >> 1;
               int var16 = 3 >> 1;
               break label70;
            }

            var11 = 0;
         }

         boolean var10006 = true;
      }

      int var15;
      label64: {
         C_016B((var11 != 0));
         var15 = var6;
         if (var5 == null) {
            if (var6 == 0) {
               var15 = 5 >> 2;
               int var18 = 5 >> 2;
               break label64;
            }

            var15 = 0;
         }

         boolean var10007 = true;
      }

      C_04B6((var15 != 0));
      if (var5 == null) {
         if (var6 == 0) {
            int var17 = 3 >> 2;
            boolean var19 = true;
            Module_2F0796((var17 != 0));
            int var20 = 3 >> 1;
            ListItemContent$5((3 >> 1 != 0));
            int var10012 = 5 >> 2;
            ŕ((5 >> 2 != 0));
            Ә(var2);
            return var7;
         }

         RusherhackImpl54();
         int var10008 = 5 >> 3;
         boolean var10010 = true;
         ʑ((var10008 != 0));
      }

      if (var5 != null) {
         Setting.Ǭ(!Setting.ԉ());
      }

      return var7;
   }

   public boolean f(class_1297 var1) {
      int[] var4 = CommandImpl14();
      class_1297 var8 = var1;
      C_0207 var9 = this;
      org.rusherhack.client.GlobalsImpl4 var10001 = class_1297.method_5805();
      if (var4 == null) {
         if (var10001 == false) {
            int var17 = 3 ^ 3;
            boolean var26 = true;
            return (var17 != 0);
         }

         var10001 = var9.Ë;
      }

      label597:
      if (var4 == null) {
         if (var10001 != false) {
            var10001 = var8 instanceof class_1309;
            if (var4 != null) {
               break label597;
            }

            if (var10001 != false) {
               class_1309 var5;
               var10001 = var5 = (class_1309)var8;
               int var10002 = class_1309.method_29504();
               if (var4 != null) {
                  break label597;
               }

               if (var10002) {
                  var10002 = 5 >> 3;
                  boolean var10004 = true;
                  return (var10002 != 0);
               }
            }
         }

         var10001 = var8 instanceof class_746;
      }

      label602: {
         label603: {
            if (var4 == null) {
               if (var10001 != false) {
                  label605: {
                     if (var4 == null) {
                        if (var9.C_0221 == null) {
                           break label605;
                        }

                        Setting.getValue();
                     }

                     boolean var21 = Boolean.booleanValue();
                     if (var4 != null) {
                        return var21;
                     }

                     if (var21) {
                        int var38 = 2 ^ 3;
                        return true ^ true;
                     }
                  }

                  boolean var39 = true;
                  return false;
               }

               var10001 = var8;
               if (var4 != null) {
                  break label603;
               }

               var10001 = var8 instanceof org.rusherhack.client.GlobalsImpl4;
            }

            if (var10001 == false) {
               break label602;
            }

            var10001 = var8;
         }

         org.rusherhack.client.GlobalsImpl4 var10 = var10001;
         int var19 = org.rusherhack.client.GlobalsImpl4.ī();
         if (var4 != null) {
            return (var19 != 0);
         }

         if (!var19) {
            var19 = 2 & 5;
            boolean var37 = true;
            return (var19 != 0);
         }
      }

      label607: {
         class_746 var16 = Globals.mc.field_1724;
         if (var4 == null) {
            if (Globals.mc.field_1724 == null) {
               break label607;
            }

            var16 = Globals.mc.field_1724;
            class_746.method_5854();
         }

         if (var4 == null) {
            if (var16 == null) {
               break label607;
            }

            class_746.method_5854();
         }

         int var20 = class_1297.equals(var8);
         if (var4 != null) {
            return (var20 != 0);
         }

         if (var20) {
            var20 = 3 >> 2;
            boolean var27 = true;
            return (var20 != 0);
         }
      }

      label609: {
         if (var4 == null) {
            if (var9.Ҥ == null) {
               break label609;
            }

            Setting.getValue();
         }

         class_1297 var10003 = Boolean.booleanValue();
         if (var4 == null) {
            if (var10003 == false) {
               break label609;
            }

            var10003 = var8 instanceof class_1657;
         }

         if (var4 == null) {
            if (var10003 != false) {
               break label609;
            }

            var10003 = var8;
            class_1297.method_16914();
         }

         if (var4 != null) {
            return (boolean)var10003;
         }

         if (var10003 != false) {
            int var79 = 3 ^ 3;
            boolean var10005 = true;
            return (var79 != 0);
         }
      }

      class_1297 var23;
      label666: {
         Entities var11 = RusherHackAPI.entities();
         BooleanSetting var22 = var9.Render$18;
         if (var4 == null) {
            if (var9.Render$18 != null) {
               var23 = var8;
               if (var4 != null) {
                  break label666;
               }

               if (var8 instanceof class_1657) {
                  var23 = var8;
                  break label666;
               }
            }

            var22 = var9.Ѩ;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var28 = Entities.isHostileMob(var8);
               if (var4 != null) {
                  return var28;
               }

               if (var28) {
                  BooleanSetting var73 = var9.Ѩ;
                  Boolean var44 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var73;
               }
            }

            var22 = var9.Ċ;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var29 = Entities.isNeutralMob(var8);
               if (var4 != null) {
                  return var29;
               }

               if (var29) {
                  BooleanSetting var74 = var9.Ċ;
                  Boolean var43 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var74;
               }
            }

            var22 = var9.ResizeableHudElementImpl5;
         }

         if (var4 == null) {
            if (var22 != null && Entities.isPassiveMob(var8)) {
               if (var4 == null) {
                  if (var9.Rusherhack$44 != null) {
                     Boolean var42 = (Boolean)Setting.getValue();
                     boolean var49 = Boolean.booleanValue();
                     if (var4 != null) {
                        return var42;
                     }

                     if (var49) {
                        var50 = var8 instanceof class_1321;
                        label441:
                        if (var4 == null) {
                           if (var50 != false) {
                              class_1321 var6;
                              var50 = var6 = (class_1321)var8;
                              int var10007 = class_1321.method_6181();
                              if (var4 != null) {
                                 break label441;
                              }

                              if (var10007) {
                                 var10007 = 3 >> 2;
                                 boolean var10009 = true;
                                 return (var10007 != 0);
                              }
                           }

                           var50 = var8 instanceof class_1496;
                        }

                        label433:
                        if (var4 == null) {
                           if (var50 != false) {
                              class_1496 var12;
                              var50 = var12 = (class_1496)var8;
                              int var55 = class_1496.method_6727();
                              if (var4 != null) {
                                 break label433;
                              }

                              if (var55) {
                                 var55 = 3 >> 2;
                                 boolean var63 = true;
                                 return (var55 != 0);
                              }
                           }

                           var50 = var8 instanceof class_6025;
                        }

                        if (var4 != null) {
                           return var42;
                        }

                        if (var50 != false) {
                           class_6025 var13 = (class_6025)var8;
                           class_10583 var57 = class_6025.method_66287();
                           if (var4 != null) {
                              return Boolean.booleanValue();
                           }

                           if (var57 != null) {
                              int var58 = 3 ^ 3;
                              boolean var64 = true;
                              return (var58 != 0);
                           }
                        }
                     }
                  }

                  Setting.getValue();
               }

               return Boolean.booleanValue();
            }

            var22 = var9.Ɏ;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var30 = Entities.isVehicleEntity(var8);
               if (var4 != null) {
                  return var30;
               }

               if (var30) {
                  BooleanSetting var75 = var9.Ɏ;
                  Boolean var41 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var75;
               }
            }

            var22 = var9.C_03D8;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var24 = var8 instanceof class_1511;
               if (var4 != null) {
                  return var24;
               }

               if (var24) {
                  BooleanSetting var71 = var9.C_03D8;
                  Boolean var34 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var71;
               }
            }

            var22 = var9.Ɉ;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var25 = var8 instanceof class_1542;
               if (var4 != null) {
                  return var25;
               }

               if (var25) {
                  BooleanSetting var72 = var9.Ɉ;
                  Boolean var33 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var72;
               }
            }

            var22 = var9.Module_3DA9FF;
         }

         if (var4 == null) {
            if (var22 != null) {
               boolean var31 = Entities.isProjectileEntity(var8);
               if (var4 != null) {
                  return var31;
               }

               if (var31) {
                  BooleanSetting var76 = var9.Module_3DA9FF;
                  Boolean var40 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  return (boolean)var76;
               }
            }

            var22 = var9.C_00CC;
         }

         label620: {
            if (var4 == null) {
               if (var22 == null) {
                  break label620;
               }

               Setting.getValue();
            }

            boolean var32 = Boolean.booleanValue();
            if (var4 != null) {
               return var32;
            }

            if (var32) {
               int var10006 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         boolean var48 = true;
         return false;
      }

      class_1657 var7 = (class_1657)var23;
      if (var4 == null) {
         Boolean var35 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var47 = 5 >> 3;
            boolean var62 = true;
            return (var47 != 0);
         }
      }

      label415:
      if (var4 != null || var9.Render$18 != null) {
         Z var36 = Setting.isHidden();
         if (var4 == null) {
            if (var36 != 0) {
               break label415;
            }

            var36 = var9.Module_F6F54C;
            Boolean var45 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 == null) {
            if (var36 == 0) {
               break label415;
            }

            var36 = var7;
            class_1657.method_68878();
         }

         if (var4 != null) {
            return (boolean)var36;
         }

         if (var36 != 0) {
            var36 = 3 ^ 3;
            boolean var51 = true;
            return (var77 != 0);
         }
      }

      BooleanSetting var46;
      label397: {
         IRelationManager var14 = RusherHackAPI.getRelationManager();
         if (var4 == null && var9.testCommand != null) {
            var46 = Setting.isHidden();
            if (var4 != null) {
               break label397;
            }

            if (var46 == false) {
               var46 = var9.testCommand;
               Boolean var52 = (Boolean)Setting.getValue();
               boolean var59 = Boolean.booleanValue();
               if (var4 != null) {
                  break label397;
               }

               if (var59) {
                  class_1657.method_5477();
                  int var10010 = IRelationManager.isFriend(class_2561.getString());
                  if (var4 != null) {
                     break label397;
                  }

                  if (var10010) {
                     var10010 = 2 & 5;
                     boolean var10012 = true;
                     return (var10010 != 0);
                  }
               }
            }
         }

         var46 = EnumSetting$2();
      }

      if (var4 == null) {
         if (var46 != false) {
            var46 = var9.Module_E23B24;
            Boolean var53 = (Boolean)Setting.getValue();
            boolean var60 = Boolean.booleanValue();
            if (var4 != null) {
               return (boolean)var46;
            }

            if (var60) {
               class_1657.method_5477();
               int var66 = IRelationManager.isEnemy(class_2561.getString());
               if (var4 != null) {
                  return (boolean)var46;
               }

               if (!var66) {
                  var66 = 3 >> 2;
                  boolean var68 = true;
                  return (var66 != 0);
               }
            }
         }

         var46 = true;
         boolean var61 = true;
      }

      return (boolean)var46;
   }

   public C_0207 ListItemContent$5(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.Ɉ != null) {
            Setting.getSubSettings();
            List.remove(var11.Ɉ);
         }

         var12 = var11;
         int var10001 = 4 ^ 5;
         BooleanSetting var9 = new BooleanSetting(RusherhackImpl31.p("\u000b>''1"), var10);
         var11.Ɉ = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 3 >> 2;
         boolean var10005 = true;
         var13[var10003] = var11.Ɉ;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   @Override
   public Setting onChange(Runnable var1) {
      Runnable var2 = var1;
      return PopupWindow$2(var2);
   }

   public C_0207() {
      this(
         RusherhackImpl31.p("\u0016+0-'>1"), ContextAction.$("j\u001eG\u0017@\u0016\\\u0003LQ]\u0019LQL\u001f]\u0018]\b\t\u0005P\u0001L\u0002\t\u0005FQ]\u0010[\u0016L\u0005")
      );
   }

   public C_0207(String var1, String var2) {
      String var27 = var2;
      C_0207 var28 = this;
      CommandImpl14();
      int var10002 = 5 >> 3;
      this(var1, var27);
      Object var10 = null;
      var28.Render$18 = (BooleanSetting)var10;
      Object var11 = null;
      var28.C_0221 = (BooleanSetting)var11;
      Object var12 = null;
      var28.testCommand = (BooleanSetting)var12;
      Object var13 = null;
      var28.Rusherhack$113 = (BooleanSetting)var13;
      Object var14 = null;
      var28.Module_E23B24 = (BooleanSetting)var14;
      Object var15 = null;
      var28.Module_F6F54C = (BooleanSetting)var15;
      Object var16 = null;
      var28.Ѩ = (BooleanSetting)var16;
      Object var17 = null;
      var28.ResizeableHudElementImpl5 = (BooleanSetting)var17;
      Object var18 = null;
      var28.Rusherhack$44 = (BooleanSetting)var18;
      Object var19 = null;
      var28.Ċ = (BooleanSetting)var19;
      Object var20 = null;
      var28.Ɏ = (BooleanSetting)var20;
      Object var21 = null;
      var28.C_03D8 = (BooleanSetting)var21;
      Object var22 = null;
      var28.Ɉ = (BooleanSetting)var22;
      Object var23 = null;
      var28.Module_3DA9FF = (BooleanSetting)var23;
      Object var24 = null;
      var28.C_00CC = (BooleanSetting)var24;
      Object var25 = null;
      var28.Ҥ = (BooleanSetting)var25;
      boolean var10004 = true;
      int var26 = var10002;
      var28.Ë = (var26 != 0);
   }

   public BooleanSetting C_0171() {
      return this.Ѩ;
   }

   public C_0207 ő() {
      int[] var3 = CommandImpl14();
      C_0207 var10000 = this;
      if (var3 == null) {
         if (this.C_0221 != null) {
            int var10003 = 4 ^ 5;
            Setting.setValue(true ^ true);
         }

         var10000 = this;
      }

      return var10000;
   }

   public C_0207 RusherhackImpl54() {
      int var7 = 3 >> 1;
      this.Ë = (var7 != 0);
      return this;
   }

   public C_0207 C_03EC(boolean var1, boolean var2) {
      int[] var5 = CommandImpl14();
      boolean var12 = var1;
      C_0207 var14 = this;
      C_0207 var15 = var14;
      if (var5 == null) {
         if (var14.ResizeableHudElementImpl5 != null) {
            Setting.getSubSettings();
            List.remove(var14.ResizeableHudElementImpl5);
         }

         var15 = var14;
      }

      BooleanSetting var10 = new BooleanSetting(ContextAction.$("y\u0010Z\u0002@\u0007L\u0002"), var12);
      var15.ResizeableHudElementImpl5 = var10;
      if (var5 == null) {
         if (var2) {
            String var10002 = RusherhackImpl31.p("\u000b-,%0/\u0016+//&");
            int var10005 = 3 & 5;
            BooleanSetting var13 = new BooleanSetting(var10002, true & true);
            BooleanSetting var11 = var13;
            var14.Rusherhack$44 = var11;
            int var10003 = 5 >> 2;
            Setting[] var10001 = new Setting[5 >> 2];
            int var17 = 1;
            var17 = 3 >> 2;
            boolean var22 = true;
            var10001[var17] = var13;
            Setting.addSubSettings(var10001);
         }

         int var19 = 2 ^ 3;
         Setting[] var16 = new Setting[2 ^ 3];
         int var20 = 1;
         var20 = 3 >> 2;
         boolean var23 = true;
         var16[var20] = var14.ResizeableHudElementImpl5;
         Setting.addSubSettings(var16);
      }

      return var14;
   }

   public C_0207 Module_2F0796(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.C_03D8 != null) {
            Setting.getSubSettings();
            List.remove(var11.C_03D8);
         }

         var12 = var11;
         int var10001 = 4 ^ 5;
         BooleanSetting var9 = new BooleanSetting(ContextAction.$("4G\u0015j\u0003P\u0002]\u0010E\u0002"), var10);
         var11.C_03D8 = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 5 >> 3;
         boolean var10005 = true;
         var13[var10003] = var11.C_03D8;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   public boolean EnumSetting$2() {
      int[] var3 = CommandImpl14();
      if (var3 != null || this.Rusherhack$113 != null) {
         boolean var10001 = Setting.isHidden();
         if (var3 != null) {
            return var10001;
         }

         if (!var10001) {
            BooleanSetting var5 = this.Rusherhack$113;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 != null) {
               return (boolean)var5;
            }

            if (var10003) {
               int var10005 = 2 ^ 3;
               return true ^ true;
            }
         }
      }

      boolean var4 = true;
      return false;
   }

   public C_0207 ʑ(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var12 = this;
      BooleanSetting var13 = var12.Ҥ;
      if (var4 == null) {
         if (var12.Ҥ != null) {
            Setting.getSubSettings();
            List.remove(var12.Ҥ);
         }

         var13 = new BooleanSetting(ContextAction.$("8N\u001fF\u0003L?H\u001cL\u0015"), var10);
      }

      BooleanSetting var11 = var13;
      int var10001 = 3 >> 1;
      BooleanSetting var9 = var11;
      var12.Ҥ = var9;
      int var10003 = 1;
      Setting[] var14 = new Setting[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var10005 = true;
      var14[var10003] = var11;
      Setting.addSubSettings(var14);
      return var12;
   }

   public BooleanSetting Rusherhack$30() {
      return this.Render$18;
   }

   public C_0207 ǧ(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      C_0207 var3 = this;
      return (C_0207)var3.setVisibility(var2);
   }

   @Override
   public NullSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      return ǧ(var2);
   }

   public C_0207 C_04B6(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.Ɏ != null) {
            Setting.getSubSettings();
            List.remove(var11.Ɏ);
         }

         var12 = var11;
         int var10001 = 3 & 5;
         BooleanSetting var9 = new BooleanSetting(RusherhackImpl31.p("\u001c'\"+)./1"), var10);
         var11.Ɏ = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 3 & 4;
         boolean var10005 = true;
         var13[var10003] = var11.Ɏ;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   @Override
   public Setting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      return ǧ(var2);
   }

   public C_0207 PopupWindow$2(Runnable var1) {
      C_0207 var4 = this;
      Setting.getAllSubSettings();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var10004 = (Setting)Iterator.next();
         Setting.onChange(var1);
      }

      return var4;
   }

   public C_0207 ŕ(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.Module_3DA9FF != null) {
            Setting.getSubSettings();
            List.remove(var11.Module_3DA9FF);
         }

         var12 = var11;
         int var10001 = 3 >> 1;
         BooleanSetting var9 = new BooleanSetting(ContextAction.$("![\u001eC\u0014J\u0005@\u001dL\u0002"), var10);
         var11.Module_3DA9FF = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 5 >> 3;
         boolean var10005 = true;
         var13[var10003] = var11.Module_3DA9FF;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   public C_0207 C_016B(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.Ċ != null) {
            Setting.getSubSettings();
            List.remove(var11.Ċ);
         }

         var12 = var11;
         int var10001 = 4 ^ 5;
         BooleanSetting var9 = new BooleanSetting(ContextAction.$("g\u0014\\\u0005[\u0010E\u0002"), var10);
         var11.Ċ = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 3 & 4;
         boolean var10005 = true;
         var13[var10003] = var11.Ċ;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   public C_0207 Ә(boolean var1) {
      int[] var4 = CommandImpl14();
      boolean var10 = var1;
      C_0207 var11 = this;
      C_0207 var12 = var11;
      if (var4 == null) {
         if (var11.C_00CC != null) {
            Setting.getSubSettings();
            List.remove(var11.C_00CC);
         }

         var12 = var11;
         int var10001 = 5 >> 2;
         BooleanSetting var9 = new BooleanSetting(RusherhackImpl31.p("\u00056\"'81"), var10);
         var11.C_00CC = var9;
         int var10003 = 1;
         Setting[] var13 = new Setting[var10001];
         var10003 = true;
         var10003 = 3 >> 2;
         boolean var10005 = true;
         var13[var10003] = var11.C_00CC;
         Setting.addSubSettings(var13);
      }

      return var12;
   }

   public C_0207 ό(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      int[] var8 = CommandImpl14();
      boolean var19 = var1;
      C_0207 var24 = this;
      C_0207 var26 = var24;
      if (var8 == null) {
         if (var24.Render$18 != null) {
            Setting.getSubSettings();
            List.remove(var24.Render$18);
         }

         var26 = var24;
      }

      BooleanSetting var13 = new BooleanSetting(RusherhackImpl31.p("\u0012&#3'81"), var19);
      var26.Render$18 = var13;
      boolean var27 = var2;
      if (var8 == null) {
         if (var2) {
            String var10002 = ContextAction.$("z\u0014E\u0017");
            int var10003 = 2 & 5;
            boolean var10005 = true;
            BooleanSetting var20 = new BooleanSetting(var10002, Boolean.valueOf((var10003 != 0)));
            var10003 = 3 & 5;
            Setting[] var10001 = new Setting[3 & 5];
            int var38 = 1;
            var38 = 5 >> 3;
            var10005 = true;
            var10001[var38] = var20;
            Setting.addSubSettings(var10001);
            BooleanSetting var14 = var20;
            var24.C_0221 = var14;
         }

         var27 = var3;
      }

      if (var8 == null) {
         if (var27) {
            String var32 = RusherhackImpl31.p("\u00048+/,.\u00128->')6");
            int var56 = 5 >> 2;
            BooleanSetting var21 = new BooleanSetting(var32, Boolean.valueOf((5 >> 2 != 0)));
            int var40 = 3 & 5;
            Setting[] var28 = new Setting[3 & 5];
            int var41 = 1;
            var41 = 3 ^ 3;
            boolean var57 = true;
            var28[var41] = var21;
            Setting.addSubSettings(var28);
            BooleanSetting var15 = var21;
            var24.testCommand = var15;
         }

         var27 = var4;
      }

      if (var8 == null) {
         if (var27) {
            String var33 = ContextAction.$("![\u0018F\u0003@\u0005@\u000bL4G\u0014D\u0018L\u0002");
            int var58 = 2 ^ 3;
            BooleanSetting var22 = new BooleanSetting(var33, true ^ true);
            var33 = RusherhackImpl31.p("\u0007$''+/1\u0005,&;");
            int var43 = 5 >> 3;
            boolean var59 = true;
            BooleanSetting var25 = new BooleanSetting(var33, Boolean.valueOf((var43 != 0)));
            var43 = 3 >> 1;
            Setting[] var29 = new Setting[3 >> 1];
            int var45 = 1;
            var45 = 5 >> 3;
            var59 = true;
            var29[var45] = var22;
            Setting.addSubSettings(var29);
            BooleanSetting var16 = var22;
            var24.Rusherhack$113 = var16;
            int var10004 = 4 ^ 5;
            Setting[] var35 = new Setting[4 ^ 5];
            int var53 = 1;
            var53 = 2 & 5;
            boolean var10006 = true;
            var35[var53] = var25;
            Setting.addSubSettings(var35);
            BooleanSetting var17 = var25;
            var24.Module_E23B24 = var17;
         }

         var27 = var5;
      }

      if (var27) {
         String var36 = ContextAction.$("`\u0016G\u001e[\u0014j\u0003L\u0010]\u0018_\u0014");
         int var61 = 3 >> 1;
         BooleanSetting var23 = new BooleanSetting(var36, Boolean.valueOf((3 >> 1 != 0)));
         int var47 = 3 >> 1;
         Setting[] var30 = new Setting[3 >> 1];
         int var48 = 1;
         var48 = 5 >> 3;
         boolean var62 = true;
         var30[var48] = var23;
         Setting.addSubSettings(var30);
         BooleanSetting var18 = var23;
         var24.Module_F6F54C = var18;
      }

      int var50 = 3 >> 1;
      Setting[] var31 = new Setting[3 >> 1];
      int var51 = 1;
      var51 = 5 >> 3;
      boolean var63 = true;
      var31[var51] = var24.Render$18;
      Setting.addSubSettings(var31);
      return var24;
   }

   @Override
   public NullSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      return PopupWindow$2(var2);
   }

   public static void ȫ(int[] var0) {
      Module_271E7A = var0;
   }

   public static int[] CommandImpl14() {
      return Module_271E7A;
   }

   static {
      ȫ((int[])null);
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
