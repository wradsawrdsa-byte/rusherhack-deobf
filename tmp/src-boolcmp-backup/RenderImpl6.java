/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Quaternionf
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.rusherhack.client.impl.render;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_10444;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11659;
import net.minecraft.class_11683;
import net.minecraft.class_11785;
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
import org.rusherhack.client.impl.render.Render$8;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class RenderImpl6
implements class_11659 {
    private final boolean field74;
    private static final class_1921 z;
    private final int decode7;
    private final Map<class_1921, class_1921> field265;
    private final boolean field429;
    private final class_11659 string23;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void method_73494(class_630 class_6302, class_4587 class_45872, class_1921 class_19212, int n, int n2, @Nullable class_1058 class_10582, boolean bl, boolean bl2, int n3, @Nullable class_11683.class_11792 class_117922, int n4) {
        block5: {
            RenderImpl6 c_A9D0D1;
            int n5;
            long l;
            block4: {
                l = a ^ 0x225872D363D2L;
                CallSite callSite = RenderImpl6.b("\u00d4", (long)-8321012088078433108L, (long)l);
                n5 = n4;
                RenderImpl6 c_A9D0D12 = this;
                try {
                    try {
                        c_A9D0D1 = c_A9D0D12;
                        if (callSite == null) break block4;
                        if (RenderImpl6.b("y", (Object)c_A9D0D1, (long)-8321987065794969052L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-8318820785479922713L, (long)l);
                    }
                    c_A9D0D1 = c_A9D0D12;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-8318820785479922713L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)c_A9D0D1, (Object)RenderImpl6.b("y", (Object)c_A9D0D1, (long)-8321987065794969052L, (long)l), (Object)class_6302, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (Object)class_10582, (boolean)bl, (boolean)bl2, (int)n3, (Object)class_117922, (int)n5, (long)-8319863421972653540L, (long)l);
        }
    }

    @Override
    public void method_73481(class_4587 class_45872, class_2680 class_26802, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x2906299FD026L;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)4571673458669664088L, (long)l);
                n4 = n3;
                RenderImpl6 c_A9D0D1 = this;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)4572938698884772304L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)4573853800210233363L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)4572938698884772304L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)4573853800210233363L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (Object)class_26802, (int)n, (int)n2, (int)n4, (long)4573009646427898065L, (long)l);
        }
    }

    private <S> void field113(class_11785 class_117852, class_3879<? super S> class_38792, S s, class_4587 class_45872, class_1921 class_19212, int n, int n2, int n3, @Nullable class_1058 class_10582, int n4, @Nullable class_11683.class_11792 class_117922) {
        block18: {
            class_11785 class_117853;
            int n5;
            long l;
            block19: {
                CallSite callSite;
                block17: {
                    RenderImpl6 c_A9D0D1;
                    CallSite callSite2;
                    block15: {
                        block16: {
                            l = a ^ 0x30DCAD994BD6L;
                            callSite2 = RenderImpl6.b("\u00d4", (long)-6592776090248237912L, (long)l);
                            n5 = n2;
                            c_A9D0D1 = this;
                            try {
                                try {
                                    callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)-6588143285602153761L, (long)l);
                                    if (callSite2 == null) break block15;
                                    if (callSite != false) {
                                    }
                                    break block16;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-6590580351114976285L, (long)l);
                                }
                                RenderImpl6.b("\u00f4", (Object)class_117852, class_38792, s, (Object)class_45872, (Object)RenderImpl6.b("\u00f4", (Object)c_A9D0D1, (Object)class_19212, (long)-6591256443777210210L, (long)l), (int)n, (int)n5, (int)RenderImpl6.b("y", (Object)c_A9D0D1, (long)-6591781748223207934L, (long)l), (Object)class_10582, (int)(5 >> 3), null, (long)-6591886313834930994L, (long)l);
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-6590580351114976285L, (long)l);
                            }
                        }
                        RenderImpl6.b("\u00f4", (Object)class_117852, class_38792, s, (Object)class_45872, (Object)RenderImpl6.b("\u00f4", (Object)c_A9D0D1, (Object)class_19212, (long)-6588098769805735454L, (long)l), (int)n, (int)n5, (int)n3, (Object)class_10582, (int)n4, (Object)class_117922, (long)-6591886313834930994L, (long)l);
                        callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)-6588887719404745931L, (long)l);
                    }
                    try {
                        try {
                            try {
                                if (callSite2 == null) break block17;
                                if (callSite == false) break block18;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1514, (long)-6590580351114976285L, (long)l);
                            }
                            class_117853 = c_A9D0D1;
                            if (callSite2 == null) break block19;
                        }
                        catch (class_151 class_1515) {
                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1515, (long)-6590580351114976285L, (long)l);
                        }
                        callSite = RenderImpl6.b("\u00f4", (Object)class_117853, (Object)class_19212, (long)-6589058937719820800L, (long)l);
                    }
                    catch (class_151 class_1516) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1516, (long)-6590580351114976285L, (long)l);
                    }
                }
                if (callSite != false) break block18;
                class_117853 = class_117852;
            }
            RenderImpl6.b("\u00f4", (Object)class_117853, class_38792, s, (Object)class_45872, (Object)RenderImpl6.b("M", (long)-6591304949011550912L, (long)l), (int)n, (int)n5, (int)-1, null, (int)(5 >> 3), null, (long)-6591886313834930994L, (long)l);
        }
    }

    @Override
    public void method_73484(class_4587 class_45872, class_1921 class_19212, class_1087 class_10872, float f, float f2, float f3, int n, int n2, int n3) {
        block5: {
            CallSite callSite;
            int n4;
            long l;
            block4: {
                l = a ^ 0x15F6AE5B26CL;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)6718227773479736594L, (long)l);
                n4 = n3;
                RenderImpl6 c_A9D0D1 = this;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)6718385335150285722L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)6715922116201650777L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)6718385335150285722L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)6715922116201650777L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (Object)class_19212, (Object)class_10872, (float)f, (float)f2, (float)f3, (int)n, (int)n2, (int)n4, (long)6716166044961483206L, (long)l);
        }
    }

    @Override
    public void method_73485(class_4587 class_45872, class_11791 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x21CA46EFF8A3L;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)1726233279673540573L, (long)l);
                RenderImpl6 c_A9D0D1 = object2;
                Object object2 = object;
                object = c_A9D0D1;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)object, (long)1725827848441813333L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)1728431180013490326L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)object, (long)1725827848441813333L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)1728431180013490326L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (Object)object2, (long)1729350719715524962L, (long)l);
        }
    }

    @Override
    public void method_74315(class_11659.class_11947 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x2CA1BC22004FL;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)-1217980233065699535L, (long)l);
                RenderImpl6 c_A9D0D1 = object2;
                Object object2 = object;
                object = c_A9D0D1;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)object, (long)-1216163063232454215L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-1220314507039725446L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)object, (long)-1216163063232454215L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-1220314507039725446L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)object2, (long)-1216191562829571205L, (long)l);
        }
    }

    @Override
    public class_11785 method_73529(int n) {
        RenderImpl6 c_A9D0D1;
        long l = a ^ 0x13B353BD50E0L;
        int n2 = n;
        RenderImpl6 c_A9D0D12 = c_A9D0D1 = this;
        return new Render$8(c_A9D0D12, (class_11785)((Object)RenderImpl6.b("\u00f4", (Object)RenderImpl6.b("y", (Object)c_A9D0D12, (long)-4634083955643289322L, (long)l), (int)n2, (long)-4633738325476739486L, (long)l)));
    }

    @Override
    public void method_73488(class_4587 class_45872, class_10017 class_100172, Quaternionf object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x3B47DC011F9FL;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)-1096403823791376159L, (long)l);
                RenderImpl6 c_A9D0D1 = c_A9D0D12;
                RenderImpl6 c_A9D0D12 = object;
                object = c_A9D0D1;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)object, (long)-1094579470620737943L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-1098731465261762646L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)object, (long)-1094579470620737943L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-1098731465261762646L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (Object)class_100172, (Object)c_A9D0D12, (long)-1096834822745013867L, (long)l);
        }
    }

    @Override
    public void method_73483(class_4587 class_45872, class_1921 class_19212, class_11659.class_11660 object) {
        block9: {
            Object object2;
            Object object3;
            class_4587 class_45873;
            CallSite callSite;
            long l;
            block12: {
                block11: {
                    Object object4;
                    block10: {
                        CallSite callSite2;
                        block8: {
                            l = a ^ 0x4BFE2535D8E0L;
                            callSite2 = RenderImpl6.b("\u00d4", (long)4014882316630114206L, (long)l);
                            RenderImpl6 c_A9D0D1 = object5;
                            Object object5 = object;
                            object = c_A9D0D1;
                            try {
                                try {
                                    callSite = RenderImpl6.b("y", (Object)object, (long)4012766077531715862L, (long)l);
                                    if (callSite2 == null) break block8;
                                    if (callSite == null) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)4017198997477519573L, (long)l);
                                }
                                callSite = RenderImpl6.b("y", (Object)object, (long)4012766077531715862L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)4017198997477519573L, (long)l);
                            }
                        }
                        try {
                            try {
                                class_45873 = class_45872;
                                object4 = object;
                                if (callSite2 == null) break block10;
                                if (RenderImpl6.b("y", (Object)object4, (long)4009415007461939689L, (long)l) == false) break block11;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1514, (long)4017198997477519573L, (long)l);
                            }
                            object4 = object;
                        }
                        catch (class_151 class_1515) {
                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1515, (long)4017198997477519573L, (long)l);
                        }
                    }
                    object3 = RenderImpl6.b("\u00f4", (Object)object4, (Object)class_19212, (long)4013089954900687784L, (long)l);
                    object2 = object5;
                    break block12;
                }
                object3 = class_19212;
                object2 = object5;
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45873, (Object)object3, (Object)object2, (long)4013681462120983454L, (long)l);
        }
    }

    private void field523(class_11785 class_117852, class_4587 class_45872, class_811 class_8114, int n, int n2, int n3, int[] nArray, List<class_777> list, class_1921 object, class_10444.class_10445 class_104452) {
        block21: {
            Object object2;
            long l;
            block22: {
                CallSite callSite;
                block20: {
                    Object object3;
                    CallSite callSite2;
                    block17: {
                        block18: {
                            l = a ^ 0x6F80FAD84CD5L;
                            callSite2 = RenderImpl6.b("\u00d4", (long)-6664590435772421205L, (long)l);
                            RenderImpl6 c_A9D0D1 = object4;
                            Object object4 = object;
                            object = c_A9D0D1;
                            try {
                                try {
                                    object3 = object;
                                    if (callSite2 == null) break block17;
                                    if (RenderImpl6.b("y", (Object)object3, (long)-6660426057548689956L, (long)l) != false) {
                                    }
                                    break block18;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-6662282580376787744L, (long)l);
                                }
                                RenderImpl6.b("\u00f4", (Object)class_117852, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)(2 & 5), (Object)RenderImpl6.b("\u00f4", (Object)object, (Object)nArray, (long)-6662109343454599806L, (long)l), list, (Object)RenderImpl6.b("\u00f4", (Object)object, (Object)object4, (long)-6664069109486538851L, (long)l), (Object)RenderImpl6.b("M", (long)-6660953070729913135L, (long)l), (long)-6662449798168206632L, (long)l);
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-6662282580376787744L, (long)l);
                            }
                        }
                        object3 = class_117852;
                    }
                    try {
                        try {
                            block19: {
                                try {
                                    try {
                                        RenderImpl6.b("\u00f4", (Object)object3, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)n3, (Object)nArray, list, (Object)RenderImpl6.b("\u00f4", (Object)object, (Object)object4, (long)-6660542035947450655L, (long)l), (Object)RenderImpl6.b("M", (long)-6660953070729913135L, (long)l), (long)-6662449798168206632L, (long)l);
                                        if (class_104452 != RenderImpl6.b("M", (long)-6660953070729913135L, (long)l)) break block19;
                                        callSite = RenderImpl6.b("y", (Object)object, (long)-6661722308715787210L, (long)l);
                                        if (callSite2 == null) break block20;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1514, (long)-6662282580376787744L, (long)l);
                                    }
                                    if (callSite == false) break block21;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1515, (long)-6662282580376787744L, (long)l);
                                }
                            }
                            object2 = object;
                            if (callSite2 == null) break block22;
                        }
                        catch (class_151 class_1516) {
                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1516, (long)-6662282580376787744L, (long)l);
                        }
                        callSite = RenderImpl6.b("\u00f4", (Object)object2, (Object)object4, (long)-6661480729192830717L, (long)l);
                    }
                    catch (class_151 class_1517) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1517, (long)-6662282580376787744L, (long)l);
                    }
                }
                if (callSite != false) break block21;
                object2 = class_117852;
            }
            RenderImpl6.b("\u00f4", (Object)object2, (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)(3 & 4), (Object)nArray, list, (Object)RenderImpl6.b("M", (long)-6663739417021814205L, (long)l), (Object)RenderImpl6.b("M", (long)-6660953070729913135L, (long)l), (long)-6662449798168206632L, (long)l);
        }
    }

    private int[] Z(int[] object) {
        Object object2;
        block6: {
            int n;
            long l = a ^ 0x50936DDBD743L;
            RenderImpl6 c_A9D0D1 = object3;
            Object object3 = object;
            object = c_A9D0D1;
            object3 = (int[])object3.clone();
            CallSite callSite = RenderImpl6.b("\u00d4", (long)4041032185142194237L, (long)l);
            int n2 = n = 3 ^ 3;
            try {
                while (true) {
                    try {
                        if (n2 >= ((Object)object3).length) break;
                        object2 = object3;
                        if (callSite == null) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)4043368631698849654L, (long)l);
                    }
                    object2[n++] = RenderImpl6.b("y", (Object)object, (long)4039774098132437655L, (long)l);
                    n2 = n;
                }
            }
            catch (class_151 class_1513) {
                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)4043368631698849654L, (long)l);
            }
            object2 = object3;
        }
        return object2;
    }

    @Override
    public void method_73482(class_4587 class_45872, @Nullable class_243 class_2432, int n, class_2561 object, boolean bl, int n2, double d, class_12075 class_120752) {
        long l = a ^ 0x63D0FF0030EEL;
        CallSite callSite = RenderImpl6.b("\u00d4", (long)-2325667070122272880L, (long)l);
        RenderImpl6 c_A9D0D1 = c_A9D0D12;
        if (RenderImpl6.b("y", (Object)c_A9D0D1, (long)-2324388117769481960L, (long)l) != null) {
            block5: {
                block6: {
                    RenderImpl6 c_A9D0D12 = new CallbackInfo("", (5 >> 2) != 0);
                    object = RenderImpl6.b("\u00d4", (Object)RenderImpl6.b("\u00d4", (long)-2327881361057716208L, (long)l), (Object)object, (Object)class_45872, (Object)RenderImpl6.b("y", (Object)c_A9D0D1, (long)-2324388117769481960L, (long)l), (int)n2, (Object)c_A9D0D12, (int)-1, (long)-2324761848412338034L, (long)l);
                    try {
                        try {
                            if (callSite == null) break block5;
                            if (RenderImpl6.b("\u00f4", (Object)c_A9D0D12, (long)-2327774926812784000L, (long)l) == false) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-2327836425975359269L, (long)l);
                        }
                        return;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-2327836425975359269L, (long)l);
                    }
                }
                RenderImpl6.b("\u00f4", (Object)RenderImpl6.b("y", (Object)c_A9D0D1, (long)-2324388117769481960L, (long)l), (Object)class_45872, (Object)class_2432, (int)n, (Object)object, (boolean)bl, (int)n2, (double)d, (Object)class_120752, (long)-2329867548492028535L, (long)l);
            }
            RenderImpl6.b("\u00d4", (Object)RenderImpl6.b("\u00d4", (long)-2327881361057716208L, (long)l), (Object)object, (Object)class_45872, (Object)RenderImpl6.b("y", (Object)c_A9D0D1, (long)-2324388117769481960L, (long)l), (int)n2, (Object)c_A9D0D12, (int)(5 >> 2), (long)-2324761848412338034L, (long)l);
        }
    }

    private class_1921 field176(class_1921 object) {
        long l = a ^ 0x7FB3EF220A32L;
        RenderImpl6 c_A9D0D1 = object2;
        Object object2 = object;
        object = c_A9D0D1;
        return RenderImpl6.b("\u00f4", (Object)object, (Object)object2, (long)-1912322859591415802L, (long)l);
    }

    private boolean field341(class_1921 object) {
        long l = a ^ 0x12221FEAE81AL;
        RenderImpl6 c_A9D0D1 = object2;
        Object object2 = object;
        object = c_A9D0D1;
        return (boolean)RenderImpl6.b("\u00f4", (Object)RenderImpl6.b("\u00f4", (Object)RenderImpl6.b("\u00f4", (Object)object2, (long)522433068781921876L, (long)l), (Object)RenderImpl6.b("M", (long)526068511652620651L, (long)l), (long)524587593611073387L, (long)l), (Object)RenderImpl6.b("\u00d4", (Object)RenderImpl6.a("i", (int)6263, (long)(0x52EA68A8F9A621FEL ^ l)), (long)525095528574703308L, (long)l), (long)525850145428905071L, (long)l);
    }

    private void string50(class_11785 class_117852, class_630 class_6302, class_4587 class_45872, class_1921 class_19212, int n, int n2, @Nullable class_1058 class_10582, boolean bl, boolean bl2, int n3, @Nullable class_11683.class_11792 class_117922, int n4) {
        block23: {
            class_11785 class_117853;
            boolean bl3;
            long l;
            block24: {
                Object object;
                block21: {
                    RenderImpl6 c_A9D0D1;
                    CallSite callSite;
                    block19: {
                        block20: {
                            l = a ^ 0x145920D7BA3FL;
                            callSite = RenderImpl6.b("\u00d4", (long)6154421327443680577L, (long)l);
                            bl3 = bl;
                            c_A9D0D1 = this;
                            try {
                                try {
                                    object = RenderImpl6.b("y", (Object)c_A9D0D1, (long)6159536791813749558L, (long)l);
                                    if (callSite == null) break block19;
                                    if (object != false) {
                                    }
                                    break block20;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)6152104640420876810L, (long)l);
                                }
                                int n5 = 3 & 4;
                                RenderImpl6.b("\u00f4", (Object)class_117852, (Object)class_6302, (Object)class_45872, (Object)RenderImpl6.b("\u00f4", (Object)c_A9D0D1, (Object)class_19212, (long)6155861770287798647L, (long)l), (int)n, (int)n2, (Object)class_10582, (boolean)bl3, n5 != 0, (int)RenderImpl6.b("y", (Object)c_A9D0D1, (long)6155415639026460651L, (long)l), null, (int)n5, (long)6152752792767140594L, (long)l);
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)6152104640420876810L, (long)l);
                            }
                        }
                        RenderImpl6.b("\u00f4", (Object)class_117852, (Object)class_6302, (Object)class_45872, (Object)RenderImpl6.b("\u00f4", (Object)c_A9D0D1, (Object)class_19212, (long)6159652805805373451L, (long)l), (int)n, (int)n2, (Object)class_10582, (boolean)bl3, (3 & 4) != 0, (int)n3, (Object)class_117922, (int)n4, (long)6152752792767140594L, (long)l);
                        object = bl2;
                    }
                    try {
                        try {
                            block22: {
                                try {
                                    try {
                                        try {
                                            if (callSite == null) break block21;
                                            if (object != false) break block22;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1514, (long)6152104640420876810L, (long)l);
                                        }
                                        object = RenderImpl6.b("y", (Object)c_A9D0D1, (long)6153804964779834076L, (long)l);
                                        if (callSite == null) break block21;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1515, (long)6152104640420876810L, (long)l);
                                    }
                                    if (object == false) break block23;
                                }
                                catch (class_151 class_1516) {
                                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1516, (long)6152104640420876810L, (long)l);
                                }
                            }
                            class_117853 = c_A9D0D1;
                            if (callSite == null) break block24;
                        }
                        catch (class_151 class_1517) {
                            throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1517, (long)6152104640420876810L, (long)l);
                        }
                        object = RenderImpl6.b("\u00f4", (Object)class_117853, (Object)class_19212, (long)6154117540044218345L, (long)l);
                    }
                    catch (class_151 class_1518) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1518, (long)6152104640420876810L, (long)l);
                    }
                }
                if (object != false) break block23;
                class_117853 = class_117852;
            }
            int n6 = 5 >> 3;
            RenderImpl6.b("\u00f4", (Object)class_117853, (Object)class_6302, (Object)class_45872, (Object)RenderImpl6.b("M", (long)6156385058470665385L, (long)l), (int)n, (int)n2, null, (boolean)bl3, n6 != 0, (int)-1, null, (int)n6, (long)6152752792767140594L, (long)l);
        }
    }

    public RenderImpl6(class_11659 class_116592, boolean bl, int n, boolean bl2) {
        RenderImpl6 c_A9D0D1;
        boolean bl3 = bl2;
        RenderImpl6 c_A9D0D12 = c_A9D0D1 = this;
        RenderImpl6 c_A9D0D13 = c_A9D0D1;
        RenderImpl6 c_A9D0D14 = c_A9D0D1;
        c_A9D0D14.field265 = new HashMap<class_1921, class_1921>();
        c_A9D0D13.string23 = class_116592;
        c_A9D0D13.field429 = bl;
        c_A9D0D12.decode7 = n;
        c_A9D0D12.field74 = bl3;
    }

    @Override
    public void method_73479(class_4587 class_45872, float f, List<class_10017.class_11680> object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x69A6D726EBFL;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)-9085740300789642815L, (long)l);
                RenderImpl6 c_A9D0D1 = object2;
                Object object2 = object;
                object = c_A9D0D1;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)object, (long)-9083909875112325303L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-9088061394079431030L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)object, (long)-9083909875112325303L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-9088061394079431030L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (float)f, (Object)object2, (long)-9087891465722460081L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    private class_1921 method9(class_1921 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IndexOutOfBoundsException: Index 3 out of bounds for length 3
         *     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
         *     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
         *     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
         *     at java.base/java.util.Objects.checkIndex(Objects.java:385)
         *     at java.base/java.util.ArrayList.get(ArrayList.java:427)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.couldBeAmbiguous(LambdaRewriter.java:201)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteDynamicExpression(LambdaRewriter.java:175)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:105)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.rewriters.ExpressionRewriterHelper.applyForwards(ExpressionRewriterHelper.java:12)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.applyExpressionRewriterToArgs(StaticFunctionInvokation.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.applyExpressionRewriter(StaticFunctionInvokation.java:90)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.applyExpressionRewriter(CastExpression.java:128)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewriteExpression(LambdaRewriter.java:103)
         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredReturn.rewriteExpressions(StructuredReturn.java:99)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op4rewriters.LambdaRewriter.rewrite(LambdaRewriter.java:88)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.rewriteLambdas(Op04StructuredStatement.java:1137)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:912)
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

    @Override
    public <S> void method_73490(class_3879<? super S> class_38792, S s, class_4587 class_45872, class_1921 class_19212, int n, int n2, int n3, @Nullable class_1058 class_10582, int n4, @Nullable class_11683.class_11792 object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x24BE7B708EE3L;
                CallSite callSite = RenderImpl6.b("\u00d4", (long)7040486801613089181L, (long)l);
                RenderImpl6 c_A9D0D1 = object3;
                Object object3 = object;
                object = c_A9D0D1;
                try {
                    try {
                        object2 = object;
                        if (callSite == null) break block4;
                        if (RenderImpl6.b("y", (Object)object2, (long)7040069860353027861L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)7042673740759869142L, (long)l);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)7042673740759869142L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)object2, (Object)RenderImpl6.b("y", (Object)object2, (long)7040069860353027861L, (long)l), class_38792, s, (Object)class_45872, (Object)class_19212, (int)n, (int)n2, (int)n3, (Object)class_10582, (int)n4, (Object)object3, (long)7039530986787122875L, (long)l);
        }
    }

    @Override
    public void method_73486(class_4587 class_45872, class_10017.class_10018 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x35FEAA913BBAL;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)-3103608851474621244L, (long)l);
                RenderImpl6 c_A9D0D1 = object2;
                Object object2 = object;
                object = c_A9D0D1;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)object, (long)-3104585996538799540L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-3105923309140241521L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)object, (long)-3104585996538799540L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-3105923309140241521L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (Object)object2, (long)-3103684634559361301L, (long)l);
        }
    }

    @Override
    public void method_73478(class_4587 class_45872, float f, float f2, class_5481 class_54812, boolean bl, class_327.class_6415 class_64152, int n, int n2, int n3, int n4) {
        block5: {
            CallSite callSite;
            int n5;
            long l;
            block4: {
                l = a ^ 0x7DAEBDE32279L;
                CallSite callSite2 = RenderImpl6.b("\u00d4", (long)-3661835097131531001L, (long)l);
                n5 = n4;
                RenderImpl6 c_A9D0D1 = this;
                try {
                    try {
                        callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)-3663393333522922609L, (long)l);
                        if (callSite2 == null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-3664026408857564596L, (long)l);
                    }
                    callSite = RenderImpl6.b("y", (Object)c_A9D0D1, (long)-3663393333522922609L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-3664026408857564596L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)callSite, (Object)class_45872, (float)f, (float)f2, (Object)class_54812, (boolean)bl, (Object)((Object)class_64152), (int)n, (int)n2, (int)n3, (int)n5, (long)-3662699587742840758L, (long)l);
        }
    }

    @Override
    public void method_73480(class_4587 class_45872, class_811 class_8114, int n, int n2, int n3, int[] nArray, List<class_777> list, class_1921 class_19212, class_10444.class_10445 object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x496D1AA374C0L;
                CallSite callSite = RenderImpl6.b("\u00d4", (long)-7235111267098520642L, (long)l);
                RenderImpl6 c_A9D0D1 = object3;
                Object object3 = object;
                object = c_A9D0D1;
                try {
                    try {
                        object2 = object;
                        if (callSite == null) break block4;
                        if (RenderImpl6.b("y", (Object)object2, (long)-7237223099038083786L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1512, (long)-7232790177836081931L, (long)l);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RenderImpl6.b("\u00d4", (Object)class_1513, (long)-7232790177836081931L, (long)l);
                }
            }
            RenderImpl6.b("\u00f4", (Object)object2, (Object)RenderImpl6.b("y", (Object)object2, (long)-7237223099038083786L, (long)l), (Object)class_45872, (Object)class_8114, (int)n, (int)n2, (int)n3, (Object)nArray, list, (Object)class_19212, (Object)object3, (long)-7234236149679266822L, (long)l);
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3EDA;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl6", exception);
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
            RenderImpl6.c[n2] = RenderImpl6.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RenderImpl6.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 49;
            case 2 -> 34;
            case 3 -> 19;
            case 4 -> 58;
            case 5 -> 4;
            case 6 -> 45;
            case 7 -> 29;
            case 8 -> 21;
            case 9 -> 10;
            case 10 -> 15;
            case 11 -> 54;
            case 12 -> 2;
            case 13 -> 16;
            case 14 -> 57;
            case 15 -> 42;
            case 16 -> 48;
            case 17 -> 50;
            case 18 -> 6;
            case 19 -> 40;
            case 20 -> 24;
            case 21 -> 41;
            case 22 -> 0;
            case 23 -> 63;
            case 24 -> 1;
            case 25 -> 5;
            case 26 -> 38;
            case 27 -> 51;
            case 28 -> 23;
            case 29 -> 27;
            case 30 -> 26;
            case 31 -> 52;
            case 32 -> 25;
            case 33 -> 44;
            case 34 -> 62;
            case 35 -> 35;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 28;
            case 39 -> 32;
            case 40 -> 46;
            case 41 -> 33;
            case 42 -> 18;
            case 43 -> 17;
            case 44 -> 11;
            case 45 -> 60;
            case 46 -> 22;
            case 47 -> 20;
            case 48 -> 47;
            case 49 -> 56;
            case 50 -> 14;
            case 51 -> 59;
            case 52 -> 30;
            case 53 -> 61;
            case 54 -> 37;
            case 55 -> 3;
            case 56 -> 31;
            case 57 -> 39;
            case 58 -> 12;
            case 59 -> 53;
            case 60 -> 7;
            case 61 -> 9;
            case 62 -> 55;
            default -> 43;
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
        RenderImpl6.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u000b(u\";\u001b\u00172w~!\u000f\u00071<o%\u0007\u00014f\" \u0003\u00146<~,\u0000\u0000?`\"\u01b3";
        objectArray[1] = Boolean.TYPE;
        RenderImpl6.f[1] = "java/lang/Boolean";
        objectArray[2] = "#\u00150Zy\u0000#\u0015'\u0006u\u000f9^'\u0018u\u001a>/uM&X";
        objectArray[3] = Integer.TYPE;
        RenderImpl6.f[3] = "java/lang/Integer";
        objectArray[4] = "\u0012\r\u0000PN1\u000e\u0017\u0002\fT%\u001e\u0014I\u001dP-\u0018\u0011\u0013PU)\r\u0013I\fY*\u0019\u001a\u0015P\u0115";
        objectArray[5] = "Qo5vY.Z`$9$6Ig-p";
        objectArray[6] = "~Eiqt\u0018~E~-x\u0017d\u000e~3x\u0002c\u007f,n.I%";
        objectArray[7] = "\u0015}O\u0011\u000b!\u0015}XM\u0007.\u000f6XS\u0007;\bG\b\u0007Qq";
        objectArray[8] = "k;\u0013\u001bX3`4\u0002T9=k?\u0006\u000e";
        objectArray[9] = "Qa\u0014%)\u0010Qa\u0003y%\u001fK*\u0003g%\nL[T>|N";
        objectArray[10] = "1\u001d$\u0014]/1\u001d3HQ +V3VQ5,'a\n\u0005~";
        objectArray[11] = "\u001e_\"o)\\\u001e_53%S\u0004\u00145-%F\u0003egpr\rC\u001e5-%F\u0003egps\fB";
        objectArray[12] = Void.TYPE;
        RenderImpl6.f[12] = "java/lang/Void";
        objectArray[13] = "\u000e\u001cCE k\u000e\u001cT\u0019,d\u0014WT\u0007,q\u0013&\u0006^|";
        objectArray[14] = ")r.\u0001UX)r9]YW399CYB4Hb\u001e\t";
        objectArray[15] = ".\u0004";
        objectArray[16] = "\u001aYBgVl\u0004QX(4p\u0003L";
        objectArray[17] = "u\u000f\"\u001aj\ru\u000f5Ff\u0002oD5Xf\u0017h5g\u00043P/N5Xf\u0017h5g\u00043P.";
        objectArray[18] = "5Q";
        objectArray[19] = "\u0017z";
        objectArray[20] = "\u0010wX `\u0007\u000e\u007fBo\u0002\u001d\u0019wB$";
        objectArray[21] = "@\u0004\f6;z\\\u001e\u000ej!nL\u001dE{&}JX\bw$bN\u0018\u000f6,wL\u0013\u001bl `A\u0005E\\ |_\u0017\u001f{!JW\u0015\u000eh=f@\u0018";
        objectArray[22] = "$\u001f/i2C/\u0010>&_G/\f\nmmZ+\u0010:m";
        objectArray[23] = "(l]V<\"(lJ\n0-2'J\u0014085V\u0018Ig~\u007f";
        objectArray[24] = "b]\u0005\u0015F\tb]\u0012IJ\u0006x\u0016\u0012WJ\u0013\u007fg@\u000b\u001bQ;";
        objectArray[25] = "\u0017}z*M$\u0015c3UR*\fjojN$\u0016i";
        objectArray[26] = Float.TYPE;
        RenderImpl6.f[26] = "java/lang/Float";
        objectArray[27] = "b\u0005\u0017p\u001dVb\u0005\u0000,\u0011YxN\u00002\u0011L\u007f?QhH\u000f";
        objectArray[28] = "U w-YtU `qU{Ok`oUnH\u001a21\u0006)\fa`oUnH\u001a21\u0006)\u0003";
        objectArray[29] = "\n]H\u0006\\\u0012\n]_ZP\u001d\u0010\u0016_DP\b\u0017g\u000e\u0011\u0007K";
        objectArray[30] = "#\bmQn~?\u0012o\rtj/\u0011$\u001cpb)\u0014~Q}{%T\u007f\u000bug?TC\u000byf\u0019\u000ec\u0013o";
        objectArray[31] = "D,w~2YD,`\">V^g`<>CY\u00162bm\u0005\u001a";
        objectArray[32] = "'8&\u0011\u0006\u0018;\"$M\u001c\f+!o\\\u0018\u0004-$5\u0011\u001d\u00008&oM\u0011\u0003,/3\u0011$\u00048/-V\u001a\b\u0005+/^\u0013\b:";
        objectArray[33] = "#|}BG9*r~\u000b\u00044,rj\t\u00192ncy\u001cO:)}uBx3.wu\u001ez?0v|\u0005D3";
        objectArray[34] = "!\f[\u0006|\u0019!\fLZp\u0016;GLDp\u0003<6\u001e\u001a#Dx";
        objectArray[35] = "}J!\u0006Ao}J6ZM`g\u00016DMu`pl\u0019\u0014";
        objectArray[36] = "zV\u000e\u00119azV\u0019M5n`\u001d\u0019S5{glO\u000bl9";
        objectArray[37] = "\u0010U\u0014'\u00166\u0010U\u0003{\u001a9\n\u001e\u0003e\u001a,\roS;L{\u001d\\\u0001z\b\u0000H\u0004Q<";
        objectArray[38] = "3\u0003(-:73\u0003?q68)H?o6-.9j0g";
        objectArray[39] = "oH\u000f*[\u0011q@\u0015e8\u0005u";
        objectArray[40] = "wV0F\u001f&i^*\tW&sT2N^=3q3IR'tX(";
        objectArray[41] = "\b\u000f3h\u0013\\\r@\u0015{T[\u0016=1{XT\u000f";
        objectArray[42] = "=D\ns+36K\u001b<V&$Q\u0019\u007f";
        objectArray[43] = "<HwhqY Ru4kM0Q>%oE6Tdhb\\:\u0014q%`I I\u007f4p\u0002!_~\"f^}s]/{E=hu(gI!ni6f";
        objectArray[44] = "L9soL\fL9d3@\u0003Vrd-@\u0016Q\u00036p\u0016\\\u0013";
        objectArray[45] = "f]fGJwf]q\u001bFx|\u0016q\u0005Fm{g#Y\u0017/?\u001cq\u0005Fm{g#Y\u0017/0";
        objectArray[46] = "\u0010\u001bH_\u0002v\u0010\u001b_\u0003\u000ey\nP_\u001d\u000el\r!\r@Y*GZ_\u001d\u000el\r!\r@Y)N";
        objectArray[47] = "\n3Q\u0013\u007fN\u0014;K\\\"O\u00127F\u001f\u007fh\u0014 B\u0013<";
        objectArray[48] = "2\b\u001e%\u001c},\u0000\u0004j}x,\u0000\u0007*Sd";
        objectArray[49] = "V\t\f1CNH\u0001\u0016~.TP\u0004\u001f3\u0019RS\u0006";
        objectArray[50] = "N\u0006\u0000/>uN\u0006\u0017s2zTM\u0017m2oS<F5`";
        objectArray[51] = ";'pd\bH;'g8\u0004G!lg&\u0004R&\u001d6\u007fS\u0010";
        objectArray[52] = Double.TYPE;
        RenderImpl6.f[52] = "java/lang/Double";
        objectArray[53] = "@\f~\u007fv\u0016@\fi#z\u0019ZGi=z\f]6;c+H\u001b";
        objectArray[54] = "^UPj\u0013\t^IP!\u0010\u0016FBE!\u0004WPTZj\r\u0010INYj\t\u0017[BT0\t\u0016_\tT%\f\u0015SFT/N:PK[&\u0001\u001aZnY\"\u000f";
        objectArray[55] = "V+*S1nJ1(\u000f+zZ2c\u0010*cP7c0*cP7\u0005\u0018/k\\+";
        objectArray[56] = "\u00154I|s\u0004\u00154^ \u007f\u000b\u000f\u007f^>\u007f\u001e\b\u000e\f`'Z";
        objectArray[57] = "X7\\FO3X7K\u001aC<B|K\u0004C)E\r\u0019X\u001am";
        objectArray[58] = "GA";
        objectArray[59] = "\u0014\"I5\u0010W\u0014\"^i\u001cX\u000ei^w\u001cM\t\u0018\f*K\u000bCc^w\u001cM\t\u0018\f*D\nM";
        objectArray[60] = "mC$u\u0013:9\u0014?\u0018\u042b\u0000eHyiK\u007f3\u0016\"{";
        objectArray[61] = "\u001du>'qWI\"%J\u0150m\u00150b+.\f\u001d%.7HTSq=,)\\F=!J";
        objectArray[62] = "nt+wMMt5>$\"\u000b\np42CNp%-4H'135*K]d*3!\"";
        objectArray[63] = "\u00018Ni7k\u0007o\u001eo^c\u0003)Gj2QQn\u001b=d\u0006P1^v,v\u0001:\u0019|^t^6Cbb?\t)\u001b\rd=\u00145K4\"\u007f\u000f)'\u007f'>\u0016k^j=t\rU\u001e<aw\u000f*Hb:eno\u001cw>jW)^l\"\u0006WmL4'~\u0013']6/\u0006WmVs7lQ/[u=\u0006^4\u0016w5\u007f\u0017;Nt^";
        objectArray[64] = "\fj\t/R\u0000\u000ft\u0015n<\u0007\rn\u0002/X\u0019w4\u001c*]\u0016\ra\u0005,V\u007fGnU)W\u0006\u000ea\r*<";
        objectArray[65] = "O4\u0013@7xVq\u0013BXvI!O\u0014\u000f$\u0013t\u001bGX{Q5F\u0005b{Sq[";
        objectArray[66] = "\u001dEp\u001a\u0005\u000e\fP E;\u0004\u0010Ur\u0014^\u007f\u0013L}BF\u0019\bKe\u0010;";
        objectArray[67] = ";qs\u0003\u001b0o&hn\u01d3\n6*n_@op6.U\"su%r\u0014A4u&`n\u001cns0c\u001eMe4:\u0011W]4k-p_HxwK+UXjfrm\u0017Cv\nq*\u0014Bf37h\u000f^\n5{x\u0001\u0012n1:q\u0013\"3;t`\u000f]ee/rn\u001b;5:p\u0011Men(\u0011T\u0019pj'(\u0012[kvK.\u0010P{dt`\u0010\u0018{\nq*\u0014Bf37h\u000f^\n:* \u0014Iss%x\u0017\"";
        objectArray[68] = "/\nt\u0014N\n'\u001f8\b(\u0017q.6\u000fI\ryuq\rQ\n\u007f\u000f$\u0014W\u0001\u0016";
        objectArray[69] = "7I?Y\"%?\\sED!cJa_(\u00131\u000b0\u0004|D5NxY->`W~RD\"r\u000emV :sGe8};0WgYu.|K\u0001";
        objectArray[70] = "\u0004oWv\u0003\u0001P8L\u001b\u0486;\t4J*X^O(\n :\u0005Q,NiJTZkD\u001b\u000bJ\fhG~EA\r85!\u0001AU9\fgCZIU\u000f @[YlIb[G5o\u000eaZW\f)LzF;\fi^%UUZ1S~F;_jI{\u000b\u0001L1Vp:\u0002JkT}[\n_'H\u001bPKW?Z&TGXi5+[\nO>LbTRLU";
        objectArray[71] = "\u0013i\u007fk\u0010}\u0017ep=\u007f.\u0018tym(}D\"!8\u007f*\t{wnB.\u0005t!";
        objectArray[72] = ";Q9r5\r3\u0006id\u0005\b5\u0016`mi:gW119mc\u0012ykl\u00176\u000b\u007f`\u0005\u000e!\u0013mw?\u000e#Wp\nfVa\u00120jn\u00011\u0004\u0000";
        objectArray[73] = "BJ\u0016\u001dR\u0005W\\VOi\u0003QD\u0017\u001d\u0012}IJ\u0005\u0017W\fX_UHi";
        objectArray[74] = "\tM\u0013f\u0012^]\u001a\b\u000b\u0137d\u0001FNzJ\u001bW\u0018\u0015h";
        objectArray[75] = "%\"9!yX<|e=\u001aZ (1,M\n}}jx\u001aP&)4#vIxu(";
        objectArray[76] = "\u001fSM@@\u001d\u0007R\u0004H.\u001c\u0014S\u0015KB.F\u0012D\u0016\u0011y\u001f\u0010\u0011RCA\u0005\u0010\u000fT.\u001aB\u0016\r\u001cN\u0012\u0015F\u001b,";
        objectArray[77] = ",Bz3Nk*\u0015*5'c.Ss0KQ|\u0014/g\u0017\u0006}Kj,Uv,@-&'i:D+%Zg-\u0017rWG|~\u001e\u007fn\u001f};D\u0013gF79Dj.Io:/";
        objectArray[78] = "d'%KJFbpuM#Nf6,HO|4qp\u001f\u001f+5.5TQ[d%r^#\u0012tt-IB\u001aa81/\u001a\u0010t()BCKnz2/BOf.#MD\u001300LNGFo%.H\u001b\u0010qJ-KNOd(+\u0017\u0018Q\u000bpwUCG265N_+1q6OO\u0012w3-S#\u001100,C\u001aWr+0/\u0013J:0'VZEb3L";
        objectArray[79] = "~9\u000e\u0012FM*n\u0015\u007f\u030cwv|R\u001e\u0019\u0016~i\u001e\u0002\u007fN~<\u001d\u001e\u0000\u0018 g\u000f\u007f";
        objectArray[80] = "Qb\u001f\nIKY5O\u001cyN_%F\u0015\u0015|\rd\u0017IF+Qb\u001f\nIKY5O\u001cy";
        objectArray[81] = "U@E%8{\u0013\\\u0005/Z{\u0004]Zs6IV\u001a\u0006$b\u001eWECo(n\u0006N\u0004eZ/\u0018\u0018\u0007f?a\u0013\u0019W\u0014`%\u0013AV-&g\b]:.ad\tM\u0003h#\u007f\u0015!\u0000/ ~\u0005\u0018Fm;bi\u0018\u0006\u007fdq\u0007N^r?biK\u0005h:/SX^w1\u001eP^\u0004u<\u007fXKHiZt\u0019CP{gp\u0015L\u0006\u0014j\u007fX[Qm#p\u0000X:";
        objectArray[82] = "5\"R\u001cM^auIq\u001dd5$VHM\u000eo`\u000e\u000etU8~\tH\u001e\u000f|&Oq";
        objectArray[83] = ":-_<3ort\\`#\u000elzN\u001a5tyzT-\u0012ce{_+\u0005h\u007fvN H78{\b r>byI?H";
        objectArray[84] = "Q*:\\9*\u0005}!1R\u0010Y,3\u000fo~\u000ft>T|\u0010Y,3\u000fo~\u000ft>T|\u0010";
        objectArray[85] = "x^>Z\u0002n~\tn\\kfzO7Y\u0007T(\bk\u0001Z\u0003)W.E\u0019sx\\iOkbs^3Q\td/\b->\u0001<kSf\u0004\u0012gtXW\u000e\n2mX.G\u0005jn3";
        objectArray[86] = "\\NafHMT\u00191pxHR\t8y\u0014z\u0000Hi%H-Y\t`r\u0016IA\b)zx";
        objectArray[87] = "/\u0005{-w|z\u001c}&\u001ex}\u0019\u007f!Yh\u0014C8%``v\u0017o'~\u0006/\u0005{-w|z\u001c}&\u001e";
        objectArray[88] = "u{\u00075f5n|\u001fg\u001b=k~\tDz)qdezf.:$\tuf.2\u0018";
        objectArray[89] = "\u000e/\u0001i4u\rfE&\u0005\u016bk1B<{aS+B\"}";
        objectArray[90] = "\u001fyUEt]J`SN\u001d[CEK[p]ohWI\u001dKZ1VZ-\u0016CgU$&_]`E^sF[k,";
        objectArray[91] = "#\u000b\u0011}2\"e\u0017QwP\"r\u0016\u000e+<\u0010 QR}lGf\u0015\u0000/*$!\u0015\u0003=Py{\u0013\u0015> (pT\u001fLi8!\u000b\b-a-m\u0017nvk=\u007f\u0006W0)&cjTw*'sS\u001251;\u001fU^%?w{Q\u001f,-G&[Q=18p\u0005\n/P~.U\u001f-/(p\u000e\rLj|e\n\u0002u,>~\u0016ns.5n\u0004Q=.}njTw*'sS\u001251;\u001fZ\u000f}*,f\u0013\u0000%)G";
        objectArray[92] = "wfOpZ\u0018xfOxf\u0013}VV;\u000bt9![>\u0000\u0016mvY fJ=rL&\u0004\u001ejpR@";
        objectArray[93] = "*#@s\u007f^r%C~z,rah|gG~~Gxm,*+\u001cd`S|uGv\u0001";
        objectArray[94] = "\\{\u000b^\u0019sImK\f\"`At\u000fN^fg\u007f>YYf@mw\r\u0018bXw\u0015YO`F\u0011\rOD3Ep\u0013ONk&/MZ\\mD{\u001aXB\u000b";
        objectArray[95] = "0\u00106R\u0011(6GfTx 2\u0001?Q\u0014\u0012`Fc\u0006EEa\u0019&M\n50\u0012aGx;c\u00121\u000b\u0017)5D66H$n\u00074O\u0001+6\u0004_";
        objectArray[96] = "\u000e\u0013g3HC\bD75!K\f\u0002n0My^E2g\u001a._\u001aw,S^\u000e\u00110&!\u0017\u001e@o1@\u001f\u000b\fsW^\u001f\u001d\u001e47]S\u000fB\u000eg@\u001f\u001b\u0015w.OG\u0018~";
        objectArray[97] = "\u0007`\u007f$\u0003^S7dI\u03a4d\fag)V]J#|5";
        objectArray[98] = "!~\u0013\u000bOI6bXK\u007fUL<\u001bH\u001e\u00106i\u0002N\u0015yw\u007f\u001aP\u0016\u0003\"f\u001c[\u007f";
        objectArray[99] = "E8Kz\u00075Fq\u000f56\u00ae &\b/H!\u0018<\b1N";
        objectArray[100] = "\u001b[J@1[\u001d\f\u001aFXS\u0019JCC4aK\r\u001f\u001bh6JRZ_*F\u001bY\u001dUXW\u0010[GK:QL\rY$9R\u0019RLF?\u000eOL#\\f\f\u001d_\u001eO*U\u001f6\u001a\u0015gG\u0015ILK<UtN]\u001a)\rOICV36N\rYD4\u000f\bOBXX\fOLCHaJ\rW_$b\r\u000eVO\u001d$O\u0015J#\u001ecL\u0014Z\u001aX!W\b6\u0013EiL\u001fOZJ1Ot";
        objectArray[101] = "\u001d+!P_QI|:=\u013dk\u0010p<\f\u0004\u000eVl|\u0006fV\u0010z8\u0005\u0005\u000e\u0015w3=XQEo%_\f\u0006GqC\u0003\u0002\u0012Wc3R\tU]\u0011zBX\nJprW\u0014\u0016,+xG\u0006\u0007\u0015m:\\\u001ak\u0016*9]\nRPh\"AfQ\u0017k#Q_\u0017Up?=Y[E~sY]\u001aLlC\u0007]\u0011L}zA\u001f\nP\u0011|C\u0014\u001aB.2C\\\u001a,!\"\f\u001c\u0000Uh-T\u001fk";
        objectArray[102] = "M*_\u0018i~\u0005s\\Dy\u001f\u0013vh\u0018ts\u0019j\u007f\u0013n~\bat\u001cwr\by]u+$\u0018*CO\"~\u001ak\\u`fLh\f\fu|\u0006s2Kvf\u000fbB\u001a}!\u0005\u0010]\u0018{{\u001d}[O+}t*\t\u000frsMlK\u0014n\u001fM)Q\u0013lm\u0015/R\u001ei\u001fN+H\u0015~&\biS\t\u0012m\r(JKkx\u0017bQu";
        objectArray[103] = "o@Xr_u)\\\u0018x=u>]G$QGl\u001a\u001br\u0005\u0010n\u001dL8\u0005s6\u0018A3=.iHY%_z>JGC\u0003t*ZU3R\u007fmP'zB.2GFrWb.!\u001dxGp?\u0018[:\\lS\u001b\u001c9]|j]^\"A\u0010i\u001a]#Q)/XF?=/cHHsY+\"AZC\u0007+)AKzAi2]'|Cb\"O\u00182C*\"!\u0017\"\fj8X^-TiS";
        objectArray[104] = ",#5!Emxt.L\u01ccW$fi-\u001a6,s%1|nb'6*\u001dfwk*L";
        objectArray[105] = "\u0018@\u000b\u0003\u0002\u0018\u0000AB\u000bl\u0012\u001fQW\u0003;BE\r\u0003Pl\u0006\u0014@^T\u0014\u0013\u0002\u0000\f";
        objectArray[106] = "u0V5\u0004~sg\u00063mvw!_6\u0001D%f\u0002k\\\u0013 fE1\u0001*f$^-m/{\"\u000e3\bigb\u0004Q";
        objectArray[107] = "\u0006~\u001b$S\u0002\u000e)K2c\u0007\b9B;\u000f5Zx\u0013fSb\u0006~\u001b$S\u0002\u000e)K2c";
        objectArray[108] = "V'ON%>Pp\u001fHL6T6FM \u0004\u0006v\u001d\u0013qS\u0000w\u001bG>4Wr]U>S\t+\u0017P'*@$OSL";
        objectArray[109] = "H4s@F%\u001cch-\u0149\u001f\u0016cxI\u0016r\u00104(O";
        objectArray[110] = "\"JB;?~$\u001d\u0012=Vv [K8:Dr\u001c\u0017oo\u0013sCR$$c\"H\u0015.Vr4\u0018\u0017/(z6\u001bV_l(7GGf*j,[+emi-K\u0012#/r1'\u0011d,s!\u001eW&7oM\u0017Jn,x4^E6/\u0013";
        objectArray[111] = "\u0002XX\u0001!hV\u000fCljR\n\u001d\u0004\r~3\u0002\bH\u0011";
        objectArray[112] = "W~lDsc_)<RCfY95[/T\u000bxd\u0007x\u0003P\"9] oI|eAC`\u000f|-\f#hX,;<";
        objectArray[113] = "6\u0001\u0000{\u0014>0VP}}64\u0010\tx\u0011\u0004fWU/CSg\b\u0010d\u000f#6\u0003Wn}-:\n\u0011z\u0012b+\u001c\u0007\u001fM2h\u0016\u0002f\u0004=0\u0015i";
        objectArray[114] = "D\u001f\u0019J.TK\u001f\u0019B\u0012]]\u001ad\u0000n^\f\u0001\u0005\u001enTTb\u0014\u0007o\b\b\u000e\u001b\u0007o\u00004";
        objectArray[115] = "d1L5\u0004{$\"\u0011ba\u051e_a\u000b|\u0000o%4\u0012z\u000b\u0006";
        objectArray[116] = "\u001dxcCG\\HaeH.MAffKO@]\u0000tM\u0017B\u001c:$PGX&9+\u001d_GYouFM&";
        objectArray[117] = "$v\u0016M\u0013%p!\r \u026c\u001fo&\bM\u0011gz0H\u001f";
        objectArray[118] = "9Rb\u000bT\u001b8\u0011b\u00002\u00168\u0013ZKW\u001c9\u0001%HI\u0000x";
        objectArray[119] = "\fj\n5G7Qs\\69]'SfOUyPnD\u007f\b`\u0006m";
        objectArray[120] = "&\u001c\u0007#Nt`\u000bX73t7\u00103(Uw7\u00162(Of\"l\u000f9\u000bw4\b\u00178B\u007fZ";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "$`y7Bf,7)!rc*' (\u001eQxfqtO\u0006$`y7Bf,7)!r";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl6.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl6.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RenderImpl6.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl6.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl6.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl6.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl6.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl6.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl6.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl6.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl6.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl6.b(615854504885345L, 0L);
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
        Method method = RenderImpl6.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl6.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl6.a(l, l2);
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
                clazz3 = RenderImpl6.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl6.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl6.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl6.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl6.b(615854504885345L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl6.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl6.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl6.b(615854504885345L, 0L);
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
            if (c == 'y' || c == 'e' || c == 'M' || c == '\u00db') {
                field = RenderImpl6.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl6.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl6.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl6.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl6.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

