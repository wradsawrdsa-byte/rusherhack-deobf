/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2fStack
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
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2480;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ExtraTooltips;
import org.rusherhack.local.LocalAccess;

public abstract class Rusherhack$147
extends RusherhackImpl33 {
    public final /* synthetic */ ExtraTooltips field534;
    private static final long b;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] l;
    private static final String[] m;

    public abstract List<class_1799> method57();

    @Override
    public void field618(class_332 class_3322, Matrix3x2fStack matrix3x2fStack, double d, double d2, double d3, double d4) {
        block88: {
            CallSite callSite;
            long l;
            block91: {
                Rusherhack$147 c_D4F9A0;
                block89: {
                    int n;
                    class_1799 class_17992;
                    block90: {
                        CallSite callSite2;
                        block76: {
                            int n2;
                            l = b ^ 0x5A734B430EEL;
                            c_D4F9A0 = class_17993;
                            d3 -= d;
                            callSite2 = Rusherhack$147.d("\u00d3", (long)331933354401053987L, (long)l);
                            d4 -= d2;
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (long)326509450811902244L, (long)l);
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (float)((float)d), (float)((float)d2), (long)331174933611201254L, (long)l);
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (float)Rusherhack$147.d("E", (Object)c_D4F9A0, (long)326388412760359585L, (long)l), (float)Rusherhack$147.d("E", (Object)c_D4F9A0, (long)326388412760359585L, (long)l), (long)331056474265432111L, (long)l);
                            if (Rusherhack$147.d("\u00da", (long)326264488309957440L, (long)l) != null) {
                                CallSite callSite3 = Rusherhack$147.d("E", (Object)c_D4F9A0, (long)333061137389516763L, (long)l);
                                CallSite callSite4 = 176;
                                Rusherhack$147.d("E", (Object)class_3322, (Object)Rusherhack$147.d("\u00da", (long)331827208351328273L, (long)l), (Object)Rusherhack$147.d("\u00da", (long)326264488309957440L, (long)l), (int)(3 & 4), (int)(2 & 5), (float)0.0f, (float)0.0f, (int)callSite4, (int)66, (int)callSite4, (int)66, (int)callSite3, (long)325990402769709909L, (long)l);
                            }
                            class_17992 = null;
                            CallSite callSite5 = Rusherhack$147.d("E", (Object)c_D4F9A0, (long)328942626066123448L, (long)l);
                            Object object = n2 = 2 & 5;
                            while (object < Rusherhack$147.d("E", (Object)callSite5, (long)332718004685491223L, (long)l)) {
                                block85: {
                                    int n3;
                                    int n4;
                                    block86: {
                                        block83: {
                                            block81: {
                                                block82: {
                                                    block79: {
                                                        block80: {
                                                            int n5;
                                                            block77: {
                                                                int n6;
                                                                block78: {
                                                                    n4 = n2 / 9;
                                                                    n3 = n2 % 9 * 18 + 8;
                                                                    n4 = n4 * 18 + 7;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        n = (int)d3;
                                                                                                        if (callSite2 == false) break block76;
                                                                                                        n6 = n3 - (4 ^ 5);
                                                                                                        if (callSite2 == false) break block77;
                                                                                                    }
                                                                                                    catch (class_151 class_1512) {
                                                                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1512, (long)331772741830132044L, (long)l);
                                                                                                    }
                                                                                                    if (n < n6) break block78;
                                                                                                }
                                                                                                catch (class_151 class_1513) {
                                                                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1513, (long)331772741830132044L, (long)l);
                                                                                                }
                                                                                                n5 = (int)d3;
                                                                                                n6 = n3 + 16;
                                                                                                if (callSite2 == false) break block77;
                                                                                            }
                                                                                            catch (class_151 class_1514) {
                                                                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1514, (long)331772741830132044L, (long)l);
                                                                                            }
                                                                                            if (n5 > n6) break block78;
                                                                                        }
                                                                                        catch (class_151 class_1515) {
                                                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1515, (long)331772741830132044L, (long)l);
                                                                                        }
                                                                                        n5 = (int)d4;
                                                                                        n6 = n4 - (4 ^ 5);
                                                                                        if (callSite2 == false) break block77;
                                                                                    }
                                                                                    catch (class_151 class_1516) {
                                                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1516, (long)331772741830132044L, (long)l);
                                                                                    }
                                                                                    if (n5 < n6) break block78;
                                                                                }
                                                                                catch (class_151 class_1517) {
                                                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1517, (long)331772741830132044L, (long)l);
                                                                                }
                                                                                n5 = (int)d4;
                                                                                n6 = n4 + 16;
                                                                                if (callSite2 == false) break block77;
                                                                            }
                                                                            catch (class_151 class_1518) {
                                                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1518, (long)331772741830132044L, (long)l);
                                                                            }
                                                                            if (n5 > n6) break block78;
                                                                        }
                                                                        catch (class_151 class_1519) {
                                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_1519, (long)331772741830132044L, (long)l);
                                                                        }
                                                                        n5 = 2 ^ 3;
                                                                        break block77;
                                                                    }
                                                                    catch (class_151 class_15110) {
                                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15110, (long)331772741830132044L, (long)l);
                                                                    }
                                                                }
                                                                n5 = 0;
                                                                n6 = 1;
                                                            }
                                                            int n7 = n5;
                                                            class_1799 class_17993 = (class_1799)((Object)Rusherhack$147.d("E", (Object)callSite5, (int)n2, (long)331396157687733139L, (long)l));
                                                            try {
                                                                object = n7;
                                                                if (callSite2 == false) break block79;
                                                                if (object == 0) break block80;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15111, (long)331772741830132044L, (long)l);
                                                            }
                                                            class_17992 = class_17993;
                                                            Rusherhack$147.d("E", (Object)class_3322, (Object)Rusherhack$147.d("\u00da", (long)331827208351328273L, (long)l), (Object)Rusherhack$147.d("\u00da", (long)332085400186279421L, (long)l), (int)(n3 - 4), (int)(n4 - 4), (int)24, (int)24, (long)332645240140468478L, (long)l);
                                                        }
                                                        object = Rusherhack$147.d("E", (Object)((Boolean)((Object)Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (long)332557288790348218L, (long)l), (long)333160697239881805L, (long)l))), (long)332444985948498059L, (long)l);
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (callSite2 == false) break block81;
                                                                    if (object == 0) break block82;
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15112, (long)331772741830132044L, (long)l);
                                                                }
                                                                object = Rusherhack$147.d("E", (Object)class_17993, (long)332621296501984590L, (long)l);
                                                                if (callSite2 == false) break block81;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15113, (long)331772741830132044L, (long)l);
                                                            }
                                                            if (object == 0) {
                                                            }
                                                            break block82;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15114, (long)331772741830132044L, (long)l);
                                                        }
                                                        class_17993.setBlue(69);
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15115, (long)331772741830132044L, (long)l);
                                                    }
                                                }
                                                object = class_17993.members;
                                            }
                                            try {
                                                block84: {
                                                    try {
                                                        try {
                                                            if (callSite2 == false) break block83;
                                                            if (object == 0) break block84;
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15116, (long)331772741830132044L, (long)l);
                                                        }
                                                        if (callSite2 != false) break block85;
                                                    }
                                                    catch (class_151 class_15117) {
                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15117, (long)331772741830132044L, (long)l);
                                                    }
                                                }
                                                object = Rusherhack$147.d("E", (Object)((Boolean)((Object)Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (long)332170910420268759L, (long)l), (long)333160697239881805L, (long)l))), (long)332444985948498059L, (long)l);
                                            }
                                            catch (class_151 class_15118) {
                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15118, (long)331772741830132044L, (long)l);
                                            }
                                        }
                                        try {
                                            block87: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (callSite2 == false) break block86;
                                                                        if (object == 0) break block87;
                                                                    }
                                                                    catch (class_151 class_15119) {
                                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15119, (long)331772741830132044L, (long)l);
                                                                    }
                                                                    object = Rusherhack$147.d("E", (Object)((Boolean)((Object)Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (long)332831396259236816L, (long)l), (long)333160697239881805L, (long)l))), (long)332444985948498059L, (long)l);
                                                                    if (callSite2 == false) break block86;
                                                                }
                                                                catch (class_151 class_15120) {
                                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15120, (long)331772741830132044L, (long)l);
                                                                }
                                                                if (object == 0) break block87;
                                                            }
                                                            catch (class_151 class_15121) {
                                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15121, (long)331772741830132044L, (long)l);
                                                            }
                                                            object = Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (Object)class_3322, (Object)class_17993, (double)n3, (double)n4, (long)332849185782234570L, (long)l);
                                                            if (callSite2 == false) break block86;
                                                        }
                                                        catch (class_151 class_15122) {
                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15122, (long)331772741830132044L, (long)l);
                                                        }
                                                        if (object == 0) break block87;
                                                    }
                                                    catch (class_151 class_15123) {
                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15123, (long)331772741830132044L, (long)l);
                                                    }
                                                    if (callSite2 != false) break block85;
                                                }
                                                catch (class_151 class_15124) {
                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15124, (long)331772741830132044L, (long)l);
                                                }
                                            }
                                            class_332 class_3323 = class_3322;
                                            class_3323.render(class_17993, (int)n3, (int)n4);
                                            class_3323.drawRectangle(Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00da", (long)326057355512086858L, (long)l), (long)332241904451648133L, (long)l), class_17993, (int)n3, (int)n4, null);
                                            object = Rusherhack$147.d("E", (Object)((Boolean)((Object)Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (long)329025231949268248L, (long)l), (long)333160697239881805L, (long)l))), (long)332444985948498059L, (long)l);
                                        }
                                        catch (class_151 class_15125) {
                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15125, (long)331772741830132044L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite2 == false) continue;
                                                            if (object == 0) break block85;
                                                        }
                                                        catch (class_151 class_15126) {
                                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15126, (long)331772741830132044L, (long)l);
                                                        }
                                                        object = Rusherhack$147.d("E", (Object)((Boolean)((Object)Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (long)331089559307374372L, (long)l), (long)333160697239881805L, (long)l))), (long)332444985948498059L, (long)l);
                                                        if (callSite2 == false) continue;
                                                    }
                                                    catch (class_151 class_15127) {
                                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15127, (long)331772741830132044L, (long)l);
                                                    }
                                                    if (object == 0) break block85;
                                                }
                                                catch (class_151 class_15128) {
                                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15128, (long)331772741830132044L, (long)l);
                                                }
                                                object = Rusherhack$147.d("\u00d3", (Object)Rusherhack$147.d("E", (Object)class_17993, (long)332398280423261112L, (long)l), (long)331526810066350451L, (long)l) instanceof class_2480;
                                                if (callSite2 == false) continue;
                                            }
                                            catch (class_151 class_15129) {
                                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15129, (long)331772741830132044L, (long)l);
                                            }
                                            if (object == 0) break block85;
                                        }
                                        catch (class_151 class_15130) {
                                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15130, (long)331772741830132044L, (long)l);
                                        }
                                        Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (Object)class_17993, (Object)class_3322, (int)n3, (int)n4, (long)331264746367972989L, (long)l);
                                    }
                                    catch (class_151 class_15131) {
                                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15131, (long)331772741830132044L, (long)l);
                                    }
                                }
                                object = ++n2;
                            }
                            try {
                                try {
                                    Rusherhack$147.d("E", (Object)matrix3x2fStack, (long)332999276514419503L, (long)l);
                                    if (callSite2 == false) break block88;
                                    if (class_17992 == null) break block89;
                                }
                                catch (class_151 class_15132) {
                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15132, (long)331772741830132044L, (long)l);
                                }
                                n = class_17992.members;
                            }
                            catch (class_151 class_15133) {
                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15133, (long)331772741830132044L, (long)l);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (callSite2 == false) break block90;
                                    if (n != false) break block89;
                                }
                                catch (class_151 class_15134) {
                                    throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15134, (long)331772741830132044L, (long)l);
                                }
                                callSite = Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l);
                                if (callSite2 == false) break block91;
                            }
                            catch (class_151 class_15135) {
                                throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15135, (long)331772741830132044L, (long)l);
                            }
                            n = Rusherhack$147.d("\u00c7", (Object)callSite, (long)331927150780474247L, (long)l);
                        }
                        catch (class_151 class_15136) {
                            throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15136, (long)331772741830132044L, (long)l);
                        }
                    }
                    try {
                        if (n == 0) {
                            Rusherhack$147 c_D4F9A02 = c_D4F9A0;
                            Rusherhack$147.d("\u00f9", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A02, (long)333207947529807612L, (long)l), (boolean)((3 >> 1)) != 0, (long)331927150780474247L, (long)l);
                            Rusherhack$147.d("\u00c7", (Object)c_D4F9A02, (long)333207947529807612L, (long)l).setValue(class_17992);
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (long)326509450811902244L, (long)l);
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (float)0.0f, (float)0.0f, (long)331174933611201254L, (long)l);
                            Rusherhack$147.d("E", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (Object)class_3322, class_17992, (int)((int)(d + d3)), (int)((int)(d2 + d4)), (long)331300659602264926L, (long)l);
                            Rusherhack$147.d("E", (Object)matrix3x2fStack, (long)332999276514419503L, (long)l);
                            Rusherhack$147.d("\u00f9", (Object)Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l), (3 ^ 3) != 0, (long)331927150780474247L, (long)l);
                        }
                    }
                    catch (class_151 class_15137) {
                        throw (Throwable)Rusherhack$147.d("\u00d3", (Object)class_15137, (long)331772741830132044L, (long)l);
                    }
                }
                callSite = Rusherhack$147.d("\u00c7", (Object)c_D4F9A0, (long)333207947529807612L, (long)l);
            }
            callSite.setValue(null);
        }
    }

    @Override
    public int method_32661(class_327 object) {
        long l = b ^ 0x409B3E440BF5L;
        Rusherhack$147 c_D4F9A0 = object2;
        Object object2 = object;
        object = c_D4F9A0;
        return (int)(66.0f * ((RusherhackImpl33)object).field487()) + (4 ^ 5);
    }

    @Override
    public int method_32664(class_327 object) {
        long l = b ^ 0x2F40A7644CC8L;
        Rusherhack$147 c_D4F9A0 = object2;
        Object object2 = object;
        object = c_D4F9A0;
        return (int)(176.0f * ((RusherhackImpl33)object).field487());
    }

    public int string2() {
        long l = b ^ 0x63D9E1626383L;
        return Color.WHITE.getRGB();
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$147(ExtraTooltips module_1A2A56, Predicate object) {
        Rusherhack$147 c_D4F9A0 = object2;
        Object object2 = object;
        object = c_D4F9A0;
        ((Rusherhack$147)object).field534 = module_1A2A56;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A29;
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$147", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$147.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$147.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$147" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$147.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 20;
            case 1 -> 59;
            case 2 -> 15;
            case 3 -> 55;
            case 4 -> 4;
            case 5 -> 5;
            case 6 -> 25;
            case 7 -> 57;
            case 8 -> 8;
            case 9 -> 13;
            case 10 -> 7;
            case 11 -> 58;
            case 12 -> 2;
            case 13 -> 22;
            case 14 -> 31;
            case 15 -> 1;
            case 16 -> 43;
            case 17 -> 40;
            case 18 -> 56;
            case 19 -> 49;
            case 20 -> 39;
            case 21 -> 54;
            case 22 -> 27;
            case 23 -> 28;
            case 24 -> 53;
            case 25 -> 29;
            case 26 -> 14;
            case 27 -> 16;
            case 28 -> 19;
            case 29 -> 37;
            case 30 -> 0;
            case 31 -> 34;
            case 32 -> 61;
            case 33 -> 9;
            case 34 -> 33;
            case 35 -> 23;
            case 36 -> 10;
            case 37 -> 46;
            case 38 -> 62;
            case 39 -> 51;
            case 40 -> 42;
            case 41 -> 48;
            case 42 -> 38;
            case 43 -> 17;
            case 44 -> 3;
            case 45 -> 6;
            case 46 -> 24;
            case 47 -> 30;
            case 48 -> 47;
            case 49 -> 50;
            case 50 -> 18;
            case 51 -> 36;
            case 52 -> 60;
            case 53 -> 21;
            case 54 -> 26;
            case 55 -> 44;
            case 56 -> 52;
            case 57 -> 41;
            case 58 -> 32;
            case 59 -> 12;
            case 60 -> 35;
            case 61 -> 63;
            case 62 -> 11;
            default -> 45;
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
        Rusherhack$147.m[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = l;
        l[0] = "_\u0015\u0007)u6C\u000f\u0005uo\"S\fNdk*U\t\u0014)n.@\u000bN\u037b";
        objectArray[1] = Float.TYPE;
        Rusherhack$147.m[1] = "java/lang/Float";
        objectArray[2] = "rUh\u0010X\u0006o@02\u0019\u000bwF";
        objectArray[3] = Integer.TYPE;
        Rusherhack$147.m[3] = "java/lang/Integer";
        objectArray[4] = "\u0017*\u0017P\u0014N\u000b0\u0015\f\u000eZ\u001b3^\u001d\nR\u001d6\u0004P\u000fV\b4^\u0493";
        objectArray[5] = "RdJ\u001b\u0000\rN~HG\u001a\u0019^}\u0003V\u001d\nX8^P\u0006\fTxJ\u001b0\u0017RzHT\u001c+XbY\\\u001c\u001f";
        objectArray[6] = "C\u000e\u0018i\u0006{_\u0014\u001a5\u001coO\u0017Q$\u0018gI\u0012\u000bi\u001dc\\\u0010Q\u01b0";
        objectArray[7] = "\u001f\u001aWw]q\u0001\u0012M8?m\u0006\u000f";
        objectArray[8] = "@h8/X0BvqLS+]s'2JmII+`Q4";
        objectArray[9] = "\\W<\u00041z@M>X+nPNuI,}V\u000b(O7{ZK<\u0004\u0010jGQ2D$";
        objectArray[10] = "I< 8T&B31w5(I85-";
        objectArray[11] = "R\u0018KcW\u0011R\u0018\\?[\u001eHS\\![\u000bO\"\u000ez\u0003A";
        objectArray[12] = "Dn\u001f`~HDn\b<rG^%\b\"rRYTX}!";
        objectArray[13] = Double.TYPE;
        Rusherhack$147.m[13] = "java/lang/Double";
        objectArray[14] = Boolean.TYPE;
        Rusherhack$147.m[14] = "java/lang/Boolean";
        objectArray[15] = "\u0011\u000b3Nw0\u001a\u0004\"\u0001\u001b3\u0014\u0006 N7";
        objectArray[16] = "!+qk\"I(%r\"aD.%f |Bl4u5*J+*yk\u001dC, y7\u001fO2!p,!C";
        objectArray[17] = "\f\u0016N@:\u001d\f\u0016Y\u001c6\u0012\u0016]Y\u00026\u0007\u0011,\bWaD";
        objectArray[18] = Void.TYPE;
        Rusherhack$147.m[18] = "java/lang/Void";
        objectArray[19] = "\f2\u000e}PC\f2\u0019!\\L\u0016y\u0019?\\Y\u0011\bIb\r";
        objectArray[20] = "\tcoE\u001c\u007f\tcx\u0019\u0010p\u0013(x\u0007\u0010e\u0014Y(YF";
        objectArray[21] = "0-VHP\u00100-A\u0014\\\u001f*fA\n\\\n-\u0017\u0013Q\u0004K";
        objectArray[22] = "\u0012m\u001b[vm\u0019b\n\u0014\u000bu\ne\u0003]";
        objectArray[23] = "o\b\u0013\u001f%vo\b\u0004C)yuC\u0004])lr2S\u0007}";
        objectArray[24] = "O\t`\u007f\u0019AO\tw#\u0015NUBw=\u0015[R3%aC\u0011\u0018";
        objectArray[25] = "K9\u0011Pd4K9\u0006\fh;Qr\u0006\u0012h.V\u0003TK8";
        objectArray[26] = "9_\u000b\u0011\u000eH9_\u001cM\u0002G#\u0014\u001cS\u0002R$eM\rW\u0019";
        objectArray[27] = "\u001fA4T3k\u001d_}78p\u0002Z+I!6\u0016";
        objectArray[28] = "(\u0017W\u0013&x4\rUO<l$\u000e\u001e^8d\"\u000bD\u0013=`7\t\u001e\u025e";
        objectArray[29] = "\u0006S\u0001*%Z\u001aI\u0003v?N\nJHg;F\fO\u0012*6_\u0000\u000f!h8M\bM\u0015";
        objectArray[30] = "U.\t\u001c;RW>\u0006@Q\u0095og\u001b\u0016j\u0002\u0015\"\u0007O<";
        objectArray[31] = "\u001dNc[}DH\u001aj\u0014\u0018\u0548!B!JeR\u0011\u001c}Jh+";
        objectArray[32] = "js[$:Z?'Rk_\u0097VxO0\"\u00054!B1c5";
        objectArray[33] = "\flQH\u0012{Xo\u001aC,}U-fNP\u007fS%#\u0019\u0015w]k]M\u0016<VU";
        objectArray[34] = "'V/6V\u0005r\u0002&y3\u04a6\u001b]%$\t\u0000$_5+U";
        objectArray[35] = "I>\nr.z\nd\u0000|Uy\u001a'd~1k\u001a[\u0005{*g\u0011$Gq*.w";
        objectArray[36] = "\u001e,\u001a'\u001d\u001f\u001c<\u0015{w\u0125$e\b-LO^ \u0014t\u001a";
        objectArray[37] = "qkaq\u0017m/7a|n&-#m\fT1(,0n\r<)m\u0000";
        objectArray[38] = "Y\u001a\u0014M\u00154[\n\u001b\u0011\u007f\u04c4cXJ\u001a\u001az\u0006R\u0010\u000bG";
        objectArray[39] = "qx`_\u0002|sho\u0003h\u0135K:}\t\u0006.\"a>\u0002\u000eC{6o\u0000\u0019&ql~]hr 7o\u001eR(p69eY(vgy_\u0003xw1\u0002\f\u000182xs\u0007R(s\n";
        objectArray[40] = "=C\u0000ov ?S\u000f3\u001c\u02f5\u0007\n\u0012e'p}O\u000e<q";
        objectArray[41] = "_<$5PuR-/15cQ4q9\\oh:q)X\t_:n-GxTi~l5";
        objectArray[42] = "$-K\u0011z\u0001\u007fn@\u0019\u0017\ry.G\u0018{?)h\u0018G)h~<F\u0005}\u0014r\"X\u0011\u0017\u0002omMO'\u0011+7A\u007f-\u0004p/\u0017\u001dt\tqn'E{\fibE\u001cv\r(R\u001d\u0013s\u0015$0D\u001erT\u0014hK\u001bjXv1F\u001a+h\u007f1]C*\u0003n)\u0017D\u0017";
        objectArray[43] = "[gU<q#Q=Da\u0000#\u0006'X>l\u0011Tj\u0004f\u0000|\u0007?Eib%\n>\u0004Y";
        objectArray[44] = "/B\b\r\u001b\u007f?^\u0016\u000fph\"H\u0014\u0003'?|\u001aJo\u001dk>T\b\u0016\r8(\u0015";
        objectArray[45] = "NX|\rL=LHsQ&\u01fet\u0011n\u0007\u001dm\u000eTr^K";
        objectArray[46] = "`K_\\'\u0012j\u0011N\u0001V\u0012=\u000bR^: oF\n\bV\u001a*\t\r[8\t1\u001cL9";
        objectArray[47] = "j#qIji1`zA\u0007e7 }@kWge!\u001c=\u000071`V\u007fy'bv\u0017\u00070f1xVb:< %'=l>!-Eda?`\u001d\u001dkd'l\u007fDfef\\sD8i>bm\u0017u0Z7~];=1&f\u0017<\u0000";
        objectArray[48] = "D`0y^K\u0013roG\u04f9uNcd:\u0004\u0017\u0017ne{4";
        objectArray[49] = "W\u001b\u0005^YJU\u000b\n\u00023\u0117m\u0000\u000e\u001fJ\u0007\u001c\u000b]\u000f\u000b";
        objectArray[50] = "[\u001e<D\\NZ\n3LmKT\u0001&X:\u0018\tV|\u0004mONS(\u0004]\\\n\t$";
        objectArray[51] = "K_\u001894a\u0000\u0018\u00182\u000eQ2ct\u0013\u000e7\u000f\u0012Oda|H\u0012D";
        objectArray[52] = "\\t3)m\n\u001733\"W\n\buY\u0001\u001de_eg3g\u0007\u0006hfrW";
        objectArray[53] = "L2\u00048~i\u0017q\u000f0\u0013e\u00111\b1\u007fWAtTl,\u0000Lq\u00053beF+\u0014n\u0013:\u0010)\u0015fqc\u001d(TV)l\u00180X4pa\u0019qh=pz@p\u0003,h0GM";
        objectArray[54] = "||\u0001!>\u001df?^n@\u0013}(U?\u0017@\"u\u0001h@\u0017r$K9<\u001bl:_";
        objectArray[55] = "}\u0000<03I(T5\u007fVLAQ$*;OyP|?;&!Q.-?\u001e \t;-V";
        objectArray[56] = "\u0014J=~HGJ\u0016=s1\u0018D\f\\9]\u0013T@>`P\u0012\u0015pcoN\u0006O\u000f!eNO)";
        objectArray[57] = ";\tgr\u0015&9\u0019h.\u007f\u029f\u0001Kz$\u0011th\u00109/\u0019\u00191Gh-\u000e|;\u001dyp\u007f#m\u001fxx\u001dz`\u001e9HEue\u00065*\u001cxdG\u0005#\u001cc=Fn2\u0004):{";
        objectArray[58] = "!4z\u0011KV!8l\u00020\\-xw\u001b\\nq9/G0T:z(\u001e^G!oi|Q\t-il\u0013Q\u0005;z\u0017";
        objectArray[59] = "\u007f\u007fW>\b@u%Fcy@\"?Z<\u0015rpr\u0004cyL&8C)\bGu(\u0002[";
        objectArray[60] = "\u0000\f/|j\u0013\u0002\u001c  \u0000\u054e:E=v;C@\u0000!/m";
        objectArray[61] = "@Jc\u0019m\\\u0014I(\u0012SY\u0015\u001au\u001bS\u001b\u0017B/\f=D\u0004K~vjKOMk\u00185XF\u001c\u0011\u0017)M\u001a\u0018v\u0010(\u001b\u001fs";
        objectArray[62] = "\u0017\\e\u000e6n\u0015LjR\\\u020f-\u001e;Y9 H\u0014aHdQ\u001dQkZ18F\u0012`R\\kAJz\u0004>2LK;4f=IS7V?0H\u0012\u0007_?+\u0011\u0013lN'a\u0016.";
        objectArray[63] = "f<;\u0000V32?p\u000bh1\"l/\u0014\f$$hIV\u0001|f\u007f'\t\u0012u7\u0005p\u0006Ys\"k/\u0015P\"Xd3\u0000\f&?c2V\tM";
        objectArray[64] = "\u007f\u001e\u0003\u0017f\u0015uD\u0012J\u0017\u0015\"^\u000e\u0015{'p\u0013UC\u0017J#F\u0013Bu\u0013.GRr|\u00135\u001eS\u0019m\u000b\u007f\u0019n";
        objectArray[65] = "|\u001a\u0016\u0019FG\u007f\rPC \u0169\u001e\u0016PFJ\b.\u0005\u0014\u001cF";
        objectArray[66] = "']\b\u001c.Fs^C\u0017\u0010@d\u001f\u001a6yDc\u0005\ns.\u0001k\u000bD\rz\u0002 \u0000z";
        objectArray[67] = "\u0012na8\u0002<E|>\u0006\u040f\u0002\u001bh`8\u0012lD{iih";
        objectArray[68] = "\u001bjz\"gD\u00027*2YN\u0013\u0007}+!I\u0013~m7?K";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "0\u0003r}4Uk@yuYYm\u0000~t5k:A$\"`<j\u0012\u007fi3@f\fa}YV{Ct#iE?\u0019x\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|'zh\u0002z\u0012xiaS\u0000Ew\"gFn\u001ad+6<:\u0010zni^c\u001d{/Y\u0006l\u0018c#;_a\u0019\"\u0013cPd\u0001.q:]e@\u001e)5X}L|p8Y<|$\u007f=A0\u001e}r<\u0000\u0000\u0017}ie\u0001k\u0006e#b<";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$147.e(l, l2);
            object = Rusherhack$147.l[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$147.l[n] = clazz = Class.forName(m[n]);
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
        Field field = Rusherhack$147.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$147.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$147.e(l, l2);
        Object object = Rusherhack$147.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$147.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$147.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$147.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$147.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$147.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$147.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$147.f(750177235226736L, 0L);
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
        Method method = Rusherhack$147.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$147.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$147.e(l, l2);
        Object object = Rusherhack$147.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$147.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$147.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$147.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$147.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$147.f(750177235226736L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$147.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$147.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$147.f(750177235226736L, 0L);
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
            if (c == '\u00c7' || c == '\u00f9' || c == '\u00da' || c == '\u00fd') {
                field = Rusherhack$147.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$147.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$147.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$147" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$147.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$147.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

