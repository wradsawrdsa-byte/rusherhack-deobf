package org.rusherhack.client.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ResizeableHudElementImpl4 extends ResizeableHudElement {
   public static final File C_00AA = Path.toFile();
   public int ʑ;
   private TextureGraphic GlobalsImpl5;
   public static ResizeableHudElementImpl4 C_02B3;
   public int Rusherhack$81;
   private final EnumSetting<C_0234> Module_5F6448;
   private static final Map p = new HashMap(13);

   @Override
   public double getWidth() {
      return this.ʑ / 2.0F;
   }

   static {
      RusherHackAPI.getConfigPath();
      Path.resolve(SubscriberBase.$("/=#"));
      Path.resolve(Notification.$("4L?LvS6D"));
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      boolean var8 = ListHudElementImpl4.Module_46A647();
      ResizeableHudElementImpl4 var20 = this;
      if (var20.GlobalsImpl5 == null) {
         RusherHackAPI.getNotificationManager();
         INotificationManager.error("Unable to load logo. Please try typing " + org.rusherhack.client.RusherhackImpl49.ü().Rusherhack$144 + "background reload");
         HudElement.toggle();
      } else {
         IRenderable2D.getRenderer();
         double var10006 = getWidth();
         double var13 = getHeight();
         ResizeableHudElementImpl4 var15 = var20;
         double var17 = var10006;
         ResizeableHudElementImpl4 var19 = var20;
         IRenderer2D.drawGraphicRectangle((IGraphic)0.0, (double)var19, var17, (double)var15, var13);
      }
   }

   public ResizeableHudElementImpl4() {
      ResizeableHudElementImpl4 var4 = this;
      boolean var10000 = ListHudElementImpl4.AutoEat();
      this(Notification.$("\u0014L?L"));
      boolean var3 = var10000;
      (new EnumSetting<C_0234>(SubscriberBase.$("\u000e%&/\""), C_0234.LOGO)).Module_5F6448 = EnumSetting.onChange(var4::Rusherhack$14);
      C_02B3 = var4;
      if (!var3) {
         if (!File.exists()) {
            File.getParentFile();
            File.mkdirs();

            try {
               FileOutputStream var15 = new FileOutputStream(C_00AA);

               try {
                  Class<ResizeableHudElementImpl4> var10004 = ResizeableHudElementImpl4.class;
                  InputStream var5 = Class.getResourceAsStream(Notification.$("wQ-P0F*K9@3\f?Q9S0J;PwP;B*O=WvS6D"));
                  FileOutputStream.write(InputStream.readAllBytes());
               } catch (Throwable var13) {
                  try {
                     FileOutputStream.close();
                  } catch (Throwable var12) {
                     Throwable.addSuppressed(var12);
                     throw var13;
                  }

                  throw var13;
               }

               FileOutputStream.close();
            } catch (IOException var14) {
               HudElement.getLogger();
               String var10002 = SubscriberBase.$("\u000e&!+-#h3'g?5!3-g,\".&=+<g+2;3'*h+' 'g..$\"");
               int var10005 = 3 & 5;
               Object[] var10003 = new Object[3 & 5];
               int var17 = 1;
               var17 = 3 & 4;
               boolean var10007 = true;
               var10003[var17] = var14;
               Object[] var11 = var10003;
               ILog.warn(var10002, var11);
            }
         }

         int var19 = 4 ^ 5;
         Setting[] var16 = new Setting[4 ^ 5];
         int var20 = 1;
         var20 = 3 >> 2;
         boolean var22 = true;
         var16[var20] = var4.Module_5F6448;
         IFeatureConfigurable.registerSettings(var16);
         Rusherhack$14();
      }
   }

   @Override
   public double getHeight() {
      return this.Rusherhack$81 / 2.0F;
   }

   public TextureGraphic C_03B5() {
      boolean var3 = ListHudElementImpl4.Module_46A647();
      TextureGraphic var10000 = this.GlobalsImpl5;
      if (var3) {
         if (this.GlobalsImpl5 == null) {
            Rusherhack$14();
         }

         var10000 = this.GlobalsImpl5;
      }

      return var10000;
   }

   public void Rusherhack$14() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/ListHudElementImpl4.Module_46A647 ()Z
      // 003: istore 3
      // 004: aload 0
      // 005: astore 5
      // 007: aload 5
      // 009: dup
      // 00a: astore 4
      // 00c: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 00f: getfield org/rusherhack/client/impl/ResizeableHudElementImpl4.Module_5F6448 Lorg/rusherhack/core/setting/EnumSetting;
      // 012: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 015: checkcast org/rusherhack/client/impl/C_0234
      // 018: invokestatic org/rusherhack/client/impl/C_0234.ordinal ()I
      // 01b: tableswitch 25 0 2 42 77 112
      // 034: new java/lang/MatchException
      // 037: dup
      // 038: aconst_null
      // 039: dup
      // 03a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 03d: athrow
      // 03e: checkcast java/lang/Throwable
      // 041: invokestatic org/rusherhack/client/impl/ResizeableHudElementImpl4.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 044: athrow
      // 045: new org/rusherhack/client/api/render/graphic/TextureGraphic
      // 048: dup
      // 049: ldc_w "*V+K=Q0B;HwD*B(K1@+\f4L?LvS6D"
      // 04c: checkcast java/lang/String
      // 04f: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 052: sipush 381
      // 055: bipush 1
      // 056: dup
      // 057: pop2
      // 058: sipush 203
      // 05b: bipush 1
      // 05c: dup
      // 05d: pop2
      // 05e: invokespecial org/rusherhack/client/api/render/graphic/TextureGraphic.<init> (Ljava/lang/String;II)V
      // 061: astore 0
      // 062: aload 4
      // 064: aload 0
      // 065: goto 0e7
      // 068: new org/rusherhack/client/api/render/graphic/TextureGraphic
      // 06b: dup
      // 06c: ldc_w "5=4 \":/)$#h/5)7 .+4g+' 'j$(& f7& "
      // 06f: checkcast java/lang/String
      // 072: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 075: sipush 933
      // 078: bipush 1
      // 079: dup
      // 07a: pop2
      // 07b: sipush 135
      // 07e: bipush 1
      // 07f: dup
      // 080: pop2
      // 081: invokespecial org/rusherhack/client/api/render/graphic/TextureGraphic.<init> (Ljava/lang/String;II)V
      // 084: astore 0
      // 085: aload 4
      // 087: aload 0
      // 088: goto 0e7
      // 08b: getstatic org/rusherhack/client/impl/ResizeableHudElementImpl4.C_00AA Ljava/io/File;
      // 08e: bipush 0
      // 08f: ifne 08e
      // 092: checkcast java/io/File
      // 095: invokestatic javax/imageio/ImageIO.read (Ljava/io/File;)Ljava/awt/image/BufferedImage;
      // 098: astore 6
      // 09a: new java/io/FileInputStream
      // 09d: dup
      // 09e: getstatic org/rusherhack/client/impl/ResizeableHudElementImpl4.C_00AA Ljava/io/File;
      // 0a1: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 0a4: astore 7
      // 0a6: new org/rusherhack/client/api/render/graphic/TextureGraphic
      // 0a9: dup
      // 0aa: new java/io/ByteArrayInputStream
      // 0ad: dup
      // 0ae: aload 7
      // 0b0: invokestatic java/io/FileInputStream.readAllBytes ()[B
      // 0b3: invokespecial java/io/ByteArrayInputStream.<init> ([B)V
      // 0b6: aload 6
      // 0b8: invokestatic java/awt/image/BufferedImage.getWidth ()I
      // 0bb: aload 6
      // 0bd: invokestatic java/awt/image/BufferedImage.getHeight ()I
      // 0c0: invokespecial org/rusherhack/client/api/render/graphic/TextureGraphic.<init> (Ljava/io/InputStream;II)V
      // 0c3: astore 0
      // 0c4: aload 4
      // 0c6: aload 0
      // 0c7: aload 7
      // 0c9: invokestatic java/io/FileInputStream.close ()V
      // 0cc: goto 0e7
      // 0cf: astore 0
      // 0d0: aload 7
      // 0d2: invokestatic java/io/FileInputStream.close ()V
      // 0d5: aload 0
      // 0d6: iload 3
      // 0d7: ifne 0e6
      // 0da: astore 6
      // 0dc: aload 0
      // 0dd: dup
      // 0de: aload 6
      // 0e0: checkcast java/lang/Throwable
      // 0e3: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0e6: athrow
      // 0e7: astore 12
      // 0e9: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 0ec: aload 12
      // 0ee: putfield org/rusherhack/client/impl/ResizeableHudElementImpl4.GlobalsImpl5 Lorg/rusherhack/client/api/render/graphic/TextureGraphic;
      // 0f1: aload 5
      // 0f3: dup
      // 0f4: dup2
      // 0f5: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 0f8: getfield org/rusherhack/client/impl/ResizeableHudElementImpl4.GlobalsImpl5 Lorg/rusherhack/client/api/render/graphic/TextureGraphic;
      // 0fb: invokestatic org/rusherhack/client/api/render/graphic/AbstractGraphic.getWidth ()I
      // 0fe: istore 13
      // 100: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 103: iload 13
      // 105: putfield org/rusherhack/client/impl/ResizeableHudElementImpl4.ʑ I
      // 108: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 10b: getfield org/rusherhack/client/impl/ResizeableHudElementImpl4.GlobalsImpl5 Lorg/rusherhack/client/api/render/graphic/TextureGraphic;
      // 10e: invokestatic org/rusherhack/client/api/render/graphic/AbstractGraphic.getHeight ()I
      // 111: istore 14
      // 113: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 116: iload 14
      // 118: putfield org/rusherhack/client/impl/ResizeableHudElementImpl4.Rusherhack$81 I
      // 11b: return
      // 11c: astore 4
      // 11e: aload 5
      // 120: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 123: ldc_w "e9J4F<\u0003,LxO7B<\u00034L?LxD*B(K1@"
      // 126: checkcast java/lang/String
      // 129: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12c: bipush 3
      // 12d: bipush 5
      // 12e: iand
      // 12f: dup
      // 130: dup
      // 131: pop2
      // 132: anewarray 247
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: dup
      // 139: bipush 3
      // 13a: bipush 3
      // 13b: ixor
      // 13c: bipush 1
      // 13d: dup
      // 13e: pop2
      // 13f: aload 4
      // 141: aastore
      // 142: astore 15
      // 144: checkcast java/lang/String
      // 147: aload 15
      // 149: checkcast [Ljava/lang/Object;
      // 14c: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 14f: bipush 2
      // 150: bipush 5
      // 151: iand
      // 152: aload 5
      // 154: dup_x1
      // 155: aconst_null
      // 156: astore 16
      // 158: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl4
      // 15b: aload 16
      // 15d: putfield org/rusherhack/client/impl/ResizeableHudElementImpl4.GlobalsImpl5 Lorg/rusherhack/client/api/render/graphic/TextureGraphic;
      // 160: bipush 1
      // 161: dup
      // 162: pop2
      // 163: invokestatic org/rusherhack/client/api/feature/hud/HudElement.setToggled (Z)V
      // 166: return
      // try (69 -> 82): 87 java/lang/Throwable
      // try (88 -> 90): 93 java/lang/Throwable
      // try (4 -> 40): 122 java/lang/NullPointerException
      // try (40 -> 58): 122 java/lang/NullPointerException
      // try (58 -> 121): 122 java/lang/NullPointerException
      // try (4 -> 40): 122 java/io/IOException
      // try (40 -> 58): 122 java/io/IOException
      // try (58 -> 121): 122 java/io/IOException
   }

   private static Throwable b(Throwable var0) {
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
