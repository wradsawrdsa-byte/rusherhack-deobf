/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1536;
import net.minecraft.class_1542;
import net.minecraft.class_1667;
import net.minecraft.class_1676;
import net.minecraft.class_1682;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import org.rusherhack.client.Rusherhack$27;
import org.rusherhack.client.Rusherhack$48;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.Rusherhack$298;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinThrowableProjectile;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl10
implements Globals {
    private static final long a = RusherhackImpl47.a(1867688512483996872L, -1594564097783341534L, MethodHandles.lookup().lookupClass()).a(53691140420219L);
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static Rusherhack$48 method49(class_1309 class_13092, int n) {
        Rusherhack$48 c_4C5DD2;
        block24: {
            boolean bl;
            block26: {
                block25: {
                    class_1309 class_13093;
                    long l = a ^ 0x5C26DBEC89E2L;
                    class_1309 class_13094 = class_13093 = class_13092;
                    float f = class_3532.method_15362((double)(-GlobalsImpl10.b("\u00f2", (Object)class_13094, (long)2252285537990963294L, (long)l) * ((float)Math.PI / 180) - (float)Math.PI));
                    float f2 = class_3532.method_15374((double)(-GlobalsImpl10.b("\u00f2", (Object)class_13094, (long)2252285537990963294L, (long)l) * ((float)Math.PI / 180) - (float)Math.PI));
                    float f3 = -class_3532.method_15362((double)(-GlobalsImpl10.b("\u00f2", (Object)class_13094, (long)2252130226377566780L, (long)l) * ((float)Math.PI / 180)));
                    float f4 = class_3532.method_15374((double)(-GlobalsImpl10.b("\u00f2", (Object)class_13094, (long)2252130226377566780L, (long)l) * ((float)Math.PI / 180)));
                    class_243 class_2432 = ((class_243)((Object)GlobalsImpl10.b("\u00f2", (Object)class_13094, (float)Globals.mc.method_61966().method_60637((3 & 5) != 0), (long)2266162108780269012L, (long)l))).method_1023((double)f2 * 0.3, 0.0, (double)f * 0.3);
                    class_243 class_2433 = new class_243(-f2, class_3532.method_15363(-(f4 / f3), -5.0f, 5.0f), -f);
                    class_243 class_2434 = class_2433;
                    class_2433 = class_2434.method_1021(0.6 / class_2434.method_1033() + 0.5);
                    int n2 = GlobalsImpl11.string19();
                    ArrayList<class_243> arrayList = new ArrayList<class_243>();
                    arrayList.add(class_2432.method_1019(class_2433.method_18805(0.25, 0.25, 0.25)));
                    CallSite callSite = null;
                    class_1536 class_15362 = new class_1536((class_1299<? extends class_1536>)((Object)GlobalsImpl10.b("\u00cc", (long)2264782921140290949L, (long)l)), (class_1937)((Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)2268668847427056303L, (long)l)));
                    int n3 = 3 & 4;
                    Object object = n3;
                    while (object < n) {
                        block23: {
                            Object object2;
                            Object object3;
                            CallSite callSite2;
                            class_2338 class_23382;
                            block19: {
                                Object object4;
                                block20: {
                                    class_23382 = WorldUtils.getBlockPos(class_2432);
                                    callSite2 = GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)2268668847427056303L, (long)l), (Object)class_23382, (long)2269386738069422722L, (long)l);
                                    object3 = 0.0f;
                                    try {
                                        object2 = GlobalsImpl10.b("\u00f2", (Object)callSite2, class_3486.field_15517, (long)2252937540304066681L, (long)l);
                                        if (n2 == 0) break block19;
                                        if (object2 != false) {
                                        }
                                        break block20;
                                    }
                                    catch (class_151 class_1512) {
                                        throw GlobalsImpl10.a(class_1512);
                                    }
                                    object3 = GlobalsImpl10.b("\u00f2", (Object)callSite2, (Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)2268668847427056303L, (long)l), (Object)class_23382, (long)2266440046661811556L, (long)l);
                                }
                                object2 = (object4 = object3 - 0.0f) == 0.0f ? 0 : (object4 > 0.0f ? 1 : -1);
                            }
                            if (object2 > 0) {
                                double d;
                                block22: {
                                    double d2;
                                    double d3;
                                    block21: {
                                        d = class_2432.field_1351 + class_2433.field_1351 - (double)class_23382.method_10264() - (double)object3;
                                        try {
                                            try {
                                                d3 = Math.abs(d);
                                                d2 = 0.01;
                                                if (n2 == 0) break block21;
                                                if (!(d3 < d2)) break block22;
                                            }
                                            catch (class_151 class_1513) {
                                                throw GlobalsImpl10.a(class_1513);
                                            }
                                            double d4 = d;
                                            d3 = d4;
                                            d2 = Math.signum(d4) * 0.1;
                                        }
                                        catch (class_151 class_1514) {
                                            throw GlobalsImpl10.a(class_1514);
                                        }
                                    }
                                    d = d3 + d2;
                                }
                                class_2433 = new class_243(class_2433.field_1352 * 0.9, class_2433.field_1351 - d * 0.5 * 0.2, class_2433.field_1350 * 0.9);
                            }
                            class_1536 class_15363 = class_15362;
                            GlobalsImpl10.b("\u00f2", (Object)class_15363, (Object)class_2432, (long)2266949678537755738L, (long)l);
                            GlobalsImpl10.b("\u00f2", (Object)class_15363, (Object)class_2433, (long)2265232657311264515L, (long)l);
                            callSite = GlobalsImpl10.b("\u00f6", (Object)class_15362, class_12972 -> {
                                boolean bl;
                                block15: {
                                    block16: {
                                        boolean bl2;
                                        block13: {
                                            long l = a ^ 0x2CB1ABC3932EL;
                                            int n = GlobalsImpl11.string19();
                                            try {
                                                block14: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl2 = class_12972.method_49108();
                                                                        if (n == 0) break block13;
                                                                        if (!bl2) {
                                                                        }
                                                                        break block14;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw GlobalsImpl10.a(class_1512);
                                                                    }
                                                                    bl = class_12972.method_5805();
                                                                    if (n == 0) break block15;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw GlobalsImpl10.a(class_1513);
                                                                }
                                                                if (!bl) break block16;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw GlobalsImpl10.a(class_1514);
                                                            }
                                                            bl = class_12972 instanceof class_1542;
                                                            if (n == 0) break block15;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw GlobalsImpl10.a(class_1515);
                                                        }
                                                        if (!bl) break block16;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw GlobalsImpl10.a(class_1516);
                                                    }
                                                }
                                                bl2 = true;
                                            }
                                            catch (class_151 class_1517) {
                                                throw GlobalsImpl10.a(class_1517);
                                            }
                                        }
                                        return bl2;
                                    }
                                    bl = false;
                                }
                                return bl;
                            }, (long)2253117615278407798L, (long)l);
                            try {
                                if (((class_239)((Object)callSite)).method_17783() != class_239.class_240.field_1333) {
                                    arrayList.add(((class_239)((Object)callSite)).method_17784());
                                    return new Rusherhack$48(arrayList, (class_239)((Object)callSite));
                                }
                            }
                            catch (class_151 class_1515) {
                                throw GlobalsImpl10.a(class_1515);
                            }
                            class_2432 = class_2432.method_1019(class_2433);
                            try {
                                object = GlobalsImpl10.b("\u00f2", (Object)callSite2, class_3486.field_15517, (long)2252937540304066681L, (long)l);
                                if (n2 == 0) continue;
                                if (object == 0) {
                                }
                                break block23;
                            }
                            catch (class_151 class_1516) {
                                throw GlobalsImpl10.a(class_1516);
                            }
                            class_2433 = class_2433.method_1031(0.0, -0.03, 0.0);
                        }
                        class_2433 = class_2433.method_1021(0.92);
                        arrayList.add(class_2432);
                        object = ++n3;
                    }
                    try {
                        try {
                            c_4C5DD2 = new Rusherhack$48((List<class_243>)arrayList, (class_239)((Object)callSite));
                            if (n2 != 0) break block24;
                            if (!Setting.string87()) break block25;
                        }
                        catch (class_151 class_1517) {
                            throw GlobalsImpl10.a(class_1517);
                        }
                        bl = false;
                        break block26;
                    }
                    catch (class_151 class_1518) {
                        throw GlobalsImpl10.a(class_1518);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return c_4C5DD2;
    }

    public static Rusherhack$48 method42(class_1676 object, int n) {
        class_1676 class_16762;
        CallSite callSite;
        Object object2;
        class_1676 class_16763;
        long l;
        block5: {
            boolean bl;
            block3: {
                block4: {
                    l = a ^ 0x4F5AED7D4636L;
                    class_16763 = object;
                    object2 = 0.0;
                    callSite = GlobalsImpl10.b("\u00cc", (long)-3416430528824643815L, (long)l);
                    CallSite callSite2 = GlobalsImpl10.b("\u00f6", (long)-3411948759656119196L, (long)l);
                    try {
                        bl = class_16763 instanceof class_1682;
                        if (callSite2 == false) break block3;
                        if (!bl) break block4;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl10.b("\u00f6", (Object)class_1512, (long)-3411986835030512736L, (long)l);
                    }
                    object = (class_1682)class_16763;
                    object2 = GlobalsImpl10.b("\u00f2", (Object)((IMixinThrowableProjectile)object), (long)-3409757985595944174L, (long)l);
                    callSite = GlobalsImpl10.b("\u00cc", (long)-3413253325444511872L, (long)l);
                    class_16762 = class_16763;
                    break block5;
                }
                bl = class_16763 instanceof class_1667;
            }
            if (bl) {
                object2 = 0.05;
            }
            class_16762 = class_16763;
        }
        object = GlobalsImpl10.b("\u00f2", (Object)class_16762, (long)-3416364007123941229L, (long)l);
        CallSite callSite3 = GlobalsImpl10.b("\u00f2", (Object)class_16763, (long)-3417328821399216009L, (long)l);
        return GlobalsImpl10.b("\u00f6", (Object)object, (Object)callSite3, (int)n, (double)object2, (Object)callSite, (long)-3411143249663822633L, (long)l);
    }

    public static Rusherhack$48 decode9(class_1309 class_13092, boolean bl, int n) {
        CallSite callSite;
        CallSite callSite2;
        Object object;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        CallSite callSite6;
        CallSite callSite7;
        long l;
        block20: {
            class_1309 class_13093;
            block17: {
                class_1309 class_13094;
                block18: {
                    CallSite callSite8;
                    block19: {
                        CallSite callSite9;
                        CallSite callSite10;
                        block15: {
                            block16: {
                                l = a ^ 0x66E45801E4E6L;
                                callSite10 = GlobalsImpl10.b("\u00f6", (long)8246971900451080697L, (long)l);
                                class_13094 = class_13092;
                                callSite9 = callSite7 = GlobalsImpl10.b("\u00f6", (Object)class_13094, (boolean)bl, (long)8250175394221792914L, (long)l);
                                try {
                                    try {
                                        if (callSite10 != false) break block15;
                                        if (callSite9 != null) break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw GlobalsImpl10.b("\u00f6", (Object)class_1512, (long)8247808027299596656L, (long)l);
                                    }
                                    return null;
                                }
                                catch (class_151 class_1513) {
                                    throw GlobalsImpl10.b("\u00f6", (Object)class_1513, (long)8247808027299596656L, (long)l);
                                }
                            }
                            callSite9 = callSite7;
                        }
                        try {
                            if (GlobalsImpl10.b("r", (Object)callSite9, (long)8248970550566078960L, (long)l) == GlobalsImpl10.b("\u00cc", (long)8244679591071029019L, (long)l)) {
                                return GlobalsImpl10.b("\u00f6", (Object)class_13094, (int)n, (long)8234297327110505740L, (long)l);
                            }
                        }
                        catch (class_151 class_1514) {
                            throw GlobalsImpl10.b("\u00f6", (Object)class_1514, (long)8247808027299596656L, (long)l);
                        }
                        CallSite callSite11 = GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("\u00cc", (long)8233531793552816058L, (long)l), (long)8234593913862234738L, (long)l), (boolean)(3 >> 1), (long)8247359075366547745L, (long)l);
                        class_1309 class_13095 = class_13094;
                        class_13093 = class_13095;
                        callSite6 = GlobalsImpl10.b("\u00f2", (Object)class_13095, (float)callSite11, (long)8248127955920822480L, (long)l);
                        CallSite callSite12 = callSite7;
                        callSite5 = GlobalsImpl10.b("r", (Object)callSite12, (long)8246721547238792348L, (long)l);
                        callSite4 = GlobalsImpl10.b("r", (Object)callSite12, (long)8246401101493947360L, (long)l);
                        callSite3 = GlobalsImpl10.b("r", (Object)callSite12, (long)8250465843405684965L, (long)l);
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite10 != false) break block17;
                                        if (!(class_13093 instanceof class_746)) break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw GlobalsImpl10.b("\u00f6", (Object)class_1515, (long)8247808027299596656L, (long)l);
                                    }
                                    callSite8 = GlobalsImpl10.b("\u00cc", (long)8244553776913151933L, (long)l);
                                    if (callSite10 != false) break block19;
                                }
                                catch (class_151 class_1516) {
                                    throw GlobalsImpl10.b("\u00f6", (Object)class_1516, (long)8247808027299596656L, (long)l);
                                }
                                if (GlobalsImpl10.b("\u00f2", (Object)callSite8, (long)8234782939233055175L, (long)l) == false) break block18;
                            }
                            catch (class_151 class_1517) {
                                throw GlobalsImpl10.b("\u00f6", (Object)class_1517, (long)8247808027299596656L, (long)l);
                            }
                            callSite8 = GlobalsImpl10.b("\u00cc", (long)8244553776913151933L, (long)l);
                        }
                        catch (class_151 class_1518) {
                            throw GlobalsImpl10.b("\u00f6", (Object)class_1518, (long)8247808027299596656L, (long)l);
                        }
                    }
                    object = GlobalsImpl10.b("\u00f2", (Object)callSite8, (long)8246858357612268997L, (long)l);
                    callSite2 = object[3 ^ 3];
                    callSite = object[4 ^ 5];
                    break block20;
                }
                class_13093 = class_13094;
            }
            callSite2 = GlobalsImpl10.b("\u00f2", (Object)class_13093, (long)8234131534091525466L, (long)l);
            callSite = GlobalsImpl10.b("\u00f2", (Object)class_13093, (long)8234011960816617272L, (long)l);
        }
        object = new class_243((double)(GlobalsImpl10.b("\u00f6", (double)((double)(callSite2 / 180.0f * (float)Math.PI)), (long)8234084428737734518L, (long)l) * (double)0.2f), 0.1, (double)(GlobalsImpl10.b("\u00f6", (double)((double)(callSite2 / 180.0f * (float)Math.PI)), (long)8248776933908045127L, (long)l) * (double)0.2f));
        callSite6 = GlobalsImpl10.b("\u00f2", (Object)callSite6, (Object)object, (long)8246167110946514949L, (long)l);
        reference var15_16 = -GlobalsImpl10.b("\u00f6", (double)((double)callSite2 * (Math.PI / 180)), (long)8248776933908045127L, (long)l) * GlobalsImpl10.b("\u00f6", (double)((double)callSite * (Math.PI / 180)), (long)8234084428737734518L, (long)l);
        CallSite callSite13 = -GlobalsImpl10.b("\u00f6", (double)((double)((callSite + callSite3) * ((float)Math.PI / 180))), (long)8248776933908045127L, (long)l);
        reference var19_18 = GlobalsImpl10.b("\u00f6", (double)((double)callSite2 * (Math.PI / 180)), (long)8234084428737734518L, (long)l) * GlobalsImpl10.b("\u00f6", (double)((double)callSite * (Math.PI / 180)), (long)8234084428737734518L, (long)l);
        CallSite callSite14 = GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("\u00f2", (Object)new class_243((double)var15_16, (double)callSite13, (double)var19_18), (long)8248894429584684889L, (long)l), (double)callSite4, (long)8248543346216688789L, (long)l);
        return GlobalsImpl10.b("\u00f6", (Object)callSite6, (Object)callSite14, (int)n, (double)callSite5, (Object)GlobalsImpl10.b("r", (Object)callSite7, (long)8248970550566078960L, (long)l), (long)8248631850980627975L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    private static Rusherhack$27 method15(class_1309 var0, boolean var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private static Rusherhack$48 field43(class_243 class_2432, class_243 class_2433, int n, double d, Rusherhack$298 enum_DE52A4) {
        double d2;
        double d3;
        int n2;
        CallSite callSite;
        ArrayList<class_243> arrayList;
        long l;
        block15: {
            block16: {
                l = a ^ 0x2E7C7C547299L;
                class_243 class_2434 = class_2432;
                class_2432 = class_2433;
                class_2433 = class_2434;
                int n3 = GlobalsImpl11.invoke132();
                arrayList = new ArrayList<class_243>();
                arrayList.add(class_2433.method_1019(class_2432.method_18805(0.25, 0.25, 0.25)));
                callSite = null;
                n2 = n3;
                try {
                    double d4 = d - 0.0;
                    d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                    if (n2 != 0) break block15;
                    if (d3 == false) {
                    }
                    break block16;
                }
                catch (class_151 class_1512) {
                    throw GlobalsImpl10.a(class_1512);
                }
                n /= 10;
            }
            d3 = 0.0;
        }
        double d5 = d2 = d3;
        while (d5 < n) {
            block19: {
                block20: {
                    double d6;
                    class_243 class_2435;
                    CallSite callSite2;
                    Object object;
                    block17: {
                        block18: {
                            object = GlobalsImpl10.b("r", (Object)Globals.mc, (long)-2015972016625476476L, (long)l);
                            class_238 class_2384 = ((class_238)((Object)GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)-2015972016625476476L, (long)l), (long)-1999935938927365764L, (long)l))).method_18804(class_2432).method_1009(1.0, 1.0, 1.0);
                            class_243 class_2436 = class_2433;
                            callSite2 = GlobalsImpl10.b("\u00f6", (Object)object, (Object)class_2436, (Object)class_2436.method_1019(class_2432), (Object)class_2384, class_12972 -> {
                                boolean bl;
                                block5: {
                                    block6: {
                                        long l = a ^ 0x2B25A97105F1L;
                                        int n = GlobalsImpl11.string19();
                                        try {
                                            try {
                                                bl = class_12972.method_7325();
                                                if (n == 0) break block5;
                                                if (!bl) {
                                                }
                                                break block6;
                                            }
                                            catch (class_151 class_1512) {
                                                throw GlobalsImpl10.a(class_1512);
                                            }
                                            return (4 ^ 5) != 0;
                                        }
                                        catch (class_151 class_1513) {
                                            throw GlobalsImpl10.a(class_1513);
                                        }
                                    }
                                    bl = false;
                                }
                                return bl;
                            }, (double)1000.0, (long)-2014499490482676614L, (long)l);
                            try {
                                if (n2 != 0) break block17;
                                if (callSite2 == null) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1513) {
                                throw GlobalsImpl10.a(class_1513);
                            }
                            class_243 class_2437 = class_2433;
                            callSite = GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)-2017441034684167724L, (long)l), (Object)new class_3959(class_2437, class_2437.method_1019(class_2432), class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)((Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)-2015972016625476476L, (long)l))), (long)-2000521198587589016L, (long)l);
                        }
                        callSite2 = callSite;
                    }
                    try {
                        if (((class_239)((Object)callSite2)).method_17783() != class_239.class_240.field_1333) {
                            arrayList.add(((class_239)((Object)callSite)).method_17784());
                            return new Rusherhack$48(arrayList, (class_239)((Object)callSite));
                        }
                    }
                    catch (class_151 class_1514) {
                        throw GlobalsImpl10.a(class_1514);
                    }
                    class_2433 = class_2433.method_1019(class_2432);
                    try {
                        if (n2 != 0) break block19;
                        if (enum_DE52A4 == Rusherhack$298.THROWN_ITEM) {
                        }
                        break block20;
                    }
                    catch (class_151 class_1515) {
                        throw GlobalsImpl10.a(class_1515);
                    }
                    object = WorldUtils.getBlockPos(class_2433);
                    CallSite callSite3 = GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("\u00f2", (Object)GlobalsImpl10.b("r", (Object)Globals.mc, (long)-2017441034684167724L, (long)l), (Object)object, (long)-2016194897456612871L, (long)l), class_3486.field_15517, (long)-1999747101452426494L, (long)l);
                    try {
                        class_2435 = class_2432;
                        d6 = callSite3 != false ? 0.8 : 0.99;
                    }
                    catch (class_151 class_1516) {
                        throw GlobalsImpl10.a(class_1516);
                    }
                    class_2432 = class_2435.method_1021(d6);
                }
                class_2432 = class_2432.method_1031(0.0, -d, 0.0);
                arrayList.add(class_2433);
            }
            d5 = ++d2;
        }
        return new Rusherhack$48((List<class_243>)arrayList, (class_239)((Object)callSite));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[156];
        f = new String[156];
        GlobalsImpl10.b();
        d = new HashMap(13);
        long l = a ^ 0x6E8569A9D4C5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "_\u0018\u00bf\u00d8=E-I\u001aP\fo\u00fe\u00c2\u00a7\u00a5";
        int n2 = "_\u0018\u00bf\u00d8=E-I\u001aP\fo\u00fe\u00c2\u00a7\u00a5".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[2];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A03;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/GlobalsImpl10", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GlobalsImpl10.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = GlobalsImpl10.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 1;
            case 2 -> 32;
            case 3 -> 30;
            case 4 -> 6;
            case 5 -> 50;
            case 6 -> 22;
            case 7 -> 44;
            case 8 -> 23;
            case 9 -> 13;
            case 10 -> 28;
            case 11 -> 2;
            case 12 -> 42;
            case 13 -> 0;
            case 14 -> 18;
            case 15 -> 40;
            case 16 -> 57;
            case 17 -> 52;
            case 18 -> 20;
            case 19 -> 61;
            case 20 -> 47;
            case 21 -> 5;
            case 22 -> 31;
            case 23 -> 49;
            case 24 -> 21;
            case 25 -> 24;
            case 26 -> 11;
            case 27 -> 27;
            case 28 -> 10;
            case 29 -> 58;
            case 30 -> 55;
            case 31 -> 38;
            case 32 -> 33;
            case 33 -> 62;
            case 34 -> 19;
            case 35 -> 63;
            case 36 -> 36;
            case 37 -> 51;
            case 38 -> 41;
            case 39 -> 8;
            case 40 -> 17;
            case 41 -> 39;
            case 42 -> 37;
            case 43 -> 16;
            case 44 -> 54;
            case 45 -> 59;
            case 46 -> 26;
            case 47 -> 35;
            case 48 -> 4;
            case 49 -> 29;
            case 50 -> 25;
            case 51 -> 60;
            case 52 -> 15;
            case 53 -> 43;
            case 54 -> 9;
            case 55 -> 34;
            case 56 -> 12;
            case 57 -> 56;
            case 58 -> 3;
            case 59 -> 46;
            case 60 -> 48;
            case 61 -> 14;
            case 62 -> 45;
            default -> 53;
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
        GlobalsImpl10.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "hRlDkrhR{\u0018g}r\u0019{\u0006ghuh*^5";
        objectArray[1] = Double.TYPE;
        GlobalsImpl10.f[1] = "java/lang/Double";
        objectArray[2] = "1>\u0006E\u001f&1>\u0011\u0019\u0013)+u\u0011\u0007\u0013<,\u0004ARGv{8\u001e\n\u0001<\u0000iFY";
        objectArray[3] = "~i<\u0011QS~i+M]\\d\"+S]IcS~\f\u0004";
        objectArray[4] = "_&$WDu_&3\u000bHzEm3\u0015HoB\u001cbJ\u001a$";
        objectArray[5] = "5+\u0013#\u001b\u00125+\u0004\u007f\u0017\u001d/`\u0004a\u0017\b(\u0011T;GK";
        objectArray[6] = "\\\\eek\u000b\\\\r9g\u0004F\u0017r'g\u0011Af\"z6";
        objectArray[7] = "|GoL^=|Gx\u0010R2f\fx\u000eR'a},V\u0005";
        objectArray[8] = "$<PC\u0014h8&R\u001f\u000e|(%\u0019\u000e\nt. CC\u0007m\"`B\u0019\u000fq8``\u0002\u0014q/\u001bC\u0004\nn";
        objectArray[9] = "W\"I\u0015v\tW\"^Iz\u0006Mi^Wz\u0013J\u0018\u000f\b\"DZ+\\Hh?\u000bs\r";
        objectArray[10] = "+yQ\u001c1<7cS@+('`\u0018Q/ !eB\u001c\u0214";
        objectArray[11] = "qu\u001cP5#qu\u000b\f9,k>\u000b\u001299lOYHo\u007f";
        objectArray[12] = "e\u0005ao46e\u0005v389\u007fNv-8,x?$s`h";
        objectArray[13] = "mL>\u0018X>mL)DT1w\u0007)ZT$pvx\u0005\r";
        objectArray[14] = "FZ\u0012{FKXR\b4\u000eKBX\u0010s\u0007P\u0002k\u0016\u007f\fWOZ\u0010\u007f";
        objectArray[15] = "LK:#BmLK-\u007fNbV\u0000-aNwQq}4\u00192";
        objectArray[16] = "e%W%v\u0002e%@yz\r\u007fn@gz\u0018x\u001f\u00102.R/#Ojh\u0018Ts\u001a=+";
        objectArray[17] = "\u00067H~OO\u00067_\"C@\u001c|_<CU\u001b\r\u000fd\u001a\u0010";
        objectArray[18] = "\u0005^j\u0002\u0007T\u0005^}^\u000b[\u001f\u0015}@\u000bN\u0018d(\u0014\\\u000f";
        objectArray[19] = "\u00024q sD\u001e.s|iP\u000e-8mmX\b(b \u0447";
        objectArray[20] = Integer.TYPE;
        GlobalsImpl10.f[20] = "java/lang/Integer";
        objectArray[21] = "I`MAj[I`Z\u001dfTS+Z\u0003fATZ\u000b\\>";
        objectArray[22] = "\r<{.\bG\u00134aaj[\u0014)";
        objectArray[23] = "Rgf:pLYhwu\u0011BRcs/";
        objectArray[24] = Boolean.TYPE;
        GlobalsImpl10.f[24] = "java/lang/Boolean";
        objectArray[25] = "\u001f\u0005Um$\u0017\u0003\u001fW1>\u0003\u0013\u001c\u001c :\u000b\u0015\u0019Fm7\u0012\u0019Yu/9\u0000\u0011\u001bA";
        objectArray[26] = "\u001c7~=z\r\u001c7iav\u0002\u0006|i\u007fv\u0017\u0001\r9*\"]";
        objectArray[27] = "O\u0017P{\u0006$O\u0017G'\n+U\\G9\n>R-\u0017l]x";
        objectArray[28] = "Xn|\u001bQ\u001aDt~GK\u000eTw5VO\u0006Rro\u001b\u0284";
        objectArray[29] = "I+.[=+I+9\u00071$S`9\u001911T\u0011k@a";
        objectArray[30] = "Bc\u0014zX*Bc\u0003&T%X(\u00038T0_YQa\u0006u";
        objectArray[31] = Void.TYPE;
        GlobalsImpl10.f[31] = "java/lang/Void";
        objectArray[32] = "7BM-#o7BZq/`-\tZo/u*x\b1w?";
        objectArray[33] = "X\u0002[X&]S\rJ\u0017EPF\u000b";
        objectArray[34] = "lx.4\r-lx9h\u0001\"v39v\u00017qBk)P}";
        objectArray[35] = Float.TYPE;
        GlobalsImpl10.f[35] = "java/lang/Float";
        objectArray[36] = "\fNTxS2\fNC$_=\u0016\u0005C:_(\u0011t\u0013c\ri";
        objectArray[37] = "\u0016\u000eANX\u0002\n\u0014C\u0012B\u0016\u001a\u0017\b\u0003E\u0005\u001cRU\u0005^\u0003\u0010\u0012ANy\u0012\r\bO\u000eM";
        objectArray[38] = "\u0017D\u0019<#\u001b\u0017D\u000e`/\u0014\r\u000f\u000e~/\u0001\n~\\+|@";
        objectArray[39] = "(#\u0014<\u0002p(#\u0003`\u000e\u007f2h\u0003~\u000ej5\u0019Y%X ";
        objectArray[40] = "E=\u001cdwfY'\u001e8mrI$U)izO!\u000fd\u017b";
        objectArray[41] = "2_\u0000tG\u001a.E\u0002(]\u000e>FI9Y\u00068C\u0013t\\\u0002-AI;";
        objectArray[42] = "aQ2\u0007.x}K0[4lmH{J0dkM!\u0007\u042b";
        objectArray[43] = "\u001c+";
        objectArray[44] = "yo\u000eOc\u000feu\f\u0013y\u001buvG\u0002}\u0013ss\u001dO\u0167";
        objectArray[45] = "&\u000f2`' &\u000f%<+/<D%\"+:;5wysp";
        objectArray[46] = "v`u\u001e\u0000wv`bB\fxl+b\\\fmkZ0\b],";
        objectArray[47] = "K~|{3sK~k'?|Q5k9?iVD9bg(";
        objectArray[48] = "#xuM\u0000b#xb\u0011\fm93b\u000f\fx>B8P^:";
        objectArray[49] = "8=e\u0007\r\"8=r[\u0001-\"vrE\u00018%\u0007(\u001aS\u007f";
        objectArray[50] = "\u0000\u0001\u000bz\u007f\\\u0000\u0001\u001c&sS\u001aJ\u001c8sF\u001d;Nf$\r";
        objectArray[51] = "\u0011+ut\u0018W\r1w(\u0002C\u001d2<9\u0006K\u001b7ft\u00a0";
        objectArray[52] = "@-\r2\u0014?v\b\r2\u0003cz\u0007\u0017y\u0003}z\u0012\u0010\bQ#-YX";
        objectArray[53] = "H-uNIxH-b\u0012EwRfb\fEbU\u00170W\u0012%";
        objectArray[54] = "zN\n7\u001f\bzN\u001dk\u0013\u0007`\u0005\u001du\u0013\u0012gtO.GR";
        objectArray[55] = "i~\u0012\":+i~\u0005~6$s5\u0005`61tD_>`z";
        objectArray[56] = " 9\u000eY<\u0013 9\u0019\u00050\u001c:r\u0019\u001b0\t=\u0003KAfL";
        objectArray[57] = "}OLh\u0016\u001caUN4\f\bqV\u0005%\b\u0000wS_h\u0005\u0019{\u0013J%\u0007\faND4\u0017GwS_/\u0010\u0010<tf/\u001c\u0000|iC4\u000b\u001es_G#4\u001b}WN%\u0010\u0000~X";
        objectArray[58] = "xt\u0003\u0019CVcnLU%Bvv^\u000fIp\":\u0001Y\u0014' n\u0001\u0007[\u0017~iThAUz6T\u0012\u0015U+j>";
        objectArray[59] = "d\u0003i_l*j\u000fbI\u0005>z^aKR`+\u000b>'uhuRoG;>uS";
        objectArray[60] = "$r,\u001e . d<\u0013\u001f  x9OHpx-f#z)0(bC~? %";
        objectArray[61] = "J\ra)\rE\u000bMkyfL\u001a\bPw\u0001H\u0014,}hf\u0018\u0013KumVF\u0014\u001e\u001a)\u001dL\u0010\u0005d~\u0006[\u0019t";
        objectArray[62] = "\tI Ck8\u000eM#O\u000b\u0138rT!Gh8\u0012S%Dd";
        objectArray[63] = "\u0019\u0013QE&\u001dT@F\u001dO=g%{9\t<q>|?\fs\u0019\u0013QE&\u001dT@F\u001d";
        objectArray[64] = "G\bxom\u0002\u0019\u000f-\u0000v_\u0000\f lD\u000bDW~\u0000*YES\u007f8mI\u001d\fG9x\u000bCT\u007f~hS\u001cl~k*\rDT9{rR|W#?|LL\t$j\u0013";
        objectArray[65] = "o_*X\u0010oaS!Ny{q\u0002\"L.%.Tz \t-~\u000e,@G{~\u000f";
        objectArray[66] = "\f_I`>fHTJaSo\u0019M\u0012`?]M\fI9i\nMZK8k2\nJ\u0013gSm\t\u000b\u0003<c5KI\u000f\u0007";
        objectArray[67] = "+\u0012d\u0011W$u\u00151~Gu}\u00127)\u0010/-O[GB-/Nc\u0000Rup";
        objectArray[68] = "\u0016\u001a\u0015qw\u0006\u0019\u001f\t/\u0010\bK\u001e\u0013p|:\u0019YI*\u0010\u0002Y\u0007I&v\u0014\u0018\u0001\u000b\u0017";
        objectArray[69] = "$\b8O,\u0006vL>\u0015I\\v\u000ff\u0017%n\"C>Ot9+\u000b`\u0016.R$\u000e|HI\u0002\u007fLi\u000ey\\x\u0019\u0006K-\u0006t\r6\u0015*S\u001bB=\u0017tId\fk\u001d+9*\u00028@.\u0002b\nwAI\u0000pJ9HqG`\u0012fp ^\"\u0018d\u00199I&B\u0006";
        objectArray[70] = ",\b=*jv*\u001fz<[|;\u0011f)7NhU8ud\u00199\u0012ctj\u007f/Se6[~+Wwuk&i\u0015{N";
        objectArray[71] = "P)'\u007fU*\u001e\u007f- %0\fn %I\u0002X\"pz\u0019UZv\u007f-[e\u0004q*B\u0014n\u0006/0=Z8\fp@";
        objectArray[72] = "bYshn+|\u0019b$\u0001tiYbrmF9\u00159+\u0001vy\u001fs.1.;]\u007f\u0015:u;J|%drn%";
        objectArray[73] = "^$\u0004hdzP(\u000f~\rn@y\f|Z0\u001b$W\u0010}8Ou\u0002p3nOt";
        objectArray[74] = "E\u001f\r\u001ayAJ\u001a\u0011D\u001eO\u0018\u001b\u000b\u001br}HWSA\u001eE\n\u0002QMxSK\u0004\u0013|";
        objectArray[75] = "\u001fnaJ\\#G-aN\u0007\\C9yR\u000b0qi:\u000eWl&$=\\\r6Fjk\\\f\\I+`\b]:_jfJl";
        objectArray[76] = "\u0006,~\u0010`\u0001\u0000lq\nP\u0016eue\u0018;\u0007\u001c&r\u00036\u007f\u0006|w\u000b(\u0006Ukl\u0006P";
        objectArray[77] = " \u0018E\u0016~\u0003)\u0006J\u0010\u0006\u0104L\u0016KPlP/B\u0011Ib>";
        objectArray[78] = "aT[S5%<P\u001dK\u000e*9@\u0005UY}c\u0011Q97=bGZXj9$_";
        objectArray[79] = "\u0018`\u00119\u0010H\u0017e\rgwFEd\u00178\u001bt\u0014)NgG#Gg\u0012eFEQ&\u0014'w";
        objectArray[80] = "\u0012T}\tm\u0010\u000bNl\u0001]\u04eah\u0014}UbWPSm\r=";
        objectArray[81] = "V?\u0013p\u0016(\b8F\u001f\u0006y\u0000?@HQ#Pc,&\u0003!Rc\u0014a\u0013y\r";
        objectArray[82] = "g<>o\u000e\u0010*o)7g\"\u0018\u000b\u0013\r!)\u0019\r\u0019\u0017gA5;i;\t\ff,1";
        objectArray[83] = "\u0016\u0018Cs\u001f\u007f\r\u0002\f?yk\u0018\u001a\u001ee\u0015YN]C=E\u000eN\u0002Am\u0007>\u0010\u0005\u0014\u0002\u001d|\u0014Z\u0014xI|E\u0006~";
        objectArray[84] = "5q9\u001d:6t:i\nJnd4i\u001d&\\0u6Dq\u000bp(9G'lqu9CJ1r'n\u000b4fi0gz-v392Ju4q5\t";
        objectArray[85] = "V{fLs\t\b|3#hT\u0011\u007f>OZ\u0000U%a#6]Rp'\u0013hZ\u0007\u001fbG2V\u0013/<@g9";
        objectArray[86] = "\u0006n#\u001827\u000b22E\rc\r8-\u0013Z4ShtO\rgW?.@7j\u000b.s";
        objectArray[87] = "\u0016npm\u0004\u0015\u0018b{{m\u0001\b3xy:_Ro-\u0015\u001dW\u0007?vuS\u0001\u0007>";
        objectArray[88] = "~\u0010-\u0005\u0007)w\u000e\"\u0003\u007f\u0552\u0012\u001e#C\u0015zqJyZ\u001b\u0014";
        objectArray[89] = "\u000e)!&z=\\'u!\u000b0\f$Kuk>\u0004)s\u007fg\"\u000fH$encQ.2$h!`";
        objectArray[90] = "o\u001c2U/\u0017x\f3\u0007\u0011\u05f4\u001d\u001cn\bx\u001b}\u001b \u0007,zp\u001fg\u001b*\u0005q]>\u0012\u0011\u0015b\u0007e[w\u0003#\u0001'j";
        objectArray[91] = "\u0000ogT \u001e\u00187e\rF\u0011\u001b:&\u0006=oKfg\u0014\"\u001f\u000fa>\u000f:o";
        objectArray[92] = "\u0002L9Uy*\u001bV(]I\u0493x\f9\tvm@K)Q)";
        objectArray[93] = "C\u007f\u000f\u0011Bs\u0007t\f\u0010/zVmT\u0011CH\u0002,\u000fH\u0014\u001f\\l\u000e\u0007\u0014/\u0004.L\u000b/xF+EM\u001f \u0004iIvHb\u0001`\u000fF\u0010 Cl4\u0011R%J*\u0004I\u0010gF\u0011";
        objectArray[94] = "\u0001A_\u0005\u0007x\u0006E\\\tg\u039fz[D\u0007_e\u0018G\t\u0014\u0007\u0018";
        objectArray[95] = "<J6c$j\"\n'/K=#K.z0P5V z*h?Z<qK?%S}/-)dU?\u001e";
        objectArray[96] = ">M\u0012N$~l\tT^<\u001eb\u0019\u0014P>rPKW\nc\u001ej\u0014\u0011Z7}>N\bTYyzN\u0019\u000bi!8\f\u00150";
        objectArray[97] = "\r#aA^G\u0013cp\r1\u0018\u0006#p[]*Uf)\u00011\u0012\u0014:*\rW\u0004U<h<";
        objectArray[98] = "\u0018.@[c\u001d\u0016\"KM\n\t\u0006sHO]WZ\"\u0017#z_\t\u007fFC4\t\t~";
        objectArray[99] = "cJ2\u001cj\u0011=MgsqL$Nj\u001fC\u0018`\u00156s-Ja\u00115KjZ9N\r";
        objectArray[100] = "l\u0003{n4?;\u0018lgE$;\u0004tn)\u0016o@.7yA;\u0018mc+\"oBtmE";
        objectArray[101] = "\u0017\u0015&XFkI\u0012s7]6P\u0011~[ob\u001cA!\n8bGH&\u000f\u0000%W\u0010y7\u00010\u0015N!\u000fF M\u0011\u0019\u000eSb\u0013I!IC:Lq\"S\u00074RA|TR[";
        objectArray[102] = "whg#\bIh-!!g\u03cf\noi\u007f\u000e\u0013jh'pZren='V\u0014s/;eg";
        objectArray[103] = "1\u001c8G:\u0019?\u00103QS\r/A0S\u0004Sw\u0011l?#[ M>_m\r L";
        objectArray[104] = "P\u0013$P==^\u001f/FT)NN,D\u0003w\u0013\u0018v($\u007fAB\"Hj)AC";
        objectArray[105] = "z-d\".t}ckvOqi`f,#C9,8zs\u0014tagq/)~ =5O{d{b*wqhgiK";
        objectArray[106] = "(r\u0005\u001ae\u000f1h\u0014\u0012U\u01bcRl\u0013E$Kb4Q\u0007(";
        objectArray[107] = "\u001cy\u001cD4rCj_\u0015_,AiC\u0019\b{\u001e4\u0018ue:MgV\u0018#(Lv";
        objectArray[108] = "S\u0014J1\nu\u0001K\r0\u000b\u0012\u000bII/\u0011\u007f%BK\u0007\b{\u0014NK9r+\u0001\u0016\bpJl\u0011NWH";
        objectArray[109] = "5X\\\u0005R*5\u001d\u0018\u0000i\u01b5L\u000e\u001e\u0003S`*\u0018_\u0005\u0011Q(\u0013\u0000Z\u0003+|\u0013Q\u0006i";
        objectArray[110] = "Zr\u000fz\u001e2\\2\u0000`.\u01de9.\u0002{S#\u00030Bj\u001fLV7\u001b0\u001f*@v\u001dr.6@#\u001b:Q/Z2\u0013\n";
        objectArray[111] = "\u00017x=Z\u001d^$;l1C\\''`f\u0014\u0002t~\f\\P\u0005;xs]\u0012\\2";
        objectArray[112] = "6]\t~z*0\u001d\u0006dJ\u00bbU\\\u001c1%*e\u0002\u001bdJo1X\u0017pz16\rxc*-?\t\u001b7p41gAeskm_\u0006u+4UX\u0015dw=;\u0015Fs/T)\u0001Fb,.;[ApJ";
        objectArray[113] = "G\u0018\t\r~\u0016MCSR\u0001EMD]\u0003V\u0012\u0011\u0014\u0000P\u0001@L\u0014\u0003Wk\u0017\u0012ND";
        objectArray[114] = "5[Gyg} C\u0006h^i1O{-5+o\u0011Cj%s0)B\u007fg-h\u0011\u0005o?rP";
        objectArray[115] = "J\b\u00181\b\b\u0014\u000fM^\u0013U\r\f@2!\u0001IV\u0016^M\\N\u0003Yn\u0013[\u001bl";
        objectArray[116] = "d\"\bI(L|z\n\u0010NSw~P\u001a\u0019\u0000&*\fv<\f*,R\u0007$T(u";
        objectArray[117] = "\u0012{')(\tL|rF8XD{t\u0011o\u0002\u0014%\u0018\u007f=\u0000\u0016' 8-XI";
        objectArray[118] = "R\u0012Zl:g\f\u0015\u000f\u0003!:\u0015\u0016\u0002o\u0013nQL\\\u0003}<PI];:,\b\u0016e8 h\u0006\bUf'=i";
        objectArray[119] = "p\u0001b7TVpD&2o\u03f6\tW 1U\u001coAa7\u0017-";
        objectArray[120] = ",\u001bu\f!m-\u001b&\u0013bTpO5\u0010}8B\u001dv@#Tk\u0013+\u0019{4l]$M\u001a;jGsA|-+A1p";
        objectArray[121] = "\u0010\u0005DM\\\u0015\u0005\u001d\u0005\\e\u0001\u0014\u0018\u001e]\u0000zL\u001cA\u001f]B\u000b\f\u0019@eC\u001eNG\u0018]\u0004\u000e\u0016\u0018 ";
        objectArray[122] = "wY>-[!)^kB@|0]f.r(t\u0007:B\u001czu\u00029z[j-]\u0001{N(s\u00059<^p,=8)\u001c.t\u0005\u007f9DqL\u0006e}Jo|Xb(%";
        objectArray[123] = "S$H\u0006\u001c\u007f\r#\u001di\u0007\"\u0014 \u0010\u00055vPyFiY+W/\tY\u0007,\u0002@L\r] \u0016p\u0012\n\bO";
        objectArray[124] = ")X;OMd0B*G}\u03d5S\u001e=@@r=SnW\u0018";
        objectArray[125] = "LLf\u001fO;\n^g\u000e>3\u001bHk\u001bR\u0001F\u000f2B>l\r[l\r@;\u0016Le|\u0002oFS{AC$\u0016D\u000b";
        objectArray[126] = "#sh\u0005=3|`+TVm~c7X\u0001: 4o4j|fw/V;n{r";
        objectArray[127] = "+\u0001\u0001\u000eJf>\u0019@\u001fs`$\b=Z\u00180qK\u0005\u001d\bh.s\u0004\bJ6vKC\u0018\u0012iN";
        objectArray[128] = "\u0000q\u0017z\u0004d\u001e1\u00066k;\u000bq\u0006`\u0007\t]3Z:V^\u0001p\\vPnY2\u001ezk";
        objectArray[129] = "\u0016)\u000ft\\1\u00031Nee5\u0014 3 \u000egLc\u000bg\u001e?\u0013[\nr\\aKcMb\u0004>s";
        objectArray[130] = "D\u0010OgL>ZP^+#aO\u0010^}OS\u0019R\u0002'\u001f\u0004E\u0011\u0004k\u00184\u001dSFg#";
        objectArray[131] = "\u0019h%g2W\u0013areR\u0006\tkyl\u0005TY8!1R\u0018\u0015g'`o\u0012T=c";
        objectArray[132] = "2\u0018\u0007n_F<\u0014\fx6R,E\u000fza\fv\u0017[\u0016F\u0004#I\u0001v\bR#H";
        objectArray[133] = "NgP\u00109GI)_DXB]*R\u001e4p\u000bo\u000fFd'@n\\\u00182G\u000e8\\\u0019XHO3\bH>^\u000e5Jy";
        objectArray[134] = "\u0016\u0001U\n\\gXNQ\u000faoI]O\u001f68\u0013\u000b\u0010s_0VI\u0016\u0015\u0011\u007fRL";
        objectArray[135] = "gT!97Cy\u00140uX\u001clT0#4.<\u0019atX\u000b0\u0014o\")\u0013h\u00166D&HcA1$!\u0006l\u0015P";
        objectArray[136] = "\u0016\u001f|\u0012\u0015UI\f?C~\u0000G\u001e'D\u00122\u0014[v\u001d@eP\u0007|GO\nV\u0010;Q~";
        objectArray[137] = "EOyy99KCroP-[\u0012qm\u0007s\u0004D$\u0001 {T\u001e\u007fan-T\u001f";
        objectArray[138] = "T>\fu\u001buU|U| oT?TcL]\u0000|\u000b4\u001b\n\u0007rJ}\u001dlI=Nx ";
        objectArray[139] = "EGD\u0002\u0002mBCG\u000eb\u01dd>N\\\u0004X<XX\u001d\u0002\u001a\r";
        objectArray[140] = "\r<BPh=\u000b|MJX\u04d6n`OQ%,T~\u000f@iC\u0003fJJ6 W<SDX?\b8_F\"-R?M ";
        objectArray[141] = "\u000b!\u00176\u0001kFr\u0000nhBh\f0Qh:Y&@b\u0006w\n1\u0018";
        objectArray[142] = "RC\nEZ'\u0006\tN\n\u001e\u0016\u000e\u0015K\u0015Gz<G\fL\u0010'kCSJOh[\u001dT\u001f ";
        objectArray[143] = "@?}zzx^\u007fl6\u0015'K?l`y\u0015\u0018{07\u0015/F:fiv{\u001c#h\u0007";
        objectArray[144] = "pu\u001e\"Et~y\u00154,`n(\u00166{>6}HZ\\6a$\u0018:\u0012`a%";
        objectArray[145] = "xT\u000bg\u0015`y\u0016Rn.zxUSqBH,\u0016\f&\u0012\u001f.M\fyP/pJY\u0016";
        objectArray[146] = "%WQ\u000fr(tEL\n\u000e/tTH\u0011b\u001d$\u0018\u0012G\u000e{\"O\u0015\u0006q5tEJv";
        objectArray[147] = "\u0017)\u000eE\u00126F;\u0013@n1F*\u0017[\u0002\u0003\u0015nK\u0003n*\u001a4\u001e]\u000e-T;J<";
        objectArray[148] = "\u0004\u00186'y>ESf0\tfU]f'eT\u0001\u001c9~6\u0003SA;z1i\u0004\u001fa=\tlGD<qoz\u0006B~@";
        objectArray[149] = "{.[\"\u000fd5xQ}\u007f~'i\\x\u0013Ls-\u0004.\u007f\"!,\u0003'Ge1t\\\u001fFps*\u0004'\u0001`+u<&\u0014\"u-\u0004a\u0004z*\u0015\r$\u0018&:jCr\u0012yJ";
        objectArray[150] = "$v\u0007\u007fpAv2\u0001%\u0015\u001bvqY'y)'<\bq*~+u_&r\u0015$pCx\u0015Oj3\t'.\u0007b|\b@x\u0003#|\u0002?yAzu9";
        objectArray[151] = "w\u0012;n\b+3\u00198oe\"b\u0000`n\t\u00106A;6YG6\u001796]\u007fq\u0007aie rFq2Ux0\u0004}\t";
        objectArray[152] = "*\u00113y3\u001b~[w6w*vGr).FD\u0013>vx\u001a\u0013\u0011jv&T#Om#I";
        objectArray[153] = ":\naF<C$\u0011\u007fVYH1u1Tb\u001c1EnG!M";
        objectArray[154] = "S[]\u0000,\u0015]WV\u0016E\u0001M\u0006U\u0014\u0012_\u0011W\u000ex5WB\n[\u0018{\u0001B\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[155] = "6\u0016xIe_p\u0004yX\u0014Wa\u0012uMxe5Q*\u0016.2m\t+R}Vb\u0002.@\u0014P5QtZyBj\u0000g*";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl10.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl10.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = GlobalsImpl10.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl10.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl10.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl10.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl10.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl10.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl10.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl10.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl10.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl10.f(1674845716924240L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = GlobalsImpl10.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl10.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl10.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl10.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl10.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl10.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl10.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl10.f(1674845716924240L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl10.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl10.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl10.f(1674845716924240L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == 'o' || c == '\u00cc' || c == '\u00e7') {
                field = GlobalsImpl10.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl10.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GlobalsImpl10.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GlobalsImpl10.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

