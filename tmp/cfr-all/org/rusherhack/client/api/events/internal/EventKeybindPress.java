/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.events.internal;

import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress$Type;
import org.rusherhack.client.api.events.internal.EventRusherHack;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.type.Event;

public final class EventKeybindPress
extends Event {
    private final EventKeybindPress$Type ƍ;
    private final int Σ;

    public EventKeybindPress(EventMouse$Key event) {
        EventKeybindPress eventKeybindPress = event2;
        Event event2 = event;
        event = eventKeybindPress;
        super(EventKeybindPress$Type.MOUSE, ((EventMouse$Key)event2).getButton());
    }

    /*
     * Exception decompiling
     */
    public boolean doesMatch(IKey var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl109 : ICONST_0 - null : trying to set 0 previously set to 1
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

    public int getKeyCode() {
        return this.Σ;
    }

    public EventKeybindPress$Type getType() {
        return this.ƍ;
    }

    public EventKeybindPress(EventKeybindPress$Type eventKeybindPress$Type, int n) {
        int n2 = n;
        EventKeybindPress eventKeybindPress = this;
        String[] stringArray = EventRusherHack.Ѥ();
        EventKeybindPress eventKeybindPress2 = eventKeybindPress;
        eventKeybindPress2.ƍ = eventKeybindPress$Type;
        eventKeybindPress2.Σ = n2;
        String[] stringArray2 = stringArray;
    }

    public EventKeybindPress(EventKeyboard event) {
        EventKeybindPress eventKeybindPress = event2;
        Event event2 = event;
        event = eventKeybindPress;
        super(EventKeybindPress$Type.KEYBOARD, ((EventKeyboard)event2).getKey());
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

