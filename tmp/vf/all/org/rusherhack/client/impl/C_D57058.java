package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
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
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class C_D57058 extends Command {
   private static final long b = C_D10D50.a(7844266838883526774L, 429857859373914036L, MethodHandles.lookup().lookupClass()).a(88277418178388L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[58];
   private static final String[] i = new String[58];

   public C_D57058() {
      long var1 = b ^ 60812618826107L;
      short var10001 = 3764;
      long var10002 = 3310194443468176253L ^ var1;
      short var3 = 11525;
      long var10003 = 6768896313889773774L ^ var1;
      super("bind", "Manage keybinds for features");
   }

   @CommandExecutor(
      subCommand = {"clear"}
   )
   @CommandExecutor$Argument({"key"})
   private String ȴ(Optional<IKey> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D57058.b J
      // 003: ldc2_w 138393023112664
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3739556860368883979
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w 3738972097943286701
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 01f: ldc2_w 3739774652989153845
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 028: ldc2_w 3739125581421735000
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 031: ldc2_w 3738412416607877622
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectMap.entrySet ()Lit/unimi/dsi/fastutil/objects/ObjectSet; 1
      // 03c: ldc2_w 3739385720199139155
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: invokeinterface it/unimi/dsi/fastutil/objects/ObjectSet.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 047: dup
      // 048: astore 0
      // 049: ldc2_w 3739690090667312729
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 054: ifeq 143
      // 057: aload 0
      // 058: ldc2_w 3739297963518605998
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 063: checkcast java/util/Map$Entry
      // 066: dup
      // 067: astore 6
      // 069: ldc2_w 3740219875631717883
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 074: instanceof org/rusherhack/core/feature/IFeature
      // 077: aload 4
      // 079: ifnull 0aa
      // 07c: ifne 0a0
      // 07f: goto 08f
      // 082: ldc2_w 3739947489091887369
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: aload 0
      // 090: goto 049
      // 093: ldc2_w 3739947489091887369
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: aload 1
      // 0a1: ldc2_w 3740060733742247211
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/util/Optional.isPresent ()Z
      // 0aa: aload 4
      // 0ac: ifnull 0f1
      // 0af: ifeq 105
      // 0b2: goto 0c2
      // 0b5: ldc2_w 3739947489091887369
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: aload 6
      // 0c4: ldc2_w 3741061326236173364
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0cf: checkcast org/rusherhack/core/bind/key/IKey
      // 0d2: aload 1
      // 0d3: ldc2_w 3739958753347131316
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0dc: invokeinterface org/rusherhack/core/bind/key/IKey.equals (Ljava/lang/Object;)Z 2
      // 0e1: goto 0f1
      // 0e4: ldc2_w 3739947489091887369
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: ifne 105
      // 0f4: aload 0
      // 0f5: goto 049
      // 0f8: ldc2_w 3739947489091887369
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: ldc2_w 3738972097943286701
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 10e: ldc2_w 3739774652989153845
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 117: aload 6
      // 119: ldc2_w 3740219875631717883
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 124: checkcast org/rusherhack/core/bind/IBindable
      // 127: ldc2_w 3738129076394970323
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // 130: ldc2_w 3739616385626778486
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast org/rusherhack/core/bind/key/IKey
      // 139: checkcast org/rusherhack/core/bind/IBindable
      // 13c: invokevirtual org/rusherhack/core/bind/BindManagerBase.setBind (Lorg/rusherhack/core/bind/IBindable;Lorg/rusherhack/core/bind/key/IKey;)V
      // 13f: aload 0
      // 140: goto 049
      // 143: sipush 13365
      // 146: ldc2_w 4926087661842081108
      // 149: lload 2
      // 14a: lxor
      // 14b: pop2
      // 14c: pop
      // 14d: ldc "Cleared binds"
      // 14f: ldc2_w 3739883168753373417
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/lang/String
      // 158: areturn
   }

   @CommandExecutor(
      subCommand = {"del", "delete", "rm", "remove"}
   )
   @CommandExecutor$Argument({"feature"})
   private String ω(IFeature param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D57058.b J
      // 03: ldc2_w 39796273455773
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8403939870114633294
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 44
      // 1d: instanceof org/rusherhack/core/bind/IBindable
      // 20: ifeq 4e
      // 23: goto 33
      // 26: ldc2_w 8404754306605704780
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w 8404754306605704780
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: checkcast org/rusherhack/core/bind/IBindable
      // 47: astore 5
      // 49: aload 4
      // 4b: ifnonnull 9a
      // 4e: sipush 12412
      // 51: ldc2_w 1106310712167491162
      // 54: lload 2
      // 55: lxor
      // 56: pop2
      // 57: pop
      // 58: ldc "Feature %s is not bindable"
      // 5a: ldc2_w 8403763651897842532
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: bipush 4
      // 64: bipush 5
      // 65: ixor
      // 66: dup
      // 67: dup
      // 68: pop2
      // 69: anewarray 190
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: dup
      // 70: bipush 3
      // 71: bipush 2
      // 72: ishr
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: aload 0
      // 77: ldc2_w 8404883968132135949
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 82: aastore
      // 83: ldc2_w 8405281244845863865
      // 86: lload 2
      // 87: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_D57058.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: areturn
      // 8d: ldc2_w 8404754306605704780
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ldc2_w 8405448359590294760
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // a3: ldc2_w 8404562242202822000
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // ac: aload 5
      // ae: ldc2_w 8405363393326844822
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // b7: ldc2_w 8403875947275021363
      // ba: lload 2
      // bb: pop2
      // bc: pop2
      // bd: checkcast org/rusherhack/core/bind/key/IKey
      // c0: checkcast org/rusherhack/core/bind/IBindable
      // c3: invokevirtual org/rusherhack/core/bind/BindManagerBase.setBind (Lorg/rusherhack/core/bind/IBindable;Lorg/rusherhack/core/bind/key/IKey;)V
      // c6: aload 0
      // c7: ldc2_w 8404883968132135949
      // ca: lload 2
      // cb: pop2
      // cc: pop2
      // cd: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // d2: sipush 24097
      // d5: ldc2_w 1703494086662522882
      // d8: lload 2
      // d9: lxor
      // da: pop2
      // db: pop
      // dc: ldc "Unbound "
      // de: swap
      // df: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // e4: areturn
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String Ȳ() {
      long var1 = b ^ 129691496736022L;
      long var10000 = -5536160837812284987L;
      String var14 = C_BA455E.ɖ();
      long var10001 = -5535637000319847581L;
      long var10002 = -5537086605879074053L;
      C_2EDE41 var24 = C_D4316F.π.ӡ();
      var10002 = -5536609708810736490L;
      Object2ObjectMap var7 = var24.getBindRegistry();
      short var10003 = 19332;
      long var10004 = 1645423227657214511L ^ var1;
      var10004 = -5536978073055047641L;
      StringJoiner var5 = new StringJoiner(", \\n");
      String var3 = var14;
      int var15 = 5 >> 3;
      boolean var42 = true;
      int var8 = var15;
      var10001 = -5535190990059921981L;
      ObjectSet var16 = var7.object2ObjectEntrySet();
      var10001 = -5536331685755367523L;
      ObjectIterator var13 = var16.iterator();

      label37:
      while (true) {
         var10001 = -5537170824564668777L;
         boolean var17 = var13.hasNext();

         IBindable var6;
         do {
            if (!var17) {
               break label37;
            }

            var10001 = -5536419803218920864L;
            Entry var10;
            Entry var18 = var10 = (Entry)var13.next();
            var10001 = -5538103793084631958L;
            var6 = (IBindable)var18.getKey();
            var10001 = -5536745277163996740L;
            var11 = (IKey)var10.getValue();
            var17 = var6 instanceof IFeature;
         } while (var3 == null);

         if (var6 instanceof IFeature) {
            label30: {
               try {
                  var19 = var11;
                  if (var3 == null) {
                     break label30;
                  }

                  if (var11 == null) {
                     continue;
                  }
               } catch (class_151 var9) {
                  var10001 = -5536896160544644665L;
                  throw a(var9);
               }

               var19 = var11;
            }

            var10001 = -5535336546955670499L;
            if (var19 != NullKey.INSTANCE) {
               IFeature var20 = (IFeature)var6;
               var10001 = -5536529601137346225L;
               String var21 = var20.getDisplayName();
               var8++;
               int var43 = 3 & 5;
               int var54 = 3 & 5;
               long var47 = -5535371029002713315L;
               String var34 = var11.getLabel((boolean)var43);
               short var44 = 26393;
               long var48 = 6864034532422252213L ^ var1;
               String var12 = var21 + " - " + var34;
               var10001 = -5534947836981533104L;
               var10002 = -5538271847146934885L;
               String var36 = String.valueOf(class_124.field_1060);
               long var49 = -5535427840376378886L;
               var10004 = -5538271847146934885L;
               String var37 = var36 + var12 + class_124.field_1070;
               var10002 = -5535708851416854375L;
               var5.add(var37);
               if (var3 == null) {
                  break;
               }
            }
         }
      }

      short var22 = 14245;
      var10001 = 1135058892079769100L ^ var1;
      var10001 = -5536195794553791249L;
      String var23 = "Feature Binds {%s}: \\n%s";
      int var50 = 1;
      Object[] var40 = new Object[2];
      var50 = (boolean)1;
      var50 = 2 & 5;
      int var10005 = 1;
      long var56 = -5536317563908419175L;
      var40[var50] = var8;
      var10005 = 5 >> 2;
      var40[5 >> 2] = var5;
      return b<"þ">(var23, var40, -5535241667723676622L, var1);
   }

   @CommandExecutor(
      subCommand = {"add", "set"}
   )
   @CommandExecutor$Argument({"feature", "key"})
   private String ƃ(IFeature param1, IKey param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D57058.b J
      // 03: ldc2_w 74019111636773
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6420072210438421494
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 5
      // 1a: ifnull 44
      // 1d: instanceof org/rusherhack/core/bind/IBindable
      // 20: ifeq 4e
      // 23: goto 33
      // 26: ldc2_w 6420946570322103284
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w 6420946570322103284
      // 3a: lload 3
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: checkcast org/rusherhack/core/bind/IBindable
      // 47: astore 6
      // 49: aload 5
      // 4b: ifnonnull 9a
      // 4e: sipush 28268
      // 51: ldc2_w 8464798665270892017
      // 54: lload 3
      // 55: lxor
      // 56: pop2
      // 57: pop
      // 58: ldc "Feature %s is not bindable"
      // 5a: ldc2_w 6420872352235633172
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: bipush 3
      // 64: bipush 5
      // 65: iand
      // 66: dup
      // 67: dup
      // 68: pop2
      // 69: anewarray 190
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: dup
      // 70: bipush 3
      // 71: bipush 3
      // 72: ixor
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: aload 0
      // 77: ldc2_w 6421079805252407733
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 82: aastore
      // 83: ldc2_w 6421545527643430401
      // 86: lload 3
      // 87: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_D57058.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: areturn
      // 8d: ldc2_w 6420946570322103284
      // 90: lload 3
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/C_D57058.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ldc2_w 6421642548521064784
      // 9d: lload 3
      // 9e: pop2
      // 9f: pop2
      // a0: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // a3: ldc2_w 6420839718070372552
      // a6: lload 3
      // a7: pop2
      // a8: pop2
      // a9: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // ac: aload 6
      // ae: aload 2
      // af: ldc2_w 6420153698015756683
      // b2: lload 3
      // b3: pop2
      // b4: pop2
      // b5: checkcast org/rusherhack/core/bind/key/IKey
      // b8: checkcast org/rusherhack/core/bind/IBindable
      // bb: invokevirtual org/rusherhack/core/bind/BindManagerBase.setBind (Lorg/rusherhack/core/bind/IBindable;Lorg/rusherhack/core/bind/key/IKey;)V
      // be: aload 0
      // bf: ldc2_w 6421079805252407733
      // c2: lload 3
      // c3: pop2
      // c4: pop2
      // c5: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // ca: aload 2
      // cb: bipush 3
      // cc: bipush 1
      // cd: ishr
      // ce: dup
      // cf: dup
      // d0: pop2
      // d1: ldc2_w 6421393946517368110
      // d4: lload 3
      // d5: pop2
      // d6: pop2
      // d7: invokeinterface org/rusherhack/core/bind/key/IKey.getLabel (Z)Ljava/lang/String; 2
      // dc: sipush 512
      // df: ldc2_w 548334339522656662
      // e2: lload 3
      // e3: lxor
      // e4: pop2
      // e5: pop
      // e6: ldc_w "Bound "
      // e9: dup_x2
      // ea: pop
      // eb: sipush 20941
      // ee: ldc2_w 5181413895626828372
      // f1: lload 3
      // f2: lxor
      // f3: pop2
      // f4: pop
      // f5: ldc_w " to "
      // f8: swap
      // f9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // fe: areturn
   }

   static {
      d();
      long var0 = b ^ 1538392340594L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "\u0003Ê\u000b§sì\u009d\u0003ÿ)äqÜö\u009eû0^(ªÊT [)r¨ê¾«ä\u008cIQø£\r\u0097o\u0013Ë\u0086\u0091z}ò®HÃº£üc\u008c;\u0098ÃãTº]F-Ð28\u001fé²\u000eÜyÿ#´\u0007©ýr\u0019f¬ß1¾°\u0005¦\u009b\u0094Ðö^\u009dÝ\u0096B\\s\u0095\u0001Íz\u0096-\u0011C°£¸tün5J±Í\u0097ÑL\u0087- UÃ_\u0097\u0007\u0093Ö\u0019õ\u0091&@*^èªhK3'ÿ+&\u009aô\u000bP\u009dÛc\u0090> È\u007f\u0011t\u000e<\u0096\rÄ\u009d²/\u0006G,\u0094ÉlîQ?CÁ¹\u00925\u007fÿkå\u008bê8àþÌ\u009cÃ£w\u000foªÖãw\u0097\u0098tc<\u0098¹'V\u0007a\u007f`ø!\u0019\u00ad'$ß\u009fa\u000b{ïé©hÅ)»í\u0000^¸sH\u0010ÉÝK]\u000f\u0010\u0096\u0018\u0092U©\u000f{\u0089(¥\nÔÁjý\u0087\u0010ÈÌxÅ8¡Hb¶×F\u0098}~og\u0010§£¢)\u001dämOÅÁ-^¬æ\u008f\u009e";
      int var8 = "\u0003Ê\u000b§sì\u009d\u0003ÿ)äqÜö\u009eû0^(ªÊT [)r¨ê¾«ä\u008cIQø£\r\u0097o\u0013Ë\u0086\u0091z}ò®HÃº£üc\u008c;\u0098ÃãTº]F-Ð28\u001fé²\u000eÜyÿ#´\u0007©ýr\u0019f¬ß1¾°\u0005¦\u009b\u0094Ðö^\u009dÝ\u0096B\\s\u0095\u0001Íz\u0096-\u0011C°£¸tün5J±Í\u0097ÑL\u0087- UÃ_\u0097\u0007\u0093Ö\u0019õ\u0091&@*^èªhK3'ÿ+&\u009aô\u000bP\u009dÛc\u0090> È\u007f\u0011t\u000e<\u0096\rÄ\u009d²/\u0006G,\u0094ÉlîQ?CÁ¹\u00925\u007fÿkå\u008bê8àþÌ\u009cÃ£w\u000foªÖãw\u0097\u0098tc<\u0098¹'V\u0007a\u007f`ø!\u0019\u00ad'$ß\u009fa\u000b{ïé©hÅ)»í\u0000^¸sH\u0010ÉÝK]\u000f\u0010\u0096\u0018\u0092U©\u000f{\u0089(¥\nÔÁjý\u0087\u0010ÈÌxÅ8¡Hb¶×F\u0098}~og\u0010§£¢)\u001dämOÅÁ-^¬æ\u008f\u009e"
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
                     d = new String[11];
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

                  var6 = "Å¦\u0004UÏfr<\u0092F¹1ú\u0013/B8jõª%\u0014×0wb8b_v$~ÝP«½f\u001eá\u0088±\u0016Å]\u0005L'¶l\u000eá<u\u0012¨\u008cIÐª\u0014Áë;½j·ºñ\u0093LTÑY";
                  var8 = "Å¦\u0004UÏfr<\u0092F¹1ú\u0013/B8jõª%\u0014×0wb8b_v$~ÝP«½f\u001eá\u0088±\u0016Å]\u0005L'¶l\u000eá<u\u0012¨\u008cIÐª\u0014Áë;½j·ºñ\u0093LTÑY"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8847;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D57058", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D57058" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 19;
               case 2 -> 50;
               case 3 -> 42;
               case 4 -> 36;
               case 5 -> 3;
               case 6 -> 60;
               case 7 -> 61;
               case 8 -> 39;
               case 9 -> 8;
               case 10 -> 22;
               case 11 -> 2;
               case 12 -> 29;
               case 13 -> 17;
               case 14 -> 1;
               case 15 -> 52;
               case 16 -> 49;
               case 17 -> 12;
               case 18 -> 58;
               case 19 -> 45;
               case 20 -> 31;
               case 21 -> 48;
               case 22 -> 53;
               case 23 -> 35;
               case 24 -> 5;
               case 25 -> 18;
               case 26 -> 54;
               case 27 -> 30;
               case 28 -> 24;
               case 29 -> 0;
               case 30 -> 59;
               case 31 -> 28;
               case 32 -> 63;
               case 33 -> 13;
               case 34 -> 32;
               case 35 -> 23;
               case 36 -> 27;
               case 37 -> 37;
               case 38 -> 10;
               case 39 -> 15;
               case 40 -> 38;
               case 41 -> 33;
               case 42 -> 7;
               case 43 -> 56;
               case 44 -> 9;
               case 45 -> 6;
               case 46 -> 40;
               case 47 -> 25;
               case 48 -> 16;
               case 49 -> 41;
               case 50 -> 34;
               case 51 -> 55;
               case 52 -> 47;
               case 53 -> 11;
               case 54 -> 4;
               case 55 -> 44;
               case 56 -> 57;
               case 57 -> 26;
               case 58 -> 51;
               case 59 -> 21;
               case 60 -> 43;
               case 61 -> 62;
               case 62 -> 14;
               default -> 46;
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
      h[0] = "AQN\u0006@P]KLZZDMH\u0007K^LKM]\u0006SUG\r[M\\AKQ\u0007zWKJF[k]KZFQ\\";
      h[1] = ">\u000b?9Iq5\u0004.v4i&\u0003'?";
      h[2] = "~g$J:bb}&\u0016 vr~m\u0007'et;!\r&s?W*\n,Zp{\"\u0003-eSt0\u0001";
      h[3] = "\u0002\u001fm>B,\u001e\u0005obX8\u000e\u0006$s_+\bChy^=C$Hy^=\f\u000ffu";
      h[4] = "l!\u0010,G5p;\u0012p]!`8YaZ2f}\u0015k[$-8\u0012{\u001b\tH6\u000e";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "Ye+5\u0013 E\u007f)i\t4U|bx\r<Sy85\b8F{b¡";
      h[7] = "\u0018OZ\u000b|k\u0004UXWf\u007f\u0014V\u0013Fal\u0012\u0013TKz{\u0005[\\FkmYtsDc{\u0013";
      h[8] = "M+B\u0016hvQ1@JrbA2\u000b[vjG7Q\u0016х";
      h[9] = "b&\u0019$d~~<\u001bx~jn?Pizbh:\n$\u007ff}8PĊ";
      h[10] = "da'\u0001H[\u0011A,\u000eY\u0014pO'\u0005]N\u0004";
      h[11] = "%P\u001d>`U9J\u001fbzA)ITs}R/\f\u0018y|DdI\u001fi<n?N\u0016[wY";
      h[12] = "F@B\u0011q)ZZ@Mk=JY\u000b\\o5L\\Q\u0011j1Y^\u000bϟ";
      h[13] = "C5rB\"\u0017C5e\u001e.\u0018Y~e\u0000.\r^\u000f7Y~";
      h[14] = "\"xmDA#<pw\u000b\"78=^K\u001b$1";
      h[15] = "~Xqtj?uW`;\u000b1~\\da";
      h[16] = "\u0007\u001c\u0019{b\u001e\u001b\u0006\u001b'x\n\u000b\u0005P6\u007f\u0019\r@\u001f;y\u0006\t\u001a\u0017:~E)\u0000\u00178q\u001f\u0001\u0001\u0010";
      h[17] = "G;\u000f\u000f!%C&\u000f\u001e<%\u0000)@\t;9Z&MT .D*B\u000e<ba-K\u001f,8\u001c\u0000C\u0010*/Z\u0002@\n";
      h[18] = "sIaN\u0001\u0010wTa_\u001c\u00104[.H\u001b\fnT#\u0015\u0000\u001bpX,O\u001cWU_%^\f\rIX;";
      h[19] = "\f3,<yD\b.,-dDK!c:cX\u0011.ngxO\u000f\"a=d\u0003*%h,tY,3g;vY\n5";
      h[20] = "]\u001e5X\u000eJC\u0016/\u0017iKR\r\"MOM";
      h[21] = "Q7\u0013 ;^O?\toZ[O?\n/tG";
      h[22] = boolean.class;
      i[22] = "java/lang/Boolean";
      h[23] = "x4\u0007SVs|)\u0007BKs?&HULoe)E\bWx{%JRK4^\"CC[n#\u000fKL]ye\rHV\u001c_\u007f4[_";
      h[24] = "p\u0015UYIv{\u001aD\u0016.tn\u0011D]\u0015";
      h[25] = int.class;
      i[25] = "java/lang/Integer";
      h[26] = "xi\f/\u001d^xi\u001bs\u0011Qb\"\u001bm\u0011DeSI3D";
      h[27] = "y0z\u001b@\fg8`T=\ra8b\u001d$\u0016z?i\b";
      h[28] = "\u00028\u0013\u0016`y\t7\u0002Y\r}\t+6\u0012?`\r7\u0006\u0012";
      h[29] = "':vT|9 g+?fj9 \u007fxv\u000340v[|o91oE\u0018y:9y[\"~gd\u0012";
      h[30] = "eC\u0002w^&lCP\"a4a\u00010.\u0005&a}\u0007*\u0005?h\u0011\n+\u001c!\f";
      h[31] = "b\u000e\re\u001e\u001a7\fL<|H`\u0012sh\r'd\u0003Ta\u0018Ki\u0002M\u007f|";
      h[32] = "3lzn6)lha\u0014yBub{\u007f1xr?&\u0014/%kn{.(x6\u0005";
      h[33] = "T\u001c;#~nH\u0018#2\u0018s]\u00114._c4\u001582\u007fcHE0$|\rT\u001c;#~nH\u0018#2\u0018";
      h[34] = "\u0019\u001e\u000f\u0018xC\u001b\u001fW\u001d\u0004\u0005M\u0019'Db\u0012 _\tYv\u000e\u0010\tV\u001ac~\u001b^\u0002[?\u0006L[\u001cA\u0004EX\u000bTU8\u0002P\u001a\u0013%";
      h[35] = "}K\u0013soJ0O\u000f4\u0006ɹAZ\u000b/mC{]Vr\u0006";
      h[36] = "b.~FgG%$lK_H2=RU$_;(or6B2AdS;L;{c\u000ef'";
      h[37] = "9mef{0;l=c\u0007bmjM:aaZ{h:|qzg\u00071u==.egf7;\u0016";
      h[38] = "n^T<EU<HX,z^yN\u001e+\u0006X\u007f#\b-\u0019_h\u001fU\"\u001d\u0006\u0005";
      h[39] = "f\\bxe[aUfq\f[fC&\u001eePoW>rhQvIZ";
      h[40] = "P\u0001i\u0002KXF\t|^![F(h\nZW[\f\u0012\tXBP\rb\u0000YV^p";
      h[41] = "+\u0015\u0006oG\\=\u001d\u00133-Q+\u0018}c@Z\"\u0000\u0011nAC<d";
      h[42] = "y,\\tdxp,\u000e![j}ns)*\u0005y\u007fT ?it~M>[";
      h[43] = "\u0005?y\u0014\fEP=8Mn\u0017\u0007#\u001a\u001d\n\u0005\u0007_-\u0019\n\u001c\u000e3 \u0018\u0013\u0002j";
      h[44] = "\u0005\u0001G3!vE\u0015Hc\u0018Ҥ8AE t6]N\u001d xM";
      h[45] = "*\u00195K-{-\u00101BD}.\rK@4aG\u0018tU)`7\u0011uA'\u001d";
      h[46] = "\u001a.5h{1\u001473j\u0016<*b#/}1\u0015.p9)U\u001b:68rjWi l\u0016";
      h[47] = "\u001d{>7\\\b\r}u9$Nw>+-O\u0006M9vp$\u0018\u0010 '-\u001e\u001fM}L";
      h[48] = "eO$HZ\u0016\"E6Eb\u00195\\\u0002S\u0007\u001bXZ#^\t\u0012b]~\u0003b";
      h[49] = "oT4 \u0018A9G>& DoDiv\\\u0019BLfpK_H@xgQxhZ\u0004v]\u0013{\u0019n$K\u001fk&";
      h[50] = "yuA>dmq'D<\u0019<y'I9Nk t\u0015Uxmt!Pjp?q#";
      h[51] = "c\u000e4\\X\u00055\u001d>Z`\no\u0000~\u0010;\nu|o\u001cP\u00196\u0016=\n\\\t\t";
      h[52] = "*S\u001cT\u0007z}V\u0002N<m|\u00147CVouh\u001dSDol\u0018\u0014RPa\u0011\u0012\u0014NWf+\u0015I\u0013<";
      h[53] = ";\tP3Ec3[U182;[X4oeb\t\u0004XYc6]AgQ13_";
      h[54] = "\u0013'J#\u0002C\u0014z\u0017H\b\u001e\u0013%G4f\u0003\u000e$E,\\\u0004Sy.wZ\u0003\u0016>S/\u0007\u0012T@T/\u0002\u0012\rzSr_y";
      h[55] = "}@&\n;k8\u0005<UZ[\u0004b\u0006\"\u001cQ\u000f9e\u0012&{#H W<$";
      h[56] = "R|:Wh*\u0012h5\u0007Qϙo?!^=(T\u007f5Qm";
      h[57] = "JK*\u001c.A\u0012\tjJJTD\u001aZC2FC\u0014(J0XAv8\u001c:\u0000L\n`^zV(";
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
               var12 = n(1056787757886051L, 0L);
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
               var23 = n(1056787757886051L, 0L);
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
               var23 = n(1056787757886051L, 0L);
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
         if (var8 != 224 && var8 != 'd' && var8 != 'H' && var8 != 'j') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D57058" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
