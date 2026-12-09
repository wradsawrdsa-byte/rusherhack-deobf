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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ListView$ListItemView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.WindowHandlerBaseImpl;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class WindowContentHandlerBase$2
extends WindowContentHandlerBase {
    private final WindowHandlerBaseImpl method28;
    public final /* synthetic */ WindowHandlerBaseImpl field407;
    private static final long b = RusherhackImpl47.a(1886900348212175432L, -5932482528435632430L, MethodHandles.lookup().lookupClass()).a(281270001333165L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    @Override
    public void renderTextField(TextFieldComponent object, double d, double d2, WindowView windowView) {
        Object object2;
        block5: {
            block6: {
                long l = b ^ 0x730E8D9DDAC9L;
                WindowContentHandlerBase$2 c_A9EE1B = object3;
                Object object3 = object;
                object = c_A9EE1B;
                int n = PanelHandlerBaseImpl.field203();
                WindowView windowView2 = windowView;
                IRenderer2D iRenderer2D = windowView2.getRenderer();
                windowView2.getFontRenderer();
                int n2 = n;
                Object object4 = object3;
                object2 = object4;
                Object object5 = object3;
                ((WindowContent)object5).isHovered(d, d2);
                Color color = ((WindowContentHandlerBase$2)object).method28.getWindowColor(((WindowContent)object3).getWindow());
                double d3 = ((WindowContent)object4).getX();
                double d4 = ((WindowContent)object5).getY();
                double d5 = ((TextFieldComponent)object4).getWidth();
                double d6 = ((TextFieldComponent)object4).getHeight();
                try {
                    try {
                        iRenderer2D.drawRectangle(d3, d4, d5, d6, ColorUtils.transparency(Color.LIGHT_GRAY.getRGB(), 0.1f));
                        if (n2 == 0) break block5;
                        if (((TextFieldComponent)object2).isFocused()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw WindowContentHandlerBase$2.b(class_1512);
                    }
                    iRenderer2D.drawRectangleOutline(d3, d4, d5, d6, 1.0f, color.getRGB());
                }
                catch (class_151 class_1513) {
                    throw WindowContentHandlerBase$2.b(class_1513);
                }
            }
            object2 = object3;
        }
        ((TextFieldComponent)object2).renderContent(d, d2, windowView);
    }

    @Override
    public void renderButton(ButtonComponent object, double object2, double object3, WindowView object4) {
        block68: {
            boolean bl;
            long l;
            block70: {
                block69: {
                    Object object5;
                    double d;
                    double d2;
                    CallSite callSite;
                    CallSite callSite2;
                    CallSite callSite3;
                    block66: {
                        block67: {
                            Object object6;
                            float f;
                            double d3;
                            double d4;
                            Object object7;
                            double d5;
                            Object object8;
                            CallSite callSite4;
                            CallSite callSite5;
                            CallSite callSite6;
                            block64: {
                                CallSite callSite7;
                                block65: {
                                    Object object9;
                                    float f2;
                                    double d6;
                                    Object object10;
                                    double d7;
                                    double d8;
                                    Object object11;
                                    CallSite callSite8;
                                    Object object12;
                                    block62: {
                                        CallSite callSite9;
                                        block63: {
                                            Object object13;
                                            float f3;
                                            Object object14;
                                            double d9;
                                            Object object15;
                                            Object object16;
                                            Object object17;
                                            block60: {
                                                CallSite callSite10;
                                                block61: {
                                                    Object object18;
                                                    float f4;
                                                    double d10;
                                                    Object object19;
                                                    Object object20;
                                                    Object object21;
                                                    Object object22;
                                                    block58: {
                                                        CallSite callSite11;
                                                        block59: {
                                                            Object object23;
                                                            CallSite callSite12;
                                                            CallSite callSite13;
                                                            Object object24;
                                                            Object object25;
                                                            block56: {
                                                                block57: {
                                                                    Object object26;
                                                                    Object object27;
                                                                    block53: {
                                                                        block55: {
                                                                            block51: {
                                                                                block52: {
                                                                                    Object object28;
                                                                                    block49: {
                                                                                        block50: {
                                                                                            l = b ^ 0x2839E04D9356L;
                                                                                            WindowContentHandlerBase$2 c_A9EE1B = object29;
                                                                                            Object object29 = object;
                                                                                            object = c_A9EE1B;
                                                                                            WindowView windowView = object4;
                                                                                            object4 = WindowContentHandlerBase$2.c("o", (Object)windowView, (long)5846515609374536629L, (long)l);
                                                                                            callSite6 = WindowContentHandlerBase$2.c("o", (Object)windowView, (long)5854463408508566409L, (long)l);
                                                                                            callSite3 = WindowContentHandlerBase$2.c("h", (long)5847417419588620027L, (long)l);
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            object28 = WindowContentHandlerBase$2.c("o", (Object)object29, (long)5846803187538870735L, (long)l);
                                                                                                            if (callSite3 == false) break block49;
                                                                                                            if (object28 == false) break block50;
                                                                                                        }
                                                                                                        catch (class_151 class_1512) {
                                                                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_1512, (long)5853091241391221011L, (long)l);
                                                                                                        }
                                                                                                        object28 = WindowContentHandlerBase$2.c("o", (Object)object29, (double)object2, (double)object3, (long)5847216034217906872L, (long)l);
                                                                                                        if (callSite3 == false) break block49;
                                                                                                    }
                                                                                                    catch (class_151 class_1513) {
                                                                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_1513, (long)5853091241391221011L, (long)l);
                                                                                                    }
                                                                                                    if (object28 == false) break block50;
                                                                                                }
                                                                                                catch (class_151 class_1514) {
                                                                                                    throw WindowContentHandlerBase$2.c("h", (Object)class_1514, (long)5853091241391221011L, (long)l);
                                                                                                }
                                                                                                object28 = 3 & 5;
                                                                                                break block49;
                                                                                            }
                                                                                            catch (class_151 class_1515) {
                                                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_1515, (long)5853091241391221011L, (long)l);
                                                                                            }
                                                                                        }
                                                                                        object28 = false;
                                                                                    }
                                                                                    object27 = object28;
                                                                                    try {
                                                                                        try {
                                                                                            object26 = object27;
                                                                                            if (callSite3 == false) break block51;
                                                                                            if (object26 == false) {
                                                                                            }
                                                                                            break block52;
                                                                                        }
                                                                                        catch (class_151 class_1516) {
                                                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_1516, (long)5853091241391221011L, (long)l);
                                                                                        }
                                                                                        WindowContentHandlerBase$2.c("o", (Object)object29, (3 & 4) != 0, (long)5853440224551500582L, (long)l);
                                                                                    }
                                                                                    catch (class_151 class_1517) {
                                                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_1517, (long)5853091241391221011L, (long)l);
                                                                                    }
                                                                                }
                                                                                object26 = WindowContentHandlerBase$2.c("o", (Object)object29, (long)5846803187538870735L, (long)l);
                                                                            }
                                                                            try {
                                                                                block54: {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (callSite3 == false) break block53;
                                                                                                if (object26 == false) break block54;
                                                                                            }
                                                                                            catch (class_151 class_1518) {
                                                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_1518, (long)5853091241391221011L, (long)l);
                                                                                            }
                                                                                            object26 = WindowContentHandlerBase$2.c("o", (Object)object29, (long)5853161390562929332L, (long)l);
                                                                                            if (callSite3 == false) break block53;
                                                                                        }
                                                                                        catch (class_151 class_1519) {
                                                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_1519, (long)5853091241391221011L, (long)l);
                                                                                        }
                                                                                        if (object26 == false) break block55;
                                                                                    }
                                                                                    catch (class_151 class_15110) {
                                                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_15110, (long)5853091241391221011L, (long)l);
                                                                                    }
                                                                                }
                                                                                object26 = true;
                                                                                break block53;
                                                                            }
                                                                            catch (class_151 class_15111) {
                                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_15111, (long)5853091241391221011L, (long)l);
                                                                            }
                                                                        }
                                                                        object26 = false;
                                                                    }
                                                                    object12 = object26;
                                                                    callSite8 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("H", (Object)object, (long)5854075952991582667L, (long)l), (Object)WindowContentHandlerBase$2.c("o", (Object)object29, (long)5847266418770553215L, (long)l), (long)5847472971581351851L, (long)l);
                                                                    Object object30 = object29;
                                                                    object2 = WindowContentHandlerBase$2.c("o", (Object)object30, (long)5852992890194927074L, (long)l);
                                                                    object3 = WindowContentHandlerBase$2.c("o", (Object)object30, (long)5851457886927757492L, (long)l);
                                                                    callSite5 = WindowContentHandlerBase$2.c("o", (Object)object30, (long)5853342176836084122L, (long)l);
                                                                    callSite4 = WindowContentHandlerBase$2.c("o", (Object)object30, (long)5846717694691965441L, (long)l);
                                                                    try {
                                                                        try {
                                                                            object25 = object2;
                                                                            object24 = object3;
                                                                            callSite13 = callSite5;
                                                                            callSite12 = callSite4;
                                                                            object23 = object27;
                                                                            if (callSite3 == false) break block56;
                                                                            if (object23 == false) break block57;
                                                                        }
                                                                        catch (class_151 class_15112) {
                                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_15112, (long)5853091241391221011L, (long)l);
                                                                        }
                                                                        object23 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("\u00c0", (long)5847149291454918404L, (long)l), (long)5847616100685165756L, (long)l);
                                                                        break block56;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_15113, (long)5853091241391221011L, (long)l);
                                                                    }
                                                                }
                                                                object23 = false;
                                                            }
                                                            try {
                                                                try {
                                                                    WindowContentHandlerBase$2.c("o", (Object)object4, (double)object25, (double)object24, (double)callSite13, (double)callSite12, (int)WindowContentHandlerBase$2.c("h", (int)object23, (float)0.35f, (long)5846737712320683028L, (long)l), (long)5854284252257187475L, (long)l);
                                                                    object22 = object4;
                                                                    Object object31 = object2;
                                                                    object21 = object31;
                                                                    object20 = object3;
                                                                    object19 = object31;
                                                                    d10 = object3 + callSite4;
                                                                    f4 = 1.0f;
                                                                    object18 = object12;
                                                                    if (callSite3 == false) break block58;
                                                                    callSite11 = callSite8;
                                                                    if (object18 == false) break block59;
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw WindowContentHandlerBase$2.c("h", (Object)class_15114, (long)5853091241391221011L, (long)l);
                                                                }
                                                                object18 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite11, (long)5854162525306462949L, (long)l), (long)5854162525306462949L, (long)l), (long)5847616100685165756L, (long)l);
                                                                break block58;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_15115, (long)5853091241391221011L, (long)l);
                                                            }
                                                        }
                                                        object18 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite11, (long)5852824264851874818L, (long)l), (long)5847616100685165756L, (long)l);
                                                    }
                                                    try {
                                                        try {
                                                            WindowContentHandlerBase$2.c("o", (Object)object22, (double)object19, (double)object20, (double)object21, (double)d10, (float)f4, (int)object18, (long)5853805558994247780L, (long)l);
                                                            object17 = object4;
                                                            Object object32 = object2;
                                                            object16 = object3;
                                                            object15 = object32;
                                                            d9 = object32 + callSite5;
                                                            object14 = object3;
                                                            f3 = 1.0f;
                                                            object13 = object12;
                                                            if (callSite3 == false) break block60;
                                                            callSite10 = callSite8;
                                                            if (object13 == false) break block61;
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_15116, (long)5853091241391221011L, (long)l);
                                                        }
                                                        object13 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite10, (long)5854162525306462949L, (long)l), (long)5854162525306462949L, (long)l), (long)5847616100685165756L, (long)l);
                                                        break block60;
                                                    }
                                                    catch (class_151 class_15117) {
                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_15117, (long)5853091241391221011L, (long)l);
                                                    }
                                                }
                                                object13 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite10, (long)5852824264851874818L, (long)l), (long)5847616100685165756L, (long)l);
                                            }
                                            try {
                                                try {
                                                    WindowContentHandlerBase$2.c("o", (Object)object17, (double)object15, (double)object16, (double)d9, (double)object14, (float)f3, (int)object13, (long)5853805558994247780L, (long)l);
                                                    object11 = object4;
                                                    d8 = object2 + callSite5;
                                                    Object object33 = object3;
                                                    d7 = object2 + callSite5;
                                                    object10 = object33;
                                                    d6 = object33 + callSite4;
                                                    f2 = 1.0f;
                                                    object9 = object12;
                                                    if (callSite3 == false) break block62;
                                                    callSite9 = callSite8;
                                                    if (object9 == false) break block63;
                                                }
                                                catch (class_151 class_15118) {
                                                    throw WindowContentHandlerBase$2.c("h", (Object)class_15118, (long)5853091241391221011L, (long)l);
                                                }
                                                object9 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite9, (long)5852824264851874818L, (long)l), (long)5847616100685165756L, (long)l);
                                                break block62;
                                            }
                                            catch (class_151 class_15119) {
                                                throw WindowContentHandlerBase$2.c("h", (Object)class_15119, (long)5853091241391221011L, (long)l);
                                            }
                                        }
                                        object9 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite9, (long)5854162525306462949L, (long)l), (long)5847616100685165756L, (long)l);
                                    }
                                    try {
                                        try {
                                            WindowContentHandlerBase$2.c("o", (Object)object11, (double)d8, (double)object10, (double)d7, (double)d6, (float)f2, (int)object9, (long)5853805558994247780L, (long)l);
                                            object8 = object4;
                                            Object object34 = object2;
                                            d5 = object3 + callSite4;
                                            object7 = object34;
                                            d4 = object34 + callSite5;
                                            d3 = object3 + callSite4;
                                            f = 1.0f;
                                            object6 = object12;
                                            if (callSite3 == false) break block64;
                                            callSite7 = callSite8;
                                            if (object6 == false) break block65;
                                        }
                                        catch (class_151 class_15120) {
                                            throw WindowContentHandlerBase$2.c("h", (Object)class_15120, (long)5853091241391221011L, (long)l);
                                        }
                                        object6 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite7, (long)5852824264851874818L, (long)l), (long)5847616100685165756L, (long)l);
                                        break block64;
                                    }
                                    catch (class_151 class_15121) {
                                        throw WindowContentHandlerBase$2.c("h", (Object)class_15121, (long)5853091241391221011L, (long)l);
                                    }
                                }
                                object6 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)callSite7, (long)5854162525306462949L, (long)l), (long)5847616100685165756L, (long)l);
                            }
                            try {
                                try {
                                    WindowContentHandlerBase$2.c("o", (Object)object8, (double)object7, (double)d5, (double)d4, (double)d3, (float)f, (int)object6, (long)5853805558994247780L, (long)l);
                                    callSite2 = callSite6;
                                    callSite = WindowContentHandlerBase$2.c("o", (Object)object29, (long)5853365768656273511L, (long)l);
                                    d2 = object2 + callSite5 / 2.0 - WindowContentHandlerBase$2.c("o", (Object)callSite6, (Object)WindowContentHandlerBase$2.c("o", (Object)object29, (long)5853365768656273511L, (long)l), (long)5853243794522323702L, (long)l) / 2.0;
                                    d = object3 + callSite4 / 2.0 - WindowContentHandlerBase$2.c("o", (Object)callSite6, (long)5846909954367444020L, (long)l) / 2.0 + 1.0;
                                    object5 = WindowContentHandlerBase$2.c("o", (Object)object29, (long)5846803187538870735L, (long)l);
                                    if (callSite3 == false) break block66;
                                    if (object5 == false) break block67;
                                }
                                catch (class_151 class_15122) {
                                    throw WindowContentHandlerBase$2.c("h", (Object)class_15122, (long)5853091241391221011L, (long)l);
                                }
                                object5 = -1;
                                break block66;
                            }
                            catch (class_151 class_15123) {
                                throw WindowContentHandlerBase$2.c("h", (Object)class_15123, (long)5853091241391221011L, (long)l);
                            }
                        }
                        object5 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("\u00c0", (long)5854019483506476189L, (long)l), (long)5847616100685165756L, (long)l);
                    }
                    try {
                        try {
                            WindowContentHandlerBase$2.c("o", (Object)callSite2, (Object)callSite, (double)d2, (double)d, (int)object5, (long)5852641619105918135L, (long)l);
                            if (callSite3 != false) break block68;
                            if (WindowContentHandlerBase$2.c("h", (long)5854575114907050641L, (long)l) == false) break block69;
                        }
                        catch (class_151 class_15124) {
                            throw WindowContentHandlerBase$2.c("h", (Object)class_15124, (long)5853091241391221011L, (long)l);
                        }
                        bl = false;
                        break block70;
                    }
                    catch (class_151 class_15125) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_15125, (long)5853091241391221011L, (long)l);
                    }
                }
                bl = true;
            }
            WindowContentHandlerBase$2.c("h", (boolean)bl, (long)5852434693170521717L, (long)l);
        }
    }

    @Override
    public void renderListItem(ListItemContent listItemContent, double d, double d2, WindowView object) {
        CallSite callSite;
        Object object2;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        reference var10_12;
        Object object3;
        CallSite callSite5;
        CallSite callSite6;
        Object object4;
        Object object5;
        long l;
        block13: {
            Object object6;
            block11: {
                block12: {
                    l = b ^ 0x69A8CC4635A5L;
                    WindowContentHandlerBase$2 c_A9EE1B = object5;
                    object5 = object;
                    object = c_A9EE1B;
                    Object object7 = object5;
                    object4 = WindowContentHandlerBase$2.c("o", (Object)object7, (long)-589479616998009530L, (long)l);
                    callSite6 = WindowContentHandlerBase$2.c("o", (Object)object7, (long)-590962337684955782L, (long)l);
                    callSite5 = WindowContentHandlerBase$2.c("h", (long)-588438038883244024L, (long)l);
                    ListItemContent listItemContent3 = listItemContent;
                    listItemContent3 = listItemContent;
                    CallSite callSite7 = WindowContentHandlerBase$2.c("o", (Object)listItemContent3, (long)-589058880107505019L, (long)l);
                    object3 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("H", (Object)object, (long)-590364622059233480L, (long)l), (Object)WindowContentHandlerBase$2.c("o", (Object)listItemContent, (long)-588027327772356724L, (long)l), (long)-588524325099388584L, (long)l);
                    var10_12 = WindowContentHandlerBase$2.c("o", (Object)listItemContent2, (long)-591867569850336495L, (long)l);
                    callSite4 = WindowContentHandlerBase$2.c("o", (Object)listItemContent3, (long)-592280100192975289L, (long)l);
                    callSite3 = WindowContentHandlerBase$2.c("o", (Object)listItemContent2, (long)-590888376454809764L, (long)l);
                    callSite2 = WindowContentHandlerBase$2.c("o", (Object)listItemContent2, (long)-591309635379835807L, (long)l);
                    try {
                        try {
                            object6 = callSite7;
                            if (callSite5 == false) break block11;
                            if (object6 == false) break block12;
                        }
                        catch (class_151 class_1512) {
                            throw WindowContentHandlerBase$2.c("h", (Object)class_1512, (long)-591912291396923424L, (long)l);
                        }
                        WindowContentHandlerBase$2.c("o", (Object)object4, (double)var10_12, (double)callSite4, (double)callSite3, (double)callSite2, (int)WindowContentHandlerBase$2.c("o", (Object)object3, (long)-588381323501366705L, (long)l), (long)-590577297368002464L, (long)l);
                    }
                    catch (class_151 class_1513) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_1513, (long)-591912291396923424L, (long)l);
                    }
                }
                try {
                    object2 = object5;
                    if (callSite5 == false) break block13;
                    object6 = object2 instanceof ListView$ListItemView;
                }
                catch (class_151 class_1514) {
                    throw WindowContentHandlerBase$2.c("h", (Object)class_1514, (long)-591912291396923424L, (long)l);
                }
            }
            if (object6 != false) {
                object2 = object5;
            } else {
                return;
            }
        }
        object4 = (ListView$ListItemView)object2;
        object4 = WindowContentHandlerBase$2.c("o", (Object)object4, (long)-589047023464255971L, (long)l);
        var10_12 += 2.0;
        CallSite callSite7 = callSite = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)object4, (long)-590784039666221618L, (long)l), (long)-591539777263384374L, (long)l);
        while (WindowContentHandlerBase$2.c("o", (Object)callSite7, (long)-588929906131138214L, (long)l) != false) {
            reference v11;
            block14: {
                CallSite callSite8;
                block15: {
                    object3 = (ListView$Column)((Object)WindowContentHandlerBase$2.c("o", (Object)callSite, (long)-589264571917426288L, (long)l));
                    object5 = WindowContentHandlerBase$2.c("o", (Object)listItemContent, (Object)object3, (long)-591422191887775120L, (long)l);
                    callSite3 = WindowContentHandlerBase$2.c("o", (Object)object4, (Object)object3, (long)-588567768084584780L, (long)l);
                    try {
                        callSite8 = WindowContentHandlerBase$2.c("o", (Object)callSite6, (Object)object5, (long)-591757531592221691L, (long)l);
                        v11 = callSite3 - 10.0;
                        if (callSite5 == false) break block14;
                        if (!(callSite8 > v11)) break block15;
                    }
                    catch (class_151 class_1515) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_1515, (long)-591912291396923424L, (long)l);
                    }
                    CallSite callSite9 = callSite6;
                    long unused0 = 0x4ED5C7A607C73BBFL ^ l;
                    callSite2 = WindowContentHandlerBase$2.c("o", (Object)callSite9, (Object)WindowContentHandlerBase$2.c("h", ":k:", (long)-589866932139232159L, (long)l), (long)-591757531592221691L, (long)l);
                    long unused1 = 0x4BA3D084BBA741BFL ^ l;
                    object5 = (String)((Object)WindowContentHandlerBase$2.c("o", (Object)callSite9, (Object)object5, (double)(callSite3 - callSite2 - 6.0), (long)-589681311747408607L, (long)l)) + "...";
                }
                callSite8 = WindowContentHandlerBase$2.c("o", (Object)callSite6, (Object)object5, (double)var10_12, (double)(callSite4 + 1.0), (int)-1, (long)-591234776557286844L, (long)l);
                v11 = var10_12 + callSite3;
            }
            var10_12 = v11;
            callSite7 = callSite;
        }
    }

    @Override
    public boolean handleMouseClicked(WindowContent windowContent, double d, double d2, int n, WindowView windowView) {
        boolean bl;
        block21: {
            WindowContentHandlerBase$2 c_A9EE1B;
            block22: {
                ComboBoxComponent comboBoxComponent;
                block24: {
                    ComboBoxComponent comboBoxComponent4;
                    block23: {
                        ComboBoxComponent comboBoxComponent2;
                        block27: {
                            block28: {
                                boolean bl2;
                                Object object;
                                int n2;
                                block25: {
                                    block26: {
                                        long l = b ^ 0x23E399C18C6L;
                                        n2 = PanelHandlerBaseImpl.field203();
                                        c_A9EE1B = comboBoxComponent4;
                                        try {
                                            bl = windowContent instanceof ComboBoxComponent;
                                            if (n2 == 0) break block21;
                                            if (!bl) break block22;
                                        }
                                        catch (class_151 class_1512) {
                                            throw WindowContentHandlerBase$2.b(class_1512);
                                        }
                                        comboBoxComponent4 = (ComboBoxComponent)windowContent;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (!windowView.getWindow().isFocused()) break block23;
                                                                    comboBoxComponent = c_A9EE1B.field407.string151;
                                                                    if (n2 == 0) break block24;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw WindowContentHandlerBase$2.b(class_1513);
                                                                }
                                                                if (comboBoxComponent != null) {
                                                                }
                                                                break block23;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw WindowContentHandlerBase$2.b(class_1514);
                                                            }
                                                            comboBoxComponent = c_A9EE1B.field407.string151;
                                                            if (n2 == 0) break block24;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw WindowContentHandlerBase$2.b(class_1515);
                                                        }
                                                        if (comboBoxComponent != comboBoxComponent4) break block23;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw WindowContentHandlerBase$2.b(class_1516);
                                                    }
                                                    Object object = comboBoxComponent4;
                                                    object = object;
                                                    bl2 = ((ComboBoxComponent)object2).isOpen();
                                                    if (n2 == 0) break block25;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw WindowContentHandlerBase$2.b(class_1517);
                                                }
                                                if (bl2) break block26;
                                            }
                                            catch (class_151 class_1518) {
                                                throw WindowContentHandlerBase$2.b(class_1518);
                                            }
                                            bl2 = 3 >> 1;
                                            break block25;
                                        }
                                        catch (class_151 class_1519) {
                                            throw WindowContentHandlerBase$2.b(class_1519);
                                        }
                                    }
                                    bl2 = false;
                                }
                                try {
                                    try {
                                        ((ComboBoxComponent)object).setOpen(bl2);
                                        WindowHandlerBaseImpl c_8137F7 = c_A9EE1B.field407;
                                        comboBoxComponent2 = comboBoxComponent4;
                                        if (n2 == 0) break block27;
                                        if (!comboBoxComponent2.isOpen()) break block28;
                                    }
                                    catch (class_151 class_15110) {
                                        throw WindowContentHandlerBase$2.b(class_15110);
                                    }
                                    comboBoxComponent2 = comboBoxComponent4;
                                    break block27;
                                }
                                catch (class_151 class_15111) {
                                    throw WindowContentHandlerBase$2.b(class_15111);
                                }
                            }
                            comboBoxComponent2 = null;
                        }
                        c_8137F7.field91 = comboBoxComponent2;
                        return 3 >> 1;
                    }
                    comboBoxComponent = comboBoxComponent4;
                }
                comboBoxComponent.setOpen(5 >> 3);
            }
            bl = super.handleMouseClicked(windowContent, d, d2, n, windowView);
        }
        return bl;
    }

    public WindowContentHandlerBase$2(WindowHandlerBaseImpl c_8137F7, WindowHandlerBaseImpl object) {
        WindowContentHandlerBase$2 c_A9EE1B = object2;
        Object object2 = object;
        object = c_A9EE1B;
        ((WindowContentHandlerBase$2)object).field407 = c_8137F7;
        ((WindowContentHandlerBase$2)object).method28 = object2;
    }

    @Override
    public void renderComboBox(ComboBoxComponent comboBoxComponent, double d, double d2, WindowView object) {
        CallSite callSite;
        double d3;
        Object object2;
        reference v28;
        reference v27;
        Object object3;
        reference var14_13;
        CallSite callSite2;
        CallSite callSite3;
        long l;
        block39: {
            CallSite callSite4;
            block37: {
                block38: {
                    float f;
                    double d4;
                    double d5;
                    float f2;
                    CallSite callSite5;
                    reference v17;
                    reference v16;
                    CallSite callSite6;
                    Object object4;
                    double d6;
                    CallSite callSite7;
                    reference var16_14;
                    CallSite callSite8;
                    block36: {
                        double d7;
                        block34: {
                            block35: {
                                Object object5;
                                block32: {
                                    block33: {
                                        double d8;
                                        WindowContentHandlerBase$2 c_A9EE1B;
                                        block30: {
                                            block31: {
                                                l = b ^ 0x2A6E3D813FEBL;
                                                c_A9EE1B = this;
                                                Object object6 = object;
                                                object = WindowContentHandlerBase$2.c("o", (Object)object6, (long)-171140429393748216L, (long)l);
                                                callSite3 = WindowContentHandlerBase$2.c("o", (Object)object6, (long)-179518206289881292L, (long)l);
                                                callSite4 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("H", (Object)c_A9EE1B, (long)-179905081834695306L, (long)l), (Object)WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent, (long)-173200001287125566L, (long)l), (long)-172429844179498218L, (long)l);
                                                callSite8 = WindowContentHandlerBase$2.c("h", (long)-172713723897301589L, (long)l);
                                                ComboBoxComponent comboBoxComponent2 = comboBoxComponent;
                                                WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent2, (double)(WindowContentHandlerBase$2.c("o", (Object)callSite3, (long)-172992796598667127L, (long)l) + 2.0), (long)-172558641830408286L, (long)l);
                                                callSite2 = WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent2, (long)-178173307244760737L, (long)l);
                                                var14_13 = WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent2, (long)-177452767215875063L, (long)l);
                                                var16_14 = WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent2, (long)-173169404189600789L, (long)l) + 12.0 + 2.0;
                                                callSite7 = WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent2, (long)-178785493510462950L, (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                d8 = d == callSite2 ? 0 : (d > callSite2 ? 1 : -1);
                                                                                if (callSite8 != false) break block30;
                                                                                if (d8 < 0) break block31;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_1512, (long)-178075602851576402L, (long)l);
                                                                            }
                                                                            double d8 = d - (callSite2 + var16_14);
                                                                            d8 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                                                            if (callSite8 != false) break block30;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_1513, (long)-178075602851576402L, (long)l);
                                                                        }
                                                                        if (d8 > 0) break block31;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_1514, (long)-178075602851576402L, (long)l);
                                                                    }
                                                                    d8 = d2 == var14_13 ? 0 : (d2 > var14_13 ? 1 : -1);
                                                                    if (callSite8 != false) break block30;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw WindowContentHandlerBase$2.c("h", (Object)class_1515, (long)-178075602851576402L, (long)l);
                                                                }
                                                                if (d8 < 0) break block31;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw WindowContentHandlerBase$2.c("h", (Object)class_1516, (long)-178075602851576402L, (long)l);
                                                            }
                                                            double d8 = d2 - (var14_13 + callSite7);
                                                            d8 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                                            if (callSite8 != false) break block30;
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw WindowContentHandlerBase$2.c("h", (Object)class_1517, (long)-178075602851576402L, (long)l);
                                                        }
                                                        if (d8 > 0) break block31;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw WindowContentHandlerBase$2.c("h", (Object)class_1518, (long)-178075602851576402L, (long)l);
                                                    }
                                                    d8 = 3 & 5;
                                                    break block30;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw WindowContentHandlerBase$2.c("h", (Object)class_1519, (long)-178075602851576402L, (long)l);
                                                }
                                            }
                                            d8 = 0.0;
                                        }
                                        d7 = d8;
                                        try {
                                            try {
                                                object5 = d7;
                                                if (callSite8 != false) break block32;
                                                if (object5 == false) break block33;
                                            }
                                            catch (class_151 class_15110) {
                                                throw WindowContentHandlerBase$2.c("h", (Object)class_15110, (long)-178075602851576402L, (long)l);
                                            }
                                            WindowContentHandlerBase$2.c("A", (Object)WindowContentHandlerBase$2.c("H", (Object)c_A9EE1B, (long)-172239900908034428L, (long)l), (ComboBoxComponent)comboBoxComponent, (long)-172169504477927775L, (long)l);
                                        }
                                        catch (class_151 class_15111) {
                                            throw WindowContentHandlerBase$2.c("h", (Object)class_15111, (long)-178075602851576402L, (long)l);
                                        }
                                    }
                                    object5 = WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent, (long)-172397025567464482L, (long)l);
                                }
                                d6 = object5;
                                try {
                                    try {
                                        object4 = object;
                                        callSite6 = callSite2;
                                        reference v17 = var14_13;
                                        v17 = var16_14;
                                        callSite5 = callSite7;
                                        f2 = 1.0f;
                                        d5 = d7;
                                        if (callSite8 != false) break block34;
                                        if (d5 == false) break block35;
                                    }
                                    catch (class_151 class_15112) {
                                        throw WindowContentHandlerBase$2.c("h", (Object)class_15112, (long)-178075602851576402L, (long)l);
                                    }
                                    double d4 = -1;
                                    d4 = d7;
                                    break block36;
                                }
                                catch (class_151 class_15113) {
                                    throw WindowContentHandlerBase$2.c("h", (Object)class_15113, (long)-178075602851576402L, (long)l);
                                }
                            }
                            d5 = 0.0;
                        }
                        d4 = d7;
                    }
                    try {
                        f = d4 != false ? 0.1f : 0.35f;
                    }
                    catch (class_151 class_15114) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_15114, (long)-178075602851576402L, (long)l);
                    }
                    try {
                        try {
                            WindowContentHandlerBase$2.c("o", (Object)object4, (double)callSite6, (double)v16, (double)v17, (double)callSite5, (float)f2, (int)WindowContentHandlerBase$2.c("h", (int)d5, (float)f, (long)-171476882690297687L, (long)l), (int)WindowContentHandlerBase$2.c("o", (Object)callSite4, (long)-172291774251984895L, (long)l), (long)-179726079020827594L, (long)l);
                            object3 = object;
                            reference v28 = callSite2 + var16_14 - 6.0;
                            v28 = var14_13;
                            object2 = callSite7;
                            d3 = 2.0;
                            if (callSite8 != false) break block37;
                            v28 = v28 + object2 / d3;
                            object2 = 6.0;
                            if (d6 == false) break block38;
                        }
                        catch (class_151 class_15115) {
                            throw WindowContentHandlerBase$2.c("h", (Object)class_15115, (long)-178075602851576402L, (long)l);
                        }
                        d3 = 180.0;
                        callSite = callSite4;
                        break block39;
                    }
                    catch (class_151 class_15116) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_15116, (long)-178075602851576402L, (long)l);
                    }
                }
                d3 = 0.0;
            }
            callSite = callSite4;
        }
        WindowContentHandlerBase$2.c("o", (Object)object3, (double)v27, (double)v28, (double)object2, (double)d3, (int)WindowContentHandlerBase$2.c("o", (Object)callSite, (long)-172291774251984895L, (long)l), (long)-172755664938595120L, (long)l);
        WindowContentHandlerBase$2.c("o", (Object)callSite3, (Object)WindowContentHandlerBase$2.c("o", (Object)comboBoxComponent, (long)-171582143937113982L, (long)l), (double)(callSite2 + 2.0), (double)(var14_13 + 2.0), (int)-1, (long)-178524556440043510L, (long)l);
    }

    @Override
    public void renderCheckBox(CheckBoxComponent object, double object2, double object3, WindowView object4) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        long l;
        block13: {
            block14: {
                CallSite callSite4;
                CallSite callSite5;
                block11: {
                    block12: {
                        l = b ^ 0x58F9E35D169DL;
                        WindowContentHandlerBase$2 c_A9EE1B = object5;
                        Object object5 = object;
                        object = c_A9EE1B;
                        WindowView windowView = object4;
                        object4 = WindowContentHandlerBase$2.c("o", (Object)windowView, (long)-3104794094952827266L, (long)l);
                        callSite3 = WindowContentHandlerBase$2.c("o", (Object)windowView, (long)-3101771008399606206L, (long)l);
                        Object object6 = object5;
                        Object object7 = object5;
                        CallSite callSite6 = WindowContentHandlerBase$2.c("o", (Object)object7, (double)object2, (double)object3, (long)-3103529070821484685L, (long)l);
                        callSite5 = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("H", (Object)object, (long)-3101102383000142848L, (long)l), (Object)WindowContentHandlerBase$2.c("o", (Object)object5, (long)-3103304413709390668L, (long)l), (long)-3103800998551002528L, (long)l);
                        object2 = WindowContentHandlerBase$2.c("o", (Object)object6, (long)-3102572473822734295L, (long)l);
                        object3 = WindowContentHandlerBase$2.c("o", (Object)object7, (long)-3098479626823129729L, (long)l);
                        callSite2 = WindowContentHandlerBase$2.c("o", (Object)object6, (long)-3104135265782700210L, (long)l);
                        callSite4 = WindowContentHandlerBase$2.c("h", (long)-3104080343664681763L, (long)l);
                        try {
                            try {
                                callSite = callSite6;
                                if (callSite4 != false) break block11;
                                if (callSite == false) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw WindowContentHandlerBase$2.c("h", (Object)class_1512, (long)-3102650594276250408L, (long)l);
                            }
                            CallSite callSite7 = callSite2;
                            WindowContentHandlerBase$2.c("o", (Object)object4, (double)object2, (double)object3, (double)callSite7, (double)callSite7, (int)WindowContentHandlerBase$2.c("h", (int)-1, (float)0.1f, (long)-3105029388810216993L, (long)l), (long)-3101317395677744296L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw WindowContentHandlerBase$2.c("h", (Object)class_1513, (long)-3102650594276250408L, (long)l);
                        }
                    }
                    CallSite callSite8 = callSite2;
                    WindowContentHandlerBase$2.c("o", (Object)object4, (double)object2, (double)object3, (double)callSite8, (double)callSite8, (float)1.0f, (int)WindowContentHandlerBase$2.c("o", (Object)callSite5, (long)-3103658419205099145L, (long)l), (long)-3100925519897777647L, (long)l);
                    callSite = WindowContentHandlerBase$2.c("o", (Object)object5, (long)-3104393023099949076L, (long)l);
                }
                try {
                    try {
                        if (callSite4 != false) break block13;
                        if (callSite == false) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw WindowContentHandlerBase$2.c("h", (Object)class_1514, (long)-3102650594276250408L, (long)l);
                    }
                    Object object8 = object4;
                    WindowContentHandlerBase$2.c("o", (Object)object8, (double)(object2 + callSite2 / 4.0 - 0.5), (double)(object3 + callSite2 / 2.0), (double)(object2 + callSite2 / 2.0 - 0.5), (double)(object3 + callSite2 - 2.0), (float)2.0f, (int)WindowContentHandlerBase$2.c("o", (Object)callSite5, (long)-3103658419205099145L, (long)l), (long)-3100845011346938449L, (long)l);
                    WindowContentHandlerBase$2.c("o", (Object)object8, (double)(object2 + callSite2 / 2.0 - 0.5), (double)(object3 + callSite2 - 2.0), (double)(object2 + callSite2 - 2.0 - 0.5), (double)(object3 + 2.0), (float)2.0f, (int)WindowContentHandlerBase$2.c("o", (Object)callSite5, (long)-3103658419205099145L, (long)l), (long)-3100845011346938449L, (long)l);
                }
                catch (class_151 class_1515) {
                    throw WindowContentHandlerBase$2.c("h", (Object)class_1515, (long)-3102650594276250408L, (long)l);
                }
            }
            callSite = WindowContentHandlerBase$2.c("o", (Object)WindowContentHandlerBase$2.c("o", (Object)object5, (long)-3101922971040627555L, (long)l), (long)-3100760481324420470L, (long)l);
        }
        try {
            if (callSite == false) {
                WindowContentHandlerBase$2.c("o", (Object)callSite3, (Object)WindowContentHandlerBase$2.c("o", (Object)object5, (long)-3101922971040627555L, (long)l), (double)(object2 + callSite2 + 2.0), (double)(object3 + callSite2 / 2.0 - WindowContentHandlerBase$2.c("o", (Object)callSite3, (long)-3103238115958664705L, (long)l) / 2.0), (int)-1, (long)-3101939682004883076L, (long)l);
            }
        }
        catch (class_151 class_1516) {
            throw WindowContentHandlerBase$2.c("h", (Object)class_1516, (long)-3102650594276250408L, (long)l);
        }
    }

    @Override
    public void handleRenderContent(WindowContent windowContent, double d, double d2, WindowView object) {
        WindowContentHandlerBase$2 c_A9EE1B = object2;
        Object object2 = object;
        object = c_A9EE1B;
        super.handleRenderContent(windowContent, d, d2, (WindowView)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[94];
        i = new String[94];
        WindowContentHandlerBase$2.b();
        e = new HashMap(13);
        long l = b ^ 0x3A148AFD28EFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00c9z<\u00b7e\u00bal\u00f0\u00dd\u00e9\u0003\u00fe\u00f1W\u0095\u00fc\u0010!\u008d<\u00ff\u00a7\u0081\u008e\u00d0\u00db0O\u00ab\u009bP]\u0081";
        int n2 = "\u00c9z<\u00b7e\u00bal\u00f0\u00dd\u00e9\u0003\u00fe\u00f1W\u0095\u00fc\u0010!\u008d<\u00ff\u00a7\u0081\u008e\u00d0\u00db0O\u00ab\u009bP]\u0081".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = WindowContentHandlerBase$2.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 b(class_151 class_1512) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x78B7;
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
                throw new RuntimeException("org/rusherhack/client/impl/WindowContentHandlerBase$2", exception);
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
            WindowContentHandlerBase$2.d[n2] = WindowContentHandlerBase$2.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowContentHandlerBase$2.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/WindowContentHandlerBase$2" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 55;
            case 1 -> 26;
            case 2 -> 48;
            case 3 -> 56;
            case 4 -> 14;
            case 5 -> 10;
            case 6 -> 58;
            case 7 -> 34;
            case 8 -> 21;
            case 9 -> 37;
            case 10 -> 23;
            case 11 -> 15;
            case 12 -> 43;
            case 13 -> 25;
            case 14 -> 40;
            case 15 -> 31;
            case 16 -> 39;
            case 17 -> 44;
            case 18 -> 19;
            case 19 -> 13;
            case 20 -> 45;
            case 21 -> 6;
            case 22 -> 9;
            case 23 -> 32;
            case 24 -> 50;
            case 25 -> 42;
            case 26 -> 20;
            case 27 -> 24;
            case 28 -> 1;
            case 29 -> 2;
            case 30 -> 3;
            case 31 -> 29;
            case 32 -> 49;
            case 33 -> 46;
            case 34 -> 7;
            case 35 -> 35;
            case 36 -> 28;
            case 37 -> 22;
            case 38 -> 8;
            case 39 -> 51;
            case 40 -> 36;
            case 41 -> 17;
            case 42 -> 4;
            case 43 -> 53;
            case 44 -> 47;
            case 45 -> 5;
            case 46 -> 41;
            case 47 -> 16;
            case 48 -> 0;
            case 49 -> 30;
            case 50 -> 62;
            case 51 -> 38;
            case 52 -> 11;
            case 53 -> 18;
            case 54 -> 33;
            case 55 -> 61;
            case 56 -> 52;
            case 57 -> 57;
            case 58 -> 27;
            case 59 -> 60;
            case 60 -> 59;
            case 61 -> 54;
            case 62 -> 12;
            default -> 63;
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
        WindowContentHandlerBase$2.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "N_bc\r)RE`?\u0017=BF+.\u00135DCqc\u001e,H\u0003p$Q+HCa\"\brBBk9\u001a2U\u0003R$\u00118NZF\"\u0011(DCq";
        objectArray[1] = Double.TYPE;
        WindowContentHandlerBase$2.i[1] = "java/lang/Double";
        objectArray[2] = "S\u001b_q?6O\u0001]-%\"_\u0002\u0016<!*Y\u0007Lq,3UGM6c4U\u0007\\0:mk\u0000V;\"4t\bV;!&N+Y,(";
        objectArray[3] = "\r}\u000f=F\u0019\u0011g\ra\\\r\u0001dFpX\u0005\u0007a\u001c=U\u001c\u000b!\u000evU\u0018\u0017}\r=C\u0005\fk\u0007d\u001a;\u000ba\f|C";
        objectArray[4] = "\t}0O\u0013e\u0014hhmRh\fn";
        objectArray[5] = "iT{r~]uNy.dIeM2?`AcHhreEvJ2\u0167";
        objectArray[6] = "6\u0016^iaT6\u0016I5m[,]I+mN+,\u001br=";
        objectArray[7] = Integer.TYPE;
        WindowContentHandlerBase$2.i[7] = "java/lang/Integer";
        objectArray[8] = "PFB\t4\u001eL\\@U.\n\\_\u000bD*\u0002ZZQ\t'\u001bV\u001aWB(\u000fZF\u000bn\u0014\u000eQP@U#\u0019\rp";
        objectArray[9] = Void.TYPE;
        WindowContentHandlerBase$2.i[9] = "java/lang/Void";
        objectArray[10] = Boolean.TYPE;
        WindowContentHandlerBase$2.i[10] = "java/lang/Boolean";
        objectArray[11] = "&p\f\u000fR?:j\u000eSH+*iEBL#,l\u001f\u000fI'9nE\u0569";
        objectArray[12] = "rsi~F+nik\"\\?~j 3X7xoz~U.t/{9\u001a)toj?Cp~n`$Q0i/m?Y.rok>@p^ik3_\u001cryM?Y.rok>@";
        objectArray[13] = Float.TYPE;
        WindowContentHandlerBase$2.i[13] = "java/lang/Float";
        objectArray[14] = "\f%u\u0016\r/\u0010?wJ\u0017;\u0000<<[\u00133\u00069f\u0016\u001e*\ny`]\u0011>\u0006%<^\u00104\u0017y[~\u00104\u0017\u0005wV\u001b?\u00112`";
        objectArray[15] = "\u0012E$G#6\u0019J5\b^.\nM<A";
        objectArray[16] = ".g\u000bF\bg2}\t\u001a\u0012s\"~B\u000b\u0016{${\u0018F\u0013\u007f1yB\u04e2";
        objectArray[17] = "\u001fk\\\u000f^4\u0003q^SD \u0013r\u0015BC3\u00157NUE-\u00037xN@.\u0002LOH@2";
        objectArray[18] = "__y\u0004y\u001eCE{Xc\nSF0Ig\u0002UCj\u0004j\u001bY\u0003kC%\u001cYCzE|ESBp^n\u0005D\u0003}Ef\u001b_C{D\u007fEsBsHd)_U]Ef\u001b_C{D\u007f";
        objectArray[19] = "\u001awU\u0017lD\u0004\u007fOX\u000bE\u0015dB\u0002-C";
        objectArray[20] = "\u001e5wP\u0011\u0013\u0015:f\u001fp\u001d\u001e1bE";
        objectArray[21] = "\u000e!0\u007fe\u001f\u0010)*0\u0007\u0003\u00174";
        objectArray[22] = "#\u0012\rfy8?\b\u000f:c,/\u000bD+g$)\u000e\u001efj=%N\u001f!%:%\u000e\u000e'|c/\u000f\u0004<n#8N&!x9\u0005\u0014\u000f%H\"\"\u0014\u000f&\u007f";
        objectArray[23] = "#*_@:6?0]\u001c \"/3\u0016\r$*)6L@)3%vM\u0007f4%6\\\u0001?m:1]\u0019f\u000f%+L8!&;|{\u0001$6!6";
        objectArray[24] = "Vaw7N\u0014J{ukT\u0000Zx>zP\b\\}d7]\u0011P=ep\u0012\u0016P}tvKOOzun\u0012-P`dOU\u0004N7\\pO\u0015pgutj\b\\d";
        objectArray[25] = "XE\\\u0017H=D_^KR)T\\\u0015ZV!RYO\u0017[8^\u0019NP\u0014?^Y_VMfA^^N\u0014\u0004^DOoS-@";
        objectArray[26] = "z(dR Qf2f\u000e:Ev1-\u001f>Mp4wR3T|tv\u0015|ay?n\u0019<PW;p\u0019";
        objectArray[27] = "\u0015xx\u0002\u001f#\tbz^\u00057\u0019a1O\u0001?\u001fdk\u0002\f&\u0013$jEC!\u0013d{C\u001ax\u0019eqX\b8\u000e$|C\u0000&\u0015dzB\u0019x.ogX+?\u001ff{o\u0002;\neqI\u0003\"";
        objectArray[28] = "4i1\u0014\\I(s3HF]8pxYBU>u\"\u0014OL25#S\u0000K2u2UY\u0012-r3M\u0000k2u2UYj2~!";
        objectArray[29] = "\u0003(pk[m\u001f2r7Ay\u000f19&Eq\t4ckHh\u0005tb,\u0007o\u00054s*^6\u000f5y1Lv\u0018tt*Dh\u00034r+]6./c1Fv/5z5Fv\t4c";
        objectArray[30] = "D%Ns]AX?L/GUH<\u0007>@FNyZ8[@B9Ns|Q_#@3H";
        objectArray[31] = "U\u0001u(4O\u000f\u0002~P?\u0019\u0019:\u0013i`\u000b\u000e\u000eu6mM\u001bk";
        objectArray[32] = "Y80H\u0001\u0010Zn1\u0017zCW\u007f\u0012A\u001fA:j1\u0012\u0000\u0017[g%IF,";
        objectArray[33] = "\u0015\u0001F6\\C\u0016WGi'\u0010\u001bF}7K\u0003\u0016:\u001bfX\u0014\u0013\\Dk\u001e\u0001v";
        objectArray[34] = "zp\u0010\u001cBc?+\u001f]\"8;\\\u0006L_\"-~a\u0018Ba.p\u000f[K:9\u0012";
        objectArray[35] = "T,u8ECWztg>\u0004ZkI\"S\u0004Lz}X\u0001\u001f\u000fys6B\u0016Tn\u0011fT\u001eO&.8TB\u000b\u0017";
        objectArray[36] = ";r`s8qz*$!^d\u0007w!r;1>$+t/\u000e;1a-a7h;g9^";
        objectArray[37] = "^\u0010LS\u0015\u0002\u0004\u0013G+\u001eT\u0012**\u0012AF\u0005\u001fLML\u0000\u0010z";
        objectArray[38] = "a]nATxlCnB&{=Q\r\u0000\\u6B\t\u001dJh0-?\u0019\u001cnkL2\rG(P\u0014f\u0003Mq6KkEX\u0014";
        objectArray[39] = "{F'|*]x\u0010&#Q\u0000c%9q*\u001au\u0011C#1Yv\u001f-`8\u0002a}";
        objectArray[40] = "\t\u0012vy=)BPtsYzHNa\u007f%}H/5\"!vV\u0016~`#|2";
        objectArray[41] = "'80\u0015\u0005=u\u007fq\u001du`5ju\u000e\tf3\u0007cV\u0010<*>o\u0018\u0010gI";
        objectArray[42] = "9\u0005\u0012\\o\u0018l\u0018\u0005^\u0014\u0016?\u0007.Xu\u00162\u0007n\f$\u00069\u001e\bS)@,{";
        objectArray[43] = "$j%\u00156*-/uIUu'n\u0007V\u000ef0s(BUuqirF>'zkw-<\u007fphuL1k+.N";
        objectArray[44] = "\u0019\f~M\t4\u0010I.\u0011jk\u001a\bU\u0018\u000bk\u0017\b\u0015LZ{\u001c\u0011s\u0013W=\tt";
        objectArray[45] = "hZ-\u0000\u0007Q7W5\u0015m\u01d1\f\f(]\u0003WbO!\u0006\u001452Y)\u001d\\\nlYuYm";
        objectArray[46] = "]=Cq25P#Cr@5\u0016$\u0004\u0017<#\r+\u0014L)<V7@-$(\rq{up&\u0007(\u001d*}`\u0012MB|?2\t+\u001dqy'lp\u0015vyh\u001dw\u0007(yYU}\u0004'%?\npB2@";
        objectArray[47] = "\r\u00038\u0002\bF\u0001B1\u001clNP\u0005\u001e\u0011\u0006LYy3\u001dV[\u0006\u0018>\t\r\u001d=";
        objectArray[48] = ";\u0010*<VF3\u000b96lM7\u0012\u000f/\u0000^:ni~\u0013I?\b6sU\\Z";
        objectArray[49] = "F.\b\bG#\u001c-\u0003pLu\n\n\t\u0016_B\u001b\"\u0002\u001dYu\fD_\u0000\u001b%\u0004(R\u001e\u001b&v";
        objectArray[50] = "j}\u0016(6@c8FtU\u001fiy\"q9\fd\u0005D *\u001bac\u001b-l\u000e\u0004";
        objectArray[51] = "D+\u001e<J\u000f\u001b&\u0006) \u056a }\u001baN\tN>\u0012:Yk";
        objectArray[52] = "v[*M.2fN'VU0{_\nL1\"sE:+;`)Q1\u0017i'hYA";
        objectArray[53] = "NJES\te\u0005\bGYm0\u001c\r^X\u0017\\NJES\te\u0005\bGYm";
        objectArray[54] = "\u0011pCTjr\u0017oX\u0011\u0014\u0122.g[\u0011}`O2F\u0006\u007f";
        objectArray[55] = "\u000eq\u00019Hl\u000fr\u0000&9fJ&\u001b\u0012TaL&\u0002']g0vT7RoV)YqG\n\t\u007f\u001b#\\lVr]693\u00000\u000f-_l\rv\u001aH\u0000:O$\u0001._7\t1duW0\t~\u0015rEn\tOZ\"Xr\u0001p\u0004\"\u000460";
        objectArray[56] = "\u0003\u0007oe'U\u000b\u001c|o\u001dK\u000f\u001fyzgz\u0005\u001fiz{Mb@%hvT\u0004\u001f(.c1[Ij|xW\u0004D,i\u001dS\u0019\u0016tqzW\u001e\u001fq\u0017#[\u0003\u0001$(}[_E\u0015";
        objectArray[57] = "r9?k\u0017pz\",a-uh\t\"rPo~+E&M,}%+eDwjG";
        objectArray[58] = "B\u00115pM=\u0003Iq\"+\u021d~\u0017r-\u0012<\u0017\u0011m6W";
        objectArray[59] = "\u0017I51s\u0013\\\u000b7;\u0017nm;\r\u000b@ev=\u001cW,\u0017T\u0012)ngUV\u0018";
        objectArray[60] = "Oy3\u001a\u0017MNz2\u0005fG\u000b.),\u001bW\u0015&0\u0006\nq\u001c,*\u0002\u0000D\u0015*VRVT\u001a\"0\r[\u0012\u000fGo[\u0019@\u0014!0V_Uq~f\u0014\rN\u0017!kR\u0018+Hw)\u0000\u0003M\u0017zo\u0015f\u001aI&n\u0006\u0007L\u00166.k[EK~g\u001a\\W\u0015~VV\b\u0011Hv'Q\u001aOHGh\u0001\u0007S@x6\u0001[\u0017q";
        objectArray[61] = "/p\"V2Y.s#ICSk'8}.Tm'!H'RV3;C\"Y|N~\u0017<Tt(!\u001azA\u0011wwX(Zw(z\u001e=?(~8L&Yws~YC\u0006!1,B%Y,w9'r\u0007pv*F$X`6G\u001a-\u0005(\u007f6\u001d?[(NyM\"G q'M~\u0003\u0011";
        objectArray[62] = "\u000fS\u0011}@@\u000eP\u0010b1JK\u0004\u000bHP@\\mM<NMT\u000b\u00121\bX1TDsZCW\u000bI5O&\b]\u000bgT@WPMr1\u001f\u0001\u0012\u001fiW@\fT\n\f\u0000\u001ePU\u0019mVA@\u0015t1_\u001c\b\\\u00056MB\bmJfP^\u0000R\u0014f\f\u001a1";
        objectArray[63] = "\u0001\u001e=\u0011\u0015%\f\nfW.%\u00131c\u0002H'hDgS@&\u0006\u0007n\bWD";
        objectArray[64] = "Zs`;2\u001a\u000fnw9I\u0014\\qG?-\u0016Zqq>\u000e\u0003Ml{4I\u0012T7fi(\u001f@l R";
        objectArray[65] = "\u0000h I\u0004\r\u0000a Hh^an+\t\u0012I\u0000c?RTr\bbtIS\u0013\u0005v/\u000fh";
        objectArray[66] = " ML\r6sv@D\b\fe1J\u001b\ftp1N\u001b\u001c}\u0019vMGN=hq_\u0019N\f(sBE\u001am~,R\u0005w1wq\u001aL\u00066e/\u001a}";
        objectArray[67] = "hAV7H#k\u0017Wh3pf\u0006r:Rpk\u00062n\u0003``\u001fT1\u000e&uz";
        objectArray[68] = "hb'#!Ce|' SS#szE/U8tpB4p8~c~SF<(e%2K(s#\u001ej\u001f&yzx5\u0012`l\u001fw6\u0015#)~z\"Ne\u0012";
        objectArray[69] = ";\b>N#Yn\u0015)LXC=\n\u0005_5^PI\"\u001f6Z>\n+D!8n\u001c#_i\u00070\u001c\u007f\u001bX";
        objectArray[70] = "ME\u0003kMQ\u0017F\b\u0013F\u0007\u0001u\buE\u0007\u0007B\u001f\u0013\u0017T\u0018^\u0014u\u0016W\u0019Ae";
        objectArray[71] = "nC\u0018i\f1fX\u000bc6:bA\"vW:oAb\"\u0006*dX\u0004}\u000blq=";
        objectArray[72] = "\\bV\u0002p\u001eZ}MG\u000e\u053bcuNGg\f\u0002 SPe";
        objectArray[73] = "<?t\u0004M\u0000}g0V+\u0390\u000093Y\u0012\u0001i?,BW";
        objectArray[74] = "\u001c?|K\u0012,\u0010q|\u0010qs\u001d~ev\u001dk\u001dd)\tH)M4\u0019";
        objectArray[75] = "Wd\u0012'\bm[%\u001b9le\nb.4\bw\n\u001eO=Td\u0005p\f4\u000fsg";
        objectArray[76] = "G]j>.\bN\u0018:bMYR~lb SUHm\u0006rX\u0011Kch1QJ\\\u0001";
        objectArray[77] = "\u000e\u0004iq\u00142\u0004\u0003%~%0\f\u0006\u001c}^#?\u001b5c%?\u0019\u0011>gH/\f\u001c%\u001c";
        objectArray[78] = "\u000eBD\u000b#T\u0002\fDP@\r\u000b\bg[0\u0011bLA\u000e.\u000f\f\u000fHU9m";
        objectArray[79] = "\r=\u000bnE\u0017\u0001|\u0002p!\u001fP;2uS\u001d=~YkJ\u0015[!T-_p";
        objectArray[80] = "o|ge\u0002\u0013c{l{`\u044b\u0005;o9YDt<}gYu";
        objectArray[81] = "pd+pIBqg*o8H431]BE'<!eU$wj1j]B(gw\u007f8\u001d~%%d^Bsc0\u0001\u0001\u001411+g^\u0019w$N8\b[%?(g\u0005\u001d0Zso\u0002\u001d\u007f+t}\\\u001dNd$`@\u0015q:$<\u0004$";
        objectArray[82] = "BI\u001cd\\\u001e\u0017T\u000bf'\u0004DK `F\u0010IK`4\u0017\u0000BR\u0006k\u001aFW7^gF\u0007\u0018\b\u0000g\u001aC)";
        objectArray[83] = "GA:.\u001d%WT75f'JE\u001a/\u00025B_\u000e)\n4G9>s\u001dtLRlx\u001fq'\u0000a7\r-A_lq\u0018H";
        objectArray[84] = "zhJ\u0013\"I{uJ\u000eM\u0017.{l\u0017+\u0014$xx\u0011)\u001f9\u0007\t\u0014<C#=LO3\u0002C<\u000e\u000e+\u001czwL\f!x";
        objectArray[85] = "iN\u0003lM^eI\br/\u01d6\u0003\t\u000b0\u0016\tr\u000e\u0019n\u00168";
        objectArray[86] = "'i\u000b@NWl+\tJ*\u0001q()i`n!:I\u001f\u001b\u001f&(\u0017\u001f*";
        objectArray[87] = "vqI=hF#l^?\u0013FfHM9u'\"o\r:qIafV-\u0013";
        objectArray[88] = "\tN\u0002\u0005\u001eESM\t}\u001b\u0005yC\u001a\u0010\u0000\u0013U$]M\u0005\u0015\\B\u0002@C\u00009\u001dT\u0002\u0011\u001b_BYD\u0004~\u0006D\\\u0013\u0018\u0010EM\u0007\u0004z";
        objectArray[89] = "N^\t.&4\u0005\u001c\u000b$BA<92\u001f\rW<2qs\u007fu\u0013\u0007H8=w\u0019";
        objectArray[90] = "<]\r:'4i@\u001a8\\::_.20)7#Hc#>2E\u0017ne+W";
        objectArray[91] = "~^:\u0019V%$]1a]s2k=\u0007^y14f\u0003C%.\u000e#XLdN";
        objectArray[92] = "s\\\u0003m\u0018;~B\u0003nj8/Pu7\f+\u0002AZ?\n+B\u0015\u000b/\u00012$J\u0006i\u0014W";
        Object[] objectArray2 = objectArray;
        objectArray[93] = "&!5okG%w40\u0010\u001a>W7fz\u001f(vQ0pC+x?sy\u0018<\u001a";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowContentHandlerBase$2.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowContentHandlerBase$2.h[n] = clazz = Class.forName(i[n]);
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
        Field field = WindowContentHandlerBase$2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowContentHandlerBase$2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = WindowContentHandlerBase$2.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContentHandlerBase$2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContentHandlerBase$2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContentHandlerBase$2.c(clazz3, string2, clazz2)) != null) {
                    WindowContentHandlerBase$2.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContentHandlerBase$2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContentHandlerBase$2.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContentHandlerBase$2.f(1408855424252726L, 0L);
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
        Method method = WindowContentHandlerBase$2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowContentHandlerBase$2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = WindowContentHandlerBase$2.e(l, l2);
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
                clazz3 = WindowContentHandlerBase$2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContentHandlerBase$2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContentHandlerBase$2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContentHandlerBase$2.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContentHandlerBase$2.f(1408855424252726L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContentHandlerBase$2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContentHandlerBase$2.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContentHandlerBase$2.f(1408855424252726L, 0L);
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
            if (c == 'H' || c == 'A' || c == '\u00c0' || c == 'U') {
                field = WindowContentHandlerBase$2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowContentHandlerBase$2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowContentHandlerBase$2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/WindowContentHandlerBase$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContentHandlerBase$2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowContentHandlerBase$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

