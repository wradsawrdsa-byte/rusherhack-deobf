package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment;
import org.rusherhack.client.api.ui.window.view.SplitView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.core.setting.ListSetting;

public final class ResizeableWindow$2 extends ResizeableWindow {
   private final List<Җ> TextHudElementImpl14;
   private final z Module_374534;
   private final List<ListItemContent$5> ƕ;
   private final ListView$2 Render$21;
   private static final int EventCancellableImpl16;
   private final WindowView Ɩ;
   public boolean Ԕ;
   private static final int Ϟ;
   private final TextFieldComponent Render$17;
   private static boolean Ձ;
   private static final long c = 26624032376432L;
   private static final Map q = new HashMap(13);

   @Override
   public void onClose() {
      RusherHackAPI.getWindowManager();
      IWindowManager.closePopup(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void tick() {
      boolean var3 = Д();
      ResizeableWindow$2 var4 = this;
      ResizeableWindow$2 var10000 = var4;
      if (var3) {
         if (var4.Ԕ) {
            List.clear();
            List.clear();
            String var7 = TextFieldComponent.getValue();
            ListSetting var10004 = (ListSetting)RusherhackImpl41.Ց();
            ListSetting.getPossibleElements();
            Iterator var5 = Collection.iterator();

            ResizeableWindow$2 var22;
            z var10025;
            label145:
            while (true) {
               label142: {
                  label141:
                  while (true) {
                     if (Iterator.hasNext()) {
                        Object var8 = Iterator.next();
                        Җ var15 = new Җ(var4, var8, var4.Render$21);
                        ListSetting var10009 = (ListSetting)RusherhackImpl41.Ց();
                        String var10010 = ListSetting.contains(var8);
                        if (!var3) {
                           if (var10010 == false) {
                              break label142;
                           }
                           break;
                        }

                        if (var3) {
                           if (var10010 != false) {
                              continue;
                           }

                           var10010 = var7;
                           String.isBlank();
                        }

                        if (var3) {
                           if (var10010 != false) {
                              List.add(var15);
                              if (var3) {
                                 continue;
                              }
                           }
                        } else if (var3) {
                           continue;
                        }

                        ListView.getColumns();
                        Iterator var6 = List.iterator();

                        label92:
                        while (true) {
                           if (!Iterator.hasNext()) {
                              continue label141;
                           }

                           ListView$Column var9 = (ListView$Column)Iterator.next();

                           do {
                              Җ.getAsString(var9);
                              String.toLowerCase();
                              if (!String.contains(String.toLowerCase())) {
                                 continue label92;
                              }

                              List.add(var15);
                           } while (!var3);

                           if (var3) {
                              continue label141;
                           }

                           ListSetting var10020 = (ListSetting)RusherhackImpl41.Ց();
                           var5 = ListSetting.iterator();
                           break;
                        }
                     } else {
                        ListSetting var10008 = (ListSetting)RusherhackImpl41.Ց();
                        var5 = ListSetting.iterator();
                     }

                     if (!Iterator.hasNext()) {
                        break label142;
                     }
                     break;
                  }

                  label135:
                  while (true) {
                     Object var20 = Iterator.next();
                     ListItemContent$5 var16 = new ListItemContent$5(var4, var20, var4.Module_374534);
                     Object var10024 = String.isBlank();
                     if (var3) {
                        var10025 = (z)var10024;
                        var22 = var4;
                        if (!var3) {
                           break label145;
                        }

                        if (var10024 != false) {
                           List.add(var16);
                           if (!Iterator.hasNext()) {
                              break;
                           }
                        } else {
                           ListView.getColumns();
                           Iterator var19 = List.iterator();

                           label131:
                           while (Iterator.hasNext()) {
                              ListView$Column var21 = (ListView$Column)Iterator.next();

                              do {
                                 ListItemContent$5.getAsString(var21);
                                 String.toLowerCase();
                                 if (!String.contains(String.toLowerCase())) {
                                    continue label131;
                                 }

                                 List.add(var16);
                              } while (!var3);

                              if (!var3 || !Iterator.hasNext()) {
                                 break label135;
                              }
                              continue label135;
                           }

                           if (!Iterator.hasNext()) {
                              break;
                           }
                        }
                     } else if (!Iterator.hasNext()) {
                        break;
                     }
                  }
               }

               int var10023 = 3 >> 2;
               var22 = var4;
               ListView$2 var23 = var4.Render$21;
               ListView.resort();
               var10025 = ((ResizeableWindow$2)var23).Module_374534;
               ListView.resort();
               boolean var10027 = true;
               break;
            }

            z var14 = var10025;
            var22.Ԕ = (boolean)var14;
         }

         var10000 = var4;
      }

      var10000.tick();
   }

   public ResizeableWindow$2(RusherhackImpl14 var1) {
      ResizeableWindow$2 var6 = this;
      İ();
      var6.ǩ = var1;
      this(((ListSetting)RusherhackImpl14.Rusherhack$38(var1)).getDisplayString(), Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F - 275.0F, Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F - 200.0F, 550.0, 400.0);
      int var12 = 3 >> 1;
      var6.Ԕ = (var12 != 0);
      var6.TextHudElementImpl14 = Collections.synchronizedList(new ArrayList<>());
      var6.ƕ = Collections.synchronizedList(new ArrayList<>());
      var6.Render$21 = new ListView$2(var6, org.rusherhack.client.impl.render.RenderImpl7.C_022D("O\u007flcvrsu?Usuruqdl"), var6, var6.TextHudElementImpl14);
      var6.Module_374534 = new z(var6, org.rusherhack.client.impl.render.RenderImpl7.C_022D("Usuruqdl"), var6, var6.ƕ);
      var6.Render$17 = new TextFieldComponent(var6, org.rusherhack.client.impl.render.RenderImpl7.C_022D("Czqmsw"), 100.0);
      TextFieldComponent.getTextField();
      TextField.setConsumer(var1x -> {
         ResizeableWindow$2 var9 = this;
         int var8 = 3 >> 1;
         var9.Ԕ = (var8 != 0);
      });
      ComboContent var17 = new ComboContent(var6);
      ComboContent.addContent(var6.Render$17);
      SimpleView var5 = new SimpleView(var6, new ArrayList<>());
      SimpleView.setAlignment(SimpleView$Alignment.CENTER);
      SimpleView.setVerticalAlignment(SimpleView$VerticalAlignment.CENTER);
      ButtonComponent var15 = new ButtonComponent(var6, org.rusherhack.client.impl.render.RenderImpl7.C_022D("!"), () -> {
         Җ var10001 = (Җ)ListView.getSelectedItem();
         Җ.onDoubleClick();
      });
      ButtonComponent.setPredicate(var1x -> {
         if (ListView.getSelectedItem() != null) {
            int var2 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      ButtonComponent var7 = new ButtonComponent(var6, org.rusherhack.client.impl.render.RenderImpl7.C_022D("#"), () -> {
         ListItemContent$5 var10001 = (ListItemContent$5)ListView.getSelectedItem();
         ListItemContent$5.onDoubleClick();
      });
      ButtonComponent.setPredicate(var1x -> {
         if (ListView.getSelectedItem() != null) {
            int var2 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      WindowView.add(var15);
      WindowView.add(var5);
      SimpleView var16 = new SimpleView(var6, new ArrayList<>());
      new SplitView(org.rusherhack.client.impl.render.RenderImpl7.C_022D("l`syk"), var6, var6.Render$21, var5, 20.0, var6.Module_374534);
      WindowView.add(var17);
      WindowView.add(var16);
      ComboContent var10011 = new ComboContent(var6);
      ComboContent$AnchorSide var13 = ComboContent$AnchorSide.LEFT;
      ComboContent.addContent(var6.Render$21, var13);
      ComboContent$AnchorSide var14 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(((ResizeableWindow$2)var10011).Module_374534, var14);
      var6.Ɩ = new TabbedView(var6, List.of(var16));
   }

   @Override
   public WindowView getRootView() {
      return this.Ɩ;
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public static void TextHudElementImpl9(boolean var0) {
      Ձ = var0;
   }

   public static boolean İ() {
      return Ձ;
   }

   public static boolean Д() {
      boolean var0 = İ();
      return !var0;
   }

   static {
      long var20 = c ^ 32830420096738L;
      TextHudElementImpl9(false);
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "tâ\u0014'°R\u0015Uz9½N\u008f\u000f\u000e<";
      int var6 = "tâ\u0014'°R\u0015Uz9½N\u008f\u000f\u000e<".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var23 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      Ϟ = (int)var0[0];
      EventCancellableImpl16 = (int)var0[1];
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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
