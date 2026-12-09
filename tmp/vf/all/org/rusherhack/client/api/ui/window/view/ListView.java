package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.ToDoubleFunction;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class ListView<T extends ListItemContent> extends WindowView {
   public T selectedItem;
   public Consumer<T> deleteCallback;
   @Nullable
   public ListView$Column sortColumn;
   public final List<ListView$Column> columns;
   public final ListView$ListItemView itemView;
   public final List<T> items;
   public boolean sortAscending;
   private static final long a = C_D10D50.a(-1649414949659770670L, -3031157499457656740L, MethodHandles.lookup().lookupClass()).a(125178763387063L);
   private static final Object[] i = new Object[45];
   private static final String[] j = new String[45];

   public ListView(String param1, Window param2, List<T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/ListView.a J
      // 03: ldc2_w 126458444170456
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 2
      // 0b: astore 0
      // 0c: astore 2
      // 0d: ldc2_w -8665011886066221449
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Ť ()Z
      // 17: aload 2
      // 18: dup
      // 19: aload 3
      // 1a: aload 2
      // 1b: dup_x1
      // 1c: aconst_null
      // 1d: dup
      // 1e: aload 2
      // 1f: dup_x1
      // 20: bipush 3
      // 21: bipush 1
      // 22: ishr
      // 23: aconst_null
      // 24: aload 2
      // 25: dup
      // 26: dup_x2
      // 27: aload 1
      // 28: new java/util/ArrayList
      // 2b: aload 0
      // 2c: dup_x1
      // 2d: dup
      // 2e: pop2
      // 2f: dup
      // 30: invokespecial java/util/ArrayList.<init> ()V
      // 33: invokespecial org/rusherhack/client/api/ui/window/view/WindowView.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 36: new java/util/ArrayList
      // 39: aload 2
      // 3a: dup
      // 3b: pop2
      // 3c: dup
      // 3d: invokespecial java/util/ArrayList.<init> ()V
      // 40: putfield org/rusherhack/client/api/ui/window/view/ListView.columns Ljava/util/List;
      // 43: ldc2_w -8669235679314562889
      // 46: lload 4
      // 48: pop2
      // 49: pop2
      // 4a: putfield org/rusherhack/client/api/ui/window/view/ListView.sortColumn Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 4d: bipush 1
      // 4e: dup
      // 4f: pop2
      // 50: ldc2_w -8665363200454239643
      // 53: lload 4
      // 55: pop2
      // 56: pop2
      // 57: putfield org/rusherhack/client/api/ui/window/view/ListView.sortAscending Z
      // 5a: ldc2_w -8668569947955115356
      // 5d: lload 4
      // 5f: pop2
      // 60: pop2
      // 61: putfield org/rusherhack/client/api/ui/window/view/ListView.selectedItem Lorg/rusherhack/client/api/ui/window/content/ListItemContent;
      // 64: ldc2_w -8669312568000672067
      // 67: lload 4
      // 69: pop2
      // 6a: pop2
      // 6b: putfield org/rusherhack/client/api/ui/window/view/ListView.deleteCallback Ljava/util/function/Consumer;
      // 6e: putfield org/rusherhack/client/api/ui/window/view/ListView.items Ljava/util/List;
      // 71: new org/rusherhack/client/api/ui/window/view/ListView$ListItemView
      // 74: aload 2
      // 75: dup_x2
      // 76: dup
      // 77: pop2
      // 78: dup
      // 79: aload 0
      // 7a: aload 2
      // 7b: dup
      // 7c: dup_x2
      // 7d: ldc2_w -8668327913667575144
      // 80: lload 4
      // 82: pop2
      // 83: pop2
      // 84: getfield org/rusherhack/client/api/ui/window/view/ListView.items Ljava/util/List;
      // 87: invokespecial org/rusherhack/client/api/ui/window/view/ListView$ListItemView.<init> (Lorg/rusherhack/client/api/ui/window/view/ListView;Lorg/rusherhack/client/api/feature/window/Window;Lorg/rusherhack/client/api/ui/window/view/ListView;Ljava/util/List;)V
      // 8a: putfield org/rusherhack/client/api/ui/window/view/ListView.itemView Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView;
      // 8d: ldc2_w -8665186199528873546
      // 90: lload 4
      // 92: pop2
      // 93: pop2
      // 94: getfield org/rusherhack/client/api/ui/window/view/ListView.itemView Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView;
      // 97: ldc2_w -8666041411068344846
      // 9a: lload 4
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // a1: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.add (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // a4: istore 6
      // a6: ldc2_w -8668984843631003123
      // a9: lload 4
      // ab: pop2
      // ac: pop2
      // ad: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // b0: ifne e6
      // b3: iload 6
      // b5: ifeq db
      // b8: goto c9
      // bb: ldc2_w -8669146973783398063
      // be: lload 4
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: bipush 0
      // ca: goto dc
      // cd: ldc2_w -8669146973783398063
      // d0: lload 4
      // d2: pop2
      // d3: pop2
      // d4: checkcast net/minecraft/class_151
      // d7: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // da: athrow
      // db: bipush 1
      // dc: ldc2_w -8669076882492979632
      // df: lload 4
      // e1: pop2
      // e2: pop2
      // e3: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ӷ (Z)V
      // e6: return
   }

   public List<ListView$Column> getColumns() {
      long var1 = a ^ 34992160407700L;
      long var10001 = -4324373067883009617L;
      return this.columns;
   }

   public void setDeleteCallback(Consumer<T> var1) {
      long var2 = a ^ 4122905617070L;
      long var10002 = 7045347917263694027L;
      this.deleteCallback = var1;
   }

   public ListView$Column addColumn(String var1, Comparator<T> var2, double var3) {
      long var5 = a ^ 45643102995591L;
      ListView$Column var8 = new ListView$Column(this, var1, (double)var2, var3);
      long var10001 = -8651542654772089412L;
      long var10003 = -8651778549028551928L;
      this.columns.add(var8);
      return var8;
   }

   @Nullable
   public T getSelectedItem() {
      long var1 = a ^ 20454317795725L;
      long var10001 = -1520408980441126927L;
      return this.selectedItem;
   }

   public void resort() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/ListView.a J
      // 03: ldc2_w 21809029415322
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4396147614753597449
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: iload 3
      // 18: ifeq 47
      // 1b: ldc2_w -4399224352641944075
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/api/ui/window/view/ListView.sortColumn Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 24: ifnonnull 45
      // 27: goto 37
      // 2a: ldc2_w -4399066769844884461
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast net/minecraft/class_151
      // 33: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36: athrow
      // 37: return
      // 38: ldc2_w -4399066769844884461
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 4
      // 47: dup
      // 48: ldc2_w -4399224352641944075
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: getfield org/rusherhack/client/api/ui/window/view/ListView.sortColumn Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 51: ldc2_w -4396550642509467578
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual org/rusherhack/client/api/ui/window/view/ListView$Column.getComparator ()Ljava/util/Comparator;
      // 5a: astore 0
      // 5b: iload 3
      // 5c: ifeq a5
      // 5f: ldc2_w -4396618511200706777
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: getfield org/rusherhack/client/api/ui/window/view/ListView.sortAscending Z
      // 68: ifeq a3
      // 6b: goto 7b
      // 6e: ldc2_w -4399066769844884461
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: aload 4
      // 7d: ldc2_w -4399584286078236710
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: getfield org/rusherhack/client/api/ui/window/view/ListView.items Ljava/util/List;
      // 86: aload 0
      // 87: ldc2_w -4399960360351941210
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/util/Comparator
      // 90: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 95: return
      // 96: ldc2_w -4399066769844884461
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: aload 4
      // a5: ldc2_w -4399584286078236710
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: getfield org/rusherhack/client/api/ui/window/view/ListView.items Ljava/util/List;
      // ae: aload 0
      // af: ldc2_w -4396017719752545329
      // b2: lload 1
      // b3: pop2
      // b4: pop2
      // b5: invokeinterface java/util/Comparator.reversed ()Ljava/util/Comparator; 1
      // ba: ldc2_w -4399960360351941210
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: checkcast java/util/Comparator
      // c3: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // c8: return
   }

   public ListView$Column addColumn(String var1) {
      long var2 = a ^ 127701449594158L;
      ListView$Column var5 = new ListView$Column(this, var1);
      long var10001 = 1605206079842679829L;
      long var10003 = 1605507533839372961L;
      this.columns.add(var5);
      return var5;
   }

   public void sortByColumn(ListView$Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/ListView.a J
      // 03: ldc2_w 25518052530052
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7718090387567661781
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Ť ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 95
      // 1d: ldc2_w -7715558815734684693
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/api/ui/window/view/ListView.sortColumn Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 26: aload 0
      // 27: if_acmpne 94
      // 2a: goto 3a
      // 2d: ldc2_w -7715399586723071475
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: aload 1
      // 3b: dup
      // 3c: ldc2_w -7718582473659070151
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: getfield org/rusherhack/client/api/ui/window/view/ListView.sortAscending Z
      // 45: iload 4
      // 47: ifne 84
      // 4a: goto 5a
      // 4d: ldc2_w -7715399586723071475
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: ifne 83
      // 5d: goto 6d
      // 60: ldc2_w -7715399586723071475
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: bipush 3
      // 6e: bipush 5
      // 6f: iand
      // 70: dup
      // 71: dup
      // 72: pop2
      // 73: goto 87
      // 76: ldc2_w -7715399586723071475
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/api/ui/window/view/ListView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: bipush 0
      // 84: bipush 1
      // 85: dup
      // 86: pop2
      // 87: ldc2_w -7718582473659070151
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: putfield org/rusherhack/client/api/ui/window/view/ListView.sortAscending Z
      // 90: aload 1
      // 91: goto b0
      // 94: aload 1
      // 95: bipush 4
      // 96: bipush 5
      // 97: ixor
      // 98: aload 1
      // 99: dup_x1
      // 9a: aload 0
      // 9b: ldc2_w -7715558815734684693
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: putfield org/rusherhack/client/api/ui/window/view/ListView.sortColumn Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // a4: bipush 1
      // a5: dup
      // a6: pop2
      // a7: ldc2_w -7718582473659070151
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: putfield org/rusherhack/client/api/ui/window/view/ListView.sortAscending Z
      // b0: ldc2_w -7718636122591436368
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.resort ()V
      // b9: return
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      long var5 = a ^ 127846137027710L;
      b<"È">(b<"È">(this, 2240034297355992616L, var5), b<"ñ">(this, 2240844601164790032L, var5), var1, var3, 2240903370831654438L, var5);
   }

   @Nullable
   public ListView$Column getSortColumn() {
      long var1 = a ^ 126344012043614L;
      long var10001 = 6212348446574240049L;
      return this.sortColumn;
   }

   public double getColumnWidth(ListView$Column var1) {
      long var2 = a ^ 132072295370000L;
      long var10001 = 5653945786824016104L;
      double var6 = var1.Չ;
      long var10002 = 5653862561263346873L;
      List var8 = this.getColumns();
      var10002 = 5655195554415388590L;
      Stream var9 = var8.stream();
      ToDoubleFunction var12 = var0 -> {
         long var1x = a ^ 130287915806435L;
         long var10001x = -1331420767337389285L;
         return var0.Չ;
      };
      long var10003 = 5653340056280082237L;
      DoubleStream var10 = var9.mapToDouble(var12);
      var10002 = 5653364900112124796L;
      var6 /= var10.sum();
      var10002 = 5655266558240491265L;
      return var6 * this.getViewWidth();
   }

   public ListView$ListItemView getItemView() {
      long var1 = a ^ 121175027558238L;
      long var10001 = 7221819119411855920L;
      return this.itemView;
   }

   public void setSelectedItem(ListItemContent var1) {
      long var2 = a ^ 42476790896791L;
      long var10002 = 2016583687565399787L;
      this.selectedItem = (T)var1;
   }

   public ListView$Column addColumn(String var1, double var2) {
      long var4 = a ^ 123060827507703L;
      ListView$Column var7 = new ListView$Column(this, var1, var2);
      long var10001 = -8601930657398824244L;
      long var10003 = -8602170709452059528L;
      this.columns.add(var7);
      return var7;
   }

   public boolean isSortAscending() {
      long var1 = a ^ 30191685982253L;
      long var10001 = -7256677364736866672L;
      return this.sortAscending;
   }

   static {
      c();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 55;
               case 2 -> 34;
               case 3 -> 22;
               case 4 -> 7;
               case 5 -> 4;
               case 6 -> 60;
               case 7 -> 43;
               case 8 -> 29;
               case 9 -> 37;
               case 10 -> 58;
               case 11 -> 8;
               case 12 -> 52;
               case 13 -> 26;
               case 14 -> 31;
               case 15 -> 0;
               case 16 -> 3;
               case 17 -> 28;
               case 18 -> 50;
               case 19 -> 57;
               case 20 -> 5;
               case 21 -> 56;
               case 22 -> 51;
               case 23 -> 17;
               case 24 -> 59;
               case 25 -> 38;
               case 26 -> 10;
               case 27 -> 13;
               case 28 -> 46;
               case 29 -> 16;
               case 30 -> 61;
               case 31 -> 6;
               case 32 -> 25;
               case 33 -> 49;
               case 34 -> 20;
               case 35 -> 42;
               case 36 -> 12;
               case 37 -> 32;
               case 38 -> 1;
               case 39 -> 39;
               case 40 -> 44;
               case 41 -> 41;
               case 42 -> 9;
               case 43 -> 18;
               case 44 -> 27;
               case 45 -> 24;
               case 46 -> 40;
               case 47 -> 63;
               case 48 -> 23;
               case 49 -> 47;
               case 50 -> 2;
               case 51 -> 30;
               case 52 -> 48;
               case 53 -> 36;
               case 54 -> 54;
               case 55 -> 62;
               case 56 -> 11;
               case 57 -> 53;
               case 58 -> 33;
               case 59 -> 45;
               case 60 -> 15;
               case 61 -> 35;
               case 62 -> 19;
               default -> 21;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      i[0] = "'WI\u0013e\u0007;MKO\u007f\u0013+N\u0000^{\u001b-KZ\u0013v\u0002!\u000b[T9\u0005!KJR`\\>LKJ9>!VZk~\u0017?";
      i[1] = boolean.class;
      j[1] = "java/lang/Boolean";
      i[2] = "w\u007f\u001d`WNke\u001f<MZ{fT-IR}c\u000e`DKq#\u000f'\u000bLqc\u001e!R\u0015nd\u001f9\u000bwq~\u000e\u0018L^o)9!INuc";
      i[3] = double.class;
      j[3] = "java/lang/Double";
      i[4] = "n~hG!\u001dpvr\bi\u001dj|jO`\u0006*\\qH|\u001dizl";
      i[5] = "\u001dD@`R>\u0001^B<H*\u0011]\t-L\"\u0017XS`A;\u001b\u0018R'\u000e<\u001bXC!We\u0004_B9\u000e\u001c\u001bXC!W\u001d\u001bSP";
      i[6] = " \u001cj>\u0011l<\u0006hb\u000bx,\u0005#s\u000fp*\u0000y>\u0002i&@xyMn&\u0000i\u007f\u00147\u0018\u0007ct\fn\u0019\u0007hg+x!\nau\u0011[.\u001dh";
      i[7] = void.class;
      j[7] = "java/lang/Void";
      i[8] = "\u0001\u0017S\u001f:\\\u001d\rQC H\r\u000e\u001aR$@\u000b\u000b@\u001f)Y\u0007KAXf^\u0007\u000bP^?\u0007\u0018\fQFfe\u0007\u0016@g!L\u0019AxX;]'\u0011Q\\\u001e@\u000b\u0012";
      i[9] = "+m\u0010\u00007Q5e\nOUM2x";
      i[10] = "\u001c&,,\u000b\u0015\u0017)=cj\u001b\u001c\"99";
      i[11] = "'}&\u0003\u001f\u0018'}1_\u0013\u0017=61A\u0013\u0002:Gc\u0018C";
      i[12] = ")6h\u0001U=7>rN8'.'\u007f\u0012\u001a<,%";
      i[13] = "\u0010\u007f\u0004Ww\u001d\u000ew\u001e\u0018*\u001c\b{\u0013[w,\u0015k\u0010Z<;\u000el\u0017W4";
      i[14] = ")s\u0003ug97{\u0019::81w\u0014yg\u001f7`\u0010u$";
      i[15] = "q\u000bFst/o\u0003\\<</u\tD{545>_V5/y\u0006UT/4x\u001eY}4";
      i[16] = "\u0014\u000f&>\u001a0\b\u0015$b\u0000$\u0018\u0016os\u0004,\u001e\u00135>\t5\u0012S4yF2\u0012\u0013%\u007f\u001fk\u0018\u0012/d\r+\u000fS\ry\u001b12\t$}+*\u0015\t$~\u001c";
      i[17] = "MTP\u0016\u0003YQNRJ\u0019MAM\u0019[\u001dEGHC\u0016\u0010\\K\bBQ_[KHSW\u0006\u0002AIYL\u0014BV\b`Q\u001fHMQtW\u001fXGHC";
      i[18] = "\u001bDH\u0002!>\u0007^J^;*\u0017]\u0001O<9\u0011\u0018\\I'?\u001dXH\u0002\u0000.\u0000BFB4";
      i[19] = "\u000bI}m#\u0000\fSx\u00145W\u001eKihO\u0007\n\u0016i}0K\u0019M.\u0014";
      i[20] = "^6\u0004$XpS-\u0019|=e\u0003/\u001bbFr\u0002QF\u007fO#\u000b>KdR{n";
      i[21] = "=?\u0013H\u0015qix\u0016Bv$j+*\u0012L#z\"\u0010@G2hG\u0017\u0016L7o8[\u0005\u0017p\u0006";
      i[22] = "c_<X\u001a\u001e?H'Yz\u0006/\\Z\u0006\u0018\u0005+Z F\u0005\u001789";
      i[23] = "\u0006Ae\u0013X\u0017\u0005J>A<C\u0006RR\u001apA\u0012@j\u0010<LWHp\u000fUY\u0002Gj}\r@\tNn\u001eQW\u0012O\u000e";
      i[24] = "p.Q\u007f7p\"z@xKr%-V\"&H!-V+1L-&E\r,t0&\\:K)4r\u000b%w}sw\u0001Fqp42Y<1m&!:|)j5(@<4x&K\u0007)qh%4K:*/L";
      i[25] = "QkDNB[VqA7O\u001dRktVC\u001e?3WMH\r\u0006p\u0012SQ";
      i[26] = "\rU|hJ7Y\u0012yb)ɾ6\u0014|0\u0010t\n\u001d{=\u0010\u000b";
      i[27] = "Se\b&/+\u0007\"\r,LŻh$\b~uhT-\u000fsu\u0017";
      i[28] = "!\f}?`\u0017&\u0016xFwJ5\u0015Z=g@)\u0005r c-vPz\u007fs\u0011\u007fWw\u007f";
      i[29] = "<.cw=Wu/ijAFh*Kt$Ql,io&S\u0005fga}Ljk||%)";
      i[30] = "\u000eQy'\u0000\u0006GPs:|Թ7\u0013x;\u0005\u001bMSe)\u0016";
      i[31] = "iKZ@\"\u000bnQ_9!\\{eS]3TaU4\u0007-\\aI\u000eV0^:.";
      i[32] = "!__k\u0002{u\u0018ZaaҸ\u001a\u001e_3X8&\u0017X>XG'H\\ \b8k[\u0007ga";
      i[33] = "r\u000fRL)ju\u0015W5/P#\u0011VX(m,\nX_Eog\u0000QXx`|\u000eV5";
      i[34] = "|GS?g_-ZQd\u0000\f.H>fb\u00003Z\u0005;x\n\"$\u0007`i\\=\u0018\u000egd\\B";
      i[35] = "Lf\u0007Z\tZCaP\u0000xϺ'$\u000eSA^\u001b-\t^A!";
      i[36] = "+|3l\u0003k,f6\u0015\u0003<!t!x$8!}7|\u00042E\"c\u007fP:\"c-{\u001f";
      i[37] = "\bBb/T\u0000\\\u0005g%7S^F\u0005\u007fZCsS=rSQI:g{\\\u0005OX5/M\u00023";
      i[38] = "\nPQkO\u0003\rJT\u0012H^\u0000HZtX9ZVRtD\u0003\u000bKP/";
      i[39] = "i\u0000\\>[mn\u001aYGL0}\u0019y S*b\u00032~O4c\u0019L7N>~";
      i[40] = "O^\u0011mVw\u001eC\u0013616\rG\u0011bTM\u0018V\u0017eU|\u001b]L71";
      i[41] = "6\u0007\f\u000b9R1\u001d\tr.\u0005<\u000f\t\u000e8\u0004\u0019\u001e\u000f\u0017U\u0002>\u0007\f\u0018(\u0016dS\u0018";
      i[42] = "\u0005]\u001dS\u0007H\u0002G\u0018*\n\u000e\u0006]\b*U\u0011\u0006^\u0014\u0010\u0004\f\u0004\u0005";
      i[43] = "n\u001a({\u0004y:]-qg*8\u001eO+\n:\n\u0003}6\u0007Eo\u0000i3\u0004?/\u001d{ g";
      i[44] = "\u001e/|@6\nO2~\u001bQKG6m&aWRptIlLO(\u0011\u001b>\nZ%nW-Q\u001dL";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = j(766320687539873L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(766320687539873L, 0L);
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
                     i[var4] = var19;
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
               var23 = j(766320687539873L, 0L);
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
         if (var8 != 241 && var8 != 'q' && var8 != 'N' && var8 != 186) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ListView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
