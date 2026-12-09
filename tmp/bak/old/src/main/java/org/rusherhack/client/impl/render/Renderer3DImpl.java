/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector4f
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_12075;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Renderer3DImpl
implements IRenderer3D {
    private boolean m;
    private static final class_1921 E;
    private class_4587 field409;
    private boolean invoke117;
    public Matrix4f field210;
    private static final class_1921 field388;
    public static final class_1921 string109;
    private static final class_1921 invoke74;
    public Matrix4f field480;
    private static final class_1921 field583;
    private Matrix4f invoke57;
    public static final Renderer3DImpl invoke110;
    private class_4597.class_4598 field98;
    private final class_12075 field429;
    public static final class_1921 decrypt5;
    private class_4604 field405;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    private class_1921 method21() {
        long l = b ^ 0x584E17A4F552L;
        try {
            if (Renderer3DImpl.c("\u00cd", (Object)this, (long)-8134482609730913386L, (long)l) != false) {
                return Renderer3DImpl.c("\u00e5", (long)-8135960563789685479L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-8141291023375402416L, (long)l);
        }
        return Renderer3DImpl.c("\u00e5", (long)-8136643856974748931L, (long)l);
    }

    public Renderer3DImpl() {
        long l = b ^ 0x29BFD07AD670L;
        Renderer3DImpl c_95F83B = this;
        Renderer3DImpl c_95F83B2 = this;
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B2, null, (long)-6037615680043979022L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B2, null, (long)-6035863923082856303L, (long)l);
        Renderer3DImpl c_95F83B3 = this;
        c_95F83B2.field429 = new class_12075();
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B, (2 & 5) != 0, (long)-6036749698324550918L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B, (3 ^ 3) != 0, (long)-6035119424313534284L, (long)l);
    }

    private /* synthetic */ void lambda$drawShape$0(class_4588 class_45882, class_4587.class_4665 class_46652, int n, double d, double d2, double d3, double d4, double d5, double d6) {
        long l = b ^ 0x1D1F77F47986L;
        int n2 = n;
        Renderer3DImpl c_95F83B = this;
        float f = (float)(d4 - d);
        float f2 = (float)(d5 - d2);
        float f3 = (float)(d6 - d3);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46652, (double)((float)d), (double)((float)d2), (double)((float)d3), (double)f, (double)f2, (double)f3, (int)n2, (long)275492977483683740L, (long)l);
    }

    private /* synthetic */ void lambda$drawShape$1(class_4588 class_45882, class_4587.class_4665 class_46652, int n, float f, double d, double d2, double d3, double d4, double d5, double d6) {
        long l = b ^ 0x5758084306A6L;
        float f2 = f;
        Renderer3DImpl c_95F83B = this;
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46652, (float)((float)d), (float)((float)d2), (float)((float)d3), (float)((float)d4), (float)((float)d5), (float)((float)d6), (int)n, (float)f2, (long)8997622625653401165L, (long)l);
    }

    @Override
    public void setDepthTest(boolean bl) {
        long l = b ^ 0x713E3894A030L;
        boolean bl2 = bl;
        Renderer3DImpl c_95F83B = this;
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B, (boolean)bl2, (long)-2702535422846357772L, (long)l);
    }

    public class_4604 field183() {
        long l = b ^ 0x260687B7B97EL;
        return Renderer3DImpl.c("\u00cd", (Object)this, (long)-4383152371226982919L, (long)l);
    }

    public void method51(class_4184 class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, class_4604 object) {
        long l = b ^ 0x53F13165DC17L;
        Renderer3DImpl c_95F83B = object2;
        Object object2 = object;
        Object object3 = object = c_95F83B;
        Object object4 = object;
        Renderer3DImpl.c("\u00d3", (Object)object4, (class_4604)object2, (long)-6466430383775244144L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)object4, (Matrix4f)matrix4f2, (long)-6459191904279761781L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)object3, (Matrix4f)matrix4f3, (long)-6467073675412787031L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)object3, (Matrix4f)matrix4f, (long)-6466589697265856074L, (long)l);
    }

    private class_1921 field135() {
        long l = b ^ 0x3E2F8302A828L;
        try {
            if (Renderer3DImpl.c("\u00cd", (Object)this, (long)-3285686764684761364L, (long)l) != false) {
                return Renderer3DImpl.c("\u00e5", (long)-3279439511173016931L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-3279125671405181142L, (long)l);
        }
        return Renderer3DImpl.c("\u00e5", (long)-3285731258715278043L, (long)l);
    }

    @Override
    public void drawLine(double d, double d2, double d3, double d4, double d5, double d6, float f, int n, int n2) {
        Renderer3DImpl c_95F83B;
        long l = b ^ 0x3FC1017810EFL;
        Renderer3DImpl c_95F83B2 = c_95F83B = callSite2;
        Renderer3DImpl c_95F83B3 = c_95F83B;
        CallSite callSite = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)7684086282721312270L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (long)7691699189862446974L, (long)l), (long)7687134073171200107L, (long)l);
        CallSite callSite2 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)7685677510870476909L, (long)l), (long)7683829918366444082L, (long)l);
        float f2 = (float)(d - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7686492155152858562L, (long)l));
        float f3 = (float)(d2 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7679839960155204748L, (long)l));
        float f4 = (float)(d3 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7690456628165090482L, (long)l));
        float f5 = (float)(d4 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7686492155152858562L, (long)l));
        float f6 = (float)(d5 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7679839960155204748L, (long)l));
        float f7 = (float)(d6 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)7679816124912226786L, (long)l), (long)7687348660542791837L, (long)l), (long)7690456628165090482L, (long)l));
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)callSite, (Object)callSite2, (float)f2, (float)f3, (float)f4, (int)n, (float)f5, (float)f6, (float)f7, (int)n2, (float)f, (long)7690788872775368948L, (long)l);
    }

    private void field290(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7) {
        long l = b ^ 0xFDBA45DD8E5L;
        Renderer3DImpl c_95F83B = object2;
        Object object2 = object;
        object = c_95F83B;
        CallSite callSite = Renderer3DImpl.c("\u00c6", (Object)new Vector3f(f4 - f, f5 - f2, f6 - f3), (long)-6728386664980151057L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f, (float)f2, (float)f3, (long)-6724473926021917667L, (long)l), (int)n, (long)-6728243299839114015L, (long)l), (Object)object2, (Object)callSite, (long)-6726907264675147255L, (long)l), (float)f7, (long)-6728150123664218956L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f4, (float)f5, (float)f6, (long)-6724473926021917667L, (long)l), (int)n2, (long)-6728243299839114015L, (long)l), (Object)object2, (Object)callSite, (long)-6726907264675147255L, (long)l), (float)f7, (long)-6728150123664218956L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private void field238(class_4588 class_45882, class_4587.class_4665 class_46652, double d, double d2, double d3, int n, double d4, double d5, double d6, int n2, double d7, double d8, double d9, int n3, double d10, double d11, double d12, int n4) {
        long l = b ^ 0x64D3801DC89DL;
        int n5 = n4;
        Renderer3DImpl c_95F83B = this;
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46652, (float)((float)d), (float)((float)d2), (float)((float)d3), (int)n, (float)((float)d4), (float)((float)d5), (float)((float)d6), (int)n2, (float)((float)d7), (float)((float)d8), (float)((float)d9), (int)n3, (float)((float)d10), (float)((float)d11), (float)((float)d12), (int)n5, (long)-5562924867582629276L, (long)l);
    }

    @Override
    public void drawBox(class_2338 class_23382, double d, boolean bl, boolean bl2, float f, int n, int n2) {
        long l = b ^ 0x60D041FE3872L;
        int n3 = n2;
        Renderer3DImpl c_95F83B = this;
        class_2338 class_23383 = class_23382;
        double d2 = (double)Renderer3DImpl.c("\u00c6", (Object)class_23383, (long)4772204665038850671L, (long)l);
        double d3 = (double)Renderer3DImpl.c("\u00c6", (Object)class_23383, (long)4758490726802194979L, (long)l);
        double d4 = (double)Renderer3DImpl.c("\u00c6", (Object)class_23383, (long)4769835254165475673L, (long)l);
        double d5 = 1.0;
        double d6 = 1.0;
        double d7 = 1.0;
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (double)(d2 -= d), (double)(d3 -= d), (double)(d4 -= d), (double)(d5 += d * 2.0), (double)(d6 += d * 2.0), (double)(d7 += d * 2.0), (boolean)bl, (boolean)bl2, (float)f, (int)n, (int)n3, (long)4773037600243605677L, (long)l);
    }

    @Override
    public void begin(class_4587 class_45872, class_4597.class_4598 class_45982, class_12075 object) {
        Object object2;
        long l;
        block4: {
            block5: {
                l = b ^ 0x29204488C499L;
                CallSite callSite = Renderer3DImpl.c("\u00ec", (long)-4697996216434466142L, (long)l);
                Renderer3DImpl c_95F83B = object3;
                Object object3 = object;
                object = c_95F83B;
                try {
                    try {
                        object2 = object;
                        if (callSite != null) break block4;
                        if (Renderer3DImpl.c("\u00cd", (Object)object2, (long)-4697209615952562157L, (long)l) == false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-4697496731094496357L, (long)l);
                    }
                    throw new IllegalStateException((String)((Object)Renderer3DImpl.c("\u00ec", (Object)Renderer3DImpl.a("a", (int)15930, (long)(0x71178765A38E09B6L ^ l)), (long)-4697064538566571321L, (long)l)));
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-4697496731094496357L, (long)l);
                }
            }
            Object object4 = object;
            object2 = object4;
            Object object5 = object;
            Renderer3DImpl.c("\u00d3", (Object)object, (2 ^ 3) != 0, (long)-4697209615952562157L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)object5, (class_4587)class_45872, (long)-4693010191231976421L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)object4, (class_4597.class_4598)class_45982, (long)-4695762226479437192L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)Renderer3DImpl.c("\u00cd", (Object)object5, (long)-4692145037649836652L, (long)l), (class_243)((Object)Renderer3DImpl.c("\u00cd", (Object)object3, (long)-4694751914732374805L, (long)l)), (long)-4694751914732374805L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)Renderer3DImpl.c("\u00cd", (Object)object4, (long)-4692145037649836652L, (long)l), (class_2338)((Object)Renderer3DImpl.c("\u00cd", (Object)object3, (long)-4696495780953740669L, (long)l)), (long)-4696495780953740669L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)Renderer3DImpl.c("\u00cd", (Object)object4, (long)-4692145037649836652L, (long)l), (class_243)((Object)Renderer3DImpl.c("\u00cd", (Object)object3, (long)-4694162670427884253L, (long)l)), (long)-4694162670427884253L, (long)l);
            Renderer3DImpl.c("\u00d3", (Object)Renderer3DImpl.c("\u00cd", (Object)object4, (long)-4692145037649836652L, (long)l), (Quaternionf)Renderer3DImpl.c("\u00cd", (Object)object3, (long)-4694911681652394542L, (long)l), (long)-4694911681652394542L, (long)l);
        }
        Renderer3DImpl.c("\u00d3", (Object)Renderer3DImpl.c("\u00cd", (Object)object2, (long)-4692145037649836652L, (long)l), (boolean)Renderer3DImpl.c("\u00cd", (Object)object3, (long)-4695190893944791690L, (long)l), (long)-4695190893944791690L, (long)l);
    }

    @Override
    public class_241 projectToScreen(class_243 object) {
        class_241 class_2412;
        Object object2;
        long l = b ^ 0x22617DFF9D44L;
        Renderer3DImpl c_95F83B = object2;
        object2 = object;
        object = c_95F83B;
        CallSite callSite = Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00e5", (long)-1783794782262428408L, (long)l), (long)-1798941928491777184L, (long)l), (long)-1799420430199875914L, (long)l), (long)-1798129335300236854L, (long)l), (long)-1799769414204265162L, (long)l);
        CallSite callSite2 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00e5", (long)-1783794782262428408L, (long)l), (long)-1799161970986764101L, (long)l);
        int[] nArray = new int[4];
        nArray[2 & 5] = 3 >> 2;
        nArray[2 ^ 3] = 2 & 5;
        nArray[2] = (int)Renderer3DImpl.c("\u00c6", (Object)callSite2, (long)-1795387876870474425L, (long)l);
        nArray[3] = (int)Renderer3DImpl.c("\u00c6", (Object)callSite2, (long)-1800062687728340753L, (long)l);
        int[] nArray2 = nArray;
        Object object3 = object2;
        reference var8_6 = Renderer3DImpl.c("\u00cd", (Object)object3, (long)-1796946369623337507L, (long)l) - Renderer3DImpl.c("\u00cd", (Object)callSite, (long)-1796946369623337507L, (long)l);
        reference var10_7 = Renderer3DImpl.c("\u00cd", (Object)object3, (long)-1796662225933950245L, (long)l) - Renderer3DImpl.c("\u00cd", (Object)callSite, (long)-1796662225933950245L, (long)l);
        reference var12_8 = Renderer3DImpl.c("\u00cd", (Object)object3, (long)-1800386909750061419L, (long)l) - Renderer3DImpl.c("\u00cd", (Object)callSite, (long)-1800386909750061419L, (long)l);
        CallSite callSite3 = Renderer3DImpl.c("\u00ec", (long)-1796841606578685057L, (long)l);
        Object object4 = object2 = Renderer3DImpl.c("\u00c6", (Object)new Vector4f((float)var8_6, (float)var10_7, (float)var12_8, 1.0f), (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)-1796514593865019163L, (long)l), (long)-1798761630725139512L, (long)l);
        int[] nArray3 = nArray2;
        object2 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)-1797175123480334888L, (long)l), (float)Renderer3DImpl.c("\u00cd", (Object)object4, (long)-1799558151782087810L, (long)l), (float)Renderer3DImpl.c("\u00cd", (Object)object4, (long)-1799846744318807741L, (long)l), (float)Renderer3DImpl.c("\u00cd", (Object)object2, (long)-1798854198189197753L, (long)l), (Object)nArray2, (Object)new Vector3f(), (long)-1800240725102215951L, (long)l);
        try {
            CallSite callSite4;
            if (Renderer3DImpl.c("\u00ec", (float)Renderer3DImpl.c("\u00cd", (Object)callSite4, (long)-1799371874026825236L, (long)l), (long)-1799631614569038527L, (long)l) > 1.0f) {
                return null;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-1796328368745311674L, (long)l);
        }
        try {
            class_2412 = new class_241((float)(Renderer3DImpl.c("\u00cd", (Object)object2, (long)-1801331900826263583L, (long)l) / (float)Renderer3DImpl.c("\u00c6", (Object)callSite2, (long)-1797659899063966023L, (long)l)), ((float)Renderer3DImpl.c("\u00c6", (Object)callSite2, (long)-1800062687728340753L, (long)l) - Renderer3DImpl.c("\u00cd", (Object)object2, (long)-1801379103063710157L, (long)l)) / (float)Renderer3DImpl.c("\u00c6", (Object)callSite2, (long)-1797659899063966023L, (long)l));
            if (Renderer3DImpl.c("\u00ec", (long)-1797918492288804273L, (long)l) == false) {
                Renderer3DImpl.c("\u00ec", (Object)new String[1], (long)-1801271482853333793L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-1796328368745311674L, (long)l);
        }
        return class_2412;
    }

    private void field195(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, float f4, float f5, float f6, int n, float f7) {
        long l = b ^ 0x63762CB2A66CL;
        Renderer3DImpl c_95F83B = object2;
        Object object2 = object;
        object = c_95F83B;
        CallSite callSite = Renderer3DImpl.c("\u00c6", (Object)new Vector3f(f4 - f, f5 - f2, f6 - f3), (long)-2587710135723001242L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f, (float)f2, (float)f3, (long)-2583744323573437804L, (long)l), (int)n, (long)-2582507689688991128L, (long)l), (Object)object2, (Object)callSite, (long)-2581594107488736128L, (long)l), (float)f7, (long)-2582352928239969731L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f4, (float)f5, (float)f6, (long)-2583744323573437804L, (long)l), (int)n, (long)-2582507689688991128L, (long)l), (Object)object2, (Object)callSite, (long)-2581594107488736128L, (long)l), (float)f7, (long)-2582352928239969731L, (long)l);
    }

    private class_1921 invoke127() {
        long l = b ^ 0x64B431A35279L;
        try {
            if (Renderer3DImpl.c("\u00cd", (Object)this, (long)2897995785467780285L, (long)l) != false) {
                return Renderer3DImpl.c("\u00e5", (long)2896769353704806188L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)2895654070300073339L, (long)l);
        }
        return Renderer3DImpl.c("\u00e5", (long)2883281544324830934L, (long)l);
    }

    @Override
    public void end() {
        Renderer3DImpl c_95F83B;
        long l;
        block4: {
            block5: {
                l = b ^ 0x2CE80EB08983L;
                CallSite callSite = Renderer3DImpl.c("\u00ec", (long)-876134170069094472L, (long)l);
                try {
                    try {
                        c_95F83B = this;
                        if (callSite != null) break block4;
                        if (Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-879840792508533495L, (long)l) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-876752406951131519L, (long)l);
                    }
                    throw new IllegalStateException((String)((Object)Renderer3DImpl.c("\u00ec", (Object)Renderer3DImpl.a("a", (int)22449, (long)(0x6DA1193AB7FBAD25L ^ l)), (long)-866542701315962255L, (long)l)));
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-876752406951131519L, (long)l);
                }
            }
            c_95F83B = this;
        }
        Renderer3DImpl c_95F83B2 = this;
        Renderer3DImpl c_95F83B3 = this;
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B3, (long)-878403232072292510L, (long)l), (long)-881195219865089942L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B3, (boolean)(3 >> 2), (long)-879840792508533495L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B2, null, (long)-881278563634106111L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B2, null, (long)-878403232072292510L, (long)l);
        Renderer3DImpl.c("\u00d3", (Object)c_95F83B, (2 & 5) != 0, (long)-878774170686519481L, (long)l);
    }

    @Override
    public void drawQuad(double d, double d2, double d3, int n, double d4, double d5, double d6, int n2, double d7, double d8, double d9, int n3, double d10, double d11, double d12, int n4) {
        Renderer3DImpl c_95F83B;
        long l = b ^ 0x4E420036805EL;
        Renderer3DImpl c_95F83B2 = c_95F83B = callSite2;
        Renderer3DImpl c_95F83B3 = c_95F83B;
        CallSite callSite = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)-427232559873610049L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (long)-426707088061115854L, (long)l), (long)-423516257730078502L, (long)l);
        CallSite callSite2 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)-425463193659623204L, (long)l), (long)-426994126789100925L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)callSite, (Object)callSite2, (double)(d - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-424861871779549837L, (long)l)), (double)(d2 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-421873531653440451L, (long)l)), (double)(d3 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-429939773812339709L, (long)l)), (int)n, (double)(d4 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-424861871779549837L, (long)l)), (double)(d5 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-421873531653440451L, (long)l)), (double)(d6 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-429939773812339709L, (long)l)), (int)n2, (double)(d7 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-424861871779549837L, (long)l)), (double)(d8 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-421873531653440451L, (long)l)), (double)(d9 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-429939773812339709L, (long)l)), (int)n3, (double)(d10 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-424861871779549837L, (long)l)), (double)(d11 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-421873531653440451L, (long)l)), (double)(d12 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-421858901194227373L, (long)l), (long)-423475376015740884L, (long)l), (long)-429939773812339709L, (long)l)), (int)n4, (long)-426787941059335652L, (long)l);
    }

    @Override
    public void drawShape(class_265 object, double d, double d2, double d3, boolean bl, boolean bl2, float f, int n, int n2) {
        boolean bl3;
        CallSite callSite;
        long l;
        block11: {
            block12: {
                Object object2;
                CallSite callSite2;
                block10: {
                    CallSite callSite3;
                    Object object3;
                    block8: {
                        block9: {
                            l = b ^ 0x1202914F5FECL;
                            callSite2 = Renderer3DImpl.c("\u00ec", (long)2718035040139016663L, (long)l);
                            Renderer3DImpl c_95F83B = object3;
                            object3 = object;
                            object = c_95F83B;
                            try {
                                callSite3 = Renderer3DImpl.c("\u00c6", (Object)object3, (long)2712166399841001159L, (long)l);
                                if (callSite2 != null) break block8;
                                if (callSite3 == false) break block9;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)2718512530942742766L, (long)l);
                            }
                            return;
                        }
                        try {
                            object2 = object;
                            if (callSite2 != null) break block10;
                            callSite3 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)object2, (long)2718448080094634859L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)object3, (long)2718959585344813997L, (long)l), (double)d, (double)d2, (double)d3, (long)2713243776317782593L, (long)l), (long)2718605333105524484L, (long)l);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)2718512530942742766L, (long)l);
                        }
                    }
                    if (callSite3 == false) {
                        return;
                    }
                    object3 = Renderer3DImpl.c("\u00c6", (Object)object3, (double)(d - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)2708666480370818785L, (long)l), (long)2715071492597297054L, (long)l), (long)2713641016367329985L, (long)l)), (double)(d2 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)2708666480370818785L, (long)l), (long)2715071492597297054L, (long)l), (long)2708748060914213775L, (long)l)), (double)(d3 - Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)2708666480370818785L, (long)l), (long)2715071492597297054L, (long)l), (long)2718714354913727409L, (long)l)), (long)2718657880223069905L, (long)l);
                    object2 = object;
                }
                callSite = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)object2, (long)2714033653034510190L, (long)l), (long)2711553291056538929L, (long)l);
                try {
                    bl3 = bl;
                    if (callSite2 != null) break block11;
                    if (!bl3) break block12;
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)2718512530942742766L, (long)l);
                }
                CallSite callSite4 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)2711296720351359245L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)object, (long)2713859296430328103L, (long)l), (long)2714828854259386216L, (long)l);
                Renderer3DImpl.c("\u00c6", (Object)object3, (arg_0, arg_1, arg_2, arg_3, arg_4, arg_5) -> ((Renderer3DImpl)object).lambda$drawShape$0((class_4588)((Object)callSite4), (class_4587.class_4665)((Object)callSite), n, arg_0, arg_1, arg_2, arg_3, arg_4, arg_5), (long)2712432228045033547L, (long)l);
            }
            bl3 = bl2;
        }
        if (bl3) {
            CallSite callSite5 = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)object, (long)2711296720351359245L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)object, (long)2719411572263778429L, (long)l), (long)2714828854259386216L, (long)l);
            Renderer3DImpl.c("\u00c6", (Object)object3, (arg_0, arg_1, arg_2, arg_3, arg_4, arg_5) -> ((Renderer3DImpl)object).lambda$drawShape$1((class_4588)((Object)callSite5), (class_4587.class_4665)((Object)callSite), n2, f, arg_0, arg_1, arg_2, arg_3, arg_4, arg_5), (long)2713043343410398739L, (long)l);
        }
    }

    private void C(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7, float f8, float f9, int n3, float f10, float f11, float f12, int n4) {
        long l = b ^ 0x2F0F292B450AL;
        Renderer3DImpl c_95F83B = object2;
        Object object2 = object;
        object = c_95F83B;
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f, (float)f2, (float)f3, (long)4558485337095064050L, (long)l), (int)n, (long)4561964493546363150L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f4, (float)f5, (float)f6, (long)4558485337095064050L, (long)l), (int)n2, (long)4561964493546363150L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f7, (float)f8, (float)f9, (long)4558485337095064050L, (long)l), (int)n3, (long)4561964493546363150L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00c6", (Object)class_45882, (Object)object2, (float)f10, (float)f11, (float)f12, (long)4558485337095064050L, (long)l), (int)n4, (long)4561964493546363150L, (long)l);
    }

    private void field184(class_4588 class_45882, class_4587.class_4665 class_46652, double d, double d2, double d3, double d4, double d5, double d6, int n) {
        long l = b ^ 0x4AEC4C3A6CE5L;
        int n2 = n;
        Renderer3DImpl c_95F83B = this;
        float f = (float)d;
        float f2 = (float)d2;
        float f3 = (float)d3;
        float f4 = (float)((double)f + d4);
        float f5 = (float)((double)f2 + d5);
        float f6 = (float)((double)f3 + d6);
        Renderer3DImpl c_95F83B2 = c_95F83B;
        class_4588 class_45883 = class_45882;
        class_4587.class_4665 class_46653 = class_46652;
        Renderer3DImpl c_95F83B3 = c_95F83B;
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)class_45882, (Object)class_46652, (float)f4, (float)f2, (float)f3, (int)n2, (float)f4, (float)f5, (float)f3, (int)n2, (float)f4, (float)f5, (float)f6, (int)n2, (float)f4, (float)f2, (float)f6, (int)n2, (long)1636121069543443996L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)class_45882, (Object)class_46652, (float)f, (float)f2, (float)f3, (int)n2, (float)f, (float)f2, (float)f6, (int)n2, (float)f, (float)f5, (float)f6, (int)n2, (float)f, (float)f5, (float)f3, (int)n2, (long)1636121069543443996L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46653, (float)f, (float)f2, (float)f3, (int)n2, (float)f, (float)f5, (float)f3, (int)n2, (float)f4, (float)f5, (float)f3, (int)n2, (float)f4, (float)f2, (float)f3, (int)n2, (long)1636121069543443996L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45883, (Object)class_46653, (float)f4, (float)f2, (float)f6, (int)n2, (float)f4, (float)f5, (float)f6, (int)n2, (float)f, (float)f5, (float)f6, (int)n2, (float)f, (float)f2, (float)f6, (int)n2, (long)1636121069543443996L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B2, (Object)class_45883, (Object)class_46652, (float)f, (float)f5, (float)f3, (int)n2, (float)f, (float)f5, (float)f6, (int)n2, (float)f4, (float)f5, (float)f6, (int)n2, (float)f4, (float)f5, (float)f3, (int)n2, (long)1636121069543443996L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B2, (Object)class_45882, (Object)class_46652, (float)f, (float)f2, (float)f3, (int)n2, (float)f4, (float)f2, (float)f3, (int)n2, (float)f4, (float)f2, (float)f6, (int)n2, (float)f, (float)f2, (float)f6, (int)n2, (long)1636121069543443996L, (long)l);
    }

    @Override
    public void drawBox(double d, double d2, double d3, double d4, double d5, double d6, boolean bl, boolean bl2, float f, int n, int n2) {
        boolean bl3;
        Renderer3DImpl c_95F83B;
        long l;
        block13: {
            block14: {
                Renderer3DImpl c_95F83B2;
                CallSite callSite;
                Object object;
                block11: {
                    block12: {
                        l = b ^ 0x18527802D041L;
                        c_95F83B = object;
                        object = new class_238(d, d2, d3, d + d4, d2 + d5, d3 + d6);
                        callSite = Renderer3DImpl.c("\u00ec", (long)-6190923197055928710L, (long)l);
                        try {
                            try {
                                c_95F83B2 = c_95F83B;
                                if (callSite != null) break block11;
                                if (Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)-6191090006683046714L, (long)l), (Object)object, (long)-6190365408886706007L, (long)l) != false) break block12;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-6190458346348748989L, (long)l);
                            }
                            return;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-6190458346348748989L, (long)l);
                        }
                    }
                    c_95F83B2 = c_95F83B;
                }
                object = Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B2, (long)-6194941622059374397L, (long)l), (long)-6193481882215454052L, (long)l);
                d -= Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-6180601695915011764L, (long)l), (long)-6196718393718955981L, (long)l), (long)-6195334122596156052L, (long)l);
                d2 -= Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-6180601695915011764L, (long)l), (long)-6196718393718955981L, (long)l), (long)-6180519432446776286L, (long)l);
                d3 -= Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-6180601695915011764L, (long)l), (long)-6196718393718955981L, (long)l), (long)-6190239341433922532L, (long)l);
                try {
                    try {
                        bl3 = bl;
                        if (callSite != null) break block13;
                        if (!bl3) break block14;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-6190458346348748989L, (long)l);
                    }
                    Renderer3DImpl c_95F83B3 = c_95F83B;
                    Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-6193157227907055968L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (long)-6195656805208390006L, (long)l), (long)-6196944130555180859L, (long)l), (Object)object, (double)d, (double)d2, (double)d3, (double)d4, (double)d5, (double)d6, (int)n, (long)-6190837421942161829L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-6190458346348748989L, (long)l);
                }
            }
            bl3 = bl2;
        }
        try {
            if (bl3) {
                Renderer3DImpl c_95F83B4 = c_95F83B;
                Renderer3DImpl.c("\u00c6", (Object)c_95F83B4, (Object)Renderer3DImpl.c("\u00c6", (Object)Renderer3DImpl.c("\u00cd", (Object)c_95F83B, (long)-6193157227907055968L, (long)l), (Object)Renderer3DImpl.c("\u00c6", (Object)c_95F83B4, (long)-6192378868379945008L, (long)l), (long)-6196944130555180859L, (long)l), (Object)object, (double)d, (double)d2, (double)d3, (double)d4, (double)d5, (double)d6, (float)f, (int)n2, (long)-6190533372124722317L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer3DImpl.c("\u00ec", (Object)illegalStateException, (long)-6190458346348748989L, (long)l);
        }
    }

    private void field511(class_4588 class_45882, class_4587.class_4665 class_46652, double d, double d2, double d3, double d4, double d5, double d6, float f, int n) {
        Renderer3DImpl c_95F83B;
        long l = b ^ 0xDF2CEA6500FL;
        int n2 = n;
        Renderer3DImpl c_95F83B2 = c_95F83B = this;
        class_4588 class_45883 = class_45882;
        class_4587.class_4665 class_46653 = class_46652;
        Renderer3DImpl c_95F83B3 = c_95F83B;
        class_4588 class_45884 = class_45882;
        class_4587.class_4665 class_46654 = class_46652;
        Renderer3DImpl c_95F83B4 = c_95F83B;
        class_4588 class_45885 = class_45882;
        class_4587.class_4665 class_46655 = class_46652;
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46655, (float)((float)d), (float)((float)d2), (float)((float)d3), (float)((float)(d + d4)), (float)((float)d2), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45885, (Object)class_46655, (float)((float)(d + d4)), (float)((float)d2), (float)((float)d3), (float)((float)(d + d4)), (float)((float)d2), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B4, (Object)class_45885, (Object)class_46652, (float)((float)(d + d4)), (float)((float)d2), (float)((float)(d3 + d6)), (float)((float)d), (float)((float)d2), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B4, (Object)class_45882, (Object)class_46652, (float)((float)d), (float)((float)d2), (float)((float)(d3 + d6)), (float)((float)d), (float)((float)d2), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46654, (float)((float)d), (float)((float)(d2 + d5)), (float)((float)d3), (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45884, (Object)class_46654, (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)d3), (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)class_45884, (Object)class_46652, (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (float)((float)d), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B3, (Object)class_45882, (Object)class_46652, (float)((float)d), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (float)((float)d), (float)((float)(d2 + d5)), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45882, (Object)class_46653, (float)((float)d), (float)((float)d2), (float)((float)d3), (float)((float)d), (float)((float)(d2 + d5)), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B, (Object)class_45883, (Object)class_46653, (float)((float)(d + d4)), (float)((float)d2), (float)((float)d3), (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)d3), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B2, (Object)class_45883, (Object)class_46652, (float)((float)(d + d4)), (float)((float)d2), (float)((float)(d3 + d6)), (float)((float)(d + d4)), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
        Renderer3DImpl.c("\u00c6", (Object)c_95F83B2, (Object)class_45882, (Object)class_46652, (float)((float)d), (float)((float)d2), (float)((float)(d3 + d6)), (float)((float)d), (float)((float)(d2 + d5)), (float)((float)(d3 + d6)), (int)n2, (float)f, (long)3059246731376193764L, (long)l);
    }

    @Override
    public boolean isBuilding() {
        long l = b ^ 0x445DDA748373L;
        return (boolean)Renderer3DImpl.c("\u00cd", (Object)this, (long)-488000918086385671L, (long)l);
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94A;
        if (d[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/render/Renderer3DImpl", exception);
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
            Renderer3DImpl.d[n2] = Renderer3DImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Renderer3DImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/Renderer3DImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 44;
            case 2 -> 61;
            case 3 -> 58;
            case 4 -> 1;
            case 5 -> 51;
            case 6 -> 18;
            case 7 -> 35;
            case 8 -> 19;
            case 9 -> 62;
            case 10 -> 25;
            case 11 -> 3;
            case 12 -> 26;
            case 13 -> 34;
            case 14 -> 63;
            case 15 -> 49;
            case 16 -> 47;
            case 17 -> 15;
            case 18 -> 54;
            case 19 -> 21;
            case 20 -> 56;
            case 21 -> 53;
            case 22 -> 43;
            case 23 -> 39;
            case 24 -> 33;
            case 25 -> 0;
            case 26 -> 17;
            case 27 -> 36;
            case 28 -> 2;
            case 29 -> 10;
            case 30 -> 31;
            case 31 -> 55;
            case 32 -> 52;
            case 33 -> 38;
            case 34 -> 59;
            case 35 -> 41;
            case 36 -> 40;
            case 37 -> 48;
            case 38 -> 30;
            case 39 -> 16;
            case 40 -> 29;
            case 41 -> 6;
            case 42 -> 23;
            case 43 -> 7;
            case 44 -> 24;
            case 45 -> 28;
            case 46 -> 13;
            case 47 -> 14;
            case 48 -> 11;
            case 49 -> 20;
            case 50 -> 50;
            case 51 -> 37;
            case 52 -> 12;
            case 53 -> 8;
            case 54 -> 9;
            case 55 -> 45;
            case 56 -> 4;
            case 57 -> 46;
            case 58 -> 5;
            case 59 -> 42;
            case 60 -> 27;
            case 61 -> 32;
            case 62 -> 60;
            default -> 57;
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
        Renderer3DImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "/*N\u001eE@30LB_T#3\u0007S[\\%6]\u001e^X04\u0007BR[$=[\u001e\u03fc";
        objectArray[1] = "'\"\u0012]%1,-\u0003\u0012B1!&\u0003]g\u000e9\"\u0010YN%.&\u0014Hb2#";
        objectArray[2] = "\u001d\u0015>#YY\u001d\u0015)\u007fUV\u0007^)aUC\u0000/{4\u0006\u0001";
        objectArray[3] = Boolean.TYPE;
        Renderer3DImpl.i[3] = "java/lang/Boolean";
        objectArray[4] = "Z|mP\u0011WZ|z\f\u001dX@7z\u0012\u001dMGF-KD\u0006";
        objectArray[5] = "9*\b\u001d;J9*\u001fA7E#a\u001f_7P$\u0010H\u0006n\u0014s,\u0010R%P\b{J\u0005c";
        objectArray[6] = Float.TYPE;
        Renderer3DImpl.i[6] = "java/lang/Float";
        objectArray[7] = "}jTP6\u007f\u007ft\u001d(9sfwAM:";
        objectArray[8] = Integer.TYPE;
        Renderer3DImpl.i[8] = "java/lang/Integer";
        objectArray[9] = "A)|\u000f1\u001f]3~S+\u000bM05B/\u0003K5o\u000f*\u0007^75S&\u0004J>i\u000f\u0013\u0003^>wH-\u000fc:u@$\u000f\\";
        objectArray[10] = "\u000f\u0014\u001a0D0\u0006\u001a\u0019y\u0007=\u0000\u001a\r{\u001a;B\u000b\u001enL3\u0005\u0015\u00120{:\u0002\u001f\u0012ly6\u001c\u001e\u001bwG:";
        objectArray[11] = "$\u0014B\u0016\n.8\u000e@J\u0010:(\r\u000b[\u0017).HFW\u00156*\bA\u0016;4&\u000bDV\u001c\u000e?\u000fIK";
        objectArray[12] = "r&K}K#y)Z26;j.S{";
        objectArray[13] = "][O\u0010F\u0000][XLJ\u000fG\u0010XRJ\u001a@a\n\f\u0019]\u0004";
        objectArray[14] = "6G:p\u0010\u001d6G-,\u001c\u0012,\f-2\u001c\u0007+}\u007flO@o\u0006-2\u001c\u0007+}\u007flO@`";
        objectArray[15] = "2X4\u0017\u0017\u001a2X#K\u001b\u0015(\u0013#U\u001b\u0000/bq\u000bHGi";
        objectArray[16] = "H5\u001cRL\u0005H5\u000b\u000e@\nR~\u000b\u0010@\u001fU\u000fYN\u0013X\u0010";
        objectArray[17] = "\u000b\u0002+}`\u001b\u0017\u0018)!z\u000f\u0007\u001bb0~\u0007\u0001\u001e8}{\u0003\u0014\u001cb\u012f";
        objectArray[18] = Void.TYPE;
        Renderer3DImpl.i[18] = "java/lang/Void";
        objectArray[19] = ";!ZA\u001ba;!M\u001d\u0017n!jM\u0003\u0017{&\u001b\u001f_B9";
        objectArray[20] = "n[zR\u00043eTk\u001dg>pR";
        objectArray[21] = "yF=S[{{Xt+Twb[(IW";
        objectArray[22] = "\u0003\u000e6<?*\u0003\u000e!`3%\u0019E!~30\u001e4u'e";
        objectArray[23] = "1BUA\u0017\u00141BB\u001d\u001b\u001b+\tB\u0003\u001b\u000e,x\u0010^LHg";
        objectArray[24] = "\"\n o\u0002# \u0014i\f\t8?\u0011?u\u000e";
        objectArray[25] = "fu";
        objectArray[26] = "=\u001e\u0019o\u0000\u0016=\u001e\u000e3\f\u0019'U\u000e-\f\f $\\s]Hf";
        objectArray[27] = "\u0019'S\nN\u0000\u0019'DVB\u000f\u0003lDHB\u001a\u0004\u001d\u0015\u0010\u0010";
        objectArray[28] = "I8\\|+\u0003U\"^ 1\u0017E!\u001515\u001fC$O|0\u001bV&\u0015 <\u0018B/I|\u03c6";
        objectArray[29] = "n\u000f\u001b/\u001e\u0011\u001b/\u0010 \u000f^f7\u0003'\u0006\u0017\u000e";
        objectArray[30] = Double.TYPE;
        Renderer3DImpl.i[30] = "java/lang/Double";
        objectArray[31] = "@9L+j`\\#NwptL \u0005fwgJeX`laF%L+Kp[?Bk\u007f";
        objectArray[32] = "\u000bug\bGT~Ul\u0007V\u001b\u0003M\u007f\u0000_Rk";
        objectArray[33] = "\fwE\u0007II\fwR[EF\u0016<REES\u0011M\u0002\u0018\u0014";
        objectArray[34] = "Hyi\u0007t\u001bTck[n\u000fD` Jj\u0007Bez\u0007g\u001eN%IEi\fFg}";
        objectArray[35] = "%c\u0000Jc_'}I)hD8x\u001fPoS";
        objectArray[36] = "Nv%VptNv2\n|{T=2\u0014|nSLcK.%";
        objectArray[37] = "\u0006R\u0017u\r\u001e\u0006R\u0000)\u0001\u0011\u001c\u0019\u00007\u0001\u0004\u001bhWmPC";
        objectArray[38] = "\u0004vx%NU\u0004voyBZ\u001e=ogBO\u0019L>8\u001b";
        objectArray[39] = "\u000e\u0007\u0001\u001950\u000e\u0007\u0016E9?\u0014L\u0016[9*\u0013=A\u0002anD\u0001\u0019V+*?V@\u000e`";
        objectArray[40] = "\u00038\u0005_i&\u00038\u0012\u0003e)\u0019s\u0012\u001de<\u001e\u0002ED<x";
        objectArray[41] = "d:W71Id:@k=F~q@u=Sy\u0000\u0011/i";
        objectArray[42] = "X\u001aBp\u000e\u0000X\u001aU,\u0002\u000fBQU2\u0002\u001aE \u0004kZMU\u0013W-\u00106\u0004I\u0006";
        objectArray[43] = " *Llpn\"4\u0005\u0013o`;=Y,sn!>";
        objectArray[44] = "XL\u0003bO\u001dSC\u0012-.\u0013XH\u0016w";
        objectArray[45] = "+k\u007fd$_~;k\u001e\u016e$-1yukF-+\u007fq\u0014";
        objectArray[46] = "-l\u0011l\u0007P<c\u0015vxH,|\u001ar\u0014z}<J$x\u0010:i\u0007o\u001c\u0015}:\u000b\u0015";
        objectArray[47] = "M(SX\u001ek\u0018xG\"e\u0010HaAXT(J/\u0005Y.+\u000e/V\u0013HyN.W\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010NrPZK,C+W\u001b.,\u0011{BG\u0012!H|\u0003\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001fUy\u000fk^\u001a\u0012*\u0003\u0011\u0006ADh\u0017-\u000b\u0018C)r-YHVuN \u0000O\u0017\u0010NrPZK,C+W\u001b.-\txGXJ(N+K\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010\u0019p@\u001cW}\u001bt[A.";
        objectArray[48] = "\u007f/\u0011>iL*\u007f\u0005D07>'B8h\t+y\u001cD'\u0006zjIz2X$\u0016";
        objectArray[49] = "ZWTb|>C\u0017\u0010e\u0006fN\u0017\u000bxjT\u0019PS.=\u0003Z\u0019W`~gL\f\u0000g\u00069\u001f\t\u0016d;~_ZP\u001f";
        objectArray[50] = "\u0012.\u0003\u0000kV\u00168X_\u0017\r\u0004=\u0000V{?PyQ\u000f\u0017\u000b\u0018\u007f\u0018Ci\u0012\u000b/\u00031t\u0019W9\u0012Om\n\u0007\"`RfV\u00113\u001eKu\u0006\nA\u001b^tY\u0015\u007f\u001fH/\u0006i";
        objectArray[51] = "\u0012\f]^\u001f6J\u001eC\t`n\u001e\b\\R\f\\JL\u0006\f]\u000b\u0010\u0005\u0002M\u0012u\t\u0016RV`";
        objectArray[52] = "e\u0002\u0010 WU0R\u0004Z\u0205.:\u0007\u0002g\u001fN=\u0006\u0010<";
        objectArray[53] = "\u00063\t553\u00037\u0007pN\u02248b\u001egt\"BmA|s";
        objectArray[54] = "\u007f@\b\u001eX={VSA$fiS\u000bHHT=\u0016S\u0010$zv\u0013\u0014W@lcD\u0013/";
        objectArray[55] = "}k\"P\u001a;(;6*\u0487@x\"0PPxzltQ*{>l'\u001bL)~m&*I1|*9TP\",1KI[~: 5PH.!R([\u001480,1HD#B1:\u0014R2<()DI@!#uRX>80%I*#3l3XT: <(*\u0016#(*.\u0016\u001bz/kK\u0017Q)?(/\u0012\u0016z3R KP~;?\"OK#B";
        objectArray[56] = " \u000bGw\nlu[S\r\u0240\u0017%BUw@/'\f\u0011v:,c\fB<\\~#\rC\r\u0006tuJK1\u000b-r\u000b.1Y}gW\u0012<\u0000z&2\u0012nPoz\u000e\u001f7W.\u001f\u000fUdGm{\n\u00127K\u0017#QDu_+.\bC4:+|XVh\u0006&%_\u0017\r\u0006tuJK1\u000b-r\u000b.0A~bHJ5\u0006-n2\u0012nPoz\u000e\u001f7W.\u001fYOw\u0004nr[KlY\u0017";
        objectArray[57] = "i\rX9;\\l\u0019\u0000.\u000b\u0230\u000b\u0017\u0018?zT6\u000e\u0003ya$";
        objectArray[58] = "ru#xL\u007f'%7\u0002\u01b8\u0004w<1x\u0006<uruy|?1r&3\u001amqs'\u0002\u001fus48|\u0006f#/Ja\r:5>4x\u001ej.L)sB|?20`\u0012gM/;<\u0004v36(l\u001f\u0004.=tz\u000ez7.$a|g<r2p\u0002~/\")\u0002A\u007f$10fD8w=Ji\u001d~s5'k\u0019e.L";
        objectArray[59] = "HH-P8<\u0010Z3\u0007GoH](W\u00108\u0012\ru;$p\u0017H>E=cGS";
        objectArray[60] = "m3\nQ|A8c\u001e+\u0472:ki\f@3Xks\nD";
        objectArray[61] = "ix`O\u00007<(t5\u01c9L6}r\bH,1|`S";
        objectArray[62] = "\u001a\u001fU\u0013\"a\u001a\u0005S\u0017]fN\u0000Z\u001f1T\u001cA\u000bDe\u0003\u0013\u0006[\u0000c2\u001f@\nH]2N\fPA9cQ\u0015Zxd`L\u0017E\u001adzJ\u0013:";
        objectArray[63] = "?\u0016oh[@jF{\u0012\u0386;y\u00139o\u0011\u0006`S}h";
        objectArray[64] = ".&>[S\u000f{v*!\u03dbt(|8J\u001c\u0016(f>N";
        objectArray[65] = "LJF>hE\u0019\u001aRD\u018e>J\u0010@/'\\J\nF+X";
        objectArray[66] = "z)gK]1~?<\u0014!jl:d\u001dMX8\u007f<F!s?,h\u0016A~k vzJn{x}\u0017Hj`%\u0004";
        objectArray[67] = "_}O \u001boQ{B3g9T\u007f\u001a10i\u000e#Neg=Z#\u0003!_3\\.\u0010";
        objectArray[68] = "XPC\u001fo{\r\u0000We\u0437\u0000\u0007UQX'`\u0000TC\u0003";
        objectArray[69] = "E}$\u0014wSShs\u0013\u000fRQsx\fc`\r?)klF\u0002wj\u0015uURl\u0018\b~\tD}f\u0011mY_\u000f{\u001a1ONqb\taT<vjWpOX`\u007f\u0000w7";
        objectArray[70] = "I\\\u0002/.\u000bZ\u0019\n5\u0013UI\t\u0003#D\u0005\u0013\\Xp\u0013CEU\r=+Q\u0018\b\u0016";
        objectArray[71] = "j~v}2\u00162lh*MEjksz\u001a\u00120;-\u0016.Z5~eh7Iee";
        objectArray[72] = ";rSV\u001e+)/\u000eMlv.c\u0002[\u0000Dz'X\u0002W\u0013~d\u000bA\u0016w{#XMl";
        objectArray[73] = "\u007f\u0012DV\"^{\u0004\u001f\t^\u0005i\u0001G\u000027=E\u0017V^\u001c:\u0017K\u000b>\u0011n\u001bUg5\u0001~C^\n7\u0005e\u001e'";
        objectArray[74] = "\u0017Q\u0017\u001f\"m\u001fU\u0015\u0017N\u03ces\tN\r3nNN\u000e^u\u0015";
        objectArray[75] = "6eK6 74+\u000f7ZjaiP+6X1+\u0000vf\u000f7i\u000e kie)\u000f!Z3o\u007fH)f>6x\tLflfmUpk5a,0p9etp\f}`b5\u0015\n<!uv-\bret\f";
        objectArray[76] = "E wQBN\u0010pc+\u04975@%|V\t\b\u0007e/\u0010";
        objectArray[77] = "y&\u0003m(vh)\u0007wWnx6\bs;\\)vY)W6n#\u0015n33)p\u0019\u0014";
        objectArray[78] = "FN3+\u0006F\u000f\u001aktjZvN .\u0012HGBf\u007fZvF\u0004;7TGJBj\u007fj";
        objectArray[79] = "\u00127\u00053`2\u00173\u000bv\u001b\u04bb,f\u0012a!#ViMz&";
        objectArray[80] = "r3L\u0000\u001d}#,U\n$|.\"\\\rHN|c\rP\u001b\u0019|;VP[csdMW$(3b\u0004SYt~$\fj";
        objectArray[81] = "\n\u0007)u\u00156\u0019B!o(h\nR(y\u007f8P\u0007s$(<W]1n\u0015{\u0017\u000ew";
        objectArray[82] = "{\u0015@)\tI.ETS\u02702}OF8FP}U@<";
        objectArray[83] = ")M\nI\u0015\u0011|\u001d\u001e3@j,H\u0001N^Wk\bR\b";
        objectArray[84] = "\u0018\u0006~K<u\u001d\u0002p\u000eG\u0567&Wi\u0019}d\\X6\u0002z";
        objectArray[85] = "]\u000fF[6=\b_R!j<\u000bIeFvF\u0001G\u0011Yt8\u0018TAB\u0006%\u0013\bWSx<\u0000XL!e7\\N]_|$\fU/Bwx\u001aDQ[d(\u00016LP8>\u0010HUCh%bU^\u001f~4\u001cLMOeFX\nM\\}{\u001fJ\u001e\u001a\u0006|^TRZ;;\u001e\u0007\u0014!:%\bNJ\u001d7|\u000f\u000f/\u001c}/\u001fLK\u0019:|\u00136\u0012Zo;\u0018R\u0017\u001d<7b]N[8?\u000f_J@eF";
        objectArray[86] = "(*\u0000t\u001cU,<[+`\u000e>9\u0003\"\f<j|Z}`Qo'\u001e>]\u0016/tXE";
        objectArray[87] = "|\b>\u0016F;\"\\/Uz/rU0\u0007-\u007f(\u0000dQz +]4VJ3nU.";
        objectArray[88] = "4\u0004wi>J#W}h\u0004\u001f?A&wh-h\u0007x ?z>Q-i{\u0007/^)s\u0004";
        objectArray[89] = "\u0010zrh\"_E*f\u0012\u0126$U${hkTO?{o";
        objectArray[90] = "\u0002y\u000e/\u000e\u001f^4H'7\u0007^uRp[5\f4\u0003,\bb\u0002y\u000e/\u000e\u001f^4H'7";
        objectArray[91] = ":\u0004Go)i-WMn\u00137=P\u0012zD`c\u0002M\u0016}20TLxn6;@";
        objectArray[92] = "n,,%(58-eb\u0017,\u0003hw1o;?e.6.";
        objectArray[93] = "\n~\u0016\u0003hQ\u000f}\u000e\u0001U\u000e\u001c:\u0010\u00029<K}O[mkJ:N\td\r\u0018zO\bU";
        objectArray[94] = ")S\u0002\u0017\u0002A\u007fRKP=O9O:\u000eQL8UP\u0003XH!+W\u0011\u0005T{@\u0001\u0010L\u0013D";
        objectArray[95] = ")yH>,\u007f|)\\D\u0235\u0004,0Z>f<.~\u001e?\u001c?j~Muzm*\u007fLD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004u1\u001f<nzl\"O'\u001cgg~Y6b~t.BD\u007fu(8S:ffx#!ygmk:E| >g@B5\"|d>[&rg\u0016#Pzdvh:C*\u007f\u0004u1\u001f<nzl\"O'\u001c9m)\\>x<*zPD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004}![zei\u007f%@'\u001c";
        objectArray[96] = "U_+zpX\t\u0012mrI@\tSw%%r[\u0012&yy%UBg(pA\u0004]~\"I";
        objectArray[97] = " \u000b%*u\u0003,\u0015#(\u0018Z&\u000e\u001a-{Y4\u0010& \"^uu&rrK)I++u\nL";
        objectArray[98] = "jHe\u001bv:<I,\\I!\u0007\f>\u000f14;\u0001g\bp";
        objectArray[99] = "s^6V\u0006ZvZ8\u0013}\u0381M\u000f!\u0004GK7\u0000~\u001f@";
        objectArray[100] = "\rz-\u0001RC\u001e~&\u0015hH\u000em!\u000f\u0004z\\+pQR-\f!+\u0015TWRu:Vh";
        objectArray[101] = "\u0000Y\u001df80\u0002\u000b\u0013dZ==\u000b\u001em\"*\u0001\u0006Gjc";
        objectArray[102] = "By<ercP$a~\u0000>Whmhl\f\u0003,718[\u0007odrz?\u0002(7~\u0000";
        objectArray[103] = "=\u0014\f{I}.Q\u0004at#=A\rw#sg\u0014Y#t,$M\u0002dIt6SU";
        objectArray[104] = "\u001d2C\u0005\\3\u001f|\u0007\u0004&nJ>X\u0018J\\\u0019{\tB\u0017\u000b\u001c>\u0006\u0013\u0017mN~\u0007\u0012&6I\"Y\u001dY4\u001b,[\u007f\u001c{\\8BG\u001e5\u001898";
        objectArray[105] = "\u0012d<\u0011x(\u0015e.J\u00000\b?%Ak4rd$Fx-Ni}A9HN;-TetCb*\u0015\u0000t\u00112?I<yH5~,`%H*.Mk&\ffG\u0011n(\u0013:8\u0013<&\u0011XzB`)\u0010'x\u0010n+r";
        objectArray[106] = "O5mi>gJ1c,E\u025cqdz;\u007fv\u000bk% x";
        objectArray[107] = "Xf_\u0001v6Ii[\u001b\t.YvT\u001fe\u001c\b7\fF\tvOcI\u0002ms\b0Ex";
        objectArray[108] = "l\u001f\u0019VZ<v\u0004\u0019Q#){\u0004\u0019KO\u001b)CE\u0013\u001cL/\u001b\u0016G\\./\u0001\u0010C#vf\u0003\u0003V\u001bt(G\u0002,";
        objectArray[109] = "p\u0010Yv^^cUQlc\u0000pEXz4P*\u0010\f/c\u0013 \u0017\u0000j\u001f\u0012qMA";
        objectArray[110] = "5et?\"%cd=x\u001d?X!/+e+d,v,$";
        objectArray[111] = "\u0001\u0007,&_F\u0012B$<b\u0018\u0001R-*5H[\u0007vvb\u0017\u0018^\"9_O\n@u";
        objectArray[112] = "YeE\u0012ZF\f5Qh\u038b=\u001ddJ\u000eW\u0007\u0018gR\f";
        objectArray[113] = "\u0012\u0000\u0005\u0014N\u0003\b\u001b\u0005\u00137\u0016\u0005\u001b\u0005\t[$R]T_\fs\u0003\u0006\u001fPN\u001e\u0001\u0002\u0004\r7";
        objectArray[114] = "?\ro\u0004l\u001dj]{~\u039bf9Wi\u0015#\u00049Mo\u0011";
        objectArray[115] = "FJ\u0018\u0016\u000f\u007f\u0014O\f\u0011j/NY\u0010\u0005=\u007f\u0014\u0005KWj(QX\u000b\fTzTL\f";
        objectArray[116] = "YcP\u0016S\u0012\u0005.\u0016\u001ej\n\u0005o\fI\u00068W.]\u0015So\u0002|]S\u0016W\fzP@j^\u0018/T\u0017\u0017\u0002Ui\\.";
        objectArray[117] = "V\u000fbo<\u001e\nB$g\u0005\u0006\n\u0003>0i4XBol=c\u000e\u00012(`]\\\u0004&/\u0005R\u0017Cfnx\u000eZ\u0005nW";
        objectArray[118] = ")e9(\"Hqw'\u007f]\u001b)p</\nLs `C>\u0004ve*='\u0017&~";
        objectArray[119] = "p0G\"d\u0014u4Ig\u001f\u0460NaPp%\u00054n\u000fk\"";
        objectArray[120] = "N\u0017DI\n|LEJKhrsEGB\u0010fOH\u001eEQ";
        objectArray[121] = "+\nB\u0016:))XL\u0014X&\u0016XA\u001d 3*U\u0018\u001aa";
        objectArray[122] = "*-]\u0013QS/9\u0005\u0004a\u01cfH7\u001d\u0015\u0010[u.\u0006S\u000b+#3\u001dV\u0018F!7\u0006\u000ba";
        objectArray[123] = "\u001fi:o\u0005\u000eG{$8zV\u0013m;c\u0016dG)a=D3\u001d`e|\bM\u0004s5gz";
        objectArray[124] = "\u0016{{;]!C+oA\u0576Z\u0010!}*\u00128\u0010;{.";
        objectArray[125] = "c\u001f2ce\u0019aQvb\u001fD4\u0013)~svb^u \"!d\u0014 deEaSsh\u001f\u001b)\u00143c'\u0019gP2\u0019";
        objectArray[126] = "r\u0010_a\u0004\u0007'@K\u001b\u052e|tJYpK\u001etP_t4";
        objectArray[127] = "\u0018\u0004g\tz7\u001aJ#\b\u0000jO\b|\u0014lX\u001dI&B0\u000f\u001e\u0017v\u000be3\u0013NqJ\u00005R\u000ff\t87\u001cKgs";
        objectArray[128] = "oB;Pt7:\u0012/*\tLi\u0018=A;.i\u0002;E";
        objectArray[129] = "i}VF'6m+DYZ\u0126\u0002qO^\"13}\t\u000fj\u000f2;TGd>>}\u0005\u000fZ";
        objectArray[130] = "\u000f\"\u0012\u0010y\u000e\u0010+KE\u0014\u0013\u0002G\u0010\u0013%\u000fSw\u0007@/\u000e";
        objectArray[131] = "\u001c>ol)0\u001elanK)F*jd/.S=\u000f0%/@2p2w!BP";
        objectArray[132] = "~a\u00051K'+1\u0011K\u047a\\ `\t+Fl3%\u00011";
        objectArray[133] = "\"?K\u0003\u0016;z-UTic.;J\u000f\u0005Qz\u007f\u0010QU\u0006 6\u0014\u0010\u001bx9%D\u000bi";
        objectArray[134] = "B\u0017#\f4{\u0017G7v\u01d0\u0000G^1\f~8E\u0010u\r\u0004;\u0001\u0010&GbiA\u0011'v8c\u0017V/J5:\u0010\u0017JJgj\u0005KvG>mD.v\u0015nx\u0018\u0012{Li9}\u0012)\u001c|eA\u001fp\u001b=\u0000AM \u000ea<L\u0014'O\u0004<\u001eD2\u001381GCsv9{\u0014S0\u0012<<G_JJgj\u0005KvG>mD.!\u0017~>\u0004C#\u0013ec}";
        Object[] objectArray2 = objectArray;
        objectArray[135] = ":J@j!V(\u0017\u001dqS\u000b/[\u0011g?9{\u001fK>on\u007f\\\u0018})\nz\u001bKqS";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Renderer3DImpl.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Renderer3DImpl.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Renderer3DImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Renderer3DImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Renderer3DImpl.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Renderer3DImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Renderer3DImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Renderer3DImpl.c(clazz3, string2, clazz2)) != null) {
                    Renderer3DImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Renderer3DImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Renderer3DImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Renderer3DImpl.f(3156306821726611L, 0L);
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
        Method method = Renderer3DImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Renderer3DImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Renderer3DImpl.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = Renderer3DImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Renderer3DImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Renderer3DImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Renderer3DImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Renderer3DImpl.f(3156306821726611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Renderer3DImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Renderer3DImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Renderer3DImpl.f(3156306821726611L, 0L);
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
            if (c == '\u00cd' || c == '\u00d3' || c == '\u00e5' || c == 'S') {
                field = Renderer3DImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Renderer3DImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Renderer3DImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Renderer3DImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Renderer3DImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Renderer3DImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

