package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class C_84F525 extends Command {
   private static final long b = C_D10D50.a(6595368370700321505L, -1912978912184120167L, MethodHandles.lookup().lookupClass()).a(22419160466643L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[50];
   private static final String[] i = new String[50];

   @CommandExecutor
   private String ԁ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_84F525.b J
      // 003: ldc2_w 13318126704893
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -7384815932102963731
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 014: ldc2_w -7381725309128645809
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 01d: ldc2_w -7381935472980124291
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 026: astore 4
      // 028: astore 3
      // 029: new java/util/StringJoiner
      // 02c: dup
      // 02d: sipush 8558
      // 030: ldc2_w 4787229177617952226
      // 033: lload 1
      // 034: lxor
      // 035: pop2
      // 036: pop
      // 037: ldc "kw"
      // 039: ldc2_w -7385251495614526243
      // 03c: lload 1
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast java/lang/String
      // 042: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 045: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 048: astore 7
      // 04a: bipush 3
      // 04b: bipush 2
      // 04c: ishr
      // 04d: bipush 1
      // 04e: dup
      // 04f: pop2
      // 050: istore 6
      // 052: aload 4
      // 054: ldc2_w -7382382011814870458
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/client/impl/C_C0940A.ҽ ()Ljava/util/List;
      // 05d: ldc2_w -7385142479837578396
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 068: dup
      // 069: astore 4
      // 06b: ldc2_w -7382156809206921158
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 076: ifeq 22c
      // 079: aload 4
      // 07b: ldc2_w -7385284616846597193
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 086: checkcast org/rusherhack/client/api/feature/module/IModule
      // 089: dup
      // 08a: astore 0
      // 08b: aload 3
      // 08c: ifnull 0c9
      // 08f: ldc2_w -7381461727023641466
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: invokeinterface org/rusherhack/client/api/feature/module/IModule.getCategory ()Lorg/rusherhack/client/api/feature/module/ModuleCategory; 1
      // 09a: ldc2_w -7382100224584646810
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0a3: if_acmpne 0c8
      // 0a6: goto 0b6
      // 0a9: ldc2_w -7382484322552269299
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: aload 4
      // 0b8: goto 06b
      // 0bb: ldc2_w -7382484322552269299
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: instanceof org/rusherhack/client/api/feature/module/ToggleableModule
      // 0cc: aload 3
      // 0cd: ifnull 12b
      // 0d0: ifeq 117
      // 0d3: goto 0e3
      // 0d6: ldc2_w -7382484322552269299
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: aload 0
      // 0e4: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 0e7: ldc2_w -7381600231228884001
      // 0ea: lload 1
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0f0: aload 3
      // 0f1: ifnull 12f
      // 0f4: goto 104
      // 0f7: ldc2_w -7382484322552269299
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: ifeq 12e
      // 107: goto 117
      // 10a: ldc2_w -7382484322552269299
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: bipush 1
      // 118: dup
      // 119: dup
      // 11a: pop2
      // 11b: goto 12b
      // 11e: ldc2_w -7382484322552269299
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: goto 132
      // 12e: bipush 0
      // 12f: bipush 1
      // 130: dup
      // 131: pop2
      // 132: istore 8
      // 134: aload 7
      // 136: ldc2_w -7381869508938718448
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: getstatic net/minecraft/class_124.field_1070 Lnet/minecraft/class_124;
      // 13f: ldc2_w -7384965293146695123
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 148: sipush 20447
      // 14b: ldc2_w 7794579689137521493
      // 14e: lload 1
      // 14f: lxor
      // 150: pop2
      // 151: pop
      // 152: ldc "%s%s"
      // 154: swap
      // 155: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 15a: bipush 2
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: anewarray 158
      // 161: bipush 1
      // 162: dup
      // 163: pop2
      // 164: dup
      // 165: bipush 3
      // 166: bipush 4
      // 167: iand
      // 168: bipush 1
      // 169: dup
      // 16a: pop2
      // 16b: iload 8
      // 16d: aload 3
      // 16e: ifnull 1d4
      // 171: ifeq 1c8
      // 174: goto 184
      // 177: ldc2_w -7382484322552269299
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: aload 0
      // 185: ldc2_w -7385092229413357364
      // 188: lload 1
      // 189: pop2
      // 18a: pop2
      // 18b: invokeinterface org/rusherhack/client/api/feature/module/IModule.isDrawn ()Z 1
      // 190: ifeq 1bc
      // 193: goto 1a3
      // 196: ldc2_w -7382484322552269299
      // 199: lload 1
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast net/minecraft/class_151
      // 19f: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a2: athrow
      // 1a3: ldc2_w -7381637791347304734
      // 1a6: lload 1
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: getstatic net/minecraft/class_124.field_1060 Lnet/minecraft/class_124;
      // 1ac: goto 1f9
      // 1af: ldc2_w -7382484322552269299
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: ldc2_w -7382208695184991055
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: getstatic net/minecraft/class_124.field_1077 Lnet/minecraft/class_124;
      // 1c5: goto 1f9
      // 1c8: aload 0
      // 1c9: ldc2_w -7385092229413357364
      // 1cc: lload 1
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokeinterface org/rusherhack/client/api/feature/module/IModule.isDrawn ()Z 1
      // 1d4: ifeq 1f0
      // 1d7: ldc2_w -7381992325650726220
      // 1da: lload 1
      // 1db: pop2
      // 1dc: pop2
      // 1dd: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 1e0: goto 1f9
      // 1e3: ldc2_w -7382484322552269299
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: checkcast net/minecraft/class_151
      // 1ec: invokestatic org/rusherhack/client/impl/C_84F525.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ef: athrow
      // 1f0: ldc2_w -7383237390869729310
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getstatic net/minecraft/class_124.field_1079 Lnet/minecraft/class_124;
      // 1f9: aastore
      // 1fa: dup
      // 1fb: bipush 5
      // 1fc: bipush 2
      // 1fd: ishr
      // 1fe: dup
      // 1ff: dup
      // 200: pop2
      // 201: aload 0
      // 202: ldc2_w -7382268067700873290
      // 205: lload 1
      // 206: pop2
      // 207: pop2
      // 208: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 20d: iinc 6 1
      // 210: aastore
      // 211: ldc2_w -7381809118449734029
      // 214: lload 1
      // 215: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_84F525.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w -7383345914924887443
      // 21d: lload 1
      // 21e: pop2
      // 21f: pop2
      // 220: checkcast java/lang/CharSequence
      // 223: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 226: pop
      // 227: aload 4
      // 229: goto 06b
      // 22c: sipush 6296
      // 22f: ldc2_w 6901149109710132246
      // 232: lload 1
      // 233: lxor
      // 234: pop2
      // 235: pop
      // 236: ldc "<enc:2f6a923d>"
      // 238: ldc2_w -7381529353859714034
      // 23b: lload 1
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast java/lang/String
      // 241: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 244: bipush 2
      // 245: bipush 1
      // 246: dup
      // 247: pop2
      // 248: anewarray 158
      // 24b: bipush 1
      // 24c: dup
      // 24d: pop2
      // 24e: dup
      // 24f: bipush 2
      // 250: bipush 5
      // 251: iand
      // 252: bipush 1
      // 253: dup
      // 254: pop2
      // 255: iload 6
      // 257: ldc2_w -7384891810713013453
      // 25a: lload 1
      // 25b: pop2
      // 25c: pop2
      // 25d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 260: aastore
      // 261: dup
      // 262: bipush 2
      // 263: bipush 3
      // 264: ixor
      // 265: dup
      // 266: dup
      // 267: pop2
      // 268: aload 7
      // 26a: aastore
      // 26b: ldc2_w -7381809118449734029
      // 26e: lload 1
      // 26f: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_84F525.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: areturn
   }

   public C_84F525() {
      long var1 = b ^ 64171836949635L;
      short var10003 = 24849;
      long var10004 = 6755697203342782948L ^ var1;
      String var3 = C_7B66BF.Ӿ(":(32;\"$");
      short var8 = 20764;
      long var10005 = 6624754661927551469L ^ var1;
      super(var3, C_78E698.ġ("Gets a list of modules"));
      int var4 = 1;
      String[] var10001 = new String[2];
      var4 = (boolean)1;
      var4 = 3 & 4;
      boolean var11 = true;
      short var9 = 25251;
      var10005 = 5337555782654571088L ^ var1;
      var10005 = 5043018542933643427L;
      var10001[var4] = C_7B66BF.Ӿ("*8#\"+2+>4#");
      var4 = 3 >> 1;
      int var14 = 3 >> 1;
      short var10 = 18697;
      var10005 = 8007845645395204606L ^ var1;
      var10005 = 5040016615311108208L;
      var10001[var4] = C_78E698.ġ("8h1r9b");
      b<"¤">(this, var10001, 5040176637740256374L, var1);
   }

   static {
      d();
      long var0 = b ^ 69451497052165L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "Ìà§Lÿ\u000f¯\u000fÊÅÖ¡ÿ\u008ePëñjµ9µ\u0089T\u0003)'öêc\u009cØYNÎßÉ\tþý.(=\u0081BJMZ\u008f_)-yR\u0004¦\u0094ö$ðPu\u0084\u0088å.\u0001\u0081Z\u0001ÛÍ\u0013Ú\u0000\n¬\u009dE#\u001bA Ær½\u001ewßý_\u000bÃ§Þöµ$ù\u001a\u0081\u001aRð\u000e-\u0019ä\u0005¦\u0080¨!\u0099e\u0010\u001fPì\u000bX\u0083X®¶àBÿbçdþ\u0010\u0097áõRiâ^¾ýA?\u0014bâ\u0003\u0096";
      int var8 = "Ìà§Lÿ\u000f¯\u000fÊÅÖ¡ÿ\u008ePëñjµ9µ\u0089T\u0003)'öêc\u009cØYNÎßÉ\tþý.(=\u0081BJMZ\u008f_)-yR\u0004¦\u0094ö$ðPu\u0084\u0088å.\u0001\u0081Z\u0001ÛÍ\u0013Ú\u0000\n¬\u009dE#\u001bA Ær½\u001ewßý_\u000bÃ§Þöµ$ù\u001a\u0081\u001aRð\u000e-\u0019ä\u0005¦\u0080¨!\u0099e\u0010\u001fPì\u000bX\u0083X®¶àBÿbçdþ\u0010\u0097áõRiâ^¾ýA?\u0014bâ\u0003\u0096"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[7];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0015PX\u009f'×\u0082A-¨Dm\u001d»\nq\u0010\u008cºµ\"ü\u000fr·wÀyY\u0010\u0010{Ê";
                  var8 = "\u0015PX\u009f'×\u0082A-¨Dm\u001d»\nq\u0010\u008cºµ\"ü\u000fr·wÀyY\u0010\u0010{Ê".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5386;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_84F525", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_84F525" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 24;
               case 2 -> 22;
               case 3 -> 57;
               case 4 -> 44;
               case 5 -> 17;
               case 6 -> 28;
               case 7 -> 43;
               case 8 -> 23;
               case 9 -> 41;
               case 10 -> 8;
               case 11 -> 26;
               case 12 -> 33;
               case 13 -> 15;
               case 14 -> 27;
               case 15 -> 61;
               case 16 -> 1;
               case 17 -> 49;
               case 18 -> 54;
               case 19 -> 9;
               case 20 -> 31;
               case 21 -> 40;
               case 22 -> 18;
               case 23 -> 20;
               case 24 -> 45;
               case 25 -> 37;
               case 26 -> 35;
               case 27 -> 36;
               case 28 -> 6;
               case 29 -> 25;
               case 30 -> 46;
               case 31 -> 47;
               case 32 -> 53;
               case 33 -> 62;
               case 34 -> 14;
               case 35 -> 2;
               case 36 -> 12;
               case 37 -> 60;
               case 38 -> 42;
               case 39 -> 50;
               case 40 -> 58;
               case 41 -> 48;
               case 42 -> 38;
               case 43 -> 55;
               case 44 -> 63;
               case 45 -> 7;
               case 46 -> 39;
               case 47 -> 16;
               case 48 -> 30;
               case 49 -> 5;
               case 50 -> 4;
               case 51 -> 32;
               case 52 -> 34;
               case 53 -> 52;
               case 54 -> 10;
               case 55 -> 21;
               case 56 -> 3;
               case 57 -> 29;
               case 58 -> 59;
               case 59 -> 13;
               case 60 -> 0;
               case 61 -> 11;
               case 62 -> 19;
               default -> 51;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "(;GU\r-4!E\t\u00179$\"\u000e\u0018\u0010*\"gC\u0014\u00125&'DU>:4=R\u001a\u001c,\u0004&M\u0016\u001e6#";
      h[1] = "eG\u0018\\($\u0010g\u0013S9km\u007f\u0000T0\"\u0005";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "\\\u0019r4\u0003T@\u0003ph\u0019@P\u0000;y\u001dHV\u0005a4\u0018LC\u0007;Û";
      h[4] = "dt0-gmo{!b\u001au||(+";
      h[5] = "w\u0013ahi\u000bk\tc4s\u001f{\n(%w\u0017}\u000frhr\u0013h\r(ĺ";
      h[6] = "=\u0006_@S`!\u001c]\u001cIt1\u001f\u0016\rM|7\u001aL@@e;Z^\u000b@a'\u0006]@Lz6\u0001T\u000b\u000fX=\u0010M\u0002DV3\u0000]\tNg+";
      h[7] = "\u000fAe?\u007f\\\u0004Ntp\u001eR\u000fEp*";
      h[8] = "_]IPVsTRX\u001f1qAYXT\n";
      h[9] = int.class;
      i[9] = "java/lang/Integer";
      h[10] = "f^}R\u000f\u0005f^j\u000e\u0003\n|\u0015j\u0010\u0003\u001f{d8NV";
      h[11] = "i^\u0006Fg\ruD\u0004\u001a}\u0019eGO\u000by\u0011cB\u0015F|\u0015v@OÒ";
      h[12] = "\u00039-?{\u001f\u001f#/ca\u000b\u000f dre\u0003\t%>?`\u0007\u001c'dѪ";
      h[13] = "XR=9\u000e=XR*e\u00022B\u0019*{\u0002'Ehx\"R";
      h[14] = "k\u001fi\u0018\u0011Kw\u0005kD\u000b_g\u0006 U\u000fWa\u0003z\u0018\nSt\u0001 ʷ";
      h[15] = "Nq\u0006h\t\u0015Py\u001c'k\tWd";
      h[16] = "\u0003\rOid9\u001d\u0005U&\u00038\f\u001eX|%>";
      h[17] = "T\u0010\u0002\u0010:%H\n\u0000L 1X\tK]'\"^L\fP<5I\u0004\u0004]-#\u0015++_%5_";
      h[18] = "sCOHp\foYM\u0014j\u0018\u007fZ\u0006\u0005n\u0010y_\\Hc\tu\u001fN\u0003c\riCMHo\u0016xDD\u0003,0Q^L\u0013n\u001c";
      h[19] = boolean.class;
      i[19] = "java/lang/Boolean";
      h[20] = "\u001avE\u0013\u0013*\u0006lGO\t>\u0016o\f^\r6\u0010jV\u0013\u0000/\u001c*DX\u0000+\u0000vG\u0013\f0\u0011qNXO\u000b\u001acEQ\u0004>\u0017hGp\u000e;\u0000hG";
      h[21] = "P=r8~\u0004L'pdd\u0010\\$;u`\u0018Z!a8ѓ";
      h[22] = "#Q*.q=Vq!!`r7\u007f**d(C";
      h[23] = "=g,LlL#o6\u0003\u0011M%o4J\bV>h?_";
      h[24] = "OO\n[>'D@\u001b\u0014S#D\\/_a>@@\u001f_";
      h[25] = "$OJ\"7A'NJfP\u000fvA\rr\u0017\u001f\u001f\u0018\u0010`:@#\u0019\u000eb*q$OJ\"7A'NJfP";
      h[26] = "\u0014\u0017Enw\u0000L[\u0002n\u001e\u0001@\u0001FqY\u0011)[^$p\u0011\u0017\u0000R{l\u007f\u0014\u0017Enw\u0000L[\u0002n\u001e";
      h[27] = "\u0001&L\u001b,1F:NB\u0015ȋ>`Y\u001b(2\u000ecX\u001blU";
      h[28] = "~\u00100N:{(\u0018sKPxy\u00071pm~k\u001d|Ll`i\rM";
      h[29] = "|#4c\u001b\u0013>:9!tӔF`?#IEvc>#\r\"}1o$\u0013\u0012~0o`t";
      h[30] = "NVfN`BN\u0001i\u0012\u001bF[VmAg@];}Of\u0019M^+G%\u001c'";
      h[31] = "7\u0011wnL7;Rc 6, fhyI+[Ftk\u000e#8HwrNM";
      h[32] = "d\u0012O\u0018B)<IL\u001c|x:\u001b\u0017\u001f+/cILsCrg\u001dML\u001b)d\u0019";
      h[33] = "\b\u0012s1\u001cw^\u001a04vr\u000b\u000eHb\u0006nb\u0019htN|\u0001\u0017km\u000e\u0012";
      h[34] = ",\u001eHz]^rFEw/~T:u\rs5,\u001eHz]^rFEw";
      h[35] = "\u0015s?. &M(<*\u001ewKzg)I \u0012):E!}\u0016|=zy&\u0015x";
      h[36] = "\"p<YN6,d,L..\u0012:bSJ#,1b@WG#7&OJy(75R.";
      h[37] = "\u0019nlF\u0015\u0018\u0005%3*\u0015\n\u0013\u001e1K\u0015\u001d\u0012,U\u0013\u0017]O*>\u0014\u001b\u0001\u001dWlK\u0018\u001e\u0013,,\u0011\u0006^\u007f";
      h[38] = "nUl=uxl\u0011p9\u0019Ҡ\u0007\u0006o3\u007fnb\u00068<#\u0015";
      h[39] = "hn\u0006wlo>n\u001c{Vrn~+r3p\u00039\u0007!kz3:\u0006!/\u001d";
      h[40] = "or vS\u00197)#rmH1{xq:\u001fh($\u001dRBl}\"\"\n\u0019oy";
      h[41] = "L\u0001\r$!\u001eQ\u0000Z2\u001fDZl[6pAL\\<5y^\u0019^_;zGY0";
      h[42] = "XN6d\u0013b\\G44)Űc\u0011 d\u0014>S\u0012!dPYX@pcNi[Ap')";
      h[43] = "lkNTo\u0004`(Z\u001a\u0015\u0011m,`Ci\u0013o7Q[\u0015Be \u001aX~\u001c=-\u0017*";
      h[44] = "=\u0011^ \u001b3!\u0000\bc`ĽP\n^7\u001f3=\b\u001a+\u001b_";
      h[45] = "}T<&pQ%\u000f?\"N\u0000#]d!\u0019Wz\u000f8Mq\n~[>r)Q}_";
      h[46] = "o\u001bXTZ\u0004l\u001aX\u0010=Z3\u000b\u0007\u0000A4o\u001bXTZ\u0004l\u001aX\u0010=Ze\u001b\u000e\u000bS\r?I\u0002i\u0006^nL\u0005Y\u0005_n\bb";
      h[47] = "\u000ehBY1s\u0012y\u0014\u001aJϗcw\n\u001a3d\u000fk\u001bLp";
      h[48] = "\u0004\u0002\u0012e<\\RAT!RJ\u0007Uo=n@\t\u0000U&i\u0013\u000f9\u0000f/\u001b\u0005FV%i_k";
      h[49] = "`gO\u0015{\u007f8<L\u0011E.>n\u0017\u0012\u0012yg<B~z$chMA\"\u007f`l";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(558290800767555L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(558290800767555L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = n(558290800767555L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 'u' && var8 != 231 && var8 != 222) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_84F525" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
