package org.rusherhack.core.logging;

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
import java.util.logging.Level;
import java.util.logging.LogRecord;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface ILog {
   String SEPARATOR;
   long c = C_D10D50.a(-5579011864299216138L, 6526227462341436357L, MethodHandles.lookup().lookupClass()).a(17768835352748L);
   String[] e;
   String[] f;
   Map g = new HashMap(13);
   Object[] p = new Object[33];
   String[] q = new String[33];

   default void info(String var1, Object... var2) {
      long var3 = c ^ 71526984304921L;
      long var8 = -4565678096597353848L;
      LogRecord var6 = e<"î">(Level.INFO, var1, var2, -4566611052887572802L, var3);
      long var10001 = -4565613641754858451L;
      long var10003 = -4565830011325085182L;
      String var9 = LogFormatter.INSTANCE.format(var6);
      long var10002 = -4565941718076931478L;
      this.info(var9);
   }

   void debug(String var1);

   void info(String var1);

   void warn(String var1);

   @Deprecated
   default void debug(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/ILog.c J
      // 03: ldc2_w 54532640099974
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5133634516065555653
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 5
      // 19: ifnull 94
      // 1c: iload 2
      // 1d: ifeq 84
      // 20: goto 30
      // 23: ldc2_w 5133271330140144471
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: sipush 10951
      // 33: ldc2_w 212574334647158215
      // 36: lload 3
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "--------------------------------------------------------------"
      // 3c: aload 1
      // 3d: dup_x1
      // 3e: aload 0
      // 3f: aload 1
      // 40: sipush 7931
      // 43: ldc2_w 3425338287875944952
      // 46: lload 3
      // 47: lxor
      // 48: pop2
      // 49: pop
      // 4a: ldc "--------------------------------------------------------------"
      // 4c: ldc2_w 5133837707086185438
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/String
      // 55: invokeinterface org/rusherhack/core/logging/ILog.debug (Ljava/lang/String;)V 2
      // 5a: ldc2_w 5133837707086185438
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: invokeinterface org/rusherhack/core/logging/ILog.debug (Ljava/lang/String;)V 2
      // 68: ldc2_w 5133837707086185438
      // 6b: lload 3
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/String
      // 71: invokeinterface org/rusherhack/core/logging/ILog.debug (Ljava/lang/String;)V 2
      // 76: return
      // 77: ldc2_w 5133271330140144471
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: aload 1
      // 85: aload 0
      // 86: ldc2_w 5133837707086185438
      // 89: lload 3
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.debug (Ljava/lang/String;)V 2
      // 94: return
   }

   private static LogRecord Ջ(Level var0, String var1, Object... var2) {
      long var3 = c ^ 72799758238690L;
      Object[] var6 = var2;
      LogRecord var7 = new LogRecord(var0, var1);

      label18: {
         try {
            if (var6.length <= 0) {
               break label18;
            }

            int var10 = var6.length;
            int var10002 = 5 >> 2;
            int var10004 = 5 >> 2;
            if (!(var6[var10 - var10002] instanceof Throwable)) {
               break label18;
            }
         } catch (class_151 var5) {
            long var10001 = -3865926051881431501L;
            throw a(var5);
         }

         int var12 = var2.length;
         int var10005 = 4 ^ 5;
         Throwable var11 = (Throwable)var2[var12 - (4 ^ 5)];
         long var13 = -3865595665124567513L;
         var7.setThrown(var11);
         int var9 = 3 ^ 3;
         int var14 = 1;
         var14 = var2.length;
         var10005 = 3 >> 1;
         var6 = e<"î">(var2, var9, var14 - (3 >> 1), -3865331027728302407L, var3);
      }

      e<"ã">(var7, var6, -3866111895027437961L, var3);
      return var7;
   }

   default void debug(String var1, Object... var2) {
      long var3 = c ^ 22380286682519L;
      long var8 = -6039435775628721192L;
      LogRecord var6 = e<"î">(Level.FINE, var1, var2, -6039760143599070672L, var3);
      long var10001 = -6039894712965250909L;
      long var10003 = -6040245618330114420L;
      String var9 = LogFormatter.INSTANCE.format(var6);
      long var10002 = -6039841724110657329L;
      this.debug(var9);
   }

   default void error(String var1, Object... var2) {
      long var3 = c ^ 133258444761309L;
      long var8 = 7018003635078784241L;
      LogRecord var6 = e<"î">(Level.SEVERE, var1, var2, 7017764142102470522L, var3);
      long var10001 = 7018744201566785001L;
      long var10003 = 7018527918092987334L;
      String var9 = LogFormatter.INSTANCE.format(var6);
      long var10002 = 7018599175499176381L;
      this.error(var9);
   }

   @Deprecated
   default void info(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/ILog.c J
      // 03: ldc2_w 38932979939624
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8111061633030267755
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 5
      // 19: ifnull 94
      // 1c: iload 2
      // 1d: ifeq 84
      // 20: goto 30
      // 23: ldc2_w 8111855820001998073
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: sipush 7931
      // 33: ldc2_w 3425319527665616470
      // 36: lload 3
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "--------------------------------------------------------------"
      // 3c: aload 1
      // 3d: dup_x1
      // 3e: aload 0
      // 3f: aload 1
      // 40: sipush 7931
      // 43: ldc2_w 3425319527665616470
      // 46: lload 3
      // 47: lxor
      // 48: pop2
      // 49: pop
      // 4a: ldc "--------------------------------------------------------------"
      // 4c: ldc2_w 8112080617357636187
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/String
      // 55: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 5a: ldc2_w 8112080617357636187
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 68: ldc2_w 8112080617357636187
      // 6b: lload 3
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/String
      // 71: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 76: return
      // 77: ldc2_w 8111855820001998073
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: aload 1
      // 85: aload 0
      // 86: ldc2_w 8112080617357636187
      // 89: lload 3
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 94: return
   }

   @Deprecated
   default void warn(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/ILog.c J
      // 03: ldc2_w 79444927030672
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6041529708770328621
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 5
      // 19: ifnull 94
      // 1c: iload 2
      // 1d: ifeq 84
      // 20: goto 30
      // 23: ldc2_w -6040608262461544383
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: sipush 7931
      // 33: ldc2_w 3425346917941385966
      // 36: lload 3
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "--------------------------------------------------------------"
      // 3c: aload 1
      // 3d: dup_x1
      // 3e: aload 0
      // 3f: aload 1
      // 40: sipush 7931
      // 43: ldc2_w 3425346917941385966
      // 46: lload 3
      // 47: lxor
      // 48: pop2
      // 49: pop
      // 4a: ldc "--------------------------------------------------------------"
      // 4c: ldc2_w -6041856484521003688
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/String
      // 55: invokeinterface org/rusherhack/core/logging/ILog.warn (Ljava/lang/String;)V 2
      // 5a: ldc2_w -6041856484521003688
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: invokeinterface org/rusherhack/core/logging/ILog.warn (Ljava/lang/String;)V 2
      // 68: ldc2_w -6041856484521003688
      // 6b: lload 3
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/String
      // 71: invokeinterface org/rusherhack/core/logging/ILog.warn (Ljava/lang/String;)V 2
      // 76: return
      // 77: ldc2_w -6040608262461544383
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: aload 1
      // 85: aload 0
      // 86: ldc2_w -6041856484521003688
      // 89: lload 3
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.warn (Ljava/lang/String;)V 2
      // 94: return
   }

   @Deprecated
   default void error(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/ILog.c J
      // 03: ldc2_w 10425618321109
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4076481660824644458
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 5
      // 19: ifnull 94
      // 1c: iload 2
      // 1d: ifeq 84
      // 20: goto 30
      // 23: ldc2_w -4076263505205804284
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: sipush 7931
      // 33: ldc2_w 3425277675839779243
      // 36: lload 3
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "--------------------------------------------------------------"
      // 3c: aload 1
      // 3d: dup_x1
      // 3e: aload 0
      // 3f: aload 1
      // 40: sipush 7931
      // 43: ldc2_w 3425277675839779243
      // 46: lload 3
      // 47: lxor
      // 48: pop2
      // 49: pop
      // 4a: ldc "--------------------------------------------------------------"
      // 4c: ldc2_w -4075930791467548747
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/String
      // 55: invokeinterface org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V 2
      // 5a: ldc2_w -4075930791467548747
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: invokeinterface org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V 2
      // 68: ldc2_w -4075930791467548747
      // 6b: lload 3
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/String
      // 71: invokeinterface org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V 2
      // 76: return
      // 77: ldc2_w -4076263505205804284
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/core/logging/ILog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: aload 1
      // 85: aload 0
      // 86: ldc2_w -4075930791467548747
      // 89: lload 3
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V 2
      // 94: return
   }

   default void warn(String var1, Object... var2) {
      long var3 = c ^ 1258908688976L;
      long var8 = 3163811898665800824L;
      LogRecord var6 = e<"î">(Level.WARNING, var1, var2, 3164169449489077751L, var3);
      long var10001 = 3164604186603407204L;
      long var10003 = 3164809955959464267L;
      String var9 = LogFormatter.INSTANCE.format(var6);
      long var10002 = 3163579649084469912L;
      this.warn(var9);
   }

   void error(String var1);

   static {
      c();
      long var0 = c ^ 35073199100882L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u0018Á¨\u0019~Ä¨\u0087eïâ8cO5\u00adJ\u00ad=\u0014oJ§6[*Gûô\u008aÇû>\u0018°F!}?á\u0083¶¤\u009fñºË@Ë»£S\u0097y]\u009d\u0087ñoÉbÎ§¹9\u0003\u0006Ò¯\u007flä\u00156ÈÌëXâ~Oòø\u0080Z\u0090 \u0004|ùÏ²\u000fë«\n\u0005ÊipåÐ%ñhSüy=(5¢ý\u0007¶òx\u001d VÍ\f´,\u0092:¼_±F\u0013Ï2 ya/½*\u0097ÐÌE\u008e\t3±\u007f%ûé(WÚ³¶v\u008c\u0000V0Þ\u0080>£\u009a¦\u0012P±ÇW\u0088³¦hìí\u001dùrB9è®\u0018-QÖÈ\tuÑaLÃ&=\u009f³l\u0000\"O¡}Îg\u0003hbJ\u0014D\u009d\u001b3\u0001`Þ\u009eÎ\u001c²\u008aFï\\wç\rÑù±\u0019\u007f«ªaÜ(µÉ\u0016ëÄ³jæUo\u0096ÒÞÄ(öX\u0092\u0012Ï0Oùe\u0093\u0080\u0094ñ$RD\u000e£ºW\u0086\u0096\u00848æ\u0013<SeÄ±\u0003¶\tÞ½\u0082(0\u00ad*ýÞ¸ Ü_÷l\u001eÑ\u009cg\u0095\u0083×²X";
      int var8 = "\u0018Á¨\u0019~Ä¨\u0087eïâ8cO5\u00adJ\u00ad=\u0014oJ§6[*Gûô\u008aÇû>\u0018°F!}?á\u0083¶¤\u009fñºË@Ë»£S\u0097y]\u009d\u0087ñoÉbÎ§¹9\u0003\u0006Ò¯\u007flä\u00156ÈÌëXâ~Oòø\u0080Z\u0090 \u0004|ùÏ²\u000fë«\n\u0005ÊipåÐ%ñhSüy=(5¢ý\u0007¶òx\u001d VÍ\f´,\u0092:¼_±F\u0013Ï2 ya/½*\u0097ÐÌE\u008e\t3±\u007f%ûé(WÚ³¶v\u008c\u0000V0Þ\u0080>£\u009a¦\u0012P±ÇW\u0088³¦hìí\u001dùrB9è®\u0018-QÖÈ\tuÑaLÃ&=\u009f³l\u0000\"O¡}Îg\u0003hbJ\u0014D\u009d\u001b3\u0001`Þ\u009eÎ\u001c²\u008aFï\\wç\rÑù±\u0019\u007f«ªaÜ(µÉ\u0016ëÄ³jæUo\u0096ÒÞÄ(öX\u0092\u0012Ï0Oùe\u0093\u0080\u0094ñ$RD\u000e£ºW\u0086\u0096\u00848æ\u0013<SeÄ±\u0003¶\tÞ½\u0082(0\u00ad*ýÞ¸ Ü_÷l\u001eÑ\u009cg\u0095\u0083×²X"
         .length();
      char var5 = 'h';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            e = var9;
            f = new String[3];
            short var12 = 5565;
            long var14 = 5778347654714025960L ^ var0;
            SEPARATOR = "--------------------------------------------------------------";
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10296;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/logging/ILog", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("org/rusherhack/core/logging/ILog" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 25;
               case 2 -> 62;
               case 3 -> 16;
               case 4 -> 23;
               case 5 -> 6;
               case 6 -> 0;
               case 7 -> 18;
               case 8 -> 46;
               case 9 -> 8;
               case 10 -> 47;
               case 11 -> 40;
               case 12 -> 57;
               case 13 -> 51;
               case 14 -> 28;
               case 15 -> 45;
               case 16 -> 10;
               case 17 -> 54;
               case 18 -> 42;
               case 19 -> 4;
               case 20 -> 38;
               case 21 -> 49;
               case 22 -> 61;
               case 23 -> 32;
               case 24 -> 2;
               case 25 -> 20;
               case 26 -> 22;
               case 27 -> 60;
               case 28 -> 34;
               case 29 -> 1;
               case 30 -> 43;
               case 31 -> 19;
               case 32 -> 29;
               case 33 -> 9;
               case 34 -> 35;
               case 35 -> 11;
               case 36 -> 41;
               case 37 -> 48;
               case 38 -> 17;
               case 39 -> 24;
               case 40 -> 27;
               case 41 -> 44;
               case 42 -> 63;
               case 43 -> 37;
               case 44 -> 15;
               case 45 -> 21;
               case 46 -> 59;
               case 47 -> 58;
               case 48 -> 14;
               case 49 -> 56;
               case 50 -> 50;
               case 51 -> 7;
               case 52 -> 55;
               case 53 -> 33;
               case 54 -> 26;
               case 55 -> 39;
               case 56 -> 30;
               case 57 -> 36;
               case 58 -> 52;
               case 59 -> 12;
               case 60 -> 5;
               case 61 -> 53;
               case 62 -> 31;
               default -> 13;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      p[0] = "Jb\u0002=g)Vx\u0000a}=F{Kpz.@>\t|r;L~\u0002=Y3BV\nax=Qd\u0000a";
      p[1] = "mgs\u000e\u0015`soiAWz`al\u0001\\;Kib=^vhta";
      p[2] = "T\r \u0007H$_\u00021H5<L\u00058\u0001";
      p[3] = "AU\u001969`]O\u001bj#tMLP{$gK\t\u0012w,rGI\u00196\u0002YA@";
      p[4] = "KWf-[sU_|b\u0019iFQy\"\u0012(mSf)\u0019";
      p[5] = "6RzJu~CrqEd1\"|zN`kV";
      p[6] = void.class;
      q[6] = "java/lang/Void";
      p[7] = "yg\u007fjF7ygh6J8c,h(J-d]:q\u001a";
      p[8] = "\u0017R;?N)\u000bH9cT=\u001bKrrS.\u001d\u000e0~[;\u0011N;?p3\u001fG9c";
      p[9] = "`an$eM\u0015Ae+t\u0002hYv,}K\u0000";
      p[10] = "3!-:2xF\u0001&5#7'\u000f->'mS";
      p[11] = "\u007f4zXJ%a<`\u0017%\"g4uJ";
      p[12] = "\u0007_,ZHer\u007f'UY*\u0013q,^]pg";
      p[13] = int.class;
      q[13] = "java/lang/Integer";
      p[14] = "|t'g\u0014&\tT,h\u0005ihZ'c\u00013\u001c";
      p[15] = "\u000f\\j5sB\u0004S{z\tF\u0017Rk5?B\u0000";
      p[16] = "snAg\u0003%xaP(b+sjTr";
      p[17] = "\u0001t\u0006gZ7\u0002u\u0003?`/;v\u0003\u007f\u0007>F5]~QF\u0006rAc\u0018;E,@5`";
      p[18] = "8;?\u0004XH;::\\bXdjdg[F2~g\\\u000e^~|\u0003[\f];<8\u0017\u0005X;\u0004";
      p[19] = "'NQ!o|i^\\\u001ehraAHb\u0006,*N\u001ad=~~T@\u001e?j+^E%jrg\\!";
      p[20] = "^\u0007WoS6]\u0006R7i*\u001eB\fvi~\u001b\b\u0011hR+\u0003D\u0013\fU)\u0000\u0001S7\u0019 \u0005\u0001k";
      p[21] = "\u001f\u0000_\u001f$\u001e^N\u000f\u0005K4b~s}pEOR[\u00161\u000b\u001fH";
      p[22] = "zW2KW\t4G?t\u007f&\u001da\u000b2u-F\u0001(\u0004\u0001\t/O8\t";
      p[23] = "O6\u0016\ffE\u001db\fV\u001c\u0005\u001b{$^f\u0017\u0013j\u0000Zf\u0005v6\u0006\\n\u001d\u001f8\rL$~Ji\u0018\u000e$E\u0006`\u001d\u000e\u001c";
      p[24] = "\u00066f\u001aQ\u0006\u00057cBkԴ<2j\u0012\t\u0018Ws$B\u0013w\u0005vj\u0003\u000fLPn&\u0001kFFb(\u001a\u0002HMrbyRFV2 B\u0000\u0012LhZ";
      p[25] = "\b2kN~S\u000b3n\u0016DN_g*BD\u001bM=-I\u007fNUq/-xLV4o\u00164ES4W";
      p[26] = "]T\u0001Ym\"\u0019\u001fPNR6\u0005^\u0010p<\u0007\u000b@\u000eZRl\u0018M\u0013T;b\u0013]Y7c0\u001bL\nV(!R\u001ba\u0006?$\bM\u0000M.m_&PM9/\u0001O^F)eb";
      p[27] = "`u%^0<!;uD_\f\u0016\u001b\u0003f\u0012W`u%^0<!;uD";
      p[28] = "/d\"BW\n~~z\u0001,Ѩ\u0012'%\u001dV\u0012s$ \u0000\u001cq";
      p[29] = "\u000b[\u0019K3\u000fJ\u0015IQ\\;y14h\u001a+0PBB>\u000b[\u0011\f\u0012$";
      p[30] = "w=\t\u001cin%i\u0013F\u0013.#p?Gi21jcNvlrq\u0019_+m \f_Iwlv7\u0013@rlN";
      p[31] = "\u0013Z\u001b}4\u0007R\u0014Kg[\"i,=\u001f`\\C\b\u001ft!\u0012\u0013\u0012";
      p[32] = "a\u0002Z\u001d86b\u0003_E\u000282G\u0000~;8kG\u0002En 'EfBl#b\u0005]\u000ee&b=";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = n(1163540407594487L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1163540407594487L, 0L);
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
                     p[var4] = var19;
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
               var23 = n(1163540407594487L, 0L);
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
         if (var8 != 252 && var8 != 249 && var8 != 'i' && var8 != 'm') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/logging/ILog" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
