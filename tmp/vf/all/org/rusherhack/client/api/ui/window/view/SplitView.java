package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class SplitView extends WindowView {
   private static final int ʪ = 1;
   private WindowView ғ;
   private WindowView ŗ;
   private final double ʲ;
   private WindowView Ѕ;
   private static final long a = C_D10D50.a(-1869875738745590418L, 7428818324345316791L, MethodHandles.lookup().lookupClass()).a(167209416784937L);
   private static final String c;
   private static final Object[] d = new Object[31];
   private static final String[] f = new String[31];

   public SplitView(String var1, Window var2, WindowView var3, WindowView var4, double var5, WindowView var7) {
      long var8 = a ^ 46695638905911L;
      long var10000 = 5269306444972035597L;
      boolean var10 = WindowView.Ť();
      SplitView var13 = this;
      SplitView var15 = this;
      super(var1, var2, new ArrayList<>());
      long var10011 = 5269807436588082504L;
      this.ғ = var3;
      long var10009 = 5270198557861536706L;
      this.ŗ = var4;
      this.ʲ = var5;
      long var10005 = 5270096279722989499L;
      this.Ѕ = var7;
      long var10003 = 5269807436588082504L;
      var10003 = 5270603351120504559L;
      this.add(this.ғ);
      if (!var10) {
         try {
            long var16 = 5270198557861536706L;
            if (var15.ŗ != null) {
               long var10002 = 5270198557861536706L;
               var10002 = 5270603351120504559L;
               var13.add(var13.ŗ);
            }
         } catch (class_151 var11) {
            long var10001 = 5270290418717521805L;
            throw a(var11);
         }

         var15 = this;
      }

      long var18 = 5270096279722989499L;
      var18 = 5270603351120504559L;
      var15.add(var15.Ѕ);
   }

   public SplitView(String var1, Window var2, WindowView var3, WindowView var4) {
      this(var1, var2, var3, null, 0.0, var4);
   }

   @Override
   public void renderViewContent(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/view/SplitView.a J
      // 003: ldc2_w 43395342623247
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 2240641165961418805
      // 00c: lload 5
      // 00e: invokedynamic Á (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: aload 0
      // 016: dup
      // 017: dup2
      // 018: ldc2_w 2240821853460241147
      // 01b: lload 5
      // 01d: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 0
      // 023: dup_x2
      // 024: ldc2_w 2240839399453953736
      // 027: lload 5
      // 029: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: dsub
      // 02f: ldc2_w 2.0
      // 032: ddiv
      // 033: ldc2_w 2.0
      // 036: dsub
      // 037: dstore 8
      // 039: ldc2_w 2242092117362338307
      // 03c: lload 5
      // 03e: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: dconst_1
      // 044: dadd
      // 045: dstore 10
      // 047: ldc2_w 2240585435950469232
      // 04a: lload 5
      // 04c: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w 2.0
      // 054: dsub
      // 055: dstore 12
      // 057: ldc2_w 2241122450018939760
      // 05a: lload 5
      // 05c: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 0
      // 062: ldc2_w 2241212767252262716
      // 065: lload 5
      // 067: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: dconst_1
      // 06d: dadd
      // 06e: ldc2_w 2240966073576489746
      // 071: lload 5
      // 073: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 0
      // 079: ldc2_w 2241122450018939760
      // 07c: lload 5
      // 07e: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: dload 10
      // 085: ldc2_w 2241382972580922798
      // 088: lload 5
      // 08a: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: dup
      // 091: dup_x1
      // 092: ldc2_w 2241122450018939760
      // 095: lload 5
      // 097: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: dload 8
      // 09e: ldc2_w 2241727589003120251
      // 0a1: lload 5
      // 0a3: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 2241122450018939760
      // 0ab: lload 5
      // 0ad: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: dload 12
      // 0b4: ldc2_w 2241746220360785512
      // 0b7: lload 5
      // 0b9: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w 2241522581781744140
      // 0c1: lload 5
      // 0c3: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 2241267589361173677
      // 0cb: lload 5
      // 0cd: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowViewHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 0
      // 0d3: ldc2_w 2241122450018939760
      // 0d6: lload 5
      // 0d8: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: dload 1
      // 0de: dload 3
      // 0df: ldc2_w 2240894901093754233
      // 0e2: lload 5
      // 0e4: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: ldc2_w 2241539882094671354
      // 0ee: lload 5
      // 0f0: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: iload 7
      // 0f7: ifne 1c7
      // 0fa: ifnull 1bc
      // 0fd: goto 10b
      // 100: ldc2_w 2241622981049459125
      // 103: lload 5
      // 105: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: ldc2_w 2241539882094671354
      // 10f: lload 5
      // 111: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: aload 0
      // 117: ldc2_w 2241212767252262716
      // 11a: lload 5
      // 11c: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: dconst_1
      // 122: dadd
      // 123: dload 8
      // 125: dadd
      // 126: dconst_1
      // 127: dadd
      // 128: ldc2_w 2240966073576489746
      // 12b: lload 5
      // 12d: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 0
      // 133: ldc2_w 2241539882094671354
      // 136: lload 5
      // 138: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: dload 10
      // 13f: ldc2_w 2241382972580922798
      // 142: lload 5
      // 144: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: aload 0
      // 14a: dup
      // 14b: ldc2_w 2241539882094671354
      // 14e: lload 5
      // 150: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: dup_x2
      // 157: ldc2_w 2240839399453953736
      // 15a: lload 5
      // 15c: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w 2241727589003120251
      // 164: lload 5
      // 166: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w 2241539882094671354
      // 16e: lload 5
      // 170: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: dload 12
      // 177: ldc2_w 2241746220360785512
      // 17a: lload 5
      // 17c: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w 2241522581781744140
      // 184: lload 5
      // 186: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w 2241267589361173677
      // 18e: lload 5
      // 190: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowViewHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 0
      // 196: ldc2_w 2241539882094671354
      // 199: lload 5
      // 19b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: dload 1
      // 1a1: dload 3
      // 1a2: ldc2_w 2240894901093754233
      // 1a5: lload 5
      // 1a7: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: goto 1bc
      // 1b1: ldc2_w 2241622981049459125
      // 1b4: lload 5
      // 1b6: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: aload 0
      // 1bd: ldc2_w 2241431054029963651
      // 1c0: lload 5
      // 1c2: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 0
      // 1c8: ldc2_w 2241212767252262716
      // 1cb: lload 5
      // 1cd: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 0
      // 1d3: ldc2_w 2240821853460241147
      // 1d6: lload 5
      // 1d8: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: dadd
      // 1de: dconst_1
      // 1df: dsub
      // 1e0: dload 8
      // 1e2: dsub
      // 1e3: ldc2_w 2240966073576489746
      // 1e6: lload 5
      // 1e8: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 0
      // 1ee: ldc2_w 2241431054029963651
      // 1f1: lload 5
      // 1f3: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: dload 10
      // 1fa: ldc2_w 2241382972580922798
      // 1fd: lload 5
      // 1ff: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: aload 0
      // 205: dup
      // 206: dup_x1
      // 207: ldc2_w 2241431054029963651
      // 20a: lload 5
      // 20c: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: dload 8
      // 213: ldc2_w 2241727589003120251
      // 216: lload 5
      // 218: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w 2241431054029963651
      // 220: lload 5
      // 222: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: dload 12
      // 229: ldc2_w 2241746220360785512
      // 22c: lload 5
      // 22e: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w 2241522581781744140
      // 236: lload 5
      // 238: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w 2241267589361173677
      // 240: lload 5
      // 242: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowViewHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 0
      // 248: ldc2_w 2241431054029963651
      // 24b: lload 5
      // 24d: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: dload 1
      // 253: dload 3
      // 254: ldc2_w 2240894901093754233
      // 257: lload 5
      // 259: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: pop2
      // 25f: pop2
      // 260: iload 7
      // 262: ifeq 29a
      // 265: ldc2_w 2241858965236160902
      // 268: lload 5
      // 26a: invokedynamic Á (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ifeq 28f
      // 272: goto 280
      // 275: ldc2_w 2241622981049459125
      // 278: lload 5
      // 27a: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: bipush 0
      // 281: goto 290
      // 284: ldc2_w 2241622981049459125
      // 287: lload 5
      // 289: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: bipush 1
      // 290: ldc2_w 2241080608898559334
      // 293: lload 5
      // 295: invokedynamic Á (ZJJ)V bsm=org/rusherhack/client/api/ui/window/view/SplitView.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: return
   }

   public SplitView(Window var1, WindowView var2, WindowView var3) {
      long var4 = a ^ 16621756680446L;
      this(c, var1, var2, var3);
   }

   static {
      c();
      long var0 = a ^ 52705098754532L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("7\u009cù\u0003c\u0083\u007fã".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 22;
               case 2 -> 20;
               case 3 -> 53;
               case 4 -> 60;
               case 5 -> 1;
               case 6 -> 40;
               case 7 -> 27;
               case 8 -> 62;
               case 9 -> 30;
               case 10 -> 12;
               case 11 -> 2;
               case 12 -> 31;
               case 13 -> 19;
               case 14 -> 16;
               case 15 -> 7;
               case 16 -> 42;
               case 17 -> 14;
               case 18 -> 59;
               case 19 -> 38;
               case 20 -> 21;
               case 21 -> 15;
               case 22 -> 55;
               case 23 -> 3;
               case 24 -> 0;
               case 25 -> 37;
               case 26 -> 25;
               case 27 -> 49;
               case 28 -> 51;
               case 29 -> 33;
               case 30 -> 4;
               case 31 -> 47;
               case 32 -> 56;
               case 33 -> 6;
               case 34 -> 32;
               case 35 -> 24;
               case 36 -> 29;
               case 37 -> 23;
               case 38 -> 48;
               case 39 -> 43;
               case 40 -> 35;
               case 41 -> 50;
               case 42 -> 17;
               case 43 -> 45;
               case 44 -> 34;
               case 45 -> 61;
               case 46 -> 8;
               case 47 -> 11;
               case 48 -> 18;
               case 49 -> 5;
               case 50 -> 36;
               case 51 -> 41;
               case 52 -> 9;
               case 53 -> 46;
               case 54 -> 10;
               case 55 -> 26;
               case 56 -> 58;
               case 57 -> 28;
               case 58 -> 13;
               case 59 -> 57;
               case 60 -> 63;
               case 61 -> 39;
               case 62 -> 54;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      d[0] = "]\u0011yp7\u0005A\u000b{,-\u0011Q\b0=)\u0019W\rjp$\u0000[Mk7k\u0007[\rz12^Q\fp* \u001eFMI7+\u0014]\u0014]1+\u0004W\rj";
      d[1] = double.class;
      f[1] = "java/lang/Double";
      d[2] = "G%\u0001-d<[?\u0003q~(K<H`z M9\u0012-w9Ay\u0013j8>A9\u0002lag^>\u0003t8\u001eA9\u0002la\u001fA2\u0011";
      d[3] = void.class;
      f[3] = "java/lang/Void";
      d[4] = "j\u0003\u0000^GFv\u0019\u0002\u0002]Rf\u001aI\u0013ZA`_\u0014\u0015AGl\u001f\u0000^fVq\u0005\u000e\u001eR";
      d[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      d[6] = "\be\n:Y!\u0014\u007f\bfC5\u0004|CwG=\u0002y\u0019:J$\u000e9\u0018}\u0005#\u000ey\t{\\z0~\u0003pD#/v\u0003pG1\u0015U\fgN";
      d[7] = "u|uAV*ifw\u001dL>ye<\fH6\u007f`fAE/s g\u0006\n(s`v\u0000Sqlgw\u0018\n\fjb{\u001br6\u007fy";
      d[8] = "a\u0016P%FVa\u0016GyJY{]GgJL|,\u0015>\u001a";
      d[9] = "4LeT\u007f\u001b(Vg\be\u000f8U,\u0019a\u0007>PvTl\u001e2\u0010w\u0013#\u00192Pf\u0015z@\fWl\u001eb\u0019\rWg\rE\u000f5Zn\u001f\u007f,:Mg";
      d[10] = "ZE\u0010o\u0000,QJ\u0001 a\"ZA\u0005z";
      d[11] = "#];B^o?DexL8=t\u0003AH59@y\u0003\u0019$y%";
      d[12] = "|\u0017/\b\u0011\u0006/Q)\u0007z\u0014(\u0013\rV\u0017\u0010\u0005\u00022X\u001a\u0013EV8W\u0002\n?\u0014iFBo\u007f\u00055H\u001c^5T8^z";
      d[13] = "\u0000858w7S~37\u001c%T<\u0017fq!f!%{|^\u0000+)\u007fy$Bz8?\u001cdS&6a-.\u0002+ \u0007";
      d[14] = "\u0006MZ\u007f$QU\u000b\\pOQSY&\"7\u0000\u0005H\u001c>.^?\u000fL&0^\u000eE\u001d+&8";
      d[15] = "Gq\u001bU\u0005O\u00194\u0011\u0001{ά}6MX\t\u000f\u001du\u0016Q\u0010w";
      d[16] = "%\u0011\u0011|\u0016?vW\u0017s}9q\u0015-*\u001b:x\u0004\u0017CA7-\u0004R2L.}\u0017m";
      d[17] = "\u001fL\u0013>oVSCNg\u000eѠ\"KV&1\u0006K\u0018\u0010 >";
      d[18] = "w>\u000eC\u0005*;1S\u001adxJ>\f\u0018\u0003p{;\n\u001c\r\u0011t?\f@\u0005 q9\bNd";
      d[19] = "9\u0013\u000b>H\u0002u\u001cVg)Ŧ\u0004\u0014N&\u0016RmG\b \u0019";
      d[20] = "\u001e\u0007g\u001eQU\u0002\u001e9$C\u0002\u0000/_\u001dG\u000f\u0004\u001a%_\u0016\u001eD\u007f";
      d[21] = "~_+41\\2PvmPӼCXn,o\f*\u000b(*`";
      d[22] = "8\u001b(\fh+$\u0002v6n|&2\u0010\u000f~q\"\u0006jM/`bc)]ui?\u0019k\fd)Z";
      d[23] = "\u001b2,\u0019,o\u0016+|\n\u0013qJ/C\u0015~ag:{\u0018ws]S#\u0018-a\u001e-c\u0016c&'";
      d[24] = "@`.Yd1\u0000n`\u001e]/\u0017j|B0\u0015\u0013j|K'\u0011\u001faom:)\u0002avZ]v\u0006p/M4%@v &d$\u001etu\\&u\u000f4\u0010\u001f6/\u0006ij]g>F\f*L;0\u0018=`\u001d6&~";
      d[25] = "C}\u0019Y\u001d\u001b\u000frD\u0000|ʚ~zO]\u0004E\u00048\u001eLD";
      d[26] = "h(%GBy6m/\u0013<ƥRosJN92,(CWAh9/WZp\"h\"A<";
      d[27] = "'e<a\f|;|b[\n+9M\u0004b\u001a&=x~ K7}\u001d=0\u0011> g\u007fa\u0000~E";
      d[28] = "\u00010SNa\u007fRvUA\nź8t\u0015\u0013xnX7N\u001aa\u0016";
      d[29] = ">k4o\u0004Ym-2`o_jo\u00161\u0002OG~)?\u000fL\u0007*#0\u0017U}hr!W0";
      d[30] = ">~=\u001f\u0010-m8;\u0010{+jz\u001fA\u0016;Xg-\\\u001bD>m!X\u001e>|<0\u0018{";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = j(767196280494920L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(767196280494920L, 0L);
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
                     d[var4] = var19;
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
               var23 = j(767196280494920L, 0L);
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
         if (var8 != 'p' && var8 != 181 && var8 != 248 && var8 != 213) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SplitView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
