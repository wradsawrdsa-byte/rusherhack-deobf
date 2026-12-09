/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package org.rusherhack.client.api.ui.hud;

import com.google.common.collect.ImmutableList;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class HudHandlerBase
extends ElementHandlerBase<HudElement> {
    private IFontRenderer field48;
    public boolean shouldResortLists;
    private static Setting[] field558;
    private static final long b;
    private static final Object[] k;
    private static final String[] l;

    @Override
    public void renderElement(HudElement iDraggable, RenderContext renderContext, double d, double d2) {
        block20: {
            boolean bl;
            long l;
            block22: {
                block21: {
                    CallSite callSite;
                    block19: {
                        IDraggable iDraggable2;
                        IDraggable iDraggable3;
                        block18: {
                            CallSite callSite2;
                            block17: {
                                IDraggable iDraggable4;
                                CallSite callSite3;
                                block15: {
                                    block16: {
                                        l = b ^ 0x346011C1E454L;
                                        HudHandlerBase hudHandlerBase = iDraggable3;
                                        iDraggable3 = iDraggable;
                                        iDraggable = hudHandlerBase;
                                        callSite3 = HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-2183767220190376916L, (long)l);
                                        callSite = HudHandlerBase.c("r", (long)-2184899607459853382L, (long)l);
                                        iDraggable4 = iDraggable;
                                        CallSite callSite4 = HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2184183721416270496L, (long)l);
                                        try {
                                            try {
                                                HudHandlerBase.c("\u00c7", (Object)callSite3, (long)-2183480941021059022L, (long)l);
                                                HudHandlerBase.c("\u00c7", (Object)callSite3, (float)((float)HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2181584372008401268L, (long)l)), (float)((float)HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2182687563891239284L, (long)l)), (long)-2183601197512359593L, (long)l);
                                                HudHandlerBase.c("\u00c7", (Object)callSite3, (float)((float)callSite4), (float)((float)callSite4), (long)-2183347334675451924L, (long)l);
                                                if (callSite == null) break block15;
                                                if (HudHandlerBase.c("\u00c7", (Object)iDraggable4, (long)-2181130293817408591L, (long)l) == false) break block16;
                                            }
                                            catch (class_151 class_1512) {
                                                throw HudHandlerBase.c("r", (Object)class_1512, (long)-2183750048405738416L, (long)l);
                                            }
                                            callSite2 = callSite3;
                                            HudHandlerBase.c("\u00c7", (Object)iDraggable, (Object)iDraggable3, (Object)renderContext, (double)d, (double)d2, (long)-2185892109439657279L, (long)l);
                                            break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw HudHandlerBase.c("r", (Object)class_1513, (long)-2183750048405738416L, (long)l);
                                        }
                                    }
                                    iDraggable4 = iDraggable;
                                }
                                HudHandlerBase.c("\u00c7", (Object)iDraggable4, (Object)iDraggable3, (Object)renderContext, (double)d, (double)d2, (long)-2180789312450844588L, (long)l);
                                callSite2 = callSite3;
                            }
                            try {
                                try {
                                    HudHandlerBase.c("\u00c7", (Object)callSite2, (long)-2182972444991526732L, (long)l);
                                    iDraggable2 = iDraggable3;
                                    if (callSite == null) break block18;
                                    if (!(iDraggable2 instanceof ListHudElement)) break block19;
                                }
                                catch (class_151 class_1514) {
                                    throw HudHandlerBase.c("r", (Object)class_1514, (long)-2183750048405738416L, (long)l);
                                }
                                iDraggable2 = iDraggable3;
                            }
                            catch (class_151 class_1515) {
                                throw HudHandlerBase.c("r", (Object)class_1515, (long)-2183750048405738416L, (long)l);
                            }
                        }
                        iDraggable3 = (ListHudElement)iDraggable2;
                        try {
                            if (HudHandlerBase.c("\u00d0", (Object)iDraggable, (long)-2181054741034174704L, (long)l) != false) {
                                HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2182275477645873635L, (long)l);
                            }
                        }
                        catch (class_151 class_1516) {
                            throw HudHandlerBase.c("r", (Object)class_1516, (long)-2183750048405738416L, (long)l);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block20;
                            if (HudHandlerBase.c("r", (long)-2184622864959626908L, (long)l) == false) break block21;
                        }
                        catch (class_151 class_1517) {
                            throw HudHandlerBase.c("r", (Object)class_1517, (long)-2183750048405738416L, (long)l);
                        }
                        bl = false;
                        break block22;
                    }
                    catch (class_151 class_1518) {
                        throw HudHandlerBase.c("r", (Object)class_1518, (long)-2183750048405738416L, (long)l);
                    }
                }
                bl = true;
            }
            HudHandlerBase.c("r", (boolean)bl, (long)-2184414236968548289L, (long)l);
        }
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl;
        block6: {
            boolean bl2;
            block7: {
                PanelHandlerBase<?> panelHandlerBase;
                block8: {
                    long l = b ^ 0x1C55BA102EC1L;
                    HudHandlerBase hudHandlerBase = this;
                    HudHandlerBase hudHandlerBase2 = hudHandlerBase;
                    bl2 = super.keyTyped(n, n2, n3);
                    PanelHandlerBase<?> panelHandlerBase2 = hudHandlerBase2.getHudManagerPanel();
                    Setting[] settingArray = HudHandlerBase.field128();
                    try {
                        try {
                            try {
                                bl = bl2;
                                if (settingArray == null) break block6;
                                if (bl) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.a(class_1512);
                            }
                            panelHandlerBase = panelHandlerBase2;
                            if (settingArray == null) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.a(class_1513);
                        }
                        if (panelHandlerBase == null) break block7;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.a(class_1514);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                bl2 = panelHandlerBase.keyTyped(n, n2, n3);
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public void tick() {
        HudHandlerBase hudHandlerBase;
        block3: {
            ElementHandlerBase elementHandlerBase;
            block2: {
                long l = b ^ 0x18E4A04B0512L;
                Setting[] settingArray = HudHandlerBase.field128();
                hudHandlerBase = elementHandlerBase2;
                ElementHandlerBase elementHandlerBase2 = hudHandlerBase.getHudManagerPanel();
                elementHandlerBase = elementHandlerBase2;
                try {
                    if (settingArray == null) break block2;
                    if (elementHandlerBase == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                elementHandlerBase = elementHandlerBase2;
            }
            elementHandlerBase.tick();
        }
        super.tick();
    }

    public HudHandlerBase(boolean bl) {
        super(bl);
        HudHandlerBase hudHandlerBase;
        long l = b ^ 0x2614AD5FBBBEL;
        boolean bl2 = bl;
        HudHandlerBase hudHandlerBase2 = hudHandlerBase = this;
        hudHandlerBase2.field48 = null;
        hudHandlerBase2.shouldResortLists = 5 >> 3;
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block12: {
            long l = b ^ 0x78C73625ACA6L;
            CallSite callSite = HudHandlerBase.c("r", (long)-6242022321405344952L, (long)l);
            Object object = callSite5;
            CallSite callSite2 = HudHandlerBase.c("\u00c7", (Object)object, (long)-6249103246051213512L, (long)l);
            if (callSite2 != null) {
                CallSite callSite3;
                block10: {
                    CallSite callSite4;
                    block11: {
                        HudHandlerBase hudHandlerBase = object;
                        CallSite callSite5 = HudHandlerBase.c("\u00c7", (Object)hudHandlerBase, (long)-6243953171919588988L, (long)l);
                        CallSite callSite6 = HudHandlerBase.c("\u00c7", (Object)hudHandlerBase, (long)-6248003501821174486L, (long)l);
                        HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-6249870452952578850L, (long)l);
                        callSite3 = callSite4 = HudHandlerBase.c("\u00c7", (Object)callSite5, (long)-6250460666790127483L, (long)l);
                        try {
                            try {
                                if (callSite == null) break block10;
                                if (callSite3 != false) break block11;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.c("r", (Object)class_1512, (long)-6249995445864700766L, (long)l);
                            }
                            HudHandlerBase.c("\u00c7", (Object)callSite5, (Object)HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-6242157310442764380L, (long)l), (Object)callSite6, (long)-6244059306867493065L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.c("r", (Object)class_1513, (long)-6249995445864700766L, (long)l);
                        }
                    }
                    try {
                        HudHandlerBase.c("\u00c7", (Object)callSite2, (Object)renderContext, (double)d, (double)d2, (long)-6242737808983558620L, (long)l);
                        if (callSite == null) break block12;
                        callSite3 = callSite4;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.c("r", (Object)class_1514, (long)-6249995445864700766L, (long)l);
                    }
                }
                try {
                    if (callSite3 == false) {
                        HudHandlerBase.c("\u00c7", (Object)callSite5, (long)-6243079930554000260L, (long)l);
                    }
                }
                catch (class_151 class_1515) {
                    throw HudHandlerBase.c("r", (Object)class_1515, (long)-6249995445864700766L, (long)l);
                }
            }
            HudHandlerBase.c("\u00c7", (Object)object, (Object)renderContext, (double)d, (double)d2, (long)-6248623503897626128L, (long)l);
        }
    }

    public PanelHandlerBase<?> getHudManagerPanel() {
        long l = b ^ 0x298D1A18613BL;
        return RusherHackAPI.getThemeManager().getDefaultTheme().getHudHandler().getHudManagerPanel();
    }

    @Override
    public void mouseMoved(double d, double d2) {
        HudHandlerBase hudHandlerBase;
        block3: {
            ElementHandlerBase elementHandlerBase;
            block2: {
                long l = b ^ 0x3295D9921771L;
                Setting[] settingArray = HudHandlerBase.field128();
                hudHandlerBase = elementHandlerBase2;
                ElementHandlerBase elementHandlerBase2 = hudHandlerBase.getHudManagerPanel();
                elementHandlerBase = elementHandlerBase2;
                try {
                    if (settingArray == null) break block2;
                    if (elementHandlerBase == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                elementHandlerBase = elementHandlerBase2;
            }
            elementHandlerBase.mouseMoved(d, d2);
        }
        hudHandlerBase.consumeMouseMove(d, d2);
    }

    @Override
    public void setDefaultPositions() {
        block3: {
            ElementHandlerBase elementHandlerBase;
            block2: {
                long l = b ^ 0x70B774DC46EFL;
                Setting[] settingArray = HudHandlerBase.field128();
                HudHandlerBase hudHandlerBase = elementHandlerBase2;
                ElementHandlerBase elementHandlerBase2 = hudHandlerBase.getHudManagerPanel();
                elementHandlerBase = elementHandlerBase2;
                try {
                    if (settingArray == null) break block2;
                    if (elementHandlerBase == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                elementHandlerBase = elementHandlerBase2;
            }
            elementHandlerBase.setDefaultPositions();
        }
    }

    public Color getBackgroundColor(HudElement iDraggable, double d, double d2) {
        long l = b ^ 0x2E32708AA6B5L;
        HudHandlerBase hudHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = hudHandlerBase;
        return RusherHackAPI.getHudManager().getBackgroundColor();
    }

    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block6: {
            boolean bl2;
            block7: {
                PanelHandlerBase<?> panelHandlerBase;
                block8: {
                    long l = b ^ 0x4468F2590683L;
                    HudHandlerBase hudHandlerBase = this;
                    HudHandlerBase hudHandlerBase2 = hudHandlerBase;
                    bl2 = super.charTyped(c);
                    PanelHandlerBase<?> panelHandlerBase2 = hudHandlerBase2.getHudManagerPanel();
                    Setting[] settingArray = HudHandlerBase.field128();
                    try {
                        try {
                            try {
                                bl = bl2;
                                if (settingArray == null) break block6;
                                if (bl) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.a(class_1512);
                            }
                            panelHandlerBase = panelHandlerBase2;
                            if (settingArray == null) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.a(class_1513);
                        }
                        if (panelHandlerBase == null) break block7;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.a(class_1514);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                bl2 = panelHandlerBase.charTyped(c);
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x6A8512B5A867L;
        return RusherHackAPI.fonts().getHudFontRenderer();
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        boolean bl;
        block6: {
            boolean bl2;
            block7: {
                PanelHandlerBase<?> panelHandlerBase;
                block8: {
                    long l = b ^ 0x523BEAB7CC8BL;
                    HudHandlerBase hudHandlerBase = this;
                    HudHandlerBase hudHandlerBase2 = hudHandlerBase;
                    bl2 = hudHandlerBase2.consumeMouseScroll(d, d2, d3);
                    PanelHandlerBase<?> panelHandlerBase2 = hudHandlerBase2.getHudManagerPanel();
                    Setting[] settingArray = HudHandlerBase.field128();
                    try {
                        try {
                            try {
                                bl = bl2;
                                if (settingArray == null) break block6;
                                if (bl) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.a(class_1512);
                            }
                            panelHandlerBase = panelHandlerBase2;
                            if (settingArray == null) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.a(class_1513);
                        }
                        if (panelHandlerBase == null) break block7;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.a(class_1514);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                bl2 = panelHandlerBase.mouseScrolled(d, d2, d3);
            }
            bl = bl2;
        }
        return bl;
    }

    /*
     * Loose catch block
     * Could not resolve type clashes
     */
    public void renderPrimitiveHudElement(HudElement iDraggable, RenderContext renderContext, double object, double object2) {
        reference v6;
        CallSite callSite;
        long l;
        block17: {
            CallSite callSite2;
            reference var12_8;
            CallSite callSite3;
            block18: {
                CallSite callSite4;
                block13: {
                    block14: {
                        l = b ^ 0x5BEF8746DBC5L;
                        HudHandlerBase hudHandlerBase = iDraggable2;
                        IDraggable iDraggable2 = iDraggable;
                        iDraggable = hudHandlerBase;
                        IDraggable iDraggable3 = iDraggable2;
                        callSite = HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2433590297160300825L, (long)l);
                        callSite3 = HudHandlerBase.c("\u00c7", (Object)iDraggable3, (long)-2432028975668505264L, (long)l);
                        var12_8 = HudHandlerBase.c("\u00c7", (Object)callSite, (long)-2440172494946095130L, (long)l);
                        callSite2 = HudHandlerBase.c("\u00c7", (Object)iDraggable, (Object)iDraggable2, (double)object, (double)object2, (long)-2439978408404155447L, (long)l);
                        callSite4 = HudHandlerBase.c("r", (long)-2432855373276761045L, (long)l);
                        if (callSite4 == null) break block13;
                        try {
                            block19: {
                                if (var12_8 != false) break block14;
                                break block19;
                                try {} catch (Throwable throwable) {
                                    throw HudHandlerBase.c("r", (Object)throwable, (long)-2440760330745310271L, (long)l);
                                }
                            }
                            HudHandlerBase.c("\u00c7", (Object)callSite, (Object)HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-2432992908168597305L, (long)l), (Object)callSite3, (long)-2433203787015159724L, (long)l);
                        }
                        catch (Throwable throwable) {
                            throw HudHandlerBase.c("r", (Object)throwable, (long)-2440760330745310271L, (long)l);
                        }
                    }
                    CallSite callSite5 = callSite3;
                    object = HudHandlerBase.c("\u00c7", (Object)callSite5, (Object)HudHandlerBase.c("\u00c7", (Object)iDraggable2, (long)-2438452356516056982L, (long)l), (long)-2433045469030987211L, (long)l);
                    object2 = HudHandlerBase.c("\u00c7", (Object)callSite5, (long)-2437527414817261217L, (long)l) + 2.0;
                }
                try {
                    CallSite callSite6;
                    block15: {
                        block16: {
                            IDraggable iDraggable4 = iDraggable2;
                            CallSite callSite7 = HudHandlerBase.c("\u00c7", (Object)iDraggable4, (long)-2439706792196020732L, (long)l);
                            callSite6 = HudHandlerBase.c("\u00c7", (Object)iDraggable4, (long)-2438202439530862813L, (long)l);
                            try {
                                v6 = callSite7 == object ? 0 : (callSite7 > object ? 1 : -1);
                                if (callSite4 == null) break block15;
                                if (v6 <= 0) break block16;
                            }
                            catch (Throwable throwable) {
                                throw HudHandlerBase.c("r", (Object)throwable, (long)-2440760330745310271L, (long)l);
                            }
                            object = callSite7;
                        }
                        v6 = callSite6 == object2 ? 0 : (callSite6 > object2 ? 1 : -1);
                    }
                    try {
                        if (callSite4 == null) break block17;
                        if (v6 <= 0) break block18;
                    }
                    catch (Throwable throwable) {
                        throw HudHandlerBase.c("r", (Object)throwable, (long)-2440760330745310271L, (long)l);
                    }
                    object2 = callSite6;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            HudHandlerBase.c("\u00c7", (Object)iDraggable, (Object)iDraggable2, (Object)renderContext, (Object)callSite, (double)object, (double)object2, (int)HudHandlerBase.c("\u00c7", (Object)callSite2, (long)-2437793086932347318L, (long)l), (long)-2437045378203857212L, (long)l);
            v6 = var12_8;
            HudHandlerBase.c("\u00c7", (Object)callSite3, (Object)HudHandlerBase.c("\u00c7", (Object)iDraggable2, (long)-2438452356516056982L, (long)l), (double)0.0, (double)0.0, (int)-1, (long)-2432298671544116897L, (long)l);
        }
        try {
            if (v6 == false) {
                HudHandlerBase.c("\u00c7", (Object)callSite, (long)-2432158436220851425L, (long)l);
            }
        }
        catch (Throwable throwable) {
            throw HudHandlerBase.c("r", (Object)throwable, (long)-2440760330745310271L, (long)l);
        }
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block6: {
            boolean bl2;
            block7: {
                PanelHandlerBase<?> panelHandlerBase;
                block8: {
                    long l = b ^ 0x41A380B7DC94L;
                    HudHandlerBase hudHandlerBase = this;
                    HudHandlerBase hudHandlerBase2 = hudHandlerBase;
                    bl2 = hudHandlerBase2.consumeMouseClick(d, d2, n);
                    PanelHandlerBase<?> panelHandlerBase2 = hudHandlerBase2.getHudManagerPanel();
                    Setting[] settingArray = HudHandlerBase.field128();
                    try {
                        try {
                            try {
                                bl = bl2;
                                if (settingArray == null) break block6;
                                if (bl) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.a(class_1512);
                            }
                            panelHandlerBase = panelHandlerBase2;
                            if (settingArray == null) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.a(class_1513);
                        }
                        if (panelHandlerBase == null) break block7;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.a(class_1514);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                bl2 = panelHandlerBase.mouseClicked(d, d2, n);
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public boolean isElementHovered(HudElement iDraggable, double d, double d2) {
        double d3;
        block17: {
            block18: {
                long l = b ^ 0x39A1316A50FAL;
                HudHandlerBase hudHandlerBase = iDraggable2;
                IDraggable iDraggable2 = iDraggable;
                iDraggable = hudHandlerBase;
                IDraggable iDraggable3 = iDraggable2;
                double d4 = ((HudElement)iDraggable3).getStartX();
                double d5 = ((HudElement)iDraggable3).getStartY();
                double d6 = ((ScaledElementBase)((Object)iDraggable3)).getScaledWidth();
                double d7 = ((ScaledElementBase)((Object)iDraggable3)).getScaledHeight();
                Setting[] settingArray = HudHandlerBase.field128();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d == d4 ? 0 : (d > d4 ? 1 : -1);
                                                if (settingArray == null) break block17;
                                                if (d3 < 0) break block18;
                                            }
                                            catch (class_151 class_1512) {
                                                throw HudHandlerBase.a(class_1512);
                                            }
                                            double d8 = d - (d4 + d6);
                                            d3 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                            if (settingArray == null) break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw HudHandlerBase.a(class_1513);
                                        }
                                        if (d3 > 0) break block18;
                                    }
                                    catch (class_151 class_1514) {
                                        throw HudHandlerBase.a(class_1514);
                                    }
                                    d3 = d2 == d5 ? 0 : (d2 > d5 ? 1 : -1);
                                    if (settingArray == null) break block17;
                                }
                                catch (class_151 class_1515) {
                                    throw HudHandlerBase.a(class_1515);
                                }
                                if (d3 < 0) break block18;
                            }
                            catch (class_151 class_1516) {
                                throw HudHandlerBase.a(class_1516);
                            }
                            double d9 = d2 - (d5 + d7);
                            d3 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                            if (settingArray == null) break block17;
                        }
                        catch (class_151 class_1517) {
                            throw HudHandlerBase.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1518) {
                        throw HudHandlerBase.a(class_1518);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1519) {
                    throw HudHandlerBase.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    @Override
    public void initialize() {
        block3: {
            ElementHandlerBase elementHandlerBase;
            block2: {
                long l = b ^ 0x70007A86D010L;
                Setting[] settingArray = HudHandlerBase.field128();
                HudHandlerBase hudHandlerBase = elementHandlerBase2;
                ElementHandlerBase elementHandlerBase2 = hudHandlerBase.getHudManagerPanel();
                elementHandlerBase = elementHandlerBase2;
                try {
                    if (settingArray == null) break block2;
                    if (elementHandlerBase == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                elementHandlerBase = elementHandlerBase2;
            }
            elementHandlerBase.initialize();
        }
    }

    public void renderHudElementBackground(HudElement iDraggable, RenderContext renderContext, IRenderer2D iRenderer2D, double d, double d2, int n) {
        long l = b ^ 0x65771F2A225BL;
        HudHandlerBase hudHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = hudHandlerBase;
        int n2 = n;
        iRenderer2D.drawRectangle(0.0, 0.0, ((ElementBase)((Object)iDraggable2)).getWidth(), ((ElementBase)((Object)iDraggable2)).getHeight(), 1.0f, n2, n2);
    }

    @Override
    public void renderElements(RenderContext renderContext, double d, double d2) {
        block29: {
            CallSite callSite;
            HudHandlerBase hudHandlerBase;
            Object object;
            HudHandlerBase hudHandlerBase2;
            CallSite callSite2;
            long l;
            block23: {
                block24: {
                    int n;
                    HudHandlerBase hudHandlerBase3;
                    block28: {
                        block26: {
                            HudHandlerBase hudHandlerBase4;
                            block27: {
                                CallSite callSite3;
                                block25: {
                                    l = b ^ 0x44FEE6127CB1L;
                                    callSite2 = HudHandlerBase.c("r", (long)8739479155149935455L, (long)l);
                                    HudHandlerBase hudHandlerBase = hudHandlerBase2 = object;
                                    hudHandlerBase = hudHandlerBase;
                                    callSite = HudHandlerBase.c("\u00c7", (Object)hudHandlerBase5, (long)8740987242538394003L, (long)l);
                                    object = HudHandlerBase.c("\u00c7", (Object)hudHandlerBase5, (long)8745319580160396605L, (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (callSite2 == null) break block23;
                                                        if (HudHandlerBase.c("\u00d0", (Object)hudHandlerBase, (long)8745470245137444853L, (long)l) != false) break block24;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw HudHandlerBase.c("r", (Object)class_1512, (long)8742809006463726773L, (long)l);
                                                    }
                                                    HudHandlerBase hudHandlerBase3 = hudHandlerBase2;
                                                    hudHandlerBase3 = hudHandlerBase3;
                                                    callSite3 = HudHandlerBase.c("\u00d0", (Object)hudHandlerBase6, (long)8745677280285270356L, (long)l);
                                                    if (callSite2 == null) break block25;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw HudHandlerBase.c("r", (Object)class_1513, (long)8742809006463726773L, (long)l);
                                                }
                                                if (callSite3 == null) break block26;
                                            }
                                            catch (class_151 class_1514) {
                                                throw HudHandlerBase.c("r", (Object)class_1514, (long)8742809006463726773L, (long)l);
                                            }
                                            hudHandlerBase4 = hudHandlerBase2;
                                            if (callSite2 == null) break block27;
                                        }
                                        catch (class_151 class_1515) {
                                            throw HudHandlerBase.c("r", (Object)class_1515, (long)8742809006463726773L, (long)l);
                                        }
                                        callSite3 = HudHandlerBase.c("\u00d0", (Object)hudHandlerBase4, (long)8745677280285270356L, (long)l);
                                    }
                                    catch (class_151 class_1516) {
                                        throw HudHandlerBase.c("r", (Object)class_1516, (long)8742809006463726773L, (long)l);
                                    }
                                }
                                try {
                                    if (callSite3 == object) break block26;
                                    hudHandlerBase4 = hudHandlerBase2;
                                }
                                catch (class_151 class_1517) {
                                    throw HudHandlerBase.c("r", (Object)class_1517, (long)8742809006463726773L, (long)l);
                                }
                            }
                            try {
                                try {
                                    n = HudHandlerBase.c("\u00c7", (Object)hudHandlerBase4, (long)8745534261638470484L, (long)l);
                                    if (callSite2 == null) break block28;
                                    if (n != false) break block26;
                                }
                                catch (class_151 class_1518) {
                                    throw HudHandlerBase.c("r", (Object)class_1518, (long)8742809006463726773L, (long)l);
                                }
                                n = 3 >> 1;
                                break block28;
                            }
                            catch (class_151 class_1519) {
                                throw HudHandlerBase.c("r", (Object)class_1519, (long)8742809006463726773L, (long)l);
                            }
                        }
                        n = false;
                    }
                    HudHandlerBase.c("\u00eb", (Object)hudHandlerBase3, n != 0, (long)8745470245137444853L, (long)l);
                }
                hudHandlerBase = hudHandlerBase2;
                HudHandlerBase.c("\u00eb", (Object)hudHandlerBase2, (IFontRenderer)object, (long)8745677280285270356L, (long)l);
                HudHandlerBase.c("\u00c7", (Object)callSite, (Object)HudHandlerBase.c("\u00c7", (Object)renderContext, (long)8739334884683962291L, (long)l), (Object)object, (long)8741373752681899808L, (long)l);
            }
            Object object2 = object = HudHandlerBase.c("\u00c7", (Object)HudHandlerBase.c("\u00c7", (Object)hudHandlerBase, (long)8741666584014620940L, (long)l), (long)8739754875032408060L, (long)l);
            while (HudHandlerBase.c("\u00c7", (Object)object2, (long)8745250332288027990L, (long)l) != false) {
                HudElement hudElement;
                HudHandlerBase hudHandlerBase7;
                block30: {
                    HudElement hudElement2;
                    block31: {
                        hudElement2 = (HudElement)((Object)HudHandlerBase.c("\u00c7", (Object)object, (long)8742471754161406109L, (long)l));
                        try {
                            try {
                                try {
                                    if (callSite2 == null) break block29;
                                    hudHandlerBase7 = hudHandlerBase2;
                                    hudElement = hudElement2;
                                    if (callSite2 == null) break block30;
                                }
                                catch (class_151 class_15110) {
                                    throw HudHandlerBase.c("r", (Object)class_15110, (long)8742809006463726773L, (long)l);
                                }
                                if (HudHandlerBase.c("\u00c7", (Object)hudHandlerBase7, (Object)hudElement, (long)8742247701248372742L, (long)l) != false) break block31;
                            }
                            catch (class_151 class_15111) {
                                throw HudHandlerBase.c("r", (Object)class_15111, (long)8742809006463726773L, (long)l);
                            }
                            object2 = object;
                            continue;
                        }
                        catch (class_151 class_15112) {
                            throw HudHandlerBase.c("r", (Object)class_15112, (long)8742809006463726773L, (long)l);
                        }
                    }
                    hudHandlerBase7 = hudHandlerBase2;
                    hudElement = hudElement2;
                }
                HudHandlerBase.c("\u00c7", (Object)hudHandlerBase7, (Object)hudElement, (Object)renderContext, (double)d, (double)d2, (long)8743845314269501501L, (long)l);
                object2 = object;
            }
            HudHandlerBase.c("\u00c7", (Object)callSite, (long)8740118915461581931L, (long)l);
        }
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        HudHandlerBase hudHandlerBase;
        block3: {
            ElementHandlerBase elementHandlerBase;
            block2: {
                long l = b ^ 0x49DE3A3134E0L;
                Setting[] settingArray = HudHandlerBase.field128();
                hudHandlerBase = elementHandlerBase2;
                ElementHandlerBase elementHandlerBase2 = hudHandlerBase.getHudManagerPanel();
                elementHandlerBase = elementHandlerBase2;
                try {
                    if (settingArray == null) break block2;
                    if (elementHandlerBase == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                elementHandlerBase = elementHandlerBase2;
            }
            elementHandlerBase.mouseReleased(d, d2, n);
        }
        hudHandlerBase.consumeMouseRelease(d, d2, n);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean shouldRenderPrimitively() {
        class_310 class_3102;
        block7: {
            long l = b ^ 0x62DC4FCFC337L;
            Setting[] settingArray = HudHandlerBase.field128();
            try {
                try {
                    class_3102 = Globals.mc;
                    if (settingArray == null) break block7;
                    if (class_3102.field_1724 == null) return true;
                }
                catch (class_151 class_1512) {
                    throw HudHandlerBase.a(class_1512);
                }
                class_3102 = Globals.mc;
            }
            catch (class_151 class_1513) {
                throw HudHandlerBase.a(class_1513);
            }
        }
        try {
            if (class_3102.field_1687 != null) return false;
            return true;
        }
        catch (class_151 class_1514) {
            throw HudHandlerBase.a(class_1514);
        }
    }

    @Override
    public List<HudElement> getElements() {
        long l = b ^ 0x3230A04FB5F5L;
        return ImmutableList.copyOf(RusherHackAPI.getHudManager().getFeatures());
    }

    @Override
    public boolean consumeElementMouseClick(HudElement iDraggable, double d, double d2, int n) {
        boolean bl;
        block9: {
            block10: {
                long l = b ^ 0x70D7D13A45D2L;
                Setting[] settingArray = HudHandlerBase.field128();
                HudHandlerBase hudHandlerBase = iDraggable2;
                IDraggable iDraggable2 = iDraggable;
                iDraggable = hudHandlerBase;
                try {
                    try {
                        try {
                            try {
                                bl = ((HudElement)iDraggable2).isHovered(d, d2);
                                if (settingArray == null) break block9;
                                if (!bl) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw HudHandlerBase.a(class_1512);
                            }
                            bl = super.consumeElementMouseClick(iDraggable2, d, d2, n);
                            if (settingArray == null) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw HudHandlerBase.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1514) {
                        throw HudHandlerBase.a(class_1514);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1515) {
                    throw HudHandlerBase.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void moveElementToTop(HudElement iDraggable) {
        long l = b ^ 0x2E898BB6D8F3L;
        HudHandlerBase hudHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = hudHandlerBase;
        RusherHackAPI.getHudManager().moveToTop((HudElement)iDraggable2);
    }

    public void renderHudElement(HudElement hudElement, RenderContext renderContext, double d, double d2) {
        long l = b ^ 0x4E46D09CBA67L;
        HudHandlerBase hudHandlerBase = callSite;
        HudElement hudElement2 = hudElement;
        CallSite callSite = HudHandlerBase.c("\u00c7", (Object)hudElement2, (long)-4640903143625447611L, (long)l);
        CallSite callSite2 = HudHandlerBase.c("\u00c7", (Object)hudElement2, (long)-4639368279301278478L, (long)l);
        CallSite callSite3 = HudHandlerBase.c("r", (long)-4639033875561294455L, (long)l);
        CallSite callSite4 = HudHandlerBase.c("\u00c7", (Object)callSite, (long)-4647484320794718652L, (long)l);
        try {
            HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-4646930389981179361L, (long)l);
            if (callSite4 == false) {
                HudHandlerBase.c("\u00c7", (Object)callSite, (Object)HudHandlerBase.c("\u00c7", (Object)renderContext, (long)-4639182062030778011L, (long)l), (Object)callSite2, (long)-4640515602152562186L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw HudHandlerBase.c("r", (Object)class_1512, (long)-4646948728977624477L, (long)l);
        }
        HudHandlerBase hudHandlerBase2 = hudHandlerBase;
        CallSite callSite5 = HudHandlerBase.c("\u00c7", (Object)HudHandlerBase.c("\u00c7", (Object)hudHandlerBase2, (Object)hudElement, (double)d, (double)d2, (long)-4647326438789684629L, (long)l), (long)-4645131293050996760L, (long)l);
        try {
            HudElement hudElement3 = hudElement;
            HudHandlerBase.c("\u00c7", (Object)hudHandlerBase2, (Object)hudElement3, (Object)renderContext, (Object)callSite, (double)HudHandlerBase.c("\u00c7", (Object)hudElement3, (long)-4645887219203700826L, (long)l), (double)HudHandlerBase.c("\u00c7", (Object)hudElement, (long)-4644382857351936383L, (long)l), (int)callSite5, (long)-4643222714830770330L, (long)l);
            HudHandlerBase.c("\u00c7", (Object)hudElement, (Object)renderContext, (double)d, (double)d2, (long)-4638924110444009902L, (long)l);
            if (callSite4 == false) {
                HudHandlerBase.c("\u00c7", (Object)callSite, (long)-4639506546608551235L, (long)l);
            }
        }
        catch (class_151 class_1513) {
            throw HudHandlerBase.c("r", (Object)class_1513, (long)-4646948728977624477L, (long)l);
        }
        try {
            if (HudHandlerBase.c("r", (long)-4639319825313693865L, (long)l) != false) {
                HudHandlerBase.c("r", (Object)new Setting[1], (long)-4646110101213881501L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw HudHandlerBase.c("r", (Object)class_1514, (long)-4646948728977624477L, (long)l);
        }
    }

    public static void field296(Setting[] settingArray) {
        field558 = settingArray;
    }

    public static Setting[] field128() {
        return field558;
    }

    static {
        b = RusherhackImpl47.a(9060464199495027275L, -749554048293501582L, MethodHandles.lookup().lookupClass()).a(25002482747729L);
        long l = b ^ 0x48587340D82EL;
        k = new Object[119];
        HudHandlerBase.l = new String[119];
        HudHandlerBase.c();
        if (HudHandlerBase.field128() == null) {
            HudHandlerBase.c("r", (Object)new Setting[5], (long)-2464395454874994390L, (long)l);
        }
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (HudHandlerBase.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 50;
            case 2 -> 45;
            case 3 -> 55;
            case 4 -> 46;
            case 5 -> 51;
            case 6 -> 19;
            case 7 -> 36;
            case 8 -> 53;
            case 9 -> 54;
            case 10 -> 42;
            case 11 -> 52;
            case 12 -> 57;
            case 13 -> 29;
            case 14 -> 44;
            case 15 -> 60;
            case 16 -> 11;
            case 17 -> 4;
            case 18 -> 25;
            case 19 -> 63;
            case 20 -> 13;
            case 21 -> 24;
            case 22 -> 34;
            case 23 -> 3;
            case 24 -> 59;
            case 25 -> 21;
            case 26 -> 43;
            case 27 -> 48;
            case 28 -> 56;
            case 29 -> 35;
            case 30 -> 5;
            case 31 -> 6;
            case 32 -> 20;
            case 33 -> 2;
            case 34 -> 58;
            case 35 -> 38;
            case 36 -> 28;
            case 37 -> 7;
            case 38 -> 30;
            case 39 -> 18;
            case 40 -> 31;
            case 41 -> 10;
            case 42 -> 33;
            case 43 -> 27;
            case 44 -> 8;
            case 45 -> 41;
            case 46 -> 16;
            case 47 -> 61;
            case 48 -> 17;
            case 49 -> 14;
            case 50 -> 62;
            case 51 -> 1;
            case 52 -> 39;
            case 53 -> 23;
            case 54 -> 49;
            case 55 -> 0;
            case 56 -> 47;
            case 57 -> 40;
            case 58 -> 32;
            case 59 -> 37;
            case 60 -> 12;
            case 61 -> 15;
            case 62 -> 9;
            default -> 26;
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
        HudHandlerBase.l[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = k;
        k[0] = "V\u0003\u001e\u0012m{J\u0019\u001cNwoZ\u001aW_sg\\\u001f\r\u0012~~P_\u000bYqj\\\u0003WuMkW\u0015\u001cN~lU\u0014Kx";
        objectArray[1] = "k<1\u0001|iw&3]f}g%xLbua \"\u0001olm`$J`xa<xf\\yj*3]kn6\n";
        objectArray[2] = "\\\u0004`@3<@\u001eb\u001c)(P\u001d)\r- V\u0018s@ 9ZXa\u000b =F\u0004b@)<WXO\u001b%\f_\u0013j\u000b/=";
        objectArray[3] = "\u0018Y\u0003\u0007Y\u000f\u0004C\u0001[C\u001b\u0014@JJG\u0013\u0012E\u0010\u0007J\n\u001e\u0005\u0016LE\u001e\u0012YJOD\u0014\u0003\u0005-oD\u0014\u0003y\u0001GO\u001f\u0005N\u0016";
        objectArray[4] = "\u0019n\u0000Gp\u0007\u0019n\u0017\u001b|\b\u0003%\u0017\u0005|\u001d\u0004TGZ/";
        objectArray[5] = Void.TYPE;
        HudHandlerBase.l[5] = "java/lang/Void";
        objectArray[6] = "F\u001631\b\u0010[\u0003k\u0013I\u001dC\u0005";
        objectArray[7] = Integer.TYPE;
        HudHandlerBase.l[7] = "java/lang/Integer";
        objectArray[8] = "\\#\u0017qhF@9\u0015-rRP:^<vZV?\u0004q{CZ\u007f\u0002:tWV#^\r\u007f]W4\u0002\u001cu]G4\b+";
        objectArray[9] = "b[\b\u0018IW~A\nDSCnBAUWKhG\u001b\u0018ZRd\u0007\u001a_\u0015JxMA~NFEH\u0001RWG\u007fk\u000eE^";
        objectArray[10] = "?v\rzD\u00174y\u001c5>\u0013'x\fz\b\u00170";
        objectArray[11] = ">f3i\u0005)5i\"&x1&n+o";
        objectArray[12] = Double.TYPE;
        HudHandlerBase.l[12] = "java/lang/Double";
        objectArray[13] = "'\u0016j'X\b\u000e/v=ZT\u0014;f>\u0011E\u0013(`{LC\b.l;X\b/?q!VH\u001ba";
        objectArray[14] = Boolean.TYPE;
        HudHandlerBase.l[14] = "java/lang/Boolean";
        objectArray[15] = "'\r\u0005z(|;\u0017\u0007&2h+\u0014L76`-\u0011\u0016z;y!Q\u0017=tL$\u001a\u000f14}\n\u001e\u00111";
        objectArray[16] = "k]nV\r\u000ewGl\n\u0017\u001agD'\u001b\u0013\u0012aA}V\u001e\u000bm\u0001|\u0011Q\u000beAl\u0014Q+eAl\u00147\u001ajKe\u001d\r9e\\l";
        objectArray[17] = "kiMmJ\u001ewsO1P\ngp\u0004 T\u0002au^mY\u001bm5_*\u0016.h~G&V\u001fLzD'T\u000evYK0]";
        objectArray[18] = "$\"P'\f3&<\u0019D\u0007(99O:\u001en-\u0003Ch\u00057";
        objectArray[19] = "Sd--i*z]17kv`I!4 ggZ'q}a|\\+1i*[M6+gjo\u0013";
        objectArray[20] = "Ovj+8}Slhw\"iCo#f%zE*~`>|Ijj+\u0019mTpdk-";
        objectArray[21] = "!8Dl6K=\"F0,_-!\r!(W+$Wl%N'dq77V+8k#'U\u000f\u001aj";
        objectArray[22] = "\u001b1\u0012\u001dE\r\u0007+\u0010A_\u0019\u0017([P[\u0011\u0011-\u0001\u001dV\b\u001dm\u0006JD\f\u0011.[z\u007f\r\u0010\u000e\u0014]V\u001f\u00111";
        objectArray[23] = "\u0013\fajOx\u000f\u0016c6Ul\u001f\u0015('Qd\u0019\u0010rj\\}\u0015Ps-\u0013y\u0014\u001bk!\u0013D(\u0016c)X@\u001d\u0010g#X\u007f";
        objectArray[24] = "s\t8\f7Lo\u0013:P-X\u007f\u0010qA)Py\u0015+\f$IuU*KkMt\u001e2GkpH\u0013:O ";
        objectArray[25] = Character.TYPE;
        HudHandlerBase.l[25] = "java/lang/Character";
        objectArray[26] = "{\u0005\u0002nmUw\r\u0003%$Yw\u0007\u0002/d\u0014{\u0005\u0003,oYlD&-gOl\u000b\r,ovq\u0019\u001b";
        objectArray[27] = "w-8@Mu|\")\u000f*mx>/C\u000f|";
        objectArray[28] = "`\u0000\u0007S)q|\u001a\u0005\u000f3el\u0019N\u001e4vj\\\u0006\u0018:pz\u0000\u0005S\u0012Bj\u0013\u0014\b)aB\u0013\u000e\u001c<a}";
        objectArray[29] = "x9-I,Hd#/\u00156\\t d\u00042Tr%>I?M~e,\u0002?Ib9/I6Hse\u0006\u000e-I_>.\"2Xz.$\u0013";
        objectArray[30] = Float.TYPE;
        HudHandlerBase.l[30] = "java/lang/Float";
        objectArray[31] = "C.P\u0018B\\A0\u0019{IG^5O\u0005P\u0001J";
        objectArray[32] = "v\u0001j\u0006\u0003~j\u001bhZ\u0019jz\u0018#K\u001db|\u001dy\u0006\u0010{p]~Q\u0002\u007f|\u001e#n\u001eem\u0000";
        objectArray[33] = "\u007fB\u000e\u001f\u0003*cX\fC\u0019>s[GR\u001d6u^\u001d\u001f\u0010/y\u001e\u001cX_\fsQ\u0005T\u0015\u001a|U\u0004T\u001f+RQ\u001aT";
        objectArray[34] = "='<_`$#/&\u0010\u00028$2";
        objectArray[35] = "\u001cL\f)Ws\u0002D\u0016f0r\u0013_\u001b<\u0016t";
        objectArray[36] = "\b\u000emLoC\u0003\u0001|\u0003\u000eM\b\nxY";
        objectArray[37] = "z9gL3?z9p\u0010?0`rp\u000e?%g\u0003 Sn";
        objectArray[38] = "}!^]5\u001c}!I\u00019\u0013gjI\u001f9\u0006`\u001b\u001dGn";
        objectArray[39] = "\u00065AZ\u0000/\u00065V\u0006\f \u001c~V\u0018\f5\u001b\u000f\u0003GU";
        objectArray[40] = "\u0019)\u0013~\bB\u00053\u0011\"\u0012V\u00150Z3\u0016^\u00135\u0000~\u001bG\u001fu3<\u0015U\u00177\u0007";
        objectArray[41] = "\u0013\u0014\u0007%\u0018 \u0018\u001fYTL4\ttQ2O4\u000fCFT\u001a0\u000b^R>Ma\u0004V<";
        objectArray[42] = ",U\u0014(mf4G\u0006'\u0004x+X8!jj;@\b\u0014cx'X\u0015+bxF\u001f\u0014*te!\u001c\u000f<v\u0003";
        objectArray[43] = "g\u001b\u00072'\u000f:\u000b\u00074^\r%4[43\u00163\u0018<z\"V,\u001fPz\"S>t\f6d\u001e5\u0018\f6a\f^EN;'\\gHS51l";
        objectArray[44] = "pjMD$\u00062uMO@@#qCH:b4vJD<[0zoX,w*zJH&FN.@\u001e8C-sP\u001e>:p.^L?\u0003un\u0017\u001a@\n2-]N,\n2(O%pFteDIpFqw/\u001e \\>qH\u001d;J<\u0017";
        objectArray[45] = "B7G;(iT;A3E}B(x>)WF2Q,(h/:\b={*V0^9*\u0012";
        objectArray[46] = "9G@\u0016+\u00157\u0001\u0002\u000eH\u00031\u0005z\u0013$\";\u001fF4%\n0\u0014@\u00032lfG^\u0014!\u0012cGB\rH";
        objectArray[47] = "#D\reZ\u0006t\u0015\u0002m4\u0006wB\u0012s4Wp\u0017\u0015)P\\vB\u0015\u0015\u000eR~W\u001ak\u000bRbNs.T\njK\u0014-O\u001ch-";
        objectArray[48] = "s@$\rNbv\u0000m[147\u0010-\u0004P06yn\u000e\u000b=q\u001de\b^=M";
        objectArray[49] = "a\u0004\u0012C\b0d\u0004\u000eZa!6F-E\u001b/=U)X\r2;:F\u0000\u0011$>\u0003\u0019\u0004\u00196[\n\n\u0003\u0013%7\n\n\u0006\u0001N";
        objectArray[50] = "FT^\u001cZI\u0004K^\u0017>\u011axE[\u0003@\u0017\u0015\u0010X\u001dEu";
        objectArray[51] = "\u000b\u000b#d\u0007\bO\u0001 g?\u0004\u0013W~yhSL\n%\u0015E\u0005\u0012H`(O\u001aN\u0004";
        objectArray[52] = "\b\r\u001c<j[\u0010\u001f\u000e3\u0003[\u0005\u0001\u00075FY\u001c\u0011\u0010X3BX\u000e\u001743B]\u001c|h\u007f\u0004\u0010\u0017\u0010h\u007f\u0001\u0002|G8eN\u0004\u001bD#sLb";
        objectArray[53] = "S \u0012\\av\u000e0\u0012Z\u0018o\u0007)EIb\u0015TvXMg,Q6\u0011\u001b\u0018%\u0016u[Ot%\u0016pI$(iP=BH(iU/)\u001fxs\u001a)N\u001cce\u0018O";
        objectArray[54] = "y\u0003\u0016m4Eu\fGoSOc\b\u0001|/Iee\u001c{6Nv\u001aEp5N\u001f";
        objectArray[55] = "$_DH\u001d\u001f2SB@p\u000b$@gP\u001d\u0001$yRV\u0019\u000b$F;_K\u001b8\u0004[IJ\rw<";
        objectArray[56] = "AEOOk.YW]@\u00021FRCFxK\u0015\r^B}r\u0010M\u0017\u0014\u0002{W\u000e]@n{W\u000bO+27\u0011FDG27\u0014T/\u0010b-[RH\u0013y;Y4";
        objectArray[57] = "\u000e\u0019:\u00006u\u0006Nz\u0007N\u01fdc\u00199\u001f7)Z\u0014$\u0011!\u0019XH-\u001e(~[S;\u001cN";
        objectArray[58] = "\u00180U\\-IZ/UWI\u0014]\u0000SP,\u0018@1wZ7\u0018\\ [=p\u001a\u001d5N^-\n\u001d37\r5OT&[\r5JFM\u0007As\u0007M!\u0007Av\u0015&|EL0E\u001fqXB&u";
        objectArray[59] = "~R\u000e,\u00071{R\u00125n#>\u0005\u0015\r\u00125%\n\u0005V^v4\u0006\u000fo\u0001r<\u0014jf\u0012u6\u0007\u0006f\u0012p$lZ*T=/\u0000Z*Q/DQ\u00050\u0010~zPUn\u0014Ot\u0010P$\u0005#t\u0010U6n";
        objectArray[60] = "\u0002>\u000fK\u0005\u0000\bh\u000b\u001a=\u001c\u000bp\u001c)Z%\u000bvqLRB\u0014w\u0012\u0011BB\u0012\u000eJ\u0015[\t\niI\u000eM\u000bl";
        objectArray[61] = "\u0004\u0004:\u000e3xSU5\u0006]\u007f[\u0001DE=tM\u000b#F&bOm";
        objectArray[62] = "\u000br-U\u001fW\u0003%mRg\u053afr.J\u001e\u000b_\u007f3D\b;";
        objectArray[63] = "S#\u0000\n\u0007+\u000e3\u0000\f~'\u00070u\u0015\u001840!]\u001e\u00132\u00076;H@,\u0010%EM@0\tL";
        objectArray[64] = "\u001cEf\u001a\u001dn\u0004Wt\u0015t`\u0011R}\u0003\u0011f3S{\u0005\u0019Q\u001bPk\u0017\u000ffv\u0004zD\u0006`\u001a\u0004zA\u0014\u000bFH<\f\u001fgFH9\u001et6\u0019RxOJ7I\f|~Ok\u0010D`\u0019Lp\u0006F\u0006";
        objectArray[65] = "+iLl \u000f=hZ#\u0018\u0000).\u007fpv\u000696OAx\u0002!?3r`R?n\u0002\u007f\u007f\u000e6R";
        objectArray[66] = "\u007f%q\b.:ze8^Q{&gma=?.bx\\ o.-\u0000";
        objectArray[67] = "Y\u0010\u00047`V\u001b\u000f\u0004<\u0004\u0003gRX=~\u000e\u0015S\bnejXS\r,`\u0018Y\u0003^7\u0004";
        objectArray[68] = "Gdk]3a\u001atk[Jm\u0013w\u000bN#f\u0013\u000b`Ypp\u0015g`Yub~";
        objectArray[69] = "\u0010\u00179Wx<\b\u0005+X\u00112\u001d\u0000\"Nt4?\u0001$H|\u0002\u0011\u001c>WuYJ\u001acAz5J\u001afS\u0011i\u0006\\+X}i\u0006Y93!%@\u00142_!%E\u0006Y\u0002c(\u0003V`\u000f~&\u0015f";
        objectArray[70] = "0aKB\u001aY=~\u0017K&\u00072e6DJ(6\u007f\u001a]K\u0012_'\u000b[G\fce\u0014[Lh";
        objectArray[71] = "\rV\u001a<O\n\u0015D\b3&\u0004\u0000A\u0001%C\u0002\"@\u0007#K$\u0003F\u0011;&_\u001b\u001d\b3J_\u001b\u0018\u001aX\u0016\u0013]U\u00114\u0016\u0013XGzeI\t\u0019\u0016Dd\u0019W\u001d'K*W\u0016W\u001eF7Y\u0000g";
        objectArray[72] = "17f\t\u001a.,gfFbh6bm\u001abw063\u0007\u0010im7iw\u0006~`1y\u0005\u0018#ak\t\u0012_rdl8\u0010\u0007p!\u000b";
        objectArray[73] = "Jq ,.\u0000\bn 'JW\u0013j90/Q9h/('Z\bI%01Q?h#&)<Mcy53_\u0010sy3J\f\b60&&\f\b3\"Mz@N~)!z@KlBp%Z\n=|qu\u0004\u000e\fs?;ED5~\"5St";
        objectArray[74] = "q^\u001d%7&&\u000f\u0012-Y-3}\u001e4= )Q\fUh>9NSle#7Xc";
        objectArray[75] = "KdhZ\u0012\u0019\u001c5gR|\u001f\bdip\u0011\u0018\u000edpE\u0018\u001er=j\u0010\u000e\u0018\u001e=j\u0015\u001csBq,X\u0017\u001fBq)J|C\u000e7dA\u0010C\u000e2v*L\u000fH\u007f}FL\u000fMm\u0016N\u0011NH}dPLO\u0012\r+E\u001a\rC3*\u0015D\tr0yL\u0002BL1)\u0012\u0006sImpZ\u001a\u0014JvfX|";
        objectArray[76] = ";L\u0018\fkqyS\u0018\u0007\u000f\"hM0\u0004d.jK\u001d\u0010i!NV\u001e\nuM<^A\u0015v.aNA\u0013\u000f}y\u000b\b\u0006c}y\u000e\u001am?1?C\u0011\u0001?1:QzQfutJ\u001d\u001d6<g1";
        objectArray[77] = "\u0000k-\u0011KE\u001d;-^3\u0004\u0016>$\u0014W\u0011\u0010:B\u000b^EV'0\u0015\u0003D\fW&\u0002\u000eB\u001c%8_\u000f\u0018l2\u007f\u000e\n\u001f]0'\fOx";
        objectArray[78] = "&o\u001eg\u000fJ;?\u001e(w\u000f7(\u0011\\\u001e\u000b02\u0001\u0019\u001bK%-\t$\u0006\u001b%bq";
        objectArray[79] = "1 i\r(^)2{\u0002A^<,r\u0004\u001bV?<`\u0012,W[auS3P7auV!;k-3\u001b*Wk-6\tA\u000647wX\u007f\u0007disiz[=!o\u000ey@+#\t";
        objectArray[80] = "\u0006W=\\B\u0014P\u000fx^?\u001c\u0002O\u001b@S\u000f\u000f3t]\u0005\u0001\u0004_t]\u0000\u0013o";
        objectArray[81] = "xp[Z\u00020\u007fmN\u0003{8wp|P\u0012+gv_F{5 rC\u0003\u0014l$5\u000e=";
        objectArray[82] = "y-S\u001c@\u001b$=S\u001a9\u0017->3\u0018P\u0002<\u0013hTEB2)\u0004TEG B";
        objectArray[83] = "\u0001I\u001dPT\u0014CV\u001d[0GRH2U]MRR\u0003J0NYY\u0007V[BV\b\u00051";
        objectArray[84] = "Rr{\u001c~[\r.o\u0001D\u000eYo[\u000e-\u0005Y\u007f@\b%\u000eTo\u0000U8[FxlU8^T\u0013";
        objectArray[85] = "\u000eMI\u0018ly\u0016_[\u0017\u0005w\u0003ZR\u0001`q![T\u0007hY\u0003BD|5`^NB\u00105`[\\)Ly&\u0016WELy#\u0004<\u0012\u001ccl\u0002[\u0011\u0007und";
        objectArray[86] = "::xpz8'jx?\u0002}1~Rg~\u007f7v\u0017b>j(~*\u007fnjg\u0006";
        objectArray[87] = "Yg^'wn\u001bx^,\u0013=\nf|;\u007f\u0017\u000e|U)~(?sZ+wR\r!Rx,)\u0007p\u0000&\u0013";
        objectArray[88] = "nmCw;vnvF#\nm`p\u001ddv\u00176k\u001cnlp5p\nl\n";
        objectArray[89] = "{?)&>b?5*%\u0006ncct;Q9=4,W\u007fd~ap.k99h";
        objectArray[90] = "\u0015A\f[C\u0013\rS\u001eT*\n\u001e[\u000f?\u0011\u0016\u0019@\nX\u0012\r\u000fBl";
        objectArray[91] = "\"\u000f5\u0015b^:\u001d'\u001a\u000bZ333\u0018a_%\u0012U\u0018oB5\u00032N7\u00077~d\u0003zBxGi\u001etTH";
        objectArray[92] = "u\u0019C`&Z,\u0012@`OC\u007f\u0007Z\u00007E*\u001a]mvFh\f&";
        objectArray[93] = " _I\u000b)^8M[\u0004@X'_u\u001e8V&.\u0014\u0000&E{\u0010\u0015PxAJ\u0013F\t>\nt\u0012\u0016W:;wAO\u0011q\u0005v\u0011\u0011\u0015@\n8_P_y\u0007%QFo";
        objectArray[94] = "F\"72&C^0%=OGJ2+7&BM!:VtFJ#11w]\\!W";
        objectArray[95] = "YK9\u001eCc\u001bT9\u0015'\u022cgZ<\u0001Y=\n\u000f?\u001f\\_\\V=\u000fA8_M+\r'";
        objectArray[96] = "\u0016:)h\u0010y\u001cl-9(o\u0015v\u001d?Cc\u0017p0+Nl3m31R\u0000Dco'Sg\b3&4(";
        objectArray[97] = "\u0014I ?2IIY 9KE@Z@;\"PQv\u001bw7\u0010_Mww7\u0015M&";
        objectArray[98] = "\u00025_F=!_%_@D-V&(_?:_3\u0015x-'VZT\u00074(^c\u000b\u0003<:;";
        objectArray[99] = "\u0007M0.t4X\u0011$3Na\fP\u0010<'j\f@\u00146\"r\u0001,{+t|\n@{+qna";
        objectArray[100] = "7\u001cXj4\bn\u0017[j]\u00179\t{g-\u000bPCO{$GiNRu2w";
        objectArray[101] = ",\u0003d`\u001664\u0011vo\u007f8&\u001b~X\u000e++\u001e\u0004d\u0007#z\rx{Oh/r5v\u000e*vK8k\u0000<F";
        objectArray[102] = "mcHR!\u001a;;\rP\\\u0012i{qB=\u0012d{1\u001f Gvl]\u001f Bd\u0007";
        objectArray[103] = "lY;S[|.F;X?/?X\u0017UY<\bI?^R:?^Y\b\u0001$(M'\r\u000181$";
        objectArray[104] = "ky\u0018Bbn)f\u0018I\u0006)5c\u0007Gj\b8b\u0016N|\n/e\u001fBz3+i\u001eR\u0006c'u\u0003\u0013?n:{\u0015#";
        objectArray[105] = "\u0019b\u0019\u0004\u001eB[}\u0019\u000fz\u0005Gx\u0006\u0001\u0016$Jd\u001c\u001f\u0006:Fd\u0007\u001ezOUn\u0002UCBH`\u0014";
        objectArray[106] = "}\u007fK\fJ2?`K\u0007.\u00eaC8\u0017\tTg==\u0017\u0015M";
        objectArray[107] = "+M5@=03_'OT0&A.I\u001f1 W6I8Uq@oV?9q@jDTe=\u0006'O8e=\u00035$i:'Bd\u001ahjyFU\u0015&$8\fl\u0018;*.<";
        objectArray[108] = "u\u0016Q}\u0002D7\tQvf\u0002&\r_q\u001c5/\u0006Vq\u0000\u00040k\r%\u0017\u00114R\be^GK[O&\u0014\u0013'[O#\u0006x{\u0017\tn\r\u0014{\u0017\f|fC+\rCz\u0001@0\u001bA\u001c";
        objectArray[109] = "!dK\u0017&Pm4\u0002\u0004]Xpq))\u00177 b\u0015\u0018l\t!2K\u001c]";
        objectArray[110] = "\u000bEO\b'\u000fQME\u0011K\b\r\rF2%c\bOI\u0004u\fQK\u000eIK\u0002Z\rJ\u0019'XR\u0007Su";
        objectArray[111] = "i7NLB$q%\\C+$d;UEp*y!JLF-\u0003vR\u0012Y*ovR\u0017KA3:\u0014Z@-3:\u0011H+q\u007f|\\CGq\u007fyN(\u001a3r?\u001e\u0011\u0017.|).";
        objectArray[112] = "Nvx/`w\fix$\u00041\u001dmv#~\u0006\u0014f\u007f#b7p2uu|2\u0013oeuzKN2k'{rKr\"q\u0004{\f1h%h{\f4zN47Jyq\"47Ok\u001aud-\u0000m}v\u007f;\u0002\u000b";
        objectArray[113] = "\u001e(u0wA\u001b(i)\u001ePIj_-xCd{p%~C$&mplTH&mu~?";
        objectArray[114] = "P\f\u0019s;R\u0017\u0015\u0013a]WAv\u001b dC\u0012\u0014_*g@";
        objectArray[115] = "qV\u0002W\u0012\u001fgZ\u0004_\u007f\n{S\u0001T\u007f\u0001\"O\u0005L\u0006\u000fd\r\u001d/";
        objectArray[116] = "n8n{Ny,'np* 7;aWN(5(jfv\"\f\"t\u001a\u0013*k=uyN:k;\f!J# #k\"Q5\"E";
        objectArray[117] = ")h@v7\tkw@}SOzsNz)ujyos>Pzs^\u0017jZ,m[t7J,k\")jD~j\u001b,*\r(\u0015\u0012kiG|y\u0012klU\u0017%^-!^{%^(35,uDg5R/nReS";
        Object[] objectArray2 = objectArray;
        objectArray[118] = "q=rQ}P3\"rZ\u0019\u0016\"&|]c,2,]Tt\t\"&lzp\u0007,/jWd\n#@)_\"\u00146#tO\"\u0012O~)Ap\u0013v{i\b&lv)n@w\u0006!xaH\u0019\\3zb[u\\3\u007fp0)\u0010u2{\\)\u0010p \u0010\rv\n1q.\f&T5@+P\u007f\u001c)'(Ki\u001eO";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HudHandlerBase.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                HudHandlerBase.k[n] = clazz = Class.forName(HudHandlerBase.l[n]);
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
        Field field = HudHandlerBase.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HudHandlerBase.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = HudHandlerBase.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = HudHandlerBase.l[n];
            int n2 = string.indexOf(8);
            Class clazz = HudHandlerBase.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudHandlerBase.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudHandlerBase.g(clazz3, string2, clazz2)) != null) {
                    HudHandlerBase.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudHandlerBase.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudHandlerBase.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudHandlerBase.n(2586989976730984L, 0L);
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
        Method method = HudHandlerBase.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HudHandlerBase.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = HudHandlerBase.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = HudHandlerBase.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = HudHandlerBase.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudHandlerBase.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudHandlerBase.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudHandlerBase.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudHandlerBase.n(2586989976730984L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudHandlerBase.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudHandlerBase.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudHandlerBase.n(2586989976730984L, 0L);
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
            if (c == '\u00d0' || c == '\u00eb' || c == 'A' || c == '\u00d3') {
                field = HudHandlerBase.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HudHandlerBase.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HudHandlerBase.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/hud/HudHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HudHandlerBase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

