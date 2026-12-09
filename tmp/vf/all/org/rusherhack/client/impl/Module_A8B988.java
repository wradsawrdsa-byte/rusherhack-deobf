package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_A8B988 extends Module {
   private final NumberSetting<Integer> ϯ;
   public static final File Ő;
   private final AtomicBoolean ă;
   private final Timer Ի;
   private final BooleanSetting ƪ;
   private static final long a = C_D10D50.a(9110841953834867764L, -5518406421876854753L, MethodHandles.lookup().lookupClass()).a(193718617750769L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[65];
   private static final String[] i = new String[65];

   @Subscribe
   private void ǥ(EventRusherHack$Unload var1) {
   }

   static {
      long var14 = a ^ 123499690267906L;
      b();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[8];
      int var10 = 0;
      String var9 = "\u000bÙv\u0089j\u0016öMl(Ç-Dþ¢\u0012w\u008eÐïssaC\u0012Ç¥\u00846>\u0090ÝPÔe:);¥\u001frux\u0010kieK\u0095·b¯é\u0099öûJïìüõì\u001bK09½çkÏ!|\u0006\u000e,Û\u0013Ù|¸Wôáð\u0093*24\u000e¡\u0083ì;\u008d\u001e·*ö.aéIÇM½\u0011\u001c£ÐOû·\u009b\u0010ÖN\u0002v\r\u008a3ã\u008f\u0087\u001c\u0097ë¨ÔV\u0010räH^×B\u0088{eðYIËE\u0093Ä\u0018pàï\u008d¤^f¤Ø\u007f¬\u009e\u000e\u0005\u001fÅ  N\u001e\u008a\u009a\"L\u0010ö/9\u0096\u001bì\u0083\u0015ªrÇ\u0007ãÁ, ";
      int var11 = "\u000bÙv\u0089j\u0016öMl(Ç-Dþ¢\u0012w\u008eÐïssaC\u0012Ç¥\u00846>\u0090ÝPÔe:);¥\u001frux\u0010kieK\u0095·b¯é\u0099öûJïìüõì\u001bK09½çkÏ!|\u0006\u000e,Û\u0013Ù|¸Wôáð\u0093*24\u000e¡\u0083ì;\u008d\u001e·*ö.aéIÇM½\u0011\u001c£ÐOû·\u009b\u0010ÖN\u0002v\r\u008a3ã\u008f\u0087\u001c\u0097ë¨ÔV\u0010räH^×B\u0088{eðYIËE\u0093Ä\u0018pàï\u008d¤^f¤Ø\u007f¬\u009e\u000e\u0005\u001fÅ  N\u001e\u008a\u009a\"L\u0010ö/9\u0096\u001bì\u0083\u0015ªrÇ\u0007ãÁ, "
         .length();
      char var8 = '@';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var26;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1061185262251884071L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     Ő = c<"H">(
                        c<"H">(
                           c<"Õ">(5667296457890699504L, var14),
                           c<"Õ">(b<"t">(30290, 2524315698848125106L ^ var14), 5667283259646282314L, var14),
                           5667456076775840465L,
                           var14
                        ),
                        5666135562201022274L,
                        var14
                     );
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var26;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "Ú\u0013ZW\u00830\u0082a9ÍkQäe\u008d$Ê\u0085Í\u001e\u008cá\u008aï\u0081¾\u0089@Aw;\u009fÝ)öÒ\u00862{Ù ß\nñ\u0002olXªÅ\"Í÷X\u0087ÚÆ\u0010.\u00147\u0012Ë\u0018R9\u0085\u001f\u009f\"#Ø¿";
                  var11 = "Ú\u0013ZW\u00830\u0082a9ÍkQäe\u008d$Ê\u0085Í\u001e\u008cá\u008aï\u0081¾\u0089@Aw;\u009fÝ)öÒ\u00862{Ù ß\nñ\u0002olXªÅ\"Í÷X\u0087ÚÆ\u0010.\u00147\u0012Ë\u0018R9\u0085\u001f\u009f\"#Ø¿"
                     .length();
                  var8 = '(';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void ɟ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8B988.a J
      // 003: ldc2_w 2638022221486
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4247443789905214731
      // 00b: lload 2
      // 00c: invokedynamic Õ (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -4248795684827534296
      // 01b: lload 2
      // 01c: invokedynamic ó (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -4247511290844289351
      // 024: lload 2
      // 025: invokedynamic H (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -4246948979517233651
      // 030: lload 2
      // 031: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 4
      // 038: ifnull 09e
      // 03b: ifeq 15b
      // 03e: goto 04b
      // 041: ldc2_w -4248263214623347313
      // 044: lload 2
      // 045: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w -4249109742213340971
      // 04f: lload 2
      // 050: invokedynamic ó (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -4248188576798028676
      // 058: lload 2
      // 059: invokedynamic á (JJ)Ljava/util/concurrent/TimeUnit; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 1
      // 05f: ldc2_w -4248930903649907772
      // 062: lload 2
      // 063: invokedynamic ó (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w -4247511290844289351
      // 06b: lload 2
      // 06c: invokedynamic H (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: checkcast java/lang/Integer
      // 074: ldc2_w -4247148047498282284
      // 077: lload 2
      // 078: invokedynamic H (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: i2l
      // 07e: ldc2_w -4247011958389480880
      // 081: lload 2
      // 082: invokedynamic H (Ljava/lang/Object;JJJ)J bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: l2d
      // 088: ldc2_w -4247262132075911294
      // 08b: lload 2
      // 08c: invokedynamic H (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: goto 09e
      // 094: ldc2_w -4248263214623347313
      // 097: lload 2
      // 098: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 4
      // 0a0: ifnull 0e5
      // 0a3: ifeq 15b
      // 0a6: goto 0b3
      // 0a9: ldc2_w -4248263214623347313
      // 0ac: lload 2
      // 0ad: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 1
      // 0b4: ldc2_w -4248129277100231269
      // 0b7: lload 2
      // 0b8: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/concurrent/atomic/AtomicBoolean; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 4
      // 0bf: ifnull 14c
      // 0c2: goto 0cf
      // 0c5: ldc2_w -4248263214623347313
      // 0c8: lload 2
      // 0c9: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ldc2_w -4247564677950965885
      // 0d2: lload 2
      // 0d3: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: goto 0e5
      // 0db: ldc2_w -4248263214623347313
      // 0de: lload 2
      // 0df: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: ifne 15b
      // 0e8: aload 1
      // 0e9: dup
      // 0ea: dup_x1
      // 0eb: ldc2_w -4248129277100231269
      // 0ee: lload 2
      // 0ef: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/concurrent/atomic/AtomicBoolean; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: bipush 3
      // 0f5: bipush 5
      // 0f6: iand
      // 0f7: dup
      // 0f8: dup
      // 0f9: pop2
      // 0fa: ldc2_w -4247951344996028878
      // 0fd: lload 2
      // 0fe: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w -4248088681994171328
      // 106: lload 2
      // 107: invokedynamic á (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w -4247058644013239003
      // 10f: lload 2
      // 110: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: bipush 4
      // 116: bipush 5
      // 117: ixor
      // 118: dup
      // 119: dup
      // 11a: pop2
      // 11b: ldc2_w -4245669051215456169
      // 11e: lload 2
      // 11f: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -4249109742213340971
      // 127: lload 2
      // 128: invokedynamic ó (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w -4248966051422452343
      // 130: lload 2
      // 131: invokedynamic H (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w -4248129277100231269
      // 139: lload 2
      // 13a: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/concurrent/atomic/AtomicBoolean; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: goto 14c
      // 142: ldc2_w -4248263214623347313
      // 145: lload 2
      // 146: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: bipush 3
      // 14d: bipush 4
      // 14e: iand
      // 14f: bipush 1
      // 150: dup
      // 151: pop2
      // 152: ldc2_w -4247951344996028878
      // 155: lload 2
      // 156: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_A8B988.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: return
   }

   @Override
   public AbstractCommand createCommand() {
      long var1 = a ^ 3880964004314L;
      C_63D051 var3 = new C_63D051(this, this);
      C_2C10F0 var5 = new C_2C10F0(
         this,
         c<"Õ">(b<"t">(26305, 786277588682591480L ^ var1), 4791354791243286162L, var1),
         c<"Õ">(b<"t">(11792, 4468380461499515948L ^ var1), 4790367663286586604L, var1)
      );
      c<"H">(var3, var5, 4789977333603534888L, var1);
      return var3;
   }

   public Module_A8B988() {
      long var1 = a ^ 58217776168316L;
      b<"t">(14817, 2266609490873497464L ^ var1);
      super("Config", C_B3684F.ȭ(b<"t">(18276, 1018061479955810808L ^ var1)), c<"á">(7411717451967344153L, var1));
      String var10007 = c<"Õ">(b<"t">(10061, 1022684730205415894L ^ var1), 7412073376695593034L, var1);
      int var10010 = 3 >> 1;
      this.ƪ = new BooleanSetting(var10007, c<"Õ">((boolean)(3 >> 1), 7410936519233385425L, var1));
      String var10006 = c<"Õ">(b<"t">(3225, 6150864314675266049L ^ var1), 7410805924921156148L, var1);
      var10007 = c<"Õ">(b<"t">(20781, 7788362552207957936L ^ var1), 7412073376695593034L, var1);
      int var12 = 1;
      Integer var10008 = c<"Õ">(5, 7412566939531519466L, var1);
      int var10011 = 5 >> 2;
      Integer var10009 = c<"Õ">(5 >> 2, 7412566939531519466L, var1);
      var12 = (int)f;
      boolean var10012 = true;
      this.ϯ = c<"H">(new NumberSetting<>(var10006, var10007, var10008, var10009, c<"Õ">(var12, 7412566939531519466L, var1)), 7411620523695952470L, var1);
      this.Ի = new Timer();
      int var10004 = 3 ^ 3;
      boolean var10 = true;
      this.ă = new AtomicBoolean((boolean)var10004);
      BooleanSetting var10000 = c<"ó">(this, 7411526687656693754L, var1);
      int var10003 = 3 & 5;
      Setting[] var10001 = new Setting[3 & 5];
      int var4 = 1;
      var4 = 3 ^ 3;
      boolean var10005 = true;
      var10001[var4] = c<"ó">(this, 7411505852340381718L, var1);
      c<"H">(var10000, var10001, 7412618036466503284L, var1);
      var4 = 2 ^ 3;
      var10001 = new Setting[2 ^ 3];
      int var7 = 1;
      var7 = 3 & 4;
      var10005 = true;
      var10001[var7] = c<"ó">(this, 7411526687656693754L, var1);
      c<"H">(this, var10001, 7411349573856839276L, var1);
      c<"H">(c<"H">(c<"H">(c<"á">(7411226572048297874L, var1), 7412181985510561527L, var1), 7412705381676532246L, var1), this, 7411767924082628289L, var1);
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26698;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_A8B988", var10);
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_A8B988" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 39;
               case 2 -> 52;
               case 3 -> 6;
               case 4 -> 43;
               case 5 -> 20;
               case 6 -> 44;
               case 7 -> 50;
               case 8 -> 29;
               case 9 -> 49;
               case 10 -> 22;
               case 11 -> 41;
               case 12 -> 30;
               case 13 -> 38;
               case 14 -> 33;
               case 15 -> 55;
               case 16 -> 19;
               case 17 -> 36;
               case 18 -> 58;
               case 19 -> 63;
               case 20 -> 10;
               case 21 -> 1;
               case 22 -> 62;
               case 23 -> 3;
               case 24 -> 9;
               case 25 -> 11;
               case 26 -> 5;
               case 27 -> 31;
               case 28 -> 35;
               case 29 -> 0;
               case 30 -> 15;
               case 31 -> 45;
               case 32 -> 25;
               case 33 -> 28;
               case 34 -> 23;
               case 35 -> 53;
               case 36 -> 12;
               case 37 -> 2;
               case 38 -> 8;
               case 39 -> 32;
               case 40 -> 51;
               case 41 -> 61;
               case 42 -> 17;
               case 43 -> 7;
               case 44 -> 26;
               case 45 -> 13;
               case 46 -> 42;
               case 47 -> 27;
               case 48 -> 16;
               case 49 -> 40;
               case 50 -> 14;
               case 51 -> 4;
               case 52 -> 59;
               case 53 -> 60;
               case 54 -> 48;
               case 55 -> 47;
               case 56 -> 18;
               case 57 -> 24;
               case 58 -> 56;
               case 59 -> 21;
               case 60 -> 34;
               case 61 -> 54;
               case 62 -> 37;
               default -> 57;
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

   private static void b() {
      g[0] = "<q\u001a:7) k\u0018f-=0hSw)56m\t:,1#oSf 27f\u000f:Ȩ";
      g[1] = "hWw\u000f^\u0003cXf@#\u001bp_o\t";
      g[2] = "?E\u001aU[\r#_\u0018\tA\u00193\\S\u0018E\u00115Y\tUH\b9\u0019/\u000eZ\u00105E5\u001aJ\u0013\u0011g4";
      g[3] = "L>_Au\u007fO0\u0007F2}CqyA/y";
      g[4] = "dk9TqLa$\t\\3@";
      g[5] = "+/)+\u0006%5'3dK?/-*8Z5/:q+\\?,'<di$.#6)j?.\":+F";
      g[6] = boolean.class;
      i[6] = "java/lang/Boolean";
      g[7] = void.class;
      i[7] = "java/lang/Void";
      g[8] = "~G\u0001\u0007H\u001fb]\u0003[R\u000br^HJU\u0018t\u001b\u0015LN\u001ex[\u0001\u0007i\u000feA\u000fG]";
      g[9] = "DXHX7\u000eOWY\u0017V\u0000D\\]M";
      g[10] = "YC0A(XEY2\u001d2LUZy\f6DS_#A3@F]yȶ";
      g[11] = "EC\u001a1\u0003_lz\u0006+\u0001\u0003vn\u0016(J\u0012q}\u0010m\u0017\u0014j{\u001c-\u0003_Mj\u00017\r\u001fy4";
      g[12] = "\u0013\u007f\u0014}\rr\u000fe\u0016!\u0017f\u001ff]0\u0010u\u0019#\u0006'\u0016k\u000f#':\u0012b\u000e";
      g[13] = double.class;
      i[13] = "java/lang/Double";
      g[14] = "V\u007f\u0003=4{Je\u0001a.oZfJp*g\\c\u0010=Й";
      g[15] = "\u0007a$SR#\u001b{&\u000fH7\u000bxm\u001eL?\r}7SI;\u0018\u007fm\u0086";
      g[16] = "$1\u0006\u000f\u000e\u007f/>\u0017@i}:5\u0017\u000bR";
      g[17] = int.class;
      i[17] = "java/lang/Integer";
      g[18] = ",\u0018Jm9H'\u0017[\"UK)\u0015Ymy";
      g[19] = "[ %@%^E(?\u000fhD_\"&SyN_5}ubFT\u0014=H\u007f";
      g[20] = long.class;
      i[20] = "java/lang/Long";
      g[21] = "\u0016 9B@\"\n:;\u001eZ6\u001a9p\u000f^>\u001c<*B[:\t>pҍ";
      g[22] = "\u0018\u0013\u0003\u0007[+\u0018\u0013\u0014[W$\u0002X\u0014EW1\u0005)F\u001c\u0007";
      g[23] = "=d ']\u001b!~\"{G\u000f1}ij@\u001c784l[\u001a;x 'a\u001b?t\"{|\u000b&b.gH";
      g[24] = "ybcZ&}exa\u0006<iu{*\u0017;zs>w\u0011 |\u007f~cZ\u0016gy|a\u0015:[sdp\u001d:o";
      g[25] = ".2~WR52(|\u000bH!\"+7\u001aO2$nz\u0016M- .}Wa\"24k\u0018C4\u0002/t\u0014A.%";
      g[26] = "L`j6J_PzhjPK@y#{WXF<nwUGB|i6]R@w}lQEMa#\\QYSsy{Po[qhhLCL|";
      g[27] = "iph\u000biAujjWsUei!Fw]cl{\u000brYvn!ɹ";
      g[28] = "i<h\u0010D*u&jL^>e%!]Y-c`fPB:t(n]S,(\u0007][P:t+a]S>d\"j";
      g[29] = "4&R63U(<Pj)A8?\u001b{-I>:A6 P2zS} T.&P6,O?!Y}om40@t$c: P\u007f.R\"";
      g[30] = "h\u0004'\u0019#eA=;\u0003!9[)+\u0000j(\\:-E7.G<!\u0005#e`-<\u001f-%Ts";
      g[31] = "\u001c\u0015vry\u0010\u0000\u000ft.c\u0004\u0010\f??g\f\u0016\terj\u0015\u001aIw9j\u0011\u0006\u0015trf\n\u0017\u0012}9%(\u001c\u0003d0n";
      g[32] = "\\f#h0iu_?r25oK/qy$hX)4$\"s^%t0iTO8n>)`\u0011";
      g[33] = "\u000f'\u0016lYb]2E;!zY?{a]pU$K3Bk]CF7SfPy\u000b#N{4";
      g[34] = "o\fc`K2>W 39c=ZE!SQ<Jb=_e*6{'Xn=P.-_aQ\u000bt.^nkF`3C\n";
      g[35] = "FM>yzPC[0)\nNEE2*M^,K2>hLJ\u001d#.x0FM>yzPC[0)\n";
      g[36] = "?-\u0001&\u0013t'<\u00030v02#\u0019\"\n'%\u0017\u00053=-:)\u0011?\u001aJ?-\u0001&\u0013t'<\u00030vw5>\u001f=L:!#\u0002Y";
      g[37] = "Muvbdr\u001bd-&\u0002ȩ$lg\u007fdkKs\u007fa}\t";
      g[38] = "\u000fV2\u000bh8^\rqX\u001ao\\\u0010\u0011^~}\\lq\\dr]W$^ho1";
      g[39] = "~`\u0011bF3,uB5>?(x|oB!$cL=]:,\u0004";
      g[40] = "a\u0014q\u000e\u0006\rkM{^?J<dt\u0001R6aQt\tO_=Zx\u000f?";
      g[41] = "Iu\n\u0001fGG`\u0011VXʹv~\u001aX<V\u0010+\u0010_3:";
      g[42] = "qPGl\r\u0003\u007f\u0000D\"`C\u0010\u0000\u001b,\u0005\u0012+\u0006An[o)\b\u001ay\u001dT/RX'`";
      g[43] = "X\\\u001f*P\u000fU\u000e\u001fy+\u0014\u0001K\u000e.GlYP\r)\u0016]\bS\rx+P\u0014A\u0014$\u001b\u0002\u000bZ\u001cC";
      g[44] = "/YEf9d<\u001b\njBʧF\t\u0002h;e=_\u00133\u007f\u0003";
      g[45] = ">ZKt9z;LE$I{2Jd#-g96P70x(P\u0006& hT";
      g[46] = ",X(cul,\u0001 a\u00196'\u0002.~p:\u001e\f.nt\\|\u0019;r~l.\u0006 z\u0019";
      g[47] = "=ty.wk-gm:\u001al6Re4~q*\u0017ik~q.ky0vmQz?4{o-jd<g\u0010";
      g[48] = "7qt\u0006}h7lpG\u001e}>d,Lbj)P Kbf5d67{|2o!Q.v5`M\ntu4owG`h)\u000b";
      g[49] = "k%Qd-~x6BjJճ\u0006eBm#;eh\u0010mp";
      g[50] = "T&L;k\u0011G5_5\fψ99\u000e?`\u001fW7_%}";
      g[51] = "\u0003>l=\u001c\u0010\u000ellng\t^)k(gNY a0]\u0003M=|T";
      g[52] = "]D=\u001ek\fS\u0015'\u0003[\tV\u0010?\n\u001e\u0003Ty5O<\u000e\u0002\u0017;\u001e&\u00132";
      g[53] = "[ \rVJIH3\u001eX-Ǖ6?\u0000LV\u0005P/\bG\u001c";
      g[54] = "}}e 4rbe{9VД\u001ce`v(sv?jw8\u001d {p'1-rdk/V";
      g[55] = " j>Zm\u000f1~mO\t|\u0007@\u001aqU7 j>Zm\u000f1~mO";
      g[56] = "\t\f\u0014j01\u0005\u000e\u0002\u0017ȮT_COrvoY\u0019\r,\u000bmWB\u001aj0k\r\u0000D\u0017";
      g[57] = "TFvL~/\u001cBcW\u0015.\u0000UGSs/\fFT]i!m\u00132P~xV\u0019kZ.A";
      g[58] = "`WR\u0001FG`\u000eZ\u0003*\te\u000eM\u001cm\u0019\fVL\u0000K\u0010<\u0004S\u001bCw`WR\u0001FG`\u000eZ\u0003*";
      g[59] = "\u0015\f.gAr\u001fU$7x3BI-h\u0006$/\u000b{<\u001d4\u0014\r!~CI\u0015\f.gAr\u001fU$7x";
      g[60] = "Y\u0016\\\u0001\u00044I\u0005H\u0015i\nt3|#$\u00145\u0019B\u0002\u0017\"N\tQ\u0016\u0003";
      g[61] = ",~~\t'4?mm\u0007@cA`{\f?p\"k\u007f\u0006'\n/tg\u0015:i$pm\r@";
      g[62] = "\u0010\u001f\u0007\b\nD\u0003]H\u0004qϫyO\u0001R\u0014X\u001e\\C\u001d\u0018";
      g[63] = "\u0018t \"]F\u000bg3,:ųu?;,\u000b\u0000\u0016m.\u007f\\";
      g[64] = "3\u007ffe`Ten=!\u0006ωZ;qmgHjinvo/gm\u007f{b\u0015*ybf\u0006";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = j(645719327041948L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(645719327041948L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     g[var4] = var19;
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
               var23 = j(645719327041948L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 220 && var8 != 225 && var8 != 231) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_A8B988" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
