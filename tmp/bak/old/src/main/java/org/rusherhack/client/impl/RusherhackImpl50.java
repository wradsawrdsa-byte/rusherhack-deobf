/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.IOException;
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
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.ScaledElementBaseImpl;
import org.rusherhack.client.impl.IRusherhack3;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl50
extends ScaledElementBaseImpl {
    private final ScaledElementBaseImpl field611;
    public static RusherhackImpl50 field387;
    private final List<IRusherhack3> field160;
    private final TextField field402;
    private final IGraphic field626;
    private IRusherhack3 field370;
    private boolean field277;
    public static final Color field322;
    private int field254;
    private static int[] field445;
    private static final long b;
    private static final String c;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] m;
    private static final String[] n;

    /*
     * Exception decompiling
     */
    private void string120(String var1_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public RusherhackImpl50(ScaledElementBaseImpl c_304BA0) {
        ScaledElementBaseImpl c_304BA02;
        long l = b ^ 0x509BFAEA1CE6L;
        RusherhackImpl50 c_DEDF8D = object;
        Object object = c_304BA0;
        c_304BA0 = c_DEDF8D;
        c_304BA0();
        ScaledElementBaseImpl c_304BA03 = c_304BA0;
        ((RusherhackImpl50)c_304BA0).field402 = new TextField(((RusherhackImpl50)c_304BA0)::string120);
        ScaledElementBaseImpl c_304BA04 = c_304BA0;
        ScaledElementBaseImpl c_304BA05 = c_304BA0;
        ((RusherhackImpl50)c_304BA05).field160 = new ArrayList<IRusherhack3>();
        ((RusherhackImpl50)c_304BA04).field254 = 3 ^ 3;
        ((RusherhackImpl50)c_304BA04).field370 = null;
        ((RusherhackImpl50)c_304BA0).field277 = 5 >> 3;
        field387 = c_304BA0;
        ((RusherhackImpl50)c_304BA0).field611 = object;
        try {
            object = new VectorGraphic(ItemReference.$(c), (int)52, (int)52);
            c_304BA02 = c_304BA0;
        }
        catch (IOException iOException) {
            object = null;
            c_304BA02 = c_304BA0;
        }
        ((RusherhackImpl50)c_304BA02).field626 = object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field475() {
        block5: {
            PanelHandlerBase<?> panelHandlerBase;
            RusherhackImpl50 c_DEDF8D;
            block4: {
                PanelHandlerBase<?> panelHandlerBase2;
                long l = b ^ 0xC295369782FL;
                c_DEDF8D = this;
                int[] nArray = RusherhackImpl50.invoke20();
                RusherhackImpl50 c_DEDF8D2 = c_DEDF8D;
                c_DEDF8D2.field402.reset();
                c_DEDF8D2.invoke123((2 & 5) != 0);
                int[] nArray2 = nArray;
                panelHandlerBase = panelHandlerBase2 = RusherhackImpl49.field381.invoke130().getClickGuiHandler();
                try {
                    try {
                        if (nArray2 != null) break block4;
                        if (!(panelHandlerBase instanceof RusherhackImpl32)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl50.a(class_1512);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl50.a(class_1513);
                }
            }
            ((RusherhackImpl32)panelHandlerBase).field445(c_DEDF8D.field611);
        }
    }

    @Override
    public boolean field49() {
        long l = b ^ 0x75EA01322C54L;
        return this.string87();
    }

    private void field554(RenderContext object, double d, double d2, double d3, double d4) {
        CallSite callSite;
        long l = b ^ 0x6B07FDACE72BL;
        RusherhackImpl50 c_DEDF8D = callSite4;
        CallSite callSite2 = RusherhackImpl50.c("\u00d4", (long)688407777747539512L, (long)l);
        RusherhackImpl50.c("r", (Object)object, (long)700386767352526134L, (long)l);
        CallSite callSite3 = callSite2;
        RusherhackImpl50 c_DEDF8D2 = c_DEDF8D;
        object = RusherhackImpl50.c("r", (Object)c_DEDF8D2, (long)693573462254135428L, (long)l);
        CallSite callSite4 = RusherhackImpl50.c("r", (Object)c_DEDF8D2, (long)694636406392913347L, (long)l);
        RusherhackImpl50 c_DEDF8D3 = c_DEDF8D;
        d2 += RusherhackImpl50.c("r", (Object)RusherhackImpl50.c("y", (Object)c_DEDF8D3, (long)698610109423647266L, (long)l), (long)698521179360188680L, (long)l) + 4.0;
        CallSite callSite5 = RusherhackImpl50.c("r", (Object)c_DEDF8D3, (long)694392577940990203L, (long)l);
        RusherhackImpl50.c("r", (Object)c_DEDF8D2, (long)700092082507493930L, (long)l);
        CallSite callSite6 = callSite = RusherhackImpl50.c("r", (Object)RusherhackImpl50.c("y", (Object)c_DEDF8D2, (long)693918064498780464L, (long)l), (long)701709371432085573L, (long)l);
        while (RusherhackImpl50.c("r", (Object)callSite6, (long)698220033105468458L, (long)l) != false) {
            CallSite callSite7;
            double d5;
            IRusherhack3 c_7A6245;
            block21: {
                block22: {
                    c_7A6245 = (IRusherhack3)((Object)RusherhackImpl50.c("r", (Object)callSite, (long)699930732065082403L, (long)l));
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    double d6 = d3 - RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)701946910842587022L, (long)l);
                                                    d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                    if (callSite3 != null) break block21;
                                                    if (d5 < 0) break block22;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw RusherhackImpl50.c("\u00d4", (Object)class_1512, (long)699162324309714661L, (long)l);
                                                }
                                                double d7 = d3 - (RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)701946910842587022L, (long)l) + RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)698277420919685476L, (long)l));
                                                d5 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                                if (callSite3 != null) break block21;
                                            }
                                            catch (class_151 class_1513) {
                                                throw RusherhackImpl50.c("\u00d4", (Object)class_1513, (long)699162324309714661L, (long)l);
                                            }
                                            if (d5 > 0) break block22;
                                        }
                                        catch (class_151 class_1514) {
                                            throw RusherhackImpl50.c("\u00d4", (Object)class_1514, (long)699162324309714661L, (long)l);
                                        }
                                        double d8 = d4 - (RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)698953335915152272L, (long)l) + d2 * RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)700761396645501895L, (long)l));
                                        d5 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                        if (callSite3 != null) break block21;
                                    }
                                    catch (class_151 class_1515) {
                                        throw RusherhackImpl50.c("\u00d4", (Object)class_1515, (long)699162324309714661L, (long)l);
                                    }
                                    if (d5 < 0) break block22;
                                }
                                catch (class_151 class_1516) {
                                    throw RusherhackImpl50.c("\u00d4", (Object)class_1516, (long)699162324309714661L, (long)l);
                                }
                                double d9 = d4 - (d2 + RusherhackImpl50.c("r", (Object)callSite4, (long)688612319387329822L, (long)l) + 2.0) * RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)700761396645501895L, (long)l);
                                d5 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                if (callSite3 != null) break block21;
                            }
                            catch (class_151 class_1517) {
                                throw RusherhackImpl50.c("\u00d4", (Object)class_1517, (long)699162324309714661L, (long)l);
                            }
                            if (d5 >= 0) break block22;
                        }
                        catch (class_151 class_1518) {
                            throw RusherhackImpl50.c("\u00d4", (Object)class_1518, (long)699162324309714661L, (long)l);
                        }
                        d5 = 5 >> 2;
                        break block21;
                    }
                    catch (class_151 class_1519) {
                        throw RusherhackImpl50.c("\u00d4", (Object)class_1519, (long)699162324309714661L, (long)l);
                    }
                }
                d5 = 0.0;
            }
            double d10 = d5;
            if (d10 != false) {
                RusherhackImpl50 c_DEDF8D4 = c_DEDF8D;
                RusherhackImpl50.c("X", (Object)c_DEDF8D4, (IRusherhack3)c_7A6245, (long)699046362370754164L, (long)l);
                CallSite callSite8 = RusherhackImpl50.c("r", (Object)c_DEDF8D4, (long)700915208656650297L, (long)l);
                try {
                    if (RusherhackImpl50.c("r", (Object)c_DEDF8D4, (long)688138877469855398L, (long)l) != false) {
                        callSite7 = callSite4;
                        RusherhackImpl50.c("r", (Object)object, (double)(d + 1.0), (double)d2, (double)(callSite5 - 2.0), (double)(RusherhackImpl50.c("r", (Object)callSite4, (long)688612319387329822L, (long)l) + 2.0), (double)(RusherhackImpl50.c("r", (Object)c_DEDF8D, (long)694101929608060483L, (long)l) / 2.0), (int)RusherhackImpl50.c("r", (Object)RusherhackImpl50.c("r", (Object)callSite8, (long)702256630051629623L, (long)l), (long)698999004483330589L, (long)l), (long)688129226688341550L, (long)l);
                    }
                }
                catch (class_151 class_15110) {
                    throw RusherhackImpl50.c("\u00d4", (Object)class_15110, (long)699162324309714661L, (long)l);
                }
                RusherhackImpl50.c("r", (Object)object, (double)(d + 1.0), (double)d2, (double)(callSite5 - 2.0), (double)(RusherhackImpl50.c("r", (Object)callSite4, (long)688612319387329822L, (long)l) + 2.0), (float)1.0f, (int)RusherhackImpl50.c("r", (Object)RusherhackImpl50.c("r", (Object)callSite8, (long)702256630051629623L, (long)l), (long)698999004483330589L, (long)l), (int)(3 >> 2), (long)700829966575853564L, (long)l);
            }
            callSite7 = callSite4;
            RusherhackImpl50.c("r", (Object)callSite7, (Object)RusherhackImpl50.c("r", (Object)c_7A6245, (long)699872462833978282L, (long)l), (double)(d + 3.0), (double)(d2 + 1.0), (int)-1, (long)701883846123151478L, (long)l);
            d2 += RusherhackImpl50.c("r", (Object)callSite4, (long)688612319387329822L, (long)l) + 2.0;
            callSite6 = callSite;
        }
    }

    @Override
    public boolean string128() {
        return (2 ^ 3) != 0;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        RusherhackImpl50 c_DEDF8D = object2;
        Object object2 = object;
        object = c_DEDF8D;
        super.render((RenderContext)object2, d, d2);
    }

    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x5A0DBB72EDF1L;
                int[] nArray = RusherhackImpl50.invoke20();
                char c2 = c;
                RusherhackImpl50 c_DEDF8D = this;
                try {
                    try {
                        bl = c_DEDF8D.string87();
                        if (nArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl50.a(class_1512);
                    }
                    c_DEDF8D.field402.charTyped(c2);
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl50.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void method52(RenderContext var1_2, double var2_3, double var4_4, double var6_5, double var8_1) {

    }
    static {
        block12: {
            block11: {
                block13: {
                    RusherhackImpl50.b = RusherhackImpl47.a(-4965655906362433289L, 9209635556473692505L, MethodHandles.lookup().lookupClass()).a(12817875965586L);
                    var14 = RusherhackImpl50.b ^ 8134572872706L;
                    RusherhackImpl50.m = new Object[138];
                    RusherhackImpl50.n = new String[138];
                    RusherhackImpl50.b();
                    if (RusherhackImpl50.invoke20() != null) {
                        RusherhackImpl50.c("\u00d4", (Object)new int[5], (long)8829939598377209895L, (long)var14);
                    }
                    var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var14 << var12_2 * 8 >>> 56);
                    }
                    break block13;
lbl20:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_3 = var11_1.doFinal("\u00d8\u00e4m\u0090\u009b\u0093\u0015j\u00d8\u008e\u0018\u00a2\u00a37\")\u00d4x)\u00a8\u00da\u0010\u00be,\u00ae\u00fd5-\u0088\u0019D\u0080".getBytes("ISO-8859-1"));
                while (true) { break; }
                RusherhackImpl50.c = RusherhackImpl50.a(var13_3).intern();
                RusherhackImpl50.g = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var14 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    v5 = v5;
                    v5[var1_5] = (byte)(var14 << var1_5 * 8 >>> 56);
                }
                var0_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[8];
                var3_7 = 0;
                var4_8 = "\u00a6\u00dd\u00ae^ZNa\rh\u00b3\u0017\u00c5\u00f6/'\n\u00cf\u00ff\u001a\u00ael\u0002\u008a\u0005GO\u00f2z\u008e\u00b6\u0006\u000b\u009cl\u00ba\u00d8\u0085\u00b5\u00feqO\u0014'\u0002/ \u000b\u00a1";
                var5_9 = "\u00a6\u00dd\u00ae^ZNa\rh\u00b3\u0017\u00c5\u00f6/'\n\u00cf\u00ff\u001a\u00ael\u0002\u008a\u0005GO\u00f2z\u008e\u00b6\u0006\u000b\u009cl\u00ba\u00d8\u0085\u00b5\u00feqO\u0014'\u0002/ \u000b\u00a1".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    v6 = var6_6;
                    v7 = var3_7++;
                    v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    v9 = -1;
                    break block11;
                    break;
                }
lbl51:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) continue;
                    var4_8 = "\bs\u008aT\u00b7\u00fa\u000f\u00fc\u0091fy\u00dd\u0015K8\u00a9";
                    var5_9 = "\bs\u008aT\u00b7\u00fa\u000f\u00fc\u0091fy\u00dd\u0015K8\u00a9".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        v6 = var6_6;
                        v7 = var3_7++;
                        v8 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[2] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        v9 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl64:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_10 < var5_9) continue;
                    break block12;
                    break;
                }
            }
            var8_12 = v8;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[2] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (v9) {
                default: {
                    break;                }
                case 0:
lbl77:
                // 1 sources

                break;            }
        }
        RusherhackImpl50.e = var6_6;
        RusherhackImpl50.f = new Integer[8];
        RusherhackImpl50.field322 = new Color(0.0f, 0.0f, 0.0f, 0.65f);
    }

    @Override
    public double getScale() {
        long l = b ^ 0x2EE1EC052C8BL;
        return RusherHackAPI.getThemeManager().getClickGuiHandler().getScale();
    }

    @Override
    public double getHeight() {
        double d;
        block21: {
            double d2;
            block18: {
                List<IRusherhack3> list;
                RusherhackImpl50 c_DEDF8D;
                int[] nArray;
                block20: {
                    boolean bl;
                    block19: {
                        block17: {
                            long l = b ^ 0x46C955582FD2L;
                            nArray = RusherhackImpl50.invoke20();
                            RusherhackImpl50 c_DEDF8D2 = c_DEDF8D = this;
                            d2 = c_DEDF8D2.field611.getHeight();
                            try {
                                try {
                                    bl = c_DEDF8D2.string87();
                                    if (nArray != null) break block17;
                                    if (bl) {
                                    }
                                    break block18;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl50.a(class_1512);
                                }
                                bl = c_DEDF8D.field402.getDisplayText().isBlank();
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl50.a(class_1513);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (nArray != null) break block19;
                                    if (!bl) {
                                    }
                                    break block18;
                                }
                                catch (class_151 class_1514) {
                                    throw RusherhackImpl50.a(class_1514);
                                }
                                list = c_DEDF8D.field160;
                                if (nArray == null) {
                                }
                                break block20;
                            }
                            catch (class_151 class_1515) {
                                throw RusherhackImpl50.a(class_1515);
                            }
                            bl = list.isEmpty();
                        }
                        catch (class_151 class_1516) {
                            throw RusherhackImpl50.a(class_1516);
                        }
                    }
                    if (bl) break block18;
                    d2 += 6.0;
                    list = c_DEDF8D.field160;
                }
                Object object = this = list.iterator();
                while (true) {
                    try {
                        if (!object.hasNext()) break;
                        IRusherhack3 unused0 = (IRusherhack3)this.next();
                        d = d2 + (c_DEDF8D.getFontRenderer().getFontHeight() + 2.0);
                        if (nArray != null) break block21;
                    }
                    catch (class_151 class_1517) {
                        throw RusherhackImpl50.a(class_1517);
                    }
                    d2 = d;
                    object = this;
                }
            }
            d = d2;
        }
        return d;
    }

    @Override
    public int field376() {
        long l = b ^ 0x13E173FC9486L;
        return field322.getRGB();
    }

    @Override
    public Color field61() {
        long l = b ^ 0x44D6F268A464L;
        return RusherhackImpl49.field381.invoke130().getClickGuiTheme().getPrimaryColor();
    }

    @Override
    public double field190() {
        return 1.0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4;
        long l;
        block24: {
            block25: {
                Object object;
                int n5;
                RusherhackImpl50 c_DEDF8D;
                int n6;
                block28: {
                    int[] nArray;
                    block26: {
                        block22: {
                            block23: {
                                l = b ^ 0x230F33BC5B3L;
                                nArray = RusherhackImpl50.invoke20();
                                n6 = n;
                                c_DEDF8D = this;
                                try {
                                    try {
                                        n4 = n6;
                                        if (nArray != null) break block22;
                                        if (n4 != 256) break block23;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RusherhackImpl50.a(class_1512);
                                    }
                                    c_DEDF8D.field475();
                                    return (3 & 5) != 0;
                                }
                                catch (class_151 class_1513) {
                                    throw RusherhackImpl50.a(class_1513);
                                }
                            }
                            n4 = c_DEDF8D.string87() ? 1 : 0;
                        }
                        try {
                            block27: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block24;
                                                    if (n4 == 0) break block25;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw RusherhackImpl50.a(class_1514);
                                                }
                                                n5 = n6;
                                                if (nArray != null) break block26;
                                            }
                                            catch (class_151 class_1515) {
                                                throw RusherhackImpl50.a(class_1515);
                                            }
                                            if (n5 == 257) break block27;
                                        }
                                        catch (class_151 class_1516) {
                                            throw RusherhackImpl50.a(class_1516);
                                        }
                                        n5 = n6;
                                        object = 335;
                                        if (nArray != null) return n5 != 0;
                                    }
                                    catch (class_151 class_1517) {
                                        throw RusherhackImpl50.a(class_1517);
                                    }
                                    if (n5 != object) break block28;
                                }
                                catch (class_151 class_1518) {
                                    throw RusherhackImpl50.a(class_1518);
                                }
                            }
                            n5 = c_DEDF8D.field160.isEmpty() ? 1 : 0;
                        }
                        catch (class_151 class_1519) {
                            throw RusherhackImpl50.a(class_1519);
                        }
                    }
                    try {
                        try {
                            if (nArray != null) return n5 != 0;
                            if (n5 != 0) break block28;
                        }
                        catch (class_151 class_15110) {
                            throw RusherhackImpl50.a(class_15110);
                        }
                        c_DEDF8D.field160.get(3 & 4).invoke66().run();
                        return 3 >> 1;
                    }
                    catch (class_151 class_15111) {
                        throw RusherhackImpl50.a(class_15111);
                    }
                }
                c_DEDF8D.field402.keyTyped(n6, n2, n3);
                int n7 = 4 ^ 5;
                object = n7;
                n5 = n7;
                return n5 != 0;
            }
            n4 = 0;
        }
        try {
            if (Setting.string87()) return n4 != 0;
            RusherhackImpl50.c("\u00d4", (Object)new int[2], (long)3115147463821197718L, (long)l);
            return n4 != 0;
        }
        catch (class_151 class_15112) {
            throw RusherhackImpl50.a(class_15112);
        }
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block12: {
            RusherhackImpl50 c_DEDF8D;
            int n2;
            block13: {
                RusherhackImpl50 c_DEDF8D2;
                int[] nArray;
                block10: {
                    block11: {
                        long l = b ^ 0x5FC6C99C37E6L;
                        nArray = RusherhackImpl50.invoke20();
                        n2 = n;
                        c_DEDF8D = this;
                        try {
                            try {
                                c_DEDF8D2 = c_DEDF8D;
                                if (nArray != null) break block10;
                                if (c_DEDF8D2.field370 != null) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl50.a(class_1512);
                            }
                            c_DEDF8D.field370.invoke66().run();
                            return 5 >> 2;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl50.a(class_1513);
                        }
                    }
                    c_DEDF8D2 = c_DEDF8D;
                }
                try {
                    try {
                        bl = c_DEDF8D2.field277;
                        if (nArray != null) break block12;
                        if (bl) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl50.a(class_1514);
                    }
                    c_DEDF8D.field475();
                    return 5 >> 2;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl50.a(class_1515);
                }
            }
            bl = super.mouseClicked(d, d2, n2);
        }
        return bl;
    }

    @Override
    public void tick() {
        long l = b ^ 0x681E960EE60L;
        this.field254 += 3 >> 1;
    }

    @Override
    public double getWidth() {
        long l = b ^ 0x588729049A38L;
        return this.field611.getWidth();
    }

    public static void field540(int[] nArray) {
        field445 = nArray;
    }

    public static int[] invoke20() {
        return field445;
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4BCB;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl50", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl50.f[n2] = n3;
        }
        return f[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl50.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl50" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (RusherhackImpl50.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 62;
            case 2 -> 44;
            case 3 -> 19;
            case 4 -> 49;
            case 5 -> 39;
            case 6 -> 27;
            case 7 -> 13;
            case 8 -> 57;
            case 9 -> 10;
            case 10 -> 8;
            case 11 -> 28;
            case 12 -> 37;
            case 13 -> 43;
            case 14 -> 17;
            case 15 -> 23;
            case 16 -> 34;
            case 17 -> 1;
            case 18 -> 47;
            case 19 -> 16;
            case 20 -> 38;
            case 21 -> 29;
            case 22 -> 31;
            case 23 -> 4;
            case 24 -> 53;
            case 25 -> 63;
            case 26 -> 0;
            case 27 -> 45;
            case 28 -> 40;
            case 29 -> 14;
            case 30 -> 46;
            case 31 -> 15;
            case 32 -> 24;
            case 33 -> 35;
            case 34 -> 5;
            case 35 -> 2;
            case 36 -> 58;
            case 37 -> 3;
            case 38 -> 20;
            case 39 -> 55;
            case 40 -> 32;
            case 41 -> 11;
            case 42 -> 61;
            case 43 -> 33;
            case 44 -> 54;
            case 45 -> 26;
            case 46 -> 22;
            case 47 -> 59;
            case 48 -> 6;
            case 49 -> 50;
            case 50 -> 7;
            case 51 -> 52;
            case 52 -> 42;
            case 53 -> 18;
            case 54 -> 25;
            case 55 -> 51;
            case 56 -> 56;
            case 57 -> 21;
            case 58 -> 41;
            case 59 -> 12;
            case 60 -> 36;
            case 61 -> 9;
            case 62 -> 30;
            default -> 60;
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
        RusherhackImpl50.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u0011@\\\u001a)\u001e\rZ^F3\n\u001dY\u0015W7\u0002\u001b\\O\u001a:\u001b\u0017\u001cN]u.\u0012WVQ5\u001f<SHQ";
        objectArray[1] = Double.TYPE;
        RusherhackImpl50.n[1] = "java/lang/Double";
        objectArray[2] = "\u001a}=b4O\u0006g?>.[\u0016dt/*S\u0010a.b/W\u0005ct\u01a2";
        objectArray[3] = "i\u001a:*:)u\u00008v =e\u0003sg$5c\u0006)*!1v\u0004s\u04f6";
        objectArray[4] = "`_#\u0004/\"|E!X56lFjI1>jC0\u0004\u0402";
        objectArray[5] = "z<W5n\u001ff&Uit\u000bv%\u001exp\u0003p D5u\u0007e\"\u001e\u04bb";
        objectArray[6] = "y\"BF\u00069e8@\u001a\u001c-u;\u000b\u000b\u0018%s>QF\u0015<\u007f~P\u0001Z8~5H\rZ\u0005B8@\u0005\u0011";
        objectArray[7] = ")6s\u0002D\u00154#+ \u0005\u0018,%";
        objectArray[8] = "}\u000f TgXa\u0015\"\b}Lq\u0016i\u0019yDw\u00133Tt]{S2\u000e|AaS(\u0018\u007fHq\t4TAHj\t\u0001\u0013pAv";
        objectArray[9] = Integer.TYPE;
        RusherhackImpl50.n[9] = "java/lang/Integer";
        objectArray[10] = ";=\u001a_\u001dR''\u0018\u0003\u0007F7$S\u0012\u0003N1!\t_\u000eW=a\u000f\u0014\u0001C1=S8=B:+\u0018\u0003\u000eE8*O5";
        objectArray[11] = "l,(gs\u001ap6*;i\u000e`5a*m\u0006f0;g`\u001fjp=,o\u000bf,a\u0000S\nm:*;d\u001d1\u001a";
        objectArray[12] = Boolean.TYPE;
        RusherhackImpl50.n[12] = "java/lang/Boolean";
        objectArray[13] = "qS\u0011\r\u0002\u0018o[\u000bB`\u0004hF";
        objectArray[14] = "'\u001f]Z@j;\u0005_\u0006Z~+\u0006\u0014\u0017^v-\u0003NZSo!CH\u0011\\{-\u001f\u0014\u0012]q<Cs2]q<?_\u001aVz:\bH";
        objectArray[15] = "`KF_b5kDW\u0010\u001f-xC^Y";
        objectArray[16] = "sQ]\u0005qcoK_Ykw\u007fH\u0014Ho\u007fyMN\u0005bfu\rHNmryQ\u0014LqwlKSH-_[Q[[k\u007f\u007f";
        objectArray[17] = "\u0001\u007f&3@\u0011\u001de$oZ\u0005\rfo~]\u0016\u000b#2xF\u0010\u0007c&3a\u0001\u001ay(sU";
        objectArray[18] = Void.TYPE;
        RusherhackImpl50.n[18] = "java/lang/Void";
        objectArray[19] = "7U\u0012\r(3+O\u0010Q2';L[@6/=I\u0001\r;61\t\u0000Jt\u0015;F\u0019F>\u00034B\u0018F42\u001aF\u0006F";
        objectArray[20] = "\u0017o-^\u00161\u000bu/\u0002\f%\u001bvd\u0013\b-\u001ds>^\u00054\u001138\u0015\n \u001dod\"\u0001*\u001cx83\u000b*\fx2\u0004";
        objectArray[21] = ";6d\u0006Y@9(-eR[&-{\u001bK\u001d2\u0017wIPD";
        objectArray[22] = "Q[\\9PsQ[Ke\\|K\u0010K{\\iLa\u0019\"\f";
        objectArray[23] = "jj6QA\rvp4\r[\u0019fs\u007f\u001c_\u0011`v%QZ\u0015ut\u007f\u0123";
        objectArray[24] = "1p*& p1p=z,\u007f+;=d,j,Jm9}";
        objectArray[25] = "}@\u0007z3V}@\u0010&?Yg\u000b\u00108?L`zBdj\u000e";
        objectArray[26] = "u[";
        objectArray[27] = "s\u001c\u0003xCko\u0006\u0001$Y\u007f\u007f\u0005J5]wy\u0000\u0010xPnu@#:^|}\u0002\u0017";
        objectArray[28] = "\u0011\u001c_4t\u0007\u001a\u0013N{\b\u001e\u0015\u0013H76\u000e";
        objectArray[29] = "WE^mS>\\JO\"20WAKx";
        objectArray[30] = "fQ";
        objectArray[31] = Character.TYPE;
        RusherhackImpl50.n[31] = "java/lang/Character";
        objectArray[32] = "\u007fx33a+ap)|\f1yu 1;7zw";
        objectArray[33] = "N\u0014J<\u001erR\u000eH`\u0004fB\r\u0003q\u0003uDHD|\u0018bS\u0000Lq\tt\u000f/e{\bb@\u0004Aw";
        objectArray[34] = "g\u0007v(;5{\u001dtt!!k\u001e?e%)m\u001be( -x\u0019?\u0287";
        objectArray[35] = "%S\u00154cR;[\u000f{\u0004S*@\u0002!\"U";
        objectArray[36] = "\u0000k64<\"\u001cq4h&6\fr\u007fy!%\n78t:2\u001d\u007f0y+$AP\u001f{#2\u000b";
        objectArray[37] = "E<\u0002@\u0019.0\u001c\tO\baM\u0004\u001aH\u0001(%";
        objectArray[38] = "\u0004zE\u000eqC\u0018`GRkW\bc\fClD\u000e&QEwB\u0002fE\u000eFX\u001eeqEwB\u0002fE";
        objectArray[39] = "\u000e=w=r\n{\u001d|2cE\u0006\u0005o5j\fn";
        objectArray[40] = "\u000b\u000e4%Z/\u0017\u00146y@;\u0007\u0017}hG(\u0001R5nI.\u0011\u000e6%a\u001c\u0001\u001d'~Z?'\u0013=mA=\u0011\u000e2iD?";
        objectArray[41] = "Qe^p\u0011{ZjO?|\u007fZv{tNb^jKt";
        objectArray[42] = "|JuW:\u001b`Pw\u000b \u000fpS<\u001a$\u0007vVfW)\u001ez\u0016g\u0010f+\u007f]\u007f\u001c&\u001a[Y|\u001d$\u000bazs\n-";
        objectArray[43] = Float.TYPE;
        RusherhackImpl50.n[43] = "java/lang/Float";
        objectArray[44] = "\\\u0013\u0005\u0018-D@\t\u0007D7PP\nLU3XV\u000f\u0016\u0018>AZO\u0017_qE[\u0004\u000fSqxg\t\u0007[:|R\u000f\u0003Q:C";
        objectArray[45] = ":\u0002oi\u000fo&\u0018m5\u0015{6\u001b&$\u0011s0\u001e|i\u001cj<^}.Sj4\u001em+SJ4\u001em+5{;\u0014d\"\u000fX4\u0003m";
        objectArray[46] = "7Y5Y\u001c!+C7\u0005\u00065;@|\u0014\u0002==E&Y\u000f$1\u0005\u0000\u0002\u001d<=Y\u001a\u0016\r?\u0019{\u001b";
        objectArray[47] = ">\u000b)bOh\"\u0011+>U|2\u0012`/Qt4\u0017:b\\m8W()\\i$\u000b+b^r<\u0014/\"Y30\u000b)bti4\u0014\u001c)[x#\u001c /X";
        objectArray[48] = "OW>p37SM<,)#CNw=-+EK-p(/PIw\u0090";
        objectArray[49] = "X~T\u0002nX\u0005w^T\u000b\u000e\n;h^m\r\n=_I\u000b^\u0015$VApQ\b-H3";
        objectArray[50] = "p\u001eE\u0002\"pw\u0013CXB\u0255I_N\u000b=\u007f1\u0004P\u000bz";
        objectArray[51] = "tf\u0011\u0001ti5k\u001b@\r\u0531O1\u001d\u0006pdv{S\u00054\u000e";
        objectArray[52] = "u/tpB|r\"r*\"\u019dLo%\u007f\u001d2#&%>O";
        objectArray[53] = "\u0011^6M+\"\u0016S0\u0017K\u03b9(\u0012 \u0001z9HTaB:";
        objectArray[54] = "-\u0017KO|:tYJ\u0001\u0004\u03a2\u0017\u0010KFm(lX\u0016\u0016vD";
        objectArray[55] = "'(x| ^/7rz\\U{/\u0019g&[p<\u001dz0FvS+},Doo;'eW\u0016j~\"5Vm\"#r.:";
        objectArray[56] = "\"\u000bxv\u0005\u0011k\u000b9$:\u0005rC+I\u0004\u001eq\u0001%3SD-CF";
        objectArray[57] = "SiLPMw\u0015(\u000f\u0010'x\u0003hq\u0000Hw\nu^\u0001[Z\bxi\u0006\\\u0017PtSQDm\u0007.\u000f\u0013'";
        objectArray[58] = "v.p?(,q#veH2\"#Do$!/_\"2q4#$jo!/O";
        objectArray[59] = "|\u00199Q$C{\u0014?\u000bD\u054aE\u0002nYy\u00025\u00057\f%";
        objectArray[60] = "lrN-#ak\u007fHwC\u04d4UgIzzj${_\"#\u0010>qH%:wl2\u0018{C";
        objectArray[61] = "$(\u001a\u0018p\u00074rS\u000b\t@0$\u0011\u001asZ+!jXiY}-\u0010\u000f3\u0005?NT\u0006k\u000b.4\u0003\\7IM'\f\u0016wBq7V_d;";
        objectArray[62] = "R=t%*\u007f\u000f4~sO)\u0000x\\s):7itx\"<\u0000~\u0012%4|\nxv-+v\f\u0004";
        objectArray[63] = "\t\u007f\u0001rz^\u0005l_h\u000bH\u0019`%vjL\u0017S\u0013sKN\u0012p\n\u007fq'\ng\u0004o6@\u001e`\u0000i\u000b";
        objectArray[64] = "s.\u0019&\u001d25oZfw=#/$v\u00182*2\u000bw\u000b?\"S\rq\u0007,7o\u001d+N?N";
        objectArray[65] = "T \fj\u001ak\rn\r$b\u051en.Pb\u001dk\u0016uNbZ\u0015\u0005l]c\u001brW/\r=b";
        objectArray[66] = "#I\rwv\u0000jIL%I\u000en\u001eI!5\bhsT'0\u0012}\u001cO76\u000f\u0012";
        objectArray[67] = "NHJ-!\nUF\tg\u001d\u0014\\\n,?p\u001e\\3\u00199t\u0014\\\fp\"~\u0014Q\u0007\t.mJKv";
        objectArray[68] = "\u001d\bNt\u0010\u0015\u001b\u000bQft\u01c8vTR/\u000bR\u000e\u000fL/L,\u001d\u0016_.\rKOU\u000fpt";
        objectArray[69] = "=h\u0004\u0017lx{)GW\u0006wmi5G}`d|\bzkh|\u0015\u0010@vfy)\u0000\u001a?u\u0000";
        objectArray[70] = " \u000f%CaayA$\r\u0019pwMIs ##Xu\bh~sC\u0019";
        objectArray[71] = "\u0007%GvoN\u000f:Mp\u0013FL7\u0002JoPW8\u0012\u0011zLF \u0004-j\u0016\u000f3}(/\u0013_2\u0006`rCD^D-*CZ%\fpzX6`\u001ds#IL7G/a*\u000fbDx\u007fQG?\u0014c\u0013";
        objectArray[72] = "\u000ed3\"g$\u001e>z1\u001ec\u001ah8 dy\u0001mCb~zWa95$&\u0015\u0002*:nf\u001e>:`'ug";
        objectArray[73] = "\u000bX)\u0012=5M\u0019jRW/[^9_W>DHmZ0l\u0007\u00183#";
        objectArray[74] = "\u0014w\r\u001d#UXb\u0011\u0016\u0018\u0000A}\nAbl\u0014w\r\u001d#UXb\u0011\u0016\u0018";
        objectArray[75] = ")R8\\\u001c\u001ci^>_m\u000f8@\fX\u0004\u00048<*]\u0016\r6Y'O\rPU";
        objectArray[76] = "K':s5\u0004M$%aQ\u03e6 {&(.CX 8(i=";
        objectArray[77] = "imc\u0019\u0006=fpj\u0007t*,v\u007f'\u0019-*vf\u0012\u0010+V&<D\u001d*-na\u0014\u0006Fo#9\u0014\u0018='~i\u000ft\u007fj&i\u0011\u000f77vr}Mzovl\u0006\u0005'?m\u0000C\u0014$f|z\u0014Nx$\u001fk\u000f\u0019\u007f/x9LI!V";
        objectArray[78] = "\u000bk\u000b-Y9A%\bi3o]i:4RkSZ\f1o`]p\u001cP\u000ffPr\u0016iMfIqq";
        objectArray[79] = "O\u000f-RJ\rH\u0002+\b*\u04abv\u0013-RS\u0004JOw\u0002\u001a|OB\u007f\nF\u0007\u0007\u001f/\u0011*EJG/\u000fQ\r\u0017\u00174c\u0013@O\u0017*\u0018[\u001d\u001f\fFZ\u0016E\u001f\u0012=\u0012K\u0015\u0004~-\u0011GE\u000f\u0019\u007fR\u0017\u001bv";
        objectArray[80] = "{':9$A'}jp\\\u0005q7f@2A/({p=\u0003h&\u000b";
        objectArray[81] = "S\u0017L1c\u001d\u001a\u0017\rc\\\u001d\u000fQr0<\u0010RN\bgfL\u0010-\u0011g \u0018\b\u0011Ov \u0011b";
        objectArray[82] = "\u001afr{4^\n<;hM\u001e\u0014Dez \u00188iyhM\u000b\u0015p||q\u001bO9o\u0005";
        objectArray[83] = "\u0003\u000f\u0013\rC\u001f\u0004\u0002\u0015W#\u02c1:B\bX\u0012U\u0003\u000e\u001dD\u0019";
        objectArray[84] = "@NhkZ\u001fP\u0014!x#BRe}m_R)\u0018x-\\]QCf-\u001b#";
        objectArray[85] = "d\u001d\u00101x[t\u0000Rp\nK\u001b\t\u0004>t\u001e'\u0019^wggr\u0006\u00120s[b\\[#\n";
        objectArray[86] = "2,F\u0016q\\=1O\b\u0003Kw7Z(nLq7C\u001dgJ\rg\u0019KjKv/D\u001bq'4b\u001c\u001bo\\|?L\u0000\u0003\u001e1gL\u001exVl7Wr:\u001b47I\trFd,%\u000fm\\`=@\u0002\u007fG=^\u001b\u0012a\u0017n$LH=U\r`E\u00103Dw7\u001fLq'f,HKz@4o\u0018\u0015\u0003";
        objectArray[87] = "\u007fA.#p&xL(y\u00108+L\u001eyy3+0|.)>*K4sy%F";
        objectArray[88] = "n\u0013BI]gy\u001cY\r4kl\u001fBVXY;Y\u001c\u0001\u000f\u000ea\u0001P\fJ6cY\u001d\t4";
        objectArray[89] = "\u0000\u0019\u000b\u001f\u0005\u0016\u0007\u0014\rEe\u00919T\u0010JT\\\u0000\u0018\u0005V_g";
        objectArray[90] = "\f{}\\\u001d*E{<\u000e\">@+\u0007\u0002Y9=\u007f#\u0001\u0012&G(y]PE\u0003!!SA?T{}\u0011\"t\u0007\u007f|\\M=\u0007>.c";
        objectArray[91] = "\u001a)yK\u0011\b[$s\nh\u010d!#n\bR\tKulL\u000eo";
        objectArray[92] = "N\u000e6\u00044\u0011F\u0011<\u0002H\u0019\u0005\u001cs84\u000f\u001e\u0013cc!\u0013\u000f\u000bu_1IF\u0018\fZtL\u0016\u0019w\u0012)\u001c\ru5_q\u001c\u0013\u000e}\u0002!\u0007\u007fKl\u0001x\u0016\u0005\u001c6]:uO\u00154\u001c6\r\u0014\u000b4[HLCLe\u000f3\u0004\u001e\u001c~c";
        objectArray[93] = "P@Y\rti\u001a\u000eZI\u001e?\u0006Bh\u0014\u007f;\bq^\u0011^9\rRG\u001ddP\u0015EI\r#7\u0001BM\u000b\u001e";
        objectArray[94] = "\u0014\u0004Y`\u0005'\u0007\u0015\u0007::$\u000b\u0010doH3O\u000f\u0003=\u000bc\u0011v";
        objectArray[95] = "|\u000e\u0011n\u000e/=\u0003\u001b/w\u0380GY\u000fa\n1 \u0018\u0002kK";
        objectArray[96] = "9\u0007a&40 \u0007&Gc8'e<+p5[\u0003a~e9 K<.~U";
        objectArray[97] = "l+=S0d|qt@I9~\u0007)D/;\u0005}-\u00156&}&3\u0015qX";
        objectArray[98] = "M?ts?qB\"}mMf\b$hX7c\n-v|\u0017g\u00191~q\"n\u001fM}+t7B=zr!krt+.$f\t<v~?\nKq.~!q\u0003,~eM3Nt~{6{\u0013$e\u0017t6K${l<k\u001b?\u0017|?gK4p.|7\u0015M";
        objectArray[99] = "~h,<y\u000eye*f\u0019\u0420Gr5` \u0006  v0~\u007f";
        objectArray[100] = "{\u0013\u0004\u007f{)=RG?\u0011&+\u00129/~)\"\u000f\u0016.m\u0012:\u0007\u00032I.=nG.sy%\u0014\u0010t/;F";
        objectArray[101] = "I\u0007\u0000;d+S\u001fD*\u0018\u04619G\u0000g(2G\u001eNffJR\u000fSba-\u0000L\u0003<\u0018";
        objectArray[102] = "=t\u0014\\\u001c\u000b{5W\u001cv\u0004mu\"\u0010\f\u0010gs1\n\r\n|h\u000e\u000bvU`kY\u000e\f\u0002:7\u001bm";
        objectArray[103] = "F\u000ff;J&\u000f\u000f'iu3\u001aP?z\u0018\u0000\u0013QXa\u0010tKN\"{\u00137\u000e5hdM6\tM3zMqw";
        objectArray[104] = "jy2H3zn\"k_N\u0411\u0005,5^099<o\u0017#@";
        objectArray[105] = "\u0019\u0011v\u0010,bEZ'UMf\u0004k'\u0004!j\u0019+v\bux\u0001S-\u0016u?\u007f";
        objectArray[106] = "''>4\b\u0019#|g#u\u02b1Hy-o\u0011\u001c1j<1K#";
        objectArray[107] = ".\b(v\u0006\u00025\u0018.ki\u000b$\u0017-\u000b\n\u00045\r;7T\u00155\u0004Q";
        objectArray[108] = "\u0001d\u0013N<\u001aX*\u0012\u0000D\u03bf;jOF;\u001aC1QF|d";
        objectArray[109] = "\u0002\u007fom\u000f\u000f\u0005ri7o\u0011VrD1\u000e\u0011[r\u0004eSGRb\u007f-\u000e\u0017I\u000e";
        objectArray[110] = "wP_?$\n>P\u001em\u001b\u0004='\u0004xg\u0014FZ\u00018d\u001b>\u0001\u001f8#e";
        objectArray[111] = "__hI\fhY\\w[h0OsuF\u0004<R3$JP.JK\u007fTPi4";
        objectArray[112] = "u4\u0018&\u001a\\r9\u001e|z\u03efL|\u0002|KM={\u000fz\u0011";
        objectArray[113] = "\u001bVd\u000f\u0006p\u001eXl\u0001<|\u000fFG\u001d@r\u0005\\{e\fsZE~\u001dWmZ\u0002\u0000\u001fS/\u0002\u0001rUAk\u0019:";
        objectArray[114] = "_\u001cc\n0vS\u001a\"\u001dSu^_\u0002\u001d:~^O\u0006\u0017?fS#`Jjs_X(\u0017:h3";
        objectArray[115] = "5\u001d}\nq\u0016.\r{\u0017\u001e\u0019;\tB\u001an\u0005RBdOa\u0007*\u0019zO&y";
        objectArray[116] = "kP|o&D\"P==\u0019@>\u0007+*\u0019@(\u0007{)~\u0012kW%P";
        objectArray[117] = "I)\u0001eN\u007fO*\u001ew*)O94bN\u001d_/&kV:C#\u0012}*w\u0018{B9E>\u0018:\u0010\u0006";
        objectArray[118] = "\u001dr-@'\u000f\u001a\u007f+\u001aG\u053a$9xMw\u0006Z`6L9";
        objectArray[119] = "k+'`G\u0017r+`\u0001\u0010\u001fuVv`\u0010\u0012u\u0016\"=F\u001bemj`\u0016\u0000\t";
        objectArray[120] = "\u001b;4K: R;u\u0019\u0005&Fm\n\u0017l3@k6I}3I\u0001:\u0014=0Tya\n=w*";
        objectArray[121] = "MxDWw\u0016\u000fx]T\u0010@\u001cb|JqJ\u0018dU{wK\u0016d$\f`K@%\u001d@uWK\u001e";
        objectArray[122] = ".\u0000i\u001e\u000b\u001bhA*^a\u0010s\u0014ns\u0010\u0003~\u0011\u0014K\u0018Gz\u001de\u001e\u0007B*}$OY\u0004m\u0005\u007fQYC\u0013";
        objectArray[123] = "F7\u0000_iY\u00105D\u0003\u000f\u0486 c\u0004[0\fO*\u0004\u001ab3";
        objectArray[124] = "qEBt-I=P^\u007f\u0016\u001f I|\n\\psUDuu\n$\u000f\u00187\u0016";
        objectArray[125] = "\u0018P\u001a}\u0005kA\u001e\u001b3}zO\u0012wMD)\u001b\u0007J6\ftK\u001c&";
        objectArray[126] = "J.\u0012E\"LM#\u0014\u001fBTs1\u0019\u0018\u007f\u0005\u000f=\u0017O{=\u001d?\u0015IzA\u00111BMB";
        objectArray[127] = "b3ni~6e>h3\u001e\u03e0[-99x:a)b`o";
        objectArray[128] = "\u0016J\\MKHP\u000b\u001f\r!KFF}\rYEG7\u001f\u001cC\u0018HMHF\u001fZ+\tA\u001e\u0011KQ^\u001bBS(\u0015WCLBRB\r\u001f\u000e!\u0018K\u000f^\u0002YCU\u000f\u0019|";
        objectArray[129] = "n\u0006)\\h=pL-A\u0010md\u000b\u000bCqkr\u001a9'jm5\u0017yU \u007fq\fB";
        objectArray[130] = "\u000f8P\u001a\u0004\u0006VvQT|\u039956\f\u0012\u0003\u0006Mm\u0012\u0012Dx";
        objectArray[131] = "=\u001ef\u0006Q=2\u0003o\u0018#*x\u0005z8D;d\u0000h\u000ey+i\u0010l\u0004L\"ol<^\u001a/n\u0017t\u0003J4\u0002U9[J*y\u001dd\u000bQF;P<\u000bO=s\rl\u0010#\u007f>Ul\u000eX7c\u0005wb\u001az;\u0005i\u0019R'k\u001e\u0005\\C$2\u000f\u007f\u000b\u0019xpln\u0010N\u007f{\u000b<S\u001e!\u0002";
        objectArray[132] = "TZG\u000eusL\u001d\u0018\u0004\u0004nB\u001c\u007f\u001bx}N\u0006K\r\u00040\u0015^\u001bIky\u0015\u001fIv";
        objectArray[133] = "AD-64\u0015Q\u001ed%MBOD!!,OS\"!q6PVK0\"'\u0018(\u0012=p2WPI#pu)";
        objectArray[134] = "xl\u0002h:/\u007fa\u00042Z\u026bA#\t;j=;tSg(";
        objectArray[135] = "n\\`oQwiQf51\u013bWIg8\b|&Uq`Q\u0006";
        objectArray[136] = "U\u001d\u007fQo\u0018]\u0002uW\u0013\u0013\t\u001a\u000bQu\u0000$\u000b$Ys\u0000d_y\u000fz\u0010\u001f\u0017$_a|";
        Object[] objectArray2 = objectArray;
        objectArray[137] = "Pa\u0006\u000b0*\u000fk\u0002VNrZ\u0019\u0016\u001a.oXp\u0001\u00155+";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl50.e(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl50.m[n] = clazz = Class.forName(RusherhackImpl50.n[n]);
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
        Field field = RusherhackImpl50.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl50.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = RusherhackImpl50.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = RusherhackImpl50.n[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl50.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl50.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl50.c(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl50.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl50.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl50.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl50.f(2061707409920504L, 0L);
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
        Method method = RusherhackImpl50.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl50.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = RusherhackImpl50.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = RusherhackImpl50.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl50.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl50.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl50.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl50.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl50.f(2061707409920504L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl50.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl50.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl50.f(2061707409920504L, 0L);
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
            if (c == 'y' || c == 'X' || c == 'g' || c == '\u00d1') {
                field = RusherhackImpl50.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl50.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl50.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl50" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl50.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl50.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

