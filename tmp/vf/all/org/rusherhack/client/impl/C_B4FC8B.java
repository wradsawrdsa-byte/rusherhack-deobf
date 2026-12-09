package org.rusherhack.client.impl;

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
import java.util.Set;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class C_B4FC8B implements IThemeManager {
   private C_0DF0B1 j;
   private ITheme Π;
   private ITheme ϕ;
   private C_75C3F6 ҿ;
   private final C_632E92 ɇ;
   private C_ECFE96 Ҫ;
   private ITheme ԛ;
   private final HashMap<ITheme, JsonConfiguration> ҕ;
   private final List<C_93551E> Ì;
   private C_A5A566 Ǥ;
   private static int[] Ə;
   private static final long b = C_D10D50.a(-5799807000722460184L, -2436610182182279297L, MethodHandles.lookup().lookupClass()).a(93006437406657L);
   private static final String c;
   private static final Object[] f = new Object[84];
   private static final String[] g = new String[84];

   public void ǘ(ITheme var1) {
      long var2 = b ^ 13522358794989L;
      long var10002 = -8775172488627613853L;
      this.Π = var1;
   }

   public Set<ITheme> P() {
      long var1 = b ^ 127499485383282L;
      long var10001 = -675035164289602794L;
      var10001 = -674604373015106807L;
      return this.ҕ.keySet();
   }

   @Subscribe(
      priority = 10
   )
   private void Ҟ(EventRusherHack$PostInit var1) {
      long var2 = b ^ 75193945389691L;
      long var10000 = -8739672855974101264L;
      int[] var4 = ʟ();
      long var10001 = -8743460987435181281L;
      var10001 = -8742644275661732836L;
      Set var9 = this.ҕ.entrySet();
      var10001 = -8743115821625510526L;
      Iterator var8;
      Iterator var10 = var8 = var9.iterator();

      while (true) {
         var10001 = -8743244376921314740L;
         if (!var10.hasNext()) {
            long var10009 = -8739351392681468898L;
            var10009 = -8742932325956735519L;
            this.Ì.clear();
            long var10008 = -8740002805904184023L;
            C_A5A566 var10007 = this.ċ();
            var10008 = -8741625199441460630L;
            this.ʧ(var10007);
            long var10006 = -8741377956015022098L;
            C_ECFE96 var10005 = this.Ƒ();
            var10006 = -8741625199441460630L;
            this.ʧ(var10005);
            long var10004 = -8742988354276702089L;
            C_0DF0B1 var26 = this.Ζ();
            var10004 = -8741625199441460630L;
            this.ʧ(var26);
            boolean var30 = true;
            C_75C3F6 var23 = new C_75C3F6(3);
            long var27 = -8741946108571160434L;
            this.ҿ = var23;
            var10001 = -8741946108571160434L;
            var10001 = -8739900284537874480L;
            long var24 = -8741718537968309049L;
            this.ҿ.ϛ(Enum_F9269C.RIGHT);
            break;
         }

         var10001 = -8743654518305424033L;
         Entry var7 = (Entry)var8.next();

         try {
            var10000 = -8741423355464011430L;
            var10001 = -8743536220370191580L;
            C_75C6FC var12 = C_D4316F.π.ʬ();
            long var10002 = -8741858173738263728L;
            Configuration var19 = (Configuration)var7.getValue();
            long var10003 = -8743366189856039920L;
            ISerializable var22 = (ISerializable)var7.getKey();
            var10003 = -8741273360984610359L;
            var12.registerConfig(var19, var22);
            if (var4 == null) {
               break;
            }

            var10 = var8;
         } catch (class_151 var6) {
            var10001 = -8742815763854882719L;
            throw a(var6);
         }
      }
   }

   @Override
   public ITheme getWindowsTheme() {
      long var1 = b ^ 71923599656404L;
      long var10001 = 4109300488257692009L;
      return this.ԛ;
   }

   public void ġ(ITheme var1) {
      long var2 = b ^ 100270889116110L;
      long var10002 = -2513798739289602701L;
      this.ԛ = var1;
   }

   @Override
   public HudHandlerBase getHudHandler() {
      long var1 = b ^ 15449238930851L;
      long var10001 = -471099654737465299L;
      var10001 = -473084441478351102L;
      return this.Π.getHudHandler();
   }

   public C_B4FC8B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_B4FC8B.b J
      // 003: ldc2_w 101342476352836
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4722421817113901519
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_B4FC8B.ʟ ()[I
      // 011: aload 0
      // 012: dup
      // 013: aconst_null
      // 014: aload 0
      // 015: dup_x2
      // 016: aconst_null
      // 017: dup
      // 018: aload 0
      // 019: dup_x1
      // 01a: aconst_null
      // 01b: aload 0
      // 01c: dup
      // 01d: dup_x1
      // 01e: dup2
      // 01f: dup2
      // 020: dup2
      // 021: invokespecial java/lang/Object.<init> ()V
      // 024: new org/rusherhack/client/impl/C_632E92
      // 027: aload 0
      // 028: dup_x2
      // 029: dup
      // 02a: pop2
      // 02b: dup
      // 02c: invokespecial org/rusherhack/client/impl/C_632E92.<init> ()V
      // 02f: putfield org/rusherhack/client/impl/C_B4FC8B.ɇ Lorg/rusherhack/client/impl/C_632E92;
      // 032: new java/util/HashMap
      // 035: aload 0
      // 036: dup
      // 037: pop2
      // 038: dup
      // 039: invokespecial java/util/HashMap.<init> ()V
      // 03c: putfield org/rusherhack/client/impl/C_B4FC8B.ҕ Ljava/util/HashMap;
      // 03f: ldc2_w 4725026100422012661
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: getfield org/rusherhack/client/impl/C_B4FC8B.ɇ Lorg/rusherhack/client/impl/C_632E92;
      // 048: ldc2_w 4722567158861820938
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: putfield org/rusherhack/client/impl/C_B4FC8B.ϕ Lorg/rusherhack/client/api/ui/theme/ITheme;
      // 051: ldc2_w 4725026100422012661
      // 054: lload 1
      // 055: pop2
      // 056: pop2
      // 057: getfield org/rusherhack/client/impl/C_B4FC8B.ɇ Lorg/rusherhack/client/impl/C_632E92;
      // 05a: ldc2_w 4724561308852930762
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: putfield org/rusherhack/client/impl/C_B4FC8B.Π Lorg/rusherhack/client/api/ui/theme/ITheme;
      // 063: ldc2_w 4725026100422012661
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: getfield org/rusherhack/client/impl/C_B4FC8B.ɇ Lorg/rusherhack/client/impl/C_632E92;
      // 06c: ldc2_w 4726305999687129593
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: putfield org/rusherhack/client/impl/C_B4FC8B.ԛ Lorg/rusherhack/client/api/ui/theme/ITheme;
      // 075: new java/util/ArrayList
      // 078: aload 0
      // 079: dup
      // 07a: pop2
      // 07b: dup
      // 07c: invokespecial java/util/ArrayList.<init> ()V
      // 07f: putfield org/rusherhack/client/impl/C_B4FC8B.Ì Ljava/util/List;
      // 082: ldc2_w 4724970687823182938
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: putfield org/rusherhack/client/impl/C_B4FC8B.Ǥ Lorg/rusherhack/client/impl/C_A5A566;
      // 08b: ldc2_w 4722914737591192028
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: putfield org/rusherhack/client/impl/C_B4FC8B.Ҫ Lorg/rusherhack/client/impl/C_ECFE96;
      // 094: ldc2_w 4723003112973389541
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: putfield org/rusherhack/client/impl/C_B4FC8B.j Lorg/rusherhack/client/impl/C_0DF0B1;
      // 09d: ldc2_w 4724634570550097841
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: putfield org/rusherhack/client/impl/C_B4FC8B.ҿ Lorg/rusherhack/client/impl/C_75C3F6;
      // 0a6: ldc2_w 4725026100422012661
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/C_B4FC8B.ɇ Lorg/rusherhack/client/impl/C_632E92;
      // 0af: ldc2_w 4726029531571216336
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast org/rusherhack/client/api/ui/theme/ITheme
      // 0b8: invokevirtual org/rusherhack/client/impl/C_B4FC8B.registerTheme (Lorg/rusherhack/client/api/ui/theme/ITheme;)V
      // 0bb: astore 3
      // 0bc: ldc2_w 4725419807499685218
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0c5: aload 0
      // 0c6: ldc2_w 4724781748648370444
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 0cf: aload 3
      // 0d0: ifnonnull 10a
      // 0d3: ldc2_w 4723143563589954863
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 0dc: ifeq 100
      // 0df: goto 0ef
      // 0e2: ldc2_w 4725506545370287966
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: bipush 0
      // 0f0: goto 101
      // 0f3: ldc2_w 4725506545370287966
      // 0f6: lload 1
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: bipush 1
      // 101: ldc2_w 4726128349178103026
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 10a: return
   }

   public C_A5A566 ċ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B4FC8B.b J
      // 03: ldc2_w 49806766013311
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8668838877685530636
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_B4FC8B.ʟ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -8671392283179828639
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_B4FC8B.Ǥ Lorg/rusherhack/client/impl/C_A5A566;
      // 1c: aload 3
      // 1d: ifnull 61
      // 20: ifnonnull 57
      // 23: goto 33
      // 26: ldc2_w -8669659846661797531
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: new org/rusherhack/client/impl/C_A5A566
      // 36: aload 0
      // 37: dup_x1
      // 38: dup
      // 39: pop2
      // 3a: dup
      // 3b: invokespecial org/rusherhack/client/impl/C_A5A566.<init> ()V
      // 3e: ldc2_w -8671392283179828639
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: putfield org/rusherhack/client/impl/C_B4FC8B.Ǥ Lorg/rusherhack/client/impl/C_A5A566;
      // 47: goto 57
      // 4a: ldc2_w -8669659846661797531
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w -8671392283179828639
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/C_B4FC8B.Ǥ Lorg/rusherhack/client/impl/C_A5A566;
      // 61: areturn
   }

   public List<C_93551E> Ŧ() {
      long var1 = b ^ 96016897226856L;
      long var10001 = -4277147481947660787L;
      return this.Ì;
   }

   @Override
   public PanelHandlerBase<?> getClickGuiHandler() {
      long var1 = b ^ 80003501487203L;
      long var10001 = -8597660689787077331L;
      var10001 = -8597913946426176863L;
      return this.ϕ.getClickGuiHandler();
   }

   public Configuration ը(ITheme var1) {
      long var2 = b ^ 33463657120280L;
      long var10001 = -4698478706246376580L;
      long var10002 = -4695409797789836336L;
      return this.ҕ.get(var1);
   }

   public void ϐ(ITheme var1) {
      long var2 = b ^ 49156461215236L;
      long var10002 = 4812550651408512842L;
      this.ϕ = var1;
   }

   @Override
   public ITheme getHudTheme() {
      long var1 = b ^ 89563946271482L;
      long var10001 = 4480815702521263988L;
      return this.Π;
   }

   @Override
   public WindowHandlerBase getWindowHandler() {
      long var1 = b ^ 62806403072091L;
      long var10001 = -4861544053483510554L;
      var10001 = -4857356610006917816L;
      return this.ԛ.getWindowHandler();
   }

   public void ʧ(C_93551E var1) {
      long var2 = b ^ 43179313591978L;
      long var10001 = 749555837544255695L;
      long var10002 = 749221262250522080L;
      this.Ì.add(var1);
      var10001 = 756246628357624255L;
      IRusherHackRegistry var7 = RusherHackAPI.getRegistry();
      long var10003 = 748841585839454722L;
      var7.register(var1);
   }

   public C_0DF0B1 Ζ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B4FC8B.b J
      // 03: ldc2_w 25881342965774
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 343155642312014981
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_B4FC8B.ʟ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 342609939020811183
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_B4FC8B.j Lorg/rusherhack/client/impl/C_0DF0B1;
      // 1c: aload 3
      // 1d: ifnull 61
      // 20: ifnonnull 57
      // 23: goto 33
      // 26: ldc2_w 350740398929938964
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: new org/rusherhack/client/impl/C_0DF0B1
      // 36: aload 0
      // 37: dup_x1
      // 38: dup
      // 39: pop2
      // 3a: dup
      // 3b: invokespecial org/rusherhack/client/impl/C_0DF0B1.<init> ()V
      // 3e: ldc2_w 342609939020811183
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: putfield org/rusherhack/client/impl/C_B4FC8B.j Lorg/rusherhack/client/impl/C_0DF0B1;
      // 47: goto 57
      // 4a: ldc2_w 350740398929938964
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w 342609939020811183
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/C_B4FC8B.j Lorg/rusherhack/client/impl/C_0DF0B1;
      // 61: areturn
   }

   public C_ECFE96 Ƒ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B4FC8B.b J
      // 03: ldc2_w 112108516938760
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1673843439303044989
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_B4FC8B.ʟ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -1673350922487652208
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_B4FC8B.Ҫ Lorg/rusherhack/client/impl/C_ECFE96;
      // 1c: aload 3
      // 1d: ifnull 61
      // 20: ifnonnull 57
      // 23: goto 33
      // 26: ldc2_w -1668470449244346862
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: new org/rusherhack/client/impl/C_ECFE96
      // 36: aload 0
      // 37: dup_x1
      // 38: dup
      // 39: pop2
      // 3a: dup
      // 3b: invokespecial org/rusherhack/client/impl/C_ECFE96.<init> ()V
      // 3e: ldc2_w -1673350922487652208
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: putfield org/rusherhack/client/impl/C_B4FC8B.Ҫ Lorg/rusherhack/client/impl/C_ECFE96;
      // 47: goto 57
      // 4a: ldc2_w -1668470449244346862
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/C_B4FC8B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w -1673350922487652208
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/C_B4FC8B.Ҫ Lorg/rusherhack/client/impl/C_ECFE96;
      // 61: areturn
   }

   @Override
   public ITheme getDefaultTheme() {
      long var1 = b ^ 86131319481599L;
      long var10001 = 6352811375720691534L;
      return this.ɇ;
   }

   @Override
   public ITheme getClickGuiTheme() {
      long var1 = b ^ 86540186028593L;
      long var10001 = -649363519189040257L;
      return this.ϕ;
   }

   @Override
   public void registerTheme(ITheme var1) {
      long var2 = b ^ 116696280561605L;
      C_B4FC8B var5 = this;
      long var10000 = -8428381602312866994L;
      ʟ();
      long var10002 = -8425133827286408987L;
      String var10001 = Pair.$(c);
      long var10003 = -8428341731408730184L;
      String var11 = var1.getName();
      var10003 = -8427949662772252422L;
      JsonConfiguration var7 = JsonConfiguration.createConfiguration(var10001, var11);

      try {
         long var10 = -8424314264230127967L;
         var10003 = -8426595154564287388L;
         var5.ҕ.put(var1, var7);
         var10000 = -8424637406732575684L;
         if (Setting.ԉ()) {
            b<"N">(new int[2], -8425881814493484361L, var2);
         }
      } catch (class_151 var6) {
         long var9 = -8424711927430609441L;
         throw a(var6);
      }
   }

   public C_75C3F6 b() {
      long var1 = b ^ 124703755484877L;
      long var10001 = -4460697381881859016L;
      return this.ҿ;
   }

   public static void ɠ(int[] var0) {
      Ə = var0;
   }

   public static int[] ʟ() {
      return Ə;
   }

   static {
      long var3 = b ^ 47031406988450L;
      c();
      long var10000 = 8101728832113068073L;
      if (ʟ() == null) {
         b<"N">(new int[4], 8103666528972886480L, var3);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("¡¨y¶mÌ\u000f\u008e".getBytes("ISO-8859-1"));
      String var6 = a(var2).intern();
      byte var10001 = -1;
      c = var6;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 55;
               case 2 -> 20;
               case 3 -> 6;
               case 4 -> 9;
               case 5 -> 16;
               case 6 -> 23;
               case 7 -> 62;
               case 8 -> 54;
               case 9 -> 0;
               case 10 -> 34;
               case 11 -> 13;
               case 12 -> 27;
               case 13 -> 3;
               case 14 -> 14;
               case 15 -> 46;
               case 16 -> 43;
               case 17 -> 58;
               case 18 -> 11;
               case 19 -> 25;
               case 20 -> 48;
               case 21 -> 30;
               case 22 -> 51;
               case 23 -> 45;
               case 24 -> 37;
               case 25 -> 4;
               case 26 -> 21;
               case 27 -> 59;
               case 28 -> 1;
               case 29 -> 44;
               case 30 -> 17;
               case 31 -> 39;
               case 32 -> 8;
               case 33 -> 26;
               case 34 -> 40;
               case 35 -> 41;
               case 36 -> 24;
               case 37 -> 32;
               case 38 -> 31;
               case 39 -> 36;
               case 40 -> 56;
               case 41 -> 50;
               case 42 -> 5;
               case 43 -> 33;
               case 44 -> 38;
               case 45 -> 61;
               case 46 -> 35;
               case 47 -> 63;
               case 48 -> 15;
               case 49 -> 2;
               case 50 -> 57;
               case 51 -> 22;
               case 52 -> 60;
               case 53 -> 18;
               case 54 -> 19;
               case 55 -> 42;
               case 56 -> 12;
               case 57 -> 47;
               case 58 -> 7;
               case 59 -> 10;
               case 60 -> 52;
               case 61 -> 49;
               case 62 -> 53;
               default -> 29;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      f[0] = "NH)n, RR+264BQ`#2<DT:n78QV`Ӡ";
      f[1] = "\u0018TO\u001evN\u0004NMBlZ\u0014M\u0006ShR\u0012H\\\u001emV\u0007J\u0006Ŵ";
      f[2] = "\u007fS\rl\u00193a[\u0017#\u007f'fZ6lG";
      f[3] = ")5CPgW7=Y\u001f\u001aG7";
      f[4] = "P.a)\u0015$L4cu\u000f0\\7(d\u000b8Z2r)\u000e<O0(ͽ";
      f[5] = "d+";
      f[6] = "Lx\u0011>%#Lx\u0006b),V3\u0006|)9QBT%y";
      f[7] = "N<\u0012r\u0006VP4\b=dJW)";
      f[8] = "5dF\u007f3/)~D#);9}\u000f2-3?xU\u007f *38T8o.2sL4o\u0013\u000e~D<$";
      f[9] = "8\u001490y\u00113\u001b(\u007f\u0018\u001f8\u0010,%";
      f[10] = "\b\u0019e\u0004\u0007_\u0014\u0003gX\u001dK\u0004\u0000,I\u0019C\u0002\u0005v\u0004\u0014Z\u000eEwC[]\u000e\u0005fE\u0002\u00040\u0002lN\u001a]/\nlN\u0019O\u0015)cY\u0010";
      f[11] = "CQ-\bxe_K/TbqOHdEfyIM>\bc}\\OdȘ";
      f[12] = "Uf-Ae*I|/\u001d\u007f>Y\u007fd\f{6_z>A~2Jxdԫ";
      f[13] = "{1F\u0010y?g+DLc+w(\u000f]g#q-U\u0010b'd/\u000fі";
      f[14] = "z(\u001b\u000fk0f2\u0019Sq$v1RBv7pt\u0019W|+at9W|+a\u0018\tR";
      f[15] = void.class;
      g[15] = "java/lang/Void";
      f[16] = "du\f}BPxo\u000e!XDhlE0_Wn)\u00186DQbi\f}c@\u007fs\u0002=W";
      f[17] = boolean.class;
      g[17] = "java/lang/Boolean";
      f[18] = "K#I\u0013G\u000bW9KO]\u001fG:\u0000^Y\u0017A?Z\u0013Ѫ";
      f[19] = ".'/n\u0018\u007f2=-2\u0002k\">f#\u0006c$;<n\u000bz({;9\u0019~$8f\t8\u007f2=-2\"k\">\u001a%\rc2!:9";
      f[20] = "\bN\u0003JN9\u0014T\u0001\u0016T-\u0004WJ\u0007S>\u0002\u0012\r\nH)\u0015Z\u0005\u0007Y?Iu6\u0001Z)\u0015Y\n\u0007Y-\u0005P\u0001";
      f[21] = "\rJ$}Ng\u0011P&!Ts\u0001Sm0P{\u0007V7}]b\u000b\u0016\u0011&Oz\u0007J\u000b2_y#h\n";
      f[22] = "\u007f%B\u000eFBc?@R\\Vs<\u000bC[EuyPT][cyuA]E";
      f[23] = "\u0014)\u0003i\u0006_\u001f&\u0012&{G\f!\u001bo";
      f[24] = "=k";
      f[25] = "}z5`W\u001fa`7<M\u000bqc|-J\u0018w&; Q\u000f`n3-@\u0019<A\u001c/H\u000fv";
      f[26] = "5GR\t&|)]PU<h9^\u001bD8`?[A\t5y3\u001bVH:o3R\u001bm'f4vZI2`=@GF `5[";
      f[27] = "#\u0002dXN\u0012?\u0018f\u0004T\u0006/\u001b-\u0015P\u000e)\u001ewX]\u0017%^v\u001f\u0012\u000f9\u0014->I\u0003\u0004\u0011m\u0012P\u0002>2b\u0005Y";
      f[28] = "K5M\r/vW/OQ5bG,\u0004@1jA)^\r<sMi_JssE)OOsSE)OO\u0015bJ#FF/AE4O";
      f[29] = "mRJG\u00043sZP\bg'w\u0017yH^4~";
      f[30] = "9H;XA\u001f%R9\u0004[\u000b5Qr\u0015_\u00033T(XZ\u0007&Vr҄";
      f[31] = "}?t\u0015AUa%vI[Aq&=X_Iw#g\u0015ZMb!=Ț";
      f[32] = "a@nmK2}Zl1Q&mY' U.k\\}mP*~^'Ő";
      f[33] = "W\u007fXQt\u0000IwB\u001e\u0013\u0001XlOD5\u0007";
      f[34] = ";*#D4^'0!\u0018.J73j\t*B160D/F$4j\u0091";
      f[35] = "\u001168\u001a\u001b{\r,:F\u0001o\u001d/qW\u0005g\u001b*+\u001a\b~\u0017j<[\u0007h\u0017#qw\u0006`\u0018-8A\u001bo\n-0Z";
      f[36] = "5&\u001fHVN)<\u001d\u0014LZ9?V\u0005KI?z\u000b\u0003VR;8\u0011\u001cA\u0015\u0013\u0007\u001d\u0014MZ6=\u0002\u0007FW?";
      f[37] = "'l\u0012?\u001bE!yN_Ɔ {i\u00069\u001b\u001d6m\u0014:";
      f[38] = ")\t\u001d\\?;/\u001cA<ȁ^z\u0015\u001e\u0006v8$\u001e\u0012\u0002";
      f[39] = "'9K\u000e^<y2Q\u0006 tI8\u0011\u0011[;t0D\u0012LX&mN\u000fCe.8M\u0018 ";
      f[40] = "\u000e\u001c*T}.\b\tv4ΤKP\u001b~\r0)\u0002\\1[";
      f[41] = "S\u001cu\n<nU\t)jӺ\u000b\u0001\u000b}V02\u000b\u000bi\u0010";
      f[42] = "XcC1$|Ku\u001f'\u001a,Vx,7~>V\u0004L8y2Ie\u0002ew;;";
      f[43] = "OF\u0013\u0001gUI\u000e\u001d\u0010\u0005\u0010[\u0016\r\u0007\u007f\nL\u0011vRc\bW\u000e\u0017\u001c>\u0006^|\u001f\nu\tK\u0001\b\ro\u0010&";
      f[44] = "Z\u0001f\u000e{$\u0002G{MFΆ>[rM!:R\u0007qW7UWYyP+(@^cIF";
      f[45] = "\u000bJ\u0017qSy\r_K\u0011Ɋ\u001c\b\u0003\f+\u001as\u001aU\u0014!\"u\u000eB\u0011|_b\tX\b\u0011";
      f[46] = "p41\u007f({v!m\u001f˶\u001ev|1cd&a6j~Ywu<7r$`r&.\u001f";
      f[47] = "e\u0004rN3|dVgP\nrfCQCe|pCq_\nqfFw\u001e:oj\u0006l.";
      f[48] = "%|6_S1#ij?ԱT{{b\u0006\u001e6)<-P";
      f[49] = "'Q\u001b\u0016\u000fq.\rR\u001f4.,C\u001ed\n.\"B\u0010\u0005Ds,Kb";
      f[50] = "\u0011\u000ePKl\u0010EVALTˍz\u000e]D+\u000b\u0001\u000fNP6i";
      f[51] = "1}\rJh|7hQ*҄\u0019kwTT\u007f'+|\u0005D";
      f[52] = "AB+jYBGWw\nRJM[4vE]~Z\"oE'\u001fE\u007f3\u0014EM\u00020e(NDJ-gUYCP4\n";
      f[53] = "'Vs\t\u0002\u00044@/\u001f<T)M\u0001\u000bM;zW!\u0017NZ4\n/\u001e<";
      f[54] = "\u000b\u001fO\u000b\u0011\u007f\u0013\u0011PUaƤaKZ\\\u0006xZ@J\u0019\b@\bG[\u0006\f=\u001f@A\u001fa";
      f[55] = "u8\u0004I~m|dM@E4z!;V5(\u00130\f\u0003\"l(;\u001cF,T";
      f[56] = "x2d)dw&.9n^\u007f>1%x\"y8\\9s'lye0/neB";
      f[57] = "0I,ro\\pB}b\t\u0001dJJaub3U*43\u000bmIws\t";
      f[58] = "['CY\fF]2\u001f9ϣ#\u0002!XF\u001bM^:^E}";
      f[59] = "\u0014qZ\u0013\u000eLTd\u0019B1KMuJY1IOhANL^HrX#";
      f[60] = "\u0011k\"AG&E33F\u007fԙzdiB\u0012=Db!L\u0003";
      f[61] = "\u001e\u0006u\u0018`,\u0018\u0013)xxIA\u0010mIh1\u0004\u0015hA\u0011u\u0013\u0002 \u0001i0\u0016\u0007(x";
      f[62] = "j\u0001,+\u000eYr\u000f3u~է\u0000U9|\u0019^;^)9\u0017f";
      f[63] = "^\n\u0010;\u0018\u001f\u001e\u0001A+~L\u0001\u0004W4%L\u001bx\u0017+E\u0019]\u0011I7\u0018^g";
      f[64] = "s](\u0006~SuHtfҭ6)\u001c6\u0006v\nkF3\u0019";
      f[65] = "Ac@'\n>Gv\u001cG\u0019[\u0018e[8\u001d5D~];";
      f[66] = "z;\u0019dR\u001f:.Z5m\u001a+>`j\u000b\u00106 \u0001$V\u001e?R\n%U\u0014\u007fi\u00015\u0010\u001aG";
      f[67] = ",hs;2\u00124fleB϶F<fl%\u0015}7v)+-";
      f[68] = "\u00192m\u0016\u0006m\u0007>-\r6'\u00180u\u0011J0\u000f_y\u000b\n%J.p\u0006Y4u6r\u001aT0\b!u\u0000M]";
      f[69] = "B9yM*dD,%-Ř\u0001\u001e<mK*<S8\u007fH[";
      f[70] = ".P\u0019J}\brS\u0003\\\u0012>\u000bd&q\u0012\u00001T\u0001B~\\2N\u0017";
      f[71] = "\u0001~xGwPAu)W\u0011\u0001UpE\u0007w\rI~$I*\u0003@\f{_r\u001fJm5\u0002|\u00168";
      f[72] = "\u0018e\u0000Ib\u0005J\"O\u001f^\bHf{\u0014?\fFUM\u0011\u001e\u000eCvT\u001d$gGcRI3^\u0015s\b\u0000^";
      f[73] = "\u0014\u0006`\u001e9I\u0012\u0013<~˟,\u0017O{DpC\u0005\u0019cNH";
      f[74] = "\u0015E'T\u0000L\u000f\u0013u\u001a8\u001e\u0018_PL]\u001cuL,@C\u0012HDyCTq";
      f[75] = "xdxr \u0012~q$\u0012Όw&c,+m\u0015t$c}";
      f[76] = "d\u001dJ+;\u001b6Z\u0005}\u0007\u00164\u001e:ok90\u0004\u0016vj\u0003Y\u0003\b`b\u00138\u001dDjby";
      f[77] = ">6U\u0019<{lq\u001aO\u0000vn5:Afud6%Ifug$\u001f ?!z-\u0006C>%<,e";
      f[78] = "}q\u0016<\u0001\u0010{dJ\\´u#`\u000blO\u0019cuH=";
      f[79] = "Ha`\u000b<\u0001X='\u0006@RSn7\u000b-rNe0\u0016/DSj\"\u0016'_)ld\u0012;Z\u0014d1\u0011,9F9;\f#\u0004Nl8\u001b@XK=\"\u000bxH\u0017z/w";
      f[80] = "u\u0003:\u0007h\u0016![+\u0000PΧ\u001e\u000e-\u00106WgZu\u00011";
      f[81] = "'CS\u0010~r!V\u000fpƖ\u0017}\u0002M\u0010v+?XH\u000f\u000f";
      f[82] = "(W\u000eV/wh\\_FI1lY3\u0016/*`WRXr$i%\rN*8cDC\u0013$1\u0011\u001bUK8;pU\bE1I";
      f[83] = ")7ZX8\u0012($NEZ\u0013\"$R\\&\u00045\u0000TA4\b KT\u0016d\u0018>(Y\u00179\u0005O3QK?\u0014#p\u0003@'i&-CE7\u00141*Y\\Z";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(675888709856641L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(675888709856641L, 0L);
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
               var23 = f(675888709856641L, 0L);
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
         if (var8 != 214 && var8 != 225 && var8 != 'Q' && var8 != 208) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B4FC8B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
