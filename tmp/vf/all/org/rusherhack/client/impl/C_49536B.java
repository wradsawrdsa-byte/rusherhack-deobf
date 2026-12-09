package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_49536B extends ResizeableWindow {
   private final ListView$Column c;
   private final ListView<C_3AD13A> ħ;
   public static C_49536B Օ;
   private final ListView$Column յ;
   private final ListView$Column ɑ;
   private final TabbedView Ϸ;
   private final ArrayList<C_3AD13A> ľ;
   private static final long e = C_D10D50.a(-2874964091434525737L, -1042114944889976844L, MethodHandles.lookup().lookupClass()).a(17628827755764L);
   private static final String[] p;
   private static final String[] q;
   private static final Map r = new HashMap(13);
   private static final long[] s;
   private static final Integer[] t;
   private static final Map u;
   private static final Object[] D = new Object[70];
   private static final String[] E = new String[70];

   public C_49536B() {
      long var1 = e ^ 100789647479500L;
      C_49536B var3 = this;
      short var10002 = 19248;
      long var10003 = 1709580336003923370L ^ var1;
      super("Waypoints", 460.0, 310.0, 250.0, 100.0);
      this.ľ = new ArrayList<>();
      o<"v">(this, -695140510621729880L, var1);

      C_49536B var7;
      label13: {
         try {
            short var15 = 5939;
            long var23 = 5452387952815530413L ^ var1;
            String var16 = o<"S">("rusherhack/graphics/windows/waypoints_window.svg", -694361176669016034L, var1);
            int var24 = e<"b">(18687, 21043872941095183L ^ var1);
            boolean var31 = true;
            int var10005 = e<"b">(30469, 6511578014656300788L ^ var1);
            boolean var10007 = true;
            o<"Ù">(var3, new VectorGraphic(var16, var24, var10005), -693853021257350842L, var1);
         } catch (Exception var5) {
            Logger var10000 = o<"X">(-694745207707665130L, var1);
            short var10001 = 25155;
            long var11 = 5074106756069102815L ^ var1;
            String var9 = o<"S">("Bfmkac$sk'hhec$pe~thmipt$pmi`hs'mdki", -702478656931956752L, var1);
            int var10004 = 3 & 5;
            Object[] var12 = new Object[3 & 5];
            int var21 = 1;
            var21 = 3 ^ 3;
            boolean var10006 = true;
            var12[var21] = var5;
            o<"Ù">(var10000, var9, var12, -694465816457619257L, var1);
            var7 = this;
            break label13;
         }

         var7 = this;
      }

      o<"Ù">(var7, 200.0, -695039154400238935L, var1);
      o<"Ù">(this, 100.0, -693652174329242927L, var1);
      short var25 = 9259;
      long var28 = 3000829316611461808L ^ var1;
      this.ħ = new ListView<>(o<"S">("Waypoints", -694361176669016034L, var1), this, o<"Z">(this, -694069495095790448L, var1));
      List var8 = o<"Ù">(o<"Z">(this, -694470113202626046L, var1), -693949095587741303L, var1);
      short var17 = 9911;
      long var26 = 6206707007398793258L ^ var1;
      o<"Ù">(var8, new ContextAction(o<"S">("Iap", -702478656931956752L, var1), () -> {
         long var1x = e ^ 128973022506374L;
         long var10000x = 5263380708995477849L;
         IWindowManager var3x = RusherHackAPI.getWindowManager();
         C_74D8FD var10001x = new C_74D8FD(this, null);
         long var10002x = 5265907340277201616L;
         var3x.popupWindow(var10001x);
      }), -693612767519049582L, var1);
      o<"Ù">(o<"Z">(this, -694470113202626046L, var1), (Consumer<C_3AD13A>)var0 -> {
         long var1x = e ^ 2537195778716L;
         long var10000x = 6201826882723771719L;
         long var10001x = 6201905401919642747L;
         C_74E8E5 var3x = C_D4316F.π.Ǿ();
         long var10002x = 6200382722574481280L;
         var10002x = 6200100705682424770L;
         var3x.removeWaypoint(var0.Ӌ);
      }, -694235197108039830L, var1);
      ListView var29 = o<"Z">(this, -694470113202626046L, var1);
      short var32 = 14914;
      long var33 = 2281436737338985693L ^ var1;
      this.յ = o<"Ù">(var29, o<"S">("Name", -694361176669016034L, var1), -693797657604967833L, var1);
      ListView var18 = o<"Z">(this, -694470113202626046L, var1);
      var25 = 2098;
      var28 = 1604988716193414820L ^ var1;
      this.c = o<"Ù">(var18, o<"S">("Wbvqau", -702478656931956752L, var1), -693797657604967833L, var1);
      ListView var10 = o<"Z">(this, -694470113202626046L, var1);
      var10002 = 12986;
      var10003 = 7911548898519368738L ^ var1;
      this.ɑ = o<"Ù">(var10, o<"S">("Toggled", -694361176669016034L, var1), 0.75, -695610280058280195L, var1);
      var10002 = 2593;
      var10003 = 4078044060256599224L ^ var1;
      ButtonComponent var6 = new ButtonComponent(this, o<"S">("F`c", -702478656931956752L, var1), () -> {
         long var1x = e ^ 2574251603119L;
         long var10000x = 5774247790926014576L;
         IWindowManager var3x = RusherHackAPI.getWindowManager();
         C_74D8FD var10001x = new C_74D8FD(this, null);
         long var10002x = 5781836633870640121L;
         var3x.popupWindow(var10001x);
      });
      ComboContent var4;
      o<"Ù">(var4 = new ComboContent(this), var6, o<"X">(-694807838718843242L, var1), -695773667347657095L, var1);
      this.Ϸ = new TabbedView(this, o<"S">(o<"Z">(this, -694470113202626046L, var1), var4, -695720807942039179L, var1));
      o<"Ù">(o<"X">(-694656552017486944L, var1), this, -695534294432586845L, var1);
   }

   @Subscribe
   private void ɿ(EventRusherHack$PostInit var1) {
      long var2 = e ^ 98341826022504L;
      long var10001 = 2953027363419872568L;
      this.ę();
   }

   public void ę() {
      long var1 = e ^ 135589577248731L;
      C_49536B var4 = this;
      long var10000 = 3122861714669072549L;
      boolean var8 = C_4DBC7D.ę();
      long var10002 = 3119036875085818247L;
      var10002 = 3120613267886897889L;
      this.ľ.clear();
      boolean var3 = var8;
      var10000 = 3122729224214317056L;
      long var10001 = 3122930804558029116L;
      C_74E8E5 var10 = C_D4316F.π.Ǿ();
      var10001 = 3119442925420772787L;
      List var11 = var10.getWaypoints();
      var10001 = 3120406942177514235L;
      Iterator var7;
      Iterator var12 = var7 = var11.iterator();

      while (true) {
         var10001 = 3119574940484143234L;
         if (!var12.hasNext()) {
            var10001 = 3119762981518999317L;
            var10001 = 3120492029968715136L;
            var4.ħ.resort();
            break;
         }

         var10001 = 3119881186458155472L;
         Waypoint var5 = (Waypoint)var7.next();

         try {
            if (var3) {
               break;
            }

            var12 = var7;
            var10002 = 3119036875085818247L;
            ArrayList var18 = var4.ľ;
            C_3AD13A var23 = new C_3AD13A(var4, var4, var5);
            long var10003 = 3120697578708470332L;
            var18.add(var23);
         } catch (class_151 var6) {
            var10001 = 3123009266491116486L;
            throw e(var6);
         }
      }
   }

   @Override
   public WindowView getRootView() {
      long var1 = e ^ 75957147817467L;
      long var10001 = 3561570274245470946L;
      return this.Ϸ;
   }

   static {
      j();
      long var11 = e ^ 106067898081562L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[9];
      int var18 = 0;
      String var17 = "_\u0089U^L\u0088\u0080\u008dN\u0019ÕíE\bì\u0090Ö÷¡£@&o  F\u0011]ß\u0091¶§@\u001b\u0081\u0005ìwhék!æ\u0091D\\Ù\u008eF~!\u0014\u008f\u0089ßlÃCÕ\u0010\u0096_\u008aÇ\u008eõl\u0006Ì\rå\u001cdÿ\u008fØ©@+\u0088\u0010h\u008fl§\u0013ð\\~\u008ci\u0005¡\u001d\u0090;\u0017@\r\u0018¶.\u0005ü2\u0099Ö Ù\u001e(J\u0002øõ\u0019õ×\u0081\u0099¸FÒ§×±\u0013Y\u0001HoÅ=õ>\u0086]¬×ÛB·v-\u0097ü\t\u0014&\u0080\nSÓ\u001eÁ\u001a1¯ÌdìG\u0010f\u0083ø£\u0085ûö¸ó6ÿ\u0006GB¨\u0092 Ä¢ÃÍ§\u00ad¯\u00961A_=l3 Xas&ÝÙÂ\u008e\\\u0017ç\u0014\u008c\rlpÍ û\u0011À9ÿ3\u001a\u009cU»cø¦I^\u0001»þÔÙÕ\u0014gü?é-À\u0002W¾Æ\u0010ëgv \t*ºu«ýí^¨¦âª";
      int var19 = "_\u0089U^L\u0088\u0080\u008dN\u0019ÕíE\bì\u0090Ö÷¡£@&o  F\u0011]ß\u0091¶§@\u001b\u0081\u0005ìwhék!æ\u0091D\\Ù\u008eF~!\u0014\u008f\u0089ßlÃCÕ\u0010\u0096_\u008aÇ\u008eõl\u0006Ì\rå\u001cdÿ\u008fØ©@+\u0088\u0010h\u008fl§\u0013ð\\~\u008ci\u0005¡\u001d\u0090;\u0017@\r\u0018¶.\u0005ü2\u0099Ö Ù\u001e(J\u0002øõ\u0019õ×\u0081\u0099¸FÒ§×±\u0013Y\u0001HoÅ=õ>\u0086]¬×ÛB·v-\u0097ü\t\u0014&\u0080\nSÓ\u001eÁ\u001a1¯ÌdìG\u0010f\u0083ø£\u0085ûö¸ó6ÿ\u0006GB¨\u0092 Ä¢ÃÍ§\u00ad¯\u00961A_=l3 Xas&ÝÙÂ\u008e\\\u0017ç\u0014\u008c\rlpÍ û\u0011À9ÿ3\u001a\u009cU»cø¦I^\u0001»þÔÙÕ\u0014gü?é-À\u0002W¾Æ\u0010ëgv \t*ºu«ýí^¨¦âª"
         .length();
      char var16 = 'P';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = f(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     p = var20;
                     q = new String[9];
                     u = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "9)Þå4Ï!íà²Ö\u0018T\u0086G\u0091";
                     int var5 = "9)Þå4Ï!íà²Ö\u0018T\u0086G\u0091".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     s = var6;
                     t = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "B¥ò\u00927ØÍ¡s\t\u0011\u0013mÔK@\u0010¾\t\u001cÑºMùj\"\u008b\u0081í\n\u001e\u0097D";
                  var19 = "B¥ò\u00927ØÍ¡s\t\u0011\u0013mÔK@\u0010¾\t\u001cÑºMùj\"\u008b\u0081í\n\u001e\u0097D".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 207;
      if (q[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])r.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_49536B", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = p[var5].getBytes("ISO-8859-1");
         q[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return q[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_49536B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1952;
      if (t[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = s[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])u.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               u.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_49536B", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         t[var3] = var15;
      }

      return t[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_49536B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (E[var4] != null) {
         return var4;
      } else {
         Object var5 = D[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 63;
               case 1 -> 11;
               case 2 -> 24;
               case 3 -> 39;
               case 4 -> 54;
               case 5 -> 31;
               case 6 -> 53;
               case 7 -> 12;
               case 8 -> 38;
               case 9 -> 1;
               case 10 -> 56;
               case 11 -> 41;
               case 12 -> 37;
               case 13 -> 10;
               case 14 -> 43;
               case 15 -> 40;
               case 16 -> 22;
               case 17 -> 52;
               case 18 -> 26;
               case 19 -> 49;
               case 20 -> 4;
               case 21 -> 15;
               case 22 -> 47;
               case 23 -> 57;
               case 24 -> 36;
               case 25 -> 42;
               case 26 -> 44;
               case 27 -> 14;
               case 28 -> 7;
               case 29 -> 6;
               case 30 -> 35;
               case 31 -> 28;
               case 32 -> 34;
               case 33 -> 17;
               case 34 -> 27;
               case 35 -> 48;
               case 36 -> 29;
               case 37 -> 51;
               case 38 -> 19;
               case 39 -> 2;
               case 40 -> 25;
               case 41 -> 61;
               case 42 -> 21;
               case 43 -> 18;
               case 44 -> 58;
               case 45 -> 8;
               case 46 -> 46;
               case 47 -> 23;
               case 48 -> 13;
               case 49 -> 55;
               case 50 -> 50;
               case 51 -> 62;
               case 52 -> 5;
               case 53 -> 45;
               case 54 -> 30;
               case 55 -> 59;
               case 56 -> 60;
               case 57 -> 32;
               case 58 -> 33;
               case 59 -> 16;
               case 60 -> 3;
               case 61 -> 9;
               case 62 -> 0;
               default -> 20;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            E[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      D[0] = "\u00011\u0012\u0015(#\u001d+\u0010I27\r([X6?\u000b-\u0001\u0015;&\u0007m\u0000Rt!\u0007-\u0011T-x\u0018*\u0010Lt\u001a\u00070\u0001m33\u0019";
      D[1] = void.class;
      E[1] = "java/lang/Void";
      D[2] = "Y*rU%RG\"h\u001aJUA*}xbTG";
      D[3] = "\u0003'\u0005$@G\b(\u0014k!I\u0003#\u00101";
      D[4] = boolean.class;
      E[4] = "java/lang/Boolean";
      D[5] = "\"&pO\u0002J><r\u0013\u0018^.?9\u0002\u001cV(:cO\u0019R=89ղ";
      D[6] = ">\u001a?I,a \u0012%\u0006K`1\t(\\mf";
      D[7] = "\u0013S\u0016F\u0004%\r[\f\tf9\nF";
      D[8] = "eVT{\u001d\u0004yLV'\u0007\u0010iO\u001d6\u0003\u0018oJG{\u0006\u001czH\u001dբ";
      D[9] = "k\u001e2NTxw\u00040\u0012Nlg\u0007{\u0003Jda\u0002!Nѹ";
      D[10] = "\u00026H\u00017P\u001e,J]-D\u000e/\u0001L)L\b*[\u0001,H\u001d(\u0001ϼ";
      D[11] = "\u0013>\b1O@\u0013>\u001fmCO\tu\u001fsCZ\u000e\u0004M*\u0013";
      D[12] = "ub\\oQWix^3KCy{\u0015\"OK\u007f~OoBRs>H8PV\u007f}\u0015\btKttT6nCtq\\$Q";
      D[13] = "s!d{' o;f'=4\u007f8-69<y=w{4%u}e04!i!f{\"<r7l\"{\u0002u=g:\"";
      D[14] = "\u000bA\u0010`|[\u0017[\u0012<fO\u0007XY-bG\u0001]\u0003`o^\r\u001d%;}F\u0001A?/mE%c>";
      D[15] = "O\u0015\n\u0002jmS\u000f\b^pyC\fCOwjEI\u0001C\u007f\u007fI\t\n\u0002QTO\u0000";
      D[16] = "\b<s\u0013\u0012t\u00033b\\ol\u00104k\u0015";
      D[17] = "\fi[\u0017IYyIP\u0018X\u0016\u0018G[\u0013\\Ll";
      D[18] = "JlhUZ\u0012Vvj\t@\u0006Fu!\u0018D\u000e@p{UI\u0017L0z\u0012\u0006\u0010Lpk\u0014_IFqa\u000fM\tQ0L\u0014E\u0005J]`\u0015\\\u0002Kj";
      D[19] = "#iIkmJ?sK7w^/p\u0000&sV)uZk~O%5[,1H%uJ*h\u0011/t@1zQ85y,q[#lm*qK)uZ";
      D[20] = "4\u0010V-AK(\nTq[_8\t\u001f`_W>\fE-RN2LDj\u001dI2\fUlD\u00108\r_wVP/Lrl^\\4!^mG[5\u0016\u0015B]]3\rCPZZ>";
      D[21] = "*\u0011\u007f0F;6\u000b}l\\/&\b6}[< M}hQ 1M]hQ 1!mm";
      D[22] = double.class;
      E[22] = "java/lang/Double";
      D[23] = "W<X~A\\K&Z\"[H[%\u00113_@] K~RYQ`J9\u001d^Q [?D\u0007N'Z'\u001deQ=K\u0006ZLOj|?_\\U ";
      D[24] = "\u001b\u001f6W_%\u0007\u00054\u000bE1\u0017\u0006\u007f\u001aA9\u0011\u0003%WL \u001dC7\u001cL$\u0001\u001f4WZ9\u001a\t>\u000e\u0003\u0002\u0011\u001e8\u0003H1\u0016\u00014.D>\u0010\u0002&";
      D[25] = "j\u0007w=:qv\u001dua ef\u001e>p'v`[||/cl\u001bw=\u0004kb\u0012ua";
      D[26] = "\u0015\r\u0007g*%\t\u0017\u0005;01\u0019\u0014N*49\u001f\u0011\u0014g9 \u0013Q\u0012,64\u001f\rN.*1\n\u0017\t*v\u0019=\r\u0001909\u0019";
      D[27] = "l\f#y\"rp\u0016!%8f`\u0015j4?ufP'8=jb\u0010 y1ud\u000b)2>s--0%9id=%'$rq\u001b";
      D[28] = ")C\u0006\u007fN67K\u001c0\u00066-A\u0004w\u000f-ma\u001fp\u00136.G\u0002";
      D[29] = "\b\u00134f*7\u0014\t6:0#\u0004\n}+4+\u0002\u000f'f92\u000eO!-6&\u0002\u0013}\f*#\u0010,<,=";
      D[30] = " ush\u00169<oq4\f-,l:%\b%*i`h\u0005<&)g?\u00178*j:1\u00055?h}(\u0010b\u0018fm6\u000b%!s";
      D[31] = "mJ{&;0qPyz!$aS2k%,gVh& (rT2ҵ";
      D[32] = "H9}`F#T#\u007f<\\7D 4-X?B%n`U&Neo'\u001a!N%~!CxQ\"\u007f9\u001a\u0002F)x+P\u0000N.m";
      D[33] = "-\u0016t)~OsB7U4ZmN0)N\u000e+\u0015/3.\u0007tN8U";
      D[34] = "\u000f5P\"X\u001e\r,G<2\u0013Z'.f\r\b[!\u0013#YFNK\u0015g\b\nGz\u0015?]\u00116";
      D[35] = "\u0011[ !\u0005\u0007\u0013B7?o\bLH7%oZ\u0015\u0019;9\u000fSJB,_";
      D[36] = "+\u0007Hd\u001f\u0007tFNf.\u0003yz\u0015=\\\t}GPi\u0012\u001c\u0017@\u0010pC\u000e*\u0005D>Vd+\u0007Hd\u001f\u0007tFNf.";
      D[37] = "Vj\u001a88wQi[wEdV?*/#qW5\u001dH)j\u0005:\u0001q}h]=a$;3J4\b!'0BSXuyh\\3Q*\"\u007f:";
      D[38] = "\u0003\u0018Cff4\u0003\u000eY>\u0006&\u0013\nHn|<\u0004\r3?9/\u0003\n\u000ezma\u0016`\n8:8\b\u0000\u0003ga/n";
      D[39] = "@#ZbL\u000f\u001ew\u0019\u001e\u0015\u001b\u0017W\u0003z\u0001\u0012\u001d\u001c\u000ew\fO\u0018\"\u0016oA\u0005{r\b#\u0004\u0013\u0007}\u0014o\u0012w\u0014|Xo\u001d\n\u0016}\u0005\"|";
      D[40] = "le0\\\u000fb`t5^}\u007f<\u007f2\u001b\u0010Z8k-\u0002\u001cc-\u001a1]Ay5e>\u0004\u0011oQ#hY\u0018c1*7\u0002\u000f\u0005";
      D[41] = "QO4)\r\u001c\\Ml-|\u000b\u0000PySFR\u001fMon\u0003\u0006QX\u0005";
      D[42] = "VZ(3\u0017XP\n),uԊh[=8N]\tY\u007f*E";
      D[43] = "n07=~Vk,45\u0019eC\u0001I\u0011\u0019S|py*pV`sq";
      D[44] = "._Ar\u0014>~[U.xԛ\u0015\u001c_)E*mL[=\u0019";
      D[45] = "U\u0000\u000b\u000eg \u0005\u0004\u001fR\u000bΧn\u001d\u0015N:i\u001e\u0016\u001dVi";
      D[46] = "\u0003r<eX@\\3:giBCb!j\u0015DE\u000fglXYN~jn\u0000]?";
      D[47] = "|\u007f%\f\u0014Tme3TfN~y\u0006\u000e\u0000jri?\u000ff[\u007f8;\u000b\u001aTct-o_\b/`%\u000fVWtwC";
      D[48] = "\u0003[r#x%\u000fJw!\n-SXHs{:YEqfqB\u0002Yp|;!]\u0018v~\n";
      D[49] = "\u0004W \b,v\u001e\f7\u001dP?fW\"\u001fhpXO:R\"\u0013\fT;W3-\u0014Lv\u001dP";
      D[50] = "\u0019aa*ts\u0014c9.\u0005bLu\u0016=u~%5kjus\u001453?n\u0002";
      D[51] = "J\u001c\u001a\u0017WH\u0014HYk\u001c]\roI\u000f\nL\u001chM\u000f\u0003Z\u0018HGk\u0005V\u001cQYSV\u0001\u001cZ$RZ\f\u0014ED[\u0005W\u0003#";
      D[52] = "e_\u001avd2}_D}\u0005Ҁ\u0001YC.y'~V\u001a~o";
      D[53] = "x%\u001dV>\u001c~u\u001cI\\ԤF)\nV?\u0002/)\u001cLg";
      D[54] = "&\u001c\u0015o\u00121\u007f\u0004\u0001a(<5\u0017\u0002w(;&\u001d]n\u0016#>P\u0017\rCot\u0007\u001fdP3/\u0000e4\u0015m*\u000b\u0005=J6=m";
      D[55] = "ZwR~nE\nsF\"\u0002Ēa4\u000b}~\r\u0019j_>";
      D[56] = "T\u007f^\u0019\u000e<\u0004{JEbŕo>\u0005\u0018\u0007\"\u000f7ZC\u0010D";
      D[57] = "M[x'lr\u0013\u000f;[5f\u001a/!?!o\u0010d,2,2\u0015Z4*axv\u000b&g-k\u000b\t':`\n";
      D[58] = "\u0019d~L2ZF%xN\u0003PIu\u0019\u0010<KHs$Uh\u0005]\u0019\"\u00119IT(\"IlR%";
      D[59] = "\u0010VC36\u001a\u0001LUkD\u0000\u0012P`1\";\u0012MJ08{\u0011@\u0018( \u0007\u001e\\T>DBB\u0010@6$K\u001dKWP";
      D[60] = "rB\u0016\u001czUsP\u001b\u0011GC%Q\u0006\u0015\u0018Z$E\u001c\u0012G\n~\u0010\u000bQ)W!I\u0011m~\u0006~L\u001d\rwY%[{";
      D[61] = "iEg\u00100`9AsL\\ĮR\u0004\u007fS\"r6\u0006fD<";
      D[62] = "\u0005#K\u0001\u000f\u0002X|\u0012\u001b3\u0017Yc3\u001aT\n4~\u001eAU\u0005_sI\u000fOl\r\"N\u0014U\f\u0004}\u0015\u00033";
      D[63] = "\u0003\b\u0000\u00063uW\nX\u0001S#\u0002\u0013t\b50\u0002\u001fC*>*\u0012o\u0003\u00124*^\f\\S2(o";
      D[64] = "\u0005\u001a(x\u0002k\u0001A#k9d\u0001_\u001bu_g\u000b\\\u0001}_b\u0003N>\u0014\t`\u0001Ryz\br\f_D";
      D[65] = "vqQtRNp!Pk0ϸH._k@R6(\u000fj_";
      D[66] = "(-B\u0004=K.}C\u001b_ǃ\u0016qR\u0011fGq}C\u0014d5";
      D[67] = ")7\u0003\t!qp|CG\u001fŚ\u00167CCo:'7\u001b\u0016tK";
      D[68] = "4Ehs0A/\u0015}gR\\WDsgj\u0013i\\k* p=Gj/1N%_'eR";
      D[69] = "Z1wpW\u0002\n5c,;\u0017avt,UD\u0005)i!Zz^,p#\u0005\u001e\u00011},;";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = D[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(E[var4]);
            D[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field s(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field t(Class var0, String var1, Class var2) {
      Field var3 = s(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = t(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = E[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               D[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     D[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = L(225641578419817L, 0L);
            }
         }
      }
   }

   private static Method s(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method t(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = s(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = t(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = D[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = E[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = L(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = s(var23, var10, var15, var13, var14);
            if (var26 != null) {
               D[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(225641578419817L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = t(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     D[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(225641578419817L, 0L);
            }
         }
      }
   }

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 226 && var8 != 'X' && var8 != 'v') {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = j(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite o(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_49536B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
