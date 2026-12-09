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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_F1327D extends Command {
   private static final long b = C_D10D50.a(-6234723560626469493L, -4018656430595402730L, MethodHandles.lookup().lookupClass()).a(121499438471323L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[39];
   private static final String[] i = new String[39];

   @CommandExecutor(
      subCommand = {"del", "delete", "rm", "remove"}
   )
   @CommandExecutor$Argument({"name"})
   private String ɋ(PlayerReference param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F1327D.b J
      // 03: ldc2_w 134542188047391
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 9075327551507082508
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 15: ldc2_w 9075856962721304395
      // 18: lload 2
      // 19: pop2
      // 1a: pop2
      // 1b: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 1e: astore 5
      // 20: ldc2_w 9078460189623476151
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 29: aload 0
      // 2a: ldc2_w 9078747100077949978
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual org/rusherhack/client/api/feature/command/arg/PlayerReference.name ()Ljava/lang/String;
      // 33: astore 0
      // 34: astore 4
      // 36: aload 5
      // 38: aload 0
      // 39: aload 4
      // 3b: ifnull a1
      // 3e: ldc2_w 9079224158322874534
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 4a: ifne 9e
      // 4d: goto 5d
      // 50: ldc2_w 9078584509873017502
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_F1327D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: sipush 26701
      // 60: ldc2_w 3821353592645818680
      // 63: lload 2
      // 64: lxor
      // 65: pop2
      // 66: pop
      // 67: ldc "%s is not a friend"
      // 69: ldc2_w 9078349027904965747
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: bipush 5
      // 73: bipush 2
      // 74: ishr
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: anewarray 84
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: dup
      // 7f: bipush 3
      // 80: bipush 2
      // 81: ishr
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: aload 0
      // 86: aastore
      // 87: ldc2_w 9075752489409998119
      // 8a: lload 2
      // 8b: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F1327D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: areturn
      // 91: ldc2_w 9078584509873017502
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_F1327D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 5
      // a0: aload 0
      // a1: ldc2_w 9078329270928932913
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: checkcast java/lang/String
      // aa: invokevirtual org/rusherhack/client/impl/C_188B1C.removeFriend (Ljava/lang/String;)V
      // ad: sipush 12684
      // b0: ldc2_w 1314968340715028727
      // b3: lload 2
      // b4: lxor
      // b5: pop2
      // b6: pop
      // b7: ldc "<enc:162be846>"
      // b9: ldc2_w 9078349027904965747
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/String
      // c2: invokestatic org/rusherhack/core/bind/BindManagerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // c5: bipush 5
      // c6: bipush 2
      // c7: ishr
      // c8: dup
      // c9: dup
      // ca: pop2
      // cb: anewarray 84
      // ce: bipush 1
      // cf: dup
      // d0: pop2
      // d1: dup
      // d2: bipush 5
      // d3: bipush 3
      // d4: ishr
      // d5: bipush 1
      // d6: dup
      // d7: pop2
      // d8: aload 0
      // d9: aastore
      // da: ldc2_w 9075752489409998119
      // dd: lload 2
      // de: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F1327D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: areturn
   }

   @CommandExecutor(
      subCommand = {"clear"}
   )
   private String π() {
      long var1 = b ^ 5726087921012L;
      long var10000 = -6009643329038713753L;
      long var10001 = -6009890172223709664L;
      C_188B1C var3 = C_D4316F.π.Ӗ();
      var10001 = -6010631010879556159L;
      long var10002 = -6010239203200525679L;
      var3.w(PlayerRelation$State.FRIEND);
      short var4 = 6059;
      var10001 = 9078573902823897016L ^ var1;
      var10001 = -6010131494155772648L;
      return "Cleared friends";
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"name", "alias"})
   private String Ϻ(PlayerReference param1, Optional<String> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F1327D.b J
      // 03: ldc2_w 103231476190083
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -2710871414580381653
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 15: ldc2_w -2707175826452804976
      // 18: lload 3
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1e: ldc2_w -2706720083855087401
      // 21: lload 3
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 27: astore 6
      // 29: astore 5
      // 2b: aload 0
      // 2c: ldc2_w -2710577791628893306
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/api/feature/command/arg/PlayerReference.name ()Ljava/lang/String;
      // 35: astore 0
      // 36: aload 6
      // 38: aload 5
      // 3a: ifnull a0
      // 3d: aload 0
      // 3e: ldc2_w -2710104871857651910
      // 41: lload 3
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 4a: ifeq 9e
      // 4d: goto 5d
      // 50: ldc2_w -2710679633816390398
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_F1327D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: sipush 32632
      // 60: ldc2_w 5510131603961424282
      // 63: lload 3
      // 64: lxor
      // 65: pop2
      // 66: pop
      // 67: ldc "%s is already a friend"
      // 69: ldc2_w -2710918582628422673
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: bipush 2
      // 73: bipush 3
      // 74: ixor
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: anewarray 84
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: dup
      // 7f: bipush 3
      // 80: bipush 3
      // 81: ixor
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: aload 0
      // 86: aastore
      // 87: ldc2_w -2706756339668694341
      // 8a: lload 3
      // 8b: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F1327D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: areturn
      // 91: ldc2_w -2710679633816390398
      // 94: lload 3
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_F1327D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 6
      // a0: aload 2
      // a1: aload 0
      // a2: dup_x1
      // a3: ldc2_w -2710807037329384792
      // a6: lload 3
      // a7: pop2
      // a8: pop2
      // a9: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // ac: checkcast java/lang/String
      // af: ldc2_w -2710618055395697503
      // b2: lload 3
      // b3: pop2
      // b4: pop2
      // b5: checkcast java/lang/String
      // b8: checkcast java/lang/String
      // bb: invokevirtual org/rusherhack/client/impl/C_188B1C.Ϲ (Ljava/lang/String;Ljava/lang/String;)V
      // be: sipush 3395
      // c1: ldc2_w 1024891845712370592
      // c4: lload 3
      // c5: lxor
      // c6: pop2
      // c7: pop
      // c8: ldc "<enc:4b0c144e>"
      // ca: ldc2_w -2710918582628422673
      // cd: lload 3
      // ce: pop2
      // cf: pop2
      // d0: checkcast java/lang/String
      // d3: invokestatic org/rusherhack/core/bind/BindManagerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // d6: bipush 3
      // d7: bipush 1
      // d8: ishr
      // d9: dup
      // da: dup
      // db: pop2
      // dc: anewarray 84
      // df: bipush 1
      // e0: dup
      // e1: pop2
      // e2: dup
      // e3: bipush 3
      // e4: bipush 4
      // e5: iand
      // e6: bipush 1
      // e7: dup
      // e8: pop2
      // e9: aload 0
      // ea: aastore
      // eb: ldc2_w -2706756339668694341
      // ee: lload 3
      // ef: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F1327D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: areturn
   }

   public C_F1327D() {
      long var1 = b ^ 68360514352339L;
      short var10001 = 26605;
      long var10002 = 5006027361864044120L ^ var1;
      short var3 = 23379;
      long var10003 = 554871069931107045L ^ var1;
      super("friend", "Mark a player as a friend");
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String Δ() {
      long var1 = b ^ 69884699556382L;
      long var10000 = 3166962382333770509L;
      long var10001 = 3166784805444524362L;
      C_188B1C var6 = C_D4316F.π.Ӗ();
      short var10002 = 4888;
      long var10003 = 1653614294388126821L ^ var1;
      var10003 = 3169834323157949042L;
      StringJoiner var4 = new StringJoiner("n[");
      var10001 = 3167109504189671368L;
      List var8 = var6.getFriends();
      var10001 = 3166673597131383419L;
      Iterator var7;
      Iterator var9 = var7 = var8.iterator();

      while (true) {
         var10001 = 3166654176708274950L;
         if (!var9.hasNext()) {
            var10001 = 3170283701106258714L;
            String var10 = String.valueOf(var4);
            short var16 = 14363;
            long var18 = 5005262684739379047L ^ var1;
            return "Friends: " + var10;
         }

         var10001 = 3169712457914335140L;
         PlayerRelation var5 = (PlayerRelation)var7.next();
         var9 = var7;
         var10003 = 3170401009211801316L;
         String var17 = var5.username();
         var10003 = 3166929700606344051L;
         var4.add(var17);
      }
   }

   static {
      d();
      long var0 = b ^ 8562549210688L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "TÇõÌ\u00857ÀKFß{\u008dJ\u0080 \u000b¼&9\f¸9h2\u0016µ\u001dÈ\t\u008cáñ\u0010Ð0ÖD~\u0094\u009d{úB,w*¾ËÐ(Íµàc¸\u0092¸ÅX\u0098Á?8\u0099¦Õº¬\u008fÎ¶ÿó?Ûþ¹Sx?\u0080\u0096¾\u008a5+{\u0082©\u00ad(Añ\u0012+z\n}ª*É(.\u0084¯S\u0014YïfðRÖ©\u001byÄ\u000eÃ@ñùô%\u0098#)7½/\u001f\u0010\\\r\u0099\u0010«Ç{*õ\u0013\u0004i=cE\f\u0018o\u00035\u0089\u0000\u008cj°·\u0080n\u0003A\u0098þÿ¶5}dªKãW(¶jüûÃ~û\u0097®ò\u0081R2Æ\u008aÞ&4Eæ\u0014×ð*:]\u0003qÎÚ\u0084þ¨\u0015\u0096x£\u0019\u009f\u009b";
      int var8 = "TÇõÌ\u00857ÀKFß{\u008dJ\u0080 \u000b¼&9\f¸9h2\u0016µ\u001dÈ\t\u008cáñ\u0010Ð0ÖD~\u0094\u009d{úB,w*¾ËÐ(Íµàc¸\u0092¸ÅX\u0098Á?8\u0099¦Õº¬\u008fÎ¶ÿó?Ûþ¹Sx?\u0080\u0096¾\u008a5+{\u0082©\u00ad(Añ\u0012+z\n}ª*É(.\u0084¯S\u0014YïfðRÖ©\u001byÄ\u000eÃ@ñùô%\u0098#)7½/\u001f\u0010\\\r\u0099\u0010«Ç{*õ\u0013\u0004i=cE\f\u0018o\u00035\u0089\u0000\u008cj°·\u0080n\u0003A\u0098þÿ¶5}dªKãW(¶jüûÃ~û\u0097®ò\u0081R2Æ\u008aÞ&4Eæ\u0014×ð*:]\u0003qÎÚ\u0084þ¨\u0015\u0096x£\u0019\u009f\u009b"
         .length();
      char var5 = ' ';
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
                     d = new String[9];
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

                  var6 = "?³\nOKáÜ\u001b#j1ü\u0081H\u0005òëé \u001f|Ñõ3*\u001c:søI,W\u0000ªÝÍ_>B\u0090Õ\u0081¹»02Kd\u0006a\u009d{¹Sî0(Ç5ï§\u008f57,mÒ¶I`\u0011J:xO×1m\u0017\tÈ ye\u001e,O\\h`\u0000ÆÎ\n\u0088ß|";
                  var8 = "?³\nOKáÜ\u001b#j1ü\u0081H\u0005òëé \u001f|Ñõ3*\u001c:søI,W\u0000ªÝÍ_>B\u0090Õ\u0081¹»02Kd\u0006a\u009d{¹Sî0(Ç5ï§\u008f57,mÒ¶I`\u0011J:xO×1m\u0017\tÈ ye\u001e,O\\h`\u0000ÆÎ\n\u0088ß|"
                     .length();
                  var5 = '8';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3206;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_F1327D", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F1327D" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 52;
               case 1 -> 49;
               case 2 -> 12;
               case 3 -> 24;
               case 4 -> 14;
               case 5 -> 26;
               case 6 -> 31;
               case 7 -> 2;
               case 8 -> 16;
               case 9 -> 57;
               case 10 -> 41;
               case 11 -> 0;
               case 12 -> 20;
               case 13 -> 47;
               case 14 -> 61;
               case 15 -> 19;
               case 16 -> 36;
               case 17 -> 4;
               case 18 -> 53;
               case 19 -> 32;
               case 20 -> 21;
               case 21 -> 51;
               case 22 -> 55;
               case 23 -> 15;
               case 24 -> 22;
               case 25 -> 27;
               case 26 -> 42;
               case 27 -> 43;
               case 28 -> 11;
               case 29 -> 23;
               case 30 -> 17;
               case 31 -> 3;
               case 32 -> 29;
               case 33 -> 59;
               case 34 -> 62;
               case 35 -> 63;
               case 36 -> 8;
               case 37 -> 13;
               case 38 -> 48;
               case 39 -> 56;
               case 40 -> 33;
               case 41 -> 1;
               case 42 -> 38;
               case 43 -> 7;
               case 44 -> 6;
               case 45 -> 25;
               case 46 -> 34;
               case 47 -> 9;
               case 48 -> 10;
               case 49 -> 40;
               case 50 -> 28;
               case 51 -> 37;
               case 52 -> 50;
               case 53 -> 5;
               case 54 -> 35;
               case 55 -> 46;
               case 56 -> 60;
               case 57 -> 18;
               case 58 -> 44;
               case 59 -> 45;
               case 60 -> 39;
               case 61 -> 58;
               case 62 -> 30;
               default -> 54;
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
      h[0] = "t~mDUShdo\u0018OGxg$\tKO~b~DNKk`$ǖ";
      h[1] = "vSD\u00191\\}\\UVLDn[\\\u001f";
      h[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      h[3] = "(2\u001fI_e4(\u001d\u0015Eq$+V\u0004Ay\".\fIL`.n\u001e\u0002Ld22\u001dIN\u007f*-\u0019\tI>&2\u001fI}|&9\u001d\u0015\u007fu!%\n\u0002Cs\"";
      h[4] = "\\\u0007Sp\u0018\u0014@\u001dQ,\u0002\u0000P\u001e\u001a=\u0006\bV\u001b@p\u0003\fC\u0019\u001aä";
      h[5] = "\u001f|<R/S\u0001t&\u001dNV\u0001t%]`J";
      h[6] = "DH`\u001f6MOGqPWCDLu\n";
      h[7] = "]h\u007fs\u0006\u0005Ar}/\u001c\u0011Qq6>\u0018\u0019Wtls\u001d\u001dBv6զ";
      h[8] = "}\u000106s\u0004}\u0001'j\u007f\u000bgJ't\u007f\u001e`;u-/";
      h[9] = void.class;
      i[9] = "java/lang/Void";
      h[10] = "`\u0003-\u00048{|\u0019/X\"ol\u001adI%|j_(C$j!3#D.Cn\u001f+M/|M\u00109O";
      h[11] = "t\u0017D\u001a R\u00017O\u00151\u001d`9D\u001e5G\u0014";
      h[12] = "BUG\u0006(K^OEZ2_NL\u000eK6WHIT\u0006Ѕ";
      h[13] = "=qi$jE!kkxpQ1h itY7mz$y@;-{~q\\!-ahrU1w}$H\\3zkxJU>bzcw^vPzklU";
      h[14] = "\u0019smk\u001ch\u0005io7\u0006|\u0015j$&\u0002t\u0013o~k\u000fm\u001f/\u007f1\u0007q\u0005/e'\u0004x\u0015uyk>q\u0017xo7<x\u001a`~,\u0001s";
      h[15] = "p\u001arvK>n\u0012h9,?\u007f\tec\n9";
      h[16] = "\u00107Zq\t\u007f\u000e?@>kc\t\"";
      h[17] = "7D'\u001bA+)L=T<*/L?\u001d%14K4\b";
      h[18] = "D\rW%|\tO\u0002Fj\u0011\rO\u001er!#\u0010K\u0002B!";
      h[19] = "T$5w27\f4i\u0018) |/hu.72%q{/bV35jHb_*w}(1\r.9\u0018";
      h[20] = "@\u0013\u0002\u0000\u0007k\u0007\u001aL\u0016m=\u0013\u0018Qo\u001d#\u0019\u001a\u0005\u000b\u000bg\b}";
      h[21] = "Xi\u0006 \u0011#N-\u0017GV.Ll\b\u0000FG\u0014~[|\u00147\u0010nT+(7Pr\u0002~L!\u0014ce";
      h[22] = "\u0001M\u001d7O>[R\u001f'#\fjk7\u000boB\u0001M\u001d7O>[R\u001f'";
      h[23] = "\u0016\u000f\u001a.\u0018\bWDW9f\u0017\\\u0019\u00115\u000f\u000fJt\u001b+\u0005\r\u001e\u0010\ro\u0014j";
      h[24] = "eI\t3\nu8]\u001ev0Ȗ^T\u0000/Wq:BD>0";
      h[25] = "_\u0015.PdG\u001a\u001epWUD\u001e!/\u00158#X\u0003uUiS\\\u0013z\u0002U\u001f\u000bRpR%\u001b\u001b]'n";
      h[26] = "&OE7>8$I\u0005q]=\u001bO\u0001n3%#J\u0002p6T&\u000e\u001ca,l#\r\u0002d]";
      h[27] = "\f\"0J!hT2l%Ϊ\u0004\u001a+oBb`\fo~%+|\t45A=8\u0018S2@\"4\r11B``j";
      h[28] = "\u0012Wu\u0005\u0012\u0011JG)j\u0017}EA.\u0010\u0004\u0001\u001f^,\u0000hC\u0011_y\r\n@\u0013\u001d-j";
      h[29] = "y\u001a@j{4n\u0002Oo\u0015=}\nL\t)4.A\fy-$!\u00160";
      h[30] = "\u00144q\u0003\u001cYL$-l\u001cX\u0017\"3\u0001(O\u0013(+\u0000fE\n&*U\u0002SN7MR\u0003LB\"/Q\u0001\u000e\u0016E";
      h[31] = "\u00020~u&\u0015X\u007f2>YR<0t/>GX&0>Y\u000eD#ku=\u0018\u00002\f";
      h[32] = "O^\"e#rW\u0004.p\u001bhYYefgn_4vokjK[awdo%";
      h[33] = "Ze\u001dx\n\u0000M}\u0012}d\u000fZ~+v\u0014\u00133<\u0000d\u001a\nSoR`To";
      h[34] = "v\u001a)\u000e+9`^8i|:|\u0007#\u0015\u0012-~\u0001-Pv;:\u0010JY*``\u001c(\u0007o,9b:\u0011q:?\u0006,U`]";
      h[35] = "b\u00006%, b\u0000-8AӂR\u0002#h.f>Z34A";
      h[36] = "%\u001afE\u001dz%\u001a}XpΎ\u0015NfP\u0001+)NfK\u001c";
      h[37] = ">&4\u0019Z'j>~[f781\u000eM\u0018:72?M\u000079]d]\\ah$0E\u0016#T";
      h[38] = "xxBa`H h\u001e\u000euIbG\u0004owBrr~dp\u0019t1\u0005|*\u0015a\t";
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
               var12 = n(451854597858385L, 0L);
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
               var23 = n(451854597858385L, 0L);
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
               var23 = n(451854597858385L, 0L);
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
         if (var8 != 216 && var8 != 'P' && var8 != 237 && var8 != 211) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F1327D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
