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
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_975617 extends Command {
   private static final long b = C_D10D50.a(-5017487922346106228L, -1297668197707554736L, MethodHandles.lookup().lookupClass()).a(272134683056839L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[46];
   private static final String[] i = new String[46];

   public C_975617() {
      long var1 = b ^ 112389491835669L;
      short var10001 = 20147;
      long var10002 = 131526817984315127L ^ var1;
      short var3 = 3695;
      long var10003 = 8499438411272601129L ^ var1;
      super("travel", "Tells baritone to go to one of your waypoints");
   }

   @CommandExecutor
   @CommandExecutor$Argument({"waypoint"})
   public String µ(Waypoint param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_975617.b J
      // 003: ldc2_w 135873564017805
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 166875746699718199
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 166982593842230604
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: aload 4
      // 021: ifnull 059
      // 024: ldc2_w 167308819448652096
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02d: ifnull 065
      // 030: goto 040
      // 033: ldc2_w 166635600685012054
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: ldc2_w 166982593842230604
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 049: goto 059
      // 04c: ldc2_w 166635600685012054
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ldc2_w 170407947002399305
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 062: ifnonnull 08f
      // 065: new org/rusherhack/core/command/exceptions/ValidationException
      // 068: dup
      // 069: sipush 20227
      // 06c: ldc2_w 2103504893320018142
      // 06f: lload 2
      // 070: lxor
      // 071: pop2
      // 072: pop
      // 073: ldc "You must be in-game to use this command."
      // 075: ldc2_w 170213127983734205
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/String
      // 07e: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 081: athrow
      // 082: ldc2_w 166635600685012054
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ldc2_w 170015572848036303
      // 092: lload 2
      // 093: invokedynamic Ä (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_975617.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w 170116373002041158
      // 09b: lload 2
      // 09c: invokedynamic G (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_975617.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 7
      // 0a3: aload 1
      // 0a4: dup
      // 0a5: ldc2_w 167474595574545476
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getPos ()Lnet/minecraft/class_243;
      // 0ae: astore 0
      // 0af: ldc2_w 170244632537372820
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0b8: astore 5
      // 0ba: ldc2_w 170549906459838070
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0c3: ldc2_w 167719234725552098
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic org/rusherhack/client/api/utils/objects/Dimension.OVERWORLD Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0cc: ldc2_w 167343419226072161
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0d5: aload 4
      // 0d7: ifnull 16a
      // 0da: ifeq 13e
      // 0dd: goto 0ed
      // 0e0: ldc2_w 166635600685012054
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: aload 5
      // 0ef: ldc2_w 166770055251778559
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/client/api/utils/objects/Dimension.NETHER Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0f8: ldc2_w 167343419226072161
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 101: aload 4
      // 103: ifnull 16a
      // 106: goto 116
      // 109: ldc2_w 166635600685012054
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: ifeq 13e
      // 119: goto 129
      // 11c: ldc2_w 166635600685012054
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: aload 0
      // 12a: ldc2_w 0.125
      // 12d: dup2
      // 12e: dup2_x2
      // 12f: ldc2_w 171124023037196651
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokevirtual net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 138: astore 0
      // 139: aload 4
      // 13b: ifnonnull 1b9
      // 13e: aload 1
      // 13f: ldc2_w 170549906459838070
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 148: ldc2_w 166770055251778559
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getstatic org/rusherhack/client/api/utils/objects/Dimension.NETHER Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 151: ldc2_w 167343419226072161
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 15a: goto 16a
      // 15d: ldc2_w 166635600685012054
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: aload 4
      // 16c: ifnull 1a6
      // 16f: ifeq 1b9
      // 172: goto 182
      // 175: ldc2_w 166635600685012054
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: aload 5
      // 184: ldc2_w 167719234725552098
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: getstatic org/rusherhack/client/api/utils/objects/Dimension.OVERWORLD Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 18d: ldc2_w 167343419226072161
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 196: goto 1a6
      // 199: ldc2_w 166635600685012054
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast net/minecraft/class_151
      // 1a2: invokestatic org/rusherhack/client/impl/C_975617.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a5: athrow
      // 1a6: ifeq 1b9
      // 1a9: aload 0
      // 1aa: ldc2_w 8.0
      // 1ad: dup2
      // 1ae: dup2_x2
      // 1af: ldc2_w 171124023037196651
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: invokevirtual net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 1b8: astore 0
      // 1b9: new baritone/api/pathing/goals/GoalBlock
      // 1bc: dup
      // 1bd: aload 0
      // 1be: ldc2_w 170323868931592985
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: getfield net/minecraft/class_243.field_1352 D
      // 1c7: d2i
      // 1c8: aload 0
      // 1c9: ldc2_w 167541873852612475
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getfield net/minecraft/class_243.field_1351 D
      // 1d2: d2i
      // 1d3: aload 0
      // 1d4: ldc2_w 166834549853100616
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getfield net/minecraft/class_243.field_1350 D
      // 1dd: d2i
      // 1de: invokespecial baritone/api/pathing/goals/GoalBlock.<init> (III)V
      // 1e1: astore 0
      // 1e2: sipush 12693
      // 1e5: ldc2_w 525688046787348042
      // 1e8: lload 2
      // 1e9: lxor
      // 1ea: pop2
      // 1eb: pop
      // 1ec: ldc "Commanding baritone to travel to \"%s\"."
      // 1ee: aload 7
      // 1f0: ldc2_w 167657163777449259
      // 1f3: lload 2
      // 1f4: invokedynamic G (Ljava/lang/Object;JJ)Lbaritone/api/process/ICustomGoalProcess; bsm=org/rusherhack/client/impl/C_975617.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 0
      // 1fa: ldc2_w 170457833933607556
      // 1fd: lload 2
      // 1fe: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_975617.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ldc2_w 166999373799366634
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: checkcast java/lang/String
      // 20c: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 20f: bipush 2
      // 210: bipush 3
      // 211: ixor
      // 212: dup
      // 213: dup
      // 214: pop2
      // 215: anewarray 206
      // 218: bipush 1
      // 219: dup
      // 21a: pop2
      // 21b: dup
      // 21c: bipush 3
      // 21d: bipush 3
      // 21e: ixor
      // 21f: bipush 1
      // 220: dup
      // 221: pop2
      // 222: aload 1
      // 223: ldc2_w 167265831700323729
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 22c: aastore
      // 22d: ldc2_w 167550576190012174
      // 230: lload 2
      // 231: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_975617.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: areturn
   }

   static {
      d();
      long var0 = b ^ 16320404026213L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u001fsã%ý\u001c\u0014\u0085\u00959fWæ\u0088\näDñ½5Ö\u000bÇûÒ\u0019Ê\u001d¿D´9>\u0018\u0098UCshÊâ\u000ef,\"~ü\u0087\u00adÃ&C\u008b\r\b}1}+Pì|g¡6Çã\u0016Dëë\u0080',ðM^<ã\u0000\u0010ü\u0013¾\u009cQ(·(Ò\u008a*\u0087*0>ò";
      int var8 = "\u001fsã%ý\u001c\u0014\u0085\u00959fWæ\u0088\näDñ½5Ö\u000bÇûÒ\u0019Ê\u001d¿D´9>\u0018\u0098UCshÊâ\u000ef,\"~ü\u0087\u00adÃ&C\u008b\r\b}1}+Pì|g¡6Çã\u0016Dëë\u0080',ðM^<ã\u0000\u0010ü\u0013¾\u009cQ(·(Ò\u008a*\u0087*0>ò"
         .length();
      char var5 = 'P';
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
                     d = new String[4];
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

                  var6 = "Åd¹ÎéÆgD£äfºîu/5ñ£rQ*xjA\u0010eì\u0090´[F8ò®)äµ\u009aÍ~\u009b\u001aiúC)'Æü\u0084\u0012cü½æRïú\u0013?ñò\u0093\u001aP«°9¡ÉG\u009b\\\u008a\u009c0\u00ad\u0090À¸\u008d\u0083<\u008bÚ\u0090ó\u008bT1I\u00ad\u000bk¥\bÍ\u000b-#ûR?-\u0082Jª3\u0016`c\u0012Í(\u0013\u0082d«ä8ÈÆÿ¥½\u009b\u001d\u0006UªÖ(\u009f\u00ad\u00966\u0096x\u00829\u0006by</";
                  var8 = "Åd¹ÎéÆgD£äfºîu/5ñ£rQ*xjA\u0010eì\u0090´[F8ò®)äµ\u009aÍ~\u009b\u001aiúC)'Æü\u0084\u0012cü½æRïú\u0013?ñò\u0093\u001aP«°9¡ÉG\u009b\\\u008a\u009c0\u00ad\u0090À¸\u008d\u0083<\u008bÚ\u0090ó\u008bT1I\u00ad\u000bk¥\bÍ\u000b-#ûR?-\u0082Jª3\u0016`c\u0012Í(\u0013\u0082d«ä8ÈÆÿ¥½\u009b\u001d\u0006UªÖ(\u009f\u00ad\u00966\u0096x\u00829\u0006by</"
                     .length();
                  var5 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30087;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_975617", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_975617" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 20;
               case 1 -> 23;
               case 2 -> 41;
               case 3 -> 17;
               case 4 -> 31;
               case 5 -> 28;
               case 6 -> 7;
               case 7 -> 3;
               case 8 -> 8;
               case 9 -> 48;
               case 10 -> 30;
               case 11 -> 59;
               case 12 -> 16;
               case 13 -> 45;
               case 14 -> 21;
               case 15 -> 35;
               case 16 -> 51;
               case 17 -> 36;
               case 18 -> 22;
               case 19 -> 43;
               case 20 -> 10;
               case 21 -> 53;
               case 22 -> 4;
               case 23 -> 38;
               case 24 -> 47;
               case 25 -> 55;
               case 26 -> 34;
               case 27 -> 58;
               case 28 -> 5;
               case 29 -> 33;
               case 30 -> 14;
               case 31 -> 46;
               case 32 -> 57;
               case 33 -> 32;
               case 34 -> 24;
               case 35 -> 11;
               case 36 -> 12;
               case 37 -> 15;
               case 38 -> 27;
               case 39 -> 9;
               case 40 -> 52;
               case 41 -> 18;
               case 42 -> 54;
               case 43 -> 44;
               case 44 -> 1;
               case 45 -> 29;
               case 46 -> 0;
               case 47 -> 60;
               case 48 -> 19;
               case 49 -> 37;
               case 50 -> 2;
               case 51 -> 13;
               case 52 -> 26;
               case 53 -> 40;
               case 54 -> 62;
               case 55 -> 63;
               case 56 -> 25;
               case 57 -> 6;
               case 58 -> 56;
               case 59 -> 39;
               case 60 -> 50;
               case 61 -> 61;
               case 62 -> 49;
               default -> 42;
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
      h[0] = "@>M\u0012P\u0011@>ZN\\\u001eZuZP\\\u000b]\u0004\u000b\b\u000e";
      h[1] = double.class;
      i[1] = "java/lang/Double";
      h[2] = "02\\g\u000eF<6\u0000o\n@|\u0011O|\u0013]==KO*`";
      h[3] = "j\u0006\u00001\u0003\u000ff\u0002\\9\u0007\t&.09\u0005\t|\b\u001c='\u0012g\u0011\u001b<\u0012\u0012";
      h[4] = "RXk,xO^\\7$|I\u001ep[$~IDVw ";
      h[5] = "l\u0007T\u0015\u0018{p\u001dVI\u0002o`\u001e\u001dX\u0006gf\u001bG\u0015\u000b~j[A^\u0004jf\u0007\u001di\u000f`g\u0010Ax\u0005`w\u0010KO";
      h[6] = "\u0019gsb$L\u0012hb-YT\u0001okd";
      h[7] = "k6ZY{Aw,X\u0005aUg/\u0013\u0014e]a*IYhDmjH\u0003`XwjR\u0015cQg0NYM]i!S\u0004`[j";
      h[8] = "\"\u0016jS(V\"\u0016}\u000f$Y8]}\u0011$L?,-Lu";
      h[9] = "\fUT\u001b\u001e\b\fUCG\u0012\u0007\u0016\u001eCY\u0012\u0012\u0011o\u0017\u0001E";
      h[10] = "q\u00039^e\u001c}\u0007eVa\u001a=\u00129Xr\u0016`\u0011e~R\u0006`\u0016$ZV\u001cr\u000e\u001bE~\u0010v\u00118";
      h[11] = "\u00044\u0017pB5\b0KxF3H%\u0004m^3\b2K~Y;\n&K^Y;\n";
      h[12] = void.class;
      i[12] = "java/lang/Void";
      h[13] = "sVp\u0002t2oLr^n&\u007fO9Oj.yJc\u0002g7u\ndUu3yI9[g>lK~BriKEn\\i.rP";
      h[14] = "+ ]M4\u0010+ J\u00118\u001f1kJ\u000f8\n6\u001a\u001fPa";
      h[15] = "\"\u0017+\u0016\u0007`)\u0018:Yfn\"\u0013>\u0003";
      h[16] = boolean.class;
      i[16] = "java/lang/Boolean";
      h[17] = "7\u0018/E\u0014$B8$J\u0005k#6/A\u00011W";
      h[18] = "md%,Cqq~'pYea}la]mgx6,Xirzlǟ";
      h[19] = "Y|#&v\u0016Y|4zz\u0019C74dz\fDFf=*";
      h[20] = "\u001f\u000f\u0003`qm\u0003\u0015\u0001<ky\u0013\u0016J-oq\u0015\u0013\u0010`ju\u0000\u0011JŶ";
      h[21] = "xi(ku\u0018ds*7o\ftpa&k\u0004ru;kf\u001d~5\b)h\u000fvw<";
      h[22] = "rw$LO.nm&\u0010U:~nm\u0001Q2xk7L\\+t+6\u0016T7n+,\u0000W>~q0Ln8oj/\u000e_:o";
      h[23] = "<,1\n?z+cj60},qnZ\u0002)`!1\u000bUoh{iUj!2w\tImz0r6\u00077vPn1\\5so kPU|m)5\\?k\"r\t";
      h[24] = "gU2>\t\u00184U:8p\u00113U\t<\u0017\u0000?E<<pDbY-}\u0002\u0001'NlF";
      h[25] = "_S\u000f(g|\u001a\u0016\u0018i\\a\b\u0013'.=k\f\u0015\u000e\u001e5t\u0004\u0013\u001821\u000e^\u0000A:\"?\u001bT\u0014&\\";
      h[26] = "|,\u0013\u0010m^}0L\u0017\u0003\u0017GvT\u000eq@$sR\u0014h;{1Q\u0002xX~7K\u001b\u0003";
      h[27] = "i\b\u0014DIH6\u0003CW*\\9\u001a6\\C_9\nr\u0006DU+\u0005\tYO\u00028f";
      h[28] = "[~;'\u001bxL1`\u001b\u001fsZ'oLH)\ny\u0003dIxW <*\u0013t";
      h[29] = "\u0005'I\u0007Z\u000e]/\u0002\u0011j\u0003Y8\u0016\u0007=T\u0007oNkT\u0016C%\u0014\u0006Z\u0006\b$";
      h[30] = "NvH.\u001d\u0011\u0000\"R)`V\u001c:\u007fv\tI8 \\I\tQ\u0011F\u000fh\u001aQ\n6\r+\r\u0011qvZq\u000f\\\u00169Vq\u0005-";
      h[31] = ")<\u0011,ffugU{Veu}! 3g~z\f&0\n%o\u000b>5qzd\\-V";
      h[32] = "J\u0017)L\u0019I\u0016Lm\u001b)J\u0016V\u0013HLH{\u0016._[^\u0018\u0013(EB%";
      h[33] = "\u0018J9\u0006y~@Br\u0010IsDUf\u0006\u001e$\u001b\b=jxaJH{\f6%O\u0005";
      h[34] = "\u0002N6g+\\]EatHJF]9|3'V_6\u007f3\u001d\u0006XafHMS\u0011h\u007f9\\X\u001di\u0018";
      h[35] = "$\u0007[,|\u0002x\\\u001f{L\u0001xF\u007f&7ny\u0007\u001f}&\u0004nHDA";
      h[36] = "\u001c#\u001d`]\u0004\u000blF\\Y\u000f\u001dzI\u000b\u000eUM'%#\u000f\u0004\u0010}\u001amU\b";
      h[37] = "5\r#\u0017Nt0\u000b9\u000e5yn\f8\fI\u00175\r#\u0017Nt0\u000b9\u000e5|6\n4ZL-h\u0006/e\tlw\u0004&\u0006\fjm\u001d]";
      h[38] = "Dc$=Wm\u00017q!)3\u0012pQ.R \u0018iU4@8'v}8D'\u0004\f%cQc\u00020k7Kd\u007f";
      h[39] = "M2\u0012\\EX\u00129EO&d.\u0011.|ay4\u0010t\u001eHE\u000f?\u000fAC\u0012\u001c";
      h[40] = "|Txn&\u0015jL-!\u0018\u0011\u0017^x h\nlSs.zx{_k.j\u0003vTe<\u0018";
      h[41] = "ex\f|zp:s[o\u0019M\u0015J*NC\u000bex\f|zp:s[o";
      h[42] = "\u0001/qr\u001e<\u0016`*N\u001a7\u0000v%\u0019MmP*I1L<\rqv\u007f\u00160";
      h[43] = "\b0\u00033f\u001d\u001drYg^ˬd~\u001b$,\u0018\u0007{\u001d>5c";
      h[44] = "@n\u000e&e\u001cKoM%X\u0015ERI.c\u001c\u001e1\u0011&(\n";
      h[45] = ">(\u0012\u0019\u0003Fn/O\n?\bP\u007f\b\u0016M_3z\u000e\fT$l8\r\u001aDGi>\u0017\u0003?";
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
               var12 = n(1107731398764595L, 0L);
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
               var23 = n(1107731398764595L, 0L);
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
               var23 = n(1107731398764595L, 0L);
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
         if (var8 != 'F' && var8 != 242 && var8 != 165 && var8 != 193) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 196) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_975617" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
