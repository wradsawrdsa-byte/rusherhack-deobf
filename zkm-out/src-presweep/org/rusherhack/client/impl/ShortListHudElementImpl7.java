package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URI;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ShortListHudElementImpl7 extends ShortListHudElement {
   private final BooleanSetting Rusherhack$25;
   private final Timer К;
   private int PopupWindow$3;
   private final BooleanSetting Mixin;
   private int Ƃ;
   private static final long e = 22492941861577L;
   private static final Map p = new HashMap(13);
   private static final long q;

   public ShortListHudElementImpl7() {
      int var10001 = 2;
      super(RusherhackImpl31.p("\u0013?'?'"));
      String var10013 = Notification.$("\u0016L*N9O");
      int var10016 = 3 & 5;
      this.Rusherhack$25 = new BooleanSetting(var10013, true & true);
      String var10012 = RusherhackImpl31.p("\u001a0#-8+>;");
      int var10015 = 4 ^ 5;
      this.Mixin = new BooleanSetting(var10012, true ^ true);
      this.К = new Timer(0L);
      boolean var10009 = true;
      int var7 = -1;
      this.Ƃ = var7;
      boolean var10007 = true;
      int var8 = -1;
      this.PopupWindow$3 = var8;
      HudElement.setDescription(Notification.$("\fQ9@3PxW0FxM-N:F*\u00037ExS4B!F*PxJ6\u0003jAjW\u007fPxR-F-F"));
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = this.Rusherhack$25;
      var10006 = 2 ^ 3;
      var10002[2 ^ 3] = this.Mixin;
      IFeatureConfigurable.registerSettings(var10002);
   }

   private void Render$6() {
      ExecutorService.execute(() -> {
         ShortListHudElementImpl7 var3 = this;

         try {
            int[] var12;
            int[] var10000 = var12 = ListHudElementImpl5();
            int var10002 = 3 >> 1;
            int var15 = 3 >> 2;
            boolean var16 = true;
            int var8 = var12[var15];
            var3.Ƃ = var8;
            boolean var10004 = true;
            int var9 = var10000[var10002];
            var3.PopupWindow$3 = var9;
         } catch (Throwable var11) {
            HudElement.getLogger();
            Notification.$("\rM9A4FxW7\u0003-S<B,FxR-F-FxO=M?W0\u0019xXh^");
            int var10005 = 1;
            Object[] var10003 = new Object[2];
            var10005 = true;
            var10005 = 5 >> 3;
            boolean var10007 = true;
            ((Object[])var10005)[var11] = (int)Throwable.getMessage();
            int var10008 = 3 >> 1;
            var10003[3 >> 1] = var11;
            Object[] var10 = var10003;
            ILog.warn((String)var10003, var10);
         }
      });
   }

   @Subscribe
   private void Ż(EventUpdate var1) {
      String[] var4 = Ӟ.Ϸ();
      if (var4 == null) {
         if (!Timer.passed(TimeUnit.toMillis(q))) {
            return;
         }

         Render$6();
      }

      Timer.reset();
   }

   public static int[] ListHudElementImpl5() {
      URI var10000 = URI.create(RusherhackImpl31.p("*>6:1pme#:+dp(p>l<!e3?'?'"));
      BodyHandler var7 = WebUtils.ofJson(JsonObject.class);
      WebUtils.sendGetRequest(var10000, var7);
      JsonObject var2 = (JsonObject)HttpResponse.body();
      int var10003 = 1;
      int[] var10001 = new int[2];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var10005 = true;
      ((Object[])var2)[JsonObject.get(Notification.$("Q=D-O9Q"))] = JsonElement.getAsInt();
      Object var10 = 5 >> 2;
      int var10007 = 5 >> 2;
      ((Object[])var2)[JsonObject.get(RusherhackImpl31.p(":0#-"))] = JsonElement.getAsInt();
      return (int[])var10;
   }

   @Override
   public class_2561[] getComponents() {
      ShortListHudElementImpl7 var4 = this;
      String[] var10000 = Ӟ.Ϸ();
      ArrayList var5 = new ArrayList();
      String[] var3 = var10000;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10002 != false) {
            String var6;
            label47: {
               int var10003 = var4.Ƃ;
               if (var3 == null) {
                  boolean var10006 = true;
                  if (var4.Ƃ == -1) {
                     var6 = RusherhackImpl31.p("\r0+ (+$%j,%0'#&b;7/7/b&'$%>*");
                     break label47;
                  }

                  var10003 = var4.Ƃ;
               }

               var6 = "Queue: " + var10003;
            }

            List.add(class_2561.method_43470(var6));
         }

         var10002 = var4.Mixin;
         Boolean var7 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         String var9;
         label37: {
            int var8 = var4.PopupWindow$3;
            if (var3 == null) {
               boolean var13 = true;
               if (var4.PopupWindow$3 == -1) {
                  var9 = Notification.$("\u001fQ9A:J6DxS*J7Q1W!\u0003)V=V=\u00034F6D,K");
                  break label37;
               }

               var8 = var4.PopupWindow$3;
            }

            var9 = "Priority Queue: " + var8;
         }

         List.add(class_2561.method_43470(var9));
      }

      int var10 = 3 ^ 3;
      boolean var10005 = true;
      class_2561[] var11 = new class_2561[var10];
      var10005 = true;
      return List.toArray(var11);
   }

   static {
      long var5 = e ^ 79497439802117L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 9000358160267464763L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      q = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
