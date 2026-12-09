package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10799;
import net.minecraft.class_1259;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_1259.class_1260;
import net.minecraft.class_1259.class_1261;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinBossHealthOverlay;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.render.C_C4FD03;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_C8F3C2 extends ToggleableModule {
   private final EnumSetting<Enum_7659CA> ċ;
   private static final long a = C_D10D50.a(3851231168070626458L, -1570883480254932655L, MethodHandles.lookup().lookupClass()).a(242287170814292L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[111];
   private static final String[] k = new String[111];

   @Override
   public String getMetadata() {
      long var1 = a ^ 66766882760307L;
      long var10001 = 2338121437681576012L;
      var10001 = 2341135017233655968L;
      return this.ċ.getDisplayValue();
   }

   private void б(class_332 var1, int var2, int var3, class_1259 var4, int var5, class_2960[] var6, class_2960[] var7) {
      long var8 = a ^ 129292958928285L;
      class_1259 var11 = var4;

      try {
         long var10002 = -3775089551648982360L;
         RenderPipeline var15 = class_10799.field_56883;
         long var10005 = -3776897523750858511L;
         class_1260 var10004 = var11.method_5420();
         var10005 = -3777574716457467387L;
         class_2960 var10003 = var6[var10004.ordinal()];
         int var20 = d<"q">(8866, 8966989586881974436L ^ var8);
         int var10006 = 1;
         int var10007 = 1;
         var10006 = 3 >> 2;
         boolean var10008 = true;
         var10007 = 3 & 4;
         boolean var10009 = true;
         boolean var10013 = true;
         long var10012 = -3778475597765354955L;
         var1.method_70846(var15, var10003, var20, 5, var10006, var10007, var2, var3, var5, (int)((RenderPipeline)((class_2960)5)));
         long var10001 = -3779684430863130849L;
         class_1261 var10000 = var11.method_5415();
         var10001 = -3780622887473149501L;
         if (var10000 != class_1261.field_5795) {
            var10001 = -3775089551648982360L;
            RenderPipeline var14 = class_10799.field_56883;
            long var21 = -3779684430863130849L;
            class_1261 var17 = var11.method_5415();
            long var22 = -3777771061285280075L;
            int var18 = var17.ordinal();
            var10006 = 3 & 5;
            class_2960 var16 = var7[var18 - (3 & 5)];
            int var19 = d<"q">(8866, 8966989586881974436L ^ var8);
            boolean var24 = true;
            int var28 = 1;
            int var25 = 3 & 4;
            boolean var31 = true;
            var28 = 3 >> 2;
            var10008 = true;
            boolean var33 = true;
            long var10011 = -3778475597765354955L;
            var1.method_70846(var14, var16, var19, 5, var25, var28, var2, var3, var5, (int)((RenderPipeline)((class_2960)5)));
         }
      } catch (class_151 var10) {
         throw e<"s">(var10, -3774790332443912119L, var8);
      }
   }

   @Subscribe
   private void Ə(C_C4FD03 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_C8F3C2.a J
      // 03: ldc2_w 114404215740819
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6948403957594116857
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 5a
      // 1d: ldc2_w -6951490627534016255
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/impl/events/game/render/C_C4FD03.Ӏ ()Lorg/rusherhack/client/impl/events/game/render/Enum_9629E1;
      // 26: ldc2_w -6946741566963694103
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: getstatic org/rusherhack/client/impl/events/game/render/Enum_9629E1.BOSS_HEALTH Lorg/rusherhack/client/impl/events/game/render/Enum_9629E1;
      // 2f: ldc2_w -6948555385728320318
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 38: ifne 59
      // 3b: goto 4b
      // 3e: ldc2_w -6948106812434789305
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_C8F3C2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: return
      // 4c: ldc2_w -6948106812434789305
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/Module_C8F3C2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: aload 0
      // 5a: bipush 3
      // 5b: bipush 5
      // 5c: iand
      // 5d: dup
      // 5e: dup
      // 5f: pop2
      // 60: ldc2_w -6946694847178346808
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 69: return
   }

   private void ҧ(class_332 var1, int var2, int var3, class_1259 var4) {
      long var5 = a ^ 58632594102429L;
      class_1259 var9 = var4;
      Module_C8F3C2 var10 = this;
      int var10006 = d<"q">(27124, 4802021259480026865L ^ var5);
      boolean var10008 = true;
      long var10007 = -2407314703427564952L;
      long var18 = -2409423788021176418L;
      e<"j">(this, var1, var2, var3, var4, var10006, class_337.field_45344, class_337.field_45346, -2407174281494176097L, var5);
      long var10001 = -2411206037031991631L;
      float var11 = var4.method_5412();
      int var13 = 3 & 4;
      boolean var10003 = true;
      int var10002 = d<"q">(8866, 8967059663130985892L ^ var5);
      boolean var10004 = true;
      long var15 = -2405320552932903929L;
      int var7;
      int var12 = var7 = class_3532.method_53063(var11, var13, var10002);

      try {
         if (var12 > 0) {
            long var16 = -2407320847681297362L;
            var10007 = -2408882823526150187L;
            e<"j">(var10, var1, var2, var3, var9, var7, class_337.field_45345, class_337.field_45347, -2407174281494176097L, var5);
         }
      } catch (class_151 var8) {
         var10001 = -2405765573292585655L;
         throw a(var8);
      }
   }

   @Subscribe
   private void ѱ(EventRender2D var1) {
      long var2 = a ^ 133259541873971L;
      long var10000 = 4842036264358441383L;
      String var4 = Ͱ.Շ();
      Module_C8F3C2 var5 = this;

      try {
         EnumSetting var27 = e<"Q">(var5, 4842188206252231436L, var2);
         long var10001 = 4838597633646647093L;
         Object var28 = var27.getValue();
         var10001 = 4843809744721956394L;
         if (var28 == ʉ.HIDE) {
            return;
         }
      } catch (class_151 var17) {
         throw e<"s">(var17, 4842298225145778407L, var2);
      }

      HashMap var18 = new HashMap();
      var10000 = 4842232175606399533L;
      long var51 = 4841660466336930353L;
      var51 = 4838988259137450367L;
      IMixinBossHealthOverlay var30 = (IMixinBossHealthOverlay)Globals.mc.field_1705.method_1740();
      var51 = 4842106497751631073L;
      Map var31 = var30.getEvents();
      var51 = 4838805586082155227L;
      Set var32 = var31.entrySet();
      var51 = 4841374449354321437L;
      Iterator var6;
      Iterator var33 = var6 = var32.iterator();

      while (true) {
         var51 = 4841453980860763894L;
         if (var33.hasNext()) {
            var51 = 4845172618468326172L;
            Entry var7;
            Entry var34 = var7 = (Entry)var6.next();
            var51 = 4844642781378299841L;
            class_345 var35 = (class_345)var34.getValue();
            var51 = 4844422891830745806L;
            class_2561 var36 = var35.method_5414();
            var51 = 4844329371671802472L;
            String var8 = var36.getString();

            try {
               BiFunction var10002 = (var1x, var2x) -> {
                  long var3 = a ^ 129474196532065L;
                  long var10000x = -5953667828317872139L;
                  String var5x = Module_1796C2.Շ();
                  ObjectIntPair var7x = var2x;
                  Entry var8x = var7;

                  int var13x;
                  label24: {
                     label23: {
                        label22: {
                           try {
                              long var11x = -5951036306268935789L;
                              var10x = (class_345)var8x.getValue();
                              var12x = var7x;
                              if (var5x == null) {
                                 break label23;
                              }

                              if (var7x == null) {
                                 break label22;
                              }
                           } catch (class_151 var6x) {
                              long var10001x = -5953406417279615307L;
                              throw a(var6x);
                           }

                           var12x = var2x;
                           break label23;
                        }

                        var13x = 1;
                        boolean var10003x = true;
                        break label24;
                     }

                     long var10002x = -5951174885608396302L;
                     var13x = var12x.secondInt();
                     int var10004x = 3 & 5;
                     var13x += 3 & 5;
                  }

                  long var15x = -5952759794930441174L;
                  return ObjectIntPair.of(var10x, var13x);
               };
               long var10003 = 4844986702870642238L;
               var18.compute(var8, var10002);
               if (var4 != null) {
                  var33 = var6;
                  continue;
               }
            } catch (class_151 var16) {
               throw e<"s">(var16, 4842298225145778407L, var2);
            }
         } else {
            try {
               var51 = 4844768096953595008L;
               var37 = var18.isEmpty();
               if (var4 == null) {
                  break;
               }

               if (var37 != 0) {
                  return;
               }
            } catch (class_151 var15) {
               throw e<"s">(var15, 4842298225145778407L, var2);
            }
         }

         var51 = 4842441019616438516L;
         class_332 var38 = var1.getGraphics();
         var51 = 4844603441712327666L;
         var37 = var38.method_51421();
         break;
      }

      int var21 = var37;
      int var39 = d<"q">(6823, 2583104697104310285L ^ var2);
      int var84 = 1;
      int var22 = var39;
      var51 = 4838805586082155227L;
      Set var40 = var18.entrySet();
      var51 = 4841374449354321437L;
      Iterator var23;
      Iterator var41 = var23 = var40.iterator();

      while (true) {
         var51 = 4841453980860763894L;
         if (!var41.hasNext()) {
            break;
         }

         var51 = 4845172618468326172L;
         Entry var19 = (Entry)var23.next();
         int var96 = 1;
         int var42 = var21 / 2;
         int var68 = d<"q">(1441, 1532395771473772301L ^ var2);
         var96 = (boolean)1;
         int var9 = var42 - var68;
         int var10 = var22;
         var51 = 4844642781378299841L;
         ObjectIntPair var43 = (ObjectIntPair)var19.getValue();
         var51 = 4845285883567064538L;
         class_345 var11 = (class_345)var43.first();
         var51 = 4844642781378299841L;
         ObjectIntPair var44 = (ObjectIntPair)var19.getValue();
         var51 = 4844502157640075168L;
         int var12 = var44.secondInt();

         label51: {
            try {
               long var98 = 4842441019616438516L;
               e<"j">(var5, var1.getGraphics(), var9, var10, var11, 4838897723667997351L, var2);
               var51 = 4845622114111016348L;
               var45 = (String)var19.getKey();
               var84 = 3 & 5;
               int var10004 = 3 & 5;
               if (var12 != var84) {
                  short var75 = 14114;
                  long var86 = 8306405363452973052L ^ var2;
                  long var87 = 4843859539680310840L;
                  String var76 = " (x%d)";
                  var10004 = 2 ^ 3;
                  Object[] var88 = new Object[2 ^ 3];
                  int var104 = 1;
                  var104 = 3 >> 2;
                  boolean var10006 = true;
                  long var111 = 4838656263141286516L;
                  var88[var104] = var12;
                  var74 = e<"s">(var76, var88, 4844292971158214185L, var2);
                  break label51;
               }
            } catch (class_151 var14) {
               throw e<"s">(var14, 4842298225145778407L, var2);
            }

            var74 = "";
         }

         String var46 = var45 + var74;
         var51 = 4845486199927542314L;
         class_5250 var20 = class_2561.method_43470(var46);
         var10000 = 4842232175606399533L;
         var51 = 4841522645014381147L;
         long var89 = 4844198181872914870L;
         var9 = Globals.mc.field_1772.method_27525((class_5348)var20);
         var96 = (boolean)1;
         int var48 = var21 / 2;
         boolean var106 = true;
         var9 = var48 - var9 / 2;
         int var79 = d<"q">(21077, 4465868631021283578L ^ var2);
         var96 = (boolean)1;
         var10 = var22 - var79;
         long var90 = 4842441019616438516L;
         class_332 var80 = var1.getGraphics();
         long var91 = 4842232175606399533L;
         long var101 = 4841522645014381147L;
         class_327 var92 = Globals.mc.field_1772;
         int var112 = d<"q">(5507, 2615601322407374638L ^ var2);
         long var10007 = 4845865459327782569L;
         var80.method_27535(var92, var20, var9, var10, (int)((class_327)((class_2561)var112)));
         int var81 = d<"q">(15792, 1812327532343330585L ^ var2);
         var96 = 3 & 5;
         long var107 = 4842232175606399533L;
         long var10005 = 4841522645014381147L;
         var10005 = 4844833563278380199L;
         Objects.requireNonNull(Globals.mc.field_1772);
         var84 = d<"q">(12704, 1858859224252975886L ^ var2);
         var106 = true;
         int var49 = var22 += var81 + var84;

         try {
            long var94 = 4842441019616438516L;
            class_332 var82 = var1.getGraphics();
            long var95 = 4844008129647584934L;
            int var83 = var82.method_51443();
            var106 = true;
            if (var49 >= var83 / 3) {
               break;
            }

            var41 = var23;
         } catch (class_151 var13) {
            throw e<"s">(var13, 4842298225145778407L, var2);
         }
      }
   }

   public Module_C8F3C2() {
      long var1 = a ^ 70348695971965L;
      int var10001 = 3 & 5;
      short var10004 = 16275;
      long var10005 = 3052180373319428610L ^ var1;
      String var6 = C_1F2043.ӭ("LZ}F]AoVe");
      short var7 = 31960;
      long var10006 = 2724127905534404938L ^ var1;
      var10006 = -1261228265869346658L;
      super(var6, "Modify the boss bars", ModuleCategory.RENDER);
      short var8 = 17614;
      var10006 = 7061960842657223005L ^ var1;
      var10006 = -1266654384930943534L;
      String var9 = C_1F2043.ӭ("<enc:1f879e78>");
      var10006 = -1265352804737990816L;
      this.ċ = new EnumSetting<>(var9, Enum_7659CA.STACK);
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      boolean var10 = true;
      var10005 = -1261942147890764222L;
      var3[var10003] = this.ċ;
      e<"j">(this, var3, -1265173776177894325L, var1);
   }

   static {
      b();
      long var11 = a ^ 124636067378903L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "v\u0017pH\b,\u0095\u009fS\u008f\u0088¯P©òÑË\u0085_Ö\f\u0088k\u0082\u0010aÛ\u009b¿ø\u0089q\u007f]\u0092\u0000&\u0002ó) ";
      int var19 = "v\u0017pH\b,\u0095\u009fS\u008f\u0088¯P©òÑË\u0085_Ö\f\u0088k\u0082\u0010aÛ\u009b¿ø\u0089q\u007f]\u0092\u0000&\u0002ó) ".length();
      char var16 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "T\u0002óK)\u0018Ö\u0001\u0018=4\u001aµ\u0085pçj\u008eÐ§\u0014X¯µ\u0096Á\u001a4oIvÃ \u0013ú\u0003-Òy,º\u0099\u0014?\u0018b\u0000J";
                     int var5 = "T\u0002óK)\u0018Ö\u0001\u0018=4\u001aµ\u0085pçj\u008eÐ§\u0014X¯µ\u0096Á\u001a4oIvÃ \u0013ú\u0003-Òy,º\u0099\u0014?\u0018b\u0000J"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¡\u0017\u00ad\t9¡Ä\u001dSÜa\u0085tÁ\u000fd";
                                 var5 = "¡\u0017\u00ad\t9¡Ä\u001dSÜa\u0085tÁ\u000fd".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u001a§¶¬\u0080éÚ\u0000Þ\u0090±¢`\u0085\u0081§(&×h{\u00adè\u008e¾åú\u0089\u0012æ¯Ú\"\u0084\u0086Ú²\u009bq\u00adºÌ\u009b%¹\u009fhPÁ\")\u008e0d\u009aÀ\u008f";
                  var19 = "\u001a§¶¬\u0080éÚ\u0000Þ\u0090±¢`\u0085\u0081§(&×h{\u00adè\u008e¾åú\u0089\u0012æ¯Ú\"\u0084\u0086Ú²\u009bq\u00adºÌ\u009b%¹\u009fhPÁ\")\u008e0d\u009aÀ\u008f"
                     .length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31735;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_C8F3C2", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_C8F3C2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31104;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_C8F3C2", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C8F3C2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 4;
               case 2 -> 0;
               case 3 -> 61;
               case 4 -> 12;
               case 5 -> 40;
               case 6 -> 37;
               case 7 -> 58;
               case 8 -> 48;
               case 9 -> 42;
               case 10 -> 41;
               case 11 -> 25;
               case 12 -> 22;
               case 13 -> 24;
               case 14 -> 5;
               case 15 -> 60;
               case 16 -> 36;
               case 17 -> 16;
               case 18 -> 45;
               case 19 -> 51;
               case 20 -> 26;
               case 21 -> 49;
               case 22 -> 7;
               case 23 -> 46;
               case 24 -> 52;
               case 25 -> 54;
               case 26 -> 19;
               case 27 -> 32;
               case 28 -> 56;
               case 29 -> 11;
               case 30 -> 63;
               case 31 -> 59;
               case 32 -> 9;
               case 33 -> 18;
               case 34 -> 35;
               case 35 -> 30;
               case 36 -> 31;
               case 37 -> 20;
               case 38 -> 47;
               case 39 -> 38;
               case 40 -> 28;
               case 41 -> 23;
               case 42 -> 62;
               case 43 -> 44;
               case 44 -> 17;
               case 45 -> 2;
               case 46 -> 34;
               case 47 -> 21;
               case 48 -> 39;
               case 49 -> 8;
               case 50 -> 27;
               case 51 -> 33;
               case 52 -> 3;
               case 53 -> 29;
               case 54 -> 6;
               case 55 -> 10;
               case 56 -> 14;
               case 57 -> 53;
               case 58 -> 43;
               case 59 -> 13;
               case 60 -> 1;
               case 61 -> 15;
               case 62 -> 50;
               default -> 55;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "\u0002''r:J\u0002'0.6E\u0018l006P\u001f\u001d`o`";
      j[1] = "\u001f*\u0006H\u000b*)\u000f\u0006H\u001cv%\u0000\u001c\u0003\u001ch%\u0015\u001brM=rVS";
      j[2] = "/+j\u001bI\\\u0019\u000ej\u001b^\u0000\u0015\u0001pP^\u001e\u0015\u0014w!\u000fKBW?";
      j[3] = "A7w\u0007wwA7`[{x[|`E{m\\\r2\u001b/'";
      j[4] = float.class;
      k[4] = "java/lang/Float";
      j[5] = "+F&D\u001c\u001c\u001dc&D\u000b@\u0011l<\u000f\u000b^\u0011y;~Z\u000bF:s";
      j[6] = " X\u001ap\u007f\u000e\u0016}\u001aphR\u001ar\u0000;hL\u001ag\u0007J9\u0019M$O";
      j[7] = "y\u0019f\u007fO.e\u0003d#U:u\u0000/2Q2s\u0005u\u007fT6f\u0007/ɛ";
      j[8] = "\u0016J)\u0002\u0012&\u0016J>^\u001e)\f\u0001>@\u001e<\u000bpn\u001fM";
      j[9] = int.class;
      k[9] = "java/lang/Integer";
      j[10] = "nUh*<NXph*+\u0012T\u007fra+\fTju\u0010zY\u0003)=";
      j[11] = "7\u000f\u0004Tl\u001c\u0001*\u0004T{@\r%\u001e\u001f{^\r0\u0019n*\u000bZsQ";
      j[12] = void.class;
      k[12] = "java/lang/Void";
      j[13] = "p?\u0010NFLp?\u0007\u0012JCjt\u0007\fJVm\u0005WU\u0018\u0017";
      j[14] = "\u0003%&\u001avZ\u0003%1FzU\u0019n1Xz@\u001e\u001fc\u0001*";
      j[15] = "\"wC9\u0002S>mAe\u0018G.n\nt\u001cO(kP9\u0019K=i\nr\u0006C#qW9\u0017G `\ne\u0015H)`V9Գ";
      j[16] = "\u000f(%\"\\x\u0004'4m=v\u000f,07";
      j[17] = boolean.class;
      k[17] = "java/lang/Boolean";
      j[18] = "\u001aS\u0007De[\u0006I\u0005\u0018\u007fO\u0016JN\t{G\u0010O\u0014D~C\u0005MN̚";
      j[19] = "E';]\t\u001aN(*\u0012t\u0002]/#[";
      j[20] = "\u001bbL\u001e*l\u0007xNB0x\u0017{\u0005S4p\u0011~_\u001e1t\u0004|\u0005U.|\u001adX\u001e?x\u0019u\u0005B=w\u0010uY\u001eі";
      j[21] = "v!1)}Zj;3ugNz8xd`]|}3qjAm}\"~\u007fJ7\u0016 ba[Z28djCu24kj";
      j[22] = ">46s&\u0017\".4/<\u00032-\u007f>8\u000b4(%s5\u00128h785\u0016$44s9\r53=8z/>\"$11!024:;\u0010(";
      j[23] = "!'\u0016\u00141>==\u0014H+*->_Y/\"+;\u0005\u0014*&>9_H&%*0\u0003\u0014Ś";
      j[24] = "'|'g?N;f%;%Z+en*\"I- 3,9O!`'g\bU=c\u0013,9O!`'";
      j[25] = "X*iGM\u001cD0k\u001bW\bT3 \nS\u0000R6zGV\u0004G4 ˠ";
      j[26] = "\u0005 @\u0015\u0013s\u0019:BI\tg\t9\tX\ro\u000f<S\u0015\u0000v\u0003|A^\u0000r\u001f B\u0015\fi\u000e'K^OK\u00056RW\u0004";
      j[27] = "\u0015'94Ux<\u001e%.W$&\n5-\u001c5!\u00193hA3:\u001f?(Ux\u001d\u000e\"2[8)P";
      j[28] = "\"C7X\u0012m<K-\u0017qy8\u0006\u0004WHj1";
      j[29] = "]\u001a\nH&)Y\u0007\nY;)\u001a\bEN<5@\u0007H\u0013'\"^\u000bGI;n{\fNX+4}\u0000Pm))F";
      j[30] = "\u0019,bo\u001b-\u0007$x z:\u0019(wzF";
      j[31] = "w^.o^N|Q? 9LiZ?k\u0002";
      j[32] = "\u001bW6ZZ?\u0005_,\u00159+\u0001";
      j[33] = "H\u0015YW~tV\u001dC\u00186tL\u0017[_?o\f6Fp%oA\u0000FY>";
      j[34] = "7$^\u001b\n'+>\\G\u00103;=\u0017V\u0017 =xJP\f&18^\u001b+7,\"P[\u001f";
      j[35] = "6\u000eD*\u0010A(\u0006^emQ(";
      j[36] = "i._u\rEw&E:jDf=H`LB";
      j[37] = "|J\u0017xr*|J\u0000$~%f\u0001\u0000:~0apQc)r";
      j[38] = "e\u001an;.Ve\u001ayg\"Y\u007fQyy\"Lx /'v\u000f";
      j[39] = "y|joL^y|}3@Qc7}-@DdF-s\u0018";
      j[40] = "(`5t&S(`\"(*\\2+\"6*I5Zrh|";
      j[41] = "]Wh\\\r+]W\u007f\u0000\u0001$G\u001c\u007f\u001e\u00011@m/CP";
      j[42] = "\u0018\u0019wX-\u0013\u0004\u0003u\u00047\u0007\u0014\u0000>\u00153\u000f\u0012\u0005dX>\u0016\u001eEv\u0013>\u0012\u0002\u0019uX<\t\u001a\u0006q\u0018;H\u0016\u0019wX\u001a\b\u0014\u0003q\u0018+4\u0012\ru\u0004:\b\u0014\u000e";
      j[43] = ")\u0015-K-85\u000f/\u00177,%\fd\u00063$#\t>K>=/I+\u0006<(5\u0014%\u0017,c!\u0012#K\u0016\u0000/\u001f#\u000b\u001d\"5\u0014\u0002\u0000>!2\u000f\u0005\u0013:?*\u00063";
      j[44] = ",n\u0000+\u001b2YN\u000b$\n}8@\u0000/\u000e'L";
      j[45] = "\u001da;*zq\u001da,vv~\u0007*,hvk\u0000[z7# ";
      j[46] = "qwYA\u0012_mm[\u001d\bK}n\u0010\f\fC{kJA\u0001Zw+y\u0003\u000fH\u007fiM";
      j[47] = "c\u001b\u0001\u0010N\u0018c\u001b\u0016LB\u0017yP\u0016RB\u0002~!F\n\u0016";
      j[48] = "X\u001e:&R\u0002D\u00048zH\u0016T\u0007skL\u001eR\u0002)&A\u0007^B8~E\u0019C\u001fszE\u0019S\t/&e\u0001R\u0002)ZE\u0019S\t/:d";
      j[49] = "C5\u0002e~!C5\u00159r.Y~\u0015'r;^\u000fGy&q\t3\u001a*`;raD}#";
      j[50] = "d\nZ-R{d\nMq^t~AMo^ay0\u001f1\n+.\fBbLaU^\u001c5\u000e";
      j[51] = "ew]H\u0017\u0003ewJ\u0014\u001b\f\u007f<J\n\u001b\u0019xM\u0018VMS2";
      j[52] = ":\u001f:5Ip3\u00119|\n}5\u0011-~\u0017{w\u0000>kAs0\u001e25vz7\u00142itv)\u0015;rJz";
      j[53] = "(Q\u000b&|:(Q\u001czp52\u001a\u001cdp 5kM1'c";
      j[54] = "%\u0015AmB%&OFb/zr\u0003B:CH\"C\u001b`/nn\u0018@a\u0011o{\u0003A]";
      j[55] = "\u0006\u0004\nY2_V\u0016\t[LӜi\b\u0004\u001d#I\u0007\u001e\u001d\u001f|9\u0005\u0006[O<W\u0013\u001fY\u0010L";
      j[56] = "K]w^_.WZmA5!G\u0001`Br1.[{\u0011\u0005#B\u0006bR\r_K]w^_.WZmA5";
      j[57] = "\"3eNuN{a<\u000f\f\u001e(vR\u001bh\f(\nf\u0013r\u0018>`}\f=@E";
      j[58] = "I\u001dFM;\u000bA\u001a\u001fN\u0002\u000fJ\fUNY\u000fPpHZy\u001cN\u0015\u0017Zs\u001b,";
      j[59] = "B:\u0017VC\u000eC/\fW\u007f^R&\u0014X(\r\fzM4\u000eAT)L\n\u000fTO(";
      j[60] = "\nP}\u001b#\u0015\u0017\nt\u0005LҰg\u0007h\\/\u0004\u0003\u0002n\u0011(x";
      j[61] = "\tK[s\u0010\u0018UHEe!Ӓ4\u001aC;@\u0011\rBPn\u0019}\nA\u0001:]\u0011WXB2!CR\u0019\u000fvM\u001eKZ\u0007\n\u001b\u0017W\u0017R0\u0018MP\u0018?:N\u0012\n\u001f\u000e:\\\u0002\u0005'";
      j[62] = "\u0018\u001fh\\{\u0017\u001bEoS\u0016HO\tk\u000bzz\u001fI2V\u0016\u0016\u0012H;Qo\u0010\u0019Epl";
      j[63] = ".\u0007:<#{2[?r_'9G8d3\u0015m\u0004d;_\u007fj@eln#0PX";
      j[64] = "l\u000eb\u000eI|f\u0011g\u001a2kl\tH\bT{l\u0011g\f^\u0010j\u001e{\u0005K}\u007f\u00173\\2 n\u001a=Y\u0003 |\n2a";
      j[65] = "]R\u001aHdQXTWO\u0018\u007fsw~|Xx}hyk\u0018\\J\u0013FW|YL^A";
      j[66] = "]y8\u0011d\u0018O15\u001b]_!%9A2\u0003O3 CmsM+f\u0013-\u001d[2dL]";
      j[67] = "L)\u0019'J\fG!\u0001qq)m\u001c%\u0017\u0011\u0010]`Sr\u001a\u0018E6";
      j[68] = "cb};\"8;q(bNd3b,=\"Vc'pfu\u0001`xrj2m=a1bN";
      j[69] = "a!cA<7={s|=g1{t+o;g#%|l~7or\u0017/>8!";
      j[70] = "V\\\u000e$\f\t\n\u0006\u001e\u0019\rY\u0006\u0006\u0019N_\u0005P^I\u0019\\@\u0000\u0012\u001fr\u001f\u0000\u000f\\";
      j[71] = "\u000fB\r\fZ\u0011SA\u0013\u001akэ2\u0013\u0015D\n\u0018\u000bK\u0006\u0011St\fHWE\u0017\u0018QQ\u0014MkJT\u0010Y\t\u0007\u0017MSQuQ\u001eQ\u001e\u0004ORDV\u0011iK\rJ\u0002R\u0005\u0016\u0014\t\n.V\r\u0000\u0004XE\u0015M\u000fJ2\u0011\u0011\u001e\u001b\u001eYRQ\u0011Ut\u0002A\u0006KSE\u0002S\u0016Dk";
      j[72] = "\u0015~kh^\u001b\u0003gi7.\u001b\u001ef3nRu\u0015~kh^\u001b\u0003gi7.\b\u0018 lwA\u000b\u001dxf\u0007B\u0017Ds&iT\u000eF,V";
      j[73] = "XR/ dxXP)/\u001afN\u0013rxvT\u0019P/%'\u0003]\u0012\u007foq|Q\u0011xy\u001a=EQ\"cv`\\\u0012*\u001f";
      j[74] = "j#D\u000b.#e8\u001d\u0000\u0016<x/\u0019\rz\u000e(o@V\u0016 )4\u0019Q*%rcBj";
      j[75] = "j\u0001\u001d@\u001e?oZJ\u001b%l~A!\\_buRzLG>|M\u0014Z^<#=";
      j[76] = "Qp\u007fpH\u0004\tc*)$X\u0001p.vHjQ5r+\u001d=Rjp!XQ\u000fs3)$";
      j[77] = "\u0016\u0011mo\u0018\f\u0013J6/q\u000b\u0018\u001bmw\u001d1\u0013\f\n/\u0017NE\ffr\u000e\rMp";
      j[78] = "\"'\u0001e\u001d\u000b!}\u0006jpTu1\u00022\u001cf%qXmp@t-^h\tPa.\u000fU";
      j[79] = "@nLR2\bD,\u001c\u000e\t\u0006Ol\u007f\u000bm\u0014O\u0010K\u0003w\u0000YzP\u001c8X\"";
      j[80] = "U3xP\u001d\u0002T9|P~\u0014\\$~M\u0004\u0003w:ej\u0003\nU]iM\u0000\u0007J7rRO_17bR\u0017\u0015[,}\u001dOn";
      j[81] = "\u000boP'U|\u0003h\t$lt\u0015O\\-\u0010dniR-\bl\u0003|[eQ\u0015";
      j[82] = "k\u0006\u0006IT`c\u0001_Jmbi\u000e\u0017F\u0011d\u000e\u0001\u000eE\u0004rd\u001a\u0011\n\\\th\u0005\u001eGSnr\u0012\u001f\u000bmco\u0015\u0006@\u0007xpZ^;";
      j[83] = "\u0001xZ^\u0007:\u0000mA_;c\ne\\ZR`p7[\u0002\u000bx\u001cjBA\u0003\u0004";
      j[84] = "Rl`\u001cH\u001cBycMu\u0002YlaF\u001c\u0001#>f\u001eE\u0019Oc\u007f]Me";
      j[85] = "\u0015\u00109O\u0019\u0013\u0015W:\u0019eC\u0018W\u0010\u001f\u001eT\u0011B- \fH\bF\\\u0012\u0007\u0011\u001a[2\u0004\u001e\u0013E+";
      j[86] = "\u0013((R\u000e \u0016ss\u0012g2\u001134Pg6\u00117&W\r-\u000ex~,";
      j[87] = "123\u0004VK(&2A3\u0011$(u}Y\u001671r\u0017B\txi\t";
      j[88] = "D\u0001\u0012?.V\u0018[\u0002\u0002/\u0006\u0014[\u0005U}ZB\u0003W\u0002~\u001f\u0012O\u0003i=_\u001d\u0001";
      j[89] = "'+&Q\u001b>\u007f8s\bwbw+wW\u001bP%o'\fI\u0007#o|\u000f\u000b|}2&\nN\u0007#n']\u000b{!2g\u0001\t\u0007$1)\u0000\u000bky(j\bw9|i'L\u001bde*/0Ia$gk\\\u0014xgo\u0017\u000e\u00119*+{S\bz\"W)VI7f;tO\n?\u001aiq\u000eG{v4hMO\u0007$1)\u0000\u000bky(j\bw9|i'L\u001bde*/0Ghui/\u0001Gzef\u0017";
      j[90] = "\u0006+!2\"\u0018\r#9d\u0019&:\u001b\u001bA\u0019\u001d\u001f#`9|\u0016\u0017;6";
      j[91] = "Ug^=)NP<\tf\u0012\u0017A'Y:~%\u0010`\u0005b*r@9\u00042b\u001cV \u0006m\u0012\u000bS2\u00064-\u0002S<I]";
      j[92] = "l6H\u001c\u0016\u0010i>\b]pS`5\u0012W\fDw\u0001\u001eP\fHk5\b,\u0011Us;\rS\u0010L<6s\u001c\u001fF3bB\u001c\rV<Z";
      j[93] = "w&>\u0019Q\u0010sdnEj\u001ex$\u0010D\u001bq\u007f9-@\u0011\u001bd&b\u0018j";
      j[94] = "9={/\u0011ja..v}6i=*)\u0011\u0004>~wu@S\u007f|wq\u0003(\u007f~q~}*8&*uA/cqqNC5:q6\"\u001e,yyJp\u001bm4=&-\u0002.<At(Ccx-)1\u0000k\u0004q%!Ck5q71LS";
      j[95] = "'\\\u001c^}r{\u0006\fc|\"w\u0006\u000b4.~!^Xc-;q\u0012\r\bn{~\\";
      j[96] = "bR\u0005j\u001f\u0001{F\u0004/z]sCy~\nA\u001aSTk\u001eDwF]#G=";
      j[97] = "\u0002\u000289Ll]\u00022>.h\u0019\n9.Rn\u001fg;-\u0014p\u0000[\"9\u00155e";
      j[98] = "8m\u0019K:\rol\u0005_H\u0001d}\u0000H$34:X\u0011sd21]\u001fu\u001d4:PTHZo?PS$\u0007v|X/v\u000271\u001cC+\u001bt9`\u0011.Z9}\fL7\u00191\u0001";
      j[99] = "Nko\b\u0016\u000bLy:Z}\u0000T{3\u000e*W\n)mb\u0006S\b))\u0019\u0006Q\u000e&";
      j[100] = "9\u001b\u0004\u001949i\u0005C\b\r\u0002\u001a<t5WX9\u001b\u0004\u001949i\u0005C\b";
      j[101] = "n\u000eD)q\u0014l\u001c\u0011{\u001a\u001ft\u001e\u0018/MH*KAC`MwL\u0000z|\u0011r\u0002";
      j[102] = "MD0zAUHB}}=\\]Gf}F1N[qpF[UD>(=ZOBk`POF\n2\u0019";
      j[103] = "\u00062_u<o\u0003i\u00045Ut\u000bSRj+z\u001e9Iud\"em^5eo\t0Gvm\u0013\u00062_u<o\u0003i\u00045U";
      j[104] = "\u0005XG\\\u000bp\t\r\u0004FhՍi\u000f\u001e\u0000\u0007r\u0007\u0019\u0007\u0002X\u0002";
      j[105] = "HA}@+R\nChHSA[JpK\u0004\u0012\u0004\u0017$\u001cS\u0016\u0002L+[(H_\u0016.\u001e";
      j[106] = "+:DzKkw9Zlzč\u00166\u001bfKr)6\\e\u001d";
      j[107] = "M\"U)lqNvKsUp]2gn8yL5*u8vBwC}?/AN";
      j[108] = " +97GK|('!vG\u001dv#*\u0011Er=b~L.,99)\u001dAgxmtv";
      j[109] = "Fd$7\u0002N]q}'\u007f\u0017R\u000fc%G\u0018Rja7\u0012J";
      j[110] = "\\%BH!hK\"E\u0005\u0011yA=i\u000fxnL M\u000e\u0011+PpG\u0019(sC%\u001eu";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(1170392271752637L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1170392271752637L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = D(1170392271752637L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'q' && var8 != 249 && var8 != 'p') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_C8F3C2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
