/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.class_10185
 *  net.minecraft.class_1268
 *  net.minecraft.class_1661
 *  net.minecraft.class_1799
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_640;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientPacketListener;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.impl.E;
import org.rusherhack.client.impl.ΐ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class ȿ
implements IServerState,
Globals {
    private int ē;
    private List<class_640> Ԉ;
    private float հ;
    private final LinkedList<Double> ξ;
    private long ѽ;
    private final int ʴ;
    private double ղ;
    private float Κ;
    private boolean ԇ;
    private boolean Ů;
    private class_10185 ŕ;
    public static final ȿ ѣ;
    private double ӂ;
    private double Ê;
    private float ԙ;
    private long ъ;
    private static Setting[] ȵ;
    private static final long b;
    private static final long g;

    @Override
    public float getPing() {
        return E.ʨ();
    }

    private ȿ() {
        float f;
        long l;
        long l2;
        ȿ ȿ2 = this;
        ȿ ȿ3 = this;
        ȿ ȿ4 = this;
        ArrayList<class_640> arrayList = new ArrayList<class_640>();
        this.Ԉ = arrayList;
        int n = 3 >> 2;
        this.Ů = n;
        ȿ3.ʴ = 20;
        ȿ3.ъ = l2 = g;
        ȿ2.ѽ = l = l2;
        ȿ ȿ5 = this;
        ȿ2.ξ = new LinkedList();
        ȿ2.Κ = f = 20.0f;
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getServerIP() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : CHECKCAST - null : trying to set 2 previously set to 3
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
    @Subscribe(stage=Stage.POST)
    private void ȶ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : ALOAD_1 - null : trying to set 1 previously set to 2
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
    public long getLastUpdate() {
        return this.ѽ;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void հ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl157 : INVOKESTATIC - null : trying to set 12 previously set to 9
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

    @Subscribe
    private void Ӟ(EventPlayerConnection object) {
        ȿ ȿ2 = object2;
        Object object2 = object;
        object = ȿ2;
        int n = 3 & 5;
        ((ȿ)object).Ů = n;
    }

    @Override
    public double getPlayerX() {
        return this.ղ;
    }

    @Override
    public float getTPS(boolean bl) {
        Setting[] settingArray = ȿ.Ӫ();
        boolean bl2 = bl;
        ȿ ȿ2 = this;
        if (bl2) {
            return Math.min(ȿ2.Κ, 20.0f);
        }
        return ȿ2.Κ;
    }

    @Override
    public boolean isPlayerSprinting() {
        return this.ԇ;
    }

    @Subscribe
    private void Œ(EventUpdate object) {
        ȿ ȿ2 = copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList = object;
        object = ȿ2;
        if (((ȿ)object).Ů) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList2;
                CopyOnWriteArrayList copyOnWriteArrayList3;
                IMixinClientPacketListener iMixinClientPacketListener = (IMixinClientPacketListener)Globals.mc.field_1724.field_3944;
                copyOnWriteArrayList = ImmutableMap.copyOf(IMixinClientPacketListener.getPlayerInfoMap());
                Object object2 = object;
                copyOnWriteArrayList(ImmutableMap.values());
                ((ȿ)((Object)copyOnWriteArrayList2)).Ԉ = copyOnWriteArrayList3 = copyOnWriteArrayList2;
                return;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    @Override
    public double getPlayerY() {
        return this.Ê;
    }

    @Subscribe
    private void ѥ(EventQuit object) {
        ȿ ȿ2 = object2;
        Object object2 = object;
        object = ȿ2;
        int n = 2 ^ 3;
        ((ȿ)object).Ů = n;
    }

    @Override
    public double getPlayerZ() {
        return this.ӂ;
    }

    @Subscribe
    private void î(EventLoadWorld object) {
        long l;
        ȿ ȿ2 = object2;
        Object object2 = object;
        Object object3 = object = ȿ2;
        Object object4 = object3;
        LinkedList<Double> linkedList = ((ȿ)object3).ξ;
        LinkedList.clear();
        ((ȿ)((Object)linkedList)).ъ = l = System.currentTimeMillis();
        Object object5 = object3;
        ((ȿ)(3 >> 1)).Ů = object5;
    }

    /*
     * Enabled aggressive block sorting
     */
    public class_1799 İ(class_1268 object) {
        Setting[] settingArray = ȿ.Ӫ();
        ȿ ȿ2 = ȿ3;
        ȿ ȿ3 = object;
        ȿ ȿ4 = ȿ2;
        int[] nArray = ΐ.ԓ;
        switch (ȿ3[class_1268.ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                class_746 class_7462 = Globals.mc.field_1724;
                class_1661 class_16612 = class_746.method_31548();
                ȿ ȿ5 = ȿ4;
                return class_1661.method_5438((int)ȿ.getPlayerSlot());
            }
            case 2: 
        }
        class_746 class_7463 = Globals.mc.field_1724;
        return class_746.method_6079();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST, priority=-1337)
    private void Э(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl169 : ALOAD - null : trying to set 12 previously set to 13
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
    public float getPlayerYaw() {
        return this.հ;
    }

    @Override
    public float getPlayerPitch() {
        return this.ԙ;
    }

    @Override
    public boolean isPlayerSneaking() {
        ȿ ȿ2 = this;
        class_10185 class_101852 = ȿ.getInput();
        return class_10185.comp_3164();
    }

    @Override
    public Collection<class_640> getOnlinePlayers() {
        return this.Ԉ;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 30704157353227L;
        long l = b ^ 0x217D2F464D91L;
        if (ȿ.Ӫ() == null) {
            ȿ.Ύ(new Setting[4]);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6289598315089679763L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ѣ = new ȿ();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    @Override
    public class_10185 getInput() {
        block0: {
            class_10185 class_101852;
            Setting[] settingArray = ȿ.Ӫ();
            if (this.ŕ != null) break block0;
            this.ŕ = class_101852 = Globals.mc.field_1724.field_3913.field_54155;
        }
        return this.ŕ;
    }

    @Override
    public int getPlayerSlot() {
        return this.ē;
    }

    public static void Ύ(Setting[] settingArray) {
        ȵ = settingArray;
    }

    public static Setting[] Ӫ() {
        return ȵ;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String a(byte[] byArray) {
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

