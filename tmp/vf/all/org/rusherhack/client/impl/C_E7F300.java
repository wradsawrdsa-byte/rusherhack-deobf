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
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_E7F300 extends ԁ<BindSetting> {
   private boolean å;
   private final Animation Ģ;
   private static final long j = C_D10D50.a(1429241151626921011L, 3575328245782273764L, MethodHandles.lookup().lookupClass()).a(256467617251322L);
   private static final String l;
   private static final long m;
   private static final Object[] q = new Object[52];
   private static final String[] r = new String[52];

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E7F300.j J
      // 03: ldc2_w 35205478128126
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 3115818532975062904
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 13: istore 6
      // 15: aload 0
      // 16: iload 1
      // 17: istore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: ldc2_w 3115455078775842841
      // 1d: lload 4
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/C_E7F300.å Z
      // 24: iload 6
      // 26: ifne f4
      // 29: ifeq ed
      // 2c: goto 3d
      // 2f: ldc2_w 3112875791284274824
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: iload 0
      // 3e: lookupswitch 121 3 256 48 259 48 261 48
      // 60: ldc2_w 3112875791284274824
      // 63: lload 4
      // 65: pop2
      // 66: pop2
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: aload 1
      // 6f: goto 80
      // 72: ldc2_w 3112875791284274824
      // 75: lload 4
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: bipush 0
      // 81: ifne 80
      // 84: ldc2_w 3115948652257068912
      // 87: lload 4
      // 89: pop2
      // 8a: pop2
      // 8b: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 8e: checkcast org/rusherhack/client/api/setting/BindSetting
      // 91: ldc2_w 3114520336245448730
      // 94: lload 4
      // 96: pop2
      // 97: pop2
      // 98: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // 9b: ldc2_w 3116167858562222745
      // 9e: lload 4
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // a5: aload 1
      // a6: goto d8
      // a9: ldc2_w 3112875791284274824
      // ac: lload 4
      // ae: pop2
      // af: pop2
      // b0: checkcast net/minecraft/class_151
      // b3: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6: athrow
      // b7: aload 1
      // b8: ldc2_w 3115948652257068912
      // bb: lload 4
      // bd: pop2
      // be: pop2
      // bf: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // c2: checkcast org/rusherhack/client/api/setting/BindSetting
      // c5: new org/rusherhack/client/api/bind/key/KeyboardKey
      // c8: dup
      // c9: iload 0
      // ca: invokespecial org/rusherhack/client/api/bind/key/KeyboardKey.<init> (I)V
      // cd: ldc2_w 3116167858562222745
      // d0: lload 4
      // d2: pop2
      // d3: pop2
      // d4: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // d7: aload 1
      // d8: bipush 0
      // d9: bipush 1
      // da: dup
      // db: pop2
      // dc: ldc2_w 3115455078775842841
      // df: lload 4
      // e1: pop2
      // e2: pop2
      // e3: putfield org/rusherhack/client/impl/C_E7F300.å Z
      // e6: bipush 4
      // e7: bipush 5
      // e8: ixor
      // e9: dup
      // ea: dup
      // eb: pop2
      // ec: ireturn
      // ed: aload 1
      // ee: iload 0
      // ef: iload 2
      // f0: iload 3
      // f1: invokespecial org/rusherhack/client/impl/C_A80DA6.keyTyped (III)Z
      // f4: ireturn
   }

   @Override
   public String Қ() {
      long var1 = j ^ 92098861084153L;
      long var10000 = -6974480806515673652L;
      boolean var3 = C_1842E9.Д();
      C_E7F300 var4 = this;

      label73: {
         try {
            if (!var3) {
               return var4.Қ();
            }

            long var15 = -6972942056784372706L;
            if (var4.å) {
               break label73;
            }
         } catch (class_151 var9) {
            long var10001 = -6974848984237264241L;
            throw a(var9);
         }

         return super.Қ();
      }

      long var16 = -6973634584022778005L;
      var16 = -6973713370357641693L;
      double var5;
      double var12 = var5 = this.Ģ.get();

      label52: {
         label68: {
            label50: {
               try {
                  double var28;
                  var13 = (var28 = var12 - 0.25) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                  if (!var3) {
                     break label50;
                  }

                  if (var13 < 0) {
                     break label68;
                  }
               } catch (class_151 var8) {
                  var16 = -6974848984237264241L;
                  throw a(var8);
               }

               double var29;
               var13 = (var29 = var5 - 0.5) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
            }

            label41: {
               label40: {
                  try {
                     if (!var3) {
                        break label40;
                     }

                     if (var13 < 0) {
                        break label41;
                     }
                  } catch (class_151 var7) {
                     var16 = -6974848984237264241L;
                     throw a(var7);
                  }

                  double var30;
                  var13 = (var30 = var5 - 0.75) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
               }

               if (var13 < 0) {
                  var16 = -6972813588141105165L;
                  var10 = BindManagerBase.$("'");
               } else {
                  var16 = -6974780255971953635L;
                  var10 = C_86EDD6.p(">");
               }
               break label52;
            }

            var16 = -6974780255971953635L;
            var10 = C_86EDD6.p("o");
            break label52;
         }

         var16 = -6972813588141105165L;
         var10 = "T";
      }

      var16 = -6972813588141105165L;
      String var14 = BindManagerBase.$(l);
      int var10003 = 3 >> 1;
      Object[] var25 = new Object[3 >> 1];
      int var26 = 1;
      var26 = 5 >> 3;
      boolean var10005 = true;
      var25[var26] = var10;
      return a<"K">(var14, var25, -6971636528815450372L, var1);
   }

   @Subscribe
   private void ɻ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E7F300.j J
      // 03: ldc2_w 124113760057882
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3973920246793876324
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -3974705537298701748
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 21: iload 4
      // 23: ifne 6e
      // 26: bipush 3
      // 27: bipush 5
      // 28: iand
      // 29: dup
      // 2a: dup
      // 2b: pop2
      // 2c: if_icmpne b8
      // 2f: goto 3f
      // 32: ldc2_w -3974575175823170196
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aload 1
      // 40: iload 4
      // 42: ifne 72
      // 45: goto 55
      // 48: ldc2_w -3974575175823170196
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: ldc2_w -3974425542340506627
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: getfield org/rusherhack/client/impl/C_E7F300.å Z
      // 5e: goto 6e
      // 61: ldc2_w -3974575175823170196
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: ifeq b8
      // 71: aload 1
      // 72: ldc2_w -3973790947900971884
      // 75: lload 2
      // 76: pop2
      // 77: pop2
      // 78: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 7b: checkcast org/rusherhack/client/api/setting/BindSetting
      // 7e: new org/rusherhack/client/api/bind/key/MouseKey
      // 81: dup
      // 82: aload 0
      // 83: ldc2_w -3974151970896898744
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 8c: invokespecial org/rusherhack/client/api/bind/key/MouseKey.<init> (I)V
      // 8f: ldc2_w -3973711105300649603
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 98: aload 0
      // 99: aload 1
      // 9a: bipush 3
      // 9b: bipush 3
      // 9c: ixor
      // 9d: bipush 3
      // 9e: bipush 5
      // 9f: iand
      // a0: dup_x2
      // a1: dup
      // a2: pop2
      // a3: ldc2_w -3974425542340506627
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: putfield org/rusherhack/client/impl/C_E7F300.å Z
      // ac: bipush 1
      // ad: dup
      // ae: pop2
      // af: ldc2_w -3974143624643117686
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // b8: return
   }

   @Override
   public boolean ф() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public String Ъ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E7F300.j J
      // 03: ldc2_w 36741303234324
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6762046112877107602
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 44
      // 17: ldc2_w 6761680457840566003
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_E7F300.å Z
      // 20: ifeq 43
      // 23: goto 33
      // 26: ldc2_w 6762481826880483426
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: ldc ""
      // 35: areturn
      // 36: ldc2_w 6762481826880483426
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aload 0
      // 44: ldc2_w 6761050536330703258
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 4d: checkcast org/rusherhack/client/api/setting/BindSetting
      // 50: ldc2_w 6761925712872371673
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/client/api/setting/BindSetting.getDisplayValue ()Ljava/lang/String;
      // 59: areturn
   }

   public C_E7F300(PanelBase<?> var1, C_007646 var2, BindSetting var3) {
      long var4 = j ^ 7531274732888L;
      int var10002 = 3 & 4;
      super(var1, var2, var3);
      int var10004 = 1;
      long var10003 = 4006645927425012927L;
      this.å = (boolean)var10002;
      var10003 = 4006318583024628382L;
      Animation var10001 = new Animation(Easing.LINEAR, m);
      var10002 = 2 ^ 3;
      var10004 = 2 ^ 3;
      var10003 = 4006375203841969752L;
      var10001 = var10001.setLoop((boolean)var10002);
      long var11 = 4006089288154695830L;
      this.Ģ = var10001.play();
      long var8 = 4007065297843392637L;
      long var12 = 4005301770615983843L;
      C_D4316F.Վ.subscribe(this);
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E7F300.j J
      // 003: ldc2_w 138481835928491
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2781108451850374242
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2780601274661487323
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 029: iload 8
      // 02b: ifeq 0d3
      // 02e: ifeq 0c7
      // 031: goto 042
      // 034: ldc2_w -2781405994061761315
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: iload 0
      // 043: iload 8
      // 045: ifeq 0d3
      // 048: goto 059
      // 04b: ldc2_w -2781405994061761315
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ifne 0c7
      // 05c: goto 06d
      // 05f: ldc2_w -2781405994061761315
      // 062: lload 6
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: ldc2_w -2780678008464663988
      // 072: lload 6
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/C_E7F300.å Z
      // 079: iload 8
      // 07b: ifeq 0d3
      // 07e: goto 08f
      // 081: ldc2_w -2781405994061761315
      // 084: lload 6
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ifne 0c7
      // 092: goto 0a3
      // 095: ldc2_w -2781405994061761315
      // 098: lload 6
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: aload 5
      // 0a5: dup
      // 0a6: bipush 4
      // 0a7: bipush 5
      // 0a8: ixor
      // 0a9: dup
      // 0aa: dup
      // 0ab: pop2
      // 0ac: ldc2_w -2780678008464663988
      // 0af: lload 6
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: putfield org/rusherhack/client/impl/C_E7F300.å Z
      // 0b6: goto 139
      // 0b9: ldc2_w -2781405994061761315
      // 0bc: lload 6
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: ldc2_w -2780678008464663988
      // 0cc: lload 6
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: getfield org/rusherhack/client/impl/C_E7F300.å Z
      // 0d3: iload 8
      // 0d5: ifeq 136
      // 0d8: ifeq 137
      // 0db: goto 0ec
      // 0de: ldc2_w -2781405994061761315
      // 0e1: lload 6
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: aload 5
      // 0ee: ldc2_w -2780041223866141403
      // 0f1: lload 6
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0f8: checkcast org/rusherhack/client/api/setting/BindSetting
      // 0fb: new org/rusherhack/client/api/bind/key/MouseKey
      // 0fe: dup
      // 0ff: iload 0
      // 100: invokespecial org/rusherhack/client/api/bind/key/MouseKey.<init> (I)V
      // 103: ldc2_w -2779978957339969332
      // 106: lload 6
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 10d: aload 5
      // 10f: bipush 3
      // 110: bipush 2
      // 111: ishr
      // 112: bipush 3
      // 113: bipush 1
      // 114: ishr
      // 115: dup_x2
      // 116: dup
      // 117: pop2
      // 118: ldc2_w -2780678008464663988
      // 11b: lload 6
      // 11d: pop2
      // 11e: pop2
      // 11f: putfield org/rusherhack/client/impl/C_E7F300.å Z
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: goto 136
      // 128: ldc2_w -2781405994061761315
      // 12b: lload 6
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/C_E7F300.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: ireturn
      // 137: aload 5
      // 139: dload 1
      // 13a: dload 3
      // 13b: iload 0
      // 13c: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 13f: ireturn
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = j ^ 75412750277529L;
      long var10003 = -6243708310595115132L;
      PanelBase var10002 = this.getPanel();
      var10003 = -6242245264086665565L;
      var10002.getRenderer();
      long var10 = -6243708310595115132L;
      PanelBase var10001 = this.getPanel();
      long var11 = -6242152829685070276L;
      var10001.getFontRenderer();
      super.render(var1, var2, var4);
   }

   static {
      j();
      long var5 = j ^ 71490296341265L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("\b\u0094´:_ò¸ìÝÍ0\u0093G8\u0011>".getBytes("ISO-8859-1"));
      String var12 = b(var9).intern();
      byte var10001 = -1;
      l = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7369715333976588010L;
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
      long var14 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      var10001 = -1;
      m = var14;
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

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 34;
               case 2 -> 31;
               case 3 -> 29;
               case 4 -> 11;
               case 5 -> 62;
               case 6 -> 32;
               case 7 -> 48;
               case 8 -> 13;
               case 9 -> 39;
               case 10 -> 61;
               case 11 -> 7;
               case 12 -> 9;
               case 13 -> 25;
               case 14 -> 35;
               case 15 -> 41;
               case 16 -> 38;
               case 17 -> 47;
               case 18 -> 58;
               case 19 -> 49;
               case 20 -> 27;
               case 21 -> 22;
               case 22 -> 52;
               case 23 -> 5;
               case 24 -> 18;
               case 25 -> 28;
               case 26 -> 54;
               case 27 -> 43;
               case 28 -> 6;
               case 29 -> 19;
               case 30 -> 17;
               case 31 -> 45;
               case 32 -> 57;
               case 33 -> 60;
               case 34 -> 8;
               case 35 -> 0;
               case 36 -> 55;
               case 37 -> 24;
               case 38 -> 36;
               case 39 -> 63;
               case 40 -> 23;
               case 41 -> 53;
               case 42 -> 42;
               case 43 -> 15;
               case 44 -> 46;
               case 45 -> 30;
               case 46 -> 59;
               case 47 -> 14;
               case 48 -> 21;
               case 49 -> 16;
               case 50 -> 40;
               case 51 -> 1;
               case 52 -> 2;
               case 53 -> 44;
               case 54 -> 50;
               case 55 -> 56;
               case 56 -> 20;
               case 57 -> 10;
               case 58 -> 12;
               case 59 -> 3;
               case 60 -> 26;
               case 61 -> 51;
               case 62 -> 33;
               default -> 37;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      q[0] = "cj\u0004XTj\u007fp\u0006\u0004N~osM\u0015Jviv\u0017XOr|tMɕ";
      q[1] = boolean.class;
      r[1] = "java/lang/Boolean";
      q[2] = "j*\\CLxv0^\u001fVlf3\u0015\u000eRd`6OCW`u4\u0015Ϛ";
      q[3] = "\u0013XH!la\u0013X_}`n\t\u0013_c`{\u000eb\r:0";
      q[4] = "{\u001ffq\tng\u0005d-\u0013zw\u0006/<\u0017rq\u0003uq\u0012vd\u0001/ϗ";
      q[5] = "hV\u0011j\u001dVcY\u0000%`Np^\tl";
      q[6] = "[S$^[\fGI&\u0002A\u0018WJm\u0013F\u000bQ\u000f\"\u001e@\u0014UU*\u001fGWuO*\u001dH\r]N-";
      q[7] = double.class;
      r[7] = "java/lang/Double";
      q[8] = "\u0014@;/1<\bZ9s+(\u0018Yrb,;\u001e\u001c>h--Up5o'\u0004\u001a\\=f&;9S/d";
      q[9] = "!\u0010w\u007f/1T0|p>~5>w{:$A";
      q[10] = "\u0017V1\u001e]\u0013\u000bL3BG\u0007\u001bOxS@\u0014\u001d\n3FJ\b\f\n\u0013FJ\b\ff#C";
      q[11] = "f'a^Cem(p\u0011\"kf#tK";
      q[12] = void.class;
      r[12] = "java/lang/Void";
      q[13] = "(,Bkvh46@7l|$5\u000b&ko\"pD+mp&*L*j3\u0002?V,jz";
      q[14] = "J0t?\u001f_V*vc\u0005KF)=r\u0001C@,g?в";
      q[15] = "@_C_.m\\EA\u00034yLF\n\u00120qJCP_5u_A\nհ";
      q[16] = "L'\u0002\u0002\b\u007fP=\u0000^\u0012k@>KO\u0015xF{\u0016I\u000e~J;\u0002\u0002)oW!\fB\u001d";
      q[17] = "\u0003Pu!vE\u001fJw}lQ\u000fI<lhY\tLf!e@\u0005\fajpD\u0005Lu!FY\u0002FAjpD\u0005Lu";
      q[18] = "] 6\rl$A:4Qv0Q9\u007f@r8W<%\rw<B>\u007fž";
      q[19] = "{R\u0006X\u0010'gH\u0004\u0004\n3wKO\u0015\u000e;qN\u0015X\u0003\"}\u000e\u0004\u0000\u0007<`SO\u0015\u000e;qN\u0015X\u000b<dU\u0015X'$qN\u0015;\r'gEE=\u0007+";
      q[20] = int.class;
      r[20] = "java/lang/Integer";
      q[21] = "J\u000blCA\u0018V\u0011n\u001f[\fF\u0012%\u000e\\\u001f@Wn\u001bV\u0003QW\u007f\u0014C\b\u000b<}\b]\u0019f\u0018e\u000eV\u0001I\u0018i\u0001V";
      q[22] = "w@lH{1kZn\u0014a%{Y%\u0005e-}\\\u007fHh4q\u001c~\u000f'4y\\n\n'\u0014y\\n\n@0}_I\u0007z!";
      q[23] = "g\u0014\u0014_)\u0004{\u000e\u0016\u00033\u0010k\r]\u00127\u0018m\b\u0007_:\u0001aH\u0006\u0018u\u0001i\b\u0016\u001du!i\b\u0016\u001d\u0019\u0010{\u0003";
      q[24] = "|O~m\t^`U|1\u0013JpV7 \u0017BvSmm\u001a[z\u0013k&\u0015OvO7%\u0014Eg\u0013P\u0005\u0014Ego|-\u001fNaXk";
      q[25] = "iG\u0013:\u0019\u0019u]\u0011f\u0003\re^Zw\u0007\u0005c[\u0000:\n\u001co\u001b\u0006q\u0005\bcGZ]9\thQ\u0011f\u000e\u001e4q";
      q[26] = "\u0017\u0004\u000fS-2\u000b\u001e\r\u000f7&\u001b\u001dF\u001e05\u001dX\n\u00141#V\u001d\r\u0004q\t\r\u001a\u00046:>";
      q[27] = "\u001aUl),\t\u0015V1Sёg\u000eO+\")[\u0018\u00179S";
      q[28] = "=$u\"4P|uz$JB\u0004~*\u007f!@i='`!+>%)v!F}(6vJ";
      q[29] = "&T\"\t@\u0018q\f%\f,\f'N\u0007ZP\u0002-TN]S\u001dv[7QU\u001ft2";
      q[30] = "W\n_X\u000f\f\u000fJ\u0013\u0000b\u001a\u0015\\\u0015\u000f\u0018\u0000\u0002[n[\u0018^\u001aM\u0004_\u000f\u0001V6^\u0019\u001b\f\u0005[\u0001X\u001f\u000eh";
      q[31] = "Pky%VK\u0012'90+\u000bj 0g\u0013\u0011V ?f@sQkxgIOQdy4+";
      q[32] = "ruw'HWp'dx5͎\u001ep5uJ\t{-2nP1#qba\rT~vy{5N\u007f0xz\tX'\"\t";
      q[33] = "VW0u#\u000f\u0017\u0006?s]\u0099oHo7,\u0010S^7%";
      q[34] = "\u00007\u007f\u000fy\tWox\n\u0015\u001d\u0001-YJi\u000e\u000b7\u0013[j\fP8jWl\u000eRQ";
      q[35] = "W+oA\tqZ<,\u0000h;jmm\u0005PuVmb\u0004\u0003\u0017Q&%\u0005\n+Q)$Vh";
      q[36] = "\u0012lw{w\rF0(nO\u0019\u0014.\u0002j4\u000e\u001d;?U&\u0012\u0004?N0?NA0r00O\u0012R";
      q[37] = "\u0002\"\rzWXQt\u000b\u007f1Z\u0001f'tWJ\u0001~\bp]!\u0013{\u0011lU\u001d\u0005#\u0003\u001d\u0001\\\u0015w\u0001p^\u001d\u0011ul";
      q[38] = "\u0012@8\u000b&u\u001dCeqſ\u001b\u0006Z\u007f\u0000#'\u0010\u0002mq";
      q[39] = "Pa\u001e\";\u0014_ \u0019*FԠa#I~z\u000b\f{\t2\"";
      q[40] = "\u0001)?^A_\t:#\u000e3Ƨh!a\u0001XR\u00179<\u000f]";
      q[41] = "\u0005\u001d\u0002W>/DB\u000e\u0007G%]\u0017\u0001f{>KO\t\u0014:aG\u001fp";
      q[42] = "\u00180L&={\u00176\u000f1V\u007f\u001b-i70}\u0012Q^24iH3\u000e0g!v";
      q[43] = "3\u000f<&Fj+R2#;n4C\u0001$_h4?`7\u0004g\"Ud [+Y\u000f\"4Vx4Pc0T\u0015";
      q[44] = "\u001d\u0001v\u001br\u000b\\^zK\u000b\u0016L\u001e\u0004\u00177\u0012^ZaJ0\tDb";
      q[45] = "\u0005\u0000{?\u001bOQ\u000ffm\u007f5u*KN%q\u0005\u0000{?\u001bOQ\u000ffm";
      q[46] = "\u0010b~\u0000IuQ=rP0|A}HVW\u007f,~mLAc\u0010h5^0;Os=HBz\u0010\u007fm1";
      q[47] = "q\u0012\u0014\u0005]00C\u001b\u0003#šHNIH\u00122:\u000f\u0016DB";
      q[48] = ".S\f\u0012e\u000e~Q_Z[\u0003,C \f=\u0010\u001bR\b\u00076\u0016,En\u0004$\t8\u0005\u0004\u0001$\u0017;?";
      q[49] = "L*>\u0007\"/\u001c(mO\u001c\"N:\u0006\u0013z!N<1\u0004\u001c-F a\u0002-/\\$a~";
      q[50] = "q$\u0004-\u0003\u0011q+\u0005~aC-.Y|\u001d-q$\u0004-\u0003\u0011q+\u0005~a\u0013z*G-\u0001O3+Y\u0015Z]rl^)ZRs?<";
      q[51] = "V\u007f<\u001bv#Gz3J\nSqK\u00022LYz\u0010?\u0014hrK!.\u0011g#";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = H(787716112398090L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(787716112398090L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = H(787716112398090L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 'd' && var8 != 234 && var8 != 228) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E7F300" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
