package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class TextFieldComponent extends WindowContent {
   private Consumer<String> ɳ;
   private final Timer ƙ;
   public final TextField textField;
   public boolean focused;
   private boolean ɧ;
   private final boolean ȿ;
   private final double ɕ;
   private final Timer Õ;
   private String ȭ;
   private double Ņ;
   private static final long a = C_D10D50.a(-1517464225840796370L, -4307911653203309957L, MethodHandles.lookup().lookupClass()).a(100656743958812L);
   private static final long d;
   private static final Object[] h = new Object[76];
   private static final String[] i = new String[76];

   public TextField getTextField() {
      long var1 = a ^ 137121783212640L;
      long var10001 = 1476388771097756458L;
      return this.textField;
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 56637035513353L;
      long var10001 = -572877713139897677L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -569795357098922541L;
      double var3 = var10000.getFontHeight();
      long var10002 = -575492760808747778L;
      return var3 * this.ɕ;
   }

   public void setWidth(double var1) {
      long var3 = a ^ 43775147167609L;
      long var10002 = 3566451951921892009L;
      this.Ņ = var1;
   }

   public String getLabel() {
      long var1 = a ^ 27127952253508L;
      long var10001 = -2574051305387109317L;
      return this.ȭ;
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
      // 000: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 003: ldc2_w 38430992291128
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3108945614443887703
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 013: astore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: ldc2_w 3114246824628168956
      // 01d: lload 4
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.isFocused ()Z
      // 024: aload 6
      // 026: ifnonnull 13a
      // 029: ifeq 136
      // 02c: goto 03d
      // 02f: ldc2_w 3116149782168771192
      // 032: lload 4
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 1
      // 03e: ldc2_w 3116320791607545432
      // 041: lload 4
      // 043: pop2
      // 044: pop2
      // 045: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.Õ Lorg/rusherhack/core/utils/Timer;
      // 048: ldc2_w 200.0
      // 04b: ldc2_w 3112856460656255265
      // 04e: lload 4
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 055: aload 6
      // 057: ifnonnull 13a
      // 05a: goto 06b
      // 05d: ldc2_w 3116149782168771192
      // 060: lload 4
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: ifeq 136
      // 06e: goto 07f
      // 071: ldc2_w 3116149782168771192
      // 074: lload 4
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: iload 0
      // 080: aload 6
      // 082: ifnonnull 135
      // 085: goto 096
      // 088: ldc2_w 3116149782168771192
      // 08b: lload 4
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.d J
      // 099: l2i
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: if_icmpne 11d
      // 0a0: goto 0b1
      // 0a3: ldc2_w 3116149782168771192
      // 0a6: lload 4
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 1
      // 0b2: aload 6
      // 0b4: ifnonnull 11e
      // 0b7: goto 0c8
      // 0ba: ldc2_w 3116149782168771192
      // 0bd: lload 4
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: ldc2_w 3109444232732884426
      // 0cb: lload 4
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.ɳ Ljava/util/function/Consumer;
      // 0d2: ifnull 11d
      // 0d5: goto 0e6
      // 0d8: ldc2_w 3116149782168771192
      // 0db: lload 4
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: bipush 2
      // 0e7: bipush 3
      // 0e8: ixor
      // 0e9: aload 1
      // 0ea: ldc2_w 3109444232732884426
      // 0ed: lload 4
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.ɳ Ljava/util/function/Consumer;
      // 0f4: aload 1
      // 0f5: ldc2_w 3112512159003740564
      // 0f8: lload 4
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.getValue ()Ljava/lang/String;
      // 0ff: ldc2_w 3108696290527733374
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: ireturn
      // 10f: ldc2_w 3116149782168771192
      // 112: lload 4
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: aload 1
      // 11e: ldc2_w 3109015938463267954
      // 121: lload 4
      // 123: pop2
      // 124: pop2
      // 125: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.textField Lorg/rusherhack/client/api/utils/objects/TextField;
      // 128: iload 0
      // 129: iload 2
      // 12a: iload 3
      // 12b: ldc2_w 3109294622192204230
      // 12e: lload 4
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual org/rusherhack/client/api/utils/objects/TextField.keyTyped (III)Z
      // 135: ireturn
      // 136: bipush 0
      // 137: bipush 1
      // 138: dup
      // 139: pop2
      // 13a: ireturn
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 121922182942235L;
      long var10001 = 8078573812413811659L;
      return this.Ņ;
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
      // 000: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 003: ldc2_w 123894456364945
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 5
      // 00c: astore 0
      // 00d: astore 5
      // 00f: ldc2_w 5876181350129911550
      // 012: lload 6
      // 014: invokedynamic S (JJ)[I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 5
      // 01b: dup
      // 01c: dup_x1
      // 01d: dup2
      // 01e: ldc2_w 5878024390469654010
      // 021: lload 6
      // 023: invokedynamic h (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: astore 1
      // 029: ldc2_w 5878598213885444907
      // 02c: lload 6
      // 02e: invokedynamic h (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 2
      // 034: ldc2_w 5878240774739286779
      // 037: lload 6
      // 039: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w 2.0
      // 041: dadd
      // 042: dstore 9
      // 044: ldc2_w 5878366736123727734
      // 047: lload 6
      // 049: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w 0.5
      // 051: dadd
      // 052: aload 2
      // 053: ldc2_w 5877176661553579083
      // 056: lload 6
      // 058: invokedynamic h (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 5
      // 05f: ldc2_w 5880350151486350694
      // 062: lload 6
      // 064: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: dconst_1
      // 06a: dsub
      // 06b: dmul
      // 06c: ldc2_w 2.0
      // 06f: ddiv
      // 070: dadd
      // 071: dstore 11
      // 073: ldc2_w 5877674554688673006
      // 076: lload 6
      // 078: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 3
      // 07e: astore 8
      // 080: dload 9
      // 082: dconst_1
      // 083: dsub
      // 084: dstore 13
      // 086: aload 3
      // 087: aload 1
      // 088: aload 5
      // 08a: ldc2_w 5878240774739286779
      // 08d: lload 6
      // 08f: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 5
      // 096: ldc2_w 5878366736123727734
      // 099: lload 6
      // 09b: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 5
      // 0a2: ldc2_w 5878444067113623729
      // 0a5: lload 6
      // 0a7: invokedynamic h (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aload 5
      // 0ae: ldc2_w 5877820310566091819
      // 0b1: lload 6
      // 0b3: invokedynamic h (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 5876491850146383923
      // 0bb: lload 6
      // 0bd: invokedynamic h (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w 5877281524652271409
      // 0c5: lload 6
      // 0c7: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 8
      // 0ce: ifnonnull 12d
      // 0d1: ifeq 121
      // 0d4: goto 0e2
      // 0d7: ldc2_w 5879339267976585425
      // 0da: lload 6
      // 0dc: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 2
      // 0e3: aload 5
      // 0e5: dup_x1
      // 0e6: ldc2_w 5877841808712522222
      // 0e9: lload 6
      // 0eb: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: dload 9
      // 0f2: dload 11
      // 0f4: ldc2_w 5877380304001256766
      // 0f7: lload 6
      // 0f9: invokedynamic x (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w 5876281643208684669
      // 101: lload 6
      // 103: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w 5878637820039475170
      // 10b: lload 6
      // 10d: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: pop2
      // 113: goto 30b
      // 116: ldc2_w 5879339267976585425
      // 119: lload 6
      // 11b: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 5
      // 123: ldc2_w 5877572039840289365
      // 126: lload 6
      // 128: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 8
      // 12f: ifnonnull 184
      // 132: ifeq 2bd
      // 135: goto 143
      // 138: ldc2_w 5879339267976585425
      // 13b: lload 6
      // 13d: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 5
      // 145: aload 8
      // 147: ifnonnull 189
      // 14a: goto 158
      // 14d: ldc2_w 5879339267976585425
      // 150: lload 6
      // 152: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: ldc2_w 5876111039758206683
      // 15b: lload 6
      // 15d: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w 5880287119125424360
      // 165: lload 6
      // 167: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w 5877281524652271409
      // 16f: lload 6
      // 171: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: goto 184
      // 179: ldc2_w 5879339267976585425
      // 17c: lload 6
      // 17e: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: ifne 2bd
      // 187: aload 5
      // 189: dup
      // 18a: ldc2_w 5877674554688673006
      // 18d: lload 6
      // 18f: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: bipush 3
      // 195: bipush 2
      // 196: ishr
      // 197: bipush 1
      // 198: dup
      // 199: pop2
      // 19a: aload 5
      // 19c: ldc2_w 5876111039758206683
      // 19f: lload 6
      // 1a1: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w 5878081361705363329
      // 1a9: lload 6
      // 1ab: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w 5880052745066725272
      // 1b3: lload 6
      // 1b5: invokedynamic h (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: astore 15
      // 1bc: ldc2_w 5877674554688673006
      // 1bf: lload 6
      // 1c1: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: aload 5
      // 1c8: ldc2_w 5876111039758206683
      // 1cb: lload 6
      // 1cd: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w 5878081361705363329
      // 1d5: lload 6
      // 1d7: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: aload 5
      // 1de: dup_x2
      // 1df: ldc2_w 5876111039758206683
      // 1e2: lload 6
      // 1e4: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: ldc2_w 5880439671907449955
      // 1ec: lload 6
      // 1ee: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w 5880052745066725272
      // 1f6: lload 6
      // 1f8: invokedynamic h (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: astore 16
      // 1ff: ldc2_w 5877674554688673006
      // 202: lload 6
      // 204: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: aload 5
      // 20b: ldc2_w 5876111039758206683
      // 20e: lload 6
      // 210: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: ldc2_w 5880439671907449955
      // 218: lload 6
      // 21a: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc2_w 5878473567194052044
      // 222: lload 6
      // 224: invokedynamic h (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: astore 17
      // 22b: dload 13
      // 22d: aload 2
      // 22e: aload 15
      // 230: ldc2_w 5880556811350096160
      // 233: lload 6
      // 235: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: dadd
      // 23b: dstore 18
      // 23d: dload 11
      // 23f: dstore 20
      // 241: aload 17
      // 243: aload 2
      // 244: dup_x1
      // 245: aload 16
      // 247: aload 15
      // 249: aload 1
      // 24a: aload 2
      // 24b: dup_x2
      // 24c: aload 2
      // 24d: aload 16
      // 24f: ldc2_w 5880556811350096160
      // 252: lload 6
      // 254: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: dstore 22
      // 25b: ldc2_w 5877176661553579083
      // 25e: lload 6
      // 260: invokedynamic h (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: dstore 24
      // 267: dload 18
      // 269: dload 20
      // 26b: dload 22
      // 26d: dload 24
      // 26f: bipush -1
      // 270: bipush 1
      // 271: dup
      // 272: pop2
      // 273: ldc2_w 5879086206047341487
      // 276: lload 6
      // 278: invokedynamic h (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: dload 9
      // 27f: dload 11
      // 281: bipush -1
      // 282: bipush 1
      // 283: dup
      // 284: pop2
      // 285: ldc2_w 5878637820039475170
      // 288: lload 6
      // 28a: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: dup2
      // 290: dstore 9
      // 292: dload 11
      // 294: bipush 2
      // 295: bipush 5
      // 296: iand
      // 297: bipush 1
      // 298: dup
      // 299: pop2
      // 29a: ldc2_w 5878637820039475170
      // 29d: lload 6
      // 29f: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: dup2
      // 2a5: dstore 9
      // 2a7: dload 11
      // 2a9: bipush -1
      // 2aa: bipush 1
      // 2ab: dup
      // 2ac: pop2
      // 2ad: ldc2_w 5878637820039475170
      // 2b0: lload 6
      // 2b2: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: pop2
      // 2b8: dload 13
      // 2ba: goto 2d4
      // 2bd: aload 2
      // 2be: aload 3
      // 2bf: dload 9
      // 2c1: dload 11
      // 2c3: bipush -1
      // 2c4: bipush 1
      // 2c5: dup
      // 2c6: pop2
      // 2c7: ldc2_w 5878637820039475170
      // 2ca: lload 6
      // 2cc: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: pop2
      // 2d2: dload 13
      // 2d4: aload 2
      // 2d5: aload 3
      // 2d6: bipush 5
      // 2d7: bipush 3
      // 2d8: ishr
      // 2d9: bipush 1
      // 2da: dup
      // 2db: pop2
      // 2dc: aload 5
      // 2de: ldc2_w 5876111039758206683
      // 2e1: lload 6
      // 2e3: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: ldc2_w 5878269272262913065
      // 2eb: lload 6
      // 2ed: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w 5880052745066725272
      // 2f5: lload 6
      // 2f7: invokedynamic h (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: ldc2_w 5880556811350096160
      // 2ff: lload 6
      // 301: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: dadd
      // 307: dstore 13
      // 309: aload 5
      // 30b: ldc2_w 5876521301892836936
      // 30e: lload 6
      // 310: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: ldc2_w 500.0
      // 318: ldc2_w 5880087205608250248
      // 31b: lload 6
      // 31d: invokedynamic h (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: aload 8
      // 324: ifnonnull 3ad
      // 327: ifeq 3a1
      // 32a: goto 338
      // 32d: ldc2_w 5879339267976585425
      // 330: lload 6
      // 332: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: aload 5
      // 33a: dup
      // 33b: ldc2_w 5877728449753447052
      // 33e: lload 6
      // 340: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: aload 8
      // 347: ifnonnull 37e
      // 34a: goto 358
      // 34d: ldc2_w 5879339267976585425
      // 350: lload 6
      // 352: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: athrow
      // 358: ifne 37d
      // 35b: goto 369
      // 35e: ldc2_w 5879339267976585425
      // 361: lload 6
      // 363: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: athrow
      // 369: bipush 3
      // 36a: bipush 1
      // 36b: ishr
      // 36c: dup
      // 36d: dup
      // 36e: pop2
      // 36f: goto 381
      // 372: ldc2_w 5879339267976585425
      // 375: lload 6
      // 377: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: bipush 0
      // 37e: bipush 1
      // 37f: dup
      // 380: pop2
      // 381: ldc2_w 5877728449753447052
      // 384: lload 6
      // 386: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: aload 5
      // 38d: ldc2_w 5876521301892836936
      // 390: lload 6
      // 392: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: ldc2_w 5876566015725961568
      // 39a: lload 6
      // 39c: invokedynamic h (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: aload 5
      // 3a3: ldc2_w 5878180382287975224
      // 3a6: lload 6
      // 3a8: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: aload 8
      // 3af: ifnonnull 3dd
      // 3b2: ifeq 406
      // 3b5: goto 3c3
      // 3b8: ldc2_w 5879339267976585425
      // 3bb: lload 6
      // 3bd: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: athrow
      // 3c3: aload 5
      // 3c5: ldc2_w 5877728449753447052
      // 3c8: lload 6
      // 3ca: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: goto 3dd
      // 3d2: ldc2_w 5879339267976585425
      // 3d5: lload 6
      // 3d7: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: athrow
      // 3dd: ifeq 406
      // 3e0: dconst_1
      // 3e1: dstore 15
      // 3e3: aload 1
      // 3e4: aload 2
      // 3e5: ldc2_w 5877176661553579083
      // 3e8: lload 6
      // 3ea: invokedynamic h (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: dstore 17
      // 3f1: dload 13
      // 3f3: dload 11
      // 3f5: dconst_1
      // 3f6: dload 17
      // 3f8: bipush -1
      // 3f9: bipush 1
      // 3fa: dup
      // 3fb: pop2
      // 3fc: ldc2_w 5879086206047341487
      // 3ff: lload 6
      // 401: invokedynamic h (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: aload 1
      // 407: ldc2_w 5877940759847275462
      // 40a: lload 6
      // 40c: invokedynamic h (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: aload 8
      // 413: ifnull 44b
      // 416: ldc2_w 5878989451491345271
      // 419: lload 6
      // 41b: invokedynamic S (JJ)Z bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: ifeq 440
      // 423: goto 431
      // 426: ldc2_w 5879339267976585425
      // 429: lload 6
      // 42b: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: athrow
      // 431: bipush 0
      // 432: goto 441
      // 435: ldc2_w 5879339267976585425
      // 438: lload 6
      // 43a: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: athrow
      // 440: bipush 1
      // 441: ldc2_w 5880203133300250380
      // 444: lload 6
      // 446: invokedynamic S (ZJJ)V bsm=org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: return
   }

   public void setFocused(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 03: ldc2_w 58413102201210
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 533437153485492245
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 4c
      // 1d: iload 0
      // 1e: dup_x1
      // 1f: ldc2_w 538242174174266835
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: putfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.focused Z
      // 28: ifeq 5e
      // 2b: goto 3b
      // 2e: ldc2_w 539550577336825402
      // 31: lload 2
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: aload 1
      // 3c: goto 4c
      // 3f: ldc2_w 539550577336825402
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: ldc2_w 539713888434692634
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.Õ Lorg/rusherhack/core/utils/Timer;
      // 55: ldc2_w 533258921197033355
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 5e: return
   }

   public void setValue(String var1) {
      long var2 = a ^ 25295851216291L;
      long var10002 = 2575571303431697641L;
      var10002 = 2568524984065755537L;
      this.textField.reset();
      long var10001 = 2575571303431697641L;
      var10002 = 2569632273060608182L;
      this.textField.insertText(var1);
   }

   public TextFieldComponent(Window var1, String var2, double var3) {
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      this(var1, var2, var3, (boolean)var10004);
   }

   public TextFieldComponent(Window var1, String var2, double var3, boolean var5) {
      long var6 = a ^ 12281783991724L;
      boolean var10 = var5;
      TextFieldComponent var11 = this;
      long var12 = -4345665467850664765L;
      TextComponent.æ();
      int var10004 = 3 >> 2;
      int var10008 = 3 >> 2;
      super(var1);
      this.textField = new TextField();
      boolean var10010 = true;
      long var10009 = -4346529529076825851L;
      this.focused = (boolean)var10008;
      this.Õ = new Timer();
      this.ƙ = new Timer();
      boolean var10006 = true;
      long var10005 = -4346930869109102415L;
      this.ɧ = (boolean)var10004;
      Consumer var10002 = var1x -> {
         long var2x = a ^ 39220118111317L;
         int var10001x = 3 ^ 3;
         boolean var10003x = true;
         long var10002x = -5019491667933447940L;
         this.focused = (boolean)var10001x;
      };
      long var10003 = -4345165678042032802L;
      this.ɳ = var10002;

      try {
         long var15 = -4346199597024064557L;
         var11.ȭ = var2;
         long var14 = -4347176660088752004L;
         var11.Ņ = var3;
         var11.ɕ = 1.25;
         var11.ȿ = var10;
         var12 = -4347579044541911595L;
         if (Setting.ԉ()) {
            b<"S">(new int[1], -4348068645371842395L, var6);
         }
      } catch (class_151 var9) {
         long var10001 = -4347415718700027156L;
         throw a(var9);
      }
   }

   public String getValue() {
      long var1 = a ^ 92110997648760L;
      long var10001 = -8402308757772641230L;
      var10001 = -8395737986073383820L;
      return this.textField.getDisplayText();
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
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 03: ldc2_w 139662991763309
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2778601783599542782
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2777790732874682589
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 29: aload 8
      // 2b: ifnonnull 7f
      // 2e: ifeq 67
      // 31: goto 42
      // 34: ldc2_w -2779965334928267219
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: aload 5
      // 44: bipush 3
      // 45: bipush 5
      // 46: iand
      // 47: dup
      // 48: dup_x2
      // 49: dup
      // 4a: pop2
      // 4b: ldc2_w -2779786664080397699
      // 4e: lload 6
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setFocused (Z)V
      // 55: bipush 1
      // 56: dup
      // 57: pop2
      // 58: ireturn
      // 59: ldc2_w -2779965334928267219
      // 5c: lload 6
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: aload 5
      // 69: bipush 2
      // 6a: bipush 5
      // 6b: iand
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: ldc2_w -2779786664080397699
      // 72: lload 6
      // 74: pop2
      // 75: pop2
      // 76: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setFocused (Z)V
      // 79: bipush 5
      // 7a: bipush 3
      // 7b: ishr
      // 7c: bipush 1
      // 7d: dup
      // 7e: pop2
      // 7f: ireturn
   }

   public void setCharacterFilter(Predicate<Character> var1) {
      long var2 = a ^ 19665776214088L;
      long var10001 = -120116597823198974L;
      long var10002 = -122489855980038605L;
      this.textField.setCharacterFilter(var1);
   }

   @Override
   public void unfocus() {
      long var1 = a ^ 74955130009477L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      long var10002 = 686598197998226220L;
      this.focused = (boolean)var10001;
   }

   public void setLabel(String var1) {
      long var2 = a ^ 54928103328916L;
      long var10002 = -5577980125873030421L;
      this.ȭ = var1;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 03: ldc2_w 135027898580346
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 245280897382126613
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 250616916128858302
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.isFocused ()Z
      // 21: aload 4
      // 23: ifnonnull de
      // 26: ifeq da
      // 29: goto 39
      // 2c: ldc2_w 251235704495780410
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 251424237123249690
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.Õ Lorg/rusherhack/core/utils/Timer;
      // 43: ldc2_w 200.0
      // 46: ldc2_w 248065526138079587
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 4f: aload 4
      // 51: ifnonnull de
      // 54: goto 64
      // 57: ldc2_w 251235704495780410
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: ifeq da
      // 67: goto 77
      // 6a: ldc2_w 251235704495780410
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 1
      // 78: ldc2_w 245210589417722928
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.textField Lorg/rusherhack/client/api/utils/objects/TextField;
      // 81: iload 0
      // 82: ldc2_w 245424265904661615
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: invokevirtual org/rusherhack/client/api/utils/objects/TextField.charTyped (C)Z
      // 8b: dup
      // 8c: istore 0
      // 8d: aload 4
      // 8f: ifnonnull d9
      // 92: ifeq d8
      // 95: goto a5
      // 98: ldc2_w 251235704495780410
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: bipush 5
      // a6: bipush 3
      // a7: ishr
      // a8: aload 1
      // a9: dup_x1
      // aa: ldc2_w 245044436616412323
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.ƙ Lorg/rusherhack/core/utils/Timer;
      // b3: ldc2_w 245107285944750987
      // b6: lload 2
      // b7: pop2
      // b8: pop2
      // b9: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // bc: bipush 1
      // bd: dup
      // be: pop2
      // bf: ldc2_w 250768378092890215
      // c2: lload 2
      // c3: pop2
      // c4: pop2
      // c5: putfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.ɧ Z
      // c8: goto d8
      // cb: ldc2_w 251235704495780410
      // ce: lload 2
      // cf: pop2
      // d0: pop2
      // d1: checkcast net/minecraft/class_151
      // d4: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d7: athrow
      // d8: iload 0
      // d9: ireturn
      // da: bipush 0
      // db: bipush 1
      // dc: dup
      // dd: pop2
      // de: ireturn
   }

   public boolean isFocused() {
      long var1 = a ^ 24410459711762L;
      long var10001 = 6273544466061710779L;
      return this.focused;
   }

   public void setReturnCallback(Consumer<String> var1) {
      long var2 = a ^ 137054547582009L;
      long var10002 = 7072807950445016267L;
      this.ɳ = var1;
   }

   public String getDisplayValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a J
      // 03: ldc2_w 8679028089905
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1885904914705124702
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 76
      // 17: ldc2_w 1887215777751139380
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.ȿ Z
      // 20: ifeq 75
      // 23: goto 33
      // 26: ldc2_w 1889238744248265585
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 1885975326830841211
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.textField Lorg/rusherhack/client/api/utils/objects/TextField;
      // 3d: ldc2_w 1888429818953743677
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/client/api/utils/objects/TextField.getDisplayText ()Ljava/lang/String;
      // 46: ldc_w "1"
      // 49: ldc2_w 1889137113840542349
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast java/lang/String
      // 52: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 55: ldc_w "*"
      // 58: ldc2_w 1887391932079350957
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast java/lang/String
      // 61: checkcast java/lang/String
      // 64: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 67: areturn
      // 68: ldc2_w 1889238744248265585
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 0
      // 76: ldc2_w 1885975326830841211
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: getfield org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.textField Lorg/rusherhack/client/api/utils/objects/TextField;
      // 7f: ldc2_w 1888429818953743677
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual org/rusherhack/client/api/utils/objects/TextField.getDisplayText ()Ljava/lang/String;
      // 88: areturn
   }

   public TextFieldComponent(Window var1, double var2) {
      this(var1, "", var2);
   }

   static {
      b();
      long var0 = a ^ 45395350092380L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2518272946341153315L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      d = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 10;
               case 1 -> 9;
               case 2 -> 40;
               case 3 -> 33;
               case 4 -> 63;
               case 5 -> 27;
               case 6 -> 4;
               case 7 -> 22;
               case 8 -> 2;
               case 9 -> 18;
               case 10 -> 12;
               case 11 -> 59;
               case 12 -> 60;
               case 13 -> 26;
               case 14 -> 3;
               case 15 -> 21;
               case 16 -> 45;
               case 17 -> 35;
               case 18 -> 43;
               case 19 -> 31;
               case 20 -> 11;
               case 21 -> 15;
               case 22 -> 37;
               case 23 -> 56;
               case 24 -> 1;
               case 25 -> 41;
               case 26 -> 32;
               case 27 -> 42;
               case 28 -> 6;
               case 29 -> 39;
               case 30 -> 29;
               case 31 -> 50;
               case 32 -> 25;
               case 33 -> 16;
               case 34 -> 46;
               case 35 -> 34;
               case 36 -> 54;
               case 37 -> 5;
               case 38 -> 30;
               case 39 -> 7;
               case 40 -> 17;
               case 41 -> 36;
               case 42 -> 23;
               case 43 -> 57;
               case 44 -> 14;
               case 45 -> 61;
               case 46 -> 49;
               case 47 -> 28;
               case 48 -> 24;
               case 49 -> 13;
               case 50 -> 48;
               case 51 -> 8;
               case 52 -> 58;
               case 53 -> 38;
               case 54 -> 52;
               case 55 -> 47;
               case 56 -> 53;
               case 57 -> 19;
               case 58 -> 44;
               case 59 -> 0;
               case 60 -> 51;
               case 61 -> 62;
               case 62 -> 20;
               default -> 55;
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
      h[0] = "\u0016N\u001c\u0018q@\nT\u001eDkT\u001aWUUo\\\u001cR\u000f\u0018bE\u0010\u0012\u000e_-B\u0010R\u001fYt\u001b\u001aS\u0015Bf[\r\u0012\u0018YnE\u0016R\u001eXw\u001b-Y\u0003BE\\\u001cP\u001fulX\tS\u0015SmA";
      h[1] = "\u000f/]>\u001f[\u0004 LqbC\u0017'E8";
      h[2] = "?>\u001eDd{#$\u001c\u0018~o3'W\ty|5b\f\u001e\u007fb#b-\u0003{k\"";
      h[3] = "*\bj8g\u00006\u0012hd}\u0014&\u0011#uy\u001c \u0014y8t\u0005,Tx\u007f;\u0002,\u0014iyb[&\u0015cbp\u001b1Tnyx\u0005*\u0014hxa[\u0011\u001fubV\u001a(\nbxp\u001b1";
      h[4] = "-H";
      h[5] = "w]\u0013PkEkG\u0011\fqQ{DZ\u001duY}A\u0000Px@q\u0001\u0001\np\\k\u0001\u001b\u001csU{[\u0007PMU`[2\u0017|\\|";
      h[6] = "4\u0013\u0019mj\r4\u0013\u000e1f\u0002.X\u000e/f\u0017))\\v6";
      h[7] = char.class;
      i[7] = "java/lang/Character";
      h[8] = boolean.class;
      i[8] = "java/lang/Boolean";
      h[9] = double.class;
      i[9] = "java/lang/Double";
      h[10] = void.class;
      i[10] = "java/lang/Void";
      h[11] = "v\u0016e\u001bk\u0019j\fgGq\rz\u000f,Vv\u001e|JqPm\u0018p\ne\u001bJ\tm\u0010k[~";
      h[12] = "\u0018\r";
      h[13] = "\u000e\u0001\u001e!\u001c$\u0010\t\u0004nT$\n\u0003\u001c)]?J#\u0007.A$\t\u0005\u001a";
      h[14] = "}@\u0013Fb\u001baZ\u0011\u001ax\u000fqYZ\u000b|\u0007w\\\u0000Fy\u0003b^Z\u001au\u0000vW\u0006Fɽ";
      h[15] = int.class;
      i[15] = "java/lang/Integer";
      h[16] = "H9/\u000bo C6>D\u000e.H=:\u001e";
      h[17] = "\u001a}9DQ\u001c\u0006g;\u0018K\b\u0016dp\tO\u0000\u0010a*DB\u0019\u001c!+\u0003\r\u001e\u001ca:\u0005TG\u0016`0\u001eF\u0007\u0001!\t\u0003M\r\u001ax\u001d\u0005M\u001d\u0010a*";
      h[18] = "=P.kZ4#X4$\u001249R,c\u001b/ya*o\u0010(4P,o";
      h[19] = "PpkJ1\u0010Lji\u0016+\u0004\\i\"\u0007/\fZlxJ\"\u0015V,~\u0001-\u0001Zp\"\u0002,\u000bK,E\",\u000bKPi\n'\u0000Mg~";
      h[20] = "ab!\u0002\u0019\u0006}x#^\u0003\u0012m{hO\u0007\u001ak~2\u0002\n\u0003g>4I\u0005\u0017kbhe9\u0016`t#^\u000e\u0001<T";
      h[21] = "\u0017_E%m/\u000bEGyw;\u001bF\fhs3\u001dCV%~*\u0011\u0003Pnq>\u001d_\fBL9\u0011^Qdm;\u001aAG";
      h[22] = "DI#HjNY\\{j+CAZ";
      h[23] = "\u0018Rb\u001bN{\u0014[>zJm\u0002o:\u001eXm~\bc\u000bCbNN6@A\u0000";
      h[24] = "\t82!\u001b<V''4$fT$- X[_/<Z\u001d7C9\"j[b\b;@e\u001df[;{%Yg[_";
      h[25] = ":/7\u0012T:6&ksɢAb2;LR/2+\u007fC";
      h[26] = "\u0012tE\\v\u001a\u001ejS\u001bHK\u0013mbZ2E\u0018~fG$X\u001e\u0011\u0000\u00169B\u001c!FCr@~/G\u001bwI\u0010\u007f^_x$";
      h[27] = "{?!'\u001c}$ 42#)-$\u0013=L&$9<<_\u000b&4\u000b;XF)?bcL*<:o1#";
      h[28] = "p[\u0012q\\\u00013\u0019\u0013*d\u001d#\u001a\r}\bet\u001fK/\t\u000b$\u0006\u000f d[p\u001e\u001d~\u0000\u00070\u0019H\u0010";
      h[29] = "dQ9gV]\"\u0004re4\u0016 \u000b3}N\f;\u000eHhS\\b\u000e$}VQ0a!f\u0005R2\r4c\b\u0000]XxpR\u000fm\u001e-;Pm";
      h[30] = " \u001b\rq\u0002\u000b\u007f\u0004\u0018d=_v\u0000?kRP\u007f\u001d\u0010jA]w|F:LVyL\u0000o\u0007T\u001b";
      h[31] = "\u001fS)\u001a7d\u001e\u001c,\tPư/Rk\u0007;:K\u000e+\u0000nT\u0010U0\u00114oP\u00111\u0011P";
      h[32] = "2\u0017V=\u0003Um\bC(<\u0001d\fh'G\u0016m\u0019U\u001aQ\u001eup\u001dvM\bk@[#\u0006\n\t";
      h[33] = "\"MhdGB.S~#y\u00104AkE\u0005\u0006/N{\u001e@L?Nv.\u0006\u0019tL\u0014 \u0007AqEzp\u001e\u0005~(*`DC#Fzy\u0000LNAs/F\u0013\"Tv\"\u0014|pV)!\u0014\u0012 Om.y";
      h[34] = ")JJ2F1mV^g=ҏ\u0013\u0000S?\u0004m(\tJc[\\,\tR2YglMS2=";
      h[35] = "\u0002z-r\u000bP]e8g4\u0010Ta\u0014i]\u0011Pv#dN%Xy#dNkRm/7H\u0015I!ef4T\u0000|6m\u000f\u0014D}6\t";
      h[36] = "8t7\u007f\u0003Y4}k\u001e\u0007O\"Hgr\u0014B^)x#WO0yagX\"";
      h[37] = "\u00003\u001b}srW'Y4\u00152kfU2*.\u00056Lv%";
      h[38] = "vf\b\u0011\u0006@!rJX`\u001epqv\u0004\u0006\rG`^\u000f\r\u000bpw8\u000f\u0005\rg3\u0006\u0003\u001b\u001b \r";
      h[39] = "A4,#Q|\u0007ag!37\u0005n&9I-\u001ek],T}Gk19Qp\u0015\u0004duB*\u001a4\" \t(x";
      h[40] = "\u0011\u001ao\u001c\"LN\u0005z\t\u001d\rG\u0006p\u001b\u001dH\u0013\u001ct\u0003&\bW\u001dtg";
      h[41] = "\ta'UE{\b.\"F\"Պ9`eHI%]<%O\u001cK";
      h[42] = "P\f\u0012,> \bDP.RȴaM[%4sQ\u000b\u000en6\u0011XD\u001a20!\u001e\u0011Q0R";
      h[43] = "\u0002}@]_U\u000et\u001c<].X.\u0010S\u000b\u0015Y\u007f\u0010W4\u0012T\u007f\u001e\u0003\u000f\u0013\u0005\u007f\u001a<";
      h[44] = " J2(\t\u0013!\u00057;nϸ\u0010Kp5\u0005Mt\u001702P#";
      h[45] = "\bIb|N<\u0004@>\u001døGT\u00107|\u001d#\u0017R6'";
      h[46] = "l4cE6I`=?$Đ24)o\u001b0\\d0+\u0014";
      h[47] = "&A,\u0019\u0015m0\u0010'Z(z1\u0016c|E}7\u0016zIL{KAb\u001b\u0017{%\u0011{_\u0018\u0016u\u0001!\u0019Ex%\u0018e\u0016((5B#KFx,\u0006,&\u0016hv@qHFq2O\u001cOO't\u0010pZJ*&\u007f#\u001fI\u007f/Dc[H\u007fK";
      h[48] = "\u0019aT\u0003`7\u0015h\bbj71e\u000e\u001fp!\u0013\u0002[Xt'\u0011f\u0007\u0018sr\u007f";
      h[49] = "^\u0013U\r>_\u0018F\u001e\u000f\\\u0015\n[@\u00027\u0002.G@ke_\u0016EF[#\n]G$Rl\u001e\u0001A\u0014\u00149U\u0003#\u001d[-\t\u0005\u0013[\u000ef\u000bg";
      h[50] = "\u0014n\u001a\u001c~+\u0018gF}ɺPL7T\u0016{4\u0010wSC";
      h[51] = "sb>_0O\u007fkb>4YiMnE#P|pQW?Ix\u00016\u000e*Rw1p[aP\u0015";
      h[52] = "i7K(\t\u001a/b\u0000*kK+J_6\u0017[P9\u00001\u0000D4e@6U*";
      h[53] = "u\u007fb/\\\u0006yv>NL\u0010oR4%J\u0006~pSp\r\u0002xr7,M\u0005-\u001clwV\u0014w',3W\u0014\u0013";
      h[54] = "`Iz3O\nl@&Rȓq8\u001049J\u0015dP3l";
      h[55] = "\u001a,CC|\u000fK1SV\u00050.\u0003i$k\u0019\u000f-AT:\u0004\u001f8";
      h[56] = "x-\bO*\u001at$T./\u0006u3BC-a tFE/\u0005|4A\u0010";
      h[57] = "Yg\u0014\u0017uA\u0006x\u0001\u0002J\u0015\u000f|&\r%\u001a\u0006a\t\f6!\u001ei\u001c\u0010\u0012\u001d\u0019\u0000\u000f\u000b{E\rl\u001a\u000ev\u0017b";
      h[58] = "-I5#U(rV 6j|{R\f%\u0010hqT\u001f?\u0011rjO >jzq\u001fx7\u0006ot\u0012*X";
      h[59] = "\u00029*\u0006lkU-hO\n*ildI57\u0007<}\r:";
      h[60] = ")w\u00038d\u0019%~_YȪbv$C?mR0q\b=";
      h[61] = "k\t.)]jg\u0000rHY|q*r)Yqqj!6\u000b.`\u0004q/O!\r";
      h[62] = "1@\u0016Y\u0002rfTT\u0010d,7W|F\u0002/7QKQd.d\u001b\u0019\u0016\u001f85\u0010Z+";
      h[63] = "uU\u001d6VoaA@?<+\u007fK*4](cT\u000b\u0015[#\u0018\fH>U7#L\f?US";
      h[64] = "\b\b9X\u0015F\u001c\u001cdQ\u007f\u0001\u000e\u000f.J\u0018\u0000/\t%1A\u0004XQ8_\u0011\u001d\u001c^U\u000f\u0001GZ\u0003;_\u0018\u0003UnkOBE\b\u0000;V\u0006JeP+\f@\u0017\u000b\u00002HOzZW4X\u001bA\u001a\u00135X\u007f";
      h[65] = "K%\tibXCf\u0000`\u0007^\u0011\u007f\u0004({7\u0010$\r(9I\u001cpS4\u0007\bCu\u00004<H\u0007t\u0000P";
      h[66] = "\u000brSDO7H0R\u001fw)\\3ZYwl\b)^AL,L(^%";
      h[67] = "$C\u00030:\\(J_Qǀ'x\u001aV0iC;XWk";
      h[68] = "izT\u001a\u0000M-f@O{ÎS0M\u0017B\u0011h9TK\u001d ";
      h[69] = "\u0004\u0010-\ngo\b\u0019qkpy\u0012\u000fR\nap\u000es'\f~o]Hx\u0013kz";
      h[70] = "9\u001a`~\u00001f\u0005uk?ab\u0014hYNro\u0011\u00128\u0005w:Ly5Mh:},?@al\u0019p\u007fG4\u0002";
      h[71] = ":{(uiUkf8`\u0010J9a\t]Z%=zb-\u007fI(\u007fo\u007f\u0010";
      h[72] = "Y\u0018N\u0015%\u0018\u000e\f\f\\CHI3\u0019\u0019.S_\u001f~Y=\u0014\r\u001e\u0010\t$P\u0002s@\u0019~\u0016_\u001d\u0010\u0000:\u00192MD\u0018(GV\u0011\u0004\u001f})";
      h[73] = "Fni@(_\u0019q|U\u0017\u0007\u0010xGJo\t\u0011\tr\\&[\u0012egY+\t}`|\n(\u000b\u0011uy\u0007zd\u0014n*\u0004x\b\u0001k'V\u0017ZGvpUs\u0006\u0007q%;";
      h[74] = "Yo%>,sUq3y\u0012\"Xv\u0017#t1ug8+r154'y- [d>=\"M";
      h[75] = "w\u0012}mb!{\u001b!\fɲZ @,5l5(\u0003%<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1141428885582189L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1141428885582189L, 0L);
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
               var23 = f(1141428885582189L, 0L);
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
         if (var8 != 162 && var8 != 216 && var8 != 'x' && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/TextFieldComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
