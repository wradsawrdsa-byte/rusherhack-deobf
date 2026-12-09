package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10182;
import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2767;
import net.minecraft.class_2777;
import net.minecraft.class_3417;
import net.minecraft.class_6025;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.rusherhack.client.B;
import org.rusherhack.client.RusherhackImpl56;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_2C3908 extends ToggleableModule {
   private final BooleanSetting Module_DF8A46;
   private final Map<class_1297, class_243> C_0466;
   private final BooleanSetting ArgImpl2;
   private final BooleanSetting Rusherhack$67;
   private final BooleanSetting Module_4E234A;
   private final BooleanSetting Rusherhack$154;
   private final BooleanSetting Ψ;
   private static final long a = 1917171400370L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Subscribe
   private void C_0454(EventUpdate var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_2C3908 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         WorldUtils.getEntities();
         Iterator var14 = List.iterator();

         while (Iterator.hasNext()) {
            class_1297 var13;
            Map var10005 = (var13 = (class_1297)Iterator.next()) instanceof class_1309;
            if (var4 != null) {
               if (var10005 == false) {
                  continue;
               }

               var10005 = var13 instanceof class_1657;
            }

            class_1297 var10006;
            label69: {
               if (var4 != null) {
                  if (var10005 != false) {
                     continue;
                  }

                  var10005 = var5.C_0466;
                  var10006 = var13;
                  if (var4 == null) {
                     break label69;
                  }

                  Map.containsKey(var13);
               }

               if (var10005 != false) {
                  class_243 var6 = (class_243)Map.get(var13);
                  if (var4 != null) {
                     if (Math.sqrt(class_1297.method_5707(var6)) > 255.0) {
                        CommandUtils.$("hRmI,RmU(M(Q\"S9D)\u00019Nmyw\u0001hRa\u0001\u0014\u001bm\u0004>\rm{w\u0001hR");
                        boolean var10012 = true;
                        Object[] var10010 = new Object[4];
                        var10012 = true;
                        Object var16 = 2 & 5;
                        boolean var10014 = true;
                        ((Object[])var13)[class_1297.method_5477()] = class_2561.getString();
                        int var10016 = 4 ^ 5;
                        ((Object[])(4 ^ 5))[var13] = (int)class_1297.method_23317();
                        boolean var10017 = true;
                        ((Object[])2)[var13] = (Object)class_1297.method_23318();
                        boolean var10018 = true;
                        ((Object[])3)[var13] = (Object)class_1297.method_23321();
                        Object var11 = var16;
                        String var12 = String.format((String)var16, (Object[])var11);
                        Module.sendNotification((NotificationType)var16, var12);
                        Map.remove(var13);
                        continue;
                     }

                     Map.replace(var13, class_1297.method_73189());
                  }

                  if (var4 != null) {
                     continue;
                  }
               }

               var10006 = var13;
            }

            Map.put(var10006, class_1297.method_73189());
            if (var4 == null) {
               break;
            }
         }
      }
   }

   public Module_2C3908() {
      int var10001 = (int)f;
      super(
         CommandUtils.$("b\"N?E\u0001N*F(S"),
         Version.$(
            "=\n\u0004\u0016\u0019\u000bM\u001b\u0002\u0017\u001f\u001c\u001eX\u0002\u001eM\u000b\u0002\r\u0003\u001c\u001eX\u0019\u0010\f\fM\b\u0001\u0019\u0014"
         ),
         ModuleCategory.WORLD
      );
      String var10011 = CommandUtils.$("u(M(Q\"S9@9H\"O");
      int var10014 = 4 ^ 5;
      this.Module_DF8A46 = new BooleanSetting(var10011, true ^ true);
      String var10010 = Version.$("(\u0016\u0019\u0011\u0019\u00019\u001d\u0001\u001d\u001d\u0017\u001f\f\f\f\u0004\u0017\u0003");
      int var10013 = 2 ^ 3;
      this.Rusherhack$67 = new BooleanSetting(var10010, true ^ true);
      String var10009 = CommandUtils.$("\bO)q\"S9@!R");
      int var10012 = 3 >> 1;
      this.Rusherhack$154 = new BooleanSetting(var10009, Boolean.valueOf((3 >> 1 != 0)));
      String var10008 = Version.$("(\u0016\t\u001d\u001f<\u001f\u0019\n\u0017\u0003");
      int var11 = 3 >> 1;
      this.Module_4E234A = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = CommandUtils.$("v$U%D?R");
      int var10 = 3 >> 1;
      this.Ψ = new BooleanSetting(var10007, Boolean.valueOf((3 >> 1 != 0)));
      String var10006 = Version.$("\"\f\u0005\u001d\u001f+\u0002\r\u0003\u001c\u001e");
      int var9 = 5 >> 2;
      this.ArgImpl2 = new BooleanSetting(var10006, Boolean.valueOf((5 >> 2 != 0)));
      this.C_0466 = new HashMap<>();
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var1[var10003] = this.Module_DF8A46;
      var10005 = 4 ^ 5;
      var1[4 ^ 5] = this.Rusherhack$67;
      boolean var5 = true;
      var1[2] = this.Rusherhack$154;
      var5 = true;
      var1[3] = this.Module_4E234A;
      var5 = true;
      var1[4] = this.Ψ;
      var5 = true;
      var1[5] = this.ArgImpl2;
      Module.registerSettings(var1);
   }

   @Subscribe
   private void RusherhackImpl31(EventPacket$Receive var1) {
      String[] var4;
      Object var10001;
      label154: {
         var4 = Ɛ.C_02B0();
         Module_2C3908 var5 = this;
         class_2596 var6;
         var10001 = (var6 = EventPacket.getPacket()) instanceof class_2767;
         if (var4 != null) {
            if (var10001 != 0) {
               String var40;
               label161: {
                  Object var10003;
                  Object var10004;
                  var23 = (class_2767)var6;
                  var27 = null;
                  class_2767.method_11894();
                  var10003 = class_6880.comp_349();
                  var10004 = class_3417.field_14981;
                  label125:
                  if (var4 != null) {
                     if (var10003 == class_3417.field_14981) {
                        var10003 = var5.Rusherhack$154;
                        var10004 = (Boolean)Setting.getValue();
                        if (var4 == null) {
                           break label125;
                        }

                        if (Boolean.booleanValue()) {
                           Version.$(
                              "(\u0016\tX\u001d\u0017\u001f\f\f\u0014M\u000f\f\u000bM\u0019\u000e\f\u0004\u000e\f\f\b\u001cM\u0019\u0019X5BM]\u001eTM!WXH\u000bAX7BM]\u001e"
                           );
                           boolean var37 = true;
                           Object[] var10006 = new Object[3];
                           boolean var38 = true;
                           int var39 = 3 ^ 3;
                           boolean var10010 = true;
                           ((Object[])var39)[var23] = (int)class_2767.method_11890();
                           int var53 = 3 & 5;
                           ((Object[])(3 & 5))[var23] = (int)class_2767.method_11889();
                           boolean var57 = true;
                           ((Object[])2)[var23] = (Object)class_2767.method_11893();
                           Object[] var12 = var10006;
                           var40 = var27 = String.format((String)var10006, var12);
                           break label161;
                        }
                     }

                     var10003 = var23;
                     var10004 = class_2767.method_11894();
                     class_6880.comp_349();
                  }

                  Object var10005;
                  label117: {
                     label157: {
                        label158: {
                           if (var4 != null) {
                              label112: {
                                 if (var10003 == var10004) {
                                    var10003 = var5.Module_4E234A;
                                    var10004 = (Boolean)Setting.getValue();
                                    if (var4 == null) {
                                       break label112;
                                    }

                                    if (Boolean.booleanValue()) {
                                       CommandUtils.$("\bO)D?\u0001)S,F\"OmV,RmJ$M!D)\u0001,Umyw\u0001hRa\u0001\u0014\u001bm\u0004>\rm{w\u0001hR");
                                       boolean var41 = true;
                                       Object[] var31 = new Object[3];
                                       boolean var42 = true;
                                       int var43 = 3 ^ 3;
                                       boolean var50 = true;
                                       ((Object[])var43)[var23] = (int)class_2767.method_11890();
                                       int var54 = 4 ^ 5;
                                       ((Object[])(4 ^ 5))[var23] = (int)class_2767.method_11889();
                                       boolean var58 = true;
                                       ((Object[])2)[var23] = (Object)class_2767.method_11893();
                                       Object[] var13 = var31;
                                       var40 = var27 = String.format((String)var31, var13);
                                       break label161;
                                    }
                                 }

                                 var10003 = var23;
                                 var10004 = class_2767.method_11894();
                                 class_6880.comp_349();
                              }

                              if (var4 == null) {
                                 break label158;
                              }
                           }

                           if (var10003 != var10004) {
                              break label157;
                           }

                           Setting.getValue();
                        }

                        var10005 = Boolean.booleanValue();
                        if (var4 == null) {
                           break label117;
                        }

                        if (var10005 != 0) {
                           Version.$(
                              "/\u0004\f\u0005\u001d\u001fX\u0005\u0019\u001eX\u000f\u001d\b\u0016M\u000b\u001d\u0019\u001a\u0016\b\u001cM\u0019\u0019X5BM]\u001eTM!WXH\u000bAX7BM]\u001e"
                           );
                           boolean var44 = true;
                           Object[] var34 = new Object[3];
                           boolean var45 = true;
                           int var46 = 3 & 4;
                           boolean var51 = true;
                           ((Object[])var46)[var23] = (int)class_2767.method_11890();
                           int var55 = 5 >> 2;
                           ((Object[])(5 >> 2))[var23] = (int)class_2767.method_11889();
                           boolean var59 = true;
                           ((Object[])2)[var23] = (Object)class_2767.method_11893();
                           Object[] var14 = var34;
                           var40 = var27 = String.format((String)var34, var14);
                           break label161;
                        }
                     }

                     new class_243();
                     var10005 = var23;
                     Object var32 = class_2767.method_11890();
                     var40 = class_2767.method_11889();
                     this((double)var40, (double)var23, class_2767.method_11893());
                     float var73;
                     int var33 = (var73 = B.Render$20((class_243)var32) - 255.0F) == 0.0F ? 0 : (var73 < 0.0F ? -1 : 1);
                  }

                  if (var4 != null) {
                     if (var10005 <= 0) {
                        break label161;
                     }

                     var10005 = var5.ArgImpl2;
                     Boolean var35 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var10005 != 0) {
                     CommandUtils.$("\u0018O&O\"V#\u0001>N8O)\u0001,Umyw\u0001hRa\u0001\u0014\u001bm\u0004>\rm{w\u0001hR");
                     boolean var47 = true;
                     Object[] var36 = new Object[3];
                     boolean var48 = true;
                     int var49 = 5 >> 3;
                     boolean var52 = true;
                     ((Object[])var49)[var23] = (int)class_2767.method_11890();
                     int var56 = 2 ^ 3;
                     ((Object[])(2 ^ 3))[var23] = (int)class_2767.method_11889();
                     boolean var60 = true;
                     ((Object[])2)[var23] = (Object)class_2767.method_11893();
                     Object[] var15 = var36;
                     var40 = var27 = String.format((String)var36, var15);
                  }
               }

               if (var40 != null) {
                  String var16 = var27;
                  Module.sendNotification(NotificationType.INFO, var16);
                  return;
               }

               return;
            }

            var10001 = var1;
            class_2596 var10002 = var6 = EventPacket.getPacket();
            if (var4 == null) {
               break label154;
            }

            boolean var29 = var10002 instanceof class_2777;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var6;
      }

      class_2777 var24 = (class_2777)var10001;
      Boolean var30 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_1297 var26;
         if ((var26 = class_638.method_8469(class_2777.comp_3237())) == null || class_746.method_5739(var26) < 255.0F) {
            return;
         }

         class_2777.comp_3238();
         class_243 var25 = class_10182.comp_3148();
         boolean var10008 = var26 instanceof class_1657;
         if (var4 != null) {
            if (var10008) {
               class_1657.method_5477();
               String var28 = class_2561.getString();
               NotificationType var10011 = NotificationType.INFO;
               String var10012 = Version.$(
                  "H\u000bM\f\b\u0014\b\b\u0002\n\u0019\u001d\tX\u0004\u0016M\f\u0005\u001dM\u001c\u0004\n\b\u001b\u0019\u0011\u0002\u0016M\u0017\u000bX5BM]\u001eTM!WXH\u000bAX7BM]\u001e"
               );
               int var61 = 1;
               Object[] var10013 = new Object[4];
               var61 = true;
               var61 = 3 ^ 3;
               int var10017 = 1;
               var10013[var61] = var28;
               var10017 = 5 >> 2;
               var10013[5 >> 2] = var25.field_1352;
               boolean var65 = true;
               var10013[2] = var25.field_1351;
               var65 = true;
               var10013[3] = var25.field_1350;
               Object[] var17 = var10013;
               String var18 = String.format(var10012, var17);
               Module.sendNotification(var10011, var18);
               return;
            }

            var10008 = var26 instanceof class_6025;
         }

         if (var10008) {
            class_6025 var21 = (class_6025)var26;
            class_10583 var10009 = class_6025.method_66287();
            if (var4 != null) {
               if (var10009 == null) {
                  return;
               }

               class_6025.method_66287();
            }

            class_10583.method_66263();
            String var7 = RusherhackImpl56.Module_ADEFEA(UUID.toString());
            class_1297.method_5477();
            String var22 = class_2561.getString();
            NotificationType var10014 = NotificationType.INFO;
            String var10015 = CommandUtils.$(
               "hRjRm\u0004>\u00019D!D=N?U(EmH#\u00019I(\u0001)H?D.U$N#\u0001\"Gmyw\u0001hRa\u0001\u0014\u001bm\u0004>\rm{w\u0001hR"
            );
            int var10018 = 1;
            Object[] var10016 = new Object[5];
            var10018 = true;
            var10018 = 3 & 4;
            int var10020 = 1;
            var10016[var10018] = var7;
            var10020 = 5 >> 2;
            var10016[5 >> 2] = var22;
            boolean var70 = true;
            var10016[2] = var25.field_1352;
            var70 = true;
            var10016[3] = var25.field_1351;
            var70 = true;
            var10016[4] = var25.field_1350;
            Object[] var19 = var10016;
            String var20 = String.format(var10015, var19);
            Module.sendNotification(var10014, var20);
         }
      }
   }

   @Subscribe
   private void Rusherhack$43(EventQuit var1) {
      Map.clear();
   }

   static {
      long var5 = a ^ 54373550431860L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2606146323404884410L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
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
