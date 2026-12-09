package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public abstract class ToggleableModule extends Module implements IToggleable, IBindable {
   private boolean Ө;
   private static int[] ģ;
   private static final long P = C_D10D50.a(-5560433557242228508L, 8862123832742745108L, MethodHandles.lookup().lookupClass()).a(8349108264448L);
   private static final String[] ib;
   private static final String[] jb;
   private static final Map kb = new HashMap(13);
   private static final Object[] xb = new Object[68];
   private static final String[] yb = new String[68];

   @Override
   public void onDisable() {
   }

   @Override
   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ToggleableModule.P J
      // 03: ldc2_w 38996184507215
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 1792548500388045218
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 14: aload 5
      // 16: aload 1
      // 17: dup_x1
      // 18: invokespecial org/rusherhack/client/api/feature/module/Module.deserialize (Lcom/google/gson/JsonElement;)Z
      // 1b: istore 1
      // 1c: ldc2_w 1799957380109330067
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 25: astore 0
      // 26: astore 4
      // 28: iload 1
      // 29: aload 4
      // 2b: ifnull d9
      // 2e: ifeq d5
      // 31: goto 41
      // 34: ldc2_w 1801103335130239202
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/Throwable
      // 3d: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 40: athrow
      // 41: aload 0
      // 42: sipush 15136
      // 45: ldc2_w 4426791039999226352
      // 48: lload 2
      // 49: lxor
      // 4a: pop2
      // 4b: pop
      // 4c: ldc "toggled"
      // 4e: ldc2_w 1800328482250702769
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/String
      // 57: ldc2_w 1801194964586229680
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast java/lang/String
      // 60: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 63: aload 4
      // 65: ifnull d9
      // 68: goto 78
      // 6b: ldc2_w 1801103335130239202
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: checkcast java/lang/Throwable
      // 74: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 77: athrow
      // 78: ifeq d5
      // 7b: goto 8b
      // 7e: ldc2_w 1801103335130239202
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/Throwable
      // 87: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8a: athrow
      // 8b: bipush 5
      // 8c: bipush 2
      // 8d: ishr
      // 8e: aload 5
      // 90: aload 0
      // 91: sipush 8741
      // 94: ldc2_w 3411966154372884722
      // 97: lload 2
      // 98: lxor
      // 99: pop2
      // 9a: pop
      // 9b: ldc "3' /+-#"
      // 9d: ldc2_w 1792610872395797752
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: checkcast java/lang/String
      // a6: ldc2_w 1800853964157733905
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: checkcast java/lang/String
      // af: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // b2: ldc2_w 1801342249060811222
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // bb: ldc2_w 1799091463275458209
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // c4: bipush 1
      // c5: dup
      // c6: pop2
      // c7: ireturn
      // c8: ldc2_w 1801103335130239202
      // cb: lload 2
      // cc: pop2
      // cd: pop2
      // ce: checkcast java/lang/Throwable
      // d1: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d4: athrow
      // d5: bipush 0
      // d6: bipush 1
      // d7: dup
      // d8: pop2
      // d9: ireturn
   }

   @Override
   public void setToggled(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ToggleableModule.P J
      // 03: ldc2_w 32919870694503
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6901863024383141514
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6904459814605878575
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/api/feature/module/ToggleableModule.Ө Z
      // 21: aload 4
      // 23: ifnull 59
      // 26: iload 0
      // 27: if_icmpne 48
      // 2a: goto 3a
      // 2d: ldc2_w 6905974773440763850
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast java/lang/Throwable
      // 36: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 39: athrow
      // 3a: return
      // 3b: ldc2_w 6905974773440763850
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/lang/Throwable
      // 44: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 47: athrow
      // 48: aload 1
      // 49: iload 0
      // 4a: ldc2_w 6904459814605878575
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: putfield org/rusherhack/client/api/feature/module/ToggleableModule.Ө Z
      // 53: aload 4
      // 55: ifnull 7e
      // 58: iload 0
      // 59: ifeq 74
      // 5c: aload 1
      // 5d: ldc2_w 6906124916027735795
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.onEnable ()V
      // 66: return
      // 67: ldc2_w 6905974773440763850
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/Throwable
      // 70: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 73: athrow
      // 74: aload 1
      // 75: ldc2_w 6904083068967415731
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.onDisable ()V
      // 7e: return
      // 7f: astore 0
      // 80: aload 1
      // 81: ldc2_w 6904688764655629772
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 8a: sipush 26846
      // 8d: ldc2_w 1459359923336815911
      // 90: lload 2
      // 91: lxor
      // 92: pop2
      // 93: pop
      // 94: ldc "Error while toggling module {0}"
      // 96: ldc2_w 6905200959926401177
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast java/lang/String
      // 9f: bipush 2
      // a0: bipush 1
      // a1: dup
      // a2: pop2
      // a3: anewarray 132
      // a6: bipush 1
      // a7: dup
      // a8: pop2
      // a9: dup
      // aa: bipush 5
      // ab: bipush 3
      // ac: ishr
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: aload 1
      // b1: ldc2_w 6904373173672370397
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: invokevirtual org/rusherhack/client/api/feature/module/Module.getName ()Ljava/lang/String;
      // ba: aastore
      // bb: dup
      // bc: bipush 4
      // bd: bipush 5
      // be: ixor
      // bf: dup
      // c0: dup
      // c1: pop2
      // c2: aload 0
      // c3: aastore
      // c4: ldc2_w 6905135107234738967
      // c7: lload 2
      // c8: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: return
   }

   public ToggleableModule(String var1, ModuleCategory var2) {
      this(var1, "", var2);
   }

   public ToggleableModule(String var1, String var2, ModuleCategory var3) {
      long var4 = P ^ 87917049632583L;
      int var10001 = 3 & 4;
      super(var1, var2, var3);
      boolean var10003 = true;
      long var10002 = -1373101337692387825L;
      this.Ө = (boolean)var10001;
      long var8 = -1373572340415182771L;
      IBindManager var9 = RusherHackAPI.getBindManager();
      var10002 = -1369199205044191733L;
      var9.register(this);
   }

   @Override
   public JsonElement serialize() {
      long var1 = P ^ 74256232063225L;
      JsonObject var10000 = h<"L">(super.serialize(), 1967188265269093669L, var1);
      short var10002 = 10445;
      long var10003 = 3523615120021004713L ^ var1;
      h<"L">(
         var10000,
         h<"C">("3' /+-#", 1969976195626538830L, var1),
         h<"C">(h<"Ú">(this, 1968020154687009201L, var1), 1966643025588265738L, var1),
         1969913679209295926L,
         var1
      );
      return var10000;
   }

   @Override
   public void toggle() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ToggleableModule.P J
      // 03: ldc2_w 139099458990379
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3853897483953949754
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w -3846651407328386973
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/client/api/feature/module/ToggleableModule.Ө Z
      // 1d: aload 3
      // 1e: ifnull 4b
      // 21: ifne 4a
      // 24: goto 34
      // 27: ldc2_w -3847604576956235130
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast java/lang/Throwable
      // 30: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 33: athrow
      // 34: bipush 2
      // 35: bipush 3
      // 36: ixor
      // 37: dup
      // 38: dup
      // 39: pop2
      // 3a: goto 4e
      // 3d: ldc2_w -3847604576956235130
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast java/lang/Throwable
      // 46: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 49: athrow
      // 4a: bipush 0
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: ldc2_w -3849462972055913275
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // 57: return
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ToggleableModule.P J
      // 03: ldc2_w 19086498006703
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4827758258408176574
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: invokespecial org/rusherhack/client/api/feature/module/Module.isListening ()Z
      // 16: aload 3
      // 17: ifnull 76
      // 1a: ifeq 72
      // 1d: goto 2d
      // 20: ldc2_w -4819133228123998974
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast java/lang/Throwable
      // 29: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2c: athrow
      // 2d: aload 0
      // 2e: ldc2_w -4820649072524847129
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: getfield org/rusherhack/client/api/feature/module/ToggleableModule.Ө Z
      // 37: aload 3
      // 38: ifnull 76
      // 3b: goto 4b
      // 3e: ldc2_w -4819133228123998974
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/Throwable
      // 47: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4a: athrow
      // 4b: ifeq 72
      // 4e: goto 5e
      // 51: ldc2_w -4819133228123998974
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast java/lang/Throwable
      // 5a: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5d: athrow
      // 5e: bipush 3
      // 5f: bipush 5
      // 60: iand
      // 61: dup
      // 62: dup
      // 63: pop2
      // 64: ireturn
      // 65: ldc2_w -4819133228123998974
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/Throwable
      // 6e: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.b (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 71: athrow
      // 72: bipush 0
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: ireturn
   }

   @Override
   public boolean isToggled() {
      long var1 = P ^ 43441026404501L;
      long var10001 = 3108517198189724125L;
      return this.Ө;
   }

   @Override
   public void onKeybindEvent() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/module/ToggleableModule.P J
      // 003: ldc2_w 115385082962291
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6547146284683338654
      // 00b: lload 1
      // 00c: invokedynamic C (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: dup
      // 018: ldc2_w 6540055514014914894
      // 01b: lload 1
      // 01c: invokedynamic L (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 6539906049026097426
      // 024: lload 1
      // 025: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 3
      // 02b: ifnull 05d
      // 02e: ifeq 183
      // 031: goto 03e
      // 034: ldc2_w 6539937451894231774
      // 037: lload 1
      // 038: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w 6540817052033605204
      // 041: lload 1
      // 042: invokedynamic C (JJ)Lorg/rusherhack/client/api/system/INotificationManager; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 6542364549406884071
      // 04a: lload 1
      // 04b: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: goto 05d
      // 053: ldc2_w 6539937451894231774
      // 056: lload 1
      // 057: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 3
      // 05e: ifnull 089
      // 061: ifeq 183
      // 064: goto 071
      // 067: ldc2_w 6539937451894231774
      // 06a: lload 1
      // 06b: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 4
      // 073: ldc2_w 6540885406858735675
      // 076: lload 1
      // 077: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: goto 089
      // 07f: ldc2_w 6539937451894231774
      // 082: lload 1
      // 083: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: ifeq 0af
      // 08c: sipush 14886
      // 08f: ldc2_w 8836288004022694606
      // 092: lload 1
      // 093: lxor
      // 094: pop2
      // 095: pop
      // 096: ldc_w "\"&&*+-#"
      // 099: ldc2_w 6547364769735628484
      // 09c: lload 1
      // 09d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: goto 0c5
      // 0a5: ldc2_w 6539937451894231774
      // 0a8: lload 1
      // 0a9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: sipush 24168
      // 0b2: ldc2_w 4508697780441781889
      // 0b5: lload 1
      // 0b6: lxor
      // 0b7: pop2
      // 0b8: pop
      // 0b9: ldc_w "disabled"
      // 0bc: ldc2_w 6539304388736482701
      // 0bf: lload 1
      // 0c0: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w 6541085921256929725
      // 0c8: lload 1
      // 0c9: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w 6547196667619511435
      // 0d1: lload 1
      // 0d2: invokedynamic O (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w 6540765796237736201
      // 0da: lload 1
      // 0db: invokedynamic C (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 4
      // 0e2: ldc2_w 6540885406858735675
      // 0e5: lload 1
      // 0e6: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w 6539262686827179781
      // 0ee: lload 1
      // 0ef: invokedynamic L (Ljava/lang/Object;ZJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w 6539381203166882531
      // 0f7: lload 1
      // 0f8: invokedynamic L (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 6541420675913092059
      // 100: lload 1
      // 101: invokedynamic L (Ljava/lang/Object;IJJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w 6541028559680641524
      // 109: lload 1
      // 10a: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: astore 0
      // 110: sipush 14750
      // 113: ldc2_w 3086678410066915700
      // 116: lload 1
      // 117: lxor
      // 118: pop2
      // 119: pop
      // 11a: ldc_w "<enc:70b2819f>"
      // 11d: ldc2_w 6547364769735628484
      // 120: lload 1
      // 121: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: bipush 4
      // 127: bipush 5
      // 128: ixor
      // 129: dup
      // 12a: dup
      // 12b: pop2
      // 12c: anewarray 132
      // 12f: bipush 1
      // 130: dup
      // 131: pop2
      // 132: dup
      // 133: bipush 2
      // 134: bipush 5
      // 135: iand
      // 136: bipush 1
      // 137: dup
      // 138: pop2
      // 139: aload 4
      // 13b: ldc2_w 6540614903843855638
      // 13e: lload 1
      // 13f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: aastore
      // 145: ldc2_w 6540268578127858704
      // 148: lload 1
      // 149: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w 6541085921256929725
      // 151: lload 1
      // 152: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 0
      // 158: ldc2_w 6539559602407333339
      // 15b: lload 1
      // 15c: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: astore 0
      // 162: ldc2_w 6540817052033605204
      // 165: lload 1
      // 166: invokedynamic C (JJ)Lorg/rusherhack/client/api/system/INotificationManager; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w 6541212841975254260
      // 16e: lload 1
      // 16f: invokedynamic O (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 0
      // 175: aload 4
      // 177: invokevirtual java/lang/Object.hashCode ()I
      // 17a: ldc2_w 6539625976905661128
      // 17d: lload 1
      // 17e: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/api/feature/module/ToggleableModule.h (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: return
   }

   @Override
   public void onEnable() {
   }

   @Override
   public String getBindReference() {
      long var1 = P ^ 69925989274391L;
      short var10000 = 24035;
      long var10001 = 5162995456584525672L ^ var1;
      var10001 = -1683200740649349143L;
      String var3 = "feature_module_toggle_%s";
      int var10003 = 5 >> 2;
      Object[] var5 = new Object[5 >> 2];
      int var6 = 1;
      var6 = 3 >> 2;
      boolean var10005 = true;
      long var8 = -1683958433049946195L;
      String var10004 = this.getName();
      long var9 = -1682736252196626960L;
      var5[var6] = var10004.toLowerCase();
      return h<"C">(var3, var5, -1682124184381784460L, var1);
   }

   public static void ơ(int[] var0) {
      ģ = var0;
   }

   public static int[] ŝ() {
      return ģ;
   }

   static {
      long var9 = P ^ 35011029923519L;
      h();
      int[] var10000 = new int[1];
      h<"C">(var10000, -3672462711726214966L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "³±ù«Ä\u008bêRIV³>\r£òQ8z\u0000\u008cð\u009a\u0093ìCì@æ\u0087áh\u009a4\u0085!ºßù#+4ì\u008cb\u009e\u001a\u0081d\u00adI¬âS÷¾\u0018`ÞL'U\u0012\u001545\u0019\u0082ø\u0080\u0010\u0011\u0086W\u0010e<ôÊ÷À\u009c\u009b\u0000\u007fú«\u009a\u0098µ-8I¥h\u0095ÓJ.¹yª\u0005\u008f\u009fÔþkú´cã\u001b«Kù\u0014>\u0092GJ,®ûO>ç ¢©Mêïc\u0015\u0003\u0080tä\t¢TA\u0088ÿo'\u0089\u0010¡ý\u000fd¾Ã|ølZâ\u0086Òëï\u0082\u0018ï2§\nÞðÆemÚàÀý?O=¤Uzf\u0091¯ïÃ";
      int var6 = "³±ù«Ä\u008bêRIV³>\r£òQ8z\u0000\u008cð\u009a\u0093ìCì@æ\u0087áh\u009a4\u0085!ºßù#+4ì\u008cb\u009e\u001a\u0081d\u00adI¬âS÷¾\u0018`ÞL'U\u0012\u001545\u0019\u0082ø\u0080\u0010\u0011\u0086W\u0010e<ôÊ÷À\u009c\u009b\u0000\u007fú«\u009a\u0098µ-8I¥h\u0095ÓJ.¹yª\u0005\u008f\u009fÔþkú´cã\u001b«Kù\u0014>\u0092GJ,®ûO>ç ¢©Mêïc\u0015\u0003\u0080tä\t¢TA\u0088ÿo'\u0089\u0010¡ý\u000fd¾Ã|ølZâ\u0086Òëï\u0082\u0018ï2§\nÞðÆemÚàÀý?O=¤Uzf\u0091¯ïÃ"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = f(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     ib = var7;
                     jb = new String[8];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "î!Þ\u0014àiÛÅ\u0085²ãÃÀþdrÙz5\u0093\u0091\u009dtÂ\u0010Ø©°.\u0012â\bqM)\u001dæG\u0017ëz";
                  var6 = "î!Þ\u0014àiÛÅ\u0085²ãÃÀþdrÙz5\u0093\u0091\u009dtÂ\u0010Ø©°.\u0012â\bqM)\u001dæG\u0017ëz".length();
                  var3 = 24;
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static Throwable b(Throwable var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4640;
      if (jb[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])kb.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               kb.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = ib[var5].getBytes("ISO-8859-1");
         jb[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return jb[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (yb[var4] != null) {
         return var4;
      } else {
         Object var5 = xb[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 49;
               case 1 -> 60;
               case 2 -> 8;
               case 3 -> 52;
               case 4 -> 56;
               case 5 -> 6;
               case 6 -> 21;
               case 7 -> 57;
               case 8 -> 41;
               case 9 -> 33;
               case 10 -> 12;
               case 11 -> 62;
               case 12 -> 27;
               case 13 -> 2;
               case 14 -> 59;
               case 15 -> 16;
               case 16 -> 54;
               case 17 -> 53;
               case 18 -> 13;
               case 19 -> 5;
               case 20 -> 48;
               case 21 -> 7;
               case 22 -> 34;
               case 23 -> 50;
               case 24 -> 39;
               case 25 -> 40;
               case 26 -> 63;
               case 27 -> 28;
               case 28 -> 17;
               case 29 -> 25;
               case 30 -> 32;
               case 31 -> 47;
               case 32 -> 19;
               case 33 -> 55;
               case 34 -> 58;
               case 35 -> 38;
               case 36 -> 30;
               case 37 -> 20;
               case 38 -> 43;
               case 39 -> 22;
               case 40 -> 26;
               case 41 -> 51;
               case 42 -> 29;
               case 43 -> 42;
               case 44 -> 9;
               case 45 -> 37;
               case 46 -> 61;
               case 47 -> 24;
               case 48 -> 36;
               case 49 -> 1;
               case 50 -> 45;
               case 51 -> 31;
               case 52 -> 0;
               case 53 -> 14;
               case 54 -> 3;
               case 55 -> 4;
               case 56 -> 18;
               case 57 -> 35;
               case 58 -> 44;
               case 59 -> 11;
               case 60 -> 10;
               case 61 -> 23;
               case 62 -> 15;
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

            yb[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      xb[0] = ";,qlB<'6s0X(758!\\ 10blQ9=pp'Q=!,sl]&0+z'\u001e\u001d;9q.U(62s\u000f_-!2s";
      xb[1] = "\u0015T\u00117\u0005\u0013\u0019\\\u0010|L\u001b\u0005T\u00127(\u000f\u0019U9u\u0007\u0011\u0013U\b";
      xb[2] = boolean.class;
      yb[2] = "java/lang/Boolean";
      xb[3] = "G\\OX05[FM\u0004*!KE\u0006\u0015.)M@\\X#0A\u0000[\u000f14MC\u0006?\f/\\GN\u001f!!\\GG\u0018\u000f!FOO\u00130";
      xb[4] = "v\u0004\u0001kvRv\u0004\u00167z]lO\u0016)zHk>Gp#\b";
      xb[5] = int.class;
      yb[5] = "java/lang/Integer";
      xb[6] = "l\u0019r@k%p\u0003p\u001cq1`\u0000;\rv\"fEt\u0000p=b\u001f|\u0001w~B\u0005|\u0003x$j\u0004{";
      xb[7] = "\u0013\u001d\bL#U\u0018\u0012\u0019\u0003^M\u000b\u0015\u0010J";
      xb[8] = "*\u000f>1P\u00006\u0015<mJ\u0014&\u0016w|N\u001c \u0013-1C\u0005,S?zC\u00010\u000f<1O\u001a!\b5z\f8*\u0019,sG";
      xb[9] = "\u00053,U|8\u0019).\tf,\t*e\u0018b$\u000f/?Uo=\u0003o\u0019\u000e}%\u000f3\u0003\u001am&+\u0011\u0002";
      xb[10] = "W\u001c\u0016I`#K\u0006\u0014\u0015z7[\u0005_\u0004~?]\u0000\u0005Is&Q@\u0002\u001ea\"]\u0003_.Z#\\#\u0010\ts1]\u001c";
      xb[11] = "Z\u00124ILvG\u0007lk\r{_\u0001";
      xb[12] = "'\u001b34M ;\u00011hW4+\u0002zyP'-G:uK<.\u00007{K<'\u0007zTP!!\u000f=y^!!\u0006:NF%-";
      xb[13] = "eCTa\u0007PeCC=\u000b_\u007f\bC#\u000bJxy\u0012z\\\b";
      xb[14] = void.class;
      yb[14] = "java/lang/Void";
      xb[15] = "fcMJ\u0006qfcZ\u0016\n~|(Z\b\nk{Y\fV^(";
      xb[16] = "K\u00022\"=J@\r#mGNS\f3\"qJD";
      xb[17] = "K;\u001eg'V>\u001b\u0015h6\u0019_\u0015\u001ec2C+";
      xb[18] = "\u0015\u0001N\u001f\u0012N<8R\u0005\u0010\u0012&,B\u0006[\u0003!?DC\u0006\u0005:9H\u0003\u0012N\u001d(U\u0019\u001c\u000e)v";
      xb[19] = "hKeH>CtQg\u0014$WdR,\u0005#Db\u0017g\u0010)Xs\u0017q\u0013.EdKk\u0004)\u0018TL`\u0015/Dn[g\u0014\u000eWt\\";
      xb[20] = "\u0004\u0000EZ\u001d;\u0018\u001aG\u0006\u0007/\b\u0019\f\u0017\u0003'\u000e\u001cVZ\u000e>\u0002\\@\u001d\u0001*E;`\u001d\u0001*&\u0013L\u0015\b+\u0019";
      xb[21] = "\nM-\u001fU_\u0016W/COK\u0006TdRHX\u0000\u0011(XINKv\bXIN\u0004]&T";
      xb[22] = "+[IP\u001ag7AK\f\u0000s'B\u0000\u001d\u0007`!\u0007B\u0011\u000fu-GIP!^+N";
      xb[23] = "\u0015HQ@eP`hZOt\u001f\u0001fQDpEu";
      xb[24] = "\f\u0007I>\u0004P\u0010\u001dKb\u001eD\u0000\u001e\u0000s\u0019W\u0006[B\u007f\u0011B\n\u001bI>?i\f\u0012Iu\u0004";
      xb[25] = "\\\u000e";
      xb[26] = "T)= G\nX!<k\u000e\u0002D)> j\u0016X(\u001flJ\u0000T2";
      xb[27] = "v+1T\u0011\u0000}$ \u001b}\u0003s&\"TQ";
      xb[28] = ":\\rS3%1Sc\u001cR+:XgF";
      xb[29] = "W\u0019\u001c\t}jRI\u001d\b\u0013a\rN\r\n\u007f\\\nU\u0011\u0000b_\nE\r\n~F\nF\u001f\n~am\u0010\bU*\"R\u0016\b^-\u001a";
      xb[30] = "\u001c\u001fGH\u0014'B\u0005\u0007y\u0010-Y9\u0010\u0016\u0004$H\tw@\u0013{\u001c]HF\u0013p\u001be\u001e\u0010\u0002~_[\u0017\u0003S=%";
      xb[31] = "G>\u001c(z\u0007W{\u0015h\u001f\u0017GmMmc\u0000P\u0002B-n\u0013V9]nq\u0003*kE\u007f!\u0017\u0014bV.bm";
      xb[32] = "5M&\u0016P]kWf'H\\@VmNE^a7\u007fNF\u0004v\tv]\u0017G\f";
      xb[33] = "(KZ}FbkFY=*i{\u0007o\"LjS\u0012C*Ekl{H\u007f\u001a8s\u0011X:\u0013x\u0016";
      xb[34] = "Om]\u001bE.\b-JB\u007f%\u001c)h\u001c\u00042\u0015<U;\u0016/\u001cU\u0019\u0011\u0014/Io\u0018\u0013\u000e q";
      xb[35] = "[\u0015T\b\u0007P\u0005\u000f\u00149Ǒ7\u0002\u001d\u0002\u0006\u0013J\u001bT\u0016Hx^\u000b\u0006ZCFW\u0018W\u00199";
      xb[36] = "!V-\tBHb[.I.Cr\u001a\u0012JBiv\u0000;XCV\u001fY<L\u0012\u0013|\u001f(T\u0016,";
      xb[37] = "&\u001c9Zd1a\\.\u0003^:uX\u0006U;8\u0018\u0019,W;m\"\u0018.M4U";
      xb[38] = "\u001d\b:@G=C\u0012zqӘZ\u001d\n1H\u0000e\u001b\n:O";
      xb[39] = "C*\u007fy\u0016m\u0000'|9zf\u0010fF \u0006h\u0013{k.\u0006h\u001a|E.\u001c`\u0012wzG@9\u0011}n7Ei\u0010|\u0000";
      xb[40] = "w\u0016?F}\u000ep\u0005\"\u0000\f[s\u001b$\\`i$Xz\n2>$\u00155\u0003gF\"];K\fWo\u001c9J<P|\u0001\u007f;";
      xb[41] = "\u0012\u001bN#-3U[Yz\u00178A_s\"x8AY7*efJG],)-]#";
      xb[42] = "\\/\u000b\u0019\u0015pCo\u0007\u007f\u0005,^Z\u0010=\u0011&DT\u0001\u001d\u0007*^\u0013\nF\u00043Sq\u0007\u001b\rq\"";
      xb[43] = "Id)hc5\u0012}$0\u0011)\u0015x6f}\u001bD?j>)LEh=d)vDj'k\u0011%\t\u007f+p!\"\u001abm\u0001";
      xb[44] = "\u0016xv3_\u001dHb6\u0002L\u0017To<cI\u001eNp+\u0002^FOd93A\u0006C\u0002\u007fz\u001bC\u0017=yz\u0010D/";
      xb[45] = "e\u0004\u0014]\u0019h4\u001dI^rO\u0013:m!B~k\bAG\u0013g6\u000b";
      xb[46] = "3[06\u0014\u001c5\u0013>~\u007f\u0001dU!i\u001332\u0017x5Nd2L'e\u0007\rqT<k\u007f^{Xye\u0007X3V1\u000e";
      xb[47] = "}#et(v}u<iQ*i>2\u007fQz\u007f/0=k{}5?\u0005?5(+;c=*.}Ul8.->ke+\u007fnD";
      xb[48] = ":\u00023~\u007fMz\f2>@\u001f\u0006[9)%\u000b<Z;3*3;\n>'x\t:\b$(@";
      xb[49] = "~}M\rmS8iU\tR_,osV>M%~jV=_%~}V6W;\u0013\u000fIi\ty,\tIb\u000eA#\u0006Ck[.~SZ70";
      xb[50] = "K+;<\"\\\u0012.<:ZXC3&/\u001dH*n#yc\u001e\u0015h#rd&K+;<\"\\\u0012.<:Z";
      xb[51] = "wD\u001eG?L*\u0011\u0007\u001bTL*\b61\u001e#|\u0011\n\u0015,J?\t\u0011\u001bT";
      xb[52] = "^:wPc1[jvQ\r:\tlw7=1ZvpQl(\u0007u\u001b\u0006m>\rxb]t3U\n Rk*\u001cccJp$dcr^3;Zja\u000fpA";
      xb[53] = "\r\u0017@\u0012&P\n\u0004]TW\u0005\t\u001a[\b;7]^\u000bRm`U\u0006D\u0006%\u0019\u000e\u001fI^W\t\u0015\u001dF\u001eg\u000e\u0006\u0000\u0000o";
      xb[54] = ";N~=br:Ld2Z4afr'72MKn5ZujIp``thS\u007fX";
      xb[55] = "%\u001e \u000ff=(C)M\u00170)[N@{4!\u001ftAy..'0Aw9;\u0016/\u0001{_";
      xb[56] = "u|t,NO2<cutP+#p.\u0018m,8l$\u0005+r<6sL\u0014t<=tt";
      xb[57] = "R!\\I I\f;\u001cx$C\u0011:\u0005\u001c>\\\u0006[\u0012D?H\u0014j\r\u00043.";
      xb[58] = "o\u001fR\u001c\u001a\u00071\u0005\u0012-\u0019\u00079\n\u0006@e\t?\f\\W[\u0000,]\u001f-";
      xb[59] = "O\fXyuk\u0011\u0016\u0018H`\f\u001c\u001aT$75\u0011\u0016\r*\nf\u001aJ\u0004u3k\u0016\u0013\nH";
      xb[60] = "6\u0005/,Jo;X&n;m>GAcWf2\u0004{bU|=<x&\u00004o\u0003~&\u000b3W";
      xb[61] = "q\r\u001fTWf/\u0017_eOg\u0005\u0011F\u000fLlH\u001eF\f\u0016{v\u0017U]U\u0001";
      xb[62] = "K(^\u007fm7ThR\u0019}kI]ESuaQyW\u007f\u0012?M/\u0007!-9M$\u0000\u0019";
      xb[63] = "*\u000b#q+x+\t9~\u0013,p\u001d-}oB*\u000b#q+x+\t9~\u0013,e\\'zu.zZq\u0014..|\u0002p./,f\rH";
      xb[64] = "\u0014'ML\u0018f\u0012oC\u0004spO8X\u0018$$\u0012n\u0002Ls$\\$\u0004\u001f\u000b\"\u0014*L";
      xb[65] = ">q}@S-y1j\u0019iΧ\u0000\"g\u0019X 0uoJWI";
      xb[66] = "W]](>{[GPxSo;\u0003Q*6{\u0001\u0002S09C\u0006RV$ky\u0007PL+S";
      xb[67] = "\u000b\u001c\u0007'5\f\u0006A\u000eeD\u0007\u0006I1/#\u0016\u0007_\u0015$DS\u0006N\fm~R\u0004T\u0003U%\u0012\n[\u0011/|\u0017\r]i<-\u0007T_W5>V\u0017%";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = xb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(yb[var4]);
            xb[var4] = var5;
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
      Object var5 = xb[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = yb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               xb[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     xb[var4] = var13;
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
               var12 = j(1988223435451009L, 0L);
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
      Object var5 = xb[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = yb[var4];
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
               xb[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1988223435451009L, 0L);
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
                     xb[var4] = var19;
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
               var23 = j(1988223435451009L, 0L);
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
         if (var8 != 218 && var8 != 211 && var8 != 'O' && var8 != 197) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/module/ToggleableModule" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
