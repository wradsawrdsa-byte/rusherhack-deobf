package com.github.weisj.jsvg.rh.attributes;

import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.parser.impl.AttributeParser;
import com.github.weisj.jsvg.rh.parser.impl.SeparatorMode;
import com.github.weisj.jsvg.rh.util.AttributeUtil;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PaintOrder {
   public static final PaintOrder NORMAL = new PaintOrder(PaintOrder.Phase.FILL, PaintOrder.Phase.STROKE, PaintOrder.Phase.MARKERS);
   @NotNull
   private final PaintOrder.Phase[] phases;

   public PaintOrder(@NotNull PaintOrder.Phase... phases) {
      this.phases = phases;
   }

   @NotNull
   public PaintOrder.Phase[] phases() {
      return this.phases;
   }

   @Nullable
   public static PaintOrder parse(@NotNull AttributeNode attributeNode) {
      String value = attributeNode.getValue("paint-order");
      AttributeParser parser = attributeNode.parser();
      if (value == null) {
         return null;
      } else if ("inherit".equals(value)) {
         return null;
      } else if ("none".equals(value)) {
         return NORMAL;
      } else if ("normal".equals(value)) {
         return NORMAL;
      } else {
         String[] rawPhases = parser.parseStringList(value, SeparatorMode.COMMA_AND_WHITESPACE);
         PaintOrder.Phase[] phases = new PaintOrder.Phase[3];
         int length = Math.min(phases.length, rawPhases.length);
         int phasesIndex = 0;

         for (int rawPhasesIndex = 0; phasesIndex < length && rawPhasesIndex < length; rawPhasesIndex++) {
            PaintOrder.Phase phase = parser.parseEnum(rawPhases[rawPhasesIndex], PaintOrder.Phase.class);
            if (phase != null && !AttributeUtil.arrayContains(phases, phase)) {
               phases[phasesIndex] = phase;
               phasesIndex++;
            }
         }

         while (phasesIndex < 3) {
            phases[phasesIndex] = findNextInNormalOrder(phases, phasesIndex);
            phasesIndex++;
         }

         return new PaintOrder(phases);
      }
   }

   @NotNull
   private static PaintOrder.Phase findNextInNormalOrder(@NotNull PaintOrder.Phase[] phases, int maxIndex) {
      for (PaintOrder.Phase phase : NORMAL.phases()) {
         boolean found = false;

         for (int i = 0; i < maxIndex; i++) {
            if (phases[i] == phase) {
               found = true;
               break;
            }
         }

         if (!found) {
            return phase;
         }
      }

      throw new IllegalStateException();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         PaintOrder that = (PaintOrder)o;
         return Arrays.equals((Object[])this.phases, (Object[])that.phases);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode((Object[])this.phases);
   }

   @Override
   public String toString() {
      return "PaintOrder" + Arrays.toString((Object[])this.phases);
   }

   public static enum Phase {
      FILL,
      STROKE,
      MARKERS;
   }
}
