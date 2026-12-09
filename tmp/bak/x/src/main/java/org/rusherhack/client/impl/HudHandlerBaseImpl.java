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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.Rusherhack$140;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl54;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class HudHandlerBaseImpl
extends HudHandlerBase {
    private ElementBase field330;
    private final Rusherhack$140 invoke41;
    private boolean field228;
    private final HashMap<HudElement$SnapPoint, Double> invoke89;
    private static final long c;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map j;
    private static final Object[] m;
    private static final String[] p;

    @Override
    public boolean isElementHovered(HudElement iDraggable, double d, double d2) {
        long l = c ^ 0x218F0F2505ACL;
        HudHandlerBaseImpl c_801BC5 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = c_801BC5;
        try {
            if (((HudHandlerBaseImpl)iDraggable).field330 == iDraggable2) {
                return 5 >> 2;
            }
        }
        catch (MatchException matchException) {
            throw HudHandlerBaseImpl.a(matchException);
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private void string106(HudElement var1_1, HudElement$SnapPoint var2_2, double var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 14[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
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

    private HudElement$SnapPoint field121(HudElement hudElement) {
        Object object;
        block7: {
            int n;
            long l = c ^ 0x1D01D4AD4CD6L;
            HudHandlerBaseImpl c_801BC5 = object3;
            class_1041 class_10412 = Globals.mc.method_22683();
            double d = ((Integer)HUD.field579.getValue()).intValue();
            Object object2 = null;
            int n2 = PanelHandlerBaseImpl.field203();
            HudElement$SnapPoint[] hudElement$SnapPointArray = HudElement$SnapPoint.values();
            int n3 = hudElement$SnapPointArray.length;
            int n4 = n = 2 & 5;
            while (n4 < n3) {
                block9: {
                    Object object3 = hudElement$SnapPointArray[n];
                    HudElement hudElement2 = hudElement;
                    double d2 = hudElement2.getStartX();
                    double d3 = hudElement2.getStartY();
                    double d4 = d2;
                    if (n2 != 0) {
                        block8: {
                            Object object4 = object3;
                            object = object4;
                            d2 = d4 + ((HudElement$SnapPoint)((Object)object4)).x * hudElement.getScaledWidth();
                            d3 += ((HudElement$SnapPoint)((Object)object3)).y * hudElement.getScaledHeight();
                            d2 -= ((HudElement$SnapPoint)((Object)object3)).x * (double)class_10412.method_4486();
                            d3 -= ((HudElement$SnapPoint)((Object)object3)).y * (double)class_10412.method_4502();
                            try {
                                if (n2 == 0) break block7;
                                if (object == HudElement$SnapPoint.TOP_CENTER) {
                                }
                                break block8;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.a(matchException);
                            }
                            d2 = Math.abs(Math.abs(d2) - hudElement.getScaledWidth() / 3.0);
                        }
                        double d5 = d2;
                        double d6 = d3;
                        d4 = d2 = Math.sqrt(d5 * d5 + d6 * d6);
                    }
                    try {
                        double d7 = d4 - d;
                        n4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                        if (n2 == 0) continue;
                        if (n4 >= 0) break block9;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    d = d2;
                    object2 = object3;
                }
                n4 = ++n;
            }
            object = object2;
        }
        return object;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block23: {
            int n3;
            block24: {
                int n4;
                HudHandlerBaseImpl c_801BC5;
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                long l = c ^ 0x598DBEF889C2L;
                                c_801BC5 = this;
                                n3 = 5 >> 3;
                                n4 = PanelHandlerBaseImpl.string109();
                                try {
                                    n2 = c_801BC5.field228;
                                    if (n4 != 0) break block19;
                                    if (n2 != 0) {
                                    }
                                    break block20;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.a(matchException);
                                }
                                n3 = c_801BC5.invoke41.mouseClicked(d, d2, n);
                            }
                            n2 = n3;
                        }
                        try {
                            try {
                                try {
                                    if (n4 != 0) break block21;
                                    if (n2 == 0) {
                                    }
                                    break block22;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.a(matchException);
                                }
                                n2 = c_801BC5.consumeMouseClick(d, d2, n);
                                if (n4 != 0) break block21;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.a(matchException);
                            }
                            if (n2 != 0) {
                            }
                            break block22;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                        n3 = 5 >> 2;
                        c_801BC5.field228 = 3 & 4;
                    }
                    n2 = n3;
                }
                try {
                    try {
                        try {
                            if (n4 != 0) break block23;
                            if (n2 == 0) {
                            }
                            break block24;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                        n2 = c_801BC5.field228;
                        if (n4 != 0) break block23;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    if (n2 == 0) {
                    }
                    break block24;
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
                n3 = c_801BC5.invoke41.mouseClicked(d, d2, n) ? 1 : 0;
                c_801BC5.field228 = 3 & 5;
            }
            n2 = n3;
        }
        return n2 != 0;
    }

    public HudHandlerBaseImpl(ThemeBaseImpl jsonSerializable) {
        super(5 >> 2);
        long l = c ^ 0x654A7152C8F1L;
        HudHandlerBaseImpl c_801BC5 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = c_801BC5;
        JsonSerializable jsonSerializable4 = jsonSerializable;
        ((HudHandlerBaseImpl)jsonSerializable4).invoke89 = new HashMap(5);
        ((HudHandlerBaseImpl)jsonSerializable3).field228 = 3 & 4;
        ((HudHandlerBaseImpl)jsonSerializable3).field330 = null;
        JsonSerializable jsonSerializable5 = jsonSerializable;
        ((HudHandlerBaseImpl)jsonSerializable3).invoke41 = new Rusherhack$140((HudHandlerBaseImpl)jsonSerializable, (ThemeBaseImpl)jsonSerializable2);
    }

    private ElementBase string49(double d, double d2) {
        block27: {
            CallSite callSite;
            HudHandlerBaseImpl c_801BC5;
            long l;
            block26: {
                CallSite callSite2;
                CallSite callSite3;
                block23: {
                    block22: {
                        HudElement hudElement;
                        HudHandlerBaseImpl c_801BC52;
                        block20: {
                            block21: {
                                l = c ^ 0x42FC9AB32EC4L;
                                callSite3 = HudHandlerBaseImpl.e("N", (long)9099890056420912236L, (long)l);
                                HudHandlerBaseImpl c_801BC53 = c_801BC5 = this;
                                CallSite callSite4 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC53, (long)9111934368247766046L, (long)l), (long)9111997169269277832L, (long)l);
                                HudHandlerBaseImpl c_801BC54 = c_801BC5;
                                c_801BC52 = c_801BC54;
                                callSite2 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC53, (long)9111934368247766046L, (long)l), (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC54, (long)9111934368247766046L, (long)l), (long)9110846165393778989L, (long)l), (double)(d / (double)callSite4), (double)(d2 / (double)callSite4), (long)9111829573813219774L, (long)l);
                                try {
                                    try {
                                        try {
                                            if (callSite3 == false) break block20;
                                            if (HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)9113558006838649950L, (long)l) == false) break block21;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                        }
                                        if (callSite2 == false) break block21;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                    }
                                    return HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)9111934368247766046L, (long)l), (long)9110846165393778989L, (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                }
                            }
                            c_801BC52 = c_801BC5;
                        }
                        CallSite callSite5 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("N", (Object)HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC52, (long)9101651488807775902L, (long)l), (long)9100704518953759069L, (long)l), (long)9098877856877962301L, (long)l);
                        block16: while (true) {
                            CallSite callSite6 = callSite5;
                            block17: while (true) {
                                try {
                                    if (HudHandlerBaseImpl.e("\u00fb", (Object)callSite6, (long)9113949451530111950L, (long)l) == false) break block22;
                                    hudElement = (HudElement)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)callSite5, (long)9114549375949182007L, (long)l));
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                }
                                do {
                                    boolean bl;
                                    HudElement hudElement2;
                                    block24: {
                                        block25: {
                                            hudElement2 = hudElement;
                                            callSite = HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC5, (Object)hudElement2, (long)9100990988043145313L, (long)l);
                                            if (callSite3 == false) break block23;
                                            try {
                                                try {
                                                    if (callSite3 == false) break block24;
                                                    if (callSite != false) break block25;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                                }
                                                callSite6 = callSite5;
                                                continue block17;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                                            }
                                        }
                                        bl = super.isElementHovered(hudElement2, d, d2);
                                    }
                                    if (!bl) continue block16;
                                    hudElement = hudElement2;
                                } while (callSite3 == false);
                                break;
                            }
                            break;
                        }
                        return hudElement;
                    }
                    callSite = HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)9113558006838649950L, (long)l);
                }
                try {
                    if (callSite3 == false) break block26;
                    if (callSite != false) break block27;
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
                }
                callSite = callSite2;
            }
            try {
                if (callSite != false) {
                    return HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)9111934368247766046L, (long)l), (long)9110846165393778989L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)9103761370664980219L, (long)l);
            }
        }
        return null;
    }

    @Override
    public void setDefaultPositions() {
        super.setDefaultPositions();
    }

    private void invoke139(HudElement hudElement) {
        double d;
        block17: {
            double d2;
            block18: {
                double d3;
                double d4;
                int n;
                block15: {
                    double d5;
                    block16: {
                        long l = c ^ 0x7CF8FD418C6AL;
                        HudHandlerBaseImpl c_801BC5 = class_10412;
                        class_1041 class_10412 = Globals.mc.method_22683();
                        HudElement hudElement2 = hudElement;
                        d5 = hudElement2.getX();
                        d2 = hudElement2.getY();
                        n = PanelHandlerBaseImpl.field203();
                        try {
                            try {
                                double d6 = d5 - 0.0;
                                d4 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                if (n == 0) break block15;
                                if (d4 >= 0) break block16;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.a(matchException);
                            }
                            d3 = d2;
                            hudElement.setX(0.0);
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                    }
                    double d7 = d5 - (double)class_10412.method_4486();
                    d4 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                }
                try {
                    if (d4 > 0) {
                        hudElement.setX(class_10412.method_4486());
                    }
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
                d3 = d2;
                try {
                    try {
                        double d8 = d3 - 0.0;
                        d = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                        if (n == 0) break block17;
                        if (d < 0) {
                        }
                        break block18;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    hudElement.setY(0.0);
                    return;
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
            }
            double d9 = d2 - (double)class_10412.method_4502();
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
        }
        try {
            if (d > 0) {
                hudElement.setY(class_10412.method_4502());
            }
        }
        catch (MatchException matchException) {
            throw HudHandlerBaseImpl.a(matchException);
        }
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block30: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block31: {
                CallSite callSite3;
                HudHandlerBaseImpl c_801BC5;
                block32: {
                    Object object;
                    CallSite callSite4;
                    CallSite callSite5;
                    CallSite callSite6;
                    block29: {
                        block27: {
                            block28: {
                                block26: {
                                    int n;
                                    CallSite callSite7;
                                    CallSite callSite8;
                                    block25: {
                                        CallSite callSite9;
                                        block24: {
                                            l = c ^ 0x60E9086AF9F0L;
                                            c_801BC5 = this;
                                            callSite2 = HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC5, (long)-6236532890510077736L, (long)l);
                                            callSite8 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6233834738589881267L, (long)l), (long)-6236351781950182853L, (long)l);
                                            RenderContext renderContext2 = renderContext;
                                            callSite6 = HudHandlerBaseImpl.e("\u00fb", (Object)renderContext2, (long)-6236856341823418914L, (long)l);
                                            callSite7 = HudHandlerBaseImpl.e("\u00fb", (Object)renderContext2, (long)-6235557552493237135L, (long)l);
                                            callSite5 = HudHandlerBaseImpl.e("N", (long)-6246703975856372544L, (long)l);
                                            try {
                                                try {
                                                    callSite9 = HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6250062298287224532L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6250450999158881140L, (long)l);
                                                    if (callSite5 != false) break block24;
                                                    if (callSite9 == false) break block25;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                                                }
                                                callSite9 = HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6242886347135032841L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6250450999158881140L, (long)l);
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                                            }
                                        }
                                        if (callSite9 == false) {
                                            HudHandlerBaseImpl c_801BC52 = c_801BC5;
                                            CallSite callSite10 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-6250932431813276886L, (long)l), (long)-6250869630807518276L, (long)l);
                                            HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6234451609440819436L, (long)l), (long)-6248642508928401544L, (long)l);
                                            float f = (float)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-6250932431813276886L, (long)l), (long)-6249843696215294439L, (long)l), (long)-6234312312399914053L, (long)l) * callSite10;
                                            float f2 = (float)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-6250932431813276886L, (long)l), (long)-6249843696215294439L, (long)l), (long)-6234089325862866117L, (long)l) * callSite10;
                                            float f3 = (float)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-6250932431813276886L, (long)l), (long)-6249843696215294439L, (long)l), (long)-6249614759351482428L, (long)l) * callSite10;
                                            float f4 = (float)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-6250932431813276886L, (long)l), (long)-6249843696215294439L, (long)l), (long)-6250305425219022167L, (long)l) * callSite10;
                                            float f5 = f;
                                            HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6234451609440819436L, (long)l), (float)f5, (float)f2, (float)(f5 + f3), (float)(f2 + f4), (long)-6250619342602123809L, (long)l);
                                            HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6234451609440819436L, (long)l), (long)-6235282705793132377L, (long)l);
                                            HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6234451609440819436L, (long)l), (int)HudHandlerBaseImpl.e("\u00fb", (Object)((Integer)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6233643178943275129L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6235110653019554834L, (long)l), (long)-6248439242021889184L, (long)l);
                                        }
                                    }
                                    CallSite callSite10 = callSite4 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6249355082204056992L, (long)l), (long)-6249918780954274802L, (long)l), (long)-6234342863086048525L, (long)l), (long)-6233509979300251965L, (long)l);
                                    HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (Object)callSite6, (Object)callSite10, (long)-6249989684756947830L, (long)l);
                                    HudHandlerBaseImpl.e("\u00fb", (Object)callSite10, (boolean)HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6247923513721032145L, (long)l), (long)-6235514796489178972L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6250450999158881140L, (long)l), (long)-6250387643208494892L, (long)l);
                                    double d3 = (double)HudHandlerBaseImpl.e("\u00fb", (Object)((Integer)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6249266531873499373L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6235110653019554834L, (long)l);
                                    CallSite callSite12 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6235089442016253587L, (long)l), (long)-6247454677836975434L, (long)l), (long)-6248781583019791230L, (long)l), (long)-6233784002414814587L, (long)l);
                                    CallSite callSite13 = HudHandlerBaseImpl.e("N", (long)-6235673229344860369L, (long)l);
                                    int n2 = ((CallSite)callSite13).length;
                                    int n3 = n = 3 ^ 3;
                                    while (n3 < n2) {
                                        CallSite callSite14;
                                        CallSite callSite11 = callSite14 = callSite13[n];
                                        reference var21_24 = HudHandlerBaseImpl.e("\u00e0", (Object)callSite11, (long)-6235858838463173292L, (long)l) * (double)HudHandlerBaseImpl.e("\u00fb", (Object)callSite8, (long)-6236841184251357223L, (long)l);
                                        reference var23_25 = HudHandlerBaseImpl.e("\u00e0", (Object)callSite11, (long)-6248034626901872201L, (long)l) * (double)HudHandlerBaseImpl.e("\u00fb", (Object)callSite8, (long)-6247180808787700982L, (long)l);
                                        try {
                                            HudHandlerBaseImpl.e("\u00fb", (Object)callSite7, (long)-6234156508244441057L, (long)l);
                                            HudHandlerBaseImpl.e("\u00fb", (Object)callSite7, (float)((float)var21_24), (float)((float)var23_25), (long)-6236111049957800580L, (long)l);
                                            ++n;
                                            HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (double)0.0, (double)0.0, (double)d3, (int)callSite12, (long)-6235321132474906198L, (long)l);
                                            HudHandlerBaseImpl.e("\u00fb", (Object)callSite7, (long)-6247771389998109461L, (long)l);
                                            object = n;
                                            if (callSite5 == false) {
                                                continue;
                                            }
                                            break block26;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                                        }
                                    }
                                    object = HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)-6247057088450579606L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite5 != false) break block27;
                                        if (object != false) break block28;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                                    }
                                    HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)-6250932431813276886L, (long)l), (Object)renderContext, (double)d, (double)d2, (long)-6237445227486006251L, (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                                }
                            }
                            HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (long)-6248917708966974107L, (long)l);
                            HudHandlerBaseImpl c_801BC53 = c_801BC5;
                            HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC53, (Object)renderContext, (double)d, (double)d2, (long)-6248321892894278864L, (long)l);
                            object = HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC53, (long)-6247057088450579606L, (long)l);
                        }
                        try {
                            try {
                                if (callSite5 != false) break block29;
                                if (object == false) break block30;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                            }
                            object = HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (long)-6236240904232975303L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                        }
                    }
                    callSite = callSite3 = object;
                    try {
                        try {
                            if (callSite5 != false) break block31;
                            if (callSite != false) break block32;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                        }
                        CallSite callSite12 = callSite4;
                        HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (Object)callSite6, (Object)callSite12, (long)-6249989684756947830L, (long)l);
                        HudHandlerBaseImpl.e("\u00fb", (Object)callSite12, (boolean)HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)HudHandlerBaseImpl.e("\u00d2", (long)-6247923513721032145L, (long)l), (long)-6235514796489178972L, (long)l), (long)-6236483890179635666L, (long)l))), (long)-6250450999158881140L, (long)l), (long)-6250387643208494892L, (long)l);
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
                    }
                }
                HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC5, (long)-6250932431813276886L, (long)l), (Object)renderContext, (double)d, (double)d2, (long)-6237445227486006251L, (long)l);
                callSite = callSite3;
            }
            try {
                if (callSite == false) {
                    HudHandlerBaseImpl.e("\u00fb", (Object)callSite2, (long)-6248917708966974107L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)-6241095532623619633L, (long)l);
            }
        }
    }

    @Override
    public void renderHudElement(HudElement hudElement, RenderContext renderContext, double d, double d2) {
        long l = c ^ 0x5668EED3EF31L;
        HudHandlerBaseImpl c_801BC5 = callSite;
        HudHandlerBaseImpl.e("\u00fb", (Object)renderContext, (long)-4631969875951355216L, (long)l);
        CallSite callSite = HudHandlerBaseImpl.e("\u00fb", (Object)hudElement, (long)-4644607656858063224L, (long)l);
        HudHandlerBaseImpl c_801BC52 = c_801BC5;
        HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-4632643060624783039L, (long)l), (Object)callSite, (Object)HudHandlerBaseImpl.e("N", (double)0.0, (long)-4639345388132067462L, (long)l), (long)-4633724252321869868L, (long)l);
        CallSite callSite2 = HudHandlerBaseImpl.e("\u00fb", (Object)((Double)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC52, (long)-4632643060624783039L, (long)l), (Object)callSite, (long)-4632060745928799073L, (long)l))), (long)-4633835443423086597L, (long)l);
        HudHandlerBaseImpl c_801BC53 = c_801BC5;
        HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC53, (Object)hudElement, (Object)callSite, (double)callSite2, (long)-4647237327536074178L, (long)l);
        HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00e0", (Object)c_801BC53, (long)-4632643060624783039L, (long)l), (Object)callSite, (Object)HudHandlerBaseImpl.e("N", (double)(callSite2 + HudHandlerBaseImpl.e("\u00fb", (Object)hudElement, (long)-4646162277262857772L, (long)l)), (long)-4639345388132067462L, (long)l), (long)-4630433129034913236L, (long)l);
        super.renderHudElement(hudElement, renderContext, d, d2);
    }

    public boolean field91(HudElement iDraggable, double d, double d2) {
        Object object;
        block25: {
            boolean bl;
            block26: {
                Object object2;
                CallSite callSite;
                long l;
                block22: {
                    block24: {
                        l = c ^ 0x73F0ABEF1CB7L;
                        HudHandlerBaseImpl c_801BC5 = iDraggable2;
                        IDraggable iDraggable2 = iDraggable;
                        iDraggable = c_801BC5;
                        bl = super.consumeElementMouseMove(iDraggable2, d, d2);
                        callSite = HudHandlerBaseImpl.e("N", (long)5492839890566503967L, (long)l);
                        CallSite callSite2 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)5493242885419157770L, (long)l), (long)5490754365993635708L, (long)l);
                        try {
                            block23: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            object2 = HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)5480131339415485512L, (long)l), (long)5491187465796477801L, (long)l))), (long)5478344135043949003L, (long)l);
                                                            if (callSite == false) break block22;
                                                            if (object2 != false) break block23;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                                        }
                                                        object2 = HudHandlerBaseImpl.e("\u00fb", (Object)iDraggable2, (long)5491493826778299830L, (long)l);
                                                        if (callSite == false) break block22;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                                    }
                                                    if (object2 != false) {
                                                    }
                                                    break block24;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                                }
                                                object2 = HudHandlerBaseImpl.e("N", (Object)callSite2, (int)340, (long)5479544974072185660L, (long)l);
                                                if (callSite == false) break block22;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                            }
                                            if (object2 == false) {
                                            }
                                            break block24;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                        }
                                        object2 = HudHandlerBaseImpl.e("N", (Object)callSite2, (int)344, (long)5479544974072185660L, (long)l);
                                        if (callSite == false) break block22;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                    }
                                    if (object2 != false) break block24;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                                }
                            }
                            object2 = true;
                            break block22;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                        }
                    }
                    object2 = false;
                }
                CallSite callSite3 = object2;
                try {
                    try {
                        object = callSite3;
                        if (callSite == false) break block25;
                        if (object == false) break block26;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                    }
                    HudHandlerBaseImpl.e("\u00fb", (Object)iDraggable, (Object)iDraggable2, (long)5492270407252105063L, (long)l);
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)5486580304128048264L, (long)l);
                }
            }
            object = bl;
        }
        return (boolean)object;
    }

    public void string8(RenderContext renderContext, int n) {
        int n2 = n;
        HudHandlerBaseImpl c_801BC5 = this;
    }

    @Override
    public void renderHudElementBackground(HudElement iDraggable, RenderContext renderContext, IRenderer2D iRenderer2D, double d, double d2, int n) {
        block22: {
            block23: {
                IDraggable iDraggable2;
                int n2;
                IDraggable iDraggable3;
                block21: {
                    boolean bl;
                    block19: {
                        block20: {
                            block17: {
                                block18: {
                                    long l = c ^ 0x7D592165770DL;
                                    HudHandlerBaseImpl c_801BC5 = iDraggable3;
                                    iDraggable3 = iDraggable;
                                    iDraggable = c_801BC5;
                                    int n3 = PanelHandlerBaseImpl.field203();
                                    ((HudElement)iDraggable3).getFontRenderer().setDefaultShadowState((Boolean)CustomFont.field620.field258.getValue());
                                    n2 = n3;
                                    try {
                                        try {
                                            try {
                                                bl = (Boolean)HUD.field576.getValue();
                                                if (n2 == 0) break block17;
                                                if (!bl) {
                                                }
                                                break block18;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.a(matchException);
                                            }
                                            bl = Globals.mc.field_1755 instanceof RusherhackImpl54;
                                            if (n2 == 0) break block17;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                        if (bl) break block18;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                    return;
                                }
                                bl = iDraggable3.shouldDrawBackground();
                            }
                            try {
                                if (n2 == 0) break block19;
                                if (bl) break block20;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.a(matchException);
                            }
                            return;
                        }
                        try {
                            iDraggable2 = iDraggable3;
                            if (n2 == 0) break block21;
                            bl = iDraggable2 instanceof ListHudElement;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                    }
                    if (!bl) break block23;
                    iDraggable2 = iDraggable3;
                }
                iDraggable3 = (ListHudElement)iDraggable2;
                try {
                    try {
                        if (n2 == 0) break block22;
                        if (Globals.mc.field_1687 != null) {
                        }
                        break block23;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    ((HudHandlerBaseImpl)iDraggable).string145((ListHudElement)iDraggable3, (Consumer<double[]>)((Object)((ListHudElement)((Object)((Consumer<double[]>)object2 -> {
                        long l = c ^ 0x80615161908L;
                        IRenderer2D iRenderer2D = iRenderer2D;
                        iRenderer2D = object2;
                        object2 = iRenderer2D;
                        int n2 = n;
                        object2.drawRectangle((double)iRenderer2D[2 & 5], (double)iRenderer2D[5 >> 2], (double)iRenderer2D[2], (double)iRenderer2D[3], 1.0f, n2, n2);
                    })))));
                    return;
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
            }
            int n4 = n;
            iRenderer2D.drawRectangle(0.0, 0.0, d, d2, 1.0f, n4, n4);
        }
    }

    public boolean field85(HudElement hudElement, double d, double d2, int n) {
        Object object;
        block32: {
            HudHandlerBaseImpl c_801BC5;
            block33: {
                Object object2;
                CallSite callSite;
                long l;
                block30: {
                    block31: {
                        Object object3;
                        block28: {
                            block29: {
                                l = c ^ 0x3545F0C2208FL;
                                c_801BC5 = callSite2;
                                CallSite callSite2 = HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)8071486244711101746L, (long)l), (long)8073637692033004356L, (long)l);
                                callSite = HudHandlerBaseImpl.e("N", (long)8071077745354007079L, (long)l);
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object3 = HudHandlerBaseImpl.e("\u00fb", (Object)((Boolean)((Object)HudHandlerBaseImpl.e("\u00fb", (Object)HudHandlerBaseImpl.e("\u00d2", (long)8074292581478552307L, (long)l), (long)8074069425768980305L, (long)l))), (long)8088106774601571827L, (long)l);
                                                        if (callSite == false) break block28;
                                                        if (object3 != false) {
                                                        }
                                                        break block29;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                                    }
                                                    object3 = HudHandlerBaseImpl.e("N", (Object)callSite2, (int)340, (long)8084814184488156932L, (long)l);
                                                    if (callSite == false) break block28;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                                }
                                                if (object3 == false) {
                                                }
                                                break block29;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                            }
                                            object3 = HudHandlerBaseImpl.e("N", (Object)callSite2, (int)344, (long)8084814184488156932L, (long)l);
                                            if (callSite == false) break block28;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                        }
                                        if (object3 != false) break block29;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                    }
                                    object3 = 5 >> 2;
                                    break block28;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                }
                            }
                            object3 = false;
                        }
                        Object object4 = object3;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                object2 = object4;
                                                if (callSite == false) break block30;
                                                if (object2 == false) break block31;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                            }
                                            object2 = HudHandlerBaseImpl.e("\u00fb", (Object)hudElement, (long)8074376059685159310L, (long)l);
                                            if (callSite == false) break block30;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                        }
                                        if (object2 == false) break block31;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                    }
                                    object2 = n;
                                    if (callSite == false) break block30;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                                }
                                if (object2 != false) break block31;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                            }
                            object2 = 4 ^ 5;
                            break block30;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                        }
                    }
                    object2 = false;
                }
                Object object5 = object2;
                try {
                    object = object5;
                    if (callSite == false) break block32;
                    if (object == false) break block33;
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.e("N", (Object)matchException, (long)8078464885120942256L, (long)l);
                }
                CallSite callSite3 = HudHandlerBaseImpl.e("\u00fb", (Object)c_801BC5, (Object)hudElement, (long)8086823464330348390L, (long)l);
                HudHandlerBaseImpl.e("\u00fb", (Object)hudElement, (Object)callSite3, (long)8078344589831282077L, (long)l);
            }
            super.consumeElementMouseRelease(hudElement, d, d2, n);
            object = 2 & 5;
        }
        return (boolean)object;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void renderElements(RenderContext object, double d, double d2) {
        boolean bl;
        IRenderer2D iRenderer2D;
        block63: {
            boolean bl2;
            IFontRenderer iFontRenderer;
            Object object2;
            Object object3;
            int n;
            long l;
            block62: {
                Object object4;
                block57: {
                    block54: {
                        block56: {
                            boolean bl3;
                            block55: {
                                block53: {
                                    l = c ^ 0x5CD0D85D29E7L;
                                    HudHandlerBaseImpl c_801BC5 = object5;
                                    Object object5 = object;
                                    object = c_801BC5;
                                    int n2 = PanelHandlerBaseImpl.string109();
                                    Object object6 = object;
                                    ((HudHandlerBaseImpl)object6).invoke89.clear();
                                    ((HudHandlerBaseImpl)object6).field330 = ((HudHandlerBaseImpl)object6).string49(d, d2);
                                    n = n2;
                                    try {
                                        try {
                                            bl3 = (Boolean)HUD.invoke7.getValue();
                                            if (n != 0) break block53;
                                            if (!bl3) break block54;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                        bl3 = (Boolean)HUD.field576.getValue();
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                }
                                try {
                                    try {
                                        if (n != 0) break block55;
                                        if (bl3) break block56;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                    bl3 = Globals.mc.field_1755 instanceof RusherhackImpl54;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.a(matchException);
                                }
                            }
                            if (!bl3) break block54;
                        }
                        RenderImpl7.field479.field543();
                        object3 = ((HudHandlerBase)object).getElements().iterator();
                        Iterator<HudElement> iterator = object3;
                        while (iterator.hasNext()) {
                            Object object7;
                            float f;
                            float f2;
                            block61: {
                                block60: {
                                    ListHudElement listHudElement;
                                    class_310 class_3102;
                                    block59: {
                                        block58: {
                                            object2 = (HudElement)object3.next();
                                            try {
                                                try {
                                                    object4 = object;
                                                    if (n != 0) break block57;
                                                    if (((ElementHandlerBase)object4).isEnabled((ElementBase)object2)) break block58;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.a(matchException);
                                                }
                                                iterator = object3;
                                                continue;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.a(matchException);
                                            }
                                        }
                                        Object object8 = object2;
                                        f2 = (float)((HudElement)object8).getStartX();
                                        f = (float)((HudElement)object8).getStartY();
                                        try {
                                            try {
                                                class_3102 = Globals.mc;
                                                if (n != 0) break block59;
                                                if (class_3102.field_1724 == null) break block60;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.a(matchException);
                                            }
                                            class_3102 = Globals.mc;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                    }
                                    try {
                                        try {
                                            if (class_3102.field_1687 == null) break block60;
                                            object7 = object2;
                                            if (n != 0) break block61;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                        if (!(object7 instanceof ListHudElement)) break block60;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                    ListHudElement listHudElement2 = listHudElement = (ListHudElement)object2;
                                    ((HudHandlerBaseImpl)object).string145(listHudElement2, (Consumer<double[]>)((Object)((ListHudElement)((Object)((Consumer<double[]>)dArray -> {
                                        long l = c ^ 0x68515750419EL;
                                        double[] dArray2 = dArray;
                                        float f3 = f2;
                                        RenderImpl7.field479.field325((float)((double)f3 + dArray2[3 >> 2]), (float)((double)f + dArray2[3 & 5]), (float)((double)f3 + dArray2[5 >> 3] + dArray2[2] * listHudElement2.getScale()), (float)((double)f + dArray2[5 >> 2] + dArray2[3] * listHudElement2.getScale()));
                                    })))));
                                    iterator = object3;
                                    continue;
                                }
                                object7 = object2;
                            }
                            float f3 = (float)((ScaledElementBase)object7).getScaledWidth();
                            float f4 = (float)((ScaledElementBase)object7).getScaledHeight();
                            float f5 = f2;
                            RenderImpl7.field479.field325(f5, f, f5 + f3, f + f4);
                            iterator = object3;
                        }
                        RenderImpl7.field479.decrypt2();
                        RenderImpl7.field479.string147((Integer)ThemeBaseImpl.method47.getValue());
                    }
                    object4 = object;
                }
                Object object9 = object5;
                Object object10 = object;
                super.renderElements((RenderContext)object5, d, d2);
                object3 = ((RenderContext)object9).pose();
                object2 = ((RenderContext)object9).graphics();
                iRenderer2D = object10.getRenderer();
                iFontRenderer = ((HudHandlerBase)object4).getFontRenderer();
                try {
                    try {
                        bl2 = Globals.mc.field_1755 instanceof RusherhackImpl54;
                        if (n != 0) break block62;
                        if (!bl2) return;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    bl2 = iRenderer2D.isBuilding();
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
            }
            boolean bl4 = bl2;
            try {
                if (!bl2) {
                    iRenderer2D.begin((class_332)object2, (IFontRenderer)((Object)((class_332)((Object)iFontRenderer))));
                }
            }
            catch (MatchException matchException) {
                throw HudHandlerBaseImpl.a(matchException);
            }
            Iterator<HudElement> iterator = ((HudHandlerBase)object).getElements().iterator();
            block49: while (true) {
                Iterator<HudElement> iterator2 = iterator;
                while (iterator2.hasNext()) {
                    double d3;
                    double d4;
                    block68: {
                        int n3;
                        block71: {
                            int n4;
                            block70: {
                                int n5;
                                block69: {
                                    block67: {
                                        HudElement hudElement;
                                        HudElement hudElement2;
                                        block66: {
                                            boolean bl5;
                                            block64: {
                                                block65: {
                                                    hudElement2 = iterator.next();
                                                    try {
                                                        try {
                                                            try {
                                                                bl = ((ElementHandlerBase)object).isEnabled((ElementBase)hudElement2);
                                                                if (n != 0) break block63;
                                                                if (n != 0) break block64;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw HudHandlerBaseImpl.a(matchException);
                                                            }
                                                            if (bl) break block65;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw HudHandlerBaseImpl.a(matchException);
                                                        }
                                                        iterator2 = iterator;
                                                        continue;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw HudHandlerBaseImpl.a(matchException);
                                                    }
                                                }
                                                try {
                                                    hudElement = hudElement2;
                                                    if (n != 0) break block66;
                                                    bl5 = hudElement instanceof ResizeableHudElement;
                                                }
                                                catch (MatchException matchException) {
                                                    throw HudHandlerBaseImpl.a(matchException);
                                                }
                                            }
                                            if (!bl5) continue block49;
                                            hudElement = hudElement2;
                                        }
                                        object2 = (ResizeableHudElement)hudElement;
                                        HudElement hudElement3 = hudElement2;
                                        object3.pushMatrix();
                                        object3.translate((float)hudElement3.getStartX(), (float)hudElement2.getStartY());
                                        HudElement hudElement4 = hudElement2;
                                        d4 = hudElement4.getScaledWidth();
                                        d3 = hudElement4.getScaledHeight();
                                        try {
                                            try {
                                                n5 = hudElement3.isHovered(d, d2);
                                                if (n != 0) break block67;
                                                if (n5 == 0) break block68;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.a(matchException);
                                            }
                                            n5 = ((ResizeableHudElement)object2).isHoveredOverIndicator(d, d2);
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                    }
                                    try {
                                        try {
                                            if (n != 0) break block69;
                                            if (n5 == 0) break block68;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                        n5 = HUD.field72.getValueRGB();
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                }
                                n3 = n5;
                                try {
                                    try {
                                        n4 = ((ResizeableHudElement)object2).isResizing();
                                        if (n != 0) break block70;
                                        if (n4 == 0) break block71;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                    n4 = ColorUtils.interpolateColor(n3, (int)-1056964609, 0.5);
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.a(matchException);
                                }
                            }
                            n3 = n4;
                        }
                        iRenderer2D.drawRectangle(d4 - 6.0, d3 - 6.0, 6.0, 6.0, n3);
                    }
                    IRenderer2D iRenderer2D2 = iRenderer2D;
                    double d5 = d4;
                    double d6 = d3;
                    iRenderer2D.drawLine(d4 - 6.0, d6, d4, d6 - 6.0, 0.5f, -1);
                    double d7 = d3;
                    iRenderer2D2.drawLine(d5 - 4.0, d7, d4, d7 - 4.0, 0.5f, -1);
                    double d8 = d3;
                    iRenderer2D2.drawLine(d5 - 2.0, d8, d4, d8 - 2.0, 0.5f, -1);
                    object3.popMatrix();
                    if (n != 0) break block49;
                    continue block49;
                }
                break;
            }
            bl = bl4;
        }
        try {
            if (bl) return;
            iRenderer2D.end();
            return;
        }
        catch (MatchException matchException) {
            throw HudHandlerBaseImpl.a(matchException);
        }
    }

    @Override
    public Color getBackgroundColor(HudElement hudElement, double d, double d2) {
        int n;
        block26: {
            int n2;
            block28: {
                int n3;
                long l;
                block27: {
                    HudElement hudElement2;
                    int n4;
                    HudHandlerBaseImpl c_801BC5;
                    block25: {
                        int n5;
                        block23: {
                            block24: {
                                l = c ^ 0x361C4EC5F3E3L;
                                n3 = PanelHandlerBaseImpl.field203();
                                c_801BC5 = this;
                                try {
                                    try {
                                        try {
                                            try {
                                                n5 = hudElement instanceof ResizeableHudElement;
                                                if (n3 == 0) break block23;
                                                if (n5 != 0) {
                                                }
                                                break block24;
                                            }
                                            catch (MatchException matchException) {
                                                throw HudHandlerBaseImpl.a(matchException);
                                            }
                                            n5 = ((ResizeableHudElement)hudElement).isResizing();
                                            if (n3 == 0) break block23;
                                        }
                                        catch (MatchException matchException) {
                                            throw HudHandlerBaseImpl.a(matchException);
                                        }
                                        if (n5 == 0) break block24;
                                    }
                                    catch (MatchException matchException) {
                                        throw HudHandlerBaseImpl.a(matchException);
                                    }
                                    n5 = 5 >> 2;
                                    break block23;
                                }
                                catch (MatchException matchException) {
                                    throw HudHandlerBaseImpl.a(matchException);
                                }
                            }
                            n5 = 0;
                        }
                        n4 = n5;
                        n = HUD.field72.getValueRGB();
                        try {
                            try {
                                hudElement2 = hudElement;
                                if (n3 == 0) break block25;
                                if (!hudElement2.isHovered(d, d2)) break block26;
                            }
                            catch (MatchException matchException) {
                                throw HudHandlerBaseImpl.a(matchException);
                            }
                            hudElement2 = hudElement;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                    }
                    try {
                        try {
                            if (hudElement2 != c_801BC5.field330) break block26;
                            n2 = n4;
                            if (n3 == 0) break block27;
                        }
                        catch (MatchException matchException) {
                            throw HudHandlerBaseImpl.a(matchException);
                        }
                        if (n2 == 0) {
                        }
                        break block26;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    n = ColorUtils.transparency(n, Math.min(HUD.field72.getAlpha() + 50, (int)255));
                    n2 = hudElement.isDragging() ? 1 : 0;
                }
                try {
                    try {
                        if (n3 == 0) break block28;
                        if (n2 != 0) {
                        }
                        break block26;
                    }
                    catch (MatchException matchException) {
                        throw HudHandlerBaseImpl.a(matchException);
                    }
                    n2 = ColorUtils.interpolateColor(n, (int)-1056964609, 0.5);
                }
                catch (MatchException matchException) {
                    throw HudHandlerBaseImpl.a(matchException);
                }
            }
            n = n2;
        }
        return new Color(n, 3 >> 1);
    }

    /*
     * Exception decompiling
     */
    private void string145(ListHudElement var1_1, Consumer<double[]> var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    public PanelHandlerBase<?> getHudManagerPanel() {
        long l = c ^ 0x31A32457346DL;
        return this.invoke41;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2ED4;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/HudHandlerBaseImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HudHandlerBaseImpl.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HudHandlerBaseImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HudHandlerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 11;
            case 2 -> 28;
            case 3 -> 0;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 4;
            case 7 -> 17;
            case 8 -> 12;
            case 9 -> 5;
            case 10 -> 63;
            case 11 -> 30;
            case 12 -> 18;
            case 13 -> 21;
            case 14 -> 10;
            case 15 -> 26;
            case 16 -> 8;
            case 17 -> 35;
            case 18 -> 46;
            case 19 -> 50;
            case 20 -> 31;
            case 21 -> 13;
            case 22 -> 39;
            case 23 -> 43;
            case 24 -> 49;
            case 25 -> 36;
            case 26 -> 40;
            case 27 -> 16;
            case 28 -> 2;
            case 29 -> 45;
            case 30 -> 3;
            case 31 -> 55;
            case 32 -> 32;
            case 33 -> 24;
            case 34 -> 29;
            case 35 -> 23;
            case 36 -> 58;
            case 37 -> 52;
            case 38 -> 38;
            case 39 -> 53;
            case 40 -> 1;
            case 41 -> 7;
            case 42 -> 33;
            case 43 -> 42;
            case 44 -> 48;
            case 45 -> 60;
            case 46 -> 6;
            case 47 -> 9;
            case 48 -> 15;
            case 49 -> 47;
            case 50 -> 34;
            case 51 -> 27;
            case 52 -> 56;
            case 53 -> 61;
            case 54 -> 44;
            case 55 -> 37;
            case 56 -> 22;
            case 57 -> 20;
            case 58 -> 41;
            case 59 -> 19;
            case 60 -> 57;
            case 61 -> 14;
            case 62 -> 59;
            default -> 51;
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
        HudHandlerBaseImpl.p[n3] = new String(cArray);
        return n3;
    }

    private static void e() {
        Object[] objectArray = m;
        m[0] = "(`\u000e\u001a,J4z\fF6^$yGW2V\"|\u001d\u001a?O.<\u001c]pz+w\u0004Q0K\u000fs\u0007P2Z5P\bG;";
        objectArray[1] = Double.TYPE;
        HudHandlerBaseImpl.p[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        HudHandlerBaseImpl.p[2] = "java/lang/Integer";
        objectArray[3] = Boolean.TYPE;
        HudHandlerBaseImpl.p[3] = "java/lang/Boolean";
        objectArray[4] = "8F}5Q:$\\\u007fiK.4_4xO&2Zn5J\"'X4\u043d";
        objectArray[5] = "\u0013TSBOP\u000fNQ\u001eUD\u001fM\u001a\u000fQL\u0019H@BTH\fJ\u001a\u041a";
        objectArray[6] = "'m\u0005w\u0016f;w\u0007+\fr+tL:\bz-q\u0016w\r~8sL\u04d3";
        objectArray[7] = "bl\u001ei\u0016$ic\u000f&u)|n\u0000M@+m}\u001caW&";
        objectArray[8] = "Z8Lq\u001d\u001dF\"N-\u0007\tV!\u0005<\u0003\u0001P$_q\u000e\u0018\\d^6A;V+G:\u000b-Y/F:\u0001\u001cw+X:";
        objectArray[9] = "\u001b\bq}:R\u0007\u0012s! F\u0017\u001180$N\u0011\u0014b})W\u001dTp6)S\u0001\bs} R\u0010T^&,b\u0018\u001f{6&SP)x28w\u001b\u0013x'";
        objectArray[10] = "\u0019\u0015C_R/0,_EPs*8OF\u001bb.0ICA/#)E\u0003Sd#-Y_P/*,H\u0003}t&\u001c@HXd,-\b~[`2\tCD[uy";
        objectArray[11] = "\u000e=BE&0\u0012'@\u0019<$\u0002$\u000b\b;7\u0004aV\u000e 1\b!BE\u0007 \u0015;L\u00053";
        objectArray[12] = ":z\u0019I]r1u\b\u0006<|:~\f\\";
        objectArray[13] = "O'd{K/O's'G Uls9G5R\u001d!e\u0012w";
        objectArray[14] = "\u0019\u0011-M\u0019C\u0012\u001e<\u0002zN\u0007\u0018";
        objectArray[15] = "\u0000\u0016\u0002W;6\u001c\f\u0000\u000b!\"\f\u000fK\u001a%*\n\n\u0011W .\u001f\bK\u0486";
        objectArray[16] = "UM/99*IW-e#>YTft$-_\u0011;r?+SQ/9\u0005*W]-e\u0018:NK!y,";
        objectArray[17] = "Y1\u0001Pi<R>\u0010\u001f\u000e>G5\u0010T5";
        objectArray[18] = "\f\npas\u0003\u0010\u0010r=i\u0017\u0000\u00139,m\u001f\u0006\u0016ca`\u0006\nVq*`\u0002\u0016\nrai\u0003\u0007V_:e3\u000f\u001dz*o\u0002";
        objectArray[19] = "{\u000ehT!3{\u000e\u007f\b-<aE\u007f\u0016-)f4/K|";
        objectArray[20] = "\u0011\u000f\u0013V\u0005~\r\u0015\u0011\n\u001fj\u001d\u0016Z\u001b\u001bb\u001b\u0013\u0000V\u0016{\u0017S3\u0014\u0018i\u001f\u0011\u0007";
        objectArray[21] = "3\u001aX~O4/\u0000Z\"U ?\u0003\u00113Q(9\u0006K~\\15FJ9\u0013\u00040\rR5S5\u001e\tL5";
        objectArray[22] = "b\r<S\u00117~\u0017>\u000f\u000b#n\u0014u\u001e\u000f+h\u0011/S\u00022dQ(\u0018\u00176d\u0011<S -a\u0010).\u00066y\u00165\u001a";
        objectArray[23] = "AM^H-\t]W\\\u00147\u001dMT\u0017\u00050\u000eK\u0011L\u00126\u0010]\u0011z\t3\u0013\\jM\u000f3\u000f";
        objectArray[24] = " \u0013(\t\u0001'<\t*U\u001b3,\naD\u001f;*\u000f;\t\u0012\"&O)B\u0012&:\u0013*\t\u001b'+O\u001dB\u0000;5\u0004.E\u001f7\u0007\u0014+b\u001f7\"\u0004!S";
        objectArray[25] = "&=6}A?:'4![+*$\u007f0_#,!%}R: a$:\u001d\"<+\u007f\u001bF.\u0001.?7_/;\r0 V";
        objectArray[26] = " PQFmL>XK\t\u000fP9E";
        objectArray[27] = "\u001a\u001b\u0015\t<s\u0006\u0001\u0017U&g\u0016\u0002\\D\"o\u0010\u0007\u0006\t'k\u0005\u0005\\\u00d7";
        objectArray[28] = "J\u0016\"|F\u001aT\u001e83!\u001bE\u00055i\u0007\u001d";
        objectArray[29] = "OZ>\u0015F~CR?^\u000frCX>TO?OZ?WDrX\u001b\u001fRRe_";
        objectArray[30] = Float.TYPE;
        HudHandlerBaseImpl.p[30] = "java/lang/Float";
        objectArray[31] = "R\u000bD)\u0006~N\u0011Fu\u001cj^\u0012\rd\u0018bX\u0017W)\u0015{TWEb\u0015\u007fH\u000bF)\u001c~YWkr\u0010NQ\u001cNb\u001a\u007f\u00198On\u0013eP\u001cMs";
        objectArray[32] = "$>P\u0016;\u000e8$RJ!\u001a('\u0019[%\u0012.\"C\u0016(\u000b\"bQ](\u000f>>R\u0016!\u000e/b{Q:\u000f\u00039S}%\u001e&)YL";
        objectArray[33] = "\u001d8)\u001cEL\u0001\"+@_X\u0011!`Q[P\u0017$:\u001cVI\u001bd(WVM\u00078+\u001c_L\u0016d\u0002[DM:?*w[\\\u001f/ F\u0013u\u001b9:{C\\\u001f";
        objectArray[34] = "d0dGSEx*f\u001bIQh)-\nMYn,wGH]{.-\u048c";
        objectArray[35] = "R\u0003";
        objectArray[36] = "2#\u0018Lbh,+\u0002\u0003*h6!\u001aD#sv\u0001\u0001C?h5'\u001c";
        objectArray[37] = Void.TYPE;
        HudHandlerBaseImpl.p[37] = "java/lang/Void";
        objectArray[38] = "40ZNVE(*X\u0012LQ8)\u0013\u0003HY>,INE@2l[\u0005ED.0XNLE?lt(QT\u001e.X\rA^/";
        objectArray[39] = ",zU\u0005XY0`WYBM c\u001cHFE&fF\u0005K\\*&@NDH&z\u001cMEB7&{mEB7ZWENI1m@";
        objectArray[40] = "Q\"\u0013\u000e\u000f<M8\u0011R\u0015(];ZC\u0011 [>\u0000\u000e\u0014$N<Z\u00da";
        objectArray[41] = "*P\u0004\u0014q\u001c*P\u0013H}\u00130\u001b\u0013V}\u00067jF\t$";
        objectArray[42] = "\f@#\\@=\u0010Z!\u0000Z)\u0000Yj\u0011]:\u0006\u001c7\u0017F<\n\\#\\p'\f^!\u0013\\\u001b\u0006F0\u001b\\/";
        objectArray[43] = "\b46H\u0007\u0004\u0003;'\u0007k\u0007\r9%HG";
        objectArray[44] = "\"\u0007eW\u0010{>\u001dg\u000b\no.\u001e,\u001a\u000eg(\u001bvW\u0003~$[p\u001c\fj(\u0007,00k#\u0011g\u000b\u0007|\u007f1";
        objectArray[45] = "\u001c\u0017m/\f'\u001c\u0017zs\u0000(\u0006\\zm\u0000=\u0001--2V";
        objectArray[46] = "\u0003vP2\rB\byA}gA\u001cuJ6";
        objectArray[47] = "\u001e)\u0013\t\u001cX\u00023\u0011U\u0006L\u00120ZD\u0002D\u00145\u0000\t\u000f]\u0018u\u0006B\u0000I\u0014)Zu\u000bC\u0015>\u0006d\u0001C\u0005>\fS";
        objectArray[48] = ">*[\u0012sZ<4\u0012qxA#1D\u000fa\u00077\u000bH]z^";
        objectArray[49] = "%8=\u0003Ss;0'L5g<1\u0006\u0003\r";
        objectArray[50] = "\u0013\u001e\u000b[Pk\u0013\u001e\u001c\u0007\\d\tU\u001c\u0019\\q\u000e$LC\n7";
        objectArray[51] = "L'";
        objectArray[52] = "S\u0010os,\u001dN\u00057Qm\u0010V\u0003";
        objectArray[53] = "sa\u001f(4Vo{\u001dt.B\u007fxVe*Jy}\f('Su=\nc(GyaVO\u0014Frw\u001dt'ApvJB";
        objectArray[54] = "-nv\u0005 31ttY:'!w?H>/'re\u0005;+2p?\u056f";
        objectArray[55] = "?DY-e\u0001#^[q\u007f\u00153]\u0010`{\u001d5XJ-\u0448";
        objectArray[56] = "\u0016\u000f\u0015\u0007IJ\n\u0015\u0017[S^\u001a\u0016\\JWV\u001c\u0013\u0006\u0007RR\t\u0011\\\u0489";
        objectArray[57] = "E?!\u001az\u0011E?6Fv\u001e_t6Xv\u000bX\u0005f\u0007%";
        objectArray[58] = ".\u0004\u001b/)e2\u001e\u0019s3q\"\u001dRb7y$\u0018\b/2}1\u001aRs>~%\u0013\u000e/\u0236";
        objectArray[59] = "z`7RI\u001fx~~1B\u0004g{(O[Bs";
        objectArray[60] = "\u0003c~_S:\u001fy|\u0003I.\u000fz7\u0012M&\t\u007fm_@?\u0005?l\u0018\u000f?\r\u007f|\u001d\u000f\u001f\r\u007f|\u001di.\u0002uu\u0014S\r\rb|";
        objectArray[61] = "H+/XE\u0004H+8\u0004I\u000bR`8\u001aI\u001eU\u0011lB\u001e";
        objectArray[62] = "=\t\u0015rbZn\\\u000eq,`\u052d0\t{f\u001a}\f\u001e.g\u0005";
        objectArray[63] = "}PQjpm2\u0000\blK,k^\u0010g\f<\u0002\u0003\u000731mhD\u0015v3R}PQjpm2\u0000\blK";
        objectArray[64] = "hAki6r;\u0014pjxH\u04b2xw`22(D`53-";
        objectArray[65] = "<=<[U:9asG4;?&\nAL4;Zz_Ion#x\u001d\f;R";
        objectArray[66] = "\u0019\bsu8QR^r//4\u051f2wt>[EK3wiE@2";
        objectArray[67] = "E.l\u0015%Y[)(\u0011JRU?7\nJ\u0001\u0004n:S;\u0004\u0002(n\u0012JB\b27\f&\u0007\u0000 nl2GCo7\u0013&Q\b-V";
        objectArray[68] = "VE\u0015PA\u001bXS\u000f\u0011\u007f\u001dYU>E\u001e\u001dTU~\u0011\u0015KN\u0016\u0014V\u0007\u000eL)";
        objectArray[69] = "\u001a,-\u0012<\f_$?K\\\u001b\r`\u0003\u001e2\t\u001dx3(<\t\f{0( \t\u001cqOI`P]z Ke\u0019\u0019\u001c7\f'_\u0001c#\u001al\u001d`";
        objectArray[70] = "\r)\ns[\u001e\buEo:\u001f\u000e2+d^\r\u000e\u0014:G:I\u00193N1CK[v\u001a\r";
        objectArray[71] = "jr-|\u0010v`qh.ug\u007f{~eutdm(~\n`r&j\u001f";
        objectArray[72] = "\u007fuc\u0003U\b?8;E\u000ef\u02e3Id\u0006P\u0018/vmX\u000f\u001fF-=XM\u000fy$c\u0007Jf\"tcEZY+*<B3\u0002{*~R\f\u000b%uy;K\u0019=vaD_\u000fv4\u0000";
        objectArray[73] = "MoL\u000b\fD\twL\u000b6\u02357a_LL\u0002\u000bv\nMS";
        objectArray[74] = "bc\u0019#P\u001ct#\u0002w/Ix<\u0007vFEA2\u0007fB#%gS&IL'b\u001ab/";
        objectArray[75] = "\u0011\u0011\u0010d.%E\u0010\u0004>N>\u0004\u0015\u001a%6+\u0004\u0011\u001a5?BG\u0006\u0001er;EDD1N{\u0004\u0001Gb7yFD\u0013^w8\u0003G@'uzF\u0013|";
        objectArray[76] = "\u0000(M0l*Rv[uQ4Q;zb8?QGE42%UxLjm\"<";
        objectArray[77] = "_pA\u000e\f\u001a\nrH\u00014\u0262dw\fQY\u001c\r.Y\u0007[";
        objectArray[78] = "\u00020K\u00159\u001dN\u007fH\t]\u0017R&+B'\u000f\b|R@eJ\\@\u0012\u0001 I\u000f9\u0010Ce\u001d3yQ\u0006fNJ{\u0013C2r";
        objectArray[79] = "HOo\u0002\u0018\u0012\u001dMf\r \u0449s\u0018\"]GANI/\bOqM\ne\\@\u0016L\u000f'X H\u0019MdYJ\u000f\u000b\bffX\u000e\bK\u007f\u0019L\u0018C\t\u001e";
        objectArray[80] = "\u0001$3+c[\u001f#w/\fW\u001a6\t*sAC;v>e\n\u0001Z";
        objectArray[81] = "Kt7Y!>\u001aybQ\u0011lJ4BYw\u007f}%jR|yJ2\fD!aF(`\u0001)s\u001fH";
        objectArray[82] = "F\\\u0001H<'\u000e\\F]cB\u0013\rEDa8\u007f]\u0007\u0019cr\u001a\u0015\u0007^v-\u007f";
        objectArray[83] = "{Fklm{.Mz\u000f`0\bKwjl-9o}ql1(C\u001abgq~K tcv//#e81zEdw}3E\u0016p6{t/QbsyK\u007f\u0013*2g$}\u0016cv\u0001";
        objectArray[84] = "s\u0004Pd$Im\u0003\u0014`KDt\u0013\u0015G&Cr\u0013\fr/E\u000eC\u0000$1\u0017d\u0004\u0012a3(7\u0010SgtBp\u0002\u0016eK\u0011dC\u0010\"!Vv\u0006\u0012\u001drB7\u0000Uw5Pr\u0002j$1U5F\u0013&s\u0010az\u0012b0\u0017o\u0005\u0006t{U\u000e";
        objectArray[85] = "\u0007\u0001N\u0004ff\u0015\u0003R\u0011Y\u0518mS\u0013\u0019g'WBA\u0011c";
        objectArray[86] = "/`\u0013]\u0011\u0001zk\u0002>\u0016Vwr\u001f[\u0010tvt\u0019S6Upb\u0001>D[(s]T\u0003Imqb\u0007\u0017\bk6\b@\u0005Mi\t[D\u0000\n-pY\u0006E^\u00113^\u000e@W~1[G\u00041";
        objectArray[87] = "\u0017)h\tF/\t.,\r)\"\u0010>-*D%\u0016>4\u001fM#jn8ISq\u0000)*\fQNS=k\n\u0016$\u0014/.\b)w\u0000n(OC0\u0012+*p\u0010$S-m\u001aW6\u0016/R\u0014\u0014-\u0014>m\u001dJr\u0013Wk\nTuV.iH\u0011!jn(\r\u0012r\u0013ljHFN\u0012()OH1\u0006>b\r)";
        objectArray[88] = "f(RMST3*[Bk\u0162]\u007f\u001f\u0012\f\u0007`.\u0012G\u00047cmX\u0013\u000bPbh\u001a\u0017k";
        objectArray[89] = "Oty2\u001dbQs=6roHc<\u000f\u0013e_\nz!Ky\r`=3\u000e{23)r\b<Xt;7\n\u0003\u000b`z1MiLr?3r:X39t\u0018}Jv;K\u0016>Qt*t\u001f`\u000esCr\b~\t6:pJ;]\n;4\t<Su/\"B~2";
        objectArray[90] = "Ht:]md\u0003\";\u0007z\u0001\u03b9N>]9;\u0018+u\u000b8a\u000f";
        objectArray[91] = ";\u0010ot\f\u0000j\u001d:|<R:P\u000foUG+}T*V\u0004-\u0013>mDA/,";
        objectArray[92] = "\u0005RpM\u0007/\u001e\u0012c\u0007e<\r\u0011[\u0011\u00009\r\u0017e|\u0004m\r\u0000 \u0012T-PU\u001e";
        objectArray[93] = "9>8\u0017\u0010x`kn\u0015u\u0234\u0005`o\u0011\r/lny\u000bL";
        objectArray[94] = "\u0015\r=\u0010\u0015<\u001b\u001b'Q+:\u001a\u001d\t\tG)\u0017ao\u0002\u0012/H\u000b(\u0010W-w";
        objectArray[95] = "rB\"\u001blS\"\nf\u0000\u0002C!\u0007\u0001\u000ekH!\u0017\u001a\bcC,\u0007Z\\h\u00156D0\u001bzP4{";
        objectArray[96] = "nUn.f\u000eyY){\u0003HyAQ~\u007fJ\u007fI\u0014goJ'\\*pc\rr9";
        objectArray[97] = "cLd<w\u00146Nm3O\u055eX\u0012*6~\u0015$\tj%4w Mt41M6\u0017ueO\u000f'\f*90\u001b1GhX";
        objectArray[98] = "oI\u0010f\u0014\u001d}K\fs+\u008e\u0005\r\u001c!Q\u001f9\u001aI N";
        objectArray[99] = "\u0015B[\u001b@;ISZYp8\bEMG\u000bUATV_K6\u001b\u0005\u001b_poM\b\u0019E\u001fmHA]#";
        objectArray[100] = "\u001c\u001d&zq1\u000e\u001f:oN\u01b4vY*=43JN\u007f<+";
        objectArray[101] = "QrJ\u001fGB\u0000\u007f\u001f\u0017w\u0010P2*\u001e\u001e\u0007e)\u0010\u001e\u000b\u007f\u00030\nB\u0017\u0018\u00025HFw";
        objectArray[102] = "[|!wNu\u001fd!wt\u052a!t,t\bp\u001e04t\b";
        objectArray[103] = "d\n/\u000e\u0016^e\u000fm\nvHZM>\r\f\u00060\n,H\u000e";
        objectArray[104] = "^n-\u00070*A:>TB(P&+mr\"O*l\u000e(s\u0002*W";
        objectArray[105] = "D\u001f8l:E\u0004R`*a+\u0541#b.!\u0010AZ`ldD}[$/cJ\u0002O2d!+";
        objectArray[106] = "'Vl\u0014\u000e)v[9\u001c>{&\u0016\u0006s\u0007~r\u0010h\u0019@l7\u0012W";
        objectArray[107] = "2d\t\u001cYCgf\u0000\u0013aZd9\u0014\u0015\u001bmm2\u001d\u0015\u0007\\r_\u0007\u0000_G4#\u0017\t\u0018\u0018\tf\u0012A\u001b\u001fc!\u0000\u0004\u0019 05A\u0002^Jw'\u0004\u0000aXv$G\u0019\u001eL`o\u0005x";
        objectArray[108] = "-5\u0017_I@mxO\u0019\u0012.\u04cd\t\f\u0018T\u0011uv\u0018\u000e\u001fS\u0014";
        objectArray[109] = ";.\u0018q[ln,\u0011~c\u0122\u0000yU.\u0004?=(X{\f\u000f9\u007fPo\\e~m\u0015mc6j,\u0013*\tqxi\u0011\u0015Zu}.UlX78zi/_?=s\u0006-Zvy\u0015";
        objectArray[110] = "\u0016;2\u0015\u0014UG6g\u001d$\u0007\u0017{@\u0016E\u0007\u001cbd\u0014Xh\u001e}vJ\u0014\u0006Blw\b$";
        objectArray[111] = "\u0005\u000e\u0014QwMUFPJ\u0019]VK7DpVV[3NuN[7UE H\u0004]\u0012WeJ;";
        objectArray[112] = "4Q$\u0019\u001dI+\u00057JoM>\u0012\u0018\u001e\u001fQWSbCRK8Qg\n\u0016-";
        objectArray[113] = "\u001deG\f\r\tO;QI0\u0446!3QH\u000bDX1\u0013\r_x";
        objectArray[114] = "dbO|LLw#H) Cp@H6APj|JM\u001a\u001e;'C\"\u0018\u001brc%";
        objectArray[115] = "\u001c\u0019e>\")\u0007J$}R\u040f{T{:(`\u0014]x{o";
        objectArray[116] = "\u00146eU\u000f;\u0014:)Y3%\u0019;Y\u000fU6.*q\u0004^0\u0019=\u0017\u0012\u0003(\u0015'{W\u000b:LG";
        objectArray[117] = "\u001c%\u0006,'h@4\u0007n\u0017L?\u0003%SRQ<\u00127H\u0017b\u0002 A$y>\u0013!\u0003";
        objectArray[118] = "XC\u001bToC\rA\u0012[WA\u00185\u000e]2M\u0005\u0004*W)M\u0019\u0015\u00060;\u001cX\u001fZ\rj\u0011\r\u0017j\t=\u0019\u0019G\u0000N/\\\u001bxSZnZ\\\u0012\u0014H+XcBV\u0000jF\f@SI. ";
        objectArray[119] = "\r7hj\u007f_\f2*n\u001f_I%r6v\\3pi-$\u0004Jr+hp8";
        objectArray[120] = "\u0003\u000e\u007f@(uR\u0003*H\u00183\u0002N\u0015'!\"VH{Mf0\u0013JD_g3PS;Kqx\u00122";
        objectArray[121] = "\u0017c[J)>CbO\u0010I8\u001erZ\n1>\u001cgK\u001d\u0002>\u001ciMpp#\u00055\u000b\tra@a7I3$C2NKqa\u0017\u000e\u000e\u001ap#GdI\b5!x7M\rre\u00015\u000fH&Y";
        objectArray[122] = "x\u0015Mn,J-\u0017Da\u0014\u022fC\u0014\u0000:)O,\u0016\u0005sm";
        objectArray[123] = "]?=zQ \u0016`4=n&\u0001~,f\u0002\u0014P?t;nz\u0016\u007fw=\u0017xT:#\u0001";
        objectArray[124] = "N5j\u0001%^\u0001<k\bW\u0004R21\u001f;6\u0006s`Hha\u000es \u0003h\u0002E,)DWXE3jD.Z\u0007v>xm]\u000fs7\u0017oXF7Q";
        objectArray[125] = "VqeE'\u0006DsyP\u0018\u057d<5i\u0002b\u0004\u0000\"<\u0003}";
        objectArray[126] = "d;&\u00171*19/\u0018\t\u0170_lkHnyb=f\u001dfIfjn\t6#!x+\u000b\tp59-Lc7'|/s3uo=1\u001c1p&yW";
        objectArray[127] = "gT[/M4b\b\u00143,5dOz8H'd3\u001di\u001259VUiU f3";
        objectArray[128] = "GnsMZp\u0012=|W\u001c\u000f\u0011;~}\ni\u0012;xJ\u001d\u000f\u0003(8^\bn\u001d/|Zg";
        objectArray[129] = "/:\u0017l{x~7BdK>.z|\u000br/z|\u0013a5=?~,s4>|gSg\"u>\u0006";
        objectArray[130] = "`5L{Cv18\u0019ss*wI\u0010b\u001e1aew%\u0019rv6\u001db\u000b7t\tNvJ13c\td\u000f3\f3K,N-c1Ne\nK";
        objectArray[131] = "b\\RVg\\9\u000f\u0000SX\b?\u001da[<\u001a?a\u000f^*\u001bi\u0002U\u000fg\u001bR";
        objectArray[132] = "N <,\\\u0013\u0005\u007f5kc\u0015\u0012a-0\u000f'C!}icI\u0005`vk\u001aKG%\"W";
        objectArray[133] = "zATx\u0013\u001ejH\u0013'.\r\u007fP\u0012\u007fO\t~9S#\u0010\u000e:HV%VZ{9";
        objectArray[134] = "NB:\t\u001f1\\@&\u001c \u04fc$\u00066NZ3\u0018\u0011cOE";
        objectArray[135] = "{\u0019Xb\u0006H*\u0014\rj6\u0014li\u0019lY\u001avC\f\u0005\fI'\u0018\u0005j\u000eLn\\c";
        objectArray[136] = "\u0019V\u0019rvUI\u0016D'H@\u0019\u001a\u0019\u001fqA\u0005SHfs\u0003@\u0007t";
        objectArray[137] = "`#h)fRrigpY_m~f%\u000e\b2#=I\"M~od/?Vv\u007f";
        objectArray[138] = "cyZ@\u0005\u0004p8]\u0015i\u000bwAW\u000f\u0004\u0010amw\u000f\u0004\u0010Mg\\\u0010\u0002\u0003pfJqP\u00005{\u000f\u001b\u0017\u0012py0H\u0003Sv>Z\u000f\u0011\u0016t\u0001\nMYWjn\bH\u0010\u0013\f";
        objectArray[139] = "VA9B\u0017!\u0006\u0001d\u0017).K\u0012.FU(M\u007f7\u0017S%E\u001b(C@v7";
        objectArray[140] = "\u0010\b\u0015`Dg_XLf\u007f4\b\u001fCd\u0012\u0006\u0006\u0006Tm\u007fa\u0005[S?\u0015&\u0017\u001eQ\u0000";
        objectArray[141] = "NCC\u0018bz\u0017\u0016\u0015\u001a\u0007i\u001f\u0019\u0014\u0018}\u0013\r\u0007F\u0012:o\u001d\u000e\u0001M\u0007*\u0018F\u0002Jmm\n\u0003\u0000u>yK\u0005G\u001fyk\u000e\u0007x\rxhM\u001e\u0007\u0019n#\u000f\u007f";
        objectArray[142] = "\b#\u000fs\ra\u0013pN0}\u048don\u0011w\u0007(\u0000g\u00126@";
        objectArray[143] = "H8=lHyB;x>-{D FadiB1as-3U.{4Ni\u0004c{\u000f\u001doK <lG>\u0006 \u0007?AqEgde\u0010<E\\";
        objectArray[144] = "i-+f#\u0018rm8,A\u000ban\u001a6-\u0018l\u0012|=x\u001e3x;/=\u001c\f";
        objectArray[145] = "K]PgbC\u000fEPgX91SC \"\u0005\rD\u0016!=";
        objectArray[146] = "\u000b\u001a\u0006N,5KW^\bw[\u0141&\u001d\t1dSY\t\u001fz&2";
        objectArray[147] = "c\u0001\u0010jx>}\u0006Tn\u00173d\u0016UXv%u\u001bG\u0013.5'\u0005\u0015yi'b\u0007**}fd@@mo#f\u007f\u0013y.%!\u0015Tkk'\u001eFPn,cgD\u0012+x_f\u0000Q,v r\u0016\u001an\u0017";
        objectArray[148] = "#x2\"\b\u000f\"}p&h\u0016tb4u\u0013h\"f+'\u0005\u0016&v%th";
        objectArray[149] = "\u0007t\u007f\t@1\u001c4lC\"\"\u000f7QUC\"\u00027\u0011\u0001Ht\u0018t{FZ1\u001aK";
        objectArray[150] = "`\u0003X;<Up\n\u001fd\u0001Qx\u0000\u000b\\qEeB\u0003bfI\"\u0017f";
        objectArray[151] = "ng\u001e\u0011C'dd[C&2r\u007f$BJ/c8G\u0018\u001bbc\u0003\u0014\u001eT!$`NO\u0019!\u001f";
        objectArray[152] = ")x|\b\tjxu)\u000098(8\u001c\u0004P3(D~\u0005\u0000-z.9\u0017E/E";
        objectArray[153] = "[$\u001b3\u007f^\u000bdFfA_Wfvg;M\u0001&\u000fey\bU\u001aF23L\u0001y\u001cc~L:";
        objectArray[154] = "do3W\u0017\u0011ejqSw\u0006Z(\"T\rI0o0\u0011\u000f";
        objectArray[155] = "<CDDB\u000bp\fGX&\u001ftIX*\u001f\u000e4I\u001b@X\u001cqK$\u0013L]w\fNT^\u0018u3";
        objectArray[156] = "\u007f\\MV{Ea[\tR\u0014Eyh\nNpHcD\u0018/.\u00182\u001f\u0011@,\u001d{[w";
        objectArray[157] = "z\u0015,\u001fxZh_#FG\\{Y&\u0018+n,\u001fxO|9'\u00187\u0004xZlG>CG";
        objectArray[158] = ")GU\u0007_?>K\u0012R:}#BIE^h%F/Z\u0007b'B\u0010SY= +K\u0003Y\u007f0\u0014B]\u0006xY\u0012\u0012QVj9F\u0011@ElY";
        objectArray[159] = "WVk\u0007\u000eO\u0002Tb\b6\u043el\u001c~YUI\u0016\u0016}\u001c\u0007";
        objectArray[160] = "\nUj{'|\u001cQm*C)\nO\u0000@z,^Io*=>\u001bKP";
        objectArray[161] = "`\u0018\u001eV\u0005p$\u001bIH\u0000\t6N\rr\u0004h2@>D\u0001I0E\u001d]\rsY\u001aL_\u0005o=\u001b\u0017V\ndY";
        objectArray[162] = "Z\u0017z\u0012L\u001dM\u001b=G)[W\u0000`n@_P\u001ap+YOPBe\u0015NC\u0017\u0017\u0000";
        objectArray[163] = "8l;`PE8`wll[5a\u00049\u0001Q5{5&lUfp$c\u0002\u0005&-q]";
        objectArray[164] = "\u0010D-F\u007f\u001cSWy\u001dC^\tL?\u0019/i\u0013B=7*N\nD8\u001a>C\u0005+xAs\u0018\u000fDzD:\\i";
        objectArray[165] = "RX\u000fd\"]\u000eI\u000e&\u0012yq~,\u001bWdlc?\u001cN3RX\u000fd\"]\u000eI\u000e&";
        objectArray[166] = "g\u000e\u001b\\}X'CC\u001a&6\u04092AXx\u000e8\\\u0001\u0015 Hc";
        objectArray[167] = "S-j=]@\u001fbi!9F\b&\njS\u0016\u0018b`-AS\u001a]39\u0000U]7t+EWb";
        objectArray[168] = "3kLN9x!!C\u0017\u0006u>6BBQ\"`a\u001a.?%9`]H`jfcK";
        objectArray[169] = "0>\u001b=(Ne5\n^%\u0005C1\u00034 \u0013bW\u00078~Ejm\u0011<y\u0014\u000emVny\u0018aoS'=~";
        objectArray[170] = "sm?]\b4rh}Yh\u000f\nK\u0013,%\u0015\u0011^\u001egV-6)$\u0000W(t-";
        objectArray[171] = "b&;\u0016^$8(kE#-id\u0015CB-ddU\u0017I{~'?P[>|\u0018";
        objectArray[172] = "w`|v\u0001wuuzcgnzpBz\u0003rq\f%i\u001a4 u'+_`\u001c";
        objectArray[173] = "\u0016\u0016k\u0016\u000ft\b@y\u0015~`\u0018\u0006m\f\u0005wu\u0019>\u001b\u0013$\u001bI~FF\u001a\u0014Fm\u001b@tD\u00060N~";
        objectArray[174] = "Nw\u007f\u0015${\u001fz*\u001d\u0014)O7\u001f\u000e}<^\u001bDK~\u007fXt.\fl:ZK";
        objectArray[175] = "zh\u0015;rphj\t.M\u0111\u0010>\u001283j~;Nw/";
        objectArray[176] = "M6W-\u0015\t\u00184^\"-\u051fva\u001arJZK0\u0017'Bj\u000er]vL\u0015\u001ad\u00164-";
        objectArray[177] = "e<\u0006TZ`0>\u000f[b\u02b8^j\u0011\nYgd|\u0015\r\b";
        objectArray[178] = "jF\tMPBx\f\u0006\u0014oOg\u001b\u0007A8\u00189K^-\u0011Ke\u0004Z\u0014\u0013PcF";
        objectArray[179] = "ITQhT`\u0015EP*diWBO6\rj-\u0017T-_2T\u0015\u0016h\u000b\u000e";
        objectArray[180] = "JW0~\u0017L\\\r1/i\u001fY\u0006<j\u0015v\u0002\u0001#nR\u0015XPnni\u000eM\u0016ns\u0016\u001a[],\u0012";
        objectArray[181] = "-\u0001k\u0005u\u0000,Zb\n~d{Qq.t\u0002hf`\u0006\u007f\tnQw`iTv]m\f,\\d\u0004\r";
        objectArray[182] = "HM\u001d\u0011\u001aq\u0019@H\u0019*#I\rvv\u0013&\u001d\u000b\u0019\u001cT4X\t&";
        objectArray[183] = "S\u001fpEPr\u0006\u0014a&Y%\u0010\rlmX#\u0006\u0015lJ<{\u0007O{\u0019V<\u0015\ny&\u0005(T\f>LB:\u0011\u000e\u0001\u001fF?VJx\u001d\u0004z\u0002v;\u001a\f\u007f\u000b\u00199\u001fE;m";
        objectArray[184] = "#(nq[,qvx4f\u01b3\u001f~x5]af|:p\t]";
        objectArray[185] = "\u007f.y'\u0004F7.>2[#){;\u0012{iF/=5\u000f\u001f?-\u007fp[#";
        objectArray[186] = "uZ:?v8/Tjl\u000b1~\u0018\u000bfg\"sdmm2$,\u000e*\u007fw&\u0013";
        objectArray[187] = "sUu*\u007f\u001d \u0000n)1'\u0419l\u007fr!\u0019pVn )\u001d";
        objectArray[188] = "o}m'\u0001\re~(ud\rsa3-\u000f\u001a\u001e);6\u0018L}sj{\u0018w.u%8_\u0014t$h8dGrk+\u007f\u0007\u001d#&+D";
        objectArray[189] = "b #\u001b`rt$$J\u0004'b:H =\"6<&Jz0s>\u0019";
        objectArray[190] = "xc:;\r\u000f/yi=b\u0013\u007f\u0012<6\b\u0016+q.|\u0007O";
        objectArray[191] = "\fvXoP1YtQ`h\u01b17tC2\u0012m]3Qw\u0010R\u000e'\u0010qW8I5Ush?Qw\u0012oR)UpC\u000b";
        objectArray[192] = "\u000f2-qn\u0019^?xy^_\u000erMp7\\;iwp\"$]pm,>C\\u/(^\\\u001cu)w!H\n>k\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[193] = "%L_addpNVn\\n\u001eJO}%jl\bAhg\u0007#\u0016V|1ua\u0018C>\\";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HudHandlerBaseImpl.q(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                HudHandlerBaseImpl.m[n] = clazz = Class.forName(p[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = HudHandlerBaseImpl.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HudHandlerBaseImpl.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = HudHandlerBaseImpl.q(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = HudHandlerBaseImpl.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudHandlerBaseImpl.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudHandlerBaseImpl.i(clazz3, string2, clazz2)) != null) {
                    HudHandlerBaseImpl.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudHandlerBaseImpl.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudHandlerBaseImpl.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudHandlerBaseImpl.r(851960170086185L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = HudHandlerBaseImpl.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HudHandlerBaseImpl.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = HudHandlerBaseImpl.q(l, l2);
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
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = HudHandlerBaseImpl.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudHandlerBaseImpl.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudHandlerBaseImpl.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudHandlerBaseImpl.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudHandlerBaseImpl.r(851960170086185L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudHandlerBaseImpl.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudHandlerBaseImpl.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudHandlerBaseImpl.r(851960170086185L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00c2' || c == '\u00d2' || c == '$') {
                field = HudHandlerBaseImpl.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HudHandlerBaseImpl.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HudHandlerBaseImpl.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HudHandlerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HudHandlerBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HudHandlerBaseImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

