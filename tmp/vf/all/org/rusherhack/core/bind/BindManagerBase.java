package org.rusherhack.core.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class BindManagerBase {
   private final Object2ObjectMap<IBindable, IKey> ҟ = new Object2ObjectArrayMap();
   private static int ϩ;
   private static final long c = C_D10D50.a(8682091614647839732L, 605601160961680273L, MethodHandles.lookup().lookupClass()).a(76755065833927L);
   private static final Object[] m = new Object[41];
   private static final String[] n = new String[41];

   public void setBind(String param1, IKey param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/bind/BindManagerBase.c J
      // 03: ldc2_w 94867607273410
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 2
      // 0a: astore 0
      // 0b: astore 2
      // 0c: ldc2_w -3193436273967325321
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/core/bind/BindManagerBase.ŀ ()I
      // 15: aload 2
      // 16: ldc2_w -3196433897209045861
      // 19: lload 3
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/core/bind/BindManagerBase.ҟ Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 1f: ldc2_w -3197159497426651511
      // 22: lload 3
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectMap.keySet ()Lit/unimi/dsi/fastutil/objects/ObjectSet; 1
      // 2a: ldc2_w -3196772057731286005
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 35: aload 1
      // 36: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/core/bind/BindManagerBase.lambda$setBind$0 (Ljava/lang/String;Lorg/rusherhack/core/bind/IBindable;)Z, (Lorg/rusherhack/core/bind/IBindable;)Z ]
      // 3b: ldc2_w -3193485744985167137
      // 3e: lload 3
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/util/function/Predicate
      // 44: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 49: ldc2_w -3196880419700801087
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 54: aload 2
      // 55: aload 0
      // 56: invokedynamic accept (Lorg/rusherhack/core/bind/BindManagerBase;Lorg/rusherhack/core/bind/key/IKey;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/bind/BindManagerBase.lambda$setBind$1 (Lorg/rusherhack/core/bind/key/IKey;Lorg/rusherhack/core/bind/IBindable;)V, (Lorg/rusherhack/core/bind/IBindable;)V ]
      // 5b: ldc2_w -3193120554272471914
      // 5e: lload 3
      // 5f: pop2
      // 60: pop2
      // 61: checkcast java/util/function/Consumer
      // 64: invokevirtual java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // 67: istore 5
      // 69: iload 5
      // 6b: ifeq a5
      // 6e: ldc2_w -3196516350638088339
      // 71: lload 3
      // 72: pop2
      // 73: pop2
      // 74: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 77: ifeq 9b
      // 7a: goto 8a
      // 7d: ldc2_w -3193589531312833937
      // 80: lload 3
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_151
      // 86: invokestatic org/rusherhack/core/bind/BindManagerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 89: athrow
      // 8a: bipush 0
      // 8b: goto 9c
      // 8e: ldc2_w -3193589531312833937
      // 91: lload 3
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/core/bind/BindManagerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: bipush 1
      // 9c: ldc2_w -3193263438839116964
      // 9f: lload 3
      // a0: pop2
      // a1: pop2
      // a2: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // a5: return
   }

   public void setBind(IBindable var1, IKey var2) {
      long var3 = c ^ 121760496219040L;
      long var10000 = 2291376001768444693L;
      int var5 = ŀ();
      Object var8 = var2;

      label29: {
         label28: {
            try {
               if (var5 != 0) {
                  break label29;
               }

               if (var8 != null) {
                  break label28;
               }
            } catch (class_151 var7) {
               long var10001 = 2291258848052704781L;
               throw b(var7);
            }

            var10000 = 2291654298234092191L;
            var8 = NullKey.INSTANCE;
         }

         long var14 = 2288326396705083641L;
         long var10003 = 2288023338443706161L;
         this.ҟ.replace(var1, var8);
      }

      try {
         var10000 = 2288673838365028066L;
         if (!Setting.ϓ()) {
            var5++;
            long var16 = 2288853810424572464L;
            ѥ(var5);
         }
      } catch (class_151 var6) {
         long var15 = 2291258848052704781L;
         throw b(var6);
      }
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/bind/BindManagerBase.c J
      // 03: ldc2_w 107999566430976
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 2
      // 11: dup
      // 12: ishl
      // 13: bipush 3
      // 14: ixor
      // 15: ixor
      // 16: bipush 4
      // 17: bipush 3
      // 18: ishl
      // 19: bipush 3
      // 1a: ixor
      // 1b: bipush 4
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 2
      // 1f: bipush 3
      // 20: ixor
      // 21: dup
      // 22: ishl
      // 23: ixor
      // 24: aload 5
      // 26: checkcast java/lang/String
      // 29: dup
      // 2a: astore 5
      // 2c: ldc2_w -1197384067477366528
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/String.length ()I
      // 35: dup
      // 36: newarray 5
      // 38: bipush 1
      // 39: dup
      // 3a: pop2
      // 3b: swap
      // 3c: bipush 3
      // 3d: bipush 1
      // 3e: ishr
      // 3f: isub
      // 40: dup_x2
      // 41: istore 0
      // 42: astore 3
      // 43: istore 6
      // 45: dup_x2
      // 46: pop2
      // 47: istore 4
      // 49: iflt 9d
      // 4c: aload 3
      // 4d: aload 5
      // 4f: iload 0
      // 50: dup_x1
      // 51: ldc2_w -1197953804861117068
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual java/lang/String.charAt (I)C
      // 5a: iinc 0 -1
      // 5d: iload 4
      // 5f: ixor
      // 60: i2c
      // 61: castore
      // 62: iload 0
      // 63: iflt 9d
      // 66: goto 76
      // 69: ldc2_w -1194540990385224019
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/core/bind/BindManagerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 3
      // 77: aload 5
      // 79: iload 0
      // 7a: iinc 0 -1
      // 7d: dup_x1
      // 7e: ldc2_w -1197953804861117068
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: invokevirtual java/lang/String.charAt (I)C
      // 87: iload 6
      // 89: ixor
      // 8a: i2c
      // 8b: castore
      // 8c: iload 0
      // 8d: goto 49
      // 90: ldc2_w -1194540990385224019
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/core/bind/BindManagerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: new java/lang/String
      // a0: dup
      // a1: aload 3
      // a2: invokespecial java/lang/String.<init> ([C)V
      // a5: areturn
   }

   public IKey getBind(IBindable var1) {
      long var2 = c ^ 11946959864187L;
      long var10001 = 7861772965620408866L;
      long var10002 = 7860737455160166468L;
      long var10003 = 7860013664664187030L;
      return (IKey)this.ҟ.getOrDefault(var1, NullKey.INSTANCE);
   }

   public void unregister(IBindable var1) {
      long var2 = c ^ 4690466379727L;
      long var10001 = -311119724353457002L;
      long var10002 = -314250481658319078L;
      this.ҟ.remove(var1);
   }

   public void register(IBindable var1, IKey var2) {
      long var3 = c ^ 21474251749828L;
      long var10001 = 6171542830700026525L;
      long var10003 = 6171850325605095971L;
      this.ҟ.put(var1, var2);
   }

   public Object2ObjectMap<IBindable, IKey> getBindRegistry() {
      long var1 = c ^ 53786866249210L;
      long var10001 = -9107515476617982301L;
      var10001 = -9108356277435899645L;
      return Object2ObjectMaps.unmodifiable(this.ҟ);
   }

   public static void ѥ(int var0) {
      ϩ = var0;
   }

   public static int ǡ() {
      return ϩ;
   }

   public static int ŀ() {
      int var0 = ǡ();

      try {
         return var0 == 0 ? 17 : 0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var0 = c ^ 115233956877216L;
      b();
      long var10000 = 4597469359990118237L;
      if (ǡ() == 0) {
         long var10001 = 4594694275339962928L;
         ѥ(90);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 62;
               case 2 -> 16;
               case 3 -> 6;
               case 4 -> 9;
               case 5 -> 29;
               case 6 -> 36;
               case 7 -> 30;
               case 8 -> 38;
               case 9 -> 34;
               case 10 -> 63;
               case 11 -> 18;
               case 12 -> 54;
               case 13 -> 32;
               case 14 -> 57;
               case 15 -> 33;
               case 16 -> 5;
               case 17 -> 1;
               case 18 -> 45;
               case 19 -> 28;
               case 20 -> 17;
               case 21 -> 35;
               case 22 -> 21;
               case 23 -> 27;
               case 24 -> 19;
               case 25 -> 23;
               case 26 -> 37;
               case 27 -> 56;
               case 28 -> 46;
               case 29 -> 39;
               case 30 -> 58;
               case 31 -> 31;
               case 32 -> 11;
               case 33 -> 43;
               case 34 -> 42;
               case 35 -> 52;
               case 36 -> 3;
               case 37 -> 61;
               case 38 -> 4;
               case 39 -> 41;
               case 40 -> 26;
               case 41 -> 12;
               case 42 -> 8;
               case 43 -> 51;
               case 44 -> 44;
               case 45 -> 49;
               case 46 -> 15;
               case 47 -> 25;
               case 48 -> 53;
               case 49 -> 20;
               case 50 -> 59;
               case 51 -> 47;
               case 52 -> 24;
               case 53 -> 40;
               case 54 -> 0;
               case 55 -> 7;
               case 56 -> 14;
               case 57 -> 48;
               case 58 -> 60;
               case 59 -> 50;
               case 60 -> 2;
               case 61 -> 22;
               case 62 -> 10;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      m[0] = "\u0013\u001dl4q!\u000f\u0007nhk5\u001f\u0004%yl&\u0019Aism0R-btg\u0019\u001d\u0001j}f&>\u000ex\u007f";
      m[1] = "&\u0011Y,Se\"\fY=Nea\u0003\u0016*Iy;\f\u001bwRn%\u0000\u0014-N\"\u0000\u0007\u001d<^x}*\u00153Xo;(\u0016)";
      m[2] = "mWG0G-fXV\u007f&#mSR%";
      m[3] = "\\kT9b;@qVex/Pr\u001dt\u007f<V7@rd:ZwT9C+GmZyw";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = int.class;
      n[5] = "java/lang/Integer";
      m[6] = void.class;
      n[6] = "java/lang/Void";
      m[7] = ")<\u0015\u001f\u000b\f5&\u0017C\u0011\u0018%%\\R\u0016\u000b#`\u0010X\u0017\u001dh%\u0017HW73\"\u001ez\u001c\u0000";
      m[8] = "\u0005?\byF{\u0005?\u001f%Jt\u001ft\u001f;Ja\u0018\u0005Mb\u001a";
      m[9] = "VE/t\u0006cRX/e\u001bc\u0011W`r\u001c\u007fKXm/\u0007hUTbu\u001b$pSkd\u000b~\r~ck\riK|`q\u001b";
      m[10] = "\"i\u0000\u001c6\t)f\u0011SK\u0011:a\u0018\u001a";
      m[11] = char.class;
      n[11] = "java/lang/Character";
      m[12] = "e\u0018\u001c-\u0017t{\u0010\u0006bJu}\u001c\u000b!\u0017R{\u000b\u000f-T";
      m[13] = "|/UW|@b'O\u0018\u001dEb'LX3Y";
      m[14] = "5AD\u0013fZ1\\D\u0002{ZrS\u000b\u0015|F(\\\u0006HgQ6P\t\u0012{\u001d\u0013W\u0000\u0003kG\u000fP\u001e";
      m[15] = "gN\u000ei\u0016nyF\u0014&^ncL\faWu#l\u0017fKn`J\n";
      m[16] = "\u0012o[|q\u0006\fgA39\u0006\u0016mYt0\u001dV^_x;\u001a\u001boYx";
      m[17] = "#\u0006e\u00055W?\u001cgY/C/\u001f,H(P)Z`B)Fb=@B)F-\u0016nN";
      m[18] = "\u0013Vmx\u000beKYrtmԟ)\u000bt'\u0001aTTmb\u0001\u001e";
      m[19] = "\"8hB\u0003cr/h9Ӷ\u000fpw'S\u0004h8$&T";
      m[20] = "=\u0017\u0018DF`|I\u0013C|bbG\u00131\u0000\t9N\nI\u00023pTW\u001d|6~\u0010SC\u0001e}\u0015\rx";
      m[21] = "\u001cCK?c)\u0013DX4\u00077M^Y\u0010f#WD5oki\\\u0002R&n#W8";
      m[22] = " _\"\u0007\u001d,h\f#\u0000x1t\u0016x\u0004\u0013&\u0019WqQBpgS\"\u0007\u0007K \u0003 WC5$Pv\u0012xrtR&V\u0006v'\u0004cm";
      m[23] = "h6@bp%8\"\u001a9Ae%<Gh$\u001ei=T`%nf:GkA";
      m[24] = "\n<g%J\u001aR3x),κ0a~z@\u001eM>g?@a";
      m[25] = "ay_FJd)*^A/`59:AS\u0003i8\u000bO\u001e89,Q\u0014/";
      m[26] = "1p~\u0016;?ag~mдSanl\\'i(t1\bYo&up\fh,?\u007fam";
      m[27] = "\u0005xW\u0011(eD&\\\u0016\u0012aC<OIiMU'AW\u007fGS:K--5K}\u001cDlk@z&\u0016y4V>[I`qVA";
      m[28] = ">\r\\~\u0007O\u007fSWy=BlRB>]&:TNsC\u001csN\u0013'=";
      m[29] = "}N\u00100*Ho^AdGX{Yj5![LHN9=ZpNMTx\u000eg\u0019\u001a=9Pl\u001e ";
      m[30] = "j&c[z\u0015\"ub\\\u001f\n.k]\brNi,#\f!\u0018,\u0017d\\#Hhi`\u000fu\rS.0\r%I-*c[`r";
      m[31] = "nG\bWCa)O\u0017\f%}6A\u000eQDn1M\u0003YH\u0000i\u0015WW@g!FVP%9a\u001a\u0003XBq2\u001b\u0004=";
      m[32] = "|c\ri\u00147$l\u0012erƨF>\u00146\u001e3;a\rs\u001eLzy\u0004q\u0013}9`\u000e`r";
      m[33] = "3K\u0001\u001eX\u001dc\\\u0001eǓqcU\u0013TDK*ON\u0000:";
      m[34] = "9F\u0005 5au\u001e\u0002+O\u001eBtbS\t\u0014I/\u0003ste~\u0011O+sn";
      m[35] = "\u0003\u001eg-\u0013KJ\u001b-&)M\\*-0RAT\u000eW4QF^\u000fh8\u0010AKrk!RSSC(8XB2";
      m[36] = ":\n'O~mj\u001d'4v\u0001l\u0004,\f&e:\n=W\u001c<!\u000en\u000exj/\u001f54";
      m[37] = "&g|a)3)`ojM-wx~m7C|wyyv q&knMsmbcd=|jqh\u0000";
      m[38] = "a4x7\u001aC1#xLİ/1*j}\u0006\u0015x07)x";
      m[39] = "f@VQvM.\u0013WV\u0013P2\u0014\u000fE~*f\u001cT\u0001(TbO\u0002D\u0013\u00132MR\u0000m\u0017a\u001b\u0017;";
      m[40] = "\fD\u001d\u001fi>D\u0017\u001c\u0018\f6X\td\u000f@4[\u001c^\u0011pY\f\u0018\u001fO7'\bKI\n\f`XI\u0019Nrd\u000b\u001f\\u54\tO\u0018\u000b1g_\n#";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = f(141373539301964L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(141373539301964L, 0L);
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
                     m[var4] = var19;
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
               var23 = f(141373539301964L, 0L);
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
         if (var8 != 'u' && var8 != 202 && var8 != 248 && var8 != 'O') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/bind/BindManagerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
