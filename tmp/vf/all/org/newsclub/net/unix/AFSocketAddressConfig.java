package org.newsclub.net.unix;

import java.net.SocketException;
import java.net.URI;
import java.util.Set;

public abstract class AFSocketAddressConfig<A extends AFSocketAddress> {
   protected AFSocketAddressConfig() {
   }

   protected abstract A parseURI(URI var1, int var2) throws SocketException;

   protected abstract AFSocketAddress.AFSocketAddressConstructor<A> addressConstructor();

   protected abstract String selectorProviderClassname();

   protected abstract Set<String> uriSchemes();
}
