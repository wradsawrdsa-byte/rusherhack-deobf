package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonArray;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Module implements IModule, EventListener, ILoggable, Globals {
   private final String χ;
   private final List<String> Β;
   private boolean Ӡ;
   private boolean Ω;
   private final List<Setting<?>> ԇ;
   public final ILogger logger;
   private boolean h;
   private final ModuleCategory Y;
   private String Հ;
   private String Һ;
   private boolean ӫ;
   private static Setting[] ƭ;
   private static final long d = C_D10D50.a(4773013650861944106L, -2152244143016086010L, MethodHandles.lookup().lookupClass()).a(53858315846712L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final Object[] vb = new Object[88];
   private static final String[] wb = new String[88];

   @Override
   public boolean isListening() {
      long var1 = d ^ 43415260685278L;
      long var10001 = -4818881488410938889L;
      return this.Ω;
   }

   public void setListening(boolean var1) {
      long var2 = d ^ 112233685637694L;
      long var10002 = -8863183304916383721L;
      this.Ω = var1;
   }

   @Override
   public String getName() {
      long var1 = d ^ 41179886109671L;
      long var10001 = -7116699158246104121L;
      return this.χ;
   }

   public AbstractCommand createCommand() {
      return new ModuleCommand(this);
   }

   @Override
   public boolean isDrawn() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/Module.d J
      // 03: ldc2_w 42102251167194
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4388166064094140678
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4393778712193369114
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/module/Module.isHidden ()Z
      // 1c: aload 3
      // 1d: ifnull 7c
      // 20: ifne 78
      // 23: goto 33
      // 26: ldc2_w -4386869617748432158
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -4393741128350897165
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/feature/module/Module.ӫ Z
      // 3d: aload 3
      // 3e: ifnull 7c
      // 41: goto 51
      // 44: ldc2_w -4386869617748432158
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifeq 78
      // 54: goto 64
      // 57: ldc2_w -4386869617748432158
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 3
      // 65: bipush 5
      // 66: iand
      // 67: dup
      // 68: dup
      // 69: pop2
      // 6a: ireturn
      // 6b: ldc2_w -4386869617748432158
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: bipush 0
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
   }

   public Module(String param1, String param2, ModuleCategory param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/module/Module.d J
      // 003: ldc2_w 110688834017735
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 3
      // 00b: astore 0
      // 00c: astore 3
      // 00d: ldc2_w -8716900870506749209
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 017: aload 1
      // 018: aload 3
      // 019: dup_x1
      // 01a: dup_x2
      // 01b: bipush 4
      // 01c: bipush 5
      // 01d: ixor
      // 01e: aload 3
      // 01f: dup_x1
      // 020: bipush 3
      // 021: bipush 1
      // 022: ishr
      // 023: dup
      // 024: aload 3
      // 025: dup_x1
      // 026: bipush 5
      // 027: bipush 3
      // 028: ishr
      // 029: aload 3
      // 02a: invokespecial java/lang/Object.<init> ()V
      // 02d: new java/util/ArrayList
      // 030: aload 3
      // 031: dup_x1
      // 032: dup
      // 033: pop2
      // 034: dup
      // 035: invokespecial java/util/ArrayList.<init> ()V
      // 038: putfield org/rusherhack/client/api/feature/module/Module.Β Ljava/util/List;
      // 03b: bipush 1
      // 03c: dup
      // 03d: pop2
      // 03e: ldc2_w -8716815334894453449
      // 041: lload 4
      // 043: pop2
      // 044: pop2
      // 045: putfield org/rusherhack/client/api/feature/module/Module.h Z
      // 048: bipush 1
      // 049: dup
      // 04a: pop2
      // 04b: ldc2_w -8711358778634227730
      // 04e: lload 4
      // 050: pop2
      // 051: pop2
      // 052: putfield org/rusherhack/client/api/feature/module/Module.ӫ Z
      // 055: bipush 1
      // 056: dup
      // 057: pop2
      // 058: ldc2_w -8718848790591404002
      // 05b: lload 4
      // 05d: pop2
      // 05e: pop2
      // 05f: putfield org/rusherhack/client/api/feature/module/Module.Ӡ Z
      // 062: bipush 1
      // 063: dup
      // 064: pop2
      // 065: ldc2_w -8717096380304307218
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: putfield org/rusherhack/client/api/feature/module/Module.Ω Z
      // 06f: new java/util/ArrayList
      // 072: aload 3
      // 073: dup
      // 074: pop2
      // 075: dup
      // 076: invokespecial java/util/ArrayList.<init> ()V
      // 079: putfield org/rusherhack/client/api/feature/module/Module.ԇ Ljava/util/List;
      // 07c: dup_x1
      // 07d: ldc2_w -8710740370323388844
      // 080: lload 4
      // 082: pop2
      // 083: pop2
      // 084: putfield org/rusherhack/client/api/feature/module/Module.Հ Ljava/lang/String;
      // 087: putfield org/rusherhack/client/api/feature/module/Module.χ Ljava/lang/String;
      // 08a: astore 6
      // 08c: bipush 5
      // 08d: bipush 2
      // 08e: ishr
      // 08f: aload 3
      // 090: dup
      // 091: dup_x2
      // 092: aload 0
      // 093: aload 3
      // 094: dup_x1
      // 095: aload 2
      // 096: ldc2_w -8717711413434362088
      // 099: lload 4
      // 09b: pop2
      // 09c: pop2
      // 09d: putfield org/rusherhack/client/api/feature/module/Module.Һ Ljava/lang/String;
      // 0a0: putfield org/rusherhack/client/api/feature/module/Module.Y Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0a3: ldc2_w -8711045752774624793
      // 0a6: lload 4
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getfield org/rusherhack/client/api/feature/module/Module.χ Ljava/lang/String;
      // 0ad: ldc2_w -8718468462148612035
      // 0b0: lload 4
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/String
      // 0b7: invokestatic org/rusherhack/client/api/RusherHackAPI.createLogger (Ljava/lang/String;)Lorg/rusherhack/core/logging/ILogger;
      // 0ba: putfield org/rusherhack/client/api/feature/module/Module.logger Lorg/rusherhack/core/logging/ILogger;
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: anewarray 145
      // 0c3: bipush 1
      // 0c4: dup
      // 0c5: pop2
      // 0c6: dup
      // 0c7: bipush 3
      // 0c8: bipush 4
      // 0c9: iand
      // 0ca: bipush 1
      // 0cb: dup
      // 0cc: pop2
      // 0cd: aload 3
      // 0ce: ldc2_w -8711045752774624793
      // 0d1: lload 4
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield org/rusherhack/client/api/feature/module/Module.χ Ljava/lang/String;
      // 0d8: aastore
      // 0d9: ldc2_w -8711546653457500928
      // 0dc: lload 4
      // 0de: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/module/Module.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 6
      // 0e5: ifnonnull 123
      // 0e8: ldc2_w -8718337405274379695
      // 0eb: lload 4
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 0f2: ifeq 118
      // 0f5: goto 106
      // 0f8: ldc2_w -8717852108856037633
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: bipush 0
      // 107: goto 119
      // 10a: ldc2_w -8717852108856037633
      // 10d: lload 4
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: bipush 1
      // 119: ldc2_w -8718122584865131566
      // 11c: lload 4
      // 11e: pop2
      // 11f: pop2
      // 120: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 123: return
   }

   @Override
   public String getReferenceKey() {
      long var1 = d ^ 95376185676299L;
      String var10000 = IModule.super.getReferenceKey();
      short var10001 = 25700;
      long var10002 = 6117126625257758697L ^ var1;
      return "feature.module." + var10000;
   }

   public Module(String var1, ModuleCategory var2) {
      this(var1, "", var2);
   }

   @Override
   public void setDrawn(boolean var1) {
      long var2 = d ^ 33481414141210L;
      long var10002 = -4916114946281139405L;
      this.ӫ = var1;
   }

   @Override
   public ModuleCategory getCategory() {
      long var1 = d ^ 18464120046063L;
      long var10001 = 6858822345304036344L;
      return this.Y;
   }

   public void sendNotification(NotificationType var1, class_2561 var2, int var3) {
      long var4 = d ^ 41782516741861L;
      int var7 = var3;
      Module var8 = this;

      try {
         if (g<"K">(var8, 2900077109467966141L, var4)) {
            g<"K">(g<"Å">(2892290796372796438L, var4), var1, g<"K">(var8, 2892192635037523324L, var4), var2, var7, 2891537604772628758L, var4);
         }
      } catch (class_151 var6) {
         throw g<"Å">(var6, 2891791557806932445L, var4);
      }
   }

   public void sendNotification(NotificationType var1, class_2561 var2) {
      long var3 = d ^ 73978239546228L;
      class_2561 var6 = var2;
      Module var7 = this;

      try {
         long var10 = 3291640447972503340L;
         if (var7.shouldNotify()) {
            long var8 = 3292727743515435399L;
            INotificationManager var9 = RusherHackAPI.getNotificationManager();
            long var10003 = 3292769769929349357L;
            String var10002 = var7.getName();
            long var10004 = 3292117416108578196L;
            var9.send(var1, var10002, (NotificationType)((String)var6));
         }
      } catch (class_151 var5) {
         long var10001 = 3292360376354554956L;
         throw b(var5);
      }
   }

   @Override
   public void sendNotification(NotificationType var1, String var2, int var3) {
      long var4 = d ^ 38943218542546L;
      int var7 = var3;
      Module var8 = this;

      try {
         if (g<"K">(var8, 8721257715645561738L, var4)) {
            g<"K">(g<"Å">(8724737245896701217L, var4), var1, g<"K">(var8, 8724638560324275275L, var4), var2, var7, 8725417818704430832L, var4);
         }
      } catch (class_151 var6) {
         throw g<"Å">(var6, 8725355335426642154L, var4);
      }
   }

   public void addAliases(String... var1) {
      long var2 = d ^ 131627220310146L;
      long var10001 = -4152734849157775432L;
      List var6 = this.Β;
      List var7 = g<"Å">(var1, -4161159868908872463L, var2);
      long var10002 = -4159500489988278430L;
      var6.addAll(var7);
   }

   @Override
   public String getDisplayName() {
      long var1 = d ^ 98946993202599L;
      long var10001 = -325096319121606092L;
      return this.Հ;
   }

   public JsonElement serialize() {
      long var1 = d ^ 129393079502216L;
      Setting[] var10000 = g<"Å">(1965902407045840552L, var1);
      JsonObject var9 = new JsonObject();
      Setting[] var3 = var10000;
      short var10 = 358;
      long var10001 = 1850178990708616548L ^ var1;
      short var13 = 919;
      long var10002 = 3471800956314546076L ^ var1;
      short var10005 = 8301;
      long var10006 = 1513568777009515630L ^ var1;
      g<"K">(var9, g<"Å">("name", 1969811634356316045L, var1), g<"Ô">(this, 1968978000051103144L, var1), 1966595930465675099L, var1);
      g<"K">(
         var9,
         g<"Å">("KMNHA", 1967675411334364919L, var1),
         g<"Å">(g<"Ô">(this, 1969225725125669793L, var1), 1967453701489166220L, var1),
         1969121299374968599L,
         var1
      );
      g<"K">(
         var9,
         g<"Å">("notifications", 1969811634356316045L, var1),
         g<"Å">(g<"Ô">(this, 1967928164799681617L, var1), 1967453701489166220L, var1),
         1969121299374968599L,
         var1
      );
      if (!g<"K">(g<"Ô">(this, 1969413703410412769L, var1), 1970086910359820380L, var1)) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = g<"K">(g<"Ô">(this, 1969413703410412769L, var1), 1967960111062063268L, var1);

         label32:
         while (true) {
            boolean var11 = g<"K">(var6, 1970266690537862099L, var1);

            Setting var7;
            do {
               if (!var11) {
                  break label32;
               }

               Setting var12 = var7 = (Setting)g<"K">(var6, 1970039418232627659L, var1);
               int var14 = 3 & 4;
               boolean var10003 = true;
               var11 = g<"K">(var12, (boolean)var14, 1970146907717216598L, var1);
            } while (var3 == null);

            if (var11) {
               g<"K">(var5, g<"K">(var7, 1966226995093821344L, var1), 1964015134161297631L, var1);
               if (var3 == null) {
                  break;
               }
            }
         }

         short var15 = 1885;
         var10002 = 243879838995442512L ^ var1;
         g<"K">(var9, g<"Å">("settings", 1967675411334364919L, var1), var5, 1968047534540438975L, var1);
      }

      try {
         if (g<"Å">(1967345569653665767L, var1)) {
            g<"Å">(new Setting[2], 1968878780987230875L, var1);
         }

         return var9;
      } catch (class_151 var8) {
         throw g<"Å">(var8, 1967200812435600048L, var1);
      }
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/module/Module.d J
      // 003: ldc2_w 23433566373438
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1800922171743239454
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 1800415458768900348
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: aload 4
      // 023: ifnull 07f
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w 1799898653389320454
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 4
      // 03c: ifnull 081
      // 03f: goto 04f
      // 042: ldc2_w 1799898653389320454
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: ldc2_w 1800852995735285081
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 058: ifeq 080
      // 05b: goto 06b
      // 05e: ldc2_w 1799898653389320454
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: bipush 0
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: goto 07f
      // 072: ldc2_w 1799898653389320454
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ireturn
      // 080: aload 0
      // 081: ldc2_w 1799550858087975125
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 08a: dup
      // 08b: astore 0
      // 08c: sipush 6716
      // 08f: ldc2_w 8370510715487909254
      // 092: lload 2
      // 093: lxor
      // 094: pop2
      // 095: pop
      // 096: ldc_w "name"
      // 099: ldc2_w 1792518139088561211
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast java/lang/String
      // 0a2: ldc2_w 1793828712424576185
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast java/lang/String
      // 0ab: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ae: aload 4
      // 0b0: ifnull 0fd
      // 0b3: ifne 0da
      // 0b6: goto 0c6
      // 0b9: ldc2_w 1799898653389320454
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: bipush 3
      // 0c7: bipush 2
      // 0c8: ishr
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: ireturn
      // 0cd: ldc2_w 1799898653389320454
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: aload 0
      // 0db: sipush 16168
      // 0de: ldc2_w 6680796169899528340
      // 0e1: lload 2
      // 0e2: lxor
      // 0e3: pop2
      // 0e4: pop
      // 0e5: ldc_w "hidden"
      // 0e8: ldc2_w 1799459227387231553
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/String
      // 0f1: ldc2_w 1793828712424576185
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast java/lang/String
      // 0fa: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0fd: aload 4
      // 0ff: ifnull 1b4
      // 102: ifeq 191
      // 105: goto 115
      // 108: ldc2_w 1799898653389320454
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: aload 1
      // 116: aload 0
      // 117: sipush 3090
      // 11a: ldc2_w 8006773487103828900
      // 11d: lload 2
      // 11e: lxor
      // 11f: pop2
      // 120: pop
      // 121: ldc_w "hidden"
      // 124: ldc2_w 1792518139088561211
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/String
      // 12d: ldc2_w 1793482631833427967
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast java/lang/String
      // 136: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 139: ldc2_w 1793906066749189257
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 142: aload 4
      // 144: ifnull 181
      // 147: goto 157
      // 14a: ldc2_w 1799898653389320454
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast net/minecraft/class_151
      // 153: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 156: athrow
      // 157: ifne 180
      // 15a: goto 16a
      // 15d: ldc2_w 1799898653389320454
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: bipush 4
      // 16b: bipush 5
      // 16c: ixor
      // 16d: dup
      // 16e: dup
      // 16f: pop2
      // 170: goto 184
      // 173: ldc2_w 1799898653389320454
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: checkcast net/minecraft/class_151
      // 17c: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17f: athrow
      // 180: bipush 0
      // 181: bipush 1
      // 182: dup
      // 183: pop2
      // 184: ldc2_w 1793128246162829335
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: putfield org/rusherhack/client/api/feature/module/Module.ӫ Z
      // 18d: aload 0
      // 18e: goto 1fe
      // 191: aload 0
      // 192: sipush 5932
      // 195: ldc2_w 7497998256130979999
      // 198: lload 2
      // 199: lxor
      // 19a: pop2
      // 19b: pop
      // 19c: ldc_w "drawn"
      // 19f: ldc2_w 1799459227387231553
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: checkcast java/lang/String
      // 1a8: ldc2_w 1793828712424576185
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast java/lang/String
      // 1b1: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1b4: ifeq 1fd
      // 1b7: aload 1
      // 1b8: aload 0
      // 1b9: sipush 3152
      // 1bc: ldc2_w 1825874525161907169
      // 1bf: lload 2
      // 1c0: lxor
      // 1c1: pop2
      // 1c2: pop
      // 1c3: ldc_w "drawn"
      // 1c6: ldc2_w 1792518139088561211
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/String
      // 1cf: ldc2_w 1793482631833427967
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: checkcast java/lang/String
      // 1d8: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1db: ldc2_w 1793906066749189257
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 1e4: ldc2_w 1793128246162829335
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: putfield org/rusherhack/client/api/feature/module/Module.ӫ Z
      // 1ed: goto 1fd
      // 1f0: ldc2_w 1799898653389320454
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: checkcast net/minecraft/class_151
      // 1f9: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fc: athrow
      // 1fd: aload 0
      // 1fe: sipush 24904
      // 201: ldc2_w 163708944829353727
      // 204: lload 2
      // 205: lxor
      // 206: pop2
      // 207: pop
      // 208: ldc_w "notifications"
      // 20b: ldc2_w 1799459227387231553
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: checkcast java/lang/String
      // 214: ldc2_w 1793828712424576185
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: checkcast java/lang/String
      // 21d: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 220: aload 4
      // 222: ifnull 2a1
      // 225: ifeq 27e
      // 228: goto 238
      // 22b: ldc2_w 1799898653389320454
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: checkcast net/minecraft/class_151
      // 234: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 237: athrow
      // 238: aload 1
      // 239: aload 0
      // 23a: sipush 31827
      // 23d: ldc2_w 8810788792195683308
      // 240: lload 2
      // 241: lxor
      // 242: pop2
      // 243: pop
      // 244: ldc_w "notifications"
      // 247: ldc2_w 1792518139088561211
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: checkcast java/lang/String
      // 250: ldc2_w 1793482631833427967
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: checkcast java/lang/String
      // 259: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 25c: ldc2_w 1793906066749189257
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 265: ldc2_w 1799501153842698215
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: putfield org/rusherhack/client/api/feature/module/Module.Ӡ Z
      // 26e: goto 27e
      // 271: ldc2_w 1799898653389320454
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: checkcast net/minecraft/class_151
      // 27a: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27d: athrow
      // 27e: aload 0
      // 27f: sipush 2680
      // 282: ldc2_w 2986336333995173318
      // 285: lload 2
      // 286: lxor
      // 287: pop2
      // 288: pop
      // 289: ldc_w "settings"
      // 28c: ldc2_w 1799459227387231553
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: checkcast java/lang/String
      // 295: ldc2_w 1793828712424576185
      // 298: lload 2
      // 299: pop2
      // 29a: pop2
      // 29b: checkcast java/lang/String
      // 29e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 2a1: aload 4
      // 2a3: ifnull 3d5
      // 2a6: ifeq 3d1
      // 2a9: goto 2b9
      // 2ac: ldc2_w 1799898653389320454
      // 2af: lload 2
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: checkcast net/minecraft/class_151
      // 2b5: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b8: athrow
      // 2b9: aload 0
      // 2ba: sipush 1476
      // 2bd: ldc2_w 6362066359837649524
      // 2c0: lload 2
      // 2c1: lxor
      // 2c2: pop2
      // 2c3: pop
      // 2c4: ldc_w "settings"
      // 2c7: ldc2_w 1792518139088561211
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: checkcast java/lang/String
      // 2d0: ldc2_w 1793482631833427967
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast java/lang/String
      // 2d9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2dc: ldc2_w 1800695850314493503
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 2e5: ldc2_w 1792672252488506745
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 2ee: astore 0
      // 2ef: aload 0
      // 2f0: ldc2_w 1792903118580035685
      // 2f3: lload 2
      // 2f4: pop2
      // 2f5: pop2
      // 2f6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2fb: ifeq 3d1
      // 2fe: aload 0
      // 2ff: ldc2_w 1792604825736307325
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 30a: checkcast com/google/gson/JsonElement
      // 30d: dup
      // 30e: astore 5
      // 310: aload 4
      // 312: ifnull 384
      // 315: ldc2_w 1800415458768900348
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 31e: aload 4
      // 320: ifnull 3d5
      // 323: goto 333
      // 326: ldc2_w 1799898653389320454
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: ifne 357
      // 336: goto 346
      // 339: ldc2_w 1799898653389320454
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast net/minecraft/class_151
      // 342: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 345: athrow
      // 346: aload 0
      // 347: goto 2f0
      // 34a: ldc2_w 1799898653389320454
      // 34d: lload 2
      // 34e: pop2
      // 34f: pop2
      // 350: checkcast net/minecraft/class_151
      // 353: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 356: athrow
      // 357: aload 5
      // 359: ldc2_w 1799550858087975125
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 362: sipush 29411
      // 365: ldc2_w 294021541071887706
      // 368: lload 2
      // 369: lxor
      // 36a: pop2
      // 36b: pop
      // 36c: ldc_w "name"
      // 36f: ldc2_w 1799459227387231553
      // 372: lload 2
      // 373: pop2
      // 374: pop2
      // 375: checkcast java/lang/String
      // 378: ldc2_w 1793482631833427967
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: checkcast java/lang/String
      // 381: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 384: ldc2_w 1801264982380768453
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 38d: astore 6
      // 38f: aload 1
      // 390: aload 6
      // 392: ldc2_w 1792466791690849748
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: checkcast java/lang/String
      // 39b: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 3a0: dup
      // 3a1: astore 6
      // 3a3: aload 4
      // 3a5: ifnull 3bd
      // 3a8: ifnull 2ef
      // 3ab: goto 3bb
      // 3ae: ldc2_w 1799898653389320454
      // 3b1: lload 2
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: checkcast net/minecraft/class_151
      // 3b7: invokestatic org/rusherhack/client/api/feature/module/Module.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ba: athrow
      // 3bb: aload 6
      // 3bd: aload 5
      // 3bf: ldc2_w 1800751181516976576
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: checkcast com/google/gson/JsonElement
      // 3c8: invokevirtual org/rusherhack/core/setting/Setting.deserialize (Lcom/google/gson/JsonElement;)Z
      // 3cb: pop
      // 3cc: aload 4
      // 3ce: ifnonnull 2ef
      // 3d1: bipush 1
      // 3d2: dup
      // 3d3: dup
      // 3d4: pop2
      // 3d5: ireturn
   }

   @Deprecated(
      forRemoval = true
   )
   public void setNotifications(boolean var1) {
      long var2 = d ^ 66914257827768L;
      long var10002 = 2988593823050666225L;
      this.setNotify(var1);
   }

   @Override
   public void sendNotification(NotificationType var1, String var2) {
      long var3 = d ^ 137858567834711L;
      String var6 = var2;
      Module var7 = this;

      try {
         if (g<"K">(var7, 5948551033666015247L, var3)) {
            g<"K">(g<"Å">(5949572068592377508L, var3), var1, g<"K">(var7, 5949671278201792462L, var3), var6, 5947738755893979261L, var3);
         }
      } catch (class_151 var5) {
         throw g<"Å">(var5, 5950361733014502255L, var3);
      }
   }

   @Override
   public ILogger getLogger() {
      long var1 = d ^ 9115136397988L;
      long var10001 = -3718222666502561860L;
      return this.logger;
   }

   @Override
   public String getDescription() {
      long var1 = d ^ 7284597885145L;
      long var10001 = -3019076807277214202L;
      return this.Һ;
   }

   @Override
   public boolean isHidden() {
      long var1 = d ^ 52024803747808L;
      long var10001 = 4116551029173224208L;
      return this.h;
   }

   @Override
   public List<Setting<?>> getSettings() {
      long var1 = d ^ 82118160249157L;
      long var10001 = 3430050033706162220L;
      return this.ԇ;
   }

   public boolean shouldNotify() {
      long var1 = d ^ 62272944290742L;
      long var10001 = 7309677756293081711L;
      return this.Ӡ;
   }

   public void setDescription(String var1) {
      long var2 = d ^ 85073819624447L;
      long var10002 = 4412505485782936864L;
      this.Һ = var1;
   }

   @Override
   public void registerSettings(Setting<?>... var1) {
      IModule.super.registerSettings(var1);
   }

   public void setHidden(boolean var1) {
      long var2 = d ^ 8678343159644L;
      long var10002 = -1036736189754881108L;
      this.h = var1;
   }

   @Deprecated(
      forRemoval = true
   )
   public boolean areNotificationsEnabled() {
      long var1 = d ^ 24860665883718L;
      long var10001 = -964873851568803810L;
      return this.shouldNotify();
   }

   public void setNotify(boolean var1) {
      long var2 = d ^ 117687565830238L;
      long var10002 = 1628441156777613703L;
      this.Ӡ = var1;
   }

   @Override
   public String[] getAliases() {
      long var1 = d ^ 14251405469254L;
      long var10001 = -5144519348344274564L;
      List var10000 = this.Β;
      int var3 = 3 ^ 3;
      boolean var10003 = true;
      String[] var4 = new String[var3];
      var10003 = true;
      return (String[])g<"K">(var10000, var4, -5150246511640650055L, var1);
   }

   public void setDisplayName(String var1) {
      long var2 = d ^ 108792005722058L;
      int var10001 = 3 & 5;
      long var10004 = -6840900139985182631L;
      this.Հ = var1;
      int var10003 = 1;
      String[] var6 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      boolean var10005 = true;
      var6[var10003] = var1;
      g<"K">(this, var6, -6838900611856526579L, var2);
   }

   public static void ď(Setting[] var0) {
      ƭ = var0;
   }

   public static Setting[] Ϧ() {
      return ƭ;
   }

   static {
      long var9 = d ^ 108770950095884L;
      d();
      Setting[] var10000 = new Setting[1];
      g<"Å">(var10000, -371886090148009185L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "H\u008aëÏ\u0002ê\u009aÐEâËTÎôzÌ\u0010ûÀø³èÄÿöÈGãF\u0083Õ\u0006ò ùJô¶æ\u0011 \u0017Ù\u0017C\u0084s@\r\r\u008c(ZÒ\u0087,\u0085\f\u0000\u0005\u008fi\u0010kÁT \u001b\u009b\u0092æ´\u001a>\u0095v\u0080«\u0096ÝfÔÝ\rF0\u0006\u0003\t\u0001]¤ÛTN(\\TP\u0010±À#\u001d\u0000èBo\f¨ë\u001fÛp\u009dô úñû9·þ\u0006¦\u0017³£Ù¡(èÈêÆP®Q@\u0018jÌ÷vE\u008bq\u001aµ Ïµ?T?ºWÞ°\u001e'³1K'Ñ\u0002\u0085\u0002Q&\r¦5ºQ\u008bçüù\u009fÂ\u0010&}?aÎØ\u0082N\u0000,{j\"4ð{\u0010Ë¾\u0094ä\u0003\u0085\u001eR«nuº²\u001b»j À²£ú8nï}¸\u008cd}\u008d\u001cÝ.Ý}\u008b]h°Á't5ÕÁÜ\t|×\u0018û¯buø\b\u0018SÔ°oúÁ\u0003Ü}\u0002Ðå×¸\u0095}4\u0010\u001b ¼ÄÆßÂ\u009d6\u0090=!âuUè\u0010\u0096é\u0083\u0011\u009c«\u001a`\u0019Uy \u008a\u0019Úõ";
      int var6 = "H\u008aëÏ\u0002ê\u009aÐEâËTÎôzÌ\u0010ûÀø³èÄÿöÈGãF\u0083Õ\u0006ò ùJô¶æ\u0011 \u0017Ù\u0017C\u0084s@\r\r\u008c(ZÒ\u0087,\u0085\f\u0000\u0005\u008fi\u0010kÁT \u001b\u009b\u0092æ´\u001a>\u0095v\u0080«\u0096ÝfÔÝ\rF0\u0006\u0003\t\u0001]¤ÛTN(\\TP\u0010±À#\u001d\u0000èBo\f¨ë\u001fÛp\u009dô úñû9·þ\u0006¦\u0017³£Ù¡(èÈêÆP®Q@\u0018jÌ÷vE\u008bq\u001aµ Ïµ?T?ºWÞ°\u001e'³1K'Ñ\u0002\u0085\u0002Q&\r¦5ºQ\u008bçüù\u009fÂ\u0010&}?aÎØ\u0082N\u0000,{j\"4ð{\u0010Ë¾\u0094ä\u0003\u0085\u001eR«nuº²\u001b»j À²£ú8nï}¸\u008cd}\u008d\u001cÝ.Ý}\u008b]h°Á't5ÕÁÜ\t|×\u0018û¯buø\b\u0018SÔ°oúÁ\u0003Ü}\u0002Ðå×¸\u0095}4\u0010\u001b ¼ÄÆßÂ\u009d6\u0090=!âuUè\u0010\u0096é\u0083\u0011\u009c«\u001a`\u0019Uy \u008a\u0019Úõ"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = d(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     fb = var7;
                     gb = new String[15];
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

                  var4 = "Ægzï´ÚM\u008a\u0089ÿú+[8©vÛµ\u0001\u001bäy\u001f\u0090v\"ù¸½Õ\u0017¯\u0010\u009f\u0006\u0087B\u009cq\u00928\u0004t:y9ãú\u009e";
                  var6 = "Ægzï´ÚM\u008a\u0089ÿú+[8©vÛµ\u0001\u001bäy\u001f\u0090v\"ù¸½Õ\u0017¯\u0010\u009f\u0006\u0087B\u009cq\u00928\u0004t:y9ãú\u009e"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30541;
      if (gb[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])hb.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               hb.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/module/Module", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = fb[var5].getBytes("ISO-8859-1");
         gb[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return gb[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/module/Module" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (wb[var4] != null) {
         return var4;
      } else {
         Object var5 = vb[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 33;
               case 2 -> 28;
               case 3 -> 58;
               case 4 -> 38;
               case 5 -> 9;
               case 6 -> 0;
               case 7 -> 48;
               case 8 -> 10;
               case 9 -> 20;
               case 10 -> 42;
               case 11 -> 34;
               case 12 -> 56;
               case 13 -> 23;
               case 14 -> 7;
               case 15 -> 46;
               case 16 -> 1;
               case 17 -> 59;
               case 18 -> 14;
               case 19 -> 31;
               case 20 -> 25;
               case 21 -> 26;
               case 22 -> 35;
               case 23 -> 3;
               case 24 -> 57;
               case 25 -> 39;
               case 26 -> 30;
               case 27 -> 43;
               case 28 -> 55;
               case 29 -> 62;
               case 30 -> 63;
               case 31 -> 18;
               case 32 -> 16;
               case 33 -> 21;
               case 34 -> 29;
               case 35 -> 49;
               case 36 -> 5;
               case 37 -> 37;
               case 38 -> 11;
               case 39 -> 60;
               case 40 -> 44;
               case 41 -> 53;
               case 42 -> 54;
               case 43 -> 32;
               case 44 -> 47;
               case 45 -> 22;
               case 46 -> 8;
               case 47 -> 45;
               case 48 -> 27;
               case 49 -> 4;
               case 50 -> 6;
               case 51 -> 24;
               case 52 -> 17;
               case 53 -> 52;
               case 54 -> 2;
               case 55 -> 50;
               case 56 -> 13;
               case 57 -> 19;
               case 58 -> 36;
               case 59 -> 41;
               case 60 -> 51;
               case 61 -> 61;
               case 62 -> 12;
               default -> 40;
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

            wb[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      vb[0] = "j\u0018*&x\u000ev\u0002(zb\u001af\u0001ckf\u0012`\u00049&k\u000blD+mk\u000fp\u0018(&g\u0014a\u001f!m$6j\u000e8do";
      vb[1] = boolean.class;
      wb[1] = "java/lang/Boolean";
      vb[2] = "\u007f25KK\u0018t=$\u00046\u0000g:-M";
      vb[3] = "\\+}6N6@1\u007fjT\"P24{P*V7n6]3ZwHmO+V+Ry_(r\tS";
      vb[4] = "{yLv\f/gcN*\u0016;w`\u0005;\u00123qe_v\u001f*}%X!\r.qf\u0005\u001105`bM1\u001d;`bD63;zjL=\f";
      vb[5] = "lU8wT+lU/+X$v\u001e/5X1qo}l\b";
      vb[6] = "\u0018W\u0004:v%\u0004M\u0006fl1\u0014NMwk\"\u0012\u000b\r{p9\u0011L\u0000up9\u0018KMZk$\u001eC\nwe$\u001eJ\r@} \u0012";
      vb[7] = "u\u0017B \fFu\u0017U|\u0000Io\\Ub\u0000\\h-\u0004;W\u001e";
      vb[8] = void.class;
      wb[8] = "java/lang/Void";
      vb[9] = "\u001c~k\u001bSNi^`\u0014B\u0001\u0014Fs\u0013KH|";
      vb[10] = "\u0000\u000bu{&\u0001\f\u0003t0o\t\u0010\u000bv{\u000b\u001d\f\n]9$\u0003\u0006\nl";
      vb[11] = ";%$#GS'?&\u007f]G7<mnZT1y%hTR!%&#|`167xGC\u00178-k\\A!%\"oYC";
      vb[12] = "\u0014\u0002jh]\r\b\u0018h4G\u0019\u0018\u001b#%@\n\u001e^~#[\f\u0012\u001ejh|\u001d\u000f\u0004d(H";
      vb[13] = "\u001eF\u000eU^\b\u0002\\\f\tD\u001c\u0012_G\u0018@\u0014\u0014Z\u001dUM\r\u0018\u001a\u000f\u001eM\t\u0004F\fUO\u0012\u001cY\b\u0015HS\u0010F\u000eUn\u0011\u001eW\u0002)I\u001b\u0014F\f\u0015O\u0018";
      vb[14] = "\u0005]dqF{\u0019Gf-\\o\tD-<Xg\u000fAwqU~\u0003\u0001v+]b\u0019\u0001l=^k\t[pqdb\u000bVf-yk\u0019\\b8Q";
      vb[15] = "H;s\u0015\u001a]V3iZ}\\G(d\u0000[Z";
      vb[16] = "S\u0014\b\u000e\nrX\u001b\u0019Ak|S\u0010\u001d\u001b";
      vb[17] = "V\u0011ik\u007f]Z\u0019h 6UF\u0011jkRAZ\u0010E7jSL";
      vb[18] = "u\u001e_3DWy\u0016^x\r_e\u001e\\3iKy\u001f}\u007fI]u\u0005";
      vb[19] = "m&\u0006@h\u0007D\u001f\u001aZj[^\u000b\nY!JY\u0018\f\u001c|LB\u001e\u0000\\h\u0007e\u000f\u001dFfGQQ";
      vb[20] = "Zm\tY58Fw\u000b\u0005/,Vt@\u0014(?P1\u0002\u0018 *\\q\tY\u000e\u0001Zx\t\u00125";
      vb[21] = "\u0001_\u0000<Q6\u001fW\u001as3*\u0018J";
      vb[22] = "[.(12\u0006E&2~]\u0001C.'#";
      vb[23] = "{(V\u001bMp\u000e\b]\u0014\\?o\u0006V\u001fXe\u001b";
      vb[24] = "_\u001cP\u0005\u0002fA\u0014JJo|Y\u0011C\u0007XzZ\u0013";
      vb[25] = "_[VxJ=*{]w[rKuV|_(?";
      vb[26] = "uJVv:^\u0000j]y+\u0011adVr/K\u0015";
      vb[27] = "*v]\u0010r>!yL_\u001e=/{N\u00102";
      vb[28] = "]of~[\u007ftVzdY#nBjg\u00122iQl\"O4rW`b[\u007fUF}xU?a\u0018";
      vb[29] = "*(.%\ti62,y\u0013}&1gh\u0017u 4=%\u001al,t/n\u001ah0(,%\u0016s!/%nUQ*><g\u001e_$.,l\u0014n<";
      vb[30] = int.class;
      wb[30] = "java/lang/Integer";
      vb[31] = "?Va\u0006|Ae\u0017~GF\u00119J\u0018E*\u0012']y\u0005~\u00122&&C\"\u0004,K{B$\u0007U";
      vb[32] = "\u007f\u0016\u0016 v\b%\u0003\u0017N)^<\"B++3y\u001e\u00160{T%\u0006H1F";
      vb[33] = "\u0011</R\u001d\u0016VnoTwCF+\u0014\n\u000bME69\u0004\u000bML1\u0017\u0004\u0011ED:(mLFF'j\u001d\b\u0014F.R";
      vb[34] = "{{e/l&<)%)\u0006w;}qlkX&\u007fw}|\u001cxj%n;{$r{o\u0006p1pw`>\u007f=,u\u0010";
      vb[35] = "\u0004\u000efbOmN\u0018o-*,5Hg/T=R\u0014\u007fqU\u0000\f\u000b l\u0017gP\u0013~m*";
      vb[36] = ">g4UEEdr5;ҝ~8+9ZEGxjsV";
      vb[37] = "C\u0014\bNte\u0003@\b[\u000fk\u0011\u0004+GM\u007f\u001b\u001e%Vmi\u0017\u0004bP2:\u0000B\u0002BaoAx";
      vb[38] = "K1\u0003-z\u001cYbVl@\u0015K`=h:AY1Z4\"\u001fX\f\u0002=*\u000e\\mBi*\u001b'2\u00045<\u0005Jo\u00053?|";
      vb[39] = "\u0012 M*J>@gPrr<\u00037P\"\u000e:\u0005ZC+\b:\u00116I+M,\u007f";
      vb[40] = "&\u0004\u0010 qftC\rxIl'\u0012>%-\u0005$\u0006Fq-dwG\u0016:I<uN\u0016qp|4\u0004\u001aA";
      vb[41] = "%\u001d\u001d%xZn\u001c\u000b\u007fCǑ\u0015^O*\"\u0005,\u001e\u000e`.5+^\u0015f:Xv_\u0013eC";
      vb[42] = "\b\u00199'/\tR\f8Iu2\f\rm'dKK\u0006a;\u001f\tQ\u0002j2fNZ\u000evI";
      vb[43] = "j:ufK\u0010.huos\u001b<6t\u0016O\u0019j:j.\u001c\u000e8=\u0018/\t]/m\u007fs\u0011\u0003.P!lN\u001el7}t\u0010\u001fQ3cy\u0018\u001d3?b*C`oi|j\n\r2hzis";
      vb[44] = "x\ns!p\u001c3\u000be{KղHI!.*Cq\t`d&s";
      vb[45] = "\u0015\rOUsY^\fY\u000fHϭ%N\u001dZ)\u0006\u001c\u000e\\\u0010%6";
      vb[46] = "OH\u0013Y\u0015\u0006_\n\u0006Y+BD\u0016\u0011\u000flR-KRRJ\f\u0014\u000b\u0013\u0018F<OH\u0013Y\u0015\u0006_\n\u0006Y+";
      vb[47] = ":i\u007f)\u001fR~;\u007f 'Yle~Y\u001b[:i`aHLhn\u0012`]\u001f\u007f>u<EA~\u0003.'\u0016Cxch#]O\u0001`i6L_clhe\u0017\"?:v%^Ob;p&'";
      vb[48] = "QX*SA\u001b\u000bM+=\u0015G\u0001EzGqL\u001eJxMIC\u0012\u0016z";
      vb[49] = "J\u0002&\u0002&8\nV&\u0017]8\u000e,7\u0017;\u001e\u001f\f!\u001b!YLP|\u0011m`\f\u00116\u001d]";
      vb[50] = "S\u0013_nB}A@\n/xtSB9h\u001feRT\u001dcx$E\u0013\u001f/\u001fx]M\u001e\u0012Ag\u0002P\\u\u001d\u007f\\Qa,AyCW\fq@\u007f@.";
      vb[51] = "\u0007b|\u0003x%\tyhD\u0004u\u0012^y\u0002x\u001c\bzs\u001b9,\ng$D\u0004q\u0013}yAg#T`!y";
      vb[52] = "\u007fpK1HR%eJ_ӊiyxK!E\u000e%`\u0015 ";
      vb[53] = "`8(l\u001f' l(yd)2(\u000be&=82\u000bd\u001e/.T(n\u001d:emr/\u0002{_";
      vb[54] = "Z\u0017eH\u001el\u0011\u0016s\u0012%o\u0007\u0016d\rDj\u000e\f{\u001a%<\u0006\u0007{\fD|R\u0007nw\u001c=Z\f9N\\|\u0010\u0000\t";
      vb[55] = "p\nSNK\u001f0^S[0\u001f4$B[V82\u0002]<\t@\u007f\u0007\t\u0005I\u00015\u000b9";
      vb[56] = "ht%\u0003+\u00052a$mϵ>4>u\u0017$G/=\"\u0012\u001b";
      vb[57] = "+Tx\u0015Z\u0011qAy{;*wF)\u0014\u0006N-[ \u0007";
      vb[58] = "jv 1'\u001781=i\u001f\b`E=*v\u0005\u0007m';}I7o:l\"tfl,2\"Ddq{m\u001f";
      vb[59] = "v\u0001\u001bHd\u0015,\u0014\u001a&4.pM\u0016Gd\u00170\f\\K";
      vb[60] = "H9b\u0004N-\u00038t^u9\u00159oR\u0011#\n.\u000e\u0004\u0019(\n8oDM(\u001fC";
      vb[61] = "ZpU2Z\u001f\u001a$U'!\u0011\b`v;z\u0002\u001f}Y/!G\u001f!A}F\u001b\u0007\u007f@@";
      vb[62] = "\u0013VcpkTICb\u001e \u0002Pb9b:\u0001]$g k\u000e\u001c\u001d'a!\u0002,\u001agz'\u0016AGf|$o";
      vb[63] = "bA$\u00019|8T%oΨGd\r)\u000e9~$Lc\u0002";
      vb[64] = "\u0005X~flbQ]bt\u0001dWXXw}w[Bl\u001a8q\u0007Z>}diY[\u0003*{g\u0005\u001flazq_$";
      vb[65] = "I_ !*\u0007\u0007_`-W\u0015xVev)\u0004\u001f\n}((9A\u0015\"5j^\u001d\r|4W";
      vb[66] = "j\tWE\u0006\u001c`\t\u0012Sh\u0016n\u0019Q\"\u0002\u0014h\u0017G^\u0003\u000el\u0006-";
      vb[67] = "\u0016s3\u001cB_L2,]x\u0007\u0000n0\t\u0004\u0001\u0006\u0003#\u0000\u0002\u0001\u0012o)\u0000G\u0017|";
      vb[68] = "l}\u000emc\u001b'|\u00187X\u000f<`\u001f64/1}\u0003;<\u0015.jbkfD=7[+'\u000e1\u0007[lh\u0015l>\u001b-\"\u0019\\";
      vb[69] = ">+]Q3|ll@\t\u000b~(\u001c_HwnSh\u0004\u0000j/j(EJf\u001f";
      vb[70] = "~ja:D\u0002tj$,*\u000e~q]0Z\u0012\u00173%mK^.sd'Gn";
      vb[71] = "\u0019+2'zuC>3I&#]4u(#*G+bIu\"L+t(5vL>\u000fpt~Gi6054KY";
      vb[72] = "f\u0005OYZP<\u0010N7\u000b\u0010\u0019\u0016\u001e[\u0007\rYNL\u0007\u000b[`\u000e\rM\u0007k";
      vb[73] = "ZxI\u0005 \u001d\u0000mHkӳ&\\4D\n \u001f\u001cu\u000e\u0006";
      vb[74] = "\bZQ\u0007_,ROPiՠ\u0017ZR\u000b\bWt\b\u0015\u0016P";
      vb[75] = "\u0004=X\u000bs\u007f^(YeϙDV5\u0002\u0004{'\u0004r\u001f\\";
      vb[76] = "\u001cn\u000eyuAF{\u000f\u0017,\u0016OUWv,\u0001Ng3)>\u0003_{_l:@^\u001c\r.!\u0006ZqP/'\u0005#";
      vb[77] = "O) \u0012c>\u0015<!|(h\n:t\u00182w\u001d[\"\u00109w\u000b:bD9bp";
      vb[78] = "$9\u007f\u001eP\u000b6j*_j\u0004%xA[\u0010V69&\u0007\b\b7\u0004~\u000e\u0000\u00193e>Z\u0000\fH";
      vb[79] = "Lo&S|C\b=&ZDH\u001ac'#xJLo9\u001b+]\u001ehK\u001a>\u000e\t8,F&P\b\u0005rYyMJb.A'Lw;rG8J\u001afsA;3";
      vb[80] = "1pG=sokeFS84i\u007f\u001e?\u00053rc\u0014\"Cm02\u001bcz-qx\u0017S";
      vb[81] = "lcb(Qw6vcFԩLjkb8\\+6s<9";
      vb[82] = "58:\u0002V\u001bo-;lš irj\u0016YYrq=\u0013f\u001e3.{\u0015\u000bC2(xl";
      vb[83] = "?\u0007Am]H-T\u0014,gH:A\u007f(\u001d\u0015-\u0007\u0018t\u0005K,:F/WIc\u0003\u0006n\u001dES";
      vb[84] = "+\n\u0001}'\fk^\u0001h\\\u0002y\u001a\"t\u0016\ns\u0002\u0006f:m-X[nlTm\u0019\u0011b\\";
      vb[85] = "\u001a\u00068Bf|@\u00139,ΙG\u001c\u000e8Rk @\u0016fS";
      vb[86] = "^>\u0001Hsy\u001al\u0001AKr\b2\u00008wp^>\u001e\u0000$g\f9l\u000114\u001bi\u000b])j\u001aTPFzh\u001c4\u0016B1dejU\\7p\b7TZ4\t";
      vb[87] = "\u0002\rJc?^\u0010^\u001f\"\u0005W\u0002\\,ebF\u0003J\bn\u0005\u0007\u0014\r\n\"b[\fS\u000b\u001fg\u0004\u0011\u000bJ%wF\u0004\u000bt!<Z\u0012I\u0019|=\\\u00110";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = vb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(wb[var4]);
            vb[var4] = var5;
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
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = wb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               vb[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     vb[var4] = var13;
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
               var12 = f(1177411396068160L, 0L);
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
      Object var5 = vb[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = wb[var4];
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
               vb[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1177411396068160L, 0L);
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
                     vb[var4] = var19;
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
               var23 = f(1177411396068160L, 0L);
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
         if (var8 != 212 && var8 != 'h' && var8 != 250 && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/module/Module" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
