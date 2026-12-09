package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class d extends TextHudElement {
   private final Map<class_1511, Long> Rusherhack$33 = new WeakHashMap<>();
   private final Set<Long> ƚ = new HashSet<>();
   private static final Map p = new HashMap(13);

   @Override
   public String getLabel() {
      return MathUtils.$("_TeUhGpU3u");
   }

   @Subscribe
   private void ɗ(EventUpdate var1) {
      Set.removeIf(var0 -> {
         Setting[] var3 = Х.Rusherhack$110();
         System.currentTimeMillis();
         if (var0 - Long.longValue() > 1050L) {
            int var4 = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      Map.entrySet();
      Set.removeIf(var0 -> {
         Setting[] var3 = Х.Rusherhack$110();
         System.currentTimeMillis();
         if ((Long)Entry.getValue() - Long.longValue() > 1050L) {
            int var4 = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10004 = true;
            return false;
         }
      });
   }

   @Subscribe
   private void FileOutput$2(EventInteract var1) {
      Setting[] var4 = Х.Rusherhack$110();
      if (var4 != null || EventInteract.getAction() == EventInteract$Action.ATTACK) {
         class_1297 var5;
         class_1297 var10001 = var5 = EventInteract.getTargetEntity();
         if (var4 == null) {
            if (!(var10001 instanceof class_1511)) {
               return;
            }

            var10001 = var5;
         }

         class_1511 var6 = (class_1511)var10001;
         Map.put(var6, System.currentTimeMillis());
      }
   }

   @Subscribe
   private void Rusherhack$115(EventEntity$Remove var1) {
      Setting[] var4 = Х.Rusherhack$110();
      d var7 = this;
      class_1297 var5;
      class_1297 var10001 = var5 = EventEntity.getEntity();
      if (var4 == null) {
         if (!(var10001 instanceof class_1511)) {
            return;
         }

         var10001 = var5;
      }

      class_1511 var6 = (class_1511)var10001;
      Object var10002 = var6;
      if (var4 == null) {
         if (!Map.containsKey(var6)) {
            return;
         }

         var10002 = var7.Rusherhack$33;
      }

      Map.remove(var10002);
      Set.add(System.currentTimeMillis());
   }

   public d() {
      super(MathUtils.$("_TeUhGpesSrRyT"));
      HudElement.setDescription(
         BlockReference.$(
            "\u0003\u00062N9\u001b:\f2\u001cw\u00011N4\u001c.\u001d#\u000f;\u001dw\u001a?\u000bw\u001e;\u000f.\u000b%N>\u001dw\f%\u000b6\u0005>\u00000N'\u000b%N$\u000b4\u00019\n"
         )
      );
   }

   @Override
   public String getText() {
      return String.valueOf(Set.size());
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
