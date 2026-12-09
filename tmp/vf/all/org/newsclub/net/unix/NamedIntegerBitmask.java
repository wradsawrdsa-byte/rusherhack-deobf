package org.newsclub.net.unix;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;

@NonNullByDefault
public abstract class NamedIntegerBitmask<T extends NamedIntegerBitmask<T>> implements Serializable {
   private static final long serialVersionUID = 1L;
   private final String name;
   private final int flags;

   protected NamedIntegerBitmask(@Nullable String name, int flags) {
      this.name = name == null ? "UNDEFINED" : name;
      this.flags = flags;
   }

   public final String name() {
      return this.name;
   }

   public final int value() {
      return this.flags;
   }

   public final boolean hasFlag(T flag) {
      int v = flag.value();
      return (this.flags & v) == v;
   }

   @Override
   public final String toString() {
      return this.getClass().getName() + "(" + this.name() + ":" + this.value() + ")";
   }

   protected final T combineWith(T[] allFlags, T flagsNone, NamedIntegerBitmask.Constructor<T> constr, T other) {
      return resolve(allFlags, flagsNone, constr, this.value() | other.value());
   }

   public abstract T combineWith(T var1);

   protected static final <T extends NamedIntegerBitmask<T>> T resolve(T[] allFlags, T flagsNone, NamedIntegerBitmask.Constructor<T> constr, int v) {
      if (v == 0) {
         return flagsNone;
      } else {
         List<T> flags = new ArrayList<>();

         for (T flag : allFlags) {
            int val = flag.value();
            if (val == v) {
               return flag;
            }

            if ((v & val) == val) {
               flags.add(flag);
            }
         }

         return resolve(allFlags, flagsNone, constr, (T[])flags.toArray((T[])((NamedIntegerBitmask[])Array.newInstance(flagsNone.getClass(), flags.size()))));
      }
   }

   protected static final <T extends NamedIntegerBitmask<T>> T resolve(T[] allFlags, T flagsNone, NamedIntegerBitmask.Constructor<T> constr, T[] setFlags) {
      int flags = 0;
      int numFlagsSet = 0;
      T lastFlagSet = null;
      if (setFlags != null) {
         for (T flag : setFlags) {
            flags |= flag.value();
            lastFlagSet = flag;
            numFlagsSet++;
         }
      }

      if (flags == 0) {
         return flagsNone;
      } else if (numFlagsSet == 1 && lastFlagSet != null) {
         return lastFlagSet;
      } else {
         StringBuilder sb = new StringBuilder();

         for (T flag : setFlags) {
            sb.append(flag.name());
            sb.append(',');
         }

         sb.setLength(sb.length() - 1);
         return constr.newInstance(sb.toString(), flags);
      }
   }

   @FunctionalInterface
   protected interface Constructor<T extends NamedIntegerBitmask<T>> {
      T newInstance(@Nullable String var1, int var2);
   }
}
