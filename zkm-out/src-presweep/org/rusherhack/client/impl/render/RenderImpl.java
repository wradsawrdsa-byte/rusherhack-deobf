package org.rusherhack.client.impl.render;

import com.github.weisj.jsvg.rh.SVGDocument;
import com.github.weisj.jsvg.rh.parser.LoaderContext;
import com.github.weisj.jsvg.rh.parser.SVGLoader;
import com.github.weisj.jsvg.rh.view.FloatSize;
import com.github.weisj.jsvg.rh.view.ViewBox;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1011.class_1012;
import org.rusherhack.client.api.render.graphic.AbstractGraphic;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.command.CommandUtils;

public final class RenderImpl {
   private static final Map<IGraphic, Render> RenderImpl5 = Collections.synchronizedMap(new IdentityHashMap<>());

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1011 C_0550(VectorGraphic var0) {
      VectorGraphic var5 = var0;
      Render.Rusherhack$26();
      InputStream var33 = AbstractGraphic.openInputStream();
      VectorGraphic var3 = var5;

      String var7;
      try {
         String var10002 = new String();
         this(InputStream.readAllBytes(), StandardCharsets.UTF_8);
         var7 = var10002;
      } catch (Throwable var32) {
         Object var10000;
         label169: {
            var10000 = var33;
            if (var3 == null) {
               if (var33 == null) {
                  throw var32;
               }

               try {
                  var10000 = var33;
               } catch (Throwable var31) {
                  var10000 = var31;
                  break label169;
               }
            }

            try {
               InputStream.close();
            } catch (Throwable var30) {
               var10000 = var30;
               break label169;
            }

            if (var3 == null) {
               throw var32;
            }
         }

         Object var4 = var10000;
         Throwable.addSuppressed((Throwable)var4);
         throw var32;
      }

      if (var3 != null || var33 != null) {
         InputStream.close();
      }

      ByteArrayInputStream var10004 = new ByteArrayInputStream();
      this(String.getBytes(StandardCharsets.UTF_8));
      ByteArrayInputStream var6 = var10004;

      try {
         new SVGLoader();
         URI var10006 = URI.create(RusherhackImpl31.p("0?1\"'8*+!!xe%8#:*#!d1<%"));
         LoaderContext var15 = LoaderContext.createDefault();
         URI var16 = var10006;
         SVGDocument var34 = SVGLoader.load(var6, var16, var15);
      } catch (Throwable var29) {
         Object var44;
         label127: {
            try {
               var44 = var6;
               InputStream.close();
            } catch (Throwable var28) {
               var44 = var28;
               break label127;
            }

            if (var3 == null) {
               throw var29;
            }
         }

         Object var39 = var44;
         Throwable.addSuppressed((Throwable)var39);
         throw var29;
      }

      InputStream.close();
      if (var6 == null) {
         throw new IOException(CommandUtils.$("g,H!D)\u00019NmQ,S>Dmr\u001bfmF?@=I$B"));
      }

      FloatSize var38 = SVGDocument.size();
      int var10009 = 2 ^ 3;
      int var36 = Math.max(2 ^ 3, Math.round(var38.width));
      var10009 = 3 >> 1;
      int var40 = Math.max(3 >> 1, Math.round(var38.height));
      VectorGraphic.setSvgWidth(var36);
      VectorGraphic.setSvgHeight((int)var5);
      float var10010 = (float)AbstractGraphic.getWidth() / var36;
      float var8 = Math.max((float)var5, (float)AbstractGraphic.getHeight() / var40);
      int var10013 = 4 ^ 5;
      var36 = Math.max(4 ^ 5, Math.round(var36 * var8));
      var10013 = 3 & 5;
      int var41 = Math.max(3 & 5, Math.round(var40 * var8));
      boolean var10017 = true;
      BufferedImage var42 = new BufferedImage(var36, var41, 2);
      Graphics2D var9 = BufferedImage.createGraphics();

      try {
         Object var17 = RenderingHints.VALUE_ANTIALIAS_ON;
         Graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, var17);
         Object var18 = RenderingHints.VALUE_STROKE_PURE;
         Graphics2D.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, var18);
         ViewBox var19 = new ViewBox(0.0F, 0.0F, var36, var41);
         Graphics2D var20 = var9;
         SVGDocument.render((Component)null, var20, var19);
      } catch (Throwable var27) {
         Graphics2D.dispose();
         throw var9;
      }

      Graphics2D.dispose();
      int var10021 = 2 & 5;
      boolean var10023 = true;
      class_1011 var35 = new class_1011(class_1012.field_4997, var36, var41, (var10021 != 0));
      class_1011 var10016 = 3 >> 2;
      boolean var10018 = true;
      class_1011 var43 = var10016;

      label159:
      while (var10016 < var41) {
         var10016 = 3 ^ 3;
         var10018 = true;
         class_1011 var10 = var10016;

         while (var10016 < var36) {
            var10016 = var35;
            class_1011.method_61941((int)var43, (int)var42, BufferedImage.getRGB((int)(var10++), (int)var43));
            if (var3 != null) {
               continue label159;
            }
         }

         var10016 = ++var43;
      }

      return var35;
   }

   private RenderImpl() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static class_1011 EventCancellableImpl14(IGraphic var0) {
      int[] var3 = Render.Rusherhack$26();
      IGraphic var4 = var0;
      if (var3 == null && var4 instanceof VectorGraphic) {
         return C_0550(var0 = (VectorGraphic)var4);
      }

      InputStream var9 = IGraphic.openInputStream();

      class_1011 var5;
      try {
         var5 = class_1011.method_4309(var9);
      } catch (Throwable var8) {
         Object var10000;
         label62: {
            var10000 = var9;
            if (var3 == null) {
               if (var9 == null) {
                  throw var8;
               }

               try {
                  var10000 = var9;
               } catch (Throwable var7) {
                  var10000 = var7;
                  break label62;
               }
            }

            try {
               InputStream.close();
            } catch (Throwable var6) {
               var10000 = var6;
               break label62;
            }

            if (var3 == null) {
               throw var8;
            }
         }

         Object var10 = var10000;
         Throwable.addSuppressed((Throwable)var10);
         throw var8;
      }

      if (var3 != null || var9 != null) {
         InputStream.close();
      }

      return var5;
   }

   public static Render Module_BFD738(IGraphic param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/render/Render.Rusherhack$26 ()[I
      // 003: astore 3
      // 004: aload 0
      // 005: astore 4
      // 007: aload 4
      // 009: aload 3
      // 00a: ifnonnull 02b
      // 00d: ifnonnull 023
      // 010: goto 01a
      // 013: checkcast java/lang/Throwable
      // 016: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 019: athrow
      // 01a: aconst_null
      // 01b: areturn
      // 01c: checkcast java/lang/Throwable
      // 01f: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 022: athrow
      // 023: getstatic org/rusherhack/client/impl/render/RenderImpl.RenderImpl5 Ljava/util/Map;
      // 026: aload 4
      // 028: invokestatic java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 02b: checkcast org/rusherhack/client/impl/render/Render
      // 02e: dup
      // 02f: astore 0
      // 030: aload 3
      // 031: ifnonnull 042
      // 034: ifnull 043
      // 037: goto 041
      // 03a: checkcast java/lang/Throwable
      // 03d: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 040: athrow
      // 041: aload 0
      // 042: areturn
      // 043: aload 4
      // 045: checkcast org/rusherhack/client/api/render/graphic/IGraphic
      // 048: invokestatic org/rusherhack/client/impl/render/RenderImpl.EventCancellableImpl14 (Lorg/rusherhack/client/api/render/graphic/IGraphic;)Lnet/minecraft/class_1011;
      // 04b: astore 0
      // 04c: aload 0
      // 04d: ifnonnull 06c
      // 050: aconst_null
      // 051: astore 5
      // 053: aload 0
      // 054: aload 3
      // 055: ifnonnull 066
      // 058: ifnull 069
      // 05b: goto 065
      // 05e: checkcast java/lang/Throwable
      // 061: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 064: athrow
      // 065: aload 0
      // 066: invokestatic net/minecraft/class_1011.close ()V
      // 069: aload 5
      // 06b: areturn
      // 06c: new org/rusherhack/client/impl/render/Render
      // 06f: dup
      // 070: invokespecial org/rusherhack/client/impl/render/Render.<init> ()V
      // 073: dup
      // 074: astore 5
      // 076: aload 0
      // 077: checkcast net/minecraft/class_1011
      // 07a: invokestatic org/rusherhack/client/ț.ArgImpl7 (Lnet/minecraft/class_1011;)V
      // 07d: getstatic org/rusherhack/client/impl/render/RenderImpl.RenderImpl5 Ljava/util/Map;
      // 080: aload 4
      // 082: aload 5
      // 084: dup_x2
      // 085: invokestatic java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 088: pop
      // 089: astore 6
      // 08b: aload 0
      // 08c: aload 3
      // 08d: ifnonnull 09e
      // 090: ifnull 0a1
      // 093: goto 09d
      // 096: checkcast java/lang/Throwable
      // 099: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09c: athrow
      // 09d: aload 0
      // 09e: invokestatic net/minecraft/class_1011.close ()V
      // 0a1: aload 6
      // 0a3: areturn
      // 0a4: astore 5
      // 0a6: aload 0
      // 0a7: aload 3
      // 0a8: ifnonnull 0b9
      // 0ab: ifnull 0ce
      // 0ae: goto 0b8
      // 0b1: checkcast java/lang/Throwable
      // 0b4: invokestatic org/rusherhack/client/impl/render/RenderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: invokestatic net/minecraft/class_1011.close ()V
      // 0bc: aload 5
      // 0be: aload 3
      // 0bf: ifnull 0d0
      // 0c2: astore 6
      // 0c4: aload 5
      // 0c6: aload 6
      // 0c8: checkcast java/lang/Throwable
      // 0cb: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0ce: aload 5
      // 0d0: athrow
      // 0d1: astore 0
      // 0d2: getstatic org/rusherhack/client/џ.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 0d5: ldc_w "g,H!D)\u00019NmB,B%DmF?@=I$BmU(Y9T?D"
      // 0d8: checkcast java/lang/String
      // 0db: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0de: bipush 5
      // 0df: bipush 2
      // 0e0: ishr
      // 0e1: dup
      // 0e2: dup
      // 0e3: pop2
      // 0e4: anewarray 4
      // 0e7: bipush 1
      // 0e8: dup
      // 0e9: pop2
      // 0ea: dup
      // 0eb: bipush 3
      // 0ec: bipush 2
      // 0ed: ishr
      // 0ee: bipush 1
      // 0ef: dup
      // 0f0: pop2
      // 0f1: aload 0
      // 0f2: aastore
      // 0f3: astore 11
      // 0f5: checkcast java/lang/String
      // 0f8: aload 11
      // 0fa: checkcast [Ljava/lang/Object;
      // 0fd: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 100: aconst_null
      // 101: areturn
      // try (36 -> 40): 79 java/lang/Throwable
      // try (52 -> 67): 79 java/lang/Throwable
      // try (88 -> 90): 93 java/lang/Throwable
      // try (32 -> 50): 100 java/lang/Exception
      // try (52 -> 77): 100 java/lang/Exception
      // try (79 -> 100): 100 java/lang/Exception
   }

   private static Throwable a(Throwable var0) {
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
