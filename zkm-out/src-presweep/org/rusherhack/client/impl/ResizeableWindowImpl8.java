package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.notification.type.Notification;

public final class ResizeableWindowImpl8 extends ResizeableWindow {
   private final ListView<Ĉ> C_0407;
   private final TabbedView Ѳ;
   public final ListView$Column Ȝ;
   public final List<Ĉ> Rusherhack$90;
   public final ListView$Column Module_AF9E7C;
   private static final long c = 5405575823093L;
   private static final Map q = new HashMap(13);
   private static final long r;

   @Override
   public WindowView getRootView() {
      return this.Ѳ;
   }

   public ResizeableWindowImpl8() {
      ResizeableWindowImpl8 var3 = this;
      this(Notification.$("\u0014J+W\fF+W"), 300.0, 300.0, 300.0, 200.0);
      var3.Rusherhack$90 = new ArrayList<>();
      var3.C_0407 = new ListView<>(PlayerMessage.$("\u0004\u0010 \u00051\u0004$$(\u001b5"), var3, var3.Rusherhack$90);
      var3.C_0407.Ȝ = ListView.addColumn(Notification.$("\u0016B5F"));
      ListView var10002 = var3.C_0407;
      String var10003 = PlayerMessage.$("1$\t3");
      Comparator var10004 = Comparator.comparingInt(var0 -> var0.RusherhackImpl42);
      double var9 = 0.4;
      Comparator var10 = var10004;
      var10002.Module_AF9E7C = ListView.addColumn(var10003, var10, var9);
      List var14 = 3 ^ 3;
      boolean var17 = true;
      List var12 = var14;

      while (true) {
         int var16 = (int)r;
         boolean var10005 = true;
         if (!(var14 < var16)) {
            ArrayList var13 = new ArrayList();
            List.add(var3.C_0407);
            List.add(
               new ParagraphComponent(var3, Notification.$("w0J+\u00031PxP7N=\u0003(F*P1P,F6Wx@7M,F6WxW0B,\u00031PxQ=M<F*F<\u0003:F4L/\u0003,K=\u00034J+W.J=T"))
            );
            var3.Ѳ = new TabbedView(var3, var13);
            return;
         }

         Ĉ var4;
         Ĉ var15 = var4 = new Ĉ(var3, var3, var3.C_0407);
         String var11 = "Example " + var12;
         var15.Module_7BB173 = var11;
         var12++;
         var14 = var3.Rusherhack$90;
         List.add(var4);
      }
   }

   static {
      long var5 = c ^ 55727092242097L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2504745754918038933L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      r = var7;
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
