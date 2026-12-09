/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMaps
 *  it.unimi.dsi.fastutil.objects.ObjectSet
 *  net.minecraft.class_151
 */
package org.rusherhack.core.bind;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.class_151;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.Setting;

public abstract class BindManagerBase {
    private final Object2ObjectMap<IBindable, IKey> ҟ;
    private static int ϩ;

    public void setBind(String string, IKey object2) {
        BindManagerBase bindManagerBase = object3;
        Object object3 = object2;
        object2 = bindManagerBase;
        int n = BindManagerBase.ŀ();
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = ((BindManagerBase)object2).ҟ;
        ObjectSet objectSet = Object2ObjectMap.keySet();
        Stream stream = ObjectSet.stream();
        String string2 = string;
        Stream<Object> stream2 = Stream.filter(object -> BindManagerBase.lambda$setBind$0(string2, (IBindable)object));
        Optional optional = Stream.findFirst();
        Object object4 = object3;
        Object object5 = object2;
        Optional.ifPresent(arg_0 -> BindManagerBase.lambda$wrap$1((BindManagerBase)object5, (IKey)object4, arg_0));
        Optional optional2 = optional;
        if (optional2 != false) {
            Setting.Ǭ(true);
        }
    }

    private /* synthetic */ void lambda$setBind$1(IKey iKey, IBindable object) {
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = ((BindManagerBase)object).ҟ;
        Object2ObjectMap.replace((Object)object2, (Object)iKey);
    }

    /*
     * Exception decompiling
     */
    public void setBind(IBindable var1, IKey var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : POP - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : IFLT - null : trying to set 4 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public IKey getBind(IBindable object) {
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = ((BindManagerBase)object).ҟ;
        return (IKey)Object2ObjectMap.getOrDefault((Object)object2, (Object)NullKey.INSTANCE);
    }

    public void unregister(IBindable object) {
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = ((BindManagerBase)object).ҟ;
        Object2ObjectMap.remove((Object)object2);
    }

    public void register(IBindable iBindable, IKey object) {
        BindManagerBase bindManagerBase = object2;
        Object object2 = object;
        object = bindManagerBase;
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = ((BindManagerBase)object).ҟ;
        Object2ObjectMap.put((Object)iBindable, (Object)object2);
    }

    public Object2ObjectMap<IBindable, IKey> getBindRegistry() {
        return Object2ObjectMaps.unmodifiable(this.ҟ);
    }

    public BindManagerBase() {
        BindManagerBase bindManagerBase = this;
        bindManagerBase.ҟ = new Object2ObjectArrayMap();
    }

    private static /* synthetic */ boolean lambda$setBind$0(String object, IBindable object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        String string2 = IBindable.getBindReference();
        return String.equalsIgnoreCase((String)object2);
    }

    public static void ѥ(int n) {
        ϩ = n;
    }

    public static int ǡ() {
        return ϩ;
    }

    public static int ŀ() {
        int n = BindManagerBase.ǡ();
        if (n == 0) {
            return 17;
        }
        return 0;
    }

    static {
        if (BindManagerBase.ǡ() == 0) {
            BindManagerBase.ѥ(90);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ void lambda$wrap$1(BindManagerBase bindManagerBase, IKey iKey, Object object) {
        bindManagerBase.lambda$setBind$1(iKey, (IBindable)object);
    }
}

