package org.rusherhack.core.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.class_151;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.Setting;

public abstract class BindManagerBase {
   private final Object2ObjectMap<IBindable, IKey> Module_53B461 = new Object2ObjectArrayMap();
   private static int ϩ;

   public void setBind(String var1, IKey var2) {
      IKey var9 = var2;
      BindManagerBase var10 = this;
      Module_B604C7();
      Object2ObjectMap.keySet();
      ObjectSet.stream();
      String var6 = var1;
      Stream.filter(var1x -> lambda$setBind$0(var6, (IBindable)var1x));
      Optional var10005 = Stream.findFirst();
      IKey var8 = var9;
      BindManagerBase var7 = var10;
      Optional.ifPresent(var2x -> var7.lambda$setBind$1(var8, (IBindable)var2x));
      Optional var5 = var10005;
      if (var5 != false) {
         Setting.Ǭ(true);
      }
   }

   public void setBind(IBindable var1, IKey var2) {
      int var5 = Module_B604C7();
      IKey var6 = var2;
      if (var5 == 0) {
         if (var6 == null) {
            var6 = NullKey.INSTANCE;
         }

         Object2ObjectMap.replace(var1, var6);
      }

      if (!Setting.ResizeableWindowImpl3()) {
         ArgImpl11(++var5);
      }
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int var10001 = 4 << 3 ^ 3;
      int var10002 = 4 << 4 ^ (2 ^ 3) << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 >> 1);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public IKey getBind(IBindable var1) {
      IBindable var2 = var1;
      return (IKey)Object2ObjectMap.getOrDefault(var2, NullKey.INSTANCE);
   }

   public void unregister(IBindable var1) {
      IBindable var2 = var1;
      Object2ObjectMap.remove(var2);
   }

   public void register(IBindable var1, IKey var2) {
      IKey var3 = var2;
      Object2ObjectMap.put(var1, var3);
   }

   public Object2ObjectMap<IBindable, IKey> getBindRegistry() {
      return Object2ObjectMaps.unmodifiable(this.Module_53B461);
   }

   public static void ArgImpl11(int var0) {
      ϩ = var0;
   }

   public static int ǡ() {
      return ϩ;
   }

   public static int Module_B604C7() {
      int var0 = ǡ();
      return var0 == 0 ? 17 : 0;
   }

   static {
      if (ǡ() == 0) {
         ArgImpl11(90);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
