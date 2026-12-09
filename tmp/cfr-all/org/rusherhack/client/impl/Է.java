/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.client.impl.Ӛ;
import org.rusherhack.client.impl.ԓ;
import org.rusherhack.client.џ_0;

public final class Է
implements IWaypointManager {
    private final Ӛ F;
    private static String ͺ;

    public void ρ() {
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        boolean bl = û_0.saveConfig(this.F);
        ԓ.Օ.ę();
    }

    @Override
    public void removeWaypoint(Waypoint object) {
        Է է = object2;
        Object object2 = object;
        object = է;
        Ӛ ӛ = ((Է)object).F;
        List list = ʀ.ɖ();
        boolean bl = List.remove(object2);
        ԓ.Օ.ę();
    }

    @Override
    public List<Waypoint> getWaypoints() {
        Ӛ ӛ = this.F;
        return ʀ.ɖ();
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<Waypoint> getWaypointsForServer(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : ALOAD_0 - null : trying to set 7 previously set to 2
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
    public Waypoint getWaypointForCurrentServer(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : INVOKESTATIC - null : trying to set 10 previously set to 5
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

    public Է() {
        String string = Է.ѵ();
        Է է = this;
        է.F = new Ӛ();
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        Է է2 = this;
        Ӛ ӛ = է2.F;
        û_0.registerConfig(է2.F, ӛ);
        û_0 û_03 = û_02;
    }

    @Override
    public void addWaypoint(Waypoint object) {
        Է է = object2;
        Object object2 = object;
        object = է;
        Ӛ ӛ = ((Է)object).F;
        Ӛ.ͷ((Waypoint)object2);
        ԓ ԓ2 = ԓ.Օ;
        ԓ.ę();
    }

    public static void Α(String string) {
        ͺ = string;
    }

    public static String ѵ() {
        return ͺ;
    }

    static {
        if (Է.ѵ() != null) {
            Է.Α("qbzdZb");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

