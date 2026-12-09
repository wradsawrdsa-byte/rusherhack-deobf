package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public final class Module_AEAE70 extends ToggleableModule {
   private final NumberSetting<Integer> C_045F;
   private final Set<class_1657> ColorSetting$11;
   private final BooleanSetting Ղ;
   private final ColorSetting Ň;
   private final BooleanSetting f;
   private final BooleanSetting Module_60D6F7;
   private final BooleanSetting Т;
   private final BooleanSetting Rusherhack$119;
   private final BooleanSetting ȅ;
   private final BooleanSetting Ȁ;
   private static final Map e = new HashMap(13);

   @Subscribe
   public void C_00AA(EventUpdate var1) {
      Set var4;
      Module_AEAE70 var5;
      label331: {
         var5 = this;
         Module_A8CD24.i();
         Set var10001 = var5.ColorSetting$11;
         Set.removeIf(var0 -> {
            class_1657 var4x = var0;
            Module_A8CD24.i();
            List var10001x = WorldUtils.getEntities();
            Iterator var5x = List.iterator();
            List var3 = var10001x;

            while (Iterator.hasNext()) {
               class_1297 var10003x = (class_1297)Iterator.next();
               int var10004x = class_1297.equals(var4x);

               while (var10004x != 0) {
                  var10004x = 3 & 4;
                  boolean var10006x = true;
                  if (var3 == null) {
                     return (var10004x != 0);
                  }
               }
            }

            boolean var6 = true;
            return true;
         });
         var4 = var10001;
         Boolean var10002 = (Boolean)Setting.getValue();
         NotificationType var10003 = Boolean.booleanValue();
         if (var4 == null) {
            if (var10003 == 0) {
               break label331;
            }

            var10003 = var5;
            Q(Globals.mc.field_1724);
         }

         label287:
         if (var4 == null) {
            if (var10003 != 0) {
               var10003 = var5.ColorSetting$11;
               boolean var10004 = Set.contains(Globals.mc.field_1724);
               if (var4 != null) {
                  break label287;
               }

               if (!var10004) {
                  label315: {
                     Boolean var10005 = (Boolean)Setting.getValue();
                     BooleanSetting var10006 = Boolean.booleanValue();
                     if (var4 == null) {
                        if (var10006 == false || var4 != null) {
                           break label315;
                        }

                        var10006 = var5.ȅ;
                        Boolean var10007 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var10006 != false) {
                        NotificationType var25 = NotificationType.WARNING;
                        String var10009 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                           "A\u001am\u00078\u0014j\u0018w\u00078\u0011m\u0007y\u0017q\u0019q\u0001aUq\u00068\u0019w\u00029"
                        );
                        int var10 = var5.Т.hashCode();
                        String var11 = var10009;
                        Module.sendNotification(var25, var11, var10);
                     } else {
                        class_634.method_45729(StringUtils.$("\u001c\u001dq\u0005#\t>\u0016q\u0000$\u00160\u00068\b8\u0010(D8\u0017q\b>\u0013p"));
                     }
                  }

                  Set.add(Globals.mc.field_1724);
               }
            }

            var10003 = var5;
            Q(Globals.mc.field_1724);
         }

         if (var4 == null) {
            if (var10003 != 0) {
               break label331;
            }

            var10003 = var5.ColorSetting$11;
            Set.contains(Globals.mc.field_1724);
         }

         if (var4 == null) {
            if (var10003 == 0) {
               break label331;
            }

            var10003 = var5.Ȁ;
            Boolean var22 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label317: {
            if (var4 == null) {
               if (var10003 == 0) {
                  break label317;
               }

               var10003 = var5.Module_60D6F7;
               Boolean var23 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var4 == null) {
               if (var10003 == 0 || var4 != null) {
                  break label317;
               }

               var10003 = var5.ȅ;
               Boolean var24 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10003 != 0) {
               var10003 = NotificationType.INFO;
               String var26 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                  "A\u001am\u00078\u0014j\u0018w\u00078\u0011m\u0007y\u0017q\u0019q\u0001aUq\u00068\u001bwUt\u001av\u0012}\u00078\u0019w\u00029"
               );
               int var12 = var5.Т.hashCode();
               String var13 = var26;
               Module.sendNotification(var10003, var13, var12);
            } else {
               class_634.method_45729(
                  StringUtils.$("\u001c\u001dq\u0005#\t>\u0016q\u0000$\u00160\u00068\b8\u0010(D8\u0017q\n>D=\u000b?\u00034\u0016q\b>\u0013p")
               );
            }
         }

         Set.remove(Globals.mc.field_1724);
      }

      WorldUtils.getEntities();
      Iterator var20 = List.iterator();

      while (true) {
         Object var27;
         while (true) {
            if (!Iterator.hasNext()) {
               return;
            }

            class_1297 var18;
            class_1297 var10008 = var18 = (class_1297)Iterator.next();
            if (var4 == null) {
               if (!(var10008 instanceof class_1657)) {
                  continue;
               }

               var10008 = var18;
            }

            var19 = (class_1657)var10008;
            var27 = class_1657.equals(Globals.mc.field_1724);
            if (var4 != null) {
               break;
            }

            if (var27 == 0) {
               var27 = var5;
               Q(var19);
               break;
            }
         }

         Object var10012;
         Object var10015;
         label244:
         if (var4 == null) {
            if (var27 != 0) {
               var27 = var5.ColorSetting$11;
               boolean var10010 = Set.contains(var19);
               if (var4 != null) {
                  break label244;
               }

               if (!var10010) {
                  Boolean var10011 = (Boolean)Setting.getValue();
                  var10012 = Boolean.booleanValue();
                  label237:
                  if (var4 == null) {
                     if (var10012 != 0) {
                        var10012 = RusherHackAPI.getRelationManager();
                        class_1657.method_5477();
                        var10015 = IRelationManager.isFriend(class_2561.getString());
                        if (var4 != null) {
                           break label237;
                        }

                        if (var10015 != 0) {
                           var10015 = Globals.mc.field_1724.field_3944;
                           class_1657.method_5477();
                           class_634.method_45730("msg " + class_2561.getString() + " Your armor durability is low!");
                        }
                     }

                     var10012 = var5.Ȁ;
                     Boolean var10013 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  label230: {
                     label323: {
                        if (var4 == null) {
                           if (var10012 == 0) {
                              break label323;
                           }

                           var10012 = var5.f;
                           Boolean var32 = (Boolean)Setting.getValue();
                           Boolean.booleanValue();
                        }

                        if (var4 == null) {
                           if (var10012 == 0) {
                              break label323;
                           }

                           var10012 = var5;
                           if (var4 != null) {
                              break label230;
                           }

                           var10012 = var5.ȅ;
                           Boolean var33 = (Boolean)Setting.getValue();
                           Boolean.booleanValue();
                        }

                        if (var10012 != 0) {
                           var10012 = var5;
                           var10015 = class_1657.method_5477();
                           String var10016 = class_2561.getString() + " has low armor durability!";
                           int var14 = class_1657.method_5477().hashCode();
                           class_1657 var15 = var19;
                           Module.sendNotification((NotificationType)var10016, (String)var15, var14);
                           break label230;
                        }

                        var10012 = Globals.mc.field_1724.field_3944;
                        class_1657.method_5477();
                        class_634.method_45729(class_2561.getString() + " has low armor durability!");
                     }

                     var10015 = var5;
                  }

                  var10015 = ((Module_AEAE70)var10015).ColorSetting$11;
                  Set.add(var19);
               }
            }

            var27 = var5;
            Q(var19);
         }

         if (var4 == null) {
            if (var27 != 0) {
               continue;
            }

            var27 = var5.ColorSetting$11;
            Set.contains(var19);
         }

         if (var4 == null) {
            if (var27 == 0) {
               continue;
            }

            var27 = var5.Ȁ;
            Boolean var28 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label208: {
            label325: {
               if (var4 == null) {
                  if (var27 == 0) {
                     break label325;
                  }

                  var27 = var5.f;
                  Boolean var29 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var4 == null) {
                  if (var27 == 0) {
                     break label325;
                  }

                  var27 = var5.Module_60D6F7;
                  Boolean var30 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var4 == null) {
                  if (var27 == 0) {
                     break label325;
                  }

                  if (var4 != null) {
                     break label208;
                  }

                  var27 = var5.ȅ;
                  Boolean var31 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var27 != 0) {
                  var10012 = class_1657.method_5477();
                  String var34 = class_2561.getString() + " no longer has low armor durability!";
                  Object var16 = class_1657.method_5477().hashCode();
                  class_1657 var17 = var19;
                  NotificationType var35 = (NotificationType)var34;
                  String var10014 = (String)var17;
                  var10015 = var16;
                  Module.sendNotification(var35, var10014, (int)var16);
                  break label208;
               }

               class_1657.method_5477();
               class_634.method_45729(class_2561.getString() + " no longer has low armor durability!");
            }

            var10012 = var5;
         }

         var10012 = ((Module_AEAE70)var10012).ColorSetting$11;
         Set.remove(var19);
         if (var4 != null) {
            return;
         }
      }
   }

   private boolean Q(class_1657 param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: astore 0
      // 03: astore 1
      // 04: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 07: aload 0
      // 08: checkcast net/minecraft/class_1309
      // 0b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getArmorStacks (Lnet/minecraft/class_1309;)Ljava/util/List;
      // 0e: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 11: astore 0
      // 12: astore 4
      // 14: aload 0
      // 15: invokestatic java/util/Iterator.hasNext ()Z
      // 18: ifeq 81
      // 1b: aload 0
      // 1c: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 1f: checkcast net/minecraft/class_1799
      // 22: dup
      // 23: astore 5
      // 25: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 28: aload 4
      // 2a: ifnonnull 85
      // 2d: aload 4
      // 2f: ifnonnull 72
      // 32: goto 3c
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ifeq 54
      // 3f: goto 49
      // 42: checkcast net/minecraft/class_151
      // 45: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48: athrow
      // 49: aload 0
      // 4a: goto 15
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/Module_AEAE70.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: aload 5
      // 56: checkcast net/minecraft/class_1799
      // 59: invokestatic org/rusherhack/client/api/utils/ItemUtils.getDurability (Lnet/minecraft/class_1799;)F
      // 5c: ldc_w 100.0
      // 5f: fmul
      // 60: aload 1
      // 61: checkcast org/rusherhack/client/impl/Module_AEAE70
      // 64: getfield org/rusherhack/client/impl/Module_AEAE70.C_045F Lorg/rusherhack/core/setting/NumberSetting;
      // 67: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6a: checkcast java/lang/Integer
      // 6d: invokestatic java/lang/Integer.intValue ()I
      // 70: i2f
      // 71: fcmpg
      // 72: ifge 14
      // 75: bipush 4
      // 76: bipush 5
      // 77: ixor
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: aload 4
      // 7d: ifnonnull 18
      // 80: ireturn
      // 81: bipush 0
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: ireturn
   }

   @Subscribe
   public void Render$3(EventRender2D var1) {
      String var4 = Module_A8CD24.i();
      Module_AEAE70 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         RusherHackAPI.fonts();
         IFontRenderer var19 = Fonts.getHudFontRenderer();
         double var10004 = 0.0;
         IFontRenderer.begin(EventRender2D.getGraphics());
         EventRender2D var6 = var1;
         Iterator var8 = Set.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               IFontRenderer.end();
               break;
            }

            String var9 = EntityUtils.getNameForEntity((class_1657)Iterator.next()) + " has low durability";
            if (var4 != null) {
               break;
            }

            EventRender2D.getGraphics();
            double var10013 = class_332.method_51421() / 2.0F;
            Object var10014 = (float)(var19 - IFontRenderer.getStringWidth(var9) / 2.0);
            double var10015 = 20.0 + var6;
            ColorSetting var10016 = var5.Ň;
            int var14 = ColorSetting.getValueRGB();
            ColorSetting var16 = var10016;
            double var18 = var10015;
            IFontRenderer.drawString((String)var10014, var18, (double)var16, var14);
            var6 = var19 + (IFontRenderer.getFontHeight() + 2.0);
         }
      }
   }

   public Module_AEAE70() {
      super(
         StringUtils.$("%#\t>\u0016\u0010\b4\u0016%"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
            "Y\u0019}\u0007l\u00068\fw\u00008\u0014v\u00118\u001al\u001d}\u00078\u0005t\u0014a\u0010j\u00068\u0002p\u0010vUa\u001am\u00078\u001ajUk\u001au\u0010w\u001b}RkUy\u0007u\u001ajU|\u0000j\u0014z\u001ct\u001cl\f8\u001ckUt\u001ao"
         ),
         ModuleCategory.CHAT
      );
      String var10013 = StringUtils.$("64\n5\u0001#");
      int var10016 = 4 ^ 5;
      this.Rusherhack$119 = new BooleanSetting(var10013, true ^ true);
      this.Ň = new ColorSetting(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("[\u001at\u001aj"), Color.RED);
      String var10011 = StringUtils.$("*>\u00108\u00028\u00070\u00108\u000b?");
      int var10014 = 3 & 5;
      this.Ȁ = new BooleanSetting(var10011, true & true);
      String var10010 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("6t\u001c}\u001bl\u0006q\u0011}");
      int var27 = 2 ^ 3;
      this.ȅ = new BooleanSetting(var10010, true ^ true);
      String var10009 = StringUtils.$("74\b7");
      int var10012 = 3 >> 1;
      this.Т = new BooleanSetting(var10009, Boolean.valueOf((3 >> 1 != 0)));
      String var10008 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(":l\u001d}\u0007k");
      int var26 = 5 >> 2;
      this.f = new BooleanSetting(var10008, Boolean.valueOf((5 >> 2 != 0)));
      String var10007 = StringUtils.$("\u0017\u00168\u0001?\u0000\"");
      int var24 = 4 ^ 5;
      this.Ղ = new BooleanSetting(var10007, true ^ true);
      String var10006 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("V\u001aT\u001av\u0012}\u0007T\u001aoUY\u0019}\u0007l");
      int var12 = 5 >> 3;
      boolean var22 = true;
      this.Module_60D6F7 = new BooleanSetting(var10006, Boolean.valueOf((var12 != 0)));
      String var10005 = StringUtils.$("09\u00164\u00179\u000b=\u0000t");
      boolean var21 = true;
      Integer var10 = 10;
      int var23 = 5 >> 2;
      Integer var13 = 5 >> 2;
      boolean var25 = true;
      this.C_045F = new NumberSetting<>(var10005, var10, var13, 100);
      this.ColorSetting$11 = Collections.newSetFromMap(new WeakHashMap<>());
      int var10003 = 4 ^ 5;
      Setting[] var10001 = new Setting[4 ^ 5];
      int var1 = 1;
      var1 = 5 >> 3;
      boolean var6 = true;
      var10001[var1] = this.Ň;
      Setting.addSubSettings(var10001);
      int var10004 = 5 >> 2;
      Setting[] var10002 = new Setting[5 >> 2];
      int var4 = 1;
      var4 = 2 & 5;
      boolean var11 = true;
      var10002[var4] = this.ȅ;
      Setting.addSubSettings(var10002);
      boolean var7 = true;
      Setting[] var3 = new Setting[7];
      boolean var8 = true;
      int var9 = 5 >> 3;
      boolean var14 = true;
      var3[var9] = this.Rusherhack$119;
      int var15 = 4 ^ 5;
      var3[4 ^ 5] = this.Ȁ;
      boolean var16 = true;
      var3[2] = this.Т;
      boolean var17 = true;
      var3[3] = this.f;
      boolean var18 = true;
      var3[4] = this.Ղ;
      boolean var19 = true;
      var3[5] = this.Module_60D6F7;
      boolean var20 = true;
      var3[6] = this.C_045F;
      Module.registerSettings(var3);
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
