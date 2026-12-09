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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public final class C_AE4C69 extends Command {
   private static final long b = C_D10D50.a(-7777924426411437922L, -5011539678687321627L, MethodHandles.lookup().lookupClass()).a(72283944308030L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[41];
   private static final String[] i = new String[41];

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String ε() {
      long var1 = b ^ 114141603279180L;
      long var10000 = 420797780711203797L;
      long var10001 = 420670941053967608L;
      C_188B1C var6 = C_D4316F.π.Ӗ();
      short var10002 = 11139;
      long var10003 = 950834752042859953L ^ var1;
      var10003 = 421222649886011177L;
      StringJoiner var4 = new StringJoiner(BlockReference.$("{N"));
      var10001 = 421830620125372176L;
      List var8 = var6.getEnemies();
      var10001 = 421338917011424672L;
      Iterator var7;
      Iterator var9 = var7 = var8.iterator();

      while (true) {
         var10001 = 421067857985989267L;
         if (!var9.hasNext()) {
            var10001 = 421898099194761806L;
            String var10 = String.valueOf(var4);
            short var16 = 760;
            long var18 = 2355360788740166863L ^ var1;
            return "Enemies: " + var10;
         }

         var10001 = 421289262252808891L;
         PlayerRelation var5 = (PlayerRelation)var7.next();
         var9 = var7;
         var10003 = 421390502689266450L;
         String var17 = var5.username();
         var10003 = 420262300130888715L;
         var4.add(var17);
      }
   }

   public C_AE4C69() {
      long var1 = b ^ 38381937172431L;
      short var10001 = 18121;
      long var10002 = 6779497526180757116L ^ var1;
      short var3 = 19025;
      long var10003 = 5486397103642391271L ^ var1;
      super("enemy", "Mark a player as an enemy");
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"name", "alias"})
   private String Ѿ(PlayerReference param1, Optional<String> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_AE4C69.b J
      // 03: ldc2_w 122226814578808
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -4256627906260024145
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 15: ldc2_w -4259576491979136287
      // 18: lload 3
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1e: ldc2_w -4259687161362440756
      // 21: lload 3
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 27: astore 6
      // 29: astore 5
      // 2b: aload 0
      // 2c: ldc2_w -4256333378568613249
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/api/feature/command/arg/PlayerReference.name ()Ljava/lang/String;
      // 35: astore 0
      // 36: aload 6
      // 38: aload 5
      // 3a: ifnull a0
      // 3d: aload 0
      // 3e: ldc2_w -4259714333021907976
      // 41: lload 3
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokevirtual org/rusherhack/client/impl/C_188B1C.isEnemy (Ljava/lang/String;)Z
      // 4a: ifeq 9e
      // 4d: goto 5d
      // 50: ldc2_w -4256404787352948828
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_AE4C69.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: sipush 3814
      // 60: ldc2_w 1533794491666864609
      // 63: lload 3
      // 64: lxor
      // 65: pop2
      // 66: pop
      // 67: ldc "%s is already an enemy"
      // 69: ldc2_w -4256900961166479843
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: bipush 3
      // 73: bipush 5
      // 74: iand
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: anewarray 189
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: dup
      // 7f: bipush 2
      // 80: bipush 5
      // 81: iand
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: aload 0
      // 86: aastore
      // 87: ldc2_w -4259784580820764476
      // 8a: lload 3
      // 8b: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE4C69.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: areturn
      // 91: ldc2_w -4256404787352948828
      // 94: lload 3
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_AE4C69.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 6
      // a0: aload 2
      // a1: aload 0
      // a2: dup_x1
      // a3: ldc2_w -4256531809826037723
      // a6: lload 3
      // a7: pop2
      // a8: pop2
      // a9: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // ac: checkcast java/lang/String
      // af: ldc2_w -4259500154925288531
      // b2: lload 3
      // b3: pop2
      // b4: pop2
      // b5: checkcast java/lang/String
      // b8: checkcast java/lang/String
      // bb: invokevirtual org/rusherhack/client/impl/C_188B1C.Ў (Ljava/lang/String;Ljava/lang/String;)V
      // be: sipush 5069
      // c1: ldc2_w 258532320655508681
      // c4: lload 3
      // c5: lxor
      // c6: pop2
      // c7: pop
      // c8: ldc "<enc:37cb41fa>"
      // ca: ldc2_w -4259483595151749688
      // cd: lload 3
      // ce: pop2
      // cf: pop2
      // d0: checkcast java/lang/String
      // d3: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // d6: bipush 2
      // d7: bipush 3
      // d8: ixor
      // d9: dup
      // da: dup
      // db: pop2
      // dc: anewarray 189
      // df: bipush 1
      // e0: dup
      // e1: pop2
      // e2: dup
      // e3: bipush 5
      // e4: bipush 3
      // e5: ishr
      // e6: bipush 1
      // e7: dup
      // e8: pop2
      // e9: aload 0
      // ea: aastore
      // eb: ldc2_w -4259784580820764476
      // ee: lload 3
      // ef: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE4C69.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: areturn
   }

   @CommandExecutor(
      subCommand = {"del", "delete", "rm", "remove"}
   )
   @CommandExecutor$Argument({"name"})
   private String Џ(PlayerReference param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_AE4C69.b J
      // 03: ldc2_w 80896740817160
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 5592711807127637471
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 15: ldc2_w 5589766511332436881
      // 18: lload 2
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1e: ldc2_w 5589718797311382716
      // 21: lload 2
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 27: astore 5
      // 29: astore 4
      // 2b: aload 0
      // 2c: ldc2_w 5592997873179761423
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/api/feature/command/arg/PlayerReference.name ()Ljava/lang/String;
      // 35: astore 0
      // 36: aload 5
      // 38: aload 0
      // 39: aload 4
      // 3b: ifnull a1
      // 3e: ldc2_w 5589621188460829320
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokevirtual org/rusherhack/client/impl/C_188B1C.isEnemy (Ljava/lang/String;)Z
      // 4a: ifne 9e
      // 4d: goto 5d
      // 50: ldc2_w 5592926327224968916
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_AE4C69.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: sipush 164
      // 60: ldc2_w 5359744417539464926
      // 63: lload 2
      // 64: lxor
      // 65: pop2
      // 66: pop
      // 67: ldc "%s is not an enemy"
      // 69: ldc2_w 5592438949231830893
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: bipush 4
      // 73: bipush 5
      // 74: ixor
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: anewarray 189
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: dup
      // 7f: bipush 3
      // 80: bipush 4
      // 81: iand
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: aload 0
      // 86: aastore
      // 87: ldc2_w 5589550733979513268
      // 8a: lload 2
      // 8b: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE4C69.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: areturn
      // 91: ldc2_w 5592926327224968916
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_AE4C69.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 5
      // a0: aload 0
      // a1: ldc2_w 5589989833359201535
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: checkcast java/lang/String
      // aa: invokevirtual org/rusherhack/client/impl/C_188B1C.removeEnemy (Ljava/lang/String;)V
      // ad: sipush 12788
      // b0: ldc2_w 1744160351924170625
      // b3: lload 2
      // b4: lxor
      // b5: pop2
      // b6: pop
      // b7: ldc_w "<enc:17aadd1c>"
      // ba: ldc2_w 5589917690883130552
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: checkcast java/lang/String
      // c3: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // c6: bipush 3
      // c7: bipush 5
      // c8: iand
      // c9: dup
      // ca: dup
      // cb: pop2
      // cc: anewarray 189
      // cf: bipush 1
      // d0: dup
      // d1: pop2
      // d2: dup
      // d3: bipush 3
      // d4: bipush 2
      // d5: ishr
      // d6: bipush 1
      // d7: dup
      // d8: pop2
      // d9: aload 0
      // da: aastore
      // db: ldc2_w 5589550733979513268
      // de: lload 2
      // df: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE4C69.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: areturn
   }

   @CommandExecutor(
      subCommand = {"clear"}
   )
   private String Π() {
      long var1 = b ^ 26388060011051L;
      long var10000 = -3552907540598183758L;
      long var10001 = -3552788367456397409L;
      C_188B1C var3 = C_D4316F.π.Ӗ();
      var10001 = -3549145420808059326L;
      long var10002 = -3549039925136784579L;
      var3.w(PlayerRelation$State.ENEMY);
      short var4 = 12742;
      var10001 = 4690953983198866581L ^ var1;
      var10001 = -3553270934485055589L;
      return Notification.$("`4F9Q=GxF6F5J=P");
   }

   static {
      d();
      long var0 = b ^ 83227482505501L;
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
      String var6 = "ur>å½È²¯\u0019\u0007Ó\u0095\r;Î\u009e\u0018=kÀDºÙÿ8H\u0082OÂ\u0018\u0019Y?ò\u00ad\u009cJøÃpÉ QÅ§\u009a¿\u0085\u001fµÎÏ$Fô^\u0094ø¹ïÊYZ\r\u0099n\u0097\u009fÌï¾Ñ{¥0\u0003!\u0018\u0013\u009a\u0007\u0011v\u008bR;õ²ó\u0081c\u0015¨\u001e=í\u0011V\u001a\u009eY:_&uy\u00ad\u0090\u00ad\u0096/ÂKßcOÃ\n}\u000b%Jþ\u0010?Wa*®Õ\u0089èYbÏH\u0017\u0016Çª((<©ÜÕ[\u000e\u0091\u009e\u0094Ut)ÌÝÅð\u0087àI²·º5IÔu\u001a}Ni]\u001d+ë\\ùäå\f(ùt©Í·ú¾\u001b,ø\u0098\u009c¤±\u0010£`ÑÖCU\u0013\u008c\u008eü\u001eÞ^ráÓÏ\u000eiÅ:Û\u0000l\u0007";
      int var8 = "ur>å½È²¯\u0019\u0007Ó\u0095\r;Î\u009e\u0018=kÀDºÙÿ8H\u0082OÂ\u0018\u0019Y?ò\u00ad\u009cJøÃpÉ QÅ§\u009a¿\u0085\u001fµÎÏ$Fô^\u0094ø¹ïÊYZ\r\u0099n\u0097\u009fÌï¾Ñ{¥0\u0003!\u0018\u0013\u009a\u0007\u0011v\u008bR;õ²ó\u0081c\u0015¨\u001e=í\u0011V\u001a\u009eY:_&uy\u00ad\u0090\u00ad\u0096/ÂKßcOÃ\n}\u000b%Jþ\u0010?Wa*®Õ\u0089èYbÏH\u0017\u0016Çª((<©ÜÕ[\u000e\u0091\u009e\u0094Ut)ÌÝÅð\u0087àI²·º5IÔu\u001a}Ni]\u001d+ë\\ùäå\f(ùt©Í·ú¾\u001b,ø\u0098\u009c¤±\u0010£`ÑÖCU\u0013\u008c\u008eü\u001eÞ^ráÓÏ\u000eiÅ:Û\u0000l\u0007"
         .length();
      char var5 = 16;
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

                  var6 = "Èà2\u0093%ï6¢\u0084°ÿ'½\u0004T\u0013}h.º¥\f\u0002·\u0082pÄ/I\u0097®D(\u008eJñDÏc1\u000b6£L_\u009d® øk\u00905\u0010¬&¼\u0089j¿¿ÈÆÆ\u008aäÀëº\u00adÞHÚ«";
                  var8 = "Èà2\u0093%ï6¢\u0084°ÿ'½\u0004T\u0013}h.º¥\f\u0002·\u0082pÄ/I\u0097®D(\u008eJñDÏc1\u000b6£L_\u009d® øk\u00905\u0010¬&¼\u0089j¿¿ÈÆÆ\u008aäÀëº\u00adÞHÚ«"
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21481;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_AE4C69", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AE4C69" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 18;
               case 2 -> 47;
               case 3 -> 16;
               case 4 -> 12;
               case 5 -> 44;
               case 6 -> 30;
               case 7 -> 59;
               case 8 -> 1;
               case 9 -> 63;
               case 10 -> 20;
               case 11 -> 26;
               case 12 -> 39;
               case 13 -> 4;
               case 14 -> 31;
               case 15 -> 51;
               case 16 -> 22;
               case 17 -> 0;
               case 18 -> 24;
               case 19 -> 15;
               case 20 -> 56;
               case 21 -> 32;
               case 22 -> 61;
               case 23 -> 29;
               case 24 -> 48;
               case 25 -> 28;
               case 26 -> 38;
               case 27 -> 55;
               case 28 -> 19;
               case 29 -> 3;
               case 30 -> 8;
               case 31 -> 21;
               case 32 -> 10;
               case 33 -> 13;
               case 34 -> 52;
               case 35 -> 27;
               case 36 -> 62;
               case 37 -> 6;
               case 38 -> 49;
               case 39 -> 35;
               case 40 -> 41;
               case 41 -> 57;
               case 42 -> 14;
               case 43 -> 23;
               case 44 -> 17;
               case 45 -> 36;
               case 46 -> 40;
               case 47 -> 42;
               case 48 -> 58;
               case 49 -> 37;
               case 50 -> 25;
               case 51 -> 2;
               case 52 -> 7;
               case 53 -> 54;
               case 54 -> 53;
               case 55 -> 45;
               case 56 -> 50;
               case 57 -> 34;
               case 58 -> 46;
               case 59 -> 5;
               case 60 -> 60;
               case 61 -> 33;
               case 62 -> 43;
               default -> 9;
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
      h[0] = "\rJ\u0006k\\\u0005\u0011P\u00047F\u0011\u0001SO&B\u0019\u0007V\u0015kG\u001d\u0012TO׀";
      h[1] = "h5U'\u001dTh5B{\u0011[r~Be\u0011Nu\u000f\u0010<A";
      h[2] = "vf)`!?j|+<;+z\u007f`-?#|z:`2:p:(+2>lf+`0%ty/ 7dxf)`\u0003&xm+<\u0001/\u007fq<+=)|";
      h[3] = "l\fk\u0016\u001eNg\u0003zYcVt\u0004s\u0010";
      h[4] = "\u001eis\u000e\u000b\u001f\u0002sqR\u0011\u000b\u0012p:C\u0015\u0003\u0014u`\u000e\u0010\u0007\u0001w:\u009a";
      h[5] = "Kt\u0019u}\u0001Wn\u001b)g\u0015GmP8c\u001dAh\nun\u0004M(\u0018>n\u0000Qt\u001bul\u001bIk\u001f5kZEt\u0019uM\u0018Ke\u0015\tj\u0012At\u001b5l\u0011";
      h[6] = "|M\u001bmR}`W\u00191HipTR Ozv\u0011\u0012,TauV\u001f\"Ta|QR7Yxv\u00112,TauV\u001f\"Ta|Q";
      h[7] = "\u000e9\rtHp\u0012#\u000f(Rd\u0002 D9Vl\u0004%\u001etSh\u0011'DǦ";
      h[8] = void.class;
      i[8] = "java/lang/Void";
      h[9] = "v\u0000\b]g\r\u0003 \u0003RvBb.\bYr\u0018\u0016";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "ae0\u001bg\u0019}\u007f2G}\rm|yVy\u0005ky#\u001bъ";
      h[12] = "\u001e9\u000b}K\u0006\u00001\u00112*\u0003\u00001\u0012r\u0004\u001f";
      h[13] = "\u001f.g\u0005-Z\u0014!vJLT\u001f*r\u0010";
      h[14] = "O4N\u0019\u0011WS.LE\u000bCC-\u0007T\u000fKE(]\u0019\u0002RIh\\C\nNShFU\tGC2Z\u00193NA?LE1GL']^\fL\u0004\u0015]V\u0017G";
      h[15] = "@S\u0003\u000e\u0005X^[\u0019AgDYF";
      h[16] = "T\tUo5WH\u0013W3/CX\u0010\u001c\"+K^\u0015Fo&RRUG5.NHU]#-GX\u000fAo\u0017NZ\u0002W3\u0015GW\u001aF((L";
      h[17] = "4\u0005@'+O*\rZhLN;\u0016W2jH";
      h[18] = "` \u0004#\u0017~~(\u001elj\u007fx(\u001c%sdc/\u00170";
      h[19] = "\u0017|jMl(\u001cs{\u0002\u0001,\u001coOI31\u0018s\u007fI";
      h[20] = ",4B3a\"t8AR4Fj%\u000b !~m)\u0015R$%a4\u0005j#)\u007fF";
      h[21] = ";Mq(HTpC>*u\nkTmEO\u0006i@a*\u000f\u0014yV\u0000";
      h[22] = "\u0007OX\u0018dB\u000b\tO\u0004\u0005@W\f\u007f\u001chJ[\u001dIzlAV\u000b\u000f\u0017tEJ\u00122";
      h[23] = "7h* Oowz:6.~df<<in\r3#k_8|9>.\u001f\u00007h* Oowz:6.";
      h[24] = "p\u0015z^7td\u0011#Z\u0006ka\u00018DoswlxHmg{\u00038Z}q\u001a";
      h[25] = "\u0018t\u0010\fSZ\u0012mD\fcɹ\"1\u0015\u001a\u0012FMq\u0007\n\u0004'";
      h[26] = "\u0016yV\bmr\u0012}_\u000eU\u00039\fbfU'G0\u0018\u000fi#C9\u001e";
      h[27] = "m-bqyz-1?w\u001bw'\u0000ejv\u0010l/;`#af2~ \u001b!?wp)j+\"20\u0011";
      h[28] = "44-\u0001n\u00148r:\u001d\u000f\u0006\tb\u007f\u00120A5f{\u001b6y4m-\u00021D2i<\u0006\u000f";
      h[29] = "+\u0002g\u0010[<b\u0001r\u00001~\u0010Yu\u0000@3\u007f\u0019g\u0010VR*\tt\u001aP=j\u001bd\f1";
      h[30] = "m\u0005\"jpCw_v\u007f\rEkL2\u0006<A<Mvw6\\y\rN";
      h[31] = "02zh`1(6fq]=%1lz!;#\\}*10$<gpe%Y";
      h[32] = "\u0001\bzE\u0004 \rNmYeы<\rzL\u0014,SMh\\\u0002M\u0006]{V\u0004\"FOk@epZ]q\u0019Xv^Lu'";
      h[33] = "kK\u0013BoR-A\u0003FROW\u0010\u0007I#\u00028P\u0015Y5cm@\u0006S3\f-R\u0016ER";
      h[34] = "0Z`c\u001dC<\u001cw\u007f|T`\u0000m\u007f\u0011ck\bop|\u0014g\u000e{`\u0013Tu\u001em\u0001AHg\u00044<GLv\u0000\n";
      h[35] = "4\u007f13Wx.%e&*x6=\u001b2Zd_y9&\u0016s8%16T\u0018";
      h[36] = "l\u0014\u007fj\u001eI,\u0006o|\u007fH1\u0004qr\u0003&l\u0014\u007fj\u001eI,\u0006o|\u007f\u0018=\u0011p\"\u0000^?\u0014s\u001bEL=\u000fut\u0005^-\u0019\u0014";
      h[37] = "\u00193\u0010b\u0017\u0006\u0015u\u0007~v\n_A\u001cm\u0013\u001a$6\u0010k\u0007\nKv\u0002{\u0011k\u001bh\u0003<\u001d\fG`\u0013~v";
      h[38] = "zQ8\u0019p\u00106Q/G\tҠJW}\u001ck\u001f'[;\u000bw~";
      h[39] = "}\u007f}\u0000[\u000e1\u007fj^\"ΨMt<\u0015M\u0019#8<\u0002\u0013";
      h[40] = "\u0015w\u00065q|\u0005jDi\u000b%\u0012e{5`q\u001ax@>du\u000f\t\u0010'v \u00049\u0000:4|~";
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
               var12 = n(967871494474569L, 0L);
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
               var23 = n(967871494474569L, 0L);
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
               var23 = n(967871494474569L, 0L);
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
         if (var8 != 243 && var8 != 196 && var8 != 'r' && var8 != 220) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AE4C69" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
