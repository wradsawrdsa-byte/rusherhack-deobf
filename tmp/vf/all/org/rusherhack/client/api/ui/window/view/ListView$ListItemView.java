package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ListView$ListItemView extends ScrollableView {
   private final ListView<T> ǚ;
   private static final long a = C_D10D50.a(-78533385169390623L, 3304250858183959773L, MethodHandles.lookup().lookupClass()).a(137455324746746L);
   private static final Object[] f = new Object[33];
   private static final String[] h = new String[33];

   public ListView$ListItemView(Window var1, ListView<T> var2, List<T> var3, List var4) {
      long var5 = a ^ 62924846926367L;
      this.this$0 = var1;
      super(var2, var4);
      this.ǚ = var3;
      long var10005 = 6154750125945016620L;
      super.leftPadding = 0.0;
      long var10004 = 6154303839086207860L;
      super.topPadding = 0.0;
      long var10002 = 6155839731308589825L;
      super.contentPadding = 0.0;
   }

   @Override
   public double getWidth() {
      return super.getWidth();
   }

   @Override
   public double getHeight() {
      return super.getHeight();
   }

   public ListView<T> getListView() {
      long var1 = a ^ 28461359036762L;
      long var10001 = -6471697884885118077L;
      return this.ǚ;
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a J
      // 003: ldc2_w 56653617132613
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3112821909231415386
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 013: istore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: iload 0
      // 01b: iload 2
      // 01c: iload 3
      // 01d: invokespecial org/rusherhack/client/api/ui/window/view/ScrollableView.keyTyped (III)Z
      // 020: iload 6
      // 022: ifeq 063
      // 025: ifeq 04e
      // 028: goto 039
      // 02b: ldc2_w 3112124887059606281
      // 02e: lload 4
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 2
      // 03a: bipush 3
      // 03b: ixor
      // 03c: dup
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w 3112124887059606281
      // 043: lload 4
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w 3112887694494806871
      // 052: lload 4
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 059: ldc2_w 3112316002757478379
      // 05c: lload 4
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual org/rusherhack/client/api/feature/window/Window.isFocused ()Z
      // 063: iload 6
      // 065: ifeq 2f3
      // 068: ifeq 2ef
      // 06b: goto 07c
      // 06e: ldc2_w 3112124887059606281
      // 071: lload 4
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: aload 1
      // 07d: ldc2_w 3112202210907135644
      // 080: lload 4
      // 082: pop2
      // 083: pop2
      // 084: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 087: ldc2_w 3112930804924587840
      // 08a: lload 4
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getSelectedItem ()Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 091: ifnull 2ef
      // 094: goto 0a5
      // 097: ldc2_w 3112124887059606281
      // 09a: lload 4
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: iload 0
      // 0a6: iload 6
      // 0a8: ifeq 2f3
      // 0ab: goto 0bc
      // 0ae: ldc2_w 3112124887059606281
      // 0b1: lload 4
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: tableswitch 563 261 265 50 563 563 382 228
      // 0e0: ldc2_w 3112124887059606281
      // 0e3: lload 4
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: aload 1
      // 0ef: bipush 0
      // 0f0: ifne 237
      // 0f3: dup
      // 0f4: dup_x1
      // 0f5: ldc2_w 3112202210907135644
      // 0f8: lload 4
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 0ff: ldc2_w 3112930804924587840
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getSelectedItem ()Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 109: ldc2_w 3113051214335121299
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 113: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.remove (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 116: ldc2_w 3115423626881631870
      // 119: lload 4
      // 11b: pop2
      // 11c: pop2
      // 11d: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.this$0 Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 120: ldc2_w 3112378470792097471
      // 123: lload 4
      // 125: pop2
      // 126: pop2
      // 127: getfield org/rusherhack/client/api/ui/window/view/ListView.deleteCallback Ljava/util/function/Consumer;
      // 12a: iload 6
      // 12c: ifeq 17a
      // 12f: goto 140
      // 132: ldc2_w 3112124887059606281
      // 135: lload 4
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_151
      // 13c: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13f: athrow
      // 140: ifnull 19b
      // 143: goto 154
      // 146: ldc2_w 3112124887059606281
      // 149: lload 4
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: aload 1
      // 155: ldc2_w 3115423626881631870
      // 158: lload 4
      // 15a: pop2
      // 15b: pop2
      // 15c: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.this$0 Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 15f: ldc2_w 3112378470792097471
      // 162: lload 4
      // 164: pop2
      // 165: pop2
      // 166: getfield org/rusherhack/client/api/ui/window/view/ListView.deleteCallback Ljava/util/function/Consumer;
      // 169: goto 17a
      // 16c: ldc2_w 3112124887059606281
      // 16f: lload 4
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 1
      // 17b: ldc2_w 3112202210907135644
      // 17e: lload 4
      // 180: pop2
      // 181: pop2
      // 182: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 185: ldc2_w 3112930804924587840
      // 188: lload 4
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getSelectedItem ()Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 18f: ldc2_w 3112980636370403134
      // 192: lload 4
      // 194: pop2
      // 195: pop2
      // 196: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 19b: bipush 1
      // 19c: dup
      // 19d: dup
      // 19e: pop2
      // 19f: ireturn
      // 1a0: aload 1
      // 1a1: ldc2_w 3112743316561326484
      // 1a4: lload 4
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 1ab: aload 1
      // 1ac: ldc2_w 3112202210907135644
      // 1af: lload 4
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 1b6: ldc2_w 3112930804924587840
      // 1b9: lload 4
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getSelectedItem ()Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 1c0: ldc2_w 3112578878093327102
      // 1c3: lload 4
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 1cc: dup
      // 1cd: istore 0
      // 1ce: iload 6
      // 1d0: ifeq 236
      // 1d3: ifle 232
      // 1d6: goto 1e7
      // 1d9: ldc2_w 3112124887059606281
      // 1dc: lload 4
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: aload 1
      // 1e8: ldc2_w 3112202210907135644
      // 1eb: lload 4
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 1f2: aload 1
      // 1f3: ldc2_w 3112743316561326484
      // 1f6: lload 4
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 1fd: iload 0
      // 1fe: bipush 4
      // 1ff: bipush 5
      // 200: ixor
      // 201: dup
      // 202: dup
      // 203: pop2
      // 204: isub
      // 205: ldc2_w 3112500007486976439
      // 208: lload 4
      // 20a: pop2
      // 20b: pop2
      // 20c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 211: checkcast org/rusherhack/client/api/ui/window/content/ListItemContent
      // 214: ldc2_w 3112129772957588971
      // 217: lload 4
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast org/rusherhack/client/api/ui/window/content/ListItemContent
      // 21e: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.setSelectedItem (Lorg/rusherhack/client/api/ui/window/content/ListItemContent;)V
      // 221: goto 232
      // 224: ldc2_w 3112124887059606281
      // 227: lload 4
      // 229: pop2
      // 22a: pop2
      // 22b: checkcast net/minecraft/class_151
      // 22e: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 231: athrow
      // 232: bipush 1
      // 233: dup
      // 234: dup
      // 235: pop2
      // 236: ireturn
      // 237: goto 0ef
      // 23a: aload 1
      // 23b: ldc2_w 3112743316561326484
      // 23e: lload 4
      // 240: pop2
      // 241: pop2
      // 242: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 245: aload 1
      // 246: ldc2_w 3112202210907135644
      // 249: lload 4
      // 24b: pop2
      // 24c: pop2
      // 24d: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 250: ldc2_w 3112930804924587840
      // 253: lload 4
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getSelectedItem ()Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 25a: ldc2_w 3112578878093327102
      // 25d: lload 4
      // 25f: pop2
      // 260: pop2
      // 261: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 266: dup
      // 267: istore 0
      // 268: aload 1
      // 269: ldc2_w 3112743316561326484
      // 26c: lload 4
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 273: ldc2_w 3112450450305837301
      // 276: lload 4
      // 278: pop2
      // 279: pop2
      // 27a: invokeinterface java/util/List.size ()I 1
      // 27f: bipush 3
      // 280: bipush 1
      // 281: ishr
      // 282: dup
      // 283: dup
      // 284: pop2
      // 285: isub
      // 286: iload 6
      // 288: ifeq 2ec
      // 28b: if_icmpge 2ea
      // 28e: goto 29f
      // 291: ldc2_w 3112124887059606281
      // 294: lload 4
      // 296: pop2
      // 297: pop2
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: aload 1
      // 2a0: ldc2_w 3112202210907135644
      // 2a3: lload 4
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getfield org/rusherhack/client/api/ui/window/view/ListView$ListItemView.ǚ Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 2aa: aload 1
      // 2ab: ldc2_w 3112743316561326484
      // 2ae: lload 4
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 2b5: iload 0
      // 2b6: bipush 3
      // 2b7: bipush 5
      // 2b8: iand
      // 2b9: dup
      // 2ba: dup
      // 2bb: pop2
      // 2bc: iadd
      // 2bd: ldc2_w 3112500007486976439
      // 2c0: lload 4
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 2c9: checkcast org/rusherhack/client/api/ui/window/content/ListItemContent
      // 2cc: ldc2_w 3112129772957588971
      // 2cf: lload 4
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: checkcast org/rusherhack/client/api/ui/window/content/ListItemContent
      // 2d6: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.setSelectedItem (Lorg/rusherhack/client/api/ui/window/content/ListItemContent;)V
      // 2d9: goto 2ea
      // 2dc: ldc2_w 3112124887059606281
      // 2df: lload 4
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: checkcast net/minecraft/class_151
      // 2e6: invokestatic org/rusherhack/client/api/ui/window/view/ListView$ListItemView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e9: athrow
      // 2ea: bipush 1
      // 2eb: dup
      // 2ec: dup
      // 2ed: pop2
      // 2ee: ireturn
      // 2ef: bipush 0
      // 2f0: bipush 1
      // 2f1: dup
      // 2f2: pop2
      // 2f3: ireturn
   }

   static {
      e();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 6;
               case 2 -> 34;
               case 3 -> 17;
               case 4 -> 18;
               case 5 -> 14;
               case 6 -> 39;
               case 7 -> 8;
               case 8 -> 1;
               case 9 -> 32;
               case 10 -> 60;
               case 11 -> 22;
               case 12 -> 53;
               case 13 -> 47;
               case 14 -> 3;
               case 15 -> 28;
               case 16 -> 12;
               case 17 -> 35;
               case 18 -> 63;
               case 19 -> 41;
               case 20 -> 61;
               case 21 -> 59;
               case 22 -> 30;
               case 23 -> 21;
               case 24 -> 62;
               case 25 -> 51;
               case 26 -> 56;
               case 27 -> 2;
               case 28 -> 11;
               case 29 -> 46;
               case 30 -> 5;
               case 31 -> 25;
               case 32 -> 38;
               case 33 -> 42;
               case 34 -> 16;
               case 35 -> 33;
               case 36 -> 20;
               case 37 -> 36;
               case 38 -> 44;
               case 39 -> 26;
               case 40 -> 13;
               case 41 -> 23;
               case 42 -> 15;
               case 43 -> 0;
               case 44 -> 10;
               case 45 -> 48;
               case 46 -> 57;
               case 47 -> 50;
               case 48 -> 9;
               case 49 -> 58;
               case 50 -> 37;
               case 51 -> 24;
               case 52 -> 54;
               case 53 -> 31;
               case 54 -> 45;
               case 55 -> 43;
               case 56 -> 7;
               case 57 -> 49;
               case 58 -> 55;
               case 59 -> 27;
               case 60 -> 40;
               case 61 -> 4;
               case 62 -> 29;
               default -> 52;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      f[0] = "G+tR\u007fG[1v\u000eeSK2=\u001fa[M7gRlBAwf\u0015#EA7w\u0013z\u001c^0v\u000b#aA4c\u0010hdA<d";
      f[1] = double.class;
      h[1] = "java/lang/Double";
      f[2] = "\u0010lp\\Hd\fvr\u0000Rp\u001cu9\u0011Vx\u001apc\\[a\u00160b\u001b\u0014f\u0016ps\u001dM?\twr\u0005\u0014]\u0016mc$St\b:[\u001bIe6jr\u001flx\u001ai";
      f[3] = "H\u001eI-yNH\u001e^quARU^ouTU$\f6%";
      f[4] = "\u0017\u0015dt\u0000C\u000b\u000ff(\u001aW\u001b\f-9\u001e_\u001d\twt\u0013F\u0011Iv3\\A\u0011\tg5\u0005\u0018\u000e\u000ef-\\z\u0011\u0014w\f\u001bS\u000f";
      f[5] = "\u0002Q=R\f \u001eK?\u000e\u00164\u000eHt\u001f\u0012<\bM.R\u001f%\u0004\r/\u0015P\"\u0004M>\u0013\t{\u000eL4\b\u001b;\u0019\r\u0016\u0015\r!$W?\u0011=:\u0003W?\u0012\n";
      f[6] = void.class;
      h[6] = "java/lang/Void";
      f[7] = "P\n5PdsL\u00107\f~g\\\u0013|\u001dzoZ\u0016&PwvVV4\u001bwrJ\n7PaoQ\u001c=\t8QV\u00166\u0011a";
      f[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      f[9] = "\rq\u001d\u001ax\u001d\u0013y\u0007U0\u001d\ts\u001f\u00129\u0006IS\u0004\u0015%\u001d\nu\u0019";
      f[10] = "\t\u0001=\u001fkr\u0017\t'P\tn\u0010\u0014";
      f[11] = int.class;
      h[11] = "java/lang/Integer";
      f[12] = "\u0015{\"I,d\u001et3\u0006Mj\u0015\u007f7\\";
      f[13] = "(M}\u001ec\f4W\u007fBy\u0018$T4S}\u0010\"Qn\u001ep\t.\u0011oY?\u000e.Q~_fW1V\u007fG?..Q~_f/.Zm";
      f[14] = "F\u0013\t8\u0002\nZ\t\u000bd\u0018\u001eJ\n@u\u001c\u0016L\u000f\u001a8\u0011\u000f@O\u001b\u007f^\b@\u000f\ny\u0007QJ\u000e\u0000b\u0015\u0011]O9\u007f\u001e\u001bF\u0016-y\u001e\u000bL\u000f\u001a";
      f[15] = "\u0012jQ;\u0016\"Pk7<@<\u00177Q+\u007f3\u00076V1HZRa\u00065[6\u00143\b<";
      f[16] = "\u0010)\u001ab;LR(|jgZ\u0015A\u0015bfU\u000fv|71\u0005\u000be\u0010qc\u000b\u0002";
      f[17] = "x~\u0012uwM:l\u001fwJ\u001eA=\u001eg$Fy>\u0001`tw{j\np{Oxu\r J";
      f[18] = "H.l\u0013&+\u001a'eG[6\u001e8\u000e@? \u001888A\u001a1\u001e!U\u0016%p\u001a)+\u0011+$\u001cDiJ1r\u0018=0\u0016%3s";
      f[19] = "/!3fuOm3>dHƧ\u0016c84v\bp11=\"";
      f[20] = "\u007fQ pK\u0002:\\1>\"Y9q?$_C/SXrSQ(Z9/KI3?";
      f[21] = "\t7<\\\u0007\u001c[>5\bz\u0016_9h\u001e\u00171[9a\b\u0013\u0011Q];\u000e\u0016\u0010Se5^K\u0016";
      f[22] = "~I\u0001Z8\u007f.W_BF{ _V&yr3WBZvk|T;";
      f[23] = "c\u0001Pak\u001c3\u001f\u000ey\u0015\f1\u0019j\"g\u0011&\u001c\u0016-~^%eZww\u001bl\f[m$\\\\";
      f[24] = "\"[B\tk3rE\u001c\u0011\u0015-{S\u0015\u0005R\"\u001d\u000f\u0012\u0017m|t\u000e\bD*L\"M\n\u000fl0-TE\f\u0015";
      f[25] = "Sy\u0003.Sh\u0011xe>\u0005hr \t.\u0003vEI\\ySrV%\u001a+]{";
      f[26] = "r!\bd_x;'\u001bd#q.d*2Eb.~\u001dU\u001czyd\u001f*Ld'|a";
      f[27] = "7)\u001bR\u000bY~/\bRwɊ\u0006-\u0003\n\u001dZgp\u001b\u0012\u0006?";
      f[28] = "\beyFv/\u0007b5I\u0012*\fr\u0016Kt)\u0006qI\u0017|=^gsRq,\u0010\u000e";
      f[29] = "p*$Y0?\"#-\rM6&<F\n)4 <p\u000b\f%&%\u001d\\3d\"-c[=0$@";
      f[30] = "*\u000f[\u0005\u0015n$_\u0006\u0003t?\u007f\bZ\u0017\bV$\tU\u0017D?%\u0013\u0006Ptjs\t\b\u0004\r3/\u001dIo";
      f[31] = "\u0010_\u001bN8\u0014YY\bND\bL\u0003\u0015\u0001)rH\rB\u0013 \u0018G\n\u000e\u001cDNF\fM\u0014=\u0017\u001a\u0018\f\u007f";
      f[32] = "`u+)+<\"g&+\u0016z9m1n.\u0006bfs|k`0oz(";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = r(845055701994139L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(845055701994139L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = r(845055701994139L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'N' && var8 != 'L' && var8 != 237) {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ListView$ListItemView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
