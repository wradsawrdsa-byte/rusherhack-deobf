/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Lists;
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
import java.util.Iterator;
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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase$WindowSide;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl12;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.WindowViewHandlerBase$2;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.WindowContentHandlerBase$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$312;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IPinnable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class WindowHandlerBaseImpl
extends WindowHandlerBase {
    private IGraphic field627;
    private ContextAction field372;
    private static final int invoke23;
    private static final int invoke69;
    private final WindowContentHandlerBase$2 field565;
    private ComboBoxComponent field91;
    private int string40;
    private static final int field348;
    private final RusherhackImpl12 invoke121;
    private ListView$Column field39;
    private Window string150;
    private WindowView invoke48;
    private int method35;
    private ComboBoxComponent string151;
    private IGraphic field246;
    private List<ContextAction> field403;
    private IGraphic string54;
    private static final int field530;
    private static final int field69;
    private final WindowViewHandlerBase$2 field191;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map j;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;
    private static final Object[] r;
    private static final String[] s;

    public RusherhackImpl12 field309() {
        long l = c ^ 0x127D6FD1E343L;
        return this.invoke121;
    }

    @Override
    public WindowViewHandlerBase getViewHandler() {
        long l = c ^ 0x9219A6A2BL;
        return this.field191;
    }

    /*
     * WARNING - void declaration
     */
    private Window field287(double d, double d2) {
        block2: {
            Window window;
            long l = c ^ 0x7913EC388B5AL;
            WindowHandlerBaseImpl c_8137F7 = this;
            Iterator iterator = Lists.reverse(RusherHackAPI.getWindowManager().getVisibleWindows()).iterator();
            int n = PanelHandlerBaseImpl.field203();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                window = (Window)iterator.next();
                do {
                    Window window2;
                    if (!super.isElementHovered(window2 = window, (double)var1_3, (double)var3_4)) continue block0;
                    window = window2;
                } while (n == 0);
                break;
            }
            return window;
        }
        return null;
    }

    @Override
    public void renderElement(Window window, RenderContext renderContext, double d, double d2) {
        block6: {
            WindowHandlerBaseImpl c_8137F7;
            block7: {
                long l = c ^ 0x24727F2354E2L;
                c_8137F7 = iDraggable;
                List<Window> list = RusherHackAPI.getWindowManager().getVisibleWindows();
                IDraggable iDraggable = list.get(list.size() - (5 >> 2));
                int n = PanelHandlerBaseImpl.field203();
                try {
                    if (n == 0) break block6;
                    if (window.equals(iDraggable)) {
                    }
                    break block7;
                }
                catch (class_151 class_1512) {
                    throw WindowHandlerBaseImpl.a(class_1512);
                }
                float f = c_8137F7.getScale();
                try {
                    if (n == 0) break block6;
                    if (((Boolean)ThemeBaseImpl.field561.getValue()).booleanValue()) {
                    }
                    break block7;
                }
                catch (class_151 class_1513) {
                    throw WindowHandlerBaseImpl.a(class_1513);
                }
                RenderImpl7.field479.field543();
                Window window2 = window;
                float f2 = (float)window2.getX() * f;
                float f3 = (float)window2.getY() * f;
                float f4 = (float)window2.getWidth() * f;
                f = (float)window2.getHeight() * f;
                float f5 = f2;
                RenderImpl7.field479.field325(f5, f3, f5 + f4, f3 + f);
                RenderImpl7.field479.decrypt2();
                RenderImpl7.field479.string147((Integer)ThemeBaseImpl.method47.getValue());
            }
            super.renderElement(window, renderContext, d, d2);
        }
    }

    public WindowHandlerBaseImpl(ThemeBaseImpl jsonSerializable) {
        long l = c ^ 0x5FD0CE2CAE69L;
        WindowHandlerBaseImpl c_8137F7 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = c_8137F7;
        JsonSerializable jsonSerializable4 = jsonSerializable;
        JsonSerializable jsonSerializable5 = jsonSerializable;
        JsonSerializable jsonSerializable6 = jsonSerializable;
        JsonSerializable jsonSerializable7 = jsonSerializable;
        JsonSerializable jsonSerializable8 = jsonSerializable;
        ((WindowHandlerBaseImpl)jsonSerializable8).field627 = null;
        ((WindowHandlerBaseImpl)jsonSerializable8).field246 = null;
        ((WindowHandlerBaseImpl)jsonSerializable7).string54 = null;
        ((WindowHandlerBaseImpl)jsonSerializable7).field403 = null;
        ((WindowHandlerBaseImpl)jsonSerializable6).string40 = 3 >> 2;
        ((WindowHandlerBaseImpl)jsonSerializable6).method35 = 3 >> 2;
        ((WindowHandlerBaseImpl)jsonSerializable5).field372 = null;
        ((WindowHandlerBaseImpl)jsonSerializable5).string150 = null;
        ((WindowHandlerBaseImpl)jsonSerializable4).invoke48 = null;
        ((WindowHandlerBaseImpl)jsonSerializable4).field39 = null;
        ((WindowHandlerBaseImpl)jsonSerializable3).string151 = null;
        ((WindowHandlerBaseImpl)jsonSerializable3).field91 = null;
        JsonSerializable jsonSerializable9 = jsonSerializable;
        JsonSerializable jsonSerializable10 = jsonSerializable;
        ((WindowHandlerBaseImpl)jsonSerializable).field191 = new WindowViewHandlerBase$2((WindowHandlerBaseImpl)jsonSerializable10, (WindowHandlerBaseImpl)jsonSerializable10);
        JsonSerializable jsonSerializable11 = jsonSerializable;
        JsonSerializable jsonSerializable12 = jsonSerializable;
        ((WindowHandlerBaseImpl)jsonSerializable9).field565 = new WindowContentHandlerBase$2((WindowHandlerBaseImpl)jsonSerializable12, (WindowHandlerBaseImpl)jsonSerializable12);
        JsonSerializable jsonSerializable13 = jsonSerializable;
        ((WindowHandlerBaseImpl)jsonSerializable).invoke121 = new RusherhackImpl12(2);
        ((WindowHandlerBaseImpl)jsonSerializable).invoke121.field398(Rusherhack$312.BOTTOM);
        try {
            JsonSerializable jsonSerializable14 = jsonSerializable;
            long unused0 = 0x37DB55401FCA1B4EL ^ l;
            ((WindowHandlerBaseImpl)jsonSerializable14).field627 = new VectorGraphic("rusherhack/graphics/cross.svg", (int)52, (int)52);
            JsonSerializable jsonSerializable15 = jsonSerializable;
            long unused1 = 0x445129378A1C7361L ^ l;
            ((WindowHandlerBaseImpl)jsonSerializable15).field246 = new VectorGraphic("rusherhack/graphics/pin.svg", (int)64, (int)64);
            JsonSerializable jsonSerializable16 = jsonSerializable;
            long unused2 = 0x5FCF2DDEBAA62028L ^ l;
            ((WindowHandlerBaseImpl)jsonSerializable14).string54 = new VectorGraphic("rusherhack/graphics/pin_alt.svg", (int)64, (int)64);
            return;
        }
        catch (IOException iOException) {
            long unused3 = 0x3C4A278E93E8C0FCL ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 & 4] = iOException;
            WindowHandlerBaseImpl.g("\u00d9", (Object)RusherhackImpl49.field591, (Object)"Failed to load window icons", (Object)objectArray, (long)7064238256896829713L, (long)l);
            return;
        }
    }

    private void string47(double d, double d2) {
        int n;
        WindowHandlerBaseImpl c_8137F7;
        Object object;
        Object object2;
        Object object3;
        CallSite callSite;
        WindowHandlerBaseImpl c_8137F72;
        CallSite callSite2;
        long l;
        block29: {
            block31: {
                Object object4;
                block30: {
                    block28: {
                        double d3;
                        block27: {
                            CallSite callSite3;
                            l = c ^ 0x43A9B2D6C456L;
                            callSite2 = WindowHandlerBaseImpl.g("\u00de", (long)576900665893722118L, (long)l);
                            WindowHandlerBaseImpl c_8137F73 = c_8137F72 = callSite4;
                            callSite = WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F73, (long)579605583467328103L, (long)l);
                            CallSite callSite4 = WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F73, (long)590990297660108256L, (long)l);
                            object3 = 0.0;
                            object2 = 1.0;
                            CallSite callSite5 = callSite3 = WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F73, (long)580476919086430136L, (long)l), (long)578815430088944821L, (long)l);
                            while (WindowHandlerBaseImpl.g("\u00d9", (Object)callSite5, (long)591980807529163481L, (long)l) != false) {
                                ContextAction contextAction = (ContextAction)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite3, (long)590055150914327448L, (long)l));
                                if (callSite2 != false) {
                                    callSite5 = callSite3;
                                    object = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)contextAction, (long)590757474828068500L, (long)l), (long)592668066856517233L, (long)l) + 10.0;
                                    object3 = WindowHandlerBaseImpl.g("\u00de", (double)object3, (double)object, (long)577098483299934731L, (long)l);
                                    object2 += WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (long)578196648925486347L, (long)l) + 1.0;
                                    continue;
                                }
                                break block27;
                            }
                            try {
                                try {
                                    double d4 = ((double)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)579898847540010049L, (long)l) + object3) * (double)WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F72, (long)580692424597811408L, (long)l) - (double)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)578256724672729955L, (long)l), (long)580388797862941915L, (long)l), (long)579449938058933842L, (long)l);
                                    object4 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                    if (callSite2 == false) break block28;
                                    if (object4 <= 0) break block27;
                                }
                                catch (class_151 class_1512) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1512, (long)580326052820225084L, (long)l);
                                }
                                WindowHandlerBaseImpl c_8137F74 = c_8137F72;
                                c_8137F7 = c_8137F74;
                                WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F74, (int)((int)((double)((float)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)578256724672729955L, (long)l), (long)580388797862941915L, (long)l), (long)579449938058933842L, (long)l) / WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F74, (long)580692424597811408L, (long)l)) - object3)), (long)579898847540010049L, (long)l);
                                break block29;
                            }
                            catch (class_151 class_1513) {
                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1513, (long)580326052820225084L, (long)l);
                            }
                        }
                        object4 = (d3 = ((double)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)594348252944412371L, (long)l) + object2) * (double)WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F72, (long)580692424597811408L, (long)l) - (double)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)578256724672729955L, (long)l), (long)580388797862941915L, (long)l), (long)591561113498648289L, (long)l)) == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    }
                    try {
                        try {
                            if (callSite2 == false) break block30;
                            if (object4 <= 0) break block31;
                        }
                        catch (class_151 class_1514) {
                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1514, (long)580326052820225084L, (long)l);
                        }
                        object4 = WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)578256724672729955L, (long)l), (long)580388797862941915L, (long)l), (long)591561113498648289L, (long)l);
                    }
                    catch (class_151 class_1515) {
                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1515, (long)580326052820225084L, (long)l);
                    }
                }
                WindowHandlerBaseImpl c_8137F75 = c_8137F72;
                WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F75, (int)((int)((double)((float)object4 / WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F75, (long)580692424597811408L, (long)l)) - object2)), (long)594348252944412371L, (long)l);
            }
            c_8137F7 = c_8137F72;
        }
        double d5 = (double)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F7, (long)579898847540010049L, (long)l);
        object = (double)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)594348252944412371L, (long)l);
        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (double)d5, (double)object, (double)object3, (double)object2, (int)WindowHandlerBaseImpl.g("\u00de", (int)(2 & 5), (float)0.8f, (long)590667983860343929L, (long)l), (long)593881040923056274L, (long)l);
        int n2 = n = 3 ^ 3;
        while (n2 < WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)580476919086430136L, (long)l), (long)579228820078178962L, (long)l)) {
            ContextAction contextAction;
            block32: {
                contextAction = (ContextAction)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)580476919086430136L, (long)l), (int)n, (long)580666512561554993L, (long)l));
                object2 = object + 1.0 + (double)n * (WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (long)578196648925486347L, (long)l) + 1.0);
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n2 = d == d5 ? 0 : (d > d5 ? 1 : -1);
                                                if (callSite2 == false) continue;
                                                if (n2 < 0) break block32;
                                            }
                                            catch (class_151 class_1516) {
                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1516, (long)580326052820225084L, (long)l);
                                            }
                                            double d6 = d - (d5 + object3);
                                            n2 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                            if (callSite2 == false) continue;
                                        }
                                        catch (class_151 class_1517) {
                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1517, (long)580326052820225084L, (long)l);
                                        }
                                        if (n2 > 0) break block32;
                                    }
                                    catch (class_151 class_1518) {
                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1518, (long)580326052820225084L, (long)l);
                                    }
                                    n2 = d2 == object2 ? 0 : (d2 > object2 ? 1 : -1);
                                    if (callSite2 == false) continue;
                                }
                                catch (class_151 class_1519) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1519, (long)580326052820225084L, (long)l);
                                }
                                if (n2 < 0) break block32;
                            }
                            catch (class_151 class_15110) {
                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15110, (long)580326052820225084L, (long)l);
                            }
                            double d7 = d2 - (object2 + WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (long)578196648925486347L, (long)l));
                            n2 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (callSite2 == false) continue;
                        }
                        catch (class_151 class_15111) {
                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15111, (long)580326052820225084L, (long)l);
                        }
                        if (n2 > 0) break block32;
                    }
                    catch (class_151 class_15112) {
                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15112, (long)580326052820225084L, (long)l);
                    }
                    WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (double)d5, (double)(object2 - 1.0), (double)object3, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (long)578196648925486347L, (long)l) + 2.0), (int)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00de", (long)577315371430482694L, (long)l), (long)593800035983365657L, (long)l), (long)592233912607187756L, (long)l), (long)593881040923056274L, (long)l);
                    WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F72, (ContextAction)contextAction, (long)579699822080140724L, (long)l);
                }
                catch (class_151 class_15113) {
                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15113, (long)580326052820225084L, (long)l);
                }
            }
            int n3 = 3 >> 1;
            WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)contextAction, (long)590757474828068500L, (long)l), (double)(d5 + 2.0), (double)(object2 + 1.0), (int)-1, (long)594137065016824293L, (long)l);
            n2 = ++n;
        }
    }

    @Override
    public void renderElements(RenderContext renderContext, double d, double d2) {
        block52: {
            WindowHandlerBaseImpl c_8137F7;
            long l;
            block53: {
                CallSite callSite;
                block64: {
                    WindowHandlerBaseImpl c_8137F72;
                    block63: {
                        CallSite callSite2;
                        block62: {
                            Object object;
                            block56: {
                                CallSite callSite3;
                                block61: {
                                    block55: {
                                        CallSite callSite4;
                                        CallSite callSite5;
                                        block54: {
                                            block49: {
                                                block50: {
                                                    block51: {
                                                        CallSite callSite6;
                                                        l = c ^ 0x7E631AE3B539L;
                                                        c_8137F7 = this;
                                                        CallSite callSite7 = WindowHandlerBaseImpl.g("\u00de", (long)8744019376980529512L, (long)l);
                                                        WindowHandlerBaseImpl c_8137F73 = c_8137F7;
                                                        callSite = WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F73, (long)8747136166267077384L, (long)l);
                                                        callSite5 = WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F73, (long)8745044079463554191L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)renderContext, (long)8746136807715415769L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (long)8746679412824626832L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F73, null, (long)8747323222342816987L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F73, (Window)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F73, (double)d, (double)d2, (long)8749454209485490715L, (long)l)), (long)8750334239183030349L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F73, null, (long)8748151785934154039L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F73, null, (long)8744204126824803011L, (long)l);
                                                        WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F73, null, (long)8745619790392487275L, (long)l);
                                                        callSite2 = callSite7;
                                                        CallSite callSite8 = WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00de", (long)8744812033201369872L, (long)l), (long)8745193952213360455L, (long)l);
                                                        try {
                                                            try {
                                                                if (callSite2 != false) break block49;
                                                                if (WindowHandlerBaseImpl.g("\u00d9", (Object)((Boolean)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8742899379017355593L, (long)l), (long)8747450448277568385L, (long)l))), (long)8741552539052091099L, (long)l) == false) break block50;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1512, (long)8746701528598084947L, (long)l);
                                                            }
                                                            if (WindowHandlerBaseImpl.g("\u00d9", (Object)((Boolean)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8742988107687962649L, (long)l), (long)8747450448277568385L, (long)l))), (long)8741552539052091099L, (long)l) != false) break block50;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1513, (long)8746701528598084947L, (long)l);
                                                        }
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8747086778141646943L, (long)l), (long)8743815517394294718L, (long)l);
                                                        CallSite callSite9 = WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F7, (long)8746049181373481407L, (long)l);
                                                        CallSite callSite10 = callSite6 = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite8, (long)8748066747510300122L, (long)l);
                                                        while (WindowHandlerBaseImpl.g("\u00d9", (Object)callSite10, (long)8743772361341967286L, (long)l) != false) {
                                                            Window window = (Window)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite6, (long)8745834080422470391L, (long)l));
                                                            if (callSite2 == false) {
                                                                callSite10 = callSite6;
                                                                Window window2 = window;
                                                                float f = (float)WindowHandlerBaseImpl.g("\u00d9", (Object)window2, (long)8746965075939170527L, (long)l) * callSite9;
                                                                float f2 = (float)WindowHandlerBaseImpl.g("\u00d9", (Object)window2, (long)8748520122883902370L, (long)l) * callSite9;
                                                                float f3 = (float)WindowHandlerBaseImpl.g("\u00d9", (Object)window2, (long)8742409541855637534L, (long)l) * callSite9;
                                                                float f4 = (float)WindowHandlerBaseImpl.g("\u00d9", (Object)window2, (long)8746994696862177219L, (long)l) * callSite9;
                                                                float f5 = f;
                                                                WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8747086778141646943L, (long)l), (float)f5, (float)f2, (float)(f5 + f3), (float)(f2 + f4), (long)8743631438182233913L, (long)l);
                                                                continue;
                                                            }
                                                            break block51;
                                                        }
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8747086778141646943L, (long)l), (long)8746100492882080514L, (long)l);
                                                    }
                                                    WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8747086778141646943L, (long)l), (int)WindowHandlerBaseImpl.g("\u00d9", (Object)((Integer)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8748328835842825823L, (long)l), (long)8747450448277568385L, (long)l))), (long)8749663393861192647L, (long)l), (long)8745951350091818880L, (long)l);
                                                }
                                                super.renderElements(renderContext, d, d2);
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite2 != false) break block52;
                                                            if (WindowHandlerBaseImpl.g("\u00f9", (Object)WindowHandlerBaseImpl.g("C", (long)8748625626948968972L, (long)l), (long)8750001608275619919L, (long)l) == null) break block53;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1514, (long)8746701528598084947L, (long)l);
                                                        }
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)renderContext, (long)8747720913565915767L, (long)l), (Object)callSite5, (long)8743174600754760708L, (long)l);
                                                        callSite4 = WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F7, (long)8746254998147536819L, (long)l);
                                                        if (callSite2 != false) break block54;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1515, (long)8746701528598084947L, (long)l);
                                                    }
                                                    if (callSite4 == null) break block55;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1516, (long)8746701528598084947L, (long)l);
                                                }
                                                callSite4 = WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F7, (long)8746254998147536819L, (long)l);
                                            }
                                            catch (class_151 class_1517) {
                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1517, (long)8746701528598084947L, (long)l);
                                            }
                                        }
                                        CallSite callSite11 = callSite4;
                                        if (WindowHandlerBaseImpl.g("\u00d9", (Object)callSite4, (long)8744339524721044621L, (long)l) != false) {
                                            int n;
                                            CallSite callSite12 = callSite11;
                                            CallSite callSite13 = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite12, (long)8743402638239951646L, (long)l);
                                            CallSite callSite14 = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite12, (long)8744788354501289404L, (long)l);
                                            reference var17_21 = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite12, (long)8750410398231057866L, (long)l) + 12.0 + 2.0;
                                            CallSite callSite15 = WindowHandlerBaseImpl.g("\u00d9", (Object)callSite12, (long)8741889924030816534L, (long)l);
                                            Object object2 = (double)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite12, (long)8749863227067664597L, (long)l), (long)8747934694908675069L, (long)l) * callSite15;
                                            WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (double)callSite13, (double)(callSite14 + callSite15), (double)var17_21, (double)object2, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8746332591462718656L, (long)l), (long)8750433406824572597L, (long)l), (long)8742294346335496701L, (long)l);
                                            int n2 = n = 3 & 4;
                                            while (n2 < WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite11, (long)8749863227067664597L, (long)l), (long)8747934694908675069L, (long)l)) {
                                                Object object3;
                                                double d3;
                                                reference v27;
                                                String string;
                                                CallSite callSite16;
                                                block59: {
                                                    block60: {
                                                        String string2;
                                                        block57: {
                                                            block58: {
                                                                string2 = (String)((Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite11, (long)8749863227067664597L, (long)l), (int)n, (long)8746497177100433246L, (long)l));
                                                                object2 = callSite14 + callSite15 * (double)(n + (3 >> 1));
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    object = d == callSite13 ? 0 : (d > callSite13 ? 1 : -1);
                                                                                                    if (callSite2 != false) break block56;
                                                                                                    if (callSite2 != false) break block57;
                                                                                                }
                                                                                                catch (class_151 class_1518) {
                                                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1518, (long)8746701528598084947L, (long)l);
                                                                                                }
                                                                                                if (object < 0) break block58;
                                                                                            }
                                                                                            catch (class_151 class_1519) {
                                                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1519, (long)8746701528598084947L, (long)l);
                                                                                            }
                                                                                            double d4 = d - (callSite13 + var17_21);
                                                                                            object = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                                                                            if (callSite2 != false) break block57;
                                                                                        }
                                                                                        catch (class_151 class_15110) {
                                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15110, (long)8746701528598084947L, (long)l);
                                                                                        }
                                                                                        if (object > 0) break block58;
                                                                                    }
                                                                                    catch (class_151 class_15111) {
                                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15111, (long)8746701528598084947L, (long)l);
                                                                                    }
                                                                                    object = d2 == object2 ? 0 : (d2 > object2 ? 1 : -1);
                                                                                    if (callSite2 != false) break block57;
                                                                                }
                                                                                catch (class_151 class_15112) {
                                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15112, (long)8746701528598084947L, (long)l);
                                                                                }
                                                                                if (object < 0) break block58;
                                                                            }
                                                                            catch (class_151 class_15113) {
                                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15113, (long)8746701528598084947L, (long)l);
                                                                            }
                                                                            double d5 = d2 - (object2 + callSite15);
                                                                            object = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                                            if (callSite2 != false) break block57;
                                                                        }
                                                                        catch (class_151 class_15114) {
                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15114, (long)8746701528598084947L, (long)l);
                                                                        }
                                                                        if (object > 0) break block58;
                                                                    }
                                                                    catch (class_151 class_15115) {
                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15115, (long)8746701528598084947L, (long)l);
                                                                    }
                                                                    object = 4 ^ 5;
                                                                    break block57;
                                                                }
                                                                catch (class_151 class_15116) {
                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15116, (long)8746701528598084947L, (long)l);
                                                                }
                                                            }
                                                            object = false;
                                                        }
                                                        Object object4 = object;
                                                        try {
                                                            if (object4 != false) {
                                                                WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (double)callSite13, (double)object2, (double)var17_21, (double)callSite15, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F7, (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite11, (long)8744637311312512124L, (long)l), (long)8744421063076710171L, (long)l), (long)8750433406824572597L, (long)l), (long)8742294346335496701L, (long)l);
                                                            }
                                                        }
                                                        catch (class_151 class_15117) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15117, (long)8746701528598084947L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                callSite16 = callSite5;
                                                                string = string2;
                                                                v27 = callSite13 + 2.0;
                                                                d3 = object2 + 1.0;
                                                                object3 = object4;
                                                                if (callSite2 != false) break block59;
                                                                if (object3 == false) break block60;
                                                            }
                                                            catch (class_151 class_15118) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15118, (long)8746701528598084947L, (long)l);
                                                            }
                                                            object3 = -1;
                                                            break block59;
                                                        }
                                                        catch (class_151 class_15119) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15119, (long)8746701528598084947L, (long)l);
                                                        }
                                                    }
                                                    object3 = -5592406;
                                                }
                                                WindowHandlerBaseImpl.g("\u00d9", (Object)callSite16, (Object)string, (double)v27, (double)d3, (int)object3, (long)8742033651498082442L, (long)l);
                                                n2 = ++n;
                                            }
                                        }
                                    }
                                    try {
                                        try {
                                            callSite3 = WindowHandlerBaseImpl.g("C", (long)8748625626948968972L, (long)l);
                                            if (callSite2 != false) break block61;
                                            if (WindowHandlerBaseImpl.g("\u00f9", (Object)callSite3, (long)8750001608275619919L, (long)l) != WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00de", (long)8741821950133827366L, (long)l), (long)8741591488530546828L, (long)l)) break block62;
                                        }
                                        catch (class_151 class_15120) {
                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15120, (long)8746701528598084947L, (long)l);
                                        }
                                        callSite3 = WindowHandlerBaseImpl.g("C", (long)8748625626948968972L, (long)l);
                                    }
                                    catch (class_151 class_15121) {
                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15121, (long)8746701528598084947L, (long)l);
                                    }
                                }
                                object = WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)callSite3, (long)8746774719263008180L, (long)l), (long)8742345768294589179L, (long)l);
                            }
                            CallSite callSite17 = object;
                            WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8748625626948968972L, (long)l), (long)8746774719263008180L, (long)l), (int)2, (long)8748771620467717854L, (long)l);
                            WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F7, (long)8743597660616335212L, (long)l), (Object)renderContext, (double)d, (double)d2, (long)8746434188264209983L, (long)l);
                            WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("C", (long)8748625626948968972L, (long)l), (long)8746774719263008180L, (long)l), (int)callSite17, (long)8748771620467717854L, (long)l);
                        }
                        try {
                            try {
                                c_8137F72 = c_8137F7;
                                if (callSite2 != false) break block63;
                                if (WindowHandlerBaseImpl.g("\u00f9", (Object)c_8137F72, (long)8746405422174357207L, (long)l) == null) break block64;
                            }
                            catch (class_151 class_15122) {
                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15122, (long)8746701528598084947L, (long)l);
                            }
                            c_8137F72 = c_8137F7;
                        }
                        catch (class_151 class_15123) {
                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15123, (long)8746701528598084947L, (long)l);
                        }
                    }
                    WindowHandlerBaseImpl.g("\u00d9", (Object)c_8137F72, (double)d, (double)d2, (long)8748211713353175030L, (long)l);
                }
                WindowHandlerBaseImpl.g("\u00d9", (Object)callSite, (long)8741924593342981920L, (long)l);
                return;
            }
            WindowHandlerBaseImpl.g("\u00d6", (Object)c_8137F7, null, (long)8746405422174357207L, (long)l);
        }
    }

    @Override
    public IFontRenderer getFontRenderer() {
        CustomFont module_704912;
        block11: {
            block12: {
                long l = c ^ 0x5018EE4461EFL;
                int n = PanelHandlerBaseImpl.string109();
                try {
                    try {
                        try {
                            try {
                                module_704912 = CustomFont.field620;
                                if (n != 0) break block11;
                                if (module_704912.isToggled()) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1512) {
                                throw WindowHandlerBaseImpl.a(class_1512);
                            }
                            module_704912 = CustomFont.field620;
                            if (n == 0) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1513) {
                            throw WindowHandlerBaseImpl.a(class_1513);
                        }
                        if (((Boolean)module_704912.field513.getValue()).booleanValue()) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw WindowHandlerBaseImpl.a(class_1514);
                    }
                    return CustomFont.field620.getFontRenderer();
                }
                catch (class_151 class_1515) {
                    throw WindowHandlerBaseImpl.a(class_1515);
                }
            }
            module_704912 = CustomFont.field620;
        }
        return module_704912.getVanillaFontRenderer();
    }

    @Override
    public WindowContentHandlerBase getContentHandler() {
        long l = c ^ 0x5D24F9B1F7ECL;
        return this.field565;
    }

    @Override
    public int getFramePadding(WindowHandlerBase$WindowSide windowHandlerBase$WindowSide) {
        long l = c ^ 0x783E07D5D20DL;
        WindowHandlerBaseImpl c_8137F7 = this;
        int n = 3 >> 1;
        try {
            if (windowHandlerBase$WindowSide == WindowHandlerBase$WindowSide.TOP) {
                n += 12;
            }
        }
        catch (class_151 class_1512) {
            throw WindowHandlerBaseImpl.a(class_1512);
        }
        return n;
    }

    @Override
    public void renderWindowFrame(Window iDraggable, double d, double d2) {
        block100: {
            CallSite callSite;
            Object object;
            CallSite callSite2;
            IDraggable iDraggable3;
            long l;
            block103: {
                IPinnable object2;
                block104: {
                    Object object3;
                    CallSite callSite3;
                    block101: {
                        block102: {
                            IDraggable iDraggable2;
                            Object object4;
                            block99: {
                                int n;
                                block97: {
                                    block98: {
                                        block95: {
                                            CallSite object6;
                                            block96: {
                                                CallSite callSite4;
                                                double d3;
                                                CallSite callSite5;
                                                CallSite callSite6;
                                                CallSite callSite7;
                                                CallSite callSite8;
                                                CallSite callSite10;
                                                block94: {
                                                    block93: {
                                                        block92: {
                                                            Object object5;
                                                            block90: {
                                                                block91: {
                                                                    l = c ^ 0x1122DB6D8623L;
                                                                    WindowHandlerBaseImpl c_8137F7 = iDraggable3;
                                                                    iDraggable3 = iDraggable;
                                                                    IDraggable iDraggable4 = iDraggable = c_8137F7;
                                                                    callSite2 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable4, (long)5367867162425585682L, (long)l);
                                                                    callSite10 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable4, (long)5352189507749867413L, (long)l);
                                                                    object6 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable4, (Object)iDraggable3, (long)5350280625417860097L, (long)l);
                                                                    callSite3 = WindowHandlerBaseImpl.g("\u00de", (long)5365126989314480755L, (long)l);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l), (int)WindowHandlerBaseImpl.g("\u00de", (int)(5 >> 3), (float)0.5f, (long)5352294982139667980L, (long)l), (long)5352722918507125479L, (long)l);
                                                                                                            object5 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (double)d, (double)d2, (long)5365061843835112896L, (long)l);
                                                                                                            if (callSite3 == false) break block90;
                                                                                                            if (object5 == false) break block91;
                                                                                                        }
                                                                                                        catch (class_151 class_1512) {
                                                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1512, (long)5366296185931451977L, (long)l);
                                                                                                        }
                                                                                                        double d4 = d - WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l);
                                                                                                        object5 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                                                                                        if (callSite3 == false) break block90;
                                                                                                    }
                                                                                                    catch (class_151 class_1513) {
                                                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1513, (long)5366296185931451977L, (long)l);
                                                                                                    }
                                                                                                    if (object5 < 0) break block91;
                                                                                                }
                                                                                                catch (class_151 class_1514) {
                                                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1514, (long)5366296185931451977L, (long)l);
                                                                                                }
                                                                                                double d5 = d - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l));
                                                                                                object5 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                                                                if (callSite3 == false) break block90;
                                                                                            }
                                                                                            catch (class_151 class_1515) {
                                                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1515, (long)5366296185931451977L, (long)l);
                                                                                            }
                                                                                            if (object5 > 0) break block91;
                                                                                        }
                                                                                        catch (class_151 class_1516) {
                                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1516, (long)5366296185931451977L, (long)l);
                                                                                        }
                                                                                        double d6 = d2 - WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l);
                                                                                        object5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                                                        if (callSite3 == false) break block90;
                                                                                    }
                                                                                    catch (class_151 class_1517) {
                                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1517, (long)5366296185931451977L, (long)l);
                                                                                    }
                                                                                    if (object5 < 0) break block91;
                                                                                }
                                                                                catch (class_151 class_1518) {
                                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1518, (long)5366296185931451977L, (long)l);
                                                                                }
                                                                                double d7 = d2 - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 12.0);
                                                                                object5 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                                                                if (callSite3 == false) break block90;
                                                                            }
                                                                            catch (class_151 class_1519) {
                                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_1519, (long)5366296185931451977L, (long)l);
                                                                            }
                                                                            if (object5 > 0) break block91;
                                                                        }
                                                                        catch (class_151 class_15110) {
                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15110, (long)5366296185931451977L, (long)l);
                                                                        }
                                                                        object5 = 2 ^ 3;
                                                                        break block90;
                                                                    }
                                                                    catch (class_151 class_15111) {
                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15111, (long)5366296185931451977L, (long)l);
                                                                    }
                                                                }
                                                                object5 = false;
                                                            }
                                                            object4 = object5;
                                                            try {
                                                                CallSite callSite5 = callSite2;
                                                                callSite5 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l);
                                                                callSite5 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l);
                                                                callSite5 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l);
                                                                d3 = 12.0;
                                                                callSite4 = WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5368217950638584224L, (long)l);
                                                                if (callSite3 == false) break block92;
                                                                if (callSite4 != false) break block93;
                                                            }
                                                            catch (class_151 class_15112) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15112, (long)5366296185931451977L, (long)l);
                                                            }
                                                            callSite4 = object4;
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite3 == false) break block94;
                                                                if (callSite4 == false) break block93;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15113, (long)5366296185931451977L, (long)l);
                                                            }
                                                            callSite4 = WindowHandlerBaseImpl.g("\u00d9", (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5353293741445631933L, (long)l), (long)5365378783533815215L, (long)l);
                                                            break block94;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15114, (long)5366296185931451977L, (long)l);
                                                        }
                                                    }
                                                    callSite4 = WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5365378783533815215L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite8, (double)callSite7, (double)callSite6, (double)callSite5, (double)d3, (int)callSite4, (long)5352722918507125479L, (long)l);
                                                        IDraggable iDraggable5 = iDraggable3;
                                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite10, (Object)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5351137804484323449L, (long)l), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable5, (long)5366348079430904773L, (long)l) + 2.0), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 2.0), (int)-1, (long)5353546340020507536L, (long)l);
                                                        n = iDraggable5 instanceof ResizeableWindow;
                                                        if (callSite3 == false) break block95;
                                                        if (n == false) break block96;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15115, (long)5366296185931451977L, (long)l);
                                                    }
                                                    CallSite callSite9 = callSite2;
                                                    IDraggable iDraggable6 = iDraggable3;
                                                    WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable6, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 7.0), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l) - 7.0), (float)1.0f, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5365378783533815215L, (long)l), (long)5352020827271596850L, (long)l);
                                                    WindowHandlerBaseImpl.g("\u00d9", (Object)callSite9, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable6, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 2.3333333333333335), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l) - 2.3333333333333335), (float)1.0f, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5365378783533815215L, (long)l), (long)5352020827271596850L, (long)l);
                                                    WindowHandlerBaseImpl.g("\u00d9", (Object)callSite9, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 4.666666666666667), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l)), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l) - 4.666666666666667), (float)1.0f, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5365378783533815215L, (long)l), (long)5352020827271596850L, (long)l);
                                                }
                                                catch (class_151 class_15116) {
                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15116, (long)5366296185931451977L, (long)l);
                                                }
                                            }
                                            WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366599795244541145L, (long)l), (float)1.0f, (int)WindowHandlerBaseImpl.g("\u00d9", (Object)object6, (long)5365378783533815215L, (long)l), (long)5366153698177944661L, (long)l);
                                            n = object4;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (callSite3 == false) break block97;
                                                                                if (n == false) break block98;
                                                                            }
                                                                            catch (class_151 class_15117) {
                                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15117, (long)5366296185931451977L, (long)l);
                                                                            }
                                                                            double d8 = d - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 4.0 - 8.0);
                                                                            n = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                                                            if (callSite3 == false) break block97;
                                                                        }
                                                                        catch (class_151 class_15118) {
                                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15118, (long)5366296185931451977L, (long)l);
                                                                        }
                                                                        if (n < 0) break block98;
                                                                    }
                                                                    catch (class_151 class_15119) {
                                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15119, (long)5366296185931451977L, (long)l);
                                                                    }
                                                                    double d9 = d - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l));
                                                                    n = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                                                    if (callSite3 == false) break block97;
                                                                }
                                                                catch (class_151 class_15120) {
                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15120, (long)5366296185931451977L, (long)l);
                                                                }
                                                                if (n > 0) break block98;
                                                            }
                                                            catch (class_151 class_15121) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15121, (long)5366296185931451977L, (long)l);
                                                            }
                                                            double d10 = d2 - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 1.0);
                                                            n = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                                            if (callSite3 == false) break block97;
                                                        }
                                                        catch (class_151 class_15122) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15122, (long)5366296185931451977L, (long)l);
                                                        }
                                                        if (n < 0) break block98;
                                                    }
                                                    catch (class_151 class_15123) {
                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15123, (long)5366296185931451977L, (long)l);
                                                    }
                                                    double d11 = d2 - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 12.0);
                                                    n = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                                    if (callSite3 == false) break block97;
                                                }
                                                catch (class_151 class_15124) {
                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15124, (long)5366296185931451977L, (long)l);
                                                }
                                                if (n > 0) break block98;
                                            }
                                            catch (class_151 class_15125) {
                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15125, (long)5366296185931451977L, (long)l);
                                            }
                                            n = 3 >> 1;
                                            break block97;
                                        }
                                        catch (class_151 class_15126) {
                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15126, (long)5366296185931451977L, (long)l);
                                        }
                                    }
                                    n = false;
                                }
                                boolean bl = n;
                                try {
                                    if (bl) {
                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 4.0 - 8.0), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l), (double)12.0, (double)12.0, (int)WindowHandlerBaseImpl.g("\u00de", (int)(3 & 4), (float)0.35f, (long)5352294982139667980L, (long)l), (long)5352722918507125479L, (long)l);
                                    }
                                }
                                catch (class_151 class_15127) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15127, (long)5366296185931451977L, (long)l);
                                }
                                try {
                                    if (WindowHandlerBaseImpl.g("\u00f9", (Object)iDraggable, (long)5365292305541739877L, (long)l) != null) {
                                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (Object)WindowHandlerBaseImpl.g("\u00f9", (Object)iDraggable, (long)5365292305541739877L, (long)l), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 2.0 - 8.0), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 2.0), (double)8.0, (double)8.0, (long)5352162422358811517L, (long)l);
                                    }
                                }
                                catch (class_151 class_15128) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15128, (long)5366296185931451977L, (long)l);
                                }
                                try {
                                    try {
                                        iDraggable2 = iDraggable3;
                                        if (callSite3 == false) break block99;
                                        if (!(iDraggable2 instanceof IPinnable)) break block100;
                                    }
                                    catch (class_151 class_15129) {
                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15129, (long)5366296185931451977L, (long)l);
                                    }
                                    iDraggable2 = iDraggable3;
                                }
                                catch (class_151 class_15130) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15130, (long)5366296185931451977L, (long)l);
                                }
                            }
                            object2 = (IPinnable)((Object)iDraggable2);
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    object3 = object4;
                                                                    if (callSite3 == false) break block101;
                                                                    if (object3 == false) break block102;
                                                                }
                                                                catch (class_151 class_15131) {
                                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15131, (long)5366296185931451977L, (long)l);
                                                                }
                                                                double d12 = d - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 4.0 - 8.0 - 4.0 - 8.0);
                                                                object3 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                                                if (callSite3 == false) break block101;
                                                            }
                                                            catch (class_151 class_15132) {
                                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15132, (long)5366296185931451977L, (long)l);
                                                            }
                                                            if (object3 < 0) break block102;
                                                        }
                                                        catch (class_151 class_15133) {
                                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15133, (long)5366296185931451977L, (long)l);
                                                        }
                                                        double d13 = d - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 8.0 - 4.0);
                                                        object3 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                                                        if (callSite3 == false) break block101;
                                                    }
                                                    catch (class_151 class_15134) {
                                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15134, (long)5366296185931451977L, (long)l);
                                                    }
                                                    if (object3 > 0) break block102;
                                                }
                                                catch (class_151 class_15135) {
                                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15135, (long)5366296185931451977L, (long)l);
                                                }
                                                double d14 = d2 - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 1.0);
                                                object3 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                                                if (callSite3 == false) break block101;
                                            }
                                            catch (class_151 class_15136) {
                                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15136, (long)5366296185931451977L, (long)l);
                                            }
                                            if (object3 < 0) break block102;
                                        }
                                        catch (class_151 class_15137) {
                                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15137, (long)5366296185931451977L, (long)l);
                                        }
                                        double d15 = d2 - (WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 12.0);
                                        object3 = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
                                        if (callSite3 == false) break block101;
                                    }
                                    catch (class_151 class_15138) {
                                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15138, (long)5366296185931451977L, (long)l);
                                    }
                                    if (object3 > 0) break block102;
                                }
                                catch (class_151 class_15139) {
                                    throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15139, (long)5366296185931451977L, (long)l);
                                }
                                object3 = 4 ^ 5;
                                break block101;
                            }
                            catch (class_151 class_15140) {
                                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15140, (long)5366296185931451977L, (long)l);
                            }
                        }
                        object3 = false;
                    }
                    Object object6 = object3;
                    try {
                        try {
                            object = object6;
                            if (callSite3 == false) break block103;
                            if (object != false) {
                            }
                            break block104;
                        }
                        catch (class_151 class_15141) {
                            throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15141, (long)5366296185931451977L, (long)l);
                        }
                        WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 4.0 - 8.0 - 4.0 - 8.0), (double)WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l), (double)12.0, (double)12.0, (int)WindowHandlerBaseImpl.g("\u00de", (int)(3 ^ 3), (float)0.35f, (long)5352294982139667980L, (long)l), (long)5352722918507125479L, (long)l);
                    }
                    catch (class_151 class_15142) {
                        throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15142, (long)5366296185931451977L, (long)l);
                    }
                }
                object = WindowHandlerBaseImpl.g("\u00d9", (Object)object2, (long)5350472411823062757L, (long)l);
            }
            try {
                IDraggable iDraggable7 = iDraggable;
                callSite = object != false ? WindowHandlerBaseImpl.g("\u00f9", (Object)iDraggable7, (long)5352528484938632605L, (long)l) : WindowHandlerBaseImpl.g("\u00f9", (Object)iDraggable7, (long)5353686132725863487L, (long)l);
            }
            catch (class_151 class_15143) {
                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15143, (long)5366296185931451977L, (long)l);
            }
            CallSite callSite10 = callSite;
            try {
                if (callSite10 != null) {
                    WindowHandlerBaseImpl.g("\u00d9", (Object)callSite2, (Object)callSite10, (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5366348079430904773L, (long)l) + WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5352854065535795972L, (long)l) - 2.0 - 8.0 - 4.0 - 8.0), (double)(WindowHandlerBaseImpl.g("\u00d9", (Object)iDraggable3, (long)5364512777959651512L, (long)l) + 2.0), (double)8.0, (double)8.0, (long)5352162422358811517L, (long)l);
                }
            }
            catch (class_151 class_15144) {
                throw WindowHandlerBaseImpl.g("\u00de", (Object)class_15144, (long)5366296185931451977L, (long)l);
            }
        }
    }

    /*
     * Loose catch block
     * Could not resolve type clashes
     */
    @Override
    public boolean consumeMouseClick(double d, double d2, int n) {
        int n2;
        block53: {
            int n3;
            block54: {
                int n4;
                WindowHandlerBaseImpl c_8137F7;
                int n5;
                block51: {
                    block52: {
                        WindowHandlerBaseImpl c_8137F72;
                        block46: {
                            block47: {
                                int n6;
                                block48: {
                                    IScrollable iScrollable;
                                    block50: {
                                        int n7;
                                        block44: {
                                            block45: {
                                                boolean bl;
                                                long l;
                                                block56: {
                                                    block55: {
                                                        l = c ^ 0x5D2B19494603L;
                                                        n5 = PanelHandlerBaseImpl.field203();
                                                        c_8137F7 = iScrollable2;
                                                        c_8137F72 = c_8137F7;
                                                        if (n5 == 0) break block44;
                                                        if (c_8137F72.field403 == null) break block45;
                                                        break block55;
                                                        try {} catch (Exception exception) {
                                                            throw WindowHandlerBaseImpl.a(exception);
                                                        }
                                                    }
                                                    if (n != 0) break block45;
                                                    break block56;
                                                    try {} catch (Exception exception) {
                                                        throw WindowHandlerBaseImpl.a(exception);
                                                    }
                                                }
                                                try {
                                                    block57: {
                                                        c_8137F72 = c_8137F7;
                                                        if (n5 == 0) break block44;
                                                        break block57;
                                                        try {} catch (Exception exception) {
                                                            throw WindowHandlerBaseImpl.a(exception);
                                                        }
                                                    }
                                                    if (c_8137F72.field372 == null) break block45;
                                                }
                                                catch (Exception exception) {
                                                    throw WindowHandlerBaseImpl.a(exception);
                                                }
                                                try {
                                                    c_8137F7.field372.action().run();
                                                    c_8137F7.field403 = null;
                                                    bl = true;
                                                }
                                                catch (Exception exception) {
                                                    long unused2 = 0x7D6BD5B69293D82CL ^ l;
                                                    Object[] objectArray = new Object[5 >> 2];
                                                    objectArray[2 & 5] = exception;
                                                    WindowHandlerBaseImpl.g("\u00d9", (Object)RusherhackImpl49.field591, (Object)"Error while executing context action", (Object)objectArray, (long)-8474870976903216773L, (long)l);
                                                }
                                                return bl;
                                            }
                                            c_8137F72 = c_8137F7;
                                        }
                                        try {
                                            if (n5 == 0) break block46;
                                            if (c_8137F72.field91 != null) {
                                            }
                                            break block47;
                                        }
                                        catch (Exception exception) {
                                            throw WindowHandlerBaseImpl.a(exception);
                                        }
                                        IScrollable iScrollable2 = c_8137F7.field91;
                                        double d3 = ((WindowContent)iScrollable2).getX();
                                        double d4 = ((WindowContent)iScrollable2).getY();
                                        double d5 = ((ComboBoxComponent)iScrollable2).getWidth() + 12.0 + 2.0;
                                        double d6 = ((ComboBoxComponent)iScrollable2).getHeight();
                                        int n8 = n7 = 5 >> 3;
                                        while (true) {
                                            block49: {
                                                if (n8 >= ((ComboBoxComponent)iScrollable2).getOptions().size()) break;
                                                String string = ((ComboBoxComponent)iScrollable2).getOptions().get(n7);
                                                double d7 = d4 + d6 * (double)(n7 + (5 >> 2));
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n6 = d == d3 ? 0 : (d > d3 ? 1 : -1);
                                                                                    if (n5 == 0) break block48;
                                                                                    if (n5 == 0) continue;
                                                                                }
                                                                                catch (Exception exception) {
                                                                                    throw WindowHandlerBaseImpl.a(exception);
                                                                                }
                                                                                if (n6 < 0) break block49;
                                                                            }
                                                                            catch (Exception exception) {
                                                                                throw WindowHandlerBaseImpl.a(exception);
                                                                            }
                                                                            double d8 = d - (d3 + d5);
                                                                            n8 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                                                            if (n5 == 0) continue;
                                                                        }
                                                                        catch (Exception exception) {
                                                                            throw WindowHandlerBaseImpl.a(exception);
                                                                        }
                                                                        if (n8 > 0) break block49;
                                                                    }
                                                                    catch (Exception exception) {
                                                                        throw WindowHandlerBaseImpl.a(exception);
                                                                    }
                                                                    n8 = d2 == d7 ? 0 : (d2 > d7 ? 1 : -1);
                                                                    if (n5 == 0) continue;
                                                                }
                                                                catch (Exception exception) {
                                                                    throw WindowHandlerBaseImpl.a(exception);
                                                                }
                                                                if (n8 < 0) break block49;
                                                            }
                                                            catch (Exception exception) {
                                                                throw WindowHandlerBaseImpl.a(exception);
                                                            }
                                                            double d9 = d2 - (d7 + d6);
                                                            n8 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                                            if (n5 == 0) continue;
                                                        }
                                                        catch (Exception exception) {
                                                            throw WindowHandlerBaseImpl.a(exception);
                                                        }
                                                        if (n8 > 0) break block49;
                                                    }
                                                    catch (Exception exception) {
                                                        throw WindowHandlerBaseImpl.a(exception);
                                                    }
                                                    IScrollable iScrollable3 = iScrollable2;
                                                    iScrollable = iScrollable3;
                                                    ((ComboBoxComponent)iScrollable3).setSelected(string);
                                                    break block50;
                                                }
                                                catch (Exception exception) {
                                                    throw WindowHandlerBaseImpl.a(exception);
                                                }
                                            }
                                            n8 = ++n7;
                                        }
                                        iScrollable = iScrollable2;
                                    }
                                    ((ComboBoxComponent)iScrollable).setOpen(false);
                                    n6 = 5 >> 2;
                                    c_8137F7.field91 = null;
                                }
                                return n6 != 0;
                            }
                            c_8137F72 = c_8137F7;
                            c_8137F7.field403 = new ArrayList<ContextAction>();
                        }
                        try {
                            try {
                                try {
                                    try {
                                        n4 = c_8137F72.invoke121.isHovered(d, d2);
                                        if (n5 == 0) break block51;
                                        if (n4 != 0) {
                                        }
                                        break block52;
                                    }
                                    catch (Exception exception) {
                                        throw WindowHandlerBaseImpl.a(exception);
                                    }
                                    n4 = c_8137F7.invoke121.mouseClicked(d, d2, n);
                                    if (n5 == 0) break block51;
                                }
                                catch (Exception exception) {
                                    throw WindowHandlerBaseImpl.a(exception);
                                }
                                if (n4 == 0) break block52;
                            }
                            catch (Exception exception) {
                                throw WindowHandlerBaseImpl.a(exception);
                            }
                            n4 = 2 ^ 3;
                            break block51;
                        }
                        catch (Exception exception) {
                            throw WindowHandlerBaseImpl.a(exception);
                        }
                    }
                    n4 = 0;
                }
                n3 = n4;
                try {
                    WindowHandlerBaseImpl c_8137F73 = c_8137F7;
                    super.consumeMouseClick(d, d2, n);
                    n2 = c_8137F73.field403.size();
                    if (n5 == 0) break block53;
                    WindowHandlerBaseImpl c_8137F74 = c_8137F7;
                    if (n2 > 0) {
                    }
                    break block54;
                }
                catch (Exception exception) {
                    throw WindowHandlerBaseImpl.a(exception);
                }
                c_8137F74.string40 = (int)d;
                c_8137F7.method35 = (int)d2;
                n3 = 3 & 5;
                return n3 != 0;
            }
            c_8137F74.field403 = null;
            n2 = n3;
        }
        return n2 != 0;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean consumeElementMouseClick(Window var1_1, double var2_2, double var4_3, int var6_4) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public boolean isElementHovered(Window iDraggable, double d, double d2) {
        long l = c ^ 0x2D28A617C641L;
        WindowHandlerBaseImpl c_8137F7 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = c_8137F7;
        try {
            if (((WindowHandlerBaseImpl)iDraggable).string150 == iDraggable2) {
                return 5 >> 2;
            }
        }
        catch (class_151 class_1512) {
            throw WindowHandlerBaseImpl.a(class_1512);
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception a(Exception exception) {
        return exception;
    }

    private static String b(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2C07;
        if (f[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/WindowHandlerBaseImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            WindowHandlerBaseImpl.f[n2] = WindowHandlerBaseImpl.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowHandlerBaseImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/WindowHandlerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x67A;
        if (WindowHandlerBaseImpl.l[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/WindowHandlerBaseImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WindowHandlerBaseImpl.l[n2] = n3;
        }
        return WindowHandlerBaseImpl.l[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = WindowHandlerBaseImpl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/WindowHandlerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (s[n3] != null) {
            return n3;
        }
        Object object = r[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 42;
            case 2 -> 25;
            case 3 -> 58;
            case 4 -> 36;
            case 5 -> 43;
            case 6 -> 3;
            case 7 -> 46;
            case 8 -> 53;
            case 9 -> 12;
            case 10 -> 20;
            case 11 -> 18;
            case 12 -> 34;
            case 13 -> 15;
            case 14 -> 4;
            case 15 -> 31;
            case 16 -> 59;
            case 17 -> 32;
            case 18 -> 9;
            case 19 -> 45;
            case 20 -> 6;
            case 21 -> 11;
            case 22 -> 17;
            case 23 -> 47;
            case 24 -> 56;
            case 25 -> 23;
            case 26 -> 35;
            case 27 -> 1;
            case 28 -> 24;
            case 29 -> 13;
            case 30 -> 63;
            case 31 -> 14;
            case 32 -> 2;
            case 33 -> 39;
            case 34 -> 49;
            case 35 -> 21;
            case 36 -> 55;
            case 37 -> 60;
            case 38 -> 48;
            case 39 -> 16;
            case 40 -> 38;
            case 41 -> 41;
            case 42 -> 27;
            case 43 -> 52;
            case 44 -> 40;
            case 45 -> 50;
            case 46 -> 62;
            case 47 -> 0;
            case 48 -> 28;
            case 49 -> 8;
            case 50 -> 61;
            case 51 -> 51;
            case 52 -> 7;
            case 53 -> 44;
            case 54 -> 22;
            case 55 -> 5;
            case 56 -> 30;
            case 57 -> 33;
            case 58 -> 37;
            case 59 -> 57;
            case 60 -> 10;
            case 61 -> 19;
            case 62 -> 29;
            default -> 54;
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
        WindowHandlerBaseImpl.s[n3] = new String(cArray);
        return n3;
    }

    private static void e() {
        Object[] objectArray = r;
        r[0] = "9my\u0017Y8%w{KC,5t0ZD?31m\\_9?qy\u0017x(\"kwWL";
        objectArray[1] = ":&mJK\u00141)|\u0005*\u001a:\"x_";
        objectArray[2] = "N\nH\u001e^aR\u0010JBDuB\u0013\u0001S@}D\u0016[\u001eEyQ\u0014\u0001\u00ca";
        objectArray[3] = "lo-`'rpu/<=f`vd-:uf39+!sjs-`\u0017hlq//;Tfi>';`";
        objectArray[4] = "\u0019Z)? 9\u0005@+c:-\u0015C`r>%\u0013F:?3<\u001f\u0006<t<(\u0013Z`w=\"\u0002\u0006\u0007W=\"\u0002z+\u007f6)\u0004M<";
        objectArray[5] = "\n\u0019T\r<$\u0001\u0016EBP'\u000f\u0014G\r|";
        objectArray[6] = Boolean.TYPE;
        WindowHandlerBaseImpl.s[6] = "java/lang/Boolean";
        objectArray[7] = "2\u0015T0\u00048.\u000fVl\u001e,>\f\u001d}\u001a$8\tG0\u0017=4IU{\u00179(\u0015V0\u001b\"9\u0012_{X\u00192\u0000Tr\u0013,?\u000bVS\u0019)(\u000bV";
        objectArray[8] = "\t&c\u0000tN\u0015<a\\nZ\u0005?*MjR\u0003:p\u0000oV\u00168*\u0566";
        objectArray[9] = ":\u000f\u0015%$X1\u0000\u0004jOL3\u000b\u00130c[>";
        objectArray[10] = "\u001d%t\u001e}.\u0001?vBg:\u0011<=Sc2\u00179g\u001ef6\u0002;=\u04ba";
        objectArray[11] = Integer.TYPE;
        WindowHandlerBaseImpl.s[11] = "java/lang/Integer";
        objectArray[12] = "'w9\bAn;m;T[z+npE\\i-+2IT|!k9\bzW'b";
        objectArray[13] = "7/\u00102h.< \u0001}\u00156/'\b4";
        objectArray[14] = "\u0011\u0002\u000b\u0019\u001a+d\"\u0000\u0016\u000bd\u0005,\u000b\u001d\u000f>q";
        objectArray[15] = Void.TYPE;
        WindowHandlerBaseImpl.s[15] = "java/lang/Void";
        objectArray[16] = "g\"\u000460\u0015{8\u0006j*\u0001k;M{.\tm>\u00176#\u0010a~\u0016ql\u0017a>\u0007w5Nk?\rl'\u0018|~ w,\u0014m(\u0017Y!\u0014a?\r";
        objectArray[17] = "FV}\u001ch.ZL\u007f@r:JO4Qv2LJn\u001cs6YH4\u04c0";
        objectArray[18] = "t{\u007fw*\u0003ha}+0\u0017xb6:4\u001f~glw1\u001bke6\u0278";
        objectArray[19] = "Qi( 9lMs*|#x]pam'p[u; *iW5:genWu+a<7Hr*yeUWh;X\"|I?\fa'lSu";
        objectArray[20] = "b\u001e5\u0003R\t~\u00047_H\u001dn\u0007|NL\u0015h\u0002&\u0003A\fdB'D\u000e\u000bd\u00026BWRn\u0003<YE\u0012yB1BM\fb\u00027CTRN\u0003?OO>b\u0014\u0011BM\fb\u00027CT";
        objectArray[21] = ";)*$Fl'3(x\\x70ciXp159$Ui=u?oZ}1)cmFx$3$i\u001aP\u0013),z\\p7";
        objectArray[22] = "rvrU\u001d\u0004nlp\t\u0007\u0010~o;\u0018\u0003\u0018xjaU\u000e\u0001t*s\u001e\u000e\u0005hvpU\u0018\u0018s`z\fA&tjq\u0014\u0018";
        objectArray[23] = ";lIr0\u0012%dS=R\u000e\"y";
        objectArray[24] = "\u0019'P}(w\u0005=R!2c\u0015>\u001906k\u0013;C}3o\u00069\u0019\u008c";
        objectArray[25] = "\u0016Uz\u0000Q{\nOx\\Ko\u001aL3ML|\u001c\t~ANc\u0018Iy\u0000Fv\u001aBmZJa\u0017T3jJ}\tFiMKK\u0001Dx^Wg\u0016I";
        objectArray[26] = "J\u0014#-\u001aqV\u000e!q\u0000eF\rj`\u0004m@\b0-\u0437";
        objectArray[27] = "LsC_p\u0015PiA\u0003j\u0001@j\n\u0012m\u0012F/H\u001ee\u0007JoC_N\u000fDfA\u0003";
        objectArray[28] = "#&\u0006d\n]?<\u00048\u0010I/?O)\u0014A):\u0015d\u0019X%z\u0007/\u0019\\9&\u0004d\u001bG!9\u0000$\u001c\u0006-&\u0006d1\\)93/\u001eM>1\u000f)\u001d";
        objectArray[29] = "@s\u0012|%F\\i\u0010 ?RLj[1;ZJo\u0001|6CF/\u0000;yDFo\u0011= \u001dYh\u0010%ydFo\u0011= eFd\u0002";
        objectArray[30] = Double.TYPE;
        WindowHandlerBaseImpl.s[30] = "java/lang/Double";
        objectArray[31] = "7Iy>1)+S{b+=;P0s/5=Uj>\",1\u0015lu-8=I0B&2<^lS,2,^fd";
        objectArray[32] = ",&VcZ90<T?@- ?\u001f.D%&:EcI<*zD$\u0006;*:U\"_b ;_9M\"7zf$F(,#r\"F8&:E";
        objectArray[33] = "2\u001b+O&Z9\u0014:\u0000ZC6\u0014<LdS";
        objectArray[34] = "[e~\u000b|\u0014G\u007f|Wf\u0000W|7Fb\bQym\u000bg\fD{7\u049a";
        objectArray[35] = "g9k\u0012nX{#iNtLk \"_pDm%x\u0012}]ae~YrIm9\"uNHf/iN}Od.>x";
        objectArray[36] = "\u001c4Q\u0012\u001e\u0012\u0000.SN\u0004\u0006\u0010-\u0018_\u0000\u000e\u0016(B\u0012\r\u0017\u001ahDY\u0002\u0003\u00164\u0018u>\u0002\u001d\"SN\t\u0015A\u0002";
        objectArray[37] = "L[X\u001ce<PAZ@\u007f(@B\u0011Q{ FGK\u001cv9J\u0007J[9>JG[]`gt@QVx>kHQV{,Qk^Ar";
        objectArray[38] = "p\r;6\u0007Mm\u0018c\u0014F@u\u001e";
        objectArray[39] = "+\\\u00151y\u00147F\u0017mc\u0000'E\\|d\u0013!\u0000\u001bq\u007f\u00046H\u0013|n\u0012jg\"ve\u000f%L\u001ez";
        objectArray[40] = "-\u000f&rel1\u0015$.\u007fx!\u0016o?{p'\u00135rvi+S459\\.\u0018,9ym\u0000\u001c29";
        objectArray[41] = Float.TYPE;
        WindowHandlerBaseImpl.s[41] = "java/lang/Float";
        objectArray[42] = "_\u000f\u0003#l]C\u0015\u0001\u007fvIS\u0016JnqZUS\u0011ywDCS'brGB(\u0010dr[";
        objectArray[43] = "\u000eX\u0019qX%\u0012B\u001b-B1\u0002AP<F9\u0004D\nqK \b\u0004\r&Y$\u0004GP\u0016}9\u000fN\u0011(g1\u000fK\u0019:X";
        objectArray[44] = "<h\rH2d\"`\u0017\u0007Ue3{\u001a]sc";
        objectArray[45] = "M\u0018$2$~A\u0010%ymrA\u001a$s-?M\u0018%p&rZY\u0005u0e]";
        objectArray[46] = "lOPoQNpUR3KZ`V\u0019\"ORfSCoBKj\u0013e4PSfO\u007f @PBm~";
        objectArray[47] = "G\u0014O?Z}[\u000eMc@iK\r\u0006rDaM\b\\?AeX\n\u0006\u0555";
        objectArray[48] = "+(\u0017?:`72\u0015c t'1^r$|!4\u0004?!x46^c-{ ?\u0002?\u0225";
        objectArray[49] = "\"Mw\u000e\u0007B>WuR\u001dV.T>C\u0019^(Qd\u000e\u0014G$\u0011eI[r!Z}E\u001bC\u0005^~D\u0019R?}qS\u0010";
        objectArray[50] = "AWRlGB]MP0]VMN\u001b!ZEK\u000bF'ACGKRl{BCGP0fRZQ\\,R";
        objectArray[51] = "StL^\\\u001bX{]\u0011;\u0019Mp]Z\u0000";
        objectArray[52] = "X[ek\u0013#X[r7\u001f,B\u0010r)\u001f9Ea\"vL";
        objectArray[53] = "-f&\f;(1|$P!<!\u007foA%4'z5\f(-+:4Kg)*q,Gg\u0014\u0016|$O,\u0010#z E,/";
        objectArray[54] = ";uy8DQ;undH^!>nzHK&O9%\u001e";
        objectArray[55] = "M\u0010\u000f6QrO\u000eFUZiP\u000b\u0010+C/D1\u001cyXv";
        objectArray[56] = "L[\u0012P;HL[\u0005\f7GV\u0010\u0005\u00127RQaWNb\u0010";
        objectArray[57] = "\u000e5+z!X\u000e5<&-W\u0014~<8-B\u0013\u000fle|";
        objectArray[58] = "0$6EG0,>4\u0019]$<=\u007f\bY,:8%ET56x\u0016\u0007Z'>:\"";
        objectArray[59] = "8~DD\u000b\u0013$dF\u0018\u0011\u00074g\r\t\u0015\u000f2bWD\u0018\u0016>\"V\u0003W\u0011>bG\u0005\u000eH\u0000eM\u000e\u0016\u0011\u001fmM\u000e\u0015\u0003%NB\u0019\u001cB\u0000eM\u000e\u0016\u0011\u0004eG\u000f";
        objectArray[60] = "\u0013kjaPQ\u000fqh=JE\u001fr#,NM\u0019wyaKI\fu#\u0174";
        objectArray[61] = "Z\u0002 aO\u0000F\u0018\"=U\u0014V\u001bi,Q\u001cP\u001e3aT\u0018E\u001ci\u028f";
        objectArray[62] = "1t\f\u0013JY-n\u000eOPM=mE^TE;h\u001f\u0013Y\\7(\u0018DKX;kE~W@1t\u0018";
        objectArray[63] = "u!hB\u0002$i;j\u001e\u00180y8!\u000f\u001c8\u007f={B\u0011!s}|\t\u0004%s=hB3>v<}?\u0015%n:a\u000b";
        objectArray[64] = "+<!\u0002Pw 30M3z55";
        objectArray[65] = "6OF`\u00146*UD<\u000e\":V\u000f-\n*<SU`\u000730\u0013G+\u00077,OD`\u0011*7YN9H\u0011<NH4\u0003\";QD\u0019\u000f-=RV";
        objectArray[66] = "O,},pV\u001d,$-\u000f]_\u0006x5bFI*\u001f/eZN{/zj\u0003\u001cF{!iV\u0019v..0\u0004$z\u007f07P\u001b%!$l<";
        objectArray[67] = "@B\u0012\u0013\"@D\u001aJ\u0012\u0019WA\u0000\u0016\u0011\u007f>O\u000e\u0019\nhQ\u0014A\u001b\f\u0019";
        objectArray[68] = "\u0001y+\u0019\u0012\b\u001eq&\\v\u0518~&$_\u0015TFm.DK";
        objectArray[69] = "\u001e\\+0yc\u0001T&u\u001d\u04b9a\u0003$v~?YH.m ";
        objectArray[70] = "@\u00171z\\n\u0001Xfq$`UI9{$3\u0000E%c_uT\u001c*b$1\u0005[af_qZZ;\u001dMnJ\u001b7%\u0019d\u0002OX";
        objectArray[71] = ",\\Sdz;n\u001f\u000ba@1;\u001bbd&,;\u000b:9 1n\u000b\u0005f~%5gSa2w9_\u0007kz#V";
        objectArray[72] = "Xf6CX \u000fuu\u001f%\u027dey\u007f\u0000@3\u000ekt\u0003A";
        objectArray[73] = "Bj\u0003~\r\u0005\u001c~Wut\u04d6{?\u0007\u007f\u0017\u001cCt\rdI";
        objectArray[74] = "$9\u0012g\tY{:\u0011c{N,):[\u001fK'?WkJD~mj";
        objectArray[75] = "~F_n@R>\u0019^4;F(\u0007y+AH#\u0014}6WU%{\u00132UN~\u0006O/[EE\u001fH1Q\u0014uJGh\u0003)";
        objectArray[76] = "w\u0006^W=V \u0015\u001d\u000b@\u0524J\u0018I\u00148\u001c+\u0013\u0014\u0018#";
        objectArray[77] = "\u0012el\u001fX\u0018H=/CQgD7mz_\u0003V7Kk|g\u001bdvU_\u0019@8hE6";
        objectArray[78] = "A\u0006dD|\u0011\u0016\u0015'\u0018\u0001\u0011\u0011\u0011z\u0017{&\u0018\u001as\u0017g\u0017|\u0019{Cx\r\r\u001d'\u0011?k\u0018\rg\u0011bR\u0005\u0011d\u001f\u0001\u000f\u0016\u0011|G1Z\u0019H.ze\u0001\u001a\u001d+J0\u000eCO\u0016\u0013e\u0019A\u0018.GoQ\u0015w";
        objectArray[79] = "\u0011\n\u0004*\u007f\u0014\u0004\u0006\u001c'\u000e\u02caa\u0001\u001c#u\u000e\u0005\u0001J~|o\u001a\u001dC`o\u000b\u001aK\u001ei\u000e\u0014\u0006B\u0000zj\u0014P\u001f\t\u001bu\bY\u0001\u001a\u007fu^\u0004\b{rj\u001d\\\u0015C&`U\bz";
        objectArray[80] = "c\b;z\u0004!*S)u\u0005M5\\-\u0015\u0019+6V.1#& \\<,xtcKj-\u00045<@+1x";
        objectArray[81] = "\u000b\u0016:Q\u0006v\u000f\u000f$\u000f9sW\u000b1\u0002P\u007fn\u00051\u0012T\u0019\f\f.WU&SR:\f9";
        objectArray[82] = "hIhq#McA(r\\NkJ<) Ik+*+g\u001cnB!#'\u001f\u0011";
        objectArray[83] = "2U\u0012wO\u0017eFQ+2\u02c3\u000f\u0014^.C\u0004qO\u00020S";
        objectArray[84] = "*h({x\\}7>w\u0014Y*-\u0010yuY'-Pp~P-l`%q\t\u007fQ";
        objectArray[85] = "nNeU>dz@s\u0003\u00072|\u0003K[j8|:~]n2|\u0005\u0017\u0002>7!\u0003{Ke%.\u0002\u0017";
        objectArray[86] = "U\b\u00105ro\u0015W\u0011o\tx\u0014\\\u0012Wun\u000fS\u0002\f8q\u0000RVqdl\u000eYmhcr\u0004\b]=l+V5\tfo~S\u0005\\i6,n\u0005Skx}\u0010^\u000fuh\u0014\n_\u000bf4$_PR4\t";
        objectArray[87] = "E\u0016nu\u000fK\u0004Y9~wB[K\u0007{\u0013]\u0000H?/\u0019\u0015T'";
        objectArray[88] = "\tm\"N\u000e]^~a\u0012s\u02384rk\r\u0016N_``\u000e\u0017";
        objectArray[89] = "QGi\u00147<\u0006T*HJ\u04bal\u000f&R;\"]Rv[!+";
        objectArray[90] = "=\"\u001fP\u0001e|mH[ym?z\tm\u0014j9z\u0010X\u001dlEw\u001cQ\u0013<u\"\u0013\bA\u0001!y\u0010]D1tvI\u000fye/u\u001c\nI0 ,N7\u001dk#yK\u0007Hdz+v\u0007Gf4z\b\\\u001bx$\u0013\u001fS\u000b<*+KYChE";
        objectArray[91] = "(C\u0011Ar\u007f!\u0019\u001fLl\u001ci\u0006\u001eG\u007ff`7\u0018Fqf\u0011E@_-rn\u001f\u0018\u001cq{\u0011";
        objectArray[92] = "\\\u0005\u0002\u007f\u00169XYP8p'_\u0014dg\u001c4Rh_l\u0016\"\u000fX\ncOp2";
        objectArray[93] = ":_\n<E\u000e?^Qe\u0016>f\tL:ARTX\fk\u001b>3ZW+O@h\u0006I;&";
        objectArray[94] = "|s\u001bo\nU|2B:Xh>/\u0005QZ\u0013$0\u0018mXhy\"\u00023[W&|\u0016h7\f/$\u00136\u0007Y }A\u000bS\u0002#(D;\u0006\rzzybS\u001ax-A6YR,B";
        objectArray[95] = "\u0006h~\u0006\u007fI\u001bvaYD\u001fd+gQ#\b\u0019wz_(3U\u007flX\u007fN\tbbSD";
        objectArray[96] = "x0\u0019I\u000f\u00059\u007fNBw\rzh\u000fj\u0016\u0007m\u0001\u0014D\u0011\u000b=1AKHY\u0000e\u001aH\u001d\\00\u0015\u0011Oadk\u0016DJQ1dO\u0016w\u0005jg\u001a\u0013GPe>H.\f\u00068z\u0011J\fPesp\u001eI\u0006qh\u000eE\u0015\u0018a\u0001\u0019J\u0005\\o9M@M\b\u0000";
        objectArray[97] = "'D\u001dFI*|\u000b\u001f@8??PsS\\7\u007fYK\u0007V\u007f+6";
        objectArray[98] = "r?\r\u0016R\u001f3pZ\u001d*\u0017pg\u001b>P\u0012rn\u0005\u001ap\u0016ar\r\u0017E\u001fg\u000e\nJW\u001ece\u0018AT\u001f\nj\u000e\u0017@F:?\u0001N\u0012{nd\u0002\u001b\u0017K;k[I*\u001f`h\u000eL\u001aJo1\\qN\u0011ldYA\u001b\u001e56d\u0018N\t7a\\LDAc\u000e";
        objectArray[99] = "\r5\u0000/_XZ&Cs\"M]8<vD^j)\u0014}OX]>r*\u001f_\t?\tj@^SD";
        objectArray[100] = "~l\u001e\u001fYIyl\u0018\u001b6Lx}C\u0005NYxyC\u0015G02*B\u000f_Niv\\\u001f6Ke,^\u001fRK3qW~\u0006\u000eeeL\u0000]R{u%";
        objectArray[101] = "7\u001f6%%dr\u001f3.Ce'\b\f.8k \u0010?\u0010\"l&\u0013-4Ce(J-t%0'\u00153O";
        objectArray[102] = "Kt/#\u0006aO,w\"=yH/'F\fzO-q;PgA&J";
        objectArray[103] = "25bf2\u00126i0!T\u0004:\u0013?x/\u000e\\1?mi\fde5%=c";
        objectArray[104] = "!\u001epSc\r\u007f\n$X\u001a\u0511\u0018Hu@c\bd\u0016a\u0014h";
        objectArray[105] = "n+\r~&x9t\u001brJinn2i't\u0003.\u0015jr~<qK~)\u0012jv\u0007,%*>|OxJ";
        objectArray[106] = "jP\u000beuLcA\u001alL^\n\u0019\u0012n+IwE\u000f` r;M\u0019gw\u000fgP\u0017lL";
        objectArray[107] = "p`A\rvx's\u0002Q\u000b\u054eM|\nKdn'+U]h";
        objectArray[108] = "\u000f.m)\u001eH\t:e  J\u001f;|B\u0019@\u0012!z~E\u0017O:\u0000";
        objectArray[109] = "\u0003J\u000f.\u001fqTYLrb`Y]\u0006m\u0007fs_\u0010u\u000fmB~\u001am\u0019fu_\u001c{\u0001\u000bPVDi\u0004zT\n\u0016.boT]\u0017-R:[\u0004E\u0010\u0006aXQ@ Sn\u0001\u0003} \\lOR\u0003{\u0000r_;Ap\u00193R\u0004\u001e.\rh>";
        objectArray[110] = "tZX tgaV@-\u0005\u0520\u0004\u001a\u0019vtuzAEhd\u001cmNU,j$9D\u001dx\u0005";
        objectArray[111] = "\u0018o\n}9iEy\u0006>E\u052cyiK=~r\u001f{\u001a}5";
        objectArray[112] = "\u000b=X\u0005:\u0013\u001e1@\bK\u04b1{$CFv\u0007CpI\u000e\"h";
        objectArray[113] = "!&ty\u0002\r'2|p<\t58_\u007fL\u0015\\\u007fyi\u0004\u0005c '}_i";
        objectArray[114] = "-5\r\u000eeW(b_\u0017\u001a\u0458\u00125_\u0012k\u000fln\u0003\f{f";
        objectArray[115] = "P8p'\u000bp\rb*o5+P\u007fjz~*VirzYNShw}\b~\u0006g./5*]d{*\u0005\u007fR=)\u0017\u0005pPsxi^,Nc\u0011+U5\u000fn.t\u000b!T\u0002";
        objectArray[116] = "L(=\u001aVbHto]0|O9H\u0002KkF,u%YvOE5\u0006^t\u00198i\u001bP\u007f\"";
        objectArray[117] = "Qn\u000f\u001bj\f\u0006k\u0006L\u0018\u001a\u001bp\f\b\u0018F\u0004d\fIe\u001a\u0019j\u0007rqO[;ZB\u007fJ\u0004kk\u001b|\u0005\\eSOvM\b\n";
        objectArray[118] = "M\u0007z!T\nHXd:8\u0000SFm\u0016\\\bQUf'd\u0002h_x[V\b\rAf*RT_\u0006\u00002\\\u0017\tW8fV_]8";
        objectArray[119] = "\b[XO|\u001b_H\u001b\u0013\u0001\u00b65FH\u0010p\u0011HPJ\u000b{";
        objectArray[120] = "`U\b\u0001\f,e\n\u0016\u001a`,t\u0016-\u001a\u0006/~\u00159\u001c\u0004$cj\u001c\u0016Y:\u007f\u001b\u0018J\u000b}\u0019\u0013\u0010@X<p\u0018\u0018\u0000[C";
        objectArray[121] = "\rD\u001d`pPZ\u001b\u000bl\u001c[\u001b:\u001dbz:\\\u001d\u001e7p\u0005\u0003C\nl\u001c";
        objectArray[122] = "\u0012Y3v\u000brP\u001aks1b\u0013:;qWn\u0004bfwJ;\u0004]9)^`h";
        objectArray[123] = "\bB\u000bR\u0003}\rCP\u000bPMT\u0014MT\u0007!fE\f\fZM\u0001GVE\t3Z\u001bHU`";
        objectArray[124] = "WjgOa[\u0000q~L[W\u0011Vp\u00194R\u0007f\u0017J;MRf(\u0015eY\t\n";
        objectArray[125] = "fyG!\u0017[9zD%eLni`|\u0003Odj?s\b\u001azsNwTH=\u0015";
        objectArray[126] = "\fa]\u0006i)\u0018oKPP\u007f\u001e,p\t6|\u0014/j\u00016y\u001c=Uh-{\u0017:I\u0006h{\u00121/";
        objectArray[127] = "C\bAUy2\u001c\u000bBQ\u000b%K\u0018hio @\u000e\u0004Y:/\u0019\\9";
        objectArray[128] = "\u0017o2\u001a&t@0$\u0016Je\u0017*\u0011\u0018.s\u0011*'\u0019J/\u001f8-N7s\u00026&u#z\bk%Mwp@?J";
        objectArray[129] = "l\u0016X\n\u0002wg\f__a&f\u000bxX\u0007%f\rOOa1:\u001eEM\u0005puIN5";
        objectArray[130] = "\u001as{29\u007fM`8nDd\\Oma!hA~Ik:h]oe\f*h\u001e{o}.4L<\th.cM?9=!:\u001f\u0002mf\"o\u001a28i{='>iw|i\u0018a7c'\u0005";
        objectArray[131] = "-*jCKpz9)\u001f6\u03b0\u00101&\u0018S1n5~@R";
        objectArray[132] = "\u001fo\u0002.\brMo[/w\u03cbtiZvN|\u00139\u001b)K\u0018\u001da\u0012t\u0018 IkZ w";
        objectArray[133] = "K\u0002vo\u0013\u0014I\u000b \r\u0005G\\9$i\u0017G ^!m\u0000P\u001c\u0002v0\u001b*";
        objectArray[134] = "BO3LU;F\u0013a\u000b3+Wlm^N1AN\n\tS1\u0014N5V\r%O\"";
        objectArray[135] = "\n)\u007fd0`\u000f($=cPV\u007f9b4<d.y2mP\u0003,\"s:.Xp<cS";
        objectArray[136] = "\u001bn\u000b\u0016qh\u001f2YQ\u0017|\u0012~I\u0002\\}\u0014hQ\u0002{\u0019\u0011iT\u0005*)Df\rW\u0017}\u001feXR'(\u0010<\no''\u0012r[\u0011|{\fb2SwbMo\r\f)v\u0016\u0003";
        objectArray[137] = "?W,ReJ\"K/\\\u0006\u001c!D%Yg\u0018 -d\u0001e\u000e%V\"U<\u0001$-";
        objectArray[138] = "b]7Yrk7RhGIvlMd&y3jN`X\"ot^\t";
        objectArray[139] = "Q\u001c=A\ts\u000f\biJp`\u0005\u000f\tQ\u0016n\f\u0017>v\u0017i\u0014):^\u001cb\u0012\u001e-8K2\u0015J,C\u000bm\u0014\u0010W";
        objectArray[140] = "IW3\n\u000e|\u001cXl\u00145{ZXw\u001cI}\\5p\u0010Xq\u0018Qv\u0004Px&";
        objectArray[141] = "0b>y\u0007\u00194>l>a\u00133sKz\b\u00071naoaT>t?l^\u000b``d\u0000\u0005\u00028e:0P\ra7\u0007d\u000b\u000e4271\u0004Wf\u000fnd\u0013U17:n[\u0001^";
        objectArray[142] = "$r\u0005\u001e2~saFBO\u01d1\u0019g\u001dF%9)2\u0012\u001fw\u0004}i\u0011Jr4(fH\u0018Om}qJOw9w9\u001e ";
        objectArray[143] = "Wbn'\u000e<\u0000q-{s\u0260jp-'K8\u001a\u007f~bK";
        objectArray[144] = "\u00035u\f&b\u00169m\u0001W\u016as,nOjvKxd\u0007>\u0019";
        objectArray[145] = "|zfcl\u0002fq\";Q\u0004`h\u000298\u000f`\u0014\"5i\u0010lp\"c4\u0019\r";
        objectArray[146] = "Drc#^7\u0013a \u007f#\u0174yn(eL!\u00139ws@";
        objectArray[147] = "\u001b\t\f$H0\u0006\u0015\u000f*+q\u0018\b\u0010O\u00123\u0013\u0002F=@hN\u0012\u0007O";
        objectArray[148] = "Kh|U\u0015\u0006\u001c{?\th\u0397vvlU\u0017G\u0010#c\n\t";
        objectArray[149] = "LmP\u0013D\rGe\u0010\u0010;.qF h;\u001dW4STR\u0016_tP";
        objectArray[150] = "\u001d? \u001bX\u0007H0\u007f\u0005c\u000e\u001f!\u001eT]\u0006\u00034`\u000f\u0001\u0018\u0013]'\b\u0003\u000b\ba{_^\u0010r";
        objectArray[151] = "w\u001c\u001fu\u0015-%\u001cFtj=q\u0010\u0011\u007f\u0010Gx\f\fy\t~e\u0010\u000fwj#v\u0010\u0017/ZvyIE\u0012\u000e-z\u001c@\"[\"#N}{\u000e5!\u0019E/\u0004}uv";
        objectArray[152] = "$#*\u0016 )el}\u001dX,'X>\u0010<!=t,qd-'*/N;s3qC";
        objectArray[153] = "g&13!<&if8Y4e~'\u000e43c~>;=5Xj$08>r\u0017<>?2\"'i1f`\u001fs223e/&=kaX{}>>dh.rglY<uq2iiiz(`T\"?'l90\"izeXdg?n~&?;!~\u001710+ep/e:c1\u001f";
        objectArray[154] = "5\u000bZ(^2rKP|\u0014Si]VyK?[\n\u0010'\u001ch\f\t\u0011#J0<\f\u0010x\u0013c\f";
        objectArray[155] = "~8\"\u0002\u0019\t)+a^d\u001aCw+S\u0019B96 Z\\s}2?AU\t<96\u0004d";
        objectArray[156] = "(|G%E\u0018nz\u001d()\u001e>m}OM\u001b5{\u0010\u007f\u0018\u0014l)-";
        objectArray[157] = "\u001d!U(\u000eOJ2\u0016ts\u0192 `\u0019q\u0002\\^;Eo\u0012";
        objectArray[158] = "\u0015mkJu\u0006\u0000asG\u0004\u042aemd\u00045\f\u001exh\u001c8";
        objectArray[159] = "\t\u001cgl_\"\r@5+9<\n\r\u001exX<\u0007\r^qS5\rLn$\\l_q";
        objectArray[160] = "h\u0010]+84?\u0003\u001ewE\u0228U\u0005Es/sePJ*}N1\u000bI\u007fx~d\u0004\u0010-E 8XVs4$d\n\u0011\u0015";
        objectArray[161] = "\u007fR\u007fh/$k\\i>\u0016vg\u0007j|m\u001d9\\cer~0\u0006mhl\u001d";
        objectArray[162] = "j?sj{9=,06\u0006\u019cWw?-6\u007flw=mt8";
        objectArray[163] = "m~Y]N\u0004j%N\u0015Vg\b\u0005qg\n[$xT\u0004\r\u000030L";
        objectArray[164] = "Xwl\\Rr]{\u007f_\u0000\t\u0004.c6Yc\u0007-.\u0006\fl^\u007f\u0013RWo\u000bz#\u0007X6YGw\\[c\\w\"S\u00021a";
        objectArray[165] = "Otky2\u0017Q1l.T\u0013[uR,0\u000fP\t<{3\u0003Twg'-\u0013=";
        objectArray[166] = "*k\f1X\b}4\u001a=4\r*.3&H\u0003 4\u000f^[\u0000y-O8\u000e\u000f&3t";
        objectArray[167] = "g8<\u000f\\\u0010e%\"Zl\u0016t:4\u0018\u0017\u0001\u0019+;\\\u0013W\u007f~4\u0003\rlv&g\u001dW\n#)8\u0003l";
        objectArray[168] = "9\u001e\u000bs\u0012\b~^\u0001'XinD\u0016&\f>9\u001aF\u007f`P9_@%\u001c\u0011fT\u00019";
        objectArray[169] = "%t~\u0016\b\u0019!(,Qn\u0013&e\t\b\u0005\u00150t+oR\b0!+P\rV$zG\u0006\n\u001avv\u007fR\u0000R\"\u0019";
        objectArray[170] = "\u0019q \u00115\u0013\u001d-rVS\u0003\f\\~\u0016>\u0018\u001ap\u0019\f9\u0004\u001d!)Y6]O\u001c}\u00025\bJ,(\rlZw y\u0013k\u000eH\u007f'\u00070b";
        objectArray[171] = "Q\u0011S<\f1TF\u0001%s\u01een\u0011\u0001 \u0002i\u0010J]>\u0012\u0000";
        objectArray[172] = "d5Z\u0006;\u00073&\u0019ZF\u0537Y*E\u0001?\u001b(.\u0019Sx";
        objectArray[173] = "\u0019r6i\u0013QNau5n\u0551$m\u007f*\u000bBO\u007ft)\n";
        objectArray[174] = "gULo]=l]\fl\";sK-\u0018hT.\t\u0010&K*uU\u000e6\"";
        objectArray[175] = "_#\u0019R\"\u0019\b|\u000f^N\u001c_f>\\\"\u000fR\u001a\u0005W(\u0019\u000f*PXqK2";
        objectArray[176] = ":<\u0000sY3%4\r6=\u0459E(\u00196\u0002`:)\u000e(\u0003";
        objectArray[177] = ",\u001e\u0012\n!b|_M\u000fEO\u0007xqt\u0000\u0005,\u001e\u0012\n!b|_M\u000f";
        objectArray[178] = "\u001aa\u0001ICI\\g[D/O\fp:#KJ\u0007fV\u0013\u001eE^4k";
        objectArray[179] = "\u0019*\u001d3\u0015VG>I8lEM99-\nVz(\u0011&\u0001PM?wqQW\u0019>\f1\u000eVCE";
        objectArray[180] = "\u0013>eZU-Lpj\u001e\u0003MOi\u0003\u001f\u0000=\u001bpbX@7O:";
        objectArray[181] = "x\n!vWi8U ,,}.K\u0012(Jn\u0003Z= LnCS6)F/s\u00069p\u0014\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[182] = "Bl\u0005:\u001dIGm^cNy\u001e:C<\u0019\u0015,n\u0002mOF{g\u0001;\u000f\u0010\u0005<]%\u001fy\u00123Ma\u0011AF9\u00055~";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowHandlerBaseImpl.q(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowHandlerBaseImpl.r[n] = clazz = Class.forName(s[n]);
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
        Field field = WindowHandlerBaseImpl.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowHandlerBaseImpl.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = WindowHandlerBaseImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowHandlerBaseImpl.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowHandlerBaseImpl.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowHandlerBaseImpl.i(clazz3, string2, clazz2)) != null) {
                    WindowHandlerBaseImpl.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowHandlerBaseImpl.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowHandlerBaseImpl.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowHandlerBaseImpl.r(139592161196422L, 0L);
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
        Method method = WindowHandlerBaseImpl.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowHandlerBaseImpl.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = WindowHandlerBaseImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = s[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowHandlerBaseImpl.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowHandlerBaseImpl.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowHandlerBaseImpl.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowHandlerBaseImpl.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowHandlerBaseImpl.r(139592161196422L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowHandlerBaseImpl.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowHandlerBaseImpl.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowHandlerBaseImpl.r(139592161196422L, 0L);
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
            if (c == '\u00f9' || c == '\u00d6' || c == 'C' || c == '\u00fc') {
                field = WindowHandlerBaseImpl.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowHandlerBaseImpl.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowHandlerBaseImpl.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/WindowHandlerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowHandlerBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowHandlerBaseImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(WindowHandlerBaseImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

