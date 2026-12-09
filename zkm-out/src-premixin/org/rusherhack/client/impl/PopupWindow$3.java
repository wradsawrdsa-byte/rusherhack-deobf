package org.rusherhack.client.impl;

import com.mojang.authlib.exceptions.AuthenticationException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.utils.Timer;

public final class PopupWindow$3 extends PopupWindow {
   private final Timer member_041E;
   private final k Module_0FEF57;
   private Rusherhack$76 BindSetting$2;
   private final TextComponent C_01DF;
   private final JsonSerializableImpl field_0426;
   private long field_0120;
   private static final Map j = new HashMap(13);

   public PopupWindow$3(ResizeableWindowImpl var1, boolean var2) {
      label26: {
         PopupWindow$3 var28;
         label28: {
            boolean var5 = ResizeableWindowImpl3.FileOutput$2();
            ResizeableWindowImpl var21 = var1;
            var24 = this;
            var24.member_03B4 = var21;
            this(ElementBase.$("\u0004a1| z1}&u1}*z"), var21, 250.0, 100.0);
            Object var12 = null;
            var24.BindSetting$2 = (Rusherhack$76)var12;
            long var13 = 5000L;
            var24.field_0120 = var13;
            var24.member_041E = new Timer();
            Timer var10001 = var24.member_041E;
            Timer.reset();
            WindowView var6;
            k var27 = (var6 = ((PopupWindow)var10001).rootView) instanceof SimpleView;
            if (!var5) {
               if (var27 != false) {
                  SimpleView var22 = (SimpleView)var6;
                  SimpleView.setContentPadding(10.0);
               }

               var28 = var24;
               var24.Module_0FEF57 = new k();
               var24.field_0426 = new JsonSerializableImpl("", "");
               if (var5) {
                  break label28;
               }

               var27 = var24.Module_0FEF57;
               k.Render$19(var24.field_0426);
            }

            if (var27 == false) {
               break label26;
            }

            var28 = var24;
         }

         int var15 = 2 ^ 3;
         var28.field_0426.member_0136 = (var15 != 0);
      }

      ParagraphComponent var23 = new ParagraphComponent(var24);
      PopupWindow.addContent(var23);
      TextComponent var26;
      PopupWindow.addContent(var26 = new TextComponent(var24));
      var24.C_01DF = new TextComponent(var24, method_00C1.member_04FE("\u0014(9)2$#.9 yiy"));
      PopupWindow.addContent(var24.C_01DF);
      ComboContent var25;
      PopupWindow.addContent(var25 = new ComboContent(var24));
      ButtonComponent var7 = new ButtonComponent(var24, ElementBase.$("\u0006u+w x"), var24::onClose);
      ComboContent$AnchorSide var16 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var7, var16);
      ComboContent var20 = var25;
      TextComponent var19 = var26;
      ComboContent var18 = var25;
      ParagraphComponent var17 = var23;
      org.rusherhack.client.RusherhackImpl43.EventImpl10(() -> var17.lambda$new$2(var18, var19, var20));
   }

   @Override
   public void tick() {
      PopupWindow$3 var10000;
      boolean var3 = ResizeableWindowImpl3.member_03A3();
      var10000 = this;
      label24:
      if (var3) {
         if (this.BindSetting$2 != null) {
            var10000 = this;
            if (!var3) {
               break label24;
            }

            if (Timer.passed(this.field_0120)) {
               Timer.reset();
               ExecutorService.submit(() -> {
                  boolean var3x = ResizeableWindowImpl3.FileOutput$2();
                  TextComponent.setText(ElementBase.$("W-q&\u007f,z\":k:"));
                  if (!var3x && Rusherhack$67()) {
                     PopupWindow.onClose();
                  } else {
                     TextComponent.setText(method_00C1.member_04FE("\u0000&>3>)0g1(%g62#/2)#.4&#.8)yiy"));
                  }

                  Timer.reset();
               });
            }
         }

         var10000 = this;
      }

      var10000.tick();
   }

   public boolean Rusherhack$67() {
      boolean var3 = ResizeableWindowImpl3.member_03A3();
      PopupWindow$3 var4 = this;

      try {
         if (RusherhackImpl10.C_03B5) {
            Logger.info(method_00C1.member_04FE("6+#g:&9&0\"%gf"));
         }

         V var13 = k.member_03AF(var4.BindSetting$2.Rusherhack$107);
         if (RusherhackImpl10.C_03B5) {
            Logger.info(ElementBase.$("u)`ey$z$s fe&"));
         }

         if (var13 != null) {
            Object var15 = RusherhackImpl10.C_03B5;
            if (var3) {
               if (RusherhackImpl10.C_03B5) {
                  Logger.info(method_00C1.member_04FE("6+#g:&9&0\"%gd"));
               }

               var15 = var4.Module_0FEF57;
               k.Module_3DA9FF(var13);
            }

            if (var3) {
               if (var15 != 0) {
                  Logger.info(ElementBase.$("u)`ey$z$s fe "));
               }

               var15 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
               org.rusherhack.client.RusherhackImpl49.Module_4E234A();
               RusherhackImpl10.Rusherhack$2(var4.field_0426);
            }

            if (!var3) {
               return (boolean)var15;
            }

            if (var15 != 0) {
               Logger.info(method_00C1.member_04FE("6+#g:&9&0\"%gb"));
            }

            return true;
         }

         if (!var3) {
            return RusherhackImpl10.C_03B5;
         }

         if (RusherhackImpl10.C_03B5) {
            Logger.info(ElementBase.$("u)`ey$z$s fe\""));
         }
      } catch (AuthenticationException var11) {
         String var16 = AuthenticationException.getMessage();
         int var10005 = 3 >> 1;
         Object[] var10003 = new Object[3 >> 1];
         int var20 = 1;
         var20 = 5 >> 3;
         boolean var10007 = true;
         var10003[var20] = var11;
         Object[] var9 = var10003;
         ILog.error(var16, var9);
         ResizeableWindowImpl.C_02A1("Failed to add Minecraft account: " + AuthenticationException.getMessage());
         int var22 = 4 ^ 5;
         return true ^ true;
      } catch (Throwable var12) {
         String var10001 = method_00C1.member_04FE("\u0011&>+2#w38g4/2$<g6+#g$363\"4v");
         int var10004 = 5 >> 2;
         Object[] var10002 = new Object[5 >> 2];
         int var18 = 1;
         var18 = 3 >> 2;
         boolean var10006 = true;
         var10002[var18] = var12;
         Object[] var10 = var10002;
         ILog.error(var10001, var10);
      }

      boolean var17 = true;
      return false;
   }

   private static Throwable keyCodec(Throwable var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
