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
import org.rusherhack.client.impl.render.Render$7;
import org.rusherhack.client.impl.render.Render$21;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl8
extends class_11661 {
    private int field564;
    private final class_11661 field236;
    private static final long a = RusherhackImpl47.a(-5975123915644029633L, -5377491104518898778L, MethodHandles.lookup().lookupClass()).a(257488278532268L);
    private static final Object[] b = new Object[63];
    private static final String[] c = new String[63];

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_73483(class_4587 class_45872, class_1921 class_19212, class_11659.class_11660 object) {
        block5: {
            class_11661 class_116612;
            block4: {
                long l = a ^ 0x659341AE4FF4L;
                String string = Render$21.field582();
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        Object object3 = object;
                        super.method_73531(5 >> 3).method_73483(class_45872, class_19212, (class_11659.class_11660)((Object)((class_4587)((Object)((class_1921)((Object)((class_11659.class_11660)object2)))))));
                        class_116612 = ((RenderImpl8)object3).field236;
                        if (string == null) break block4;
                        if (class_116612 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl8.a(class_1512);
                    }
                    class_116612 = ((RenderImpl8)object).field236;
                }
                catch (class_151 class_1513) {
                    throw RenderImpl8.a(class_1513);
                }
            }
            class_116612.method_73483(class_45872, class_19212, (class_11659.class_11660)((Object)((class_4587)((Object)((class_1921)((Object)((class_11659.class_11660)object2)))))));
        }
    }

    @Override
    public void method_73481(class_4587 class_45872, class_2680 class_26802, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x1616EB2A2AD2L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-2056825374508281782L, (long)l);
                n4 = n2;
                RenderImpl8 c_C9BC42 = this;
                try {
                    try {
                        RenderImpl8 c_C9BC422 = c_C9BC42;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(2 & 5), (Object)class_45872, (Object)class_26802, (int)n, (int)n4, (int)RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-2056697348868017352L, (long)l), (long)-2056646024472838358L, (long)l);
                        callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC422, (long)-2057829546684719211L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-2057891748626670764L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-2057829546684719211L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-2057891748626670764L, (long)l);
                }
            }
            callSite.drawRectangle(class_45872, class_26802, (int)n, (int)n4, n3);
        }
    }

    @Override
    public void method_73480(class_4587 class_45872, class_811 class_8114, int n, int n2, int n3, int[] nArray, List<class_777> list, class_1921 class_19212, class_10444.class_10445 object) {
        block6: {
            class_11661 class_116612;
            long l;
            block5: {
                l = a ^ 0x4884129D2AC2L;
                String string = Render$21.field582();
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        Object object3 = object;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(3 >> 2), (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)((RenderImpl8)object).field564, (Object)nArray, list, (Object)class_19212, (Object)object2, (long)-2062203812570394317L, (long)l);
                        class_116612 = ((RenderImpl8)object3).field236;
                        if (string == null) break block5;
                        if (class_116612 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl8.a(class_1512);
                    }
                    class_116612 = ((RenderImpl8)object).field236;
                }
                catch (class_151 class_1513) {
                    throw RenderImpl8.a(class_1513);
                }
            }
            RenderImpl8.a("\u00c2", (Object)class_116612, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)n3, (Object)nArray, list, (Object)class_19212, (Object)object2, (long)-2060653268580631005L, (long)l);
        }
    }

    @Override
    public class_11788 method_73531(int n) {
        class_11788 class_117882;
        RenderImpl8 c_C9BC42;
        class_11788 class_117883;
        Render$7 c_309D98;
        Render$7 c_309D982;
        block3: {
            block2: {
                long l = a ^ 0x22A5AE0E2A73L;
                int n2 = n;
                RenderImpl8 c_C9BC422 = this;
                try {
                    Render$7 c_309D983;
                    c_309D982 = c_309D983;
                    c_309D98 = c_309D983;
                    RenderImpl8 c_C9BC423 = c_C9BC422;
                    class_117883 = super.method_73531(n2);
                    c_C9BC42 = c_C9BC423;
                    if (c_C9BC423.field236 == null) break block2;
                    class_117882 = c_C9BC422.field236.method_73531(n2);
                    break block3;
                }
                catch (class_151 class_1512) {
                    throw RenderImpl8.a(class_1512);
                }
            }
            class_117882 = null;
        }
        c_309D982(c_C9BC42, class_117883, class_117882);
        return c_309D98;
    }

    @Override
    public void method_73494(class_630 class_6302, class_4587 class_45872, class_1921 class_19212, int n, int n2, @Nullable class_1058 class_10582, boolean bl, boolean bl2, int n3, @Nullable class_11683.class_11792 class_117922, int n4) {
        block5: {
            CallSite callSite;
            int n5;
            long l;
            block4: {
                l = a ^ 0x2F11492D36E9L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-49670164896314255L, (long)l);
                n5 = n3;
                RenderImpl8 c_C9BC42 = this;
                try {
                    try {
                        RenderImpl8 c_C9BC422 = c_C9BC42;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(2 & 5), (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n5, null, (int)RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-50069904837251325L, (long)l), (long)-50282403071909672L, (long)l);
                        callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC422, (long)-51184560866933842L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-50701383566801041L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-51184560866933842L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-50701383566801041L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n5, (Object)class_117922, (int)n4, (long)-51534555259824207L, (long)l);
        }
    }

    public void field545(int n) {
        long l = a ^ 0x54E954ED5E91L;
        int n2 = n;
        RenderImpl8 c_C9BC42 = this;
        c_C9BC42.field564 = n2;
    }

    @Override
    public void method_73488(class_4587 class_45872, class_10017 class_100172, Quaternionf object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x71A6152FD31L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)3789674858868393897L, (long)l);
                RenderImpl8 c_C9BC42 = c_C9BC422;
                RenderImpl8 c_C9BC422 = object;
                object = c_C9BC42;
                try {
                    try {
                        callSite = RenderImpl8.a("\u00fa", (Object)object, (long)3788107702458452086L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)3788643664895315127L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)object, (long)3788107702458452086L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)3788643664895315127L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (Object)class_100172, (Object)c_C9BC422, (long)3788996824545457522L, (long)l);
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
            class_11661 class_116612;
            block4: {
                long l = a ^ 0x50BE39CF7BBEL;
                String string = Render$21.field582();
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        class_116612 = ((RenderImpl8)object).field236;
                        if (string == null) break block4;
                        if (class_116612 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl8.a(class_1512);
                    }
                    class_116612 = ((RenderImpl8)object).field236;
                }
                catch (class_151 class_1513) {
                    throw RenderImpl8.a(class_1513);
                }
            }
            class_116612.method_74315((class_11659.class_11947)object2);
        }
    }

    @Override
    public void method_73478(class_4587 class_45872, float f, float f2, class_5481 class_54812, boolean bl, class_327.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block5: {
            CallSite callSite;
            int n5;
            long l;
            block4: {
                l = a ^ 0x1CBBD3E1D9E3L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)1172548427442512763L, (long)l);
                n5 = n4;
                RenderImpl8 c_C9BC42 = this;
                try {
                    try {
                        callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)1170958181737049252L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)1171477922086496357L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)1170958181737049252L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)1171477922086496357L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (float)f, (float)f2, (Object)class_54812, (boolean)bl, (Object)((Object)class_64152), (int)n, (int)n2, (int)n3, (int)n5, (long)1172366914869255031L, (long)l);
        }
    }

    @Override
    public void method_73482(class_4587 class_45872, @Nullable class_243 class_2432, int n, class_2561 class_25612, boolean bl, int n2, double d, class_12075 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x3F5A4517C230L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)835023506655770792L, (long)l);
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        callSite = RenderImpl8.a("\u00fa", (Object)object, (long)834071527932573559L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)833956579628528566L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)object, (long)834071527932573559L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)833956579628528566L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (Object)class_2432, (int)n, (Object)class_25612, (boolean)bl, (int)n2, (double)d, (Object)object2, (long)833908329901753029L, (long)l);
        }
    }

    @Override
    public void method_72953() {
        RenderImpl8 c_C9BC42;
        block5: {
            block6: {
                long l = a ^ 0x6F3FBEA7DB25L;
                String string = Render$21.field582();
                try {
                    try {
                        c_C9BC42 = this;
                        if (string == null) break block5;
                        if (c_C9BC42.field236 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl8.a(class_1512);
                    }
                    this.field236.method_72953();
                }
                catch (class_151 class_1513) {
                    throw RenderImpl8.a(class_1513);
                }
            }
            c_C9BC42 = this;
        }
        super.method_72953();
    }

    @Override
    public <S> void method_73490(class_3879<? super S> class_38792, S s, class_4587 class_45872, class_1921 class_19212, int n, int n2, int n3, @Nullable class_1058 object, int n4, @Nullable class_11683.class_11792 class_117922) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x418E4B7E43L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-5195563598120893221L, (long)l);
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        Object object3 = object;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(5 >> 3), class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)object2, (int)RenderImpl8.a("\u00fa", (Object)object, (long)-5195971998955952215L, (long)l), null, (long)-5196471308417078805L, (long)l);
                        callSite = RenderImpl8.a("\u00fa", (Object)object3, (long)-5197144377294812412L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-5196608556425080891L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)object, (long)-5197144377294812412L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-5196608556425080891L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)object2, (int)n4, (Object)class_117922, (long)-5195652122007166321L, (long)l);
        }
    }

    @Override
    public void method_73485(class_4587 class_45872, class_11791 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x1D6EAE196F3EL;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-6442193381549419098L, (long)l);
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        Object object3 = object;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(3 & 4), (Object)class_45872, (Object)object2, (long)-6440375862216545622L, (long)l);
                        callSite = RenderImpl8.a("\u00fa", (Object)object3, (long)-6440968156591777159L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-6441012628745281864L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)object, (long)-6440968156591777159L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-6441012628745281864L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (Object)object2, (long)-6441339571755444592L, (long)l);
        }
    }

    @Override
    public void method_73486(class_4587 class_45872, class_10017.class_10018 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x7D33BD1D0D41L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-4258194002951817255L, (long)l);
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        callSite = RenderImpl8.a("\u00fa", (Object)object, (long)-4259712781529712634L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-4259405246787126073L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)object, (long)-4259712781529712634L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-4259405246787126073L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (Object)object2, (long)-4259532554296534790L, (long)l);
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
            class_11661 class_116612;
            block4: {
                long l = a ^ 0x5AC3EE55AD6CL;
                String string = Render$21.field582();
                RenderImpl8 c_C9BC42 = object2;
                Object object2 = object;
                object = c_C9BC42;
                try {
                    try {
                        class_116612 = ((RenderImpl8)object).field236;
                        if (string == null) break block4;
                        if (class_116612 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RenderImpl8.a(class_1512);
                    }
                    class_116612 = ((RenderImpl8)object).field236;
                }
                catch (class_151 class_1513) {
                    throw RenderImpl8.a(class_1513);
                }
            }
            class_116612.method_73479(class_45872, f, (List<class_10017.class_11680>)((Object)((class_4587)((Object)((List)object2)))));
        }
    }

    @Override
    public void method_73484(class_4587 class_45872, class_1921 class_19212, class_1087 class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x6A8CD1FD00E5L;
                CallSite callSite2 = RenderImpl8.a("\u00e6", (long)-3944083852192138627L, (long)l);
                n4 = n2;
                RenderImpl8 c_C9BC42 = this;
                try {
                    try {
                        RenderImpl8 c_C9BC422 = c_C9BC42;
                        RenderImpl8.a("\u00c2", (Object)super.method_73531(3 ^ 3), (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n4, (int)RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-3944493350560933617L, (long)l), (long)-3944897822827197993L, (long)l);
                        callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC422, (long)-3943356172700289630L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1512, (long)-3943012792299064989L, (long)l);
                    }
                    callSite = RenderImpl8.a("\u00fa", (Object)c_C9BC42, (long)-3943356172700289630L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl8.a("\u00e6", (Object)class_1513, (long)-3943012792299064989L, (long)l);
                }
            }
            RenderImpl8.a("\u00c2", (Object)callSite, (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n4, (int)n3, (long)-3944712738186760701L, (long)l);
        }
    }

    public RenderImpl8(class_11661 class_116612) {
        long l = a ^ 0x4E6D8EE52E5FL;
        RenderImpl8 c_C9BC42 = class_116613;
        class_11661 class_116613 = class_116612;
        class_11661 class_116614 = class_116612 = c_C9BC42;
        class_116612();
        ((RenderImpl8)class_116614).field564 = 3 & 4;
        ((RenderImpl8)class_116614).field236 = class_116613;
    }

    static {
        RenderImpl8.a();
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
            case 0 -> 17;
            case 1 -> 10;
            case 2 -> 16;
            case 3 -> 0;
            case 4 -> 46;
            case 5 -> 18;
            case 6 -> 33;
            case 7 -> 13;
            case 8 -> 57;
            case 9 -> 41;
            case 10 -> 25;
            case 11 -> 14;
            case 12 -> 40;
            case 13 -> 2;
            case 14 -> 55;
            case 15 -> 26;
            case 16 -> 9;
            case 17 -> 36;
            case 18 -> 1;
            case 19 -> 7;
            case 20 -> 45;
            case 21 -> 37;
            case 22 -> 20;
            case 23 -> 58;
            case 24 -> 29;
            case 25 -> 4;
            case 26 -> 52;
            case 27 -> 42;
            case 28 -> 62;
            case 29 -> 43;
            case 30 -> 6;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 21;
            case 34 -> 53;
            case 35 -> 12;
            case 36 -> 22;
            case 37 -> 44;
            case 38 -> 11;
            case 39 -> 28;
            case 40 -> 23;
            case 41 -> 34;
            case 42 -> 63;
            case 43 -> 54;
            case 44 -> 48;
            case 45 -> 24;
            case 46 -> 39;
            case 47 -> 49;
            case 48 -> 47;
            case 49 -> 8;
            case 50 -> 51;
            case 51 -> 27;
            case 52 -> 50;
            case 53 -> 56;
            case 54 -> 35;
            case 55 -> 38;
            case 56 -> 3;
            case 57 -> 60;
            case 58 -> 31;
            case 59 -> 61;
            case 60 -> 30;
            case 61 -> 19;
            case 62 -> 32;
            default -> 59;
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
        RenderImpl8.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "C\u0012U+fuC\u0012BwjzYYBijo^(\u00104<$\u0015";
        objectArray[1] = "/\\)\u001e\u001c6/\\>B\u001095\u0017>\\\u0010,2fk\u0003A";
        objectArray[2] = "\u0011\u0019]b\u0016o\u0011\u0019J>\u001a`\u000bRJ \u001au\f#\u001dyC1";
        objectArray[3] = "-Jx~_'-Jo\"S(7\u0001o<S=0p=i\u0000\u007f";
        objectArray[4] = Integer.TYPE;
        RenderImpl8.c[4] = "java/lang/Integer";
        objectArray[5] = "\u0019]\u001bJO:\u0019]\f\u0016C5\u0003\u0016\f\bC \u0004g^T\u0017k";
        objectArray[6] = Boolean.TYPE;
        RenderImpl8.c[6] = "java/lang/Boolean";
        objectArray[7] = "\u0005/o#0;\u0005/x\u007f<4\u001fdxa<!\u0018\u0015*<kjXnxa<!\u0018\u0015*<jkY";
        objectArray[8] = Void.TYPE;
        RenderImpl8.c[8] = "java/lang/Void";
        objectArray[9] = "r\u0018\u0013rG\fr\u0018\u0004.K\u0003hS\u00040K\u0016o\"Vm\u001cS-";
        objectArray[10] = "@71w[6\\-3+A\"L.x:E*J+\"w@._)x+L-K $w\u0100";
        objectArray[11] = "G]3Jc@LR\"\u0005\u001eX_U+L";
        objectArray[12] = "\u0005[>\u0016\bP\u0019A<J\u0012D\tBw[\u0016L\u000fG-\u0016\u0013H\u001aEwJ\u001fK\u000eL+\u0016\u0410";
        objectArray[13] = "O]\u0002<rFO]\u0015`~IU\u0016\u0015~~\\RgG'.";
        objectArray[14] = "t)<8\u0019@t)+d\u0015Onb+z\u0015Zi\u0013{.C\u0010";
        objectArray[15] = "\u0019[\u001b-_[\u0012T\nb>U\u0019_\u000e8";
        objectArray[16] = "Y\u0012T\u0005Y Y\u0012CYU/CYCGU:D(\u0011\u001a\u0002|\u000eSCGU:D(\u0011\u001a\r}\u0000";
        objectArray[17] = "\u00198yI}{\u00198n\u0015qt\u0003sn\u000bqa\u0004\u0002<V&'Nyn\u000bqa\u0004\u0002<V&$G";
        objectArray[18] = "\u000526k&k\u00052!7*d\u001fy!)*q\u0018\bst|;Z";
        objectArray[19] = "zo\u00178\u0007Wzo\u0000d\u000bX`$\u0000z\u000bMgUR&Z\u000f#.\u0000z\u000bMgUR&Z\u000f,";
        objectArray[20] = "sb9\u001a|\u0015sb.Fp\u001ai).Xp\u000fnX\u007f\u0002)L";
        objectArray[21] = "Oh4cj\u001dOh#?f\u0012U##!f\u0007RRq}7E\u0016";
        objectArray[22] = "EMXX\u0002IGS\u0011'\u001dG^ZM\u0018\u0001IDY";
        objectArray[23] = "4\u0011H\u00130g4\u0011_O<h.Z_Q<})+\u0004\fl";
        objectArray[24] = "L\b";
        objectArray[25] = "2:,5N\f,26z,\u0010+/";
        objectArray[26] = "I9\u001f-C'I9\bqO(Sr\boO=T\u0003Z3\u001az\u0013x\boO=T\u0003Z3\u001az\u0012";
        objectArray[27] = "=\u0010";
        objectArray[28] = "\t3a0H5\t3vlD:\u0013xvrD/\u0014\t$.\u001dk";
        objectArray[29] = Float.TYPE;
        RenderImpl8.c[29] = "java/lang/Float";
        objectArray[30] = "$u\u001b^/\n$u\f\u0002#\u0005>>\f\u001c#\u00109OZDzR";
        objectArray[31] = "gT)\u0019P5gT>E\\:}\u001f>[\\/znn\u0005\nxj]<DN\u0003?\u0005l\u0002";
        objectArray[32] = "UA\u0003\u0012TPUA\u0014NX_O\n\u0014PXJH{E\b\n";
        objectArray[33] = "LL-rtGLL:.xHV\u0007:0x]Qvki/\u001f";
        objectArray[34] = Double.TYPE;
        RenderImpl8.c[34] = "java/lang/Double";
        objectArray[35] = "!BF\u0012~W!BQNrX;\tQPrM<x\u0003\u000e#\tz";
        objectArray[36] = "\u0003\u001d\u0010?mZT\u0007\u001fEjNO\u001eF)X\u001c\bB\u0011x\u000f\u001aVAC81HN\u001d\u001bEdYH\u0017C'4NSO!{?\u001d\\\u001aX*\u007fDV~";
        objectArray[37] = "LeL\u0010Y\u0006\u001b\u007fCj^\u0012\u0000f\u001a\u0006l@G:LR;N\u0003?\u0012\u001b\u0003\u001d\u001ak\u001bjR\u000e\u001d<C\u0006\u0001\u000e\f8}S^@\u001e{C\u0001F\u001cF\u0006G\u0001\u0007\u0003\u0016kC\u0006B\u0012|=\u0010\u0018Z\u0011Mb\u001cR\\\u007fGk\u000f\u000bUN\u0018gE\r;D\u0011t\u001c\u0004\n\u001b\u001d>\u001aj\u0000\u001e\u0019:\u0007[J\u0015\u00139}QV\r\u001dhL\u000eZG\u001b\u0006@\u0003Q\u0005\u0002\u007fB\u0017JN|8MTT\u001b\u0005i\r\r^\u007f";
        objectArray[38] = "\u0014K8\u0005\u000bpXO|\u0007v$GR'\u001c\u001a\u0016\u0015\u0015{KOA\u0013Kx\u0019\u000b\u007fAS$Av,G@-\u0017O{GS,{M,XO)J\u0012 \u0012IG@\u001b3K@v\u001f\u0017yM.|\u0016\u0004 D\u001f#\u001aN&*\u0010wE\u0019%SA7\u001c\u0013A";
        objectArray[39] = "/\u001a\u007f\u001cGhc\u001e;\u001e:<|\u0003`\u0005V\u000e.D<S\u0006Yn\u001d9\u0006Q'u\u001b0b\u0003<.\u001d}\\Q$rE\u0000XQem\u0015m\\V |\u007f;\u000fH8\u007fNd\u0003\u0002>\u0011Dm\u0010[7 \u001baZ]Y*\u001ee^@h`\u0015o]:es\u001f?_E+`\u0018qb\u0006;q@=\u001dH(v\u000e\u0000YW+p\u00111\u0006[av\u007f=\u000bP#o\u0006?\u001fKh\u0011Dm\u0010[7 \u001baZ]Y/O>\r^ ~\u000fg\u0007:";
        objectArray[40] = "'{zA\u001c5k\u007f>CaatbeX\rS&\">\u0006\\\u0004s{tE\u0011hv'{\u0002a:) j[\u0018kiy`?";
        objectArray[41] = "N\u000bo+B+\u0002\u000f+)?\u007f\u001d\u0012p2SMOU,e\u0001\u001aI\u000b/7B$\u001b\u0013so?v\u0013\u001en5]jJ\u0012.U\u0001*N\u0001t,Pj\u0017\u000b\u0010";
        objectArray[42] = "\u0002-9\u0014\u0017\u0014N)}\u0016j@Q4&\r\u0006r\u0003szZP%\u0005-y\b\u0017\u001bW5%Pj@_sv\t\u0001XD/|jQHN)([\u000eD\u0004/F\fW\u0018[t{\u000e\u001bJMHz\b\n\u001a\u000174\u001b\rT<s+\u0018\u000bK\r,'R\r%Z+#V\u001bD\u0005&%\u0007jBE\"7S\u001bX\u00030yjT\u0015\u0002'\"\u0013\u0005U[-F";
        objectArray[43] = "\u0002BKVxyN\u001b\u001f@Bi2\u0013MO\"|[\u001b\u001b\fy\u0000\u0003M]P>i\u000b\u001b\u001e\u000bB";
        objectArray[44] = "u73)b79ng?X\u0258Ei?0&3t%;t$";
        objectArray[45] = "\u0016%\u0010q\t|Z!Tst(E<\u000fh\u0018\u001a\u0017{S?OM\u0011%Pm\tsC=\f5twC|\u0013e\u0019sD9\u0002\u000f\u001f'E*\u0001wM}P+o1DsG$\u0016`\u0004*M@";
        objectArray[46] = "\u0018XQm!nOB^\u0017&zT[\u0007{\u0014(\u0013\u0007P,C.M\u0004\u0002j}|UXZ\u0017y|\u0014G\nz}{QV`|)zBU\u0018.soC;^'}xLB\u000fg$r(";
        objectArray[47] = "r`KS,J%zD)+^>c\u001dE\u0019\fy?J\u0011N\n'<\u0018TpX?`@)!Y(bG\u00191]zsz\u0012#A#mKM/\u000b%\u0003AD<R,2\u001eHvTB8\u0017[/]sg\u001b\u0011)3 >G\u0010?\\|~CKNS'zAO~Y.b\u0000)tX~\u007f\u0010Dp_;nzHsN)8@S'H+\u0003D\u0019p\\&z\u0015Y)VB";
        objectArray[48] = "[e1U \u0004\u0017auW]P\b|.L1bZ;r\u001bm5\\eqI \u000b\u000e}-\u0011]X\u0003k*G,ZX0s+3K\u0006q$La\u0005\nlN\u0015m\u000b\nd7D-R\u0000\u0000";
        objectArray[49] = "t\u0005#+o.#\u001f,Qh:8\u0006u=Zh\u007fZ#m\r(&_v:s3 V\u0012hhh&\u001b,:p4~f(:1+.\u000b,=t:D]\u007f#l9u\u0002sijW\u007f\u000b`0cf \u0007*6\rl%\u0003.+<&.\t-Q15$Y/.\u007f&#\u0017\u0012mo7{[m#|05f)<\u007f6*Wv050D[{;w)=Yo <W\u007f\u000b`0cf \u0007*6\ritX}5t84\u0001wQ";
        objectArray[50] = "\u0005Sr^LPI\n&HvLXO{_\u001a~\n\b&\u0003O)\u000e^iY\u0018\u0018QR#_v\u0019V\u0002aZ\u000fNL\r\u001b";
        objectArray[51] = "C]U\bc/\u000fY\u0011\n\u001e{\u0010DJ\u0011rIB\u0003\u0016F\"\u001eD]\u0015\u0014c \u0016EIL\u001e$\u0016\u0004V\u001cs \u0011AGv|~\u0011\u0006R\u001fzw\u0006]*\u0015\u007f}LX\u0016Kb%F8I\u0017}/\u001d\u0004\u0017\n%%}[K\u0015/~A\u0005VM%\u001eFUX\u0017p/\u0019Y\u0012\u0011\u001e%\u0010JK\u0018/z\u001c\u0000Mv%s\u000fYDGz\u007fE_*H. \u0012\\S\u0019ny\u00188";
        objectArray[52] = "\u0006d5N\u000eJJ`qLs\u001eU}*W\u001f,\u0007:v\u000fB{\u0001duR\u000eES|)\ns\u0018Yb{POFD:q0\u0013\u001eA:,\u0000\u0019\u0017Y{J\u000eCEWe3_\u0003\u001c]\u0001";
        objectArray[53] = "U;c,\t2\u0019?'.tf\u0006\"|5\u0018TTe bL\u0003R;#0\t=\u0000#\u007fhtl\u00014}oD|\u0005flROn\u0019?rc\u0010bS9\u001ci\u0019q\n0-6\u0015;\f^'?\u0006b\u0005ox3Ldk<!oMr\u0004`ak\u0016\u0003\u000b;ei\u00123\u00012}(t9\u0000b`8\u0019=\u0007'qR\u0015>\u00165'h\u000ej\u00107\u001clD=\u0004:e=\u0004d\u000e^";
        objectArray[54] = "D;\u001b\u0006!\u0015\u0013!\u0014|&\u0001\b8M\u0010\u0014SOd\u001a@CU\u0011gH\u0001}\u0007\t;\u0010|y\u0007H$@\u0011}\u0000\r5*\u001e#\u0000J C\u0018*\u0017\u0011XI\u001d ]\u0014d\u0017\u0000xWt;K\u001fr\fHeVGxl\u00179IM#PI$\u0011GCW\u0019*K\u0012r\b\u0015`M|x\u0001\u00069DM'\rL?*G.\u001e\u00156\u001b\u0018\"T\u0013X\u0014L}\u0003\u0010!E\f$\tt";
        objectArray[55] = "):u87Qe>1:J\u0005z#j!&7(d6vw`.:5$7^|\"i|J\u000bm$c$([z?;FtP)0n?%\u0010p:\n";
        objectArray[56] = "\u001eNh\b\u0018*RJ,\ne~MWw\u0011\tL\u001f\u0010+IU\u001b\u0019N(\u0014\u0018%KVtLexAH&\u0016Y&\\\u0010,v\u0006zC\u001awJXg\u001b\u0010\u0017\u0012\ta]\u0017q\r\u0019k\u001f++\u0014\u0005$\u001dTe\u0007\u0002j OmK\u000b \u0011A+\u0016\u001f\u001b\u001bFe\u0017\u000b*DJ/\u0011e MYv\u0018T\u007fA\u0013pv^vRJyG\u0001z\u0018L\u0017M\biAE&\u0012\u0004#G+)F[tDRx\u0006\u0002~ ";
        objectArray[57] = "`;\u00172Qg,?S0,33\"\b+@\u0001aeT}\u0014Vo!Q#]n<8\u0005*,?/?Rr@l/.VL\u00153a<\u0015rG+=dhvGj\"4\u0005r@/3^S!^70o\f-\u00141^e\u0005>M8o:\ttKVe3\u001a-Bg:?P+,m?;T6\u001d'41WL\u0017;,?\u0006}H7f9hqE<$ \u0011sQ'o^V|\u00129:'\u0007<K3^";
        objectArray[58] = "@\u0004bx\t\u001aEG#69\u056b\u007f\u0001a%K\u0018\u0019Ro0Vs";
        objectArray[59] = " \u007f\u000bgiwl{Oe\u0014#sf\u0014~x\u0011!!I\"-F%w\u0006xzwz{L~\u0014v}+\u000e{m!g$t";
        objectArray[60] = "\t\txu!DEP,c\u001b\u04c79R|azS\b\rp+|";
        objectArray[61] = "536'nmb)9]iyy0`1[+>l7d\f-`oe 2\u007fx3=]ayk:kd6yx;\u0007fafd>69m,bP<0~ukac<4s\u0005kj/mz44fek\u0014;`92hmj `8\f";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "up?3}a9t{1\u00005&i *l\u0007t/qp;Pu%~\"d)$e'(\u0000";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl8.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl8.b[n] = clazz = Class.forName(c[n]);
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
        Field field = RenderImpl8.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl8.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl8.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl8.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl8.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl8.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl8.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl8.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl8.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl8.b(1112932596826698L, 0L);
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
        Method method = RenderImpl8.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl8.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl8.a(l, l2);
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
                clazz3 = RenderImpl8.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl8.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl8.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl8.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl8.b(1112932596826698L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl8.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl8.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl8.b(1112932596826698L, 0L);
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
            if (c == '\u00fa' || c == 'N' || c == '\u00c3' || c == '\u00aa') {
                field = RenderImpl8.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl8.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl8.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

