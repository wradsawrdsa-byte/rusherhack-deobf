package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.local.LocalAccess;

public final class C_95E4A6 implements ILog {
   private AtomicBoolean Ł;
   private final List<Runnable> ѭ;
   private static final long a = C_D10D50.a(4695398851529444868L, -4673258496205451741L, MethodHandles.lookup().lookupClass()).a(77566619788298L);
   private static final Object[] b = new Object[38];
   private static final String[] d = new String[38];

   @Override
   public void error(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_95E4A6.a J
      // 03: ldc2_w 25479330294236
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -981312542495647201
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)[I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 93
      // 1c: ldc2_w -981226310006898762
      // 1f: lload 2
      // 20: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifnull 78
      // 28: goto 35
      // 2b: ldc2_w -980216601482515471
      // 2e: lload 2
      // 2f: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 1
      // 36: ldc2_w -981515560626953576
      // 39: lload 2
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -981226310006898762
      // 42: lload 2
      // 43: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w -981208390526693907
      // 4b: lload 2
      // 4c: invokedynamic Ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/RichTextView; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w -977664178823845572
      // 55: lload 2
      // 56: invokedynamic o (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w -980755228407725019
      // 5e: lload 2
      // 5f: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -980684421931617655
      // 67: lload 2
      // 68: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
      // 6e: ldc2_w -980216601482515471
      // 71: lload 2
      // 72: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: ldc2_w -981777933215943281
      // 7c: lload 2
      // 7d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 1
      // 83: aload 0
      // 84: invokedynamic run (Lorg/rusherhack/client/C_95E4A6;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_95E4A6.lambda$error$2 (Ljava/lang/String;)V, ()V ]
      // 89: ldc2_w -980899259948526369
      // 8c: lload 2
      // 8d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: pop
      // 93: return
   }

   public C_95E4A6() {
      long var1 = a ^ 6282097555342L;
      super();
      this.ѭ = new CopyOnWriteArrayList<>();
      AtomicBoolean var10001 = new AtomicBoolean();
      long var10002 = -1427406540027155951L;
      this.Ł = var10001;
   }

   private void Š() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_95E4A6.a J
      // 03: ldc2_w 130703121517478
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8062625845037615003
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -8063018005223188491
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/C_95E4A6.ѭ Ljava/util/List;
      // 1c: ldc2_w -8062837326958835319
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokeinterface java/util/List.isEmpty ()Z 1
      // 27: aload 3
      // 28: ifnull 75
      // 2b: ifne ec
      // 2e: goto 3e
      // 31: ldc2_w -8061456792632243829
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/C_95E4A6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: aload 0
      // 3f: ldc2_w -8063512366437050823
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/C_95E4A6.Ł Ljava/util/concurrent/atomic/AtomicBoolean;
      // 48: aload 3
      // 49: ifnull dd
      // 4c: goto 5c
      // 4f: ldc2_w -8061456792632243829
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/C_95E4A6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: ldc2_w -8063095584918932525
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 65: goto 75
      // 68: ldc2_w -8061456792632243829
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/C_95E4A6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: ifne ec
      // 78: aload 0
      // 79: dup
      // 7a: ldc2_w -8063512366437050823
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/client/C_95E4A6.Ł Ljava/util/concurrent/atomic/AtomicBoolean;
      // 83: bipush 4
      // 84: bipush 5
      // 85: ixor
      // 86: dup
      // 87: dup
      // 88: pop2
      // 89: ldc2_w -8063658540180704940
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 92: ldc2_w -8063018005223188491
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: getfield org/rusherhack/client/C_95E4A6.ѭ Ljava/util/List;
      // 9b: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/lang/Runnable.run ()V, (Ljava/lang/Runnable;)V ]
      // a0: ldc2_w -8064526212570738614
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast java/util/function/Consumer
      // a9: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // ae: aload 0
      // af: dup
      // b0: ldc2_w -8063018005223188491
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: getfield org/rusherhack/client/C_95E4A6.ѭ Ljava/util/List;
      // b9: ldc2_w -8064662684318738477
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: invokeinterface java/util/List.clear ()V 1
      // c4: ldc2_w -8063512366437050823
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: getfield org/rusherhack/client/C_95E4A6.Ł Ljava/util/concurrent/atomic/AtomicBoolean;
      // cd: goto dd
      // d0: ldc2_w -8061456792632243829
      // d3: lload 1
      // d4: pop2
      // d5: pop2
      // d6: checkcast net/minecraft/class_151
      // d9: invokestatic org/rusherhack/client/C_95E4A6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dc: athrow
      // dd: bipush 3
      // de: bipush 2
      // df: ishr
      // e0: bipush 1
      // e1: dup
      // e2: pop2
      // e3: ldc2_w -8063658540180704940
      // e6: lload 1
      // e7: pop2
      // e8: pop2
      // e9: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // ec: return
   }

   @Override
   public void warn(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_95E4A6.a J
      // 03: ldc2_w 40747559889235
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5553326115909395824
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)[I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 93
      // 1c: ldc2_w -5553279199042715847
      // 1f: lload 2
      // 20: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifnull 78
      // 28: goto 35
      // 2b: ldc2_w -5554451187613635714
      // 2e: lload 2
      // 2f: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 1
      // 36: ldc2_w -5553001084199067113
      // 39: lload 2
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -5553279199042715847
      // 42: lload 2
      // 43: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w -5553714552912392862
      // 4b: lload 2
      // 4c: invokedynamic Ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/RichTextView; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w -5553485319583343160
      // 55: lload 2
      // 56: invokedynamic o (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w -5553894417470995286
      // 5e: lload 2
      // 5f: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -5553823903551655418
      // 67: lload 2
      // 68: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
      // 6e: ldc2_w -5554451187613635714
      // 71: lload 2
      // 72: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: ldc2_w -5553162602334128896
      // 7c: lload 2
      // 7d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 1
      // 83: aload 0
      // 84: invokedynamic run (Lorg/rusherhack/client/C_95E4A6;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_95E4A6.lambda$warn$1 (Ljava/lang/String;)V, ()V ]
      // 89: ldc2_w -5554038458103081904
      // 8c: lload 2
      // 8d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: pop
      // 93: return
   }

   @Override
   public void debug(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_95E4A6.a J
      // 03: ldc2_w 57468482664446
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3189549199821210685
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)[I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 93
      // 1c: ldc2_w 3189631239885005204
      // 1f: lload 2
      // 20: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifnull 78
      // 28: goto 35
      // 2b: ldc2_w 3190713860912936403
      // 2e: lload 2
      // 2f: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 1
      // 36: ldc2_w 3189348587408407738
      // 39: lload 2
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w 3189631239885005204
      // 42: lload 2
      // 43: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w 3188600500217369551
      // 4b: lload 2
      // 4c: invokedynamic Ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/RichTextView; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w 3192021556016167816
      // 55: lload 2
      // 56: invokedynamic o (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w 3188983087366560263
      // 5e: lload 2
      // 5f: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w 3189054169257438379
      // 67: lload 2
      // 68: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
      // 6e: ldc2_w 3190713860912936403
      // 71: lload 2
      // 72: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: ldc2_w 3189152459319176109
      // 7c: lload 2
      // 7d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 1
      // 83: aload 0
      // 84: invokedynamic run (Lorg/rusherhack/client/C_95E4A6;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_95E4A6.lambda$debug$3 (Ljava/lang/String;)V, ()V ]
      // 89: ldc2_w 3188836856263592701
      // 8c: lload 2
      // 8d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: pop
      // 93: return
   }

   @Override
   public void info(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_95E4A6.a J
      // 03: ldc2_w 126242542340444
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3251096950662792545
      // 0b: lload 2
      // 0c: invokedynamic Ð (JJ)[I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 93
      // 1c: ldc2_w -3251143579261771978
      // 1f: lload 2
      // 20: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifnull 78
      // 28: goto 35
      // 2b: ldc2_w -3249919097340982415
      // 2e: lload 2
      // 2f: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 1
      // 36: ldc2_w -3251439290302479848
      // 39: lload 2
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -3251143579261771978
      // 42: lload 2
      // 43: invokedynamic o (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w -3250919606192427667
      // 4b: lload 2
      // 4c: invokedynamic Ô (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/RichTextView; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w -3251349002337836944
      // 55: lload 2
      // 56: invokedynamic o (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w -3250528360556878683
      // 5e: lload 2
      // 5f: invokedynamic Ô (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ldc2_w -3250599149857697271
      // 67: lload 2
      // 68: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
      // 6e: ldc2_w -3249919097340982415
      // 71: lload 2
      // 72: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 1
      // 79: ldc2_w -3251489157539523313
      // 7c: lload 2
      // 7d: invokedynamic ð (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 1
      // 83: aload 0
      // 84: invokedynamic run (Lorg/rusherhack/client/C_95E4A6;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_95E4A6.lambda$info$0 (Ljava/lang/String;)V, ()V ]
      // 89: ldc2_w -3250683396172991393
      // 8c: lload 2
      // 8d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_95E4A6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: pop
      // 93: return
   }

   static {
      a();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 41;
               case 1 -> 51;
               case 2 -> 13;
               case 3 -> 15;
               case 4 -> 21;
               case 5 -> 63;
               case 6 -> 31;
               case 7 -> 3;
               case 8 -> 2;
               case 9 -> 53;
               case 10 -> 30;
               case 11 -> 6;
               case 12 -> 1;
               case 13 -> 27;
               case 14 -> 46;
               case 15 -> 58;
               case 16 -> 7;
               case 17 -> 28;
               case 18 -> 22;
               case 19 -> 29;
               case 20 -> 52;
               case 21 -> 19;
               case 22 -> 54;
               case 23 -> 12;
               case 24 -> 24;
               case 25 -> 44;
               case 26 -> 45;
               case 27 -> 62;
               case 28 -> 43;
               case 29 -> 5;
               case 30 -> 36;
               case 31 -> 14;
               case 32 -> 17;
               case 33 -> 39;
               case 34 -> 20;
               case 35 -> 26;
               case 36 -> 37;
               case 37 -> 34;
               case 38 -> 55;
               case 39 -> 23;
               case 40 -> 33;
               case 41 -> 61;
               case 42 -> 48;
               case 43 -> 59;
               case 44 -> 11;
               case 45 -> 35;
               case 46 -> 32;
               case 47 -> 50;
               case 48 -> 42;
               case 49 -> 38;
               case 50 -> 10;
               case 51 -> 4;
               case 52 -> 60;
               case 53 -> 57;
               case 54 -> 25;
               case 55 -> 40;
               case 56 -> 49;
               case 57 -> 0;
               case 58 -> 8;
               case 59 -> 47;
               case 60 -> 18;
               case 61 -> 16;
               case 62 -> 9;
               default -> 56;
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

   private static void a() {
      b[0] = "sQZ-\u0017*oKXq\r>\u007fH\u0013`\t6yMI-\u0095";
      b[1] = "@\u0015#h\u001as@\u001544\u0016|Z^4*\u0016i]/fsF";
      b[2] = "\u0011M\u00105-)\rW\u0012i7=\u001dTYx35\u001bQ\u0003561\u000eSYψ";
      b[3] = "~\u0005M+W/b\u001fOwM;r\u001c\u0004fI3t\u0019^+D*xY_l\u000b-x\u0019NjRtg\u001eOr\u000b\bx\u0014BQ@\"e!C`R";
      b[4] = "ruXO\u0018xl}B\u0000zdk`";
      b[5] = "BWVv,\u0010IXG9M\u001eBSCc";
      b[6] = boolean.class;
      d[6] = "java/lang/Boolean";
      b[7] = "CSzC#\u0001H\\k\f^\u0019[[bE";
      b[8] = int.class;
      d[8] = "java/lang/Integer";
      b[9] = void.class;
      d[9] = "java/lang/Void";
      b[10] = "\t&\u0018(Z\t\u00143@\n\u001b\u0004\f5";
      b[11] = "\u001eiGA:(\u0002sE\u001d <\u0012p\u000e\f$4\u0014uTAɓ";
      b[12] = "Np";
      b[13] = "\u0018{Sp\u000bI\u0006sI?FS\u001cyPcWY\u001cn\u000bpQS\u001fsF?dH\u001dwLrgS\u001dv@pK";
      b[14] = "3J-D=S-B7\u000buS7H/L|Hwh4K`S4N)";
      b[15] = "35{\u00014\u0012c0(h`n75{\u00154S`1(\u0007\nW1gkV7\u000054yh";
      b[16] = "_\u0003N3)r\u0001\u000b\u001d0I4\u0003\u001a\"0+.\u0014\u0005G}.2\u0007f\u001cj.(\u0005\u0000\u001d3y n";
      b[17] = "W\u0015C,\u000b\u001bQ\u0015\u0006#yƠnA\u0001sHN\u0011K\u0000/Eu";
      b[18] = "PR\\W_v\u0000W\u000f>Ĩ\n\\\b]\u0001\u00017\u0002\u0000\u000e\u0002";
      b[19] = "sW&u\u0015,#Ru\u001cT94\u000eK!\u0011j?\u0002r,T)whuzL7%\u000et#\u001b?N";
      b[20] = "\u0000OG\u0018\fvPJ\u0014q^gW\rEq\u000f0\u0007\u0001@H\u0002uDI*OTmZ\u001bLN\r:Rp";
      b[21] = "{%\rqH_*lLr2G,y5;I\u001f9nNg^K?\u0015\tbST#pDgOG@";
      b[22] = "\u0002>)#yO\b?u.BYTo\u0013/x\nIi*\"=I\u0001\u0003-.:\nRnlt#Q8=uu%[^<,\"-0";
      b[23] = "TrVX6R\u0018=Q^[M\u0007|0s\u0011\"T<\u0012\u00061O\u0015f\u000b][";
      b[24] = "\\\u0012*W.{\u0002\u001ayTN)\u0000\u000bFT,'\u0017\u0014#\u0019);\u0004w";
      b[25] = "\u001a;.Q<\u0010J>}8ѧl\u001c4{Ix\u001dM}:J";
      b[26] = "tsT L#$v\u0007IĚ_w*^.\u00199vs\t&r";
      b[27] = "!\u0002lw0~mMkq]J^?\u0010O\nAE9\u0001\u0013c|#\u0014=c/3$\u0012";
      b[28] = "t\u001bk{Bk%R*x8{4f6rDkO\u00171kBy*Z4wQ\u001a";
      b[29] = "~#?v$|2l8pIK\u001a\u0018E]\u0004\f~#?v$|2l8p";
      b[30] = "GW\u007fC}ZAW:L\u000fƅ~\u0000nYjF\u0010\u0006n\u001ce";
      b[31] = "\u000fwT9A9Ax[. ɘ?.\u000ey\u001efMu\u0003!DY";
      b[32] = "!r\u0018+\u0019am=\u001f-t[[]iOJc#dI?\u0006,$b";
      b[33] = "\u0018\u0014kp\u000ffH\u00118\u0019\\`_L|\u0019\f \u001fZl \u0001e\\\u0012\u0006'W}B@`&\u000e*J+";
      b[34] = "\r{eW\fG\\2$Tv]R&4\\v\bP,:M\u0010\t\t{2&";
      b[35] = "p.v%\u001ff<aq#rL\u0003\u0010J\u007f\u0000**1:3O-,";
      b[36] = "{\u0018D\u0002\u000f**Q\u0005\u0001u5'R1\u001a\u001e;@\u0019\u0005\u0012\u001cb\"WG\b\u0013[~N\u001b\u0014\u001e=\u007f\u0017L\u001cu";
      b[37] = "d\u000f\u007f#K,4\n,J\u001467W\u0012wOj(Z+z\n)`0,,\u001272V-uE?Y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(384434562451208L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(384434562451208L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(384434562451208L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 'p' && var8 != 'o' && var8 != 'g') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 208) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_95E4A6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
