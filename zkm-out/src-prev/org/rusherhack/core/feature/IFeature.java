package org.rusherhack.core.feature;

import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;

public interface IFeature extends INamed, IReferenceable {
   default boolean reset() {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   default String getReferenceKey() {
      INamed.getName();
      String var10002 = ę.ӭ("8");
      String var7 = EnchantReference.$("\u001d");
      String.replace(var10002, var7);
      return String.toLowerCase();
   }

   String getDescription();
}
