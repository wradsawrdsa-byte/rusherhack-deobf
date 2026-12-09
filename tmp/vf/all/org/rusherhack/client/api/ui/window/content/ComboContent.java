package org.rusherhack.client.api.ui.window.content;

import it.unimi.dsi.fastutil.Pair;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ComboContent extends WindowContent {
   private final List<Pair<WindowContent, ComboContent$AnchorSide>> ų = new ArrayList<>();
   private WindowView Л;
   private static final long a = C_D10D50.a(909728456914695029L, -6599589638041853837L, MethodHandles.lookup().lookupClass()).a(271332839779158L);
   private static final Object[] c = new Object[61];
   private static final String[] d = new String[61];

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 34724392062987L;
      long var10001 = 3538864609566424215L;
      var10001 = 3539223468188112457L;
      Iterator var10;
      Iterator var10000 = var10 = this.ų.iterator();

      try {
         while (true) {
            var10001 = 3538785636080114544L;
            if (!var10000.hasNext()) {
               return;
            }

            var10001 = 3536102269858772234L;
            Pair var11 = (Pair)var10.next();
            var10001 = 3535916296916768393L;
            WindowContent var12 = (WindowContent)var11.left();
            long var10004 = 3538039874228036987L;
            var12.mouseReleased(var1, var3, var5);
            var10000 = var10;
         }
      } catch (class_151 var9) {
         var10001 = 3538700377737896829L;
         throw a(var9);
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      long var7 = a ^ 4884309682272L;
      long var10000 = -3929857642001186526L;
      int[] var12 = WindowContent.ǭ();
      long var10002 = -3929520996906793732L;
      var10002 = -3929739100032930270L;
      Iterator var11 = this.ų.iterator();
      int[] var9 = var12;

      while (true) {
         long var10001 = -3929582897378778341L;
         if (!var11.hasNext()) {
            boolean var20 = true;
            return false;
         }

         var10001 = -3928869908671853215L;
         Pair var13 = (Pair)var11.next();
         var10001 = -3929106148300689694L;
         WindowContent var14 = (WindowContent)var13.left();
         long var10004 = -3929930335687496536L;
         int var15 = var14.mouseScrolled(var1, var3, var5);

         while (var15 != 0) {
            var15 = 4 ^ 5;
            int var19 = 4 ^ 5;
            if (var9 == null) {
               return (boolean)var15;
            }
         }
      }
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/ComboContent.a J
      // 03: ldc2_w 6664563429641
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8079269943718115403
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.ǭ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8077784867203227488
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/window/content/ComboContent.Л Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 1c: aload 3
      // 1d: ifnonnull 4d
      // 20: ifnull 59
      // 23: goto 33
      // 26: ldc2_w 8077738808088060543
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/window/content/ComboContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 8077784867203227488
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/ui/window/content/ComboContent.Л Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 3d: goto 4d
      // 40: ldc2_w 8077738808088060543
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/ui/window/content/ComboContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: ldc2_w 8077697631163856319
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getViewWidth ()D
      // 56: dconst_1
      // 57: dsub
      // 58: dreturn
      // 59: dconst_0
      // 5a: dreturn
   }

   @Override
   public boolean charTyped(char var1) {
      long var2 = a ^ 19938033394280L;
      long var10000 = 251710203303856938L;
      int[] var7 = WindowContent.ǭ();
      long var10002 = 252095107178712820L;
      var10002 = 251873138327692330L;
      Iterator var6 = this.ų.iterator();
      int[] var4 = var7;

      while (true) {
         long var10001 = 251998717872662803L;
         if (!var6.hasNext()) {
            boolean var16 = true;
            return false;
         }

         var10001 = 248208089751897961L;
         Pair var8 = (Pair)var6.next();
         var10001 = 248002087237264618L;
         WindowContent var9 = (WindowContent)var8.left();
         var10002 = 247903376118532815L;
         int var10 = var9.charTyped(var1);

         while (var10 != 0) {
            var10 = 3 >> 1;
            int var15 = 3 >> 1;
            if (var4 == null) {
               return (boolean)var10;
            }
         }
      }
   }

   @Override
   public void renderContent(double param1, double param3, WindowView param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/content/ComboContent.a J
      // 003: ldc2_w 26675564228739
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w 5878687869159528897
      // 00f: lload 6
      // 011: invokedynamic R (JJ)[I bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 9
      // 018: dup
      // 019: ldc2_w 2.0
      // 01c: aload 9
      // 01e: dup_x2
      // 01f: aload 5
      // 021: ldc2_w 5877215950818033386
      // 024: lload 6
      // 026: invokedynamic t (Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/view/WindowView;JJ)V bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: pop2
      // 02c: dconst_0
      // 02d: dstore 11
      // 02f: dconst_0
      // 030: dstore 13
      // 032: ldc2_w 5878075713478510398
      // 035: lload 6
      // 037: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: dstore 15
      // 03e: ldc2_w 5878075713478510398
      // 041: lload 6
      // 043: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: dstore 17
      // 04a: bipush 5
      // 04b: bipush 3
      // 04c: ishr
      // 04d: bipush 1
      // 04e: dup
      // 04f: pop2
      // 050: istore 0
      // 051: ldc2_w 5878487562408041503
      // 054: lload 6
      // 056: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 5878850252141655745
      // 05e: lload 6
      // 060: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 10
      // 067: astore 8
      // 069: aload 10
      // 06b: ldc2_w 5878408210813369336
      // 06e: lload 6
      // 070: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ifeq 103
      // 078: aload 10
      // 07a: ldc2_w 5880229492209227138
      // 07d: lload 6
      // 07f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: checkcast it/unimi/dsi/fastutil/Pair
      // 087: dup
      // 088: astore 19
      // 08a: ldc2_w 5880046302539511297
      // 08d: lload 6
      // 08f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: instanceof org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 097: aload 8
      // 099: ifnonnull 12d
      // 09c: ifne 0fb
      // 09f: goto 0ad
      // 0a2: ldc2_w 5878317815690281973
      // 0a5: lload 6
      // 0a7: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: dload 17
      // 0af: aload 19
      // 0b1: ldc2_w 5880046302539511297
      // 0b4: lload 6
      // 0b6: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0be: ldc2_w 5878987223003163696
      // 0c1: lload 6
      // 0c3: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 2.0
      // 0cb: dadd
      // 0cc: dsub
      // 0cd: dstore 17
      // 0cf: aload 8
      // 0d1: ifnull 069
      // 0d4: ldc2_w 5879221176116454565
      // 0d7: lload 6
      // 0d9: invokedynamic R (JJ)Z bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ifeq 0f0
      // 0e1: bipush 0
      // 0e2: goto 0f1
      // 0e5: ldc2_w 5878317815690281973
      // 0e8: lload 6
      // 0ea: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: bipush 1
      // 0f1: ldc2_w 5878758732679473992
      // 0f4: lload 6
      // 0f6: invokedynamic R (ZJJ)V bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iinc 0 1
      // 0fe: aload 8
      // 100: ifnull 069
      // 103: dload 17
      // 105: iload 0
      // 106: i2d
      // 107: ddiv
      // 108: dstore 17
      // 10a: aload 9
      // 10c: ldc2_w 5878487562408041503
      // 10f: lload 6
      // 111: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w 5878850252141655745
      // 119: lload 6
      // 11b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: dup
      // 121: astore 10
      // 123: ldc2_w 5878408210813369336
      // 126: lload 6
      // 128: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ifeq 284
      // 130: aload 10
      // 132: ldc2_w 5880229492209227138
      // 135: lload 6
      // 137: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: checkcast it/unimi/dsi/fastutil/Pair
      // 13f: dup
      // 140: astore 19
      // 142: ldc2_w 5880046302539511297
      // 145: lload 6
      // 147: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 14f: astore 0
      // 150: aload 19
      // 152: ldc2_w 5879038957138290053
      // 155: lload 6
      // 157: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: checkcast org/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide
      // 15f: astore 20
      // 161: aload 0
      // 162: aload 8
      // 164: ifnonnull 18f
      // 167: instanceof org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 16a: ifeq 18e
      // 16d: goto 17b
      // 170: ldc2_w 5878317815690281973
      // 173: lload 6
      // 175: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: aload 0
      // 17c: checkcast org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 17f: dup
      // 180: astore 21
      // 182: dload 17
      // 184: ldc2_w 5880105896185376265
      // 187: lload 6
      // 189: invokedynamic é (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 0
      // 18f: dup
      // 190: ldc2_w 5878987223003163696
      // 193: lload 6
      // 195: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: dstore 21
      // 19c: ldc2_w 5877582913317305160
      // 19f: lload 6
      // 1a1: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: dstore 23
      // 1a8: aload 20
      // 1aa: ldc2_w 5879134977302559142
      // 1ad: lload 6
      // 1af: invokedynamic Ò (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: if_acmpne 1e1
      // 1b7: aload 0
      // 1b8: dup
      // 1b9: aload 9
      // 1bb: ldc2_w 5880305369196613709
      // 1be: lload 6
      // 1c0: invokedynamic õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: dload 11
      // 1c7: dadd
      // 1c8: ldc2_w 5877396231756329306
      // 1cb: lload 6
      // 1cd: invokedynamic é (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: dload 11
      // 1d4: dload 21
      // 1d6: ldc2_w 2.0
      // 1d9: dadd
      // 1da: dadd
      // 1db: dstore 11
      // 1dd: pop2
      // 1de: goto 218
      // 1e1: aload 0
      // 1e2: dup
      // 1e3: aload 9
      // 1e5: ldc2_w 5880305369196613709
      // 1e8: lload 6
      // 1ea: invokedynamic õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 9
      // 1f1: ldc2_w 5878075713478510398
      // 1f4: lload 6
      // 1f6: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: dadd
      // 1fc: dload 13
      // 1fe: dsub
      // 1ff: dload 21
      // 201: dsub
      // 202: ldc2_w 5877396231756329306
      // 205: lload 6
      // 207: invokedynamic é (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: dload 13
      // 20e: dload 21
      // 210: ldc2_w 2.0
      // 213: dadd
      // 214: dadd
      // 215: dstore 13
      // 217: pop2
      // 218: aload 9
      // 21a: ldc2_w 5878333870387411772
      // 21d: lload 6
      // 21f: invokedynamic õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: aload 9
      // 226: ldc2_w 5877268250410643178
      // 229: lload 6
      // 22b: invokedynamic é (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 2.0
      // 233: ddiv
      // 234: dadd
      // 235: dload 23
      // 237: ldc2_w 2.0
      // 23a: ddiv
      // 23b: dsub
      // 23c: ldc2_w 5880175375312638110
      // 23f: lload 6
      // 241: invokedynamic é (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: dload 15
      // 248: dload 21
      // 24a: ldc2_w 2.0
      // 24d: dadd
      // 24e: dsub
      // 24f: dstore 15
      // 251: ldc2_w 5878127058462469396
      // 254: lload 6
      // 256: invokedynamic R (JJ)Lorg/rusherhack/client/api/system/IWindowManager; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w 5877465146746875239
      // 25e: lload 6
      // 260: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: ldc2_w 5877501066360543457
      // 268: lload 6
      // 26a: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: aload 0
      // 270: dload 1
      // 271: dload 3
      // 272: aload 5
      // 274: ldc2_w 5879261234175765006
      // 277: lload 6
      // 279: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: pop2
      // 27f: aload 10
      // 281: goto 123
      // 284: return
   }

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/ComboContent.a J
      // 03: ldc2_w 100529496267035
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: bipush 5
      // 0c: bipush 3
      // 0d: ishr
      // 0e: bipush 1
      // 0f: dup
      // 10: pop2
      // 11: istore 0
      // 12: ldc2_w -572792417216139175
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.ǭ ()[I
      // 1b: aload 4
      // 1d: ldc2_w -572847317287193209
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/api/ui/window/content/ComboContent.ų Ljava/util/List;
      // 26: ldc2_w -572630033962377383
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 31: astore 5
      // 33: astore 3
      // 34: aload 5
      // 36: ldc2_w -573067436733459872
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq a4
      // 44: aload 5
      // 46: ldc2_w -575749655044441062
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 51: checkcast it/unimi/dsi/fastutil/Pair
      // 54: ldc2_w -575794611753394279
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokeinterface it/unimi/dsi/fastutil/Pair.left ()Ljava/lang/Object; 1
      // 5f: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 62: ldc2_w -573894868288187696
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getHeight ()D
      // 6b: dup2
      // 6c: dstore 6
      // 6e: iload 0
      // 6f: i2d
      // 70: dcmpl
      // 71: aload 3
      // 72: ifnonnull a5
      // 75: aload 3
      // 76: ifnonnull 9f
      // 79: goto 89
      // 7c: ldc2_w -573160275650516371
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/api/ui/window/content/ComboContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: ifle 34
      // 8c: goto 9c
      // 8f: ldc2_w -573160275650516371
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/api/ui/window/content/ComboContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: dload 6
      // 9e: d2i
      // 9f: istore 0
      // a0: aload 3
      // a1: ifnull 34
      // a4: iload 0
      // a5: i2d
      // a6: ldc2_w -572111435869614787
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // af: ifeq ce
      // b2: bipush 4
      // b3: newarray 10
      // b5: ldc2_w -572891229603993910
      // b8: lload 1
      // b9: invokedynamic R (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/content/ComboContent.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: goto ce
      // c1: ldc2_w -573160275650516371
      // c4: lload 1
      // c5: pop2
      // c6: pop2
      // c7: checkcast net/minecraft/class_151
      // ca: invokestatic org/rusherhack/client/api/ui/window/content/ComboContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cd: athrow
      // ce: dreturn
   }

   public void addContent(WindowContent var1, ComboContent$AnchorSide var2) {
      long var3 = a ^ 74236702955551L;
      long var10001 = -501924254906141565L;
      List var7 = this.ų;
      long var10003 = -501499557251823728L;
      Pair var8 = Pair.of(var1, var2);
      long var10002 = -501060677285712619L;
      var7.add(var8);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = a ^ 26291064223871L;
      ComboContent var9 = this;
      int[] var10000 = a<"R">(-2780615618327850691L, var6);
      Iterator var11 = a<"é">(a<"õ">(this, -2780802477066382109L, var6), -2780462031305507267L, var6);
      int[] var8 = var10000;

      while (a<"é">(var11, -2780899425343917308L, var6)) {
         Pair var10 = (Pair)a<"é">(var11, -2781313368342618754L, var6);
         int var12 = a<"é">(
            a<"é">(a<"é">(a<"R">(-2778929047323220504L, var6), -2779568957330643557L, var6), -2779534884016041955L, var6),
            (WindowContent)a<"é">(var10, -2781516620475138307L, var6),
            var1,
            var3,
            var5,
            a<"õ">(var9, -2779812308278823402L, var6),
            -2779320026031119748L,
            var6
         );

         while (var12 != 0) {
            var12 = 4 ^ 5;
            int var10002 = 4 ^ 5;
            if (var8 == null) {
               return (boolean)var12;
            }
         }
      }

      boolean var13 = true;
      return false;
   }

   public ComboContent(Window var1) {
      super(var1);
   }

   public void addContent(WindowContent var1) {
      long var2 = a ^ 14318619534062L;
      a<"é">(this, var1, a<"Ò">(-4324591043337131061L, var2), -4326016580958951960L, var2);
   }

   public List<Pair<WindowContent, ComboContent$AnchorSide>> getContents() {
      long var1 = a ^ 8099740201673L;
      long var10001 = -3179952185437413803L;
      return this.ų;
   }

   @Override
   public void unfocus() {
      long var1 = a ^ 49234676934807L;
      long var10001 = 684725055552766987L;
      var10001 = 685087749055983317L;
      Iterator var5;
      Iterator var10000 = var5 = this.ų.iterator();

      try {
         while (true) {
            var10001 = 684680849294058476L;
            if (!var10000.hasNext()) {
               return;
            }

            var10001 = 688752862108470678L;
            Pair var6 = (Pair)var5.next();
            var10001 = 688534457339948565L;
            WindowContent var7 = (WindowContent)var6.left();
            var10001 = 686368710627890308L;
            var7.unfocus();
            var10000 = var5;
         }
      } catch (class_151 var4) {
         var10001 = 686744436112858081L;
         throw a(var4);
      }
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      long var4 = a ^ 81498735430186L;
      long var10000 = 3115392692931896168L;
      int[] var9 = WindowContent.ǭ();
      long var10002 = 3115865420306409142L;
      var10002 = 3115520578605616232L;
      Iterator var8 = this.ų.iterator();
      int[] var6 = var9;

      while (true) {
         long var10001 = 3115680889412927825L;
         if (!var8.hasNext()) {
            boolean var17 = true;
            return false;
         }

         var10001 = 3112998669943795499L;
         Pair var10 = (Pair)var8.next();
         var10001 = 3112916055389637800L;
         WindowContent var11 = (WindowContent)var10.left();
         long var10004 = 3116097981840319770L;
         int var12 = var11.keyTyped(var1, var2, var3);

         while (var12 != 0) {
            var12 = 5 >> 2;
            int var16 = 5 >> 2;
            if (var6 == null) {
               return (boolean)var12;
            }
         }
      }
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
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 58;
               case 2 -> 53;
               case 3 -> 52;
               case 4 -> 44;
               case 5 -> 12;
               case 6 -> 24;
               case 7 -> 10;
               case 8 -> 16;
               case 9 -> 9;
               case 10 -> 40;
               case 11 -> 42;
               case 12 -> 21;
               case 13 -> 60;
               case 14 -> 55;
               case 15 -> 26;
               case 16 -> 22;
               case 17 -> 36;
               case 18 -> 25;
               case 19 -> 63;
               case 20 -> 48;
               case 21 -> 7;
               case 22 -> 50;
               case 23 -> 43;
               case 24 -> 17;
               case 25 -> 8;
               case 26 -> 1;
               case 27 -> 59;
               case 28 -> 14;
               case 29 -> 46;
               case 30 -> 13;
               case 31 -> 5;
               case 32 -> 57;
               case 33 -> 37;
               case 34 -> 47;
               case 35 -> 41;
               case 36 -> 18;
               case 37 -> 3;
               case 38 -> 2;
               case 39 -> 15;
               case 40 -> 54;
               case 41 -> 45;
               case 42 -> 20;
               case 43 -> 38;
               case 44 -> 51;
               case 45 -> 19;
               case 46 -> 34;
               case 47 -> 11;
               case 48 -> 30;
               case 49 -> 35;
               case 50 -> 27;
               case 51 -> 23;
               case 52 -> 56;
               case 53 -> 31;
               case 54 -> 6;
               case 55 -> 29;
               case 56 -> 39;
               case 57 -> 4;
               case 58 -> 62;
               case 59 -> 32;
               case 60 -> 28;
               case 61 -> 0;
               case 62 -> 33;
               default -> 49;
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
      c[0] = "\u0012i\u0003l\u0016?\u000es\u00010\f+\u001epJ!\b#\u0018u\u0010l\u0005:\u00145\u0011+J=\u0014u\u0000-\u0013d\u001et\n6\u0001$\t53+\n.\u0012l'-\n>\u0018u\u0010";
      c[1] = "aQ";
      c[2] = "\u001fpW6XF\u0003jUjBR\u0013i\u001e{FZ\u0015lD6KC\u0019,Eq\u0004D\u0019lTw]\u001d\u0013m^lO]\u0004,swGQ\u001fA_v^V\u001ev";
      c[3] = "X\u001dWcJ?D\u0007U?P+T\u0004\u001e.T#R\u0001DcY:^AE$\u0016=^\u0001T\"OdA\u0006U:\u0016\u001d^\u0001T\"O\u001c^\nG";
      c[4] = "3^{!X\u001d3^l}T\u0012)\u0015lcT\u0007.d>:\u0004";
      c[5] = double.class;
      d[5] = "java/lang/Double";
      c[6] = "\u0012h9Yl)\u0016u9Hq)Uzv_v5\u000fu{\u0002R!\u0012n";
      c[7] = "g~nj|\u0000lq\u007f%\u001d\u000egz{\u007f";
      c[8] = "\bK$w\u0007\u0013\u0016C>8`\u0012\u0007X3bF\u0014";
      c[9] = "I\\M\u0015\u0002PUFOI\u0018DEE\u0004X\u001cLC@^\u0015\u0011UO\u0000_R^RO@NT\u0007\u000bqGD_\u001fRnOD_\u001c@TlKH\u0015";
      c[10] = "\u000ec\u000e1^'\u0012y\fmD3\u0002zG|@;\u0004\u007f\u001d1M\"\b?\u001cv\u0002%\b\u007f\rp[|6x\u0007{C%\"~\u0007kI<\u0015Y\bqH>\u0004c+~_7";
      c[11] = int.class;
      d[11] = "java/lang/Integer";
      c[12] = boolean.class;
      d[12] = "java/lang/Boolean";
      c[13] = "wnkM^zifq\u0002<fn{";
      c[14] = "NTrj\n\u0003RNp6\u0010\u0017BM;'\u0014\u001fDHaj\u0019\u0006H\bf=\u000b\u0002DK;\r/\u001fOBz35\u0017OGr!\n";
      c[15] = "2h:\u0011\tO.r8M\u0013[>qs\\\u0017S8t)\u0011\u001aJ44\u000fJ\bR8h\u0015^\u0018Q\u001cJ\u0014";
      c[16] = "W\u0004U\u0005c1K\u001eWYy%[\u001d\u001cH~6]X[Ee!J\u0010SHt7\u0016?fRa!Y\u0014^N";
      c[17] = char.class;
      d[17] = "java/lang/Character";
      c[18] = void.class;
      d[18] = "java/lang/Void";
      c[19] = "@m\rI%)\\w\u000f\u0015?=LtD\u00048.J1\u0003\t#9]y\u000b\u00042/\u0001V)\u000b>?D~\b\u000b2";
      c[20] = "T\u0019\u000bT3mH\u0003\t\b)yX\u0000B\u0019.j^E\u0005\u00145}I\r\r\u0019$k\u0015\"?\u00193wW\u0007\r\u0018-}";
      c[21] = "\n\u0019\u0018n;d\u0016\u0003\u001a2!p\u0006\u0000Q#%x\u0000\u0005\u000bn(a\fE\n)gf\f\u0005\u001b/>?\u0006\u0004\u00114,\u007f\u0011E</$s\n(\u0010.=t\u000b\u001f[\u0001'r\r\u0004\r\u0013 u\u0000";
      c[22] = "\u001bk |\u0015r\u0007q\" \u000ff\u0017ri1\u000bn\u0011w3|\u0006w\u001d72;Ip\u001dw#=\u0010)\u0017v)&\u0002i\u00007$=\nw\u001bw\"<\u0013) |?&!n\u0011u#\u0011\bj\u0004v)7\ts";
      c[23] = "\u0017\u0015\u0011'jL\u000b\u000f\u0013{pX\u001b\fXjwK\u001dI\u0005llM\u0011\t\u0011'K\\\f\u0013\u001fg\u007f";
      c[24] = "\u0013w";
      c[25] = "*\u000e^&/C/\u000fJT'$*\u0017[&;Z~\u000eBn";
      c[26] = "#\f\u007fm*e*@!|Ilv\u0011\nz/yw\u001b=\u001dr|t\u000f9zw}`},d#;|A1|.<\u001a\u00163txj+\u0012:\u007f-\u0005";
      c[27] = "+;K1Tf+zH!jk!(Q\u0000\u001bx,-+7Ur:<Q1Ti.A\u001b$\b>|0P<\u0011pA";
      c[28] = "T\u000eM6\u0005E\u0002\u0004\f`o\u000fW\bch\u0003\bZt\u0007i\u0004\u0006V\nSp\u001dN:\u001fN`^\u001b\u000b\u001bGk\u000bt";
      c[29] = "5 \u000e9i\u000er)\u0004>\u0017\u0000d\u007f\u001b@*\u0005s*\u001c,*\u00071mg";
      c[30] = "\u001b#uc!IZ=d=Q\u001eK-r^l\u0019\\fu2l\u001b\u001e!\u000e";
      c[31] = "mu&\\\f\u0012ht2.\u000f\u0018*]H\u0015\u0014\u001e$`6A\r\u0007l\fsN\u001f\u0007:r'W\u0006OV";
      c[32] = "u\u0011K~&Mp\u0010_\fƻ*.P\u001a1e\u001a+\u0017\u001fh^";
      c[33] = "LY7GS\\\\K.Y/_GV'TtQZL8]BV \u0010<R]V^D%K\u0015:\u001bK7KCDOR.\u0003/\u0001@@.UQUYYf9\u001fBB\u0015aHTZ[[\\";
      c[34] = "A8E%Q3\u0015fB=4#\fi\u0006+H%\n\u0004A<O\u007f\u00005\u0000\"^!p";
      c[35] = "\b0P?>\u0003\u0018zJ ZǞg:K%d\u0007\u0016qS<*:\fxZv5\u000b\bqQ#Z";
      c[36] = ":[\u0010Ao\u0011{E\u0001\u001f\u001f@n^-\u0011o\\\u0007\u0015\u0013\u001e!\u001dv^\u000b\u0007o ";
      c[37] = "\bc\f!A\u0012\rb\u0018SHu\bz\t!U\u000b\\c\u0010i";
      c[38] = "=\fq6wv8\reDθ\u0011fM y4!c\n% \u000fzt\u001c.+>~}\u0017{D";
      c[39] = "qRa_~\u0014x\u001e?N\u001dďH\u0012c\u0016z\u00119F=\u0011b";
      c[40] = "n\u0010\u000b(*\f;\u0000\bwW\u00138\u001fXt:)<\u001fX}-86\u001fH}1\u000fQBM~%\u000b6GLjWH1\u0012F|)\u001c(\u000b\u000e\u0010l\u0013:\u000bXn8\n#C4*-\u00131@\fuk\u0016#y_b>B>H[k5\u0017Q";
      c[41] = "\u001d\u0002WP\t\u0002\rHMOmԺr\bLJS\u0006\u0003CTS\u001d;";
      c[42] = "01#\u0015Ag0p \u0005\u007fb7:\u001f\t\u0007l6Ks\u0011\u0014}g.}\u0006NjZ{*\u0013\u0003<?u=I\u0014\u0001j\"(\u0004Bdd5r\u0013\u007f1\")}E\u000ez:03x";
      c[43] = "w]mR`\u0000#\u0003jJ\u0005\u0018*\rT\bd\u000b}\u001a8\bfI:adMgO{\u0010/U~\u0001F";
      c[44] = "?S1\f\u001fN:R%~\bDxu>\u0012\u001bI\u0004\u0011?\u0015\u0015EzE&\f])";
      c[45] = "^RV?/\u000f\u0019[\\8Q\u0002\fc\u0002'+^\u0019\u000f\u0002%i\u0019b^^<j\u001e\u000e^\\~-e^RV?/\u000f\u0019[\\8Q";
      c[46] = "c]\u0013\fD!~E\u001e\u000b\"YCj%2Odd\u001a\u001f\u000eR|i\u001d";
      c[47] = "'A\u0013/3\u0017`H\u0019(M\u0007z\u001f\u001a*M@z\nA-!@xH\u0006V";
      c[48] = " T1\bYF%U%zNLgm2\u001bNAg-d\u001aJSwS0\u0003S\u001b\u001b";
      c[49] = "\rKY8Q=\nPA{h-^Ste\u000e>^ICB\u0001$_KRxh}Z\u0010\u0007\u007f\u0017(J\u0013X\u0002";
      c[50] = "GC>\u0014\u0012y\u0012S=Kof\u0011LmH\u0002C\u001fWzA$b\u0019AbA\u0003\u0006CSo^\u0017aFR{,Tf\u0013XmR\u0000\u007f\n\u0010\u0001\u0017\u000fm\nF\u007fC\u0016tB*1E\u0004zEO?R^mx\u0010{L\u000f?@O=I\u001d\u0006HRc\u0012Rw\u0003Jz\\o";
      c[51] = "\u0001i\n\u00198v\u001dd\u001d@\u0000#\nz\u0001\u0017Z+\tj\u0013\u0001m*m<\u001a\u0011r*\u0013h\u0003\b:FVg\u0011\bl8\u0002~\b@\u0000v\u0004l\u0006Gex\u00136\u0011zk4\u00046\u0015Ko=\u000fcz";
      c[52] = "\u0000k\u0003(!+\t']9B$Tf}5#$Yf=c\" KvC7;9\u0003\u001a";
      c[53] = "}U\u007ftX$t\u0019!e;їD\u001e;d[}|A}aI";
      c[54] = "Nv\u0010\u001d\u0004\f\u0006w\r\u0018f\b\u0012w4\u001b\u0000\u000b\u0018t+\u0013\u0000\u000b\u001bf\u0011zX\u0003\u00191R\u0005_\u0018\u0001rk";
      c[55] = "dt\u0007\u0006PIau\u0013tSC#]iOHE-a\u0017\u001bQ\\e\rR\u0014C\\3s\u0006\rZ\u0014_";
      c[56] = "gF\u0003\u0003\u000ft\u007f@\u0006D4+`\u0003$\u001eR(j\u0000>\u0016R-b\u0012\u0001\u007f\u00059v\u0018\u0019\u0014M8k\u001d{";
      c[57] = "8H1^\u0016\u001b1\u0004oOu\u0014lEPO\u0019\u0007a94N\u001e\tmG`W\u0007A\u0001";
      c[58] = ".z\u00117z='6O&\u00194\u00171S\"y&lkD7p]-wJ'b&w`_.\u0019";
      c[59] = "\u00120uiZ8Mvp{coE6Kh\u000e\u007fw+yu\u0003\u0000\u0013*~{\u000f~G3g3c";
      c[60] = "\u001f![\u0019\r?\u001a Ok\b>J?^\u0016\u000eXO*\\Z\u001aiK#W\u000fu";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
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
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(560703839601053L, 0L);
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
      Object var5 = c[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(560703839601053L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(560703839601053L, 0L);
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
         if (var8 != 245 && var8 != 't' && var8 != 210 && var8 != 'q') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ComboContent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
