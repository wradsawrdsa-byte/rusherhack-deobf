package org.rusherhack.core.feature;

import java.util.Optional;

public interface IFeatureManager<T extends IFeature> {
   Iterable<T> getFeatures();

   Optional<T> getFeature(String var1);

   void registerFeature(T var1);
}
