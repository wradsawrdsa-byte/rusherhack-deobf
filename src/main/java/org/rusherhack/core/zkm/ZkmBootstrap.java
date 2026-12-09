package org.rusherhack.core.zkm;

/** Generic stand-in for the ZKM/ObjectMethods invokedynamic bootstrap, whose leading
 *  Lookup and TypeDescriptor arguments CFR dropped from the call sites. */
public final class ZkmBootstrap {
    private ZkmBootstrap() {
    }

    public static Object bootstrap(Object... args) {
        return null;
    }
}
