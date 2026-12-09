/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2480;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5537;
import net.minecraft.class_9276;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9837;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$147;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$57
extends Rusherhack$147 {
    public final /* synthetic */ ExtraTooltips field57;
    private static final long a;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final Object[] n;
    private static final String[] o;

    public Rusherhack$57(ExtraTooltips object) {
        Rusherhack$57 c_559C8D = object2;
        Object object2 = object;
        object = c_559C8D;
        Object object3 = ((Rusherhack$57)object).field57 = object2;
    }

    private static /* synthetic */ boolean lambda$new$0(ExtraTooltips object, class_1799 object2) {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x4C6AA214D92BL;
                int n = RusherhackImpl33.field535();
                ExtraTooltips module_1A2A56 = object;
                object = object2;
                object2 = module_1A2A56;
                try {
                    try {
                        try {
                            try {
                                bl = (Boolean)((ExtraTooltips)object2).field482.getValue();
                                if (n == 0) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$57.a(class_1512);
                            }
                            bl = ((class_1799)object).method_7909() instanceof class_5537;
                            if (n == 0) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$57.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$57.a(class_1514);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$57.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public int method_32661(class_327 object) {
        int n;
        int n2;
        int n3;
        long l;
        block6: {
            int n4;
            block4: {
                block5: {
                    l = a ^ 0x5CB68E4024DBL;
                    Rusherhack$57 c_559C8D = class_23712;
                    class_2371<class_1799> class_23712 = object;
                    object = c_559C8D;
                    class_23712 = ((Rusherhack$57)object).field239();
                    int n5 = RusherhackImpl33.field535();
                    try {
                        try {
                            n3 = 5 >> 2;
                            n2 = class_23712.size() / 9;
                            n4 = class_23712.size() % 9;
                            if (n5 == 0) break block4;
                            if (n4 != 0) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$57.a(class_1512);
                        }
                        n = 3 ^ 3;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$57.a(class_1513);
                    }
                }
                n4 = 1;
            }
            n = n4;
        }
        int n6 = Math.max(n3, n2 + n);
        return (int)(Rusherhack$57.b("a", (int)31418, (long)(0x6A26A54314CC4FC0L ^ l)) + 18 * n6);
    }

    public class_2371<class_1799> field239() {
        long l = a ^ 0x36178E2F1710L;
        Rusherhack$57 c_559C8D = this;
        class_9276 class_92762 = (class_9276)((Object)c_559C8D.field361().method_58695(class_9334.field_49650, (class_9331)((Object)class_9276.field_49289)));
        class_2371<class_1799> class_23712 = class_2371.method_10213(class_92762.method_57426(), class_1799.field_8037);
        int n = 3 ^ 3;
        Object object = this = class_92762.method_57421().iterator();
        while (true) {
            if (!object.hasNext()) break;
            class_1799 class_17992 = (class_1799)this.next();
            object = this;
            class_23712.set(n, class_17992);
            ++n;
        }
        return class_23712;
    }

    @Override
    public int string2() {
        long l = a ^ 0x4BDCA00D64C9L;
        return this.field57.field156.getValueRGB();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void field618(class_332 class_3322, Matrix3x2fStack matrix3x2fStack, double d, double d2, double d3, double d4) {
        block107: {
            int n;
            CallSite callSite;
            Rusherhack$57 c_559C8D;
            long l;
            block108: {
                CallSite callSite2;
                block92: {
                    CallSite callSite3;
                    block106: {
                        int n2;
                        int n3;
                        CallSite callSite4;
                        CallSite callSite5;
                        block91: {
                            Object object;
                            reference v1;
                            int n4;
                            block89: {
                                Object object2;
                                block87: {
                                    block88: {
                                        l = a ^ 0x2DA275DB37A4L;
                                        c_559C8D = this;
                                        var7_9 -= var3_7;
                                        var9_10 -= var5_8;
                                        callSite2 = Rusherhack$57.e("\u00ef", (long)324938357742055017L, (long)l);
                                        Rusherhack$57.e("y", (Object)var2_6, (long)331135947964896045L, (long)l);
                                        Rusherhack$57.e("y", (Object)var2_6, (float)((float)var3_7), (float)((float)var5_8), (long)331560371827657918L, (long)l);
                                        Rusherhack$57.e("y", (Object)var2_6, (float)Rusherhack$57.e("y", (Object)c_559C8D, (long)331041975070770348L, (long)l), (float)Rusherhack$57.e("y", (Object)c_559C8D, (long)331041975070770348L, (long)l), (long)331365763441827128L, (long)l);
                                        callSite5 = Rusherhack$57.e("y", (Object)c_559C8D, (long)324392463837946083L, (long)l);
                                        try {
                                            try {
                                                n4 = 3 & 5;
                                                v1 = Rusherhack$57.e("y", (Object)callSite5, (long)332380181991945459L, (long)l) / 9;
                                                object2 = Rusherhack$57.e("y", (Object)callSite5, (long)332380181991945459L, (long)l) % 9;
                                                if (callSite2 == false) break block87;
                                                if (object2 != false) break block88;
                                            }
                                            catch (class_151 class_1512) {
                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1512, (long)331960279353610411L, (long)l);
                                            }
                                            object = 5 >> 3;
                                            break block89;
                                        }
                                        catch (class_151 class_1513) {
                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1513, (long)331960279353610411L, (long)l);
                                        }
                                    }
                                    object2 = true;
                                }
                                object = object2;
                            }
                            callSite4 = Rusherhack$57.e("\u00ef", (int)n4, (int)(v1 + object), (long)326052045953595455L, (long)l);
                            if (Rusherhack$57.e("\u00cc", (long)328319626615208849L, (long)l) != null) {
                                CallSite callSite6 = Rusherhack$57.e("y", (Object)c_559C8D, (long)324441999598903606L, (long)l);
                                CallSite callSite7 = 176;
                                Rusherhack$57.e("y", (Object)var1_5, (Object)Rusherhack$57.e("\u00cc", (long)324711235005812059L, (long)l), (Object)Rusherhack$57.e("\u00cc", (long)328319626615208849L, (long)l), (int)(3 >> 2), (int)(3 & 4), (float)0.0f, (float)0.0f, (int)callSite7, (int)6, (int)callSite7, (int)66, (int)callSite6, (long)328461082538664471L, (long)l);
                                CallSite callSite8 = 6;
                                int n5 = n3 = 5 >> 3;
                                try {
                                    while (true) {
                                        try {
                                            if (n5 >= callSite4) break;
                                            CallSite callSite9 = 176;
                                            int n6 = 2 ^ 3;
                                            Rusherhack$57.e("y", (Object)var1_5, (Object)Rusherhack$57.e("\u00cc", (long)324711235005812059L, (long)l), (Object)Rusherhack$57.e("\u00cc", (long)328319626615208849L, (long)l), (int)(3 ^ 3), (int)(n22 += 18), (float)0.0f, (float)6.0f, (int)callSite9, (int)18, (int)callSite9, (int)66, (int)callSite6, (long)328461082538664471L, (long)l);
                                            ++n3;
                                            if (callSite2 == false) break block91;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1514, (long)331960279353610411L, (long)l);
                                        }
                                        n5 = n3;
                                    }
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1515, (long)331960279353610411L, (long)l);
                                }
                                CallSite callSite10 = 176;
                                Rusherhack$57.e("y", (Object)var1_5, (Object)Rusherhack$57.e("\u00cc", (long)324711235005812059L, (long)l), (Object)Rusherhack$57.e("\u00cc", (long)328319626615208849L, (long)l), (int)(2 & 5), (int)n22, (float)0.0f, (float)60.0f, (int)callSite10, (int)6, (int)callSite10, (int)66, (int)callSite6, (long)328461082538664471L, (long)l);
                            }
                        }
                        callSite = null;
                        Object object = n2 = 3 ^ 3;
                        while (object < Rusherhack$57.e("y", (Object)callSite5, (long)332380181991945459L, (long)l)) {
                            block103: {
                                class_1799 class_17992;
                                block104: {
                                    block101: {
                                        block99: {
                                            block100: {
                                                block95: {
                                                    block96: {
                                                        Object object3;
                                                        block97: {
                                                            block98: {
                                                                int n7;
                                                                block93: {
                                                                    reference v15;
                                                                    block94: {
                                                                        n3 = var0_4 / 9;
                                                                        callSite4 = var0_4 % 9 * 18 + 8;
                                                                        var19_19 = n3 * 18 + 7;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            n = (int)var7_9;
                                                                                                            if (callSite2 == false) break block92;
                                                                                                            v15 = callSite4 - (3 >> 1);
                                                                                                            if (callSite2 == false) break block93;
                                                                                                        }
                                                                                                        catch (class_151 class_1516) {
                                                                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1516, (long)331960279353610411L, (long)l);
                                                                                                        }
                                                                                                        if (n < v15) break block94;
                                                                                                    }
                                                                                                    catch (class_151 class_1517) {
                                                                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1517, (long)331960279353610411L, (long)l);
                                                                                                    }
                                                                                                    n7 = (int)var7_9;
                                                                                                    v15 = callSite4 + 16;
                                                                                                    if (callSite2 == false) break block93;
                                                                                                }
                                                                                                catch (class_151 class_1518) {
                                                                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1518, (long)331960279353610411L, (long)l);
                                                                                                }
                                                                                                if (n7 > v15) break block94;
                                                                                            }
                                                                                            catch (class_151 class_1519) {
                                                                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_1519, (long)331960279353610411L, (long)l);
                                                                                            }
                                                                                            n7 = (int)var9_10;
                                                                                            v15 = var19_19 - (2 ^ 3);
                                                                                            if (callSite2 == false) break block93;
                                                                                        }
                                                                                        catch (class_151 class_15110) {
                                                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15110, (long)331960279353610411L, (long)l);
                                                                                        }
                                                                                        if (n7 < v15) break block94;
                                                                                    }
                                                                                    catch (class_151 class_15111) {
                                                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15111, (long)331960279353610411L, (long)l);
                                                                                    }
                                                                                    n7 = (int)var9_10;
                                                                                    v15 = var19_19 + 16;
                                                                                    if (callSite2 == false) break block93;
                                                                                }
                                                                                catch (class_151 class_15112) {
                                                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15112, (long)331960279353610411L, (long)l);
                                                                                }
                                                                                if (n7 > v15) break block94;
                                                                            }
                                                                            catch (class_151 class_15113) {
                                                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15113, (long)331960279353610411L, (long)l);
                                                                            }
                                                                            n7 = 3 >> 1;
                                                                            break block93;
                                                                        }
                                                                        catch (class_151 class_15114) {
                                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15114, (long)331960279353610411L, (long)l);
                                                                        }
                                                                    }
                                                                    n7 = 0;
                                                                    v15 = (reference)true;
                                                                }
                                                                int n8 = n7;
                                                                class_17992 = (class_1799)((Object)Rusherhack$57.e("y", (Object)callSite5, (int)var0_4, (long)331381228742530572L, (long)l));
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                object = n8;
                                                                                if (callSite2 == false) break block95;
                                                                                if (object == 0) break block96;
                                                                            }
                                                                            catch (class_151 class_15115) {
                                                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15115, (long)331960279353610411L, (long)l);
                                                                            }
                                                                            object3 = Rusherhack$57.e("y", (Object)c_559C8D, (long)325884578425322688L, (long)l);
                                                                            if (callSite2 == false) break block97;
                                                                        }
                                                                        catch (class_151 class_15116) {
                                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15116, (long)331960279353610411L, (long)l);
                                                                        }
                                                                        if (object3.logger == var0_4) break block98;
                                                                    }
                                                                    catch (class_151 class_15117) {
                                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15117, (long)331960279353610411L, (long)l);
                                                                    }
                                                                    Rusherhack$57.e("y", (Object)c_559C8D, (long)325884578425322688L, (long)l).setHighlightPos(var0_4);
                                                                    Rusherhack$57.e("w", (Object)Rusherhack$57.e("\u00cc", (long)328236821864218363L, (long)l), (long)326313250491064201L, (long)l).alignment.error(new class_9837((int)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)325345444532317041L, (long)l), (long)332047518394516805L, (long)l), (int)var0_4));
                                                                }
                                                                catch (class_151 class_15118) {
                                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15118, (long)331960279353610411L, (long)l);
                                                                }
                                                            }
                                                            object3 = class_17992;
                                                        }
                                                        callSite = object3;
                                                        Rusherhack$57.e("y", (Object)var1_5, (Object)Rusherhack$57.e("\u00cc", (long)324711235005812059L, (long)l), (Object)Rusherhack$57.e("\u00cc", (long)325042657634374491L, (long)l), (int)(callSite4 - 4), (int)(var19_19 - 4), (int)24, (int)24, (long)331885669344675888L, (long)l);
                                                    }
                                                    object = Rusherhack$57.e("y", (Object)((Boolean)((Object)Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)325749157047430732L, (long)l), (long)332231764420875184L, (long)l))), (long)332342868083027488L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (callSite2 == false) break block99;
                                                                if (object == 0) break block100;
                                                            }
                                                            catch (class_151 class_15119) {
                                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15119, (long)331960279353610411L, (long)l);
                                                            }
                                                            object = Rusherhack$57.e("y", (Object)class_17992, (long)325875581306346688L, (long)l);
                                                            if (callSite2 == false) break block99;
                                                        }
                                                        catch (class_151 class_15120) {
                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15120, (long)331960279353610411L, (long)l);
                                                        }
                                                        if (object == 0) {
                                                        }
                                                        break block100;
                                                    }
                                                    catch (class_151 class_15121) {
                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15121, (long)331960279353610411L, (long)l);
                                                    }
                                                    class_17992.setViewWidth((int)69);
                                                }
                                                catch (class_151 class_15122) {
                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15122, (long)331960279353610411L, (long)l);
                                                }
                                            }
                                            object = Rusherhack$57.e("y", (Object)class_17992, (long)328550894625829208L, (long)l);
                                        }
                                        try {
                                            block102: {
                                                try {
                                                    try {
                                                        if (callSite2 == false) break block101;
                                                        if (object == 0) break block102;
                                                    }
                                                    catch (class_151 class_15123) {
                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15123, (long)331960279353610411L, (long)l);
                                                    }
                                                    if (callSite2 != false) break block103;
                                                }
                                                catch (class_151 class_15124) {
                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15124, (long)331960279353610411L, (long)l);
                                                }
                                            }
                                            object = Rusherhack$57.e("y", (Object)((Boolean)((Object)Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)332098317856605779L, (long)l), (long)332231764420875184L, (long)l))), (long)332342868083027488L, (long)l);
                                        }
                                        catch (class_151 class_15125) {
                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15125, (long)331960279353610411L, (long)l);
                                        }
                                    }
                                    try {
                                        block105: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (callSite2 == false) break block104;
                                                                    if (object == 0) break block105;
                                                                }
                                                                catch (class_151 class_15126) {
                                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15126, (long)331960279353610411L, (long)l);
                                                                }
                                                                object = Rusherhack$57.e("y", (Object)((Boolean)((Object)Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)326484327460839717L, (long)l), (long)332231764420875184L, (long)l))), (long)332342868083027488L, (long)l);
                                                                if (callSite2 == false) break block104;
                                                            }
                                                            catch (class_151 class_15127) {
                                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15127, (long)331960279353610411L, (long)l);
                                                            }
                                                            if (object == 0) break block105;
                                                        }
                                                        catch (class_151 class_15128) {
                                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15128, (long)331960279353610411L, (long)l);
                                                        }
                                                        object = Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (Object)var1_5, (Object)class_17992, (double)((double)callSite4), (double)((double)var19_19), (long)326095145794556113L, (long)l);
                                                        if (callSite2 == false) break block104;
                                                    }
                                                    catch (class_151 class_15129) {
                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15129, (long)331960279353610411L, (long)l);
                                                    }
                                                    if (object == 0) break block105;
                                                }
                                                catch (class_151 class_15130) {
                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15130, (long)331960279353610411L, (long)l);
                                                }
                                                if (callSite2 != false) break block103;
                                            }
                                            catch (class_151 class_15131) {
                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15131, (long)331960279353610411L, (long)l);
                                            }
                                        }
                                        Object v44 = var1_5;

                                        Rusherhack$57.e("y", (Object)v44, (Object)class_17992, (int)callSite4, (int)var19_19, (long)324587654221675561L, (long)l);
                                        v44.drawRectangle(Rusherhack$57.e("w", (Object)Rusherhack$57.e("\u00cc", (long)328236821864218363L, (long)l), (long)325648847260792641L, (long)l), class_17992, (int)callSite4, (int)var19_19, null);
                                        object = Rusherhack$57.e("y", (Object)((Boolean)((Object)Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)332476806104346156L, (long)l), (long)332231764420875184L, (long)l))), (long)332342868083027488L, (long)l);
                                    }
                                    catch (class_151 class_15132) {
                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15132, (long)331960279353610411L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (callSite2 == false) continue;
                                                        if (object == 0) break block103;
                                                    }
                                                    catch (class_151 class_15133) {
                                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15133, (long)331960279353610411L, (long)l);
                                                    }
                                                    object = Rusherhack$57.e("y", (Object)((Boolean)((Object)Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)328739014500015893L, (long)l), (long)332231764420875184L, (long)l))), (long)332342868083027488L, (long)l);
                                                    if (callSite2 == false) continue;
                                                }
                                                catch (class_151 class_15134) {
                                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15134, (long)331960279353610411L, (long)l);
                                                }
                                                if (object == 0) break block103;
                                            }
                                            catch (class_151 class_15135) {
                                                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15135, (long)331960279353610411L, (long)l);
                                            }
                                            object = Rusherhack$57.e("\u00ef", (Object)Rusherhack$57.e("y", (Object)class_17992, (long)325114510932594753L, (long)l), (long)328612505356643362L, (long)l) instanceof class_2480;
                                            if (callSite2 == false) continue;
                                        }
                                        catch (class_151 class_15136) {
                                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15136, (long)331960279353610411L, (long)l);
                                        }
                                        if (object == 0) break block103;
                                    }
                                    catch (class_151 class_15137) {
                                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15137, (long)331960279353610411L, (long)l);
                                    }
                                    Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (Object)class_17992, (Object)var1_5, (int)callSite4, (int)var19_19, (long)328669521078573606L, (long)l);
                                }
                                catch (class_151 class_15138) {
                                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15138, (long)331960279353610411L, (long)l);
                                }
                            }
                            object = ++var0_4;
                        }
                        try {
                            Rusherhack$57.e("y", (Object)var2_6, (long)331266959604010675L, (long)l);
                            callSite3 = callSite;
                            if (callSite2 == false) break block106;
                            if (callSite3 == null) break block107;
                        }
                        catch (class_151 class_15139) {
                            throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15139, (long)331960279353610411L, (long)l);
                        }
                        callSite3 = callSite;
                    }
                    n = Rusherhack$57.e("y", callSite3, (long)328550894625829208L, (long)l);
                }
                try {
                    try {
                        if (callSite2 == false) break block108;
                        if (n != false) break block107;
                    }
                    catch (class_151 class_15140) {
                        throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15140, (long)331960279353610411L, (long)l);
                    }
                    n = Rusherhack$57.e("w", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (long)324825182839201001L, (long)l);
                }
                catch (class_151 class_15141) {
                    throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15141, (long)331960279353610411L, (long)l);
                }
            }
            try {
                if (n == 0) {
                    Rusherhack$57 c_559C8D2 = c_559C8D;
                    Rusherhack$57.e("j", (Object)Rusherhack$57.e("w", (Object)c_559C8D2, (long)325013235344635568L, (long)l), (3 & 5) != 0, (long)324825182839201001L, (long)l);
                    Rusherhack$57.e("j", (Object)Rusherhack$57.e("w", (Object)c_559C8D2, (long)325013235344635568L, (long)l), callSite, (long)326165432298899887L, (long)l);
                    Rusherhack$57.e("w", (Object)c_559C8D2, (long)325013235344635568L, (long)l).t(callSite);
                    Rusherhack$57.e("y", (Object)var2_6, (long)331135947964896045L, (long)l);
                    Rusherhack$57.e("y", (Object)var2_6, (float)0.0f, (float)0.0f, (long)331560371827657918L, (long)l);
                    Rusherhack$57.e("y", (Object)Rusherhack$57.e("w", (Object)c_559C8D, (long)325013235344635568L, (long)l), (Object)var1_5, callSite, (int)((int)(var3_7 + var7_9)), (int)((int)(var5_8 + var9_10)), (long)324527712840807270L, (long)l);
                    Rusherhack$57.e("y", (Object)var2_6, (long)331266959604010675L, (long)l);
                    Rusherhack$57 c_559C8D3 = c_559C8D;
                    Rusherhack$57.e("j", (Object)Rusherhack$57.e("w", (Object)c_559C8D3, (long)325013235344635568L, (long)l), null, (long)326165432298899887L, (long)l);
                    Rusherhack$57.e("j", (Object)Rusherhack$57.e("w", (Object)c_559C8D3, (long)325013235344635568L, (long)l), (boolean)((3 >> 2)) != 0, (long)324825182839201001L, (long)l);
                }
            }
            catch (class_151 class_15142) {
                throw (Throwable)Rusherhack$57.e("\u00ef", (Object)class_15142, (long)331960279353610411L, (long)l);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x229E;
        if (h[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$57", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$57.h[n2] = n3;
        }
        return h[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$57.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$57" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$57.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 33;
            case 1 -> 37;
            case 2 -> 28;
            case 3 -> 30;
            case 4 -> 8;
            case 5 -> 18;
            case 6 -> 39;
            case 7 -> 15;
            case 8 -> 16;
            case 9 -> 57;
            case 10 -> 13;
            case 11 -> 44;
            case 12 -> 21;
            case 13 -> 31;
            case 14 -> 63;
            case 15 -> 45;
            case 16 -> 40;
            case 17 -> 43;
            case 18 -> 3;
            case 19 -> 5;
            case 20 -> 54;
            case 21 -> 36;
            case 22 -> 42;
            case 23 -> 23;
            case 24 -> 6;
            case 25 -> 52;
            case 26 -> 38;
            case 27 -> 9;
            case 28 -> 59;
            case 29 -> 34;
            case 30 -> 12;
            case 31 -> 29;
            case 32 -> 51;
            case 33 -> 62;
            case 34 -> 4;
            case 35 -> 14;
            case 36 -> 0;
            case 37 -> 58;
            case 38 -> 19;
            case 39 -> 10;
            case 40 -> 56;
            case 41 -> 26;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 60;
            case 45 -> 20;
            case 46 -> 22;
            case 47 -> 50;
            case 48 -> 55;
            case 49 -> 49;
            case 50 -> 1;
            case 51 -> 53;
            case 52 -> 11;
            case 53 -> 47;
            case 54 -> 25;
            case 55 -> 61;
            case 56 -> 7;
            case 57 -> 2;
            case 58 -> 24;
            case 59 -> 32;
            case 60 -> 41;
            case 61 -> 46;
            case 62 -> 27;
            default -> 48;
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
        Rusherhack$57.o[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = n;
        n[0] = "=aMA\u0004X!{O\u001d\u001eL1x\u0004\f\u001aD7}^A\u001f@\"\u007f\u0004\u0313";
        objectArray[1] = Integer.TYPE;
        Rusherhack$57.o[1] = "java/lang/Integer";
        objectArray[2] = "lV+jefpL)6\u007fr`Ob'xaf\n?!cgjJ+jDvwP%*p";
        objectArray[3] = "m,`\u0005\u0015Hf#qJtFm(u\u0010";
        objectArray[4] = "Z\u001exq[%F\u0004z-A1V\u00071<E9P\u0002kq@=E\u00001\u04b2";
        objectArray[5] = "9\u0000\u0011)I\u000e%\u001a\u0013uS\u001a5\u0019XdT\t3\\\u0005bO\u000f?\u001c\u0011)y\u00149\u001e\u0013fU(3\u0006\u0002nU\u001c";
        objectArray[6] = "dI^*4ooFOeXlaDM*t";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$57.o[7] = "java/lang/Boolean";
        objectArray[8] = "\u001d|c\u0011HT\u0001faMR@\u0011e*\\VH\u0017`p\u0011SL\u0002b*\u0292";
        objectArray[9] = "\u0001J\u0014)[\u0004\u0001J\u0003uW\u000b\u001b\u0001\u0003kW\u001e\u001cpQ2\u0007";
        objectArray[10] = "F\u0019b:~|F\u0019ufrs\\Ruxrf[#'#*,";
        objectArray[11] = "\u0006xV@R1\u0006xA\u001c^>\u001c3A\u0002^+\u001bB\u0013Y\u0006j";
        objectArray[12] = "\u0002\u0005\u0000\r&a\u001e\u001f\u0002Q<u\u000e\u001cI@8}\b\u0019\u0013\r5d\u0004Y\u0014F `\u0004\u0019\u0000\r\u0017{\u0001\u0018\u0015p1`\u0019\u001e\tD";
        objectArray[13] = "\\\u001a\u0015W.%^\u0004\\4%>A\u0001\nJ<xU;\u0006\u0018'!";
        objectArray[14] = "q\\,?j*q\\;cf%k\u0017;}f0lfk 7";
        objectArray[15] = "G\u0014\u0013s\u0005LG\u0014\u0004/\tC]_\u00041\tVZ.Pi^";
        objectArray[16] = "3\u00113j\u0004k3\u0011$6\bd)Z$(\bq.+uw^3";
        objectArray[17] = "l+5?ibg$$p\nor\"";
        objectArray[18] = "ln \u0000w@ln7\\{Ov%7B{ZqTg\u001d(";
        objectArray[19] = Double.TYPE;
        Rusherhack$57.o[19] = "java/lang/Double";
        objectArray[20] = "Lse\u0016\u001c!E}f__,C}r]B*\u0001laH\u0014\"Frm\u0016#+AxmJ!'_ydQ\u001f+";
        objectArray[21] = "@\u000e\u000e\u00160C@\u000e\u0019J<LZE\u0019T<Y]4H\u0001k\u001a";
        objectArray[22] = Void.TYPE;
        Rusherhack$57.o[22] = "java/lang/Void";
        objectArray[23] = "W{sq\u00011W{d-\r>M0d3\r+JA4m[";
        objectArray[24] = ":H \u0013~1:H7Or> \u00037Qr+'ra\b o";
        objectArray[25] = "kQ`\u000fuEkQwSyJq\u001awMy_vk%\u0016+\u0019";
        objectArray[26] = "Vz\u00105 zVz\u0007i,uL1\u0007w,`K@R(y";
        objectArray[27] = "\"\b0dI,\"\b'8E#8C'&E6?2v\u007f\u001ds";
        objectArray[28] = "u\u0005\u0015k\u0015\u0012~\n\u0004$h\nm\r\rm";
        objectArray[29] = "4\u0003R\u0019C.4\u0003EEO!.HE[O4)9\u0012\u0001\u001b";
        objectArray[30] = "38\u001d`\\L38\n<PC)s\n\"PV.\u0002X~\u0006\u001cd";
        objectArray[31] = "+06B/(+0!\u001e#'1{!\u0000#26\np^vy";
        objectArray[32] = Float.TYPE;
        Rusherhack$57.o[32] = "java/lang/Float";
        objectArray[33] = "Q\u0014=,3\u0006S\ntO8\u001dL\u000f\"1![X";
        objectArray[34] = "\u00028/3D\u001d\u001e\"-o^\t\u000e!f~Z\u0001\b$<3_\u0005\u001d&f\u027e";
        objectArray[35] = "\t\u000b?L()\u0015\u0011=\u00102=\u0005\u0012v\u000165\u0003\u0017,L;,\u000fW\u001f\u000e5>\u0007\u0015+";
        objectArray[36] = "u)&k^\u0003u)17R\fob1)R\u0019h\u0013kw\u0004\\";
        objectArray[37] = "i{\u001f_&1bt\u000e\u0010A)fh\b\\d8";
        objectArray[38] = "|'\u0016ZX3b/\f\u0015?2s4\u0001O\u00194";
        objectArray[39] = "X6>O`\u0010X6)\u0013l\u001fB})\rl\nE\fsR>M";
        objectArray[40] = "aD3M\r\u0013aD$\u0011\u0001\u001c{\u000f$\u000f\u0001\t|~~PSK";
        objectArray[41] = "mmS Yz()Ac0\u00eeVnZ!Ii46_}P";
        objectArray[42] = "T_&Pg8\u0007\u0007x\u0017\u0002&SJ%Nn\u0014\u0007\u000e\u007f\u00109C\u0007\b,\u0014l8UH(G\u0002y_J~\u001031FQ.)h*]O R;r\u0003\bE";
        objectArray[43] = "\u0007\u0011M\u0001\u0014TBU_B}\u01a2<\u0019R\\\u0000B]\u0010MD\u001f";
        objectArray[44] = ")Grfzs{\u000f|x\u0017\u007f}K@csm}7$kk+)\u0006lrp{\u0010";
        objectArray[45] = "}TT!4vtKL>Nx Xm5*j ~|\u0016N.sM\u000e25|3I]\\";
        objectArray[46] = "/2/\u000eKY|jqI.Y$)!w\u0017\u001c,f\"\fE\\(5L";
        objectArray[47] = "#;JHWxv1BN/kx5ICFgA;ISB\u0001#\"DJ_s$=UN/";
        objectArray[48] = "\t\t3lYR\n\u00150:(U4P<8QGKQ$8\u0013<\n\u000f`|SC\u000b\u0017`>(";
        objectArray[49] = "H\u001c\b6\riQ\u0007@u}nN\u0006X/\u0011\\\u001e@\u0007pC\u000bO\nW,\u001c3[\n\u0000:}e\u0013F\u0005&\u0013jLGZHD5JGV3\u0016uN\u00148qCb\u001e\u0014C#\u0003fMz\u0001v\u00146M\u0001S6\u0010e#C\u0006!@eX\u0011F%\u0013\u000bM\u0014R8\u0019rI\bJ)}";
        objectArray[50] = "\u000b]\u0005(*nN\u0019\u0017kC\u01fe0^\f):}R\u0006\tu#";
        objectArray[51] = "O3N\u000f7hW2\u0003\n\t6N;W\u0004^g\u001fi\u000fh0fFk]\u0013b&B8";
        objectArray[52] = "aZf>H\u0017o\u0012qc'\u001bm\u0017\u007fdK)=Q 3\u0018~b\u0001/nC\u001f?\u0012dq'\u0010n\u0001og^\u0014r\u0019~\u0003";
        objectArray[53] = "&=\u0003\u000e1\u0012?&KMA\u0015 'S\u0017-'pb\u000fK{p\"9\u0003\u001b<\b!;C\u0011AO!+C\u0015-@12\u000bpxN$f]\u000b*\u000e 53I\u007f\u0019p5H\u001b?\u001d#[Q\u001e~A.?N\u001b\u007fOM5]\u001a1\u001441A\u0002 p";
        objectArray[54] = "\u001a\t-U\u00033\u0017J?\u0006ck\u0017M&Y\u000fYD\bx\u0002X\u000eE]6N\u0006bJM/\u0006c7DX{P\u0018e\u0004\\(>";
        objectArray[55] = "+3\u0012zI$<8\u001cv2q>!\u0000`^Cnb\\=\f\u0014jc\t:\\o8#\ri2";
        objectArray[56] = "%x\u0007\u0019i\tv Y^\f\u001d\"mdY2\u001br\u007f\u001f\u000br\u001f!\u0011^\u0001pIv \u0016\u0018k\u0019O";
        objectArray[57] = "ImC-N\u0007\bv\u0007!p\u0007\u0013o\u001c,p\u0019\u001bz\u0016=H\u0017Iz\u0014A\u0015\u001f\u0004h\u0004y\u001bM\u0004jx'M\u0006\u0016~Cy\u0014E\u0006\u0006";
        objectArray[58] = " Khch\u0004aP,oV\u0003kI5t2\u0016mMSj5\u0003\u007f\\kdg\u0003} 6l*\u0011m\u00188>*\u0013\u0011Fnu8\u0007*\u001876(\u007f";
        objectArray[59] = "\u0010n\b~[b\u001f~\u00116>kB~\u0018iRY\u00103C?>7\u0011kE`EeQo\u0016\u000eP`Er\u001cwT|]cx";
        objectArray[60] = "B\u001b[\u0019)Y\u0003\u0000\u001f\u0015\u0017Z\u000e\u000b\u00000~^\t\u0011\u0010u&IH\u001c^\u000egR\f\u0010`";
        objectArray[61] = "[a{(%cT#\u007fM\u0433\u001f[;h#('Uih!T";
        objectArray[62] = "j>0fGr+%tjyq<-Nc\u0005s:%\u000b;\u001227kpz\tv;U";
        objectArray[63] = "\u0015\u0006\u000fS1e\u001a\u0016\u0016\u001bTgK\u0007\u001bO\u00039\u0012Q@#keZ\u001a\u001aOduCR";
        objectArray[64] = "@c(hm\fN7)?\u001d\u001bH6)bJL\u0016aq\u000et\u0007I5wpg\bP1";
        objectArray[65] = "\"1Q:=Kqi\u000f}XK%$2zfYu6I(&]&X\b\"$\u000bqi@;?[HbS?c\ty*J$30";
        objectArray[66] = "/d\u0014CIkj \u0006\u0000 \u0102\u0014g\u001dBYxv?\u0018\u001e@";
        objectArray[67] = "jI:&[0.O.\":(~A/G\u0000/o\njvH6tZS";
        objectArray[68] = "of\ba\u001eM9<\u00182yMm}t`GA9c\u000f2\u0007Ej\rMg\u0010\u0015jv\u001f'\u0014F\u00044J0DF\u007ff\n4\u0017(";
        objectArray[69] = "\u0016/\tolQ\u0001,\u001e'\\\t\u0012$\u001c> \u000f\u0014I\u001f/5\t\u000f7[)!\rn";
        objectArray[70] = "_:|^wP\u001a~n\u001d\u001e\u04f3d=\u007f\u0014nY\b2o\r&";
        objectArray[71] = "Nl*BF!\u000b(8\u0001/\u013bu?#HQ=\u0017&8\u0000\u0012MJ85\bJ!E(,@/!\u001ee$\u001bN4\u0016muxC&D5&\u0019V.LdED_$\u0011$7C@5\u0015T";
        objectArray[72] = "M3)`QR\bw;#8\u02d4v0 aAA\u0014h%=X";
        objectArray[73] = "\u0002sa1k\u001fG7sr\u0002\u01249tb{r\u0016U{rb:";
        objectArray[74] = "gA\u0013\u001f\u0015'h\u0003\u0017z\u03c9[=\u0014\f\n\u000172\u0004\u0015Bd";
        objectArray[75] = "l^\u001acjJcN\u0003+\u000fC>N\ntcql\u0003V,\u000f\u001fm[W}tM-_\u0004\u0013";
        objectArray[76] = ".EBAHIjCVE)W>FmMYKW\u0001[IMG%\u0006DXI7";
        objectArray[77] = "Ni|\f:vX1|Y\\xU;e^\u000b*\u0005h<\n\\lI$<UagF(j";
        objectArray[78] = "b\u0015(|WolA)+'xj@)vp/4\u0012w\u001aHt;F0bKv{L";
        objectArray[79] = "|z45NZsj-}+S.j$\"Ga~&zt\u001669k6xL\u000b2d:.+\f\"j\u007f|\u001aD;q/E\u0011W?-}tYN$}D";
        objectArray[80] = "2K\u000f2<g?\b\u001da\\??\u000f\u0004>0\rlJZbcZm\u001f\u0014)96b\u000f\ra\\cl\u001aY7'1,\u001e\nY248\u0003\u0000 6( \u0012d";
        objectArray[81] = "x42F\u0013Ow$+\u000evF*$\"Q\u001atxiz\u0007v\u001c\"\"!\u0007\f^%b$6";
        objectArray[82] = "L\u0018F7DH\t\\Tt-\u0415w@LpJ\u001aGXM=O";
        objectArray[83] = "Gl\u0004B'dPg\nN\\1R~\u0016X0\u0003\u0002=J\u0005eTGd\u0019\u0007lmPg\u000eO\\";
        objectArray[84] = "U\u0011:fe1ZS>\u0003\u04d9M\t\u0016<>z6[V8m\u0014";
        objectArray[85] = "*\u001b\u0005jJ\u001do_\u0017)#\u0113\u0011\u001f\u001a9G\u0001c\u0018\u0005(C";
        objectArray[86] = "|/9\u000b\u0004\u007fu0kVyh~\"e\u0003.;#u?_yh/s<\u0001\u0017gprc";
        objectArray[87] = "C\\a{$F@@b-U\u00d6~\u00007}oA\u0012Eso,";
        objectArray[88] = "\u0017Bq\u0011mcR\u0006cR\u0004\u0464,Ax\u0010}pN\u0019}Ld";
        objectArray[89] = "\b\u0013\u0000zE`\u0011\bH95g\u000e\tPcYU^L\f>\n\u0002\\\u0019@tPnS\tY<5;]\u001c\rjNi\u001d\u0018^\u0004\f<\nH^\u007f^|\u000e\u001b0j[h\u0013\u0011InGp\u0002u";
        objectArray[90] = "\u000fUqWx)\u0018^\u007f[\u0003w\u0016VgFT%F\u00013\u001b\u0003a\u0019I~Q3v\u0012Gr";
        objectArray[91] = "\u0018]#\u0014\u0002.\u0005QeBl{\u001dY;C;(B\u0004o\u0014ly\f[;NTm\f\f-";
        objectArray[92] = "t\u001a?QP3w\u0006<\u0007!\u0277I\u00178[X82D`\u0005\u001f]";
        objectArray[93] = "0<G<1f#3^8\u000bv8#C>\\#hr\u001bRj) sH;da7.";
        objectArray[94] = "\u0019lZ=8?\\(H~Q\u02d5\"?S7/#@&H\u007flS\u001d8Ew4?\u0012(\\?Qj\u001c=\bi*8\\9[\u0007hmKi[|:-O:5i?9R0Lm#!CT";
        objectArray[95] = "BX\u0012\u0014JoAD\u0011B;\u00a3\u007f\u0006B\u0014\u0006o\u0004T\u0002\u0010U\u0001";
        objectArray[96] = "\u0003\u0011\"2e\u0002ZKm4\u001a\u001b\u000bQs<v)W\u0010+`\u001aA\u0003Wpj`\u0003\u0004\u0017u[\u007fBWDl'&\u0018\u0018B\u0013";
        objectArray[97] = "DSU)]pKCLa8y\u0016CE>TKD\u000e\u001ba8 \u000bVA)J'\u0014GEY";
        objectArray[98] = "Bi;\u007f|\f\u0007-)<\u0015\u0502yj2~l\u001f\u001b27\"u";
        objectArray[99] = ",\u0002\f\u000bZKiF\u001eH3\u0279\u0017\u0005\u000fACB{\n\u001fX\u000b'|\\SOCEeG\u001b\f3\u001e)S^_HLiW\r1\n\u0019~\u0007\rJXYzTc_]Mg^\u001a[AUv:";
        objectArray[100] = "&ms\u0004\u0005\u0003<?'\u0003f\u012fA?/T[\u0010/0pU\u0004";
        objectArray[101] = "\u00050\rw\u0007\u0000X=Fxc\u000e\t]]$\u0006\r\u0012$Sp\u0007Z";
        Object[] objectArray2 = objectArray;
        objectArray[102] = "_D$\tm\"F_lJ\u001d%Y^t\u0010q\u0017\u000e\u001f.F$@XR{\u0013|xLR,\u0005\u001d.\u0004\u001e)\u0019s![\u001fvw$~]\u001fz\fv>YL\u0014N#)\tLo\u001cc-Z\"q\u0014a.H\u001a\u007fFa,4Gw\u000bs<\fI%\u000bq@\r\u001c}Js;_\\y\u0019\u001dy\nK)\u0019f+JOzw$~]\u001fz\fv>YL\u0014N#)\tLo\u001cc-Z\"-It}ZY\u007f\tp.4Lz\u001dm$MHf\u0005|@";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$57.i(l, l2);
            object = Rusherhack$57.n[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$57.n[n] = clazz = Class.forName(o[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$57.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$57.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Rusherhack$57.i(l, l2);
        Object object = Rusherhack$57.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$57.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$57.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$57.e(clazz3, string2, clazz2)) != null) {
                    Rusherhack$57.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$57.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$57.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$57.j(256179060025788L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$57.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$57.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Rusherhack$57.i(l, l2);
        Object object = Rusherhack$57.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$57.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$57.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$57.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$57.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$57.j(256179060025788L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$57.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$57.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$57.j(256179060025788L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'w' || c == 'j' || c == '\u00cc' || c == '\u00d5') {
                field = Rusherhack$57.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$57.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$57.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$57" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$57.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$57.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

