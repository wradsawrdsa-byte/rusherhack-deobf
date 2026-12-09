package org.rusherhack.client.impl;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class ResizeableWindowImpl4 extends ResizeableWindow {
   private final List<WindowContent> ResizeableWindowImpl;
   private final TabbedView field_056A;
   private static final long c = 123333345088344L;
   private static final Map q = new HashMap(13);
   private static final long r;

   public ResizeableWindowImpl4() {
      ResizeableWindowImpl4 var4 = this;
      boolean var10000 = member_0108.RichTextView$2();
      this(method_00C1.member_04FE("\u00136%w\u001324#"), 200.0, 100.0, 200.0, 150.0);
      var4.ResizeableWindowImpl = new ArrayList<>();
      var4.field_056A = new TabbedView(var4, var4.ResizeableWindowImpl);
      ArrayList var8 = new ArrayList();
      boolean var3 = var10000;
      List.add(new ContextAction(Version.$("1\u0003\u0016\b\nM,\b\u0000\u0019"), () -> PrintStream.println(Version.$(",\b\u000b\u0019"))));
      ArrayList var5 = new ArrayList();
      Object var10002 = 2 & 5;
      boolean var10004 = true;
      Object var6 = var10002;
      Object var10001 = var6;

      while (true) {
         var10002 = (int)r;
         var10004 = true;
         if (var10001 >= var10002) {
            var10001 = new ArrayList();
            break;
         }

         TextComponent var7 = new TextComponent(var4, "Hello world! " + var6);
         var10001 = var5;
         if (var3) {
            break;
         }

         var6++;
         WindowContent.setContextMenu(var8);
         List.add(var7);
      }

      var6 = var10001;
      List.add(new ContextAction(method_00C1.member_04FE("\u0004$%(;+\u0014"), () -> PrintStream.println(method_00C1.member_04FE("\u001324#"))));
      ScrollableView var13 = new ScrollableView(Version.$(">\u001b\u001f\u0017\u0001\u0014\f\u001a\u0001\u001dM,\b\u0000\u0019"), var4, var5);
      SimpleView var9 = new SimpleView(
         method_00C1.member_04FE("\u0004.:7;\"w1>\" "),
         var4,
         List.of(new TextComponent(var4, Version.$("\u0019\u0010\u0004\u000bM\u0011\u001eX\fX\t\u0011\u000b\u001e\b\n\b\u0016\u0019X\u0019\u0019\u000f")))
      );
      WindowContent.setContextMenu((List<ContextAction>)var6);
      List.add(var13);
      List.add(var9);
      ArrayList var10 = new ArrayList();
      List.add(new ContextAction(method_00C1.member_04FE("\u0003\"/3\u0014"), () -> PrintStream.println(Version.$(",\b\u000b\u0019"))));
      ParagraphComponent var11 = new ParagraphComponent(
         var4,
         Version.$(
            "\f\u0005\u0011\u001eX\u0004\u000bM\u0019\u0003X\b\u0000\f\u0015\u001d\u0014\bX\u0002\u001eM\b\b\n\u001e\u0011\u001e\f\b\u0016\u0019X\u000e\u0017\u0003\f\b\u0016\u0019"
         )
      );
      WindowContent.setContextMenu(var10);
      List.add(var11);
      List.add(new ParagraphComponent(var4, method_00C1.member_04FE(".#g .;+w&;06>$g5\"w52)3\"%\"3g9(w*63#\"%g#/2g#&5")));
      if (Setting.member_0509()) {
         member_0108.C_03BB(!var3);
      }
   }

   @Override
   public WindowView getRootView() {
      return this.field_056A;
   }

   static {
      long var5 = c ^ 137818941113092L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4182419092009992359L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      r = var7;
   }

   private static IdentifierException e(IdentifierException var0) {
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
