package org.rusherhack.client.api.events.internal;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventKeybindPress extends Event {
   private final EventKeybindPress$Type ƍ;
   private final int Σ;
   private static final long a = C_D10D50.a(-7747480134307863778L, 5086720331159098675L, MethodHandles.lookup().lookupClass()).a(4590135764684L);
   private static final Object[] b = new Object[20];
   private static final String[] d = new String[20];

   public EventKeybindPress(EventMouse$Key var1) {
      long var2 = a ^ 9782785939174L;
      long var10001 = 6035412750894277497L;
      this(EventKeybindPress$Type.MOUSE, var1.getButton());
   }

   public boolean doesMatch(IKey param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/events/internal/EventKeybindPress.a J
      // 003: ldc2_w 64334235897873
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6139996692549496254
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/events/internal/EventRusherHack.Ѥ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof org/rusherhack/client/api/bind/key/GLFWKey
      // 01b: aload 4
      // 01d: ifnonnull 04b
      // 020: ifne 047
      // 023: goto 033
      // 026: ldc2_w 6139911205591895998
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: bipush 3
      // 034: bipush 3
      // 035: ixor
      // 036: bipush 1
      // 037: dup
      // 038: pop2
      // 039: ireturn
      // 03a: ldc2_w 6139911205591895998
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 0
      // 048: instanceof org/rusherhack/client/api/bind/key/KeyboardKey
      // 04b: aload 4
      // 04d: ifnonnull 0fa
      // 050: ifeq 0f6
      // 053: goto 063
      // 056: ldc2_w 6139911205591895998
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: aload 1
      // 064: aload 4
      // 066: ifnonnull 0af
      // 069: goto 079
      // 06c: ldc2_w 6139911205591895998
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: ldc2_w 6139082320752804476
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield org/rusherhack/client/api/events/internal/EventKeybindPress.ƍ Lorg/rusherhack/client/api/events/internal/EventKeybindPress$Type;
      // 082: ldc2_w 6139165420140730207
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getstatic org/rusherhack/client/api/events/internal/EventKeybindPress$Type.KEYBOARD Lorg/rusherhack/client/api/events/internal/EventKeybindPress$Type;
      // 08b: if_acmpne 0f1
      // 08e: goto 09e
      // 091: ldc2_w 6139911205591895998
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: aload 1
      // 09f: goto 0af
      // 0a2: ldc2_w 6139911205591895998
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: ldc2_w 6139032801140057125
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/api/events/internal/EventKeybindPress.Σ I
      // 0b8: aload 0
      // 0b9: checkcast org/rusherhack/client/api/bind/key/KeyboardKey
      // 0bc: ldc2_w 6139193838270684039
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 0c5: aload 4
      // 0c7: ifnonnull 0f3
      // 0ca: if_icmpne 0f1
      // 0cd: goto 0dd
      // 0d0: ldc2_w 6139911205591895998
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: bipush 4
      // 0de: bipush 5
      // 0df: ixor
      // 0e0: dup
      // 0e1: dup
      // 0e2: pop2
      // 0e3: ireturn
      // 0e4: ldc2_w 6139911205591895998
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: bipush 0
      // 0f2: bipush 1
      // 0f3: dup
      // 0f4: pop2
      // 0f5: ireturn
      // 0f6: aload 0
      // 0f7: instanceof org/rusherhack/client/api/bind/key/MouseKey
      // 0fa: aload 4
      // 0fc: ifnonnull 1a9
      // 0ff: ifeq 1a5
      // 102: goto 112
      // 105: ldc2_w 6139911205591895998
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: aload 1
      // 113: aload 4
      // 115: ifnonnull 15e
      // 118: goto 128
      // 11b: ldc2_w 6139911205591895998
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: ldc2_w 6139082320752804476
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: getfield org/rusherhack/client/api/events/internal/EventKeybindPress.ƍ Lorg/rusherhack/client/api/events/internal/EventKeybindPress$Type;
      // 131: ldc2_w 6139854953467258254
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getstatic org/rusherhack/client/api/events/internal/EventKeybindPress$Type.MOUSE Lorg/rusherhack/client/api/events/internal/EventKeybindPress$Type;
      // 13a: if_acmpne 1a0
      // 13d: goto 14d
      // 140: ldc2_w 6139911205591895998
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: aload 1
      // 14e: goto 15e
      // 151: ldc2_w 6139911205591895998
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: checkcast net/minecraft/class_151
      // 15a: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15d: athrow
      // 15e: ldc2_w 6139032801140057125
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: getfield org/rusherhack/client/api/events/internal/EventKeybindPress.Σ I
      // 167: aload 0
      // 168: checkcast org/rusherhack/client/api/bind/key/GLFWKey
      // 16b: ldc2_w 6139193838270684039
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 174: aload 4
      // 176: ifnonnull 1a2
      // 179: if_icmpne 1a0
      // 17c: goto 18c
      // 17f: ldc2_w 6139911205591895998
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_151
      // 188: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18b: athrow
      // 18c: bipush 2
      // 18d: bipush 3
      // 18e: ixor
      // 18f: dup
      // 190: dup
      // 191: pop2
      // 192: ireturn
      // 193: ldc2_w 6139911205591895998
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: checkcast net/minecraft/class_151
      // 19c: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19f: athrow
      // 1a0: bipush 0
      // 1a1: bipush 1
      // 1a2: dup
      // 1a3: pop2
      // 1a4: ireturn
      // 1a5: bipush 0
      // 1a6: bipush 1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: ireturn
   }

   public int getKeyCode() {
      long var1 = a ^ 127969987659348L;
      long var10001 = 4861485367297290848L;
      return this.Σ;
   }

   public EventKeybindPress$Type getType() {
      long var1 = a ^ 129268270318332L;
      long var10001 = 567218031156547729L;
      return this.ƍ;
   }

   public EventKeybindPress(EventKeybindPress$Type param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/internal/EventKeybindPress.a J
      // 03: ldc2_w 123370104902999
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: iload 2
      // 0a: istore 0
      // 0b: astore 2
      // 0c: ldc2_w 1185551450692659448
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/internal/EventRusherHack.Ѥ ()[Ljava/lang/String;
      // 15: iload 0
      // 16: aload 2
      // 17: dup_x1
      // 18: aload 1
      // 19: aload 2
      // 1a: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 1d: putfield org/rusherhack/client/api/events/internal/EventKeybindPress.ƍ Lorg/rusherhack/client/api/events/internal/EventKeybindPress$Type;
      // 20: putfield org/rusherhack/client/api/events/internal/EventKeybindPress.Σ I
      // 23: astore 5
      // 25: aload 5
      // 27: ifnull 61
      // 2a: ldc2_w 1185163230096919536
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 33: ifeq 57
      // 36: goto 46
      // 39: ldc2_w 1185310932461325048
      // 3c: lload 3
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast net/minecraft/class_151
      // 42: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45: athrow
      // 46: bipush 0
      // 47: goto 58
      // 4a: ldc2_w 1185310932461325048
      // 4d: lload 3
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/api/events/internal/EventKeybindPress.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: bipush 1
      // 58: ldc2_w 1185484049661208694
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 61: return
   }

   public EventKeybindPress(EventKeyboard var1) {
      long var2 = a ^ 96366539146757L;
      long var10001 = -4384571671117627061L;
      this(EventKeybindPress$Type.KEYBOARD, var1.getKey());
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 53;
               case 1 -> 14;
               case 2 -> 50;
               case 3 -> 47;
               case 4 -> 11;
               case 5 -> 44;
               case 6 -> 12;
               case 7 -> 48;
               case 8 -> 61;
               case 9 -> 32;
               case 10 -> 16;
               case 11 -> 15;
               case 12 -> 5;
               case 13 -> 42;
               case 14 -> 19;
               case 15 -> 33;
               case 16 -> 46;
               case 17 -> 43;
               case 18 -> 49;
               case 19 -> 17;
               case 20 -> 1;
               case 21 -> 38;
               case 22 -> 62;
               case 23 -> 58;
               case 24 -> 28;
               case 25 -> 56;
               case 26 -> 24;
               case 27 -> 6;
               case 28 -> 34;
               case 29 -> 29;
               case 30 -> 31;
               case 31 -> 23;
               case 32 -> 36;
               case 33 -> 8;
               case 34 -> 13;
               case 35 -> 3;
               case 36 -> 55;
               case 37 -> 18;
               case 38 -> 9;
               case 39 -> 0;
               case 40 -> 37;
               case 41 -> 59;
               case 42 -> 20;
               case 43 -> 22;
               case 44 -> 63;
               case 45 -> 40;
               case 46 -> 25;
               case 47 -> 52;
               case 48 -> 27;
               case 49 -> 41;
               case 50 -> 45;
               case 51 -> 54;
               case 52 -> 26;
               case 53 -> 60;
               case 54 -> 21;
               case 55 -> 57;
               case 56 -> 51;
               case 57 -> 39;
               case 58 -> 30;
               case 59 -> 35;
               case 60 -> 7;
               case 61 -> 4;
               case 62 -> 2;
               default -> 10;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "94t4\u000fw%.vh\u0015c5-=y\u0011k3(g4\u001cr?hvl\u0018l\"5=s\u0013v34}{\u0011,\u00130vt\tI3?qs\u0013f\u00064vi\u000e&\u0002?c\u007f";
      b[1] = "=?i>V=!%kbL)1& sH!7#z>E8;ckfA&&> yJ<7?`qHf\u0017;k~P\u000374lyJ,\u0002?kcW";
      b[2] = int.class;
      d[2] = "java/lang/Integer";
      b[3] = "\u0005\u001ev3\u001a\"\u0005\u001eao\u0016-\u001fUaq\u00168\u0018$3(F";
      b[4] = "(`6_t\u000e4z4\u0003n\u001a$y\u007f\u0012j\u0012\"|%_g\u000b.<4\u0007c\u00153a\u007f\u0018h\u000f\"`?\u0010jU\u0002d4\u001fr)2a9\u0014t3&q:";
      b[5] = "hI4=\u0003>\u001di?2\u0012q`q,5\u001b8\b";
      b[6] = "\u00168\u0003Uc\\\n\"\u0001\tyH\u001a!J\u0018}@\u001c$\u0010UpY\u0010d\u0006\u0012\u007fMW!\u0001\u0002?n5\f30tP";
      b[7] = "\u00170\"\u0007wA\u000b* [mU\u001b)kJjF\u001dl6Lq@\u0011,\"\u0007VQ\f6,Gb";
      b[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      b[9] = void.class;
      d[9] = "java/lang/Void";
      b[10] = "hBuD/\u001bcMd\u000bN\u0015hF`Q";
      b[11] = "ps\u001f!X\u0017)x\u001et=շM#\u0019\u007f_\u0013?`X \u0006v";
      b[12] = "D_\u0019]\te\u0012E\u0012;|Gpf&;Pb_[[^\u0006xT";
      b[13] = "ghFLh\b`nVI\u0011\r^h\\\u0015(X%b^\u001e`dd2\u0007\u0017-\u001fn0\f_\u0011";
      b[14] = "\u0018\u000eA\u007f\u0000>F\u0013_zyѬ\"EE1\u0000<\\\u001eP D\u0000";
      b[15] = "\u0016\bG\u000eZ$O\u0003F[?ơ+XAP] Y\u001b\u0000\u000f\u0004E\u0015\u001a@\n\u000e&\u001b]\u0005\u000f?";
      b[16] = "\u0019>\u001b<\\:\u001e8\u000b9%Ͻ =\u0019$\u001f?\u0011y\n#F";
      b[17] = "4C_}\u0005t3EOx|Ɲ\r\u0010Gm\u001a(hF]f";
      b[18] = "}\nT<O1+\u0010_Z<\u0019E\"a\u0013%\u0018\u0014\u0001D(\u0019dqW^#";
      b[19] = "\\\u0017~P-L\u001c\u0007qQ\u0011J\r\u0017Y@`n\u0007\u0007w-(]\u001aQs\u001clN\u001d\b\u001a";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = f(752905941339021L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(752905941339021L, 0L);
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
                     b[var4] = var19;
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
               var23 = f(752905941339021L, 0L);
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
         if (var8 != 'c' && var8 != 250 && var8 != 200 && var8 != 'l') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/events/internal/EventKeybindPress" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
