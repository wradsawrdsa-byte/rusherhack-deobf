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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.client.impl.render.invoke15;
import org.rusherhack.client.impl.field243;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ArmorAlert
extends ToggleableModule {
    private final NumberSetting<Integer> field479;
    private final Set<class_1657> field302;
    private final BooleanSetting string150;
    private final ColorSetting field107;
    private final BooleanSetting f;
    private final BooleanSetting field617;
    private final BooleanSetting string100;
    private final BooleanSetting field586;
    private final BooleanSetting field223;
    private final BooleanSetting field219;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    public void string2(EventUpdate iterator) {
        String string;
        ArmorAlert module_AEAE70;
        long l;
        block97: {
            ArmorAlert module_AEAE702;
            block109: {
                block107: {
                    block110: {
                        Object object2;
                        block108: {
                            block106: {
                                block105: {
                                    block104: {
                                        block98: {
                                            block99: {
                                                ArmorAlert module_AEAE703;
                                                block102: {
                                                    block101: {
                                                        block103: {
                                                            boolean bl;
                                                            block100: {
                                                                block96: {
                                                                    l = a ^ 0x4D790F2A76AL;
                                                                    module_AEAE70 = class_16572;
                                                                    String string2 = field243.i();
                                                                    ArmorAlert.e("B", (Object)module_AEAE70, (long)-511537118590424928L, (long)l).removeIf(object -> {
                                                                        block2: {
                                                                            int n;
                                                                            l = a ^ 0x7CDE32E04B7EL;                                                                            class_1657 class_16572 = object;
                                                                            object = WorldUtils.getEntities().iterator();
                                                                            string = Spammer.i();                                                                            block0: while (true) {
                                                                                if (!object.hasNext()) break block2;
                                                                                n = (((class_1297)object.next()).equals(class_16572)) ? 1 : 0;
                                                                                do {
                                                                                    if (n == 0) continue block0;
                                                                                    n = 3 & 4;
                                                                                } while (string != null);
                                                                                break;
                                                                            }
                                                                            return n != 0;
                                                                        }
                                                                        return true;
                                                                    });
                                                                    string = string2;
                                                                    try {
                                                                        try {
                                                                            object2 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-511035863064123093L, (long)l))).getValue();
                                                                            if (string != null) break block96;
                                                                            if (!object2) break block97;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_1512, (long)-508018029364118613L, (long)l);
                                                                        }
                                                                        object2 = module_AEAE70.isEnabled(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_1513, (long)-508018029364118613L, (long)l);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (string != null) break block98;
                                                                                            if (!object2) break block99;
                                                                                        }
                                                                                        catch (class_151 class_1514) {
                                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_1514, (long)-508018029364118613L, (long)l);
                                                                                        }
                                                                                        object2 = ArmorAlert.e("B", (Object)module_AEAE70, (long)-511537118590424928L, (long)l).contains(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
                                                                                        if (string != null) break block98;
                                                                                    }
                                                                                    catch (class_151 class_1515) {
                                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_1515, (long)-508018029364118613L, (long)l);
                                                                                    }
                                                                                    if (object2) break block99;
                                                                                }
                                                                                catch (class_151 class_1516) {
                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_1516, (long)-508018029364118613L, (long)l);
                                                                                }
                                                                                bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-509549817729971808L, (long)l))).getValue();
                                                                                if (string != null) break block100;
                                                                            }
                                                                            catch (class_151 class_1517) {
                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_1517, (long)-508018029364118613L, (long)l);
                                                                            }
                                                                            if (!bl) break block101;
                                                                        }
                                                                        catch (class_151 class_1518) {
                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_1518, (long)-508018029364118613L, (long)l);
                                                                        }
                                                                        module_AEAE703 = module_AEAE70;
                                                                        if (string != null) break block102;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_1519, (long)-508018029364118613L, (long)l);
                                                                    }
                                                                    bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE703, (long)-509324029501353854L, (long)l))).getValue();
                                                                }
                                                                catch (class_151 class_15110) {
                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15110, (long)-508018029364118613L, (long)l);
                                                                }
                                                            }
                                                            try {
                                                                if (!bl) break block103;
                                                                long unused0 = 0x7BD056ECFAEC30D3L ^ l;
                                                                module_AEAE703 = module_AEAE70;                                                                module_AEAE703 = module_AEAE703;
                                                                module_AEAE704.sendNotification(NotificationType.WARNING, invoke15.invoke117("<enc:445eed0b>"), (int)((NotificationType)((Object)((String)ArmorAlert.e("B", (Object)module_AEAE704, (long)-511035863064123093L, (long)l).hashCode()))));
                                                                break block102;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15111, (long)-508018029364118613L, (long)l);
                                                            }
                                                        }
                                                        long unused1 = 0x95AAEBE66774F43L ^ l;
                                                        ArmorAlert.e("n", (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l).comparator, (Object)"My armor durability is low!", (long)-511426677035247720L, (long)l);
                                                    }
                                                    module_AEAE703 = module_AEAE70;
                                                }
                                                ArmorAlert.e("B", (Object)module_AEAE703, (long)-511537118590424928L, (long)l).add(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
                                            }
                                            object2 = module_AEAE70.isEnabled(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
                                        }
                                        try {
                                            try {
                                                if (string != null) break block104;
                                                if (object2) break block97;
                                            }
                                            catch (class_151 class_15112) {
                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15112, (long)-508018029364118613L, (long)l);
                                            }
                                            object2 = ArmorAlert.e("B", (Object)module_AEAE70, (long)-511537118590424928L, (long)l).contains(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
                                        }
                                        catch (class_151 class_15113) {
                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15113, (long)-508018029364118613L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            if (string != null) break block105;
                                            if (!object2) break block97;
                                        }
                                        catch (class_151 class_15114) {
                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15114, (long)-508018029364118613L, (long)l);
                                        }
                                        object2 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-509549817729971808L, (long)l))).getValue();
                                    }
                                    catch (class_151 class_15115) {
                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15115, (long)-508018029364118613L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        if (string != null) break block106;
                                        if (!object2) break block107;
                                    }
                                    catch (class_151 class_15116) {
                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15116, (long)-508018029364118613L, (long)l);
                                    }
                                    object2 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-508136565226078964L, (long)l))).getValue();
                                }
                                catch (class_151 class_15117) {
                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15117, (long)-508018029364118613L, (long)l);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (string != null) break block108;
                                        if (!object2) break block107;
                                    }
                                    catch (class_151 class_15118) {
                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15118, (long)-508018029364118613L, (long)l);
                                    }
                                    module_AEAE702 = module_AEAE70;
                                    if (string != null) break block109;
                                }
                                catch (class_151 class_15119) {
                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15119, (long)-508018029364118613L, (long)l);
                                }
                                object2 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE702, (long)-509324029501353854L, (long)l))).getValue();
                            }
                            catch (class_151 class_15120) {
                                throw (Throwable)ArmorAlert.e("f", (Object)class_15120, (long)-508018029364118613L, (long)l);
                            }
                        }
                        try {
                            if (!object2) break block110;
                            long unused2 = 0x42956DEF4AA80F9FL ^ l;
                            module_AEAE702 = module_AEAE70;                            module_AEAE702 = module_AEAE702;
                            module_AEAE705.sendNotification(NotificationType.INFO, invoke15.invoke117("<enc:2a201aa9>"), (int)((NotificationType)((Object)((String)ArmorAlert.e("B", (Object)module_AEAE705, (long)-511035863064123093L, (long)l).hashCode()))));
                            break block109;
                        }
                        catch (class_151 class_15121) {
                            throw (Throwable)ArmorAlert.e("f", (Object)class_15121, (long)-508018029364118613L, (long)l);
                        }
                    }
                    long unused3 = 0x6C8035652B593935L ^ l;
                    ArmorAlert.e("n", (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l).comparator, (Object)"My armor durability is no longer low!", (long)-511426677035247720L, (long)l);
                }
                module_AEAE702 = module_AEAE70;
            }
            ArmorAlert.e("B", (Object)module_AEAE702, (long)-511537118590424928L, (long)l).remove(ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l));
        }
        iterator = WorldUtils.getEntities().iterator();
        block94: while (true) {
            Iterator<class_1297> iterator2 = iterator;
            while (iterator2.hasNext()) {
                ArmorAlert module_AEAE706;
                block129: {
                    block126: {
                        block130: {
                            Object object3;
                            block128: {
                                block127: {
                                    block125: {
                                        block124: {
                                            block123: {
                                                block114: {
                                                    block115: {
                                                        ArmorAlert module_AEAE707;
                                                        block121: {
                                                            block119: {
                                                                block122: {
                                                                    boolean bl;
                                                                    block120: {
                                                                        block118: {
                                                                            block116: {
                                                                                block117: {
                                                                                    block112: {
                                                                                        block113: {
                                                                                            Object object4;
                                                                                            block111: {
                                                                                                object4 = iterator.next();
                                                                                                try {
                                                                                                    if (string != null) break block111;
                                                                                                    if (!(object4 instanceof class_1657)) continue block94;
                                                                                                }
                                                                                                catch (class_151 class_15122) {
                                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15122, (long)-508018029364118613L, (long)l);
                                                                                                }
                                                                                                object4 = class_16572;
                                                                                            }
                                                                                            class_1657 class_16572 = (class_1657)object4;
                                                                                            try {
                                                                                                try {
                                                                                                    object3 = ArmorAlert.e("n", (Object)class_16572, (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l), (long)-510010264232301251L, (long)l);
                                                                                                    if (string != null) break block112;
                                                                                                    if (object3 != null) break block113;
                                                                                                }
                                                                                                catch (class_151 class_15123) {
                                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15123, (long)-508018029364118613L, (long)l);
                                                                                                }
                                                                                                iterator2 = iterator;
                                                                                                continue;
                                                                                            }
                                                                                            catch (class_151 class_15124) {
                                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15124, (long)-508018029364118613L, (long)l);
                                                                                            }
                                                                                        }
                                                                                        object3 = module_AEAE70.isEnabled(class_16572);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (string != null) break block114;
                                                                                                                    if (object3 != null) break block115;
                                                                                                                }
                                                                                                                catch (class_151 class_15125) {
                                                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15125, (long)-508018029364118613L, (long)l);
                                                                                                                }
                                                                                                                object3 = ArmorAlert.e("B", (Object)module_AEAE70, (long)-511537118590424928L, (long)l).contains(class_16572);
                                                                                                                if (string != null) break block114;
                                                                                                            }
                                                                                                            catch (class_151 class_15126) {
                                                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15126, (long)-508018029364118613L, (long)l);
                                                                                                            }
                                                                                                            if (object3 == null) break block115;
                                                                                                        }
                                                                                                        catch (class_151 class_15127) {
                                                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15127, (long)-508018029364118613L, (long)l);
                                                                                                        }
                                                                                                        bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-510747149626647877L, (long)l))).getValue();
                                                                                                        if (string != null) break block116;
                                                                                                    }
                                                                                                    catch (class_151 class_15128) {
                                                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15128, (long)-508018029364118613L, (long)l);
                                                                                                    }
                                                                                                    if (!bl) break block117;
                                                                                                }
                                                                                                catch (class_151 class_15129) {
                                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15129, (long)-508018029364118613L, (long)l);
                                                                                                }
                                                                                                bl = RusherHackAPI.getRelationManager().isFriend(ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString());
                                                                                                if (string != null) break block116;
                                                                                            }
                                                                                            catch (class_151 class_15130) {
                                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15130, (long)-508018029364118613L, (long)l);
                                                                                            }
                                                                                            if (!bl) break block117;
                                                                                        }
                                                                                        catch (class_151 class_15131) {
                                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15131, (long)-508018029364118613L, (long)l);
                                                                                        }
                                                                                        long unused5 = 0x58679E8470041EFDL ^ l;
                                                                                        unused5 = 0x72B602A1A0A1CE11L ^ l;
                                                                                        ArmorAlert.e("n", (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l).comparator, (Object)("msg " + ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString() + " Your armor durability is low!"), (long)-508927007282007028L, (long)l);
                                                                                    }
                                                                                    catch (class_151 class_15132) {
                                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15132, (long)-508018029364118613L, (long)l);
                                                                                    }
                                                                                }
                                                                                bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-509549817729971808L, (long)l))).getValue();
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (string != null) break block118;
                                                                                    if (!bl) break block119;
                                                                                }
                                                                                catch (class_151 class_15133) {
                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15133, (long)-508018029364118613L, (long)l);
                                                                                }
                                                                                bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-508438443938468812L, (long)l))).getValue();
                                                                            }
                                                                            catch (class_151 class_15134) {
                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15134, (long)-508018029364118613L, (long)l);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (string != null) break block120;
                                                                                    if (!bl) break block119;
                                                                                }
                                                                                catch (class_151 class_15135) {
                                                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15135, (long)-508018029364118613L, (long)l);
                                                                                }
                                                                                module_AEAE707 = module_AEAE70;
                                                                                if (string != null) break block121;
                                                                            }
                                                                            catch (class_151 class_15136) {
                                                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15136, (long)-508018029364118613L, (long)l);
                                                                            }
                                                                            bl = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE707, (long)-509324029501353854L, (long)l))).getValue();
                                                                        }
                                                                        catch (class_151 class_15137) {
                                                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15137, (long)-508018029364118613L, (long)l);
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (!bl) break block122;
                                                                        long unused6 = 0x6354BF0D9C5B8ED0L ^ l;
                                                                        module_AEAE70.sendNotification(NotificationType.WARNING, ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString() + " has low armor durability!", (int)((NotificationType)((Object)((String)ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).hashCode()))));
                                                                        module_AEAE707 = module_AEAE70;
                                                                        break block121;
                                                                    }
                                                                    catch (class_151 class_15138) {
                                                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15138, (long)-508018029364118613L, (long)l);
                                                                    }
                                                                }
                                                                long unused7 = 0x167B11A4728DC37CL ^ l;
                                                                ArmorAlert.e("n", (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l).comparator, (Object)(ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString() + " has low armor durability!"), (long)-511426677035247720L, (long)l);
                                                            }
                                                            module_AEAE707 = module_AEAE70;
                                                        }
                                                        ArmorAlert.e("B", (Object)module_AEAE707, (long)-511537118590424928L, (long)l).add(class_16572);
                                                    }
                                                    object3 = module_AEAE70.isEnabled(class_16572);
                                                }
                                                try {
                                                    if (string != null) break block123;
                                                    if (object3 == null) continue block94;
                                                }
                                                catch (class_151 class_15139) {
                                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15139, (long)-508018029364118613L, (long)l);
                                                }
                                                object3 = ArmorAlert.e("B", (Object)module_AEAE70, (long)-511537118590424928L, (long)l).contains(class_16572);
                                            }
                                            try {
                                                if (string != null) break block124;
                                                if (object3 != null) continue block94;
                                            }
                                            catch (class_151 class_15140) {
                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15140, (long)-508018029364118613L, (long)l);
                                            }
                                            object3 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-509549817729971808L, (long)l))).getValue();
                                        }
                                        try {
                                            try {
                                                if (string != null) break block125;
                                                if (object3 != null) break block126;
                                            }
                                            catch (class_151 class_15141) {
                                                throw (Throwable)ArmorAlert.e("f", (Object)class_15141, (long)-508018029364118613L, (long)l);
                                            }
                                            object3 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-508438443938468812L, (long)l))).getValue();
                                        }
                                        catch (class_151 class_15142) {
                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15142, (long)-508018029364118613L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            if (string != null) break block127;
                                            if (object3 != null) break block126;
                                        }
                                        catch (class_151 class_15143) {
                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15143, (long)-508018029364118613L, (long)l);
                                        }
                                        object3 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)-508136565226078964L, (long)l))).getValue();
                                    }
                                    catch (class_151 class_15144) {
                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15144, (long)-508018029364118613L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (string != null) break block128;
                                            if (object3 != null) break block126;
                                        }
                                        catch (class_151 class_15145) {
                                            throw (Throwable)ArmorAlert.e("f", (Object)class_15145, (long)-508018029364118613L, (long)l);
                                        }
                                        module_AEAE706 = module_AEAE70;
                                        if (string != null) break block129;
                                    }
                                    catch (class_151 class_15146) {
                                        throw (Throwable)ArmorAlert.e("f", (Object)class_15146, (long)-508018029364118613L, (long)l);
                                    }
                                    object3 = (Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE706, (long)-509324029501353854L, (long)l))).getValue();
                                }
                                catch (class_151 class_15147) {
                                    throw (Throwable)ArmorAlert.e("f", (Object)class_15147, (long)-508018029364118613L, (long)l);
                                }
                            }
                            try {
                                if (object3 != null) break block130;
                                long unused8 = 0x31662D7BBB15578FL ^ l;
                                module_AEAE70.sendNotification(NotificationType.INFO, ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString() + " no longer has low armor durability!", (int)((NotificationType)((Object)((String)ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).hashCode()))));
                                module_AEAE706 = module_AEAE70;
                                break block129;
                            }
                            catch (class_151 class_15148) {
                                throw (Throwable)ArmorAlert.e("f", (Object)class_15148, (long)-508018029364118613L, (long)l);
                            }
                        }
                        long unused9 = 0x6332BAE0BBA253CEL ^ l;
                        ArmorAlert.e("n", (Object)ArmorAlert.e("B", (Object)Globals.mc, (long)-509705080364804001L, (long)l).comparator, (Object)(ArmorAlert.e("n", (Object)class_16572, (long)-510502365354752382L, (long)l).getString() + " no longer has low armor durability!"), (long)-511426677035247720L, (long)l);
                    }
                    module_AEAE706 = module_AEAE70;
                }
                ArmorAlert.e("B", (Object)module_AEAE706, (long)-511537118590424928L, (long)l).remove(class_16572);
                if (string != null) break block94;
                continue block94;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean Q(class_1657 object) {
        boolean bl;
        long l = a ^ 0x7F8826D62A14L;
        ArmorAlert module_AEAE70 = iterator;
        Iterator<class_1799> iterator = object;
        object = module_AEAE70;
        iterator = PlayerUtils.getArmorStacks((class_1309)((Object)iterator)).iterator();
        String string = Spammer.i();
        block6: while (true) {
            Iterator<class_1799> iterator2 = iterator;
            block7: while (true) {
                bl = iterator2.hasNext();
                do {
                    int n;
                    block9: {
                        class_1799 class_17992;
                        block10: {
                            if (!bl) return 0 != 0;
                            class_17992 = iterator.next();
                            try {
                                try {
                                    try {
                                        n = (class_17992.method_7960()) ? 1 : 0;
                                        if (string != null) return n != 0;
                                        if (string != null) break block9;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ArmorAlert.a(class_1512);
                                    }
                                    if (n == 0) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw ArmorAlert.a(class_1513);
                                }
                                iterator2 = iterator;
                                continue block7;
                            }
                            catch (class_151 class_1514) {
                                throw ArmorAlert.a(class_1514);
                            }
                        }
                        float f = ItemUtils.getDurability(class_17992) * 100.0f - (float)((Integer)((ArmorAlert)object).field479.getValue()).intValue();
                        n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                    }
                    if (n >= 0) continue block6;
                    bl = (4 ^ 5) != 0;
                } while (string != null);
                break;
            }
            break;
        }
        return bl;
    }

    @Subscribe
    public void field428(EventRender2D eventRender2D) {
        block3: {
            long l = a ^ 0x2125C7B6278BL;
            String string = field243.i();
            ArmorAlert module_AEAE70 = iFontRenderer;
            if (((Boolean)((Setting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)8648702033988121266L, (long)l))).getValue()).booleanValue()) {
                Iterator iterator;
                IFontRenderer iFontRenderer = RusherHackAPI.fonts().getHudFontRenderer();
                iFontRenderer.begin(eventRender2D.getGraphics());
                double d = 0.0;
                Iterator iterator2 = iterator = ArmorAlert.e("B", (Object)module_AEAE70, (long)8649024826074802241L, (long)l).iterator();
                while (true) {
                    if (!iterator2.hasNext()) break;
                    long unused0 = 0x2E59D315B1E5A6B4L ^ l;
                    String string2 = (String)((Object)ArmorAlert.e("f", (Object)((class_1657)iterator.next()), (long)8648777400158128610L, (long)l)) + " has low durability";
                    if (string == null) {
                        iterator2 = iterator;
                        iFontRenderer.drawString(string2, (double)((float)((double)((float)eventRender2D.getGraphics().method_51421() / 2.0f) - iFontRenderer.getStringWidth(string2) / 2.0)), 20.0 + d, (int)((String)((ColorSetting)((Object)ArmorAlert.e("B", (Object)module_AEAE70, (long)8650528424133859662L, (long)l))).getValueRGB()));
                        d += iFontRenderer.getFontHeight() + 2.0;
                        continue;
                    }
                    break block3;
                    break;
                }
                iFontRenderer.end();
            }
        }
    }

    public ArmorAlert() {
        super("ArmorAlert", "Alerts you and other players when your or someone's armor durability is low", ModuleCategory.CHAT);
        long l = a ^ 0x17A5EB75645DL;
        ArmorAlert module_AEAE70 = this;
        long unused0 = 0x2462E5DE00D1B8C3L ^ l;
        long unused1 = 0x2E104443AA635DA9L ^ l;
        ArmorAlert module_AEAE702 = this;
        long unused2 = 0x399C72CE73D11287L ^ l;
        module_AEAE70.field586 = new BooleanSetting("Render", (4 ^ 5) != 0);
        ArmorAlert module_AEAE703 = this;
        long unused3 = 0x596B505D1C3FC8ACL ^ l;
        module_AEAE702.field107 = new ColorSetting("ArmorAlert", Color.RED);
        ArmorAlert module_AEAE704 = this;
        long unused4 = 0x34F71511C78FC8F0L ^ l;
        module_AEAE70.field219 = new BooleanSetting("Notification", (3 & 5) != 0);
        ArmorAlert module_AEAE705 = this;
        long unused5 = 0x1728A9CCBBFD3862L ^ l;
        module_AEAE70.field223 = new BooleanSetting("Alerts you and other players when your or someone's armor durability is low", (2 ^ 3) != 0);
        ArmorAlert module_AEAE706 = this;
        long unused6 = 0x5B4A98BD9BAC046FL ^ l;
        module_AEAE70.string100 = new BooleanSetting("Self", 3 >> 1);
        ArmorAlert module_AEAE707 = this;
        long unused7 = 0x2EF11ADE7F805AAEL ^ l;
        module_AEAE70.f = new BooleanSetting(RenderImpl4.invoke117("<enc:faca8e8>"), 5 >> 2);
        ArmorAlert module_AEAE708 = this;
        long unused8 = 0x4190469114C81EBAL ^ l;
        module_AEAE70.string150 = new BooleanSetting("Friends", (4 ^ 5) != 0);
        ArmorAlert module_AEAE709 = this;
        long unused9 = 0x39EF9FCD029AC96EL ^ l;
        module_AEAE70.field617 = new BooleanSetting(RenderImpl4.invoke117("<enc:6f22784d>"), 5 >> 3);
        ArmorAlert module_AEAE7010 = this;
        long unused10 = 0xB22F61B304D290BL ^ l;
        module_AEAE70.field479 = new NumberSetting<Integer>("Threshold%", (int)10, 5 >> 2, (int)100);
        ArmorAlert module_AEAE7011 = this;
        module_AEAE70.field302 = Collections.newSetFromMap(new WeakHashMap());
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.field107;
        module_AEAE70.field586.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[2 & 5] = this.field223;
        this.field219.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[7];
        settingArray3[5 >> 3] = this.field586;
        settingArray3[4 ^ 5] = this.field219;
        settingArray3[2] = this.string100;
        settingArray3[3] = this.f;
        settingArray3[4] = this.string150;
        settingArray3[5] = this.field617;
        settingArray3[6] = this.field479;
        this.registerSettings(settingArray3);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4190;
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
                throw new RuntimeException("org/rusherhack/client/impl/ArmorAlert", exception);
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
            ArmorAlert.c[n2] = ArmorAlert.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArmorAlert.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArmorAlert" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x57CA;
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
                throw new RuntimeException("org/rusherhack/client/impl/ArmorAlert", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ArmorAlert.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ArmorAlert.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArmorAlert" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ArmorAlert.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 54;
            case 2 -> 16;
            case 3 -> 36;
            case 4 -> 5;
            case 5 -> 53;
            case 6 -> 47;
            case 7 -> 63;
            case 8 -> 42;
            case 9 -> 50;
            case 10 -> 0;
            case 11 -> 2;
            case 12 -> 45;
            case 13 -> 59;
            case 14 -> 1;
            case 15 -> 8;
            case 16 -> 32;
            case 17 -> 28;
            case 18 -> 40;
            case 19 -> 57;
            case 20 -> 48;
            case 21 -> 43;
            case 22 -> 4;
            case 23 -> 25;
            case 24 -> 24;
            case 25 -> 6;
            case 26 -> 15;
            case 27 -> 62;
            case 28 -> 33;
            case 29 -> 37;
            case 30 -> 12;
            case 31 -> 51;
            case 32 -> 52;
            case 33 -> 23;
            case 34 -> 10;
            case 35 -> 38;
            case 36 -> 11;
            case 37 -> 19;
            case 38 -> 58;
            case 39 -> 14;
            case 40 -> 29;
            case 41 -> 55;
            case 42 -> 56;
            case 43 -> 26;
            case 44 -> 60;
            case 45 -> 49;
            case 46 -> 61;
            case 47 -> 41;
            case 48 -> 46;
            case 49 -> 30;
            case 50 -> 27;
            case 51 -> 22;
            case 52 -> 13;
            case 53 -> 39;
            case 54 -> 21;
            case 55 -> 9;
            case 56 -> 18;
            case 57 -> 34;
            case 58 -> 44;
            case 59 -> 31;
            case 60 -> 35;
            case 61 -> 17;
            case 62 -> 20;
            default -> 3;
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
        ArmorAlert.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "AV\u001cfRw]L\u001e:HcMOU+LkKJ\u000ffIo^HU\u03e3";
        objectArray[1] = "\u0010T\n\"\u0014\"\u0010T\u001d~\u0018-\n\u001f\u001d`\u00188\rnO9H";
        objectArray[2] = "0\u007fssP(,eq/J<<f:>M/:#g8V)6css`20aq<L\u000e:y`4L:";
        objectArray[3] = "5.*\u0007@\u0000)4([Z\u001497cJ^\u001c?29\u0007[\u0018*0c[W\u001b>9?\u0007\u012b";
        objectArray[4] = "Z\u0006_\u0012uxQ\tN]\b`B\u000eG\u0014";
        objectArray[5] = "w<%]odk&'\u0001up{%l\u0010qx} 6]|aq`7\u0007t}k`\u0015\u001co}|\u001b6\u001aqb";
        objectArray[6] = "\u0014+j\u000f?c\n#p@]\u007f\r>";
        objectArray[7] = "\u00127\ni9m\u00127\u001d55b\b|\u001d+5w\u000f\rMvd";
        objectArray[8] = "5o\u0014JiE5o\u0003\u0016eJ/$\u0003\be_(UWP2";
        objectArray[9] = "c8~-k\u001b\u007f\"|qq\u000fo!7`v\u001cidjfm\u001ae$~-J\u000bx>pm~";
        objectArray[10] = "1i\u000bu\u000fd:f\u001a:nj1m\u001e`";
        objectArray[11] = "~\u00114ZG=~\u0011#\u0006K2dZ#\u0018K'c+qB\u001fc";
        objectArray[12] = Boolean.TYPE;
        ArmorAlert.l[12] = "java/lang/Boolean";
        objectArray[13] = "u4\nJ|Bk<\u0010\u0005\u001bCz'\u001d_=E";
        objectArray[14] = "\fGA\u001c\u001e\f\u0007HPSr\u000f\tJR\u001c^";
        objectArray[15] = "%\u0014^eXI;\u001cD*%Y;";
        objectArray[16] = "Qy\u001alKEQy\r0GJK2\r.G_LC\\w\u0010\u001d";
        objectArray[17] = "YR\u0011b/1EH\u0013>5%UKX/26S\u000e\u0018#)-PI\u0015-)-YNX\u000220_F\u001f/<0_O\u0018\u0018$4S";
        objectArray[18] = "\u0007R}W\u001a2\u0019Zg\u0018R2\u0003P\u007f_[)CcySP.\u000eR\u007fS";
        objectArray[19] = "B6y\u0014(+^,{H2?N/0Y67H*j\u0014;.DjLO)6H6V[95l\u0014W";
        objectArray[20] = "I\u0018\u0007sHyU\u0002\u0005/RmE\u0001N>VeC\u0004\u0014s[|OD\u0013$IxC\u0007N\u0014hiJ\u000b\u00144Ubk\u000b\u000e<]iT";
        objectArray[21] = "\u0011\t\u001b|G]\r\u0013\u0019 ]I\u001d\u0010R1YA\u001b\u0015\b|\\E\u000e\u0017R\u027b";
        objectArray[22] = "c.-\u0013W\u001dc.:O[\u0012ye:Q[\u0007~\u0014o\u000e\u000e";
        objectArray[23] = Void.TYPE;
        ArmorAlert.l[23] = "java/lang/Void";
        objectArray[24] = "zfx/>\u0011f|zs$\u0005v\u007f1b \rpzk/-\u0014|:yd-\u0010`fz/!\u000bqasdb)zpjm)";
        objectArray[25] = Integer.TYPE;
        ArmorAlert.l[25] = "java/lang/Integer";
        objectArray[26] = "1<&\u001c.\u001a-&$@4\u000e=%oQ3\u001d;`4F5\u0003-`\u0012F.\u00060)\u0014F5\u0003-";
        objectArray[27] = "];EfTmA!G:NyQ\"\f+JqW'VfGh[ge$IzS%Q";
        objectArray[28] = "p\u0002s)$nl\u0018qu>z|\u001b:d:rz\u001e`)7kv^as?wl^Dk7bz\u0002As?wl";
        objectArray[29] = "]\u0014!CPL]\u00146\u001f\\CG_6\u0001\\V@.d^\r\u001c";
        objectArray[30] = "M\u0013&\tr?M\u00131U~0WX1K~%P)c\u0010&o";
        objectArray[31] = "\u001e `h~\r\u0015/q'\u0019\u000f\u0000$ql\"";
        objectArray[32] = "5~\u001c:\b\u0015)d\u001ef\u0012\u00019gUw\u0016\t?b\u000f:\u001b\u00103\"\u000e`\u0013\f)\"2`\u001f\r\u000fx\u0012x\t";
        objectArray[33] = Float.TYPE;
        ArmorAlert.l[33] = "java/lang/Float";
        objectArray[34] = ",\tMU[=0\u0013O\tA) \u0010\u0004\u0018F:&UY\u001e]<*\u0015MUg=.\u0019O\tz-7\u000fC\u0015N";
        objectArray[35] = "\u001fbM\u0003w\u0013\u0003xO_m\u0007\u0013{\u0004Ni\u000f\u0015~^\u0003d\u0016\u0019>LHd\u0012\u0005bO\u0003h\t\u0014eFH++\u001ft_A`%\u0011dOJj\u0014\t";
        objectArray[36] = "k\u001b\f\u0002Y}B\"\u0010\u0018[!X6\u0000\u001b\u00100_%\u0006^M6D#\n\u001eY}c2\u0017\u0004W=Wl";
        objectArray[37] = "\u001e}V+\u001bt\u0002gTw\u0001`\u0012d\u001ff\u0005h\u0014aE+\bq\u0018!B`\u001du\u0018aV+*n\u001d`CV\fu\u0005f_b";
        objectArray[38] = "*4|\u0015lr4<fZ\u0001h,9o\u00176n/;y";
        objectArray[39] = "!G\u0015\n\u0012W?O\u000fEqC;";
        objectArray[40] = "pBSJ$DY{OP&\u0018Co_Sm\tD|Y\u00160\u000f_zUV$DxkHL*\u0004L5";
        objectArray[41] = "S\u0001{LU\fN\u0014#n\u0014\u0001V\u0012";
        objectArray[42] = "7\u0010#\u007f\u0011\u0013+\n!#\u000b\u0007;\tj2\u000f\u000f=\f0\u007f\u0002\u00161L7(\u0010\u0012=\u000fj\u0017\f\b,\u0011";
        objectArray[43] = "\u001f?Vg[\u0011\u0003%T;A\u0005\u0013&\u001f*E\r\u0015#EgH\u0014\u0019cC,G\u0000\u0015?\u001f/F\n\u0004cx\u000fF\n\u0004\u001fT'M\u0001\u0002(C";
        objectArray[44] = Double.TYPE;
        ArmorAlert.l[44] = "java/lang/Double";
        objectArray[45] = "_=r\u000b`\u0001C'pWz\u0015S$;F~\u001dU!a\u000bs\u0004Ya`Q{\u0018CaPKf\u001dD6@Q{\u0018C";
        objectArray[46] = "!f`d5.!fw89!;-w&94<\\%xap";
        objectArray[47] = "\u0003t\f3^y\u0003t\u001boRv\u0019?\u001bqRc\u001eNK.\u0001";
        objectArray[48] = "98:\u001d&\u000e%\"8A<\u001a5!sP8\u00123$)\u001d5\u000b?d8E1\u0015\"9sA1\u00152//\u001d\u0011\r3$)a1\u00152//\u0001\u0010";
        objectArray[49] = "60\nG*D'dV92)ad\u001a_2W5bUH[\u00103\u007f\fP%D50\u001b9";
        objectArray[50] = "\u0017d'nJB@as=&UEcM-LgDsj1@SR\u000fl+FE\u0019bt3G[)`{aXN\u00193/hV<";
        objectArray[51] = "4Y\u0005XIpc\u000b\fA#\u04a4\u000e\\\u0017AG$p\u001f\u0013A@A4\u0018\u000eBF?w\u001c\u000eE#";
        objectArray[52] = "Iu\u001dfcM\\w\u001cyZ\bDq\u0007f\u001d\u0018-u\u001ayaNPy\u001fzbvIu\u001dfcM\\w\u001cyZ";
        objectArray[53] = "u<b\u001c\nU5iaEg]d,\u001d\u0000\u000b|n6!'\nTe='\u0010\u001d2th;\u0000\u0000\nb.e\u0007g";
        objectArray[54] = "\n}\u0002%\u0014\u0011]xVvx\u0000Yjmr\u001c\u0012Y\u0016\fq\u001f\u001fYwJ C\u001d4";
        objectArray[55] = "?\u0015AF&\".A\u001d8\u053cOhG\u001dX(.8N\u0018D";
        objectArray[56] = "\u000b\t\u0004\f}I\nKX[\u0010L\u001f\u000bcZld\b\u0013]ryRr\u000e\u0006Qb\u0014J\u0004\u0006Hw*\u001b\u0014\u0001UwXI\bSN\u0010";
        objectArray[57] = "\u0000\u001f\u0004-@\u0006\u0016YZ*'Q\u0010[9,]_\u001bH=1KB\u001d'X.@Z\u0018Y\u001b*@]}Z\u0001-FA\u001b\u001aZ:\u0019>";
        objectArray[58] = "=zG[(#>6U\u000eN=);d]*/)\u001du~N2$5\u0001\f3>!6\u00024";
        objectArray[59] = "RfU\u0002_-C2\t|@@\u00054\t\u001cQ!U=\f\u0000";
        objectArray[60] = "fQ(\u001dnNiW3Y^Dh\\,H7HQR,X3.?Ix\u0018>_oT)L^";
        objectArray[61] = "\u0003\u000f|\u001eFvM^u\u001a xC]f\u0017\\~E0-NQ~XJv\u0005\u0011d?";
        objectArray[62] = "\u0016Ay2\u0015R\u0000\u0007'5r\u0006\u0011\u0010`\u0014\u000e\u0010\n\u001fpOH\u0014\f\u001dz1\u000b\u0010\f\u001a\u001f2\u0011\u0017\n\u0006yrJ\u0000Uyb,\u000f\u000b\u0014\u001f\"w\u0018Tk\u0019\u007f=IR\u0016\u0015z>Jj\u0016\u001ab.\r\fVAuqr";
        objectArray[63] = "\u000b}M\u0017)ZSyF\u0010T*,M}-3\u0018\u0000>\\\u0016k\u001c\u000b9";
        objectArray[64] = "@\u0000Q\u0004X\u0014O\u0006J@h\n@\u000eLQ/\u001a)ZC\fU\u0014X\n^]\u0001t@\u0000Q\u0004X\u0014O\u0006J@h";
        objectArray[65] = "UKe\u001c\nBG\bq]x^;HcK\u001cZE\u000bgK\u001b?";
        objectArray[66] = "\u001dqE,6TCyY'T[\u001ek@\"8iO*\u001f~l>IiG!1@\nmG&TQ\u001e&^7d\u0002J/PE";
        objectArray[67] = "!y\bW\u0013i;l\u0014\u001dqh)k\"[\u000bn.v\nG\rvDs\u0001C\u001c~ k\u0002\u001dJ\u0007!f\fM\u001fc5mQYq";
        objectArray[68] = "[\u0001Sld\u000fMG\rk\u0003Z@U5~n\u0006XK\u0005-:\u000fV9";
        objectArray[69] = "s\u001a\u0015\n!|cB\u001c\u0005D.t\u0004!\u0016> \u007f\u0017zP:&}\u001d\u0004\u0013>&zx";
        objectArray[70] = "NxhG\u0017J\u0004~*SsCS:5D\u001fq\u0003\u007fi\u0019J&^&'\u0018K[R#$\u001bs";
        objectArray[71] = "\u001eU2#:\u0015\u000f\u0001n]\u0246xI\u0007n=4\u0019\u0019\u000ek!";
        objectArray[72] = "i3U\\F7h?\u0013K ;?1$W\\5.,\u0004J hm-\tWO&<$\r1";
        objectArray[73] = "1TPGt\u00182\u0005\u000bJ\u0006\u000bmPSYQ\\3\u0007\u000b58]<MOM\u007f\u0017e^";
        objectArray[74] = "2\u001d\u0012Ss}#IN-\u014d\u0010%\u001f\u000fBda&S\u001d\u0017";
        objectArray[75] = ":\u0013G[)(+G\u001b%\u0250EmA\u001bE'$=H\u001eY";
        objectArray[76] = "t\\\u0001\u0013gSs\u0003\u0000IYDr\u001d\u0016\u0014\")4\n\u0018\u00004Hr[D\u0002Y\u0019yPB\u0010(Id\u0001\u0016p";
        objectArray[77] = "VY&<l\u0014\u001bE{'\u0003G\u0010Bs*x*VU}>nK\u0010\u0004!<\u0003\u001a\u001b\u000f'.rJ\u0006^sN";
        objectArray[78] = "C+1DFp\u0018`q^!l\u001fk<#\u001e`\u0015k-BX1Ii@";
        objectArray[79] = "J)\u0018aI\u0007_+\u0019~p]H5!e\u0014ACI\u001fl\u0002\u0007\u00164\u0013i\u0001\u0004.";
        objectArray[80] = "`3@\u0003UZvu\u001e\u00042\bpdG\u00182\u0012#6B\u001a^X%tV~]\u000f,uTN\u000e[%{&";
        objectArray[81] = ".|iq-*>ro\u007fJ0#zd{6'4Nh|6+(z~\u000001.l5m()/r\u0005o'{0g5<sr>\u0015";
        objectArray[82] = "\f\u0004P\rJ+\u001dP\fs\u046cF\u0004EB\u001d\u000bz\u001dPT\u0002";
        objectArray[83] = "\u0016\u0002e-F\"D\u001e76!;\u0018\u0004 &@6\u0004bc%F \u0012\u0003%t\u001a\"\u007fR.\u007f\u001c0\u000e\u00023.HP";
        objectArray[84] = ";%D@\u0012@v9\u0019[}\u001bi?\u0018U\u0011)9\u007fG\r}\u0014f,\u0018W@\u0004>%\u00172";
        objectArray[85] = "\b<p\u001b\u0007\tSw0\u0001`\u0013PwG\u0011\u0010\u000f9<sL]\u0013Hln\u001d\ts";
        objectArray[86] = "P?\u0010x-a\u0002#BcJrE2Ss6tC_\u0018*;t^%Ca{n9";
        objectArray[87] = "<-\u001a41\u000f9}E1M>\u0011^2J&B8n\t:#\u0012gk";
        objectArray[88] = "C\u0012b|c\u007fRF>\u0002\u0558\u0012\u0014@>bmsDI;~";
        objectArray[89] = "D\f`H D\u0016\u00102SGL@\t>T*wCl5\u0012x\\G\u0013iI7H-\\+\u001azV\\\f6K.6";
        objectArray[90] = ")\u0001:E$6dVk\u001c\\\u0016\u0018tV\u0004e h@,I2q1";
        objectArray[91] = "\n\u0010suo\u001e\u001bD/\u000bGs[I/yqM\u0016Urb\u001eC\u0016\u001f.ko\u0013\u000bNz\u000b";
        objectArray[92] = "\u0011@\n][6\u0000\u0014V#\u0400[F\u0012VCU:\u0016\u001bS_";
        objectArray[93] = "tz=uG,}1$u=r{|\u000f>Xzl[:-V~m\u0000%<Lmn{,%L,\u0016<y$]{yr(-Y\u001d";
        objectArray[94] = "QDWR\u0000\u0002TL\u000fE|\u000bP_5P\u0018\rAB\b[9\r[J\u0000P\u0006dP\u0018\u0014\u0004\u001d\u0006AZ\u0015Y|";
        objectArray[95] = "r\\zt<r @(o[iwPC)1gkQ\"o`;i<sdk={M#y:i\u001b";
        objectArray[96] = "y@c<jOh\u0014?B\u0508\".\u0012?\"dC~\u001b:>";
        objectArray[97] = "l\"s\u00190\u00012*o\u0012R\u000eo8v\u0017><>y)Jck8:q\u00147\u0015{>q\u0013R\u0004ouh\u0002bW;|fp";
        objectArray[98] = "\u0014r!@\u0004YS8xS|OK'u\\+\u001a\u001bv-0\u0012GO#sZLOS(";
        objectArray[99] = "pg$u9X~{2`^\bca\u0018m;\n@z$I8\u001boa/\u0004![p~`~&\u0004q$^> \u0000jx }$\u0000m\u001d";
        objectArray[100] = "c[7|xE{Xi*\u0001DjH2vmv8\u0005l)\u0001\u0011u\u0004oqpAhU;\u0011";
        objectArray[101] = "*\n7iJ_:\u00041g-D'\u00057^JC+\r:sDC+\u0004=\u0018F\u0002%\u001d'hCRz\u0018[\"SX.\u0006%aWX)c;x_\u0004r\u001e7}\\\u0007J\f6)SMz_b ]?";
        objectArray[102] = "\u0018{e\t\u0004LE{x\b<\u0005y\"i\u0010XL\u0007am\u0010_)Cfp\u0013YW\u0000bp\u0014<";
        objectArray[103] = "?+\u0005\u0004\u0004Y.\u007fYz\u02f548t\\\u0018\u0012Fjh\u000e\u0003";
        objectArray[104] = ")\u0006yu\r\r{\u001a+nj\u0005-\u0003'i\u0007\u007f\u007f\f'g\u0007\u001e9]{ejO2V}w\u001b\u001f/\u0007)\u0017";
        objectArray[105] = "LVzL6EI\u0006%IJjn1Ss\fz'\u0000(]4IW\u0005x\u00021";
        objectArray[106] = "U'\u0012x@\u0012De\u0013%!\u0011CR\u0013 L\u0016T\u001cS?F\u0014]b\u0010;F\u00138,\u001bq\u001c\u0010I|\u0006 Hp";
        objectArray[107] = "yOfQ4\u0004dN-\u000b_\u0000s1bX8\u0017jLa\tc\u001a";
        objectArray[108] = ">~\u007fBU\u0019(8!E2N.:WXT]\u0003+xPR]C;zBS^%{!U\f!";
        objectArray[109] = ".68un#;= a\u0007)3+\u000f~n>>6+\u007f\u00076`j$`k|f(0\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u0012w\rYzo\u0017\u007fUN\u0006g\u0019vIM\u0006u\u0012/T[a5G,\r6";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArmorAlert.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ArmorAlert.k[n] = clazz = Class.forName(ArmorAlert.l[n]);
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
        Field field = ArmorAlert.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArmorAlert.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ArmorAlert.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ArmorAlert.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ArmorAlert.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArmorAlert.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArmorAlert.o(clazz3, string2, clazz2)) != null) {
                    ArmorAlert.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArmorAlert.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArmorAlert.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArmorAlert.D(743905357392959L, 0L);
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
        Method method = ArmorAlert.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArmorAlert.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ArmorAlert.C(l, l2);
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
                String string2 = ArmorAlert.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ArmorAlert.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArmorAlert.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArmorAlert.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArmorAlert.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArmorAlert.D(743905357392959L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArmorAlert.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArmorAlert.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArmorAlert.D(743905357392959L, 0L);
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
            if (c == 'B' || c == 'A' || c == '\u00d6' || c == '\u00e7') {
                field = ArmorAlert.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'B' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArmorAlert.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ArmorAlert.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArmorAlert" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArmorAlert.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArmorAlert.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ArmorAlert.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

