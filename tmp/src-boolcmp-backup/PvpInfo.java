/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1676;
import net.minecraft.class_1684;
import net.minecraft.class_1844;
import net.minecraft.class_418;
import net.minecraft.class_746;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class PvpInfo
extends ToggleableModule {
    private final BooleanSetting field313;
    private boolean field622;
    private final BooleanSetting field162;
    private final BooleanSetting field246;
    private final BooleanSetting field389;
    private final BooleanSetting field464;
    private final BooleanSetting field598;
    private final BooleanSetting field299;
    private final BooleanSetting field379;
    private final Queue<Pair<class_1657, class_1676>> field585;
    private final BooleanSetting field270;
    private final BooleanSetting a;
    private final BooleanSetting field430;
    private final BooleanSetting field395;
    private final Set<class_1657> field502;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    @Subscribe
    private void field94(EventEntity$Add eventEntity$Add) {
        block50: {
            class_1297 class_12972;
            Object object;
            PvpInfo module_F7EF0F;
            Object object2;
            CallSite callSite;
            long l;
            block44: {
                block45: {
                    block53: {
                        PvpInfo module_F7EF0F2;
                        block48: {
                            CallSite callSite2;
                            block46: {
                                l = b ^ 0x68539E6F6443L;
                                callSite = PvpInfo.e("b", (long)681276519269674646L, (long)l);
                                module_F7EF0F = object2;
                                try {
                                    try {
                                        try {
                                            object = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)module_F7EF0F, (long)683606064770142769L, (long)l), (long)668319099112309291L, (long)l))), (long)682049282127403788L, (long)l);
                                            if (callSite != null) break block44;
                                            if (object == false) break block45;
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                        }
                                        object = PvpInfo.e("\u00d2", (Object)PvpInfo.e("$", (long)670923822069977846L, (long)l), (long)669026380833529269L, (long)l) instanceof class_418;
                                        if (callSite != null) break block44;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                    }
                                    if (object != false) break block45;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                }
                                object2 = PvpInfo.e("\u00cf", (Object)eventEntity$Add, (long)669516488848741932L, (long)l);
                                try {
                                    object = object2 instanceof class_1657;
                                    if (callSite != null) break block44;
                                    if (object == false) break block45;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                }
                                class_12972 = (class_1657)object2;
                                try {
                                    try {
                                        block47: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object = class_12972 instanceof class_746;
                                                                        if (callSite != null) break block44;
                                                                        if (object != false) break block45;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                                    }
                                                                    object = class_12972 instanceof Rusherhack$130;
                                                                    if (callSite != null) break block44;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                                }
                                                                if (object != false) break block45;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                            }
                                                            callSite2 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)module_F7EF0F, (long)667359601623045292L, (long)l), (long)668319099112309291L, (long)l))), (long)682049282127403788L, (long)l);
                                                            if (callSite != null) break block46;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                        }
                                                        if (callSite2 == false) break block47;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                    }
                                                    object = PvpInfo.e("\u00cf", (Object)RusherHackAPI.getRelationManager(), (Object)class_12972, (long)667536162250478342L, (long)l);
                                                    if (callSite != null) break block44;
                                                }
                                                catch (MatchException matchException) {
                                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                                }
                                                if (object != false) break block45;
                                            }
                                            catch (MatchException matchException) {
                                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                            }
                                        }
                                        module_F7EF0F2 = module_F7EF0F;
                                        if (callSite != null) break block48;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                    }
                                    callSite2 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)module_F7EF0F2, (long)666716097615976361L, (long)l), (long)668319099112309291L, (long)l))), (long)682049282127403788L, (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                }
                            }
                            if (callSite2 == false) break block53;
                            module_F7EF0F2 = module_F7EF0F;
                        }
                        PvpInfo.e("\u00f1", (Object)module_F7EF0F2, (3 & 5) != 0, (long)668612076314602191L, (long)l);
                    }
                    object2 = (String)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00cf", (Object)class_12972, (long)683720416577674812L, (long)l), (long)669372371574588210L, (long)l)) + (String)((Object)" just entered visual range");
                    module_F7EF0F.sendNotification(PvpInfo.e("$", (long)666582135721449992L, (long)l), object2, PvpInfo.e("\u00cf", (Object)class_12972, (long)681500167958292425L, (long)l));
                }
                object = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)module_F7EF0F, (long)683035274266502695L, (long)l), (long)668319099112309291L, (long)l))), (long)682049282127403788L, (long)l);
            }
            if (object != false) {
                CallSite callSite3;
                block52: {
                    Object object3;
                    block51: {
                        Object object4;
                        block49: {
                            object4 = object2 = PvpInfo.e("\u00cf", (Object)eventEntity$Add, (long)669516488848741932L, (long)l);
                            try {
                                try {
                                    if (callSite != null) break block49;
                                    if (!(object4 instanceof class_1684)) break block50;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                                }
                                object4 = object2;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                            }
                        }
                        class_12972 = (class_1684)object4;
                        object3 = object2 = PvpInfo.e("b", (Object)class_12972, (long)682501876214258874L, (long)l);
                        try {
                            if (callSite != null) break block51;
                            if (object3 == null) break block50;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                        }
                        object3 = object2;
                    }
                    try {
                        try {
                            callSite3 = PvpInfo.e("\u00cf", (Object)object3, (Object)PvpInfo.e("\u00d2", (Object)PvpInfo.e("$", (long)670923822069977846L, (long)l), (long)669631679172472298L, (long)l), (long)669883444792405861L, (long)l);
                            if (callSite != null) break block52;
                            if (callSite3 != false) break block50;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                        }
                        reference tmp0 = PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00cf", (Object)object2, (long)681222913555035516L, (long)l), (Object)PvpInfo.e("\u00cf", (Object)class_12972, (long)666638245742570748L, (long)l), (long)680521756852476906L, (long)l) - 2.0;
                        callSite3 = tmp0 == 0 ? 0 : (tmp0 < 0 ? -1 : 1);
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                    }
                }
                try {
                    try {
                        if (callSite != null || callSite3 >= 0) break block50;
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                    }
                    callSite3 = PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)module_F7EF0F, (long)669467253571222756L, (long)l), new Pair<Object, class_1684>(object2, (class_1684)class_12972), (long)683199101847268524L, (long)l);
                }
                catch (MatchException matchException) {
                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)669808240824667786L, (long)l);
                }
            }
        }
    }

    @Subscribe
    private void invoke32(EventEntity$Remove object) {
        block23: {
            CallSite callSite;
            long l;
            block28: {
                Object object2;
                block27: {
                    CallSite callSite2;
                    block26: {
                        block25: {
                            CallSite callSite3;
                            Object object3;
                            block24: {
                                Object object4;
                                block22: {
                                    l = b ^ 0x192A211E7183L;
                                    callSite2 = PvpInfo.e("b", (long)2068295840301267798L, (long)l);
                                    PvpInfo module_F7EF0F = object3;
                                    object3 = object;
                                    object = module_F7EF0F;
                                    try {
                                        try {
                                            object4 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)object, (long)2070768942264895473L, (long)l), (long)2055376286494480363L, (long)l))), (long)2069211944483720908L, (long)l);
                                            if (callSite2 != null) break block22;
                                            if (object4 == false) break block23;
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                                        }
                                        object4 = PvpInfo.e("\u00d2", (Object)PvpInfo.e("$", (long)2058119538719131446L, (long)l), (long)2056080745507817589L, (long)l) instanceof class_418;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                                    }
                                }
                                if (object4 != false) break block23;
                                callSite3 = callSite = PvpInfo.e("\u00cf", (Object)object3, (long)2056712137189458924L, (long)l);
                                try {
                                    try {
                                        if (callSite2 != null) break block24;
                                        if (!(callSite3 instanceof class_1657)) break block23;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                                    }
                                    callSite3 = callSite;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                                }
                            }
                            object3 = (class_1657)((Object)callSite3);
                            try {
                                try {
                                    object2 = object3 instanceof class_746;
                                    if (callSite2 != null) break block25;
                                    if (object2) break block23;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                                }
                                object2 = object3 instanceof Rusherhack$130;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                            }
                        }
                        try {
                            try {
                                if (callSite2 != null) break block26;
                                if (object2) break block23;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                            }
                            object2 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)object, (long)2054346750268866924L, (long)l), (long)2055376286494480363L, (long)l))), (long)2069211944483720908L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                        }
                    }
                    try {
                        try {
                            if (callSite2 != null) break block27;
                            if (!object2) break block28;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                        }
                        object2 = PvpInfo.e("\u00cf", (Object)RusherHackAPI.getRelationManager(), (Object)object3, (long)2054734224092284614L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)2056969043680353098L, (long)l);
                    }
                }
                if (object2) break block23;
            }
            callSite = (String)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00cf", (Object)object3, (long)2070918473247771644L, (long)l), (long)2056570364260718322L, (long)l)) + (String)((Object)" just left visual range");
            object.sendNotification(PvpInfo.e("$", (long)2056165035139753326L, (long)l), callSite, PvpInfo.e("\u00cf", (Object)object3, (long)2068662629357122057L, (long)l));
        }
    }

    @Subscribe
    private void string159(EventImpl12 c_F85F1A) {
        block28: {
            Object object;
            class_9331<class_1844> class_93312;
            Iterator<class_1293> iterator;
            PvpInfo module_F7EF0F;
            int[] nArray;
            long l;
            block26: {
                block27: {
                    EventImpl12 c_F85F1A2;
                    block25: {
                        block29: {
                            block23: {
                                boolean bl;
                                block24: {
                                    block22: {
                                        l = b ^ 0x6DE71F524E7FL;
                                        nArray = AutoTotem.field156();
                                        module_F7EF0F = iterator2;
                                        try {
                                            try {
                                                bl = (Boolean)module_F7EF0F.field464.getValue();
                                                if (nArray != null) break block22;
                                                if (bl) {
                                                }
                                                break block23;
                                            }
                                            catch (MatchException matchException) {
                                                throw PvpInfo.a(matchException);
                                            }
                                            bl = (Boolean)module_F7EF0F.field313.getValue();
                                        }
                                        catch (MatchException matchException) {
                                            throw PvpInfo.a(matchException);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (nArray != null) break block24;
                                                if (!bl) break block23;
                                            }
                                            catch (MatchException matchException) {
                                                throw PvpInfo.a(matchException);
                                            }
                                            c_F85F1A2 = c_F85F1A;
                                            if (nArray == null) {
                                            }
                                            break block25;
                                        }
                                        catch (MatchException matchException) {
                                            throw PvpInfo.a(matchException);
                                        }
                                        bl = c_F85F1A2.field409().equals(Globals.mc.field_1724);
                                    }
                                    catch (MatchException matchException) {
                                        throw PvpInfo.a(matchException);
                                    }
                                }
                                if (!bl) break block29;
                            }
                            return;
                        }
                        c_F85F1A2 = c_F85F1A;
                    }
                    iterator = iterator2 = c_F85F1A2.L();
                    try {
                        try {
                            class_93312 = class_9334.field_49651;
                            if (nArray != null) break block26;
                            if (iterator.method_57826(class_93312)) break block27;
                        }
                        catch (MatchException matchException) {
                            throw PvpInfo.a(matchException);
                        }
                        return;
                    }
                    catch (MatchException matchException) {
                        throw PvpInfo.a(matchException);
                    }
                }
                iterator = iterator2;
                class_93312 = class_9334.field_49651;
            }
            Iterator<class_1293> iterator2 = iterator.method_58694(class_93312).method_57397().iterator();
            block14: while (true) {
                if (!iterator2.hasNext()) break block28;
                object = iterator2.next();
                do {
                    if (((class_1293)object).method_5579() != class_1294.field_5910) continue block14;
                    object = module_F7EF0F;
                } while (nArray != null);
                break;
            }
            long unused0 = 0x3517F5353BC675E4L ^ l;
            ((Module)object).sendNotification(NotificationType.WARNING, (String)((Object)((NotificationType)((Object)(c_F85F1A.field409().method_5476().getString() + " just drank a strength potion!")))));
            return;
        }
    }

    public PvpInfo() {
        super("PvpInfo", "Sends you messages with info relating to pvp", ModuleCategory.COMBAT);
        long l = b ^ 0x3B46EA02DE15L;
        long unused0 = 0x36FB71DE4CFCF2FBL ^ l;
        long unused1 = 0x5F7AB9576341F46CL ^ l;
        PvpInfo module_F7EF0F = this;
        long unused2 = 0x68616F6617C0143BL ^ l;
        this.field464 = new BooleanSetting("Potions", (4 ^ 5) != 0);
        PvpInfo module_F7EF0F2 = this;
        long unused3 = 0x363A401E01F34A01L ^ l;
        module_F7EF0F.field313 = new BooleanSetting("StrengthDetect", 5 >> 2);
        PvpInfo module_F7EF0F3 = this;
        long unused4 = 0x5CEED67EFDED0598L ^ l;
        this.field598 = new BooleanSetting("SelfRunOut", 3 >> 2);
        PvpInfo module_F7EF0F4 = this;
        long unused5 = 0x1C12DEFBAC78DEEDL ^ l;
        this.field299 = new BooleanSetting("Strength", (3 & 5) != 0);
        PvpInfo module_F7EF0F5 = this;
        long unused6 = 0x102872654257C71BL ^ l;
        this.field389 = new BooleanSetting("Absorption", 3 >> 1);
        PvpInfo module_F7EF0F6 = this;
        long unused7 = 0x564DC51F53581D4EL ^ l;
        this.field162 = new BooleanSetting("Pearls", (4 ^ 5) != 0);
        PvpInfo module_F7EF0F7 = this;
        long unused8 = 0x27B59C5131397E8DL ^ l;
        this.field246 = new BooleanSetting("VisualRange", (3 & 4) != 0);
        PvpInfo module_F7EF0F8 = this;
        long unused9 = 0x7376F332F82E1963L ^ l;
        this.field270 = new BooleanSetting("Sound", (2 & 5) != 0);
        PvpInfo module_F7EF0F9 = this;
        long unused10 = 0x99A3B564FEB1394L ^ l;
        this.field379 = new BooleanSetting("IgnoreFriends", 5 >> 3);
        PvpInfo module_F7EF0F10 = this;
        long unused11 = 0x79A16EBF1AB20A68L ^ l;
        this.a = new BooleanSetting("TotemPops", 3 >> 1);
        PvpInfo module_F7EF0F11 = this;
        long unused12 = 0x68733945B93A9932L ^ l;
        this.field395 = new BooleanSetting("SelfPops", 3 >> 1);
        PvpInfo module_F7EF0F12 = this;
        long unused13 = 0x1A0320EBD6519531L ^ l;
        this.field430 = new BooleanSetting("32k Detect", (3 ^ 3) != 0);
        PvpInfo module_F7EF0F13 = this;
        this.field502 = Collections.newSetFromMap(new WeakHashMap());
        PvpInfo module_F7EF0F14 = this;
        this.field585 = new ConcurrentLinkedQueue<Pair<class_1657, class_1676>>();
        this.field622 = (3 ^ 3) != 0;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.field313;
        settingArray[5 >> 2] = this.field598;
        this.field464.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.field299;
        settingArray2[4 ^ 5] = this.field389;
        this.field598.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 & 4] = this.field270;
        settingArray3[2 ^ 3] = this.field379;
        this.field246.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[6];
        settingArray4[3 & 4] = this.field464;
        settingArray4[3 >> 1] = this.field162;
        settingArray4[2] = this.field246;
        settingArray4[3] = this.a;
        settingArray4[4] = this.field395;
        settingArray4[5] = this.field430;
        this.registerSettings(settingArray4);
    }

    @Subscribe
    private void field110(EventImpl10 object) {
        block24: {
            Object object2;
            String string;
            CallSite callSite;
            long l;
            block25: {
                CallSite callSite2;
                block23: {
                    CallSite callSite3;
                    block21: {
                        block22: {
                            Object object3;
                            l = b ^ 0x5833FF3D9E1EL;
                            PvpInfo module_F7EF0F = object4;
                            Object object4 = object;
                            object = module_F7EF0F;
                            object4 = PvpInfo.e("\u00cf", (Object)object4, (long)-928270956815181408L, (long)l);
                            callSite3 = PvpInfo.e("b", (long)-925119178918013749L, (long)l);
                            callSite = PvpInfo.e("\u00cf", (Object)PvpInfo.e("$", (long)-925245178920996865L, (long)l), (Object)object4, (long)-926879182756570741L, (long)l);
                            try {
                                object3 = callSite > (2 ^ 3) ? PvpInfo.e("b", "\u0019", (long)-926354870531562270L, (long)l) : "";
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                            }
                            string = (String)((Object)"totem") + (String)object3;
                            try {
                                try {
                                    try {
                                        try {
                                            callSite2 = PvpInfo.e("\u00cf", (Object)object4, (Object)PvpInfo.e("\u00d2", (Object)PvpInfo.e("$", (long)-931495491277494101L, (long)l), (long)-930501199742986313L, (long)l), (long)-926578669572573847L, (long)l);
                                            if (callSite3 != null) break block21;
                                            if (callSite2 == false) break block22;
                                        }
                                        catch (MatchException matchException) {
                                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                                        }
                                        callSite2 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)object, (long)-924393500829570155L, (long)l), (long)-929033662498850698L, (long)l))), (long)-924908815175818927L, (long)l);
                                        if (callSite3 != null) break block21;
                                    }
                                    catch (MatchException matchException) {
                                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                                    }
                                    if (callSite2 != false) {
                                    }
                                    break block22;
                                }
                                catch (MatchException matchException) {
                                    throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[5 >> 3] = PvpInfo.e("b", (int)callSite, (long)-928602277703744365L, (long)l);
                                objectArray[5 >> 2] = string;
                                object.sendNotification(PvpInfo.e("$", (long)-928554561283645355L, (long)l), PvpInfo.e("b", (Object)PvpInfo.e("b", (Object)PvpInfo.c("f", (int)1089, (long)(0x5C5BF1056D9F0D3AL ^ l)), (long)-924537343701774297L, (long)l), (Object)objectArray, (long)-925811207733644097L, (long)l), PvpInfo.e("\u00cf", (Object)object4, (long)-929218898759938000L, (long)l));
                                return;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                            }
                        }
                        callSite2 = PvpInfo.e("\u00cf", (Object)object4, (Object)PvpInfo.e("\u00d2", (Object)PvpInfo.e("$", (long)-931495491277494101L, (long)l), (long)-930501199742986313L, (long)l), (long)-926578669572573847L, (long)l);
                    }
                    try {
                        try {
                            try {
                                if (callSite3 != null) break block23;
                                if (callSite2 != false) break block24;
                            }
                            catch (MatchException matchException) {
                                throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                            }
                            object2 = object;
                            if (callSite3 != null) break block25;
                        }
                        catch (MatchException matchException) {
                            throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                        }
                        callSite2 = PvpInfo.e("\u00cf", (Object)((Boolean)((Object)PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00d2", (Object)object2, (long)-928337930077956401L, (long)l), (long)-929033662498850698L, (long)l))), (long)-924908815175818927L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw (Throwable)PvpInfo.e("b", (Object)matchException, (long)-930394182203657001L, (long)l);
                    }
                }
                if (callSite2 == false) break block24;
                object2 = object;
            }
            Object[] objectArray = new Object[3];
            objectArray[3 & 4] = PvpInfo.e("\u00cf", (Object)PvpInfo.e("\u00cf", (Object)object4, (long)-926301098264684939L, (long)l), (long)-930232189814507153L, (long)l);
            objectArray[3 & 5] = PvpInfo.e("b", (int)callSite, (long)-928602277703744365L, (long)l);
            objectArray[2] = string;
            object2.sendNotification(PvpInfo.e("$", (long)-930637442364044557L, (long)l), PvpInfo.e("b", (Object)PvpInfo.e("b", (Object)PvpInfo.c("f", (int)16563, (long)(0x2915E15C9641C9D5L ^ l)), (long)-926354870531562270L, (long)l), (Object)objectArray, (long)-925811207733644097L, (long)l), PvpInfo.e("\u00cf", (Object)object4, (long)-929218898759938000L, (long)l));
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field162(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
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

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A49;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PvpInfo", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            PvpInfo.e[n2] = PvpInfo.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PvpInfo.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PvpInfo" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7ECC;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PvpInfo", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PvpInfo.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PvpInfo.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PvpInfo" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (PvpInfo.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 3;
            case 2 -> 24;
            case 3 -> 7;
            case 4 -> 55;
            case 5 -> 56;
            case 6 -> 43;
            case 7 -> 59;
            case 8 -> 5;
            case 9 -> 30;
            case 10 -> 45;
            case 11 -> 14;
            case 12 -> 44;
            case 13 -> 2;
            case 14 -> 11;
            case 15 -> 37;
            case 16 -> 49;
            case 17 -> 57;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 39;
            case 22 -> 16;
            case 23 -> 17;
            case 24 -> 31;
            case 25 -> 38;
            case 26 -> 15;
            case 27 -> 46;
            case 28 -> 23;
            case 29 -> 33;
            case 30 -> 61;
            case 31 -> 18;
            case 32 -> 27;
            case 33 -> 48;
            case 34 -> 36;
            case 35 -> 9;
            case 36 -> 62;
            case 37 -> 6;
            case 38 -> 19;
            case 39 -> 10;
            case 40 -> 34;
            case 41 -> 53;
            case 42 -> 60;
            case 43 -> 21;
            case 44 -> 1;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 13;
            case 48 -> 8;
            case 49 -> 47;
            case 50 -> 12;
            case 51 -> 51;
            case 52 -> 32;
            case 53 -> 28;
            case 54 -> 50;
            case 55 -> 42;
            case 56 -> 58;
            case 57 -> 63;
            case 58 -> 54;
            case 59 -> 0;
            case 60 -> 52;
            case 61 -> 25;
            case 62 -> 4;
            default -> 22;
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
        PvpInfo.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = ";F\u000bS D'\\\t\u000f:P7_B\u001e>X1Z\u0018S\u03e1";
        objectArray[1] = "O\u00074;&/O\u0007#g* UL#y*5R=q'rq";
        objectArray[2] = "WqH\rhnWq_QdaM:_OdtJK\r\u001500";
        objectArray[3] = ";\r`\u0012(9'\u0017bN2-7\u0014)_6%1\u0011s\u0012;<=QbJ?\" \f)K5>8\u001b)y,):\u000bBR.% \u0006";
        objectArray[4] = "v4ENh\u0013v4R\u0012d\u001cl\u007fR\fd\tk\u000e\u0003T6";
        objectArray[5] = Double.TYPE;
        PvpInfo.l[5] = "java/lang/Double";
        objectArray[6] = "\u0001X.#\u0013L\u0001X9\u007f\u001fC\u001b\u00139a\u001fV\u001cbi<N";
        objectArray[7] = "S?\u0003IS\u0019S?\u0014\u0015_\u0016It\u0014\u000b_\u0003N\u0005@S\b";
        objectArray[8] = "!u\bn \u001c=o\n2:\b-lA#=\u001b+)\u001c%&\u001d'i\bn\u0001\f:s\u0006.5";
        objectArray[9] = "%=\u001e)\u0017&.2\u000ffv(%9\u000b<";
        objectArray[10] = Boolean.TYPE;
        PvpInfo.l[10] = "java/lang/Boolean";
        objectArray[11] = "a(\u0007\u0018\u0014x}2\u0005D\u000elm1NU\ndk4\u0014\u0018\u000f`~6N\u057d";
        objectArray[12] = "-\r@:9\"&\u0002QuC&5\u0003A:u\"\"";
        objectArray[13] = ";^#t450Q2;X6>S0tt";
        objectArray[14] = "@h\u0015T:D\\r\u0017\b PLq\\\u0019$XJt\u0006T!\\_v\\\u01d7";
        objectArray[15] = "\"+";
        objectArray[16] = "Lw{ELhLwl\u0019@gV<l\u0007@rQM;X\u0016";
        objectArray[17] = Integer.TYPE;
        PvpInfo.l[17] = "java/lang/Integer";
        objectArray[18] = "W]#C\u0005fKG!\u001f\u001fr[Dj\u000e\u0018a]\u00017\b\u0003gQA#C5|WC!\f\u0019@][0\u0004\u0019t";
        objectArray[19] = "dX\u001b|:mdX\f 6b~\u0013\f>6wyb]ga5";
        objectArray[20] = "s\u00050;=-o\u001f2g'9\u007f\u001cyv#1y\u0019#;.(uY\u0005`<0y\u0005\u001ft,3]'\u001e";
        objectArray[21] = "Uq~\u0000s,Ik|\\i8Yh7Mm0_mm\u0000`)S-jWr-_n7gS<VbmGn7wbwOf<H";
        objectArray[22] = "=5\u0016v\u0012~!/\u0014*\bj1,_;\fb7)\u0005v\u0001{;i\u0017=\u0001\u007f'5\u0014v\rd62\u001d=NF=#\u00044\u0005";
        objectArray[23] = "mjn\u001ch8qpl@r,as'Qu?g6g]n$dqjSn$mv'|u9k~`Q{9kwgfc=g";
        objectArray[24] = "Y\u000f%\t\u000e\u0006R\u00004Fs\u001eA\u0007=\u000f";
        objectArray[25] = Void.TYPE;
        PvpInfo.l[25] = "java/lang/Void";
        objectArray[26] = "EZG#\u0012#EZP\u007f\u001e,_\u0011Pa\u001e9X`\u0002;G~";
        objectArray[27] = "{\u001d\u007fisme\u0015e&\fmt\tl";
        objectArray[28] = "d[a='NxAca=ZhB(p9RnGr=4Kb\u0007A\u007f:YjEu";
        objectArray[29] = ",gX8\u0001s0}Zd\u001bg ~\u0011u\u001fo&{K8\u0261";
        objectArray[30] = "r\r\u0017l*yy\u0002\u0006#M{l\t\u0006hv";
        objectArray[31] = "^^)\np\u0005BD+Vj\u0011RG`Gn\u0019TB:\nc\u0000X\u0002;Pk\u001cB\u0002!Fh\u0015RX=\nR\u001cPU+VK\u001eAY:";
        objectArray[32] = "E\u0012t3\"WY\bvo8CI\u000b=~?PONpr=OK\u000ew35ZI\u0005ci9MD\u0013=Y9QZ\u0001g~8gR\u0003vm$KE\u000e";
        objectArray[33] = "\u0011T^\u000e^\t\rN\\RD\u001d\u001dM\u0017C@\u0015\u001bHM\u000eE\u0011\u000eJ\u0017EZ\u0019\u0010RJ\u000eK\u001d\u0013C\u0017\u011e";
        objectArray[34] = "47)A\u0007~A\u0017\"N\u00161 \u0019)E\u0012kT";
        objectArray[35] = "R\u001fO&n\u0012{&S<lNa2C?'_f!EzzY}'I:n\u0012Z6T `Rnh";
        objectArray[36] = "\u0003g]zjd\u001f}_&pp\u000f~\u00147tx\t{Nzya\u0005;\\1ye\u0019g_zu~\b`V16\\\u0003qO8}R\ra_3wc\u0015";
        objectArray[37] = "[\u0019\u000evg{E\u0011\u00149\na]\u0014\u001dt=g^\u0016\u000b";
        objectArray[38] = "d\u001f:1\u0017<z\u0017 ~t(~";
        objectArray[39] = "\nCr\u0018\u001f\u001e\u0014KhWb\u000e\u0014";
        objectArray[40] = "\b|vP:\u0018!EjJ8D;QzIsU<B|\f.S'DpL:\u0018\u0000UmV4X4\u000b";
        objectArray[41] = "su^,%\u0014suIp)\u001bi>In)\u000enO\u0019;~K";
        objectArray[42] = "J\u0012zbl\u000fT\u001a`-\u000e\u0013S\u0007";
        objectArray[43] = "R\"W\u0010-$L*M_J%]1@\u0005l#";
        objectArray[44] = "vRJ\u001b\rsjHHG\u0017gzK\u0003V\u0013o|NY\u001b\u0016kiL\u0003\u053f";
        objectArray[45] = "~z";
        objectArray[46] = "\u0011\u0017On\u0006v\u0011\u0017X2\ny\u000b\\X,\nl\f-\ts^/";
        objectArray[47] = "IU5\u00199aIU\"E5nS\u001e\"[5{Tor\u0003e<";
        objectArray[48] = Float.TYPE;
        PvpInfo.l[48] = "java/lang/Float";
        objectArray[49] = "\u0002\u0002__aM\u0002\u0002H\u0003mB\u0018IH\u001dmW\u001f8\u001aF5\u001d";
        objectArray[50] = "vaRi\u000f%vaE5\u0003*l*E+\u0003?k[\u001ftRx";
        objectArray[51] = "F\\\nW&\u0016F\\\u001d\u000b*\u0019\\\u0017\u001d\u0015*\f[fLJxG";
        objectArray[52] = ")\u0017vK[L5\rt\u0017AX%\u000e?\u0006FK#K}\nN^/\u000bvK`u)\u0002v\u0000[";
        objectArray[53] = "X\u000f[/h*X\u000fLsd%BDLmd0E5\u001d2<gU\u0006Nrv\u001c\u0004^\u001f";
        objectArray[54] = "\u001cmrM>U\u001cme\u00112Z\u0006&e\u000f2O\u0001W7Qj\u000f";
        objectArray[55] = "r^\u0014XX'nD\u0016\u0004B3~G]\u0015E x\u0002\u0006\u0002C>n\u0002#\u0017C ";
        objectArray[56] = "\\\u0004k7\u0018\u001bB\fqx{\u000fFAX8B\u001cO";
        objectArray[57] = "+E$)\u0017\u0015+E3u\u001b\u001a1\u000e3k\u001b\u000f6\u007fa1MJ";
        objectArray[58] = "n\bFj-:r\u0012D67.b\u0011\u000f'3&d\u0014Uj>?hTT06#rTv+-#e/U-3<";
        objectArray[59] = "aqv}\u0017D}kt!\rPmh?0\tXkme}\u0113";
        objectArray[60] = "\u0005?H\u00128\u001a\u0005?_N4\u0015\u001ft_P4\u0000\u0018\u0005\n\u0004mC";
        objectArray[61] = "Q,0(ZdQ,'tVkKg'jV~L\u0016u4\u000e9";
        objectArray[62] = "4F\u001cB\u001eT(\\\u001e\u001e\u0004@8_U\u000f\u0003S>\u001a\u0017\u0003\u000bF2Z\u001cB%m4S";
        objectArray[63] = ".9K\u001b\u0016w[\u0019@\u0014\u00078:\u0017K\u001f\u0003bN";
        objectArray[64] = "p=\u000e\bS\u0004l'\fTI\u0010|$GEM\u0018z!\u001d\b\u0286";
        objectArray[65] = ">e\u0002Fir\"\u007f\u0000\u001asf2|K\u000bwn4y\u0011F\u046c";
        objectArray[66] = "\u0019yOMq<\u0019yX\u0011}3\u00032X\u000f}&\u0004C\bW-b";
        objectArray[67] = "5\\J+\u001f\u001b5\\]w\u0013\u0014/\u0017]i\u0013\u0001(f\f6K";
        objectArray[68] = "ajkDBjaj|\u0018Ne{!|\u0006Np|P,S\u00196";
        objectArray[69] = "\u0019g\u0006A^\u000e\u0005}\u0004\u001dD\u001a\u0015~O\f@\u0012\u0013{\u0015AE\u0016\u0006yO\nZ\u001e\u0018a\u0012AK\u001a\u001bpO\u010c";
        objectArray[70] = "H*\f~O#H*\u001b\"C,Ra\u001b<C9U\u0010Ih\u0016~";
        objectArray[71] = "Y\u0003}v-qR\fl9JiV\u0010juox";
        objectArray[72] = "\u0003\f:P\u0007c\u0003\f-\f\u000bl\u0019G-\u0012\u000by\u001e6wMY>";
        objectArray[73] = "\u0019\u0003\u0011z&\u0005\u0019\u0003\u0006&*\n\u0003H\u00068*\u001f\u00049\\gx]";
        objectArray[74] = "\fQcz<:\fQt&05\u0016\u001at80 \u0011k&gaj";
        objectArray[75] = "*7\u001c}\u0006*q?\u0017$WNW\\\u0002r\u0006+rf\u0014y\u0003?\u0013";
        objectArray[76] = "jp0\u0011\u001bp7~tA\u001f\u001e=}\"JIIo-q\u0013\u001c\u001ejruNDl#x%^\u001b";
        objectArray[77] = "6v\u001c\u000erZ{-\u001fXKVgy5\u0014!dfi\u0012\b-Pp\u0015\u0014\u0016w\u0005h,P\f4S\u000bu\bSqFwm\u0012\u00139?";
        objectArray[78] = "a==Pc\u0003'0>NR-^\u0017\u0013i\u000efa==Pc\u0003'0>N";
        objectArray[79] = "1\u000b\u0006.\r\"pO\u0017|n$gL\u001ew\u0002\u00163\bD*nz1H@s\r;uY\u0012\u0010U=qY\u001ezQ8w\u0000~";
        objectArray[80] = ">\u0016fou +\tomK1Z\u000e+u)$=Ulj{\u001d:Qwtrza\u0016h&K";
        objectArray[81] = "VMU|\"\u0016\u001aM\r(@\u0012\u0006ZT$, U\u001e\u0004s@\u000e\u0016\\Y{}\u001a\u0015\\YC";
        objectArray[82] = "\"jS\u0013b~yo]\u001c\u001e\u03d8\u001d~J\u0010qb#-PHn";
        objectArray[83] = ")C\u0016'Hl=@\u0016'p<6B\u0016;+<,>\u0016w@42W\u001d%\u00177P";
        objectArray[84] = "\u0019\u00035\u001e\u007fL\tC<\u0019\u0011M\rD\u0002Ime\u001a\\<axS`B$^|\u0013]V'^|+\u001a\u0006iAsB\u0011T>B\u0011";
        objectArray[85] = "@\u0017\t{p>OM\u001ah\u000b/\u0016H\u0004hb#/F\u0004xfENL\u001c~v}\u000fS\u001c5\u000b";
        objectArray[86] = "h\u0004QqZ\u00143\u0001_~&\u055dW\u0010HrI\biCR*V";
        objectArray[87] = "E)Cc.\f\u0001,\u0017jU\u044b85Q3/OU5J#1";
        objectArray[88] = "O\b|M\"\u000bVSyLE\u01e0&N|N?\u0000KNg^!z";
        objectArray[89] = "S\u0015\u001c\u00103\u0010RW\u0007\u001dZ\u0015\u0007\u0011\u0019\u001e6'QVDFcpQV\u0001G9\u0013\u0010\u0012\u0010\u0015Z";
        objectArray[90] = "Tsl\rc\u001a\u00157}_\u0000\u0017\u000e%p_W@Tu-3;\u0005\u0014!tY?\u0000\u0012x";
        objectArray[91] = "\u0000tp\rCsLt(Y!wPcqUME\u0000 !\t!b\u0000rsNSwQbi2QrOs/QA-Cb\u0011BA`Q!rR\u001el@\u001fqT\u001b(DciN[`=";
        objectArray[92] = "k$~UM\u0004}/{A,[w3~W@i'\u007f \r\u0013>h~xUNXh4`\\,";
        objectArray[93] = "y\u0004I\u001bA\u0006xFR\u0016(\u0003-\u0000L\u0015D1}B\u0016B(\rzFL\tN\u001dxLMr";
        objectArray[94] = "+YN\u0019)H/XQV\u0014\u0550H\u0004\u001e\u0007d\u0016+\u0000\u001f\u0018+";
        objectArray[95] = "KN\n h\u0015]E\u000f4\tJWY\n\"ex\u0007\u001aZ\u007f7/\u0003KP%h]JA\u000057/\u0005F\u0016>t\u0017DY\u0016u\t";
        objectArray[96] = "vm`'BJye\u007f><Si\u007f~;Pa=;$b\u00076o9$<GP\u007f;.=<";
        objectArray[97] = "Q1^32U^kM IP\tmJ \u000e@`6T12SXwK1y.Q1^32U^kM I";
        objectArray[98] = "[#hXH,G/y\u0002*0R<m\bPT\fk9\u0004XkU!l\u0004\u0016";
        objectArray[99] = "^+~\r1]\u0005.p\u0002M\u01b0a?g\u000e\"A_l}V=";
        objectArray[100] = "\u0016\u0004+5DW\u0011\u0006`/\r<JSl*\u001aPx\u0003-zA<D\u0004**\u0006ZT\u0006 +}";
        objectArray[101] = "i<,\u001c\u0019I4-#U$Ng<G\u0012M\u001ae ,U\u0018H0PxOX\\vh9PX\u0017\u000b";
        objectArray[102] = ">rpE3\u001ce5o\u0017\n\u001597vNv{>rpE3\u001ce5o\u0017\nBnrmVi\u001944\"M\n\u001ba.q\u001em@&1#'";
        objectArray[103] = "\u001eS&R}[\u0017\u0007?\u0010c:H\u00043f\u0002\u0004NT!\\iC\u001b\u0006t,";
        objectArray[104] = ";9U;xd=j\u000e<-\u000bg?J</gUo\tgy4\u0002kZ?3wh8Z<sq\u0002";
        objectArray[105] = "bZAV;h-_\u0007:`h`E\\VR8 \u001a\u0004:ie|JC_tw#\u001f;";
        objectArray[106] = "!]iU;\u001d}\u0001f]6ow\nd:/\u000be\n\u0018Z/Rv\u0017s\u001dz\u0000#g";
        objectArray[107] = "\n\r\u0017p\u0012)\n\u0019H\u000f\u050cP\u0010\u0018\rc\u001d=_\u001dK\u000f\u001a(\u000b\u000e\u001eo\u001bj\u0010\u0003w";
        objectArray[108] = "_xP_z)\u00068\u0015\u000ekR\t)Q{v.\u00078L[kR\u001a*\u0017Vrc\u001f#_Q\u0010";
        objectArray[109] = "\u001c\u001cSFexS\u0019\u0015*6l\u001f\nMQ[+\u000b^GZ0l^\f\u0012*dv\u001e\u0018T\u0012%i\u001eS)";
        objectArray[110] = "}7\u001c'l\u000ftuJ2\u0003\u001d\u0018,D)a\b\u007fw\u0003631xs\u0018(:V#4\u0007z\u0003";
        objectArray[111] = "w\u007fa0:(lnanUvfqp^ky6o|5,,d:\f";
        objectArray[112] = "-8'(\n\u0014~8$h\f~u())\u001f\u0002s.D/\b\u0013z;|4\u0019\u0013$T";
        objectArray[113] = "\u00138pn\u0001x\u00179o!<\u0130pxadP%\u001d7d\"<pJ<~eZ`H6\u007f\u001e";
        objectArray[114] = "Vj`\u000fWg\ron\u0000+\u03c6i~y\fD{W-cT[";
        objectArray[115] = "\u001aS%leYESrav'\u0185nu47\u0018R\u0010'2k^_n=aiBBT+jlV#\u0005v0i\\E\u0015t:h'";
        objectArray[116] = "~Q\u0015D`bb]\u0004\u001e\u0002`}N\u001e\u0002~wjz\u0012\u0005~{vN\u0004yxe,\u001b\u001c@<\u007foM\u007f\u0019d *X\u0003\u0001~`b!";
        objectArray[117] = "z%yjb;qw.i\u00009g~5fa4{\u0018wf=<ps03oi\u0000'*s{/8f5s0R";
        objectArray[118] = "_#J=\bwD2Jcg/J&a>\u00173#bD/\u001c2\u001b#[/WO";
        objectArray[119] = "!\u0013U\u0016d\u0013*A\u0002\u0015\u0006\u001b'C\u001f\u001az\u001d!.\u0019\rk\u00144\u0016\u0002\u001ckJ[";
        objectArray[120] = "DAT\u00071]\u0005\u0005EURP\u001e\u0017HU\u0005\u0007DG\u00149iB\u0004\u0013LSmG\u0002J";
        objectArray[121] = "\u001f4u\u0013\u001a(\u00186>\tSCCc2\fD/q3sS\u0012C\u001f0pSR=M6,\u0015_C";
        objectArray[122] = ";Z\u0005T?l2\u000e\u001c\u0016!\rm\r\u0010c@3k]\u0002Z+t>\u000fW*";
        objectArray[123] = ">q=\u0016TLet3\u0019(\u0212\u0001e$\u0015GP?6>MX";
        objectArray[124] = "TWZ\nGz\u001f\u001a\u000e\u0006T\u0016\u0000\u0012K\fT\u0016\rWR\t\u0017qV\u0010M[./]WO\u001aMt\u0007\u0011\u0000\u0001.v\u000bR\u000b\u0012Rn\u0011\u0012Ck";
        objectArray[125] = "W.\u00175\u0014MVl\f8}H\u0003*\u0012;\u0011zSjMb}A\u000e6\u001d$\u0018\\\u001ciH\\";
        objectArray[126] = "\u001f%\u001e\u0002I1Xs\u0005\u001b\u0016A\u0419\u0015G[_>E*\u001f\u0011H/@\u0015\u0015Z\u001c!]s\u0005X\u0016 &,O\u0003\u001f,\u001el\u0006\u0001@9&";
        objectArray[127] = "kIGw&|9DK*TrjJax0t{W\\s\u0011ta_Tx.\u001djL\u0001i>ewQ\u000bwT";
        objectArray[128] = "\u0007\u0000\u0010x,D\u0004\u0011\u001d&y:[\u0003\u000f}wViSO\".:R\u000e\u0013rh_O\u001cL'\u0010";
        objectArray[129] = "\u0018AH\\3}\u0019\u0003SQZxLEMR6J\u001f\u0001\u0011\nZlJYHT`zA\\\\5";
        objectArray[130] = "Px\u001eBrh\u000b}\u0010M\u000e\u03a4ol\u0007AatQ?\u001d\u0019~";
        objectArray[131] = "\u0007\u000b*F]r\u0004\u001a'\u0018\b\fS\u001c4J\u0005w>[ \u001e\u000f|U\u001cuLZ\f\u0001\u00065X\u001c4@\u00195\u0013a";
        objectArray[132] = "\u0014-u6LlTdwiYT\u0289\u001c/fF-S&dwL/N\u001c";
        objectArray[133] = "LT\\=!RR\u0011U6\u0010\u00a6*UM#y\u0003JT\u000f8tj";
        objectArray[134] = "Q\u001e\f\f50P\\\u0017\u0001\\5\u0005\u001a\t\u00020\u0007SXUXaP\u0018\u0006\u001b\tb3\bY\u0017\u0018\\";
        objectArray[135] = "\u0005{\u0003(gE\u0018f\t6\r\\\u0013OC5`[\u0004\u0001G+wQVl\b.1=WbE/p\u0005\u0016}Ed\r";
        objectArray[136] = "#0\u000eL[2x=\tO;k/|T\u0014WY};\rC\n\u000ey;LMXm8\u007f]\u001f;";
        objectArray[137] = "#Yp!PZsZ|0az\u0005;D\u001d'jL\u000e:.\u001c\u00143^9\"\r";
        objectArray[138] = "E\u007fOHo1\u001ezAG\u0013!zkVK|-D8L\u0013c";
        objectArray[139] = "'|s\u0000}f|y}\u000f\u0001\u0244\u0018hj\u0003nz&;p[q";
        objectArray[140] = "L\u0016\u0005\u0010\u0014<C\u001e\u001a\tj%S\u0004\u001b\f\u0006\u0017\u0007@AUV@UBA\u000b\u0011&E@K\nj";
        objectArray[141] = "\u00143k~$R\t;s F]\u0002)aw*oVj> |8\u0011*{|xU^/=\u0010";
        objectArray[142] = "B\f\u00042\u001bLFI\u0001paPORFb&@&]\u00015\u0001U@M\u0003?\u0000.B\f\u00042\u001bLFI\u0001pa";
        objectArray[143] = "n\u0011\u001e\tK\u000fx\u001a\u001b\u001d*Pr\u0006\u001e\u000bFb\"J@]\u00165&\u0014D\fKGo\u001e\u0014\u001c\u00145!\u0013C\u0002Z^fF\u0011W*";
        objectArray[144] = "7\u001d\u0017\u000b>/zF\u0014]\u0007%g\u0002;\u0005c7g~[\u0005:$z\u0015\u001cPhq\n";
        objectArray[145] = "0,:\t)\u00065%r\u000eKV0/z\u00007P6B|\u0017&Y#zg\u0006&\u0007L";
        objectArray[146] = "S\u0003egO\"\b\u000bn>\u001eF\u038bh3mL#V\u00160|A}\u0003h";
        objectArray[147] = "\nQ$%\u001fr\u000b\u0013?(vw^U!+\u001aE\u000e\u0016zqvlBX*vL`\\D+L";
        objectArray[148] = "A-,Y1Z\u001a(\"VM\u0541~m.D6^F,1D}";
        objectArray[149] = " \rg0\u00064o\b!\\]4\"\u0012z0ocbO$a8+0\ff\"D$8\u0013\u007f\\";
        objectArray[150] = "\u0013|~l'?\\y8\u0000|?\u0011cclNoS94\u0000rhWc\u007ffbj]b\u0004";
        objectArray[151] = "wHWHdo*YX\u0001YyxI_xgh(JL\u0013 =z\u001f<";
        objectArray[152] = "^V\r\u001e=r\u0003G\u0002W\u0000}Gw\u0003V|m<\u0005\u0005R{a\u0004D\u001aR0\u001c";
        objectArray[153] = "j\u001d-7EL+Y<e&A0K1eq\u0016j\u001bo\t\u001dS*O5c\u0019V,\u0016";
        objectArray[154] = "{y,:6\\gu=`T_xo*A3Xtg'l=Xtn \u0007;\u001cgtwxk\u001fkeFgkGw0!<,X%\t&an\u001elu>{.V\u0015";
        objectArray[155] = "]AP\u0010\u0015\u007f\n\t\u0019LW\u0011\u0003\u0002\r\u0017\u000bx\u0000x\nLWq\u001f\u001e\u001aN]pd";
        objectArray[156] = "+*|\\sa+`dU\u0011b4gz^}Pd$'\u0002-\u0007#&*\\sn(t}_\u0011";
        objectArray[157] = "&UTh\tw{D[!4a#][X\npyWO3M%+\u0002?";
        objectArray[158] = "p\fR2\bR|\u0012N32\rc\u0001C>^?7E\u001ad\u000bhnB@;\u000b\u000f5\u0005_i2";
        objectArray[159] = "9\u001c \nUcb\u0019.\u0005)\u0418\u0006\b9\tF\u007f8[#QY";
        objectArray[160] = "Am\u0011'\u0014\n\u001ah\u001f(h\u0561~p\u001c-XN\u0010-\r\"\u0011";
        objectArray[161] = "s\u0003\u00030\u0013rn\u0011\\ekxr\u001f8#\u0011vy\fc?Tt}Z\u0004d\u0013k/c";
        objectArray[162] = "E|ca\u0013&\u001d6tp\u0016\u0019\u0012&wz\u001cNB\u007f#$prF}ze\u0016bDw{";
        objectArray[163] = "E\u0016Be3(E\tBl\u0003|\u0012\u000e7a\u007fr\u0003\u0003zy|i\u0013L\u00176y/\u007f";
        objectArray[164] = "1iQ5]G>aN,#^.{O)Olz?\u0015p\u001b;(=\u0015.X]8?\u001f/#";
        objectArray[165] = "\u001f \f\u0006F\u000eE3\u0001\u0018*\u0007B,\u0003\u000e}P\u001c{[b\u0017\u0002B~\u0005\u0003[\u0002\u001a*";
        objectArray[166] = "@s\u007fN*nA1dCCc\u0000vsC8\u000eGb'I3e\u00007u\u001cC1\u001awaZ{p\u0005w*'";
        objectArray[167] = "Sp@_\u0002>\buNP~.l?^^\u0018\u007f]2C@BG\\pAXFvQm_\u0002~";
        objectArray[168] = "4\u000b\u001a\u001c3\u0004hW\u0015\u0014>vb\\\u0017n#\u0007\r\u000f\u0002\u0010 \u0006fHWBuv";
        objectArray[169] = "(\"\u0002\t\u001d))`\u0019\u0004t,|&\u0007\u0007\u0018\u001e,fX_t%q:\b\u0018\u00118ce]`";
        objectArray[170] = "mNr\rD!7]\u007f\u0013((0B}\u0005\u007f\u007fn\u0012$iBx!Dg\u0004Q7*\u001e";
        objectArray[171] = "R\u001ftdj[\u0002\u001cxu[e{iA\u00194\u001cOZ7fd\u001fCK";
        objectArray[172] = "w\u0010\u001d\u0012X\u0001!H\f\tId O\u0000\u0006K3s\u001fTZ']p\u0010R\u0013Y\u000fvL\u0014\u001e";
        objectArray[173] = "LV6C\u0012\b\u0007\u0002{ZB1\u001b\u0006'^\u0013fL[t\u0000@1\u0005Z'X\u0003C\u0010\u000b7B";
        objectArray[174] = "-\u0016~WD\u0004f\u0007tUY>q\u0012eN]RCF&\u0011\n\u0005\u0014F \u001f\\Fz\u0011hV\u0000\u0004\u0014";
        objectArray[175] = "r-(\"{!)(&-\u0007\u02c7M91!h=sj+yw";
        objectArray[176] = "(oo~|ysjaq\u0000\u028c\u0017{v}oe)(l%p";
        objectArray[177] = "Qrk/4\u000e\nwe H\u04ecnw7~-\u0015\u0007|e).";
        objectArray[178] = "^\u001a\u0007qpJUHPr\u0012JHK7*{\u001eJW\\m.L\u001f'\bwnXY\u001fIhn\u0013$";
        objectArray[179] = "\u007f|E\u0004\u0012W4mO\u0006\u000fm#x^\u001d\u000b\u0001\u0011,\u001dB\\QF.\u0019\u0005R\u000e%o]\u0014\u0000m";
        objectArray[180] = "\u0000XI\u0007\u0018v\u001cTX]zu\u0003NO|\u001dr\u000fFBQ\u0013r\u000fOE:\u00156\u001cU\u0012EE5\u0010D#ZEm\f\u0011D\u0001\u0002r^(H\u0000@n\u0015NX\u0002JonHE\u0000@w\u0012P_@\b\u000e";
        objectArray[181] = "\u0001>\u0005\tHtTh\u000b\u001b\n\u0012]9\u0012\u0014\u0017~omQKO-8&\u0000\n\u000blD)\b\u0015\u0012\u0012";
        objectArray[182] = "m,v\u00190`f~!\u001aRszt!\u0002?\t)x{\u0012\"bn-)GR6tm=\u0001jwkmv|";
        objectArray[183] = "\u001c `\u0004k\u0002\u0017b\u007fR\f\f\u0015]$Tg\r\u0012:~Gj\u0013";
        objectArray[184] = "SUJK0Z\u0005\r[P!?\u0004\nW_#hW[\u000b\u000bO\u0006TU\u0005J1TR\tCG";
        Object[] objectArray2 = objectArray;
        objectArray[185] = "\u001dnt\u001b;hFkz\u0014G\u045e\"zm\u0018(t\u001c)w@7";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PvpInfo.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                PvpInfo.k[n] = clazz = Class.forName(PvpInfo.l[n]);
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
        Field field = PvpInfo.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PvpInfo.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = PvpInfo.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = PvpInfo.l[n];
            int n2 = string.indexOf(8);
            Class clazz = PvpInfo.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PvpInfo.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PvpInfo.o(clazz3, string2, clazz2)) != null) {
                    PvpInfo.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PvpInfo.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PvpInfo.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PvpInfo.D(637997328398595L, 0L);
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
        Method method = PvpInfo.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PvpInfo.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = PvpInfo.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = PvpInfo.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = PvpInfo.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PvpInfo.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PvpInfo.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        PvpInfo.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PvpInfo.D(637997328398595L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PvpInfo.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PvpInfo.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PvpInfo.D(637997328398595L, 0L);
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
            if (c == '\u00d2' || c == '\u00f1' || c == '$' || c == '\u00a4') {
                field = PvpInfo.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PvpInfo.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cf' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PvpInfo.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PvpInfo" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PvpInfo.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PvpInfo.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PvpInfo.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

