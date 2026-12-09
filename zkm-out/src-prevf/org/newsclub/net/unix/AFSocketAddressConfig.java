package org.newsclub.net.unix;

import java.net.SocketException;
import java.net.URI;
import java.util.Set;

public abstract class AFSocketAddressConfig<A extends AFSocketAddress> {
   public abstract A parseURI(URI var1, int var2) throws SocketException;

   public abstract AFSocketAddress.AFSocketAddressConstructor<A> addressConstructor();

   public abstract String selectorProviderClassname();

   public abstract Set<String> uriSchemes();
}
