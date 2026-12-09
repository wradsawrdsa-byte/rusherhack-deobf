package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public abstract class C_93551E extends class_437 implements Globals, INamed, IReferenceable {
   private class_437 Ȑ;
   private IGraphic ķ;
   private final String ē;
   private String ǎ;
   private static int ҙ;
   private static final long b = C_D10D50.a(438583497805910358L, 6537268866829234352L, MethodHandles.lookup().lookupClass()).a(94674147574387L);
   private static final String c;
   private static final Object[] j = new Object[80];
   private static final String[] k = new String[80];

   public void ȉ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 003: ldc2_w 57164354474571
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7469654301933458157
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 011: istore 3
      // 012: ldc2_w 7472042912834862217
      // 015: lload 1
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/impl/C_632E92.ӫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01b: ldc2_w 7471888878299426615
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 024: checkcast java/lang/Boolean
      // 027: ldc2_w 7473524175234801032
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 030: iload 3
      // 031: ifeq 075
      // 034: ifeq 128
      // 037: goto 047
      // 03a: ldc2_w 7470303709028892885
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: ldc2_w 7472510897554265803
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getstatic org/rusherhack/client/impl/C_632E92.ԡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 050: ldc2_w 7471888878299426615
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 059: checkcast java/lang/Boolean
      // 05c: ldc2_w 7473524175234801032
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 065: goto 075
      // 068: ldc2_w 7470303709028892885
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: ifeq 128
      // 078: ldc2_w 7472282756597503115
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 081: ldc2_w 7473481710765202980
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ӑ ()V
      // 08a: ldc2_w 7472282756597503115
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 093: fconst_0
      // 094: dup
      // 095: ldc2_w 7469390960635277397
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09e: ldc2_w 7469924428325027212
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0a7: ldc2_w 7471918928124830310
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 0b0: i2f
      // 0b1: ldc2_w 7469390960635277397
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ba: ldc2_w 7469924428325027212
      // 0bd: lload 1
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0c3: ldc2_w 7469854810040017702
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 0cc: i2f
      // 0cd: ldc2_w 7471572214276454248
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ʭ (FFFF)V
      // 0d6: ldc2_w 7472282756597503115
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 0df: ldc2_w 7472917761249998905
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ż ()V
      // 0e8: ldc2_w 7472282756597503115
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 0f1: ldc2_w 7470260264843742563
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getstatic org/rusherhack/client/impl/C_632E92.ћ Lorg/rusherhack/core/setting/NumberSetting;
      // 0fa: ldc2_w 7471888878299426615
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 103: checkcast java/lang/Integer
      // 106: ldc2_w 7471645271236159854
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual java/lang/Integer.intValue ()I
      // 10f: ldc2_w 7472020833238713784
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Դ (I)V
      // 118: goto 128
      // 11b: ldc2_w 7470303709028892885
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: return
   }

   public void method_25426() {
      long var1 = b ^ 4267211330724L;
      long var10000 = 2397991711071547951L;
      long var10001 = 2404209512353659382L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 2404262576499102901L;
      C_75C3F6 var4 = var3.b();
      int var6 = 3 >> 1;
      int var10003 = 3 >> 1;
      long var10002 = 2403535767265151606L;
      var4.ӣ((boolean)var6);
      super.method_25426();
   }

   @Override
   public String getName() {
      long var1 = b ^ 29990256781529L;
      long var10001 = -7124141584376605115L;
      return this.ē;
   }

   public void ȓ(class_332 var1, int var2, int var3, float var4) {
      long var5 = b ^ 86810970732452L;
      c<"å">(
         c<"å">(c<"å">(c<"è">(164150301460205871L, var5), 170356982819805942L, var5), 170544179044267957L, var5),
         new RenderContext(var1, var4),
         (double)var2,
         (double)var3,
         163621977049868081L,
         var5
      );
   }

   public void Ŝ(String var1) {
      long var2 = b ^ 6397262045110L;
      long var10002 = -6172810959895010931L;
      this.ǎ = var1;
   }

   public void R(IGraphic var1) {
      long var2 = b ^ 110286556477083L;
      long var10002 = 244865829459713745L;
      this.ķ = var1;
   }

   public C_93551E(String var1, IGraphic var2) {
      long var3 = b ^ 47342458585438L;
      super(class_2561.method_43470(var1));
      long var10009 = -818637079642707787L;
      String var10008 = "\u001c";
      long var10010 = -818505273039091890L;
      String var8 = PlayerInput.$("b");
      var10010 = -817995479920748309L;
      String var10007 = var1.replace(var10008, var8);
      long var7 = -819095068797625035L;
      this.ē = var10007.toLowerCase();
      long var10006 = -811232887319511195L;
      this.ǎ = var1;
      long var10004 = -819444659456890604L;
      this.ķ = var2;
      long var10002 = -819215038338627383L;
      this.Ȑ = null;
   }

   @Override
   public String getDisplayName() {
      long var1 = b ^ 114111685873305L;
      long var10001 = -325764152161619806L;
      return this.ǎ;
   }

   @Override
   public String getReferenceKey() {
      long var1 = b ^ 114946902538549L;
      long var10001 = -8302141356599897890L;
      String var10000 = Scrollbar.$(c);
      int var10003 = 5 >> 2;
      Object[] var3 = new Object[5 >> 2];
      int var4 = 1;
      var4 = 5 >> 3;
      boolean var10005 = true;
      long var6 = -8302385182443547314L;
      var3[var4] = this.getName();
      return c<"T">(var10000, var3, -8298011682983078568L, var1);
   }

   public float Ǩ() {
      return 1.0F;
   }

   public void method_25419() {
      long var1 = b ^ 10171837147987L;
      long var10000 = -2400301639599600168L;
      long var10001 = -2401969523133217279L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = -2401928561903637694L;
      C_75C3F6 var4 = var3.b();
      int var7 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = -2401516281650350719L;
      var4.ӣ((boolean)var7);
      var10000 = -2400241318617265843L;
      var10002 = -2401348729102982460L;
      var10002 = -2399627587538733796L;
      Globals.mc.method_1507(this.Ȑ);
      var10002 = -2401348729102982460L;
      this.Ȑ = null;
   }

   public boolean method_25402(class_11909 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 03: ldc2_w 51197566098262
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: astore 11
      // 0b: ldc2_w 3365964307911586839
      // 0e: lload 3
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w 3363394364736221472
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11909.comp_4798 ()D
      // 20: dstore 6
      // 22: ldc2_w 3362034019970970603
      // 25: lload 3
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11909.comp_4799 ()D
      // 2b: dstore 8
      // 2d: ldc2_w 3365663478000894633
      // 30: lload 3
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11909.method_74245 ()I
      // 36: istore 10
      // 38: istore 5
      // 3a: ldc2_w 3365681716011220445
      // 3d: lload 3
      // 3e: pop2
      // 3f: pop2
      // 40: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 43: ldc2_w 3364007098103133700
      // 46: lload 3
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4c: ldc2_w 3364054106512464711
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/client/impl/C_B4FC8B.b ()Lorg/rusherhack/client/impl/C_75C3F6;
      // 55: dup
      // 56: astore 0
      // 57: dload 6
      // 59: dload 8
      // 5b: ldc2_w 3363705770451843109
      // 5e: lload 3
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/client/impl/C_304BA0.isHovered (DD)Z
      // 64: iload 5
      // 66: ifne cf
      // 69: ifeq c8
      // 6c: goto 7c
      // 6f: ldc2_w 3366094139564493256
      // 72: lload 3
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: aload 0
      // 7d: dload 6
      // 7f: dload 8
      // 81: iload 10
      // 83: ldc2_w 3362689480480783460
      // 86: lload 3
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual org/rusherhack/client/impl/C_399573.mouseClicked (DDI)Z
      // 8c: iload 5
      // 8e: ifne cf
      // 91: goto a1
      // 94: ldc2_w 3366094139564493256
      // 97: lload 3
      // 98: pop2
      // 99: pop2
      // 9a: checkcast net/minecraft/class_151
      // 9d: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a0: athrow
      // a1: ifeq c8
      // a4: goto b4
      // a7: ldc2_w 3366094139564493256
      // aa: lload 3
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 4
      // b5: bipush 5
      // b6: ixor
      // b7: dup
      // b8: dup
      // b9: pop2
      // ba: ireturn
      // bb: ldc2_w 3366094139564493256
      // be: lload 3
      // bf: pop2
      // c0: pop2
      // c1: checkcast net/minecraft/class_151
      // c4: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c7: athrow
      // c8: aload 11
      // ca: aload 1
      // cb: iload 2
      // cc: invokespecial net/minecraft/class_437.method_25402 (Lnet/minecraft/class_11909;Z)Z
      // cf: ireturn
   }

   public boolean method_25421() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 03: ldc2_w 107174496219323
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 385903694409736186
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 379668185789561132
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 1c: iload 3
      // 1d: ifne 4d
      // 20: ifnull 57
      // 23: goto 33
      // 26: ldc2_w 386055165850886693
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 379668185789561132
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 3d: goto 4d
      // 40: ldc2_w 386055165850886693
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: ldc2_w 379882918297255028
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual net/minecraft/class_437.method_25421 ()Z
      // 56: ireturn
      // 57: bipush 0
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: ireturn
   }

   public void method_25410(int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 03: ldc2_w 91284790276236
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4220942529992564787
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: iload 2
      // 15: istore 0
      // 16: astore 2
      // 17: aload 2
      // 18: iload 5
      // 1a: ifne 5f
      // 1d: ldc2_w -4218773027997271781
      // 20: lload 3
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 26: ifnull 5e
      // 29: goto 39
      // 2c: ldc2_w -4220794943204564462
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 2
      // 3a: ldc2_w -4218773027997271781
      // 3d: lload 3
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 43: iload 1
      // 44: iload 0
      // 45: ldc2_w -4220373393673072833
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: invokevirtual net/minecraft/class_437.method_25410 (II)V
      // 4e: goto 5e
      // 51: ldc2_w -4220794943204564462
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: aload 2
      // 5f: iload 1
      // 60: iload 0
      // 61: invokespecial net/minecraft/class_437.method_25410 (II)V
      // 64: return
   }

   public void method_25394(class_332 param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 03: ldc2_w 35865812660114
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 6516876206568730420
      // 0c: lload 5
      // 0e: invokedynamic T (JJ)I bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 7
      // 15: aload 0
      // 16: fload 4
      // 18: fstore 0
      // 19: astore 4
      // 1b: aload 4
      // 1d: iload 7
      // 1f: ifeq 86
      // 22: ldc2_w 6516035567392892421
      // 25: lload 5
      // 27: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnull 84
      // 2f: goto 3d
      // 32: ldc2_w 6517494570714692876
      // 35: lload 5
      // 37: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 4
      // 3f: dup
      // 40: ldc2_w 6516035567392892421
      // 43: lload 5
      // 45: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 1
      // 4b: iload 2
      // 4c: iload 3
      // 4d: fload 0
      // 4e: ldc2_w 6516777205903711080
      // 51: lload 5
      // 53: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w 6516035567392892421
      // 5b: lload 5
      // 5d: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: aload 1
      // 63: bipush -1
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: bipush -1
      // 68: bipush 1
      // 69: dup
      // 6a: pop2
      // 6b: fload 0
      // 6c: ldc2_w 6517272386167388084
      // 6f: lload 5
      // 71: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 84
      // 79: ldc2_w 6517494570714692876
      // 7c: lload 5
      // 7e: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 4
      // 86: iload 2
      // 87: aload 4
      // 89: aload 1
      // 8a: dup_x2
      // 8b: iload 2
      // 8c: aload 4
      // 8e: ldc2_w 6515959143143913650
      // 91: lload 5
      // 93: invokedynamic å (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: iload 3
      // 99: fload 0
      // 9a: invokespecial net/minecraft/class_437.method_25394 (Lnet/minecraft/class_332;IIF)V
      // 9d: iload 3
      // 9e: fload 0
      // 9f: ldc2_w 6516687570492841355
      // a2: lload 5
      // a4: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_93551E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: return
   }

   public void ʰ(class_437 var1) {
      long var2 = b ^ 94190296752622L;
      long var10000 = 6056837434676006575L;
      int var4 = Ғ();
      class_437 var6 = var1;

      label20: {
         try {
            if (var4 != 0) {
               return;
            }

            if (!(var6 instanceof C_93551E)) {
               break label20;
            }
         } catch (class_151 var5) {
            long var10001 = 6056989599842202480L;
            throw b(var5);
         }

         C_93551E var9 = (C_93551E)var1;
         long var10 = 6057885653728471161L;
         var6 = var9.Ȑ;
      }

      long var10002 = 6057885653728471161L;
      this.Ȑ = var6;
   }

   public C_93551E(String var1) {
      this(var1, null);
   }

   public void method_25393() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_93551E.b J
      // 03: ldc2_w 95810080011156
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5077509361928270642
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 57
      // 17: ldc2_w 5074409362732005891
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 20: ifnull 56
      // 23: goto 33
      // 26: ldc2_w 5076891014928621834
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 5074409362732005891
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_93551E.Ȑ Lnet/minecraft/class_437;
      // 3d: ldc2_w 5073473626939977610
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual net/minecraft/class_437.method_25393 ()V
      // 46: goto 56
      // 49: ldc2_w 5076891014928621834
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/impl/C_93551E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: aload 0
      // 57: invokespecial net/minecraft/class_437.method_25393 ()V
      // 5a: return
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return super.method_25403(var1, var2, var4);
   }

   public IGraphic Ƚ() {
      long var1 = b ^ 5140465836102L;
      long var10001 = 6176846105023973388L;
      return this.ķ;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public boolean method_25406(class_11909 var1) {
      return super.method_25406(var1);
   }

   public static void Ψ(int var0) {
      ҙ = var0;
   }

   public static int Ғ() {
      return ҙ;
   }

   public static int ϵ() {
      int var0 = Ғ();

      try {
         return var0 == 0 ? 66 : 0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var3 = b ^ 121554294042551L;
      b();
      long var10000 = -2714027411275976943L;
      if (ϵ() == 0) {
         long var10001 = -2717281219155984532L;
         Ψ(59);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0090µ¤\u001c\u008d?è\u0089¬\u000b\u0011Uzp\u0005M".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var6 = -1;
      c = var7;
   }

   private static class_151 b(class_151 var0) {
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

   private static int e(long var0, long var2) {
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
               case 0 -> 30;
               case 1 -> 8;
               case 2 -> 10;
               case 3 -> 12;
               case 4 -> 16;
               case 5 -> 45;
               case 6 -> 29;
               case 7 -> 42;
               case 8 -> 33;
               case 9 -> 37;
               case 10 -> 60;
               case 11 -> 58;
               case 12 -> 4;
               case 13 -> 62;
               case 14 -> 24;
               case 15 -> 11;
               case 16 -> 50;
               case 17 -> 59;
               case 18 -> 36;
               case 19 -> 15;
               case 20 -> 52;
               case 21 -> 44;
               case 22 -> 9;
               case 23 -> 17;
               case 24 -> 19;
               case 25 -> 56;
               case 26 -> 25;
               case 27 -> 5;
               case 28 -> 3;
               case 29 -> 47;
               case 30 -> 40;
               case 31 -> 6;
               case 32 -> 14;
               case 33 -> 7;
               case 34 -> 38;
               case 35 -> 13;
               case 36 -> 35;
               case 37 -> 27;
               case 38 -> 61;
               case 39 -> 43;
               case 40 -> 23;
               case 41 -> 39;
               case 42 -> 49;
               case 43 -> 57;
               case 44 -> 54;
               case 45 -> 48;
               case 46 -> 22;
               case 47 -> 41;
               case 48 -> 26;
               case 49 -> 2;
               case 50 -> 53;
               case 51 -> 18;
               case 52 -> 34;
               case 53 -> 1;
               case 54 -> 0;
               case 55 -> 32;
               case 56 -> 21;
               case 57 -> 28;
               case 58 -> 51;
               case 59 -> 55;
               case 60 -> 31;
               case 61 -> 46;
               case 62 -> 63;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "\u0016Fd\u0018nn\n\\fDtz\u001a_-Upr\u001cZw\u0018uv\tX-ӄ";
      j[1] = double.class;
      k[1] = "java/lang/Double";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = "Ct5[\u0015\u001fCt\"\u0007\u0019\u0010Y?\"\u0019\u0019\u0005^NpDAF\u0014";
      j[4] = "\t, <\u0003d\u00156\"`\u0019p\u00055iq\u001dx\u000303<Ю";
      j[5] = "s9Tf{/o#V:a;\u007f \u001d+e3y%Gf`7l'\u001dӨ";
      j[6] = "_)po04C3r3* S09\".(U5co+,@79Щ";
      j[7] = "&d\u001bl\u0002\u0002:~\u00190\u0018\u0016*}R!\u001c\u001e,x\bl\u0019\u001a9zRő";
      j[8] = int.class;
      k[8] = "java/lang/Integer";
      j[9] = "\u0011PRD\rJ\u0011PE\u0018\u0001E\u000b\u001bE\u0006\u0001P\fj\u0017_Q";
      j[10] = "R\u0017l\u007fQ\u000eN\rn#K\u001a^\u000e%2O\u0012X\u000b\u007f\u007fJ\u0016M\t%Ӯ";
      j[11] = void.class;
      k[11] = "java/lang/Void";
      j[12] = "mLx\u0003\u000bUmLo_\u0007Zw\u0007oA\u0007Opv8\u001eQ";
      j[13] = "KPCGVnKPT\u001bZaQ\u001bT\u0005ZtVj\u0004X\u000b";
      j[14] = "c:l\f\u001cX\u007f nP\u0006Lo#%A\u0002Di&\u007f\f\u000f]efLN\u0001Om$x";
      j[15] = "vHDI\u007f%jRF\u0015e1zQ\r\u0004a9|TWIl p\u0014Q\u0002c4|H\r\u0000\u007f1iRJ\u0004#\u0019^HB\u0017e9z";
      j[16] = "k\u000fKzlIw\u0015I&v]g\u0016\u00027rUa\u0013Xz\u007fLmSY wPwSC6tYg\t_zNPe\u0004I&WRt\bX";
      j[17] = "?[\u0000\u0016'24T\u0011YZ*'S\u0018\u0010";
      j[18] = ",Qiq\u000eI'^x>cM'BLuQP#^|u";
      j[19] = "s\u0014A\tYqo\u000eCUCe\u007f\r\bDGmy\bR\tJtuHSSBhoHIEAa\u007f\u0012U\txgn\tJKIen";
      j[20] = "U87\u0001~$I\"5]d0Y!~L`8_$$\u0001e<J&~ի";
      j[21] = "\u0005l|'O\b\u0019v~{U\u001c\tu5jR\u000f\u000f0hlI\t\u0003p|'\u007f\u0012\u0005r~hS.\u000fjo`S\u001a";
      j[22] = "\u0002\u0007\u00035S<\u001e\u001d\u0001iI(\u000e\u001eJxM \b\u001b\u00105H$\u001d\u0019JiD'\t\u0010\u00165Ɍ";
      j[23] = "\u0004JzE)J\u0018Px\u00193^\bS3\b4M\u000e\u0016n\u000e/K\u0002VzE\bZ\u001fLt\u0005<";
      j[24] = "1xQUu\u0018:w@\u001a\u0014\u00161|D@";
      j[25] = "Y<ZK&XY<M\u0017*WCwM\t*BD\u0006\u001fU\u007f\u0000";
      j[26] = "tv\u0013-?2hl\u0011q%&xoZ`\"5~*\u0007f93rj\u0013-\u00032vf\u0011q\u001e\"op\u001dm*";
      j[27] = float.class;
      k[27] = "java/lang/Float";
      j[28] = "\t\u001e!<$-\u0002\u00110sC/\u0017\u001a08x";
      j[29] = "F\f4#\u0011eM\u0003%l}fC\u0001'#Q";
      j[30] = ")GV\u0011\u001aT)GAM\u0016[3\fAS\u0016N4}\u0011\fE";
      j[31] = "\u0010\u0003[\f)He#P\u00038\u0007\u0004-[\b<]p";
      j[32] = "U\u001a\u0018$k6I\u0000\u001axq\"Y\u0003Qiu*_\u0006\u000b$x3SF\row'_\u001aQX|-^\r\rIv-N\r\u0007~";
      j[33] = "\u0010^]K2e\u001f\u000fCvh$:RA\u001bs2\u00165\u0006Om#\u0019HO\tvez\f\u0006\u0012u<\u0007E@\t3_CVY\u0007x8\u0001S\u0007\r\t";
      j[34] = "(:z-[Q41p9$ԛE8c(CK'5z,A";
      j[35] = "}qH*G=!\u007f\u000f5~şAjNj\u0015'(gI+\f";
      j[36] = "\"\u001fP'YA>\u0014Z3&ӁO\u001dI\"A[-\u0010P&C";
      j[37] = ".&Q\u0012\u0003SzfG\u0017~Ր\u0015 C\u0005C\u0005u S^Co";
      j[38] = "P+8xLLP;cx&Fku85\u001b\u0012\u0011 !|I,";
      j[39] = "\u0018x`\u0012e}Is9\u0014Yфv}7\u0017`/\u0018,<Nf";
      j[40] = "\u0018uA00b\u0011kD|SprqEr8?\u001b|B3!\\\u0019&F&05\u0014!\u0007?S";
      j[41] = "E;6l\u001aU\u00125qia\u0003G-\u0014~\u0005\u0011GQ*/\u0004\u0011U*2~\u0004\u0010*";
      j[42] = "1RTz\u0005so\u0006Hfx/<JMp\u0014\u001dm\n\u001d)xw7]O/\u0013q4Q]\u0017";
      j[43] = "Mw\f3\u0011\u0002\u001c|U5-Ր#!VaOTH'Um]l\u001c{NvM\u000eM%[m-";
      j[44] = "\u0011\u00105^K2\u001b\u0015?\r3aL\u001577\u000f5\u001a@OY\nnW\u00132\u0010Lu\u0011p";
      j[45] = "$\u0004)\u0012,,u\u000fp\u0014\u0010˧J\r-T\u007f|.\u0001(VnB(WjD.&$RhU\u0010 r\u0010z\u0015t,w\u0012k+rz5\u0000+O~\u007f7\u0011\u0015\u0014w<6\u000fwE))-o";
      j[46] = "\u0007\u001a\u0013K\u0017\\T\\\u0007\u000bzC\u0003\u001f<\u001b\u001e_\bc_\u0014\u0011@]\bY\u0017\u001dRe";
      j[47] = "\u001e'\u0000\u0007/P\u0013 A\u001eLC\u0018c[\u0005'Tuw\u0005\u0014qRD&N\u0017q9\u0019!GQ'\bHjDQLRI$T\u000f%_NeMl";
      j[48] = "\u001aT\u0016Tz\u001cK_ORFҫt\u0000M\u0013:\u0012\u0016Q\u0013\u0006!r";
      j[49] = ":\u0011,\u0015>a\"S,\u0012Xm>F2\u00041a\u0007H2\u00145\u0007`B0\u0018)`\"Gn\u0012X";
      j[50] = "yd2kZ4\u007fi+mga!) <,`'?8<\u000b\u0004\u007fm?-\u0004y6+$kg=\u007f0'2\u001at9+aQZb-6c:\\a!$[h\u0004b7%<*\u0001<=T";
      j[51] = ":Pr!\n)s@b-77gLi![\u00050\r2w\fR5Ww:W0d\tb!7";
      j[52] = "z\u001b\u00024\u001c\u007f&\u0015E+%ΦFV^ G>-P],U\u0006y\fF7Ed(RS,%";
      j[53] = "eE\u007f%\u001bs9K8:\"e4I\u00033GgY^yeIi0S~$P\n";
      j[54] = "\u001fv\u00065PmO~\u001aj90s~\\6R\u007f\u001as[wK\u001c\u0018)_bZu\u0015.\u001e{9";
      j[55] = "wk.eJ$+eizsɆK\u007fz+\u000f;7|+dL]v}\u007fxK6p~sjs`-pv\"\u0018f.|d\u001a\u0011e4t*~\u001d`6e\u0014%\u0014#7{vtJ6,\u001b";
      j[56] = "GK&N*\u0007\u0016@\u007fH\u0016Ě)\u001f}\tj\tKN#\u001cqi";
      j[57] = "\u007fJ6\u001a\u000f\"uO<Iwq\"O4sK%t\u001bL\u001dN~9I1T\be\u007f*";
      j[58] = "\u001f/ZO%bC!\u001dP\u001cĤ#6\u0002\\%`M9\u000bN\"";
      j[59] = "\u0017QF\u0003U^^AV\u000fh@JM]\u0003\u0004r\u001d\f\u0001^Q%\u001eR[\u0015\u0019B\\W\u0005\u001fh";
      j[60] = "@6\"\u0006\u00063Og<;Ӗ\t\u0013>&JLnQ;x@=6M#<[_g\u00136';";
      j[61] = "x\u0017R\u001d;d$\u0019\u0015\u0002\u0002ȜDX\u000f\u001c~}&\tQ\te\u001d";
      j[62] = "%\u001e\u0001\u000ec0y\u0010F\u0011Zɑ\u0019^[\n=tb\u0017K\u001a1";
      j[63] = "\u001b\u001f;`\\\u001e\u0016\u0018zy?\u000b\u0017gctR\r;J\u007ff?\u001cL\u001cohV\u0011K]v\u000b";
      j[64] = "s\u000fG\u000e~5:\u001fW\u0002C+.\u0013\\\u000e/\u0019yR\u0007X\u007fN'\u0001\r\u0015%2$PBVCs%\u0004^Q(u&\bLi~((\r\u0004\u0002x+$\u001f<\u000b{1,QX\u0007~3=o\u0003\u000e=2#\rRP()C";
      j[65] = "\u0012\u00195\u00010\fN\u0017r\u001e\tӯ.Ti\u0015kMERj\u0019yu";
      j[66] = "J\u0006\\ahIV\rVu\u0017ѹ'\bX>eFE\u0014\byl";
      j[67] = "!9~\u0017\u007f\u001f}79\bF\f\u001dw<\u0010\u007f\u001e}%5R~f#1<Q>\u0006q8~PF";
      j[68] = "DMyquSK\u001cgL4\u0004HJv6N\fH\u0016&>!\u0016\u0012DyLwPJZx1>\u0016Q\u001c\u001buw\rREf<1\u0016\u0014&$+0\u0015NDuu%\u000e.";
      j[69] = "0$i\f\"Znpu\u0010_\u0006=<p\u000634l}([_^6+rY4X5'`a";
      j[70] = "\u0010MrdKNBAu4.DL\r{=Bv\u001bK%j\u0015!A\u0015b7S\u0018\u001fA~+.";
      j[71] = "TRM\rDv\u0006^J]!|\b\u0012DTMN\\S\u001c\f!)\u0005\u0015C\u000eZ`\u0015\u0005O3\u001e~\u001b\u0012DQO \u000e\t$";
      j[72] = "ug\f7}#<w\u001c;@=({\u00177,\u000f\u007f:KjxX!iF,&$\"8\to@e#l\u0015h+c `\u0007P}>.eO;{=\"ww2x'*9\u0013>}%;\u0007H7>$%e\u0019i+?E";
      j[73] = "%N@b>Il^Pn\u0003WxR[boe/\u0013\u0007<;2(HPg;Y.K\\u\u0003\u000fsEY=h\tpIK\u0005<UkR[gm\u000b~I;";
      j[74] = "/\u0005\u00129uAs\u000bU&Lυ\u0013HN-.\u0000xNM!<8";
      j[75] = "\u0000]rez\u001a\rZ3|\u0019\u001d\f\u001b(ges\u0000]rez\u001a\rZ3|\u0019\u0017\u0016\u001e,ud\u0013\u0019\\4\u000erOT\n.g\u007fH\u0015\u0013M";
      j[76] = "<E\bXG^6@\u0002\u000b?\u0003kY\u0012\u0001S19\u0019HZ\u0002f;C\u0019\u0004\u0007\r=@\u0015\u0016?";
      j[77] = "5\u0015-H\u0007saU;Mz·\u000e\u0013`D\u000622G R\u0003";
      j[78] = "-\u0012U?\u0015Fc\u0017Pmz\\wh\\i\u0013\u0007y\u0007\u000ee\u0014W";
      j[79] = "\u0015+h5I]I%/*pǢ)0nu\u001bG@=i4\u0002";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1728310561570325L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1728310561570325L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(1728310561570325L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'W' && var8 != 232 && var8 != 'R') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_93551E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
