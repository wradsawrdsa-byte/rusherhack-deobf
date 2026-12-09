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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.BooleanSetting$2;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.Rusherhack$39;
import org.rusherhack.client.impl.Rusherhack$103;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$208;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$32
extends BooleanSetting$2 {
    public final BooleanSetting string161;
    public final NumberSetting<Integer> field116;
    public final NumberSetting<Float> field58;
    public long field597;
    public final EnumSetting<Rusherhack$208> field395;
    private final List<Rusherhack$39> field617;
    public final NumberSetting<Float> C;
    public final NumberSetting<Float> field574;
    public final NumberSetting<Float> field634;
    public final NumberSetting<Float> field128;
    public final ColorSetting invoke4;
    public final NumberSetting<Float> field50;
    public final NumberSetting<Float> string83;
    public final NumberSetting<Float> field328;
    private static final long a;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;
    private static final Object[] t;
    private static final String[] u;

    private Rusherhack$103 field119(Rusherhack$103 c_942C49) {
        long l = a ^ 0x6286835169DEL;
        Rusherhack$32 c_374F11 = class_10412;
        class_1041 class_10412 = Globals.mc.method_22683();
        c_942C49 = new Rusherhack$103(c_942C49.field508 % 1000.0, c_942C49.field293 % 1000.0);
        return c_942C49.field311(1000.0).string155(new Rusherhack$103(class_10412.method_4486(), class_10412.method_4502()));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void invoke72(int n, int n2, RenderContext renderContext, IRenderer2D iRenderer2D) {
        Rusherhack$32 c_374F11;
        long l;
        block49: {
            Rusherhack$32 c_374F112;
            Object object;
            CallSite callSite;
            Rusherhack$32 c_374F113;
            block47: {
                block48: {
                    Object object2;
                    block39: {
                        int n3;
                        Rusherhack$32 object5;
                        l = a ^ 0x405795D4E253L;
                        c_374F113 = object5;
                        float f = 1.0f / Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)441282316913210774L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l);
                        callSite = Rusherhack$32.g("\u00cc", (long)440026264920979599L, (long)l);
                        Rusherhack$32.g("\u00ed", (Object)var4_8, (Object)Rusherhack$32.g("\u00ed", (Object)var3_7, (long)432728640930626869L, (long)l), (long)439817120352973406L, (long)l);
                        Object object3 = n3 = 5 >> 3;
                        while (true) {
                            block44: {
                                Object object4;
                                float f2;
                                Rusherhack$103 c_942C49;
                                block45: {
                                    block41: {
                                        int n4;
                                        try {
                                            if (object3 >= Rusherhack$32.g("\u00ed", (Object)((Integer)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)434353084893819957L, (long)l), (long)432480467539031670L, (long)l))), (long)440188891075915489L, (long)l)) break;
                                            object2 = n3;
                                            if (callSite == null) break block39;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$32.g("\u00cc", (Object)class_1512, (long)433431134249786678L, (long)l);
                                        }
                                        int n5 = n4 = object2;
                                        while (n5 < Rusherhack$32.g("\u00ed", (Object)((Integer)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)434353084893819957L, (long)l), (long)432480467539031670L, (long)l))), (long)440188891075915489L, (long)l)) {
                                            block43: {
                                                Object object6;
                                                float f3;
                                                CallSite callSite2;
                                                CallSite callSite3;
                                                block40: {
                                                    object = (Rusherhack$39)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433133289940524109L, (long)l), (int)n3, (long)440840329158806158L, (long)l));
                                                    Rusherhack$39 c_418E7C = (Rusherhack$39)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433133289940524109L, (long)l), (int)n4, (long)440840329158806158L, (long)l));
                                                    Rusherhack$32 c_374F114 = c_374F113;
                                                    callSite3 = Rusherhack$32.g("\u00ed", (Object)c_374F114, (Object)Rusherhack$32.g("g", (Object)object, (long)440153500496184866L, (long)l), (long)436948607425823904L, (long)l);
                                                    callSite2 = Rusherhack$32.g("\u00ed", (Object)c_374F114, (Object)Rusherhack$32.g("g", (Object)c_418E7C, (long)440153500496184866L, (long)l), (long)436948607425823904L, (long)l);
                                                    f3 = (float)Rusherhack$32.g("\u00ed", (Object)callSite3, (Object)callSite2, (long)441336754949035683L, (long)l);
                                                    try {
                                                        float f4;
                                                        block42: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object6 = Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)441282316913210774L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l);
                                                                        if (callSite == null) break block40;
                                                                        float f5 = f3 - object6;
                                                                        object3 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                                                                        if (callSite == null) break block41;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw Rusherhack$32.g("\u00cc", (Object)class_1513, (long)433431134249786678L, (long)l);
                                                                    }
                                                                    if (object3 < 0) break block42;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Rusherhack$32.g("\u00cc", (Object)class_1514, (long)433431134249786678L, (long)l);
                                                                }
                                                                if (callSite != null) break block43;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Rusherhack$32.g("\u00cc", (Object)class_1515, (long)433431134249786678L, (long)l);
                                                            }
                                                        }
                                                        f3 = 1.0f;
                                                        object6 = f4 * f;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw Rusherhack$32.g("\u00cc", (Object)class_1516, (long)433431134249786678L, (long)l);
                                                    }
                                                }
                                                float f6 = f3 - object6;
                                                CallSite callSite4 = Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("\u00cc", (Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433095579006176814L, (long)l), (long)434402212333922543L, (long)l), (int)((int)(f6 * 255.0f)), (long)439033932412952253L, (long)l), (long)438620718368244519L, (long)l);
                                                Rusherhack$32.g("\u00ed", (Object)var4_8, (double)Rusherhack$32.g("g", (Object)callSite3, (long)440765875912218442L, (long)l), (double)Rusherhack$32.g("g", (Object)callSite3, (long)439436214292846260L, (long)l), (double)Rusherhack$32.g("g", (Object)callSite2, (long)440765875912218442L, (long)l), (double)Rusherhack$32.g("g", (Object)callSite2, (long)439436214292846260L, (long)l), (float)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440289887942353914L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l), (int)callSite4, (long)441100363400194076L, (long)l);
                                            }
                                            n5 = ++n4;
                                        }
                                        object3 = Rusherhack$32.g("\u00ed", (Object)((Object)((Rusherhack$208)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440485514988521182L, (long)l), (long)432480467539031670L, (long)l)))), (Object)Rusherhack$32.g("\u00e6", (long)439727621046027187L, (long)l), (long)436883727258671823L, (long)l);
                                    }
                                    try {
                                        if (callSite == null) continue;
                                        if (object3 == 0) break block44;
                                    }
                                    catch (class_151 class_1517) {
                                        throw Rusherhack$32.g("\u00cc", (Object)class_1517, (long)433431134249786678L, (long)l);
                                    }
                                    Rusherhack$39 c_418E7C = (Rusherhack$39)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433133289940524109L, (long)l), (int)n3, (long)440840329158806158L, (long)l));
                                    object = Rusherhack$32.g("\u00ed", (Object)c_374F113, (Object)Rusherhack$32.g("g", (Object)c_418E7C, (long)440153500496184866L, (long)l), (long)436948607425823904L, (long)l);
                                    c_942C49 = new Rusherhack$103((double)var1_5, (double)var2_6);
                                    f2 = (float)Rusherhack$32.g("\u00ed", (Object)object, (Object)c_942C49, (long)441336754949035683L, (long)l);
                                    try {
                                        float f7;
                                        block46: {
                                            try {
                                                try {
                                                    object4 = Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)441282316913210774L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l) + 100.0f;
                                                    if (callSite == null) break block45;
                                                    if (!(f2 >= object4)) break block46;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw Rusherhack$32.g("\u00cc", (Object)class_1518, (long)433431134249786678L, (long)l);
                                                }
                                                if (callSite != null) break block44;
                                            }
                                            catch (class_151 class_1519) {
                                                throw Rusherhack$32.g("\u00cc", (Object)class_1519, (long)433431134249786678L, (long)l);
                                            }
                                        }
                                        f2 = 1.0f;
                                        object4 = f7 / (Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)441282316913210774L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l) + 100.0f);
                                    }
                                    catch (class_151 class_15110) {
                                        throw Rusherhack$32.g("\u00cc", (Object)class_15110, (long)433431134249786678L, (long)l);
                                    }
                                }
                                float f8 = f2 - object4;
                                CallSite callSite5 = Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("\u00cc", (Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433095579006176814L, (long)l), (long)434402212333922543L, (long)l), (int)((int)(f8 * 255.0f)), (long)439033932412952253L, (long)l), (long)438620718368244519L, (long)l);
                                Rusherhack$32.g("\u00ed", (Object)var4_8, (double)Rusherhack$32.g("g", (Object)object, (long)440765875912218442L, (long)l), (double)Rusherhack$32.g("g", (Object)object, (long)439436214292846260L, (long)l), (double)Rusherhack$32.g("g", (Object)c_942C49, (long)440765875912218442L, (long)l), (double)Rusherhack$32.g("g", (Object)c_942C49, (long)439436214292846260L, (long)l), (float)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440289887942353914L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l), (int)callSite5, (long)441100363400194076L, (long)l);
                            }
                            object3 = ++n3;
                        }
                        try {
                            c_374F112 = c_374F113;
                            if (callSite == null) break block47;
                            object2 = Rusherhack$32.g("\u00ed", (Object)((Object)((Rusherhack$208)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F112, (long)440485514988521182L, (long)l), (long)432480467539031670L, (long)l)))), (Object)Rusherhack$32.g("\u00e6", (long)439727621046027187L, (long)l), (long)436883727258671823L, (long)l);
                        }
                        catch (class_151 class_15111) {
                            throw Rusherhack$32.g("\u00cc", (Object)class_15111, (long)433431134249786678L, (long)l);
                        }
                    }
                    try {
                        try {
                            try {
                                if (object2 == 0) break block48;
                                c_374F112 = c_374F113;
                                if (callSite == null) break block47;
                            }
                            catch (class_151 class_15112) {
                                throw Rusherhack$32.g("\u00cc", (Object)class_15112, (long)433431134249786678L, (long)l);
                            }
                            if (Rusherhack$32.g("\u00ed", (Object)((Boolean)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F112, (long)438692919485472734L, (long)l), (long)432480467539031670L, (long)l))), (long)432993317318895473L, (long)l) == false) break block48;
                        }
                        catch (class_151 class_15113) {
                            throw Rusherhack$32.g("\u00cc", (Object)class_15113, (long)433431134249786678L, (long)l);
                        }
                        Rusherhack$32.g("\u00ed", (Object)var4_8, (double)((double)var1_5), (double)((double)var2_6), (double)((double)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440526260542011579L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l)), (int)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433095579006176814L, (long)l), (long)434402212333922543L, (long)l), (long)438620718368244519L, (long)l), (long)440622014229651246L, (long)l);
                    }
                    catch (class_151 class_15114) {
                        throw Rusherhack$32.g("\u00cc", (Object)class_15114, (long)433431134249786678L, (long)l);
                    }
                }
                c_374F112 = c_374F113;
            }
            CallSite callSite6 = Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F112, (long)433133289940524109L, (long)l), (long)432929623702610051L, (long)l);
            while (Rusherhack$32.g("\u00ed", (Object)callSite6, (long)438011812031197974L, (long)l) != false) {
                Rusherhack$39 c_418E7C;
                block55: {
                    CallSite callSite7;
                    block54: {
                        CallSite callSite8;
                        Rusherhack$39 c_418E7C2;
                        block52: {
                            block53: {
                                reference var0_4;
                                block50: {
                                    block51: {
                                        c_418E7C2 = (Rusherhack$39)((Object)Rusherhack$32.g("\u00ed", (Object)callSite6, (long)440003884398365601L, (long)l));
                                        Rusherhack$32 c_374F115 = c_374F113;
                                        object = Rusherhack$32.g("\u00ed", (Object)c_374F115, (Object)Rusherhack$32.g("g", (Object)c_418E7C2, (long)440153500496184866L, (long)l), (long)436948607425823904L, (long)l);
                                        var0_4 = Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F115, (long)440526260542011579L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l);
                                        try {
                                            try {
                                                c_374F11 = c_374F113;
                                                if (callSite == null) break block49;
                                                callSite8 = Rusherhack$32.g("\u00ed", (Object)((Object)((Rusherhack$208)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F11, (long)440485514988521182L, (long)l), (long)432480467539031670L, (long)l)))), (Object)Rusherhack$32.g("\u00e6", (long)439518043991830021L, (long)l), (long)436883727258671823L, (long)l);
                                                if (callSite == null) break block50;
                                            }
                                            catch (class_151 class_15115) {
                                                throw Rusherhack$32.g("\u00cc", (Object)class_15115, (long)433431134249786678L, (long)l);
                                            }
                                            if (callSite8 == false) break block51;
                                        }
                                        catch (class_151 class_15116) {
                                            throw Rusherhack$32.g("\u00cc", (Object)class_15116, (long)433431134249786678L, (long)l);
                                        }
                                        CallSite callSite9 = Rusherhack$32.g("\u00ed", (Object)new Rusherhack$103((double)var1_5, (double)var2_6), (Object)object, (long)441336754949035683L, (long)l);
                                        reference var15_26 = Rusherhack$32.g("\u00cc", (double)(1.0 - callSite9 / 1000.0), (double)((double)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440303894712300666L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l)), (long)433313850032809073L, (long)l) * (double)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)434203923132391580L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l);
                                        var0_4 *= (float)Rusherhack$32.g("\u00cc", (double)var15_26, (double)((double)Rusherhack$32.g("\u00ed", (Object)((Float)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440526260542011579L, (long)l), (long)432480467539031670L, (long)l))), (long)439116305091565812L, (long)l)), (double)var15_26, (long)438186088070949866L, (long)l);
                                    }
                                    callSite8 = Rusherhack$32.g("\u00ed", (Object)((Boolean)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)438692919485472734L, (long)l), (long)432480467539031670L, (long)l))), (long)432993317318895473L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite == null) break block52;
                                        if (callSite8 == false) break block53;
                                    }
                                    catch (class_151 class_15117) {
                                        throw Rusherhack$32.g("\u00cc", (Object)class_15117, (long)433431134249786678L, (long)l);
                                    }
                                    Rusherhack$32.g("\u00ed", (Object)var4_8, (double)Rusherhack$32.g("g", (Object)object, (long)440765875912218442L, (long)l), (double)Rusherhack$32.g("g", (Object)object, (long)439436214292846260L, (long)l), (double)((double)var0_4), (int)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)433095579006176814L, (long)l), (long)434402212333922543L, (long)l), (long)438620718368244519L, (long)l), (long)440622014229651246L, (long)l);
                                }
                                catch (class_151 class_15118) {
                                    throw Rusherhack$32.g("\u00cc", (Object)class_15118, (long)433431134249786678L, (long)l);
                                }
                            }
                            callSite8 = Rusherhack$32.g("\u00ed", (Object)((Object)((Rusherhack$208)((Object)Rusherhack$32.g("\u00ed", (Object)Rusherhack$32.g("g", (Object)c_374F113, (long)440485514988521182L, (long)l), (long)432480467539031670L, (long)l)))), (Object)Rusherhack$32.g("\u00e6", (long)433238076690704954L, (long)l), (long)436883727258671823L, (long)l);
                        }
                        try {
                            callSite7 = callSite8;
                            c_418E7C = c_418E7C2;
                            if (callSite == null) break block54;
                            if (callSite7 == false) break block55;
                        }
                        catch (class_151 class_15119) {
                            throw Rusherhack$32.g("\u00cc", (Object)class_15119, (long)433431134249786678L, (long)l);
                        }
                        callSite7 = var1_5;
                    }
                    Rusherhack$32.g("\u00ed", (Object)c_418E7C, (int)callSite7, (int)var2_6, (float)Rusherhack$32.g("\u00ed", (Object)var3_7, (long)438909443027584175L, (long)l), (long)439756542698789932L, (long)l);
                    continue;
                }
                Rusherhack$32.g("\u00ed", (Object)c_418E7C, (long)Rusherhack$32.g("g", (Object)c_374F113, (long)439545022260180596L, (long)l), (float)Rusherhack$32.g("\u00ed", (Object)var3_7, (long)438909443027584175L, (long)l), (long)432804510645901373L, (long)l);
                if (callSite != null) continue;
            }
            Rusherhack$32.g("\u00ed", (Object)var4_8, (long)433343216308123270L, (long)l);
            c_374F11 = c_374F113;
        }
        Rusherhack$32.g("\u00ca", (Object)c_374F11, (long)Rusherhack$32.g("\u00cc", (long)438296096053964726L, (long)l), (long)439545022260180596L, (long)l);
    }

    private void method21() {
        Object object;
        int n;
        int n2;
        Setting[] settingArray;
        Rusherhack$32 c_374F11;
        long l;
        block9: {
            l = a ^ 0x1B7BDD5376CFL;
            c_374F11 = object2;
            Setting[] settingArray2 = Rusherhack$6.invoke63();
            c_374F11.field617.clear();
            settingArray = settingArray2;
            Random random = new Random(System.nanoTime());
            n = n2 = 3 ^ 3;
            while (true) {
                if (n >= (Integer)c_374F11.field116.getValue()) break;
                Rusherhack$32 c_374F112 = c_374F11;
                Object object2 = c_374F112.field119(new Rusherhack$103(random.nextFloat() * 1000.0f, random.nextFloat() * 1000.0f));
                object = new Rusherhack$103(random.nextFloat() * 2.0f - 1.0f, random.nextFloat() * 2.0f - 1.0f);
                try {
                    c_374F112.field617.add(new Rusherhack$39(c_374F11, (Rusherhack$103)object2).field325((Rusherhack$103)object).method51(((Float)c_374F11.field58.getValue()).floatValue()));
                    n = ++n2;
                    if (settingArray != null) {
                        continue;
                    }
                    break block9;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$32.c(class_1512);
                }
            }
            n = 0;
        }
        int n3 = n2 = n;
        while (true) {
            Object object3;
            try {
                if (n3 >= 100) break;
                object3 = c_374F11.field617.iterator();
            }
            catch (class_151 class_1513) {
                throw Rusherhack$32.c(class_1513);
            }
            block6: while (true) {
                Object object4 = object2 = object3;
                while (true) {
                    if (!object4.hasNext()) break block6;
                    object = (Rusherhack$39)object2.next();
                    object3 = object2;
                    ((Rusherhack$39)object).string21(0L, 0.0f);
                    if (settingArray == null) continue block6;
                }
                break;
            }
            n3 = ++n2;
        }
    }

    public Rusherhack$32() {
        super("Particles");
        long l = a ^ 0x47F7D9105586L;
        long unused0 = 0x93E1327C086A012L ^ l;
        Rusherhack$32 c_374F11 = this;
        long unused1 = 0x4856F4E47721BEC7L ^ l;
        this.field395 = new EnumSetting<Rusherhack$208>("Mode", Rusherhack$208.REPEL);
        Rusherhack$32 c_374F112 = this;
        long unused2 = 0x20447A9D235B6F2L ^ l;
        c_374F11.string161 = new BooleanSetting("Circles", (3 & 5) != 0);
        Rusherhack$32 c_374F113 = this;
        long unused3 = 0x76B772086BE53418L ^ l;
        this.field116 = new NumberSetting<Integer>("Particles", (int)30, 4 ^ 5, (int)250).onChange(object -> {
            long l = a ^ 0x5CB55DE919B2L;
            Rusherhack$32 c_374F11 = object2;
            Object object2 = object;
            object = c_374F11;
            ((Rusherhack$32)object).method21();
        });
        Rusherhack$32 c_374F114 = this;
        long unused4 = 0x50C2A18F75029950L ^ l;
        c_374F114.field328 = new NumberSetting<Float>("Radius", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1);
        Rusherhack$32 c_374F115 = this;
        long unused5 = 0x11BAF8A48D26D336L ^ l;
        c_374F114.field58 = new NumberSetting<Float>("Velocity", Float.valueOf(8.0f), Float.valueOf(1.0f), Float.valueOf(20.0f)).incremental(0.1).onChange(object -> {
            long l = a ^ 0x63B2312F8D66L;
            Rusherhack$32 c_374F11 = object2;
            Object object2 = object;
            object = c_374F11;
            ((Rusherhack$32)object).method21();
        });
        Rusherhack$32 c_374F116 = this;
        long unused6 = 0x3395425163592EF1L ^ l;
        c_374F116.field574 = new NumberSetting<Float>("Thickness", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f)).incremental(0.1);
        Rusherhack$32 c_374F117 = this;
        long unused7 = 0x56BF404C24F134EDL ^ l;
        c_374F116.C = new NumberSetting<Float>("MaxLineDist", Float.valueOf(150.0f), Float.valueOf(10.0f), Float.valueOf(300.0f)).incremental(0.1);
        Rusherhack$32 c_374F118 = this;
        long unused8 = 0x76562E66A278D8B7L ^ l;
        c_374F117.field128 = new NumberSetting<Float>("RepelRadius", Float.valueOf(100.0f), Float.valueOf(10.0f), Float.valueOf(300.0f)).incremental(0.1).setVisibility(() -> {
            long l = a ^ 0x866DDE5043FL;
            return ((Rusherhack$208)((Object)((Object)this.field395.getValue()))).equals((Object)Rusherhack$208.REPEL);
        });
        Rusherhack$32 c_374F119 = this;
        long unused9 = 0x18D5D5930BE05692L ^ l;
        this.field634 = new NumberSetting<Float>("RepelForce", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1).setVisibility(() -> {
            long l = a ^ 0x12D636958BA1L;
            return ((Rusherhack$208)((Object)((Object)this.field395.getValue()))).equals((Object)Rusherhack$208.REPEL);
        });
        Rusherhack$32 c_374F1110 = this;
        long unused10 = 0x45B8E68CB2AD2E8FL ^ l;
        this.field50 = new NumberSetting<Float>("BubbleExpansionFactor", Float.valueOf(15.0f), Float.valueOf(0.0f), Float.valueOf(30.0f)).incremental(0.1).setVisibility(() -> {
            long l = a ^ 0x211C481E3615L;
            return ((Rusherhack$208)((Object)((Object)this.field395.getValue()))).equals((Object)Rusherhack$208.BUBBLE);
        });
        Rusherhack$32 c_374F1111 = this;
        long unused11 = 0x4D3641FDDB90FA08L ^ l;
        this.string83 = new NumberSetting<Float>("BubbleDistanceExponent", Float.valueOf(7.0f), Float.valueOf(0.0f), Float.valueOf(30.0f)).incremental(0.1).setVisibility(() -> {
            long l = a ^ 0x5BC688FCDAD8L;
            return ((Rusherhack$208)((Object)((Object)this.field395.getValue()))).equals((Object)Rusherhack$208.BUBBLE);
        });
        Rusherhack$32 c_374F1112 = this;
        long unused12 = 0x5E2219BDCEB6BF6BL ^ l;
        c_374F1112.invoke4 = new ColorSetting("Color", Color.WHITE).setAlphaAllowed(5 >> 3);
        this.field597 = System.currentTimeMillis();
        Rusherhack$32 c_374F1113 = this;
        this.field617 = new ArrayList<Rusherhack$39>();
        Setting[] settingArray = new Setting[12];
        settingArray[3 ^ 3] = this.field395;
        settingArray[3 & 5] = this.string161;
        settingArray[2] = this.field116;
        settingArray[3] = this.field328;
        settingArray[4] = this.field58;
        settingArray[5] = this.field574;
        settingArray[6] = this.C;
        settingArray[7] = this.field128;
        settingArray[8] = this.field634;
        settingArray[9] = this.field50;
        settingArray[10] = this.string83;
        settingArray[11] = this.invoke4;
        Rusherhack$32.g("\u00ed", (Object)this, (Object)settingArray, (long)-5635222554886534151L, (long)l);
        this.method21();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7FD0;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$32", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            Rusherhack$32.i[n2] = Rusherhack$32.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$32.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FA2;
        if (Rusherhack$32.l[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = k[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$32", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$32.l[n2] = n3;
        }
        return Rusherhack$32.l[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$32.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 62;
            case 2 -> 58;
            case 3 -> 52;
            case 4 -> 28;
            case 5 -> 34;
            case 6 -> 53;
            case 7 -> 59;
            case 8 -> 7;
            case 9 -> 38;
            case 10 -> 6;
            case 11 -> 36;
            case 12 -> 35;
            case 13 -> 11;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 56;
            case 17 -> 15;
            case 18 -> 40;
            case 19 -> 43;
            case 20 -> 31;
            case 21 -> 9;
            case 22 -> 61;
            case 23 -> 47;
            case 24 -> 60;
            case 25 -> 12;
            case 26 -> 14;
            case 27 -> 17;
            case 28 -> 18;
            case 29 -> 54;
            case 30 -> 44;
            case 31 -> 37;
            case 32 -> 33;
            case 33 -> 8;
            case 34 -> 51;
            case 35 -> 5;
            case 36 -> 42;
            case 37 -> 10;
            case 38 -> 30;
            case 39 -> 55;
            case 40 -> 63;
            case 41 -> 27;
            case 42 -> 4;
            case 43 -> 57;
            case 44 -> 45;
            case 45 -> 41;
            case 46 -> 20;
            case 47 -> 19;
            case 48 -> 21;
            case 49 -> 48;
            case 50 -> 46;
            case 51 -> 16;
            case 52 -> 39;
            case 53 -> 25;
            case 54 -> 13;
            case 55 -> 26;
            case 56 -> 0;
            case 57 -> 50;
            case 58 -> 29;
            case 59 -> 1;
            case 60 -> 32;
            case 61 -> 49;
            case 62 -> 3;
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
        Rusherhack$32.u[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = t;
        t[0] = "\u000f|bU5\u0016\u0013f`\t/\u0002\u0003e+\u0018+\n\u0005`qU.\u000e\u0010b+\u00b1";
        objectArray[1] = Void.TYPE;
        Rusherhack$32.u[1] = "java/lang/Void";
        objectArray[2] = " 0~A\u001c0<*|\u001d\u0006$,)7\f\u00017*lj\n\u001a1&,~A++:/J\n\u001a1&,~";
        objectArray[3] = "H\u0015x\u001d\u0019\nT\u000fzA\u0003\u001eD\f1P\u0007\u0016B\tk\u001d\u0002\u0012W\u000b1\u0412";
        objectArray[4] = "\u000e\u0011Lo 7\u0012\u000bN3:#\u0002\b\u0005\"=0\u0004MX$&6\b\rLo\u0001'\u0015\u0017B/5";
        objectArray[5] = "\b9$\u0006Pt\u000365I1z\b=1\u0013";
        objectArray[6] = Boolean.TYPE;
        Rusherhack$32.u[6] = "java/lang/Boolean";
        objectArray[7] = "*\u0005MFF(6\u001fO\u001a\\<&\u001c\u0004\u000bX4 \u0019^F]05\u001b\u0004\u050c";
        objectArray[8] = Double.TYPE;
        Rusherhack$32.u[8] = "java/lang/Double";
        objectArray[9] = "=\u0001\u0005E\u001ds=\u0001\u0012\u0019\u0011|'J\u0012\u0007\u0011i ;@[D+";
        objectArray[10] = Integer.TYPE;
        Rusherhack$32.u[10] = "java/lang/Integer";
        objectArray[11] = "\u0012z?22f\u0012z(n>i\b1(p>|\u000f@x-o";
        objectArray[12] = "j/4\u0015\u007f<v56Ie(f6}Xa `3'\u0015l9ls\u0014Wb+d1 ";
        objectArray[13] = "d%]L_Zx?_\u0010ENh<\u0014\u0001B]nyI\u0007Y[b9]LcZf5_\u0010~J\u007f#S\fJ";
        objectArray[14] = "S%$8\u001dfX*5wzdM!5<A";
        objectArray[15] = Long.TYPE;
        Rusherhack$32.u[15] = "java/lang/Long";
        objectArray[16] = "6I\"#\u0016\u007f*S \u007f\fk:Pkn\bc<U1#\u0005z0\u00150y\rf*\u0015\fy\u0001g\fO,a\u0017";
        objectArray[17] = "w\u0015\\tEi|\u001aM;8qo\u001dDr";
        objectArray[18] = "q\u007f\u00168t'me\u0014dn3}f_uj;{c\u00058g\"w#\u0002sr&wc\u00168E=rb\u0003Ec&jd\u001fq";
        objectArray[19] = "47KR-\u0016*?Q\u001de\u001605IZl\rp\u0015R]p\u001633O";
        objectArray[20] = "\u000bV\u00074j\u0018\u0017L\u0005hp\f\u0007ONyt\u0004\u0001J\u00144y\u001d\r\n\u0015s6\u001a\rJ\u0004uoC3M\u000e~w\u001a2M\u0005mP\f\n@\f\u007fj/\u0005W\u0005";
        objectArray[21] = "/L~YZ9$Co\u001629*L|";
        objectArray[22] = Float.TYPE;
        Rusherhack$32.u[22] = "java/lang/Float";
        objectArray[23] = "ci5&Zxhf$i'mz|&*";
        objectArray[24] = "X3\u0015>D\u0003E&M\u001c\u0005\u000e] ";
        objectArray[25] = ",0\"\u000b2\u0006'?3D^\u0005)=1\u000br";
        objectArray[26] = "E\u0002\u000b\u00130#Y\u0018\tO*7I\u001bB^-$O^\u001fX6\"C\u001e\u000b\u0013\u00009E\u001c\t\\,\u0005O\u0004\u0018T,1";
        objectArray[27] = "U&Rs\u000e{I<P/\u0014oY?\u001b>\u0010g_:As\u0015cJ8\u001b\u0419";
        objectArray[28] = ">\u0002\u0016v-|\u0017;\nl/ \r/\u001aod1\n<\u001c*97\u0011:\u0010j-|6+\rp#<\u0002u";
        objectArray[29] = "\u000eKJ\u0015\u0010z\u0010CPZXz\nIH\u001dQaJhS\u001bRj\u0005Do\u0001N\u007f\bCY\u0006";
        objectArray[30] = "e^*~[\u001dyD(\"A\tiGc3E\u0001oB9~@\u0005z@c\u03c7";
        objectArray[31] = "B~\u0007\u0018\u0019V^d\u0005D\u0003BNgNU\u0007JHb\u0014\u0018\nSD\"\u0012S\u0005GH~Nd\u000eMIi\u0012u\u0004MYi\u0018B";
        objectArray[32] = "\u0011,]3\u0019p\u0011,Jo\u0015\u007f\u000bgJq\u0015j\f\u0016\u001a.F";
        objectArray[33] = "aC%/\u007f=}Y'se)mZlba!k_6/l8g\u001f0dc,kClH_-`U'sh:<u";
        objectArray[34] = "\u000eM@\u007f[\u0002\u0012WB#A\u0016\u0002T\t2E\u001e\u0004QS\u007f@\u001a\u0011S\t\u0208";
        objectArray[35] = "7j\u0018\u0002*}\u001eS\u0004\u0018(!\u0004G\u0014\u001bc0\u0003T\u0012^>6\u0018R\u001e\u001e*}?C\u0003\u0004$=\u000b\u001d";
        objectArray[36] = "\u000eE\u0016'1m\u0010M\fhVl\u0001V\u00012pj";
        objectArray[37] = "\u0019lyU\t+\u0007dc\u001ak7\u0000y";
        objectArray[38] = "\u001ee\u0017F+=\u0015j\u0006\tH0\u0000l";
        objectArray[39] = "A\u001dw4!RA\u001d`h-][V`v-H\\'2/}";
        objectArray[40] = "sw>-%>sw)q)1i<)o)$nMy6{e";
        objectArray[41] = "\u000f\u0005|o4?\u0013\u001f~3.+\u0003\u001c5\")8\u0005Yn5/&\u0013YX.*%\u0012\"o(*9";
        objectArray[42] = "7$Kn=\r),Q!A\u00193!Rb";
        objectArray[43] = "\u001ckI}t\u0003H:FB\u00f0j\u0016?\u000b\"h\u0000\u001fz\u0006?";
        objectArray[44] = "nvjz\u0013R<th\u007f*OhwPrN]h\u000baa\u0010Q<;?e\u0014C\u0005";
        objectArray[45] = "#X\u001b\u00129Fw\t\u0014-\u010a/)\fYM%E ITP";
        objectArray[46] = "4)(1\u000e\u007f2< !n84$2>)(]\u007f-)\u001c+>,67RF4)(1\u000e\u007f2< !n";
        objectArray[47] = "K\u0011}IW6SWv\u001ff~!F&[\u001a8\u001c@r\\\rRJ\u0016cY\foLBdNf";
        objectArray[48] = "{5+/7\u0004.7wwR\u0013-rLz6\u0001-\u000e./mC*bva/\u0018@";
        objectArray[49] = "jP\u0003\u00179\u0007h@\fGX\u00039L\rJ41h\f]\u0013XY6J\u001f@;\n-TQ-";
        objectArray[50] = "\r7:QrgYf5n\u017e\u000e\u0007cx\u000end\u000e&u\u0013";
        objectArray[51] = "kpG~P\u001b9rE{i\u0012mqj{\u0011\tiDG{\u000e\u0016ma##\u000e\u0011oi\u0013rV\tx\rHb\r\b9\u007f\u001a`\u000f\r\u0000";
        objectArray[52] = "\r\u0006\u0002r,tXO\u0017tJb\u0012W\u0005r+f\u0013>\u0018n.hUU\u0007p$ch";
        objectArray[53] = "4\u0011\to\td`@\u0006P\u01bc\r6\u0016\u0012k\u001ban\u001c\u000baj";
        objectArray[54] = "Hzke[l[!-:b+%zly\u001em\u0018|8~\t\u0007N*){\b:H~.lb";
        objectArray[55] = "yM^\u0011kwx\b\u001d\u0003\u0014\u0126\u001d\u0018\b\u0010uks\u0000\u000fQ*\u0019s\u000e\u0001\u001dx# \u0015W\u0017\u0014 t\u0015]\u001cxx~\fWm";
        objectArray[56] = "i4\u000fstq95Sq\u000f n1Qpf,W?Q`bJ51MrkzdiUe\u000f";
        objectArray[57] = "6mr*a6*pzv\u001d>2gi{a84\nkpy2vmy\u007ft%N";
        objectArray[58] = "m.\u0019>\u0016k9\u007f\u0016\u0001\u051e\u0002.'\u00079\tk2:\u000fe";
        objectArray[59] = "jVN\u0014f~>\u0007A+\u00d8\u0017:EUJ<ehGWO";
        objectArray[60] = "t\u0001\u0016\u0010ECm\u001cIW5\u0006j\u0002u\u0013E\u00034F\u001cJH\u001d4}H^HG6\u0014\u0011SVG\r@\u0005S\fEd\u0019\bM\f~";
        objectArray[61] = "qMH&^ypT\u0003+$X\u0006ut^$8+\\\u0005`_92\u0017\b";
        objectArray[62] = "\f1G8hfX`H\u0007`\u000fM>Z`orR/D`\u000buV=_cvjG#_\u0007";
        objectArray[63] = "\b,|h=\u0017\u000bmjp\\\u0018\by\f35\u0011Ud`k?\b_\u0015";
        objectArray[64] = "\u0004\"&\u0015)5Ps)*\u03f9\\\u000evdJ56\u00073iW";
        objectArray[65] = "\u0017A>QV\tC\u00101n\u0538`\u001d\u0015|\u000eJ\n\u0014Pq\u0013";
        objectArray[66] = "XP\b5\u0006_\f\u0001\u0007\n\u03ba6ZG\u00150\u0006I\nNIq";
        objectArray[67] = "?J)n%|!B7lD\u007f.W5[ ~*[I{;~3Ks( (9'";
        objectArray[68] = "\u0007-Y\u0003N}\u0004lO\u001b/s\u001b}V*Ne\npDa\u0012o\u001c-\u0012\bKb\u0002-)\\_bX/@\u0005R|X\u0014\u0014\u0011R&Z}M\u001cL&a+K\u001b]r\u0002xP\u0005\u0013\u001fX}MZ^s\u0000wTP/";
        objectArray[69] = "jG.B.\u001e>\u0016!}\u02f5w`\u0013l\u001d2\u001diVa\u0000";
        objectArray[70] = "\u007fP9\u0011zUr\u001f2\u0006\u0006\u04acC\u001d-\u0007?\u0001*D \u0019?";
        objectArray[71] = "3\u0012U\u0002\u0010=c\u0013\t\u0000kx:\u0014\u0012\u0001,hSL\b\u0014\u0004bc\u001dP\f\u0013\u00063\u0012U\u0002\u0010=c\u0013\t\u0000k";
        objectArray[72] = "dEt}}/`\u0014nj\u001d9b\u001cyZ|:fzwh`>y\u0014oo!a\u000b";
        objectArray[73] = "q\b ,\u0000<m\u0015(p|:d\u0013A+\u001e/{\u0002\"x\u000515o}(Cjc\u0003%f\u00011\t";
        objectArray[74] = "/\u0015<fkm&P1{\u0014fxD{kqjxShb\u0014:nR8=}ccL8\u0006%=#O~l,x.R\u0001";
        objectArray[75] = "u\b?\u001c2mp\u0015<\u0012V\u0222\u0014\u001e,\u0006'z\u007f\u001e'\t<\u0002-\u00102C'nu\u001a+IV";
        objectArray[76] = "(U\f1i8/EZl\u0019 zPT2u\u0012-\u0016\ne\"E)LZox$+\\U?\u0019";
        objectArray[77] = "@T98]\u0002C\u0015/ <\f\\\u00046\u001e]\u0006Kmt*AY\u001d\u0004-'_Y&P9'\u0005[O\t49\u0005`\u001b\u001d4c\u0007\tB\u0010*c<]V\u0010paU\u0004[\u000epZR\u001fA\u001d%`\u0001\u0004\u0017\u0017Ie^\u001aT\u0000*6E\u0004\u001amp3X[W\u0001(9AQ&";
        objectArray[78] = "C'4h\u0016\u0017Nh?\u007fj\u0538\u007fk g\u0001\u0004\u0010fol\u0016xB'-:Q\u0011\u001b*3:j";
        objectArray[79] = "W,#U\rx\u0003},j%\u0011]xa\n\u0011{T=l\u0017";
        objectArray[80] = "t{\u0012\u0003wN *\u001d<\u00e4'~/P\\kMwj]A";
        objectArray[81] = "\u0011H<?l8G\u001270\u0006/\u001b\u00141sX(\u001b\u000e5\u000fh>\u0018\u000345;%N\tX";
        objectArray[82] = "\rf<;\u001fu\u0004#1&`dQ _:\u001b~V=e:\u001cn<?`!\u0003 _c<c\n\u001f\rf<;\u001fu\u0004#1&`";
        objectArray[83] = ",$!^59-abLJ\u02f2H$iF!+')&M6W,$!^59-abLJ";
        objectArray[84] = "^V\fY8p_OGTBA9|7!\u000f\u000b^V\fY8p_OGT";
        objectArray[85] = "}\u0018\u001d3\u0011\u001bpW\u0016$m\u020aAU\t%TO(\f\u0004;T";
        objectArray[86] = "l4.6&`a{%!Z\u0565Px:91s?uu2&\u000fl4.6&`a{%!Z";
        objectArray[87] = "};A1 \u0002)jN\u000e\u057dk/;Co1\u00057<\u00020";
        objectArray[88] = "\r\t8\u001e\u0001\u0004\fL{\f~\u0555i\nb\u0018\f\u0007\nYy\u0006BjVWz\u0010\u0013\t\u0005Ld^~\u0004\u0016Rp\u000eDW\r\u0004zbG\u0003\r\u000eq\u000e\u001f\t\u0014\u0004\u0000";
        objectArray[89] = "*\u001f\u0007S\u000fB+\u0006L^uvJ6<oOYaC\f\u0014N@*N";
        objectArray[90] = "\u001bJLpb2\u0012\u000fAm\u001d?L;\u0011y{7Gp\u001d/{!G\u0015\f~a6*AK-}'@H\u000e `X";
        objectArray[91] = "\u000bht52/\b)b-S'\u0000>e1S(\u00115aj87\u000f?jWj$\tju;2.\u0010`\u0004";
        objectArray[92] = "\u001aP\u007f\u0014{z\u0001T`\u0004@\u02c5|Ru\u00041>\u0017R~\u000b*F";
        objectArray[93] = "BJEh?NPEH\u007f\u0007OWX]\u0005;\u0015\u0005\u0017Kic[GL!";
        objectArray[94] = "P\u0012\n\t$YV\u0007\u0002\u0019D\u0001_\u00073\u0002 \u001dT{R\t>\u0012T\u0018\u0001\u0012 \\9";
        objectArray[95] = "CCq`\bKB\u00062rw\u02ba'C9x\u001cYHNvs\u000b";
        objectArray[96] = "\u0016}f2nHB,i\r\u057a!\u001c)$mrK\u0015l)p";
        objectArray[97] = "S(}\"hgA'p5P`B1_\" |+v~7?d\u001b'&/(\u0000";
        objectArray[98] = "X[\u00026\u000eiDF\njrkDQ\ntr9IXX\u007f\u001eaCAR\u000e";
        objectArray[99] = "\u0016+R=k\u0013\u00031CwR\b\u0001._j>:Uo\u00040jmQ\"B4i\u0004\b/\\4RP\u001c/\u00066;\t\u00111\u0006\ro\u001d\u0011k\u0004d6\u0010\u000fk?0\"\u0010UiVi/\u000eUR";
        objectArray[100] = "\u000b'q@6\u0000]}zO\\\u0007\fxh\u001d\u001b\u0017erj\u0017,\u0015_!qA&y\u000b'q@6\u0000]}zO\\";
        objectArray[101] = "2\u00122\u0007)P6C(\u0010IK W\"\u0011/\\\u0001L=\u0011\fA9I9\u0007II3P9\u000e'Q4\u0011f|";
        objectArray[102] = "q dhd+m=l4\u0018+e+\u0005l$}6-i4j?mG97`-mwhox:\t";
        objectArray[103] = "d_G1*::[C#\u0013UKd!\r\u0013eq\u001f\fy#;u\u001b\u001e";
        objectArray[104] = "-\u0010M\rdNs\u0014I\u001f]\u0011/\u0016-3\u0017~}\b\r\u000e0\u001d.\u0013\u0013@]";
        objectArray[105] = "\u0007)-svT\u0006lna\t\u048dc(er0\u0001\nqhl0:\u0007)-svT\u0006lna\t";
        objectArray[106] = "P\u0004<p\t_]K7gu\u02adlI(fL\u000b\u0005\u0010%xL0P\u0004<p\t_]K7gu";
        objectArray[107] = "Yy}\u0001rY\r(r>\u059e0\u0003s~Ti\\\u001b,d\\";
        objectArray[108] = "gO1\u0011\u0003z2\u0006$\u0017e{k\r2\u0010\fg^\u0016%\u0012\u001e\u0003l\b)\u0001\t9?\u0013\u007f\u000be";
        objectArray[109] = "\u000bw.}5x\tg!-T|Xk  8N\t*x}T&Wm2*7uLs|G";
        objectArray[110] = "<*Tbws#;S3\u000fs=;Iuwf=?Ie~\u000f((\u0015\u007f6?v,\u0011m\u000f0%(]clc>6\u0013\u000e`u}#\u0016>>qy1/";
        objectArray[111] = "VryWp\u001cW{<@\u0014\u0019\r\n8K,\u0018\u0016w?[zE";
        objectArray[112] = "/5gF \u0013{dhy\u0110z(+|\u0012?\u0015%dw\u0005CFd?s\u0005,K+4dy";
        Object[] objectArray2 = objectArray;
        objectArray[113] = "xP p|kyIk}\u0006};M8(}\u0010~\fnsl|&B,(\u0006,%H>(6}}P)L";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$32.m(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$32.t[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$32.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$32.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$32.m(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$32.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$32.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$32.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$32.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$32.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$32.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$32.n(418088740917693L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$32.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$32.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$32.m(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$32.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$32.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$32.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$32.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$32.n(418088740917693L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$32.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$32.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$32.n(418088740917693L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == '\u00ca' || c == '\u00e6' || c == '\u00f2') {
                field = Rusherhack$32.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$32.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$32.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$32.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$32.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$32.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

