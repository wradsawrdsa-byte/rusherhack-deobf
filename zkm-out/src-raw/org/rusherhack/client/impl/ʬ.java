package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.events.game.ֆ;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ʬ extends ToggleableModule {
   private final BooleanSetting Ŷ;
   private float ւ;
   private final BooleanSetting τ;
   private PlayerInput ļ;
   public static ʬ Ý;
   private final BooleanSetting γ;
   private int f;
   public final BooleanSetting ű;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void о(EventPlayerUpdate var1) {
      Setting[] var4 = Ű.Ã();
      ʬ var12 = this;
      ʬ var10001 = ȩ();
      if (var4 != null) {
         if (var10001 == 0) {
            int var17 = 2 & 5;
            boolean var18 = true;
            int var9 = var17;
            var12.f = var9;
            return;
         }

         var10001 = (IMixinLocalPlayer)Globals.mc.field_1724;
         IMixinLocalPlayer.invokeCanStartSprinting();
      }

      label89: {
         label88: {
            if (var4 != null) {
               if (var10001 == 0) {
                  break label88;
               }

               var10001 = var12;
               if (var4 == null) {
                  break label89;
               }

               var10001 = var12.Ŷ;
               Boolean var10002 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10001 == 0) {
               var10001 = var12;
               if (var4 == null) {
                  break label89;
               }

               Boolean var14 = (Boolean)Setting.getValue();
               if (Boolean.booleanValue()) {
                  int var10006 = 5 >> 2;
                  class_746.method_5728((5 >> 2 != 0));
               }
            }
         }

         var10001 = var12;
      }

      label76:
      if (var4 != null) {
         if (var10001.ļ != null) {
            var10001 = var12;
            if (var4 == null) {
               break label76;
            }

            if (PlayerInput.hasHorizontalInput()) {
               IFeature var15 = var12;
               if (var4 != null) {
                  var15 = var12.ű;
                  Boolean var10003 = (Boolean)Setting.getValue();
                  if (Boolean.booleanValue() && var4 != null) {
                     Boolean var10005 = (Boolean)Setting.getValue();
                     if (Boolean.booleanValue()) {
                        EventPlayerUpdate.setYaw(ų(EventPlayerUpdate.getYaw()));
                     }
                  }
               }

               int var19 = 5 >> 2;
               int var10 = ((ʬ)var15).f + (5 >> 2);
               ((ʬ)var15).f = var10;
               return;
            }
         }

         var10001 = var12;
      }

      int var16 = 3 >> 2;
      boolean var10004 = true;
      int var11 = var16;
      var10001.f = var11;
   }

   public boolean ȩ() {
      Setting[] var3 = Ű.Ã();
      if (Globals.mc.field_1724 == null) {
         int var10000 = 3 ^ 3;
         boolean var4 = true;
         return (var10000 != 0);
      }

      org.rusherhack.client.џ.А();
      boolean var10002 = Ŕ.Ί();
      if (var3 != null) {
         label93: {
            if (!var10002) {
               class_746 var8 = Globals.mc.field_1724;
               boolean var10003 = class_746.method_6128();
               if (var3 == null) {
                  return (boolean)var8;
               }

               if (!var10003) {
                  var10003 = È.ӓ();
                  if (var3 == null) {
                     return (boolean)var8;
                  }

                  if (!var10003) {
                     Boolean var10004 = (Boolean)Setting.getValue();
                     boolean var10005 = Boolean.booleanValue();
                     if (var3 == null) {
                        return var10005;
                     }

                     if (var10005) {
                        break label93;
                     }

                     boolean var10006 = class_746.method_5799();
                     if (var3 == null) {
                        return (boolean)var8;
                     }

                     if (!var10006) {
                        boolean var10007 = class_746.method_5771();
                        if (var3 == null) {
                           return (boolean)var8;
                        }

                        if (!var10007) {
                           break label93;
                        }
                     }
                  }
               }
            }

            boolean var6 = true;
            return false;
         }

         boolean var7 = true;
         return true;
      } else {
         return var10002;
      }
   }

   public boolean Լ() {
      Setting[] var3 = Ű.Ã();
      PlayerInput var10001 = ȩ();
      if (var3 != null) {
         if (var10001 == false) {
            int var4 = 2 & 5;
            boolean var6 = true;
            return (var4 != 0);
         }

         var10001 = PlayerUtils.getInput();
         PlayerInput.hasHorizontalInput();
      }

      if (var3 != null) {
         label72: {
            if (var10001 != false) {
               BooleanSetting var7 = this.Ŷ;
               Boolean var10002 = (Boolean)Setting.getValue();
               boolean var10003 = Boolean.booleanValue();
               if (var3 == null) {
                  return var10003;
               }

               if (!var10003) {
                  break label72;
               }

               int var10004 = 3 >> 1;
               int var10006 = 3 >> 1;
               if (var3 == null) {
                  return (boolean)var7;
               }

               if (this.f > var10004) {
                  break label72;
               }
            }

            boolean var5 = true;
            return false;
         }

         boolean var10005 = true;
         return true;
      } else {
         return (boolean)var10001;
      }
   }

   @Subscribe
   private void ύ(D var1) {
      Setting[] var4 = Ű.Ã();
      D var5 = var1;
      ʬ var6 = this;
      Object var10001 = ȩ();
      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var5;
         ֆ.Ŷ().equals(Globals.mc.field_1690.field_1867);
      }

      label105:
      if (var4 != null) {
         label103:
         if (var10001 != 0) {
            label109: {
               var10001 = var6.ű;
               Boolean var10002 = (Boolean)Setting.getValue();
               BooleanSetting var10003 = Boolean.booleanValue();
               if (var4 != null) {
                  if (var10003 == false) {
                     break label109;
                  }

                  var10003 = var6.Ŷ;
                  Boolean var10004 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var4 == null) {
                  break label105;
               }

               if (var10003 == false) {
                  break label103;
               }
            }

            int var10006 = 2 ^ 3;
            D.Ļ(true ^ true);
         }

         var10001 = var5;
         ֆ.Ŷ().equals(Globals.mc.field_1690.field_1903);
      }

      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var6.τ;
         Boolean var7 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = Globals.mc.field_1724;
         class_746.method_24828();
      }

      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = PlayerUtils.getInput();
         PlayerInput.hasHorizontalInput();
      }

      label74:
      if (var4 != null) {
         if (var10001 == 0) {
            var10001 = ʕ.Б;
            boolean var8 = ʕ.ǥ();
            if (var4 == null) {
               break label74;
            }

            if (!var8) {
               return;
            }
         }

         var10001 = var6.f;
      }

      int var9 = 1;
      if (var10001 > 2) {
         var9 = 3 >> 1;
         D.Ļ((3 >> 1 != 0));
      }
   }

   @Subscribe
   private void ԟ(EventInputTick var1) {
      EventInputTick var4;
      PlayerInput$Builder var10003;
      EventInputTick var12 = var1;
      var14 = this;
      Ű.Ã();
      PlayerInput$Builder var13 = EventInputTick.getInput();
      var4 = var12;
      PlayerInput var10 = PlayerInput$Builder.build();
      ((ʬ)var13).ļ = var10;
      var10003 = PlayerInput$Builder.forward();
      label86:
      if (var4 != null) {
         if (var10003 == false) {
            var10003 = var13;
            boolean var10004 = PlayerInput$Builder.backwards();
            if (var4 == null) {
               break label86;
            }

            if (!var10004) {
               boolean var10005 = PlayerInput$Builder.left();
               if (var4 == null) {
                  break label86;
               }

               label77:
               if (!var10005) {
                  boolean var10006 = PlayerInput$Builder.right();
                  if (var4 != null) {
                     if (var10006) {
                        break label77;
                     }

                     var10006 = false;
                  }

                  boolean var10008 = true;
                  break label86;
               }
            }
         }

         var10003 = true;
         boolean var16 = true;
      }

      PlayerInput$Builder var5 = var10003;
      Boolean var15 = (Boolean)Setting.getValue();
      Object var17 = Boolean.booleanValue();
      if (var4 != null) {
         if (var17 == 0) {
            return;
         }

         var17 = var14.Ŷ;
         Boolean var19 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var17 == 0) {
            return;
         }

         var17 = var5;
      }

      if (var4 != null) {
         if (var17 == 0) {
            return;
         }

         var17 = var14;
         ȩ();
      }

      if (var17 != 0) {
         int var20 = 2 ^ 3;
         float var11 = Ӫ(var14.ļ);
         var14.ւ = var11;
         int var10009 = 1;
         PlayerInput$Builder.forward((boolean)var14);
         int var21 = 3 >> 2;
         int var10010 = 1;
         PlayerInput$Builder.backwards((var21 != 0));
         var10009 = 3 & 4;
         boolean var10011 = true;
         PlayerInput$Builder.left((var10009 != 0));
         var10010 = 2 & 5;
         boolean var10012 = true;
         PlayerInput$Builder.right((var10010 != 0));
      }
   }

   public ʬ() {
      int var10003 = 3 >> 2;
      super(ElementBase.$("\u0016d7}+`"), StringCapture.$("\u000e:; \".;&,.##6o<?=&!;"), ModuleCategory.MOVEMENT);
      String var10010 = ElementBase.$("C$` f");
      int var10011 = 3 & 4;
      boolean var10013 = true;
      this.γ = new BooleanSetting(var10010, Boolean.valueOf((var10011 != 0)));
      String var10009 = StringCapture.$("\u000e:; \u0005:\"?");
      int var18 = 2 & 5;
      boolean var10012 = true;
      this.τ = new BooleanSetting(var10009, Boolean.valueOf((var18 != 0)));
      String var10008 = ElementBase.$("[(z,p,f w1}*z$x");
      var10009 = StringCapture.$("\u0003*;<o6 :o<?=&!;o&!o.##o+&=*,;& !<");
      int var19 = 3 >> 2;
      var10012 = true;
      this.ű = new BooleanSetting(var10008, var10009, Boolean.valueOf((var19 != 0)));
      String var10007 = ElementBase.$("\u0016`7}&`");
      var10008 = StringCapture.$("\r6?.<<o<;=&,;*=o.!;&,'*.;<");
      var10011 = 3 >> 1;
      this.Ŷ = new BooleanSetting(var10007, var10008, Boolean.valueOf((3 >> 1 != 0)));
      boolean var10005 = true;
      int var7 = var10003;
      this.f = var7;
      Ý = this;
      var10003 = 3 & 5;
      Setting[] var10001 = new Setting[3 & 5];
      int var9 = 1;
      var9 = 3 ^ 3;
      var10005 = true;
      var10001[var9] = this.Ŷ;
      Setting.addSubSettings(var10001);
      int var10004 = 1;
      Setting[] var10002 = new Setting[3];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = this.γ;
      var10006 = 3 & 5;
      var10002[3 & 5] = this.τ;
      boolean var15 = true;
      var10002[2] = this.ű;
      Module.registerSettings(var10002);
   }

   public float Ӫ(PlayerInput var1) {
      Ű.Ã();
      float var9 = PlayerInput.y();
      float var5 = PlayerInput.x();
      PlayerInput var4 = var1;
      float var7 = class_746.method_36454();
      float var19;
      int var10003 = (var19 = var9 - 0.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
      if (var4 != null) {
         if (var10003 != 0) {
            label97: {
               label109: {
                  float var10004;
                  label110: {
                     float var20;
                     var10003 = (var20 = var5 - 0.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                     if (var4 != null) {
                        if (var10003 > 0) {
                           float var18;
                           label76: {
                              float var21;
                              int var17 = (var21 = var9 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                              if (var4 != null) {
                                 if (var17 > 0) {
                                    var18 = -0.5F;
                                    break label76;
                                 }

                                 var18 = var9;
                                 if (var4 == null) {
                                    break label76;
                                 }

                                 float var22;
                                 var17 = (var22 = var9 - 0.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                              }

                              var18 = var17 < 0 ? 0.5F : 0.0F;
                           }

                           var7 += 90.0F * var18;
                           var13 = var9;
                           break label97;
                        }

                        var12 = var5;
                        var10004 = 0.0F;
                        if (var4 == null) {
                           break label110;
                        }

                        float var23;
                        var10003 = (var23 = var5 - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
                     }

                     if (var10003 >= 0) {
                        break label109;
                     }

                     var12 = var7;
                     var10004 = -90.0F;
                  }

                  float var16;
                  label85: {
                     float var24;
                     int var10005 = (var24 = var9 - 0.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
                     if (var4 != null) {
                        if (var10005 > 0) {
                           var16 = -0.5F;
                           break label85;
                        }

                        var16 = var9;
                        if (var4 == null) {
                           break label85;
                        }

                        float var25;
                        var10005 = (var25 = var9 - 0.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                     }

                     var16 = var10005 < 0 ? 0.5F : 0.0F;
                  }

                  var7 = var12 + var10004 * var16;
               }

               var13 = var9;
            }

            float var14 = 0.0F;
            if (var4 == null) {
               return var13;
            }

            if (var13 < 0.0F) {
               var14 = var7 + 180.0F;
               return var7 + 180.0F;
            }

            return var7;
         }

         float var26;
         var10003 = (var26 = var5 - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
      }

      if (var4 != null) {
         if (var10003 > 0) {
            float var8;
            return var8 = var7 - 90.0F;
         }

         if (var4 == null) {
            return var5;
         }

         float var27;
         var10003 = (var27 = var5 - 0.0F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
      }

      if (var10003 < 0) {
         var7 += 90.0F;
      }

      return var7;
   }

   @Subscribe
   private void δ(EventPacket$Send var1) {
      Setting[] var4 = Ű.Ã();
      ʬ var7 = this;
      class_2596 var5;
      class_2596 var10001 = var5 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_2828)) {
            return;
         }

         var10001 = var5;
      }

      class_2828 var6 = (class_2828)var10001;
      if (class_2828.method_36172() && (var4 == null || var7.ļ != null)) {
         IFeature var10003 = PlayerInput.hasHorizontalInput();
         if (var4 != null) {
            if (var10003 == false) {
               return;
            }

            var10003 = var7.ű;
            Boolean var10004 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 != null) {
            if (var10003 == false) {
               return;
            }

            var10003 = var7.Ŷ;
            Boolean var8 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 != null) {
            if (var10003 == false) {
               return;
            }

            var10003 = var7;
            ȩ();
         }

         if (var10003 != false) {
            IMixinServerboundMovePlayerPacket.setYaw(ų(class_2828.method_12271(class_746.method_36454())));
         }
      }
   }

   @Subscribe
   private void Ƹ(EventTravel var1) {
      Setting[] var4 = Ű.Ã();
      EventTravel var6 = var1;
      ʬ var7 = this;
      BooleanSetting var10001 = ȩ();
      if (var4 != null) {
         if (var10001 == false) {
            return;
         }

         var10001 = var7.ű;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label100: {
         label87: {
            if (var4 != null) {
               if (var10001 == false) {
                  return;
               }

               var8 = var7;
               if (var4 == null) {
                  break label87;
               }

               var10001 = var7.Ŷ;
               Boolean var10 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10001 == false) {
               PlayerInput var5;
               label89: {
                  var5 = PlayerUtils.getInput();
                  EventTravel var11 = PlayerInput.hasHorizontalInput();
                  if (var4 != null) {
                     if (var11 == false) {
                        return;
                     }

                     var11 = var6;
                     if (var4 == null) {
                        break label89;
                     }

                     EventTravel.getAction();
                     EventTravel$Action.equals(EventTravel$Action.JUMP);
                  }

                  if (var11 == false) {
                     return;
                  }
               }

               EventTravel.setYaw(Ӫ(var5));
               return;
            }

            var8 = var7;
         }

         if (var4 != null) {
            if (var8.ļ == null) {
               return;
            }

            if (var4 == null) {
               break label100;
            }
         }

         if (!PlayerInput.hasHorizontalInput()) {
            return;
         }
      }

      EventTravel.setYaw(ų(EventTravel.getYaw()));
   }

   private float ų(float var1) {
      float var2 = var1;
      ʬ var3 = this;
      return var2 + class_3532.method_15393(var3.ւ - var2);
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
