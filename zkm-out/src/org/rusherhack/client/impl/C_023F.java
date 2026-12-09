/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.world.entity.player.Input
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.player.LocalPlayer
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
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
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
import org.rusherhack.client.impl.Rusherhack$157;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class C_023F
implements IServerState,
Globals {
    private int field_0113;
    private List<class_640> member_0508;
    private float member_0570;
    private final LinkedList<Double> PopupWindow$2;
    private long member_047D;
    private final int member_02B4;
    private double member_0572;
    private float Rusherhack$23;
    private boolean member_0507;
    private boolean TextHudElementImpl7;
    private class_10185 member_0155;
    public static final C_023F field_0463;
    private double member_04C2;
    private double GlobalsImpl7;
    private float member_0519;
    private long RusherhackImpl36;
    private static Setting[] NumberSetting$2;
    private static final long elementCodec;
    private static final long g;

    @Override
    public float getPing() {
        return E.member_02A8();
    }

    private C_023F() {
        float f;
        long l;
        long l2;
        C_023F local_023F0032 = this;
        C_023F local_023F0033 = this;
        C_023F local_023F0034 = this;
        ArrayList<class_640> arrayList = new ArrayList<class_640>();
        this.member_0508 = arrayList;
        int n = 3 >> 2;
        this.TextHudElementImpl7 = n;
        local_023F0033.member_02B4 = 20;
        local_023F0033.RusherhackImpl36 = l2 = g;
        local_023F0032.member_047D = l = l2;
        C_023F local_023F0035 = this;
        local_023F0032.PopupWindow$2 = new LinkedList();
        local_023F0032.Rusherhack$23 = f = 20.0f;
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
    private void C_0236(EventPacket$Receive var1) {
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
        return this.member_047D;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void member_0570(EventPacket$Receive var1) {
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
    private void Module_DF8A46(EventPlayerConnection object) {
        C_023F local_023F0032 = object2;
        Object object2 = object;
        object = local_023F0032;
        int n = 3 & 5;
        ((C_023F)object).TextHudElementImpl7 = n;
    }

    @Override
    public double getPlayerX() {
        return this.member_0572;
    }

    @Override
    public float getTPS(boolean bl) {
        Setting[] settingArray = C_023F.C_04EB();
        boolean bl2 = bl;
        C_023F local_023F0032 = this;
        if (bl2) {
            return Math.min(local_023F0032.Rusherhack$23, 20.0f);
        }
        return local_023F0032.Rusherhack$23;
    }

    @Override
    public boolean isPlayerSprinting() {
        return this.member_0507;
    }

    @Subscribe
    private void Module_228DA0(EventUpdate object) {
        C_023F local_023F0032 = copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList = object;
        object = local_023F0032;
        if (((C_023F)object).TextHudElementImpl7) {
            try {
                CopyOnWriteArrayList copyOnWriteArrayList2;
                CopyOnWriteArrayList copyOnWriteArrayList3;
                IMixinClientPacketListener iMixinClientPacketListener = (IMixinClientPacketListener)Globals.mc.player.connection;
                copyOnWriteArrayList = ImmutableMap.copyOf(IMixinClientPacketListener.getPlayerInfoMap());
                Object object2 = object;
                copyOnWriteArrayList(ImmutableMap.values());
                ((C_023F)((Object)copyOnWriteArrayList2)).member_0508 = copyOnWriteArrayList3 = copyOnWriteArrayList2;
                return;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    @Override
    public double getPlayerY() {
        return this.GlobalsImpl7;
    }

    @Subscribe
    private void ArgImpl11(EventQuit object) {
        C_023F local_023F0032 = object2;
        Object object2 = object;
        object = local_023F0032;
        int n = 2 ^ 3;
        ((C_023F)object).TextHudElementImpl7 = n;
    }

    @Override
    public double getPlayerZ() {
        return this.member_04C2;
    }

    @Subscribe
    private void member_00EE(EventLoadWorld object) {
        long l;
        C_023F local_023F0032 = object2;
        Object object2 = object;
        Object object3 = object = local_023F0032;
        Object object4 = object3;
        LinkedList<Double> linkedList = ((C_023F)object3).PopupWindow$2;
        LinkedList.clear();
        ((C_023F)((Object)linkedList)).RusherhackImpl36 = l = System.currentTimeMillis();
        Object object5 = object3;
        ((C_023F)(3 >> 1)).TextHudElementImpl7 = object5;
    }

    /*
     * Enabled aggressive block sorting
     */
    public ItemStack member_0130(InteractionHand object) {
        Setting[] settingArray = C_023F.C_04EB();
        C_023F local_023F0032 = local_023F0033;
        C_023F local_023F0033 = object;
        C_023F local_023F0034 = local_023F0032;
        int[] nArray = Rusherhack$157.ResizeableWindowImpl2;
        switch (local_023F0033[InteractionHand.ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                LocalPlayer class_7462 = Globals.mc.player;
                Inventory class_16612 = LocalPlayer.getInventory();
                C_023F local_023F0035 = local_023F0034;
                return Inventory.getItem((int)C_023F.getPlayerSlot());
            }
            case 2: 
        }
        LocalPlayer ChatTypeDecoration = Globals.mc.player;
        return LocalPlayer.getOffhandItem();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST, priority=-1337)
    private void RusherhackImpl13(EventPacket$Send var1) {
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
        return this.member_0570;
    }

    @Override
    public float getPlayerPitch() {
        return this.member_0519;
    }

    @Override
    public boolean isPlayerSneaking() {
        C_023F local_023F0032 = this;
        class_10185 class_101852 = C_023F.getInput();
        return class_10185.shift();
    }

    @Override
    public Collection<class_640> getOnlinePlayers() {
        return this.member_0508;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        elementCodec = 30704157353227L;
        long l = elementCodec ^ 0x217D2F464D91L;
        if (C_023F.C_04EB() == null) {
            C_023F.C_038E(new Setting[4]);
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
                field_0463 = new C_023F();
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
            Setting[] settingArray = C_023F.C_04EB();
            if (this.member_0155 != null) break block0;
            this.member_0155 = class_101852 = Globals.mc.player.input.keyPresses;
        }
        return this.member_0155;
    }

    @Override
    public int getPlayerSlot() {
        return this.field_0113;
    }

    public static void C_038E(Setting[] settingArray) {
        NumberSetting$2 = settingArray;
    }

    public static Setting[] C_04EB() {
        return NumberSetting$2;
    }

    private static MatchException keyCodec(MatchException matchException) {
        return matchException;
    }

    private static String keyCodec(byte[] byArray) {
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

