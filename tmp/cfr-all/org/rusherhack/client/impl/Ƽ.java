/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.client.impl.ˣ;
import org.rusherhack.client.impl.ο_0;
import org.rusherhack.client.џ_0;

public final class Ƽ
implements IRelationManager {
    private final ο_0 Ւ;
    private static String ŋ;

    private static /* synthetic */ boolean lambda$removeFriend$0(String object, PlayerRelation object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        String string2 = PlayerRelation.username();
        return String.equalsIgnoreCase((String)object2);
    }

    private static /* synthetic */ boolean lambda$clear$2(PlayerRelation$State object, PlayerRelation object2) {
        PlayerRelation$State playerRelation$State = object;
        object = object2;
        object2 = playerRelation$State;
        Object object3 = object;
        if (PlayerRelation.state() == object2) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<PlayerRelation> getFriends() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : ALOAD_0 - null : trying to set 6 previously set to 2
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

    @Override
    public void removeFriend(String object) {
        Ƽ ƽ = object2;
        Object object2 = object;
        object = ƽ;
        ο_0 ο_02 = ((Ƽ)object).Ւ;
        List list = ʀ.ɖ();
        boolean bl = List.removeIf(arg_0 -> Ƽ.lambda$wrap$0((String)object2, arg_0));
        ˣ.Ҡ.յ();
    }

    @Override
    public void removeEnemy(String object) {
        Ƽ ƽ = object2;
        Object object2 = object;
        object = ƽ;
        ο_0 ο_02 = ((Ƽ)object).Ւ;
        List list = ʀ.ɖ();
        boolean bl = List.removeIf(arg_0 -> Ƽ.lambda$wrap$1((String)object2, arg_0));
        ˣ.Ҡ.յ();
    }

    public void Ў(String object, String string) {
        Ƽ ƽ = object2;
        Object object2 = object;
        Object object3 = object = ƽ;
        Object object4 = object3;
        Ƽ.removeFriend((String)object2);
        ο_0 ο_02 = ((Ƽ)object3).Ւ;
        List list = ʀ.ɖ();
        boolean bl = List.add(new PlayerRelation((String)object2, string, PlayerRelation$State.ENEMY));
        ˣ.Ҡ.յ();
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<PlayerRelation> getEnemies() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : ALOAD_0 - null : trying to set 6 previously set to 2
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
    @Override
    public boolean isEnemy(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16 : CHECKCAST - null : trying to set 8 previously set to 5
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

    public void Ϲ(String object, String string) {
        Ƽ ƽ = object2;
        Object object2 = object;
        object = ƽ;
        String string2 = Ƽ.Β();
        Object object3 = object;
        Object object4 = object3;
        Ƽ.removeEnemy((String)object2);
        ο_0 ο_02 = ((Ƽ)object3).Ւ;
        List list = ʀ.ɖ();
        boolean bl = List.add(new PlayerRelation((String)object2, string, PlayerRelation$State.FRIEND));
        ˣ.Ҡ.յ();
        boolean bl2 = bl;
    }

    public void w(PlayerRelation$State object) {
        Ƽ ƽ = object2;
        Object object2 = object;
        object = ƽ;
        ο_0 ο_02 = ((Ƽ)object).Ւ;
        List list = ʀ.ɖ();
        boolean bl = List.removeIf(arg_0 -> Ƽ.lambda$wrap$2((PlayerRelation$State)((Object)object2), arg_0));
        ˣ.Ҡ.յ();
    }

    @Override
    public void addFriend(String object) {
        Ƽ ƽ = object2;
        Object object2 = object;
        Object object3 = object = ƽ;
        Object object4 = object2;
        Ƽ.Ϲ((String)object4, (String)object4);
    }

    @Override
    public void addEnemy(String object) {
        Ƽ ƽ = object2;
        Object object2 = object;
        Object object3 = object = ƽ;
        Object object4 = object2;
        Ƽ.Ў((String)object4, (String)object4);
    }

    public Ƽ() {
        Ƽ ƽ = this;
        ƽ.Ւ = new ο_0();
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        Ƽ ƽ2 = this;
        ο_0 ο_02 = ƽ2.Ւ;
        û_0.registerConfig(ƽ2.Ւ, ο_02);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isFriend(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16 : CHECKCAST - null : trying to set 8 previously set to 5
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

    private static /* synthetic */ boolean lambda$removeEnemy$1(String object, PlayerRelation object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        String string2 = PlayerRelation.username();
        return String.equalsIgnoreCase((String)object2);
    }

    public static void Ӂ(String string) {
        ŋ = string;
    }

    public static String Β() {
        return ŋ;
    }

    static {
        if (Ƽ.Β() != null) {
            Ƽ.Ӂ("oSBGxc");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ boolean lambda$wrap$0(String string, Object object) {
        return Ƽ.lambda$removeFriend$0(string, (PlayerRelation)object);
    }

    private static /* synthetic */ boolean lambda$wrap$1(String string, Object object) {
        return Ƽ.lambda$removeEnemy$1(string, (PlayerRelation)object);
    }

    private static /* synthetic */ boolean lambda$wrap$2(PlayerRelation$State playerRelation$State, Object object) {
        return Ƽ.lambda$clear$2(playerRelation$State, (PlayerRelation)object);
    }
}

