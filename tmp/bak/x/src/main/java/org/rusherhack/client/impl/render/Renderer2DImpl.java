/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fStack
 *  org.joml.Matrix3x2fc
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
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
import net.minecraft.class_11228;
import net.minecraft.class_11231;
import net.minecraft.class_11233;
import net.minecraft.class_11234;
import net.minecraft.class_11235;
import net.minecraft.class_11236;
import net.minecraft.class_11237;
import net.minecraft.class_11238;
import net.minecraft.class_11239;
import net.minecraft.class_11246;
import net.minecraft.class_11659;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_11697;
import net.minecraft.class_11701;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4618;
import net.minecraft.class_776;
import net.minecraft.class_8030;
import net.minecraft.class_898;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$11;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.duck.ExtBufferBuilder;

public final class Renderer2DImpl
implements IRenderer2D {
    private final class_11684 field631;
    private IFontRenderer field464;
    private int string122;
    private final class_11228 field196;
    public static final Renderer2DImpl field276;
    private boolean field264;
    private boolean field225;
    private class_332 string50;
    private final class_11246 field335;
    private final class_11661 field115;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void end() {
        int n;
        CallSite callSite;
        Renderer2DImpl c_779829;
        long l;
        block21: {
            CallSite callSite2;
            Renderer2DImpl c_7798292;
            block23: {
                block24: {
                    int n2;
                    Renderer2DImpl c_7798293;
                    CallSite callSite3;
                    block19: {
                        l = b ^ 0x6F464EFB2F9FL;
                        callSite3 = Renderer2DImpl.c("\u00c5", (long)7227171068691830477L, (long)l);
                        c_779829 = this;
                        try {
                            try {
                                c_7798293 = c_779829;
                                if (callSite3 != null) break block19;
                                if (Renderer2DImpl.c("\u00f5", (Object)c_7798293, (long)7228899025520618296L, (long)l) == false) {
                                    throw new IllegalStateException((String)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.a("p", (int)23631, (long)(0x16F6EB24BBBA0248L ^ l)), (long)7226087531522638791L, (long)l)));
                                }
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                        }
                        c_7798293 = c_779829;
                    }
                    callSite = Renderer2DImpl.c("\u00a2", (Object)c_7798293, (long)7240642117569173732L, (long)l);
                    n = n2 = 3 ^ 3;
                    try {
                        try {
                            while (n < Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)7224818824493345923L, (long)l)) {
                                Renderer2DImpl.c("\u00f5", (Object)callSite, (long)7228060542737914453L, (long)l);
                                n = ++var0_2;
                                if (callSite3 == null) {
                                    continue;
                                }
                                break block21;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                    }
                    try {
                        try {
                            c_7798292 = c_779829;
                            if (callSite3 != null) break block23;
                            if (Renderer2DImpl.c("\u00a2", (Object)c_7798292, (long)7240763636807745015L, (long)l) == null) break block24;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                        }
                        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)7240763636807745015L, (long)l), (long)7226241356195574093L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
                    }
                }
                Renderer2DImpl c_7798294 = c_779829;
                c_7798292 = c_7798294;
                Renderer2DImpl.c("\u00ba", (Object)c_7798294, null, (long)7240763636807745015L, (long)l);
                callSite2 = Renderer2DImpl.c("\u00a2", (Object)c_7798294, (long)7240711996840048846L, (long)l);
                Renderer2DImpl.c("\u00ba", (Object)c_7798294, (boolean)(3 >> 2), (long)7225278967119640821L, (long)l);
                Renderer2DImpl.c("\u00ba", (Object)c_7798294, null, (long)7240642117569173732L, (long)l);
                Renderer2DImpl.c("\u00ba", (Object)c_7798294, (boolean)(5 >> 3), (long)7240711996840048846L, (long)l);
            }
            Renderer2DImpl.c("\u00ba", (Object)c_7798292, (int)(3 ^ 3), (long)7224818824493345923L, (long)l);
            n = callSite2;
        }
        if (n == 0) {
            return;
        }
        callSite = Renderer2DImpl.c("\u00c5", (long)7241307869634925217L, (long)l);
        try {
            if (callSite == null) {
                throw new IllegalStateException((String)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.a("p", (int)3628, (long)(0x771E1FA786B45029L ^ l)), (long)7224059463243318512L, (long)l)));
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7226428820024256417L, (long)l);
        }
        Renderer2DImpl c_7798295 = c_779829;
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_7798295, (long)7227943495015338842L, (long)l), (Object)callSite, (long)7239985650779786246L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_7798295, (long)7227943495015338842L, (long)l), (long)7226211377586427582L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_7798295, (long)7226134983380419291L, (long)l), (long)7241218258856431767L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_7798295, (long)7224155025953727881L, (long)l), (long)7229036563667124242L, (long)l);
    }

    @Override
    public void begin(class_332 object) {
        long l = b ^ 0x32F6360EF2F6L;
        Renderer2DImpl c_779829 = object2;
        Object object2 = object;
        object = c_779829;
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)object2, (Object)Renderer2DImpl.c("k", (long)-5105986052964434311L, (long)l), (long)-5102842862080603623L, (long)l);
    }

    @Override
    public void drawEllipse(double d, double d2, double d3, double d4, float f, int n, int n2) {
        long l = b ^ 0x2CF598CDB965L;
        float f2 = f;
        Renderer2DImpl c_779829 = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-972304629028631010L, (long)l), (long)-972233535876806913L, (long)l));
        float f3 = (float)(d - d3);
        float f4 = (float)(d2 - d4);
        float f5 = (float)d3 * 2.0f;
        float f6 = (float)d4 * 2.0f;
        Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)-971427378588292788L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)-956562206200380161L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-972304629028631010L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)f3, (double)f4, (double)f5, (double)f6, (long)-957244452757253359L, (long)l)), class_45882 -> {
            long l = b ^ 0x2A415BFFE892L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f3, (float)(f4 + f6), (long)-6680500592490391428L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)0.0f, (long)-6678995899752055749L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)f6, (long)-6669117073266231797L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-6681421345078808230L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-6681523141581023930L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-6680415468532872574L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)(f3 + f5), (float)(f4 + f6), (long)-6680500592490391428L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)0.0f, (long)-6678995899752055749L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)f6, (long)-6669117073266231797L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-6681421345078808230L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-6681523141581023930L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-6680415468532872574L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)(f3 + f5), (float)f4, (long)-6680500592490391428L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)f6, (long)-6678995899752055749L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)f6, (long)-6669117073266231797L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-6681421345078808230L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-6681523141581023930L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-6680415468532872574L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f3, (float)f4, (long)-6680500592490391428L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)f6, (long)-6678995899752055749L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f5, (float)f6, (long)-6669117073266231797L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-6681421345078808230L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-6681523141581023930L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-6680415468532872574L, (long)l);
        });
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-972304629028631010L, (long)l))), (long)-960961209102143123L, (long)l), (Object)c_511948, (long)-958043109348788228L, (long)l);
    }

    @Override
    public void drawGradientRectangle(double d, double d2, double d3, double d4, double d5, double d6, int n, int n2) {
        long l = b ^ 0x494A311D655L;
        int n3 = n;
        Renderer2DImpl c_779829 = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7083732895925558994L, (long)l), (long)-7083662343203509809L, (long)l));
        float f = (float)(d3 - d);
        float f2 = (float)(d4 - d2);
        Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)-7093214109926605615L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)-7094941976478307377L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7083732895925558994L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)d5, (double)d6, (long)-7095694592591479775L, (long)l)), class_45882 -> {
            long l = b ^ 0x610B9EBB032L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)d2), (long)-294365328966254372L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)0.0f, (long)-292971580816931857L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f, (float)f2, (long)-300996759081095509L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n3, (long)-295449444263490074L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-294341635925962206L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)(d2 + d6)), (long)-294365328966254372L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)((float)d6), (long)-292971580816931857L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f, (float)f2, (long)-300996759081095509L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n3, (long)-295449444263490074L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-294341635925962206L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d5)), (float)((float)(d2 + d6)), (long)-294365328966254372L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (float)((float)d6), (long)-292971580816931857L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f, (float)f2, (long)-300996759081095509L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n3, (long)-295449444263490074L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-294341635925962206L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d5)), (float)((float)d2), (long)-294365328966254372L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (float)0.0f, (long)-292971580816931857L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f, (float)f2, (long)-300996759081095509L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n3, (long)-295449444263490074L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-294341635925962206L, (long)l);
        });
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7083732895925558994L, (long)l))), (long)-7090404424508170659L, (long)l), (Object)c_511948, (long)-7096423147051853620L, (long)l);
    }

    @Override
    public void drawLine(double object, double object2, double d, double d2, float f, int n) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        Matrix3x2f matrix3x2f;
        Renderer2DImpl c_779829;
        long l;
        block4: {
            block5: {
                l = b ^ 0x4D44B9CED60BL;
                c_779829 = this;
                matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7066200977304149648L, (long)l), (long)-7066271574049674863L, (long)l));
                CallSite callSite = Renderer2DImpl.c("\u00c5", (long)-7072846275071266983L, (long)l);
                f10 = (float)object;
                f9 = (float)object2;
                f8 = (float)d;
                f7 = (float)d2;
                f6 = f8 - f10;
                f5 = f7 - f9;
                float f11 = f6;
                float f12 = f5;
                f3 = f4 = (float)Renderer2DImpl.c("\u00c5", (double)(f11 * f11 + f12 * f12), (long)-7068046967267143788L, (long)l);
                try {
                    try {
                        f2 = 1.0E-5f;
                        if (callSite != null) break block4;
                        if (!(f3 < f2)) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)-7071411471526846923L, (long)l);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)-7071411471526846923L, (long)l);
                }
            }
            f3 = f;
            f2 = 0.5f;
        }
        float f13 = f3 * f2;
        f5 = -f5 / f4 * f13;
        f6 = f6 / f4 * f13;
        f4 = f10 + f5;
        f13 = f9 + f6;
        f10 -= f5;
        f9 -= f6;
        float f14 = f8 + f5;
        float f15 = f7 + f6;
        f8 -= f5;
        f7 -= f6;
        reference var25_22 = Renderer2DImpl.c("\u00c5", (double)f, (long)-7067199863987592078L, (long)l) + 2.0;
        reference var27_23 = Renderer2DImpl.c("\u00c5", (double)object, (double)d, (long)-7074360138708993847L, (long)l) - var25_22;
        reference var29_24 = Renderer2DImpl.c("\u00c5", (double)object2, (double)d2, (long)-7074360138708993847L, (long)l) - var25_22;
        object = Renderer2DImpl.c("\u00c5", (double)(d - object), (long)-7067468392616661907L, (long)l) + var25_22 * 2.0;
        object2 = Renderer2DImpl.c("\u00c5", (double)(d2 - object2), (long)-7067468392616661907L, (long)l) + var25_22 * 2.0;
        Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)-7070971471936950281L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)-7072909756207223919L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7066200977304149648L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)var27_23, (double)var29_24, (double)object, (double)object2, (long)-7072535373129991041L, (long)l)), class_45882 -> {
            long l = b ^ 0x5D5EF6BA8ED0L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f4, (float)f13, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f14, (float)f15, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f8, (float)f7, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f10, (float)f9, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f8, (float)f7, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f4, (float)f13, (long)-4236066037466439457L, (long)l), (int)n, (long)-4235753643055287761L, (long)l);
        });
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-7066200977304149648L, (long)l))), (long)-7077517392480690685L, (long)l), (Object)c_511948, (long)-7072277115613063022L, (long)l);
    }

    private void field637(class_332 object, Matrix3x2fStack matrix3x2fStack, IFontRenderer iFontRenderer, boolean bl) {
        block11: {
            CallSite callSite;
            long l;
            block10: {
                Object object2;
                CallSite callSite2;
                block8: {
                    block9: {
                        l = b ^ 0x298328D53710L;
                        callSite2 = Renderer2DImpl.c("\u00c5", (long)8990125002535030338L, (long)l);
                        Renderer2DImpl c_779829 = object3;
                        Object object3 = object;
                        object = c_779829;
                        try {
                            try {
                                object2 = object;
                                if (callSite2 != null) break block8;
                                if (Renderer2DImpl.c("\u00f5", (Object)object2, (long)8997474728897475511L, (long)l) == false) break block9;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8990918219571068718L, (long)l);
                            }
                            throw new IllegalStateException((String)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.a("p", (int)25367, (long)(0x557F154B48BF259CL ^ l)), (long)8993201423626067071L, (long)l)));
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8990918219571068718L, (long)l);
                        }
                    }
                    Object object4 = object;
                    Renderer2DImpl.c("\u00ba", (Object)object4, (class_332)object3, (long)9004009991700430955L, (long)l);
                    Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)object4, (long)9004009991700430955L, (long)l))), (Object)matrix3x2fStack, (long)8992105729114584417L, (long)l);
                    Object object5 = object;
                    object2 = object5;
                    Object object6 = object;
                    Renderer2DImpl.c("\u00ba", (Object)object6, (boolean)(5 >> 2), (long)8992032819390341242L, (long)l);
                    Renderer2DImpl.c("\u00ba", (Object)object6, (boolean)bl, (long)9003658792312856641L, (long)l);
                    Renderer2DImpl.c("\u00ba", (Object)object5, (int)(3 & 4), (long)8992827213285241868L, (long)l);
                    Renderer2DImpl.c("\u00ba", (Object)object5, (IFontRenderer)iFontRenderer, (long)9003569695929116024L, (long)l);
                }
                try {
                    try {
                        callSite = Renderer2DImpl.c("\u00a2", (Object)object2, (long)9003569695929116024L, (long)l);
                        if (callSite2 != null) break block10;
                        if (callSite == null) break block11;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8990918219571068718L, (long)l);
                    }
                    callSite = Renderer2DImpl.c("\u00a2", (Object)object, (long)9003569695929116024L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8990918219571068718L, (long)l);
                }
            }
            Renderer2DImpl.c("\u00f5", (Object)callSite, (Object)object3, (long)9004501923589082795L, (long)l);
        }
    }

    public Renderer2DImpl() {
        Renderer2DImpl c_779829;
        long l = b ^ 0x2958A29283F2L;
        Renderer2DImpl c_7798292 = c_779829 = callSite;
        Renderer2DImpl c_7798293 = c_779829;
        Renderer2DImpl.c("\u00ba", (Object)c_7798293, (2 & 5) != 0, (long)-4023932257052011368L, (long)l);
        Renderer2DImpl.c("\u00ba", (Object)c_7798293, null, (long)-4028843999688592247L, (long)l);
        Renderer2DImpl.c("\u00ba", (Object)c_7798292, (3 ^ 3) != 0, (long)-4030322353439845213L, (long)l);
        Renderer2DImpl.c("\u00ba", (Object)c_7798292, null, (long)-4030411376750751334L, (long)l);
        Renderer2DImpl c_7798294 = c_779829;
        c_779829.field335 = new class_11246();
        Renderer2DImpl c_7798295 = c_779829;
        c_779829.field115 = new class_11661();
        Renderer2DImpl.c("\u00ba", (Object)c_779829, (int)(5 >> 3), (long)-4022013053971037970L, (long)l);
        CallSite callSite = Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4017342292733772507L, (long)l), (long)-4025128390224926877L, (long)l);
        CallSite callSite2 = Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4028986348177156664L, (long)l);
        Renderer2DImpl c_7798296 = c_779829;
        c_779829.field631 = new class_11684((class_11661)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-4024769573529030986L, (long)l)), (class_776)((Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4023606901168009642L, (long)l)), (class_4597.class_4598)((Object)callSite), (class_11697)((Object)callSite2), (class_4618)((Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4017342292733772507L, (long)l), (long)-4025991524473969761L, (long)l)), (class_4597.class_4598)((Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4017342292733772507L, (long)l), (long)-4024989194918230024L, (long)l)), (class_327)((Object)Renderer2DImpl.c("\u00a2", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4024158681825532532L, (long)l)));
        Renderer2DImpl c_7798297 = c_779829;
        Renderer2DImpl c_7798298 = c_779829;
        c_7798296.field196 = new class_11228((class_11246)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-4025624428490581639L, (long)l)), (class_4597.class_4598)((Object)callSite), (class_11659)((Object)Renderer2DImpl.c("\u00a2", (Object)c_7798298, (long)-4024769573529030986L, (long)l)), (class_11684)((Object)Renderer2DImpl.c("\u00a2", (Object)c_7798298, (long)-4022808866244097564L, (long)l)), (List<class_11239<?>>)((Object)Renderer2DImpl.c("\u00c5", (Object)new class_11235((class_4597.class_4598)((Object)callSite), (class_898)((Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-4028716597596460901L, (long)l), (long)-4029715233999111433L, (long)l))), (Object)new class_11238((class_4597.class_4598)((Object)callSite)), (Object)new class_11234((class_4597.class_4598)((Object)callSite)), (Object)new class_11233((class_4597.class_4598)((Object)callSite), (class_11701)((Object)callSite2)), (Object)new class_11237((class_4597.class_4598)((Object)callSite), (class_11701)((Object)callSite2)), (Object)new class_11236((class_4597.class_4598)((Object)callSite)), (long)-4023684058873020819L, (long)l)));
    }

    @Override
    public void drawRectangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        long l = b ^ 0x7BA837E21DD7L;
        float f2 = f;
        Renderer2DImpl c_779829 = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)6211582410692782764L, (long)l), (long)6211512397727326797L, (long)l));
        Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)6211783414144641487L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)6200274576513130573L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)6211582410692782764L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)d3, (double)d4, (long)6198492816950130595L, (long)l)), class_45882 -> {
            long l = b ^ 0x74F02F9AB51DL;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)(d2 + d4)), (long)-88586919915059725L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)0.0f, (long)-90021222702014028L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-72664617635255420L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-87384653929370411L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-87494002048792375L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-88599506455128307L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d3)), (float)((float)(d2 + d4)), (long)-88586919915059725L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)0.0f, (long)-90021222702014028L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-72664617635255420L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-87384653929370411L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-87494002048792375L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-88599506455128307L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d3)), (float)((float)d2), (long)-88586919915059725L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-90021222702014028L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-72664617635255420L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-87384653929370411L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-87494002048792375L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-88599506455128307L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)d2), (long)-88586919915059725L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)((float)d4), (long)-90021222702014028L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-72664617635255420L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-87384653929370411L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-87494002048792375L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-88599506455128307L, (long)l);
        });
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)6211582410692782764L, (long)l))), (long)6204743687766201823L, (long)l), (Object)c_511948, (long)6198658995070079822L, (long)l);
    }

    @Override
    public boolean isBuilding() {
        long l = b ^ 0x13FF5C8E82FL;
        return (boolean)Renderer2DImpl.c("\u00a2", (Object)this, (long)-6632334910881808571L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void popScissorBox() {
        long l = b ^ 0x3B18714B2926L;
        try {
            Renderer2DImpl c_779829 = this;
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)7116454846953250397L, (long)l), (long)7131008670767848684L, (long)l);
            Renderer2DImpl.c("\u00ba", (Object)c_779829, (int)(Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)7132261651650914874L, (long)l) - (2 ^ 3)), (long)7132261651650914874L, (long)l);
            if (Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)7132261651650914874L, (long)l) < 0) {
                throw new IllegalStateException((String)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.a("p", (int)31449, (long)(0x335033D90984A266L ^ l)), (long)7129598488999445886L, (long)l)));
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)7129262975071871256L, (long)l);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void drawGraphicRectangle(IGraphic iGraphic, double d, double d2, double d3, double d4, float f, double d5) {
        Object object;
        Object object2;
        Renderer2DImpl c_779829;
        long l;
        block19: {
            double d6;
            CallSite callSite;
            block18: {
                block17: {
                    l = b ^ 0x16C7FB9142FEL;
                    callSite = Renderer2DImpl.c("\u00c5", (long)661299387551529900L, (long)l);
                    c_779829 = object;
                    try {
                        try {
                            try {
                                if (iGraphic == null) return;
                                double d7 = d3 - 0.0;
                                d6 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                if (callSite != null) break block17;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
                            }
                            if (d6 == false) return;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
                        }
                        double d8 = d4 - 0.0;
                        d6 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
                    }
                }
                try {
                    try {
                        if (callSite != null) break block18;
                        if (d6 == false) return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
                    }
                    float f2 = f - 0.0f;
                    d6 = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
                }
            }
            if (d6 <= 0) {
                return;
            }
            object2 = object = Renderer2DImpl.c("\u00c5", (Object)iGraphic, (long)661439483012378664L, (long)l);
            try {
                if (callSite != null) break block19;
                if (object2 == null) return;
            }
            catch (IllegalStateException illegalStateException) {
                throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
            }
            object2 = object;
        }
        try {
            if (Renderer2DImpl.c("\u00f5", (Object)object2, (long)657713216016270089L, (long)l) == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)659802878073539264L, (long)l);
        }
        CallSite callSite = Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)656153381433846167L, (long)l), (long)661329631329617728L, (long)l), (Object)Renderer2DImpl.c("\u00f5", (Object)object, (long)657713216016270089L, (long)l), (long)658020645662222541L, (long)l);
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)655999582472975749L, (long)l), (long)656070833395711332L, (long)l));
        IGraphic iGraphic2 = iGraphic;
        float f3 = (float)Renderer2DImpl.c("\u00f5", (Object)iGraphic2, (long)658536504843373587L, (long)l) / (float)Renderer2DImpl.c("\u00f5", (Object)object, (long)662906981060937298L, (long)l);
        float f4 = (float)Renderer2DImpl.c("\u00f5", (Object)iGraphic2, (long)661111343063221844L, (long)l) / (float)Renderer2DImpl.c("\u00f5", (Object)object, (long)659367497184322653L, (long)l);
        float f5 = (float)(Renderer2DImpl.c("\u00f5", (Object)iGraphic2, (long)658536504843373587L, (long)l) + Renderer2DImpl.c("\u00f5", (Object)iGraphic, (long)659732481642278492L, (long)l)) / (float)Renderer2DImpl.c("\u00f5", (Object)object, (long)662906981060937298L, (long)l);
        float f6 = (float)(Renderer2DImpl.c("\u00f5", (Object)iGraphic2, (long)661111343063221844L, (long)l) + Renderer2DImpl.c("\u00f5", (Object)iGraphic, (long)657893253044562692L, (long)l)) / (float)Renderer2DImpl.c("\u00f5", (Object)object, (long)659367497184322653L, (long)l);
        CallSite callSite2 = Renderer2DImpl.c("\u00c5", (float)f, (long)661739838891416057L, (long)l);
        if (d5 <= 0.0) {
            object = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)659114160820305279L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.c("\u00f5", (Object)callSite, (long)659931525084496402L, (long)l), (Object)Renderer2DImpl.c("\u00f5", (Object)callSite, (long)655443190322830244L, (long)l), (long)661038296458175436L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)655999582472975749L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)d3, (double)d4, (long)660926401857988746L, (long)l)), arg_0 -> Renderer2DImpl.lambda$drawGraphicRectangle$6(matrix3x2f, d, d2, f3, f4, (int)callSite2, d4, f6, d3, f5, arg_0));
            Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)655999582472975749L, (long)l))), (long)662804220588952310L, (long)l), (Object)object, (long)661856437351074919L, (long)l);
            return;
        }
        object = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)657867016361153581L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (Object)Renderer2DImpl.c("\u00f5", (Object)callSite, (long)659931525084496402L, (long)l), (Object)Renderer2DImpl.c("\u00f5", (Object)callSite, (long)655443190322830244L, (long)l), (long)661038296458175436L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)655999582472975749L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)d3, (double)d4, (long)660926401857988746L, (long)l)), arg_0 -> Renderer2DImpl.lambda$drawGraphicRectangle$7(matrix3x2f, d, d2, f3, f4, d3, d4, d5, (int)callSite2, f6, f5, arg_0));
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)655999582472975749L, (long)l))), (long)662804220588952310L, (long)l), (Object)object, (long)661856437351074919L, (long)l);
    }

    private class_8030 field458(double d, double d2, double d3, double d4) {
        CallSite callSite;
        block4: {
            CallSite callSite2;
            block5: {
                long l = b ^ 0x2C5C8730B0E9L;
                Renderer2DImpl c_779829 = this;
                CallSite callSite3 = Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-356436662366320750L, (long)l))), (long)-346266090906748807L, (long)l), (long)-357283887784206362L, (long)l);
                CallSite callSite4 = Renderer2DImpl.c("\u00c5", (double)d, (long)-343057916198485114L, (long)l);
                CallSite callSite5 = Renderer2DImpl.c("\u00c5", (long)-343871362033464901L, (long)l);
                CallSite callSite6 = Renderer2DImpl.c("\u00c5", (double)d2, (long)-343057916198485114L, (long)l);
                CallSite callSite7 = Renderer2DImpl.c("\u00c5", (double)(d + d3), (long)-357512209572016570L, (long)l);
                CallSite callSite8 = Renderer2DImpl.c("\u00c5", (double)(d2 + d4), (long)-357512209572016570L, (long)l);
                CallSite callSite9 = callSite4;
                callSite2 = Renderer2DImpl.c("\u00f5", (Object)new class_8030((int)callSite9, (int)callSite6, (int)(callSite7 - callSite9), (int)(callSite8 - callSite6)), (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-356436662366320750L, (long)l), (long)-356366660473827469L, (long)l), (long)-344058590510776114L, (long)l);
                try {
                    try {
                        callSite = callSite3;
                        if (callSite5 != null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)-342504865500792617L, (long)l);
                    }
                    return Renderer2DImpl.c("\u00f5", (Object)callSite3, (Object)callSite2, (long)-356177433881644574L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)-342504865500792617L, (long)l);
                }
            }
            callSite = callSite2;
        }
        return callSite;
    }

    @Override
    public void begin(class_332 class_3322, IFontRenderer iScissorable) {
        long l = b ^ 0x59C1EDEBBDB8L;
        Renderer2DImpl c_779829 = iScissorable2;
        IScissorable iScissorable2 = iScissorable;
        iScissorable = c_779829;
        class_332 class_3323 = class_3322;
        Renderer2DImpl.c("\u00f5", (Object)iScissorable, (Object)class_3323, (Object)Renderer2DImpl.c("\u00f5", (Object)class_3323, (long)-694508768193330654L, (long)l), (Object)iScissorable2, (2 & 5) != 0, (long)-689773695765839156L, (long)l);
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
        long l = b ^ 0x1AC51B63D88L;
        Renderer2DImpl c_779829 = this;
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)8533339767880567539L, (long)l), (int)Renderer2DImpl.c("\u00c5", (double)d, (long)8528721843419090663L, (long)l), (int)Renderer2DImpl.c("\u00c5", (double)d2, (long)8528721843419090663L, (long)l), (int)Renderer2DImpl.c("\u00c5", (double)(d + d3), (long)8532335004487697191L, (long)l), (int)Renderer2DImpl.c("\u00c5", (double)(d2 + d4), (long)8532335004487697191L, (long)l), (long)8525701264840598722L, (long)l);
        Renderer2DImpl.c("\u00ba", (Object)c_779829, (int)(Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)8526678155542806164L, (long)l) + (3 & 5)), (long)8526678155542806164L, (long)l);
    }

    @Override
    public void queue(Runnable object) {
        Renderer2DImpl c_779829 = object2;
        Object object2 = object;
        object = c_779829;
    }

    @Override
    public void drawTriangle(double d, double d2, double d3, double d4, float f, int n, int n2) {
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = b ^ 0x21B6E6613383L;
                    Renderer2DImpl c_779829 = this;
                    Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)8676082788793533688L, (long)l), (long)8676153360845098009L, (long)l));
                    d4 = (double)Renderer2DImpl.c("\u00c5", (double)d4, (long)8675141423084885653L, (long)l);
                    double d5 = d3 / 2.0 * Renderer2DImpl.c("\u00c5", (double)3.0, (long)8674263051012942364L, (long)l) * 2.0 / 3.0;
                    float f2 = (float)(d + d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966), (long)8674636527294389479L, (long)l));
                    float f3 = (float)(d2 - d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966), (long)8673001551155745649L, (long)l));
                    float f4 = (float)(d + d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966 + 2.0943951023931953), (long)8674636527294389479L, (long)l));
                    float f5 = (float)(d2 - d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966 + 2.0943951023931953), (long)8673001551155745649L, (long)l));
                    float f6 = (float)(d + d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966 + 4.1887902047863905), (long)8674636527294389479L, (long)l));
                    float f7 = (float)(d2 - d5 * Renderer2DImpl.c("\u00c5", (double)(d4 + 1.5707963267948966 + 4.1887902047863905), (long)8673001551155745649L, (long)l));
                    d = (double)Renderer2DImpl.c("\u00c5", (float)f2, (float)Renderer2DImpl.c("\u00c5", (float)f4, (float)f6, (long)8671559664184266897L, (long)l), (long)8671559664184266897L, (long)l);
                    d2 = (double)Renderer2DImpl.c("\u00c5", (float)f3, (float)Renderer2DImpl.c("\u00c5", (float)f5, (float)f7, (long)8671559664184266897L, (long)l), (long)8671559664184266897L, (long)l);
                    d4 = (double)Renderer2DImpl.c("\u00c5", (float)f2, (float)Renderer2DImpl.c("\u00c5", (float)f4, (float)f6, (long)8671922760120419688L, (long)l), (long)8671922760120419688L, (long)l);
                    d5 = (double)Renderer2DImpl.c("\u00c5", (float)f3, (float)Renderer2DImpl.c("\u00c5", (float)f5, (float)f7, (long)8671922760120419688L, (long)l), (long)8671922760120419688L, (long)l);
                    Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)8671100144355058009L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)8673817427880988185L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)8676082788793533688L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)(d4 -= d), (double)(d5 -= d2), (long)8669748684652304887L, (long)l)), class_45882 -> {
                        long l = b ^ 0x1FDA765FB0A8L;
                        Matrix3x2f matrix3x2f = matrix3x2f;
                        matrix3x2f = class_45882;
                        class_45882 = matrix3x2f;
                        matrix3x2f = (ExtBufferBuilder)matrix3x2f;
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f2, (float)f3, (long)-328712744155840442L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)1.0f, (float)0.0f, (long)-327279503168723967L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d3), (long)-339814238646604239L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)(f * (float)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-338569198101341247L, (long)l), (long)-339246553571997854L, (long)l), (long)-326181682731982967L, (long)l)), (long)-325130859894199968L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-325310849765700228L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-328674684164730184L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f4, (float)f5, (long)-328712744155840442L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)1.0f, (long)-327279503168723967L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d3), (long)-339814238646604239L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)(f * (float)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-338569198101341247L, (long)l), (long)-339246553571997854L, (long)l), (long)-326181682731982967L, (long)l)), (long)-325130859894199968L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-325310849765700228L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-328674684164730184L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)f6, (float)f7, (long)-328712744155840442L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)0.0f, (long)-327279503168723967L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d3), (long)-339814238646604239L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)(f * (float)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-338569198101341247L, (long)l), (long)-339246553571997854L, (long)l), (long)-326181682731982967L, (long)l)), (long)-325130859894199968L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-325310849765700228L, (long)l);
                        Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-328674684164730184L, (long)l);
                    });
                    CallSite callSite = Renderer2DImpl.c("\u00c5", (long)8669533989977017041L, (long)l);
                    Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)8676082788793533688L, (long)l))), (long)8669420058543782795L, (long)l), (Object)c_511948, (long)8670086366738890010L, (long)l);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            if (callSite2 == null) break block4;
                            if (Renderer2DImpl.c("\u00c5", (long)8673713540156678902L, (long)l) == false) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8670872159044434877L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Renderer2DImpl.c("\u00c5", (Object)illegalStateException, (long)8670872159044434877L, (long)l);
                    }
                }
                bl = true;
            }
            Renderer2DImpl.c("\u00c5", (boolean)bl, (long)8673299990998890662L, (long)l);
        }
    }

    private static /* synthetic */ void lambda$drawGraphicRectangle$6(Matrix3x2f object, double d, double d2, float f, float f2, int n, double d3, float f3, double d4, float f4, class_4588 class_45882) {
        long l = b ^ 0x324C9A5EBB3CL;
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)d), (float)((float)d2), (long)-1091534174791969485L, (long)l), (float)f, (float)f2, (long)-1085619546488348991L, (long)l), (int)n, (long)-1091001878051076157L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)d), (float)((float)(d2 + d3)), (long)-1091534174791969485L, (long)l), (float)f, (float)f3, (long)-1085619546488348991L, (long)l), (int)n, (long)-1091001878051076157L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)(d + d4)), (float)((float)(d2 + d3)), (long)-1091534174791969485L, (long)l), (float)f4, (float)f3, (long)-1085619546488348991L, (long)l), (int)n, (long)-1091001878051076157L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)(d + d4)), (float)((float)d2), (long)-1091534174791969485L, (long)l), (float)f4, (float)f2, (long)-1085619546488348991L, (long)l), (int)n, (long)-1091001878051076157L, (long)l);
    }

    private static /* synthetic */ void lambda$drawGraphicRectangle$7(Matrix3x2f object, double d, double d2, float f, float f2, double d3, double d4, double d5, int n, float f3, float f4, class_4588 class_45882) {
        long l = b ^ 0x514CD7825660L;
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)d), (float)((float)d2), (long)2141570571416069774L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)f, (float)f2, (long)2142881711850078921L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)0.0f, (float)0.0f, (long)2142992942576870845L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)((float)d4), (long)2125965478353733881L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d5), (long)2126273706059651454L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (int)n, (long)2140350118967077812L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)d), (float)((float)(d2 + d4)), (long)2141570571416069774L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)f, (float)f3, (long)2142881711850078921L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)0.0f, (float)((float)d4), (long)2142992942576870845L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)((float)d4), (long)2125965478353733881L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d5), (long)2126273706059651454L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (int)n, (long)2140350118967077812L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)(d + d3)), (float)((float)(d2 + d4)), (long)2141570571416069774L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)f4, (float)f3, (long)2142881711850078921L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)((float)d4), (long)2142992942576870845L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)((float)d4), (long)2125965478353733881L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d5), (long)2126273706059651454L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (int)n, (long)2140350118967077812L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)class_45882, (float)((float)(d + d3)), (float)((float)d2), (long)2141570571416069774L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)f4, (float)f2, (long)2142881711850078921L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)0.0f, (long)2142992942576870845L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d3), (float)((float)d4), (long)2125965478353733881L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (float)((float)d5), (long)2126273706059651454L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)object, (int)n, (long)2140350118967077812L, (long)l);
    }

    @Override
    public void begin(Matrix3x2fStack matrix3x2fStack, IFontRenderer iFontRenderer) {
        long l = b ^ 0x140E4E1EC0BL;
        Renderer2DImpl c_779829 = this;
        int n = (int)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)Renderer2DImpl.c("k", (long)-6346073796688378014L, (long)l), (long)-6354121982490353995L, (long)l), (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-6346073796688378014L, (long)l), (long)-6347296373025629247L, (long)l), (long)-6345772321567034116L, (long)l);
        int n2 = (int)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)Renderer2DImpl.c("k", (long)-6346073796688378014L, (long)l), (long)-6354121982490353995L, (long)l), (Object)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("k", (long)-6346073796688378014L, (long)l), (long)-6347296373025629247L, (long)l), (long)-6352615754332733436L, (long)l);
        Renderer2DImpl.c("\u00f5", (Object)c_779829, (Object)new class_332((class_310)((Object)Renderer2DImpl.c("k", (long)-6346073796688378014L, (long)l)), (class_11246)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)-6351425737368766848L, (long)l)), n, n2), (Object)matrix3x2fStack, (Object)iFontRenderer, (3 & 5) != 0, (long)-6350577970843593857L, (long)l);
    }

    @Override
    public void flushQueue() {
    }

    @Override
    public void drawRoundedRectangle(double d, double d2, double d3, double d4, double d5, float f, int n, int n2) {
        long l = b ^ 0x1C7E2AC04AC5L;
        float f2 = f;
        Renderer2DImpl c_779829 = this;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)81520664733433278L, (long)l), (long)81590685150131551L, (long)l));
        Render$11 c_511948 = new Render$11((RenderPipeline)((Object)Renderer2DImpl.c("k", (long)82556897709964517L, (long)l)), (class_11231)((Object)Renderer2DImpl.c("\u00c5", (long)79282718614042463L, (long)l)), (class_332)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)81520664733433278L, (long)l)), (class_8030)((Object)Renderer2DImpl.c("\u00f5", (Object)c_779829, (double)d, (double)d2, (double)d3, (double)d4, (long)78566386594291889L, (long)l)), class_45882 -> {
            long l = b ^ 0x3E3922FAA4A3L;
            Matrix3x2f matrix3x2f = matrix3x2f;
            matrix3x2f = class_45882;
            class_45882 = matrix3x2f;
            matrix3x2f = (ExtBufferBuilder)matrix3x2f;
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)(d2 + d4)), (long)-1190344055425887155L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)0.0f, (long)-1189402313446805494L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-1205947500423513542L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (long)-1206571219297981507L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-1191264946292769429L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-1191375402790577801L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-1190232336762435917L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d3)), (float)((float)(d2 + d4)), (long)-1190344055425887155L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)0.0f, (long)-1189402313446805494L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-1205947500423513542L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (long)-1206571219297981507L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-1191264946292769429L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-1191375402790577801L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-1190232336762435917L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)(d + d3)), (float)((float)d2), (long)-1190344055425887155L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-1189402313446805494L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-1205947500423513542L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (long)-1206571219297981507L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-1191264946292769429L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-1191375402790577801L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-1190232336762435917L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (Object)class_45882, (float)((float)d), (float)((float)d2), (long)-1190344055425887155L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)0.0f, (float)((float)d4), (long)-1189402313446805494L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d3), (float)((float)d4), (long)-1205947500423513542L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)((float)d5), (long)-1206571219297981507L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (float)f2, (long)-1191264946292769429L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n, (long)-1191375402790577801L, (long)l);
            Renderer2DImpl.c("\u00f5", (Object)matrix3x2f, (int)n2, (long)-1190232336762435917L, (long)l);
        });
        Renderer2DImpl.c("\u00f5", (Object)Renderer2DImpl.c("\u00f5", (Object)((IMixinGuiGraphics)((Object)Renderer2DImpl.c("\u00a2", (Object)c_779829, (long)81520664733433278L, (long)l))), (long)74813333546762957L, (long)l), (Object)c_511948, (long)77801810031330396L, (long)l);
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x41572C79BA44L;
        return Renderer2DImpl.c("\u00a2", (Object)this, (long)-1033731989699614676L, (long)l);
    }

    @Override
    public void begin(Matrix3x2fStack object) {
        long l = b ^ 0x33AAB06B612CL;
        Renderer2DImpl c_779829 = c_7798292;
        Renderer2DImpl c_7798292 = object;
        object = c_779829;
        Renderer2DImpl.c("\u00f5", (Object)object, (Object)c_7798292, (Object)Renderer2DImpl.c("k", (long)3096758970280390051L, (long)l), (long)3094094342882658849L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A59;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/Renderer2DImpl", exception);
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
            Renderer2DImpl.d[n2] = Renderer2DImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Renderer2DImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/Renderer2DImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 30;
            case 1 -> 15;
            case 2 -> 47;
            case 3 -> 39;
            case 4 -> 23;
            case 5 -> 60;
            case 6 -> 28;
            case 7 -> 9;
            case 8 -> 63;
            case 9 -> 40;
            case 10 -> 2;
            case 11 -> 29;
            case 12 -> 32;
            case 13 -> 62;
            case 14 -> 35;
            case 15 -> 17;
            case 16 -> 12;
            case 17 -> 41;
            case 18 -> 22;
            case 19 -> 14;
            case 20 -> 3;
            case 21 -> 26;
            case 22 -> 18;
            case 23 -> 45;
            case 24 -> 49;
            case 25 -> 27;
            case 26 -> 34;
            case 27 -> 51;
            case 28 -> 57;
            case 29 -> 13;
            case 30 -> 59;
            case 31 -> 1;
            case 32 -> 50;
            case 33 -> 6;
            case 34 -> 25;
            case 35 -> 5;
            case 36 -> 7;
            case 37 -> 0;
            case 38 -> 33;
            case 39 -> 58;
            case 40 -> 56;
            case 41 -> 8;
            case 42 -> 4;
            case 43 -> 11;
            case 44 -> 48;
            case 45 -> 53;
            case 46 -> 54;
            case 47 -> 21;
            case 48 -> 19;
            case 49 -> 37;
            case 50 -> 55;
            case 51 -> 43;
            case 52 -> 16;
            case 53 -> 38;
            case 54 -> 24;
            case 55 -> 10;
            case 56 -> 31;
            case 57 -> 46;
            case 58 -> 36;
            case 59 -> 61;
            case 60 -> 44;
            case 61 -> 52;
            case 62 -> 20;
            default -> 42;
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
        Renderer2DImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u0010+U\u0001\u001b\u0012\u0010+B]\u0017\u001d\n`BC\u0017\b\r\u0011\u0015\u001aNC";
        objectArray[1] = Integer.TYPE;
        Renderer2DImpl.i[1] = "java/lang/Integer";
        objectArray[2] = "\u0003\u001b'r\u001b\u0004\u0001\u0005n\u0011\u0010\u001f\u001e\u00008o\tY\n\n";
        objectArray[3] = Float.TYPE;
        Renderer2DImpl.i[3] = "java/lang/Float";
        objectArray[4] = "4\u001bkD\u0005#(\u0001i\u0018\u001f78\u0002\"\t\u001b?>\u0007xD\u0016&2Gm\t\u00143(\u001ac\u0018\u0004x)\fb\u000e\u0012$u A\u0003\u000f?5.y\u00030$:\u0019d\u0003\u0014%";
        objectArray[5] = "\u0010aDs/\u0011\u0010aS/#\u001e\n*S1#\u000b\r[\u0001lpLH";
        objectArray[6] = "8\u001d\u000f3\u0011\u00153\u0012\u001e|r\u0018&\u0014";
        objectArray[7] = Double.TYPE;
        Renderer2DImpl.i[7] = "java/lang/Double";
        objectArray[8] = "rm]n\u0018!nw_2\u00025~t\u0014#\u0006=xqNn\u00039ms\u00142\u000f:yzHn\u0440";
        objectArray[9] = "\u0011=$c}\u0005\u0011=3?q\n\u000bv3!q\u001f\f\u0007h}#\\";
        objectArray[10] = "05dA8t05s\u001d4{*~s\u00034n-\u000f!^g.o";
        objectArray[11] = "\f4SQ\n{\f4D\r\u0006t\u0016\u007fD\u0013\u0006a\u0011\u000e\u0016NU&V";
        objectArray[12] = Void.TYPE;
        Renderer2DImpl.i[12] = "java/lang/Void";
        objectArray[13] = "C\u001b\u0017Ww\u007fH\u0014\u0006\u0018\u0010\u007fE\u001f\u0006W5@]\u001b\u0015S\u001ckJ\u001f\u0011B0|G";
        objectArray[14] = ";0\u0006im''*\u00045w37)O$s;1,\u0015iv?$.O5z<0'\u0013i\u0380";
        objectArray[15] = "bE\r|2\u000b\u0017e\u0006s#Dj}\u0015t*\r\u0002";
        objectArray[16] = "lP!SB9lP6\u000fN6v\u001b6\u0011N#qjfN\u001d";
        objectArray[17] = "\u0013={Q+\u0019\u0011#22 \u0002\u000e&dL9D\u001a\u001ch\u001e\"\u001d";
        objectArray[18] = "\f0\n\u001e\u000f^\u0010*\bB\u0015J\u0000)CS\u0011B\u0006,\u0019\u001e\u0014F\u0013.CB\u0018E\u0007'\u001f\u001e-B\u0013'\u0001Y\u0013N.#\u0003Q\u001aN\u0011";
        objectArray[19] = "\u0004(\f!?6\r&\u000fh|;\u000b&\u001bja=I7\b\u007f75\u000e)\u0004!\u0000<\t#\u0004}\u00020\u0017\"\rf<<";
        objectArray[20] = "itFu`\u0014unD)z\u0000em\u000f6{\u0019oh\u000f?g\u0002m(d#f#s`G>`#soM?w\u0013";
        objectArray[21] = "4[Ku1\u0000(AI)+\u00148B\u00028/\u001c>GXu\u0258";
        objectArray[22] = "7K1\u0001\u000bV7K&]\u0007Y-\u0000&C\u0007L*q|\u0017R\u0007";
        objectArray[23] = "%0\u001boWr%0\f3[}?{\f-[h8\n^q\f+";
        objectArray[24] = "\u007fR3E'`\u007fR$\u0019+oe\u0019$\u0007+zbhuR|9";
        objectArray[25] = ")\u0015\u0010^k\u0002)\u0015\u0007\u0002g\r3^\u0007\u001cg\u00184/U@2_";
        objectArray[26] = "\u0006eZ{2F\u001a\u007fX'(R\n|\u00136,Z\fyI{!C\u00009O0.W\fe\u001322R\u0019\u007fT6nz.e\\%(Z\n";
        objectArray[27] = "\u0015y\f/VA\u001cw\u000ff\u0015L\u001aw\u001bd\bJXb\u0004yO[\u0004s\u0012/|^\u0003B\u0004yO[\u0004s7h^Y";
        objectArray[28] = "b\u00170\u0013n&b\u0017'Ob)x\\'Qb<\u007f-u\u000f2|;";
        objectArray[29] = "RI$\u000b:{RI3W6tH\u00023I6aOsa\u0015`+\u0005";
        objectArray[30] = "Xq6\u001b=^Xq!G1QB:!Y1DEKq\u0004`";
        objectArray[31] = "\u001b\u0004~Oh\u0010\u0007\u001e|\u0013r\u0004\u0017\u001d7\u0002v\f\u0011\u0018mOs\b\u0004\u001a7\u0013\u007f\u000b\u0010\u0013kO\u0539";
        objectArray[32] = "[K\u0011SO<GQ\u0013\u000fU(WRX\u001eQ QW\u0002ST$DUX\u000fX'P\\\u0004S\u0243";
        objectArray[33] = "K&QvSJW<S*I^G?\u0018;MVA:Bv@OMzq4N]E8E";
        objectArray[34] = "\u0018uF\u001c\b\u001a\u0004oD@\u0012\u000e\u0014l\u000fQ\u0016\u0006\u0012iU\u001c\u001b\u001f\u001e)SW\u0014\u000b\u0012u\u000fT\u0015\u0001\u0003)ht\u0015\u0001\u0003UD\\\u001e\n\u0005bS";
        objectArray[35] = Boolean.TYPE;
        Renderer2DImpl.i[35] = "java/lang/Boolean";
        objectArray[36] = "~re\u0007Q\"~rr[]-d9rE]8cH \u0018\u000ey(";
        objectArray[37] = "\nU<A(I\nU+\u001d$F\u0010\u001e+\u0003$S\u0017oy^s\u0018P";
        objectArray[38] = "i\u0019Wj>``\u0017T#}mf\u0017@!`k$\u0005C7'jg\u0005\u0014\u00166an\u0013H\u0017*|~\u0013W";
        objectArray[39] = "0zyW<h9tz\u001e\u007fe?tn\u001cbc}wa\u001f7b!f:>!r\u0011`r\u001f4u\u0000y}\u001a4";
        objectArray[40] = "M@Gz\u001a4QZE&\u0000 AY\u000e7\u0004(G\\Tz\t1K\u001cU \u0001-Q\u001cO6\u0002$AFSz8-CKE&%$QAA3\r";
        objectArray[41] = "\u000f\u000f\u000f\u00006<\u0004\u0000\u001eOK$\u0017\u0007\u0017\u0006";
        objectArray[42] = "hKp\u007fOhhKg#Cgr\u0000g=Cruq5`\u001477";
        objectArray[43] = "[c;)Z@Gy9u@TWzrdD\\Q\u007f()\u03ec";
        objectArray[44] = "eRU^GMeRB\u0002KB\u007f\u0019B\u001cKWxh\u0010@\u001e\u0015";
        objectArray[45] = "2 ns\u0006\u00122 y/\n\u001d(ky1\n\b/\u001a)hXI";
        objectArray[46] = "u;1\u001f~pu;&Cr\u007fop&]rjh\u0001v\u0002!=x2$B`F#lt\u0005";
        objectArray[47] = "WR\u0017\u001et\\WR\u0000BxSM\u0019\u0000\\xFJhW\u0005 \f";
        objectArray[48] = "0(=q\u0011\u0000. '>s\u001c)=";
        objectArray[49] = "S \u001c83{X/\rwRuS$\t-";
        objectArray[50] = "Wm\u001c;\\<Wm\u000bgP3M&\u000byP&JW_\"\u0007";
        objectArray[51] = "\u0012`w\u0017f7\u0012``Kj8\b+`Uj-\u000fZ;\u00003";
        objectArray[52] = "q\u001a~aa\u000eq\u001ai=m\u0001kQi#m\u0014l ;~:^(";
        objectArray[53] = "3$rs{)3$e/w&)oe1w3.\u001e2k'x";
        objectArray[54] = "GL9j&tGL.6*{]\u0007.(*nZvyqr*\rJ!%8nv\u001dx}s";
        objectArray[55] = "ua\u0003Qi\u000bua\u0014\re\u0004o*\u0014\u0013e\u0011h[DM3";
        objectArray[56] = "\u0010\u00113?S\u0013\f\u000b1cI\u0007\u001c\bzrN\u0014\u001aM'tU\u0012\u0016\r3?r\u0003\u000b\u0017=\u007fF";
        objectArray[57] = "FKlz&qFK{&*~\\\u0000{8*k[q+ey";
        objectArray[58] = "xJ\u0015\u0001\u001d6dP\u0017]\u0007\"tS\\L\u0003*rV\u0006\u0001\u0006.gT\\]\n-s]\u0000\u0001\u011e";
        objectArray[59] = "j]C*FR?DD6\u007f]=Sa;\u001eh=IB+\u0005i,FR+\u007f\t4ML<\u0001\u000e?KOF";
        objectArray[60] = "wDy:\u0011uvR#=\u007f\u0547\u001a\u001a\u007f0\u0000pjAy.\u001aO";
        objectArray[61] = "wM\tNG\f6\f\nKyQ29IT\u001d\\(\u0015[5\u001eS/\rR[\bN.C4";
        objectArray[62] = "m?\ntWou=\f,j`dy\u0013,\u0006R3?BwR\u0005vzHp\u000ew9c\u000e-j";
        objectArray[63] = "\u0002\u0018\"'HY\u000b\u0015})8Z\u0016U~$ThD\u0015.z\u0007?KSf|\u0002GK\u0014# 8";
        objectArray[64] = "s:AZ\u0002\u00132{B_<\u041aM9\u001e\u001cLT-|\u001c]@/pfAQGO5d\u0000]<\u0012/9\fZ\\W-x\u0000!\u0001Mpt\u0007ADO1x|\u001f]\u0015$|\u0013\u0010UN(\u0004";
        objectArray[65] = ":`&HP*g2b\\;#huxCW\u0011:1)\u001c\u0003Fdy}NQ;jl\u007fG;$hy~^\n887%$\u0004/;esHY}\u007fq\u0018";
        objectArray[66] = ";8x\u0018 d>af\n\u001b:7$F3u;!5kt\"9='(\u0004y?#=\u0017";
        objectArray[67] = "_`+nTj\u0010ym30}Mcp2\\O\u001a$(m\u000b\u0018\u0019&/hHeC |6\n\u0018";
        objectArray[68] = "tcn,JXzp\u007fERGkqx)`\u0010- &~7\u0010ya ([\u0013,lxE\rDg.r)\u000e\u0011jv\u001f&E[~lm(VJ\u0017";
        objectArray[69] = "xz0wO6,fpv\"\u0249Ii(\"P 'q~&A]";
        objectArray[70] = "icFx \u0017qa@ \u001d\u0018`%_ q*4d\u0004~\u001d\u0012af^xz\u0010waGG";
        objectArray[71] = "#\u0018D[\u0007X}\u0004[[6\u0558G\u001fFXZSv\u001a\u001fFHh\"\u0014TP\n\u000b$\u0005_\u00076";
        objectArray[72] = "\u000bqr\u000eR?J0q\u000bl\u02e95t+\u0017\u000eyKs \u0011\r";
        objectArray[73] = "xB4n\u001ac{\u00152{qh\u007fYim\u001dZ.\u00192:I\r\"_q5Ku\"\u00184iq";
        objectArray[74] = "3A\u0014`5T<IOlM^`\\Nn!l2\u0019\u00133v;4@\u0014dt\n}\u001d\u00159M\u0005l\u001aGq\"\ndAK\t";
        objectArray[75] = "#2M!\u0004T(t\u000f4uL 2\u0012(\u0019~swIvJ)w \u0002p\u0018Etu\u000f(u\u0010!)\rp\u0005K'7\u0017O";
        objectArray[76] = "l;6e\u001e*s\"zt!.|\"*iM\u001c-b{3!r}951Q){'/\u000e";
        objectArray[77] = "\\\u0001Y,#T[\n_/YO\n\u0019[)5}X]\nwh*WX\n7f\u0017\u001d^\u00067Y\u001a\u001d\u001d\u0004t!\u001aZXXN";
        objectArray[78] = "/s[h\u000een2Xm0\u018e\u00115\u0002i]#+)\u001f~\f";
        objectArray[79] = "L<-6^]\u0003%kk:J^?vjVx\tx.5\u0002/\nzy7\\E\n8\u007f4P/";
        objectArray[80] = "5V& NYt\u0017%%p\f\u000bY\u007fe\u0000\biW|8\u001fe:\f%+\u001d\u00074\u000fx4p";
        objectArray[81] = "\u000eZ4\t\nuACrTnb\u001cYoU\u0002PK\u001e7\nW\u0007H\u001c`\b\bmH^f\u000b\u0004\u0007";
        objectArray[82] = "P4GRi\u0019_!\u0006\u0005T\u0019]1[X8+\u000ft\u0005\u0002e|Q=^U>\u0001_(\\\\T";
        objectArray[83] = "[xY\u000eL\fS!I\u001fs\u01580s^\u0017\u0017\u000e@}C\u001b\u000e";
        objectArray[84] = "M+<$(c\fj?!\u0016\u0102sik>(9\t/o5+";
        objectArray[85] = "9qJ0\"#;uJwD\u02f3D2\u000ev<p\u007f!\ro:\u001f8vIq+$+uPwD";
        objectArray[86] = "Y=\u000b]k\u007f\u0007$\u0006G\u0017`Y+v\u0016mu\u0000}\u000e\u0016*0\\G";
        objectArray[87] = "8d\u0003\u001a b$y\u0014KZ=-|\u0019\u00106\u000f\u007f8IHkXpz\u0001H` p=D\u0014Z";
        objectArray[88] = "\u001f}\u001cm\r\u0014\u0004&\u001en`I\fg\u00003\f{X&[i_,\\y]$\u001bL\u0019{\u001c(`\u0015\r|\u001fk\u0010N\u000bb\u0005T";
        objectArray[89] = "q)M\u0010;<l\u007f@\u0012RiqnMH>['#\u0011\u0016o\f%~JPm|~xTJRoncDR a}r-";
        objectArray[90] = "@yatk#\u0005s{s\u0014v\u001dp\u0018rzcC{tq/n\u001b\u0016\"&d,\u0011z!sit|,v8+~\u0010/#5s\u0013";
        objectArray[91] = "c{#*\u001bX~-.(r\rc<#r\u001e?1}y$Bh4.3*\u001f\u00047{>rr\u000b|1*h\u0000\u0005o C";
        objectArray[92] = "\f3\r\u0010\u007f\"Mr\u000e\u0015A\u05942gWV%u\\d\u0000P0\u001eYg]Zzf\u000e|T\u0011AxHpK\u00173&Q}Qk&}TsV\u00050`U=0[;f\r7H[|#Q\r";
        objectArray[93] = "tZ_AoYlXY\u0019R]q\rB\u0012\u0005\n/_\u001c~k\tu\\E\u0013(K.\u0004L";
        objectArray[94] = "{6a\u001dSSsoq\fl\u00f2\u0010=f\u0004\bQ`3{\b\u0011";
        objectArray[95] = "e\u0017!l\u0013\b`\u0012caN5\u0325+b \fE9\u0016g%NHd";
        objectArray[96] = "\ri$c/<L('f\u0011\u020f30z~of]&g\u007f!";
        objectArray[97] = "M-\\k4M\u00184[w\rV\u001a#i`v@w4[j<\u0016\u000fc@cw-G%I87UGb\fd\r";
        objectArray[98] = "=Npyd9%Lv!Y=8\u0019m*\u000ejfN8F`h&\u0012378*?\u001b2";
        objectArray[99] = "Mp\u001fx+ME)\u000fi\u0014\u0185&{\u0018apOVu\u0005mi";
        objectArray[100] = "\u000eG\u00012yp\u001dW\u0005;G/\u0010(\u000f$',AS\u0019$<)~Y\u001a #w\u0005O\u001a;&H\u000fL\u001e$x3\u0019L\u0005!G9\u001aH\u001a\u007f</\u001aS\u001f@6,\u001eLA; ,\u0005I~1#(\u001a\u0017\u0005'#3\u001f(\u000e/8:@\u0010\u001d?<3~";
        objectArray[101] = "V\f/\u001a_&N\u000e)Bb)_J6B\u000e\u001b\u000b\u000bj\u001cb>\u000f\u000b-O\u0012%[\u000f-%";
        objectArray[102] = "Q;\u0004/B<B8Vx;hS7\u000f%l;\fj[r;jT;\u000f.KdI7\u0016";
        objectArray[103] = "\fd\bB'GIn\u0012EX\u0012Y{qD6\u0007\u000ff\u001dGc\nW\u000bK\u0010(H]gHE%\u001001\u001f\u000eg\u001a\\2J\u0003?w";
        objectArray[104] = "MI7\fYVP\u001f:\u000e0\u0003M\u000e7T\\1\u001fJg\n\rf\u0019\u0012m^\tWPOl\u00030\\N\u0002h^\\_\u001b\u000f03\n\bPM:_\t]]\u0015WPB\u0017I\u000f%^Q\u0006 ";
        objectArray[105] = "Zy-T\\\u0004G/ V5NJ9-\u0006OT^).GNYK\u00050\u0017QUQ/\u0006\fQSMBt\u0007RK\b2/\u0001LQ7!?\u001a\\IE/,\u000b5";
        objectArray[106] = "\u0014\u0001U2_r\u0015\u0017\u000f51\u049dy_S8Nw\t\u0004U&TH";
        objectArray[107] = "\u001a()\u0002CVO1.\u001ezYM&\u001f\u0005\u001bM[=>5\u0006_K9D\u0011ATN*>\u0013D\u000b\u001dZ";
        objectArray[108] = "L+<Wu>\rj?RKh\u001fz`JKh\u0015(eG%kB.p,-x\u000fn}^sa\u0002t\u0001\u001c1zM/y\u001cv?\u0011\u0015";
        objectArray[109] = "cB^fi\u000b`\u0015Xs\u0002\u0000dY\u0003en25\u0019X=3e0I\u0004}=\u0015kO\u001ag\u0002\\eB\u001c=r\u0007c\\\u0006\u0002;\tnZ\\r`\u000fp@c;n\u0002v\u001a\u0013`h\u001cl%SxzZ3]S??\u0006\t";
        objectArray[110] = "\u0003\u0018P%^gF\u0012J\"!2^\u0011)$CjO\fIaA+Cw\u0014{\u001c'D\u0017Qy]+?JK$Q,_\u000fIe]W";
        objectArray[111] = "\u0007IL{\u001a\u0002\u0002\u0010Ri!\\\u000bU|vMO\u0006)\u001a{FLYYA}XVf";
        objectArray[112] = "Df4>U\u0000\u0005'7;k\u054ez!8y\u000fL\u001c(5&\u0001";
        objectArray[113] = "iV+\u0002{j|\nq\u0000\u0017/\u0012\u001b\"\u001fol)\b!\u0006i\u0003n_e\u0018x8}\\|\u001e\u0017";
        objectArray[114] = "\u000f05H8M\u000e&oOV\u0447b8&G'\u0010\u00106/K=w";
        objectArray[115] = "X/<$b\n]lnv+1\u0185\u00145|=O\u0007z#a<\u0001a$(gd\u000b\u0019$o\"81";
        objectArray[116] = "\u001c)d\u001c%\u0004\u0014pt\r\u001a\u0558w\"c\u0005~\u0006\u0007,~\tg";
        objectArray[117] = "bf\u000eZ$2g?\u0010H\u001flnz![~lcza\u000fsd|9\u0011Tuzf\u0006";
        objectArray[118] = "1L~N!\btFdI^ClE\u0007O<\u0005}Xg\n>Dq#:\u0010cHvC\u007f\u0012\"D\r";
        objectArray[119] = "KPsV\u0004\u000eIFtO;\fI@,PW>\u0018\u0002u\u0006;\u0006]^=PI\bTR'7[\u0010XQqRT\u0005\u0019\u0006L";
        objectArray[120] = "3x<R\u001d\u001d6;n\u0000T&\u03d1C5\nBXl-#\u0017C\u0016\n";
        objectArray[121] = "59\u0018a\u0019\ttx\u001bd'_fhD|'^aj\u0014!_\tzc_\u001aAOv|Yh\u001fV{f%*]M4=]*\u001a\bh\u0007";
        objectArray[122] = "#\t\u001a<_L~[^(4Eq\u001cD7Xw#X\u0014a\u0005 #\t\u001a<_L~[^(4";
        objectArray[123] = "7W\u000301`v\u0016\u00005\u000f\u04df\tPR,pcy\u000bT2j";
        objectArray[124] = "\u000ex[A)O\u0013.VC@\u0005\u001e8[\u0013:\u001f\n(XR;\u0012\u001f\u0007\\\u0015)\u001b($\\\u0004,\u007fY-KA-\u0013ZxF\u0019@E\r3\u0004\u0013,FX>\\~#\r\u0012*F\f-\u001e\u0003C";
        objectArray[125] = ",\u0016'#p\u00061@*!\u0019S,Q'{ua{\u0017v%\"6{C7#tZx\u0016:{\u0019\f/]xqu\u000fzP \u001czD0D:ntW!-";
        objectArray[126] = "|i_\"7\u0010y0A0\fNpu`\tbOfdLN5Mzv\u000f>nKdl0";
        objectArray[127] = "6kQ8\u0017Zn)H1\u0016+j=R>JGXn\u001en\u001d\u0010\u000f-K\"F\u0014n2RnW+22\u0013.VKw0R\"-";
        objectArray[128] = "WR\u0018~\u0002\u0016\u0012X\u0002y}]\u0012G\u001dB@DVM\u001a\"\u0005F\u0017Aa\u007f\u001f\u001b\u001bF\u0001:\u001dZ\u0017=";
        objectArray[129] = "A\b\no=\u0017\\^\u0007mT]QH\n=.GEX\t|/JPi\u0003<5ZW3P>$\u0018A_Sk)@,P\u0018!=Z^^\u000b0T";
        objectArray[130] = "\u001eSrY\f1XWyZj.\u000fEs\u0000\u0006\u001c]\u0003\"ZVKRCkXP3R\u0004.\u0004j";
        objectArray[131] = "3\bwoU\u0012+\nq7h\u001d:Nn7\u0004/m\b0`Sx*Wr;W\u00195N>*h";
        objectArray[132] = "4-gjCXuldo}\u042b\nu l\u0006\u0018x+9a\u001c";
        objectArray[133] = "\f\u001cK\u0000&^M]H\u0005\u0018\u02272E\u0015\u001df\u0004\\S\b\u001c(";
        objectArray[134] = "m^hh;5o[7;K*\u007f\u0019ja'\u0018-]:8pO,\u00040o3 #\fkcK";
        objectArray[135] = "ScSfcB[:Cw\\\u04028hT\u007f8@HfIs!";
        objectArray[136] = "xQ<|#-=[&{\\t.EE}> 4E%8<a8>x\"am?^=  aD";
        objectArray[137] = "\n\u0005;\\V%\u0002\\+Mi\u01a2a\u000e<E\r'\u0011\u0000!I\u0014";
        objectArray[138] = "#\u0001XyCk>WU{*!3AX+P;'Q[jQ62vY#G=5[_ Q[tTHyG7w\u0001E!*a J\u0007+FbuG_FI)?SE4G:.:";
        objectArray[139] = "u,9\u000bS\tnw;\b>Tf6%URf2w~\u0002\u000216(xBEQs*9N>\bg-:\rNSa3 2";
        objectArray[140] = "\u0013\f\u0001\r\\DRJN_&Z\u0007\u000f%\\OY\u0007\t0[I5\u0010LFDMD[\u001aOQ&";
        objectArray[141] = "gf,\u0005@,\"l6\u0002?w<rU\u0004]!+r5A_`'\th[\u0002l i-YC`[";
        objectArray[142] = "4LVGeP,NP\u001fX_=\nO\u001f4miK\u0011AXH/\u0004CC1Qj\bJx";
        objectArray[143] = "M'\r5/!E~\u001d$\u0010\u02c5&,\n,t#V\"\u0017 m";
        objectArray[144] = " TDZyt.GU3ak?FR_S9{\u0016\f\u000e\u0004?#\u001cX\n5v~\u001d\u00053>h3\u0019X_==>A5\tjv|KY\n?{$&VAuo>TXRd\u0006";
        objectArray[145] = "u)n O*+0c:32~<r=32tnw0]1#hb[\u0003\"kl)#\u0003e.0\u0013";
        objectArray[146] = "u58\u001a9\u0012z yM\u0004\u0012x0$\u0010h *qxG8ww!4\u0011~FkqzJ\u0004";
        objectArray[147] = "[1pvV\u001dG,g',BN)j|@p\u001cm:*\u0014'Yj2cGV\u0012<;v,\u0017Y-5!T\u0017\u001ehi\u001b";
        objectArray[148] = "\u0005,hA34@&rFLoT\"u}qf\u00043j\u001d4dE?\u0011@.9I8q\u0005,xEC";
        objectArray[149] = "\u007fS\u001b!]\u0019:Y\u0001&\"U$f\u000bqC@%Gb @\u00143G\u0002eBU?<_\u007f\u001fY8\\\u001a}^UC";
        objectArray[150] = "p l[\u0015~\u007f(7Wmt#=6U\u0001Frpi\nT\u0011p l[\u0015~\u007f(7Wm//{?J\u0002 ' 32";
        objectArray[151] = "\u0000(;N6h\u000e;*'.w\u001f:-K\u001c!Rfs\u001aK#\u000f=5\u0018;x\t#/'(h\u001237U&{\u0003Z";
        objectArray[152] = "S! A\u0019\u000bK#&\u0019$\u0004Zg9\u0019H6\b!fF\u001fa\u000e#9D\u001bYHp(D\u001da";
        objectArray[153] = "\u0014M\r@*^L\u000f\u0014I+/H\u001b\u000eFwCzHB\u0016/\u001e-\u000b\u0017Z{\u0010L\u0014\u000e\u0016j/\u0010\u0014OVkOU\u0016\u000eZ\u0010";
        objectArray[154] = "]\u001bg-E\u0007\u001cZd({\u01cacO=k\u001fP\rLjm\n";
        objectArray[155] = "$OVm U'\u0018PxK^#T\u000bn'ls\u0011W5{;%B\u00068pCrY\u000fsK";
        Object[] objectArray2 = objectArray;
        objectArray[156] = "8\u0018&?\u0010=<\f8t)f6i0>P<`\u0003(<Vd";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Renderer2DImpl.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Renderer2DImpl.h[n] = clazz = Class.forName(i[n]);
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
        Field field = Renderer2DImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Renderer2DImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Renderer2DImpl.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Renderer2DImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Renderer2DImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Renderer2DImpl.c(clazz3, string2, clazz2)) != null) {
                    Renderer2DImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Renderer2DImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Renderer2DImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Renderer2DImpl.f(3513660209441874L, 0L);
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
        Method method = Renderer2DImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Renderer2DImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Renderer2DImpl.e(l, l2);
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
                clazz3 = Renderer2DImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Renderer2DImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Renderer2DImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Renderer2DImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Renderer2DImpl.f(3513660209441874L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Renderer2DImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Renderer2DImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Renderer2DImpl.f(3513660209441874L, 0L);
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
            if (c == '\u00a2' || c == '\u00ba' || c == 'k' || c == 'W') {
                field = Renderer2DImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Renderer2DImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Renderer2DImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Renderer2DImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Renderer2DImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Renderer2DImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

