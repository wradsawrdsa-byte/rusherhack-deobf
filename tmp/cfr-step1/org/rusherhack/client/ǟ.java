/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.util.Map;
import org.rusherhack.client.Ĩ;
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyVisitor;

public final class ǟ
implements TinyVisitor {
    private static boolean Ʃ;

    @Override
    public void pushField(MappingGetter object, String string) {
        ǟ ǟ2 = object2;
        Object object2 = object;
        object = ǟ2;
        Object object3 = object2;
        Object object4 = object3;
        Object object5 = object3;
        object2 = MappingGetter.get(3 & 4);
        string = MappingGetter.get(4 ^ 5);
        Map<String, String> map = Ĩ.ů;
        Map.put(object2, string);
    }

    @Override
    public void pushMethod(MappingGetter object, String string) {
        ǟ ǟ2 = object2;
        Object object2 = object;
        object = ǟ2;
        Object object3 = object2;
        Object object4 = object3;
        Object object5 = object3;
        object2 = MappingGetter.get(5 >> 3);
        string = MappingGetter.get(5 >> 2);
        Map<String, String> map = Ĩ.Ġ;
        Map.put(object2, string);
    }

    @Override
    public void pushClass(MappingGetter object) {
        ǟ ǟ2 = object2;
        Object object2 = object;
        object = ǟ2;
        boolean bl = ǟ.ɺ();
        Object object3 = object2;
        object2 = MappingGetter.get(3 & 4);
        String string = MappingGetter.get(5 >> 2);
        Map<String, String> map = Ĩ.ė;
        Map.put(object2, string);
    }

    public static void Տ(boolean bl) {
        Ʃ = bl;
    }

    public static boolean ɺ() {
        return Ʃ;
    }

    public static boolean ŵ() {
        boolean bl = ǟ.ɺ();
        return !bl;
    }

    static {
        if (!ǟ.ŵ()) {
            ǟ.Տ(true);
        }
    }
}

