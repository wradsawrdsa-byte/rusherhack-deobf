/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MiddleClick
extends ToggleableModule {
    private final BooleanSetting string49;
    private final BooleanSetting invoke52;
    private final BooleanSetting field313;
    private final BooleanSetting invoke108;
    public static class_3965 field368;
    private final BooleanSetting field514;
    private final BooleanSetting field504;
    private final BooleanSetting field296;
    private final BooleanSetting field293;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field399(EventMouse$Key var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[TRYBLOCK]], but top level block is 17[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private void string32() {
        Object object;
        int n;
        long l;
        block53: {
            block54: {
                int n2;
                int n3;
                block51: {
                    block52: {
                        Object object2;
                        MiddleClick module_9F780A;
                        block49: {
                            block50: {
                                block47: {
                                    block48: {
                                        Object object3;
                                        block55: {
                                            block44: {
                                                Object object4;
                                                block45: {
                                                    class_239 class_2393;
                                                    block46: {
                                                        Object object5;
                                                        block43: {
                                                            block41: {
                                                                block42: {
                                                                    l = a ^ 0x715364FE77CFL;
                                                                    module_9F780A = object4;
                                                                    object4 = null;
                                                                    n3 = AutoEat.invoke21();
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                object5 = (Boolean)module_9F780A.invoke52.getValue();
                                                                                if (n3 != 0) break block41;
                                                                                if (object5) {
                                                                                }
                                                                                break block42;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw MiddleClick.a(class_1512);
                                                                            }
                                                                            object5 = MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (long)-9271819839399050L, (long)l);
                                                                            if (n3 != 0) break block41;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw MiddleClick.a(class_1513);
                                                                        }
                                                                        if (object5) break block42;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw MiddleClick.a(class_1514);
                                                                    }
                                                                    object3 = object4 = MiddleClick.d("e", (long)-12714389098701710L, (long)l);
                                                                    break block55;
                                                                }
                                                                object5 = (Boolean)module_9F780A.string49.getValue();
                                                            }
                                                            try {
                                                                try {
                                                                    if (n3 != 0) break block43;
                                                                    if (object5) {
                                                                    }
                                                                    break block44;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw MiddleClick.a(class_1515);
                                                                }
                                                                object5 = (Boolean)module_9F780A.field504.getValue();
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw MiddleClick.a(class_1516);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (!object5) break block45;
                                                                    class_2393 = Globals.mc.field_1765;
                                                                    if (n3 != 0) break block46;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw MiddleClick.a(class_1517);
                                                                }
                                                                if (class_2393 != null) {
                                                                }
                                                                break block45;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw MiddleClick.a(class_1518);
                                                            }
                                                            class_2393 = Globals.mc.field_1765;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw MiddleClick.a(class_1519);
                                                        }
                                                    }
                                                    try {
                                                        if (class_2393.method_17783() == class_239.class_240.field_1332) {
                                                            return;
                                                        }
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw MiddleClick.a(class_15110);
                                                    }
                                                }
                                                object4 = MiddleClick.d("e", (long)-7039945225486482L, (long)l);
                                            }
                                            object3 = object4;
                                        }
                                        if (object3 == null) {
                                            return;
                                        }
                                        try {
                                            try {
                                                object2 = MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (long)-6586103214779630L, (long)l), (long)-7130664331685880L, (long)l).equals(object4);
                                                if (n3 != 0) break block47;
                                                if (object2 != 0) {
                                                }
                                                break block48;
                                            }
                                            catch (class_151 class_15111) {
                                                throw MiddleClick.a(class_15111);
                                            }
                                            MiddleClick.d("\u00e1", (Object)Globals.mc.field_1761, (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-8693521722682759L, (long)l);
                                            MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-11965747148143449L, (long)l);
                                            return;
                                        }
                                        catch (class_151 class_15112) {
                                            throw MiddleClick.a(class_15112);
                                        }
                                    }
                                    object2 = MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (long)-12659123415892581L, (long)l), (long)-7130664331685880L, (long)l).equals(object4);
                                }
                                try {
                                    try {
                                        if (n3 != 0) break block49;
                                        if (object2 != 0) {
                                        }
                                        break block50;
                                    }
                                    catch (class_151 class_15113) {
                                        throw MiddleClick.a(class_15113);
                                    }
                                    MiddleClick.d("\u00e1", (Object)Globals.mc.field_1761, (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5810), (long)-8693521722682759L, (long)l);
                                    MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5810), (long)-11965747148143449L, (long)l);
                                    return;
                                }
                                catch (class_151 class_15114) {
                                    throw MiddleClick.a(class_15114);
                                }
                            }
                            object2 = MiddleClick.d("w", (Object)object4, (boolean)(3 >> 1), (2 & 5) != 0, (long)-9855649573310229L, (long)l);
                        }
                        n2 = n = object2;
                        try {
                            try {
                                if (n3 != 0) break block51;
                                if (n2 == -1) {
                                }
                                break block52;
                            }
                            catch (class_151 class_15115) {
                                throw MiddleClick.a(class_15115);
                            }
                            long unused0 = 0xCDBF7915D1F4756L ^ l;
                            module_9F780A.sendNotification(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)("Cannot find item: " + (String)((Object)MiddleClick.d("\u00e1", (Object)object4, (long)-9839038699195754L, (long)l)))))));
                            return;
                        }
                        catch (class_151 class_15116) {
                            throw MiddleClick.a(class_15116);
                        }
                    }
                    n2 = InventoryUtils.invToHotbarSlot(n);
                }
                int n4 = n2;
                try {
                    object = n;
                    if (n3 != 0) break block53;
                    if (object != n4) {
                    }
                    break block54;
                }
                catch (class_151 class_15117) {
                    throw MiddleClick.a(class_15117);
                }
                int n5 = InventoryUtils.getSelectedHotbarSlot();
                InventoryUtils.setHotbarSlot(n4);
                Globals.mc.field_1761.method_2927();
                MiddleClick.d("\u00e1", (Object)Globals.mc.field_1761, (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-8693521722682759L, (long)l);
                MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-11965747148143449L, (long)l);
                InventoryUtils.setHotbarSlot(n5);
                return;
            }
            object = MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (long)-6286613149410097L, (long)l), (long)-6348107750750334L, (long)l), (long)-10417718222372957L, (long)l);
        }
        int n6 = object;
        InventoryUtils.swapSlots(n, InventoryUtils.getSelectedHotbarSlot());
        MiddleClick.d("\u00e1", (Object)Globals.mc.field_1761, (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-8693521722682759L, (long)l);
        MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)-7794538719699188L, (long)l), (Object)((Object)class_1268.field_5808), (long)-11965747148143449L, (long)l);
        InventoryUtils.swapSlots(n, InventoryUtils.getSelectedHotbarSlot());
    }

    private class_1657 field382() {
        block11: {
            Object object;
            block13: {
                Object object2;
                int n;
                long l;
                block12: {
                    block10: {
                        l = a ^ 0x6EA05D0E8C0DL;
                        MiddleClick module_9F780A = object3;
                        Object object3 = MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)299015604652500174L, (long)l), (long)296562842662978516L, (long)l);
                        Object object4 = ((class_243)((Object)MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)299015604652500174L, (long)l), (float)1.0f, (long)296341002855161770L, (long)l))).method_1021(100.0);
                        n = AutoEat.string85();
                        class_243 class_2432 = ((class_243)object3).method_1019((class_243)object4);
                        object4 = ((class_238)((Object)MiddleClick.d("\u00e1", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)299015604652500174L, (long)l), (long)300178547314252386L, (long)l))).method_18804((class_243)object4).method_1009(1.0, 1.0, 1.0);
                        object2 = object3 = MiddleClick.d("w", (Object)MiddleClick.d("\u00fc", (Object)Globals.mc, (long)299015604652500174L, (long)l), (Object)object3, (Object)class_2432, (Object)object4, class_12972 -> class_12972 instanceof class_1657, (double)class_3532.method_33723(100.0), (long)294627972762778147L, (long)l);
                        try {
                            if (n == 0) break block10;
                            if (object2 == null) break block11;
                        }
                        catch (class_151 class_1512) {
                            throw MiddleClick.a(class_1512);
                        }
                        object2 = object3;
                    }
                    try {
                        try {
                            if (n == 0) break block12;
                            if (((class_3966)object2).method_17783() != class_239.class_240.field_1331) break block11;
                        }
                        catch (class_151 class_1513) {
                            throw MiddleClick.a(class_1513);
                        }
                        object2 = object3;
                    }
                    catch (class_151 class_1514) {
                        throw MiddleClick.a(class_1514);
                    }
                }
                object = object3 = MiddleClick.d("\u00e1", (Object)object2, (long)296696465668929983L, (long)l);
                try {
                    try {
                        if (n == 0) break block13;
                        if (!(object instanceof class_1657)) break block11;
                    }
                    catch (class_151 class_1515) {
                        throw MiddleClick.a(class_1515);
                    }
                    object = object3;
                }
                catch (class_151 class_1516) {
                    throw MiddleClick.a(class_1516);
                }
            }
            return (class_1657)object;
        }
        return null;
    }

    public MiddleClick() {
        super("MiddleClick", RenderImpl4.invoke117("Actions for middle clicking"), ModuleCategory.PLAYER);
        long l = a ^ 0x2B909DBA26BBL;
        MiddleClick module_9F780A = this;
        long unused0 = 0x439D5BE477193191L ^ l;
        long unused1 = 0x4F1739B0C142B68DL ^ l;
        MiddleClick module_9F780A2 = this;
        long unused2 = 0x51DAAC35FCF4514DL ^ l;
        long unused3 = 0x738D25BBDE8AA5D3L ^ l;
        module_9F780A.invoke108 = new BooleanSetting("Friend", RenderImpl4.invoke117("<enc:41cf885f>"), (4 ^ 5) != 0);
        MiddleClick module_9F780A3 = this;
        long unused4 = 0x78A30A531EF70EB0L ^ l;
        module_9F780A2.field313 = new BooleanSetting("Notification", 5 >> 3);
        MiddleClick module_9F780A4 = this;
        long unused5 = 0x5009AF87C78E2417L ^ l;
        long unused6 = 0x7EEFB56FB8504856L ^ l;
        module_9F780A.invoke52 = new BooleanSetting(RenderImpl4.invoke117("<enc:24037ea>"), "Throws an Ender Pearl", (3 ^ 3) != 0);
        MiddleClick module_9F780A5 = this;
        long unused7 = 0x1EFC382E7BA23416L ^ l;
        long unused8 = 0x337168177BFDBCCFL ^ l;
        module_9F780A.string49 = new BooleanSetting(RenderImpl4.invoke117("<enc:3072b38f>"), "Uses a firework rocket", (3 ^ 3) != 0);
        MiddleClick module_9F780A6 = this;
        long unused9 = 0x323C0F09CDA5E632L ^ l;
        long unused10 = 0x54A6C480435324BAL ^ l;
        module_9F780A.field504 = new BooleanSetting(RenderImpl4.invoke117("<enc:623f27a9>"), "Don't use a firework if looking at a block", (2 ^ 3) != 0);
        MiddleClick module_9F780A7 = this;
        long unused11 = 0x41C3BFF35587C3F9L ^ l;
        long unused12 = 0x25A5860C695ECE94L ^ l;
        module_9F780A.field514 = new BooleanSetting(RenderImpl4.invoke117("<enc:58d1340e>"), "Prints entity data to chat", 3 >> 2);
        MiddleClick module_9F780A8 = this;
        long unused13 = 0x484C7ACEC2F3D410L ^ l;
        long unused14 = 0x7C85BC44A3438F12L ^ l;
        module_9F780A.field293 = new BooleanSetting(RenderImpl4.invoke117("<enc:3f6f5e03>"), "Prints block data to chat", (2 & 5) != 0);
        MiddleClick module_9F780A9 = this;
        long unused15 = 0xA66908500A947FEL ^ l;
        module_9F780A.field296 = new BooleanSetting(RenderImpl4.invoke117("<enc:438fc55e>"), 5 >> 3).setHidden((2 ^ 3) != 0);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.field504;
        MiddleClick.d("\u00e1", (Object)module_9F780A.string49, (Object)settingArray, (long)-5862280169167469105L, (long)l);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 >> 2] = this.field313;
        MiddleClick.d("\u00e1", (Object)this.invoke108, (Object)settingArray2, (long)-5862280169167469105L, (long)l);
        Setting[] settingArray3 = new Setting[(int)f];
        settingArray3[3 >> 2] = this.invoke108;
        settingArray3[3 >> 1] = this.invoke52;
        settingArray3[2] = this.string49;
        settingArray3[3] = this.field514;
        settingArray3[4] = this.field293;
        settingArray3[5] = this.field296;
        MiddleClick.d("\u00e1", (Object)this, (Object)settingArray3, (long)-5860087176383752528L, (long)l);
    }

    @Subscribe
    private void field92(EventRender3D eventRender3D) {
        block5: {
            class_3965 class_39652;
            class_243 class_2432;
            block6: {
                long l = a ^ 0x566E6D014DADL;
                int n = AutoEat.string85();
                MiddleClick module_9F780A = class_2432;
                try {
                    try {
                        if (!((Boolean)module_9F780A.field296.getValue()).booleanValue()) break block5;
                        class_39652 = field368;
                        if (n == 0) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw MiddleClick.a(class_1512);
                    }
                    if (class_39652 != null) {
                    }
                    break block5;
                }
                catch (class_151 class_1513) {
                    throw MiddleClick.a(class_1513);
                }
                class_39652 = field368;
            }
            class_2432 = class_39652.method_17784();
            EventRender3D eventRender3D3 = eventRender3D;
            eventRender3D3 = eventRender3D;
            eventRender3D2.getRenderer().begin(eventRender3D3.getMatrixStack());
            boolean bl = 3 & 5;
            eventRender3D2.getRenderer().drawBox(class_2432.field_1352 - 0.1, class_2432.field_1351 - 0.1, class_2432.field_1350 - 0.1, 0.2, 0.2, 0.2, bl, bl, Color.RED.getRGB());
            eventRender3D3.getRenderer().end();
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1F8F;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/MiddleClick", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            MiddleClick.c[n2] = MiddleClick.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MiddleClick.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/MiddleClick" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 11;
            case 2 -> 25;
            case 3 -> 21;
            case 4 -> 52;
            case 5 -> 24;
            case 6 -> 4;
            case 7 -> 3;
            case 8 -> 15;
            case 9 -> 45;
            case 10 -> 40;
            case 11 -> 13;
            case 12 -> 37;
            case 13 -> 28;
            case 14 -> 41;
            case 15 -> 56;
            case 16 -> 58;
            case 17 -> 29;
            case 18 -> 43;
            case 19 -> 7;
            case 20 -> 62;
            case 21 -> 18;
            case 22 -> 46;
            case 23 -> 22;
            case 24 -> 26;
            case 25 -> 54;
            case 26 -> 9;
            case 27 -> 33;
            case 28 -> 57;
            case 29 -> 2;
            case 30 -> 34;
            case 31 -> 8;
            case 32 -> 50;
            case 33 -> 49;
            case 34 -> 53;
            case 35 -> 48;
            case 36 -> 39;
            case 37 -> 31;
            case 38 -> 1;
            case 39 -> 0;
            case 40 -> 32;
            case 41 -> 5;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 30;
            case 45 -> 23;
            case 46 -> 60;
            case 47 -> 20;
            case 48 -> 12;
            case 49 -> 19;
            case 50 -> 38;
            case 51 -> 36;
            case 52 -> 55;
            case 53 -> 59;
            case 54 -> 6;
            case 55 -> 47;
            case 56 -> 27;
            case 57 -> 42;
            case 58 -> 14;
            case 59 -> 16;
            case 60 -> 44;
            case 61 -> 61;
            case 62 -> 63;
            default -> 10;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        MiddleClick.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "|lCJL$`vA\u0016V0pu\n\u0007R8vpPJW<cr\n\u01d8";
        objectArray[1] = "&\u001d!+k\u0006-\u00120d\u0016\u001e>\u00159-";
        objectArray[2] = Boolean.TYPE;
        MiddleClick.i[2] = "java/lang/Boolean";
        objectArray[3] = ";\u001a1+\f\u001e;\u001a&w\u0000\u0011!Q&i\u0000\u0004& v<WA";
        objectArray[4] = "]|&\u0001J|]|1]FsG71CFf@Fc\u001d\u001e\"";
        objectArray[5] = "\u001b\u0000kZB\u0012\u0010\u000fz\u0015#\u001c\u001b\u0004~O";
        objectArray[6] = "U'SOZ9I=Q\u0013@-Y>\u001a\u0002D%_;@OI<S{Q\u0017M\"N&\u001a\u0002D%_;@OA\"J @Om:_;@,G9I0\u0010*M5";
        objectArray[7] = Integer.TYPE;
        MiddleClick.i[7] = "java/lang/Integer";
        objectArray[8] = "\u001ek\u00166a\u001c\u001ek\u0001jm\u0013\u0004 \u0001tm\u0006\u0003QS)?CB";
        objectArray[9] = "bC\u0018VSsbC\u000f\n_|x\b\u000f\u0014_i\u007fy^L\u0006-";
        objectArray[10] = " \\\u0002}\u0017\u0006 \\\u0015!\u001b\t:\u0017\u0015?\u001b\u001c=fDeB_";
        objectArray[11] = "m5p\u0006*\u001bs=jIG\u0001k8c\u0004p\u0007h:";
        objectArray[12] = "\u0015\u0003W\u0012{&\t\u0019UNa2\u0019\u001a\u001e_e:\u001f\u001fD\u0012`>\n\u001d\u001e\u028b";
        objectArray[13] = Void.TYPE;
        MiddleClick.i[13] = "java/lang/Void";
        objectArray[14] = "C\fe\u001e;d_\u0016gB!pO\u0015,S&cIPqU=eE\u0010e\u001e\u001atX\nk^.";
        objectArray[15] = "Jg\n\u000f\u001fVJg\u001dS\u0013YP,\u001dM\u0013LW]O\u0017G\b";
        objectArray[16] = "\t\u0006Oyc\u001d\t\u0006X%o\u0012\u0013MX;o\u0007\u0014<\u0003n:F";
        objectArray[17] = "WsEZm:KiG\u0006w.[j\f\u0017s&]oVZv\"Hm\f\u026c";
        objectArray[18] = "qzlc6{qz{?:tk1{!:al@)|h%-";
        objectArray[19] = "UHd$lDUHsx`KO\u0003sf`^Hr\"?9\u001b";
        objectArray[20] = "\u0002\u0000CO\u0002t\u0002\u0000T\u0013\u000e{\u0018KT\r\u000en\u001f:\u0000S](H\u0006[\u0000\u001cn3R\u000fV[";
        objectArray[21] = "\u007f^\u0005%j\u0019\u007f^\u0012yf\u0016e\u0015\u0012gf\u0003bdB:7";
        objectArray[22] = "25.\rKf259QGi(~9OG|/\u000fl\u0010\u001e";
        objectArray[23] = "\u007fS^@lE\u007fSI\u001c`Je\u0018I\u0002`_bi\u001fZ4\u0019";
        objectArray[24] = "k\u000f\t'J\u007fw\u0015\u000b{Pkg\u0016@jTca\u0013\u001a'Qgt\u0011@\u0148";
        objectArray[25] = "@1";
        objectArray[26] = ">n/da>5a>+\r=;c<d!";
        objectArray[27] = "I\u000e\nPdPI\u000e\u001d\fh_SE\u001d\u0012hJT4LK?\b";
        objectArray[28] = "yY?k6leC=7,xu@v&+ks\u0005+ 0m\u007fE?k\u0006vyG=$*Js_,,*~";
        objectArray[29] = "\u001558{?m\u00155/'3b\u000f~/93w\b\u000f}`c";
        objectArray[30] = "h\u001dj=d4t\u0007ha~ d\u0004#py3bAc|b(a\u0006nrb(h\u0001#]y5n\tdpw5n\u0000cGo1b";
        objectArray[31] = "t\tTw|Kt\tC+pDnBC5pQi3\u0012j(";
        objectArray[32] = "8CN<9\u00048CY`5\u000b\"\bY~5\u001e%y\b!gU";
        objectArray[33] = "\u0012yA)i{\u0012yVuet\b2Vkea\u000fC\u00074=6\u001fpTtwMN(\u0005";
        objectArray[34] = "=k\u001b4\u001d7!q\u0019h\u0007#1rRy\u0003+7w\b4\u00a5";
        objectArray[35] = Double.TYPE;
        MiddleClick.i[35] = "java/lang/Double";
        objectArray[36] = "4\u0006O|A\u001c4\u0006X M\u0013.MX>M\u0006)<\bk\u001a@";
        objectArray[37] = "|/\u0015@n\u000b`5\u0017\u001ct\u001fp6\\\rp\u0017v3\u0006@}\u000ezs\u0014\u000b}\nf/\u0017@q\u0011w(\u001e\u000b23|9\u0007\u0002y";
        objectArray[38] = "T_A\u000e8_JW[AYZJWX\u0001wF";
        objectArray[39] = "52b?\\\u0013)(`cF\u00079++rB\u000f?.q?O\u00163npeG\n)nU}O\u001f?2PeG\n)";
        objectArray[40] = "7Ap\u000b\u0015\u0016+[rW\u000f\u0002;X9F\u000b\n=]c\u000b\u0006\u00131\u001dbQ\u000e\u000f+\u001dTM\u0006\u0017\rG~I\u0014";
        objectArray[41] = "~~\b\u00143\u0014`v\u0012[{\u0014z|\n\u001cr\u000f:\\\u0011\u001bn\u0014yz\f";
        objectArray[42] = "[7ry\u001d\u001dG-p%\u0007\tW.;4\u0003\u0001Q+ay\u0430";
        objectArray[43] = "\r%X^\u0007?\u0011?Z\u0002\u001d+\u0001<\u0011\u0013\u0019#\u00079K^\u0014:\u000byx\u001c\u001a(\u0003;L";
        objectArray[44] = "\u000eF(FtY\u000eF?\u001axV\u0014\r?\u0004xC\u0013|m^.\u0005";
        objectArray[45] = "0pR-_\\0pEqSS*;EoSF-J\u00147\u0001";
        objectArray[46] = "\u0006~G\tuL\u0006~PUyC\u001c5PKyV\u001bD\u0001\u0014 ";
        objectArray[47] = "$'\u0001\u0004\u0007\":/\u001bKO\" %\u0003\fF9`\u0016\u0005\u0000M>-'\u0003\u0000";
        objectArray[48] = "\u0011L\u0015\u0018:\u0002\u0011L\u0002D6\r\u000b\u0007\u0002Z6\u0018\fvV\u0002a";
        objectArray[49] = Float.TYPE;
        MiddleClick.i[49] = "java/lang/Float";
        objectArray[50] = "gNO\u0013]\u001dgNXOQ\u0012}\u0005XQQ\u0007zt\b\b\u0003F";
        objectArray[51] = "\"Sdl\r0>If0\u0017$.J-!\u0013,(Owl\u001e5$\u000fq'\u0011!(S-\u000b- #Ef0\u001a7~e";
        objectArray[52] = "\u001bw^@C)\u001bwI\u001cO&\u0001<I\u0002O3\u0006M\u001e[\u0016w";
        objectArray[53] = "\u0010\r]\b\u000fA\f\u0017_T\u0015U\u001c\u0014\u0014E\u0011]\u001a\u0011N\b\u001cD\u0016Q_P\u0018Z\u000b\f\u0014T\u0018Z\u001b\u001aH\b8B\u001a\u0011Nt\u0018Z\u001b\u001aH\u00159";
        objectArray[54] = "\u0018(9\u001e`\f\u0005=a<!\u0001\u001d;";
        objectArray[55] = "}fnP}Va|l\fgBq\u007f'\u001dcJwz}PnS{:|\nfOa:@\u0010yF|`f\fvvf}e\r";
        objectArray[56] = "INcI@HINt\u0015LGS\u0005t\u000bLRTt&P\u0014\u0013";
        objectArray[57] = "C<=\\WnC<*\u0000[aYw*\u001e[t^\u0006xE\u0003>";
        objectArray[58] = "M^ujZyM^b6VvW\u0015b(VcPd7w\u0001";
        objectArray[59] = "@t\u001a\u007fT @t\r#X/Z?\r=X:]N_i\t{";
        objectArray[60] = "\u0000+\u001bgh0\u0000+\f;d?\u001a`\f%d*\u001d\u0011^{3a";
        objectArray[61] = "t[\u0005\u000e#\u0007t[\u0012R/\bn\u0010\u0012L/\u001dia@\u0012xW";
        objectArray[62] = ";b;\u0015\\P;b,IP_!),WPJ&X~\f\u0003\n";
        objectArray[63] = "@/\tN\\si\u0016\u0015T^/s\u0002\u0005W\u0015>t\u0011\u0003\u0012H8o\u0017\u000fR\\sH\u0006\u0012HR3|X";
        objectArray[64] = "e67pTty,5,N`i/~=Jho*$pOlz(~,Con!\"p\u013f";
        objectArray[65] = "0E]bJ\u000f\u0019|AxHS\u0003hQ{\u0003B\u0004{W>^D\u001f}[~J\u000f8lFdDO\f2";
        objectArray[66] = "P0\u007f\r&XL*}Q<L\\)6@;_Zl}U1CKlkV6^\\0qA1\u0003l7zP7_V }Q\u0016LL'";
        objectArray[67] = "@`\f'KT\\z\u000e{Q@LyEjUHJ|\u001f'XQF<\rlXUZ`\u000e'TNKg\u0007l\u0017l@v\u001ee\\bNf\u000enVSV";
        objectArray[68] = "^\u0006\u0001EA}XVH\u007f\u0011ow\u0016Y\u0012\u0016x9UT\u0014\u0016eI\u0012E\u0002\t\u0014\u0000\rQ\u0000\u000e}R\b\b\u0000p";
        objectArray[69] = "kv\u0010\u0015l{l3I\u0010%D)3\u0018\n\u000e 50\nrh)/(\u0015K862rqO896(H\u001f'$lL@\u0012,?\"s\u001b\u000e%-R";
        objectArray[70] = "!B<VNnhM{\f?:|\\[KU\b}L|WY<k09\u0007^8!HkSD)m01VF(`\u000fjJO:\u0010";
        objectArray[71] = "\u000fY\u00044\u000f&\u000e\n\u0002u\u001cD\u04d3iEf\b\"G\u0019\u0002w\u001e=6P\u0010a\u00055F\u0017\u0001w\u001aD";
        objectArray[72] = "G\u0000\u007fk^RV\u0003cw`SZ\u001csn\fa\tX,8`\u000f\f\u0006(t\u000f\u000f\\\u000fk``";
        objectArray[73] = "\u0006f]F\u0000d[1\u000f@k\u03936`\u0004\u001b\u0012$T3]CRZ";
        objectArray[74] = "!j\u0001\u0015}4d{\u0017\u0015\u001d1qd\u000f\nq\u0003#!SP-Tv`S\u0007}-}y\u0002P\u001dinv\u0017\r},\u007f`\u0017m";
        objectArray[75] = "vk@=\u001dk+<\u0012;v\u04c5Ff\u00102\u00170yh\u0003!J";
        objectArray[76] = "Y:\u001eGC?^\u007fGB\n\u0000\u001bm\u0003`\u001d|\ni\u0005{\u001eg\u001c\u0000BM\u0007d\u00049\u0012R\u001a>`1\u001fY\u0001p_j\u0003P\u0013\u0000";
        objectArray[77] = "`\u0007&/\u0014bg[j=p`c\u001d4!\u001cR5YozA\u0005`\u0013,&\boe\u0019>4p";
        objectArray[78] = "GxTY\t\u0010\\9\bZjFA'U\u000f\u0003Jx)U\u001f\u0007,\u001f!X\u001d\u0014EM$\u0001\u001dj";
        objectArray[79] = "i\u0010C>eya\u0013\u0017(.\u0001>LD(yV`\u0013\u0012p\u00158k\u0017Pps9<\u0010D0";
        objectArray[80] = "3Y\u0013\t \u00125\u0004W\u0013_\u0004,W\u000e\u0019\bSv\u0007Su8\u0012}S\u0015\u00056W?A";
        objectArray[81] = "_\u0001\u0019aY3N\u0002\u0005}g2B\u001d\u0015d\u000b\u0000\u0011XM?gn\u0011Y\u0015a\b&W\u0007\u000f>gfO\u0018\u000esX=S\u0011\u001c\u0003";
        objectArray[82] = "\"Phs\u001dw\u007f\u0007:uv\u0205\u0012]8|\u0017,-S+oJ";
        objectArray[83] = "ka\u000f8:@8b\b?o-\nO|\u0004\u001ewR2_o>D?a\\h9\u0011";
        objectArray[84] = "cI~}m#hP/*\r4h\\&{Zd1\n~'\r0q\r(wt;h\\\u007f";
        objectArray[85] = ";=xs\u0018J$ \"r(b\u0002\u0015\u0004W(L*t==MS7.<";
        objectArray[86] = "p/\fd,8g)H2Ul`*\u0017>9^4fOfh\t6h\u00053)87m\u001dgUwn/\u000b&-q3k\u0011Y+jt*\b!-700w&6c42\u0011!;miV\b ;btk\u0005h?w\r1\u000fi<v}?J+.\t7:\u001e:6c1(\u0013!U";
        objectArray[87] = "\u0014yyfLY\u0013%5t([\u0017ckhDiJ$16([\u0015ye7O_Aow\u000fD_G$q`EB\u0017|\u000b";
        objectArray[88] = "g``\u000en'd3$HcN14!372$8--\"'5:]Of ? f\u001c#3&h]";
        objectArray[89] = "2\u0000BQd&)A\u001eR\u0007d:\\Z\u0007@tS\u0001F\u0003xd:SCZx\u001a2\u0000BQd&)A\u001eR\u0007";
        objectArray[90] = "\n\u001b:GSC\u0007\u00038M3F\u0002\u0013+7TZx\u001d,MZU\b\u0013i\u000fH*\u001f\u0002d\u0014LZ\u0011G&\u00063M\u0000J=\u0002CCE\b/}TRH\u0013+\rZ\u0017\n\u0001T\u001aK\u001a\u0011\u0005$\u0014\u000eX\u0003z3\u0005\u0003C\u0007\n=@AQxC5\u0014LT\u0011\u00110ML*A\u001b=\u0002MC\u0013\u001ed\u00023\u0017\u0015\u00070\u0019\nG\n\u001aj}\u0002J\u0001\u0001$BYV\b\u0013T";
        objectArray[91] = "\fZLTBPS_\u001a]:\u0005_]\u0015HV7\f\u0011K\u0012\n`KL\u000e\u0015^\u0006XM\u001aE:";
        objectArray[92] = "\u000efPdf\u001d\tk^9\u0002\u001e\u001cyZ:n,H5\ne>{\u000ffC!}\u0003\t;\u0007;\u0002\u0004\u0012o\u00039d\u0003\u001fa^]";
        objectArray[93] = "xR\nl=N0\u0014Tvb!/\r_h3v|\\\n<_\u0018\u007fTRn0P9\nH1";
        objectArray[94] = "w\u00151N\u0000\u0004g\u0001bIp\u03f4\u000b\u000f<G\u0012L3\u001f(\u0014\u0015";
        objectArray[95] = "\u0012H\u001c58%O\u001f]9`G\u0007yZ32!Z\t\u001d\"$>+@\u000f4?6[\u0007\u001e\" G";
        objectArray[96] = ")4`\u0001]yn%v\u001e,wy<v\nkg\u0010cr\b\u001clv``\u000e\u0010\t)4`\u0001]yn%v\u001e,";
        objectArray[97] = "(\tbp\u0016V/S+uxZyKY$\u0004TsQ\u0010r\u0015HpS)\"\nU*7";
        objectArray[98] = "SfSf'W\\!Zo_[\u0001!Uf3iVm\b9f>\\d\ry0\u0005Qa\t1_";
        objectArray[99] = "9z76\u0000L>?n3Isa&(\r^3g<<8C(d'*Q\u0004\u001e}$2hT\u0001`~VlT\u000ed$o<K\u0013>@";
        objectArray[100] = "Oa,9x\u0004H;e<\u0016\b\u001e#\u0014{j\u001b\u00149^;{\u001a\u0017;gkd\u0007M_";
        objectArray[101] = "\u00061cye\u001c\u0007,3!\u001f\u0016\u0007,>%s$Q`d~%s\u00071&\u007f}\u0014\u0005m>2\u001fM\u0011i%:/\u0012\u0014?,B";
        objectArray[102] = "8\u000e\u001f\u0013#\u0011p\f\u001cQX\u0017-\u0013\u000fQ$\u0000:'\u0003V$\f&\u0013\u0015*a\\!\u0017_R3\b;\u0006\u0013*i\r9\u0007\u001e\u00152\u00110\u0015n";
        objectArray[103] = "R\u0019\u0011s!hTDUi^~M\u0017\fc\t)\u0017GP\u000f9h\u001c\u0013\u0017\u007f7-^\u0001";
        objectArray[104] = "w'\u000046\nrqT4lx\u0014S\"YjA s\u000b+o\u0017tsQ";
        objectArray[105] = "X\"\u001c\u0007\u00170_~P\u0015s2[8\u000e\t\u001f\u0000\u0006\u007fTVs2Y\"\u0000V\u00146\r4\u0012nLlP#\u0016\u0007C+Y*n";
        objectArray[106] = "ZZq8k]\u0007\r#>\u0000\u02fcjW!7a\u0006UY2$<";
        objectArray[107] = "V6\u007f10#\r;o<R\"R)f \u0005u\b\u007f;L7>N9`#l3^4";
        objectArray[108] = "\u0002a\u007fb\u0014N\u000fy}htM\u001dop>t\u001eHnp!OM\r}iit\u0016\u0010yj(KM\fpxX";
        objectArray[109] = "*\u0013\u0015\u000fi7>\f\u0004\u001eP\u0420L\b\b\u0019>u+\f\\\u000f,Mu\f\u000e\u0000.$'\tW\u0000Pt-\u0004\u0018\u00019&(]\u0018\u007f75|\u0004\u0018\u000f9p>\u0016g\u00071}q\u0007\u0007E4<vm";
        objectArray[110] = "F@k49pA\u000521pO\u0010\u0017v\bm+\u0012\u0011v>l\u000f\u0018\u0006`:z\u0014\u001b\u001dvS=\"\u0002\u001enjm=\u001fD\n";
        objectArray[111] = "9&\u007fx)Y9vv;=6epe#3ZW\"(}l69|p<*_ky)<T";
        objectArray[112] = "\fJ\u001a+E@\r\u001d\u001d?\u0005&P\u001c\\2\u001eJbN\u0010mG&\f\u001dK4\bVK\f]+y";
        objectArray[113] = "\u000b\u0000\be\t!\rPA_B%\t\rO2v2\r\u0007W38q\u0000\u0001W.H6\u0011\u0017H_\t(\u0015\u0011A`R4\u001c\u00031";
        objectArray[114] = "\u0004-\u0004\u0019@{\u00149W\u001e0\u049dx,\u0005B\nr\u0011*U\u000b0";
        objectArray[115] = "NR!\u0005J$H\u0002h?\u0012!Evb^\u0016+E8!S\u0010+XHfB\u00064)\txF\u0000=\u0016RdO\u0012M";
        objectArray[116] = "gHnB(faZcYKi0XgF'[d\u001b8\u0011q\ff\u001auK7=g\u001fm\u001fK";
        objectArray[117] = ",k3tR}!s1~2y8f]\u007fRm%zb$Nd7\n";
        objectArray[118] = "v,\rWl(3=\u001bW\f-&\"\u0003H`\u001ftg_\u00101Hu%ZTtx* \f]\f";
        objectArray[119] = "ot~\u000fK1h1'\n\u0002\u000e8/y\u00043r;+\u001fQI4/ryP\u001e3;2\u001fQ\u0013g)0v\u0003\u0016>)N&\t\u001bq('t\fBqVsr\u0015\u0016jo#m\bL\u000e";
        objectArray[120] = "ReF\u0019'\u0013CfZ\u0005\u0019\u0012OyJ\u001cu \u001c<\u0010K\u0019NClU\u0005p\u001cF5U{";
        objectArray[121] = "+H\u0000x9tbGG\"H&wFbq,4w:\u0007a'y\u007f\\\u0004s!u\u001a";
        objectArray[122] = "]>\u000e.N,L=\u00122p-@\"\u0002+\u001c\u001f\u0016e_sIHS=\u001b0\u000f0U`_*p";
        objectArray[123] = "+\u00165\u0006Di$J/\f(\u0112@\u0010'\u001dL2y@8\u0000\u0016V";
        objectArray[124] = "$:\u0002jtz6k\u0002|\u0012-+iW}Ezu:\n\u0011+\u007fu~Brx<%9^";
        objectArray[125] = "MB(h]\tLG0<!]\u001b\u0000:eMoKBf=!S\u0006\u0010$cE\u0007\u0016F&\u0002\u0010X\u000f\u0007*=KD\u0006\u0015Z";
        objectArray[126] = "D(q+p8Vyq=\u0016oK{$<A8\u0014&\u007fPxgX\u007f$7\u007f;\u0014m";
        objectArray[127] = "\"a{~\u001bs3bgb%r?}w{I@o1-,%fb|{vNt-9}\u001c[t+}hd])og\u0017";
        objectArray[128] = "%$P'7@vg\u0000`+#yu\u0013=!OK\"^dw#u\u007fW$8A&&\u000fdF\u001a\" \u000f?)Rd~\u0015`F\u001a\"h\u0003mx_m&\u0017<F";
        objectArray[129] = "\u001a\u0007Vi\u0004ZGP\u0004oo\u04af*\n\u0006f\u000e\u0001\u0015\u0004\u0015uS";
        objectArray[130] = "<=7ZH_aje\\#\u0212\f0gUB\u00043>tF\u001f";
        objectArray[131] = "]\u0003UZ\tCORULo\u0014RP\u0000M8C\f\u0003Y!\u000b\u001fTE\u0000\u0010W\u000bYD";
        objectArray[132] = "an(YK8b=l\u001fFQ7:i{\u001674:oL\u0001Q*6{\u001b\u001b8'.y\u0011{";
        objectArray[133] = "L9\u0005u#E\u0004\u007f[o|*\u001bfPq-}H7\u0004-A\u0013K?]w.[\raG(";
        objectArray[134] = "\u0002$Id*~\u0004y\r~Uh\u001d*Tt\u0002?Gz\n\u00182~L.Oh<;\u000e<";
        objectArray[135] = "\u007fu-\u000eN=y(i\u00141 lj4\u0015]\u00128.nK1\"y&=\rA,<d/rO&xj+\nI{<pT";
        objectArray[136] = "?~.=\fbl=~z\u0010\u0001c/m'\u001amQx }B\u00017\"h<\r>l>a.}";
        objectArray[137] = "i\u0000\r4]>2\r\u001d9??m\u001f\u0014%hh7IJIZ#q\u000f\u0012&\u0001.a\u0002";
        objectArray[138] = "\"?)DHI\u007fh{B#\u03d2\u0012(v\u0011\u001e\u001drjsP\u0019";
        objectArray[139] = "O]2\u0007\r\n\u0007_1Ev\rZI/x\u0011\nVA\"U\u001f\nVH%>\u0015\u0004\fQs[\n\u0019VPC\u0007\u001a\u001dQ^3@\u000b\u000bN/r^\u000f\rG\u0010)B\u0006\u001f7";
        objectArray[140] = "`k\u0010`8\ffy\u001d{[\u00037{\u0019d71c8F3`f?u\u0004~9\tdx\u0014s[";
        objectArray[141] = "B\u007f:\nSZ\u0019r*\u00071R]a&\u0011XQ'0*\nUQ\u001e`5\u0017\u000f5";
        objectArray[142] = "=N^N|b-AG\u0012@<*\u0002j\u0016'8$$M\u001b+3G\u0019XB),7\u0017\u001d\u0000;S";
        objectArray[143] = "\u007f\u0013\u0010\u0011r\u0002l\u0012\u0004A\u0016\u0005h&\u0011Fm\t`\u0002kPx\u0002l\u0012\u000eL|\u001ex~ZKo\u001fvA\u0001Wf\r\u0006";
        objectArray[144] = "W&}s_&Q{9i ;D9dhL\t\u0010}=>  J<xpX&\u0017xb\u000f^=P9{wX`\u0014#\u0004";
        objectArray[145] = "$\u001a\u001c\u001cIEyMN\u001a\"\u0198\u0014\u0017L\u0013C\u001e+\u0019_\u0000\u001e";
        objectArray[146] = "\u0003pc\u0006\u001e4\rcp[{p\fbI\u0006\u0017g\fx\t^\u001ab\u001e``\f\u001f;\u001e\u001ek\t\u0011j\u0004!e\u001a\u00027a";
        objectArray[147] = "\u0019j9U\t\b\u00157?N7\u0003\u0016z\rXM\r\u001diV\u001d[\u0007\u001dw&ZJ\u0011\u0002\u0006";
        objectArray[148] = "$5L$\u0019,yb\u001e\"r\u0196\u0014k\u00128\tb+0\u000e1\u001b\u0012";
        objectArray[149] = "+0hVWt9ah@1#$c=Aftz4e-A-)lgIP.5p";
        objectArray[150] = "cHzUUMl\u000fs\\-A1\u000f|UAsgJ#\n\u001c$e\u0012uMSM7\u0017,M-";
        objectArray[151] = ">pf\tYk;:>\u0018a\u018d^!1\u0011\u0013o ,=F\u0007";
        objectArray[152] = "2n|Y9fpk=^Sc's,\u0003?Qs0sTo\u00064l5\u0018,~21q\u0002S";
        objectArray[153] = "\u0019\u0019\u001d\u0016\"2\u0013\u0010A\u0014\u001d<\u0005\u0014B\u0010q\u000eSS\u001dM&Y\u000f\u0010\u0012\u001eb)\u0001UP\f\u001d>\u0010XK\bm0U\u001aYw";
        objectArray[154] = "o\u001c\u0006tIC<E^47Dk\u0007^j[v;G\u000127Cj\u0014O3SO7\u0012T\r";
        objectArray[155] = "T|?H;3\t+mNPddphD7s\u0016ce\u0011!\r\u0007zhJ.\u007f\u0014w=\\P";
        objectArray[156] = "cPcK\rP|M9J=tFl\u001f5^G;\\hPAZa]";
        objectArray[157] = "\u001cW\u0006MI\u000e\u0013\u000b\u001cG%\u03fbwQ\u0014VAUN\u0001\u000bK\u001b1";
        objectArray[158] = "l\u0019^R+/lIW\u0011?@0OD\t1,\u0002\u001d\tQg@l\u0019\u0002\u0010j&mN\u0005\u0004*@";
        objectArray[159] = ";\u0007p#%{3\u0004$5n\u0003l[w59T2\u0004!`U:9\u0000cm3;n\u0007w-";
        objectArray[160] = "FR3zz|\u001aF>{\u001e(OK4er\u001a\u001b\bk2%MGE)\u007f|\"\u001cH9r\u001e";
        objectArray[161] = ":(\";\u0000s{/s4Y\u0001fz08YmT,pb\u0003<\u0003.w>\u0005|l.'7Fh\u0003";
        objectArray[162] = ":R|zsa+Q`fMk+_tt\u001a:v\u0003 \u0018t:$Q.j5=u^w";
        objectArray[163] = "`\t\bTvHe_\\T,:6]\u001ac\\pY\r\u000bDw^`]\u0014Y-:";
        objectArray[164] = " \u0015T\u000frg}B\u0006\t\u0019\u0227\u0010\u0018\u0004\u0000x</\u0016\u0017\u0013%";
        objectArray[165] = "a5!w\u0010'p6=k.&|)-rB\u0014,ew$.<r?tqH;\u007f1)\u0015";
        objectArray[166] = "l\u0018Jo\u0000\\}\u001bVs>]q\u0004FjRo\"@\u001a2>\u0001'\u001e\u001dpQ\u0001w\u0017^d>";
        objectArray[167] = "I\t0%\u0013iN\u0004>xwj[\u0016:{\u001bX\u000fRb-whNZ3c\u0007f\u000b\u0018!\u001c\u0010w\u0006\u0003%l\u001e2D\u0011Z{\u000f?_\u0015*uJ}Mj%\u007f\u001d6R\f\"r\u0013k6";
        objectArray[168] = "*1\f\u000b;0wf^\rP\u04ae\u001a<\\\u00041k%2O\u0017l";
        objectArray[169] = "\u0019`\u0007vF<[eFq,9\f}W,@\u000bX>\bt\u0013\\\u0004nQ%\u0014;\u0000:G7,";
        objectArray[170] = "{Z\u0015~Y\u0012<\u001e\u0017?3\u000ez\u0002\ty3Ol\b\ttC\b}\u001e\u0016\u0005\u0002\u0016y\u0018\u001f:Y\np\no";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "P5{]\u001b\u0012@67W!\u001cF_)\f\u0010\u0002Kf;]\u0010\u0014";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = MiddleClick.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                MiddleClick.g[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = MiddleClick.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = MiddleClick.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = MiddleClick.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = MiddleClick.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MiddleClick.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MiddleClick.o(clazz3, string2, clazz2)) != null) {
                    MiddleClick.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MiddleClick.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MiddleClick.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MiddleClick.D(379301337386284L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = MiddleClick.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = MiddleClick.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = MiddleClick.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = MiddleClick.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = MiddleClick.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MiddleClick.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        MiddleClick.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MiddleClick.D(379301337386284L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MiddleClick.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MiddleClick.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MiddleClick.D(379301337386284L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00ff' || c == 'e' || c == '\u00a4') {
                field = MiddleClick.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = MiddleClick.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MiddleClick.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/MiddleClick" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(MiddleClick.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(MiddleClick.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

