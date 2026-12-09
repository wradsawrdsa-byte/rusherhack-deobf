package org.rusherhack.client.api.system;

import org.rusherhack.core.interfaces.IReferenceable;

public interface IRusherHackRegistry {
   IReferenceable get(String var1);

   void register(IReferenceable var1);
}
