package org.rusherhack.client.api.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;

public interface IBindManager {
   void register(IBindable var1, IKey var2);

   default void register(IBindable var1) {
      IBindable var9 = var1;
      NullKey var8 = NullKey.INSTANCE;
      register(var9, var8);
   }

   void setBind(String var1, IKey var2);

   Object2ObjectMap<IBindable, IKey> getBindRegistry();

   IKey createMouseKey(int var1);

   IKey getBind(IBindable var1);

   IKey createKeyboardKey(int var1);

   IKey parseKey(String var1);

   void setBind(IBindable var1, IKey var2);

   void unregister(IBindable var1);
}
