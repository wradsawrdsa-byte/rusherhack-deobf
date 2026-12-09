/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_2772
 */
package org.rusherhack.client.impl;

import net.minecraft.class_2561;
import net.minecraft.class_2772;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.Ӟ;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.Timer;

public final class E
extends TextHudElement {
    private static int ε = -1;

    /*
     * Exception decompiling
     */
    public static int ʨ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : ILOAD - null : trying to set 2 previously set to 3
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

    public E() {
        E e = this;
        E e2 = e;
        super(Timer.$("Q$_"));
        HudElement.setDescription(CommandProcessingSink.$("%!i(,*\bi,>,i\b&;Q.$i&Q=,Q:;,"));
    }

    @Subscribe
    private void Τ(EventLoadWorld object) {
        E e = object2;
        Object object2 = object;
        object = e;
        ε = -1;
    }

    @Override
    public String getText() {
        return String.valueOf(E.ʨ());
    }

    @Subscribe
    private void ɪ(EventPacket$Receive object) {
        String[] stringArray = Ӟ.Ϸ();
        E e = object2;
        Object object2 = object;
        object = e;
        Object object3 = object2;
        Object object4 = EventPacket.getPacket();
        if (!(object4 instanceof class_2772)) {
            return;
        }
        object2 = (class_2772)object4;
        Object object5 = object2;
        class_2561 class_25612 = class_2772.comp_2283();
        object4 = ChatUtils.stripFormatting(class_2561.getString());
        String string = object4;
        String string2 = object4;
        int n = String.lastIndexOf(Timer.$("⁞"));
        int n2 = String.lastIndexOf(CommandProcessingSink.$("Q9'"));
        if (n != -1) {
            if (n2 != -1 && n2 > n) {
                Object object6 = object4;
                String string3 = String.substring(n + 2, n2);
                try {
                    ε = Integer.parseInt(string3);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    ε = -1;
                    return;
                }
            }
        }
        ε = -1;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String e(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

