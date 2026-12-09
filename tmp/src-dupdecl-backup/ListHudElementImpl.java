/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.Rusherhack$83;
import org.rusherhack.client.impl.Rusherhack$110;
import org.rusherhack.client.impl.Rusherhack$115;
import org.rusherhack.client.impl.RusherhackImpl42;
import org.rusherhack.client.impl.Rusherhack$137;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ColorSetting$10;
import org.rusherhack.client.impl.Rusherhack$193;
import org.rusherhack.client.impl.Rusherhack$243;
import org.rusherhack.client.impl.Rusherhack$257;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementImpl
extends ListHudElement {
    private final BooleanSetting field553;
    private final BooleanSetting field283;
    private final EnumSetting<Rusherhack$243> field55;
    private final BooleanSetting field56;
    private final EnumSetting<Rusherhack$193> field144;
    private final HashMap<class_1299<?>, Rusherhack$137> field503;
    private final HashMap<class_1792, Rusherhack$83> f;
    private final ListSetting<class_1792> string36;
    private final ListSetting<class_1792> field46;
    private final HashSet<class_1297> string101;
    private final BooleanSetting R;
    private final ListSetting<class_1299<?>> invoke89;
    private final BooleanSetting field351;
    private final BooleanSetting field30;
    private final ListSetting<class_1299<?>> string79;
    private final Queue<class_1297> field585;
    private boolean invoke2;
    private final BooleanSetting field62;
    private final BooleanSetting field160;
    private final EnumSetting<Rusherhack$257> field549;
    private final NullSettingImpl field97;
    private final Int2ObjectMap<Rusherhack$110> invoke120;
    private final BooleanSetting string85;
    private final ColorSetting field158;
    private final BooleanSetting field418;
    private static String[] field323;
    private static final long e;
    private static final String[] o;
    private static final String[] p;
    private static final Map q;
    private static final long[] u;
    private static final Integer[] v;
    private static final Map w;
    private static final Object[] J;
    private static final String[] K;

    @Subscribe
    private void field393(EventEntity$Remove object) {
        long l = e ^ 0x421B341671CAL;
        ListHudElementImpl c_3677EA = object2;
        Object object2 = object;
        object = c_3677EA;
        object2 = ((EventEntity)object2).getEntity();
        try {
            if (((ListHudElementImpl)object).field585.remove(object2)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw ListHudElementImpl.a(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field268(class_1297 class_12972) {
        Object object;
        ListHudElementImpl c_3677EA;
        block33: {
            block44: {
                boolean bl;
                block45: {
                    Object object2;
                    Object object3;
                    block42: {
                        Object object4;
                        String[] stringArray;
                        block40: {
                            block41: {
                                boolean bl2;
                                block34: {
                                    block35: {
                                        block38: {
                                            boolean bl3;
                                            Rusherhack$83 c_77FF12;
                                            block39: {
                                                Rusherhack$83 c_77FF122;
                                                block36: {
                                                    block32: {
                                                        long l = e ^ 0x1FC1E1242505L;
                                                        stringArray = ListHudElementImpl.field419();
                                                        c_3677EA = object3;
                                                        try {
                                                            try {
                                                                bl2 = (Boolean)c_3677EA.field351.getValue();
                                                                if (stringArray != null) break block32;
                                                                if (!bl2) break block33;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ListHudElementImpl.a(matchException);
                                                            }
                                                            bl2 = class_12972 instanceof class_1542;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ListHudElementImpl.a(matchException);
                                                        }
                                                    }
                                                    try {
                                                        if (stringArray != null) break block34;
                                                        if (!bl2) break block35;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                    object = (class_1542)class_12972;
                                                    try {
                                                        bl2 = (Boolean)c_3677EA.field283.getValue();
                                                        if (stringArray != null) break block34;
                                                        if (bl2) break block35;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                    object3 = ((class_1542)object).method_6983().method_7909();
                                                    c_77FF122 = c_77FF12 = c_3677EA.f.get(object3);
                                                    try {
                                                        block37: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (stringArray != null) break block36;
                                                                        if (c_77FF122 == null) break block37;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw ListHudElementImpl.a(matchException);
                                                                    }
                                                                    bl3 = c_77FF12.field588.isEmpty();
                                                                    if (stringArray != null) break block38;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw ListHudElementImpl.a(matchException);
                                                                }
                                                                if (!bl3) break block39;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw ListHudElementImpl.a(matchException);
                                                            }
                                                        }
                                                        c_77FF122 = new Rusherhack$83(c_3677EA, (class_1792)object3);
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                }
                                                c_77FF12 = c_77FF122;
                                                c_3677EA.members.add(c_77FF12);
                                                c_3677EA.f.put((class_1792)object3, c_77FF12);
                                            }
                                            bl3 = c_77FF12.field588.add(class_12972);
                                        }
                                        return;
                                    }
                                    try {
                                        object4 = class_12972;
                                        if (stringArray != null) break block40;
                                        bl2 = object4 instanceof class_1657;
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElementImpl.a(matchException);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (!bl2) break block41;
                                            object4 = (Boolean)c_3677EA.field30.getValue();
                                            if (stringArray != null) break block40;
                                        }
                                        catch (MatchException matchException) {
                                            throw ListHudElementImpl.a(matchException);
                                        }
                                        if (((Boolean)object4).booleanValue()) break block41;
                                        break block33;
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElementImpl.a(matchException);
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElementImpl.a(matchException);
                                }
                            }
                            object4 = c_3677EA.field503.get(class_12972.method_5864());
                        }
                        object2 = object3 = (Rusherhack$137)object4;
                        try {
                            block43: {
                                try {
                                    try {
                                        try {
                                            if (stringArray != null) break block42;
                                            if (object2 == null) break block43;
                                        }
                                        catch (MatchException matchException) {
                                            throw ListHudElementImpl.a(matchException);
                                        }
                                        bl = ((Rusherhack$137)object3).field588.isEmpty();
                                        if (stringArray != null) break block44;
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElementImpl.a(matchException);
                                    }
                                    if (!bl) break block45;
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElementImpl.a(matchException);
                                }
                            }
                            object2 = new Rusherhack$137(c_3677EA, class_12972.method_5864());
                        }
                        catch (MatchException matchException) {
                            throw ListHudElementImpl.a(matchException);
                        }
                    }
                    object3 = object2;
                    c_3677EA.members.add((ListHudElement$ListItem)object3);
                    c_3677EA.field503.put(class_12972.method_5864(), (Rusherhack$137)object3);
                }
                bl = ((Rusherhack$137)object3).field588.add(class_12972);
            }
            return;
        }
        object = new Rusherhack$110(c_3677EA, class_12972);
        c_3677EA.invoke120.put(class_12972.method_5628(), object);
        c_3677EA.members.add((ListHudElement$ListItem)object);
    }

    public static /* synthetic */ ColorSetting string144(ListHudElementImpl c_3677EA) {
        long l = e ^ 0x4268A02C9A54L;
        return c_3677EA.color;
    }

    /*
     * Exception decompiling
     */
    private boolean field418(class_1297 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    private void string161(EventLoadWorld object) {
        long l = e ^ 0x45D265A0CF88L;
        ListHudElementImpl c_3677EA = object2;
        Object object2 = object;
        object = c_3677EA;
        ((ListHudElementImpl)object).invoke15(5 >> 2);
    }

    @Subscribe
    private void field418(EventEntity$Add object) {
        long l = e ^ 0x784BE5FBD10DL;
        ListHudElementImpl c_3677EA = object2;
        Object object2 = object;
        object = c_3677EA;
        object2 = ((EventEntity)object2).getEntity();
        RusherHackAPI.schedule(() -> ((ListHudElementImpl)object).lambda$onEntityAdd$20((class_1297)object2));
    }

    public ListHudElementImpl() {
        super("EntityList", (2 & 5) != 0);
        block24: {
            boolean bl;
            block26: {
                block25: {
                    String[] stringArray;
                    block23: {
                        Rusherhack$115 c_A6BD67;
                        Iterator iterator;
                        Iterator iterator2;
                        RusherhackImpl42 c_BAE75E;
                        ListHudElementImpl c_3677EA;
                        block21: {
                            RusherhackImpl42 c_BAE75E2;
                            block22: {
                                boolean bl2;
                                block19: {
                                    block20: {
                                        long l = e ^ 0x49BA8DE031C3L;
                                        c_3677EA = iterator2;
                                        String[] stringArray2 = ListHudElementImpl.field419();
                                        long unused0 = 0x77D33B2D0D87C169L ^ l;
                                        ListHudElementImpl c_3677EA2 = c_3677EA;
                                        long unused1 = 0x63CA9C5A34C92E5L ^ l;
                                        c_3677EA.field55 = new EnumSetting<Rusherhack$243>("Mode", Rusherhack$243.TARGETS).onChange(() -> {
                                            long l = e ^ 0x71665EDF7938L;
                                            this.invoke15((4 ^ 5) != 0);
                                        });
                                        ListHudElementImpl c_3677EA3 = c_3677EA;
                                        long unused2 = 0x2E7F6E0E3065CECFL ^ l;
                                        long unused3 = 0x5CA029BED83CC5D1L ^ l;
                                        c_3677EA.field97 = new NullSettingImpl("Targets", "Y f i1*1b *1s5o6**leo+~,~,o6*1eek!n").method40((3 >> 1) != 0, 5 >> 3, (2 & 5) != 0, 5 >> 3, (3 ^ 3) != 0).field411(5 >> 2, (3 ^ 3) != 0).field525((3 ^ 3) != 0).field572(3 >> 2).field548((3 & 4) != 0).invoke35(() -> {
                                            long l = e ^ 0x5AF198968139L;
                                            return ((Rusherhack$243)((Object)((Object)this.field55.getValue()))).equals((Object)Rusherhack$243.TARGETS);
                                        }).field380(() -> {
                                            long l = e ^ 0x147A80BF9380L;
                                            this.invoke15((3 & 5) != 0);
                                        });
                                        ListHudElementImpl c_3677EA4 = c_3677EA;
                                        long unused4 = 0x37FCF7F63865C42FL ^ l;
                                        c_3677EA4.string79 = ((ListSetting)new EntityTypeListSetting("Whitelist", new class_1299[3 ^ 3]).setVisibility(() -> {
                                            long l = e ^ 0x7B711079AB1FL;
                                            return ((Rusherhack$243)((Object)((Object)this.field55.getValue()))).equals((Object)Rusherhack$243.WHITELIST);
                                        })).onChange(object -> {
                                            long l = e ^ 0x26CCEC1148L;
                                            ListHudElementImpl c_3677EA = object2;
                                            Object object2 = object;
                                            object = c_3677EA;
                                            ((ListHudElementImpl)object).invoke15((3 & 5) != 0);
                                        });
                                        stringArray = stringArray2;
                                        ListHudElementImpl c_3677EA5 = c_3677EA;
                                        long unused5 = 0x45CFDB55C95406E3L ^ l;
                                        class_1299[] class_1299Array = new class_1299[3];
                                        class_1299Array[2 & 5] = class_1299.field_42460;
                                        class_1299Array[2 ^ 3] = class_1299.field_42456;
                                        class_1299Array[2] = class_1299.field_42457;
                                        c_3677EA5.invoke89 = ((ListSetting)new EntityTypeListSetting("H)k&a)c6~", class_1299Array).setVisibility(() -> {
                                            long l = e ^ 0x6CC6D367ECA5L;
                                            return ((Rusherhack$243)((Object)((Object)this.field55.getValue()))).equals((Object)Rusherhack$243.BLACKLIST);
                                        })).onChange(object -> {
                                            long l = e ^ 0x29384D503659L;
                                            ListHudElementImpl c_3677EA = object2;
                                            Object object2 = object;
                                            object = c_3677EA;
                                            ((ListHudElementImpl)object).invoke15((4 ^ 5) != 0);
                                        });
                                        ListHudElementImpl c_3677EA6 = c_3677EA;
                                        long unused6 = 0x481E4941C73C569FL ^ l;
                                        c_3677EA6.field553 = new BooleanSetting("Items", (2 ^ 3) != 0);
                                        ListHudElementImpl c_3677EA7 = c_3677EA;
                                        long unused7 = 0x2205FEDCBDF873FBL ^ l;
                                        c_3677EA6.field549 = new EnumSetting<Rusherhack$257>("Mode", Rusherhack$257.ALL).onChange(() -> {
                                            long l = e ^ 0x442E23BA954BL;
                                            this.invoke15((3 & 5) != 0);
                                        });
                                        ListHudElementImpl c_3677EA8 = c_3677EA;
                                        long unused8 = 0x39668A63C1AC203CL ^ l;
                                        long unused9 = 0x2A2F28034703C2D8L ^ l;
                                        c_3677EA.field46 = ((ListSetting)new ItemListSetting("Item Whitelist", ItemRegistry.getItems("6b0f.o7y")).setVisibility(() -> {
                                            long l = e ^ 0x509141D1FA87L;
                                            return ((Rusherhack$257)((Object)((Object)this.field549.getValue()))).equals((Object)Rusherhack$257.WHITELIST);
                                        })).onChange(object -> {
                                            long l = e ^ 0x44A69D76E7C5L;
                                            ListHudElementImpl c_3677EA = object2;
                                            Object object2 = object;
                                            object = c_3677EA;
                                            ((ListHudElementImpl)object).invoke15((2 ^ 3) != 0);
                                        });
                                        ListHudElementImpl c_3677EA9 = c_3677EA;
                                        long unused10 = 0x6559AF95703AD72AL ^ l;
                                        c_3677EA9.string36 = ((ListSetting)new ItemListSetting("Item Blacklist", new class_1792[2 & 5]).setVisibility(() -> {
                                            long l = e ^ 0x20451D890183L;
                                            return ((Rusherhack$257)((Object)((Object)this.field549.getValue()))).equals((Object)Rusherhack$257.BLACKLIST);
                                        })).onChange(object -> {
                                            long l = e ^ 0x1FAF24975C58L;
                                            ListHudElementImpl c_3677EA = object2;
                                            Object object2 = object;
                                            object = c_3677EA;
                                            ((ListHudElementImpl)object).invoke15((4 ^ 5) != 0);
                                        });
                                        ListHudElementImpl c_3677EA10 = c_3677EA;
                                        long unused11 = 0x6EDE825967F691BEL ^ l;
                                        c_3677EA.field144 = new EnumSetting<Rusherhack$193>("SortMode", Rusherhack$193.LEXICOGRAPHICAL).onChange(c_3677EA::resort);
                                        ListHudElementImpl c_3677EA11 = c_3677EA;
                                        long unused12 = 0x2B770C2E9958DA03L ^ l;
                                        long unused13 = 0x154E0BF133D73BE8L ^ l;
                                        c_3677EA.field351 = new BooleanSetting("Compact", "Group entities of the same type together", (3 & 5) != 0).onChange(() -> {
                                            long l = e ^ 0x7541108544BAL;
                                            this.invoke15((3 >> 1) != 0);
                                        });
                                        ListHudElementImpl c_3677EA12 = c_3677EA;
                                        long unused14 = 0x118CEBDC30FE17D1L ^ l;
                                        c_3677EA.field30 = new BooleanSetting("CombinePlayers", 5 >> 3).onChange(() -> {
                                            long l = e ^ 0x753705A8F973L;
                                            this.invoke15((3 >> 1) != 0);
                                        });
                                        ListHudElementImpl c_3677EA13 = c_3677EA;
                                        long unused15 = 0xECE129746CB3AB4L ^ l;
                                        long unused16 = 0x1D47E9D9D2C8D3ECL ^ l;
                                        c_3677EA.field283 = new BooleanSetting("CombineAllItems", "Combines all items into one group", 3 >> 2).onChange(() -> {
                                            long l = e ^ 0x58461E5BE7AFL;
                                            this.invoke15((3 >> 1) != 0);
                                        });
                                        ListHudElementImpl c_3677EA14 = c_3677EA;
                                        long unused17 = 0x2DE7CF7851849A91L ^ l;
                                        c_3677EA14.field62 = new BooleanSetting("Metadata", (2 ^ 3) != 0);
                                        ListHudElementImpl c_3677EA15 = c_3677EA;
                                        long unused18 = 0x1C22A2F0C1317281L ^ l;
                                        long unused19 = 0x2586F86A12CCE049L ^ l;
                                        c_3677EA14.field418 = new BooleanSetting("Count", "Count for how many items there are in the group", (2 ^ 3) != 0);
                                        ListHudElementImpl c_3677EA16 = c_3677EA;
                                        long unused20 = 0x6D6CFCE8E1652356L ^ l;
                                        c_3677EA15.field160 = new BooleanSetting("Health", (2 & 5) != 0).setVisibility(() -> {
                                            boolean bl;
                                            block5: {
                                                block6: {
                                                    long l = e ^ 0x6665BEB66BCAL;
                                                    String[] stringArray = ListHudElementImpl.field419();
                                                    try {
                                                        try {
                                                            bl = (Boolean)this.field351.getValue();
                                                            if (stringArray != null) break block5;
                                                            if (!bl) {
                                                            }
                                                            break block6;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ListHudElementImpl.a(matchException);
                                                        }
                                                        return (3 & 5) != 0;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        });
                                        ListHudElementImpl c_3677EA17 = c_3677EA;
                                        long unused21 = 0xB744DC4A21CA221L ^ l;
                                        c_3677EA17.R = new BooleanSetting("Distance", (2 ^ 3) != 0);
                                        ListHudElementImpl c_3677EA18 = c_3677EA;
                                        long unused22 = 0x6F4D5B5EC940A3A4L ^ l;
                                        c_3677EA17.string85 = new BooleanSetting("Ping", 3 >> 2).setVisibility(() -> {
                                            boolean bl;
                                            block5: {
                                                block6: {
                                                    long l = e ^ 0xEE76B1E1484L;
                                                    String[] stringArray = ListHudElementImpl.field419();
                                                    try {
                                                        try {
                                                            bl = (Boolean)this.field351.getValue();
                                                            if (stringArray != null) break block5;
                                                            if (!bl) {
                                                            }
                                                            break block6;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ListHudElementImpl.a(matchException);
                                                        }
                                                        return 3 >> 1;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        });
                                        ListHudElementImpl c_3677EA19 = c_3677EA;
                                        long unused23 = 0x10553DC714E10D1BL ^ l;
                                        c_3677EA.field56 = new BooleanSetting("Pops", 5 >> 3).setVisibility(() -> {
                                            boolean bl;
                                            block5: {
                                                block6: {
                                                    long l = e ^ 0x4D4FC4F077B6L;
                                                    String[] stringArray = ListHudElementImpl.field419();
                                                    try {
                                                        try {
                                                            bl = (Boolean)this.field351.getValue();
                                                            if (stringArray != null) break block5;
                                                            if (!bl) {
                                                            }
                                                            break block6;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ListHudElementImpl.a(matchException);
                                                        }
                                                        return 5 >> 2;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        });
                                        ListHudElementImpl c_3677EA20 = c_3677EA;
                                        long unused24 = 0x1648344E1123B931L ^ l;
                                        CallSite callSite = 255;
                                        c_3677EA.field158 = ((ColorSetting)new ColorSetting$10(c_3677EA, "Color", new Color((int)callSite, (int)255, (int)callSite)).setVisibility(() -> {
                                            boolean bl;
                                            block5: {
                                                block6: {
                                                    long l = e ^ 0x6EAF6C2B49EFL;
                                                    String[] stringArray = ListHudElementImpl.field419();
                                                    try {
                                                        try {
                                                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                                                            if (stringArray != null) break block5;
                                                            if (!bl) {
                                                            }
                                                            break block6;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw ListHudElementImpl.a(matchException);
                                                        }
                                                        return (5 >> 2) != 0;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw ListHudElementImpl.a(matchException);
                                                    }
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        })).setAlphaAllowed(3 >> 2);
                                        long unused25 = 0x60B531FA41EAC705L ^ l;
                                        ListHudElementImpl c_3677EA21 = c_3677EA;
                                        ListHudElementImpl c_3677EA22 = c_3677EA;
                                        ListHudElementImpl c_3677EA23 = c_3677EA;
                                        c_3677EA23.field503 = new HashMap();
                                        ListHudElementImpl c_3677EA24 = c_3677EA;
                                        c_3677EA22.f = new HashMap();
                                        ListHudElementImpl c_3677EA25 = c_3677EA;
                                        c_3677EA24.invoke120 = new Int2ObjectOpenHashMap();
                                        ListHudElementImpl c_3677EA26 = c_3677EA;
                                        c_3677EA22.string101 = new HashSet();
                                        ListHudElementImpl c_3677EA27 = c_3677EA;
                                        c_3677EA22.field585 = new ConcurrentLinkedQueue<class_1297>();
                                        c_3677EA21.invoke2 = (3 >> 2) != 0;
                                        c_3677EA21.setDescription("F,y1ye~-oeo+~,~,o6*,de~-oex d!o7*!c6~$d&o");
                                        c_3677EA21.colorMode.setVisibility(() -> (3 & 5) != 0);
                                        Setting[] settingArray = new Setting[3];
                                        settingArray[3 >> 2] = c_3677EA.field549;
                                        settingArray[3 >> 1] = c_3677EA.field46;
                                        settingArray[2] = c_3677EA.string36;
                                        c_3677EA.field553.addSubSettings(settingArray);
                                        Setting[] settingArray2 = new Setting[6];
                                        settingArray2[3 & 4] = c_3677EA.field418;
                                        settingArray2[3 & 5] = c_3677EA.field160;
                                        settingArray2[2] = c_3677EA.R;
                                        settingArray2[3] = c_3677EA.string85;
                                        settingArray2[4] = c_3677EA.field56;
                                        settingArray2[5] = c_3677EA.field158;
                                        c_3677EA.field62.addSubSettings(settingArray2);
                                        Setting[] settingArray3 = new Setting[2];
                                        settingArray3[5 >> 3] = c_3677EA.field30;
                                        settingArray3[3 >> 1] = c_3677EA.field283;
                                        c_3677EA.field351.addSubSettings(settingArray3);
                                        Setting[] settingArray4 = new Setting[8];
                                        settingArray4[3 ^ 3] = c_3677EA.field55;
                                        settingArray4[2 ^ 3] = c_3677EA.field97;
                                        settingArray4[2] = c_3677EA.string79;
                                        settingArray4[3] = c_3677EA.invoke89;
                                        settingArray4[4] = c_3677EA.field553;
                                        settingArray4[5] = c_3677EA.field144;
                                        settingArray4[6] = c_3677EA.field351;
                                        settingArray4[7] = c_3677EA.field62;
                                        ListHudElementImpl.q("\u00ef", (Object)c_3677EA, (Object)settingArray4, (long)5521250920225746155L, (long)l);
                                        long unused26 = 0x29E7BDA6F6547FFAL ^ l;
                                        long unused27 = 0x2A567BFE267531BFL ^ l;
                                        RusherhackImpl42 c_BAE75E3 = new RusherhackImpl42("hud/entitylist", "}-c1o)c6~");
                                        long unused28 = 0x76FBEFB888971C8L ^ l;
                                        long unused29 = 0x74BCA243DB1C67C8L ^ l;
                                        c_BAE75E = new RusherhackImpl42("hud/entitylist", RenderContext.$("h)k&a)c6~"));
                                        try {
                                            bl2 = c_BAE75E3.getFile().exists();
                                            if (stringArray != null) break block19;
                                            if (!bl2) break block20;
                                        }
                                        catch (MatchException matchException) {
                                            throw ListHudElementImpl.a(matchException);
                                        }
                                        RusherhackImpl42 c_BAE75E4 = c_BAE75E3;
                                        c_BAE75E4.read(c_BAE75E4);
                                        iterator2 = c_BAE75E4.field273().iterator();
                                        iterator = iterator2;
                                        while (true) {
                                            if (!iterator.hasNext()) break;
                                            c_A6BD67 = (Rusherhack$115)iterator2.next();
                                            try {
                                                iterator = iterator2;
                                                c_3677EA.string79.add(c_A6BD67.field512());
                                                if (stringArray == null) {
                                                    continue;
                                                }
                                                break block21;
                                            }
                                            catch (MatchException matchException) {
                                                throw ListHudElementImpl.a(matchException);
                                            }
                                        }
                                        c_BAE75E3.getFile().delete();
                                    }
                                    try {
                                        c_BAE75E2 = c_BAE75E;
                                        if (stringArray != null) break block22;
                                        bl2 = c_BAE75E2.getFile().exists();
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElementImpl.a(matchException);
                                    }
                                }
                                try {
                                    if (bl2) {
                                        RusherhackImpl42 c_BAE75E5 = c_BAE75E;
                                        c_BAE75E2 = c_BAE75E5;
                                        c_BAE75E5.read(c_BAE75E5);
                                    }
                                    break block23;
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElementImpl.a(matchException);
                                }
                            }
                            iterator = c_BAE75E2.field273().iterator();
                        }
                        iterator2 = iterator;
                        Iterator iterator3 = iterator2;
                        while (true) {
                            if (!iterator3.hasNext()) break;
                            c_A6BD67 = (Rusherhack$115)iterator2.next();
                            try {
                                if (stringArray == null) {
                                    iterator3 = iterator2;
                                    c_3677EA.invoke89.add(c_A6BD67.field512());
                                    continue;
                                }
                                break block23;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElementImpl.a(matchException);
                            }
                        }
                        c_BAE75E.getFile().delete();
                    }
                    try {
                        try {
                            if (stringArray == null) break block24;
                            if (!Setting.string87()) break block25;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElementImpl.a(matchException);
                        }
                        bl = false;
                        break block26;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElementImpl.a(matchException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public static /* synthetic */ EnumSetting string85(ListHudElementImpl c_3677EA) {
        long l = e ^ 0x14932819B250L;
        return c_3677EA.colorMode;
    }

    private /* synthetic */ void lambda$onEntityAdd$20(class_1297 object) {
        block5: {
            long l = e ^ 0x59C490EB3509L;
            String[] stringArray = ListHudElementImpl.field419();
            ListHudElementImpl c_3677EA = object2;
            Object object2 = object;
            object = c_3677EA;
            try {
                boolean bl;
                try {
                    bl = ((ListHudElementImpl)object).field418((class_1297)object2);
                    if (stringArray == null && bl) {
                    }
                    break block5;
                }
                catch (MatchException matchException) {
                    throw ListHudElementImpl.a(matchException);
                }
                bl = ((ListHudElementImpl)object).field585.add((class_1297)object2);
            }
            catch (MatchException matchException) {
                throw ListHudElementImpl.a(matchException);
            }
        }
    }

    @Override
    public boolean shouldUpdateAlignment() {
        boolean bl;
        block10: {
            block11: {
                long l = e ^ 0x1CD85A3CCE45L;
                String[] stringArray = ListHudElementImpl.field419();
                try {
                    try {
                        try {
                            try {
                                bl = super.shouldUpdateAlignment();
                                if (stringArray != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElementImpl.a(matchException);
                            }
                            bl = this.isDragging();
                            if (stringArray != null) break block10;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElementImpl.a(matchException);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElementImpl.a(matchException);
                    }
                    return (3 >> 1) != 0;
                }
                catch (MatchException matchException) {
                    throw ListHudElementImpl.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.IfStatement
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    public Comparator getComparator() {
        long l = e ^ 0x3FDB2E98E24AL;
        return ((Rusherhack$193)((Object)this.field144.getValue())).comparator;
    }

    @Override
    public void onDisable() {
        long l = e ^ 0x6BC5C791BB17L;
        ListHudElementImpl c_3677EA = this;
        super.onDisable();
        c_3677EA.invoke15((3 & 5) != 0);
    }

    public static /* synthetic */ EnumSetting field423(ListHudElementImpl c_3677EA) {
        long l = e ^ 0x25910C4AD873L;
        return c_3677EA.colorMode;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void invoke15(boolean bl) {
        block4: {
            block5: {
                long l = e ^ 0x6BC0067B431AL;
                String[] stringArray = ListHudElementImpl.field419();
                boolean bl2 = bl;
                ListHudElementImpl c_3677EA = this;
                try {
                    try {
                        if (stringArray != null) break block4;
                        ListHudElementImpl c_3677EA2 = c_3677EA;
                        c_3677EA2.field503.clear();
                        c_3677EA2.f.clear();
                        c_3677EA2.invoke120.clear();
                        if (!bl2) break block5;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElementImpl.a(matchException);
                    }
                    ListHudElementImpl c_3677EA3 = c_3677EA;
                    c_3677EA3.string101.clear();
                    c_3677EA3.string101.addAll((Collection<class_1297>)WorldUtils.getEntities(c_3677EA::field418));
                    c_3677EA.members.clear();
                }
                catch (MatchException matchException) {
                    throw ListHudElementImpl.a(matchException);
                }
            }
            c_3677EA.invoke2 = 3 >> 1;
        }
    }

    public static /* synthetic */ ColorSetting field390(ListHudElementImpl c_3677EA) {
        long l = e ^ 0x61EE8F664CCBL;
        return c_3677EA.color;
    }

    @Override
    public void onEnable() {
        long l = e ^ 0x446939B2BE36L;
        ListHudElementImpl c_3677EA = this;
        c_3677EA.invoke15((2 ^ 3) != 0);
        super.onEnable();
    }

    public static void field382(String[] stringArray) {
        field323 = stringArray;
    }

    public static String[] field419() {
        return field323;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6CB4;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = o[n2].getBytes("ISO-8859-1");
            ListHudElementImpl.p[n2] = ListHudElementImpl.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElementImpl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F2;
        if (v[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = u[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])w.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListHudElementImpl.v[n2] = n3;
        }
        return v[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElementImpl.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (K[n3] != null) {
            return n3;
        }
        Object object = J[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 6;
            case 2 -> 40;
            case 3 -> 49;
            case 4 -> 21;
            case 5 -> 62;
            case 6 -> 28;
            case 7 -> 38;
            case 8 -> 0;
            case 9 -> 13;
            case 10 -> 17;
            case 11 -> 26;
            case 12 -> 20;
            case 13 -> 61;
            case 14 -> 39;
            case 15 -> 58;
            case 16 -> 46;
            case 17 -> 52;
            case 18 -> 9;
            case 19 -> 10;
            case 20 -> 29;
            case 21 -> 8;
            case 22 -> 18;
            case 23 -> 36;
            case 24 -> 53;
            case 25 -> 50;
            case 26 -> 23;
            case 27 -> 55;
            case 28 -> 59;
            case 29 -> 3;
            case 30 -> 54;
            case 31 -> 51;
            case 32 -> 43;
            case 33 -> 15;
            case 34 -> 5;
            case 35 -> 19;
            case 36 -> 4;
            case 37 -> 14;
            case 38 -> 45;
            case 39 -> 42;
            case 40 -> 32;
            case 41 -> 37;
            case 42 -> 25;
            case 43 -> 60;
            case 44 -> 22;
            case 45 -> 44;
            case 46 -> 12;
            case 47 -> 35;
            case 48 -> 31;
            case 49 -> 56;
            case 50 -> 41;
            case 51 -> 57;
            case 52 -> 7;
            case 53 -> 48;
            case 54 -> 16;
            case 55 -> 30;
            case 56 -> 27;
            case 57 -> 11;
            case 58 -> 47;
            case 59 -> 33;
            case 60 -> 2;
            case 61 -> 1;
            case 62 -> 34;
            default -> 24;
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
        ListHudElementImpl.K[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = J;
        J[0] = "~K\u001ej\u0003}bQ\u001c6\u0019irRW'\u001datW\rj\u0018eaUW\u049a";
        objectArray[1] = Boolean.TYPE;
        ListHudElementImpl.K[1] = "java/lang/Boolean";
        objectArray[2] = "(we\u0016N-6\u007f\u007fY1-'cv";
        objectArray[3] = "0<\\=/n4!\\,2nw.\u0013;5r-!\u001ef(i-;\\\u0001/sk\u0007\u0010\"$d-\u0005\u00138";
        objectArray[4] = Void.TYPE;
        ListHudElementImpl.K[4] = "java/lang/Void";
        objectArray[5] = "h\u00108=-Uv\u0018\"rKAq\u0019\u0003=s";
        objectArray[6] = "y>SIg\u000ee$Q\u0015}\u001au'\u001a\u0004y\u0012s\"@It\u000b\u007fbA\u0013|\u0017ebc\bg\u0017r\u0019@\u000ey\b";
        objectArray[7] = "F\u0010e\u001452X\u0018\u007f[W._\u0005";
        objectArray[8] = "\u0015\u0005c\u0016+Z\u000b\ryYcZ\u0011\u0007a\u001ejAQ4g\u0012aF\u001c\u0005a\u0012";
        objectArray[9] = "P\u001c\u007f\u007fa\u001cN\u0014e0\u0007\bI\u0015Z{;";
        objectArray[10] = "c6eBX\u000f}>\u007f\r5\u0015e;v@\u0002\u0013f9";
        objectArray[11] = "[\u0011\u0010s\r\u001aE\u0019\n<j\u001bT\u0002\u0007fL\u001d";
        objectArray[12] = "dr$O\u001c\u0018o}5\u0000}\u0016dv1Z";
        objectArray[13] = ":\u0013)\u0010Cg&\t+LYs6\n`]]{0\u000f:\u0010Pb<O([Pf \u0013+\u0010Yg1O\u0002WBf\u001d\u0014*{]w8\u0004 J";
        objectArray[14] = "\tS!\u0018Y_|s*\u0017H\u0010\u0001k9\u0010AYi";
        objectArray[15] = "~\u001eslahu\u0011b#\u0002e`\u001cmH7gq\u000fqd j";
        objectArray[16] = "/<Ng3//<Y;? 5wY%?52\u0006\u000b{gq";
        objectArray[17] = "C5\u0019j!=_/\u001b6;)O,P'?!I)\nj28Ei\u0018!2<Y5\u001bj;=Hi617\r@\"\u0013!=<";
        objectArray[18] = "Djw'&TXpu{<@Hs>j;SN6cl UBvw'\u0007D_lyg3";
        objectArray[19] = "\u0007-\u001ap~\u0000\u001b7\u0018,d\u0014\u000b4S=`\u001c\r1\tpe\u0018\u00183S\u010c";
        objectArray[20] = "\t\u0013;\f1\u0018\u0015\t9P+\f\u0005\nrA,\u001f\u0003O/G7\u0019\u000f\u000f;\f\u0006\u0003\u0013\f\u000fG7\u0019\u000f\u000f;";
        objectArray[21] = "(V`]3r4Lb\u0001)f$O)\u0010.u\"\nt\u00165s.J`]\u0003h(Hb\u0012/T\"Ps\u001a/`";
        objectArray[22] = "Z\f7\"E=Q\u0003&m)>_\u0001$\"\u0005";
        objectArray[23] = "/NIg&\u001b3TK;<\u000f#W\u0000*8\u0007%RZg5\u001e)\u0012], \u001a)RIg\u0017\u0001,S\\\u001a1\u001a4U@.";
        objectArray[24] = "v\"Qghw_\u001bM}j+E\u000f]~!:B\u001c[;|<Y\u001aW{hw~\u000bJaf7JU";
        objectArray[25] = "W->X\u000blK7<\u0004\u0011x[4w\u0015\u0015p]1-X\u0010tH3w\u0271";
        objectArray[26] = ". k\u007f\u001fB0(q0WB*\"iw^Yj\u0003rq]R%/NkAG((xl";
        objectArray[27] = "mk\"B\\\u0017qq \u001eF\u0003ark\u000fB\u000bgw1BO\u0012k7&\u0003@\u0004k~k&]\rlZ*\u0002H\u000bel7\rZ\u000bmw";
        objectArray[28] = "0F\u0012*H\u001b,\\\u0010vR\u000f<_[gU\u001c:\u001a\u0006aH\u0007>X\u001c~_@\u0016g\u0010vS\u000f3]\u000feX\u0002:";
        objectArray[29] = "SRV\nT1OHTVN%_K\u001fGI6Y\u000eBAR0UNV\nj-OTbAR0UNV";
        objectArray[30] = "|O\u0001/}L`U\u0003sgXpVHb`Kv\u0013\u0000dnMfO\u0003/F\u007fv\\\u0012t}\\PR\bgf^fO\u0007cc\\";
        objectArray[31] = ",\u0007^T=~\u0005>BN?\"\u001f*RMt3\u00189T\b)5\u0003?XH=~$.ER3>\u0010p";
        objectArray[32] = "S6\u001b\u001a^DX9\nU\"]W9\f\u0019\u001cM";
        objectArray[33] = "Z36\t\u0006~_|\u0006\u0001Dr";
        objectArray[34] = "\\\u0015\u0010U\t\u0006\\\u0015\u0007\t\u0005\tF^\u0007\u0017\u0005\u001cA/UI]V";
        objectArray[35] = "2B?J}v.X=\u0016gb>[v\u0007cj8^,Jns4\u001e>\u0001nw(B=Jll0]9\nk-<B?JFw8]\n\u0001if/U6\u0007j";
        objectArray[36] = "M\u0017h'N3F\u0018yh3+U\u001fp!";
        objectArray[37] = "|@'\u0010?5`Z%L%!pYn]!)v\\4\u0010$-c^n\u01b4";
        objectArray[38] = "8\u000b0W\\-$\u00112\u000bF94\u0012y\u001aB12\u0017#WO(>W%\u001c@<2\u000by+K63\u001c%:A6#\u001c/\r";
        objectArray[39] = "W\f:\u0002}'K\u00168^g3[\u0015sOc;]\u0010)\u0002n\"QP(Xf>KP/Ih;K\n/U!\u001bL\u001b0~j5Q\r)^v";
        objectArray[40] = "F\u0019Q,yUp<Q,n\t|3Kgn\u0017|&L\u0016<L$g\u0004";
        objectArray[41] = "\u000etN\u00135\u001a\u0010|T\\}\u001a\nvL\u001bt\u0001JVW\u001ch\u001a\tpJ";
        objectArray[42] = "\u001e+\u007fPEQ\u00021}\f_E\u001226\u001d[M\u00147lPVT\u0018w{\u0011YB\u0018>6=XJ\u00170\u007f\u000bEE\u00050w\u0010";
        objectArray[43] = "\u0018U`U\u00107\u0004Ob\t\n#\u0014L)\u0018\u000e+\u0012IsU\u000b/\u0007K)\u02fb";
        objectArray[44] = "J\u0003 J\u001b}V\u0019\"\u0016\u0001iF\u001ai\u0007\u0005a@\u001f3J\u0000eU\u001di\u045b";
        objectArray[45] = "D\u0006;`\r>X\u001c9<\u0017*H\u001fr-\u0013\"N\u001a(`\u0016&[\u0018r\u0130";
        objectArray[46] = Integer.TYPE;
        ListHudElementImpl.K[46] = "java/lang/Integer";
        objectArray[47] = "Vko~Y~Jqm\"CjZr&3Gb\\w|~BfIu&\u0515";
        objectArray[48] = "~\u0014\fT|\u0014~\u0014\u001b\bp\u001bd_\u001b\u0016p\u000ec.IO%O";
        objectArray[49] = "\u00131dhR\u0002\u00131s4^\r\tzs*^\u0018\u000e\u000b!q\u0006R";
        objectArray[50] = "-\rrm;.-\re17!7Fe/74077tou";
        objectArray[51] = "R#\t>9;R#\u001eb54Hh\u001e|5!O\u0019L#dk";
        objectArray[52] = "\u001ab2!\u000e\"\u0006x0}\u00146\u0016{{l\u0010>\u0010~!!\u001d'\u001c>0y\u00199\u0001c{x\u0013%\u0019t{J\n2\u001bd\u0010a\b>\u0001i";
        objectArray[53] = "h`\u0000;\nYtz\u0002g\u0010MdyIv\u0014Eb|\u0013;\u0019\\n<5`\u000bDb`/t\u001bGFB.";
        objectArray[54] = "g\u0010T\u0014\"t{\nVH8`k\t\u001dY<hm\fG\u00141qaL@C#um\u000f\u001ds\u0018tl/RT1fm\u0010";
        objectArray[55] = "LP?]\u0003A9p4R\u0012\u000eDh'U\u001bG,";
        objectArray[56] = "\\\u000fpB\u0012TB\u0007j\r\u007fN[\u001egQ]UY\u001c";
        objectArray[57] = "Vd4LM\u000e\f{v\"\u00b1c\u0017$w^N\u0006\u0019j7";
        objectArray[58] = "F#\n\bSRE$_^1^Fu;\u001a[lGe\u001c\u0006WXQ\u0019\u0004\u0019[[Sc\u0005\u001bI\b*\"\u000b_Q\rSi\u001f\u0018\b7";
        objectArray[59] = "z\u001c ,my9\u001b?{R+$\u0010+lR{+E\",+0?\u0002{\u0016";
        objectArray[60] = "\u0016M2-isVHzpdH@\u00187\u000bd$j\u001c-\"v%Uurr`(\u001e\u0018)6&-]u";
        objectArray[61] = "\bB\f\u001a\u0011K\u0016B\u0007\u001a}y$2ai9g?/=HL\u0017Z\u001fPVL\u001cZ";
        objectArray[62] = "}=R\u0000J`c=Y\u0000&GUE(}bLJPcR\u0017</`\u000eL\u00177/";
        objectArray[63] = ",\u001b\u0004*Z;~@\u000bb+..\u0002swS5*7^wL*.\u0012:c\u0014l?A_mZ,C\u0011_-\u0012$-C\u0004\"ZU";
        objectArray[64] = "\u001feA_b\u0010I\u007fAUY\u0014@tV\u001eYDO!_^ \u000f[f\u0006d";
        objectArray[65] = "\u0005+.\u0014i:_4lz\u000fWZn5\u0013'fY/9D";
        objectArray[66] = "HA\n<$&FPW7G%HSn&<?ONT&;/%NV,-aYD@>-^HA\n<$&FPW7G";
        objectArray[67] = "{;\u0014-\u001a\u0000qi\u001fw*\u0012r6K\"C\u001eK8K2Gxen\u00163\u0015\u001dk VO";
        objectArray[68] = "^\u0010}\u0013WJ^\u0005!\u0014'J\n\u0012~\u000eJ0W\u0014 \u000e\u0016W\u0003\u001d)\u0001'@XNeOBN\u0016\u000e\u0019";
        objectArray[69] = "N8D&X%O6A&?.G;N%C9P\u000fB\"C5L;T^[*@8V$Z(Rk/eTlJnV.@+\u0013T";
        objectArray[70] = "\b\u0007?p#\fR\u0018}\u001e\u00e2aWB$wmPT\u0003( ";
        objectArray[71] = "Y\u0002\u0005b\u001f7\u0003\u001dG\fJZ\u0001\f\u0018`L4WM\u000f|#3\u0019\u001a\u0013cMeX\r\u000f\f";
        objectArray[72] = "+>\u0012\u0014~I%/O\u001f\u001dV \u001bH\u0006{^+PM\u000et\t%2SSo@F=FUfR>3W\bm1";
        objectArray[73] = "&4[\u0000OA84P\u0000#p\u0003_%s\u007fwJi[\u000f\u001d@'w[\u0004\u001d";
        objectArray[74] = "Z\r'oGhD\r,o+hOA\u007f5P\u0005\u0006_//\u001abRV& +u\t\u0005jnN{GE\u0016";
        objectArray[75] = "M][MK>^\u0002QO(1I\u0007A[I<Ua\rQ\u0011$\u001f\u0006YX\u0018+.\u0011\u0002\u000bTeK\u001fLK(";
        objectArray[76] = "#\"O\u001b\u0015vrx@Vk~3A\u0018D\u0004{%q\u007f[T&4\"\u001aU\u001afH";
        objectArray[77] = "\u001fu)\u0014b?Ejkz0R\u0015v-Ae=Cl-K";
        objectArray[78] = "\u0006l[qr\u0011\\s\u0019\u001f\u03e6|T/G`-\u0018GpMb";
        objectArray[79] = ":Kq\u0003?90\u0019zY\u000f?=E7\fH/TQuXs~1_;\u0018\u000f/>\u001a(Qw%l\u0011ra";
        objectArray[80] = "|hu=K\u0001&w7S\u01e7l#-n:\u0005] lbm";
        objectArray[81] = "]6x\u00170>\u0007):y\u051eSU.f\u001a|)U;:\u001d";
        objectArray[82] = "Df;6 4\u001eyyX\u04caY\u001b# 1nh\u0018b,f";
        objectArray[83] = "r\u001bz3O6w\f:10z\u0015\u00040u\f*i\u001d~pZVmL=tL*t\u00028\"0";
        objectArray[84] = "C.Ky9a\u00191\t\u0017\u03fa\fKkTht0\u0015;\u000f,`\f";
        objectArray[85] = "*\u000bU\u001az\u0010*\u001e\t\u001d\n\u0003\u007f\u00001IiSm]V\u001d`ZblAF3\u0016,\tO\bsj";
        objectArray[86] = "A\u0004\u0010b*X\u001b\u001bR\f\u024f5\u001a\u0001\u0018`lUH\u0010\u00054\u0016\u000e\u001bC\n6oE\u000f\u0004S\f";
        objectArray[87] = "\u000bw\"Xw\t]m\"RL\u001eMw\\S/_N:;\u0007&VA\u000bl\u0000u\u0018\u0001l8\t|\u00170;?Z2WWo6S=f";
        objectArray[88] = "*eF=\u0006<pz\u0004S\u0109Q{dDbX7f`Y8";
        objectArray[89] = "\u001183\u0017gEK'qy\u03c6(N}(\u0010)\u0019M<$G";
        objectArray[90] = "F+'\u00025CGva\u001ePO\u00170\u0015\u0014,A\u0006-5\tP\u001dE<)\u001f`\u0019Ct9r";
        objectArray[91] = "#\u0006I\u0016f\"y\u0019\u000bx\u014bObF\n\u0004e*l\bJxa$*\u0019\t\u0001*0m@3";
        objectArray[92] = "\u0004MF\"8\u001a\u001bSNg\u0000\u001e\u0013W~`m\u0014\u0005+G,=M\u0002W^b8\u001b~QFb0\u0000\u0002@_%>q";
        objectArray[93] = "_p3pEp\u0005oq\u001e\u00bf\u001d\u00005(w\u000b,\u0003t$ ";
        objectArray[94] = "\u001ed>\tE!\u001bm4Yt'Les9D\"\u0018k>^\u0010+\u0011d\u000f";
        objectArray[95] = "-jR\u0003zMwu\u0010m\u038f %/M\u00127\u001c{\u007f\u0016V# '~\u0010\r|YljWTF";
        objectArray[96] = "zF); IgB4aBA\u001aR+x.Uz\u0000:ez/j\u0007hv}JdI(\n";
        objectArray[97] = "+\u0017\u0013\u0017;T)P\u0013\u0016X\f4\u0015\u0017\u001e4>cXJAdi)VN\u0005g\f'\u0018\u000ey";
        objectArray[98] = "%u\u001abkO |\u00102ZOs\u007fm?*S\u001at\u0014k&\u0010\u007fzZ+Z";
        objectArray[99] = ">?l1o\u0013:9$!\u0002Hgmu:\u0002\u0018h8|z{S|\u007f%@";
        objectArray[100] = "\fW?w\u0015uQ\u0015h:yu\u0004L;:\u0014\u0019\u0019\u0017o:F|\u0017Y/F";
        objectArray[101] = "\u0011\u007f\u001cM\u000eR\u0002 \u0016Om_\u001e/z\u0002\u000e\u000f\fr\u001dV\u0007\u0006\u0003C\n\rTJM&\u0004C\u00146";
        objectArray[102] = "zE_qrw Z\u001d\u001f\u0146\u001a%\u0000Dv<+&AH!";
        objectArray[103] = "\u0003\tp\u0017\u000b)\u0006I.R3(\u0005^w\u0001dz^\u000f.R3!^PiU\\$\u001e\u000e,";
        objectArray[104] = "\u001e}\u0013A\n&\u0003y\u000e\u001bh\u0490~sTI\u0014\u007f\u001b}\u001a\th \u0000{Z\u0012\u000e=\u0004f\u0000p";
        objectArray[105] = "AQQ\\a'EW\u0019L\f~\u0010\u0002!\u001do.\u0002_FIf'\rnQ\u00125kC\u000b_\\u\u0017";
        objectArray[106] = "\u0004|\t12)\u0006 \u0011;P?V!:54V\u0005)\u001f`7*H$\u001d!P&\u0005t\u000fn5(K4s";
        objectArray[107] = "{0\u0019\u001aW%87\u0006Mhd<-{_S{xn\u0019G\u0014&>QKCQbp6\u001fJXmAa\u0018\u0019\u0016-&5\u0011\u0010\u0019\u001c";
        objectArray[108] = "w\u001d]\u001a&$&GRWX6q^!G#&fC\u0015V9*z\"\u0015\u001aeq`^\fT`'\u001c\u0019\u0006\u00128weR\u0012UaM";
        objectArray[109] = "z(\u0015t\u0019Zxt\r~{N t\u0006n{\u001e/!\u000f.\u0002U;fV\u0014";
        objectArray[110] = "qe\"#[)n\u007fv4;\u04b9\u000fxq>A/`}1`\u0004\u0017";
        objectArray[111] = "uY\u000e((6|]\\.P!u\u001f_0+L<\u0001\u000f*a+h\b\u0006%P<3[Jk52}\u001b6";
        objectArray[112] = "eO\u000ee'8xK\u0013?E\u03ba\u0005AIm9a`O\u0007-E.:\b\nk  tHv4;&4S\u0010)?;n1";
        objectArray[113] = "V.\u007fxK7\f1=\u0016\u045bZY`\u007fv\u0015%[<g|";
        objectArray[114] = "\u0017;*^F2M$h0\u01f2_K*jK\u0019'E;7@";
        objectArray[115] = "]J8D\u0004^CJ3DhTK\u0017h\u001c\u0001W1\u00042\u001dQ\fS\u001cu@\u00173";
        objectArray[116] = "Lx\\O\u0005~O\u007f\t\u0019gtM>hI\u0003fMB\u0006C^e\u0011%RJWj ";
        objectArray[117] = "\u001e\u000bg(3\u001aD\u0014%F\u0192w@\u0011#\u007f~\u0019\u0012J,7";
        objectArray[118] = "Z*\tVDk_.Y_(bCqKSR`XsI:\u00112\u001f+\b]MiTf\n";
        objectArray[119] = "5Or{U.d\u0015}6+&%<8\"D(?\u0016-K[xg\f}.U6'p";
        objectArray[120] = "Mby\n`sEaq]\u0011f\u0011b#Wkx|:vJ`nL>p\u0002p";
        objectArray[121] = ";MJ$<~&IW~^\u01f7[RT~4''XBl4\u0018;MJ$<~&IW~^";
        objectArray[122] = "\u001b\u000f@L/FA\u0010\u0002\"\u03d9+DJ[Ka\u001aG\u000bW\u001c";
        objectArray[123] = "J\u001d<}f=\u0012\u001agi\u001a5E\u0018n\u0018x/\u0017\ned%6TI\u0002#qwHK{he0\u0011q";
        objectArray[124] = "\u001f ]\u00012QE?\u001fo\u00ec<McA\u0010mX^<K\u0012";
        objectArray[125] = "K\u001f%PbDO\u0019m@\u000f\u0015\nM/Hs\u0013\f jP>DG@oY4\u0014v";
        objectArray[126] = "'HE>E;:LXd'\u04aaGF\u00026[b\"HLv'=9N\fmA =SV\u000f";
        objectArray[127] = " 7?uKa#0j#)\u01e0L}j#U;)s$c)?'55 Pt3rl\u001a";
        objectArray[128] = ":LCcp\f`S\u0001\r\u049daf]\u0003v/\u0019hL^}";
        objectArray[129] = "\u0010O\u0016\u001b%t\u0019KD\u001d]D-=e$\u0019O2(.\u001ef6\u0015\fT\u0017bd\u0013";
        objectArray[130] = "\u0016`23@QDq/g:T\u0011f 8VfA$zo:NG}y`XV\u0000 ?_";
        objectArray[131] = "e]f2\b\u0007xY{hj\u04df\u0005S!:\u0016^`]ozj\u0001{[/a\f\u001c\u007fFu\u0003";
        objectArray[132] = "u\u0014\u0006{M?u\u0001Z|=$7>\u0007`A4L\u0003]!Az)\r\u0013a=";
        objectArray[133] = "Paa\u0000inSf4V\u000b\u03d0<+4Vw4Y%z\u0016\u000b";
        objectArray[134] = "t(B:Fw)j\u0015w*va6PwQ\u001bah\u0012w\u0015~o&R\u000b";
        objectArray[135] = "$\u0016;,\u001a\u007f%K}0\u007fsu\r\t:\u0003}d\u0010)'\u007f\"$\u0013?=\u001bez\u001a/\\B#h\u0000)lF% \u0010D";
        objectArray[136] = "\u000bB!\u001aS+]X!\u0010h+]B_\u0011\u000b}N\u000f8E\u0002tA>oBQ:\u0001Y;KX50";
        objectArray[137] = "\u001f/p(\u007f@\u001f:,/\u000fBA,pK?Y\u001f6%,kP\u00169\u0014";
        objectArray[138] = "&XP\u0012\u000b\u0006#\u0018\u000eW3\u0007 \u000fW\u0004dU{^\u000eV3\u000e{\u0001IP\\\u000b;_\f";
        objectArray[139] = ")\u0006!'\u0007\u001bs\u0019cI\u0429v{E=6X\u0012h\u001a74";
        objectArray[140] = "\u0003/@!PS\n+\u0012'(`>Px$\u0013\u0011\u0006l\u0002-\u0017C\u0000";
        objectArray[141] = "p\t\u0002\r\u000b9cV\b\u000fh&~I:\u0013\u0013<yT\u0000\u0013\u0014,\u0013T\u0002\u0019\u0002bo^\u0014\u000b\u0002]p\t\u0002\r\u000b9cV\b\u000fh";
        objectArray[142] = "k[Hh@*1D\n\u0006\u0381G0^@j\u0006'bO]>|7e\u001dN9\u00199+]2";
        objectArray[143] = ";\u0003v`\u0001zi\u0012k4{\u007f<\u0005dk\u0017MlI:0{}k\u001a~4\u0014x+D;\f";
        objectArray[144] = "\u007f\u0005=L68`\u0006\"M]%\u0006\u001dq\nauz\u0004?\u000f7\t~U|\u000b!ug\u001by]]";
        objectArray[145] = "L]#Y\u0010)\u0016Ba7\u0242D\u0013\u00188^^u\u0010Y4\t";
        objectArray[146] = "\u0007\u0014\\3QRS\u0011]!\u000e,QAO\u0007XP_PBJTVL@I*\u0006GQ\u00143";
        objectArray[147] = "5\nw<Z\u0004<\u000e%:\"!\fp\u0013\rf?\u0017mO9\u0019F0I50\u001d\u00146";
        objectArray[148] = "bC\u000b~\u000fc0\u0018\u00046~v`Zk&\u0005lgGQ&\u0002|\rGS,\u00142qME>\u0014\rbC\u000b~\u000fc0\u0018\u00046~";
        objectArray[149] = "NW\"g<zSS?=^\u03aa.L;?f\u007fLRf$/\u001cNW\"g<zSS?=^";
        objectArray[150] = "V{\u0002ak0\fd@\u000f\u04c8]\\x\u00064l2\nb\u0006>";
        objectArray[151] = "@<QC#4D:\u0019SNe\u0006NDJ2u}s\u001e\u000b2;\u0018}PKN";
        objectArray[152] = "/n8:PC,/4m\"\t,(\u00072Y\u0013+5=2^\u0003A5?8HM=?)*Hr/n8:PC,/4m\"";
        objectArray[153] = "96G$p3*iM&\u00130<AA2u87\nZ6l'?r_jn3Zi\u001d=l4>zB7nW";
        objectArray[154] = "\u00133\"ZXh\u001b0*\r)sE2u\u0010l\u007fN;\u0012\u0007G\"Y5j\tV\u007fR";
        objectArray[155] = "2p|Im%70\"\fU$4'{_\u0002vov!\u000bU-o)e\u000b:(/w ";
        objectArray[156] = "dS.Q\u0011m?\u0017hTR\u0000<\u0011\u000bQMe0!0UGz\u0006\u001b1ZMl]\u001ah\b\\?8\u0014&H ";
        objectArray[157] = "R$UznZ@`\u0000~\u0015\u052d-c\u0006cdU\u001dg\u0000+t";
        objectArray[158] = "\u0003?7(S\t\u001co7sj\u001d\u001e\"n+\u0006/Mo>wj\t\u00194o+T\u0007C&uL";
        objectArray[159] = "z\u007f)n^, `k\u0000\u01ccA(<5\u007f\u0001%;c?}";
        objectArray[160] = "vz^\u0019\u001czx L\u0003{!jlT\u001f\u0017\u00138!\fI{5}.M\u001bBy=w_x";
        objectArray[161] = "m\u0001<oZ\u0010\u007fX'/$E|\u0019\u0018~@G\u0011\u0000)v\u0015F}]k!X*";
        objectArray[162] = "psIwJ\u007fxpA ;d&r\u001e=;`$(@6U2\u007f'\b";
        objectArray[163] = "S3\u000e,*S\t,LB\u04e2>X-\u0016x)\u0007\u001b*\t/";
        objectArray[164] = "9\u0000Mh&By\u0005\u00055+y{STc:\u0004dU4k7\u00108[Vuj\u000bq8\u000fen\u0019:ADq)@\u0000";
        objectArray[165] = "\u0005@\u0002O\u000fj__@!\u00cf\u0007YQBZP\u007fW@\u001fQ";
        objectArray[166] = "\fp\u0000Eaj\fp\u0017\b\u001f\u0257q}ZEndAy\\\r~\t";
        objectArray[167] = "]^c!\u0018&^\u001fovjpU/b!\fx^dg)\u0003/P\u0006yt\u0018f3\n8)\u0003e\u0002\ty%T\u0017";
        objectArray[168] = "\u0001|;0\u001ct\u0004xk9pR2\u0012@\u00177Y%\u000bY\u001c1]6\u0006\u0001\"N,\u0013.c'J|\u001a";
        objectArray[169] = "YKE\u0003\u0010}DOXYr\u03df9E\u0002\u000b\u000e$\\KLKrk\u0006\fA\r\u0017eHL=BM\"E\nXL\u0003b9E\u0002\u000b\u000e$\\KLKrk\u0006\fA\r\u0017eHL=R\fc\bW[O\b~R5";
        Object[] objectArray2 = objectArray;
        objectArray[170] = "My@M;\u001b\u0017f\u0002#\u03fav\u0012<[JuG\u0011}W\u001d";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElementImpl.S(l, l2);
            object = J[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElementImpl.J[n] = clazz = Class.forName(K[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ListHudElementImpl.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElementImpl.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ListHudElementImpl.S(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            String string = K[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementImpl.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementImpl.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementImpl.w(clazz3, string2, clazz2)) != null) {
                    ListHudElementImpl.J[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementImpl.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementImpl.J[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementImpl.T(869048281413682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElementImpl.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElementImpl.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ListHudElementImpl.S(l, l2);
        Object object = J[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = K[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElementImpl.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementImpl.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementImpl.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementImpl.J[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementImpl.T(869048281413682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementImpl.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementImpl.J[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementImpl.T(869048281413682L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'U' || c == '\u00d9' || c == '\u00e4') {
                field = ListHudElementImpl.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElementImpl.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementImpl.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElementImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementImpl.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T put(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
    static <T> T q(Object... args) { return null; }
}

