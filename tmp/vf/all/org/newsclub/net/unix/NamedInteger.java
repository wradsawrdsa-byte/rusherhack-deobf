package org.newsclub.net.unix;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

@NonNullByDefault
public class NamedInteger implements Serializable {
   private static final long serialVersionUID = 1L;
   private final String name;
   private final int id;

   protected NamedInteger(int id) {
      this("UNDEFINED", id);
   }

   protected NamedInteger(String name, int id) {
      this.name = name;
      this.id = id;
   }

   public final String name() {
      return this.name;
   }

   public final int value() {
      return this.id;
   }

   @Override
   public final String toString() {
      return this.name() + "(" + this.id + ")";
   }

   @Override
   public final int hashCode() {
      return Objects.hash(this.id);
   }

   @Override
   public final boolean equals(@Nullable Object obj) {
      if (this == obj) {
         return true;
      } else if (obj == null) {
         return false;
      } else if (this.getClass() != obj.getClass()) {
         return false;
      } else {
         NamedInteger other = (NamedInteger)obj;
         return this.id == other.value();
      }
   }

   protected static final <T extends NamedInteger> T[] init(T[] values) {
      Set<Integer> seenValues = new HashSet<>();

      for (T val : values) {
         if (!seenValues.add(val.value())) {
            throw new IllegalStateException("Duplicate value: " + val.value());
         }
      }

      return values;
   }

   protected static final <T extends NamedInteger> T ofValue(T[] values, NamedInteger.UndefinedValueConstructor<T> constr, int v) {
      for (T e : values) {
         if (e.value() == v) {
            return e;
         }
      }

      return constr.newInstance(v);
   }

   public interface HasOfValue {
   }

   @FunctionalInterface
   protected interface UndefinedValueConstructor<T extends NamedInteger> {
      T newInstance(int var1);
   }
}
