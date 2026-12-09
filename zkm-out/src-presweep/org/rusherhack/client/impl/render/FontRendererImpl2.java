package org.rusherhack.client.impl.render;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11642;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_377;
import net.minecraft.class_390;
import net.minecraft.class_4587;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_390.class_9241;
import net.minecraft.class_9243.class_9244;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.setting.Setting;

public final class FontRendererImpl2 implements IFontRenderer {
   private boolean ı;
   public static final String ʠ;
   public static final FontRendererImpl2 C_0478;
   private boolean Φ;
   private static final float C_0201 = 5.0F;
   private int Ź;
   private static int ResizeableWindowImpl4;
   private NamedImpl BlockListSetting$4;
   private class_377 Գ;
   private final class_327 Game$5;
   private class_327 ð;
   public static final FontRendererImpl2 ͱ;
   private class_390 ʴ;
   private class_332 Ԏ;
   private static final long b = 46718221575680L;
   private static final long f;

   @Override
   public boolean isBuilding() {
      return this.Φ;
   }

   @Override
   public void popScissorBox() {
   }

   @Override
   public void setDefaultShadowState(boolean var1) {
      boolean var9 = var1;
      FontRendererImpl2 var10 = this;
      boolean var8 = var9;
      var10.ı = var8;
   }

   public FontRendererImpl2(class_327 var1) {
      class_327 var15 = var1;
      FontRendererImpl2 var16 = this;
      int var10003 = (int)f;
      int var10013 = 2 ^ 3;
      int var10015 = 3 ^ 3;
      super();
      boolean var10017 = true;
      int var8 = var10015;
      var16.Φ = (var8 != 0);
      boolean var17 = true;
      int var9 = var10013;
      var16.ı = (var9 != 0);
      Object var10 = null;
      var16.ð = (class_327)var10;
      Object var11 = null;
      var16.BlockListSetting$4 = (NamedImpl)var11;
      Object var12 = null;
      var16.ʴ = (class_390)var12;
      Object var13 = null;
      var16.Գ = (class_377)var13;
      boolean var10005 = true;
      int var14 = var10003;
      var16.Ź = var14;
      var16.Game$5 = var15;
   }

   @Override
   public boolean getDefaultShadowState() {
      return this.ı;
   }

   @Override
   public void end() {
      String[] var3 = C_021A.Module_5F6448();
      if (var3 != null && !isBuilding()) {
         throw new IllegalStateException(ItemUtils.$("x\u001dBRT\u0007_\u001eR\u001bX\u0015"));
      }

      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      int var8 = var10003;
      this.Φ = (var8 != 0);
      Object var9 = null;
      this.Ԏ = (class_332)var9;
   }

   static {
      long var14 = b ^ 10918987376684L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4649733507568531085L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var17 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var17;
      ͱ = new FontRendererImpl2(Globals.mc.field_1772);
      C_0478 = new FontRendererImpl2(Globals.mc.field_1772);
      int var16 = 2 & 5;
      boolean var18 = true;
      ResizeableWindowImpl4 = var16;
   }

   public void RenderImpl(NamedImpl var1, int var2) {
      long var3;
      label42: {
         Object var25;
         var3 = b ^ 98225613036054L;
         String[] var5 = C_021A.Module_5F6448();
         this = (FontRendererImpl2)var2;
         var24 = this;
         var25 = var1;
         label39:
         if (var5 != null) {
            if (var1 != null) {
               var25 = var1;
               if (var5 == null) {
                  break label39;
               }

               if (NamedImpl.equals(var24.BlockListSetting$4) && this == var24.Ź) {
                  return;
               }
            }

            var25 = var24;
            if (var5 == null) {
               break label42;
            }

            EventCancellableImpl();
            FontRendererImpl2 var10 = var24;
            ((FontRendererImpl2)var1).BlockListSetting$4 = var10;
            FontRendererImpl2 var11 = var24;
            this.Ź = (int)var11;
         }

         if (var25 == null) {
            Object var12 = null;
            var24.ð = (class_327)var12;
            return;
         }
      }

      float var10002 = (float)this / 2.0F;
      float var13 = 5.0F;
      float var14 = var10002;
      class_390 var23 = ȫ(var1, var14, var13);
      int var10001 = 10282;
      long var26 = 4967842401623763205L ^ var3;
      Object var27 = ResizeableWindowImpl4;
      ResizeableWindowImpl4 += 5 >> 2;
      String var15 = "custom_font/" + var27;
      class_2960 var21 = class_2960.method_60655("rusherhack", var15);
      class_377 var28 = new class_377();
      this(class_310.method_1531(), var21);
      new class_11642((class_11642)var27);
      class_377 var22 = var28;
      List var10004 = List.of(new class_9241(var23, class_9244.field_49118));
      Set var16 = Set.of();
      class_377.method_2004(var10004, var16);
      class_390 var17 = var23;
      var24.ʴ = var17;
      class_377 var18 = var22;
      ((FontRendererImpl2)var22).Գ = var18;
      class_327 var19 = new class_327(new Render$26(var22));
      var24.ð = var19;
   }

   @Override
   public double getFontHeight() {
      String[] var3 = C_021A.Module_5F6448();
      return this.ð != null ? this.Ź / 2.0 : 9.0;
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
   }

   public class_327 Module_425F2B() {
      String[] var3 = C_021A.Module_5F6448();
      return this.ð == null ? this.Game$5 : this.ð;
   }

   @Override
   public double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8) {
      class_327 var20 = Module_425F2B();
      int var10004 = (int)var3;
      int var10005 = (int)var5;
      boolean var15 = var8;
      int var16 = var7;
      int var17 = var10005;
      int var18 = var10004;
      class_5481 var19 = var2;
      class_332.method_51430(var20, var19, var18, var17, var16, var15);
      return var20 + class_327.method_30880(var2);
   }

   @Override
   public double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8) {
      class_327 var20 = Module_425F2B();
      int var10004 = (int)var3;
      int var10005 = (int)var5;
      boolean var15 = var8;
      int var16 = var7;
      int var17 = var10005;
      int var18 = var10004;
      String var19 = var2;
      class_332.method_51433(var20, var19, var18, var17, var16, var15);
      return var20 + class_327.method_1727(var2);
   }

   @Override
   public double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      class_5348 var27 = var2;
      FontRendererImpl2 var30 = this;
      class_327 var29 = Module_425F2B();
      double var15 = 0.0;
      int var21 = (int)var9;
      class_327.method_1728(var27, var21);
      Iterator var28 = List.iterator();

      while (Iterator.hasNext()) {
         class_5481 var31 = (class_5481)Iterator.next();
         int var10010 = (int)var3;
         int var10011 = (int)(var5 + var15);
         boolean var22 = var8;
         int var23 = var7;
         int var24 = var10011;
         int var25 = var10010;
         class_5481 var26 = var31;
         class_332.method_51430(var29, var26, var25, var24, var23, var22);
         var15 = var30 + (getFontHeight() + var11);
      }

      return var15;
   }

   @Override
   public double getStringWidth(String var1) {
      String var2 = var1;
      Module_425F2B();
      return class_327.method_1727(var2);
   }

   private void EventCancellableImpl() {
      String[] var3 = C_021A.Module_5F6448();
      FontRendererImpl2 var10000 = this;
      if (var3 != null) {
         if (this.Գ != null) {
            class_377 var10002 = this.Գ;
            class_377.close();
            class_377 var8 = var10002;
            ((FontRendererImpl2)null).Գ = var8;
         }

         var10000 = this;
      }

      if (var3 != null) {
         if (var10000.ʴ != null) {
            class_390 var12 = this.ʴ;
            class_390.close();
            class_390 var9 = var12;
            ((FontRendererImpl2)null).ʴ = var9;
         }

         var10000 = this;
      }

      Object var10;
      Object var10001 = var10 = null;
      this.ð = (class_327)var10;
      Object var11 = var10001;
      var10000.BlockListSetting$4 = (NamedImpl)var11;
   }

   @Override
   public void begin(class_332 var1) {
      String[] var4 = C_021A.Module_5F6448();
      class_332 var12 = var1;
      FontRendererImpl2 var13 = this;
      if (var4 != null && isBuilding()) {
         throw new IllegalStateException(RenderImpl7.C_022D("Qsbzq{i?rjystv~x"));
      }

      int var10001 = 3 & 5;
      int var10003 = 3 & 5;
      class_332 var9 = var12;
      var13.Ԏ = var9;
      boolean var10005 = true;
      int var10 = var10003;
      var13.Φ = (var10 != 0);
      boolean var14 = true;
      int var11 = var10001;
      var13.ı = (var11 != 0);
      if (!Setting.ResizeableWindowImpl3()) {
         C_021A.EventCancellableImpl10(new String[5]);
      }
   }

   private class_390 ȫ(NamedImpl param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 10
      // 003: aconst_null
      // 004: astore 7
      // 006: invokestatic org/rusherhack/client/impl/render/C_021A.Module_5F6448 ()[Ljava/lang/String;
      // 009: aconst_null
      // 00a: astore 8
      // 00c: astore 6
      // 00e: aload 1
      // 00f: invokestatic org/rusherhack/client/impl/render/NamedImpl.ī ()Ljava/nio/file/Path;
      // 012: bipush 3
      // 013: bipush 2
      // 014: ishr
      // 015: bipush 1
      // 016: dup
      // 017: pop2
      // 018: anewarray 352
      // 01b: bipush 1
      // 01c: dup
      // 01d: pop2
      // 01e: astore 19
      // 020: checkcast java/nio/file/Path
      // 023: aload 19
      // 025: checkcast [Ljava/nio/file/OpenOption;
      // 028: invokestatic java/nio/file/Files.newInputStream (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;
      // 02b: astore 9
      // 02d: aload 9
      // 02f: checkcast java/io/InputStream
      // 032: invokestatic com/mojang/blaze3d/platform/TextureUtil.readResource (Ljava/io/InputStream;)Ljava/nio/ByteBuffer;
      // 035: astore 8
      // 037: aload 9
      // 039: aload 6
      // 03b: ifnull 08b
      // 03e: ifnull 085
      // 041: goto 04b
      // 044: checkcast java/lang/Throwable
      // 047: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04a: athrow
      // 04b: aload 9
      // 04d: invokestatic java/io/InputStream.close ()V
      // 050: goto 085
      // 053: checkcast java/lang/Throwable
      // 056: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 059: athrow
      // 05a: astore 0
      // 05b: aload 9
      // 05d: aload 6
      // 05f: ifnull 071
      // 062: ifnull 083
      // 065: goto 06f
      // 068: checkcast java/lang/Throwable
      // 06b: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06e: athrow
      // 06f: aload 9
      // 071: invokestatic java/io/InputStream.close ()V
      // 074: aload 0
      // 075: goto 084
      // 078: astore 11
      // 07a: aload 0
      // 07b: aload 11
      // 07d: checkcast java/lang/Throwable
      // 080: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 083: aload 0
      // 084: athrow
      // 085: getstatic net/minecraft/class_9111.field_51483 Ljava/lang/Object;
      // 088: dup
      // 089: astore 9
      // 08b: monitorenter
      // 08c: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 08f: astore 0
      // 090: aload 0
      // 091: bipush 3
      // 092: bipush 5
      // 093: iand
      // 094: dup
      // 095: dup
      // 096: pop2
      // 097: invokestatic org/lwjgl/system/MemoryStack.mallocPointer (I)Lorg/lwjgl/PointerBuffer;
      // 09a: astore 11
      // 09c: invokestatic net/minecraft/class_9111.method_56143 ()J
      // 09f: aload 8
      // 0a1: lconst_0
      // 0a2: aload 11
      // 0a4: astore 20
      // 0a6: lstore 21
      // 0a8: checkcast java/nio/ByteBuffer
      // 0ab: lload 21
      // 0ad: aload 20
      // 0af: checkcast org/lwjgl/PointerBuffer
      // 0b2: invokestatic org/lwjgl/util/freetype/FreeType.FT_New_Memory_Face (JLjava/nio/ByteBuffer;JLorg/lwjgl/PointerBuffer;)I
      // 0b5: ldc_w "Yqyky~|vjv~x0y\u007fqd?v~sz"
      // 0b8: checkcast java/lang/String
      // 0bb: invokestatic org/rusherhack/client/impl/render/RenderImpl7.C_022D (Ljava/lang/String;)Ljava/lang/String;
      // 0be: checkcast java/lang/String
      // 0c1: invokestatic net/minecraft/class_9111.method_59837 (ILjava/lang/String;)V
      // 0c4: aload 11
      // 0c6: invokestatic org/lwjgl/PointerBuffer.get ()J
      // 0c9: invokestatic org/lwjgl/util/freetype/FT_Face.create (J)Lorg/lwjgl/util/freetype/FT_Face;
      // 0cc: astore 7
      // 0ce: aload 0
      // 0cf: ifnull 111
      // 0d2: aload 7
      // 0d4: aload 0
      // 0d5: invokestatic org/lwjgl/system/MemoryStack.close ()V
      // 0d8: goto 113
      // 0db: checkcast java/lang/Throwable
      // 0de: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e1: athrow
      // 0e2: astore 11
      // 0e4: aload 0
      // 0e5: aload 6
      // 0e7: ifnull 0f8
      // 0ea: ifnull 10e
      // 0ed: goto 0f7
      // 0f0: checkcast java/lang/Throwable
      // 0f3: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: invokestatic org/lwjgl/system/MemoryStack.close ()V
      // 0fb: aload 11
      // 0fd: aload 6
      // 0ff: ifnonnull 110
      // 102: astore 12
      // 104: aload 11
      // 106: aload 12
      // 108: checkcast java/lang/Throwable
      // 10b: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 10e: aload 11
      // 110: athrow
      // 111: aload 7
      // 113: checkcast org/lwjgl/util/freetype/FT_Face
      // 116: invokestatic org/lwjgl/util/freetype/FreeType.FT_Get_Font_Format (Lorg/lwjgl/util/freetype/FT_Face;)Ljava/lang/String;
      // 119: astore 0
      // 11a: ldc_w "b\u0000C\u0017b\u000bF\u0017"
      // 11d: checkcast java/lang/String
      // 120: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 123: aload 0
      // 124: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 127: aload 6
      // 129: ifnull 161
      // 12c: ifne 152
      // 12f: goto 139
      // 132: checkcast java/lang/Throwable
      // 135: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 138: athrow
      // 139: new java/io/IOException
      // 13c: dup
      // 13d: aload 0
      // 13e: ldc_w "Font is not in TTF format, was "
      // 141: swap
      // 142: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 147: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 14a: athrow
      // 14b: checkcast java/lang/Throwable
      // 14e: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 151: athrow
      // 152: aload 7
      // 154: getstatic org/lwjgl/util/freetype/FreeType.FT_ENCODING_UNICODE I
      // 157: istore 23
      // 159: checkcast org/lwjgl/util/freetype/FT_Face
      // 15c: iload 23
      // 15e: invokestatic org/lwjgl/util/freetype/FreeType.FT_Select_Charmap (Lorg/lwjgl/util/freetype/FT_Face;I)I
      // 161: ldc_w "Vv~{0j~vsptz0|x~brqo"
      // 164: checkcast java/lang/String
      // 167: invokestatic org/rusherhack/client/impl/render/RenderImpl7.C_022D (Ljava/lang/String;)Ljava/lang/String;
      // 16a: checkcast java/lang/String
      // 16d: invokestatic net/minecraft/class_9111.method_59837 (ILjava/lang/String;)V
      // 170: new net/minecraft/class_395
      // 173: dup
      // 174: aload 8
      // 176: aload 7
      // 178: fload 2
      // 179: fload 3
      // 17a: fconst_0
      // 17b: dup
      // 17c: ldc_w ""
      // 17f: invokespecial net/minecraft/class_395.<init> (Ljava/nio/ByteBuffer;Lorg/lwjgl/util/freetype/FT_Face;FFFFLjava/lang/String;)V
      // 182: aload 9
      // 184: monitorexit
      // 185: areturn
      // 186: astore 13
      // 188: aload 9
      // 18a: monitorexit
      // 18b: aload 13
      // 18d: athrow
      // 18e: astore 9
      // 190: getstatic net/minecraft/class_9111.field_51483 Ljava/lang/Object;
      // 193: dup
      // 194: astore 0
      // 195: monitorenter
      // 196: aload 7
      // 198: aload 6
      // 19a: ifnull 1b4
      // 19d: ifnull 1b3
      // 1a0: aload 7
      // 1a2: checkcast org/lwjgl/util/freetype/FT_Face
      // 1a5: invokestatic org/lwjgl/util/freetype/FreeType.FT_Done_Face (Lorg/lwjgl/util/freetype/FT_Face;)I
      // 1a8: pop
      // 1a9: goto 1b3
      // 1ac: checkcast java/lang/Throwable
      // 1af: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b2: athrow
      // 1b3: aload 0
      // 1b4: monitorexit
      // 1b5: aload 8
      // 1b7: goto 1c1
      // 1ba: astore 14
      // 1bc: aload 0
      // 1bd: monitorexit
      // 1be: aload 14
      // 1c0: athrow
      // 1c1: checkcast java/nio/Buffer
      // 1c4: invokestatic org/lwjgl/system/MemoryUtil.memFree (Ljava/nio/Buffer;)V
      // 1c7: aload 9
      // 1c9: aload 6
      // 1cb: ifnull 1ea
      // 1ce: instanceof java/io/IOException
      // 1d1: ifeq 1f0
      // 1d4: goto 1de
      // 1d7: checkcast java/lang/Throwable
      // 1da: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1dd: athrow
      // 1de: aload 9
      // 1e0: goto 1ea
      // 1e3: checkcast java/lang/Throwable
      // 1e6: invokestatic org/rusherhack/client/impl/render/FontRendererImpl2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e9: athrow
      // 1ea: checkcast java/io/IOException
      // 1ed: dup
      // 1ee: astore 0
      // 1ef: athrow
      // 1f0: new java/io/IOException
      // 1f3: dup
      // 1f4: aload 1
      // 1f5: invokestatic org/rusherhack/client/impl/render/NamedImpl.getName ()Ljava/lang/String;
      // 1f8: ldc_w "Failed to load font: "
      // 1fb: swap
      // 1fc: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 201: aload 9
      // 203: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 206: athrow
      // try (26 -> 30): 44 java/lang/Throwable
      // try (53 -> 55): 57 java/lang/Throwable
      // try (70 -> 99): 108 java/lang/Throwable
      // try (117 -> 119): 122 java/lang/Throwable
      // try (68 -> 179): 180 null
      // try (180 -> 183): 180 null
      // try (8 -> 44): 185 java/lang/Exception
      // try (44 -> 57): 185 java/lang/Exception
      // try (57 -> 179): 185 java/lang/Exception
      // try (180 -> 185): 185 java/lang/Exception
      // try (190 -> 204): 206 null
      // try (206 -> 209): 206 null
   }

   @Override
   public double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      boolean var29 = var8;
      class_5250 var10002 = class_2561.method_43470(var2);
      double var19 = var11;
      double var21 = var9;
      boolean var22 = var29;
      int var23 = var7;
      double var25 = var5;
      double var27 = var3;
      class_5250 var28 = var10002;
      return drawWrappedText(var1, var28, var27, var25, var23, var22, var21, var19);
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
