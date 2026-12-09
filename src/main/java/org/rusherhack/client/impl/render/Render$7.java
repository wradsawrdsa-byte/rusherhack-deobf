/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Quaternionf
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10444;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11659;
import net.minecraft.class_11661;
import net.minecraft.class_11683;
import net.minecraft.class_11785;
import net.minecraft.class_11788;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_327;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$21;
import org.rusherhack.client.impl.render.RenderImpl8;
import org.rusherhack.local.LocalAccess;

public final class Render$7
extends class_11788 {
    public final /* synthetic */ RenderImpl8 field180;
    private final class_11785 field126;
    private final class_11785 string32;
    private static final long a = RusherhackImpl47.a(-2430932974430537056L, 4577063944441819135L, MethodHandles.lookup().lookupClass()).a(234182954456098L);
    private static final Object[] b = new Object[54];
    private static final String[] c = new String[54];

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_73483(class_4587 class_45872, class_1921 class_19212, class_11659.class_11660 object) {
        block5: {
            class_11785 class_117852;
            block4: {
                long l = a ^ 0x207586B980L;
                String string = Render$21.field582();
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        Object object3 = object;
                        ((Render$7)object3).field126.method_73483(class_45872, class_19212, (class_11659.class_11660)((Object)((class_4587)((Object)((class_1921)((Object)((class_11659.class_11660)object2)))))));
                        class_117852 = ((Render$7)object3).string32;
                        if (string == null) break block4;
                        if (class_117852 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Render$7.a(class_1512);
                    }
                    class_117852 = ((Render$7)object).string32;
                }
                catch (class_151 class_1513) {
                    throw Render$7.a(class_1513);
                }
            }
            class_117852.method_73483(class_45872, class_19212, (class_11659.class_11660)((Object)((class_4587)((Object)((class_1921)((Object)((class_11659.class_11660)object2)))))));
        }
    }

    private Render$7(RenderImpl8 class_117852, class_11785 class_117853, class_11785 class_117854) {
        super((class_11661)class_117852);
        Render$7 c_309D98 = class_117855;
        class_11785 class_117855 = class_117852;
        class_11785 class_117856 = class_117852 = c_309D98;
        ((Render$7)class_117852).field180 = class_117855;
        ((Render$7)class_117856).field126 = class_117853;
        ((Render$7)class_117856).string32 = class_117854;
    }

    @Override
    public void method_73478(class_4587 class_45872, float f, float f2, class_5481 class_54812, boolean bl, class_327.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block5: {
            CallSite callSite;
            int n5;
            long l;
            block4: {
                l = a ^ 0x5C2EAB44B81EL;
                CallSite callSite2 = Render$7.a("\u00d0", (long)-8157110602461354077L, (long)l);
                n5 = n4;
                Render$7 c_309D98 = this;
                try {
                    try {
                        callSite = Render$7.a("\u00a2", (Object)c_309D98, (long)-8156618916233672995L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)-8156139965027177398L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)c_309D98, (long)-8156618916233672995L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)-8156139965027177398L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (float)f, (float)f2, (Object)class_54812, (boolean)bl, (Object)((Object)class_64152), (int)n, (int)n2, (int)n3, (int)n5, (long)-8157170278152381067L, (long)l);
        }
    }

    @Override
    public void method_73482(class_4587 class_45872, @Nullable class_243 class_2432, int n, class_2561 class_25612, boolean bl, int n2, double d, class_12075 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x1D4909861A6DL;
                CallSite callSite2 = Render$7.a("\u00d0", (long)3224399520216729040L, (long)l);
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        callSite = Render$7.a("\u00a2", (Object)object, (long)3224189377717183662L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)3223680739798322745L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)object, (long)3224189377717183662L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)3223680739798322745L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)class_2432, (int)n, (Object)class_25612, (boolean)bl, (int)n2, (double)d, (Object)object2, (long)3224020415629306453L, (long)l);
        }
    }

    @Override
    public void method_73494(class_630 class_6302, class_4587 class_45872, class_1921 class_19212, int n, int n2, @Nullable class_1058 class_10582, boolean bl, boolean bl2, int n3, @Nullable class_11683.class_11792 class_117922, int n4) {
        block5: {
            CallSite callSite;
            int n5;
            long l;
            block4: {
                l = a ^ 0x7E38B4F9279DL;
                CallSite callSite2 = Render$7.a("\u00d0", (long)1247282924161234976L, (long)l);
                n5 = n3;
                Render$7 c_309D98 = this;
                try {
                    try {
                        Render$7 c_309D982 = c_309D98;
                        Render$7.a("I", (Object)Render$7.a("\u00a2", (Object)c_309D982, (long)1247302924923846475L, (long)l), (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n5, null, (int)Render$7.a("\u00a2", (Object)Render$7.a("\u00a2", (Object)c_309D98, (long)1245293805500349946L, (long)l), (long)1245323885496034341L, (long)l), (long)1246870413463261222L, (long)l);
                        callSite = Render$7.a("\u00a2", (Object)c_309D982, (long)1247211608931080542L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)1246569092485067721L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)c_309D98, (long)1247211608931080542L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)1246569092485067721L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n5, (Object)class_117922, (int)n4, (long)1246870413463261222L, (long)l);
        }
    }

    @Override
    public void method_73488(class_4587 class_45872, class_10017 class_100172, Quaternionf object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x5984994B5C49L;
                CallSite callSite2 = Render$7.a("\u00d0", (long)7681762769967252468L, (long)l);
                Render$7 c_309D98 = c_309D982;
                Render$7 c_309D982 = object;
                object = c_309D98;
                try {
                    try {
                        callSite = Render$7.a("\u00a2", (Object)object, (long)7681693893236548234L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)7681052167150487581L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)object, (long)7681693893236548234L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)7681052167150487581L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)class_100172, (Object)c_309D982, (long)7682308850629315156L, (long)l);
        }
    }

    @Override
    public void method_73481(class_4587 class_45872, class_2680 class_26802, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x7BE030D1406EL;
                CallSite callSite2 = Render$7.a("\u00d0", (long)8555775989251186643L, (long)l);
                n4 = n2;
                Render$7 c_309D98 = this;
                try {
                    try {
                        Render$7 c_309D982 = c_309D98;
                        Render$7.a("I", (Object)Render$7.a("\u00a2", (Object)c_309D982, (long)8555795573398853816L, (long)l), (Object)class_45872, (Object)class_26802, (int)n, (int)n4, (int)Render$7.a("\u00a2", (Object)Render$7.a("\u00a2", (Object)c_309D98, (long)8555477850755422729L, (long)l), (long)8555505177810207702L, (long)l), (long)8556313361779942060L, (long)l);
                        callSite = Render$7.a("\u00a2", (Object)c_309D982, (long)8556269200228548269L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)8556758085675635770L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)c_309D98, (long)8556269200228548269L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)8556758085675635770L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)class_26802, (int)n, (int)n4, (int)n3, (long)8556313361779942060L, (long)l);
        }
    }

    @Override
    public void method_73480(class_4587 class_45872, class_811 class_8114, int n, int n2, int n3, int[] nArray, List<class_777> list, class_1921 class_19212, class_10444.class_10445 object) {
        block6: {
            class_11785 class_117852;
            long l;
            block5: {
                l = a ^ 0x7943311FF4A1L;
                String string = Render$21.field582();
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        Object object3 = object;
                        Render$7.a("I", (Object)((Render$7)object3).field126, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)((Render$7)object).field180.field564, (Object)nArray, list, (Object)class_19212, (Object)object2, (long)-4434952270098243986L, (long)l);
                        class_117852 = ((Render$7)object3).string32;
                        if (string == null) break block5;
                        if (class_117852 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Render$7.a(class_1512);
                    }
                    class_117852 = ((Render$7)object).string32;
                }
                catch (class_151 class_1513) {
                    throw Render$7.a(class_1513);
                }
            }
            Render$7.a("I", (Object)class_117852, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)n3, (Object)nArray, list, (Object)class_19212, (Object)object2, (long)-4434952270098243986L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_73479(class_4587 class_45872, float f, List<class_10017.class_11680> object) {
        block5: {
            class_11785 class_117852;
            block4: {
                long l = a ^ 0x640AB8E7B92BL;
                String string = Render$21.field582();
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        class_117852 = ((Render$7)object).string32;
                        if (string == null) break block4;
                        if (class_117852 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Render$7.a(class_1512);
                    }
                    class_117852 = ((Render$7)object).string32;
                }
                catch (class_151 class_1513) {
                    throw Render$7.a(class_1513);
                }
            }
            class_117852.method_73479(class_45872, f, (List<class_10017.class_11680>)((Object)((class_4587)((Object)((List)object2)))));
        }
    }

    @Override
    public void method_73486(class_4587 class_45872, class_10017.class_10018 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x31D29C7EB0A0L;
                CallSite callSite2 = Render$7.a("\u00d0", (long)-8758812035433763043L, (long)l);
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        callSite = Render$7.a("\u00a2", (Object)object, (long)-8758459266667180445L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)-8758942628821981964L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)object, (long)-8758459266667180445L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)-8758942628821981964L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)object2, (long)-8757875703768781484L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_74315(class_11659.class_11947 object) {
        block5: {
            class_11785 class_117852;
            block4: {
                long l = a ^ 0xD8844A4356DL;
                String string = Render$21.field582();
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        class_117852 = ((Render$7)object).string32;
                        if (string == null) break block4;
                        if (class_117852 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Render$7.a(class_1512);
                    }
                    class_117852 = ((Render$7)object).string32;
                }
                catch (class_151 class_1513) {
                    throw Render$7.a(class_1513);
                }
            }
            class_117852.method_74315((class_11659.class_11947)object2);
        }
    }

    @Override
    public void method_73484(class_4587 class_45872, class_1921 class_19212, class_1087 class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x3D6C2806756L;
                CallSite callSite2 = Render$7.a("\u00d0", (long)5873891112526231787L, (long)l);
                n4 = n2;
                Render$7 c_309D98 = this;
                try {
                    try {
                        Render$7 c_309D982 = c_309D98;
                        Render$7.a("I", (Object)Render$7.a("\u00a2", (Object)c_309D982, (long)5873875376397975424L, (long)l), (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n4, (int)Render$7.a("\u00a2", (Object)Render$7.a("\u00a2", (Object)c_309D98, (long)5873628431122365745L, (long)l), (long)5873602762041042158L, (long)l), (long)5873293158876868533L, (long)l);
                        callSite = Render$7.a("\u00a2", (Object)c_309D982, (long)5874243915584756117L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)5874890817242723074L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)c_309D98, (long)5874243915584756117L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)5874890817242723074L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n4, (int)n3, (long)5873293158876868533L, (long)l);
        }
    }

    @Override
    public void method_73485(class_4587 class_45872, class_11791 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x3CA608FA4738L;
                CallSite callSite2 = Render$7.a("\u00d0", (long)8208513633337546885L, (long)l);
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        Object object3 = object;
                        Render$7.a("I", (Object)Render$7.a("\u00a2", (Object)object3, (long)8208388631441137646L, (long)l), (Object)class_45872, (Object)object2, (long)8208067570553481536L, (long)l);
                        callSite = Render$7.a("\u00a2", (Object)object3, (long)8208864508024191483L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)8208357201577694060L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)object, (long)8208864508024191483L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)8208357201577694060L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, (Object)class_45872, (Object)object2, (long)8208067570553481536L, (long)l);
        }
    }

    @Override
    public <S> void method_73490(class_3879<? super S> class_38792, S s, class_4587 class_45872, class_1921 class_19212, int n, int n2, int n3, @Nullable class_1058 object, int n4, @Nullable class_11683.class_11792 class_117922) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x78FE572B7F12L;
                CallSite callSite2 = Render$7.a("\u00d0", (long)5314313466282516655L, (long)l);
                Render$7 c_309D98 = object2;
                Object object2 = object;
                object = c_309D98;
                try {
                    try {
                        Object object3 = object;
                        Render$7.a("I", (Object)Render$7.a("\u00a2", (Object)object3, (long)5314328512725149636L, (long)l), class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)object2, (int)Render$7.a("\u00a2", (Object)Render$7.a("\u00a2", (Object)object, (long)5316264995120866677L, (long)l), (long)5316290174577982634L, (long)l), null, (long)5314453255648244991L, (long)l);
                        callSite = Render$7.a("\u00a2", (Object)object3, (long)5314804597385511377L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Render$7.a("\u00d0", (Object)class_1512, (long)5315291249335331654L, (long)l);
                    }
                    callSite = Render$7.a("\u00a2", (Object)object, (long)5314804597385511377L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Render$7.a("\u00d0", (Object)class_1513, (long)5315291249335331654L, (long)l);
                }
            }
            Render$7.a("I", (Object)callSite, class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)object2, (int)n4, (Object)class_117922, (long)5314453255648244991L, (long)l);
        }
    }

    static {
        Render$7.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 11;
            case 2 -> 53;
            case 3 -> 13;
            case 4 -> 15;
            case 5 -> 30;
            case 6 -> 40;
            case 7 -> 41;
            case 8 -> 8;
            case 9 -> 38;
            case 10 -> 44;
            case 11 -> 22;
            case 12 -> 61;
            case 13 -> 10;
            case 14 -> 43;
            case 15 -> 48;
            case 16 -> 59;
            case 17 -> 36;
            case 18 -> 23;
            case 19 -> 16;
            case 20 -> 57;
            case 21 -> 7;
            case 22 -> 60;
            case 23 -> 32;
            case 24 -> 29;
            case 25 -> 27;
            case 26 -> 14;
            case 27 -> 46;
            case 28 -> 31;
            case 29 -> 35;
            case 30 -> 6;
            case 31 -> 2;
            case 32 -> 28;
            case 33 -> 37;
            case 34 -> 62;
            case 35 -> 26;
            case 36 -> 63;
            case 37 -> 12;
            case 38 -> 58;
            case 39 -> 56;
            case 40 -> 18;
            case 41 -> 33;
            case 42 -> 17;
            case 43 -> 45;
            case 44 -> 24;
            case 45 -> 1;
            case 46 -> 51;
            case 47 -> 54;
            case 48 -> 3;
            case 49 -> 4;
            case 50 -> 39;
            case 51 -> 47;
            case 52 -> 19;
            case 53 -> 34;
            case 54 -> 52;
            case 55 -> 55;
            case 56 -> 0;
            case 57 -> 42;
            case 58 -> 5;
            case 59 -> 9;
            case 60 -> 20;
            case 61 -> 25;
            case 62 -> 21;
            default -> 49;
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
        Render$7.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "7OH]9\u000b+UJ\u0001#\u001f;V\u0001\u0010'\u0017=S[]\"\u0013(Q\u0001\u0001.\u0010<X]]\u04d6";
        objectArray[1] = "\u001f\u000fGb}a\u001f\u000fP>qn\u0005DP q{\u00025\u0002y!";
        objectArray[2] = "\f\u0000T\u001c\u0014H\f\u0000C@\u0018G\u0016KC^\u0018R\u0011:\u0011\u0003N\u0019W";
        objectArray[3] = "K4CJC*W.A\u0016Y>G-\n\u0007]6A(PJX2T*\n\u0016T1@#VJ\u0118";
        objectArray[4] = "eg)KBbnh8\u0004?z}o1M";
        objectArray[5] = "44\r\u0006_H44\u001aZSG.\u007f\u001aDSR)\u000eM\u001d\n\u0016";
        objectArray[6] = "j\u000b?\u000bz*j\u000b(Wv%p@(Iv0w1s\u0014&";
        objectArray[7] = Integer.TYPE;
        Render$7.c[7] = "java/lang/Integer";
        objectArray[8] = "5\u0017";
        objectArray[9] = "U$\u001a\u0019X~K,\u0000V:bL1";
        objectArray[10] = "5Y09TI5Y'eXF/\u0012'{XS(cu.\u000b\u0011";
        objectArray[11] = "\u001bb\u001dcST\u001bb\n?_[\u0001)\n!_N\u0006XX}\n\tA#\n!_N\u0006XX}\n\t@";
        objectArray[12] = Void.TYPE;
        Render$7.c[12] = "java/lang/Void";
        objectArray[13] = "N\u007fbVRbRe`\nHvBf+\u001bL~DcqVIzQa+\nEyEhwV\u044a";
        objectArray[14] = "@\u0006\u001eN\u001eL@\u0006\t\u0012\u0012CZM\t\f\u0012V]<[QE\u0010\u0017G\t\f\u0012V]<[QJ\u0011\u0019";
        objectArray[15] = Float.TYPE;
        Render$7.c[15] = "java/lang/Float";
        objectArray[16] = "}<#4+4}<4h';gw4v'.`\u0006b.~l";
        objectArray[17] = Boolean.TYPE;
        Render$7.c[17] = "java/lang/Boolean";
        objectArray[18] = "uKQ`z~uKF<vqo\u0000F\"vdhq\u0016| 3xBD=dH-\u001a\u0014{";
        objectArray[19] = "b)1\u0005a\u0002b)&Ym\rxb&Gm\u0018\u007f\u0013v\u0013;R";
        objectArray[20] = "\u00174JW% \u001c;[\u0018D.\u00170_B";
        objectArray[21] = "J}(r\rVJ}?.\u0001YP6?0\u0001LWGmlU\u0007";
        objectArray[22] = "*v ,)x*v7p%w0=7n%b7Le3r)w77n%b7Le3s(v";
        objectArray[23] = "a\u001b(E$.a\u001b?\u0019(!{P?\u0007(4|!mZ\u007fr6Z?\u0007(4|!mZ\u007fq?";
        objectArray[24] = "\u001f.\u0018\n^~\u001f.\u000fVRq\u0005e\u000fHRd\u0002\u0014]\u0014\u0003&F";
        objectArray[25] = "\nRa9=Z\bL(F\"T\u0011Ety>Z\u000bF";
        objectArray[26] = "\u001aC4d@N\u001aC#8LA\u0000\b#&LT\u0007yr|\u0015\u0017";
        objectArray[27] = "\u0001tfR|Y\u0001tq\u000epV\u001b?q\u0010pC\u001cN$O!";
        objectArray[28] = "Z\u001b\bk\u007fbZ\u001b\u001f7sm@P\u001f)sxG!Nq!";
        objectArray[29] = "!v\"k3,!v57?#;=5)?6<Ldpht";
        objectArray[30] = Double.TYPE;
        Render$7.c[30] = "java/lang/Double";
        objectArray[31] = "\\\u001aff6=\\\u001aq::2FQq$:'A #zkc\u0007";
        objectArray[32] = " Rghw& Rp4{):\u0019p*{<=h\"w-v\u007f";
        objectArray[33] = "e\\m\u0003(]e\\z_$R\u007f\u0017zA$Gxf(\u001du\u0005<\u001dzA$Gxf(\u001du\u00053";
        objectArray[34] = "&+\u000f\"&3&+\u0018~*<<`\u0018`*);\u0011J<sm";
        objectArray[35] = "!Qb%'ntHw\u0015uT#\u00035~no`C1g\u001cm!\u0004bg'.a\u0000{\u0015";
        objectArray[36] = "[N^\\'=\u001c\u001eH\u001aV6\u000f\\P\u0005:\u0004]\u001b\fRmS^\u001bH\u0010o9\u0004K\f\u0004Vl\u000fKS].3\u001eE\u0001b9l\u001cEZ\u0001f)\u001fB0R6j\u001fBO\u001a;b\u0000 ";
        objectArray[37] = "\u0015vU4ckR&Cr\u0012`Ad[m~R\u0013#\u0007:+\u0005\u0010#Cx+oJs\u0007l\u0012d@#\u0002xo9\u001ce\u0002\n.xJi\u0007khlJ(;6oc]$Zp{c\u001c\u0018\u0007wtt\u0010yAct5,([3ogS`V;p\u0005";
        objectArray[38] = "\u000e\t\u0001<=BIY\u0017zLIZ\u001b\u000fe {\b\\S3p,U\u000b^h)\u0015\\W\u001ezL\u0010\f\u001f\u001d;&J\\[\t\u0002sA\\\u0004Pz,PRVo>1JF[\u000ex%J\u0007gS\u007f*]\u000b\u0006\u0015k*\u001c7\tVs<P\\\rW`u,\\\fP;tPU\f\u0004xLG\\XV:0N\\\f\u0015\u0002pQQ\u0016Sc6EQWol}\\RW\u000fh(\u0014KgS\u007f*]\u000b\u0006\u0015k*\u001c7W\u000f;1NH\u001f\u00023.,";
        objectArray[39] = "\u0016a{T~\u0011Q1m\u0012\u000f\u001aBsu\rc(\u00104)Z2\u007f\u00134m\u00186\u0015Id)\f\u000f\u001aNl{\u00141\u001bNe~j?\u001f\u0016rw\u0015w\u0012\u001em\u0015";
        objectArray[40] = "`\"\u001e\"\u0018S'r\bdiX40\u0010{\u0005jfwL,S=ew\bnPW?'Lzi_'r\u0016y\u000b\u0005;7\u0016\u001cU@?=L}\u0013T?|p\u007f\u0002@++\n,\u0012R`L\u001bwV\u0004a0\u0012w\u0002GYp\rz\u0018\u000186\u0019zY=:<M'R]c3\u001fxiXb=Hc\u0002X5s\f\u001cY]`1\u0012c\u0011Ph.p";
        objectArray[41] = "\\\u0000ZCFD\u001bPL\u00057O\b\u0012T\u001a[}ZR\u000fD\n*T\u001cID\tV\u0007\n\t\u00077\u001a\u0005WI\u001fHR\b_V}";
        objectArray[42] = ",@\u0015*K0yY\u0000\u001a\u01f4\n.G\u0010$\u0001di\u0017\u0006b";
        objectArray[43] = "w`?nP#00)(!(#r17M\u001aq5mo\u0010Mr5)\"\u0018'(em6!$,6i\"O#1v=P\u001f/%c/0_0/pQ`At3l.(L|,\u000e";
        objectArray[44] = "-}p\u000e\u0019oxde>\u014fU/zu\u0000S;h*cF";
        objectArray[45] = "IM\u000fV\\pBM\u001bU;\u0555s\u0017NVXrN@\u0001VDM";
        objectArray[46] = "<j#K^c{:5\r/hhx-\u0012CZ:?qE\u0017\r9?5\u0007\u0016gcoq\u0013/1b|)\u000f\u0017rwe?u\u0013pcuq\u0014Udc4MIRkt8,\u000fFk5\u0004q\bI|9e7\u001cI=\u00059?\u001aAju{}\n\u0011\r;f&\u0018Qm{y,\u000b/2ho.JWmya|u\u001fd5h7\u000fOta}MEO4xf2\rB<g\u0004";
        objectArray[47] = "C\u001d\u0018x\u001fF\u0004M\u000e>nM\u0017\u000f\u0016!\u0002\u007fEHJwV(\u0016\n\u0010#\u0002B\u0015\u001d\u000e)nE\u001b\u000fN _WK\u0014\u001dFR\u0013\u0002\u0001O,\bCF\u0015vy\u0003C\u0019L\u000e&\u0012MKsJ;\bYF\u0012\f/\b\u0018zO\u000b \u001f\u0014\u001b\t\u001f ^(F\u000e\u00107RI\u0000\u001a\u0010vnFC\u0002\u0006:\u0005BB\u0011OFRU\u001c\u0002J'\u0014A\u001cCv(_X\u001fC\u0016,\n\u0010\u0006sF&WU\u0018\f\u000e+_Jz";
        objectArray[48] = "'hMs\u0007\u001eoyQ!=\u04de\u0016=JxL\u0018w{^x\r";
        objectArray[49] = "\u0011KP1\u000f\u0013DRE\u0001\u01f8)\u001bKAl\u000e\u0013SZ]>";
        objectArray[50] = "qR*t{k6\u0002<2\n`%@$-fRw\u0007xu:\u0005t\u0007<83o.Wx,\nl*\u0004|8dk7D(Jcgp\u00046$dz0PD 7<u[(2r:3</!5<p@&!a\u007fHP| i9p\u0005+q1\u0005tA\";6d2U\"z\n95Z5vk\u007f!ZtJ6x.Mx+pl.\fDvwc9\u0000%0ccx<t*3x*C<';gH";
        objectArray[51] = ":N\u0016\r+O}\u001e\u0000KZDn\\\u0018T6v<\u001bD\u0003d!?\u001b\u0000AcKeKDUZGc\u001e\u0016J1D~\u001a\u00193jA:]\u001aL\"L2Bx";
        objectArray[52] = "#;|\u0003\u0014MdkjEeFw)rZ\tt%n.\rY#&njO\\I|>.[e\u001cw>q\u0002\u001dCf0#=\u0002\u001e**#\u0003\\\u001c{'\u0012T\u0007\u001b\"'|S\u001a[vU{_]\u001bh;|B\u001dO\u001a<p\u0005]Qt;mE\t#&(tLYB`<t\re\u001fg3c\u0001\u0004Ys3\"=Y^|$.\\\u001fJ|e\u0012\r\u0005\u001ag7mE\b\u0012xU";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "!O\u001c\f]Af\u001f\nJ,Ju]\u0012U@x'\u001aN\u0002\u001c/$\u001a\n@\u0015E~JNT,@c^IL@\u0011zA\u00132LTj\u0011B\u0002VP Sr\u0002L\u0016eC\rJA\u001ez!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$7.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$7.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = Render$7.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$7.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$7.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$7.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$7.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$7.a(clazz3, string2, clazz2)) != null) {
                    Render$7.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$7.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$7.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$7.b(1474893339794940L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Render$7.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$7.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$7.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Render$7.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$7.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$7.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$7.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$7.b(1474893339794940L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$7.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$7.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$7.b(1474893339794940L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00ba' || c == 'l' || c == 'W') {
                field = Render$7.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$7.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Render$7.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

