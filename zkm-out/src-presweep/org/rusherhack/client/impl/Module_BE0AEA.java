package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2596;
import net.minecraft.class_2653;
import net.minecraft.class_465;
import net.minecraft.class_490;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_BE0AEA extends ToggleableModule {
   private final EnumSetting<C_00F5> RusherhackImpl8;
   private final ListSetting<class_1792> RusherhackImpl3;
   private final WeakHashMap<Integer, Long> Ȑ;
   private final Queue<Runnable> ѣ;
   private final BooleanSetting Ԃ;
   private final Timer δ;
   private final BooleanSetting Ă;
   private final NumberSetting<Integer> Ђ;
   private final BooleanSetting Ϡ;
   private final NumberSetting<Integer> ArgImpl13;
   private final ListSetting<class_1792> C_023F;
   private static final long a = 64654304799712L;
   private static final Map e = new HashMap(13);
   private static final long j;

   public Module_BE0AEA() {
      Module_BE0AEA var3;
      Module_BE0AEA var6;
      label55: {
         label59: {
            var6 = this;
            this(ElementBase.$("\\*`'u7F d)q+}6|"), org.rusherhack.client.impl.render.RenderImpl7.C_022D("Qjdp}~dvs~|si?bz`suqylxzc?ykurc?yq0f\u007fjb?xpd}qm"), ModuleCategory.COMBAT);
            var6.RusherhackImpl8 = new EnumSetting<>(ElementBase.$("\b{!q"), C_00F5.WHITELIST);
            new ItemListSetting();
            String var10003 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Hxvdz|vck");
            int var10006 = 1;
            class_1792[] var10004 = new class_1792[8];
            var10006 = true;
            var10006 = 5 >> 3;
            int var10008 = 1;
            var10004[var10006] = class_1802.field_8287;
            var10008 = 4 ^ 5;
            var10004[4 ^ 5] = class_1802.field_8367;
            int var17 = 1;
            var10004[2] = class_1802.field_8463;
            var17 = true;
            var10004[3] = class_1802.field_8301;
            var17 = true;
            var10004[4] = class_1802.field_8233;
            var17 = true;
            var10004[5] = class_1802.field_8634;
            var17 = true;
            ((Object[])6)[class_2246.field_10540] = (Object)class_2248.method_8389();
            int var10009 = 1;
            ((Object[])7)[class_2246.field_10443] = (Object)class_2248.method_8389();
            this(var10004, var10004);
            var10003.RusherhackImpl3 = ListSetting.setVisibility(() -> {
               C_00F5 var10001 = (C_00F5)Setting.getValue();
               return C_00F5.equals(C_00F5.WHITELIST);
            });
            org.rusherhack.client.impl.Module_9862F5.ƒ();
            String var10007 = ElementBase.$("V)u&\u007f)}6`");
            var17 = 2 & 5;
            boolean var10010 = true;
            class_1792[] var23 = new class_1792[var17];
            var10010 = true;
            (new ItemListSetting(var10007, var23)).C_023F = ListSetting.setVisibility(() -> {
               C_00F5 var10001 = (C_00F5)Setting.getValue();
               return C_00F5.equals(C_00F5.BLACKLIST);
            });
            var3 = var6;
            String var10015 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Hxv|zY{|z");
            int var10016 = 3 ^ 3;
            boolean var10018 = true;
            var6.Ϡ = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
            var10015 = ElementBase.$("]+b z1{7m");
            var10016 = 3 & 4;
            var10018 = true;
            var6.Ă = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
            String var10014 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Pvyx~~{");
            int var38 = 3 >> 2;
            int var10017 = 1;
            var6.Ԃ = new BooleanSetting(var10014, Boolean.valueOf((var38 != 0)));
            String var10013 = ElementBase.$("@-f g-{)p");
            boolean var42 = true;
            Integer var34 = 12;
            var10017 = 5 >> 2;
            Integer var39 = 5 >> 2;
            var10018 = true;
            var6.Ђ = new NumberSetting<>(var10013, var34, var39, 63);
            String var10012 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("[usqf");
            int var40 = 5 >> 2;
            Integer var33 = 5 >> 2;
            int var35 = 3 >> 2;
            var42 = true;
            Integer var36 = var35;
            boolean var45 = true;
            var6.ArgImpl13 = new NumberSetting<>(var10012, var33, var36, 20);
            var6.ѣ = new ConcurrentLinkedQueue<>();
            var6.Ȑ = new WeakHashMap<>();
            var6.δ = new Timer();
            boolean var12 = true;
            Setting[] var10005 = new Setting[8];
            boolean var13 = true;
            int var14 = 3 & 4;
            var10009 = true;
            var10005[var14] = var6.RusherhackImpl8;
            var10009 = 2 ^ 3;
            var10005[2 ^ 3] = var6.C_023F;
            boolean var26 = true;
            var10005[2] = var6.RusherhackImpl3;
            var26 = true;
            var10005[3] = var6.Ϡ;
            var26 = true;
            var10005[4] = var6.Ă;
            var26 = true;
            var10005[5] = var6.Ԃ;
            var26 = true;
            var10005[6] = var6.Ђ;
            var26 = true;
            var10005[7] = var6.ArgImpl13;
            Module.registerSettings(var10005);
            RusherhackImpl5 var7 = new RusherhackImpl5(ElementBase.$("|*`'u7f d)q+}6|"), org.rusherhack.client.impl.render.RenderImpl7.C_022D("vdz}l"));
            RusherhackImpl5 var5 = new RusherhackImpl5(ElementBase.$("|*`'u7f d)q+}6|"), org.rusherhack.client.impl.render.RenderImpl7.C_022D("}|~st|vck"));
            Configuration.getFile();
            RusherhackImpl5 var15 = File.exists();
            if (var3 == null) {
               if (var15 != false) {
                  JsonConfiguration.read(var7);
                  JsonConfigurationImpl.ɖ();
                  Iterator var8 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$160 var4 = (Rusherhack$160)Iterator.next();
                     ListSetting.add(Rusherhack$160.ɗ());
                     if (var3 != null) {
                        break label55;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.Ȩ();
                  JsonConfigurationImpl2.C_0401(var6.RusherhackImpl3);
               }

               var15 = var5;
               if (var3 != null) {
                  break label59;
               }

               Configuration.getFile();
               File.exists();
            }

            if (var15 == false) {
               return;
            }

            JsonConfiguration.read(var5);
         }

         JsonConfigurationImpl.ɖ();
         List.iterator();
      }

      while (true) {
         if (!Iterator.hasNext()) {
            org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
            ConfigManagerImpl.Ȩ();
            JsonConfigurationImpl2.C_0401(var6.C_023F);
            break;
         }

         Rusherhack$160 var9 = (Rusherhack$160)Iterator.next();
         if (var3 != null) {
            break;
         }

         ListSetting.add(Rusherhack$160.ɗ());
      }
   }

   @Subscribe
   private void Module_76BBAF(EventPacket$Receive var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_BE0AEA var6 = this;
      class_2596 var9;
      class_2596 var10001 = var9 = EventPacket.getPacket();
      if (var4 == null) {
         if (!(var10001 instanceof class_2653)) {
            return;
         }

         var10001 = var9;
      }

      class_2653 var5 = (class_2653)var10001;
      int var10 = class_2653.method_11450();
      Long var10003 = var10;
      if (var4 == null) {
         if (!WeakHashMap.containsKey(var10003)) {
            return;
         }

         var10003 = var6.Ȑ;
         Integer.valueOf(var10);
      }

      var10003 = (Long)WeakHashMap.get(var10003);
      long var7 = Long.longValue();
      if (var4 == null) {
         if (System.currentTimeMillis() - var7 <= j) {
            int var10007 = 3 >> 1;
            EventCancellable.setCancelled((3 >> 1 != 0));
         } else {
            WeakHashMap.remove(var10);
         }
      }
   }

   @Subscribe
   private void Ѕ(EventUpdate var1) {
      long var2;
      int[] var4;
      Object var10000;
      var2 = a ^ 74223001104899L;
      var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      var26 = this;
      var10000 = Globals.mc.field_1755 instanceof class_465;
      label326:
      if (var4 == null) {
         if (var10000 != 0) {
            var10000 = var26.Ă;
            Boolean var10001 = (Boolean)Setting.getValue();
            boolean var10002 = Boolean.booleanValue();
            if (var4 != null) {
               break label326;
            }

            if (!var10002) {
               return;
            }
         }

         var10000 = var26.Ă;
         Boolean var33 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label318:
      if (var4 == null) {
         if (var10000 != 0) {
            var10000 = Globals.mc.field_1755 instanceof class_490;
            if (var4 != null) {
               break label318;
            }

            if (var10000 == 0) {
               var10000 = Globals.mc.field_1755 instanceof class_465;
               if (var4 != null) {
                  break label318;
               }

               if (var10000 != 0) {
                  return;
               }
            }
         }

         var10000 = var26.ѣ;
         Queue.isEmpty();
      }

      label305: {
         if (var4 == null) {
            if (var10000 == 0) {
               var10000 = 2 ^ 3;
               int var37 = 2 ^ 3;
               break label305;
            }

            var10000 = false;
         }

         boolean var36 = true;
      }

      class_1799 var23 = (class_1799)var10000;
      var10000 = var23;

      while (true) {
         if (var10000 != 0) {
            var10000 = var26.δ;
            Integer var38 = (Integer)Setting.getValue();
            boolean var10003 = Timer.ticksPassed(Integer.intValue());
            if (var4 != null || var4 != null) {
               break;
            }

            Runnable var7;
            if (var10003 && (var7 = (Runnable)Queue.poll()) != null) {
               Runnable.run();
               Timer.reset();
               continue;
            }
         }

         var10000 = var23;
         break;
      }

      if (var4 == null) {
         if (var10000 != 0) {
            return;
         }

         var10000 = var26.Ϡ;
         Boolean var34 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label286:
      if (var4 == null) {
         if (var10000 != 0) {
            var10000 = PlayerUtils.getInput();
            boolean var35 = PlayerInput.hasHorizontalInput();
            if (var4 != null) {
               break label286;
            }

            if (var35) {
               return;
            }
         }

         var10000 = 36;
         boolean var39 = true;
      }

      Object var29 = var10000;

      while (true) {
         Boolean var40;
         int var41;
         label202: {
            var40 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               var41 = 45;
               boolean var10005 = true;
               if (var4 == null) {
                  break label202;
               }
            } else {
               var41 = 44;
            }

            boolean var42 = true;
         }

         label275: {
            if (var40 <= var41) {
               class_1723.method_7611((int)var29);
               var23 = class_1735.method_7677();
               int var43 = Ӥ(var23);
               if (var4 == null) {
                  if (var43 == 0 && var4 == null) {
                     break label275;
                  }

                  var43 = 27;
                  boolean var10007 = true;
               }

               int[] var44 = new int[var43];
               int var47 = 1;
               int[] var9 = var44;
               var43 = 6222;
               boolean var10008 = true;
               int var5 = -1;
               long var10006 = 2098682185468072185L ^ var2;
               var47 = 3 >> 2;
               int var10009 = 1;
               class_1723 var46 = 9;
               boolean var49 = true;
               Object var6 = 9;

               while (true) {
                  var50 = true;
                  var10008 = true;
                  if (!(var46 <= 35)) {
                     break;
                  }

                  var46 = Globals.mc.field_1724.field_7498;
                  class_1723.method_7611((int)var6);
                  class_1799 var10 = class_1735.method_7677();
                  class_1799 var16 = var10;
                  var50 = class_1799.method_31577(var23, var16);
                  if (var4 != null) {
                     break;
                  }

                  if (var4 == null) {
                     label216:
                     if (var50 != false) {
                        label213: {
                           Object var11 = class_1799.method_7947();
                           boolean var10012 = true;
                           ((Object[])var10)[var6 - 9] = (class_1799)var11;
                           var10008 = (var5 != 0);
                           var10009 = -1;
                           boolean var10011 = true;
                           if (var4 == null) {
                              if (var5 != -1) {
                                 var10009 = var9[var5];
                                 if (var4 != null) {
                                    break label216;
                                 }

                                 if (var11 >= var10009) {
                                    break label213;
                                 }
                              }

                              var10008 = (boolean)var6;
                              var10009 = 9;
                              var10011 = true;
                           }

                           var5 = var10008 - var10009;
                        }

                        var10008 = true;
                        boolean var57 = true;
                     }

                     var6++;
                  }
               }

               if (var4 == null) {
                  if (var50 == false && var4 == null) {
                     break label275;
                  }

                  var50 = var23;
                  class_1799.method_7914();
                  var6 = var23 - class_1799.method_7947();
                  var10009 = var9[var5];
               }

               if (var4 == null) {
                  if (var50 > var6) {
                     var50 = 5 >> 2;
                     var10009 = 5 >> 2;
                  } else {
                     var50 = false;
                     var10008 = true;
                  }
               }

               class_1799 var30 = var50;
               Object var31 = var29;
               var23 = var5;
               WeakHashMap.put(Integer.valueOf((int)var29), System.currentTimeMillis());
               Object var17 = var23;
               Queue.add(() -> {
                  boolean var10003x = true;
                  int var10000x = var17 + 9;
                  int var10001x = 2 & 5;
                  var10003x = true;
                  InventoryUtils.clickSlot(var10000x, (var10001x != 0));
               });
               Object var18 = var31;
               Queue.add(() -> {
                  int var10001x = 2 & 5;
                  boolean var10003x = true;
                  InventoryUtils.clickSlot(var18, (var10001x != 0));
               });
               Object var10010 = var30;
               if (var4 == null) {
                  if (var30 != false) {
                     Object var19 = var23;
                     Queue.add(() -> {
                        boolean var10003x = true;
                        int var10000x = var19 + 9;
                        int var10001x = 3 ^ 3;
                        var10003x = true;
                        InventoryUtils.clickSlot(var10000x, (var10001x != 0));
                     });
                  }

                  var10010 = var6 -= var9[var5];
                  int var10013 = 3 & 4;
                  boolean var10015 = true;
                  var9[var5] = var10013;
               }

               if (var4 == null) {
                  if (var10010 <= 0) {
                     return;
                  }

                  boolean var64 = true;
                  var23 = -1;
                  var10010 = 2 & 5;
                  var64 = true;
               }

               var5 = var10010;

               Object var62;
               label263: {
                  while (true) {
                     if (var10010 >= var9.length) {
                        var10010 = var23;
                        break;
                     }

                     Object var8;
                     var10010 = var8 = var9[var5];
                     if (var4 == null) {
                        var62 = var6;
                        if (var4 != null) {
                           break label263;
                        }

                        if (var10010 >= var6) {
                           var23 = (class_1799)var5;
                           var10010 = var8;
                           if (var4 == null) {
                              if (var8 > var6) {
                                 var10010 = 4 ^ 5;
                                 int var66 = 4 ^ 5;
                              } else {
                                 var10010 = false;
                                 var62 = true;
                              }
                           }

                           var30 = (class_1799)var10010;
                           var10010 = var23;
                           break;
                        }

                        var10010 = ++var5;
                     }
                  }

                  var62 = -1;
                  boolean var67 = true;
               }

               if (var4 == null) {
                  if (var10010 == var62) {
                     return;
                  }

                  var10010 = var23;
                  var62 = 9;
                  boolean var68 = true;
               }

               var5 = var10010 + var62;
               int var20 = var5;
               Queue.add(() -> {
                  int var10001x = 2 & 5;
                  boolean var10003x = true;
                  InventoryUtils.clickSlot(var20, (var10001x != 0));
               });
               Object var21 = var31;
               Queue.add(() -> {
                  int var10001x = 5 >> 3;
                  boolean var10003x = true;
                  InventoryUtils.clickSlot(var21, (var10001x != 0));
               });
               if (var4 != null) {
                  return;
               }

               if (var30 != false) {
                  int var22 = var5;
                  Queue.add(() -> {
                     int var10001x = 5 >> 3;
                     boolean var10003x = true;
                     InventoryUtils.clickSlot(var22, (var10001x != 0));
                  });
                  return;
               }
            }

            return;
         }

         var29++;
      }
   }

   @Override
   public String getMetadata() {
      return String.valueOf(Setting.getValue());
   }

   private boolean Ӥ(class_1799 var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      class_1799 var7 = var1;
      Module_BE0AEA var8 = this;
      boolean var10001 = class_1799.method_7960();
      if (var4 == null) {
         label110:
         if (!var10001) {
            if (var4 == null) {
               class_1799.method_7947();
               if ((Integer)Setting.getValue() > Integer.intValue()) {
                  break label110;
               }
            }

            class_1792 var5 = class_1799.method_7909();
            class_1799 var6 = 4 ^ 5;
            Z var10003 = class_1799.method_7914();
            if (var4 == null) {
               if ((Integer)Setting.getValue() < Integer.intValue()) {
                  class_1799.method_7947();
                  class_1799 var10007 = var7;
                  int var10008 = class_1799.method_7914();
                  if (var4 == null) {
                     if (var7 < var10008) {
                        var10007 = 4 ^ 5;
                        int var10009 = 4 ^ 5;
                     } else {
                        var10007 = false;
                        boolean var13 = true;
                     }
                  }

                  var6 = var10007;
               }

               C_00F5 var10006 = (C_00F5)Setting.getValue();
               C_00F5.equals(C_00F5.WHITELIST);
            }

            label118: {
               class_1799 var10004;
               label86: {
                  label119: {
                     if (var4 == null) {
                        if (var10003 != 0) {
                           var10003 = var8.RusherhackImpl3;
                           var10004 = ListSetting.contains(var5);
                           if (var4 != null) {
                              break label86;
                           }

                           if (var10004 != false) {
                              break label119;
                           }
                        }

                        var10003 = var8.RusherhackImpl8;
                        C_00F5 var10 = (C_00F5)Setting.getValue();
                        C_00F5.equals(C_00F5.BLACKLIST);
                     }

                     if (var4 != null) {
                        return (boolean)var10003;
                     }

                     if (var10003 == false) {
                        break label118;
                     }

                     var10003 = var8.C_023F;
                     boolean var11 = ListSetting.contains(var5);
                     if (var4 != null) {
                        return (boolean)var10003;
                     }

                     if (var11) {
                        break label118;
                     }
                  }

                  var10004 = var6;
               }

               if (var4 != null) {
                  return (boolean)var10003;
               }

               if (var10004 != false) {
                  int var12 = 3 & 5;
                  return true & true;
               }
            }

            boolean var10005 = true;
            return false;
         }

         var10001 = false;
         boolean var9 = true;
      }

      return var10001;
   }

   static {
      long var16 = a ^ 75641053433793L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1641084040245592140L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var18 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var18;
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
